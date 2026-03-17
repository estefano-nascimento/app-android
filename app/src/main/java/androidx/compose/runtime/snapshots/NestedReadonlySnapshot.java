package androidx.compose.runtime.snapshots;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0010¢\u0006\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u00018\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R(\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0011X\u0090\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u000f\u001a\u00020\u00178WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0016"}, d2 = {"Landroidx/compose/runtime/snapshots/NestedReadonlySnapshot;", "Landroidx/compose/runtime/snapshots/Snapshot;", "", "p0", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "p1", "Lkotlin/Function1;", "", "", "p2", "p3", "<init>", "(ILandroidx/compose/runtime/snapshots/SnapshotIdSet;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/snapshots/Snapshot;)V", "ColorUtilsCompanion", "()V", "ColorUtils", "IsEnabledMessage", "Landroidx/compose/runtime/snapshots/Snapshot;", "FlutterError", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function1;", "WakelockPlusApi", "()Lkotlin/jvm/functions/Function1;", "", "WakelockPlusApiCompanioncodec2", "()Z", "WakelockPlusApiCodec"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NestedReadonlySnapshot extends Snapshot {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Snapshot FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function1<Object, Unit> ColorUtilsCompanion;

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

    public NestedReadonlySnapshot(int i, SnapshotIdSet snapshotIdSet, final Function1<Object, Unit> function1, Snapshot snapshot) {
        super(i, snapshotIdSet, null);
        this.FlutterError = snapshot;
        snapshot.IsEnabledMessage();
        if (function1 != null) {
            final Function1<Object, Unit> function1WakelockPlusApi = snapshot.WakelockPlusApi();
            if (function1WakelockPlusApi != null) {
                function1 = new Function1<Object, Unit>() { // from class: androidx.compose.runtime.snapshots.NestedReadonlySnapshot$readObserver$1$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Object obj) {
                        IsEnabledMessage(obj);
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessage(Object obj) {
                        function1.invoke(obj);
                        function1WakelockPlusApi.invoke(obj);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
            }
        } else {
            function1 = snapshot.WakelockPlusApi();
        }
        this.ColorUtilsCompanion = function1;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void ColorUtilsCompanion() {
        if (this.IsEnabledMessage) {
            return;
        }
        if (getColorUtilsCompanion() != this.FlutterError.getColorUtilsCompanion()) {
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                ToggleMessage();
                WakelockPlusApiCompanionExternalSyntheticLambda1();
                Unit unit = Unit.INSTANCE;
            }
        }
        this.FlutterError.FlutterError();
        super.ColorUtilsCompanion();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final /* synthetic */ void IsEnabledMessage() {
        SnapshotStateMapKt.ColorUtils();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final /* synthetic */ void FlutterError() {
        SnapshotStateMapKt.ColorUtils();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final /* synthetic */ void IsEnabledMessageCompanion(StateObject stateObject) {
        SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda0();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final /* synthetic */ Snapshot ColorUtilsCompanion(Function1 function1) {
        return new NestedReadonlySnapshot(getColorUtilsCompanion(), getFlutterError(), function1, this.FlutterError);
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final Function1<Object, Unit> WakelockPlusApi() {
        return this.ColorUtilsCompanion;
    }
}
