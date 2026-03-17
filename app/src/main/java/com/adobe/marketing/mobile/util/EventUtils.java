package com.adobe.marketing.mobile.util;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\b\"\u0014\u0010\u0001\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0002\"\u0014\u0010\u0004\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0004\u0010\u0002\"(\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006*\u00020\u00058CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\u0017\u0010\r\u001a\u0004\u0018\u00010\u0000*\u00020\u00058G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u0000*\u00020\u00058G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f"}, d2 = {"", "KEY_DEBUG_EVENT_SOURCE", "Ljava/lang/String;", "KEY_DEBUG_EVENT_TYPE", "KEY_EVENT_DATA_DEBUG", "Lcom/adobe/marketing/mobile/Event;", "", "", "getDebugEventData", "(Lcom/adobe/marketing/mobile/Event;)Ljava/util/Map;", "debugEventData", "getDebugEventSource", "(Lcom/adobe/marketing/mobile/Event;)Ljava/lang/String;", "debugEventSource", "getDebugEventType", "debugEventType"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class EventUtils {
    private static final String KEY_DEBUG_EVENT_SOURCE = "eventSource";
    private static final String KEY_DEBUG_EVENT_TYPE = "eventType";
    private static final String KEY_EVENT_DATA_DEBUG = "debug";

    public static final String getDebugEventType(Event event) {
        Intrinsics.checkNotNullParameter(event, "");
        Map<String, Object> debugEventData = getDebugEventData(event);
        Object obj = debugEventData != null ? debugEventData.get("eventType") : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static final String getDebugEventSource(Event event) {
        Intrinsics.checkNotNullParameter(event, "");
        Map<String, Object> debugEventData = getDebugEventData(event);
        Object obj = debugEventData != null ? debugEventData.get("eventSource") : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    private static final Map<String, Object> getDebugEventData(Event event) {
        Map<String, Object> mapOptTypedMap;
        if (!Intrinsics.areEqual(event.getType(), EventType.SYSTEM) || !Intrinsics.areEqual(event.getSource(), EventSource.DEBUG) || event.getEventData() == null || (mapOptTypedMap = DataReader.optTypedMap(Object.class, event.getEventData(), KEY_EVENT_DATA_DEBUG, null)) == null) {
            return null;
        }
        return mapOptTypedMap;
    }
}
