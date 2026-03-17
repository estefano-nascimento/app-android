package io.ktor.client.statement;

import io.ktor.client.request.HttpRequest;
import io.ktor.util.InternalAPI;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0003\u001a!\u0010\u0007\u001a\u00020\u0001*\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\"\u0015\u0010\f\u001a\u00020\t*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u001e\u0010\u0010\u001a\u00020\u0000*\u00020\u00008GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\r\u0010\u000e"}, d2 = {"Lio/ktor/client/statement/HttpResponse;", "", "close", "(Lio/ktor/client/statement/HttpResponse;)V", "complete", "Lkotlin/Function0;", "block", "use", "(Lio/ktor/client/statement/HttpResponse;Lkotlin/jvm/functions/Function0;)V", "Lio/ktor/client/request/HttpRequest;", "getRequest", "(Lio/ktor/client/statement/HttpResponse;)Lio/ktor/client/request/HttpRequest;", "request", "getResponse", "(Lio/ktor/client/statement/HttpResponse;)Lio/ktor/client/statement/HttpResponse;", "getResponse$annotations", "response"}, k = 2, mv = {1, 4, 1})
public final class HttpResponseKt {
    @Deprecated(message = "[response] is obsolete for [HttpResponse]", replaceWith = @ReplaceWith(expression = "this", imports = {}))
    public static /* synthetic */ void getResponse$annotations(HttpResponse httpResponse) {
    }

    public static final HttpRequest getRequest(HttpResponse httpResponse) {
        Intrinsics.checkNotNullParameter(httpResponse, "");
        return httpResponse.getCall().getRequest();
    }

    @InternalAPI
    public static final void complete(HttpResponse httpResponse) {
        Intrinsics.checkNotNullParameter(httpResponse, "");
        CoroutineContext.Element element = httpResponse.getCoroutineContext().get(Job.FlutterError);
        Intrinsics.checkNotNull(element);
        if (element == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CompletableJob");
        }
        ((CompletableJob) element).IsEnabledMessage();
    }

    @Deprecated(message = "Use is obsolete for [HttpResponse]", replaceWith = @ReplaceWith(expression = "this.also(block)", imports = {}))
    public static final void use(HttpResponse httpResponse, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(httpResponse, "");
        Intrinsics.checkNotNullParameter(function0, "");
    }

    public static final HttpResponse getResponse(HttpResponse httpResponse) {
        Intrinsics.checkNotNullParameter(httpResponse, "");
        return httpResponse;
    }

    @Deprecated(message = "Close is obsolete for [HttpResponse]", replaceWith = @ReplaceWith(expression = "this", imports = {}))
    public static final void close(HttpResponse httpResponse) {
        Intrinsics.checkNotNullParameter(httpResponse, "");
    }
}
