package kotlinx.coroutines.internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\n\u0018\u00002\u00020\u0001"}, d2 = {"Lkotlinx/coroutines/internal/LockFreeLinkedListNode$makeCondAddOp$1;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;"}, k = 1, mv = {1, 8, 0}, xi = 176)
public final class LockFreeLinkedListNode$makeCondAddOp$1 extends LockFreeLinkedListNode.CondAddOp {
    final /* synthetic */ Function0<Boolean> IsEnabledMessage;

    @Override // kotlinx.coroutines.internal.AtomicOp
    public final /* synthetic */ Object ColorUtils(LockFreeLinkedListNode lockFreeLinkedListNode) {
        if (this.IsEnabledMessage.invoke().booleanValue()) {
            return null;
        }
        return LockFreeLinkedListKt.ColorUtilsCompanion();
    }
}
