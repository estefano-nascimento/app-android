package androidx.compose.ui.graphics;

import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0003\b\u0087@\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\nJ\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u000b¢\u0006\u0004\b\b\u0010\fJ%\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0011R\u0011\u0010\u000f\u001a\u00020\u00128\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013\u0088\u0001\u0015\u0092\u0001\u00020\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/graphics/Matrix;", "", "Landroidx/compose/ui/geometry/MutableRect;", "p0", "", "FlutterError", "([FLandroidx/compose/ui/geometry/MutableRect;)V", "Landroidx/compose/ui/geometry/Offset;", "IsEnabledMessageCompanion", "([FJ)J", "([F)V", "", "([FF)V", "p1", "p2", "IsEnabledMessage", "([FFF)V", "([F[F)V", "", "[F", "Companion", "values"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class Matrix {
    public final float[] IsEnabledMessage;

    public static /* synthetic */ float[] IsEnabledMessage() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    private /* synthetic */ Matrix(float[] fArr) {
        this.IsEnabledMessage = fArr;
    }

    public static final long IsEnabledMessageCompanion(float[] fArr, long j) {
        float fToggleMessage = Offset.ToggleMessage(j);
        float fMessages_gKt = Offset.Messages_gKt(j);
        float f = 1.0f / (((fArr[3] * fToggleMessage) + (fArr[7] * fMessages_gKt)) + fArr[15]);
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            f = 0.0f;
        }
        float f2 = fArr[0];
        float f3 = fArr[4];
        return OffsetKt.ColorUtils(((f2 * fToggleMessage) + (f3 * fMessages_gKt) + fArr[12]) * f, f * ((fArr[1] * fToggleMessage) + (fArr[5] * fMessages_gKt) + fArr[13]));
    }

    public static final void FlutterError(float[] fArr, float[] fArr2) {
        float fColorUtils = MatrixKt.ColorUtils(fArr, 0, fArr2, 0);
        float fColorUtils2 = MatrixKt.ColorUtils(fArr, 0, fArr2, 1);
        float fColorUtils3 = MatrixKt.ColorUtils(fArr, 0, fArr2, 2);
        float fColorUtils4 = MatrixKt.ColorUtils(fArr, 0, fArr2, 3);
        float fColorUtils5 = MatrixKt.ColorUtils(fArr, 1, fArr2, 0);
        float fColorUtils6 = MatrixKt.ColorUtils(fArr, 1, fArr2, 1);
        float fColorUtils7 = MatrixKt.ColorUtils(fArr, 1, fArr2, 2);
        float fColorUtils8 = MatrixKt.ColorUtils(fArr, 1, fArr2, 3);
        float fColorUtils9 = MatrixKt.ColorUtils(fArr, 2, fArr2, 0);
        float fColorUtils10 = MatrixKt.ColorUtils(fArr, 2, fArr2, 1);
        float fColorUtils11 = MatrixKt.ColorUtils(fArr, 2, fArr2, 2);
        float fColorUtils12 = MatrixKt.ColorUtils(fArr, 2, fArr2, 3);
        float fColorUtils13 = MatrixKt.ColorUtils(fArr, 3, fArr2, 0);
        float fColorUtils14 = MatrixKt.ColorUtils(fArr, 3, fArr2, 1);
        float fColorUtils15 = MatrixKt.ColorUtils(fArr, 3, fArr2, 2);
        float fColorUtils16 = MatrixKt.ColorUtils(fArr, 3, fArr2, 3);
        fArr[0] = fColorUtils;
        fArr[1] = fColorUtils2;
        fArr[2] = fColorUtils3;
        fArr[3] = fColorUtils4;
        fArr[4] = fColorUtils5;
        fArr[5] = fColorUtils6;
        fArr[6] = fColorUtils7;
        fArr[7] = fColorUtils8;
        fArr[8] = fColorUtils9;
        fArr[9] = fColorUtils10;
        fArr[10] = fColorUtils11;
        fArr[11] = fColorUtils12;
        fArr[12] = fColorUtils13;
        fArr[13] = fColorUtils14;
        fArr[14] = fColorUtils15;
        fArr[15] = fColorUtils16;
    }

    public static final void IsEnabledMessageCompanion(float[] fArr, float f) {
        double d = (((double) f) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        float f2 = fArr[0];
        float f3 = fArr[4];
        float f4 = -fSin;
        float f5 = fArr[1];
        float f6 = fArr[5];
        float f7 = fArr[2];
        float f8 = fArr[6];
        float f9 = fArr[3];
        float f10 = fArr[7];
        fArr[0] = (fCos * f2) + (fSin * f3);
        fArr[1] = (fCos * f5) + (fSin * f6);
        fArr[2] = (fCos * f7) + (fSin * f8);
        fArr[3] = (fCos * f9) + (fSin * f10);
        fArr[4] = (f2 * f4) + (f3 * fCos);
        fArr[5] = (f5 * f4) + (f6 * fCos);
        fArr[6] = (f7 * f4) + (f8 * fCos);
        fArr[7] = (f4 * f9) + (fCos * f10);
    }

    public static final void FlutterError(float[] fArr) {
        int i = 0;
        while (i < 4) {
            int i2 = 0;
            while (i2 < 4) {
                fArr[(i2 * 4) + i] = i == i2 ? 1.0f : 0.0f;
                i2++;
            }
            i++;
        }
    }

    public static final void IsEnabledMessage(float[] p0, float p1, float p2) {
        p0[0] = p0[0] * p1;
        p0[1] = p0[1] * p1;
        p0[2] = p0[2] * p1;
        p0[3] = p0[3] * p1;
        p0[4] = p0[4] * p2;
        p0[5] = p0[5] * p2;
        p0[6] = p0[6] * p2;
        p0[7] = p0[7] * p2;
        p0[8] = p0[8] * 1.0f;
        p0[9] = p0[9] * 1.0f;
        p0[10] = p0[10] * 1.0f;
        p0[11] = p0[11] * 1.0f;
    }

    public static final void FlutterError(float[] fArr, MutableRect mutableRect) {
        long jIsEnabledMessageCompanion = IsEnabledMessageCompanion(fArr, OffsetKt.ColorUtils(mutableRect.FlutterError, mutableRect.IsEnabledMessage));
        long jIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(fArr, OffsetKt.ColorUtils(mutableRect.FlutterError, mutableRect.ColorUtilsCompanion));
        long jIsEnabledMessageCompanion3 = IsEnabledMessageCompanion(fArr, OffsetKt.ColorUtils(mutableRect.IsEnabledMessageCompanion, mutableRect.IsEnabledMessage));
        long jIsEnabledMessageCompanion4 = IsEnabledMessageCompanion(fArr, OffsetKt.ColorUtils(mutableRect.IsEnabledMessageCompanion, mutableRect.ColorUtilsCompanion));
        mutableRect.FlutterError = Math.min(Math.min(Offset.ToggleMessage(jIsEnabledMessageCompanion), Offset.ToggleMessage(jIsEnabledMessageCompanion2)), Math.min(Offset.ToggleMessage(jIsEnabledMessageCompanion3), Offset.ToggleMessage(jIsEnabledMessageCompanion4)));
        mutableRect.IsEnabledMessage = Math.min(Math.min(Offset.Messages_gKt(jIsEnabledMessageCompanion), Offset.Messages_gKt(jIsEnabledMessageCompanion2)), Math.min(Offset.Messages_gKt(jIsEnabledMessageCompanion3), Offset.Messages_gKt(jIsEnabledMessageCompanion4)));
        mutableRect.IsEnabledMessageCompanion = Math.max(Math.max(Offset.ToggleMessage(jIsEnabledMessageCompanion), Offset.ToggleMessage(jIsEnabledMessageCompanion2)), Math.max(Offset.ToggleMessage(jIsEnabledMessageCompanion3), Offset.ToggleMessage(jIsEnabledMessageCompanion4)));
        mutableRect.ColorUtilsCompanion = Math.max(Math.max(Offset.Messages_gKt(jIsEnabledMessageCompanion), Offset.Messages_gKt(jIsEnabledMessageCompanion2)), Math.max(Offset.Messages_gKt(jIsEnabledMessageCompanion3), Offset.Messages_gKt(jIsEnabledMessageCompanion4)));
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(float[] fArr, float f, float f2) {
        float f3 = fArr[0];
        float f4 = fArr[4];
        float f5 = fArr[8];
        float f6 = fArr[12];
        float f7 = fArr[1];
        float f8 = fArr[5];
        float f9 = fArr[9];
        float f10 = fArr[13];
        float f11 = fArr[2];
        float f12 = fArr[6];
        float f13 = fArr[10];
        float f14 = fArr[14];
        float f15 = fArr[3];
        float f16 = fArr[7];
        float f17 = fArr[11];
        float f18 = fArr[15];
        fArr[12] = (f3 * f) + (f4 * f2) + (f5 * 0.0f) + f6;
        fArr[13] = (f7 * f) + (f8 * f2) + (f9 * 0.0f) + f10;
        fArr[14] = (f11 * f) + (f12 * f2) + (f13 * 0.0f) + f14;
        fArr[15] = (f15 * f) + (f16 * f2) + (f17 * 0.0f) + f18;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Matrix) && Intrinsics.areEqual(this.IsEnabledMessage, ((Matrix) obj).IsEnabledMessage);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.IsEnabledMessage);
    }

    public final String toString() {
        float[] fArr = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("\n            |");
        sb.append(fArr[0]);
        sb.append(' ');
        sb.append(fArr[1]);
        sb.append(' ');
        sb.append(fArr[2]);
        sb.append(' ');
        sb.append(fArr[3]);
        sb.append("|\n            |");
        sb.append(fArr[4]);
        sb.append(' ');
        sb.append(fArr[5]);
        sb.append(' ');
        sb.append(fArr[6]);
        sb.append(' ');
        sb.append(fArr[7]);
        sb.append("|\n            |");
        sb.append(fArr[8]);
        sb.append(' ');
        sb.append(fArr[9]);
        sb.append(' ');
        sb.append(fArr[10]);
        sb.append(' ');
        sb.append(fArr[11]);
        sb.append("|\n            |");
        sb.append(fArr[12]);
        sb.append(' ');
        sb.append(fArr[13]);
        sb.append(' ');
        sb.append(fArr[14]);
        sb.append(' ');
        sb.append(fArr[15]);
        sb.append("|\n        ");
        return StringsKt.trimIndent(sb.toString());
    }

    public static final /* synthetic */ Matrix IsEnabledMessageCompanion(float[] fArr) {
        return new Matrix(fArr);
    }
}
