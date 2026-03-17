package io.ktor.util.collections;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.ContentDisposition;
import io.ktor.http.LinkHeader;
import io.ktor.util.Hash;
import io.ktor.util.KtorExperimentalAPI;
import io.ktor.util.collections.internal.ConcurrentListSlice;
import io.ktor.util.collections.internal.SharedList;
import io.ktor.utils.io.NativeUtilsJvmKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes11.dex */
@KtorExperimentalAPI
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u000f\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0015\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001aJ\u001d\u0010\u0017\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001dJ\u001e\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u00102\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000 H\u0016J\u0016\u0010\u001e\u001a\u00020\u00182\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000 H\u0016J\u0010\u0010!\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010H\u0002J\b\u0010\"\u001a\u00020\u001bH\u0016J\u0016\u0010#\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u001aJ\u0016\u0010$\u001a\u00020\u00182\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000 H\u0016J\u0013\u0010%\u001a\u00020\u00182\b\u0010&\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\u0016\u0010'\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00020\u0010H\u0096\u0002¢\u0006\u0002\u0010(J\b\u0010)\u001a\u00020\u0010H\u0016J\u0012\u0010*\u001a\u00020\u001b2\b\b\u0002\u0010+\u001a\u00020\u0010H\u0002J\u0015\u0010,\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010-J\b\u0010.\u001a\u00020\u0018H\u0016J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u000000H\u0096\u0002J\u0015\u00101\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010-J\u000e\u00102\u001a\b\u0012\u0004\u0012\u00028\u000003H\u0016J\u0016\u00102\u001a\b\u0012\u0004\u0012\u00028\u0000032\u0006\u0010\u001c\u001a\u00020\u0010H\u0016J\u0015\u00104\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001aJ\u0016\u00105\u001a\u00020\u00182\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000 H\u0016J\u0015\u00106\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0002\u0010(J\u0018\u00107\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u0010H\u0002J\u0016\u00109\u001a\u00020\u00182\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000 H\u0016J\u001e\u0010:\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010;J\u001e\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010=\u001a\u00020\u00102\u0006\u0010>\u001a\u00020\u0010H\u0016J\u0010\u0010?\u001a\u00020\u001b2\u0006\u0010@\u001a\u00020\u0010H\u0002J\b\u0010A\u001a\u00020BH\u0016R7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0012\u0010\r\u001a\u00060\u000ej\u0002`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00108V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006C"}, d2 = {"Lio/ktor/util/collections/ConcurrentList;", "T", "", "()V", "<set-?>", "Lio/ktor/util/collections/internal/SharedList;", "data", "getData", "()Lio/ktor/util/collections/internal/SharedList;", "setData", "(Lio/ktor/util/collections/internal/SharedList;)V", "data$delegate", "Lkotlin/properties/ReadWriteProperty;", "lock", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "", ContentDisposition.Parameters.Size, "getSize", "()I", "setSize", "(I)V", "size$delegate", ProductAction.ACTION_ADD, "", "element", "(Ljava/lang/Object;)Z", "", FirebaseAnalytics.Param.INDEX, "(ILjava/lang/Object;)V", "addAll", "elements", "", "checkIndex", "clear", "contains", "containsAll", "equals", "other", "get", "(I)Ljava/lang/Object;", "hashCode", "increaseCapacity", "targetCapacity", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "iterator", "", "lastIndexOf", "listIterator", "", ProductAction.ACTION_REMOVE, "removeAll", "removeAt", "reserve", "gapSize", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "subList", "fromIndex", "toIndex", "sweep", "firstNull", "toString", "", "ktor-utils"}, k = 1, mv = {1, 4, 1})
public final class ConcurrentList<T> implements List<T>, KMutableList {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(ConcurrentList.class, "data", "getData()Lio/ktor/util/collections/internal/SharedList;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ConcurrentList.class, ContentDisposition.Parameters.Size, "getSize()I", 0))};

    /* JADX INFO: renamed from: data$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty data;
    private final Object lock;

    /* JADX INFO: renamed from: size$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty io.ktor.http.ContentDisposition.Parameters.Size java.lang.String;

    public ConcurrentList() {
        final SharedList sharedList = new SharedList(32);
        this.data = new ReadWriteProperty<Object, SharedList<T>>(sharedList) { // from class: io.ktor.util.collections.ConcurrentList$$special$$inlined$shared$1
            final /* synthetic */ Object $value;
            private SharedList<T> value;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$value = sharedList;
                this.value = sharedList;
            }

