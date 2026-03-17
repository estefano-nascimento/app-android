package androidx.compose.runtime.snapshots;

import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.markers.KMutableSet;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\"\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotMapSet;", "K", "V", "E", "", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "p0", "<init>", "(Landroidx/compose/runtime/snapshots/SnapshotStateMap;)V", "", "clear", "()V", "", "isEmpty", "()Z", "IsEnabledMessage", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "IsEnabledMessageCompanion", "()Landroidx/compose/runtime/snapshots/SnapshotStateMap;"}, k = 1, mv = {1, 8, 0}, xi = 48)
abstract class SnapshotMapSet<K, V, E> implements Set<E>, KMutableSet {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SnapshotStateMap<K, V> IsEnabledMessageCompanion;

    public SnapshotMapSet(SnapshotStateMap<K, V> snapshotStateMap) {
        this.IsEnabledMessageCompanion = snapshotStateMap;
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return this.IsEnabledMessageCompanion.size();
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.IsEnabledMessageCompanion.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.IsEnabledMessageCompanion.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    public final SnapshotStateMap<K, V> IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
