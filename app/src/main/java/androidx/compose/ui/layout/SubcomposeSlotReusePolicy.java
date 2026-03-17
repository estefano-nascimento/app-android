package androidx.compose.ui.layout;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\nJ#\u0010\u0005\u001a\u00020\u00042\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy;", "", "p0", "p1", "", "FlutterError", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy$SlotIdsSet;", "", "(Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy$SlotIdsSet;)V", "SlotIdsSet"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface SubcomposeSlotReusePolicy {
    void FlutterError(SlotIdsSet p0);

    boolean FlutterError(Object p0, Object p1);

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u0000\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010)\n\u0002\b\b\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u001b\b\u0000\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0096\u0003¢\u0006\u0004\b\u000b\u0010\fJ \u0010\r\u001a\u00020\n2\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0011H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u001d\u0010\u0015\u001a\u00020\n2\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¢\u0006\u0004\b\u0015\u0010\u000eJ\u001d\u0010\u0016\u001a\u00020\n2\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¢\u0006\u0004\b\u0016\u0010\u000eR\u001c\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy$SlotIdsSet;", "", "", "", "p0", "<init>", "(Ljava/util/Set;)V", "", "clear", "()V", "", "contains", "(Ljava/lang/Object;)Z", "containsAll", "(Ljava/util/Collection;)Z", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", ProductAction.ACTION_REMOVE, "removeAll", "retainAll", "IsEnabledMessage", "Ljava/util/Set;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class SlotIdsSet implements Collection<Object>, KMappedMarker {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        final Set<Object> IsEnabledMessageCompanion;

        private SlotIdsSet(Set<Object> set) {
            this.IsEnabledMessageCompanion = set;
        }

        @Override // java.util.Collection
        public final /* bridge */ /* synthetic */ boolean add(Object obj) {
            return this.IsEnabledMessageCompanion.add(obj);
        }

        public /* synthetic */ SlotIdsSet(LinkedHashSet linkedHashSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new LinkedHashSet() : linkedHashSet);
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final Iterator<Object> iterator() {
            return this.IsEnabledMessageCompanion.iterator();
        }

        @Override // java.util.Collection
        public final boolean remove(Object p0) {
            return this.IsEnabledMessageCompanion.remove(p0);
        }

        @Override // java.util.Collection
        public final boolean removeAll(Collection<? extends Object> p0) {
            return this.IsEnabledMessageCompanion.remove(p0);
        }

        @Override // java.util.Collection
        public final boolean retainAll(Collection<? extends Object> p0) {
            return this.IsEnabledMessageCompanion.retainAll(p0);
        }

        @Override // java.util.Collection
        public final void clear() {
            this.IsEnabledMessageCompanion.clear();
        }

        @Override // java.util.Collection
        public final /* bridge */ int size() {
            return this.IsEnabledMessageCompanion.size();
        }

        @Override // java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) CollectionToArray.toArray(this, tArr);
        }

        @Override // java.util.Collection
        public final Object[] toArray() {
            return CollectionToArray.toArray(this);
        }

        @Override // java.util.Collection
        public final boolean removeIf(Predicate<? super Object> predicate) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Collection
        public final boolean isEmpty() {
            return this.IsEnabledMessageCompanion.isEmpty();
        }

        @Override // java.util.Collection
        public final boolean containsAll(Collection<? extends Object> p0) {
            return this.IsEnabledMessageCompanion.containsAll(p0);
        }

        @Override // java.util.Collection
        public final boolean contains(Object p0) {
            return this.IsEnabledMessageCompanion.contains(p0);
        }

        @Override // java.util.Collection
        public final boolean addAll(Collection<? extends Object> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public SlotIdsSet() {
            this(null, 1, 0 == true ? 1 : 0);
        }
    }
}
