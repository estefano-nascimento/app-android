package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import java.util.ConcurrentModificationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\u0007\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a1\u0010\u0005\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u000b\u001a\u001f\u0010\f\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\f\u0010\r"}, d2 = {"E", "Landroidx/collection/ArraySet;", "", "p0", "", "ColorUtilsCompanion", "(Landroidx/collection/ArraySet;I)V", "IsEnabledMessageCompanion", "(Landroidx/collection/ArraySet;I)I", "", "p1", "(Landroidx/collection/ArraySet;Ljava/lang/Object;I)I", "ColorUtils", "(Landroidx/collection/ArraySet;)I"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ArraySetKt {
    public static final <E> int ColorUtils(ArraySet<E> arraySet) {
        Intrinsics.checkNotNullParameter(arraySet, "");
        return ColorUtilsCompanion(arraySet, null, 0);
    }

    public static final <E> void ColorUtilsCompanion(ArraySet<E> arraySet, int i) {
        Intrinsics.checkNotNullParameter(arraySet, "");
        int[] iArr = new int[i];
        Intrinsics.checkNotNullParameter(iArr, "");
        arraySet.ColorUtilsCompanion = iArr;
        Object[] objArr = new Object[i];
        Intrinsics.checkNotNullParameter(objArr, "");
        arraySet.IsEnabledMessage = objArr;
    }

    private static <E> int IsEnabledMessageCompanion(ArraySet<E> arraySet, int i) {
        Intrinsics.checkNotNullParameter(arraySet, "");
        try {
            return ContainerHelpersKt.IsEnabledMessageCompanion(arraySet.ColorUtilsCompanion, arraySet.IsEnabledMessageCompanion, i);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static final <E> int ColorUtilsCompanion(ArraySet<E> arraySet, Object obj, int i) {
        Intrinsics.checkNotNullParameter(arraySet, "");
        int i2 = arraySet.IsEnabledMessageCompanion;
        if (i2 == 0) {
            return -1;
        }
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(arraySet, i);
        if (iIsEnabledMessageCompanion < 0 || Intrinsics.areEqual(obj, arraySet.IsEnabledMessage[iIsEnabledMessageCompanion])) {
            return iIsEnabledMessageCompanion;
        }
        int i3 = iIsEnabledMessageCompanion + 1;
        while (i3 < i2 && arraySet.ColorUtilsCompanion[i3] == i) {
            if (Intrinsics.areEqual(obj, arraySet.IsEnabledMessage[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iIsEnabledMessageCompanion - 1; i4 >= 0 && arraySet.ColorUtilsCompanion[i4] == i; i4--) {
            if (Intrinsics.areEqual(obj, arraySet.IsEnabledMessage[i4])) {
                return i4;
            }
        }
        return ~i3;
    }
}
