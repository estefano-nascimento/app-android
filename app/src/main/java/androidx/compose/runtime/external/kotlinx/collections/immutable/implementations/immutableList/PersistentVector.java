package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation;
import java.util.Arrays;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010*\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B7\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0006\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012JI\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u000f\u0010\u0015J7\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u0006\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJA\u0010\u001b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJE\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJA\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0002¢\u0006\u0004\b\r\u0010\u001fJ)\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020!0 H\u0016¢\u0006\u0004\b\u0016\u0010\"J\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0006\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010#J?\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u001cJ=\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010$J%\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0006\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u0010JA\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0016\u0010%R\u001c\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010&R\u0014\u0010\r\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010'R\u001a\u0010\u0016\u001a\u00020\b8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010&"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVector;", "E", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/AbstractPersistentList;", "", "", "p0", "p1", "", "p2", "p3", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;II)V", "IsEnabledMessageCompanion", "(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "IsEnabledMessage", "(ILjava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "get", "(I)Ljava/lang/Object;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;", "p4", "([Ljava/lang/Object;IILjava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;)[Ljava/lang/Object;", "ColorUtils", "([Ljava/lang/Object;ILjava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVector;", "", "listIterator", "(I)Ljava/util/ListIterator;", "FlutterError", "([Ljava/lang/Object;IILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;)[Ljava/lang/Object;", "ColorUtilsCompanion", "([Ljava/lang/Object;[Ljava/lang/Object;[Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVector;", "([Ljava/lang/Object;I[Ljava/lang/Object;)[Ljava/lang/Object;", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "(I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "([Ljava/lang/Object;III)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "([Ljava/lang/Object;IILjava/lang/Object;)[Ljava/lang/Object;", "[Ljava/lang/Object;", "I", "getSize", "()I"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PersistentVector<E> extends AbstractPersistentList<E> implements PersistentList<E> {
    private final int ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;
    private final Object[] IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Object[] FlutterError;

    public PersistentVector(Object[] objArr, Object[] objArr2, int i, int i2) {
        this.IsEnabledMessage = objArr;
        this.FlutterError = objArr2;
        this.ColorUtils = i;
        this.IsEnabledMessageCompanion = i2;
        if (size() <= 32) {
            StringBuilder sb = new StringBuilder("Trie-based persistent vector should have at least 33 elements, got ");
            sb.append(size());
            throw new IllegalArgumentException(sb.toString().toString());
        }
        size();
        UtilsKt.IsEnabledMessageCompanion(size());
        RangesKt.coerceAtMost(objArr2.length, 32);
        CommonFunctionsKt.IsEnabledMessage();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentList<E> IsEnabledMessageCompanion(E p0) {
        int size = size() - UtilsKt.IsEnabledMessageCompanion(size());
        if (size < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(this.FlutterError, 32);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
            objArrCopyOf[size] = p0;
            return new PersistentVector(this.IsEnabledMessage, objArrCopyOf, size() + 1, this.IsEnabledMessageCompanion);
        }
        return ColorUtilsCompanion(this.IsEnabledMessage, this.FlutterError, UtilsKt.IsEnabledMessage(p0));
    }

    private final PersistentVector<E> ColorUtilsCompanion(Object[] p0, Object[] p1, Object[] p2) {
        int size = size();
        int i = this.IsEnabledMessageCompanion;
        if ((size >> 5) > (1 << i)) {
            Object[] objArrIsEnabledMessage = UtilsKt.IsEnabledMessage(p0);
            int i2 = this.IsEnabledMessageCompanion + 5;
            return new PersistentVector<>(IsEnabledMessageCompanion(objArrIsEnabledMessage, i2, p1), p2, size() + 1, i2);
        }
        return new PersistentVector<>(IsEnabledMessageCompanion(p0, i, p1), p2, size() + 1, this.IsEnabledMessageCompanion);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object[] IsEnabledMessageCompanion(java.lang.Object[] r4, int r5, java.lang.Object[] r6) {
        /*
            r3 = this;
            int r0 = r3.size()
            int r0 = r0 + (-1)
            int r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.FlutterError(r0, r5)
            r1 = 32
            if (r4 == 0) goto L19
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r1)
            java.lang.String r2 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            if (r4 != 0) goto L1b
        L19:
            java.lang.Object[] r4 = new java.lang.Object[r1]
        L1b:
            r1 = 5
            if (r5 != r1) goto L21
            r4[r0] = r6
            goto L2c
        L21:
            r2 = r4[r0]
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r5 = r5 - r1
            java.lang.Object[] r5 = r3.IsEnabledMessageCompanion(r2, r5, r6)
            r4[r0] = r5
        L2c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector.IsEnabledMessageCompanion(java.lang.Object[], int, java.lang.Object[]):java.lang.Object[]");
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentList<E> IsEnabledMessage(int p0, E p1) {
        ListImplementation.FlutterError(p0, size());
        if (p0 == size()) {
            return IsEnabledMessageCompanion(p1);
        }
        int iIsEnabledMessageCompanion = UtilsKt.IsEnabledMessageCompanion(size());
        if (p0 >= iIsEnabledMessageCompanion) {
            return ColorUtils(this.IsEnabledMessage, p0 - iIsEnabledMessageCompanion, p1);
        }
        ObjectRef objectRef = new ObjectRef(null);
        return ColorUtils(IsEnabledMessage(this.IsEnabledMessage, this.IsEnabledMessageCompanion, p0, p1, objectRef), 0, objectRef.IsEnabledMessageCompanion);
    }

    private final PersistentVector<E> ColorUtils(Object[] p0, int p1, Object p2) {
        int size = size() - UtilsKt.IsEnabledMessageCompanion(size());
        Object[] objArrCopyOf = Arrays.copyOf(this.FlutterError, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
        if (size < 32) {
            ArraysKt.copyInto(this.FlutterError, objArrCopyOf, p1 + 1, p1, size);
            objArrCopyOf[p1] = p2;
            return new PersistentVector<>(p0, objArrCopyOf, size() + 1, this.IsEnabledMessageCompanion);
        }
        Object[] objArr = this.FlutterError;
        Object obj = objArr[31];
        ArraysKt.copyInto(objArr, objArrCopyOf, p1 + 1, p1, size - 1);
        objArrCopyOf[p1] = p2;
        return ColorUtilsCompanion(p0, objArrCopyOf, UtilsKt.IsEnabledMessage(obj));
    }

    private final Object[] IsEnabledMessage(Object[] p0, int p1, int p2, Object p3, ObjectRef p4) {
        Object[] objArrCopyOf;
        int iFlutterError = UtilsKt.FlutterError(p2, p1);
        if (p1 == 0) {
            if (iFlutterError == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(p0, 32);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
            }
            ArraysKt.copyInto(p0, objArrCopyOf, iFlutterError + 1, iFlutterError, 31);
            p4.IsEnabledMessageCompanion = p0[31];
            objArrCopyOf[iFlutterError] = p3;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(p0, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "");
        int i = p1 - 5;
        Object obj = p0[iFlutterError];
        Intrinsics.checkNotNull(obj, "");
        objArrCopyOf2[iFlutterError] = IsEnabledMessage((Object[]) obj, i, p2, p3, p4);
        while (true) {
            iFlutterError++;
            if (iFlutterError >= 32 || objArrCopyOf2[iFlutterError] == null) {
                break;
            }
            Object obj2 = p0[iFlutterError];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf2[iFlutterError] = IsEnabledMessage((Object[]) obj2, i, 0, p4.IsEnabledMessageCompanion, p4);
        }
        return objArrCopyOf2;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentList<E> IsEnabledMessage(int p0) {
        ListImplementation.ColorUtilsCompanion(p0, size());
        int iIsEnabledMessageCompanion = UtilsKt.IsEnabledMessageCompanion(size());
        if (p0 >= iIsEnabledMessageCompanion) {
            return IsEnabledMessageCompanion(this.IsEnabledMessage, iIsEnabledMessageCompanion, this.IsEnabledMessageCompanion, p0 - iIsEnabledMessageCompanion);
        }
        return IsEnabledMessageCompanion(ColorUtils(this.IsEnabledMessage, this.IsEnabledMessageCompanion, p0, new ObjectRef(this.FlutterError[0])), iIsEnabledMessageCompanion, this.IsEnabledMessageCompanion, 0);
    }

    private final PersistentList<E> IsEnabledMessageCompanion(Object[] p0, int p1, int p2, int p3) {
        int size = size() - p1;
        CommonFunctionsKt.IsEnabledMessage();
        if (size != 1) {
            Object[] objArrCopyOf = Arrays.copyOf(this.FlutterError, 32);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
            int i = size - 1;
            if (p3 < i) {
                ArraysKt.copyInto(this.FlutterError, objArrCopyOf, p3, p3 + 1, size);
            }
            objArrCopyOf[i] = null;
            return new PersistentVector(p0, objArrCopyOf, (p1 + size) - 1, p2);
        }
        if (p2 == 0) {
            if (p0.length == 33) {
                p0 = Arrays.copyOf(p0, 32);
                Intrinsics.checkNotNullExpressionValue(p0, "");
            }
            return new SmallPersistentVector(p0);
        }
        ObjectRef objectRef = new ObjectRef(null);
        Object[] objArrFlutterError = FlutterError(p0, p2, p1 - 1, objectRef);
        Intrinsics.checkNotNull(objArrFlutterError);
        Object obj = objectRef.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(obj, "");
        Object[] objArr = (Object[]) obj;
        if (objArrFlutterError[1] == null) {
            Object obj2 = objArrFlutterError[0];
            Intrinsics.checkNotNull(obj2, "");
            return new PersistentVector((Object[]) obj2, objArr, p1, p2 - 5);
        }
        return new PersistentVector(objArrFlutterError, objArr, p1, p2);
    }

    private final Object[] FlutterError(Object[] p0, int p1, int p2, ObjectRef p3) {
        Object[] objArrFlutterError;
        int iFlutterError = UtilsKt.FlutterError(p2, p1);
        if (p1 != 5) {
            Object obj = p0[iFlutterError];
            Intrinsics.checkNotNull(obj, "");
            objArrFlutterError = FlutterError((Object[]) obj, p1 - 5, p2, p3);
        } else {
            p3.IsEnabledMessageCompanion = p0[iFlutterError];
            objArrFlutterError = null;
        }
        if (objArrFlutterError == null && iFlutterError == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(p0, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
        objArrCopyOf[iFlutterError] = objArrFlutterError;
        return objArrCopyOf;
    }

    private final Object[] ColorUtils(Object[] p0, int p1, int p2, ObjectRef p3) {
        Object[] objArrCopyOf;
        int iFlutterError = UtilsKt.FlutterError(p2, p1);
        if (p1 == 0) {
            if (iFlutterError == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(p0, 32);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
            }
            ArraysKt.copyInto(p0, objArrCopyOf, iFlutterError, iFlutterError + 1, 32);
            objArrCopyOf[31] = p3.IsEnabledMessageCompanion;
            p3.IsEnabledMessageCompanion = p0[iFlutterError];
            return objArrCopyOf;
        }
        int iFlutterError2 = p0[31] == null ? UtilsKt.FlutterError(UtilsKt.IsEnabledMessageCompanion(size()) - 1, p1) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(p0, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "");
        int i = p1 - 5;
        int i2 = iFlutterError + 1;
        if (i2 <= iFlutterError2) {
            while (true) {
                Object obj = objArrCopyOf2[iFlutterError2];
                Intrinsics.checkNotNull(obj, "");
                objArrCopyOf2[iFlutterError2] = ColorUtils((Object[]) obj, i, 0, p3);
                if (iFlutterError2 == i2) {
                    break;
                }
                iFlutterError2--;
            }
        }
        Object obj2 = objArrCopyOf2[iFlutterError];
        Intrinsics.checkNotNull(obj2, "");
        objArrCopyOf2[iFlutterError] = ColorUtils((Object[]) obj2, i, p2, p3);
        return objArrCopyOf2;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final ListIterator<E> listIterator(int p0) {
        ListImplementation.FlutterError(p0, size());
        return new PersistentVectorIterator(this.IsEnabledMessage, this.FlutterError, p0, size(), (this.IsEnabledMessageCompanion / 5) + 1);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final E get(int p0) {
        Object[] objArr;
        ListImplementation.ColorUtilsCompanion(p0, size());
        if (UtilsKt.IsEnabledMessageCompanion(size()) <= p0) {
            objArr = this.FlutterError;
        } else {
            objArr = this.IsEnabledMessage;
            for (int i = this.IsEnabledMessageCompanion; i > 0; i -= 5) {
                Object obj = objArr[UtilsKt.FlutterError(p0, i)];
                Intrinsics.checkNotNull(obj, "");
                objArr = (Object[]) obj;
            }
        }
        return (E) objArr[p0 & 31];
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentList<E> FlutterError(int p0, E p1) {
        ListImplementation.ColorUtilsCompanion(p0, size());
        if (UtilsKt.IsEnabledMessageCompanion(size()) <= p0) {
            Object[] objArrCopyOf = Arrays.copyOf(this.FlutterError, 32);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
            objArrCopyOf[p0 & 31] = p1;
            return new PersistentVector(this.IsEnabledMessage, objArrCopyOf, size(), this.IsEnabledMessageCompanion);
        }
        return new PersistentVector(ColorUtils(this.IsEnabledMessage, this.IsEnabledMessageCompanion, p0, p1), this.FlutterError, size(), this.IsEnabledMessageCompanion);
    }

    private final Object[] ColorUtils(Object[] p0, int p1, int p2, Object p3) {
        int iFlutterError = UtilsKt.FlutterError(p2, p1);
        Object[] objArrCopyOf = Arrays.copyOf(p0, 32);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
        if (p1 == 0) {
            objArrCopyOf[iFlutterError] = p3;
        } else {
            Object obj = objArrCopyOf[iFlutterError];
            Intrinsics.checkNotNull(obj, "");
            objArrCopyOf[iFlutterError] = ColorUtils((Object[]) obj, p1 - 5, p2, p3);
        }
        return objArrCopyOf;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final /* synthetic */ PersistentList.Builder IsEnabledMessageCompanion() {
        return new PersistentVectorBuilder(this, this.IsEnabledMessage, this.FlutterError, this.IsEnabledMessageCompanion);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentList<E> ColorUtils(Function1<? super E, Boolean> p0) {
        PersistentVectorBuilder persistentVectorBuilder = new PersistentVectorBuilder(this, this.IsEnabledMessage, this.FlutterError, this.IsEnabledMessageCompanion);
        persistentVectorBuilder.FlutterError(p0);
        return persistentVectorBuilder.IsEnabledMessage();
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public final int getSize() {
        return this.ColorUtils;
    }
}
