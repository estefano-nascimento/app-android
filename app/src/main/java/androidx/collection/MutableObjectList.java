package androidx.collection;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import io.ktor.http.LinkHeader;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0003\u000b\f\rB\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\u0006J\u0015\u0010\t\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Landroidx/collection/MutableObjectList;", "E", "Landroidx/collection/ObjectList;", "", "p0", "<init>", "(I)V", "", "FlutterError", "IsEnabledMessage", "(I)Ljava/lang/Object;", "MutableObjectListIterator", "ObjectListMutableList", "SubList"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MutableObjectList<E> extends ObjectList<E> {
    public /* synthetic */ MutableObjectList(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 16 : i);
    }

    public MutableObjectList(int i) {
        super(i, null);
    }

    public final void FlutterError(int p0) {
        Object[] objArr = this.IsEnabledMessageCompanion;
        if (objArr.length < p0) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(p0, (objArr.length * 3) / 2));
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
            this.IsEnabledMessageCompanion = objArrCopyOf;
        }
    }

    public final E IsEnabledMessage(int p0) {
        if (p0 < 0 || p0 >= this.FlutterError) {
            StringBuilder sb = new StringBuilder("Index ");
            sb.append(p0);
            sb.append(" must be in 0..");
            sb.append(this.FlutterError - 1);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        Object[] objArr = this.IsEnabledMessageCompanion;
        E e = (E) objArr[p0];
        if (p0 != this.FlutterError - 1) {
            ArraysKt.copyInto(objArr, objArr, p0, p0 + 1, this.FlutterError);
        }
        this.FlutterError--;
        objArr[this.FlutterError] = null;
        return e;
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0018\u0010\u000bR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c"}, d2 = {"Landroidx/collection/MutableObjectList$MutableObjectListIterator;", "T", "", "", "p0", "", "p1", "<init>", "(Ljava/util/List;I)V", "", ProductAction.ACTION_ADD, "(Ljava/lang/Object;)V", "", "hasNext", "()Z", "hasPrevious", LinkHeader.Rel.Next, "()Ljava/lang/Object;", "nextIndex", "()I", "previous", "previousIndex", ProductAction.ACTION_REMOVE, "()V", "set", "IsEnabledMessage", "Ljava/util/List;", "IsEnabledMessageCompanion", "I", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class MutableObjectListIterator<T> implements ListIterator<T>, KMutableListIterator {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final List<T> IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private int ColorUtilsCompanion;

        public MutableObjectListIterator(List<T> list, int i) {
            Intrinsics.checkNotNullParameter(list, "");
            this.IsEnabledMessageCompanion = list;
            this.ColorUtilsCompanion = i - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.ColorUtilsCompanion < this.IsEnabledMessageCompanion.size() - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final T next() {
            List<T> list = this.IsEnabledMessageCompanion;
            int i = this.ColorUtilsCompanion + 1;
            this.ColorUtilsCompanion = i;
            return list.get(i);
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            this.IsEnabledMessageCompanion.remove(this.ColorUtilsCompanion);
            this.ColorUtilsCompanion--;
        }

        @Override // java.util.ListIterator
        public final T previous() {
            List<T> list = this.IsEnabledMessageCompanion;
            int i = this.ColorUtilsCompanion;
            this.ColorUtilsCompanion = i - 1;
            return list.get(i);
        }

        @Override // java.util.ListIterator
        public final void add(T p0) {
            List<T> list = this.IsEnabledMessageCompanion;
            int i = this.ColorUtilsCompanion + 1;
            this.ColorUtilsCompanion = i;
            list.add(i, p0);
        }

        @Override // java.util.ListIterator
        public final void set(T p0) {
            this.IsEnabledMessageCompanion.set(this.ColorUtilsCompanion, p0);
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.ColorUtilsCompanion;
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.ColorUtilsCompanion + 1;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.ColorUtilsCompanion >= 0;
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\r\n\u0002\u0010)\n\u0002\b\u0003\n\u0002\u0010+\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0005\u0010\nJ%\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\f\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u001d\u0010\u0012\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u000eJ\u0018\u0010\u0013\u001a\u00028\u00012\u0006\u0010\u0003\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u0019H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001c\u0010\u0016J\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u001d2\u0006\u0010\u0003\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010 J\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0001H\u0016¢\u0006\u0004\b!\u0010\u0006J\u001d\u0010\"\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\"\u0010\u000eJ\u001d\u0010#\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b#\u0010\u000eJ \u0010$\u001a\u00028\u00012\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b$\u0010%J%\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010'R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00010(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*"}, d2 = {"Landroidx/collection/MutableObjectList$ObjectListMutableList;", "T", "", "p0", "", ProductAction.ACTION_ADD, "(Ljava/lang/Object;)Z", "", "p1", "", "(ILjava/lang/Object;)V", "", "addAll", "(ILjava/util/Collection;)Z", "(Ljava/util/Collection;)Z", "clear", "()V", "contains", "containsAll", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "lastIndexOf", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", ProductAction.ACTION_REMOVE, "removeAll", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "subList", "(II)Ljava/util/List;", "Landroidx/collection/MutableObjectList;", "IsEnabledMessageCompanion", "Landroidx/collection/MutableObjectList;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class ObjectListMutableList<T> implements List<T>, KMutableList {

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final MutableObjectList<T> ColorUtilsCompanion;

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return this.ColorUtilsCompanion.FlutterError;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean containsAll(Collection<? extends Object> p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            MutableObjectList<T> mutableObjectList = this.ColorUtilsCompanion;
            Collection<? extends Object> collection = p0;
            Intrinsics.checkNotNullParameter(collection, "");
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (mutableObjectList.ColorUtilsCompanion(it.next()) < 0) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List
        public final T get(int p0) {
            ObjectListKt.FlutterError(this, p0);
            MutableObjectList<T> mutableObjectList = this.ColorUtilsCompanion;
            if (p0 < 0 || p0 >= mutableObjectList.FlutterError) {
                StringBuilder sb = new StringBuilder("Index ");
                sb.append(p0);
                sb.append(" must be in 0..");
                sb.append(mutableObjectList.FlutterError - 1);
                throw new IndexOutOfBoundsException(sb.toString());
            }
            return (T) mutableObjectList.IsEnabledMessageCompanion[p0];
        }

        @Override // java.util.List
        public final int indexOf(Object p0) {
            return this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public final Iterator<T> iterator() {
            return new MutableObjectListIterator(this, 0);
        }

        @Override // java.util.List
        public final int lastIndexOf(Object p0) {
            MutableObjectList<T> mutableObjectList = this.ColorUtilsCompanion;
            if (p0 == null) {
                Object[] objArr = mutableObjectList.IsEnabledMessageCompanion;
                for (int i = mutableObjectList.FlutterError - 1; i >= 0; i--) {
                    if (objArr[i] == null) {
                        return i;
                    }
                }
                return -1;
            }
            Object[] objArr2 = mutableObjectList.IsEnabledMessageCompanion;
            for (int i2 = mutableObjectList.FlutterError - 1; i2 >= 0; i2--) {
                if (p0.equals(objArr2[i2])) {
                    return i2;
                }
            }
            return -1;
        }

        @Override // java.util.List
        public final boolean addAll(int p0, Collection<? extends T> p1) {
            Intrinsics.checkNotNullParameter(p1, "");
            MutableObjectList<T> mutableObjectList = this.ColorUtilsCompanion;
            Intrinsics.checkNotNullParameter(p1, "");
            if (p0 < 0 || p0 > mutableObjectList.FlutterError) {
                StringBuilder sb = new StringBuilder("Index ");
                sb.append(p0);
                sb.append(" must be in 0..");
                sb.append(mutableObjectList.FlutterError);
                throw new IndexOutOfBoundsException(sb.toString());
            }
            int i = 0;
            if (p1.isEmpty()) {
                return false;
            }
            mutableObjectList.FlutterError(mutableObjectList.FlutterError + p1.size());
            Object[] objArr = mutableObjectList.IsEnabledMessageCompanion;
            if (p0 != mutableObjectList.FlutterError) {
                ArraysKt.copyInto(objArr, objArr, p1.size() + p0, p0, mutableObjectList.FlutterError);
            }
            for (T t : p1) {
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                objArr[i + p0] = t;
                i++;
            }
            mutableObjectList.FlutterError += p1.size();
            return true;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean addAll(Collection<? extends T> p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            MutableObjectList<T> mutableObjectList = this.ColorUtilsCompanion;
            Collection<? extends T> collection = p0;
            Intrinsics.checkNotNullParameter(collection, "");
            int i = mutableObjectList.FlutterError;
            Intrinsics.checkNotNullParameter(collection, "");
            for (T t : collection) {
                mutableObjectList.FlutterError(mutableObjectList.FlutterError + 1);
                mutableObjectList.IsEnabledMessageCompanion[mutableObjectList.FlutterError] = t;
                mutableObjectList.FlutterError++;
            }
            return i != mutableObjectList.FlutterError;
        }

        @Override // java.util.List
        public final ListIterator<T> listIterator() {
            return new MutableObjectListIterator(this, 0);
        }

        @Override // java.util.List
        public final ListIterator<T> listIterator(int p0) {
            return new MutableObjectListIterator(this, p0);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.util.List, java.util.Collection
        public final boolean removeAll(Collection<? extends Object> p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            MutableObjectList<T> mutableObjectList = this.ColorUtilsCompanion;
            Collection<? extends Object> collection = p0;
            Intrinsics.checkNotNullParameter(collection, "");
            int i = mutableObjectList.FlutterError;
            Intrinsics.checkNotNullParameter(collection, "");
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                int iColorUtilsCompanion = mutableObjectList.ColorUtilsCompanion(it.next());
                if (iColorUtilsCompanion >= 0) {
                    mutableObjectList.IsEnabledMessage(iColorUtilsCompanion);
                }
            }
            return i != mutableObjectList.FlutterError;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(Collection<? extends Object> p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            MutableObjectList<T> mutableObjectList = this.ColorUtilsCompanion;
            Intrinsics.checkNotNullParameter(p0, "");
            int i = mutableObjectList.FlutterError;
            Object[] objArr = mutableObjectList.IsEnabledMessageCompanion;
            int i2 = mutableObjectList.FlutterError;
            while (true) {
                i2--;
                if (i2 < 0) {
                    break;
                }
                if (!p0.contains(objArr[i2])) {
                    mutableObjectList.IsEnabledMessage(i2);
                }
            }
            return i != mutableObjectList.FlutterError;
        }

        @Override // java.util.List
        public final T set(int p0, T p1) {
            ObjectListKt.FlutterError(this, p0);
            MutableObjectList<T> mutableObjectList = this.ColorUtilsCompanion;
            if (p0 < 0 || p0 >= mutableObjectList.FlutterError) {
                StringBuilder sb = new StringBuilder("set index ");
                sb.append(p0);
                sb.append(" must be between 0 .. ");
                sb.append(mutableObjectList.FlutterError - 1);
                throw new IndexOutOfBoundsException(sb.toString());
            }
            Object[] objArr = mutableObjectList.IsEnabledMessageCompanion;
            T t = (T) objArr[p0];
            objArr[p0] = p1;
            return t;
        }

        @Override // java.util.List
        public final List<T> subList(int p0, int p1) {
            ObjectListMutableList<T> objectListMutableList = this;
            ObjectListKt.IsEnabledMessageCompanion(objectListMutableList, p0, p1);
            return new SubList(objectListMutableList, p0, p1);
        }

        @Override // java.util.List
        public final void add(int p0, T p1) {
            MutableObjectList<T> mutableObjectList = this.ColorUtilsCompanion;
            if (p0 < 0 || p0 > mutableObjectList.FlutterError) {
                StringBuilder sb = new StringBuilder("Index ");
                sb.append(p0);
                sb.append(" must be in 0..");
                sb.append(mutableObjectList.FlutterError);
                throw new IndexOutOfBoundsException(sb.toString());
            }
            mutableObjectList.FlutterError(mutableObjectList.FlutterError + 1);
            Object[] objArr = mutableObjectList.IsEnabledMessageCompanion;
            if (p0 != mutableObjectList.FlutterError) {
                ArraysKt.copyInto(objArr, objArr, p0 + 1, p0, mutableObjectList.FlutterError);
            }
            objArr[p0] = p1;
            mutableObjectList.FlutterError++;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean add(T p0) {
            MutableObjectList<T> mutableObjectList = this.ColorUtilsCompanion;
            mutableObjectList.FlutterError(mutableObjectList.FlutterError + 1);
            mutableObjectList.IsEnabledMessageCompanion[mutableObjectList.FlutterError] = p0;
            mutableObjectList.FlutterError++;
            return true;
        }

        @Override // java.util.List, java.util.Collection
        public final void clear() {
            MutableObjectList<T> mutableObjectList = this.ColorUtilsCompanion;
            ArraysKt.fill(mutableObjectList.IsEnabledMessageCompanion, (Object) null, 0, mutableObjectList.FlutterError);
            mutableObjectList.FlutterError = 0;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean contains(Object p0) {
            return this.ColorUtilsCompanion.ColorUtilsCompanion(p0) >= 0;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
            return this.ColorUtilsCompanion.FlutterError == 0;
        }

        @Override // java.util.List
        public final T remove(int i) {
            ObjectListKt.FlutterError(this, i);
            return this.ColorUtilsCompanion.IsEnabledMessage(i);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean remove(Object p0) {
            MutableObjectList<T> mutableObjectList = this.ColorUtilsCompanion;
            int iColorUtilsCompanion = mutableObjectList.ColorUtilsCompanion(p0);
            if (iColorUtilsCompanion < 0) {
                return false;
            }
            mutableObjectList.IsEnabledMessage(iColorUtilsCompanion);
            return true;
        }

        @Override // java.util.List, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            Intrinsics.checkNotNullParameter(tArr, "");
            return (T[]) CollectionToArray.toArray(this, tArr);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray() {
            return CollectionToArray.toArray(this);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\r\n\u0002\u0010)\n\u0002\b\u0003\n\u0002\u0010+\n\u0002\b\u0010\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B%\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\n\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\n\u0010\rJ%\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u000f\u001a\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u000bJ\u001d\u0010\u0015\u001a\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0011J\u0018\u0010\u0016\u001a\u00028\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\u001cH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001f\u0010\u0019J\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00010 H\u0016¢\u0006\u0004\b!\u0010\"J\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00010 2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010#J\u0017\u0010$\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00028\u0001H\u0016¢\u0006\u0004\b$\u0010\u000bJ\u001d\u0010%\u001a\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b%\u0010\u0011J\u001d\u0010&\u001a\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b&\u0010\u0011J \u0010'\u001a\u00028\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b'\u0010(J%\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010-\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010,"}, d2 = {"Landroidx/collection/MutableObjectList$SubList;", "T", "", "p0", "", "p1", "p2", "<init>", "(Ljava/util/List;II)V", "", ProductAction.ACTION_ADD, "(Ljava/lang/Object;)Z", "", "(ILjava/lang/Object;)V", "", "addAll", "(ILjava/util/Collection;)Z", "(Ljava/util/Collection;)Z", "clear", "()V", "contains", "containsAll", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "lastIndexOf", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", ProductAction.ACTION_REMOVE, "removeAll", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "subList", "(II)Ljava/util/List;", "IsEnabledMessageCompanion", "I", "ColorUtils", "Ljava/util/List;", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class SubList<T> implements List<T>, KMutableList {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final List<T> FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final int ColorUtils;
        private int IsEnabledMessageCompanion;

        public SubList(List<T> list, int i, int i2) {
            Intrinsics.checkNotNullParameter(list, "");
            this.FlutterError = list;
            this.ColorUtils = i;
            this.IsEnabledMessageCompanion = i2;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean contains(Object p0) {
            int i = this.IsEnabledMessageCompanion;
            for (int i2 = this.ColorUtils; i2 < i; i2++) {
                if (Intrinsics.areEqual(this.FlutterError.get(i2), p0)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean containsAll(Collection<? extends Object> p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Iterator<T> it = p0.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List
        public final T get(int p0) {
            ObjectListKt.FlutterError(this, p0);
            return this.FlutterError.get(p0 + this.ColorUtils);
        }

        @Override // java.util.List
        public final int indexOf(Object p0) {
            int i = this.IsEnabledMessageCompanion;
            for (int i2 = this.ColorUtils; i2 < i; i2++) {
                if (Intrinsics.areEqual(this.FlutterError.get(i2), p0)) {
                    return i2 - this.ColorUtils;
                }
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public final Iterator<T> iterator() {
            return new MutableObjectListIterator(this, 0);
        }

        @Override // java.util.List
        public final int lastIndexOf(Object p0) {
            int i = this.IsEnabledMessageCompanion - 1;
            int i2 = this.ColorUtils;
            if (i2 > i) {
                return -1;
            }
            while (!Intrinsics.areEqual(this.FlutterError.get(i), p0)) {
                if (i == i2) {
                    return -1;
                }
                i--;
            }
            return i - this.ColorUtils;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean add(T p0) {
            List<T> list = this.FlutterError;
            int i = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = i + 1;
            list.add(i, p0);
            return true;
        }

        @Override // java.util.List
        public final void add(int p0, T p1) {
            this.FlutterError.add(p0 + this.ColorUtils, p1);
            this.IsEnabledMessageCompanion++;
        }

        @Override // java.util.List
        public final boolean addAll(int p0, Collection<? extends T> p1) {
            Intrinsics.checkNotNullParameter(p1, "");
            this.FlutterError.addAll(p0 + this.ColorUtils, p1);
            this.IsEnabledMessageCompanion += p1.size();
            return p1.size() > 0;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean addAll(Collection<? extends T> p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError.addAll(this.IsEnabledMessageCompanion, p0);
            this.IsEnabledMessageCompanion += p0.size();
            return p0.size() > 0;
        }

        @Override // java.util.List, java.util.Collection
        public final void clear() {
            int i = this.IsEnabledMessageCompanion - 1;
            int i2 = this.ColorUtils;
            if (i2 <= i) {
                while (true) {
                    this.FlutterError.remove(i);
                    if (i == i2) {
                        break;
                    } else {
                        i--;
                    }
                }
            }
            this.IsEnabledMessageCompanion = this.ColorUtils;
        }

        @Override // java.util.List
        public final ListIterator<T> listIterator() {
            return new MutableObjectListIterator(this, 0);
        }

        @Override // java.util.List
        public final ListIterator<T> listIterator(int p0) {
            return new MutableObjectListIterator(this, p0);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean remove(Object p0) {
            int i = this.IsEnabledMessageCompanion;
            for (int i2 = this.ColorUtils; i2 < i; i2++) {
                if (Intrinsics.areEqual(this.FlutterError.get(i2), p0)) {
                    this.FlutterError.remove(i2);
                    this.IsEnabledMessageCompanion--;
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean removeAll(Collection<? extends Object> p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            int i = this.IsEnabledMessageCompanion;
            Iterator<T> it = p0.iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            return i != this.IsEnabledMessageCompanion;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(Collection<? extends Object> p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            int i = this.IsEnabledMessageCompanion;
            int i2 = i - 1;
            int i3 = this.ColorUtils;
            if (i3 <= i2) {
                while (true) {
                    if (!p0.contains(this.FlutterError.get(i2))) {
                        this.FlutterError.remove(i2);
                        this.IsEnabledMessageCompanion--;
                    }
                    if (i2 == i3) {
                        break;
                    }
                    i2--;
                }
            }
            return i != this.IsEnabledMessageCompanion;
        }

        @Override // java.util.List
        public final T set(int p0, T p1) {
            ObjectListKt.FlutterError(this, p0);
            return this.FlutterError.set(p0 + this.ColorUtils, p1);
        }

        @Override // java.util.List
        public final List<T> subList(int p0, int p1) {
            SubList<T> subList = this;
            ObjectListKt.IsEnabledMessageCompanion(subList, p0, p1);
            return new SubList(subList, p0, p1);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return this.IsEnabledMessageCompanion - this.ColorUtils;
        }

        @Override // java.util.List
        public final T remove(int i) {
            ObjectListKt.FlutterError(this, i);
            this.IsEnabledMessageCompanion--;
            return this.FlutterError.remove(i + this.ColorUtils);
        }

        @Override // java.util.List, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            Intrinsics.checkNotNullParameter(tArr, "");
            return (T[]) CollectionToArray.toArray(this, tArr);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray() {
            return CollectionToArray.toArray(this);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
            return this.IsEnabledMessageCompanion == this.ColorUtils;
        }
    }

    public MutableObjectList() {
        this(0, 1, null);
    }
}
