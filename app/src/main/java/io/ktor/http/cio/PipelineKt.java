package io.ktor.http.cio;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import io.ktor.http.cio.internals.WeakTimeoutQueue;
import io.ktor.server.cio.backend.ServerIncomingConnection;
import io.ktor.server.cio.backend.ServerPipelineKt;
import io.ktor.server.cio.backend.ServerRequestScope;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannel;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a!\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u008b\u0001\u0010\u0017\u001a\u00020\u0016*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2[\u0010\u0015\u001aW\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\t\u0012\u00070\u000e¢\u0006\u0002\b\u000f\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\u000f\u0012\t\u0012\u00070\t¢\u0006\u0002\b\u000f\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0010¢\u0006\u0002\b\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130\r¢\u0006\u0002\b\u0014H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\" \u0010\u001a\u001a\u00020\u00198\u0007X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001d\" \u0010 \u001a\u00020\u00198\u0007X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010\u001b\u0012\u0004\b\"\u0010\u001f\u001a\u0004\b!\u0010\u001d\" \u0010#\u001a\u00020\u00198\u0007X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010\u001b\u0012\u0004\b%\u0010\u001f\u001a\u0004\b$\u0010\u001d*b\u0010(\".\b\u0001\u0012\u0004\u0012\u00020'\u0012\t\u0012\u00070\u000e¢\u0006\u0002\b\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130&¢\u0006\u0002\b\u00142.\b\u0001\u0012\u0004\u0012\u00020'\u0012\t\u0012\u00070\u000e¢\u0006\u0002\b\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130&¢\u0006\u0002\b\u0014\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"", "http11", "Lio/ktor/http/cio/ConnectionOptions;", "connectionOptions", "lastHttpRequest", "(ZLio/ktor/http/cio/ConnectionOptions;)Z", "Lkotlinx/coroutines/CoroutineScope;", "Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/utils/io/ByteWriteChannel;", "output", "Lio/ktor/http/cio/internals/WeakTimeoutQueue;", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "Lkotlin/Function6;", "Lio/ktor/http/cio/Request;", "Lkotlin/ParameterName;", "Lkotlinx/coroutines/CompletableDeferred;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "handler", "Lkotlinx/coroutines/Job;", "startConnectionPipeline", "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/http/cio/internals/WeakTimeoutQueue;Lkotlin/jvm/functions/Function6;)Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineName;", "HttpPipelineCoroutine", "Lkotlinx/coroutines/CoroutineName;", "getHttpPipelineCoroutine", "()Lkotlinx/coroutines/CoroutineName;", "getHttpPipelineCoroutine$annotations", "()V", "HttpPipelineWriterCoroutine", "getHttpPipelineWriterCoroutine", "getHttpPipelineWriterCoroutine$annotations", "RequestHandlerCoroutine", "getRequestHandlerCoroutine", "getRequestHandlerCoroutine$annotations", "Lkotlin/Function3;", "Lio/ktor/server/cio/backend/ServerRequestScope;", "HttpRequestHandler"}, k = 2, mv = {1, 4, 1})
public final class PipelineKt {
    private static final CoroutineName HttpPipelineCoroutine = new CoroutineName("http-pipeline");
    private static final CoroutineName HttpPipelineWriterCoroutine = new CoroutineName("http-pipeline-writer");
    private static final CoroutineName RequestHandlerCoroutine = new CoroutineName("request-handler");

    @Deprecated(message = "This is an implementation detail and will become internal in future releases.")
    public static /* synthetic */ void getHttpPipelineCoroutine$annotations() {
    }

    @Deprecated(message = "This is an implementation detail and will become internal in future releases.")
    public static /* synthetic */ void getHttpPipelineWriterCoroutine$annotations() {
    }

    @Deprecated(message = "This is an implementation detail and will become internal in future releases.")
    public static /* synthetic */ void getRequestHandlerCoroutine$annotations() {
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.PipelineKt$startConnectionPipeline$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/ktor/server/cio/backend/ServerRequestScope;", "Lio/ktor/http/cio/Request;", "request", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Pipeline.kt", FlutterError = "io.ktor.http.cio.PipelineKt$startConnectionPipeline$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {69}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function3<ServerRequestScope, Request, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function6 $handler;
        final /* synthetic */ ByteReadChannel $input;
        final /* synthetic */ ByteWriteChannel $output;
        private /* synthetic */ Object L$0;
        private /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ServerRequestScope serverRequestScope = (ServerRequestScope) this.L$0;
                Request request = (Request) this.L$1;
                Function6 function6 = this.$handler;
                ByteReadChannel byteReadChannel = this.$input;
                ByteWriteChannel byteWriteChannel = this.$output;
                CompletableDeferred<Boolean> upgraded = serverRequestScope.getUpgraded();
                this.L$0 = null;
                this.label = 1;
                if (function6.invoke(serverRequestScope, request, byteReadChannel, byteWriteChannel, upgraded, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(ServerRequestScope serverRequestScope, Request request, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(serverRequestScope, request, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(ServerRequestScope serverRequestScope, Request request, Continuation<? super Unit> continuation) {
            Intrinsics.checkNotNullParameter(serverRequestScope, "");
            Intrinsics.checkNotNullParameter(request, "");
            Intrinsics.checkNotNullParameter(continuation, "");
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$handler, this.$input, this.$output, continuation);
            anonymousClass1.L$0 = serverRequestScope;
            anonymousClass1.L$1 = request;
            return anonymousClass1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Function6 function6, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, Continuation continuation) {
            super(3, continuation);
            this.$handler = function6;
            this.$input = byteReadChannel;
            this.$output = byteWriteChannel;
        }
    }

    @Deprecated(message = "This is going to become internal. Start ktor server or raw cio server from ktor-server-cio module instead of constructing server from parts.")
    public static final Job startConnectionPipeline(CoroutineScope coroutineScope, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, WeakTimeoutQueue weakTimeoutQueue, Function6<? super CoroutineScope, ? super Request, ? super ByteReadChannel, ? super ByteWriteChannel, ? super CompletableDeferred<Boolean>, ? super Continuation<? super Unit>, ? extends Object> function6) {
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        Intrinsics.checkNotNullParameter(byteReadChannel, "");
        Intrinsics.checkNotNullParameter(byteWriteChannel, "");
        Intrinsics.checkNotNullParameter(weakTimeoutQueue, "");
        Intrinsics.checkNotNullParameter(function6, "");
        return ServerPipelineKt.startServerConnectionPipeline(coroutineScope, new ServerIncomingConnection(byteReadChannel, byteWriteChannel, null, null), weakTimeoutQueue, new AnonymousClass1(function6, byteReadChannel, byteWriteChannel, null));
    }

    public static final CoroutineName getRequestHandlerCoroutine() {
        return RequestHandlerCoroutine;
    }

    public static final CoroutineName getHttpPipelineWriterCoroutine() {
        return HttpPipelineWriterCoroutine;
    }

    public static final CoroutineName getHttpPipelineCoroutine() {
        return HttpPipelineCoroutine;
    }
}
