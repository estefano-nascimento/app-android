package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.snapshots.SnapshotIdSet;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0010¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u000fH\u0010¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\f\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\f\u0010\u0012R$\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u00138W@QX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\f\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u00188Q@QX\u0090\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u0016\u0010\u001bR\u0014\u0010\u0016\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR\u0014\u0010\u000e\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001eR(\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0011X\u0091\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\u00078WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010 \u001a\u00020\u00018\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001eR(\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0011X\u0091\u0004¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b'\u0010!"}, d2 = {"Landroidx/compose/runtime/snapshots/TransparentObserverSnapshot;", "Landroidx/compose/runtime/snapshots/Snapshot;", "p0", "Lkotlin/Function1;", "", "", "p1", "", "p2", "p3", "<init>", "(Landroidx/compose/runtime/snapshots/Snapshot;Lkotlin/jvm/functions/Function1;Z)V", "ColorUtilsCompanion", "()V", "ColorUtils", "Landroidx/compose/runtime/snapshots/StateObject;", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/snapshots/StateObject;)V", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/Snapshot;", "", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()I", "FlutterError", "(I)V", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "CoroutineDebuggingKt", "()Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "(Landroidx/compose/runtime/snapshots/SnapshotIdSet;)V", "Z", "IsEnabledMessage", "Landroidx/compose/runtime/snapshots/Snapshot;", "Lkotlin/jvm/functions/Function1;", "WakelockPlusApi", "()Lkotlin/jvm/functions/Function1;", "ToggleMessage", "WakelockPlusApiCompanioncodec2", "()Z", "ToggleMessageCompanion", "Messages_gKt", "WakelockPlusApiCodec", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TransparentObserverSnapshot extends Snapshot {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function1<Object, Unit> ToggleMessage;
    private final boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final boolean ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Snapshot IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Snapshot WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Function1<Object, Unit> WakelockPlusApiCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransparentObserverSnapshot(Snapshot snapshot, Function1<Object, Unit> function1, boolean z) {
        Function1<Object, Unit> function1WakelockPlusApi;
        super(0, SnapshotIdSet.Companion.ColorUtils(), null);
        SnapshotIdSet.Companion companion = SnapshotIdSet.INSTANCE;
        this.IsEnabledMessage = snapshot;
        this.FlutterError = false;
        this.ColorUtils = z;
        this.ToggleMessage = SnapshotKt.FlutterError((Function1<Object, Unit>) function1, (Function1<Object, Unit>) ((snapshot == null || (function1WakelockPlusApi = snapshot.WakelockPlusApi()) == null) ? ((GlobalSnapshot) SnapshotKt.IsEnabledMessageCompanion.get()).WakelockPlusApi() : function1WakelockPlusApi), false);
        this.WakelockPlusApi = this;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0 */
    public final int getColorUtilsCompanion() {
        Snapshot snapshot = this.IsEnabledMessage;
        if (snapshot == null) {
            snapshot = (Snapshot) SnapshotKt.IsEnabledMessageCompanion.get();
        }
        return snapshot.getColorUtilsCompanion();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void FlutterError(int i) {
        SnapshotStateMapKt.ColorUtils();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: CoroutineDebuggingKt */
    public final SnapshotIdSet getFlutterError() {
        Snapshot snapshot = this.IsEnabledMessage;
        if (snapshot == null) {
            snapshot = (Snapshot) SnapshotKt.IsEnabledMessageCompanion.get();
        }
        return snapshot.getFlutterError();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void FlutterError(SnapshotIdSet snapshotIdSet) {
        SnapshotStateMapKt.ColorUtils();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final boolean WakelockPlusApiCompanioncodec2() {
        Snapshot snapshot = this.IsEnabledMessage;
        if (snapshot == null) {
            snapshot = (Snapshot) SnapshotKt.IsEnabledMessageCompanion.get();
        }
        return snapshot.WakelockPlusApiCompanioncodec2();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void IsEnabledMessageCompanion(StateObject p0) {
        Snapshot snapshot = this.IsEnabledMessage;
        if (snapshot == null) {
            snapshot = (Snapshot) SnapshotKt.IsEnabledMessageCompanion.get();
        }
        snapshot.IsEnabledMessageCompanion(p0);
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final Snapshot ColorUtilsCompanion(Function1<Object, Unit> p0) {
        Function1<Object, Unit> function1FlutterError = SnapshotKt.FlutterError((Function1<Object, Unit>) p0, (Function1<Object, Unit>) WakelockPlusApi(), true);
        if (!this.FlutterError) {
            Snapshot snapshot = this.IsEnabledMessage;
            if (snapshot == null) {
                snapshot = (Snapshot) SnapshotKt.IsEnabledMessageCompanion.get();
            }
            return SnapshotKt.ColorUtils(snapshot.ColorUtilsCompanion((Function1<Object, Unit>) null), (Function1<Object, Unit>) function1FlutterError, true);
        }
        Snapshot snapshot2 = this.IsEnabledMessage;
        if (snapshot2 == null) {
            snapshot2 = (Snapshot) SnapshotKt.IsEnabledMessageCompanion.get();
        }
        return snapshot2.ColorUtilsCompanion(function1FlutterError);
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void ColorUtils() {
        Snapshot snapshot = this.IsEnabledMessage;
        if (snapshot == null) {
            snapshot = (Snapshot) SnapshotKt.IsEnabledMessageCompanion.get();
        }
        snapshot.ColorUtils();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void ColorUtilsCompanion() {
        Snapshot snapshot;
        this.IsEnabledMessage = true;
        if (!this.ColorUtils || (snapshot = this.IsEnabledMessage) == null) {
            return;
        }
        snapshot.ColorUtilsCompanion();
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
    public final Function1<Object, Unit> WakelockPlusApiCodec() {
        return this.WakelockPlusApiCompanion;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final Function1<Object, Unit> WakelockPlusApi() {
        return this.ToggleMessage;
    }
}
