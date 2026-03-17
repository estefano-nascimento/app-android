package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.Internal;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class ProtobufArrayList<E> extends AbstractProtobufList<E> implements RandomAccess {
    private static final ProtobufArrayList<Object> ColorUtilsCompanion;
    private E[] ColorUtils;
    private int FlutterError;

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList
    public final /* synthetic */ Internal.ProtobufList IsEnabledMessage(int i) {
        if (i < this.FlutterError) {
            throw new IllegalArgumentException();
        }
        return new ProtobufArrayList(Arrays.copyOf(this.ColorUtils, i), this.FlutterError);
    }

    static {
        ProtobufArrayList<Object> protobufArrayList = new ProtobufArrayList<>(new Object[0], 0);
        ColorUtilsCompanion = protobufArrayList;
        protobufArrayList.ColorUtils();
    }

    ProtobufArrayList() {
        this(new Object[10], 0);
    }

    private ProtobufArrayList(E[] eArr, int i) {
        this.ColorUtils = eArr;
        this.FlutterError = i;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e) {
        FlutterError();
        int i = this.FlutterError;
        E[] eArr = this.ColorUtils;
        if (i == eArr.length) {
            this.ColorUtils = (E[]) Arrays.copyOf(eArr, ((i * 3) / 2) + 1);
        }
        E[] eArr2 = this.ColorUtils;
        int i2 = this.FlutterError;
        this.FlutterError = i2 + 1;
        eArr2[i2] = e;
        this.modCount++;
        return true;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public final void add(int i, E e) {
        int i2;
        FlutterError();
        if (i < 0 || i > (i2 = this.FlutterError)) {
            throw new IndexOutOfBoundsException(FlutterError(i));
        }
        E[] eArr = this.ColorUtils;
        if (i2 < eArr.length) {
            System.arraycopy(eArr, i, eArr, i + 1, i2 - i);
        } else {
            E[] eArr2 = (E[]) new Object[((i2 * 3) / 2) + 1];
            System.arraycopy(eArr, 0, eArr2, 0, i);
            System.arraycopy(this.ColorUtils, i, eArr2, i + 1, this.FlutterError - i);
            this.ColorUtils = eArr2;
        }
        this.ColorUtils[i] = e;
        this.FlutterError++;
        this.modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i) {
        if (i >= 0 && i < this.FlutterError) {
            return this.ColorUtils[i];
        }
        throw new IndexOutOfBoundsException(FlutterError(i));
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public final E remove(int i) {
        int i2;
        FlutterError();
        if (i >= 0 && i < (i2 = this.FlutterError)) {
            E[] eArr = this.ColorUtils;
            E e = eArr[i];
            if (i < i2 - 1) {
                System.arraycopy(eArr, i + 1, eArr, i, (i2 - i) - 1);
            }
            this.FlutterError--;
            this.modCount++;
            return e;
        }
        throw new IndexOutOfBoundsException(FlutterError(i));
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public final E set(int i, E e) {
        FlutterError();
        if (i >= 0 && i < this.FlutterError) {
            E[] eArr = this.ColorUtils;
            E e2 = eArr[i];
            eArr[i] = e;
            this.modCount++;
            return e2;
        }
        throw new IndexOutOfBoundsException(FlutterError(i));
    }

    private String FlutterError(int i) {
        StringBuilder sb = new StringBuilder("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(this.FlutterError);
        return sb.toString();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.FlutterError;
    }

    public static <E> ProtobufArrayList<E> IsEnabledMessage() {
        return (ProtobufArrayList<E>) ColorUtilsCompanion;
    }
}
