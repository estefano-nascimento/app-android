package io.ktor.client.call;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/client/call/HttpClientCall;", "save", "(Lio/ktor/client/call/HttpClientCall;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 2, mv = {1, 4, 1})
public final class SavedCallKt {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @io.ktor.util.KtorExperimentalAPI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object save(io.ktor.client.call.HttpClientCall r6, kotlin.coroutines.Continuation<? super io.ktor.client.call.HttpClientCall> r7) {
        /*
            boolean r0 = r7 instanceof io.ktor.client.call.SavedCallKt.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r7
            io.ktor.client.call.SavedCallKt$save$1 r0 = (io.ktor.client.call.SavedCallKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 + r2
            r0.label = r7
            goto L19
        L14:
            io.ktor.client.call.SavedCallKt$save$1 r0 = new io.ktor.client.call.SavedCallKt$save$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r6 = r0.L$2
            io.ktor.client.call.SavedHttpCall r6 = (io.ktor.client.call.SavedHttpCall) r6
            java.lang.Object r1 = r0.L$1
            io.ktor.client.call.SavedHttpCall r1 = (io.ktor.client.call.SavedHttpCall) r1
            java.lang.Object r0 = r0.L$0
            io.ktor.client.call.HttpClientCall r0 = (io.ktor.client.call.HttpClientCall) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L66
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3e:
            kotlin.ResultKt.throwOnFailure(r7)
            io.ktor.client.HttpClient r7 = r6.getClient()
            if (r7 == 0) goto L8b
            io.ktor.client.call.SavedHttpCall r2 = new io.ktor.client.call.SavedHttpCall
            r2.<init>(r7)
            io.ktor.client.statement.HttpResponse r7 = r6.getResponse()
            io.ktor.utils.io.ByteReadChannel r7 = r7.getContent()
            r0.L$0 = r6
            r0.L$1 = r2
            r0.L$2 = r2
            r0.label = r3
            java.lang.Object r7 = io.ktor.utils.io.ByteReadChannelKt.readRemaining(r7, r0)
            if (r7 != r1) goto L63
            return r1
        L63:
            r0 = r6
            r6 = r2
            r1 = r6
        L66:
            io.ktor.utils.io.core.ByteReadPacket r7 = (io.ktor.utils.io.core.ByteReadPacket) r7
            io.ktor.client.call.SavedHttpRequest r2 = new io.ktor.client.call.SavedHttpRequest
            io.ktor.client.request.HttpRequest r4 = r0.getRequest()
            r2.<init>(r6, r4)
            io.ktor.client.request.HttpRequest r2 = (io.ktor.client.request.HttpRequest) r2
            r6.setRequest$ktor_client_core(r2)
            io.ktor.client.call.SavedHttpResponse r2 = new io.ktor.client.call.SavedHttpResponse
            r4 = 0
            r5 = 0
            byte[] r7 = io.ktor.utils.io.core.StringsKt.readBytes$default(r7, r4, r3, r5)
            io.ktor.client.statement.HttpResponse r0 = r0.getResponse()
            r2.<init>(r6, r7, r0)
            io.ktor.client.statement.HttpResponse r2 = (io.ktor.client.statement.HttpResponse) r2
            r6.setResponse$ktor_client_core(r2)
            return r1
        L8b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Failed to save call in different native thread."
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.call.SavedCallKt.save(io.ktor.client.call.HttpClientCall, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: io.ktor.client.call.SavedCallKt$save$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001H\u0087@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/ktor/client/call/HttpClientCall;", "Lkotlin/coroutines/Continuation;", "continuation", "", "save", "(Lio/ktor/client/call/HttpClientCall;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "save", ColorUtilsCompanion = "SavedCall.kt", FlutterError = "io.ktor.client.call.SavedCallKt", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {72}, ToggleMessage = {"L$0", "L$2"}, ToggleMessageCompanion = {"$this$save", "result"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SavedCallKt.save(null, this);
        }

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }
    }
}
