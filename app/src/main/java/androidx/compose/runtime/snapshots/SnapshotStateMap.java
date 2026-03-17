package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.StateObject;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u001f\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0001+B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\r\u0010\fJ\u001a\u0010\u000e\u001a\u0004\u0018\u00018\u00012\u0006\u0010\t\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u0004\u0018\u00018\u00012\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0019\u001a\u00020\u00072\u0014\u0010\t\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u0004\u0018\u00018\u00012\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u000fR,\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d0\u001c8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001e\u001a\u0004\b\u001f\u0010 R$\u0010$\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u00128\u0017@RX\u0097\u000e¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0013\u0010#R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b$\u0010 R\u0014\u0010%\u001a\u00020&8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b%\u0010'R \u0010!\u001a\b\u0012\u0004\u0012\u00028\u00010(8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001f\u0010)\u001a\u0004\b!\u0010*"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "K", "V", "Landroidx/compose/runtime/snapshots/StateObject;", "", "<init>", "()V", "", "clear", "p0", "", "containsKey", "(Ljava/lang/Object;)Z", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "isEmpty", "()Z", "Landroidx/compose/runtime/snapshots/StateRecord;", "FlutterError", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", "p1", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "putAll", "(Ljava/util/Map;)V", ProductAction.ACTION_REMOVE, "", "", "Ljava/util/Set;", "ColorUtils", "()Ljava/util/Set;", "IsEnabledMessage", "Landroidx/compose/runtime/snapshots/StateRecord;", "()Landroidx/compose/runtime/snapshots/StateRecord;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "", "()I", "", "Ljava/util/Collection;", "()Ljava/util/Collection;", "StateMapStateRecord"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SnapshotStateMap<K, V> implements StateObject, Map<K, V>, KMutableMap {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    StateRecord ColorUtilsCompanion = new StateMapStateRecord(ExtensionsKt.IsEnabledMessageCompanion());

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Set<Map.Entry<K, V>> ColorUtils = new SnapshotMapEntrySet(this);

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Set<K> FlutterError = new SnapshotMapKeySet(this);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Collection<V> IsEnabledMessage = new SnapshotMapValueSet(this);

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return ColorUtils();
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        return ColorUtilsCompanion();
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        return IsEnabledMessage();
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final void FlutterError(StateRecord p0) {
        Intrinsics.checkNotNull(p0, "");
        this.ColorUtilsCompanion = (StateMapStateRecord) p0;
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B\u001d\b\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0001@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u000f8\u0001@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b\t\u0010\u0010"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateMap$StateMapStateRecord;", "K", "V", "Landroidx/compose/runtime/snapshots/StateRecord;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;", "p0", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;)V", "", "FlutterError", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", "ColorUtilsCompanion", "()Landroidx/compose/runtime/snapshots/StateRecord;", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentMap;", "", "I", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class StateMapStateRecord<K, V> extends StateRecord {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        int IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        PersistentMap<K, ? extends V> ColorUtilsCompanion;

        public StateMapStateRecord(PersistentMap<K, ? extends V> persistentMap) {
            this.ColorUtilsCompanion = persistentMap;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final void FlutterError(StateRecord p0) {
            Intrinsics.checkNotNull(p0, "");
            StateMapStateRecord stateMapStateRecord = (StateMapStateRecord) p0;
            synchronized (SnapshotStateMapKt.FlutterError) {
                this.ColorUtilsCompanion = stateMapStateRecord.ColorUtilsCompanion;
                this.IsEnabledMessage = stateMapStateRecord.IsEnabledMessage;
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final StateRecord ColorUtilsCompanion() {
            return new StateMapStateRecord(this.ColorUtilsCompanion);
        }
    }

    @Override // java.util.Map
    public final V put(K p0, V p1) {
        PersistentMap<K, ? extends V> persistentMap;
        int i;
        V vPut;
        Snapshot snapshotIsEnabledMessageCompanion;
        boolean z;
        do {
            synchronized (SnapshotStateMapKt.FlutterError) {
                StateRecord stateRecord = this.ColorUtilsCompanion;
                Intrinsics.checkNotNull(stateRecord, "");
                StateMapStateRecord stateMapStateRecord = (StateMapStateRecord) SnapshotKt.FlutterError((StateMapStateRecord) stateRecord);
                persistentMap = stateMapStateRecord.ColorUtilsCompanion;
                i = stateMapStateRecord.IsEnabledMessage;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(persistentMap);
            PersistentMap.Builder<K, ? extends V> builderColorUtils = persistentMap.ColorUtils();
            vPut = builderColorUtils.put(p0, p1);
            PersistentMap<K, ? extends V> persistentMapFlutterError = builderColorUtils.FlutterError();
            if (Intrinsics.areEqual(persistentMapFlutterError, persistentMap)) {
                break;
            }
            StateRecord stateRecord2 = this.ColorUtilsCompanion;
            Intrinsics.checkNotNull(stateRecord2, "");
            StateMapStateRecord stateMapStateRecord2 = (StateMapStateRecord) stateRecord2;
            SnapshotKt.WakelockPlusApiCodec();
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                Snapshot.Companion companion = Snapshot.INSTANCE;
                snapshotIsEnabledMessageCompanion = Snapshot.Companion.IsEnabledMessageCompanion();
                StateMapStateRecord stateMapStateRecord3 = (StateMapStateRecord) SnapshotKt.ColorUtils(stateMapStateRecord2, this, snapshotIsEnabledMessageCompanion);
                synchronized (SnapshotStateMapKt.FlutterError) {
                    if (stateMapStateRecord3.IsEnabledMessage == i) {
                        stateMapStateRecord3.ColorUtilsCompanion = persistentMapFlutterError;
                        z = true;
                        stateMapStateRecord3.IsEnabledMessage++;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.ColorUtilsCompanion(snapshotIsEnabledMessageCompanion, this);
        } while (!z);
        return vPut;
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> p0) {
        PersistentMap<K, ? extends V> persistentMap;
        int i;
        Snapshot snapshotIsEnabledMessageCompanion;
        boolean z;
        do {
            synchronized (SnapshotStateMapKt.FlutterError) {
                StateRecord stateRecord = this.ColorUtilsCompanion;
                Intrinsics.checkNotNull(stateRecord, "");
                StateMapStateRecord stateMapStateRecord = (StateMapStateRecord) SnapshotKt.FlutterError((StateMapStateRecord) stateRecord);
                persistentMap = stateMapStateRecord.ColorUtilsCompanion;
                i = stateMapStateRecord.IsEnabledMessage;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(persistentMap);
            PersistentMap.Builder<K, ? extends V> builderColorUtils = persistentMap.ColorUtils();
            builderColorUtils.putAll(p0);
            Unit unit2 = Unit.INSTANCE;
            PersistentMap<K, ? extends V> persistentMapFlutterError = builderColorUtils.FlutterError();
            if (Intrinsics.areEqual(persistentMapFlutterError, persistentMap)) {
                return;
            }
            StateRecord stateRecord2 = this.ColorUtilsCompanion;
            Intrinsics.checkNotNull(stateRecord2, "");
            StateMapStateRecord stateMapStateRecord2 = (StateMapStateRecord) stateRecord2;
            SnapshotKt.WakelockPlusApiCodec();
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                Snapshot.Companion companion = Snapshot.INSTANCE;
                snapshotIsEnabledMessageCompanion = Snapshot.Companion.IsEnabledMessageCompanion();
                StateMapStateRecord stateMapStateRecord3 = (StateMapStateRecord) SnapshotKt.ColorUtils(stateMapStateRecord2, this, snapshotIsEnabledMessageCompanion);
                synchronized (SnapshotStateMapKt.FlutterError) {
                    if (stateMapStateRecord3.IsEnabledMessage == i) {
                        stateMapStateRecord3.ColorUtilsCompanion = persistentMapFlutterError;
                        z = true;
                        stateMapStateRecord3.IsEnabledMessage++;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.ColorUtilsCompanion(snapshotIsEnabledMessageCompanion, this);
        } while (!z);
    }

    @Override // java.util.Map
    public final V remove(Object p0) {
        PersistentMap<K, ? extends V> persistentMap;
        int i;
        V vRemove;
        Snapshot snapshotIsEnabledMessageCompanion;
        boolean z;
        do {
            synchronized (SnapshotStateMapKt.FlutterError) {
                StateRecord stateRecord = this.ColorUtilsCompanion;
                Intrinsics.checkNotNull(stateRecord, "");
                StateMapStateRecord stateMapStateRecord = (StateMapStateRecord) SnapshotKt.FlutterError((StateMapStateRecord) stateRecord);
                persistentMap = stateMapStateRecord.ColorUtilsCompanion;
                i = stateMapStateRecord.IsEnabledMessage;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(persistentMap);
            PersistentMap.Builder<K, ? extends V> builderColorUtils = persistentMap.ColorUtils();
            vRemove = builderColorUtils.remove(p0);
            PersistentMap<K, ? extends V> persistentMapFlutterError = builderColorUtils.FlutterError();
            if (Intrinsics.areEqual(persistentMapFlutterError, persistentMap)) {
                break;
            }
            StateRecord stateRecord2 = this.ColorUtilsCompanion;
            Intrinsics.checkNotNull(stateRecord2, "");
            StateMapStateRecord stateMapStateRecord2 = (StateMapStateRecord) stateRecord2;
            SnapshotKt.WakelockPlusApiCodec();
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                Snapshot.Companion companion = Snapshot.INSTANCE;
                snapshotIsEnabledMessageCompanion = Snapshot.Companion.IsEnabledMessageCompanion();
                StateMapStateRecord stateMapStateRecord3 = (StateMapStateRecord) SnapshotKt.ColorUtils(stateMapStateRecord2, this, snapshotIsEnabledMessageCompanion);
                synchronized (SnapshotStateMapKt.FlutterError) {
                    if (stateMapStateRecord3.IsEnabledMessage == i) {
                        stateMapStateRecord3.ColorUtilsCompanion = persistentMapFlutterError;
                        z = true;
                        stateMapStateRecord3.IsEnabledMessage++;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.ColorUtilsCompanion(snapshotIsEnabledMessageCompanion, this);
        } while (!z);
        return vRemove;
    }

    @Override // java.util.Map
    public final void clear() {
        Snapshot snapshotIsEnabledMessageCompanion;
        StateRecord stateRecord = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(stateRecord, "");
        StateMapStateRecord stateMapStateRecord = (StateMapStateRecord) SnapshotKt.FlutterError((StateMapStateRecord) stateRecord);
        PersistentMap<K, ? extends V> persistentMap = stateMapStateRecord.ColorUtilsCompanion;
        PersistentMap<K, ? extends V> persistentMapIsEnabledMessageCompanion = ExtensionsKt.IsEnabledMessageCompanion();
        if (persistentMapIsEnabledMessageCompanion != stateMapStateRecord.ColorUtilsCompanion) {
            StateRecord stateRecord2 = this.ColorUtilsCompanion;
            Intrinsics.checkNotNull(stateRecord2, "");
            StateMapStateRecord stateMapStateRecord2 = (StateMapStateRecord) stateRecord2;
            SnapshotKt.WakelockPlusApiCodec();
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                Snapshot.Companion companion = Snapshot.INSTANCE;
                snapshotIsEnabledMessageCompanion = Snapshot.Companion.IsEnabledMessageCompanion();
                StateMapStateRecord stateMapStateRecord3 = (StateMapStateRecord) SnapshotKt.ColorUtils(stateMapStateRecord2, this, snapshotIsEnabledMessageCompanion);
                synchronized (SnapshotStateMapKt.FlutterError) {
                    stateMapStateRecord3.ColorUtilsCompanion = persistentMapIsEnabledMessageCompanion;
                    stateMapStateRecord3.IsEnabledMessage++;
                }
            }
            SnapshotKt.ColorUtilsCompanion(snapshotIsEnabledMessageCompanion, this);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object p0) {
        StateRecord stateRecord = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(stateRecord, "");
        return ((StateMapStateRecord) SnapshotKt.ColorUtilsCompanion((StateMapStateRecord) stateRecord, this)).ColorUtilsCompanion.containsKey(p0);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object p0) {
        StateRecord stateRecord = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(stateRecord, "");
        return ((StateMapStateRecord) SnapshotKt.ColorUtilsCompanion((StateMapStateRecord) stateRecord, this)).ColorUtilsCompanion.containsValue(p0);
    }

    @Override // java.util.Map
    public final V get(Object p0) {
        StateRecord stateRecord = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(stateRecord, "");
        return (V) ((StateMapStateRecord) SnapshotKt.ColorUtilsCompanion((StateMapStateRecord) stateRecord, this)).ColorUtilsCompanion.get(p0);
    }

    public final int IsEnabledMessageCompanion() {
        StateRecord stateRecord = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(stateRecord, "");
        return ((StateMapStateRecord) SnapshotKt.ColorUtilsCompanion((StateMapStateRecord) stateRecord, this)).IsEnabledMessage;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        StateRecord stateRecord = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(stateRecord, "");
        return ((StateMapStateRecord) SnapshotKt.ColorUtilsCompanion((StateMapStateRecord) stateRecord, this)).ColorUtilsCompanion.isEmpty();
    }

    @Override // java.util.Map
    public final int size() {
        StateRecord stateRecord = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(stateRecord, "");
        return ((StateMapStateRecord) SnapshotKt.ColorUtilsCompanion((StateMapStateRecord) stateRecord, this)).ColorUtilsCompanion.size();
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final /* synthetic */ StateRecord IsEnabledMessageCompanion(StateRecord stateRecord, StateRecord stateRecord2, StateRecord stateRecord3) {
        return StateObject.CC.ColorUtils();
    }

    public final Collection<V> IsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public final Set<K> ColorUtilsCompanion() {
        return this.FlutterError;
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final StateRecord getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public final Set<Map.Entry<K, V>> ColorUtils() {
        return this.ColorUtils;
    }
}
