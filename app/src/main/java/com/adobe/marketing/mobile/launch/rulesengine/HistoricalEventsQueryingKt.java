package com.adobe.marketing.mobile.launch.rulesengine;

import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.EventHistoryRequest;
import com.adobe.marketing.mobile.EventHistoryResult;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.services.Log;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\u001a%\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a-\u0010\u000f\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0011\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0016\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u0018\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017\"\u0014\u0010\u0019\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017"}, d2 = {"", "enforceOrder", "", "Lcom/adobe/marketing/mobile/EventHistoryResult;", "eventHistoryResult", "", "convertEventHistoryResultToInt", "(Z[Lcom/adobe/marketing/mobile/EventHistoryResult;)I", "", "Lcom/adobe/marketing/mobile/EventHistoryRequest;", "requests", "", "searchType", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "getHistoricalEventCount", "(Ljava/util/List;Ljava/lang/String;Lcom/adobe/marketing/mobile/ExtensionApi;)I", "getMostRecentHistoricalEvent", "(Ljava/util/List;Lcom/adobe/marketing/mobile/ExtensionApi;)I", "", "ASYNC_TIMEOUT", "J", "LOG_TAG", "Ljava/lang/String;", "SEARCH_TYPE_MOST_RECENT", "SEARCH_TYPE_ORDERED"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class HistoricalEventsQueryingKt {
    private static final long ASYNC_TIMEOUT = 1000;
    private static final String LOG_TAG = "historicalEventsQuerying";
    public static final String SEARCH_TYPE_MOST_RECENT = "mostRecent";
    public static final String SEARCH_TYPE_ORDERED = "ordered";

    public static final /* synthetic */ int getHistoricalEventCount(List list, final String str, ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(extensionApi, "");
        if (Intrinsics.areEqual(str, SEARCH_TYPE_MOST_RECENT)) {
            Log.warning(LaunchRulesEngineConstants.LOG_TAG, LOG_TAG, "Unable to retrieve historical events, unsupported EventHistorySearchType 'mostRecent'", new Object[0]);
            return -1;
        }
        try {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final Ref.IntRef intRef = new Ref.IntRef();
            extensionApi.getHistoricalEvents((EventHistoryRequest[]) list.toArray(new EventHistoryRequest[0]), Intrinsics.areEqual(str, SEARCH_TYPE_ORDERED), new AdobeCallbackWithError<EventHistoryResult[]>() { // from class: com.adobe.marketing.mobile.launch.rulesengine.HistoricalEventsQueryingKt.getHistoricalEventCount.1
                @Override // com.adobe.marketing.mobile.AdobeCallback
                public final void call(EventHistoryResult[] results) {
                    Intrinsics.checkNotNullParameter(results, "");
                    intRef.element = HistoricalEventsQueryingKt.convertEventHistoryResultToInt(Intrinsics.areEqual(str, HistoricalEventsQueryingKt.SEARCH_TYPE_ORDERED), results);
                    countDownLatch.countDown();
                }

                @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
                public final void fail(AdobeError error) {
                    Intrinsics.checkNotNullParameter(error, "");
                    StringBuilder sb = new StringBuilder("Unable to retrieve historical events, caused by the error: ");
                    sb.append(error.getErrorName());
                    Log.warning(LaunchRulesEngineConstants.LOG_TAG, HistoricalEventsQueryingKt.LOG_TAG, sb.toString(), new Object[0]);
                    intRef.element = -1;
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
            return intRef.element;
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("Unable to retrieve historical events, caused by the exception: ");
            sb.append(e.getLocalizedMessage());
            Log.warning(LaunchRulesEngineConstants.LOG_TAG, LOG_TAG, sb.toString(), new Object[0]);
            return -1;
        }
    }

    public static final /* synthetic */ int convertEventHistoryResultToInt(boolean z, EventHistoryResult[] eventHistoryResultArr) {
        Intrinsics.checkNotNullParameter(eventHistoryResultArr, "");
        if (z) {
            for (EventHistoryResult eventHistoryResult : eventHistoryResultArr) {
                if (eventHistoryResult.count == -1) {
                    return -1;
                }
                if (eventHistoryResult.count == 0) {
                    return 0;
                }
            }
            return 1;
        }
        int i = 0;
        for (EventHistoryResult eventHistoryResult2 : eventHistoryResultArr) {
            if (eventHistoryResult2.count == -1) {
                return -1;
            }
            i += eventHistoryResult2.count;
        }
        return i;
    }

    public static final /* synthetic */ int getMostRecentHistoricalEvent(List list, ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(extensionApi, "");
        try {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = -1;
            final Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = Long.MIN_VALUE;
            extensionApi.getHistoricalEvents((EventHistoryRequest[]) list.toArray(new EventHistoryRequest[0]), false, new AdobeCallbackWithError<EventHistoryResult[]>() { // from class: com.adobe.marketing.mobile.launch.rulesengine.HistoricalEventsQueryingKt.getMostRecentHistoricalEvent.1
                @Override // com.adobe.marketing.mobile.AdobeCallback
                public final void call(EventHistoryResult[] results) {
                    Intrinsics.checkNotNullParameter(results, "");
                    int length = results.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        EventHistoryResult eventHistoryResult = results[i];
                        if (eventHistoryResult.count == -1) {
                            intRef.element = -1;
                            break;
                        }
                        if (eventHistoryResult.newestOccurrence != null && eventHistoryResult.newestOccurrence.longValue() > longRef.element) {
                            longRef.element = eventHistoryResult.newestOccurrence.longValue();
                            intRef.element = i;
                        }
                        i++;
                    }
                    countDownLatch.countDown();
                }

                @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
                public final void fail(AdobeError error) {
                    Intrinsics.checkNotNullParameter(error, "");
                    StringBuilder sb = new StringBuilder("Unable to retrieve most recent historical event, caused by the error: ");
                    sb.append(error.getErrorName());
                    Log.warning(LaunchRulesEngineConstants.LOG_TAG, HistoricalEventsQueryingKt.LOG_TAG, sb.toString(), new Object[0]);
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
            return intRef.element;
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("Unable to retrieve most recent historical event, caused by the exception: ");
            sb.append(e.getLocalizedMessage());
            Log.warning(LaunchRulesEngineConstants.LOG_TAG, LOG_TAG, sb.toString(), new Object[0]);
            return -1;
        }
    }
}
