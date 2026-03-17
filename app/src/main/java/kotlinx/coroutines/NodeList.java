package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.LockFreeLinkedListHead;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.OpDescriptor;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00008WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f"}, d2 = {"Lkotlinx/coroutines/NodeList;", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "Lkotlinx/coroutines/Incomplete;", "<init>", "()V", "", "p0", "ColorUtils", "(Ljava/lang/String;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "", "T_", "()Z", "IsEnabledMessageCompanion", "()Lkotlinx/coroutines/NodeList;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NodeList extends LockFreeLinkedListHead implements Incomplete {
    @Override // kotlinx.coroutines.Incomplete
    public final NodeList IsEnabledMessageCompanion() {
        return this;
    }

    @Override // kotlinx.coroutines.Incomplete
    public final boolean T_() {
        return true;
    }

    public final String ColorUtils(String p0) {
        Object obj;
        StringBuilder sb = new StringBuilder("List{");
        sb.append(p0);
        sb.append("}[");
        NodeList nodeList = this;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = LockFreeLinkedListNode.ColorUtils;
        while (true) {
            obj = atomicReferenceFieldUpdater.get(nodeList);
            if (!(obj instanceof OpDescriptor)) {
                break;
            }
            ((OpDescriptor) obj).IsEnabledMessageCompanion(nodeList);
        }
        Intrinsics.checkNotNull(obj, "");
        boolean z = true;
        for (LockFreeLinkedListNode lockFreeLinkedListNodeWakelockPlusApiCompanion = (LockFreeLinkedListNode) obj; !Intrinsics.areEqual(lockFreeLinkedListNodeWakelockPlusApiCompanion, nodeList); lockFreeLinkedListNodeWakelockPlusApiCompanion = lockFreeLinkedListNodeWakelockPlusApiCompanion.WakelockPlusApiCompanion()) {
            if (lockFreeLinkedListNodeWakelockPlusApiCompanion instanceof JobNode) {
                JobNode jobNode = (JobNode) lockFreeLinkedListNodeWakelockPlusApiCompanion;
                if (z) {
                    z = false;
                } else {
                    sb.append(", ");
                }
                sb.append(jobNode);
            }
        }
        sb.append("]");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public final String toString() {
        return DebugKt.FlutterError() ? ColorUtils("Active") : super.toString();
    }
}
