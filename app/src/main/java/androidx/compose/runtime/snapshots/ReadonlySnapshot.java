package androidx.compose.runtime.snapshots;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B/\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\bH\u0010¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0011H\u0010¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\f\u001a\u00020\u00012\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\f\u0010\u0014R(\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0011X\u0090\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0010\u001a\u00020\u00188WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\f\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\"\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0017"}, d2 = {"Landroidx/compose/runtime/snapshots/ReadonlySnapshot;", "Landroidx/compose/runtime/snapshots/Snapshot;", "", "p0", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "p1", "Lkotlin/Function1;", "", "", "p2", "<init>", "(ILandroidx/compose/runtime/snapshots/SnapshotIdSet;Lkotlin/jvm/functions/Function1;)V", "ColorUtilsCompanion", "()V", "IsEnabledMessage", "FlutterError", "ColorUtils", "Landroidx/compose/runtime/snapshots/StateObject;", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/snapshots/StateObject;)V", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/Snapshot;", "Lkotlin/jvm/functions/Function1;", "WakelockPlusApi", "()Lkotlin/jvm/functions/Function1;", "", "WakelockPlusApiCompanioncodec2", "()Z", "I", "WakelockPlusApiCodec"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ReadonlySnapshot extends Snapshot {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function1<Object, Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void ColorUtils() {
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final Function1<Object, Unit> WakelockPlusApiCodec() {
        return null;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final boolean WakelockPlusApiCompanioncodec2() {
        return true;
    }

    public ReadonlySnapshot(int i, SnapshotIdSet snapshotIdSet, Function1<Object, Unit> function1) {
        super(i, snapshotIdSet, null);
        this.IsEnabledMessage = function1;
        this.ColorUtilsCompanion = 1;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final Snapshot ColorUtilsCompanion(Function1<Object, Unit> p0) {
        ReadonlySnapshot readonlySnapshot = this;
        SnapshotKt.IsEnabledMessage(readonlySnapshot);
        return new NestedReadonlySnapshot(getColorUtilsCompanion(), getFlutterError(), p0, readonlySnapshot);
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void IsEnabledMessageCompanion(StateObject p0) {
        SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda0();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void ColorUtilsCompanion() {
        if (this.IsEnabledMessage) {
            return;
        }
        int i = this.ColorUtilsCompanion - 1;
        this.ColorUtilsCompanion = i;
        if (i == 0) {
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                ToggleMessage();
                WakelockPlusApiCompanionExternalSyntheticLambda1();
                Unit unit = Unit.INSTANCE;
            }
        }
        super.ColorUtilsCompanion();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void FlutterError() {
        int i = this.ColorUtilsCompanion - 1;
        this.ColorUtilsCompanion = i;
        if (i == 0) {
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                ToggleMessage();
                WakelockPlusApiCompanionExternalSyntheticLambda1();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void IsEnabledMessage() {
        this.ColorUtilsCompanion++;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final Function1<Object, Unit> WakelockPlusApi() {
        return this.IsEnabledMessage;
    }
}
