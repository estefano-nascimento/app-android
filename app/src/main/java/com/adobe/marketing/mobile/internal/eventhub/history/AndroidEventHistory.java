package com.adobe.marketing.mobile.internal.eventhub.history;

import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventHistoryRequest;
import com.adobe.marketing.mobile.EventHistoryResult;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.internal.util.MapUtilsKt;
import com.adobe.marketing.mobile.services.Log;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 %2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00042\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ;\u0010\u0010\u001a\u00020\n2\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00040\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J5\u0010\u0016\u001a\u00020\n\"\u0004\b\u0000\u0010\u00122\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00072\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001f\u0010$\u001a\u0006*\u00020\u001f0\u001f8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/history/AndroidEventHistory;", "Lcom/adobe/marketing/mobile/internal/eventhub/history/EventHistory;", "<init>", "()V", "", "Lcom/adobe/marketing/mobile/EventHistoryRequest;", "eventHistoryRequests", "Lcom/adobe/marketing/mobile/AdobeCallbackWithError;", "", "callback", "", "deleteEvents", "([Lcom/adobe/marketing/mobile/EventHistoryRequest;Lcom/adobe/marketing/mobile/AdobeCallbackWithError;)V", "", "enforceOrder", "Lcom/adobe/marketing/mobile/EventHistoryResult;", "getEvents", "([Lcom/adobe/marketing/mobile/EventHistoryRequest;ZLcom/adobe/marketing/mobile/AdobeCallbackWithError;)V", "T", "handler", "value", "dbError", "notifyHandler", "(Lcom/adobe/marketing/mobile/AdobeCallbackWithError;Ljava/lang/Object;Z)V", "Lcom/adobe/marketing/mobile/Event;", "event", "recordEvent", "(Lcom/adobe/marketing/mobile/Event;Lcom/adobe/marketing/mobile/AdobeCallbackWithError;)V", "Lcom/adobe/marketing/mobile/internal/eventhub/history/AndroidEventHistoryDatabase;", "androidEventHistoryDatabase", "Lcom/adobe/marketing/mobile/internal/eventhub/history/AndroidEventHistoryDatabase;", "Ljava/util/concurrent/ExecutorService;", "executor$delegate", "Lkotlin/Lazy;", "getExecutor", "()Ljava/util/concurrent/ExecutorService;", "executor", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AndroidEventHistory implements EventHistory {
    private static final String LOG_TAG = "AndroidEventHistory";
    private final AndroidEventHistoryDatabase androidEventHistoryDatabase = new AndroidEventHistoryDatabase();

    /* JADX INFO: renamed from: executor$delegate, reason: from kotlin metadata */
    private final Lazy executor = LazyKt.lazy(new Function0<ExecutorService>() { // from class: com.adobe.marketing.mobile.internal.eventhub.history.AndroidEventHistory$executor$2
        @Override // kotlin.jvm.functions.Function0
        public final ExecutorService invoke() {
            return Executors.newSingleThreadExecutor();
        }
    });

    private final ExecutorService getExecutor() {
        return (ExecutorService) this.executor.getValue();
    }

    @Override // com.adobe.marketing.mobile.internal.eventhub.history.EventHistory
    public final void recordEvent(final Event event, final AdobeCallbackWithError<Boolean> callback) {
        Intrinsics.checkNotNullParameter(event, "");
        getExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.history.AndroidEventHistory$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AndroidEventHistory.recordEvent$lambda$0(event, this, callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void recordEvent$lambda$0(Event event, AndroidEventHistory androidEventHistory, AdobeCallbackWithError adobeCallbackWithError) {
        Intrinsics.checkNotNullParameter(event, "");
        Intrinsics.checkNotNullParameter(androidEventHistory, "");
        long jConvertMapToFnv1aHash = MapUtilsKt.convertMapToFnv1aHash(event.getEventData(), event.getMask());
        StringBuilder sb = new StringBuilder("%s hash(");
        sb.append(jConvertMapToFnv1aHash);
        sb.append(") for Event(");
        sb.append(event.getUniqueIdentifier());
        sb.append(')');
        String string = sb.toString();
        Object[] objArr = new Object[1];
        objArr[0] = jConvertMapToFnv1aHash == 0 ? "Not Recording" : "Recording";
        Log.debug(CoreConstants.LOG_TAG, LOG_TAG, string, objArr);
        boolean zInsert = jConvertMapToFnv1aHash != 0 ? androidEventHistory.androidEventHistoryDatabase.insert(jConvertMapToFnv1aHash, event.getTimestamp()) : false;
        androidEventHistory.notifyHandler(adobeCallbackWithError, Boolean.valueOf(zInsert), !zInsert);
    }

    @Override // com.adobe.marketing.mobile.internal.eventhub.history.EventHistory
    public final void getEvents(final EventHistoryRequest[] eventHistoryRequests, final boolean enforceOrder, final AdobeCallbackWithError<EventHistoryResult[]> callback) {
        Intrinsics.checkNotNullParameter(eventHistoryRequests, "");
        Intrinsics.checkNotNullParameter(callback, "");
        getExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.history.AndroidEventHistory$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AndroidEventHistory.getEvents$lambda$2(eventHistoryRequests, this, callback, enforceOrder);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getEvents$lambda$2(EventHistoryRequest[] eventHistoryRequestArr, AndroidEventHistory androidEventHistory, AdobeCallbackWithError adobeCallbackWithError, boolean z) {
        Intrinsics.checkNotNullParameter(eventHistoryRequestArr, "");
        Intrinsics.checkNotNullParameter(androidEventHistory, "");
        Intrinsics.checkNotNullParameter(adobeCallbackWithError, "");
        ArrayList arrayList = new ArrayList();
        Long l = null;
        boolean z2 = false;
        int i = 0;
        for (EventHistoryRequest eventHistoryRequest : eventHistoryRequestArr) {
            i++;
            long maskAsDecimalHash = eventHistoryRequest.getMaskAsDecimalHash();
            long jAdjustedFromDate = z ? AndroidEventHistoryKt.adjustedFromDate(eventHistoryRequest, l) : eventHistoryRequest.getFromDate();
            EventHistoryResult eventHistoryResultQuery = androidEventHistory.androidEventHistoryDatabase.query(maskAsDecimalHash, jAdjustedFromDate, AndroidEventHistoryKt.getAdjustedToDate(eventHistoryRequest));
            Object[] objArr = new Object[8];
            objArr[0] = Integer.valueOf(eventHistoryRequestArr.hashCode());
            objArr[1] = Integer.valueOf(i);
            objArr[2] = Integer.valueOf(eventHistoryRequestArr.length);
            objArr[3] = Long.valueOf(maskAsDecimalHash);
            objArr[4] = Long.valueOf(jAdjustedFromDate);
            objArr[5] = Long.valueOf(AndroidEventHistoryKt.getAdjustedToDate(eventHistoryRequest));
            objArr[6] = z ? "true" : "false";
            objArr[7] = Integer.valueOf(eventHistoryResultQuery.count);
            Log.trace(CoreConstants.LOG_TAG, LOG_TAG, "EventHistoryRequest[%d] - (%d of %d) for hash(%d) from %d to %d with enforceOrder (%s) returned %d events", objArr);
            if (z) {
                if (eventHistoryResultQuery.count == -1) {
                    z2 = true;
                }
                l = eventHistoryResultQuery.oldestOccurrence;
            }
            arrayList.add(eventHistoryResultQuery);
        }
        androidEventHistory.notifyHandler(adobeCallbackWithError, arrayList.toArray(new EventHistoryResult[0]), z2);
    }

    @Override // com.adobe.marketing.mobile.internal.eventhub.history.EventHistory
    public final void deleteEvents(final EventHistoryRequest[] eventHistoryRequests, final AdobeCallbackWithError<Integer> callback) {
        Intrinsics.checkNotNullParameter(eventHistoryRequests, "");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        getExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.history.AndroidEventHistory$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AndroidEventHistory.deleteEvents$lambda$4(eventHistoryRequests, this, callback, booleanRef);
            }
        });
    }

    private final <T> void notifyHandler(AdobeCallbackWithError<T> handler, T value, boolean dbError) {
        try {
            if (dbError) {
                if (handler != null) {
                    handler.fail(AdobeError.DATABASE_ERROR);
                }
            } else if (handler != null) {
                handler.call(value);
            }
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("Exception executing event history AdobeCallbackWithError ");
            sb.append(e);
            Log.debug(CoreConstants.LOG_TAG, LOG_TAG, sb.toString(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deleteEvents$lambda$4(EventHistoryRequest[] eventHistoryRequestArr, AndroidEventHistory androidEventHistory, AdobeCallbackWithError adobeCallbackWithError, Ref.BooleanRef booleanRef) {
        Intrinsics.checkNotNullParameter(eventHistoryRequestArr, "");
        Intrinsics.checkNotNullParameter(androidEventHistory, "");
        Intrinsics.checkNotNullParameter(booleanRef, "");
        int i = 0;
        for (EventHistoryRequest eventHistoryRequest : eventHistoryRequestArr) {
            int iDelete = androidEventHistory.androidEventHistoryDatabase.delete(eventHistoryRequest.getMaskAsDecimalHash(), eventHistoryRequest.getFromDate(), AndroidEventHistoryKt.getAdjustedToDate(eventHistoryRequest));
            if (iDelete == -1) {
                booleanRef.element = true;
            } else {
                i += iDelete;
            }
        }
        androidEventHistory.notifyHandler(adobeCallbackWithError, Integer.valueOf(i), booleanRef.element);
    }
}
