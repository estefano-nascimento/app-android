package androidx.compose.runtime.collection;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import io.ktor.http.LinkHeader;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00060\u0002j\u0002`\u0003:\u0003!\"#B!\b\u0000\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0004\b\u0010\u0010\u0013J#\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\u0004\b\u000e\u0010\u0015J\r\u0010\u000b\u001a\u00020\r¢\u0006\u0004\b\u000b\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0017\u0010\fJ\u0015\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0019J\u0015\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u001aJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u001bR\u001e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00048\u0001@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001eR\u001e\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010 "}, d2 = {"Landroidx/compose/runtime/collection/MutableVector;", "T", "Ljava/util/RandomAccess;", "Lkotlin/collections/ToggleMessage;", "", "p0", "", "p1", "<init>", "([Ljava/lang/Object;)V", "", "FlutterError", "(Ljava/lang/Object;)Z", "", "IsEnabledMessageCompanion", "(ILjava/lang/Object;)V", "IsEnabledMessage", "(ILandroidx/compose/runtime/collection/MutableVector;)Z", "", "(ILjava/util/Collection;)Z", "", "(ILjava/util/List;)Z", "()V", "ColorUtils", "(I)V", "(Ljava/lang/Object;)I", "(I)Ljava/lang/Object;", "(II)V", "[Ljava/lang/Object;", "", "Ljava/util/List;", "ColorUtilsCompanion", "I", "MutableVectorList", "SubList", "VectorListIterator"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MutableVector<T> implements RandomAccess {
    public static final int IsEnabledMessageCompanion = 8;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public List<T> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public T[] IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public int ColorUtils = 0;

    public MutableVector(T[] tArr) {
        this.IsEnabledMessage = tArr;
    }

    public final boolean FlutterError(T p0) {
        ColorUtils(this.ColorUtils + 1);
        T[] tArr = this.IsEnabledMessage;
        int i = this.ColorUtils;
        tArr[i] = p0;
        this.ColorUtils = i + 1;
        return true;
    }

    public final void IsEnabledMessageCompanion(int p0, T p1) {
        ColorUtils(this.ColorUtils + 1);
        T[] tArr = this.IsEnabledMessage;
        int i = this.ColorUtils;
        if (p0 != i) {
            ArraysKt.copyInto(tArr, tArr, p0 + 1, p0, i);
        }
        tArr[p0] = p1;
        this.ColorUtils++;
    }

    public final boolean IsEnabledMessageCompanion(int p0, List<? extends T> p1) {
        if (p1.isEmpty()) {
            return false;
        }
        ColorUtils(this.ColorUtils + p1.size());
        T[] tArr = this.IsEnabledMessage;
        if (p0 != this.ColorUtils) {
            ArraysKt.copyInto(tArr, tArr, p1.size() + p0, p0, this.ColorUtils);
        }
        int size = p1.size();
        for (int i = 0; i < size; i++) {
            tArr[p0 + i] = p1.get(i);
        }
        this.ColorUtils += p1.size();
        return true;
    }

    public final boolean IsEnabledMessage(int p0, Collection<? extends T> p1) {
        int i = 0;
        if (p1.isEmpty()) {
            return false;
        }
        ColorUtils(this.ColorUtils + p1.size());
        T[] tArr = this.IsEnabledMessage;
        if (p0 != this.ColorUtils) {
            ArraysKt.copyInto(tArr, tArr, p1.size() + p0, p0, this.ColorUtils);
        }
        for (T t : p1) {
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            tArr[i + p0] = t;
            i++;
        }
        this.ColorUtils += p1.size();
        return true;
    }

    private void ColorUtils(int p0) {
        T[] tArr = this.IsEnabledMessage;
        if (tArr.length < p0) {
            T[] tArr2 = (T[]) Arrays.copyOf(tArr, Math.max(p0, tArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(tArr2, "");
            this.IsEnabledMessage = tArr2;
        }
    }

    public final int IsEnabledMessage(T p0) {
        int i = this.ColorUtils;
        if (i <= 0) {
            return -1;
        }
        T[] tArr = this.IsEnabledMessage;
        int i2 = 0;
        while (!Intrinsics.areEqual(p0, tArr[i2])) {
            i2++;
            if (i2 >= i) {
                return -1;
            }
        }
        return i2;
    }

    public final T IsEnabledMessage(int p0) {
        T[] tArr = this.IsEnabledMessage;
        T t = tArr[p0];
        int i = this.ColorUtils;
        if (p0 != i - 1) {
            ArraysKt.copyInto(tArr, tArr, p0, p0 + 1, i);
        }
        int i2 = this.ColorUtils - 1;
        this.ColorUtils = i2;
        tArr[i2] = null;
        return t;
    }

    public final void IsEnabledMessageCompanion(int p0, int p1) {
        if (p1 > p0) {
            int i = this.ColorUtils;
            if (p1 < i) {
                T[] tArr = this.IsEnabledMessage;
                ArraysKt.copyInto(tArr, tArr, p0, p1, i);
            }
            int i2 = this.ColorUtils;
            int i3 = i2 - (p1 - p0);
            int i4 = i2 - 1;
            if (i3 <= i4) {
                int i5 = i3;
                while (true) {
                    this.IsEnabledMessage[i5] = null;
                    if (i5 == i4) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
            this.ColorUtils = i3;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0018\u0010\u000bR\u0016\u0010\u001b\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c"}, d2 = {"Landroidx/compose/runtime/collection/MutableVector$VectorListIterator;", "T", "", "", "p0", "", "p1", "<init>", "(Ljava/util/List;I)V", "", ProductAction.ACTION_ADD, "(Ljava/lang/Object;)V", "", "hasNext", "()Z", "hasPrevious", LinkHeader.Rel.Next, "()Ljava/lang/Object;", "nextIndex", "()I", "previous", "previousIndex", ProductAction.ACTION_REMOVE, "()V", "set", "ColorUtils", "I", "IsEnabledMessageCompanion", "Ljava/util/List;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class VectorListIterator<T> implements ListIterator<T>, KMutableListIterator {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final List<T> IsEnabledMessage;

        public VectorListIterator(List<T> list, int i) {
            this.IsEnabledMessage = list;
            this.IsEnabledMessageCompanion = i;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.IsEnabledMessageCompanion < this.IsEnabledMessage.size();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final T next() {
            List<T> list = this.IsEnabledMessage;
            int i = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = i + 1;
            return list.get(i);
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            int i = this.IsEnabledMessageCompanion - 1;
            this.IsEnabledMessageCompanion = i;
            this.IsEnabledMessage.remove(i);
        }

        @Override // java.util.ListIterator
        public final T previous() {
            int i = this.IsEnabledMessageCompanion - 1;
            this.IsEnabledMessageCompanion = i;
            return this.IsEnabledMessage.get(i);
        }

        @Override // java.util.ListIterator
        public final void add(T p0) {
            this.IsEnabledMessage.add(this.IsEnabledMessageCompanion, p0);
            this.IsEnabledMessageCompanion++;
        }

        @Override // java.util.ListIterator
        public final void set(T p0) {
            this.IsEnabledMessage.set(this.IsEnabledMessageCompanion, p0);
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.IsEnabledMessageCompanion - 1;
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.IsEnabledMessageCompanion;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.IsEnabledMessageCompanion > 0;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\r\n\u0002\u0010)\n\u0002\b\u0003\n\u0002\u0010+\n\u0002\b\f\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\b\u0010\rJ%\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u000f\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\tJ\u001d\u0010\u0015\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0011J\u0018\u0010\u0016\u001a\u00028\u00012\u0006\u0010\u0004\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\u001cH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001f\u0010\u0019J\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00010 H\u0016¢\u0006\u0004\b!\u0010\"J\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00010 2\u0006\u0010\u0004\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010#J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00028\u0001H\u0016¢\u0006\u0004\b$\u0010\tJ\u001d\u0010%\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b%\u0010\u0011J\u001d\u0010&\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b&\u0010\u0011J \u0010'\u001a\u00028\u00012\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b'\u0010(J%\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010*R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,"}, d2 = {"Landroidx/compose/runtime/collection/MutableVector$MutableVectorList;", "T", "", "Landroidx/compose/runtime/collection/MutableVector;", "p0", "<init>", "(Landroidx/compose/runtime/collection/MutableVector;)V", "", ProductAction.ACTION_ADD, "(Ljava/lang/Object;)Z", "", "p1", "", "(ILjava/lang/Object;)V", "", "addAll", "(ILjava/util/Collection;)Z", "(Ljava/util/Collection;)Z", "clear", "()V", "contains", "containsAll", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "lastIndexOf", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", ProductAction.ACTION_REMOVE, "removeAll", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "subList", "(II)Ljava/util/List;", "ColorUtils", "Landroidx/compose/runtime/collection/MutableVector;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class MutableVectorList<T> implements List<T>, KMutableList {
        private final MutableVector<T> ColorUtils;

        public MutableVectorList(MutableVector<T> mutableVector) {
            this.ColorUtils = mutableVector;
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return this.ColorUtils.ColorUtils;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean contains(Object p0) {
            return this.ColorUtils.ColorUtils(p0);
        }

        @Override // java.util.List
        public final T get(int p0) {
            MutableVectorKt.FlutterError(this, p0);
            return this.ColorUtils.IsEnabledMessage[p0];
        }

        @Override // java.util.List
        public final int indexOf(Object p0) {
            return this.ColorUtils.IsEnabledMessage(p0);
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public final Iterator<T> iterator() {
            return new VectorListIterator(this, 0);
        }

        @Override // java.util.List
        public final int lastIndexOf(Object p0) {
            MutableVector<T> mutableVector = this.ColorUtils;
            int i = mutableVector.ColorUtils;
            if (i > 0) {
                int i2 = i - 1;
                T[] tArr = mutableVector.IsEnabledMessage;
                while (!Intrinsics.areEqual(p0, tArr[i2])) {
                    i2--;
                    if (i2 < 0) {
                    }
                }
                return i2;
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean add(T p0) {
            return this.ColorUtils.FlutterError(p0);
        }

        @Override // java.util.List
        public final void add(int p0, T p1) {
            this.ColorUtils.IsEnabledMessageCompanion(p0, p1);
        }

        @Override // java.util.List
        public final boolean addAll(int p0, Collection<? extends T> p1) {
            return this.ColorUtils.IsEnabledMessage(p0, p1);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean addAll(Collection<? extends T> p0) {
            MutableVector<T> mutableVector = this.ColorUtils;
            return mutableVector.IsEnabledMessage(mutableVector.ColorUtils, p0);
        }

        @Override // java.util.List, java.util.Collection
        public final void clear() {
            this.ColorUtils.FlutterError();
        }

        @Override // java.util.List
        public final ListIterator<T> listIterator() {
            return new VectorListIterator(this, 0);
        }

        @Override // java.util.List
        public final ListIterator<T> listIterator(int p0) {
            return new VectorListIterator(this, p0);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(Collection<? extends Object> p0) {
            MutableVector<T> mutableVector = this.ColorUtils;
            int i = mutableVector.ColorUtils;
            int i2 = mutableVector.ColorUtils;
            while (true) {
                i2--;
                if (i2 < 0) {
                    break;
                }
                if (!p0.contains(mutableVector.IsEnabledMessage[i2])) {
                    mutableVector.IsEnabledMessage(i2);
                }
            }
            return i != mutableVector.ColorUtils;
        }

        @Override // java.util.List
        public final T set(int p0, T p1) {
            MutableVectorKt.FlutterError(this, p0);
            T[] tArr = this.ColorUtils.IsEnabledMessage;
            T t = tArr[p0];
            tArr[p0] = p1;
            return t;
        }

        @Override // java.util.List
        public final List<T> subList(int p0, int p1) {
            MutableVectorList<T> mutableVectorList = this;
            MutableVectorKt.IsEnabledMessageCompanion(mutableVectorList, p0, p1);
            return new SubList(mutableVectorList, p0, p1);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean containsAll(Collection<? extends Object> p0) {
            MutableVector<T> mutableVector = this.ColorUtils;
            Iterator<T> it = p0.iterator();
            while (it.hasNext()) {
                if (!mutableVector.ColorUtils(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
            return this.ColorUtils.ColorUtils == 0;
        }

        @Override // java.util.List
        public final T remove(int i) {
            MutableVectorKt.FlutterError(this, i);
            return this.ColorUtils.IsEnabledMessage(i);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean remove(Object p0) {
            MutableVector<T> mutableVector = this.ColorUtils;
            int iIsEnabledMessage = mutableVector.IsEnabledMessage(p0);
            if (iIsEnabledMessage < 0) {
                return false;
            }
            mutableVector.IsEnabledMessage(iIsEnabledMessage);
            return true;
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
            MutableVector<T> mutableVector = this.ColorUtils;
            if (p0.isEmpty()) {
                return false;
            }
            int i = mutableVector.ColorUtils;
            Iterator<T> it = p0.iterator();
            while (it.hasNext()) {
                int iIsEnabledMessage = mutableVector.IsEnabledMessage(it.next());
                if (iIsEnabledMessage >= 0) {
                    mutableVector.IsEnabledMessage(iIsEnabledMessage);
                }
            }
            return i != mutableVector.ColorUtils;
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

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\r\n\u0002\u0010)\n\u0002\b\u0003\n\u0002\u0010+\n\u0002\b\u0010\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B%\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\n\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\n\u0010\rJ%\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u000f\u001a\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u000bJ\u001d\u0010\u0015\u001a\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0011J\u0018\u0010\u0016\u001a\u00028\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\u001cH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001f\u0010\u0019J\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00010 H\u0016¢\u0006\u0004\b!\u0010\"J\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00010 2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010#J\u0017\u0010$\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00028\u0001H\u0016¢\u0006\u0004\b$\u0010\u000bJ\u001d\u0010%\u001a\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b%\u0010\u0011J\u001d\u0010&\u001a\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b&\u0010\u0011J \u0010'\u001a\u00028\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b'\u0010(J%\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010,"}, d2 = {"Landroidx/compose/runtime/collection/MutableVector$SubList;", "T", "", "p0", "", "p1", "p2", "<init>", "(Ljava/util/List;II)V", "", ProductAction.ACTION_ADD, "(Ljava/lang/Object;)Z", "", "(ILjava/lang/Object;)V", "", "addAll", "(ILjava/util/Collection;)Z", "(Ljava/util/Collection;)Z", "clear", "()V", "contains", "containsAll", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "lastIndexOf", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", ProductAction.ACTION_REMOVE, "removeAll", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "subList", "(II)Ljava/util/List;", "ColorUtils", "I", "IsEnabledMessage", "Ljava/util/List;", "ColorUtilsCompanion", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class SubList<T> implements List<T>, KMutableList {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final List<T> ColorUtils;

        public SubList(List<T> list, int i, int i2) {
            this.ColorUtils = list;
            this.FlutterError = i;
            this.IsEnabledMessage = i2;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean contains(Object p0) {
            int i = this.IsEnabledMessage;
            for (int i2 = this.FlutterError; i2 < i; i2++) {
                if (Intrinsics.areEqual(this.ColorUtils.get(i2), p0)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean containsAll(Collection<? extends Object> p0) {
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
            MutableVectorKt.FlutterError(this, p0);
            return this.ColorUtils.get(p0 + this.FlutterError);
        }

        @Override // java.util.List
        public final int indexOf(Object p0) {
            int i = this.IsEnabledMessage;
            for (int i2 = this.FlutterError; i2 < i; i2++) {
                if (Intrinsics.areEqual(this.ColorUtils.get(i2), p0)) {
                    return i2 - this.FlutterError;
                }
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public final Iterator<T> iterator() {
            return new VectorListIterator(this, 0);
        }

        @Override // java.util.List
        public final int lastIndexOf(Object p0) {
            int i = this.IsEnabledMessage - 1;
            int i2 = this.FlutterError;
            if (i2 > i) {
                return -1;
            }
            while (!Intrinsics.areEqual(this.ColorUtils.get(i), p0)) {
                if (i == i2) {
                    return -1;
                }
                i--;
            }
            return i - this.FlutterError;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean add(T p0) {
            List<T> list = this.ColorUtils;
            int i = this.IsEnabledMessage;
            this.IsEnabledMessage = i + 1;
            list.add(i, p0);
            return true;
        }

        @Override // java.util.List
        public final void add(int p0, T p1) {
            this.ColorUtils.add(p0 + this.FlutterError, p1);
            this.IsEnabledMessage++;
        }

        @Override // java.util.List
        public final boolean addAll(int p0, Collection<? extends T> p1) {
            this.ColorUtils.addAll(p0 + this.FlutterError, p1);
            this.IsEnabledMessage += p1.size();
            return p1.size() > 0;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean addAll(Collection<? extends T> p0) {
            this.ColorUtils.addAll(this.IsEnabledMessage, p0);
            this.IsEnabledMessage += p0.size();
            return p0.size() > 0;
        }

        @Override // java.util.List, java.util.Collection
        public final void clear() {
            int i = this.IsEnabledMessage - 1;
            int i2 = this.FlutterError;
            if (i2 <= i) {
                while (true) {
                    this.ColorUtils.remove(i);
                    if (i == i2) {
                        break;
                    } else {
                        i--;
                    }
                }
            }
            this.IsEnabledMessage = this.FlutterError;
        }

        @Override // java.util.List
        public final ListIterator<T> listIterator() {
            return new VectorListIterator(this, 0);
        }

        @Override // java.util.List
        public final ListIterator<T> listIterator(int p0) {
            return new VectorListIterator(this, p0);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean remove(Object p0) {
            int i = this.IsEnabledMessage;
            for (int i2 = this.FlutterError; i2 < i; i2++) {
                if (Intrinsics.areEqual(this.ColorUtils.get(i2), p0)) {
                    this.ColorUtils.remove(i2);
                    this.IsEnabledMessage--;
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean removeAll(Collection<? extends Object> p0) {
            int i = this.IsEnabledMessage;
            Iterator<T> it = p0.iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            return i != this.IsEnabledMessage;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(Collection<? extends Object> p0) {
            int i = this.IsEnabledMessage;
            int i2 = i - 1;
            int i3 = this.FlutterError;
            if (i3 <= i2) {
                while (true) {
                    if (!p0.contains(this.ColorUtils.get(i2))) {
                        this.ColorUtils.remove(i2);
                        this.IsEnabledMessage--;
                    }
                    if (i2 == i3) {
                        break;
                    }
                    i2--;
                }
            }
            return i != this.IsEnabledMessage;
        }

        @Override // java.util.List
        public final T set(int p0, T p1) {
            MutableVectorKt.FlutterError(this, p0);
            return this.ColorUtils.set(p0 + this.FlutterError, p1);
        }

        @Override // java.util.List
        public final List<T> subList(int p0, int p1) {
            SubList<T> subList = this;
            MutableVectorKt.IsEnabledMessageCompanion(subList, p0, p1);
            return new SubList(subList, p0, p1);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return this.IsEnabledMessage - this.FlutterError;
        }

        @Override // java.util.List
        public final T remove(int i) {
            MutableVectorKt.FlutterError(this, i);
            this.IsEnabledMessage--;
            return this.ColorUtils.remove(i + this.FlutterError);
        }

        @Override // java.util.List, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) CollectionToArray.toArray(this, tArr);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray() {
            return CollectionToArray.toArray(this);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
            return this.IsEnabledMessage == this.FlutterError;
        }
    }

    public final boolean IsEnabledMessage(int p0, MutableVector<T> p1) {
        int i = p1.ColorUtils;
        if (i == 0) {
            return false;
        }
        ColorUtils(this.ColorUtils + i);
        T[] tArr = this.IsEnabledMessage;
        int i2 = this.ColorUtils;
        if (p0 != i2) {
            ArraysKt.copyInto(tArr, tArr, p1.ColorUtils + p0, p0, i2);
        }
        ArraysKt.copyInto(p1.IsEnabledMessage, tArr, p0, 0, p1.ColorUtils);
        this.ColorUtils += p1.ColorUtils;
        return true;
    }

    public final void FlutterError() {
        T[] tArr = this.IsEnabledMessage;
        for (int i = this.ColorUtils - 1; i >= 0; i--) {
            tArr[i] = null;
        }
        this.ColorUtils = 0;
    }

    public final boolean ColorUtils(T p0) {
        int i = this.ColorUtils - 1;
        if (i >= 0) {
            for (int i2 = 0; !Intrinsics.areEqual(this.IsEnabledMessage[i2], p0); i2++) {
                if (i2 != i) {
                }
            }
            return true;
        }
        return false;
    }
}
