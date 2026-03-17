package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.snapshots.SnapshotIdSet;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0010¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u000e\u0010\u0014J;\u0010\u000e\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u0015J%\u0010\u0010\u001a\u00020\u00162\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0017R$\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u00188W@QX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u0010\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u001d8Q@QX\u0090\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b\u001b\u0010 R\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R4\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010#2\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010#8Q@WX\u0090\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b\u0012\u0010&R\u0014\u0010\u000e\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b(\u0010\"R\u0016\u0010+\u001a\u0004\u0018\u00010\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010(\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R$\u0010)\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u00188Q@QX\u0090\u000e¢\u0006\f\u001a\u0004\b.\u0010\u001a\"\u0004\b\u000e\u0010\u001c"}, d2 = {"Landroidx/compose/runtime/snapshots/TransparentObserverMutableSnapshot;", "Landroidx/compose/runtime/snapshots/MutableSnapshot;", "p0", "Lkotlin/Function1;", "", "", "p1", "p2", "", "p3", "p4", "<init>", "(Landroidx/compose/runtime/snapshots/MutableSnapshot;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZZ)V", "Landroidx/compose/runtime/snapshots/SnapshotApplyResult;", "IsEnabledMessageCompanion", "()Landroidx/compose/runtime/snapshots/SnapshotApplyResult;", "ColorUtilsCompanion", "()V", "ColorUtils", "Landroidx/compose/runtime/snapshots/StateObject;", "(Landroidx/compose/runtime/snapshots/StateObject;)V", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/MutableSnapshot;", "Landroidx/compose/runtime/snapshots/Snapshot;", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/Snapshot;", "", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()I", "FlutterError", "(I)V", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "CoroutineDebuggingKt", "()Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "(Landroidx/compose/runtime/snapshots/SnapshotIdSet;)V", "Messages_gKt", "Z", "Landroidx/compose/runtime/collection/IdentityArraySet;", "WakelockPlusApiCompanion", "()Landroidx/compose/runtime/collection/IdentityArraySet;", "(Landroidx/compose/runtime/collection/IdentityArraySet;)V", "IsEnabledMessage", "ToggleMessageCompanion", "ToggleMessage", "Landroidx/compose/runtime/snapshots/MutableSnapshot;", "WakelockPlusApi", "WakelockPlusApiCompanioncodec2", "()Z", "ArtificialStackFrames"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TransparentObserverMutableSnapshot extends MutableSnapshot {

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final boolean ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final MutableSnapshot WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion;

    /* JADX WARN: Illegal instructions before constructor call */
    public TransparentObserverMutableSnapshot(MutableSnapshot mutableSnapshot, Function1<Object, Unit> function1, Function1<Object, Unit> function12, boolean z, boolean z2) {
        Function1<Object, Unit> function1WakelockPlusApiCodec;
        Function1<Object, Unit> function1WakelockPlusApi;
        SnapshotIdSet.Companion companion = SnapshotIdSet.INSTANCE;
        super(0, SnapshotIdSet.Companion.ColorUtils(), SnapshotKt.FlutterError((Function1<Object, Unit>) function1, (Function1<Object, Unit>) ((mutableSnapshot == null || (function1WakelockPlusApi = mutableSnapshot.WakelockPlusApi()) == null) ? ((GlobalSnapshot) SnapshotKt.IsEnabledMessageCompanion.get()).WakelockPlusApi() : function1WakelockPlusApi), z), SnapshotKt.FlutterError(function12, (mutableSnapshot == null || (function1WakelockPlusApiCodec = mutableSnapshot.WakelockPlusApiCodec()) == null) ? ((GlobalSnapshot) SnapshotKt.IsEnabledMessageCompanion.get()).WakelockPlusApiCodec() : function1WakelockPlusApiCodec));
        this.WakelockPlusApi = mutableSnapshot;
        this.ColorUtils = z;
        this.IsEnabledMessageCompanion = z2;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0 */
    public final int getColorUtilsCompanion() {
        MutableSnapshot mutableSnapshot = this.WakelockPlusApi;
        if (mutableSnapshot == null) {
            mutableSnapshot = (MutableSnapshot) SnapshotKt.IsEnabledMessageCompanion.get();
        }
        return mutableSnapshot.getColorUtilsCompanion();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void FlutterError(int i) {
        SnapshotStateMapKt.ColorUtils();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: CoroutineDebuggingKt */
    public final SnapshotIdSet getFlutterError() {
        MutableSnapshot mutableSnapshot = this.WakelockPlusApi;
        if (mutableSnapshot == null) {
            mutableSnapshot = (MutableSnapshot) SnapshotKt.IsEnabledMessageCompanion.get();
        }
        return mutableSnapshot.getFlutterError();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void FlutterError(SnapshotIdSet snapshotIdSet) {
        SnapshotStateMapKt.ColorUtils();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    public final IdentityArraySet<StateObject> WakelockPlusApiCompanion() {
        MutableSnapshot mutableSnapshot = this.WakelockPlusApi;
        if (mutableSnapshot == null) {
            mutableSnapshot = (MutableSnapshot) SnapshotKt.IsEnabledMessageCompanion.get();
        }
        return mutableSnapshot.WakelockPlusApiCompanion();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    public final void ColorUtils(IdentityArraySet<StateObject> identityArraySet) {
        SnapshotStateMapKt.ColorUtils();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: ArtificialStackFrames */
    public final int getToggleMessage() {
        MutableSnapshot mutableSnapshot = this.WakelockPlusApi;
        if (mutableSnapshot == null) {
            mutableSnapshot = (MutableSnapshot) SnapshotKt.IsEnabledMessageCompanion.get();
        }
        return mutableSnapshot.getToggleMessage();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final void IsEnabledMessageCompanion(int i) {
        MutableSnapshot mutableSnapshot = this.WakelockPlusApi;
        if (mutableSnapshot == null) {
            mutableSnapshot = (MutableSnapshot) SnapshotKt.IsEnabledMessageCompanion.get();
        }
        mutableSnapshot.IsEnabledMessageCompanion(i);
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final boolean WakelockPlusApiCompanioncodec2() {
        MutableSnapshot mutableSnapshot = this.WakelockPlusApi;
        if (mutableSnapshot == null) {
            mutableSnapshot = (MutableSnapshot) SnapshotKt.IsEnabledMessageCompanion.get();
        }
        return mutableSnapshot.WakelockPlusApiCompanioncodec2();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    public final SnapshotApplyResult IsEnabledMessageCompanion() {
        MutableSnapshot mutableSnapshot = this.WakelockPlusApi;
        if (mutableSnapshot == null) {
            mutableSnapshot = (MutableSnapshot) SnapshotKt.IsEnabledMessageCompanion.get();
        }
        return mutableSnapshot.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final void IsEnabledMessageCompanion(StateObject p0) {
        MutableSnapshot mutableSnapshot = this.WakelockPlusApi;
        if (mutableSnapshot == null) {
            mutableSnapshot = (MutableSnapshot) SnapshotKt.IsEnabledMessageCompanion.get();
        }
        mutableSnapshot.IsEnabledMessageCompanion(p0);
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final Snapshot ColorUtilsCompanion(Function1<Object, Unit> p0) {
        Function1<Object, Unit> function1FlutterError = SnapshotKt.FlutterError((Function1<Object, Unit>) p0, (Function1<Object, Unit>) WakelockPlusApi(), true);
        if (!this.ColorUtils) {
            MutableSnapshot mutableSnapshot = this.WakelockPlusApi;
            if (mutableSnapshot == null) {
                mutableSnapshot = (MutableSnapshot) SnapshotKt.IsEnabledMessageCompanion.get();
            }
            return SnapshotKt.ColorUtils(mutableSnapshot.ColorUtilsCompanion((Function1<Object, Unit>) null), (Function1<Object, Unit>) function1FlutterError, true);
        }
        MutableSnapshot mutableSnapshot2 = this.WakelockPlusApi;
        if (mutableSnapshot2 == null) {
            mutableSnapshot2 = (MutableSnapshot) SnapshotKt.IsEnabledMessageCompanion.get();
        }
        return mutableSnapshot2.ColorUtilsCompanion(function1FlutterError);
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    public final MutableSnapshot IsEnabledMessageCompanion(Function1<Object, Unit> p0, Function1<Object, Unit> p1) {
        Function1<Object, Unit> function1FlutterError = SnapshotKt.FlutterError((Function1<Object, Unit>) p0, (Function1<Object, Unit>) WakelockPlusApi(), true);
        Function1<Object, Unit> function1FlutterError2 = SnapshotKt.FlutterError(p1, WakelockPlusApiCodec());
        if (!this.ColorUtils) {
            MutableSnapshot mutableSnapshot = this.WakelockPlusApi;
            if (mutableSnapshot == null) {
                mutableSnapshot = (MutableSnapshot) SnapshotKt.IsEnabledMessageCompanion.get();
            }
            return new TransparentObserverMutableSnapshot(mutableSnapshot.IsEnabledMessageCompanion(null, function1FlutterError2), function1FlutterError, function1FlutterError2, false, true);
        }
        MutableSnapshot mutableSnapshot2 = this.WakelockPlusApi;
        if (mutableSnapshot2 == null) {
            mutableSnapshot2 = (MutableSnapshot) SnapshotKt.IsEnabledMessageCompanion.get();
        }
        return mutableSnapshot2.IsEnabledMessageCompanion(function1FlutterError, function1FlutterError2);
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final void ColorUtils() {
        MutableSnapshot mutableSnapshot = this.WakelockPlusApi;
        if (mutableSnapshot == null) {
            mutableSnapshot = (MutableSnapshot) SnapshotKt.IsEnabledMessageCompanion.get();
        }
        mutableSnapshot.ColorUtils();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final void ColorUtilsCompanion() {
        MutableSnapshot mutableSnapshot;
        this.IsEnabledMessage = true;
        if (!this.IsEnabledMessageCompanion || (mutableSnapshot = this.WakelockPlusApi) == null) {
            return;
        }
        mutableSnapshot.ColorUtilsCompanion();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final /* synthetic */ void IsEnabledMessage() {
        SnapshotStateMapKt.ColorUtils();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final /* synthetic */ void FlutterError() {
        SnapshotStateMapKt.ColorUtils();
        throw new KotlinNothingValueException();
    }
}