            @Override // kotlin.properties.ReadWriteProperty
            public final void setValue(Object thisRef, KProperty<?> property, SharedList<T> value) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                this.value = value;
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public final SharedList<T> getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                return this.value;
            }
        };
        final int i = 0;
        this.io.ktor.http.ContentDisposition.Parameters.Size java.lang.String = new ReadWriteProperty<Object, Integer>(i) { // from class: io.ktor.util.collections.ConcurrentList$$special$$inlined$shared$2
            final /* synthetic */ Object $value;
            private Integer value;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$value = i;
                this.value = i;
            }

            @Override // kotlin.properties.ReadWriteProperty
            public final void setValue(Object thisRef, KProperty<?> property, Integer value) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                this.value = value;
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public final Integer getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                return this.value;
            }
        };
        this.lock = new Object();
        NativeUtilsJvmKt.makeShared(this);
    }

    @Override // java.util.List
    public final T remove(int i) {
        return removeAt(i);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return getSize();
    }

    @Override // java.util.List, java.util.Collection
    public final int hashCode() {
        int iCombine;
        synchronized (this.lock) {
            iCombine = 7;
            for (T t : this) {
                Hash hash = Hash.INSTANCE;
                Object[] objArr = new Object[2];
                int iHashCode = 0;
                objArr[0] = Integer.valueOf(iCombine);
                if (t != null) {
                    iHashCode = t.hashCode();
                }
                objArr[1] = Integer.valueOf(iHashCode);
                iCombine = hash.combine(objArr);
            }
        }
        return iCombine;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean equals(Object other) {
        boolean z;
        synchronized (this.lock) {
            z = false;
            if (other != null) {
                if ((other instanceof List) && ((List) other).size() == size()) {
                    Iterator<T> it = iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            z = true;
                            break;
                        }
                        T next = it.next();
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        if (!Intrinsics.areEqual(((List) other).get(i), next)) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return z;
    }

    public final String toString() {
        String string;
        synchronized (this.lock) {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            int i = 0;
            for (T t : this) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                sb.append(String.valueOf(t));
                if (i2 < size()) {
                    sb.append(", ");
                }
                i = i2;
            }
            sb.append(']');
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
        }
        return string;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object element) {
        return indexOf(element) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "");
        Collection<? extends Object> collection = elements;
        if (collection.isEmpty()) {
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
    public final T get(int i) {
        T t;
        synchronized (this.lock) {
            if (i >= size()) {
                throw new NoSuchElementException();
            }
            t = getData().get(i);
            Intrinsics.checkNotNull(t);
        }
        return t;
    }

    @Override // java.util.List
    public final int indexOf(Object element) {
        synchronized (this.lock) {
            int size = size();
            for (int i = 0; i < size; i++) {
                if (Intrinsics.areEqual(getData().get(i), element)) {
                    return i;
                }
            }
            return -1;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object element) {
        synchronized (this.lock) {
            for (int size = size() - 1; size >= 0; size--) {
                if (Intrinsics.areEqual(getData().get(size), element)) {
                    return size;
                }
            }
            return -1;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(T t) {
        synchronized (this.lock) {
            if (size() >= getData().size()) {
                increaseCapacity$default(this, 0, 1, null);
            }
            getData().set(size(), (Object) t);
            setSize(size() + 1);
        }
        return true;
    }

    @Override // java.util.List
    public final void add(int i, T t) {
        reserve(i, 1);
        getData().set(i, (Object) t);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection<? extends T> elements) {
        Intrinsics.checkNotNullParameter(elements, "");
        reserve(i, elements.size());
        Iterator<? extends T> it = elements.iterator();
        while (it.hasNext()) {
            getData().set(i, (Object) it.next());
            i++;
        }
        return !elements.isEmpty();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends T> elements) {
        Intrinsics.checkNotNullParameter(elements, "");
        Collection<? extends T> collection = elements;
        if (!collection.isEmpty()) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext() && add(it.next())) {
            }
        }
        return !elements.isEmpty();
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        synchronized (this.lock) {
            setData(new SharedList<>(32));
            setSize(0);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: io.ktor.util.collections.ConcurrentList$listIterator$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010+\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\n\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0005R+\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f8G@GX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0019"}, d2 = {"Lio/ktor/util/collections/ConcurrentList$listIterator$1;", "", "element", "", ProductAction.ACTION_ADD, "(Ljava/lang/Object;)V", "", "hasNext", "()Z", "hasPrevious", LinkHeader.Rel.Next, "()Ljava/lang/Object;", "", "nextIndex", "()I", "previous", "previousIndex", ProductAction.ACTION_REMOVE, "()V", "set", "<set-?>", "current$delegate", "Lkotlin/properties/ReadWriteProperty;", "getCurrent", "setCurrent", "(I)V", "current"}, k = 1, mv = {1, 4, 1})
    public static final class AnonymousClass1 implements ListIterator<T>, KMutableListIterator {
        static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(AnonymousClass1.class, "current", "getCurrent()I", 0))};
        final /* synthetic */ int $index;

        /* JADX INFO: renamed from: current$delegate, reason: from kotlin metadata */
        private final ReadWriteProperty current;

        AnonymousClass1(int i) {
            this.$index = i;
            final Integer numValueOf = Integer.valueOf(i);
            this.current = new ReadWriteProperty<Object, Integer>(numValueOf) { // from class: io.ktor.util.collections.ConcurrentList$listIterator$1$$special$$inlined$shared$1
                final /* synthetic */ Object $value;
                private Integer value;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.$value = numValueOf;
                    this.value = numValueOf;
                }

                @Override // kotlin.properties.ReadWriteProperty
                public final void setValue(Object thisRef, KProperty<?> property, Integer value) {
                    Intrinsics.checkNotNullParameter(thisRef, "");
                    Intrinsics.checkNotNullParameter(property, "");
                    this.value = value;
                }

                @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
                public final Integer getValue(Object thisRef, KProperty<?> property) {
                    Intrinsics.checkNotNullParameter(thisRef, "");
                    Intrinsics.checkNotNullParameter(property, "");
                    return this.value;
                }
            };
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return getCurrent() < ConcurrentList.this.size();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final T next() {
            ConcurrentList concurrentList = ConcurrentList.this;
            int current = getCurrent();
            setCurrent(current + 1);
            return (T) concurrentList.get(current);
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            ConcurrentList.this.remove(getCurrent() - 1);
            setCurrent(getCurrent() - 1);
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return getCurrent() > 0;
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return getCurrent() + 1;
        }

        @Override // java.util.ListIterator
        public final T previous() {
            ConcurrentList concurrentList = ConcurrentList.this;
            int current = getCurrent();
            setCurrent(current - 1);
            return (T) concurrentList.get(current);
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return getCurrent() - 1;
        }

        @Override // java.util.ListIterator
        public final void add(T t) {
            ConcurrentList.this.add(getCurrent(), t);
        }

        @Override // java.util.ListIterator
        public final void set(T element) {
            ConcurrentList.this.set(getCurrent() - 1, element);
        }

        public final void setCurrent(int i) {
            this.current.setValue(this, $$delegatedProperties[0], Integer.valueOf(i));
        }

        public final int getCurrent() {
            return ((Number) this.current.getValue(this, $$delegatedProperties[0])).intValue();
        }
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator(int i) {
        return new AnonymousClass1(i);
    }

    @Override // java.util.List
    public final List<T> subList(int fromIndex, int toIndex) {
        return new ConcurrentListSlice(this, fromIndex, toIndex);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        synchronized (this.lock) {
            int iIndexOf = indexOf(obj);
            if (iIndexOf < 0) {
                return false;
            }
            remove(iIndexOf);
            return true;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> elements) {
        boolean z;
        Intrinsics.checkNotNullParameter(elements, "");
        Iterator<T> it = elements.iterator();
        while (true) {
            while (it.hasNext()) {
                z = remove(it.next()) || z;
            }
            return z;
        }
    }

    public final T removeAt(int i) {
        T t;
        synchronized (this.lock) {
            checkIndex(i);
            t = getData().get(i);
            getData().set(i, (Object) null);
            sweep(i);
            Intrinsics.checkNotNull(t);
        }
        return t;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> elements) {
        boolean z;
        Intrinsics.checkNotNullParameter(elements, "");
        synchronized (this.lock) {
            int size = size();
            int i = -1;
            z = false;
            for (int i2 = 0; i2 < size; i2++) {
                T t = getData().get(i2);
                Intrinsics.checkNotNull(t);
                if (!elements.contains(t)) {
                    getData().set(i2, (Object) null);
                    z = true;
                    if (i < 0) {
                        i = i2;
                    }
                }
            }
            if (z) {
                sweep(i);
            }
        }
        return z;
    }

    @Override // java.util.List
    public final T set(int i, T element) {
        synchronized (this.lock) {
            checkIndex(i);
            T t = getData().get(i);
            getData().set(i, (Object) element);
            if (t != null) {
                element = t;
            }
        }
        return element;
    }

    private final void checkIndex(int i) {
        if (i >= size() || i < 0) {
            throw new IndexOutOfBoundsException();
        }
    }

    static /* synthetic */ void increaseCapacity$default(ConcurrentList concurrentList, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = concurrentList.getData().size() * 2;
        }
        concurrentList.increaseCapacity(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void increaseCapacity(int targetCapacity) {
        SharedList sharedList = new SharedList(targetCapacity);
        int size = getData().size();
        for (int i = 0; i < size; i++) {
            sharedList.set(i, getData().get(i));
        }
        setData(sharedList);
    }

    private final void sweep(int firstNull) {
        int size = size();
        for (int i = firstNull + 1; i < size; i++) {
            if (getData().get(i) != null) {
                getData().set(firstNull, (Object) getData().get(i));
                firstNull++;
            }
        }
        int size2 = size();
        for (int i2 = firstNull; i2 < size2; i2++) {
            getData().set(i2, (Object) null);
        }
        setSize(firstNull);
    }

    private final void reserve(int i, int gapSize) {
        int size = size();
        while (getData().size() < size + gapSize) {
            increaseCapacity$default(this, 0, 1, null);
        }
        for (int size2 = size() - 1; size2 >= i; size2--) {
            getData().set(size2 + gapSize, (Object) getData().get(size2));
        }
        for (int i2 = i; i2 < i + gapSize; i2++) {
            getData().set(i2, (Object) null);
        }
        setSize(size() + gapSize);
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    public final int getSize() {
        return ((Number) this.io.ktor.http.ContentDisposition.Parameters.Size java.lang.String.getValue(this, $$delegatedProperties[1])).intValue();
    }

    public void setSize(int i) {
        this.io.ktor.http.ContentDisposition.Parameters.Size java.lang.String.setValue(this, $$delegatedProperties[1], Integer.valueOf(i));
    }

    private final void setData(SharedList<T> sharedList) {
        this.data.setValue(this, $$delegatedProperties[0], sharedList);
    }

    private final SharedList<T> getData() {
        return (SharedList) this.data.getValue(this, $$delegatedProperties[0]);
    }
}
