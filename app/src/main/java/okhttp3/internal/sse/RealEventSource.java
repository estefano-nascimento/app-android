package okhttp3.internal.sse;

import java.io.IOException;
import javax.annotation.Nullable;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.EventListener;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.sse.ServerSentEventReader;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;

/* JADX INFO: loaded from: classes11.dex */
public final class RealEventSource implements EventSource, ServerSentEventReader.Callback, Callback {

    @Nullable
    private Call call;
    private final EventSourceListener listener;
    private final Request request;

    @Override // okhttp3.internal.sse.ServerSentEventReader.Callback
    public final void onRetryChange(long j) {
    }

    public RealEventSource(Request request, EventSourceListener eventSourceListener) {
        this.request = request;
        this.listener = eventSourceListener;
    }

    public final void connect(OkHttpClient okHttpClient) {
        Call callNewCall = okHttpClient.newBuilder().eventListener(EventListener.NONE).build().newCall(this.request);
        this.call = callNewCall;
        callNewCall.enqueue(this);
    }

    @Override // okhttp3.Callback
    public final void onResponse(Call call, Response response) {
        processResponse(response);
    }

    public final void processResponse(Response response) {
        try {
            if (!response.isSuccessful()) {
                this.listener.onFailure(this, null, response);
                return;
            }
            ResponseBody responseBodyBody = response.body();
            MediaType mediaTypeContentType = responseBodyBody.contentType();
            if (!isEventStream(mediaTypeContentType)) {
                EventSourceListener eventSourceListener = this.listener;
                StringBuilder sb = new StringBuilder("Invalid content-type: ");
                sb.append(mediaTypeContentType);
                eventSourceListener.onFailure(this, new IllegalStateException(sb.toString()), response);
                return;
            }
            Exchange exchange = Internal.instance.exchange(response);
            if (exchange != null) {
                exchange.timeoutEarlyExit();
            }
            response = response.newBuilder().body(Util.EMPTY_RESPONSE).build();
            ServerSentEventReader serverSentEventReader = new ServerSentEventReader(responseBodyBody.source(), this);
            this.listener.onOpen(this, response);
            do {
            } while (serverSentEventReader.processNextEvent());
            this.listener.onClosed(this);
        } catch (Exception e) {
            this.listener.onFailure(this, e, response);
        } finally {
            response.close();
        }
    }

    private static boolean isEventStream(@Nullable MediaType mediaType) {
        return mediaType != null && mediaType.type().equals("text") && mediaType.subtype().equals("event-stream");
    }

    @Override // okhttp3.Callback
    public final void onFailure(Call call, IOException iOException) {
        this.listener.onFailure(this, iOException, null);
    }

    @Override // okhttp3.sse.EventSource
    public final void cancel() {
        this.call.cancel();
    }

    @Override // okhttp3.internal.sse.ServerSentEventReader.Callback
    public final void onEvent(@Nullable String str, @Nullable String str2, String str3) {
        this.listener.onEvent(this, str, str2, str3);
    }

    @Override // okhttp3.sse.EventSource
    public final Request request() {
        return this.request;
    }
}
