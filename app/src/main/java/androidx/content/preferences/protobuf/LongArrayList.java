package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.Internal;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class LongArrayList extends AbstractProtobufList<Long> implements Internal.LongList, RandomAccess, PrimitiveNonBoxingCollection {
    private static final LongArrayList IsEnabledMessage;
    long[] ColorUtils;
    int IsEnabledMessageCompanion;

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList
    public final /* synthetic */ Internal.ProtobufList<Long> IsEnabledMessage(int i) {
        if (i < this.IsEnabledMessageCompanion) {
            throw new IllegalArgumentException();
        }
        return new LongArrayList(Arrays.copyOf(this.ColorUtils, i), this.IsEnabledMessageCompanion);
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        long jLongValue = ((Long) obj).longValue();
        FlutterError();
        if (i < 0 || i > (i2 = this.IsEnabledMessageCompanion)) {
            throw new IndexOutOfBoundsException(ColorUtilsCompanion(i));
        }
        long[] jArr = this.ColorUtils;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[((i2 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.ColorUtils, i, jArr2, i + 1, this.IsEnabledMessageCompanion - i);
            this.ColorUtils = jArr2;
        }
        this.ColorUtils[i] = jLongValue;
        this.IsEnabledMessageCompanion++;
        this.modCount++;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        IsEnabledMessageCompanion(((Long) obj).longValue());
        return true;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        FlutterError();
        if (i >= 0 && i < this.IsEnabledMessageCompanion) {
            long[] jArr = this.ColorUtils;
            long j = jArr[i];
            jArr[i] = jLongValue;
            return Long.valueOf(j);
        }
        throw new IndexOutOfBoundsException(ColorUtilsCompanion(i));
    }

    static {
        LongArrayList longArrayList = new LongArrayList(new long[0], 0);
        IsEnabledMessage = longArrayList;
        longArrayList.ColorUtils();
    }

    LongArrayList() {
        this(new long[10], 0);
    }

    private LongArrayList(long[] jArr, int i) {
        this.ColorUtils = jArr;
        this.IsEnabledMessageCompanion = i;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        FlutterError();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.ColorUtils;
        System.arraycopy(jArr, i2, jArr, i, this.IsEnabledMessageCompanion - i2);
        this.IsEnabledMessageCompanion -= i2 - i;
        this.modCount++;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongArrayList)) {
            return super.equals(obj);
        }
        LongArrayList longArrayList = (LongArrayList) obj;
        if (this.IsEnabledMessageCompanion != longArrayList.IsEnabledMessageCompanion) {
            return false;
        }
        long[] jArr = longArrayList.ColorUtils;
        for (int i = 0; i < this.IsEnabledMessageCompanion; i++) {
            if (this.ColorUtils[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iIsEnabledMessage = 1;
        for (int i = 0; i < this.IsEnabledMessageCompanion; i++) {
            iIsEnabledMessage = (iIsEnabledMessage * 31) + Internal.IsEnabledMessage(this.ColorUtils[i]);
        }
        return iIsEnabledMessage;
    }

    public final long ColorUtils(int i) {
        if (i >= 0 && i < this.IsEnabledMessageCompanion) {
            return this.ColorUtils[i];
        }
        throw new IndexOutOfBoundsException(ColorUtilsCompanion(i));
    }

    public final void IsEnabledMessageCompanion(long j) {
        FlutterError();
        int i = this.IsEnabledMessageCompanion;
        long[] jArr = this.ColorUtils;
        if (i == jArr.length) {
            long[] jArr2 = new long[((i * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.ColorUtils = jArr2;
        }
        long[] jArr3 = this.ColorUtils;
        int i2 = this.IsEnabledMessageCompanion;
        this.IsEnabledMessageCompanion = i2 + 1;
        jArr3[i2] = j;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        FlutterError();
        Internal.IsEnabledMessage(collection);
        if (!(collection instanceof LongArrayList)) {
            return super.addAll(collection);
        }
        LongArrayList longArrayList = (LongArrayList) collection;
        int i = longArrayList.IsEnabledMessageCompanion;
        if (i == 0) {
            return false;
        }
        int i2 = this.IsEnabledMessageCompanion;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.ColorUtils;
        if (i3 > jArr.length) {
            this.ColorUtils = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(longArrayList.ColorUtils, 0, this.ColorUtils, this.IsEnabledMessageCompanion, longArrayList.IsEnabledMessageCompanion);
        this.IsEnabledMessageCompanion = i3;
        this.modCount++;
        return true;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        FlutterError();
        for (int i = 0; i < this.IsEnabledMessageCompanion; i++) {
            if (obj.equals(Long.valueOf(this.ColorUtils[i]))) {
                long[] jArr = this.ColorUtils;
                System.arraycopy(jArr, i + 1, jArr, i, (this.IsEnabledMessageCompanion - i) - 1);
                this.IsEnabledMessageCompanion--;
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
        sb.append(this.IsEnabledMessageCompanion);
        return sb.toString();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        if (i >= 0 && i < this.IsEnabledMessageCompanion) {
            return Long.valueOf(this.ColorUtils[i]);
        }
        throw new IndexOutOfBoundsException(ColorUtilsCompanion(i));
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        FlutterError();
        if (i >= 0 && i < (i2 = this.IsEnabledMessageCompanion)) {
            long[] jArr = this.ColorUtils;
            long j = jArr[i];
            if (i < i2 - 1) {
                System.arraycopy(jArr, i + 1, jArr, i, (i2 - i) - 1);
            }
            this.IsEnabledMessageCompanion--;
            this.modCount++;
            return Long.valueOf(j);
        }
        throw new IndexOutOfBoundsException(ColorUtilsCompanion(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.IsEnabledMessageCompanion;
    }
}
