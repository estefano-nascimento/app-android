package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u00028\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/runtime/MovableContentState;", "", "Landroidx/compose/runtime/SlotTable;", "p0", "<init>", "(Landroidx/compose/runtime/SlotTable;)V", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/SlotTable;", "ColorUtilsCompanion", "()Landroidx/compose/runtime/SlotTable;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MovableContentState {
    private final SlotTable IsEnabledMessageCompanion;

    public MovableContentState(SlotTable slotTable) {
        this.IsEnabledMessageCompanion = slotTable;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final SlotTable getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
