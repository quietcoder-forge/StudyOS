package com.smirforge.studyos;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.ContentValues;
import android.content.Intent;
import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;
import android.view.Gravity;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.chaquo.python.PyObject;
import com.chaquo.python.Python;
import com.chaquo.python.android.AndroidPlatform;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class MainActivity extends Activity {
    private static final String BASE_URL = "http://127.0.0.1:8765/";
    private static final int FILE_CHOOSER_REQUEST = 4107;

    private FrameLayout root;
    private WebView webView;
    private TextView statusView;
    private ValueCallback<Uri[]> pendingFileChooser;
    private volatile boolean startupInProgress = false;
    private final ExecutorService startupExecutor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.rgb(17, 19, 27));
        getWindow().setNavigationBarColor(Color.rgb(17, 19, 27));
        buildInterface();
        bootStudyOS();
    }

    private void buildInterface() {
        root = new FrameLayout(this);
        root.setBackgroundColor(Color.rgb(17, 19, 27));

        webView = new WebView(this);
        webView.setBackgroundColor(Color.rgb(17, 19, 27));
        webView.setOverScrollMode(View.OVER_SCROLL_NEVER);
        webView.setVerticalScrollBarEnabled(false);
        webView.setHorizontalScrollBarEnabled(false);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setDatabaseEnabled(true);
        webView.getSettings().setLoadWithOverviewMode(true);
        webView.getSettings().setUseWideViewPort(true);
        webView.getSettings().setSupportZoom(false);
        webView.getSettings().setBuiltInZoomControls(false);
        webView.getSettings().setAllowFileAccess(false);
        webView.getSettings().setAllowContentAccess(true);
        webView.getSettings().setMixedContentMode(android.webkit.WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        webView.addJavascriptInterface(new StudyOSBridge(this), "StudyOSBridge");

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return handleNavigation(request.getUrl());
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return handleNavigation(Uri.parse(url));
            }

            @Override
            public void onPageCommitVisible(WebView view, String url) {
                statusView.setVisibility(View.GONE);
            }
        });

        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public boolean onShowFileChooser(WebView view, ValueCallback<Uri[]> filePathCallback,
                                             FileChooserParams fileChooserParams) {
                if (pendingFileChooser != null) {
                    pendingFileChooser.onReceiveValue(null);
                }
                pendingFileChooser = filePathCallback;
                try {
                    Intent intent = fileChooserParams.createIntent();
                    startActivityForResult(intent, FILE_CHOOSER_REQUEST);
                    return true;
                } catch (Exception exception) {
                    pendingFileChooser = null;
                    filePathCallback.onReceiveValue(null);
                    Toast.makeText(MainActivity.this, "Cannot open the file picker.", Toast.LENGTH_SHORT).show();
                    return true;
                }
            }
        });

        webView.setDownloadListener(new DownloadListener() {
            @Override
            public void onDownloadStart(String url, String userAgent, String contentDisposition,
                                        String mimeType, long contentLength) {
                try {
                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(url));
                    request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
                    request.setTitle("StudyOS download");
                    request.setMimeType(mimeType);
                    if (userAgent != null) request.addRequestHeader("User-Agent", userAgent);
                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, "StudyOS-download");
                    DownloadManager manager = (DownloadManager) getSystemService(DOWNLOAD_SERVICE);
                    manager.enqueue(request);
                } catch (Exception exception) {
                    Toast.makeText(MainActivity.this, "Download could not be started.", Toast.LENGTH_LONG).show();
                }
            }
        });

        root.addView(webView, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));

        statusView = new TextView(this);
        statusView.setText("StudyOS\n\nStarting your private workspace…");
        statusView.setTextColor(Color.WHITE);
        statusView.setTextSize(16);
        statusView.setGravity(Gravity.CENTER);
        statusView.setLineSpacing(7f, 1f);
        statusView.setPadding(32, 32, 32, 32);
        statusView.setBackgroundColor(Color.rgb(17, 19, 27));
        statusView.setOnClickListener(v -> bootStudyOS());
        root.addView(statusView, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        setContentView(root);
    }

    private boolean handleNavigation(Uri uri) {
        if (uri == null) return true;
        String scheme = uri.getScheme() == null ? "" : uri.getScheme();
        String host = uri.getHost() == null ? "" : uri.getHost();
        if ("http".equals(scheme) && "127.0.0.1".equals(host) && uri.getPort() == 8765) {
            return false;
        }
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, uri));
        } catch (Exception ignored) {
            Toast.makeText(this, "No app is available to open this link.", Toast.LENGTH_SHORT).show();
        }
        return true;
    }

    private void bootStudyOS() {
        if (startupInProgress) return;
        startupInProgress = true;
        if (statusView != null) {
            statusView.setVisibility(View.VISIBLE);
            statusView.setText("StudyOS\n\nPreparing the local database and workspace…");
        }
        startupExecutor.execute(() -> {
            try {
                File webRoot = new File(getFilesDir(), "studyos-web");
                copyBundledWebAssets(webRoot);
                if (!Python.isStarted()) {
                    Python.start(new AndroidPlatform(getApplicationContext()));
                }
                PyObject bootstrap = Python.getInstance().getModule("android_bootstrap");
                File dataRoot = new File(getFilesDir(), "studyos-data");
                int port = bootstrap.callAttr("start", dataRoot.getAbsolutePath(),
                        webRoot.getAbsolutePath(), 8765).toInt();
                waitForServer(port);
                runOnUiThread(() -> {
                    startupInProgress = false;
                    if (isFinishing() || isDestroyed() || webView == null) return;
                    statusView.setVisibility(View.GONE);
                    webView.loadUrl("http://127.0.0.1:" + port + "/");
                });
            } catch (Throwable error) {
                final String message = error.getClass().getSimpleName() + ": " +
                        (error.getMessage() == null ? "Unknown startup error" : error.getMessage());
                runOnUiThread(() -> {
                    startupInProgress = false;
                    if (isFinishing() || isDestroyed() || statusView == null) return;
                    statusView.setVisibility(View.VISIBLE);
                    statusView.setText("StudyOS could not start.\n\n" + message +
                            "\n\nTap here to try again.");
                });
            }
        });
    }

    private void copyBundledWebAssets(File destination) throws IOException {
        if (!destination.exists() && !destination.mkdirs()) {
            throw new IOException("Could not create the app workspace folder.");
        }
        copyAsset("studyos/index.html", new File(destination, "index.html"));
        File assets = new File(destination, "assets");
        if (!assets.exists() && !assets.mkdirs()) {
            throw new IOException("Could not create the web assets folder.");
        }
        copyAsset("studyos/assets/app.js", new File(assets, "app.js"));
        copyAsset("studyos/assets/styles.css", new File(assets, "styles.css"));
        copyAsset("studyos/assets/github-mark.svg", new File(assets, "github-mark.svg"));
    }

    private void copyAsset(String assetPath, File destination) throws IOException {
        try (InputStream input = getAssets().open(assetPath);
             FileOutputStream output = new FileOutputStream(destination, false)) {
            byte[] buffer = new byte[16 * 1024];
            int count;
            while ((count = input.read(buffer)) != -1) output.write(buffer, 0, count);
            output.flush();
        }
    }

    private void waitForServer(int port) throws Exception {
        URL health = new URL("http://127.0.0.1:" + port + "/api/health");
        Exception lastError = null;
        for (int attempt = 0; attempt < 30; attempt++) {
            HttpURLConnection connection = null;
            try {
                connection = (HttpURLConnection) health.openConnection();
                connection.setConnectTimeout(500);
                connection.setReadTimeout(500);
                connection.setRequestMethod("GET");
                int status = connection.getResponseCode();
                if (status == 200) return;
                lastError = new IOException("Local server returned HTTP " + status);
            } catch (Exception error) {
                lastError = error;
            } finally {
                if (connection != null) connection.disconnect();
            }
            Thread.sleep(250L);
        }
        throw new IOException("The local StudyOS server did not become ready.", lastError);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == FILE_CHOOSER_REQUEST && pendingFileChooser != null) {
            Uri[] result = null;
            if (resultCode == RESULT_OK && data != null) {
                Uri selected = data.getData();
                if (selected != null) result = new Uri[]{selected};
            }
            pendingFileChooser.onReceiveValue(result);
            pendingFileChooser = null;
        }
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
    }

    @Override
    protected void onDestroy() {
        if (pendingFileChooser != null) {
            pendingFileChooser.onReceiveValue(null);
            pendingFileChooser = null;
        }
        if (webView != null) {
            webView.removeJavascriptInterface("StudyOSBridge");
            webView.destroy();
            webView = null;
        }
        startupExecutor.shutdown();
        super.onDestroy();
    }

    private final class StudyOSBridge {
        private final Context context;

        StudyOSBridge(Context context) {
            this.context = context.getApplicationContext();
        }

        @JavascriptInterface
        public void saveBase64(String base64, String filename, String mimeType) {
            String currentUrl = webView == null ? null : webView.getUrl();
            if (currentUrl == null || !currentUrl.startsWith(BASE_URL)) return;
            if (base64 == null || base64.length() > 45_000_000) {
                showToast("The export is too large to save.");
                return;
            }
            try {
                byte[] bytes = Base64.decode(base64, Base64.DEFAULT);
                String safeName = filename == null ? "StudyOS-export" :
                        filename.replaceAll("[^A-Za-z0-9._-]", "_");
                if (safeName.isEmpty()) safeName = "StudyOS-export";
                String safeMime = (mimeType == null || mimeType.isEmpty()) ?
                        "application/octet-stream" : mimeType;
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    ContentValues values = new ContentValues();
                    values.put(MediaStore.Downloads.DISPLAY_NAME, safeName);
                    values.put(MediaStore.Downloads.MIME_TYPE, safeMime);
                    values.put(MediaStore.Downloads.RELATIVE_PATH,
                            Environment.DIRECTORY_DOWNLOADS + "/StudyOS");
                    values.put(MediaStore.MediaColumns.IS_PENDING, 1);
                    Uri item = context.getContentResolver().insert(
                            MediaStore.Downloads.EXTERNAL_CONTENT_URI, values);
                    if (item == null) throw new IOException("Could not create the download file.");
                    try (OutputStream output = context.getContentResolver().openOutputStream(item)) {
                        if (output == null) throw new IOException("Could not open the download file.");
                        output.write(bytes);
                    }
                    ContentValues ready = new ContentValues();
                    ready.put(MediaStore.MediaColumns.IS_PENDING, 0);
                    context.getContentResolver().update(item, ready, null, null);
                } else {
                    File folder = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
                    if (folder == null) throw new IOException("Downloads storage is unavailable.");
                    if (!folder.exists() && !folder.mkdirs()) {
                        throw new IOException("Cannot create downloads folder.");
                    }
                    try (FileOutputStream output = new FileOutputStream(new File(folder, safeName))) {
                        output.write(bytes);
                    }
                }
                showToast("Saved to Downloads/StudyOS: " + safeName);
            } catch (Exception error) {
                showToast("Could not save export: " + error.getMessage());
            }
        }

        private void showToast(String message) {
            runOnUiThread(() -> Toast.makeText(MainActivity.this, message, Toast.LENGTH_LONG).show());
        }
    }
}
