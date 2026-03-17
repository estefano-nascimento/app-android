package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.Internal;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class FloatArrayList extends AbstractProtobufList<Float> implements Internal.FloatList, RandomAccess, PrimitiveNonBoxingCollection {
    private static final FloatArrayList ColorUtils;
    int ColorUtilsCompanion;
    float[] FlutterError;

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList
    public final /* synthetic */ Internal.ProtobufList<Float> IsEnabledMessage(int i) {
        if (i < this.ColorUtilsCompanion) {
            throw new IllegalArgumentException();
        }
        return new FloatArrayList(Arrays.copyOf(this.FlutterError, i), this.ColorUtilsCompanion);
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        float fFloatValue = ((Float) obj).floatValue();
        FlutterError();
        if (i < 0 || i > (i2 = this.ColorUtilsCompanion)) {
            throw new IndexOutOfBoundsException(FlutterError(i));
        }
        float[] fArr = this.FlutterError;
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i, fArr, i + 1, i2 - i);
        } else {
            float[] fArr2 = new float[((i2 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            System.arraycopy(this.FlutterError, i, fArr2, i + 1, this.ColorUtilsCompanion - i);
            this.FlutterError = fArr2;
        }
        this.FlutterError[i] = fFloatValue;
        this.ColorUtilsCompanion++;
        this.modCount++;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        ColorUtilsCompanion(((Float) obj).floatValue());
        return true;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        FlutterError();
        if (i >= 0 && i < this.ColorUtilsCompanion) {
            float[] fArr = this.FlutterError;
            float f = fArr[i];
            fArr[i] = fFloatValue;
            return Float.valueOf(f);
        }
        throw new IndexOutOfBoundsException(FlutterError(i));
    }

    static {
        FloatArrayList floatArrayList = new FloatArrayList(new float[0], 0);
        ColorUtils = floatArrayList;
        floatArrayList.ColorUtils();
    }

    FloatArrayList() {
        this(new float[10], 0);
    }

    private FloatArrayList(float[] fArr, int i) {
        this.FlutterError = fArr;
        this.ColorUtilsCompanion = i;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        FlutterError();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.FlutterError;
        System.arraycopy(fArr, i2, fArr, i, this.ColorUtilsCompanion - i2);
        this.ColorUtilsCompanion -= i2 - i;
        this.modCount++;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FloatArrayList)) {
            return super.equals(obj);
        }
        FloatArrayList floatArrayList = (FloatArrayList) obj;
        if (this.ColorUtilsCompanion != floatArrayList.ColorUtilsCompanion) {
            return false;
        }
        float[] fArr = floatArrayList.FlutterError;
        for (int i = 0; i < this.ColorUtilsCompanion; i++) {
            if (Float.floatToIntBits(this.FlutterError[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i = 0; i < this.ColorUtilsCompanion; i++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.FlutterError[i]);
        }
        return iFloatToIntBits;
    }

    public final void ColorUtilsCompanion(float f) {
        FlutterError();
        int i = this.ColorUtilsCompanion;
        float[] fArr = this.FlutterError;
        if (i == fArr.length) {
            float[] fArr2 = new float[((i * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.FlutterError = fArr2;
        }
        float[] fArr3 = this.FlutterError;
        int i2 = this.ColorUtilsCompanion;
        this.ColorUtilsCompanion = i2 + 1;
        fArr3[i2] = f;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        FlutterError();
        Internal.IsEnabledMessage(collection);
        if (!(collection instanceof FloatArrayList)) {
            return super.addAll(collection);
        }
        FloatArrayList floatArrayList = (FloatArrayList) collection;
        int i = floatArrayList.ColorUtilsCompanion;
        if (i == 0) {
            return false;
        }
        int i2 = this.ColorUtilsCompanion;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        float[] fArr = this.FlutterError;
        if (i3 > fArr.length) {
            this.FlutterError = Arrays.copyOf(fArr, i3);
        }
        System.arraycopy(floatArrayList.FlutterError, 0, this.FlutterError, this.ColorUtilsCompanion, floatArrayList.ColorUtilsCompanion);
        this.ColorUtilsCompanion = i3;
        this.modCount++;
        return true;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        FlutterError();
        for (int i = 0; i < this.ColorUtilsCompanion; i++) {
            if (obj.equals(Float.valueOf(this.FlutterError[i]))) {
                float[] fArr = this.FlutterError;
                System.arraycopy(fArr, i + 1, fArr, i, (this.ColorUtilsCompanion - i) - 1);
                this.ColorUtilsCompanion--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }

    final String FlutterError(int i) {
        StringBuilder sb = new StringBuilder("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(this.ColorUtilsCompanion);
        return sb.toString();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        if (i >= 0 && i < this.ColorUtilsCompanion) {
            return Float.valueOf(this.FlutterError[i]);
        }
        throw new IndexOutOfBoundsException(FlutterError(i));
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        FlutterError();
        if (i >= 0 && i < (i2 = this.ColorUtilsCompanion)) {
            float[] fArr = this.FlutterError;
            float f = fArr[i];
            if (i < i2 - 1) {
                System.arraycopy(fArr, i + 1, fArr, i, (i2 - i) - 1);
            }
            this.ColorUtilsCompanion--;
            this.modCount++;
            return Float.valueOf(f);
        }
        throw new IndexOutOfBoundsException(FlutterError(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.ColorUtilsCompanion;
    }
}
