package com.adobe.marketing.mobile.internal.eventhub.history;

import com.adobe.marketing.mobile.EventHistoryRequest;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\u001a\u001d\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\"\u0018\u0010\u0007\u001a\u00020\u0001*\u00020\u00008CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/EventHistoryRequest;", "", "latestEventOccurrence", "adjustedFromDate", "(Lcom/adobe/marketing/mobile/EventHistoryRequest;Ljava/lang/Long;)J", "getAdjustedToDate", "(Lcom/adobe/marketing/mobile/EventHistoryRequest;)J", "adjustedToDate"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class AndroidEventHistoryKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final long getAdjustedToDate(EventHistoryRequest eventHistoryRequest) {
        return eventHistoryRequest.getToDate() == 0 ? System.currentTimeMillis() : eventHistoryRequest.getToDate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long adjustedFromDate(EventHistoryRequest eventHistoryRequest, Long l) {
        if (l == null) {
            return eventHistoryRequest.getFromDate();
        }
        return Math.max(l.longValue(), eventHistoryRequest.getFromDate());
    }
}
