package com.adobe.marketing.mobile.internal.eventhub.history;

import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventHistoryRequest;
import com.adobe.marketing.mobile.EventHistoryResult;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u00020\b2\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00022\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&¢\u0006\u0004\b\t\u0010\nJ;\u0010\u000e\u001a\u00020\b2\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00020\u0005H&¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005H&¢\u0006\u0004\b\u0012\u0010\u0013"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/history/EventHistory;", "", "", "Lcom/adobe/marketing/mobile/EventHistoryRequest;", "eventHistoryRequests", "Lcom/adobe/marketing/mobile/AdobeCallbackWithError;", "", "callback", "", "deleteEvents", "([Lcom/adobe/marketing/mobile/EventHistoryRequest;Lcom/adobe/marketing/mobile/AdobeCallbackWithError;)V", "", "enforceOrder", "Lcom/adobe/marketing/mobile/EventHistoryResult;", "getEvents", "([Lcom/adobe/marketing/mobile/EventHistoryRequest;ZLcom/adobe/marketing/mobile/AdobeCallbackWithError;)V", "Lcom/adobe/marketing/mobile/Event;", "event", "recordEvent", "(Lcom/adobe/marketing/mobile/Event;Lcom/adobe/marketing/mobile/AdobeCallbackWithError;)V"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface EventHistory {
    void deleteEvents(EventHistoryRequest[] eventHistoryRequests, AdobeCallbackWithError<Integer> callback);

    void getEvents(EventHistoryRequest[] eventHistoryRequests, boolean enforceOrder, AdobeCallbackWithError<EventHistoryResult[]> callback);

    void recordEvent(Event event, AdobeCallbackWithError<Boolean> callback);
}
