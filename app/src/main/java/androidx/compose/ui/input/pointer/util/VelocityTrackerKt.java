package androidx.compose.ui.input.pointer.util;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.HistoricalChange;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\u001a7\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\f\u001a\u00020\u000b*\u00020\t2\u0006\u0010\u0001\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\"\u0017\u0010\u000f\u001a\u00020\u000e8G@GX\u0086\u008c\u0002¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010*\u0018\b\u0002\u0010\u0012\"\b\u0012\u0004\u0012\u00020\u00000\u00112\b\u0012\u0004\u0012\u00020\u00000\u0011*\f\b\u0002\u0010\u0013\"\u00020\u00002\u00020\u0000"}, d2 = {"", "p0", "p1", "", "p2", "p3", "p4", "ColorUtilsCompanion", "([F[FI[F)[F", "Landroidx/compose/ui/input/pointer/util/VelocityTracker;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "", "IsEnabledMessage", "(Landroidx/compose/ui/input/pointer/util/VelocityTracker;Landroidx/compose/ui/input/pointer/PointerInputChange;)V", "", "FlutterError", "Landroidx/compose/runtime/MutableState;", "", "Matrix", "Vector"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class VelocityTrackerKt {
    public static final MutableState FlutterError = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.FALSE, null, 2, null);

    /* JADX WARN: Multi-variable type inference failed */
    public static final void IsEnabledMessage(VelocityTracker velocityTracker, PointerInputChange pointerInputChange) {
        int i = 0;
        if (((Boolean) FlutterError.getIsEnabledMessage()).booleanValue()) {
            if (PointerEventKt.FlutterError(pointerInputChange)) {
                velocityTracker.ColorUtils();
            }
            if (!PointerEventKt.IsEnabledMessage(pointerInputChange)) {
                List<HistoricalChange> listEmptyList = pointerInputChange.IsEnabledMessageCompanion;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                int size = listEmptyList.size();
                while (i < size) {
                    HistoricalChange historicalChange = listEmptyList.get(i);
                    velocityTracker.ColorUtils(historicalChange.getFlutterError(), historicalChange.ColorUtils);
                    i++;
                }
                velocityTracker.ColorUtils(pointerInputChange.getWakelockPlusApiCompanionExternalSyntheticLambda1(), pointerInputChange.FlutterError);
            }
            if (PointerEventKt.IsEnabledMessage(pointerInputChange) && pointerInputChange.getWakelockPlusApiCompanionExternalSyntheticLambda1() - velocityTracker.ColorUtils > 40) {
                velocityTracker.ColorUtils();
            }
            velocityTracker.ColorUtils = pointerInputChange.getWakelockPlusApiCompanionExternalSyntheticLambda1();
            return;
        }
        if (PointerEventKt.FlutterError(pointerInputChange)) {
            velocityTracker.IsEnabledMessage = pointerInputChange.getIsEnabledMessage();
            velocityTracker.ColorUtils();
        }
        long wakelockPlusApiCompanion = pointerInputChange.getWakelockPlusApiCompanion();
        List<HistoricalChange> listEmptyList2 = pointerInputChange.IsEnabledMessageCompanion;
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        int size2 = listEmptyList2.size();
        while (i < size2) {
            HistoricalChange historicalChange2 = listEmptyList2.get(i);
            long jColorUtilsCompanion = Offset.ColorUtilsCompanion(historicalChange2.getIsEnabledMessage(), wakelockPlusApiCompanion);
            long isEnabledMessage = historicalChange2.getIsEnabledMessage();
            velocityTracker.IsEnabledMessage = Offset.ColorUtils(velocityTracker.IsEnabledMessage, jColorUtilsCompanion);
            velocityTracker.ColorUtils(historicalChange2.getFlutterError(), velocityTracker.IsEnabledMessage);
            i++;
            wakelockPlusApiCompanion = isEnabledMessage;
        }
        velocityTracker.IsEnabledMessage = Offset.ColorUtils(velocityTracker.IsEnabledMessage, Offset.ColorUtilsCompanion(pointerInputChange.getIsEnabledMessage(), wakelockPlusApiCompanion));
        velocityTracker.ColorUtils(pointerInputChange.getWakelockPlusApiCompanionExternalSyntheticLambda1(), velocityTracker.IsEnabledMessage);
    }

    public static final float[] ColorUtilsCompanion(float[] fArr, float[] fArr2, int i, float[] fArr3) {
        float f;
        if (i == 0) {
            throw new IllegalArgumentException("At least one point must be provided");
        }
        int i2 = 2 >= i ? i - 1 : 2;
        int i3 = i2 + 1;
        float[][] fArr4 = new float[i3][];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr4[i4] = new float[i];
        }
        for (int i5 = 0; i5 < i; i5++) {
            fArr4[0][i5] = 1.0f;
            for (int i6 = 1; i6 < i3; i6++) {
                fArr4[i6][i5] = fArr4[i6 - 1][i5] * fArr[i5];
            }
        }
        float[][] fArr5 = new float[i3][];
        for (int i7 = 0; i7 < i3; i7++) {
            fArr5[i7] = new float[i];
        }
        float[][] fArr6 = new float[i3][];
        for (int i8 = 0; i8 < i3; i8++) {
            fArr6[i8] = new float[i3];
        }
        for (int i9 = 0; i9 < i3; i9++) {
            float[] fArr7 = fArr5[i9];
            float[] fArr8 = fArr4[i9];
            for (int i10 = 0; i10 < i; i10++) {
                fArr7[i10] = fArr8[i10];
            }
            for (int i11 = 0; i11 < i9; i11++) {
                float[] fArr9 = fArr5[i11];
                int length = fArr7.length;
                float f2 = 0.0f;
                for (int i12 = 0; i12 < length; i12++) {
                    f2 += fArr7[i12] * fArr9[i12];
                }
                for (int i13 = 0; i13 < i; i13++) {
                    fArr7[i13] = fArr7[i13] - (fArr9[i13] * f2);
                }
            }
            float f3 = 0.0f;
            for (float f4 : fArr7) {
                f3 += f4 * f4;
            }
            float fSqrt = (float) Math.sqrt(f3);
            if (fSqrt < 1.0E-6f) {
                throw new IllegalArgumentException("Vectors are linearly dependent or zero so no solution. TODO(shepshapard), actually determine what this means");
            }
            float f5 = 1.0f / fSqrt;
            for (int i14 = 0; i14 < i; i14++) {
                fArr7[i14] = fArr7[i14] * f5;
            }
            float[] fArr10 = fArr6[i9];
            for (int i15 = 0; i15 < i3; i15++) {
                if (i15 < i9) {
                    f = 0.0f;
                } else {
                    float[] fArr11 = fArr4[i15];
                    int length2 = fArr7.length;
                    f = 0.0f;
                    for (int i16 = 0; i16 < length2; i16++) {
                        f += fArr7[i16] * fArr11[i16];
                    }
                }
                fArr10[i15] = f;
            }
        }
        for (int i17 = i2; i17 >= 0; i17--) {
            float[] fArr12 = fArr5[i17];
            int length3 = fArr12.length;
            float f6 = 0.0f;
            for (int i18 = 0; i18 < length3; i18++) {
                f6 += fArr12[i18] * fArr2[i18];
            }
            fArr3[i17] = f6;
            int i19 = i17 + 1;
            if (i19 <= i2) {
                int i20 = i2;
                while (true) {
                    fArr3[i17] = fArr3[i17] - (fArr6[i17][i20] * fArr3[i20]);
                    if (i20 != i19) {
                        i20--;
                    }
                }
            }
            fArr3[i17] = fArr3[i17] / fArr6[i17][i17];
        }
        return fArr3;
    }

    public static final /* synthetic */ float ColorUtilsCompanion(float[] fArr, float[] fArr2, int i, boolean z) {
        float f;
        float f2;
        float fAbs = 0.0f;
        if (i < 2) {
            return 0.0f;
        }
        if (i == 2) {
            float f3 = fArr2[0];
            float f4 = fArr2[1];
            if (f3 == f4) {
                return 0.0f;
            }
            if (z) {
                f2 = fArr[0];
            } else {
                f2 = fArr[0] - fArr[1];
            }
            return f2 / (f3 - f4);
        }
        int i2 = i - 1;
        for (int i3 = i2; i3 > 0; i3--) {
            int i4 = i3 - 1;
            if (fArr2[i3] != fArr2[i4]) {
                float fSignum = Math.signum(fAbs);
                float fSqrt = (float) Math.sqrt(Math.abs(fAbs) * 2.0f);
                if (z) {
                    f = -fArr[i4];
                } else {
                    f = fArr[i3] - fArr[i4];
                }
                float f5 = f / (fArr2[i3] - fArr2[i4]);
                fAbs += (f5 - (fSignum * fSqrt)) * Math.abs(f5);
                if (i3 == i2) {
                    fAbs *= 0.5f;
                }
            }
        }
        return Math.signum(fAbs) * ((float) Math.sqrt(Math.abs(fAbs) * 2.0f));
    }

    public static final /* synthetic */ void ColorUtilsCompanion(DataPointAtTime[] dataPointAtTimeArr, int i, long j, float f) {
        DataPointAtTime dataPointAtTime = dataPointAtTimeArr[i];
        if (dataPointAtTime == null) {
            dataPointAtTimeArr[i] = new DataPointAtTime(j, f);
        } else {
            dataPointAtTime.ColorUtilsCompanion = j;
            dataPointAtTime.IsEnabledMessageCompanion = f;
        }
    }
}
