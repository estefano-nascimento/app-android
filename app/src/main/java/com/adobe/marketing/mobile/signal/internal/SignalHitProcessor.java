package com.adobe.marketing.mobile.signal.internal;

import com.adobe.marketing.mobile.services.DataEntity;
import com.adobe.marketing.mobile.services.HitProcessing;
import com.adobe.marketing.mobile.services.HitProcessingResult;
import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NetworkCallback;
import com.adobe.marketing.mobile.services.NetworkRequest;
import com.adobe.marketing.mobile.services.Networking;
import com.adobe.marketing.mobile.services.ServiceProvider;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014"}, d2 = {"Lcom/adobe/marketing/mobile/signal/internal/SignalHitProcessor;", "Lcom/adobe/marketing/mobile/services/HitProcessing;", "<init>", "()V", "Lcom/adobe/marketing/mobile/services/Networking;", "networkService", "(Lcom/adobe/marketing/mobile/services/Networking;)V", "Lcom/adobe/marketing/mobile/services/DataEntity;", "entity", "Lcom/adobe/marketing/mobile/services/NetworkRequest;", "buildNetworkRequest", "(Lcom/adobe/marketing/mobile/services/DataEntity;)Lcom/adobe/marketing/mobile/services/NetworkRequest;", "Lcom/adobe/marketing/mobile/services/HitProcessingResult;", "processingResult", "", "processHit", "(Lcom/adobe/marketing/mobile/services/DataEntity;Lcom/adobe/marketing/mobile/services/HitProcessingResult;)V", "", "retryInterval", "(Lcom/adobe/marketing/mobile/services/DataEntity;)I", "Lcom/adobe/marketing/mobile/services/Networking;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SignalHitProcessor implements HitProcessing {
    private static final String CLASS_NAME = "SignalHitProcessor";
    private static final int HIT_QUEUE_RETRY_TIME_SECONDS = 30;
    private final Networking networkService;

    public SignalHitProcessor() {
        Networking networkService = ServiceProvider.getInstance().getNetworkService();
        Intrinsics.checkNotNullExpressionValue(networkService, "");
        this.networkService = networkService;
    }

    public SignalHitProcessor(Networking networking) {
        Intrinsics.checkNotNullParameter(networking, "");
        this.networkService = networking;
    }

    @Override // com.adobe.marketing.mobile.services.HitProcessing
    public final void processHit(DataEntity entity, final HitProcessingResult processingResult) {
        Intrinsics.checkNotNullParameter(entity, "");
        Intrinsics.checkNotNullParameter(processingResult, "");
        final NetworkRequest networkRequestBuildNetworkRequest = buildNetworkRequest(entity);
        if (networkRequestBuildNetworkRequest == null) {
            StringBuilder sb = new StringBuilder("Drop this data entity as it's not able to convert it to a valid Signal request: ");
            sb.append(entity.getData());
            Log.warning("Signal", CLASS_NAME, sb.toString(), new Object[0]);
            processingResult.complete(true);
            return;
        }
        this.networkService.connectAsync(networkRequestBuildNetworkRequest, new NetworkCallback() { // from class: com.adobe.marketing.mobile.signal.internal.SignalHitProcessor$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.services.NetworkCallback
            public final void call(HttpConnecting httpConnecting) {
                SignalHitProcessor.processHit$lambda$2(processingResult, networkRequestBuildNetworkRequest, httpConnecting);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processHit$lambda$2(HitProcessingResult hitProcessingResult, NetworkRequest networkRequest, HttpConnecting httpConnecting) {
        Intrinsics.checkNotNullParameter(hitProcessingResult, "");
        Intrinsics.checkNotNullParameter(networkRequest, "");
        if (httpConnecting == null) {
            Log.debug("Signal", CLASS_NAME, "Network request returned null connection. Will retry request later.", new Object[0]);
            hitProcessingResult.complete(false);
            return;
        }
        int responseCode = httpConnecting.getResponseCode();
        if (ArraysKt.contains(SignalConstants.INSTANCE.getHTTP_SUCCESS_CODES(), responseCode)) {
            StringBuilder sb = new StringBuilder("Signal request (");
            sb.append(networkRequest.getUrl());
            sb.append(") successfully sent.");
            Log.debug("Signal", CLASS_NAME, sb.toString(), new Object[0]);
            hitProcessingResult.complete(true);
        } else if (ArraysKt.contains(SignalConstants.INSTANCE.getRECOVERABLE_ERROR_CODES(), responseCode)) {
            StringBuilder sb2 = new StringBuilder("Signal request failed with recoverable error (");
            sb2.append(responseCode);
            sb2.append(").Will retry sending the request (");
            sb2.append(networkRequest.getUrl());
            sb2.append(") later.");
            Log.debug("Signal", CLASS_NAME, sb2.toString(), new Object[0]);
            hitProcessingResult.complete(false);
        } else {
            StringBuilder sb3 = new StringBuilder("Signal request (");
            sb3.append(networkRequest.getUrl());
            sb3.append(") failed with unrecoverable error (");
            sb3.append(responseCode);
            sb3.append(").");
            Log.warning("Signal", CLASS_NAME, sb3.toString(), new Object[0]);
            hitProcessingResult.complete(true);
        }
        Unit unit = Unit.INSTANCE;
        httpConnecting.close();
    }

    private final NetworkRequest buildNetworkRequest(DataEntity entity) {
        Map mapMapOf;
        SignalHit signalHitFrom$signal_phoneRelease = SignalHit.INSTANCE.from$signal_phoneRelease(entity);
        if (signalHitFrom$signal_phoneRelease.getUrl().length() == 0) {
            Log.warning("Signal", CLASS_NAME, "Failed to build Signal request (URL is null).", new Object[0]);
            return null;
        }
        int iTimeout$signal_phoneRelease = signalHitFrom$signal_phoneRelease.timeout$signal_phoneRelease(0);
        if (iTimeout$signal_phoneRelease <= 0) {
            iTimeout$signal_phoneRelease = 2;
        }
        int i = iTimeout$signal_phoneRelease;
        String body = signalHitFrom$signal_phoneRelease.getBody();
        HttpMethod httpMethod = body.length() == 0 ? HttpMethod.GET : HttpMethod.POST;
        String contentType = signalHitFrom$signal_phoneRelease.getContentType();
        if (contentType.length() == 0) {
            mapMapOf = MapsKt.emptyMap();
        } else {
            mapMapOf = MapsKt.mapOf(TuplesKt.to("Content-Type", contentType));
        }
        String url = signalHitFrom$signal_phoneRelease.getUrl();
        byte[] bytes = body.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        return new NetworkRequest(url, httpMethod, bytes, mapMapOf, i, i);
    }

    @Override // com.adobe.marketing.mobile.services.HitProcessing
    public final int retryInterval(DataEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "");
        return 30;
    }
}
