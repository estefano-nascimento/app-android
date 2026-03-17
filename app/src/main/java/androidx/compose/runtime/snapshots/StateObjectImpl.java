package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.AtomicInt;
import androidx.compose.runtime.snapshots.StateObject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b \u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/snapshots/StateObjectImpl;", "Landroidx/compose/runtime/snapshots/StateObject;", "<init>", "()V", "Landroidx/compose/runtime/snapshots/ReaderKind;", "p0", "", "ColorUtilsCompanion", "(I)V", "Landroidx/compose/runtime/AtomicInt;", "readerKind", "Landroidx/compose/runtime/AtomicInt;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class StateObjectImpl implements StateObject {
    public static final int $stable = 0;
    public final AtomicInt readerKind = new AtomicInt();

    public final void ColorUtilsCompanion(int p0) {
        int iColorUtilsCompanion;
        do {
            iColorUtilsCompanion = ReaderKind.ColorUtilsCompanion(this.readerKind.get());
            if ((iColorUtilsCompanion & p0) != 0) {
                return;
            }
        } while (!this.readerKind.compareAndSet(iColorUtilsCompanion, ReaderKind.ColorUtilsCompanion(iColorUtilsCompanion | p0)));
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public /* synthetic */ StateRecord IsEnabledMessageCompanion(StateRecord stateRecord, StateRecord stateRecord2, StateRecord stateRecord3) {
        return StateObject.CC.ColorUtils();
    }
}
