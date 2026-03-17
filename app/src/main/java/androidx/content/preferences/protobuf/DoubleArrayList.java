package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.Internal;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class DoubleArrayList extends AbstractProtobufList<Double> implements Internal.DoubleList, RandomAccess, PrimitiveNonBoxingCollection {
    private static final DoubleArrayList ColorUtils;
    int FlutterError;
    double[] IsEnabledMessage;

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList
    public final /* synthetic */ Internal.ProtobufList<Double> IsEnabledMessage(int i) {
        if (i < this.FlutterError) {
            throw new IllegalArgumentException();
        }
        return new DoubleArrayList(Arrays.copyOf(this.IsEnabledMessage, i), this.FlutterError);
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        double dDoubleValue = ((Double) obj).doubleValue();
        FlutterError();
        if (i < 0 || i > (i2 = this.FlutterError)) {
            throw new IndexOutOfBoundsException(ColorUtilsCompanion(i));
        }
        double[] dArr = this.IsEnabledMessage;
        if (i2 < dArr.length) {
            System.arraycopy(dArr, i, dArr, i + 1, i2 - i);
        } else {
            double[] dArr2 = new double[((i2 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            System.arraycopy(this.IsEnabledMessage, i, dArr2, i + 1, this.FlutterError - i);
            this.IsEnabledMessage = dArr2;
        }
        this.IsEnabledMessage[i] = dDoubleValue;
        this.FlutterError++;
        this.modCount++;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        IsEnabledMessageCompanion(((Double) obj).doubleValue());
        return true;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        FlutterError();
        if (i >= 0 && i < this.FlutterError) {
            double[] dArr = this.IsEnabledMessage;
            double d = dArr[i];
            dArr[i] = dDoubleValue;
            return Double.valueOf(d);
        }
        throw new IndexOutOfBoundsException(ColorUtilsCompanion(i));
    }

    static {
        DoubleArrayList doubleArrayList = new DoubleArrayList(new double[0], 0);
        ColorUtils = doubleArrayList;
        doubleArrayList.ColorUtils();
    }

    DoubleArrayList() {
        this(new double[10], 0);
    }

    private DoubleArrayList(double[] dArr, int i) {
        this.IsEnabledMessage = dArr;
        this.FlutterError = i;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        FlutterError();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.IsEnabledMessage;
        System.arraycopy(dArr, i2, dArr, i, this.FlutterError - i2);
        this.FlutterError -= i2 - i;
        this.modCount++;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DoubleArrayList)) {
            return super.equals(obj);
        }
        DoubleArrayList doubleArrayList = (DoubleArrayList) obj;
        if (this.FlutterError != doubleArrayList.FlutterError) {
            return false;
        }
        double[] dArr = doubleArrayList.IsEnabledMessage;
        for (int i = 0; i < this.FlutterError; i++) {
            if (Double.doubleToLongBits(this.IsEnabledMessage[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iIsEnabledMessage = 1;
        for (int i = 0; i < this.FlutterError; i++) {
            iIsEnabledMessage = (iIsEnabledMessage * 31) + Internal.IsEnabledMessage(Double.doubleToLongBits(this.IsEnabledMessage[i]));
        }
        return iIsEnabledMessage;
    }

    public final void IsEnabledMessageCompanion(double d) {
        FlutterError();
        int i = this.FlutterError;
        double[] dArr = this.IsEnabledMessage;
        if (i == dArr.length) {
            double[] dArr2 = new double[((i * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            this.IsEnabledMessage = dArr2;
        }
        double[] dArr3 = this.IsEnabledMessage;
        int i2 = this.FlutterError;
        this.FlutterError = i2 + 1;
        dArr3[i2] = d;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        FlutterError();
        Internal.IsEnabledMessage(collection);
        if (!(collection instanceof DoubleArrayList)) {
            return super.addAll(collection);
        }
        DoubleArrayList doubleArrayList = (DoubleArrayList) collection;
        int i = doubleArrayList.FlutterError;
        if (i == 0) {
            return false;
        }
        int i2 = this.FlutterError;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        double[] dArr = this.IsEnabledMessage;
        if (i3 > dArr.length) {
            this.IsEnabledMessage = Arrays.copyOf(dArr, i3);
        }
        System.arraycopy(doubleArrayList.IsEnabledMessage, 0, this.IsEnabledMessage, this.FlutterError, doubleArrayList.FlutterError);
        this.FlutterError = i3;
        this.modCount++;
        return true;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        FlutterError();
        for (int i = 0; i < this.FlutterError; i++) {
            if (obj.equals(Double.valueOf(this.IsEnabledMessage[i]))) {
                double[] dArr = this.IsEnabledMessage;
                System.arraycopy(dArr, i + 1, dArr, i, (this.FlutterError - i) - 1);
                this.FlutterError--;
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
        sb.append(this.FlutterError);
        return sb.toString();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        if (i >= 0 && i < this.FlutterError) {
            return Double.valueOf(this.IsEnabledMessage[i]);
        }
        throw new IndexOutOfBoundsException(ColorUtilsCompanion(i));
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        FlutterError();
        if (i >= 0 && i < (i2 = this.FlutterError)) {
            double[] dArr = this.IsEnabledMessage;
            double d = dArr[i];
            if (i < i2 - 1) {
                System.arraycopy(dArr, i + 1, dArr, i, (i2 - i) - 1);
            }
            this.FlutterError--;
            this.modCount++;
            return Double.valueOf(d);
        }
        throw new IndexOutOfBoundsException(ColorUtilsCompanion(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.FlutterError;
    }
}
