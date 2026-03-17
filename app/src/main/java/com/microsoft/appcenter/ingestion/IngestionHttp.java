package com.microsoft.appcenter.ingestion;

import android.content.Context;
import com.microsoft.appcenter.http.DefaultHttpClient;
import com.microsoft.appcenter.http.HttpClient;
import com.microsoft.appcenter.http.HttpClientNetworkStateHandler;
import com.microsoft.appcenter.http.HttpClientRetryer;
import com.microsoft.appcenter.http.HttpUtils;
import com.microsoft.appcenter.http.ServiceCall;
import com.microsoft.appcenter.http.ServiceCallback;
import com.microsoft.appcenter.ingestion.models.LogContainer;
import com.microsoft.appcenter.ingestion.models.json.LogSerializer;
import com.microsoft.appcenter.utils.AppCenterLog;
import com.microsoft.appcenter.utils.NetworkStateHelper;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;

/* JADX INFO: loaded from: classes10.dex */
public class IngestionHttp implements Ingestion {
    private final HttpClient ColorUtilsCompanion;
    private final LogSerializer FlutterError;
    private String IsEnabledMessageCompanion = "https://in.appcenter.ms";

    public IngestionHttp(Context context, LogSerializer logSerializer) {
        this.FlutterError = logSerializer;
        this.ColorUtilsCompanion = new HttpClientNetworkStateHandler(new HttpClientRetryer(new DefaultHttpClient()), NetworkStateHelper.ColorUtils(context));
    }

    @Override // com.microsoft.appcenter.ingestion.Ingestion
    public final ServiceCall IsEnabledMessageCompanion(String str, UUID uuid, LogContainer logContainer, ServiceCallback serviceCallback) throws IllegalArgumentException {
        HashMap map = new HashMap();
        map.put("Install-ID", uuid.toString());
        map.put("App-Secret", str);
        IngestionCallTemplate ingestionCallTemplate = new IngestionCallTemplate(this.FlutterError, logContainer);
        HttpClient httpClient = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder();
        sb.append(this.IsEnabledMessageCompanion);
        sb.append("/logs?api-version=1.0.0");
        return httpClient.IsEnabledMessage(sb.toString(), "POST", map, ingestionCallTemplate, serviceCallback);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.ColorUtilsCompanion.close();
    }

    @Override // com.microsoft.appcenter.ingestion.Ingestion
    public final void ColorUtilsCompanion() {
        this.ColorUtilsCompanion.FlutterError();
    }

    static class IngestionCallTemplate implements HttpClient.CallTemplate {
        private final LogContainer FlutterError;
        private final LogSerializer IsEnabledMessageCompanion;

        IngestionCallTemplate(LogSerializer logSerializer, LogContainer logContainer) {
            this.IsEnabledMessageCompanion = logSerializer;
            this.FlutterError = logContainer;
        }

        @Override // com.microsoft.appcenter.http.HttpClient.CallTemplate
        public final String FlutterError() throws JSONException {
            return this.IsEnabledMessageCompanion.serializeContainer(this.FlutterError);
        }

        @Override // com.microsoft.appcenter.http.HttpClient.CallTemplate
        public final void ColorUtils(URL url, Map<String, String> map) {
            if (AppCenterLog.ColorUtils() <= 2) {
                AppCenterLog.WakelockPlusApiCompanion();
                HashMap map2 = new HashMap(map);
                String str = (String) map2.get("App-Secret");
                if (str != null) {
                    map2.put("App-Secret", HttpUtils.FlutterError(str));
                }
                AppCenterLog.WakelockPlusApiCompanion();
            }
        }
    }

    @Override // com.microsoft.appcenter.ingestion.Ingestion
    public final void ColorUtilsCompanion(String str) {
        this.IsEnabledMessageCompanion = str;
    }
}
