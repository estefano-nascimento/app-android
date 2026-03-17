package androidx.compose.runtime;

import androidx.collection.ObjectIntMap;
import androidx.collection.ObjectIntMapKt;
import androidx.compose.runtime.DerivedState;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.StateObject;
import androidx.compose.runtime.snapshots.StateObjectImpl;
import androidx.compose.runtime.snapshots.StateRecord;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001$B%\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJA\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001d\u001a\u00020\u00118WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u001fR\"\u0010\u001b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b\u000f\u0010!R\u0014\u0010#\u001a\u00028\u00008WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\""}, d2 = {"Landroidx/compose/runtime/DerivedSnapshotState;", "T", "Landroidx/compose/runtime/snapshots/StateObjectImpl;", "Landroidx/compose/runtime/DerivedState;", "Lkotlin/Function0;", "p0", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "p1", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SnapshotMutationPolicy;)V", "Landroidx/compose/runtime/DerivedSnapshotState$ResultRecord;", "Landroidx/compose/runtime/snapshots/Snapshot;", "", "p2", "p3", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/DerivedSnapshotState$ResultRecord;Landroidx/compose/runtime/snapshots/Snapshot;ZLkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/DerivedSnapshotState$ResultRecord;", "Landroidx/compose/runtime/snapshots/StateRecord;", "", "FlutterError", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/runtime/DerivedState$Record;", "ColorUtilsCompanion", "()Landroidx/compose/runtime/DerivedState$Record;", "IsEnabledMessage", "Landroidx/compose/runtime/DerivedSnapshotState$ResultRecord;", "()Landroidx/compose/runtime/snapshots/StateRecord;", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "()Landroidx/compose/runtime/SnapshotMutationPolicy;", "()Ljava/lang/Object;", "ToggleMessage", "ResultRecord"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DerivedSnapshotState<T> extends StateObjectImpl implements DerivedState<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final Function0<T> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    ResultRecord<T> ColorUtils = new ResultRecord<>();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SnapshotMutationPolicy<T> ColorUtilsCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    public DerivedSnapshotState(Function0<? extends T> function0, SnapshotMutationPolicy<T> snapshotMutationPolicy) {
        this.IsEnabledMessageCompanion = function0;
        this.ColorUtilsCompanion = snapshotMutationPolicy;
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000  *\u0004\b\u0001\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003:\u0001 B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u000f2\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00122\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\b\u001a\u00028\u00018WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0015R\"\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0017@\u0017X\u0097\f¢\u0006\f\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u001b8\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u001a\u0010\u001cR\u0016\u0010\n\u001a\u00020\u00128\u0006@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\n\u0010\u001dR\u0016\u0010\u0013\u001a\u00020\u00128\u0006@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\b\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00128\u0006@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u001e\u0010\u001d"}, d2 = {"Landroidx/compose/runtime/DerivedSnapshotState$ResultRecord;", "T", "Landroidx/compose/runtime/snapshots/StateRecord;", "Landroidx/compose/runtime/DerivedState$Record;", "<init>", "()V", "p0", "", "FlutterError", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", "ColorUtilsCompanion", "()Landroidx/compose/runtime/snapshots/StateRecord;", "Landroidx/compose/runtime/DerivedState;", "Landroidx/compose/runtime/snapshots/Snapshot;", "p1", "", "ColorUtils", "(Landroidx/compose/runtime/DerivedState;Landroidx/compose/runtime/snapshots/Snapshot;)Z", "", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/snapshots/Snapshot;)I", "()Ljava/lang/Object;", "Landroidx/collection/ObjectIntMap;", "Landroidx/compose/runtime/snapshots/StateObject;", "Landroidx/collection/ObjectIntMap;", "()Landroidx/collection/ObjectIntMap;", "IsEnabledMessage", "", "Ljava/lang/Object;", "I", "WakelockPlusApi", "Messages_gKt", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ResultRecord<T> extends StateRecord implements DerivedState.Record<T> {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int IsEnabledMessageCompanion = 8;
        private static final Object ToggleMessageCompanion = new Object();
        int ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        int Messages_gKt;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        ObjectIntMap<StateObject> IsEnabledMessage = ObjectIntMapKt.ColorUtilsCompanion();

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        Object ColorUtils = ToggleMessageCompanion;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00018\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/runtime/DerivedSnapshotState$ResultRecord$Companion;", "", "<init>", "()V", "ToggleMessageCompanion", "Ljava/lang/Object;", "ColorUtils", "()Ljava/lang/Object;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public static Object ColorUtils() {
                return ResultRecord.ToggleMessageCompanion;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final void FlutterError(StateRecord p0) {
            Intrinsics.checkNotNull(p0, "");
            ResultRecord resultRecord = (ResultRecord) p0;
            this.IsEnabledMessage = resultRecord.IsEnabledMessage;
            this.ColorUtils = resultRecord.ColorUtils;
            this.ColorUtilsCompanion = resultRecord.ColorUtilsCompanion;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final StateRecord ColorUtilsCompanion() {
            return new ResultRecord();
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean ColorUtils(androidx.compose.runtime.DerivedState<?> r5, androidx.compose.runtime.snapshots.Snapshot r6) {
            /*
                r4 = this;
                java.lang.Object r5 = androidx.compose.runtime.snapshots.SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()
                monitor-enter(r5)
                int r0 = r4.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L4a
                int r1 = r6.getColorUtilsCompanion()     // Catch: java.lang.Throwable -> L4a
                r2 = 1
                r3 = 0
                if (r0 != r1) goto L19
                int r0 = r4.Messages_gKt     // Catch: java.lang.Throwable -> L4a
                int r1 = r6.getToggleMessage()     // Catch: java.lang.Throwable -> L4a
                if (r0 != r1) goto L19
                r0 = r3
                goto L1a
            L19:
                r0 = r2
            L1a:
                monitor-exit(r5)
                java.lang.Object r5 = r4.ColorUtils
                java.lang.Object r1 = androidx.compose.runtime.DerivedSnapshotState.ResultRecord.ToggleMessageCompanion
                if (r5 == r1) goto L2c
                if (r0 == 0) goto L2d
                int r5 = r4.ColorUtilsCompanion
                int r1 = r4.IsEnabledMessageCompanion(r6)
                if (r5 != r1) goto L2c
                goto L2d
            L2c:
                r2 = r3
            L2d:
                if (r2 == 0) goto L49
                if (r0 == 0) goto L49
                java.lang.Object r5 = androidx.compose.runtime.snapshots.SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()
                monitor-enter(r5)
                int r0 = r6.getColorUtilsCompanion()     // Catch: java.lang.Throwable -> L46
                r4.IsEnabledMessageCompanion = r0     // Catch: java.lang.Throwable -> L46
                int r6 = r6.getToggleMessage()     // Catch: java.lang.Throwable -> L46
                r4.Messages_gKt = r6     // Catch: java.lang.Throwable -> L46
                kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L46
                monitor-exit(r5)
                goto L49
            L46:
                r6 = move-exception
                monitor-exit(r5)
                throw r6
            L49:
                return r2
            L4a:
                r6 = move-exception
                monitor-exit(r5)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.DerivedSnapshotState.ResultRecord.ColorUtils(androidx.compose.runtime.DerivedState, androidx.compose.runtime.snapshots.Snapshot):boolean");
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x0099  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final int IsEnabledMessageCompanion(androidx.compose.runtime.snapshots.Snapshot r22) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 234
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.DerivedSnapshotState.ResultRecord.IsEnabledMessageCompanion(androidx.compose.runtime.snapshots.Snapshot):int");
        }

        @Override // androidx.compose.runtime.DerivedState.Record
        public final ObjectIntMap<StateObject> IsEnabledMessageCompanion() {
            return this.IsEnabledMessage;
        }

        @Override // androidx.compose.runtime.DerivedState.Record
        public final T FlutterError() {
            return (T) this.ColorUtils;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T> IsEnabledMessageCompanion(androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T> r22, androidx.compose.runtime.snapshots.Snapshot r23, boolean r24, kotlin.jvm.functions.Function0<? extends T> r25) {
        /*
            Method dump skipped, instruction units count: 463
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.DerivedSnapshotState.IsEnabledMessageCompanion(androidx.compose.runtime.DerivedSnapshotState$ResultRecord, androidx.compose.runtime.snapshots.Snapshot, boolean, kotlin.jvm.functions.Function0):androidx.compose.runtime.DerivedSnapshotState$ResultRecord");
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    /* JADX INFO: renamed from: FlutterError */
    public final StateRecord getIsEnabledMessage() {
        return this.ColorUtils;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final void FlutterError(StateRecord p0) {
        Intrinsics.checkNotNull(p0, "");
        this.ColorUtils = (ResultRecord) p0;
    }

    @Override // androidx.compose.runtime.State
    /* JADX INFO: renamed from: IsEnabledMessage */
    public final T getIsEnabledMessage() {
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Function1<Object, Unit> function1WakelockPlusApi = Snapshot.Companion.IsEnabledMessageCompanion().WakelockPlusApi();
        if (function1WakelockPlusApi != null) {
            function1WakelockPlusApi.invoke(this);
        }
        ResultRecord<T> resultRecord = (ResultRecord) SnapshotKt.FlutterError(this.ColorUtils);
        Snapshot.Companion companion2 = Snapshot.INSTANCE;
        return (T) IsEnabledMessageCompanion(resultRecord, Snapshot.Companion.IsEnabledMessageCompanion(), true, this.IsEnabledMessageCompanion).ColorUtils;
    }

    @Override // androidx.compose.runtime.DerivedState
    public final DerivedState.Record<T> ColorUtilsCompanion() {
        ResultRecord<T> resultRecord = (ResultRecord) SnapshotKt.FlutterError(this.ColorUtils);
        Snapshot.Companion companion = Snapshot.INSTANCE;
        return IsEnabledMessageCompanion(resultRecord, Snapshot.Companion.IsEnabledMessageCompanion(), false, this.IsEnabledMessageCompanion);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        ResultRecord resultRecord = (ResultRecord) SnapshotKt.FlutterError(this.ColorUtils);
        Snapshot.Companion companion = Snapshot.INSTANCE;
        sb.append(resultRecord.ColorUtils(this, Snapshot.Companion.IsEnabledMessageCompanion()) ? String.valueOf(resultRecord.ColorUtils) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }

    @Override // androidx.compose.runtime.DerivedState
    public final SnapshotMutationPolicy<T> IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }
}
