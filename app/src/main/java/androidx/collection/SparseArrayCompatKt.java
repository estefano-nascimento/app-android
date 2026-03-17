package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a)\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a/\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\n\u001a\u00020\t\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\r"}, d2 = {"E", "Landroidx/collection/SparseArrayCompat;", "", "p0", "IsEnabledMessageCompanion", "(Landroidx/collection/SparseArrayCompat;I)Ljava/lang/Object;", "p1", "ColorUtils", "(Landroidx/collection/SparseArrayCompat;ILjava/lang/Object;)Ljava/lang/Object;", "", "FlutterError", "(Landroidx/collection/SparseArrayCompat;)V", "", "Ljava/lang/Object;", "IsEnabledMessage"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SparseArrayCompatKt {
    private static final Object IsEnabledMessageCompanion = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    public static final <E> void FlutterError(SparseArrayCompat<E> sparseArrayCompat) {
        int i = sparseArrayCompat.FlutterError;
        int[] iArr = sparseArrayCompat.IsEnabledMessage;
        Object[] objArr = sparseArrayCompat.ColorUtilsCompanion;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != IsEnabledMessageCompanion) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        sparseArrayCompat.ColorUtils = false;
        sparseArrayCompat.FlutterError = i2;
    }

    public static final <E> E IsEnabledMessageCompanion(SparseArrayCompat<E> sparseArrayCompat, int i) {
        Intrinsics.checkNotNullParameter(sparseArrayCompat, "");
        int iIsEnabledMessageCompanion = ContainerHelpersKt.IsEnabledMessageCompanion(sparseArrayCompat.IsEnabledMessage, sparseArrayCompat.FlutterError, i);
        if (iIsEnabledMessageCompanion < 0 || sparseArrayCompat.ColorUtilsCompanion[iIsEnabledMessageCompanion] == IsEnabledMessageCompanion) {
            return null;
        }
        return (E) sparseArrayCompat.ColorUtilsCompanion[iIsEnabledMessageCompanion];
    }

    public static final <E> E ColorUtils(SparseArrayCompat<E> sparseArrayCompat, int i, E e) {
        Intrinsics.checkNotNullParameter(sparseArrayCompat, "");
        int iIsEnabledMessageCompanion = ContainerHelpersKt.IsEnabledMessageCompanion(sparseArrayCompat.IsEnabledMessage, sparseArrayCompat.FlutterError, i);
        return (iIsEnabledMessageCompanion < 0 || sparseArrayCompat.ColorUtilsCompanion[iIsEnabledMessageCompanion] == IsEnabledMessageCompanion) ? e : (E) sparseArrayCompat.ColorUtilsCompanion[iIsEnabledMessageCompanion];
    }
}
