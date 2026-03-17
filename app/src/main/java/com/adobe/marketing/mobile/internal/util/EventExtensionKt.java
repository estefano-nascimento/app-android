package com.adobe.marketing.mobile.internal.util;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventHistoryRequest;
import com.google.firebase.messaging.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/Event;", "", Constants.MessagePayloadKeys.FROM, "to", "Lcom/adobe/marketing/mobile/EventHistoryRequest;", "toEventHistoryRequest", "(Lcom/adobe/marketing/mobile/Event;JJ)Lcom/adobe/marketing/mobile/EventHistoryRequest;"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class EventExtensionKt {
    public static /* synthetic */ EventHistoryRequest toEventHistoryRequest$default(Event event, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        if ((i & 2) != 0) {
            j2 = 0;
        }
        return toEventHistoryRequest(event, j, j2);
    }

    public static final EventHistoryRequest toEventHistoryRequest(Event event, long j, long j2) {
        Map mapEmptyMap;
        Map map;
        Intrinsics.checkNotNullParameter(event, "");
        Map<String, Object> eventData = event.getEventData();
        if (eventData == null || (mapEmptyMap = MapExtensionsKt.flattening$default(eventData, null, false, 3, null)) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        if (event.getMask() != null) {
            String[] mask = event.getMask();
            Intrinsics.checkNotNullExpressionValue(mask, "");
            Set set = ArraysKt.toSet(mask);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                if (set.contains(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            map = linkedHashMap;
        } else {
            map = mapEmptyMap;
        }
        return new EventHistoryRequest(map, j, j2);
    }
}
