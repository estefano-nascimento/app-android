package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00010\u0003B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u001d\u0010\u000f\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\r"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotMapValueSet;", "K", "V", "Landroidx/compose/runtime/snapshots/SnapshotMapSet;", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "p0", "<init>", "(Landroidx/compose/runtime/snapshots/SnapshotStateMap;)V", "", "contains", "(Ljava/lang/Object;)Z", "", "containsAll", "(Ljava/util/Collection;)Z", ProductAction.ACTION_REMOVE, "removeAll", "retainAll"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class SnapshotMapValueSet<K, V> extends SnapshotMapSet<K, V, V> {
    public SnapshotMapValueSet(SnapshotStateMap<K, V> snapshotStateMap) {
        super(snapshotStateMap);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        Object next;
        SnapshotStateMap<K, V> snapshotStateMapIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        Iterator<T> it = snapshotStateMapIsEnabledMessageCompanion.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((Map.Entry) next).getValue(), obj)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            return false;
        }
        snapshotStateMapIsEnabledMessageCompanion.remove(entry.getKey());
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> p0) {
        PersistentMap<K, ? extends V> persistentMap;
        int i;
        boolean z;
        Snapshot snapshotIsEnabledMessageCompanion;
        Set set = CollectionsKt.toSet(p0);
        SnapshotStateMap<K, V> snapshotStateMapIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        boolean z2 = false;
        do {
            synchronized (SnapshotStateMapKt.FlutterError) {
                StateRecord stateRecord = snapshotStateMapIsEnabledMessageCompanion.ColorUtilsCompanion;
                Intrinsics.checkNotNull(stateRecord, "");
                SnapshotStateMap.StateMapStateRecord stateMapStateRecord = (SnapshotStateMap.StateMapStateRecord) SnapshotKt.FlutterError((SnapshotStateMap.StateMapStateRecord) stateRecord);
                persistentMap = stateMapStateRecord.ColorUtilsCompanion;
                i = stateMapStateRecord.IsEnabledMessage;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(persistentMap);
            PersistentMap.Builder<K, ? extends V> builderColorUtils = persistentMap.ColorUtils();
            PersistentMap.Builder<K, ? extends V> builder = builderColorUtils;
            Iterator<Map.Entry<K, V>> it = snapshotStateMapIsEnabledMessageCompanion.entrySet().iterator();
            while (true) {
                z = true;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<K, V> next = it.next();
                if (set.contains(next.getValue())) {
                    builder.remove(next.getKey());
                    z2 = true;
                }
            }
            Unit unit2 = Unit.INSTANCE;
            PersistentMap<K, ? extends V> persistentMapFlutterError = builderColorUtils.FlutterError();
            if (Intrinsics.areEqual(persistentMapFlutterError, persistentMap)) {
                break;
            }
            StateRecord stateRecord2 = snapshotStateMapIsEnabledMessageCompanion.ColorUtilsCompanion;
            Intrinsics.checkNotNull(stateRecord2, "");
            SnapshotStateMap.StateMapStateRecord stateMapStateRecord2 = (SnapshotStateMap.StateMapStateRecord) stateRecord2;
            SnapshotKt.WakelockPlusApiCodec();
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                Snapshot.Companion companion = Snapshot.INSTANCE;
                snapshotIsEnabledMessageCompanion = Snapshot.Companion.IsEnabledMessageCompanion();
                SnapshotStateMap.StateMapStateRecord stateMapStateRecord3 = (SnapshotStateMap.StateMapStateRecord) SnapshotKt.ColorUtils(stateMapStateRecord2, snapshotStateMapIsEnabledMessageCompanion, snapshotIsEnabledMessageCompanion);
                synchronized (SnapshotStateMapKt.FlutterError) {
                    if (stateMapStateRecord3.IsEnabledMessage == i) {
                        stateMapStateRecord3.ColorUtilsCompanion = persistentMapFlutterError;
                        stateMapStateRecord3.IsEnabledMessage++;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.ColorUtilsCompanion(snapshotIsEnabledMessageCompanion, snapshotStateMapIsEnabledMessageCompanion);
        } while (!z);
        return z2;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> p0) {
        PersistentMap<K, ? extends V> persistentMap;
        int i;
        boolean z;
        Snapshot snapshotIsEnabledMessageCompanion;
        Set set = CollectionsKt.toSet(p0);
        SnapshotStateMap<K, V> snapshotStateMapIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        boolean z2 = false;
        do {
            synchronized (SnapshotStateMapKt.FlutterError) {
                StateRecord stateRecord = snapshotStateMapIsEnabledMessageCompanion.ColorUtilsCompanion;
                Intrinsics.checkNotNull(stateRecord, "");
                SnapshotStateMap.StateMapStateRecord stateMapStateRecord = (SnapshotStateMap.StateMapStateRecord) SnapshotKt.FlutterError((SnapshotStateMap.StateMapStateRecord) stateRecord);
                persistentMap = stateMapStateRecord.ColorUtilsCompanion;
                i = stateMapStateRecord.IsEnabledMessage;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(persistentMap);
            PersistentMap.Builder<K, ? extends V> builderColorUtils = persistentMap.ColorUtils();
            PersistentMap.Builder<K, ? extends V> builder = builderColorUtils;
            Iterator<Map.Entry<K, V>> it = snapshotStateMapIsEnabledMessageCompanion.entrySet().iterator();
            while (true) {
                z = true;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<K, V> next = it.next();
                if (!set.contains(next.getValue())) {
                    builder.remove(next.getKey());
                    z2 = true;
                }
            }
            Unit unit2 = Unit.INSTANCE;
            PersistentMap<K, ? extends V> persistentMapFlutterError = builderColorUtils.FlutterError();
            if (Intrinsics.areEqual(persistentMapFlutterError, persistentMap)) {
                break;
            }
            StateRecord stateRecord2 = snapshotStateMapIsEnabledMessageCompanion.ColorUtilsCompanion;
            Intrinsics.checkNotNull(stateRecord2, "");
            SnapshotStateMap.StateMapStateRecord stateMapStateRecord2 = (SnapshotStateMap.StateMapStateRecord) stateRecord2;
            SnapshotKt.WakelockPlusApiCodec();
            synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                Snapshot.Companion companion = Snapshot.INSTANCE;
                snapshotIsEnabledMessageCompanion = Snapshot.Companion.IsEnabledMessageCompanion();
                SnapshotStateMap.StateMapStateRecord stateMapStateRecord3 = (SnapshotStateMap.StateMapStateRecord) SnapshotKt.ColorUtils(stateMapStateRecord2, snapshotStateMapIsEnabledMessageCompanion, snapshotIsEnabledMessageCompanion);
                synchronized (SnapshotStateMapKt.FlutterError) {
                    if (stateMapStateRecord3.IsEnabledMessage == i) {
                        stateMapStateRecord3.ColorUtilsCompanion = persistentMapFlutterError;
                        stateMapStateRecord3.IsEnabledMessage++;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.ColorUtilsCompanion(snapshotIsEnabledMessageCompanion, snapshotStateMapIsEnabledMessageCompanion);
        } while (!z);
        return z2;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object p0) {
        return IsEnabledMessageCompanion().containsValue(p0);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> p0) {
        Collection<? extends Object> collection = p0;
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!IsEnabledMessageCompanion().containsValue(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final /* synthetic */ boolean add(Object obj) {
        SnapshotStateMapKt.ColorUtils();
        throw new KotlinNothingValueException();
    }

    @Override // java.util.Set, java.util.Collection
    public final /* synthetic */ boolean addAll(Collection collection) {
        SnapshotStateMapKt.ColorUtils();
        throw new KotlinNothingValueException();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        SnapshotStateMap<K, V> snapshotStateMapIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        SnapshotStateMap<K, V> snapshotStateMapIsEnabledMessageCompanion2 = IsEnabledMessageCompanion();
        StateRecord stateRecord = snapshotStateMapIsEnabledMessageCompanion2.ColorUtilsCompanion;
        Intrinsics.checkNotNull(stateRecord, "");
        return new StateMapMutableValuesIterator(snapshotStateMapIsEnabledMessageCompanion, ((ImmutableSet) ((SnapshotStateMap.StateMapStateRecord) SnapshotKt.ColorUtilsCompanion((SnapshotStateMap.StateMapStateRecord) stateRecord, snapshotStateMapIsEnabledMessageCompanion2)).ColorUtilsCompanion.entrySet()).iterator());
    }
}
