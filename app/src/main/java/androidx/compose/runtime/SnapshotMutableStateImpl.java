package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.SnapshotMutableState;
import androidx.compose.runtime.snapshots.StateObjectImpl;
import androidx.compose.runtime.snapshots.StateRecord;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u001fB\u001d\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0015R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR$\u0010\u0010\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u00008W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u001d\"\u0004\b\u0016\u0010\u001e"}, d2 = {"Landroidx/compose/runtime/SnapshotMutableStateImpl;", "T", "Landroidx/compose/runtime/snapshots/StateObjectImpl;", "Landroidx/compose/runtime/snapshots/SnapshotMutableState;", "value", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "policy", "<init>", "(Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;)V", "Landroidx/compose/runtime/snapshots/StateRecord;", "p0", "p1", "p2", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/StateRecord;Landroidx/compose/runtime/snapshots/StateRecord;)Landroidx/compose/runtime/snapshots/StateRecord;", "", "FlutterError", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", "", "toString", "()Ljava/lang/String;", "()Landroidx/compose/runtime/snapshots/StateRecord;", "IsEnabledMessage", "Landroidx/compose/runtime/SnapshotMutableStateImpl$StateStateRecord;", LinkHeader.Rel.Next, "Landroidx/compose/runtime/SnapshotMutableStateImpl$StateStateRecord;", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "getPolicy", "()Landroidx/compose/runtime/SnapshotMutationPolicy;", "()Ljava/lang/Object;", "(Ljava/lang/Object;)V", "StateStateRecord"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class SnapshotMutableStateImpl<T> extends StateObjectImpl implements SnapshotMutableState<T> {
    public static final int $stable = 0;
    private StateStateRecord<T> next;
    private final SnapshotMutationPolicy<T> policy;

    public SnapshotMutableStateImpl(T t, SnapshotMutationPolicy<T> snapshotMutationPolicy) {
        this.policy = snapshotMutationPolicy;
        this.next = new StateStateRecord<>(t);
    }

    @Override // androidx.compose.runtime.MutableState, androidx.compose.runtime.State
    public T IsEnabledMessage() {
        return ((StateStateRecord) SnapshotKt.ColorUtilsCompanion(this.next, this)).IsEnabledMessageCompanion;
    }

    @Override // androidx.compose.runtime.MutableState
    public final void IsEnabledMessage(T t) {
        Snapshot snapshotIsEnabledMessageCompanion;
        StateStateRecord stateStateRecord = (StateStateRecord) SnapshotKt.FlutterError(this.next);
        if (getPolicy().ColorUtilsCompanion(stateStateRecord.IsEnabledMessageCompanion, t)) {
            return;
        }
        StateStateRecord<T> stateStateRecord2 = this.next;
        SnapshotKt.WakelockPlusApiCodec();
        synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
            Snapshot.Companion companion = Snapshot.INSTANCE;
            snapshotIsEnabledMessageCompanion = Snapshot.Companion.IsEnabledMessageCompanion();
            ((StateStateRecord) SnapshotKt.IsEnabledMessage(stateStateRecord2, this, snapshotIsEnabledMessageCompanion, stateStateRecord)).IsEnabledMessageCompanion = t;
            Unit unit = Unit.INSTANCE;
        }
        SnapshotKt.ColorUtilsCompanion(snapshotIsEnabledMessageCompanion, this);
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    /* JADX INFO: renamed from: FlutterError */
    public final StateRecord getColorUtilsCompanion() {
        return this.next;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final void FlutterError(StateRecord p0) {
        Intrinsics.checkNotNull(p0, "");
        this.next = (StateStateRecord) p0;
    }

    @Override // androidx.compose.runtime.snapshots.StateObjectImpl, androidx.compose.runtime.snapshots.StateObject
    public final StateRecord IsEnabledMessageCompanion(StateRecord p0, StateRecord p1, StateRecord p2) {
        Intrinsics.checkNotNull(p0, "");
        StateStateRecord stateStateRecord = (StateStateRecord) p0;
        Intrinsics.checkNotNull(p1, "");
        StateStateRecord stateStateRecord2 = (StateStateRecord) p1;
        Intrinsics.checkNotNull(p2, "");
        StateStateRecord stateStateRecord3 = (StateStateRecord) p2;
        if (getPolicy().ColorUtilsCompanion(stateStateRecord2.IsEnabledMessageCompanion, stateStateRecord3.IsEnabledMessageCompanion)) {
            return p1;
        }
        SnapshotMutationPolicy<T> policy = getPolicy();
        T t = stateStateRecord.IsEnabledMessageCompanion;
        T t2 = stateStateRecord2.IsEnabledMessageCompanion;
        T t3 = stateStateRecord3.IsEnabledMessageCompanion;
        T tToggleMessageCompanion = policy.ToggleMessageCompanion();
        if (tToggleMessageCompanion == null) {
            return null;
        }
        StateStateRecord stateStateRecord4 = new StateStateRecord(stateStateRecord3.IsEnabledMessageCompanion);
        Intrinsics.checkNotNull(stateStateRecord4, "");
        stateStateRecord4.IsEnabledMessageCompanion = tToggleMessageCompanion;
        return stateStateRecord4;
    }

    public String toString() {
        StateStateRecord stateStateRecord = (StateStateRecord) SnapshotKt.FlutterError(this.next);
        StringBuilder sb = new StringBuilder("MutableState(value=");
        sb.append(stateStateRecord.IsEnabledMessageCompanion);
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u00028\u00018\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\t\u0010\u000b"}, d2 = {"Landroidx/compose/runtime/SnapshotMutableStateImpl$StateStateRecord;", "T", "Landroidx/compose/runtime/snapshots/StateRecord;", "p0", "<init>", "(Ljava/lang/Object;)V", "", "FlutterError", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", "ColorUtilsCompanion", "()Landroidx/compose/runtime/snapshots/StateRecord;", "Ljava/lang/Object;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class StateStateRecord<T> extends StateRecord {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        T IsEnabledMessageCompanion;

        public StateStateRecord(T t) {
            this.IsEnabledMessageCompanion = t;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final void FlutterError(StateRecord p0) {
            Intrinsics.checkNotNull(p0, "");
            this.IsEnabledMessageCompanion = ((StateStateRecord) p0).IsEnabledMessageCompanion;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final StateRecord ColorUtilsCompanion() {
            return new StateStateRecord(this.IsEnabledMessageCompanion);
        }
    }

    @Override // androidx.compose.runtime.snapshots.SnapshotMutableState
    public SnapshotMutationPolicy<T> getPolicy() {
        return this.policy;
    }
}
