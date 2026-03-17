package io.ktor.client.engine;

import io.ktor.client.utils.HeadersKt;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.InternalAPI;
import io.ktor.util.PlatformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u001a\u001b\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0080Hø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0006\u001a\u00020\u0005H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aC\u0010\u0010\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\"\u0010\u000f\u001a\u001e\u0012\t\u0012\u00070\r¢\u0006\u0002\b\u000e\u0012\t\u0012\u00070\r¢\u0006\u0002\b\u000e\u0012\u0004\u0012\u00020\u00020\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\" \u0010\u0015\u001a\u00020\r8\u0007X\u0087D¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/coroutines/Job;", "callJob", "", "attachToUserJob", "(Lkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "callContext", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/Headers;", "requestHeaders", "Lio/ktor/http/content/OutgoingContent;", "content", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "block", "mergeHeaders", "(Lio/ktor/http/Headers;Lio/ktor/http/content/OutgoingContent;Lkotlin/jvm/functions/Function2;)V", "", "needUserAgent", "()Z", "KTOR_DEFAULT_USER_AGENT", "Ljava/lang/String;", "getKTOR_DEFAULT_USER_AGENT", "()Ljava/lang/String;", "getKTOR_DEFAULT_USER_AGENT$annotations", "()V"}, k = 2, mv = {1, 4, 1})
public final class UtilsKt {
    private static final String KTOR_DEFAULT_USER_AGENT = "Ktor client";

    @InternalAPI
    public static /* synthetic */ void getKTOR_DEFAULT_USER_AGENT$annotations() {
    }

    @InternalAPI
    public static final void mergeHeaders(final Headers headers, final OutgoingContent outgoingContent, final Function2<? super String, ? super String, Unit> function2) {
        String string;
        String strValueOf;
        Intrinsics.checkNotNullParameter(headers, "");
        Intrinsics.checkNotNullParameter(outgoingContent, "");
        Intrinsics.checkNotNullParameter(function2, "");
        HeadersKt.buildHeaders(new Function1<HeadersBuilder, Unit>() { // from class: io.ktor.client.engine.UtilsKt.mergeHeaders.1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(HeadersBuilder headersBuilder) {
                Intrinsics.checkNotNullParameter(headersBuilder, "");
                headersBuilder.appendAll(headers);
                headersBuilder.appendAll(outgoingContent.getHeaders());
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Unit invoke(HeadersBuilder headersBuilder) {
                invoke2(headersBuilder);
                return Unit.INSTANCE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }).forEach(new Function2<String, List<? extends String>, Unit>() { // from class: io.ktor.client.engine.UtilsKt.mergeHeaders.2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str, List<String> list) {
                Intrinsics.checkNotNullParameter(str, "");
                Intrinsics.checkNotNullParameter(list, "");
                if (Intrinsics.areEqual(HttpHeaders.INSTANCE.getContentLength(), str) || Intrinsics.areEqual(HttpHeaders.INSTANCE.getContentType(), str)) {
                    return;
                }
                function2.invoke(str, CollectionsKt.joinToString$default(list, ",", null, null, 0, null, null, 62, null));
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* bridge */ /* synthetic */ Unit invoke(String str, List<? extends String> list) {
                invoke2(str, (List<String>) list);
                return Unit.INSTANCE;
            }

            {
                super(2);
            }
        });
        if (headers.get(HttpHeaders.INSTANCE.getUserAgent()) == null && outgoingContent.getHeaders().get(HttpHeaders.INSTANCE.getUserAgent()) == null && needUserAgent()) {
            function2.invoke(HttpHeaders.INSTANCE.getUserAgent(), KTOR_DEFAULT_USER_AGENT);
        }
        ContentType contentType = outgoingContent.getContentType();
        if (contentType == null || (string = contentType.toString()) == null) {
            string = outgoingContent.getHeaders().get(HttpHeaders.INSTANCE.getContentType());
        }
        Long contentLength = outgoingContent.getContentLength();
        if (contentLength == null || (strValueOf = String.valueOf(contentLength.longValue())) == null) {
            strValueOf = outgoingContent.getHeaders().get(HttpHeaders.INSTANCE.getContentLength());
        }
        if (string != null) {
            function2.invoke(HttpHeaders.INSTANCE.getContentType(), string);
        }
        if (strValueOf != null) {
            function2.invoke(HttpHeaders.INSTANCE.getContentLength(), strValueOf);
        }
    }

    @InternalAPI
    public static final Object callContext(Continuation<? super CoroutineContext> continuation) {
        CoroutineContext.Element element = continuation.get$context().get(KtorCallContextElement.INSTANCE);
        Intrinsics.checkNotNull(element);
        return ((KtorCallContextElement) element).getCallContext();
    }

    public static final Object attachToUserJob(Job job, Continuation<? super Unit> continuation) {
        Job job2 = (Job) continuation.get$context().get(Job.FlutterError);
        if (job2 == null) {
            return job2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? job2 : Unit.INSTANCE;
        }
        DisposableHandle disposableHandleInvokeOnCompletion = job.invokeOnCompletion(new AnonymousClass2(Job.DefaultImpls.IsEnabledMessage(job2, true, false, new UtilsKt$attachToUserJob$cleanupHandler$1(job), 2)));
        return disposableHandleInvokeOnCompletion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? disposableHandleInvokeOnCompletion : Unit.INSTANCE;
    }

    private static final Object attachToUserJob$$forInline(Job job, Continuation continuation) {
        InlineMarker.mark(3);
        throw null;
    }

    /* JADX INFO: renamed from: io.ktor.client.engine.UtilsKt$attachToUserJob$2, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "invoke", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 4, 1})
    public static final class AnonymousClass2 extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ DisposableHandle $cleanupHandler;

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            this.$cleanupHandler.dispose();
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DisposableHandle disposableHandle) {
            super(1);
            this.$cleanupHandler = disposableHandle;
        }
    }

    private static final boolean needUserAgent() {
        return !PlatformUtils.INSTANCE.getIS_BROWSER();
    }

    public static final String getKTOR_DEFAULT_USER_AGENT() {
        return KTOR_DEFAULT_USER_AGENT;
    }
}
