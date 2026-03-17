package kotlinx.coroutines.channels;

import com.dynatrace.android.agent.Global;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.selects.SelectInstance;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0002./B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0014\u001a\u00020\u00132\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b2\u0006\u0010\u0005\u001a\u00028\u0000H\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u001cR\u0014\u0010\f\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001dR\u0014\u0010\u000e\u001a\u00020\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010 R\u0018\u0010\u0016\u001a\u00060!j\u0002`\"8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010#R<\u0010\n\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110$j\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011`%8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\"\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020(8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0011\u0010&\u001a\u00028\u00008G¢\u0006\u0006\u001a\u0004\b,\u0010-\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/coroutines/channels/BroadcastChannelImpl;", "E", "Lkotlinx/coroutines/channels/BufferedChannel;", "Lkotlinx/coroutines/channels/BroadcastChannel;", "", "p0", "<init>", "()V", "", "", "ColorUtils", "(Ljava/lang/Throwable;)Z", "ColorUtilsCompanion", "Lkotlinx/coroutines/channels/ReceiveChannel;", "IsEnabledMessageCompanion", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "Lkotlinx/coroutines/selects/SelectInstance;", "", "p1", "", "FlutterError", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", "IsEnabledMessage", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "Lkotlinx/coroutines/channels/ChannelResult;", "(Ljava/lang/Object;)Ljava/lang/Object;", "I", "W_", "()Z", "Ljava/lang/Object;", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/FlutterError;", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/HashMap;", "Lkotlin/collections/IsEnabledMessage;", "WakelockPlusApi", "Ljava/util/HashMap;", "", "ToggleMessage", "Ljava/util/List;", "ToggleMessageCompanion", "ICustomTabsService", "()Ljava/lang/Object;", "SubscriberBuffered", "SubscriberConflated"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BroadcastChannelImpl<E> extends BufferedChannel<E> implements BroadcastChannel<E> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ReentrantLock IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Object FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private List<? extends BufferedChannel<E>> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final HashMap<SelectInstance<?>, Object> ColorUtils;

    public static final /* synthetic */ void IsEnabledMessageCompanion(BroadcastChannelImpl broadcastChannelImpl, ReceiveChannel receiveChannel) {
        ReentrantLock reentrantLock = broadcastChannelImpl.IsEnabledMessage;
        reentrantLock.lock();
        try {
            List<? extends BufferedChannel<E>> list = broadcastChannelImpl.ToggleMessageCompanion;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                BufferedChannel bufferedChannel = (Object) it.next();
                if (bufferedChannel != receiveChannel) {
                    arrayList.add(bufferedChannel);
                }
            }
            broadcastChannelImpl.ToggleMessageCompanion = arrayList;
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public BroadcastChannelImpl() {
        super(0, null);
        this.ColorUtilsCompanion = -1;
        this.IsEnabledMessage = new ReentrantLock();
        this.ToggleMessageCompanion = CollectionsKt.emptyList();
        this.FlutterError = BroadcastChannelKt.IsEnabledMessageCompanion;
        this.ColorUtils = new HashMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x007d -> B:28:0x0080). Please report as a decompilation issue!!! */
    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(E r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof kotlinx.coroutines.channels.BroadcastChannelImpl$send$1
            if (r0 == 0) goto L14
            r0 = r8
            kotlinx.coroutines.channels.BroadcastChannelImpl$send$1 r0 = (kotlinx.coroutines.channels.BroadcastChannelImpl$send$1) r0
            int r1 = r0.FlutterError
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.FlutterError
            int r8 = r8 + r2
            r0.FlutterError = r8
            goto L19
        L14:
            kotlinx.coroutines.channels.BroadcastChannelImpl$send$1 r0 = new kotlinx.coroutines.channels.BroadcastChannelImpl$send$1
            r0.<init>(r6, r8)
        L19:
            java.lang.Object r8 = r0.IsEnabledMessageCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.FlutterError
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r7 = r0.ColorUtils
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r2 = r0.IsEnabledMessage
            java.lang.Object r4 = r0.ColorUtilsCompanion
            kotlinx.coroutines.channels.BroadcastChannelImpl r4 = (kotlinx.coroutines.channels.BroadcastChannelImpl) r4
            kotlin.ResultKt.throwOnFailure(r8)
            goto L80
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            java.util.concurrent.locks.ReentrantLock r8 = r6.IsEnabledMessage
            java.util.concurrent.locks.Lock r8 = (java.util.concurrent.locks.Lock) r8
            r8.lock()
            boolean r2 = r6.W_()     // Catch: java.lang.Throwable -> L9e
            if (r2 != 0) goto L99
            int r2 = r6.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L9e
            r4 = -1
            if (r2 != r4) goto L53
            r6.FlutterError = r7     // Catch: java.lang.Throwable -> L9e
        L53:
            java.util.List<? extends kotlinx.coroutines.channels.BufferedChannel<E>> r2 = r6.ToggleMessageCompanion     // Catch: java.lang.Throwable -> L9e
            r8.unlock()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r8 = r2.iterator()
            r4 = r6
            r5 = r8
            r8 = r7
            r7 = r5
        L62:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L96
            java.lang.Object r2 = r7.next()
            kotlinx.coroutines.channels.BufferedChannel r2 = (kotlinx.coroutines.channels.BufferedChannel) r2
            r0.ColorUtilsCompanion = r4
            r0.IsEnabledMessage = r8
            r0.ColorUtils = r7
            r0.FlutterError = r3
            java.lang.Object r2 = r2.ColorUtilsCompanion(r8, r0)
            if (r2 != r1) goto L7d
            return r1
        L7d:
            r5 = r2
            r2 = r8
            r8 = r5
        L80:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L94
            boolean r8 = r4.W_()
            if (r8 != 0) goto L8f
            goto L94
        L8f:
            java.lang.Throwable r7 = r4.Messages_gKt()
            throw r7
        L94:
            r8 = r2
            goto L62
        L96:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L99:
            java.lang.Throwable r7 = r6.Messages_gKt()     // Catch: java.lang.Throwable -> L9e
            throw r7     // Catch: java.lang.Throwable -> L9e
        L9e:
            r7 = move-exception
            r8.unlock()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BroadcastChannelImpl.IsEnabledMessage(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlinx/coroutines/channels/BroadcastChannelImpl$SubscriberBuffered;", "Lkotlinx/coroutines/channels/BufferedChannel;", "<init>", "(Lkotlinx/coroutines/channels/BroadcastChannelImpl;)V", "", "p0", "", "FlutterError", "(Ljava/lang/Throwable;)Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class SubscriberBuffered extends BufferedChannel<E> {
        /* JADX INFO: Access modifiers changed from: private */
        @Override // kotlinx.coroutines.channels.BufferedChannel
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public boolean ColorUtils(Throwable p0) {
            ReentrantLock reentrantLock = ((BroadcastChannelImpl) BroadcastChannelImpl.this).IsEnabledMessage;
            BroadcastChannelImpl<E> broadcastChannelImpl = BroadcastChannelImpl.this;
            ReentrantLock reentrantLock2 = reentrantLock;
            reentrantLock2.lock();
            try {
                BroadcastChannelImpl.IsEnabledMessageCompanion(broadcastChannelImpl, this);
                return super.ColorUtils(p0);
            } finally {
                reentrantLock2.unlock();
            }
        }

        public SubscriberBuffered() {
            super(BroadcastChannelImpl.this.ColorUtilsCompanion);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/channels/BroadcastChannelImpl$SubscriberConflated;", "Lkotlinx/coroutines/channels/ConflatedBufferedChannel;", "<init>", "(Lkotlinx/coroutines/channels/BroadcastChannelImpl;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class SubscriberConflated extends ConflatedBufferedChannel<E> {
        public SubscriberConflated() {
            super(1, BufferOverflow.DROP_OLDEST, null, 4, null);
        }

        @Override // kotlinx.coroutines.channels.BufferedChannel
        public final /* synthetic */ boolean ColorUtils(Throwable th) {
            BroadcastChannelImpl.IsEnabledMessageCompanion(BroadcastChannelImpl.this, this);
            return super.ColorUtils(th);
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        if (this.FlutterError != BroadcastChannelKt.IsEnabledMessageCompanion) {
            StringBuilder sb2 = new StringBuilder("CONFLATED_ELEMENT=");
            sb2.append(this.FlutterError);
            sb2.append("; ");
            string = sb2.toString();
        } else {
            string = "";
        }
        sb.append(string);
        sb.append("BROADCAST=<");
        sb.append(super.toString());
        sb.append(">; SUBSCRIBERS=");
        sb.append(CollectionsKt.joinToString$default(this.ToggleMessageCompanion, Global.SEMICOLON, "<", ">", 0, null, null, 56, null));
        return sb.toString();
    }

    @Override // kotlinx.coroutines.channels.BroadcastChannel
    public final ReceiveChannel<E> IsEnabledMessageCompanion() {
        ReentrantLock reentrantLock = this.IsEnabledMessage;
        reentrantLock.lock();
        try {
            BufferedChannel subscriberConflated = this.ColorUtilsCompanion == -1 ? new SubscriberConflated() : new SubscriberBuffered();
            if (W_() && this.FlutterError == BroadcastChannelKt.IsEnabledMessageCompanion) {
                subscriberConflated.ColorUtilsCompanion((Throwable) BufferedChannel.FlutterError.get(this));
                return subscriberConflated;
            }
            if (this.FlutterError != BroadcastChannelKt.IsEnabledMessageCompanion) {
                subscriberConflated.ColorUtilsCompanion(ICustomTabsService());
            }
            this.ToggleMessageCompanion = CollectionsKt.plus((Collection<? extends BufferedChannel>) this.ToggleMessageCompanion, subscriberConflated);
            reentrantLock.unlock();
            return subscriberConflated;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    public final Object ColorUtilsCompanion(E p0) {
        ReentrantLock reentrantLock = this.IsEnabledMessage;
        reentrantLock.lock();
        try {
            if (W_()) {
                return super.ColorUtilsCompanion(p0);
            }
            List<? extends BufferedChannel<E>> list = this.ToggleMessageCompanion;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((BufferedChannel) it.next())._CREATION()) {
                        ChannelResult.Companion companion = ChannelResult.INSTANCE;
                        return ChannelResult.Companion.ColorUtilsCompanion();
                    }
                }
            }
            if (this.ColorUtilsCompanion == -1) {
                this.FlutterError = p0;
            }
            Iterator<T> it2 = this.ToggleMessageCompanion.iterator();
            while (it2.hasNext()) {
                ((BufferedChannel) it2.next()).ColorUtilsCompanion(p0);
            }
            ChannelResult.Companion companion2 = ChannelResult.INSTANCE;
            return ChannelResult.Companion.ColorUtils(Unit.INSTANCE);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    protected final void FlutterError(SelectInstance<?> p0, Object p1) {
        ReentrantLock reentrantLock = this.IsEnabledMessage;
        reentrantLock.lock();
        try {
            Object objRemove = this.ColorUtils.remove(p0);
            if (objRemove != null) {
                p0.IsEnabledMessage(objRemove);
                return;
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(CoroutineScopeKt.IsEnabledMessage(p0.getIsEnabledMessage()), null, CoroutineStart.UNDISPATCHED, new BroadcastChannelImpl$registerSelectForSend$2(this, p1, p0, null), 1, null);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    public final boolean ColorUtilsCompanion(Throwable p0) {
        ReentrantLock reentrantLock = this.IsEnabledMessage;
        reentrantLock.lock();
        try {
            Iterator<T> it = this.ToggleMessageCompanion.iterator();
            while (it.hasNext()) {
                ((BufferedChannel) it.next()).ColorUtilsCompanion(p0);
            }
            List<? extends BufferedChannel<E>> list = this.ToggleMessageCompanion;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                BufferedChannel bufferedChannel = (Object) it2.next();
                if (bufferedChannel.WakelockPlusApiCodec()) {
                    arrayList.add(bufferedChannel);
                }
            }
            this.ToggleMessageCompanion = arrayList;
            return super.ColorUtilsCompanion(p0);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    public final boolean ColorUtils(Throwable p0) {
        ReentrantLock reentrantLock = this.IsEnabledMessage;
        reentrantLock.lock();
        try {
            Iterator<T> it = this.ToggleMessageCompanion.iterator();
            while (it.hasNext()) {
                ((BufferedChannel) it.next()).ColorUtils(p0);
            }
            this.FlutterError = BroadcastChannelKt.IsEnabledMessageCompanion;
            return super.ColorUtils(p0);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel, kotlinx.coroutines.channels.SendChannel
    public final boolean W_() {
        ReentrantLock reentrantLock = this.IsEnabledMessage;
        reentrantLock.lock();
        try {
            return super.W_();
        } finally {
            reentrantLock.unlock();
        }
    }

    private E ICustomTabsService() throws Throwable {
        ReentrantLock reentrantLock = this.IsEnabledMessage;
        reentrantLock.lock();
        try {
            if (W_()) {
                Throwable th = (Throwable) BufferedChannel.FlutterError.get(this);
                if (th == null) {
                    throw new IllegalStateException("This broadcast channel is closed");
                }
                throw th;
            }
            if (this.FlutterError != BroadcastChannelKt.IsEnabledMessageCompanion) {
                return (E) this.FlutterError;
            }
            throw new IllegalStateException("No value".toString());
        } finally {
            reentrantLock.unlock();
        }
    }
}
