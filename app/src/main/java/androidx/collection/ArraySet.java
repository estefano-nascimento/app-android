package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.tencent.youtu.sdkkitframework.common.WeJson;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableCollection;
import kotlin.jvm.internal.markers.KMutableSet;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001f\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010)\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u00011B\u0011\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\nJ\u001d\u0010\u0012\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\rJ\u001a\u0010\u0014\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001c\u0010\nJ\u001d\u0010\u001d\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\rJ\u0015\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0016¢\u0006\u0004\b \u0010\rJ\u0015\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130!¢\u0006\u0004\b\"\u0010#J'\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00010!\"\u0004\b\u0001\u0010$2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010!¢\u0006\u0004\b\"\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\u00048\u0001@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b)\u0010*R\u001e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130!8\u0001@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b\u001e\u0010,R\u0016\u0010\u001e\u001a\u00020.8\u0001@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b/\u00100"}, d2 = {"Landroidx/collection/ArraySet;", "E", "", "", "", "p0", "<init>", "(I)V", "", ProductAction.ACTION_ADD, "(Ljava/lang/Object;)Z", "", "addAll", "(Ljava/util/Collection;)Z", "", "clear", "()V", "contains", "containsAll", "", "equals", "hashCode", "()I", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", ProductAction.ACTION_REMOVE, "removeAll", "ColorUtilsCompanion", "(I)Ljava/lang/Object;", "retainAll", "", "toArray", "()[Ljava/lang/Object;", "T", "([Ljava/lang/Object;)[Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "FlutterError", "I", "IsEnabledMessageCompanion", "[Ljava/lang/Object;", "IsEnabledMessage", "", "ColorUtils", "[I", "ElementIterator"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ArraySet<E> implements Collection<E>, Set<E>, KMutableCollection, KMutableSet {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    int[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public Object[] IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public int IsEnabledMessageCompanion;

    public ArraySet(int i) {
        this.ColorUtilsCompanion = ContainerHelpersKt.FlutterError;
        this.IsEnabledMessage = ContainerHelpersKt.IsEnabledMessageCompanion;
        if (i > 0) {
            ArraySetKt.ColorUtilsCompanion(this, i);
        }
    }

    public /* synthetic */ ArraySet(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i);
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return ArraysKt.copyOfRange(this.IsEnabledMessage, 0, this.IsEnabledMessageCompanion);
    }

    @Override // java.util.Collection, java.util.Set
    public final <T> T[] toArray(T[] p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        T[] tArr = (T[]) ArraySetJvmUtil.FlutterError(p0, this.IsEnabledMessageCompanion);
        ArraysKt.copyInto(this.IsEnabledMessage, tArr, 0, 0, this.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(tArr, "");
        return tArr;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        return new ElementIterator();
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Landroidx/collection/ArraySet$ElementIterator;", "Landroidx/collection/IndexBasedArrayIterator;", "<init>", "(Landroidx/collection/ArraySet;)V", "", "p0", "ColorUtils", "(I)Ljava/lang/Object;", "", "FlutterError", "(I)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class ElementIterator extends IndexBasedArrayIterator<E> {
        @Override // androidx.collection.IndexBasedArrayIterator
        protected final void FlutterError(int p0) {
            ArraySet.this.ColorUtilsCompanion(p0);
        }

        public ElementIterator() {
            super(ArraySet.this.IsEnabledMessageCompanion);
        }

        @Override // androidx.collection.IndexBasedArrayIterator
        protected final E ColorUtils(int p0) {
            return (E) ArraySet.this.IsEnabledMessage[p0];
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if ((p0 instanceof Set) && size() == ((Set) p0).size()) {
            try {
                int i = this.IsEnabledMessageCompanion;
                for (int i2 = 0; i2 < i; i2++) {
                    if (((Set) p0).contains(this.IsEnabledMessage[i2])) {
                    }
                }
                return true;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public final String toString() {
        if (isEmpty()) {
            return WeJson.EMPTY_MAP;
        }
        StringBuilder sb = new StringBuilder(this.IsEnabledMessageCompanion * 14);
        sb.append('{');
        int i = this.IsEnabledMessageCompanion;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = this.IsEnabledMessage[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection<? extends Object> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Iterator<? extends Object> it = p0.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection<? extends Object> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Iterator<? extends Object> it = p0.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(E p0) {
        int i;
        int iColorUtilsCompanion;
        int i2 = this.IsEnabledMessageCompanion;
        if (p0 == null) {
            iColorUtilsCompanion = ArraySetKt.ColorUtils(this);
            i = 0;
        } else {
            int iHashCode = p0.hashCode();
            i = iHashCode;
            iColorUtilsCompanion = ArraySetKt.ColorUtilsCompanion(this, p0, iHashCode);
        }
        if (iColorUtilsCompanion >= 0) {
            return false;
        }
        int i3 = ~iColorUtilsCompanion;
        int[] iArr = this.ColorUtilsCompanion;
        if (i2 >= iArr.length) {
            int i4 = 8;
            if (i2 >= 8) {
                i4 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.IsEnabledMessage;
            ArraySetKt.ColorUtilsCompanion(this, i4);
            if (i2 != this.IsEnabledMessageCompanion) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.ColorUtilsCompanion;
            if (!(iArr2.length == 0)) {
                ArraysKt.copyInto$default(iArr, iArr2, 0, 0, iArr.length, 6, (Object) null);
                ArraysKt.copyInto$default(objArr, this.IsEnabledMessage, 0, 0, objArr.length, 6, (Object) null);
            }
        }
        if (i3 < i2) {
            int[] iArr3 = this.ColorUtilsCompanion;
            int i5 = i3 + 1;
            ArraysKt.copyInto(iArr3, iArr3, i5, i3, i2);
            Object[] objArr2 = this.IsEnabledMessage;
            ArraysKt.copyInto(objArr2, objArr2, i5, i3, i2);
        }
        int i6 = this.IsEnabledMessageCompanion;
        if (i2 == i6) {
            int[] iArr4 = this.ColorUtilsCompanion;
            if (i3 < iArr4.length) {
                iArr4[i3] = i;
                this.IsEnabledMessage[i3] = p0;
                this.IsEnabledMessageCompanion = i6 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection<? extends E> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        int size = this.IsEnabledMessageCompanion + p0.size();
        int i = this.IsEnabledMessageCompanion;
        int[] iArr = this.ColorUtilsCompanion;
        if (iArr.length < size) {
            Object[] objArr = this.IsEnabledMessage;
            ArraySetKt.ColorUtilsCompanion(this, size);
            int i2 = this.IsEnabledMessageCompanion;
            if (i2 > 0) {
                ArraysKt.copyInto$default(iArr, this.ColorUtilsCompanion, 0, 0, i2, 6, (Object) null);
                ArraysKt.copyInto$default(objArr, this.IsEnabledMessage, 0, 0, this.IsEnabledMessageCompanion, 6, (Object) null);
            }
        }
        if (this.IsEnabledMessageCompanion == i) {
            Iterator<? extends E> it = p0.iterator();
            boolean zAdd = false;
            while (it.hasNext()) {
                zAdd |= add(it.next());
            }
            return zAdd;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.IsEnabledMessageCompanion != 0) {
            int[] iArr = ContainerHelpersKt.FlutterError;
            Intrinsics.checkNotNullParameter(iArr, "");
            this.ColorUtilsCompanion = iArr;
            Object[] objArr = ContainerHelpersKt.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullParameter(objArr, "");
            this.IsEnabledMessage = objArr;
            this.IsEnabledMessageCompanion = 0;
        }
        if (this.IsEnabledMessageCompanion != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object p0) {
        return (p0 == null ? ArraySetKt.ColorUtils(this) : ArraySetKt.ColorUtilsCompanion(this, p0, p0.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.ColorUtilsCompanion;
        int i = this.IsEnabledMessageCompanion;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.IsEnabledMessageCompanion <= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object p0) {
        int iColorUtils = p0 == null ? ArraySetKt.ColorUtils(this) : ArraySetKt.ColorUtilsCompanion(this, p0, p0.hashCode());
        if (iColorUtils < 0) {
            return false;
        }
        ColorUtilsCompanion(iColorUtils);
        return true;
    }

    public final E ColorUtilsCompanion(int p0) {
        int i = this.IsEnabledMessageCompanion;
        Object[] objArr = this.IsEnabledMessage;
        E e = (E) objArr[p0];
        if (i <= 1) {
            clear();
        } else {
            int i2 = i - 1;
            int[] iArr = this.ColorUtilsCompanion;
            if (iArr.length > 8 && i < iArr.length / 3) {
                ArraySetKt.ColorUtilsCompanion(this, i > 8 ? i + (i >> 1) : 8);
                if (p0 > 0) {
                    ArraysKt.copyInto$default(iArr, this.ColorUtilsCompanion, 0, 0, p0, 6, (Object) null);
                    ArraysKt.copyInto$default(objArr, this.IsEnabledMessage, 0, 0, p0, 6, (Object) null);
                }
                if (p0 < i2) {
                    int i3 = p0 + 1;
                    ArraysKt.copyInto(iArr, this.ColorUtilsCompanion, p0, i3, i);
                    ArraysKt.copyInto(objArr, this.IsEnabledMessage, p0, i3, i);
                }
            } else {
                if (p0 < i2) {
                    int i4 = p0 + 1;
                    ArraysKt.copyInto(iArr, iArr, p0, i4, i);
                    Object[] objArr2 = this.IsEnabledMessage;
                    ArraysKt.copyInto(objArr2, objArr2, p0, i4, i);
                }
                this.IsEnabledMessage[i2] = null;
            }
            if (i != this.IsEnabledMessageCompanion) {
                throw new ConcurrentModificationException();
            }
            this.IsEnabledMessageCompanion = i2;
        }
        return e;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection<? extends Object> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        boolean z = false;
        for (int i = this.IsEnabledMessageCompanion - 1; i >= 0; i--) {
            if (!CollectionsKt.contains(p0, this.IsEnabledMessage[i])) {
                ColorUtilsCompanion(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return this.IsEnabledMessageCompanion;
    }

    public ArraySet() {
        this(0, 1, null);
    }
}
