package com.tencent.could.component.common.ai.net;

import android.text.TextUtils;
import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import com.google.common.net.HttpHeaders;
import com.tencent.cloud.ai.network.helper.AiOkHttpHelper;
import com.tencent.cloud.ai.network.helper.NetworkLogger;
import com.tencent.cloud.ai.network.okhttp3.Dns;
import com.tencent.cloud.ai.network.okhttp3.Interceptor;
import com.tencent.cloud.ai.network.okhttp3.MediaType;
import com.tencent.cloud.ai.network.okhttp3.OkHttpClient;
import com.tencent.cloud.ai.network.okhttp3.Request;
import com.tencent.cloud.ai.network.okhttp3.RequestBody;
import com.tencent.cloud.ai.network.okhttp3.Response;
import com.tencent.cloud.ai.network.okhttp3.internal.c;
import com.tencent.cloud.ai.network.okhttp3.p;
import com.tencent.cloud.ai.network.okhttp3.r;
import com.tencent.could.component.common.ai.eventreport.entry.NetWorkParam;
import com.tencent.could.component.common.ai.utils.GZipUtils;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
public class OkHttpRequest extends JsonHttpRequest {
    public static volatile int currentConnectTimeout = 15000;
    public static volatile int currentTimeout = 30000;

    /* JADX INFO: renamed from: com.tencent.could.component.common.ai.net.OkHttpRequest$1 */
    public class AnonymousClass1 implements Dns {
        public final /* synthetic */ String[] a;

        public AnonymousClass1(OkHttpRequest okHttpRequest, String[] strArr) {
            strArr = strArr;
        }

