package kotlinx.coroutines.channels;

import com.appsflyer.AppsFlyerProperties;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlinx.coroutines.internal.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00000\u0002B5\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ)\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0002\b\u0019J\u0015\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\tH\u0000¢\u0006\u0002\b\u001cJ!\u0010\u001d\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0002\b\u001fJ\u0017\u0010 \u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\tH\u0000¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0016\u001a\u00020\tH\u0000¢\u0006\u0002\b$J\"\u0010%\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)H\u0016J\u0016\u0010*\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u0015J\u0017\u0010,\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\tH\u0000¢\u0006\u0004\b-\u0010\"J\u001a\u0010.\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\t2\b\u0010/\u001a\u0004\u0018\u00010\u0010H\u0002J\u001f\u00100\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\t2\b\u0010/\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0002\b1J\u001f\u00102\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u00103\u001a\u00028\u0000H\u0000¢\u0006\u0004\b4\u00105R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fX\u0082\u0004R\u0014\u0010\u0011\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u00066"}, d2 = {"Lkotlinx/coroutines/channels/ChannelSegment;", "E", "Lkotlinx/coroutines/internal/Segment;", "id", "", "prev", AppsFlyerProperties.CHANNEL, "Lkotlinx/coroutines/channels/BufferedChannel;", "pointers", "", "(JLkotlinx/coroutines/channels/ChannelSegment;Lkotlinx/coroutines/channels/BufferedChannel;I)V", "_channel", "getChannel", "()Lkotlinx/coroutines/channels/BufferedChannel;", "data", "Lkotlinx/atomicfu/AtomicArray;", "", "numberOfSlots", "getNumberOfSlots", "()I", "casState", "", FirebaseAnalytics.Param.INDEX, Constants.MessagePayloadKeys.FROM, "to", "casState$kotlinx_coroutines_core", "cleanElement", "", "cleanElement$kotlinx_coroutines_core", "getAndSetState", "update", "getAndSetState$kotlinx_coroutines_core", "getElement", "getElement$kotlinx_coroutines_core", "(I)Ljava/lang/Object;", "getState", "getState$kotlinx_coroutines_core", "onCancellation", "cause", "", "context", "Lkotlin/coroutines/CoroutineContext;", "onCancelledRequest", "receiver", "retrieveElement", "retrieveElement$kotlinx_coroutines_core", "setElementLazy", "value", "setState", "setState$kotlinx_coroutines_core", "storeElement", "element", "storeElement$kotlinx_coroutines_core", "(ILjava/lang/Object;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ChannelSegment<E> extends Segment<ChannelSegment<E>> {
    final AtomicReferenceArray FlutterError;
    final BufferedChannel<E> IsEnabledMessageCompanion;

    public ChannelSegment(long j, ChannelSegment<E> channelSegment, BufferedChannel<E> bufferedChannel, int i) {
        super(j, channelSegment, i);
        this.IsEnabledMessageCompanion = bufferedChannel;
        this.FlutterError = new AtomicReferenceArray(BufferedChannelKt.ColorUtils * 2);
    }

    @Override // kotlinx.coroutines.internal.Segment
    public final int IsEnabledMessage() {
        return BufferedChannelKt.ColorUtils;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0067, code lost:
    
        r8.FlutterError.lazySet(r2, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006c, code lost:
    
        if (r0 == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006e, code lost:
    
        r9 = r8.IsEnabledMessageCompanion;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r9);
        r9 = r9.Messages_gKt;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0075, code lost:
    
        if (r9 == null) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
    
        kotlinx.coroutines.internal.OnUndeliveredElementKt.FlutterError(r9, r1, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:?, code lost:
    
        return;
     */
    @Override // kotlinx.coroutines.internal.Segment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(int r9, kotlin.coroutines.CoroutineContext r10) {
        /*
            r8 = this;
            int r0 = kotlinx.coroutines.channels.BufferedChannelKt.ColorUtils
            if (r9 < r0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 == 0) goto Lc
            int r1 = kotlinx.coroutines.channels.BufferedChannelKt.ColorUtils
            int r9 = r9 - r1
        Lc:
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r8.FlutterError
            int r2 = r9 * 2
            java.lang.Object r1 = r1.get(r2)
        L14:
            java.util.concurrent.atomic.AtomicReferenceArray r3 = r8.FlutterError
            int r4 = r2 + 1
            java.lang.Object r3 = r3.get(r4)
            boolean r5 = r3 instanceof kotlinx.coroutines.Waiter
            r6 = 0
            if (r5 != 0) goto L7b
            boolean r5 = r3 instanceof kotlinx.coroutines.channels.WaiterEB
            if (r5 != 0) goto L7b
            kotlinx.coroutines.internal.Symbol r4 = kotlinx.coroutines.channels.BufferedChannelKt.WakelockPlusApi()
            if (r3 == r4) goto L67
            kotlinx.coroutines.internal.Symbol r4 = kotlinx.coroutines.channels.BufferedChannelKt.ToggleMessageCompanion()
            if (r3 == r4) goto L67
            kotlinx.coroutines.internal.Symbol r4 = kotlinx.coroutines.channels.BufferedChannelKt.WakelockPlusApiCompanionExternalSyntheticLambda1()
            if (r3 == r4) goto L14
            kotlinx.coroutines.internal.Symbol r4 = kotlinx.coroutines.channels.BufferedChannelKt.WakelockPlusApiCompanionExternalSyntheticLambda0()
            if (r3 == r4) goto L14
            kotlinx.coroutines.internal.Symbol r9 = kotlinx.coroutines.channels.BufferedChannelKt.IsEnabledMessageCompanion()
            if (r3 == r9) goto L66
            kotlinx.coroutines.internal.Symbol r9 = kotlinx.coroutines.channels.BufferedChannelKt.IsEnabledMessageCompanion
            if (r3 == r9) goto L66
            kotlinx.coroutines.internal.Symbol r9 = kotlinx.coroutines.channels.BufferedChannelKt._BOUNDARY()
            if (r3 != r9) goto L4e
            return
        L4e:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "unexpected state: "
            r9.<init>(r10)
            r9.append(r3)
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r9 = r9.toString()
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        L66:
            return
        L67:
            java.util.concurrent.atomic.AtomicReferenceArray r9 = r8.FlutterError
            r9.lazySet(r2, r6)
            if (r0 == 0) goto L7a
            kotlinx.coroutines.channels.BufferedChannel<E> r9 = r8.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r9 = r9.Messages_gKt
            if (r9 == 0) goto L7a
            kotlinx.coroutines.internal.OnUndeliveredElementKt.FlutterError(r9, r1, r10)
        L7a:
            return
        L7b:
            if (r0 == 0) goto L82
            kotlinx.coroutines.internal.Symbol r5 = kotlinx.coroutines.channels.BufferedChannelKt.WakelockPlusApi()
            goto L86
        L82:
            kotlinx.coroutines.internal.Symbol r5 = kotlinx.coroutines.channels.BufferedChannelKt.ToggleMessageCompanion()
        L86:
            java.util.concurrent.atomic.AtomicReferenceArray r7 = r8.FlutterError
            boolean r3 = com.google.common.util.concurrent.Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(r7, r4, r3, r5)
            if (r3 == 0) goto L14
            java.util.concurrent.atomic.AtomicReferenceArray r3 = r8.FlutterError
            r3.lazySet(r2, r6)
            r2 = r0 ^ 1
            if (r2 == 0) goto La7
            kotlinx.coroutines.channels.BufferedChannel<E> r2 = r8.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            long r3 = r8.Messages_gKt
            int r5 = kotlinx.coroutines.channels.BufferedChannelKt.ColorUtils
            long r5 = (long) r5
            long r3 = r3 * r5
            long r5 = (long) r9
            long r3 = r3 + r5
            r2.IsEnabledMessageCompanion(r3)
        La7:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r9 = kotlinx.coroutines.internal.Segment.ColorUtils
            int r9 = r9.incrementAndGet(r8)
            int r2 = r8.IsEnabledMessage()
            if (r9 != r2) goto Lb6
            r8.FlutterError()
        Lb6:
            if (r0 == 0) goto Lc4
            kotlinx.coroutines.channels.BufferedChannel<E> r9 = r8.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r9 = r9.Messages_gKt
            if (r9 == 0) goto Lc4
            kotlinx.coroutines.internal.OnUndeliveredElementKt.FlutterError(r9, r1, r10)
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelSegment.FlutterError(int, kotlin.coroutines.CoroutineContext):void");
    }
}
