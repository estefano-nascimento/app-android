package com.appsflyer.internal;

import android.graphics.Color;
import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import com.appsflyer.AFLogger;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.messaging.Constants;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class AFb1vSDK {
    private final AFb1bSDK AFInAppEventParameterName;
    private final AFh1zSDK AFInAppEventType;

    public AFb1vSDK(AFh1zSDK aFh1zSDK, AFb1bSDK aFb1bSDK) {
        this.AFInAppEventType = aFh1zSDK;
        this.AFInAppEventParameterName = aFb1bSDK;
    }

    public final HttpURLConnection AFKeystoreWrapper(String str) {
        String strValueOf;
        HttpURLConnection httpURLConnection;
        URL url;
        String str2 = this.AFInAppEventType.registerClient;
        String string = AFa1oSDK.AFInAppEventParameterName((Map<String, ?>) this.AFInAppEventType.AFKeystoreWrapper()).toString();
        boolean zV = this.AFInAppEventType.v();
        boolean zAfInfoLog = this.AFInAppEventType.afInfoLog();
        boolean zI = this.AFInAppEventType.i();
        boolean zAFInAppEventType = this.AFInAppEventType.AFInAppEventType();
        strValueOf = "";
        byte[] bytes = string.getBytes(Charset.defaultCharset());
        HttpURLConnection httpURLConnection2 = null;
        if (zV) {
            return null;
        }
        boolean z = true;
        try {
            url = new URL(str2);
            if (zI) {
                this.AFInAppEventParameterName.AFInAppEventParameterName(url.toString(), string);
                int length = string.getBytes(Charset.defaultCharset()).length;
                StringBuilder sb = new StringBuilder("call = ");
                sb.append(url);
                sb.append("; size = ");
                sb.append(length);
                sb.append(" byte");
                sb.append(length > 1 ? "s" : "");
                sb.append("; body = ");
                sb.append(string);
                AFb1hSDK.AFInAppEventType(sb.toString());
            }
            TrafficStats.setThreadStatsTag("AppsFlyer".hashCode());
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            Callback.openConnection(uRLConnectionOpenConnection);
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        } catch (Throwable th) {
            th = th;
        }
        try {
            httpURLConnection.setReadTimeout(30000);
            httpURLConnection.setConnectTimeout(30000);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestProperty("Content-Type", zAFInAppEventType ? "application/octet-stream" : "application/json");
            OutputStream outputStream = Callback.getOutputStream((URLConnection) httpURLConnection);
            try {
                if (zAFInAppEventType) {
                    try {
                        Object[] objArr = {str};
                        Object method = AFa1uSDK.afVerboseLog.get(1599165826);
                        if (method == null) {
                            method = ((Class) AFa1uSDK.valueOf((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 35, 37 - View.MeasureSpec.getMode(0))).getMethod("values", String.class);
                            AFa1uSDK.afVerboseLog.put(1599165826, method);
                        }
                        Object objInvoke = ((Method) method).invoke(null, objArr);
                        try {
                            Object[] objArr2 = {bytes};
                            Object declaredMethod = AFa1uSDK.afVerboseLog.get(61655839);
                            if (declaredMethod == null) {
                                declaredMethod = ((Class) AFa1uSDK.valueOf((char) (ViewConfiguration.getLongPressTimeout() >> 16), 36 - (ViewConfiguration.getEdgeSlop() >> 16), Color.red(0) + 37)).getDeclaredMethod("AFKeystoreWrapper", byte[].class);
                                AFa1uSDK.afVerboseLog.put(61655839, declaredMethod);
                            }
                            bytes = (byte[]) ((Method) declaredMethod).invoke(objInvoke, objArr2);
                        } catch (Throwable th2) {
                            Throwable cause = th2.getCause();
                            if (cause != null) {
                                throw cause;
                            }
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        Throwable cause2 = th3.getCause();
                        if (cause2 != null) {
                            throw cause2;
                        }
                        throw th3;
                    }
                }
                outputStream.write(bytes);
            } catch (Exception e) {
                AFLogger.afErrorLogForExcManagerOnly("AFCrypto: reflection init failed", e);
            }
            outputStream.close();
            httpURLConnection.connect();
            int responseCode = Callback.getResponseCode(httpURLConnection);
            strValueOf = zAfInfoLog ? AFb1tSDK.valueOf(httpURLConnection) : "";
            if (zI) {
                this.AFInAppEventParameterName.AFInAppEventParameterName(url.toString(), responseCode, strValueOf);
            }
            if (responseCode == 200) {
                AFLogger.afInfoLog("Status 200 ok");
                z = false;
            }
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection2 = httpURLConnection;
            AFLogger.afErrorLog("Error while calling ".concat(String.valueOf(str2)), th);
            httpURLConnection = httpURLConnection2;
        }
        StringBuilder sb2 = new StringBuilder("Connection ");
        sb2.append(z ? Constants.IPC_BUNDLE_KEY_SEND_ERROR : "call succeeded");
        sb2.append(": ");
        sb2.append(strValueOf);
        AFLogger.afInfoLog(sb2.toString());
        return httpURLConnection;
    }
}
