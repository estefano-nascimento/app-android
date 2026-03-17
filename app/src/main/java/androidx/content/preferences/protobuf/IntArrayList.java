package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.Internal;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class IntArrayList extends AbstractProtobufList<Integer> implements Internal.IntList, RandomAccess, PrimitiveNonBoxingCollection {
    private static final IntArrayList IsEnabledMessageCompanion;
    int[] ColorUtils;
    int ColorUtilsCompanion;

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList
    public final /* synthetic */ Internal.ProtobufList<Integer> IsEnabledMessage(int i) {
        if (i < this.ColorUtilsCompanion) {
            throw new IllegalArgumentException();
        }
        return new IntArrayList(Arrays.copyOf(this.ColorUtils, i), this.ColorUtilsCompanion);
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        int iIntValue = ((Integer) obj).intValue();
        FlutterError();
        if (i < 0 || i > (i2 = this.ColorUtilsCompanion)) {
            throw new IndexOutOfBoundsException(ColorUtilsCompanion(i));
        }
        int[] iArr = this.ColorUtils;
        if (i2 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i + 1, i2 - i);
        } else {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.ColorUtils, i, iArr2, i + 1, this.ColorUtilsCompanion - i);
            this.ColorUtils = iArr2;
        }
        this.ColorUtils[i] = iIntValue;
        this.ColorUtilsCompanion++;
        this.modCount++;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        IsEnabledMessageCompanion(((Integer) obj).intValue());
        return true;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        FlutterError();
        if (i >= 0 && i < this.ColorUtilsCompanion) {
            int[] iArr = this.ColorUtils;
            int i2 = iArr[i];
            iArr[i] = iIntValue;
            return Integer.valueOf(i2);
        }
        throw new IndexOutOfBoundsException(ColorUtilsCompanion(i));
    }

    static {
        IntArrayList intArrayList = new IntArrayList(new int[0], 0);
        IsEnabledMessageCompanion = intArrayList;
        intArrayList.ColorUtils();
    }

    IntArrayList() {
        this(new int[10], 0);
    }

    private IntArrayList(int[] iArr, int i) {
        this.ColorUtils = iArr;
        this.ColorUtilsCompanion = i;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        FlutterError();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.ColorUtils;
        System.arraycopy(iArr, i2, iArr, i, this.ColorUtilsCompanion - i2);
        this.ColorUtilsCompanion -= i2 - i;
        this.modCount++;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IntArrayList)) {
            return super.equals(obj);
        }
        IntArrayList intArrayList = (IntArrayList) obj;
        if (this.ColorUtilsCompanion != intArrayList.ColorUtilsCompanion) {
            return false;
        }
        int[] iArr = intArrayList.ColorUtils;
        for (int i = 0; i < this.ColorUtilsCompanion; i++) {
            if (this.ColorUtils[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.ColorUtilsCompanion; i2++) {
            i = (i * 31) + this.ColorUtils[i2];
        }
        return i;
    }

    public final int ColorUtils(int i) {
        if (i >= 0 && i < this.ColorUtilsCompanion) {
            return this.ColorUtils[i];
        }
        throw new IndexOutOfBoundsException(ColorUtilsCompanion(i));
    }

    public final void IsEnabledMessageCompanion(int i) {
        FlutterError();
        int i2 = this.ColorUtilsCompanion;
        int[] iArr = this.ColorUtils;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.ColorUtils = iArr2;
        }
        int[] iArr3 = this.ColorUtils;
        int i3 = this.ColorUtilsCompanion;
        this.ColorUtilsCompanion = i3 + 1;
        iArr3[i3] = i;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        FlutterError();
        Internal.IsEnabledMessage(collection);
        if (!(collection instanceof IntArrayList)) {
            return super.addAll(collection);
        }
        IntArrayList intArrayList = (IntArrayList) collection;
        int i = intArrayList.ColorUtilsCompanion;
        if (i == 0) {
            return false;
        }
        int i2 = this.ColorUtilsCompanion;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArr = this.ColorUtils;
        if (i3 > iArr.length) {
            this.ColorUtils = Arrays.copyOf(iArr, i3);
        }
        System.arraycopy(intArrayList.ColorUtils, 0, this.ColorUtils, this.ColorUtilsCompanion, intArrayList.ColorUtilsCompanion);
        this.ColorUtilsCompanion = i3;
        this.modCount++;
        return true;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        FlutterError();
        for (int i = 0; i < this.ColorUtilsCompanion; i++) {
            if (obj.equals(Integer.valueOf(this.ColorUtils[i]))) {
                int[] iArr = this.ColorUtils;
                System.arraycopy(iArr, i + 1, iArr, i, (this.ColorUtilsCompanion - i) - 1);
                this.ColorUtilsCompanion--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }

    final String ColorUtilsCompanion(int i) {
        StringBuilder sb = new StringBuilder("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(this.ColorUtilsCompanion);
        return sb.toString();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        if (i >= 0 && i < this.ColorUtilsCompanion) {
            return Integer.valueOf(this.ColorUtils[i]);
        }
        throw new IndexOutOfBoundsException(ColorUtilsCompanion(i));
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        FlutterError();
        if (i >= 0 && i < (i2 = this.ColorUtilsCompanion)) {
            int[] iArr = this.ColorUtils;
            int i3 = iArr[i];
            if (i < i2 - 1) {
                System.arraycopy(iArr, i + 1, iArr, i, (i2 - i) - 1);
            }
            this.ColorUtilsCompanion--;
            this.modCount++;
            return Integer.valueOf(i3);
        }
        throw new IndexOutOfBoundsException(ColorUtilsCompanion(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.ColorUtilsCompanion;
    }
}
