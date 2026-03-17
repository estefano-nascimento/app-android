package androidx.compose.runtime.snapshots;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0010&\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u0004B5\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t0\b¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/runtime/snapshots/StateMapMutableEntriesIterator;", "K", "V", "Landroidx/compose/runtime/snapshots/StateMapMutableIterator;", "", "", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "p0", "", "", "p1", "<init>", "(Landroidx/compose/runtime/snapshots/SnapshotStateMap;Ljava/util/Iterator;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class StateMapMutableEntriesIterator<K, V> extends StateMapMutableIterator<K, V> implements Iterator<Map.Entry<K, V>>, KMutableIterator {
    public StateMapMutableEntriesIterator(SnapshotStateMap<K, V> snapshotStateMap, Iterator<? extends Map.Entry<? extends K, ? extends V>> it) {
        super(snapshotStateMap, it);
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.StateMapMutableEntriesIterator$next$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010'\n\u0002\b\u000b\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u0017\u0010\u0003\u001a\u00028\u00012\u0006\u0010\u0002\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\t\u001a\u00028\u00008\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\u00028\u00018\u0017@\u0017X\u0097\f¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\b"}, d2 = {"Landroidx/compose/runtime/snapshots/StateMapMutableEntriesIterator$next$1;", "", "p0", "setValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "FlutterError", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "IsEnabledMessage", "IsEnabledMessageCompanion", "getValue", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass1 implements Map.Entry<K, V>, KMutableMap.Entry {
        final /* synthetic */ StateMapMutableEntriesIterator<K, V> ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final K IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private V ColorUtils;

        AnonymousClass1(StateMapMutableEntriesIterator<K, V> stateMapMutableEntriesIterator) {
            this.ColorUtilsCompanion = stateMapMutableEntriesIterator;
            Map.Entry<? extends K, ? extends V> entry = stateMapMutableEntriesIterator.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(entry);
            this.IsEnabledMessage = entry.getKey();
            Map.Entry<? extends K, ? extends V> entry2 = stateMapMutableEntriesIterator.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(entry2);
            this.ColorUtils = entry2.getValue();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Map.Entry
        public final V setValue(V p0) {
            StateMapMutableEntriesIterator<K, V> stateMapMutableEntriesIterator = this.ColorUtilsCompanion;
            StateMapMutableEntriesIterator<K, V> stateMapMutableEntriesIterator2 = stateMapMutableEntriesIterator;
            if (stateMapMutableEntriesIterator2.IsEnabledMessage().IsEnabledMessageCompanion() == stateMapMutableEntriesIterator2.ColorUtilsCompanion) {
                V v = (V) getValue();
                stateMapMutableEntriesIterator.IsEnabledMessage().put(getKey(), p0);
                this.ColorUtils = p0;
                return v;
            }
            throw new ConcurrentModificationException();
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.ColorUtils;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.IsEnabledMessage;
        }
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        ColorUtilsCompanion();
        if (this.IsEnabledMessageCompanion != null) {
            return new AnonymousClass1(this);
        }
        throw new IllegalStateException();
    }
}
