package io.ktor.network.sockets;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ActorScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/ActorScope;", "Lio/ktor/network/sockets/Datagram;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "DatagramSocketImpl.kt", FlutterError = "io.ktor.network.sockets.DatagramSocketImpl$sender$1", IsEnabledMessage = {0, 0, 1, 1}, IsEnabledMessageCompanion = {119, 34}, ToggleMessage = {"L$1", "L$2", "L$1", "L$2"}, ToggleMessageCompanion = {"$this$consume$iv$iv", "cause$iv$iv", "$this$consume$iv$iv", "cause$iv$iv"})
final class DatagramSocketImpl$sender$1 extends SuspendLambda implements Function2<ActorScope<Datagram>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ DatagramSocketImpl this$0;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0067 A[Catch: all -> 0x0088, TryCatch #0 {all -> 0x0088, blocks: (B:7:0x001e, B:16:0x004e, B:19:0x005f, B:21:0x0067, B:24:0x0080, B:12:0x003a, B:15:0x0048), top: B:32:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080 A[Catch: all -> 0x0088, TRY_LEAVE, TryCatch #0 {all -> 0x0088, blocks: (B:7:0x001e, B:16:0x004e, B:19:0x005f, B:21:0x0067, B:24:0x0080, B:12:0x003a, B:15:0x0048), top: B:32:0x0008 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007d -> B:16:0x004e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3e
            if (r1 == r3) goto L2a
            if (r1 != r2) goto L22
            java.lang.Object r1 = r8.L$3
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r4 = r8.L$2
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            java.lang.Object r5 = r8.L$1
            kotlinx.coroutines.channels.ReceiveChannel r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5
            java.lang.Object r6 = r8.L$0
            io.ktor.network.sockets.DatagramSocketImpl$sender$1 r6 = (io.ktor.network.sockets.DatagramSocketImpl$sender$1) r6
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L88
            goto L4e
        L22:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L2a:
            java.lang.Object r1 = r8.L$3
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r4 = r8.L$2
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            java.lang.Object r5 = r8.L$1
            kotlinx.coroutines.channels.ReceiveChannel r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5
            java.lang.Object r6 = r8.L$0
            io.ktor.network.sockets.DatagramSocketImpl$sender$1 r6 = (io.ktor.network.sockets.DatagramSocketImpl$sender$1) r6
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L88
            goto L5f
        L3e:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.L$0
            kotlinx.coroutines.channels.ActorScope r9 = (kotlinx.coroutines.channels.ActorScope) r9
            r5 = r9
            kotlinx.coroutines.channels.ReceiveChannel r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5
            kotlinx.coroutines.channels.ChannelIterator r1 = r5.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> L88
            r4 = 0
            r6 = r8
        L4e:
            r8.L$0 = r6     // Catch: java.lang.Throwable -> L88
            r8.L$1 = r5     // Catch: java.lang.Throwable -> L88
            r8.L$2 = r4     // Catch: java.lang.Throwable -> L88
            r8.L$3 = r1     // Catch: java.lang.Throwable -> L88
            r8.label = r3     // Catch: java.lang.Throwable -> L88
            java.lang.Object r9 = r1.ColorUtils(r6)     // Catch: java.lang.Throwable -> L88
            if (r9 != r0) goto L5f
            return r0
        L5f:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L88
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L88
            if (r9 == 0) goto L80
            java.lang.Object r9 = r1.IsEnabledMessage()     // Catch: java.lang.Throwable -> L88
            io.ktor.network.sockets.Datagram r9 = (io.ktor.network.sockets.Datagram) r9     // Catch: java.lang.Throwable -> L88
            io.ktor.network.sockets.DatagramSocketImpl r7 = r8.this$0     // Catch: java.lang.Throwable -> L88
            r8.L$0 = r6     // Catch: java.lang.Throwable -> L88
            r8.L$1 = r5     // Catch: java.lang.Throwable -> L88
            r8.L$2 = r4     // Catch: java.lang.Throwable -> L88
            r8.L$3 = r1     // Catch: java.lang.Throwable -> L88
            r8.label = r2     // Catch: java.lang.Throwable -> L88
            java.lang.Object r9 = r7.sendImpl(r9, r8)     // Catch: java.lang.Throwable -> L88
            if (r9 != r0) goto L4e
            return r0
        L80:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L88
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r5, r4)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L88:
            r9 = move-exception
            throw r9     // Catch: java.lang.Throwable -> L8a
        L8a:
            r0 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r5, r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.DatagramSocketImpl$sender$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ActorScope<Datagram> actorScope, Continuation<? super Unit> continuation) {
        return ((DatagramSocketImpl$sender$1) create(actorScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "");
        DatagramSocketImpl$sender$1 datagramSocketImpl$sender$1 = new DatagramSocketImpl$sender$1(this.this$0, continuation);
        datagramSocketImpl$sender$1.L$0 = obj;
        return datagramSocketImpl$sender$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DatagramSocketImpl$sender$1(DatagramSocketImpl datagramSocketImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = datagramSocketImpl;
    }
}
