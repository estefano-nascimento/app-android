package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import com.tencent.youtu.sdkkitframework.common.WeJson;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b\t\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\t\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\t\u0010\u0011J\u001a\u0010\t\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\t\u0010\u0012J\u001f\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0015J\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\u0016J\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0017J\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\u0015J\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0006J!\u0010\u0018\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J\u000f\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u0012R\u0016\u0010\t\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\u0016\u0010\u000f\u001a\u00020\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010 R\u0016\u0010\u0013\u001a\u00020\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010!R\u001e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010$"}, d2 = {"Landroidx/collection/SparseArrayCompat;", "E", "", "", "p0", "<init>", "(I)V", "p1", "", "IsEnabledMessageCompanion", "(ILjava/lang/Object;)V", "ColorUtilsCompanion", "()V", "()Landroidx/collection/SparseArrayCompat;", "", "ColorUtils", "(I)Z", "(Ljava/lang/Object;)Z", "(I)Ljava/lang/Object;", "IsEnabledMessage", "(ILjava/lang/Object;)Ljava/lang/Object;", "(I)I", "(Ljava/lang/Object;)I", "()Z", "FlutterError", "()I", "", "toString", "()Ljava/lang/String;", "WakelockPlusApiCompanion", "Z", "", "[I", "I", "", "", "[Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class SparseArrayCompat<E> implements Cloneable {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public /* synthetic */ boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public /* synthetic */ Object[] FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public /* synthetic */ int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public /* synthetic */ int[] ColorUtils;

    public SparseArrayCompat(int i) {
        if (i == 0) {
            this.ColorUtils = ContainerHelpersKt.FlutterError;
            this.FlutterError = ContainerHelpersKt.IsEnabledMessageCompanion;
        } else {
            int iIsEnabledMessageCompanion = ContainerHelpersKt.IsEnabledMessageCompanion(i);
            this.ColorUtils = new int[iIsEnabledMessageCompanion];
            this.FlutterError = new Object[iIsEnabledMessageCompanion];
        }
    }

    public /* synthetic */ SparseArrayCompat(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 10 : i);
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
    public SparseArrayCompat<E> clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.checkNotNull(objClone, "");
        SparseArrayCompat<E> sparseArrayCompat = (SparseArrayCompat) objClone;
        sparseArrayCompat.ColorUtils = (int[]) this.ColorUtils.clone();
        sparseArrayCompat.FlutterError = (Object[]) this.FlutterError.clone();
        return sparseArrayCompat;
    }

    public E IsEnabledMessageCompanion(int p0) {
        return (E) SparseArrayCompatKt.IsEnabledMessageCompanion(this, p0);
    }

    public E IsEnabledMessage(int p0, E p1) {
        return (E) SparseArrayCompatKt.ColorUtils(this, p0, p1);
    }

    public void FlutterError(int p0) {
        if (this.FlutterError[p0] != SparseArrayCompatKt.IsEnabledMessageCompanion) {
            this.FlutterError[p0] = SparseArrayCompatKt.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = true;
        }
    }

    public E FlutterError(int p0, E p1) {
        int iIsEnabledMessage = IsEnabledMessage(p0);
        if (iIsEnabledMessage < 0) {
            return null;
        }
        Object[] objArr = this.FlutterError;
        E e = (E) objArr[iIsEnabledMessage];
        objArr[iIsEnabledMessage] = p1;
        return e;
    }

    public void ColorUtilsCompanion(int p0, E p1) {
        int iIsEnabledMessageCompanion = ContainerHelpersKt.IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessage, p0);
        if (iIsEnabledMessageCompanion >= 0) {
            this.FlutterError[iIsEnabledMessageCompanion] = p1;
            return;
        }
        int i = ~iIsEnabledMessageCompanion;
        if (i < this.IsEnabledMessage && this.FlutterError[i] == SparseArrayCompatKt.IsEnabledMessageCompanion) {
            this.ColorUtils[i] = p0;
            this.FlutterError[i] = p1;
            return;
        }
        if (this.IsEnabledMessageCompanion && this.IsEnabledMessage >= this.ColorUtils.length) {
            SparseArrayCompatKt.FlutterError(this);
            i = ~ContainerHelpersKt.IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessage, p0);
        }
        int i2 = this.IsEnabledMessage;
        if (i2 >= this.ColorUtils.length) {
            int iIsEnabledMessageCompanion2 = ContainerHelpersKt.IsEnabledMessageCompanion(i2 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.ColorUtils, iIsEnabledMessageCompanion2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "");
            this.ColorUtils = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.FlutterError, iIsEnabledMessageCompanion2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
            this.FlutterError = objArrCopyOf;
        }
        int i3 = this.IsEnabledMessage;
        if (i3 - i != 0) {
            int[] iArr = this.ColorUtils;
            int i4 = i + 1;
            ArraysKt.copyInto(iArr, iArr, i4, i, i3);
            Object[] objArr = this.FlutterError;
            ArraysKt.copyInto(objArr, objArr, i4, i, this.IsEnabledMessage);
        }
        this.ColorUtils[i] = p0;
        this.FlutterError[i] = p1;
        this.IsEnabledMessage++;
    }

    public int IsEnabledMessage() {
        if (this.IsEnabledMessageCompanion) {
            SparseArrayCompatKt.FlutterError(this);
        }
        return this.IsEnabledMessage;
    }

    public boolean ColorUtils() {
        return IsEnabledMessage() == 0;
    }

    public int ColorUtilsCompanion(int p0) {
        if (this.IsEnabledMessageCompanion) {
            SparseArrayCompatKt.FlutterError(this);
        }
        return this.ColorUtils[p0];
    }

    public E WakelockPlusApiCompanion(int p0) {
        if (this.IsEnabledMessageCompanion) {
            SparseArrayCompatKt.FlutterError(this);
        }
        return (E) this.FlutterError[p0];
    }

    public int IsEnabledMessage(int p0) {
        if (this.IsEnabledMessageCompanion) {
            SparseArrayCompatKt.FlutterError(this);
        }
        return ContainerHelpersKt.IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessage, p0);
    }

    public int ColorUtilsCompanion(E p0) {
        if (this.IsEnabledMessageCompanion) {
            SparseArrayCompatKt.FlutterError(this);
        }
        int i = this.IsEnabledMessage;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.FlutterError[i2] == p0) {
                return i2;
            }
        }
        return -1;
    }

    public boolean ColorUtils(int p0) {
        return IsEnabledMessage(p0) >= 0;
    }

    public boolean IsEnabledMessageCompanion(E p0) {
        if (this.IsEnabledMessageCompanion) {
            SparseArrayCompatKt.FlutterError(this);
        }
        int i = this.IsEnabledMessage;
        int i2 = 0;
        while (i2 < i) {
            if (this.FlutterError[i2] == p0) {
                return i2 >= 0;
            }
            i2++;
        }
        return false;
    }

    public void ColorUtilsCompanion() {
        int i = this.IsEnabledMessage;
        Object[] objArr = this.FlutterError;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.IsEnabledMessage = 0;
        this.IsEnabledMessageCompanion = false;
    }

    public void IsEnabledMessageCompanion(int p0, E p1) {
        int i = this.IsEnabledMessage;
        if (i != 0 && p0 <= this.ColorUtils[i - 1]) {
            ColorUtilsCompanion(p0, p1);
            return;
        }
        if (this.IsEnabledMessageCompanion && i >= this.ColorUtils.length) {
            SparseArrayCompatKt.FlutterError(this);
        }
        int i2 = this.IsEnabledMessage;
        if (i2 >= this.ColorUtils.length) {
            int iIsEnabledMessageCompanion = ContainerHelpersKt.IsEnabledMessageCompanion(i2 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.ColorUtils, iIsEnabledMessageCompanion);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "");
            this.ColorUtils = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.FlutterError, iIsEnabledMessageCompanion);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
            this.FlutterError = objArrCopyOf;
        }
        this.ColorUtils[i2] = p0;
        this.FlutterError[i2] = p1;
        this.IsEnabledMessage = i2 + 1;
    }

    public String toString() {
        if (IsEnabledMessage() <= 0) {
            return WeJson.EMPTY_MAP;
        }
        StringBuilder sb = new StringBuilder(this.IsEnabledMessage * 28);
        sb.append('{');
        int i = this.IsEnabledMessage;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(ColorUtilsCompanion(i2));
            sb.append('=');
            E eWakelockPlusApiCompanion = WakelockPlusApiCompanion(i2);
            if (eWakelockPlusApiCompanion != this) {
                sb.append(eWakelockPlusApiCompanion);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public SparseArrayCompat() {
        this(0, 1, null);
    }
}
