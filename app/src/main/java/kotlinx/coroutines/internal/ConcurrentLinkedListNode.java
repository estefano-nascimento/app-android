package kotlinx.coroutines.internal;

import androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import io.ktor.http.LinkHeader;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.internal.ConcurrentLinkedListNode;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0006\b \u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00002\u00020\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u000eJ\u001e\u0010\u001a\u001a\u0004\u0018\u00018\u00002\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0086\b¢\u0006\u0002\u0010\u001eJ\u0006\u0010\u001f\u001a\u00020\u0018J\u0013\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00028\u0000¢\u0006\u0002\u0010\"R\u0011\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0006X\u0082\u0004R\u0011\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0006X\u0082\u0004R\u0016\u0010\b\u001a\u0004\u0018\u00018\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00028\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0012\u0010\r\u001a\u00020\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0011\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\nR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0003\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\n¨\u0006#"}, d2 = {"Lkotlinx/coroutines/internal/ConcurrentLinkedListNode;", CoreConstants.Wrapper.Type.NONE, "", "prev", "(Lkotlinx/coroutines/internal/ConcurrentLinkedListNode;)V", "_next", "Lkotlinx/atomicfu/AtomicRef;", "_prev", "aliveSegmentLeft", "getAliveSegmentLeft", "()Lkotlinx/coroutines/internal/ConcurrentLinkedListNode;", "aliveSegmentRight", "getAliveSegmentRight", "isRemoved", "", "()Z", "isTail", LinkHeader.Rel.Next, "getNext", "nextOrClosed", "getNextOrClosed", "()Ljava/lang/Object;", "getPrev", "cleanPrev", "", "markAsClosed", "nextOrIfClosed", "onClosedAction", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/internal/ConcurrentLinkedListNode;", ProductAction.ACTION_REMOVE, "trySetNext", "value", "(Lkotlinx/coroutines/internal/ConcurrentLinkedListNode;)Z", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class ConcurrentLinkedListNode<N extends ConcurrentLinkedListNode<N>> {
    static final AtomicReferenceFieldUpdater ColorUtilsCompanion = AtomicReferenceFieldUpdater.newUpdater(ConcurrentLinkedListNode.class, Object.class, "_next");
    public static final AtomicReferenceFieldUpdater IsEnabledMessage = AtomicReferenceFieldUpdater.newUpdater(ConcurrentLinkedListNode.class, Object.class, "_prev");

    @Volatile
    private volatile Object _next;

    @Volatile
    private volatile Object _prev;

    public abstract boolean ColorUtils();

    public ConcurrentLinkedListNode(N n) {
        this._prev = n;
    }

    public static final /* synthetic */ Object ColorUtils(ConcurrentLinkedListNode concurrentLinkedListNode) {
        return ColorUtilsCompanion.get(concurrentLinkedListNode);
    }

    public final void FlutterError() {
        Object obj;
        if (DebugKt.IsEnabledMessage() && !ColorUtils() && !IsEnabledMessageCompanion()) {
            throw new AssertionError();
        }
        if (IsEnabledMessageCompanion()) {
            return;
        }
        while (true) {
            ConcurrentLinkedListNode concurrentLinkedListNodeIsEnabledMessage = IsEnabledMessage();
            ConcurrentLinkedListNode concurrentLinkedListNodeColorUtilsCompanion = ColorUtilsCompanion();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = IsEnabledMessage;
            do {
                obj = atomicReferenceFieldUpdater.get(concurrentLinkedListNodeColorUtilsCompanion);
            } while (!AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReferenceFieldUpdater, concurrentLinkedListNodeColorUtilsCompanion, obj, ((ConcurrentLinkedListNode) obj) == null ? null : concurrentLinkedListNodeIsEnabledMessage));
            if (concurrentLinkedListNodeIsEnabledMessage != null) {
                ColorUtilsCompanion.set(concurrentLinkedListNodeIsEnabledMessage, concurrentLinkedListNodeColorUtilsCompanion);
            }
            if (!concurrentLinkedListNodeColorUtilsCompanion.ColorUtils() || concurrentLinkedListNodeColorUtilsCompanion.IsEnabledMessageCompanion()) {
                if (concurrentLinkedListNodeIsEnabledMessage == null || !concurrentLinkedListNodeIsEnabledMessage.ColorUtils()) {
                    return;
                }
            }
        }
    }

    private final N IsEnabledMessage() {
        N n = (N) IsEnabledMessage.get(this);
        while (n != null && n.ColorUtils()) {
            n = (N) IsEnabledMessage.get(n);
        }
        return n;
    }

    private final N ColorUtilsCompanion() {
        if (DebugKt.IsEnabledMessage()) {
            Object obj = ColorUtilsCompanion.get(this);
            if (!(!((obj == ConcurrentLinkedListKt.IsEnabledMessageCompanion ? null : (ConcurrentLinkedListNode) obj) == null))) {
                throw new AssertionError();
            }
        }
        Object obj2 = ColorUtilsCompanion.get(this);
        N n = obj2 == ConcurrentLinkedListKt.IsEnabledMessageCompanion ? null : (N) obj2;
        Intrinsics.checkNotNull(n);
        while (n.ColorUtils()) {
            Object obj3 = ColorUtilsCompanion.get(n);
            ConcurrentLinkedListNode concurrentLinkedListNode = obj3 == ConcurrentLinkedListKt.IsEnabledMessageCompanion ? null : (ConcurrentLinkedListNode) obj3;
            if (concurrentLinkedListNode == null) {
                return n;
            }
            n = (N) concurrentLinkedListNode;
        }
        return n;
    }

    public final boolean IsEnabledMessageCompanion() {
        Object obj = ColorUtilsCompanion.get(this);
        return (obj == ConcurrentLinkedListKt.IsEnabledMessageCompanion ? null : (ConcurrentLinkedListNode) obj) == null;
    }
}
