package io.ktor.client.call;

import io.ktor.client.HttpClient;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006H\u0094@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\t8\u0015X\u0095D¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/client/call/SavedHttpCall;", "Lio/ktor/client/call/HttpClientCall;", "Lio/ktor/client/HttpClient;", "client", "<init>", "(Lio/ktor/client/HttpClient;)V", "Lio/ktor/utils/io/ByteReadChannel;", "getResponseContent", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "allowDoubleReceive", "Z", "getAllowDoubleReceive", "()Z", "responseContent", "Lio/ktor/utils/io/ByteReadChannel;"}, k = 1, mv = {1, 4, 1})
public final class SavedHttpCall extends HttpClientCall {
    private final boolean allowDoubleReceive;
    private ByteReadChannel responseContent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SavedHttpCall(HttpClient httpClient) {
        super(httpClient);
        Intrinsics.checkNotNullParameter(httpClient, "");
        this.allowDoubleReceive = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // io.ktor.client.call.HttpClientCall
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final java.lang.Object getResponseContent(kotlin.coroutines.Continuation<? super io.ktor.utils.io.ByteReadChannel> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof io.ktor.client.call.SavedHttpCall.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r5
            io.ktor.client.call.SavedHttpCall$getResponseContent$1 r0 = (io.ktor.client.call.SavedHttpCall.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 + r2
            r0.label = r5
            goto L19
        L14:
            io.ktor.client.call.SavedHttpCall$getResponseContent$1 r0 = new io.ktor.client.call.SavedHttpCall$getResponseContent$1
            r0.<init>(r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            io.ktor.client.call.SavedHttpCall r0 = (io.ktor.client.call.SavedHttpCall) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L58
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            io.ktor.utils.io.ByteReadChannel r5 = r4.responseContent
            if (r5 != 0) goto L47
            io.ktor.client.statement.HttpResponse r5 = r4.getResponse()
            io.ktor.utils.io.ByteReadChannel r5 = r5.getContent()
            r4.responseContent = r5
        L47:
            io.ktor.utils.io.ByteReadChannel r5 = r4.responseContent
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = io.ktor.util.ByteChannelsKt.toByteArray(r5, r0)
            if (r5 != r1) goto L57
            return r1
        L57:
            r0 = r4
        L58:
            byte[] r5 = (byte[]) r5
            io.ktor.utils.io.ByteReadChannel r1 = io.ktor.utils.io.ByteChannelCtorKt.ByteReadChannel(r5)
            r0.responseContent = r1
            io.ktor.utils.io.ByteReadChannel r5 = io.ktor.utils.io.ByteChannelCtorKt.ByteReadChannel(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.call.SavedHttpCall.getResponseContent(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: io.ktor.client.call.SavedHttpCall$getResponseContent$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0094@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/coroutines/Continuation;", "Lio/ktor/utils/io/ByteReadChannel;", "continuation", "", "getResponseContent", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "getResponseContent", ColorUtilsCompanion = "SavedCall.kt", FlutterError = "io.ktor.client.call.SavedHttpCall", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {32}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SavedHttpCall.this.getResponseContent(this);
        }

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }
    }

    @Override // io.ktor.client.call.HttpClientCall
    protected final boolean getAllowDoubleReceive() {
        return this.allowDoubleReceive;
    }
}
