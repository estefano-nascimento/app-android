package com.android.volley.toolbox;

import android.os.SystemClock;
import com.android.volley.AuthFailureError;
import com.android.volley.Cache;
import com.android.volley.ClientError;
import com.android.volley.Header;
import com.android.volley.NetworkError;
import com.android.volley.NetworkResponse;
import com.android.volley.NoConnectionError;
import com.android.volley.Request;
import com.android.volley.RetryPolicy;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.maps.android.BuildConfig;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class NetworkUtility {
    private NetworkUtility() {
    }

    static void IsEnabledMessageCompanion(long j, Request<?> request, byte[] bArr, int i) {
        if (VolleyLog.DEBUG || j > C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
            Object[] objArr = new Object[5];
            objArr[0] = request;
            objArr[1] = Long.valueOf(j);
            objArr[2] = bArr != null ? Integer.valueOf(bArr.length) : BuildConfig.TRAVIS;
            objArr[3] = Integer.valueOf(i);
            objArr[4] = Integer.valueOf(request.getRetryPolicy().getCurrentRetryCount());
            VolleyLog.d("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", objArr);
        }
    }

    static NetworkResponse IsEnabledMessage(Request<?> request, long j, List<Header> list) {
        Cache.Entry cacheEntry = request.getCacheEntry();
        if (cacheEntry == null) {
            return new NetworkResponse(304, (byte[]) null, true, j, list);
        }
        return new NetworkResponse(304, cacheEntry.data, true, j, HttpHeaderParser.ColorUtils(list, cacheEntry));
    }

    static byte[] FlutterError(InputStream inputStream, int i, ByteArrayPool byteArrayPool) throws Throwable {
        byte[] bArrIsEnabledMessageCompanion;
        PoolingByteArrayOutputStream poolingByteArrayOutputStream = new PoolingByteArrayOutputStream(byteArrayPool, i);
        try {
            bArrIsEnabledMessageCompanion = byteArrayPool.IsEnabledMessageCompanion(1024);
            while (true) {
                try {
                    int i2 = inputStream.read(bArrIsEnabledMessageCompanion);
                    if (i2 == -1) {
                        break;
                    }
                    poolingByteArrayOutputStream.write(bArrIsEnabledMessageCompanion, 0, i2);
                } catch (Throwable th) {
                    th = th;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                            VolleyLog.v("Error occurred when closing InputStream", new Object[0]);
                        }
                    }
                    byteArrayPool.IsEnabledMessage(bArrIsEnabledMessageCompanion);
                    poolingByteArrayOutputStream.close();
                    throw th;
                }
            }
            byte[] byteArray = poolingByteArrayOutputStream.toByteArray();
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                    VolleyLog.v("Error occurred when closing InputStream", new Object[0]);
                }
            }
            byteArrayPool.IsEnabledMessage(bArrIsEnabledMessageCompanion);
            poolingByteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th2) {
            th = th2;
            bArrIsEnabledMessageCompanion = null;
        }
    }

    static void IsEnabledMessage(Request<?> request, RetryInfo retryInfo) throws VolleyError {
        RetryPolicy retryPolicy = request.getRetryPolicy();
        int timeoutMs = request.getTimeoutMs();
        try {
            retryPolicy.retry(retryInfo.ColorUtilsCompanion);
            request.addMarker(String.format("%s-retry [timeout=%s]", retryInfo.FlutterError, Integer.valueOf(timeoutMs)));
        } catch (VolleyError e) {
            request.addMarker(String.format("%s-timeout-giveup [timeout=%s]", retryInfo.FlutterError, Integer.valueOf(timeoutMs)));
            throw e;
        }
    }

    static class RetryInfo {
        private final VolleyError ColorUtilsCompanion;
        private final String FlutterError;

        /* synthetic */ RetryInfo(String str, VolleyError volleyError, byte b) {
            this(str, volleyError);
        }

        private RetryInfo(String str, VolleyError volleyError) {
            this.FlutterError = str;
            this.ColorUtilsCompanion = volleyError;
        }
    }

    static RetryInfo IsEnabledMessage(Request<?> request, IOException iOException, long j, HttpResponse httpResponse, byte[] bArr) throws VolleyError {
        byte b = 0;
        if (iOException instanceof SocketTimeoutException) {
            return new RetryInfo("socket", new TimeoutError(), b);
        }
        if (iOException instanceof MalformedURLException) {
            StringBuilder sb = new StringBuilder("Bad URL ");
            sb.append(request.getUrl());
            throw new RuntimeException(sb.toString(), iOException);
        }
        if (httpResponse == null) {
            if (request.shouldRetryConnectionErrors()) {
                return new RetryInfo("connection", new NoConnectionError(), b);
            }
            throw new NoConnectionError(iOException);
        }
        int i = httpResponse.ColorUtilsCompanion;
        VolleyLog.e("Unexpected response code %d for %s", Integer.valueOf(i), request.getUrl());
        if (bArr != null) {
            NetworkResponse networkResponse = new NetworkResponse(i, bArr, false, SystemClock.elapsedRealtime() - j, (List<Header>) Collections.unmodifiableList(httpResponse.IsEnabledMessageCompanion));
            if (i == 401 || i == 403) {
                return new RetryInfo("auth", new AuthFailureError(networkResponse), b);
            }
            if (i >= 400 && i <= 499) {
                throw new ClientError(networkResponse);
            }
            if (i >= 500 && i <= 599 && request.shouldRetryServerErrors()) {
                return new RetryInfo("server", new ServerError(networkResponse), b);
            }
            throw new ServerError(networkResponse);
        }
        return new RetryInfo("network", new NetworkError(), b);
    }
}
