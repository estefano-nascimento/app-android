package okhttp3.sse;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.sse.RealEventSource;
import okhttp3.sse.EventSource;

/* JADX INFO: loaded from: classes11.dex */
public final class EventSources {
    public static EventSource.Factory createFactory(final OkHttpClient okHttpClient) {
        return new EventSource.Factory() { // from class: okhttp3.sse.EventSources$$ExternalSyntheticLambda0
            @Override // okhttp3.sse.EventSource.Factory
            public final EventSource newEventSource(Request request, EventSourceListener eventSourceListener) {
                return EventSources.lambda$createFactory$0(okHttpClient, request, eventSourceListener);
            }
        };
    }

    static /* synthetic */ EventSource lambda$createFactory$0(OkHttpClient okHttpClient, Request request, EventSourceListener eventSourceListener) {
        RealEventSource realEventSource = new RealEventSource(request, eventSourceListener);
        realEventSource.connect(okHttpClient);
        return realEventSource;
    }

    public static void processResponse(Response response, EventSourceListener eventSourceListener) {
        new RealEventSource(response.request(), eventSourceListener).processResponse(response);
    }

    private EventSources() {
        throw new AssertionError();
    }
}
