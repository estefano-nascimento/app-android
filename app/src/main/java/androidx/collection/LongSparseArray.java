package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import com.tencent.youtu.sdkkitframework.common.WeJson;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0004\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\f\u0010\u0010J\u001f\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0013J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0014J\u001f\u0010\f\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\f\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\u001bR\u0016\u0010\u0016\u001a\u00020\u001c8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001dR\u0016\u0010\u000e\u001a\u00020\u001e8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001fR\u0016\u0010\u0011\u001a\u00020\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010 R\u001e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\n\u0010#"}, d2 = {"Landroidx/collection/LongSparseArray;", "E", "", "", "p0", "<init>", "(I)V", "", "p1", "", "IsEnabledMessageCompanion", "(JLjava/lang/Object;)V", "FlutterError", "()V", "ColorUtilsCompanion", "()Landroidx/collection/LongSparseArray;", "(J)Ljava/lang/Object;", "ColorUtils", "(JLjava/lang/Object;)Ljava/lang/Object;", "(J)I", "(I)J", "(J)V", "IsEnabledMessage", "()I", "", "toString", "()Ljava/lang/String;", "(I)Ljava/lang/Object;", "", "Z", "", "[J", "I", "", "", "[Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class LongSparseArray<E> implements Cloneable {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public /* synthetic */ boolean IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public /* synthetic */ int ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public /* synthetic */ long[] ColorUtilsCompanion;
    public /* synthetic */ Object[] IsEnabledMessageCompanion;

    public LongSparseArray(int i) {
        if (i == 0) {
            this.ColorUtilsCompanion = ContainerHelpersKt.IsEnabledMessage;
            this.IsEnabledMessageCompanion = ContainerHelpersKt.IsEnabledMessageCompanion;
        } else {
            int iColorUtils = ContainerHelpersKt.ColorUtils(i);
            this.ColorUtilsCompanion = new long[iColorUtils];
            this.IsEnabledMessageCompanion = new Object[iColorUtils];
        }
    }

    public /* synthetic */ LongSparseArray(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 10 : i);
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
    public final LongSparseArray<E> clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.checkNotNull(objClone, "");
        LongSparseArray<E> longSparseArray = (LongSparseArray) objClone;
        longSparseArray.ColorUtilsCompanion = (long[]) this.ColorUtilsCompanion.clone();
        longSparseArray.IsEnabledMessageCompanion = (Object[]) this.IsEnabledMessageCompanion.clone();
        return longSparseArray;
    }

    public final E FlutterError(long p0) {
        int iIsEnabledMessageCompanion = ContainerHelpersKt.IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.ColorUtils, p0);
        if (iIsEnabledMessageCompanion < 0 || this.IsEnabledMessageCompanion[iIsEnabledMessageCompanion] == LongSparseArrayKt.ColorUtilsCompanion) {
            return null;
        }
        return (E) this.IsEnabledMessageCompanion[iIsEnabledMessageCompanion];
    }

    public final E ColorUtils(long p0, E p1) {
        int iIsEnabledMessageCompanion = ContainerHelpersKt.IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.ColorUtils, p0);
        return (iIsEnabledMessageCompanion < 0 || this.IsEnabledMessageCompanion[iIsEnabledMessageCompanion] == LongSparseArrayKt.ColorUtilsCompanion) ? p1 : (E) this.IsEnabledMessageCompanion[iIsEnabledMessageCompanion];
    }

    public final void ColorUtils(long p0) {
        int iIsEnabledMessageCompanion = ContainerHelpersKt.IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.ColorUtils, p0);
        if (iIsEnabledMessageCompanion < 0 || this.IsEnabledMessageCompanion[iIsEnabledMessageCompanion] == LongSparseArrayKt.ColorUtilsCompanion) {
            return;
        }
        this.IsEnabledMessageCompanion[iIsEnabledMessageCompanion] = LongSparseArrayKt.ColorUtilsCompanion;
        this.IsEnabledMessage = true;
    }

    public final void FlutterError(long p0, E p1) {
        int iIsEnabledMessageCompanion = ContainerHelpersKt.IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.ColorUtils, p0);
        if (iIsEnabledMessageCompanion >= 0) {
            this.IsEnabledMessageCompanion[iIsEnabledMessageCompanion] = p1;
            return;
        }
        int i = ~iIsEnabledMessageCompanion;
        if (i < this.ColorUtils && this.IsEnabledMessageCompanion[i] == LongSparseArrayKt.ColorUtilsCompanion) {
            this.ColorUtilsCompanion[i] = p0;
            this.IsEnabledMessageCompanion[i] = p1;
            return;
        }
        if (this.IsEnabledMessage) {
            int i2 = this.ColorUtils;
            long[] jArr = this.ColorUtilsCompanion;
            if (i2 >= jArr.length) {
                Object[] objArr = this.IsEnabledMessageCompanion;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj = objArr[i4];
                    if (obj != LongSparseArrayKt.ColorUtilsCompanion) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr[i3] = obj;
                            objArr[i4] = null;
                        }
                        i3++;
                    }
                }
                this.IsEnabledMessage = false;
                this.ColorUtils = i3;
                i = ~ContainerHelpersKt.IsEnabledMessageCompanion(this.ColorUtilsCompanion, i3, p0);
            }
        }
        int i5 = this.ColorUtils;
        if (i5 >= this.ColorUtilsCompanion.length) {
            int iColorUtils = ContainerHelpersKt.ColorUtils(i5 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.ColorUtilsCompanion, iColorUtils);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "");
            this.ColorUtilsCompanion = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.IsEnabledMessageCompanion, iColorUtils);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
            this.IsEnabledMessageCompanion = objArrCopyOf;
        }
        int i6 = this.ColorUtils;
        if (i6 - i != 0) {
            long[] jArr2 = this.ColorUtilsCompanion;
            int i7 = i + 1;
            ArraysKt.copyInto(jArr2, jArr2, i7, i, i6);
            Object[] objArr2 = this.IsEnabledMessageCompanion;
            ArraysKt.copyInto(objArr2, objArr2, i7, i, this.ColorUtils);
        }
        this.ColorUtilsCompanion[i] = p0;
        this.IsEnabledMessageCompanion[i] = p1;
        this.ColorUtils++;
    }

    public final int IsEnabledMessage() {
        if (this.IsEnabledMessage) {
            int i = this.ColorUtils;
            long[] jArr = this.ColorUtilsCompanion;
            Object[] objArr = this.IsEnabledMessageCompanion;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != LongSparseArrayKt.ColorUtilsCompanion) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.IsEnabledMessage = false;
            this.ColorUtils = i2;
        }
        return this.ColorUtils;
    }

    public final long ColorUtils(int p0) {
        int i;
        if (p0 < 0 || p0 >= (i = this.ColorUtils)) {
            StringBuilder sb = new StringBuilder("Expected index to be within 0..size()-1, but was ");
            sb.append(p0);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (this.IsEnabledMessage) {
            long[] jArr = this.ColorUtilsCompanion;
            Object[] objArr = this.IsEnabledMessageCompanion;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != LongSparseArrayKt.ColorUtilsCompanion) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.IsEnabledMessage = false;
            this.ColorUtils = i2;
        }
        return this.ColorUtilsCompanion[p0];
    }

    public final E FlutterError(int p0) {
        int i;
        if (p0 < 0 || p0 >= (i = this.ColorUtils)) {
            StringBuilder sb = new StringBuilder("Expected index to be within 0..size()-1, but was ");
            sb.append(p0);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (this.IsEnabledMessage) {
            long[] jArr = this.ColorUtilsCompanion;
            Object[] objArr = this.IsEnabledMessageCompanion;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != LongSparseArrayKt.ColorUtilsCompanion) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.IsEnabledMessage = false;
            this.ColorUtils = i2;
        }
        return (E) this.IsEnabledMessageCompanion[p0];
    }

    public final int IsEnabledMessageCompanion(long p0) {
        if (this.IsEnabledMessage) {
            int i = this.ColorUtils;
            long[] jArr = this.ColorUtilsCompanion;
            Object[] objArr = this.IsEnabledMessageCompanion;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != LongSparseArrayKt.ColorUtilsCompanion) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.IsEnabledMessage = false;
            this.ColorUtils = i2;
        }
        return ContainerHelpersKt.IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.ColorUtils, p0);
    }

    public final void FlutterError() {
        int i = this.ColorUtils;
        Object[] objArr = this.IsEnabledMessageCompanion;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.ColorUtils = 0;
        this.IsEnabledMessage = false;
    }

    public final void IsEnabledMessageCompanion(long p0, E p1) {
        int i = this.ColorUtils;
        if (i != 0 && p0 <= this.ColorUtilsCompanion[i - 1]) {
            FlutterError(p0, p1);
            return;
        }
        if (this.IsEnabledMessage) {
            long[] jArr = this.ColorUtilsCompanion;
            if (i >= jArr.length) {
                Object[] objArr = this.IsEnabledMessageCompanion;
                int i2 = 0;
                for (int i3 = 0; i3 < i; i3++) {
                    Object obj = objArr[i3];
                    if (obj != LongSparseArrayKt.ColorUtilsCompanion) {
                        if (i3 != i2) {
                            jArr[i2] = jArr[i3];
                            objArr[i2] = obj;
                            objArr[i3] = null;
                        }
                        i2++;
                    }
                }
                this.IsEnabledMessage = false;
                this.ColorUtils = i2;
            }
        }
        int i4 = this.ColorUtils;
        if (i4 >= this.ColorUtilsCompanion.length) {
            int iColorUtils = ContainerHelpersKt.ColorUtils(i4 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.ColorUtilsCompanion, iColorUtils);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "");
            this.ColorUtilsCompanion = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.IsEnabledMessageCompanion, iColorUtils);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
            this.IsEnabledMessageCompanion = objArrCopyOf;
        }
        this.ColorUtilsCompanion[i4] = p0;
        this.IsEnabledMessageCompanion[i4] = p1;
        this.ColorUtils = i4 + 1;
    }

    public String toString() {
        if (IsEnabledMessage() <= 0) {
            return WeJson.EMPTY_MAP;
        }
        StringBuilder sb = new StringBuilder(this.ColorUtils * 28);
        sb.append('{');
        int i = this.ColorUtils;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(ColorUtils(i2));
            sb.append('=');
            E eFlutterError = FlutterError(i2);
            if (eFlutterError != sb) {
                sb.append(eFlutterError);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public LongSparseArray() {
        this(0, 1, null);
    }
}
