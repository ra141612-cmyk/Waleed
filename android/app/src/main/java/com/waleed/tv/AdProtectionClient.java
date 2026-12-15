package com.waleed.tv;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import java.io.ByteArrayInputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public final class AdProtectionClient extends WebViewClient {
    private static final List<String> BLOCKED = Arrays.asList(
        "doubleclick.net", "googlesyndication.com", "adservice.google.com",
        "adnxs.com", "taboola.com", "outbrain.com", "popads.net"
    );
    private boolean blocked(String host) {
        if (host == null) return false;
        host = host.toLowerCase(Locale.ROOT);
        for (String domain : BLOCKED)
            if (host.equals(domain) || host.endsWith("." + domain)) return true;
        return false;
    }
    @Override public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
        if (blocked(request.getUrl().getHost()))
            return new WebResourceResponse("text/plain", "UTF-8", 403, "Blocked",
                java.util.Collections.emptyMap(), new ByteArrayInputStream(new byte[0]));
        return super.shouldInterceptRequest(view, request);
    }
    public static void install(WebView view) {
        view.getSettings().setJavaScriptCanOpenWindowsAutomatically(false);
        view.getSettings().setSupportMultipleWindows(false);
        view.setWebViewClient(new AdProtectionClient());
    }
}