        @Override // com.tencent.cloud.ai.network.okhttp3.Dns
        public List<InetAddress> lookup(String str) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str2 : strArr) {
                try {
                    arrayList.add(InetAddress.getByName(str2));
                } catch (UnknownHostException e) {
                    TxNetWorkHelper txNetWorkHelper = TxNetWorkHelper.getInstance();
                    StringBuilder sb = new StringBuilder("UnknownHostException ");
                    sb.append(e.getLocalizedMessage());
                    txNetWorkHelper.logError("OkHttpRequest", sb.toString());
                }
            }
            return arrayList.size() != 0 ? arrayList : Dns.ColorUtilsCompanion.lookup(str);
        }
    }

    public class TimeoutInterceptor implements Interceptor {
        public TimeoutInterceptor() {
        }

        @Override // com.tencent.cloud.ai.network.okhttp3.Interceptor
        public Response intercept(Interceptor.Chain chain) {
            Request requestIsEnabledMessage = chain.IsEnabledMessage();
            if (OkHttpRequest.this.b == null) {
                NetworkLogger.ColorUtils("AiOkHttpHelper", "netWorkParam is null!", AiOkHttpHelper.IsEnabledMessageCompanion().ColorUtilsCompanion);
                return chain.IsEnabledMessage(requestIsEnabledMessage);
            }
            int i = OkHttpRequest.currentConnectTimeout;
            int i2 = OkHttpRequest.currentTimeout;
            Interceptor.Chain chainColorUtilsCompanion = chain.IsEnabledMessageCompanion(OkHttpRequest.currentConnectTimeout, TimeUnit.MILLISECONDS).FlutterError(OkHttpRequest.currentTimeout, TimeUnit.MILLISECONDS).ColorUtilsCompanion(OkHttpRequest.currentTimeout, TimeUnit.MILLISECONDS);
            TxNetWorkHelper txNetWorkHelper = TxNetWorkHelper.getInstance();
            StringBuilder sb = new StringBuilder("ConnectTimeout:");
            sb.append(chainColorUtilsCompanion.IsEnabledMessageCompanion());
            txNetWorkHelper.logDebug("OkHttpRequest", sb.toString());
            TxNetWorkHelper txNetWorkHelper2 = TxNetWorkHelper.getInstance();
            StringBuilder sb2 = new StringBuilder("WriteTimeout:");
            sb2.append(chainColorUtilsCompanion.ColorUtils());
            txNetWorkHelper2.logDebug("OkHttpRequest", sb2.toString());
            TxNetWorkHelper txNetWorkHelper3 = TxNetWorkHelper.getInstance();
            StringBuilder sb3 = new StringBuilder("ReadTimeout:");
            sb3.append(chainColorUtilsCompanion.FlutterError());
            txNetWorkHelper3.logDebug("OkHttpRequest", sb3.toString());
            return chainColorUtilsCompanion.IsEnabledMessage(requestIsEnabledMessage);
        }
    }

    public final Request a(String str, RequestBody requestBody) {
        Request.Builder builder = new Request.Builder();
        if (str == null) {
            throw new NullPointerException("url == null");
        }
        if (str.regionMatches(true, 0, "ws:", 0, 3)) {
            StringBuilder sb = new StringBuilder("http:");
            sb.append(str.substring(3));
            str = sb.toString();
        } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
            StringBuilder sb2 = new StringBuilder("https:");
            sb2.append(str.substring(4));
            str = sb2.toString();
        }
        builder.FlutterError = new p.a().FlutterError(null, str).ColorUtilsCompanion();
        HashMap<String, String> requestHeaders = this.b.getRequestHeaders();
        if (requestHeaders != null) {
            for (Map.Entry<String, String> entry : requestHeaders.entrySet()) {
                builder = builder.ColorUtilsCompanion(entry.getKey(), entry.getValue());
            }
        }
        if (this.b.isGzip()) {
            builder.ColorUtilsCompanion(HttpHeaders.CONTENT_ENCODING, "gzip");
            builder.ColorUtilsCompanion(HttpHeaders.ACCEPT_ENCODING, "gzip");
        }
        if (requestBody != null) {
            builder.FlutterError("POST", requestBody);
        }
        if (builder.FlutterError != null) {
            return new Request(builder);
        }
        throw new IllegalStateException("url == null");
    }

    @Override // com.tencent.could.component.common.ai.net.JsonHttpRequest, com.tencent.could.component.common.ai.net.IHttpRequest
    public void execute() {
        Request requestA;
        OkHttpClient okHttpClient;
        NetWorkParam netWorkParam = this.b;
        if (netWorkParam == null) {
            TxNetWorkHelper.getInstance().logError("OkHttpRequest", "netWorkParam is null!");
            return;
        }
        String url = netWorkParam.getUrl();
        if (this.c && !TextUtils.isEmpty(this.b.getDeputyUrl())) {
            TxNetWorkHelper.getInstance().logError("OkHttpRequest", "use DeputyUrl");
            url = this.b.getDeputyUrl();
        }
        if (HttpMethod.GET == this.b.getHttpMethod()) {
            requestA = a(url, (RequestBody) null);
        } else {
            requestA = a(url, this.b.isGzip() ? RequestBody.ColorUtils(MediaType.FlutterError("application/json"), GZipUtils.compress(this.b.getRequestData())) : RequestBody.ColorUtilsCompanion(MediaType.FlutterError("application/json"), this.b.getRequestData()));
        }
        currentConnectTimeout = this.b.getConnectTimeOut();
        currentTimeout = this.b.getTimeOutTimes();
        OkHttpClient okHttpClient2 = AiOkHttpHelper.IsEnabledMessageCompanion().IsEnabledMessage;
        if (okHttpClient2 == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            builder.ColorUtilsCompanion = c.IsEnabledMessage(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, this.b.getConnectTimeOut(), TimeUnit.MILLISECONDS);
            builder.IsEnabledMessage = c.IsEnabledMessage(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, this.b.getTimeOutTimes(), TimeUnit.MILLISECONDS);
            builder.ICustomTabsServiceDefault = c.IsEnabledMessage(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, this.b.getTimeOutTimes(), TimeUnit.MILLISECONDS);
            builder.IEngagementSignalsCallback = c.IsEnabledMessage(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, this.b.getTimeOutTimes(), TimeUnit.MILLISECONDS);
            builder.WakelockPlusApiCodec.add(new TimeoutInterceptor());
            String[] connectIps = this.b.getConnectIps();
            if (connectIps == null || connectIps.length == 0) {
                okHttpClient = new OkHttpClient(builder);
            } else {
                builder.ToggleMessageCompanion = new Dns(this) { // from class: com.tencent.could.component.common.ai.net.OkHttpRequest.1
                    public final /* synthetic */ String[] a;

                    public AnonymousClass1(OkHttpRequest this, String[] connectIps2) {
                        strArr = connectIps2;
                    }

                    @Override // com.tencent.cloud.ai.network.okhttp3.Dns
                    public List<InetAddress> lookup(String str) {
                        ArrayList arrayList = new ArrayList(strArr.length);
                        for (String str2 : strArr) {
                            try {
                                arrayList.add(InetAddress.getByName(str2));
                            } catch (UnknownHostException e) {
                                TxNetWorkHelper txNetWorkHelper = TxNetWorkHelper.getInstance();
                                StringBuilder sb = new StringBuilder("UnknownHostException ");
                                sb.append(e.getLocalizedMessage());
                                txNetWorkHelper.logError("OkHttpRequest", sb.toString());
                            }
                        }
                        return arrayList.size() != 0 ? arrayList : Dns.ColorUtilsCompanion.lookup(str);
                    }
                };
                okHttpClient = new OkHttpClient(builder);
            }
            okHttpClient2 = okHttpClient;
            AiOkHttpHelper.IsEnabledMessageCompanion().IsEnabledMessage = okHttpClient2;
        }
        try {
            Response responseFlutterError = r.ColorUtils(okHttpClient2, requestA, false).FlutterError();
            int i = responseFlutterError.ColorUtilsCompanion;
            if (i != 200) {
                StringBuilder sb = new StringBuilder("responseCode error: ");
                sb.append(i);
                throw new RuntimeException(sb.toString());
            }
            if (responseFlutterError.ToggleMessageCompanion == null) {
                throw new RuntimeException("response.body is null!");
            }
            if (this.a != null) {
                String strColorUtils = responseFlutterError.Messages_gKt.ColorUtils(HttpHeaders.CONTENT_ENCODING);
                if ("gzip".equals(strColorUtils != null ? strColorUtils : null)) {
                    this.a.onSuccess(GZipUtils.uncompressToString(responseFlutterError.ToggleMessageCompanion.IsEnabledMessageCompanion()));
                } else {
                    this.a.onSuccess(responseFlutterError.ToggleMessageCompanion.ColorUtilsCompanion());
                }
            } else {
                TxNetWorkHelper.getInstance().logError("OkHttpRequest", "callBackListener is null!");
            }
            responseFlutterError.close();
        } catch (IOException e) {
            StringBuilder sb2 = new StringBuilder("realExecute error: ");
            sb2.append(e.getLocalizedMessage());
            throw new RuntimeException(sb2.toString());
        }
    }
}
