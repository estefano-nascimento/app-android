package kotlinx.coroutines.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0017\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u001a\u0010\t\u001a\u00020\u00008\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b*\f\b\u0002\u0010\n\"\u00020\u00012\u00020\u0001"}, d2 = {"", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "IsEnabledMessage", "(Ljava/lang/Object;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "ColorUtils", "Ljava/lang/Object;", "ColorUtilsCompanion", "()Ljava/lang/Object;", "FlutterError", "Node"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LockFreeLinkedListKt {
    private static final Object ColorUtils = new Symbol("CONDITION_FALSE");

    public static final LockFreeLinkedListNode IsEnabledMessage(Object obj) {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        Removed removed = obj instanceof Removed ? (Removed) obj : null;
        if (removed != null && (lockFreeLinkedListNode = removed.ColorUtils) != null) {
            return lockFreeLinkedListNode;
        }
        Intrinsics.checkNotNull(obj, "");
        return (LockFreeLinkedListNode) obj;
    }

    public static final Object ColorUtilsCompanion() {
        return ColorUtils;
    }
}
