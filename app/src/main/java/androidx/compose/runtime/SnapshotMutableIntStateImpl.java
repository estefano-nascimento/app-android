package androidx.compose.runtime;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.SnapshotMutableState;
import androidx.compose.runtime.snapshots.StateObjectImpl;
import androidx.compose.runtime.snapshots.StateRecord;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001\u001fB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0014R$\u0010\u0017\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00048W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\f\u0010\u0016\"\u0004\b\f\u0010\u0007R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u001b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d"}, d2 = {"Landroidx/compose/runtime/SnapshotMutableIntStateImpl;", "Landroidx/compose/runtime/snapshots/StateObjectImpl;", "Landroidx/compose/runtime/MutableIntState;", "Landroidx/compose/runtime/snapshots/SnapshotMutableState;", "", "value", "<init>", "(I)V", "Landroidx/compose/runtime/snapshots/StateRecord;", "p0", "p1", "p2", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/StateRecord;)Landroidx/compose/runtime/snapshots/StateRecord;", "", "FlutterError", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", "", "toString", "()Ljava/lang/String;", "()Landroidx/compose/runtime/snapshots/StateRecord;", "ColorUtilsCompanion", "()I", "ColorUtils", "Landroidx/compose/runtime/SnapshotMutableIntStateImpl$IntStateStateRecord;", LinkHeader.Rel.Next, "Landroidx/compose/runtime/SnapshotMutableIntStateImpl$IntStateStateRecord;", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "getPolicy", "()Landroidx/compose/runtime/SnapshotMutationPolicy;", "IsEnabledMessage", "IntStateStateRecord"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class SnapshotMutableIntStateImpl extends StateObjectImpl implements MutableIntState, SnapshotMutableState<Integer> {
    public static final int $stable = 0;
    private IntStateStateRecord next;

    public SnapshotMutableIntStateImpl(int i) {
        this.next = new IntStateStateRecord(i);
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final StateRecord FlutterError() {
        return this.next;
    }

    @Override // androidx.compose.runtime.MutableIntState, androidx.compose.runtime.IntState
    public final int IsEnabledMessageCompanion() {
        return ((IntStateStateRecord) SnapshotKt.ColorUtilsCompanion(this.next, this)).IsEnabledMessageCompanion;
    }

    @Override // androidx.compose.runtime.MutableIntState
    public final void IsEnabledMessageCompanion(int i) {
        Snapshot snapshotIsEnabledMessageCompanion;
        IntStateStateRecord intStateStateRecord = (IntStateStateRecord) SnapshotKt.FlutterError(this.next);
        if (intStateStateRecord.IsEnabledMessageCompanion != i) {
            IntStateStateRecord intStateStateRecord2 = this.next;
            SnapshotKt.WakelockPlusApiCodec();
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                Snapshot.Companion companion = Snapshot.INSTANCE;
                snapshotIsEnabledMessageCompanion = Snapshot.Companion.IsEnabledMessageCompanion();
                ((IntStateStateRecord) SnapshotKt.IsEnabledMessage(intStateStateRecord2, this, snapshotIsEnabledMessageCompanion, intStateStateRecord)).IsEnabledMessageCompanion = i;
                Unit unit = Unit.INSTANCE;
            }
            SnapshotKt.ColorUtilsCompanion(snapshotIsEnabledMessageCompanion, this);
        }
    }

    @Override // androidx.compose.runtime.snapshots.SnapshotMutableState
    public SnapshotMutationPolicy<Integer> getPolicy() {
        return SnapshotStateKt.WakelockPlusApiCompanion();
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final void FlutterError(StateRecord p0) {
        Intrinsics.checkNotNull(p0, "");
        this.next = (IntStateStateRecord) p0;
    }

    @Override // androidx.compose.runtime.snapshots.StateObjectImpl, androidx.compose.runtime.snapshots.StateObject
    public final StateRecord IsEnabledMessageCompanion(StateRecord p0, StateRecord p1, StateRecord p2) {
        Intrinsics.checkNotNull(p1, "");
        Intrinsics.checkNotNull(p2, "");
        if (((IntStateStateRecord) p1).IsEnabledMessageCompanion != ((IntStateStateRecord) p2).IsEnabledMessageCompanion) {
            return null;
        }
        return p1;
    }

    public String toString() {
        IntStateStateRecord intStateStateRecord = (IntStateStateRecord) SnapshotKt.FlutterError(this.next);
        StringBuilder sb = new StringBuilder("MutableIntState(value=");
        sb.append(intStateStateRecord.IsEnabledMessageCompanion);
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u00020\u00028\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\t\u0010\u000b"}, d2 = {"Landroidx/compose/runtime/SnapshotMutableIntStateImpl$IntStateStateRecord;", "Landroidx/compose/runtime/snapshots/StateRecord;", "", "p0", "<init>", "(I)V", "", "FlutterError", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", "ColorUtilsCompanion", "()Landroidx/compose/runtime/snapshots/StateRecord;", "I", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class IntStateStateRecord extends StateRecord {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        int IsEnabledMessageCompanion;

        public IntStateStateRecord(int i) {
            this.IsEnabledMessageCompanion = i;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final void FlutterError(StateRecord p0) {
            Intrinsics.checkNotNull(p0, "");
            this.IsEnabledMessageCompanion = ((IntStateStateRecord) p0).IsEnabledMessageCompanion;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final StateRecord ColorUtilsCompanion() {
            return new IntStateStateRecord(this.IsEnabledMessageCompanion);
        }
    }

    @Override // androidx.compose.runtime.MutableState
    public final /* synthetic */ void IsEnabledMessage(Integer num) {
        FlutterError(num.intValue());
    }

    @Override // androidx.compose.runtime.MutableIntState
    public final /* synthetic */ void FlutterError(int i) {
        MutableIntState.CC.IsEnabledMessage(this, i);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Integer, java.lang.Object] */
    @Override // androidx.compose.runtime.State
    public /* synthetic */ Integer IsEnabledMessage() {
        return ColorUtils();
    }

    @Override // androidx.compose.runtime.MutableIntState
    public final /* synthetic */ Integer ColorUtils() {
        return MutableIntState.CC.IsEnabledMessage(this);
    }
}
