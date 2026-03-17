package com.microsoft.appcenter.http;

import android.net.TrafficStats;
import android.os.AsyncTask;
import com.dynatrace.android.callback.Callback;
import com.microsoft.appcenter.http.HttpClient;
import com.microsoft.appcenter.utils.AppCenterLog;
import com.microsoft.appcenter.utils.HandlerUtils;
import com.tencent.could.huiyansdk.overseas.HuiYanResultSender;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes10.dex */
public class DefaultHttpClient implements HttpClient {
    @Override // com.microsoft.appcenter.http.HttpClient
    public final void FlutterError() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    private static String FlutterError(HttpURLConnection httpURLConnection) throws Exception {
        InputStream errorStream;
        StringBuilder sb = new StringBuilder(Math.max(httpURLConnection.getContentLength(), 16));
        int responseCode = Callback.getResponseCode(httpURLConnection);
        if (responseCode >= 200 && responseCode < 400) {
            errorStream = Callback.getInputStream(httpURLConnection);
        } else {
            errorStream = httpURLConnection.getErrorStream();
        }
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(errorStream, "UTF-8");
            char[] cArr = new char[1024];
            while (true) {
                int i = inputStreamReader.read(cArr);
                if (i > 0) {
                    sb.append(cArr, 0, i);
                } else {
                    return sb.toString();
                }
            }
        } finally {
            errorStream.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String FlutterError(String str, String str2, Map<String, String> map, HttpClient.CallTemplate callTemplate) throws Exception {
        TrafficStats.setThreadStatsTag(-667034599);
        try {
            return ColorUtils(str, str2, map, callTemplate);
        } finally {
            TrafficStats.clearThreadStatsTag();
        }
    }

    private static String ColorUtils(String str, String str2, Map<String, String> map, HttpClient.CallTemplate callTemplate) throws Exception {
        URL url = new URL(str);
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        Callback.openConnection(uRLConnectionOpenConnection);
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        try {
            httpURLConnection.setConnectTimeout(HuiYanResultSender.TIMEOUT_MS);
            httpURLConnection.setReadTimeout(20000);
            httpURLConnection.setRequestMethod(str2);
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            if (callTemplate != null) {
                callTemplate.ColorUtils(url, map);
            }
            if (str2.equals("POST") && callTemplate != null) {
                String strFlutterError = callTemplate.FlutterError();
                AppCenterLog.WakelockPlusApiCompanion();
                byte[] bytes = strFlutterError.getBytes("UTF-8");
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setFixedLengthStreamingMode(bytes.length);
                OutputStream outputStream = Callback.getOutputStream(httpURLConnection);
                outputStream.write(bytes);
                outputStream.close();
            }
            int responseCode = Callback.getResponseCode(httpURLConnection);
            String strFlutterError2 = FlutterError(httpURLConnection);
            httpURLConnection.getHeaderField("Content-Type");
            AppCenterLog.WakelockPlusApiCompanion();
            if (responseCode < 200 || responseCode >= 300) {
                throw new HttpException(responseCode, strFlutterError2);
            }
            return strFlutterError2;
        } finally {
            httpURLConnection.disconnect();
        }
    }

    @Override // com.microsoft.appcenter.http.HttpClient
    public final ServiceCall IsEnabledMessage(String str, String str2, Map<String, String> map, HttpClient.CallTemplate callTemplate, final ServiceCallback serviceCallback) {
        final Call call = new Call(str, str2, map, callTemplate, serviceCallback);
        try {
            call.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        } catch (RejectedExecutionException e) {
            HandlerUtils.ColorUtils(new Runnable() { // from class: com.microsoft.appcenter.http.DefaultHttpClient.1
                @Override // java.lang.Runnable
                public void run() {
                    serviceCallback.FlutterError(e);
                }
            });
        }
        return new ServiceCall() { // from class: com.microsoft.appcenter.http.DefaultHttpClient.2
            @Override // com.microsoft.appcenter.http.ServiceCall
            public final void IsEnabledMessage() {
                if (call.isCancelled()) {
                    return;
                }
                call.cancel(true);
            }
        };
    }

    static class Call extends AsyncTask<Void, Void, Object> {
        private final Map<String, String> ColorUtils;
        private final HttpClient.CallTemplate ColorUtilsCompanion;
        private final ServiceCallback FlutterError;
        private final String IsEnabledMessage;
        private final String IsEnabledMessageCompanion;

        @Override // android.os.AsyncTask
        protected /* synthetic */ Object doInBackground(Void[] voidArr) {
            return FlutterError();
        }

        public Call(String str, String str2, Map<String, String> map, HttpClient.CallTemplate callTemplate, ServiceCallback serviceCallback) {
            this.IsEnabledMessage = str;
            this.IsEnabledMessageCompanion = str2;
            this.ColorUtils = map;
            this.ColorUtilsCompanion = callTemplate;
            this.FlutterError = serviceCallback;
        }

        private Object FlutterError() {
            try {
                return DefaultHttpClient.FlutterError(this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.ColorUtils, this.ColorUtilsCompanion);
            } catch (Exception e) {
                return e;
            }
        }

        @Override // android.os.AsyncTask
        protected void onPostExecute(Object obj) {
            if (obj instanceof Exception) {
                this.FlutterError.FlutterError((Exception) obj);
            } else {
                this.FlutterError.FlutterError(obj.toString());
            }
        }
    }
}
