package io.ktor.network.sockets;

import com.appsflyer.AppsFlyerProperties;
import io.ktor.network.selector.SelectInterest;
import io.ktor.network.selector.SelectorManager;
import io.ktor.network.sockets.BoundDatagramSocket;
import io.ktor.network.util.PoolsKt;
import io.ktor.utils.io.core.BytePacketBuilder;
import io.ktor.utils.io.core.OutputArraysJVMKt;
import io.ktor.utils.io.core.PacketJVMKt;
import java.net.DatagramSocket;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.ActorKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\rH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082Pø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\rH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0082Pø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\u001e8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u00060\u0017j\u0002`\"8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0&8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R \u0010*\u001a\b\u0012\u0004\u0012\u00020\r0\u001e8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b*\u0010+\u0012\u0004\b,\u0010\fR\u0018\u0010.\u001a\u00060\u0017j\u0002`\"8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010$R \u0010/\u001a\b\u0012\u0004\u0012\u00020\r0&8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b/\u00100\u0012\u0004\b1\u0010\fR\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/network/sockets/DatagramSocketImpl;", "Lio/ktor/network/sockets/BoundDatagramSocket;", "Lio/ktor/network/sockets/ConnectedDatagramSocket;", "Lio/ktor/network/sockets/NIOSocketImpl;", "Ljava/nio/channels/DatagramChannel;", AppsFlyerProperties.CHANNEL, "Lio/ktor/network/selector/SelectorManager;", "selector", "<init>", "(Ljava/nio/channels/DatagramChannel;Lio/ktor/network/selector/SelectorManager;)V", "", "close", "()V", "Lio/ktor/network/sockets/Datagram;", "receiveImpl", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/nio/ByteBuffer;", "buffer", "receiveSuspend", "(Ljava/nio/ByteBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "datagram", "sendImpl", "(Lio/ktor/network/sockets/Datagram;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/net/SocketAddress;", "address", "sendSuspend", "(Ljava/nio/ByteBuffer;Ljava/net/SocketAddress;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/nio/channels/DatagramChannel;", "getChannel", "()Ljava/nio/channels/DatagramChannel;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "getIncoming", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "incoming", "Lio/ktor/util/network/ColorUtilsCompanion;", "getLocalAddress", "()Ljava/net/SocketAddress;", "localAddress", "Lkotlinx/coroutines/channels/SendChannel;", "getOutgoing", "()Lkotlinx/coroutines/channels/SendChannel;", "outgoing", "receiver", "Lkotlinx/coroutines/channels/ReceiveChannel;", "getReceiver$annotations", "getRemoteAddress", "remoteAddress", "sender", "Lkotlinx/coroutines/channels/SendChannel;", "getSender$annotations", "Ljava/net/DatagramSocket;", "socket", "Ljava/net/DatagramSocket;"}, k = 1, mv = {1, 4, 1})
public final class DatagramSocketImpl extends NIOSocketImpl<DatagramChannel> implements BoundDatagramSocket, ConnectedDatagramSocket {
    private final DatagramChannel channel;
    private final ReceiveChannel<Datagram> receiver;
    private final SendChannel<Datagram> sender;
    private final DatagramSocket socket;

    private static /* synthetic */ void getReceiver$annotations() {
    }

    private static /* synthetic */ void getSender$annotations() {
    }

    @Override // io.ktor.network.sockets.DatagramReadChannel
    public final Object receive(Continuation<? super Datagram> continuation) {
        return BoundDatagramSocket.DefaultImpls.receive(this, continuation);
    }

    @Override // io.ktor.network.sockets.DatagramWriteChannel
    public final Object send(Datagram datagram, Continuation<? super Unit> continuation) {
        return BoundDatagramSocket.DefaultImpls.send(this, datagram, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatagramSocketImpl(DatagramChannel datagramChannel, SelectorManager selectorManager) {
        super(datagramChannel, selectorManager, PoolsKt.getDefaultDatagramByteBufferPool(), null, 8, null);
        Intrinsics.checkNotNullParameter(datagramChannel, "");
        Intrinsics.checkNotNullParameter(selectorManager, "");
        this.channel = datagramChannel;
        DatagramSocket datagramSocketSocket = getChannel().socket();
        Intrinsics.checkNotNull(datagramSocketSocket);
        this.socket = datagramSocketSocket;
        this.sender = ActorKt.IsEnabledMessageCompanion(this, Dispatchers.IsEnabledMessageCompanion(), 0, null, new DatagramSocketImpl$sender$1(this, null), 14);
        this.receiver = ProduceKt.IsEnabledMessageCompanion(this, Dispatchers.IsEnabledMessageCompanion(), 0, new DatagramSocketImpl$receiver$1(this, null), 2);
    }

    @Override // io.ktor.network.sockets.ABoundSocket
    public final SocketAddress getLocalAddress() {
        SocketAddress localSocketAddress = this.socket.getLocalSocketAddress();
        if (!(localSocketAddress instanceof SocketAddress)) {
            localSocketAddress = null;
        }
        if (localSocketAddress != null) {
            return localSocketAddress;
        }
        throw new IllegalStateException("Channel is not yet bound");
    }

    @Override // io.ktor.network.sockets.AConnectedSocket
    public final SocketAddress getRemoteAddress() {
        SocketAddress remoteSocketAddress = this.socket.getRemoteSocketAddress();
        if (!(remoteSocketAddress instanceof SocketAddress)) {
            remoteSocketAddress = null;
        }
        if (remoteSocketAddress != null) {
            return remoteSocketAddress;
        }
        throw new IllegalStateException("Channel is not yet connected");
    }

    @Override // io.ktor.network.sockets.NIOSocketImpl, io.ktor.network.selector.SelectableBase, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.receiver.cancel(null);
        this.sender.ColorUtilsCompanion((Throwable) null);
        super.close();
    }

    final /* synthetic */ Object receiveImpl(Continuation<? super Datagram> continuation) {
        ByteBuffer byteBufferBorrow = PoolsKt.getDefaultDatagramByteBufferPool().borrow();
        try {
            SocketAddress socketAddressReceive = getChannel().receive(byteBufferBorrow);
            if (socketAddressReceive == null) {
                return receiveSuspend(byteBufferBorrow, continuation);
            }
            interestOp(SelectInterest.READ, false);
            byteBufferBorrow.flip();
            BytePacketBuilder BytePacketBuilder = PacketJVMKt.BytePacketBuilder(0);
            try {
                OutputArraysJVMKt.writeFully(BytePacketBuilder, byteBufferBorrow);
                Datagram datagram = new Datagram(BytePacketBuilder.build(), socketAddressReceive);
                return datagram;
            } catch (Throwable th) {
                BytePacketBuilder.release();
                throw th;
            }
        } finally {
            PoolsKt.getDefaultDatagramByteBufferPool().recycle(byteBufferBorrow);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0056 -> B:33:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final /* synthetic */ java.lang.Object receiveSuspend(java.nio.ByteBuffer r7, kotlin.coroutines.Continuation<? super io.ktor.network.sockets.Datagram> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof io.ktor.network.sockets.DatagramSocketImpl.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r8
            io.ktor.network.sockets.DatagramSocketImpl$receiveSuspend$1 r0 = (io.ktor.network.sockets.DatagramSocketImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 + r2
            r0.label = r8
            goto L19
        L14:
            io.ktor.network.sockets.DatagramSocketImpl$receiveSuspend$1 r0 = new io.ktor.network.sockets.DatagramSocketImpl$receiveSuspend$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r7 = r0.L$1
            java.nio.ByteBuffer r7 = (java.nio.ByteBuffer) r7
            java.lang.Object r2 = r0.L$0
            io.ktor.network.sockets.DatagramSocketImpl r2 = (io.ktor.network.sockets.DatagramSocketImpl) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L59
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            kotlin.ResultKt.throwOnFailure(r8)
            r2 = r6
        L3e:
            io.ktor.network.selector.SelectInterest r8 = io.ktor.network.selector.SelectInterest.READ
            r2.interestOp(r8, r3)
            io.ktor.network.selector.SelectorManager r8 = r2.getSelector()
            r4 = r2
            io.ktor.network.selector.Selectable r4 = (io.ktor.network.selector.Selectable) r4
            io.ktor.network.selector.SelectInterest r5 = io.ktor.network.selector.SelectInterest.READ
            r0.L$0 = r2
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r8 = r8.select(r4, r5, r0)
            if (r8 != r1) goto L59
            return r1
        L59:
            java.nio.channels.DatagramChannel r8 = r2.getChannel()     // Catch: java.lang.Throwable -> L8d
            java.net.SocketAddress r8 = r8.receive(r7)     // Catch: java.lang.Throwable -> L8d
            if (r8 != 0) goto L64
            goto L3e
        L64:
            io.ktor.network.selector.SelectInterest r0 = io.ktor.network.selector.SelectInterest.READ
            r1 = 0
            r2.interestOp(r0, r1)
            r7.flip()
            io.ktor.utils.io.core.BytePacketBuilder r0 = io.ktor.utils.io.core.PacketJVMKt.BytePacketBuilder(r1)
            r1 = r0
            io.ktor.utils.io.core.Output r1 = (io.ktor.utils.io.core.Output) r1     // Catch: java.lang.Throwable -> L88
            io.ktor.utils.io.core.OutputArraysJVMKt.writeFully(r1, r7)     // Catch: java.lang.Throwable -> L88
            io.ktor.utils.io.core.ByteReadPacket r0 = r0.build()     // Catch: java.lang.Throwable -> L88
            io.ktor.network.sockets.Datagram r1 = new io.ktor.network.sockets.Datagram
            r1.<init>(r0, r8)
            io.ktor.utils.io.pool.ObjectPool r8 = io.ktor.network.util.PoolsKt.getDefaultDatagramByteBufferPool()
            r8.recycle(r7)
            return r1
        L88:
            r7 = move-exception
            r0.release()
            throw r7
        L8d:
            r8 = move-exception
            io.ktor.utils.io.pool.ObjectPool r0 = io.ktor.network.util.PoolsKt.getDefaultDatagramByteBufferPool()
            r0.recycle(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.DatagramSocketImpl.receiveSuspend(java.nio.ByteBuffer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final /* synthetic */ java.lang.Object sendImpl(io.ktor.network.sockets.Datagram r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof io.ktor.network.sockets.DatagramSocketImpl.C04831
            if (r0 == 0) goto L14
            r0 = r8
            io.ktor.network.sockets.DatagramSocketImpl$sendImpl$1 r0 = (io.ktor.network.sockets.DatagramSocketImpl.C04831) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 + r2
            r0.label = r8
            goto L19
        L14:
            io.ktor.network.sockets.DatagramSocketImpl$sendImpl$1 r0 = new io.ktor.network.sockets.DatagramSocketImpl$sendImpl$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r8)
            goto L72
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            kotlin.ResultKt.throwOnFailure(r8)
            io.ktor.utils.io.core.ByteReadPacket r8 = r7.getPacket()
            long r4 = r8.getRemaining()
            int r8 = (int) r4
            java.nio.ByteBuffer r8 = java.nio.ByteBuffer.allocateDirect(r8)
            io.ktor.utils.io.core.ByteReadPacket r2 = r7.getPacket()
            java.lang.String r4 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r4)
            io.ktor.utils.io.core.ByteBuffersKt.readAvailable(r2, r8)
            r8.flip()
            java.nio.channels.DatagramChannel r2 = r6.getChannel()
            java.net.SocketAddress r4 = r7.getAddress()
            int r2 = r2.send(r8, r4)
            if (r2 != 0) goto L6c
            java.net.SocketAddress r7 = r7.getAddress()
            r0.label = r3
            java.lang.Object r7 = r6.sendSuspend(r8, r7, r0)
            if (r7 != r1) goto L72
            return r1
        L6c:
            io.ktor.network.selector.SelectInterest r7 = io.ktor.network.selector.SelectInterest.WRITE
            r8 = 0
            r6.interestOp(r7, r8)
        L72:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.DatagramSocketImpl.sendImpl(io.ktor.network.sockets.Datagram, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005f -> B:18:0x0062). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final /* synthetic */ java.lang.Object sendSuspend(java.nio.ByteBuffer r8, java.net.SocketAddress r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof io.ktor.network.sockets.DatagramSocketImpl.C04841
            if (r0 == 0) goto L14
            r0 = r10
            io.ktor.network.sockets.DatagramSocketImpl$sendSuspend$1 r0 = (io.ktor.network.sockets.DatagramSocketImpl.C04841) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.label
            int r10 = r10 + r2
            r0.label = r10
            goto L19
        L14:
            io.ktor.network.sockets.DatagramSocketImpl$sendSuspend$1 r0 = new io.ktor.network.sockets.DatagramSocketImpl$sendSuspend$1
            r0.<init>(r10)
        L19:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r8 = r0.L$2
            java.net.SocketAddress r8 = (java.net.SocketAddress) r8
            java.lang.Object r9 = r0.L$1
            java.nio.ByteBuffer r9 = (java.nio.ByteBuffer) r9
            java.lang.Object r2 = r0.L$0
            io.ktor.network.sockets.DatagramSocketImpl r2 = (io.ktor.network.sockets.DatagramSocketImpl) r2
            kotlin.ResultKt.throwOnFailure(r10)
            r6 = r9
            r9 = r8
            r8 = r6
            goto L62
        L39:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L41:
            kotlin.ResultKt.throwOnFailure(r10)
            r2 = r7
        L45:
            io.ktor.network.selector.SelectInterest r10 = io.ktor.network.selector.SelectInterest.WRITE
            r2.interestOp(r10, r3)
            io.ktor.network.selector.SelectorManager r10 = r2.getSelector()
            r4 = r2
            io.ktor.network.selector.Selectable r4 = (io.ktor.network.selector.Selectable) r4
            io.ktor.network.selector.SelectInterest r5 = io.ktor.network.selector.SelectInterest.WRITE
            r0.L$0 = r2
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r3
            java.lang.Object r10 = r10.select(r4, r5, r0)
            if (r10 != r1) goto L62
            return r1
        L62:
            java.nio.channels.DatagramChannel r10 = r2.getChannel()
            int r10 = r10.send(r8, r9)
            if (r10 != 0) goto L6d
            goto L45
        L6d:
            io.ktor.network.selector.SelectInterest r8 = io.ktor.network.selector.SelectInterest.WRITE
            r9 = 0
            r2.interestOp(r8, r9)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.DatagramSocketImpl.sendSuspend(java.nio.ByteBuffer, java.net.SocketAddress, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // io.ktor.network.sockets.DatagramWriteChannel
    public final SendChannel<Datagram> getOutgoing() {
        return this.sender;
    }

    @Override // io.ktor.network.sockets.DatagramReadChannel
    public final ReceiveChannel<Datagram> getIncoming() {
        return this.receiver;
    }

    /* JADX INFO: renamed from: io.ktor.network.sockets.DatagramSocketImpl$receiveSuspend$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0082P¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Ljava/nio/ByteBuffer;", "buffer", "Lkotlin/coroutines/Continuation;", "Lio/ktor/network/sockets/Datagram;", "continuation", "", "receiveSuspend", "(Ljava/nio/ByteBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "receiveSuspend", ColorUtilsCompanion = "DatagramSocketImpl.kt", FlutterError = "io.ktor.network.sockets.DatagramSocketImpl", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {75}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", "buffer"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DatagramSocketImpl.this.receiveSuspend(null, this);
        }

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }
    }

    /* JADX INFO: renamed from: io.ktor.network.sockets.DatagramSocketImpl$sendImpl$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lio/ktor/network/sockets/Datagram;", "datagram", "Lkotlin/coroutines/Continuation;", "", "continuation", "", "sendImpl", "(Lio/ktor/network/sockets/Datagram;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "sendImpl", ColorUtilsCompanion = "DatagramSocketImpl.kt", FlutterError = "io.ktor.network.sockets.DatagramSocketImpl", IsEnabledMessage = {}, IsEnabledMessageCompanion = {100}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class C04831 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DatagramSocketImpl.this.sendImpl(null, this);
        }

        C04831(Continuation continuation) {
            super(continuation);
        }
    }

    /* JADX INFO: renamed from: io.ktor.network.sockets.DatagramSocketImpl$sendSuspend$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0082P¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Ljava/nio/ByteBuffer;", "buffer", "Ljava/net/SocketAddress;", "address", "Lkotlin/coroutines/Continuation;", "", "continuation", "", "sendSuspend", "(Ljava/nio/ByteBuffer;Ljava/net/SocketAddress;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "sendSuspend", ColorUtilsCompanion = "DatagramSocketImpl.kt", FlutterError = "io.ktor.network.sockets.DatagramSocketImpl", IsEnabledMessage = {0, 0, 0}, IsEnabledMessageCompanion = {108}, ToggleMessage = {"L$0", "L$1", "L$2"}, ToggleMessageCompanion = {"this", "buffer", "address"})
    static final class C04841 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DatagramSocketImpl.this.sendSuspend(null, null, this);
        }

        C04841(Continuation continuation) {
            super(continuation);
        }
    }

    @Override // io.ktor.network.sockets.NIOSocketImpl, io.ktor.network.selector.SelectableBase, io.ktor.network.selector.Selectable
    public final DatagramChannel getChannel() {
        return this.channel;
    }
}
