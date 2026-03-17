package com.adobe.marketing.mobile.services;

import android.net.ConnectivityManager;
import com.adobe.marketing.mobile.internal.util.NetworkUtils;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
class NetworkService implements Networking {
    private static final String REQUEST_HEADER_KEY_LANGUAGE = "Accept-Language";
    private static final String REQUEST_HEADER_KEY_USER_AGENT = "User-Agent";
    private static final int SEC_TO_MS_MULTIPLIER = 1000;
    private static final String TAG = "NetworkService";
    private static final int THREAD_POOL_CORE_SIZE = 0;
    private static final int THREAD_POOL_KEEP_ALIVE_TIME = 60;
    private static final int THREAD_POOL_MAXIMUM_SIZE = 32;
    private final ExecutorService executorService;

    NetworkService() {
        this.executorService = new ThreadPoolExecutor(0, 32, 60L, TimeUnit.SECONDS, new SynchronousQueue());
    }

    NetworkService(ExecutorService executorService) {
        this.executorService = executorService;
    }

    @Override // com.adobe.marketing.mobile.services.Networking
    public void connectAsync(final NetworkRequest networkRequest, final NetworkCallback networkCallback) {
        String message;
        ConnectivityManager connectivityManager = ServiceProvider.getInstance().getAppContextService().getConnectivityManager();
        if (connectivityManager != null) {
            if (!NetworkUtils.isInternetAvailable(connectivityManager)) {
                Log.trace(ServiceConstants.LOG_TAG, TAG, "The Android device is offline.", new Object[0]);
                networkCallback.call(null);
                return;
            }
        } else {
            Log.debug(ServiceConstants.LOG_TAG, TAG, "ConnectivityManager instance is null. Unable to the check the network condition.", new Object[0]);
        }
        try {
            this.executorService.submit(new Runnable() { // from class: com.adobe.marketing.mobile.services.NetworkService$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m512xb8f1fb65(networkRequest, networkCallback);
                }
            });
        } catch (Exception e) {
            String str = TAG;
            Object[] objArr = new Object[2];
            objArr[0] = networkRequest.getUrl();
            if (e.getLocalizedMessage() != null) {
                message = e.getLocalizedMessage();
            } else {
                message = e.getMessage();
            }
            objArr[1] = message;
            Log.warning(ServiceConstants.LOG_TAG, str, String.format("Failed to send request for (%s) [%s]", objArr), new Object[0]);
            if (networkCallback != null) {
                networkCallback.call(null);
            }
        }
    }

    /* JADX INFO: renamed from: lambda$connectAsync$0$com-adobe-marketing-mobile-services-NetworkService */
    /* synthetic */ void m512xb8f1fb65(NetworkRequest networkRequest, NetworkCallback networkCallback) {
        HttpConnecting httpConnectingDoConnection = doConnection(networkRequest);
        if (networkCallback != null) {
            networkCallback.call(httpConnectingDoConnection);
        } else if (httpConnectingDoConnection != null) {
            httpConnectingDoConnection.close();
        }
    }

    private HttpConnecting doConnection(NetworkRequest networkRequest) {
        String message;
        if (networkRequest.getUrl() == null || !networkRequest.getUrl().contains("https")) {
            Log.warning(ServiceConstants.LOG_TAG, TAG, String.format("Invalid URL (%s), only HTTPS protocol is supported", networkRequest.getUrl()), new Object[0]);
            return null;
        }
        Map<String, String> defaultHeaders = getDefaultHeaders();
        if (networkRequest.getHeaders() != null) {
            defaultHeaders.putAll(networkRequest.getHeaders());
        }
        try {
            URL url = new URL(networkRequest.getUrl());
            String protocol = url.getProtocol();
            if (protocol == null || !"https".equalsIgnoreCase(protocol)) {
                return null;
            }
            try {
                HttpConnectionHandler httpConnectionHandler = new HttpConnectionHandler(url);
                if (!httpConnectionHandler.setCommand(networkRequest.getMethod())) {
                    return null;
                }
                httpConnectionHandler.setRequestProperty(defaultHeaders);
                httpConnectionHandler.setConnectTimeout(networkRequest.getConnectTimeout() * 1000);
                httpConnectionHandler.setReadTimeout(networkRequest.getReadTimeout() * 1000);
                return httpConnectionHandler.connect(networkRequest.getBody());
            } catch (IOException | SecurityException e) {
                String str = TAG;
                Object[] objArr = new Object[2];
                objArr[0] = networkRequest.getUrl();
                if (e.getLocalizedMessage() != null) {
                    message = e.getLocalizedMessage();
                } else {
                    message = e.getMessage();
                }
                objArr[1] = message;
                Log.warning(ServiceConstants.LOG_TAG, str, String.format("Could not create a connection to URL (%s) [%s]", objArr), new Object[0]);
                return null;
            }
        } catch (MalformedURLException e2) {
            Log.warning(ServiceConstants.LOG_TAG, TAG, String.format("Could not connect, invalid URL (%s) [%s]!!", networkRequest.getUrl(), e2), new Object[0]);
            return null;
        }
    }

    private Map<String, String> getDefaultHeaders() {
        HashMap map = new HashMap();
        DeviceInforming deviceInfoService = ServiceProvider.getInstance().getDeviceInfoService();
        if (deviceInfoService == null) {
            return map;
        }
        String defaultUserAgent = deviceInfoService.getDefaultUserAgent();
        if (!isNullOrEmpty(defaultUserAgent)) {
            map.put("User-Agent", defaultUserAgent);
        }
        String localeString = deviceInfoService.getLocaleString();
        if (!isNullOrEmpty(localeString)) {
            map.put("Accept-Language", localeString);
        }
        return map;
    }

    private boolean isNullOrEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
}
