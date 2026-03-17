package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import io.ktor.http.LinkHeader;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\r\n\u0002\u0010)\n\u0002\b\u0003\n\u0002\u0010+\n\u0002\b\u0011\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000b\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\u000eJ%\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0010\u001a\u00020\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\fJ\u001d\u0010\u0016\u001a\u00020\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012J\u0018\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b \u0010\u001aJ\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0016¢\u0006\u0004\b\"\u0010#J\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010$J\u0017\u0010%\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b%\u0010\fJ\u001d\u0010&\u001a\u00020\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b&\u0010\u0012J\u001d\u0010'\u001a\u00020\n2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b'\u0010\u0012J \u0010(\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b(\u0010)J%\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\u0006\n\u0004\b.\u0010/R\u001e\u00101\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058\u0017@RX\u0096\u000e¢\u0006\u0006\n\u0004\b1\u0010-R\u0016\u00102\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010-"}, d2 = {"Landroidx/compose/runtime/snapshots/SubList;", "T", "", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "p0", "", "p1", "p2", "<init>", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;II)V", "", ProductAction.ACTION_ADD, "(Ljava/lang/Object;)Z", "", "(ILjava/lang/Object;)V", "", "addAll", "(ILjava/util/Collection;)Z", "(Ljava/util/Collection;)Z", "clear", "()V", "contains", "containsAll", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "lastIndexOf", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", ProductAction.ACTION_REMOVE, "removeAll", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "subList", "(II)Ljava/util/List;", "ColorUtils", "I", "IsEnabledMessage", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class SubList<T> implements List<T>, KMutableList {
    private final int ColorUtils;
    public int ColorUtilsCompanion;
    private int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SnapshotStateList<T> IsEnabledMessageCompanion;

    public SubList(SnapshotStateList<T> snapshotStateList, int i, int i2) {
        this.IsEnabledMessageCompanion = snapshotStateList;
        this.ColorUtils = i;
        StateRecord stateRecord = snapshotStateList.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        this.FlutterError = ((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord)).FlutterError;
        this.ColorUtilsCompanion = i2 - i;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object p0) {
        return indexOf(p0) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> p0) {
        Collection<? extends Object> collection = p0;
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final T get(int p0) {
        StateRecord stateRecord = this.IsEnabledMessageCompanion.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        if (((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord)).FlutterError == this.FlutterError) {
            SnapshotStateListKt.IsEnabledMessage(p0, size());
            return this.IsEnabledMessageCompanion.get(this.ColorUtils + p0);
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.List
    public final int indexOf(Object p0) {
        StateRecord stateRecord = this.IsEnabledMessageCompanion.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        if (((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord)).FlutterError == this.FlutterError) {
            int i = this.ColorUtils;
            Iterator<Integer> it = RangesKt.until(i, size() + i).iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                if (Intrinsics.areEqual(p0, this.IsEnabledMessageCompanion.get(iNextInt))) {
                    return iNextInt - this.ColorUtils;
                }
            }
            return -1;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object p0) {
        StateRecord stateRecord = this.IsEnabledMessageCompanion.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        if (((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord)).FlutterError == this.FlutterError) {
            int size = this.ColorUtils + size();
            do {
                size--;
                if (size < this.ColorUtils) {
                    return -1;
                }
            } while (!Intrinsics.areEqual(p0, this.IsEnabledMessageCompanion.get(size)));
            return size - this.ColorUtils;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(T p0) {
        StateRecord stateRecord = this.IsEnabledMessageCompanion.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        if (((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord)).FlutterError == this.FlutterError) {
            this.IsEnabledMessageCompanion.add(this.ColorUtils + size(), p0);
            this.ColorUtilsCompanion = size() + 1;
            StateRecord stateRecord2 = this.IsEnabledMessageCompanion.IsEnabledMessage;
            Intrinsics.checkNotNull(stateRecord2, "");
            this.FlutterError = ((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord2)).FlutterError;
            return true;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.List
    public final void add(int p0, T p1) {
        StateRecord stateRecord = this.IsEnabledMessageCompanion.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        if (((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord)).FlutterError == this.FlutterError) {
            this.IsEnabledMessageCompanion.add(this.ColorUtils + p0, p1);
            this.ColorUtilsCompanion = size() + 1;
            StateRecord stateRecord2 = this.IsEnabledMessageCompanion.IsEnabledMessage;
            Intrinsics.checkNotNull(stateRecord2, "");
            this.FlutterError = ((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord2)).FlutterError;
            return;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.List
    public final boolean addAll(int p0, Collection<? extends T> p1) {
        StateRecord stateRecord = this.IsEnabledMessageCompanion.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        if (((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord)).FlutterError == this.FlutterError) {
            boolean zAddAll = this.IsEnabledMessageCompanion.addAll(p0 + this.ColorUtils, p1);
            if (zAddAll) {
                this.ColorUtilsCompanion = size() + p1.size();
                StateRecord stateRecord2 = this.IsEnabledMessageCompanion.IsEnabledMessage;
                Intrinsics.checkNotNull(stateRecord2, "");
                this.FlutterError = ((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord2)).FlutterError;
            }
            return zAddAll;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends T> p0) {
        return addAll(size(), p0);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i;
        PersistentList<? extends T> persistentList;
        Snapshot snapshotIsEnabledMessageCompanion;
        boolean z;
        if (size() > 0) {
            StateRecord stateRecord = this.IsEnabledMessageCompanion.IsEnabledMessage;
            Intrinsics.checkNotNull(stateRecord, "");
            if (((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord)).FlutterError != this.FlutterError) {
                throw new ConcurrentModificationException();
            }
            SnapshotStateList<T> snapshotStateList = this.IsEnabledMessageCompanion;
            int i2 = this.ColorUtils;
            int size = size() + i2;
            do {
                synchronized (SnapshotStateListKt.IsEnabledMessageCompanion) {
                    StateRecord stateRecord2 = snapshotStateList.IsEnabledMessage;
                    Intrinsics.checkNotNull(stateRecord2, "");
                    SnapshotStateList.StateListStateRecord stateListStateRecord = (SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord2);
                    i = stateListStateRecord.IsEnabledMessage;
                    persistentList = stateListStateRecord.IsEnabledMessageCompanion;
                    Unit unit = Unit.INSTANCE;
                }
                Intrinsics.checkNotNull(persistentList);
                PersistentList.Builder<? extends T> builderIsEnabledMessageCompanion = persistentList.IsEnabledMessageCompanion();
                builderIsEnabledMessageCompanion.subList(i2, size).clear();
                Unit unit2 = Unit.INSTANCE;
                PersistentList<? extends T> persistentListIsEnabledMessage = builderIsEnabledMessageCompanion.IsEnabledMessage();
                if (Intrinsics.areEqual(persistentListIsEnabledMessage, persistentList)) {
                    break;
                }
                StateRecord stateRecord3 = snapshotStateList.IsEnabledMessage;
                Intrinsics.checkNotNull(stateRecord3, "");
                SnapshotStateList.StateListStateRecord stateListStateRecord2 = (SnapshotStateList.StateListStateRecord) stateRecord3;
                SnapshotKt.WakelockPlusApiCodec();
                synchronized (SnapshotKt.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                    Snapshot.Companion companion = Snapshot.INSTANCE;
                    snapshotIsEnabledMessageCompanion = Snapshot.Companion.IsEnabledMessageCompanion();
                    SnapshotStateList.StateListStateRecord stateListStateRecord3 = (SnapshotStateList.StateListStateRecord) SnapshotKt.ColorUtils(stateListStateRecord2, snapshotStateList, snapshotIsEnabledMessageCompanion);
                    synchronized (SnapshotStateListKt.IsEnabledMessageCompanion) {
                        if (stateListStateRecord3.IsEnabledMessage == i) {
                            stateListStateRecord3.IsEnabledMessageCompanion = persistentListIsEnabledMessage;
                            z = true;
                            stateListStateRecord3.IsEnabledMessage++;
                            stateListStateRecord3.FlutterError++;
                        } else {
                            z = false;
                        }
                    }
                }
                SnapshotKt.ColorUtilsCompanion(snapshotIsEnabledMessageCompanion, snapshotStateList);
            } while (!z);
            this.ColorUtilsCompanion = 0;
            StateRecord stateRecord4 = this.IsEnabledMessageCompanion.IsEnabledMessage;
            Intrinsics.checkNotNull(stateRecord4, "");
            this.FlutterError = ((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord4)).FlutterError;
        }
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator(int p0) {
        StateRecord stateRecord = this.IsEnabledMessageCompanion.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        if (((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord)).FlutterError == this.FlutterError) {
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = p0 - 1;
            return new AnonymousClass1(intRef, this);
        }
        throw new ConcurrentModificationException();
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.SubList$listIterator$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010+\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u0010\u0010\u0006\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\n"}, d2 = {"Landroidx/compose/runtime/snapshots/SubList$listIterator$1;", "", "", "hasNext", "()Z", "hasPrevious", LinkHeader.Rel.Next, "()Ljava/lang/Object;", "", "nextIndex", "()I", "previous", "previousIndex"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass1 implements ListIterator<T>, KMutableListIterator {
        final /* synthetic */ Ref.IntRef FlutterError;
        final /* synthetic */ SubList<T> IsEnabledMessageCompanion;

        AnonymousClass1(Ref.IntRef intRef, SubList<T> subList) {
            this.FlutterError = intRef;
            this.IsEnabledMessageCompanion = subList;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.FlutterError.element >= 0;
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.FlutterError.element + 1;
        }

        @Override // java.util.ListIterator
        public final T previous() {
            int i = this.FlutterError.element;
            SnapshotStateListKt.IsEnabledMessage(i, this.IsEnabledMessageCompanion.size());
            this.FlutterError.element = i - 1;
            return this.IsEnabledMessageCompanion.get(i);
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.FlutterError.element;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.FlutterError.element < this.IsEnabledMessageCompanion.size() - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final T next() {
            int i = this.FlutterError.element + 1;
            SnapshotStateListKt.IsEnabledMessage(i, this.IsEnabledMessageCompanion.size());
            this.FlutterError.element = i;
            return this.IsEnabledMessageCompanion.get(i);
        }

        @Override // java.util.ListIterator
        public final /* synthetic */ void add(Object obj) {
            SnapshotStateListKt.IsEnabledMessage();
            throw new KotlinNothingValueException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final /* synthetic */ void remove() {
            SnapshotStateListKt.IsEnabledMessage();
            throw new KotlinNothingValueException();
        }

        @Override // java.util.ListIterator
        public final /* synthetic */ void set(Object obj) {
            SnapshotStateListKt.IsEnabledMessage();
            throw new KotlinNothingValueException();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object p0) {
        int iIndexOf = indexOf(p0);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> p0) {
        boolean z;
        Iterator<? extends Object> it = p0.iterator();
        while (true) {
            while (it.hasNext()) {
                z = remove(it.next()) || z;
            }
            return z;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> p0) {
        StateRecord stateRecord = this.IsEnabledMessageCompanion.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        if (((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord)).FlutterError == this.FlutterError) {
            SnapshotStateList<T> snapshotStateList = this.IsEnabledMessageCompanion;
            int i = this.ColorUtils;
            int iIsEnabledMessageCompanion = snapshotStateList.IsEnabledMessageCompanion(p0, i, size() + i);
            if (iIsEnabledMessageCompanion > 0) {
                StateRecord stateRecord2 = this.IsEnabledMessageCompanion.IsEnabledMessage;
                Intrinsics.checkNotNull(stateRecord2, "");
                this.FlutterError = ((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord2)).FlutterError;
                this.ColorUtilsCompanion = size() - iIsEnabledMessageCompanion;
            }
            return iIsEnabledMessageCompanion > 0;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.List
    public final T set(int p0, T p1) {
        SnapshotStateListKt.IsEnabledMessage(p0, size());
        StateRecord stateRecord = this.IsEnabledMessageCompanion.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        if (((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord)).FlutterError == this.FlutterError) {
            T t = this.IsEnabledMessageCompanion.set(p0 + this.ColorUtils, p1);
            StateRecord stateRecord2 = this.IsEnabledMessageCompanion.IsEnabledMessage;
            Intrinsics.checkNotNull(stateRecord2, "");
            this.FlutterError = ((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord2)).FlutterError;
            return t;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.List
    public final List<T> subList(int p0, int p1) {
        if (p0 < 0 || p0 > p1 || p1 > size()) {
            throw new IllegalArgumentException("fromIndex or toIndex are out of bounds".toString());
        }
        StateRecord stateRecord = this.IsEnabledMessageCompanion.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        if (((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord)).FlutterError == this.FlutterError) {
            SnapshotStateList<T> snapshotStateList = this.IsEnabledMessageCompanion;
            int i = this.ColorUtils;
            return new SubList(snapshotStateList, p0 + i, p1 + i);
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return this.ColorUtilsCompanion;
    }

    @Override // java.util.List
    public final T remove(int i) {
        StateRecord stateRecord = this.IsEnabledMessageCompanion.IsEnabledMessage;
        Intrinsics.checkNotNull(stateRecord, "");
        if (((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord)).FlutterError == this.FlutterError) {
            T tRemove = this.IsEnabledMessageCompanion.remove(this.ColorUtils + i);
            this.ColorUtilsCompanion = size() - 1;
            StateRecord stateRecord2 = this.IsEnabledMessageCompanion.IsEnabledMessage;
            Intrinsics.checkNotNull(stateRecord2, "");
            this.FlutterError = ((SnapshotStateList.StateListStateRecord) SnapshotKt.FlutterError((SnapshotStateList.StateListStateRecord) stateRecord2)).FlutterError;
            return tRemove;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }
}
