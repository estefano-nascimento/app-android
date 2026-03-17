package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.Internal;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class BooleanArrayList extends AbstractProtobufList<Boolean> implements Internal.BooleanList, RandomAccess, PrimitiveNonBoxingCollection {
    private static final BooleanArrayList ColorUtilsCompanion;
    int FlutterError;
    boolean[] IsEnabledMessageCompanion;

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList
    public final /* synthetic */ Internal.ProtobufList<Boolean> IsEnabledMessage(int i) {
        if (i < this.FlutterError) {
            throw new IllegalArgumentException();
        }
        return new BooleanArrayList(Arrays.copyOf(this.IsEnabledMessageCompanion, i), this.FlutterError);
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        FlutterError();
        if (i < 0 || i > (i2 = this.FlutterError)) {
            throw new IndexOutOfBoundsException(ColorUtils(i));
        }
        boolean[] zArr = this.IsEnabledMessageCompanion;
        if (i2 < zArr.length) {
            System.arraycopy(zArr, i, zArr, i + 1, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[((i2 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            System.arraycopy(this.IsEnabledMessageCompanion, i, zArr2, i + 1, this.FlutterError - i);
            this.IsEnabledMessageCompanion = zArr2;
        }
        this.IsEnabledMessageCompanion[i] = zBooleanValue;
        this.FlutterError++;
        this.modCount++;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        IsEnabledMessageCompanion(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        FlutterError();
        if (i >= 0 && i < this.FlutterError) {
            boolean[] zArr = this.IsEnabledMessageCompanion;
            boolean z = zArr[i];
            zArr[i] = zBooleanValue;
            return Boolean.valueOf(z);
        }
        throw new IndexOutOfBoundsException(ColorUtils(i));
    }

    static {
        BooleanArrayList booleanArrayList = new BooleanArrayList(new boolean[0], 0);
        ColorUtilsCompanion = booleanArrayList;
        booleanArrayList.ColorUtils();
    }

    BooleanArrayList() {
        this(new boolean[10], 0);
    }

    private BooleanArrayList(boolean[] zArr, int i) {
        this.IsEnabledMessageCompanion = zArr;
        this.FlutterError = i;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        FlutterError();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.IsEnabledMessageCompanion;
        System.arraycopy(zArr, i2, zArr, i, this.FlutterError - i2);
        this.FlutterError -= i2 - i;
        this.modCount++;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BooleanArrayList)) {
            return super.equals(obj);
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) obj;
        if (this.FlutterError != booleanArrayList.FlutterError) {
            return false;
        }
        boolean[] zArr = booleanArrayList.IsEnabledMessageCompanion;
        for (int i = 0; i < this.FlutterError; i++) {
            if (this.IsEnabledMessageCompanion[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iColorUtilsCompanion = 1;
        for (int i = 0; i < this.FlutterError; i++) {
            iColorUtilsCompanion = (iColorUtilsCompanion * 31) + Internal.ColorUtilsCompanion(this.IsEnabledMessageCompanion[i]);
        }
        return iColorUtilsCompanion;
    }

    public final void IsEnabledMessageCompanion(boolean z) {
        FlutterError();
        int i = this.FlutterError;
        boolean[] zArr = this.IsEnabledMessageCompanion;
        if (i == zArr.length) {
            boolean[] zArr2 = new boolean[((i * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            this.IsEnabledMessageCompanion = zArr2;
        }
        boolean[] zArr3 = this.IsEnabledMessageCompanion;
        int i2 = this.FlutterError;
        this.FlutterError = i2 + 1;
        zArr3[i2] = z;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        FlutterError();
        Internal.IsEnabledMessage(collection);
        if (!(collection instanceof BooleanArrayList)) {
            return super.addAll(collection);
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) collection;
        int i = booleanArrayList.FlutterError;
        if (i == 0) {
            return false;
        }
        int i2 = this.FlutterError;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        boolean[] zArr = this.IsEnabledMessageCompanion;
        if (i3 > zArr.length) {
            this.IsEnabledMessageCompanion = Arrays.copyOf(zArr, i3);
        }
        System.arraycopy(booleanArrayList.IsEnabledMessageCompanion, 0, this.IsEnabledMessageCompanion, this.FlutterError, booleanArrayList.FlutterError);
        this.FlutterError = i3;
        this.modCount++;
        return true;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        FlutterError();
        for (int i = 0; i < this.FlutterError; i++) {
            if (obj.equals(Boolean.valueOf(this.IsEnabledMessageCompanion[i]))) {
                boolean[] zArr = this.IsEnabledMessageCompanion;
                System.arraycopy(zArr, i + 1, zArr, i, (this.FlutterError - i) - 1);
                this.FlutterError--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }

    final String ColorUtils(int i) {
        StringBuilder sb = new StringBuilder("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(this.FlutterError);
        return sb.toString();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        if (i >= 0 && i < this.FlutterError) {
            return Boolean.valueOf(this.IsEnabledMessageCompanion[i]);
        }
        throw new IndexOutOfBoundsException(ColorUtils(i));
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        FlutterError();
        if (i >= 0 && i < (i2 = this.FlutterError)) {
            boolean[] zArr = this.IsEnabledMessageCompanion;
            boolean z = zArr[i];
            if (i < i2 - 1) {
                System.arraycopy(zArr, i + 1, zArr, i, (i2 - i) - 1);
            }
            this.FlutterError--;
            this.modCount++;
            return Boolean.valueOf(z);
        }
        throw new IndexOutOfBoundsException(ColorUtils(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.FlutterError;
    }
}
