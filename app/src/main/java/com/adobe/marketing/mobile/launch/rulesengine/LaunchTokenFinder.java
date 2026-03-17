package com.adobe.marketing.mobile.launch.rulesengine;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.internal.util.MapExtensionsKt;
import com.adobe.marketing.mobile.rulesengine.TokenFinder;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.TimeUtils;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.security.SecureRandom;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchTokenFinder;", "Lcom/adobe/marketing/mobile/rulesengine/TokenFinder;", "Lcom/adobe/marketing/mobile/Event;", "event", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "<init>", "(Lcom/adobe/marketing/mobile/Event;Lcom/adobe/marketing/mobile/ExtensionApi;)V", "", Constants.KEY, "", "get", "(Ljava/lang/String;)Ljava/lang/Object;", "getValueFromEvent", "getValueFromSharedState", "Lcom/adobe/marketing/mobile/Event;", "getEvent", "()Lcom/adobe/marketing/mobile/Event;", "Lcom/adobe/marketing/mobile/ExtensionApi;", "getExtensionApi", "()Lcom/adobe/marketing/mobile/ExtensionApi;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LaunchTokenFinder implements TokenFinder {
    private static final String EMPTY_STRING = "";
    private static final String KEY_ALL_JSON = "~all_json";
    private static final String KEY_ALL_URL = "~all_url";
    private static final String KEY_CACHEBUST = "~cachebust";
    private static final String KEY_EVENT_SOURCE = "~source";
    private static final String KEY_EVENT_TYPE = "~type";
    private static final String KEY_SDK_VERSION = "~sdkver";
    private static final String KEY_SHARED_STATE = "~state.";
    private static final String KEY_TIMESTAMP_ISO8601 = "~timestampz";
    private static final String KEY_TIMESTAMP_PLATFORM = "~timestampp";
    private static final String KEY_TIMESTAMP_UNIX = "~timestampu";
    private static final String LOG_TAG = "LaunchTokenFinder";
    private static final int RANDOM_INT_BOUNDARY = 100000000;
    private static final String SHARED_STATE_KEY_DELIMITER = "/";
    private final Event event;
    private final ExtensionApi extensionApi;

    public LaunchTokenFinder(Event event, ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(event, "");
        Intrinsics.checkNotNullParameter(extensionApi, "");
        this.event = event;
        this.extensionApi = extensionApi;
    }

    @Override // com.adobe.marketing.mobile.rulesengine.TokenFinder
    public final Object get(String key) {
        Intrinsics.checkNotNullParameter(key, "");
        String string = StringsKt.trim((CharSequence) key).toString();
        switch (string.hashCode()) {
            case -1368656616:
                if (string.equals(KEY_TIMESTAMP_PLATFORM)) {
                    return TimeUtils.getISO8601UTCDateWithMilliseconds$default(null, 1, null);
                }
                break;
            case -1368656611:
                if (string.equals(KEY_TIMESTAMP_UNIX)) {
                    return String.valueOf(TimeUtils.getUnixTimeInSeconds());
                }
                break;
            case -1368656606:
                if (string.equals(KEY_TIMESTAMP_ISO8601)) {
                    return TimeUtils.getISO8601DateNoColon$default(null, 1, null);
                }
                break;
            case -750644441:
                if (string.equals(KEY_SDK_VERSION)) {
                    return MobileCore.extensionVersion();
                }
                break;
            case -740191719:
                if (string.equals(KEY_EVENT_SOURCE)) {
                    return this.event.getSource();
                }
                break;
            case -361051245:
                if (string.equals(KEY_ALL_URL)) {
                    if (this.event.getEventData() != null) {
                        Map<String, Object> eventData = this.event.getEventData();
                        Intrinsics.checkNotNullExpressionValue(eventData, "");
                        return MapExtensionsKt.serializeToQueryString(MapExtensionsKt.flattening$default(eventData, null, false, 1, null));
                    }
                    StringBuilder sb = new StringBuilder("Triggering event ");
                    sb.append(this.event.getUniqueIdentifier());
                    sb.append(" - Event data is null, can not use it to generate an url query string");
                    Log.debug(LaunchRulesEngineConstants.LOG_TAG, LOG_TAG, sb.toString(), new Object[0]);
                    return "";
                }
                break;
            case 0:
                if (string.equals("")) {
                    return null;
                }
                break;
            case 119939256:
                if (string.equals(KEY_EVENT_TYPE)) {
                    return this.event.getType();
                }
                break;
            case 455941560:
                if (string.equals(KEY_CACHEBUST)) {
                    return String.valueOf(new SecureRandom().nextInt(RANDOM_INT_BOUNDARY));
                }
                break;
            case 1691986756:
                if (string.equals(KEY_ALL_JSON)) {
                    if (this.event.getEventData() == null) {
                        StringBuilder sb2 = new StringBuilder("Triggering event ");
                        sb2.append(this.event.getUniqueIdentifier());
                        sb2.append(" - Event data is null, can not use it to generate a json string");
                        Log.debug(LaunchRulesEngineConstants.LOG_TAG, LOG_TAG, sb2.toString(), new Object[0]);
                        return "";
                    }
                    try {
                        return new JSONObject(this.event.getEventData()).toString();
                    } catch (Exception e) {
                        StringBuilder sb3 = new StringBuilder("Triggering event ");
                        sb3.append(this.event.getUniqueIdentifier());
                        sb3.append(" - Failed to generate a json string ");
                        sb3.append(e.getMessage());
                        Log.debug(LaunchRulesEngineConstants.LOG_TAG, LOG_TAG, sb3.toString(), new Object[0]);
                        return "";
                    }
                }
                break;
        }
        return StringsKt.startsWith$default(key, KEY_SHARED_STATE, false, 2, (Object) null) ? getValueFromSharedState(key) : getValueFromEvent(key);
    }

    private final Object getValueFromSharedState(String key) {
        Map<String, Object> value;
        String strSubstring = key.substring(7);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "");
        String str = strSubstring;
        if (StringsKt.isBlank(str) || !StringsKt.contains$default((CharSequence) str, (CharSequence) SHARED_STATE_KEY_DELIMITER, false, 2, (Object) null)) {
            return null;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{SHARED_STATE_KEY_DELIMITER}, false, 0, 6, (Object) null);
        String str2 = (String) listSplit$default.get(0);
        String str3 = (String) listSplit$default.get(1);
        SharedStateResult sharedState = this.extensionApi.getSharedState(str2, this.event, false, SharedStateResolution.ANY);
        Map mapFlattening$default = (sharedState == null || (value = sharedState.getValue()) == null) ? null : MapExtensionsKt.flattening$default(value, null, false, 3, null);
        if (mapFlattening$default == null || mapFlattening$default.isEmpty() || StringsKt.isBlank(str3) || !mapFlattening$default.containsKey(str3)) {
            return null;
        }
        return mapFlattening$default.get(str3);
    }

    private final Object getValueFromEvent(String key) {
        if (this.event.getEventData() == null) {
            return "";
        }
        Map<String, Object> eventData = this.event.getEventData();
        Intrinsics.checkNotNullExpressionValue(eventData, "");
        return MapExtensionsKt.flattening$default(eventData, null, false, 3, null).get(key);
    }

    public final ExtensionApi getExtensionApi() {
        return this.extensionApi;
    }

    public final Event getEvent() {
        return this.event;
    }
}
