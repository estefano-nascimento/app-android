package com.adobe.marketing.mobile.signal.internal;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.Signal;
import com.adobe.marketing.mobile.services.HitQueuing;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.PersistentHitQueue;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.SQLiteUtils;
import com.adobe.marketing.mobile.util.UrlUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0017\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0018\u0010\u000bJ\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001d"}, d2 = {"Lcom/adobe/marketing/mobile/signal/internal/SignalExtension;", "Lcom/adobe/marketing/mobile/Extension;", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "<init>", "(Lcom/adobe/marketing/mobile/ExtensionApi;)V", "Lcom/adobe/marketing/mobile/services/HitQueuing;", "hitQueue", "(Lcom/adobe/marketing/mobile/ExtensionApi;Lcom/adobe/marketing/mobile/services/HitQueuing;)V", "", "deleteDeprecatedV5HitDatabase", "()V", "", "getFriendlyName", "()Ljava/lang/String;", "getName", "getVersion", "Lcom/adobe/marketing/mobile/Event;", "event", "handleConfigurationResponse$signal_phoneRelease", "(Lcom/adobe/marketing/mobile/Event;)V", "handleOpenURL$signal_phoneRelease", "handlePostback$signal_phoneRelease", "handleRulesEngineResponse$signal_phoneRelease", "onRegistered", "", "readyForEvent", "(Lcom/adobe/marketing/mobile/Event;)Z", "shouldIgnore", "Lcom/adobe/marketing/mobile/services/HitQueuing;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SignalExtension extends Extension {
    private static final String CLASS_NAME = "SignalExtension";
    private final HitQueuing hitQueue;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignalExtension(ExtensionApi extensionApi) {
        super(extensionApi);
        Intrinsics.checkNotNullParameter(extensionApi, "");
        this.hitQueue = new PersistentHitQueue(ServiceProvider.getInstance().getDataQueueService().getDataQueue(SignalConstants.EXTENSION_NAME), new SignalHitProcessor());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignalExtension(ExtensionApi extensionApi, HitQueuing hitQueuing) {
        super(extensionApi);
        Intrinsics.checkNotNullParameter(extensionApi, "");
        Intrinsics.checkNotNullParameter(hitQueuing, "");
        this.hitQueue = hitQueuing;
    }

    @Override // com.adobe.marketing.mobile.Extension
    public final void onRegistered() {
        getApi().registerEventListener(EventType.RULES_ENGINE, EventSource.RESPONSE_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.signal.internal.SignalExtension$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                SignalExtension.onRegistered$lambda$0(this.f$0, event);
            }
        });
        getApi().registerEventListener(EventType.CONFIGURATION, EventSource.RESPONSE_CONTENT, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.signal.internal.SignalExtension$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void hear(Event event) {
                SignalExtension.onRegistered$lambda$1(this.f$0, event);
            }
        });
        deleteDeprecatedV5HitDatabase();
    }

    public static final void onRegistered$lambda$0(SignalExtension signalExtension, Event event) {
        Intrinsics.checkNotNullParameter(signalExtension, "");
        Intrinsics.checkNotNullParameter(event, "");
        signalExtension.handleRulesEngineResponse$signal_phoneRelease(event);
    }

    public static final void onRegistered$lambda$1(SignalExtension signalExtension, Event event) {
        Intrinsics.checkNotNullParameter(signalExtension, "");
        Intrinsics.checkNotNullParameter(event, "");
        signalExtension.handleConfigurationResponse$signal_phoneRelease(event);
    }

    private final void deleteDeprecatedV5HitDatabase() {
        SQLiteUtils.deleteDBFromCacheDir(SignalConstants.DEPRECATED_1X_HIT_DATABASE_FILENAME);
    }

    @Override // com.adobe.marketing.mobile.Extension
    public final String getVersion() {
        String strExtensionVersion = Signal.extensionVersion();
        Intrinsics.checkNotNullExpressionValue(strExtensionVersion, "");
        return strExtensionVersion;
    }

    public final void handleConfigurationResponse$signal_phoneRelease(Event event) {
        MobilePrivacyStatus mobilePrivacyStatusFromString;
        Intrinsics.checkNotNullParameter(event, "");
        try {
            mobilePrivacyStatusFromString = MobilePrivacyStatus.fromString(DataReader.getString(event.getEventData(), "global.privacy"));
        } catch (Exception unused) {
            mobilePrivacyStatusFromString = MobilePrivacyStatus.UNKNOWN;
        }
        this.hitQueue.handlePrivacyChange(mobilePrivacyStatusFromString);
        if (mobilePrivacyStatusFromString == MobilePrivacyStatus.OPT_OUT) {
            Log.debug("Signal", CLASS_NAME, "Device has opted-out of tracking. Clearing the Signal queue.", new Object[0]);
        }
    }

    public final void handleRulesEngineResponse$signal_phoneRelease(Event event) {
        Intrinsics.checkNotNullParameter(event, "");
        if (shouldIgnore(event)) {
            return;
        }
        if (EventExtensionsKt.isCollectPii(event) || EventExtensionsKt.isPostback(event)) {
            handlePostback$signal_phoneRelease(event);
        } else if (EventExtensionsKt.isOpenUrl(event)) {
            handleOpenURL$signal_phoneRelease(event);
        }
    }

    @Override // com.adobe.marketing.mobile.Extension
    public final boolean readyForEvent(Event event) {
        Intrinsics.checkNotNullParameter(event, "");
        SharedStateResult sharedState = getApi().getSharedState("com.adobe.module.configuration", event, false, SharedStateResolution.LAST_SET);
        return (sharedState != null ? sharedState.getStatus() : null) == SharedStateStatus.SET;
    }

    public final void handleOpenURL$signal_phoneRelease(Event event) {
        Intrinsics.checkNotNullParameter(event, "");
        String strUrlToOpen = EventExtensionsKt.urlToOpen(event);
        if (strUrlToOpen == null) {
            Log.warning("Signal", CLASS_NAME, "Unable to process OpenURL consequence - no URL was found in EventData.", new Object[0]);
            return;
        }
        StringBuilder sb = new StringBuilder("Opening URL ");
        sb.append(strUrlToOpen);
        sb.append('.');
        Log.debug("Signal", CLASS_NAME, sb.toString(), new Object[0]);
        ServiceProvider.getInstance().getUriService().openUri(strUrlToOpen);
    }

    public final void handlePostback$signal_phoneRelease(Event event) {
        Intrinsics.checkNotNullParameter(event, "");
        String strTemplateUrl = EventExtensionsKt.templateUrl(event);
        if (strTemplateUrl == null) {
            Log.warning("Signal", CLASS_NAME, "Rule consequence Event for Signal doesn't contain url.", new Object[0]);
            return;
        }
        if (!UrlUtils.isValidUrl(strTemplateUrl)) {
            StringBuilder sb = new StringBuilder("Rule consequence Event for Signal will not be processed, url (");
            sb.append(strTemplateUrl);
            sb.append(") is malformed.");
            Log.warning("Signal", CLASS_NAME, sb.toString(), new Object[0]);
            return;
        }
        if (EventExtensionsKt.isCollectPii(event) && !StringsKt.startsWith$default(strTemplateUrl, "https", false, 2, (Object) null)) {
            Log.warning("Signal", CLASS_NAME, "Rule consequence Event for Signal will not be processed, url must be https.", new Object[0]);
        } else {
            String strTemplateBody = EventExtensionsKt.templateBody(event);
            this.hitQueue.queue(new SignalHit(strTemplateUrl, strTemplateBody != null ? strTemplateBody : "", EventExtensionsKt.contentType(event), EventExtensionsKt.timeout(event)).toDataEntity$signal_phoneRelease());
        }
    }

    private final boolean shouldIgnore(Event event) {
        Map<String, Object> value;
        Object string;
        SharedStateResult sharedState = getApi().getSharedState("com.adobe.module.configuration", event, false, SharedStateResolution.ANY);
        if (sharedState == null || (value = sharedState.getValue()) == null) {
            return true;
        }
        try {
            string = DataReader.getString(value, "global.privacy");
        } catch (Exception unused) {
            string = MobilePrivacyStatus.UNKNOWN;
        }
        return MobilePrivacyStatus.OPT_OUT == string;
    }

    @Override // com.adobe.marketing.mobile.Extension
    public final String getName() {
        return SignalConstants.EXTENSION_NAME;
    }

    @Override // com.adobe.marketing.mobile.Extension
    public final String getFriendlyName() {
        return "Signal";
    }
}
