package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.util.ContentLengthInputStream;
import com.bumptech.glide.util.LogTime;
import com.dynatrace.android.callback.Callback;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class HttpUrlFetcher implements DataFetcher<InputStream> {
    static final HttpUrlConnectionFactory ColorUtilsCompanion = new DefaultHttpUrlConnectionFactory();
    private volatile boolean ColorUtils;
    private final GlideUrl FlutterError;
    private final HttpUrlConnectionFactory IsEnabledMessage;
    private InputStream IsEnabledMessageCompanion;
    private final int ToggleMessage;
    private HttpURLConnection WakelockPlusApiCompanion;

    interface HttpUrlConnectionFactory {
        HttpURLConnection FlutterError(URL url) throws IOException;
    }

    public HttpUrlFetcher(GlideUrl glideUrl, int i) {
        this(glideUrl, i, ColorUtilsCompanion);
    }

    private HttpUrlFetcher(GlideUrl glideUrl, int i, HttpUrlConnectionFactory httpUrlConnectionFactory) {
        this.FlutterError = glideUrl;
        this.ToggleMessage = i;
        this.IsEnabledMessage = httpUrlConnectionFactory;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.data.DataFetcher
    public void loadData(Priority priority, DataFetcher.DataCallback<? super InputStream> dataCallback) {
        boolean z;
        boolean zIsLoggable;
        String str = "HttpUrlFetcher";
        long jFlutterError = LogTime.FlutterError();
        try {
            try {
                dataCallback.onDataReady(IsEnabledMessage(this.FlutterError.toURL(), 0, null, this.FlutterError.getHeaders()));
                zIsLoggable = Log.isLoggable("HttpUrlFetcher", 2);
                z = zIsLoggable;
                str = zIsLoggable;
            } catch (IOException e) {
                dataCallback.onLoadFailed(e);
                boolean zIsLoggable2 = Log.isLoggable("HttpUrlFetcher", 2);
                z = zIsLoggable2;
                str = zIsLoggable2;
                if (zIsLoggable2) {
                }
            }
            if (zIsLoggable) {
                LogTime.IsEnabledMessage(jFlutterError);
                str = z;
            }
        } catch (Throwable th) {
            if (Log.isLoggable(str, 2)) {
                LogTime.IsEnabledMessage(jFlutterError);
            }
            throw th;
        }
    }

    private InputStream IsEnabledMessage(URL url, int i, URL url2, Map<String, String> map) throws Exception {
        while (i < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new HttpException("In re-direct loop");
                    }
                } catch (URISyntaxException unused) {
                }
            }
            this.WakelockPlusApiCompanion = this.IsEnabledMessage.FlutterError(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.WakelockPlusApiCompanion.addRequestProperty(entry.getKey(), entry.getValue());
            }
            this.WakelockPlusApiCompanion.setConnectTimeout(this.ToggleMessage);
            this.WakelockPlusApiCompanion.setReadTimeout(this.ToggleMessage);
            this.WakelockPlusApiCompanion.setUseCaches(false);
            this.WakelockPlusApiCompanion.setDoInput(true);
            this.WakelockPlusApiCompanion.setInstanceFollowRedirects(false);
            this.WakelockPlusApiCompanion.connect();
            this.IsEnabledMessageCompanion = Callback.getInputStream(this.WakelockPlusApiCompanion);
            if (this.ColorUtils) {
                return null;
            }
            int responseCode = Callback.getResponseCode(this.WakelockPlusApiCompanion);
            int i2 = responseCode / 100;
            if (i2 == 2) {
                HttpURLConnection httpURLConnection = this.WakelockPlusApiCompanion;
                if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                    this.IsEnabledMessageCompanion = ContentLengthInputStream.ColorUtilsCompanion(Callback.getInputStream(httpURLConnection), httpURLConnection.getContentLength());
                } else {
                    if (Log.isLoggable("HttpUrlFetcher", 3)) {
                        httpURLConnection.getContentEncoding();
                    }
                    this.IsEnabledMessageCompanion = Callback.getInputStream(httpURLConnection);
                }
                return this.IsEnabledMessageCompanion;
            }
            if (i2 != 3) {
                if (responseCode == -1) {
                    throw new HttpException(responseCode);
                }
                throw new HttpException(this.WakelockPlusApiCompanion.getResponseMessage(), responseCode);
            }
            String headerField = this.WakelockPlusApiCompanion.getHeaderField(HttpHeaders.LOCATION);
            if (TextUtils.isEmpty(headerField)) {
                throw new HttpException("Received empty or null redirect url");
            }
            URL url3 = new URL(url, headerField);
            cleanup();
            i++;
            url2 = url;
            url = url3;
        }
        throw new HttpException("Too many (> 5) redirects!");
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cleanup() {
        InputStream inputStream = this.IsEnabledMessageCompanion;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.WakelockPlusApiCompanion;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.WakelockPlusApiCompanion = null;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public Class<InputStream> getDataClass() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }

    static class DefaultHttpUrlConnectionFactory implements HttpUrlConnectionFactory {
        DefaultHttpUrlConnectionFactory() {
        }

        @Override // com.bumptech.glide.load.data.HttpUrlFetcher.HttpUrlConnectionFactory
        public final HttpURLConnection FlutterError(URL url) throws IOException {
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            Callback.openConnection(uRLConnectionOpenConnection);
            return (HttpURLConnection) uRLConnectionOpenConnection;
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        this.ColorUtils = true;
    }
}
