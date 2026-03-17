package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022 \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0003B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000b\u001a\u00020\n2\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0010\u001a\u00020\n2\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\tH\u0016¢\u0006\u0004\b\u0010\u0010\fJ)\u0010\u0011\u001a\u00020\n2\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\tH\u0016¢\u0006\u0004\b\u0011\u0010\f"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotMapEntrySet;", "K", "V", "Landroidx/compose/runtime/snapshots/SnapshotMapSet;", "", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "p0", "<init>", "(Landroidx/compose/runtime/snapshots/SnapshotStateMap;)V", "", "", "containsAll", "(Ljava/util/Collection;)Z", "", "iterator", "()Ljava/util/Iterator;", "removeAll", "retainAll"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class SnapshotMapEntrySet<K, V> extends SnapshotMapSet<K, V, Map.Entry<K, V>> {
    @Override // java.util.Set, java.util.Collection
    public final /* synthetic */ boolean add(Object obj) {
        SnapshotStateMapKt.ColorUtils();
        throw new KotlinNothingValueException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        if (!TypeIntrinsics.isMutableMapEntry(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return Intrinsics.areEqual(IsEnabledMessageCompanion().get(entry.getKey()), entry.getValue());
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return TypeIntrinsics.isMutableMapEntry(obj) && IsEnabledMessageCompanion().remove(((Map.Entry) obj).getKey()) != null;
    }

    public SnapshotMapEntrySet(SnapshotStateMap<K, V> snapshotStateMap) {
        super(snapshotStateMap);
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator<Map.Entry<K, V>> iterator() {
        SnapshotStateMap<K, V> snapshotStateMapIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        SnapshotStateMap<K, V> snapshotStateMapIsEnabledMessageCompanion2 = IsEnabledMessageCompanion();
        StateRecord stateRecord = snapshotStateMapIsEnabledMessageCompanion2.ColorUtilsCompanion;
        Intrinsics.checkNotNull(stateRecord, "");
        return new StateMapMutableEntriesIterator(snapshotStateMapIsEnabledMessageCompanion, ((ImmutableSet) ((SnapshotStateMap.StateMapStateRecord) SnapshotKt.ColorUtilsCompanion((SnapshotStateMap.StateMapStateRecord) stateRecord, snapshotStateMapIsEnabledMessageCompanion2)).ColorUtilsCompanion.entrySet()).iterator());
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> p0) {
        boolean z;
        Iterator<? extends Object> it = p0.iterator();
        while (true) {
            while (it.hasNext()) {
                z = IsEnabledMessageCompanion().remove(((Map.Entry) it.next()).getKey()) != null || z;
            }
            return z;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> p0) {
        PersistentMap<K, ? extends V> persistentMap;
        int i;
        boolean z;
        Snapshot snapshotIsEnabledMessageCompanion;
        Collection<? extends Object> collection = p0;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(collection, 10)), 16));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pair = TuplesKt.to(entry.getKey(), entry.getValue());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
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
            Iterator<Map.Entry<K, V>> it2 = snapshotStateMapIsEnabledMessageCompanion.entrySet().iterator();
            while (true) {
                z = true;
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry<K, V> next = it2.next();
                if (!linkedHashMap.containsKey(next.getKey()) || !Intrinsics.areEqual(linkedHashMap.get(next.getKey()), next.getValue())) {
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
    public final boolean containsAll(Collection<? extends Object> p0) {
        Collection<? extends Object> collection = p0;
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final /* synthetic */ boolean addAll(Collection collection) {
        SnapshotStateMapKt.ColorUtils();
        throw new KotlinNothingValueException();
    }
}
