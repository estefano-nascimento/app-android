package androidx.core.content.res;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes2.dex */
final class ViewingConditions {
    static final ViewingConditions IsEnabledMessage;
    final float ColorUtils;
    final float ColorUtilsCompanion;
    final float FlutterError;
    final float IsEnabledMessageCompanion;
    final float[] Messages_gKt;
    final float ToggleMessage;
    final float ToggleMessageCompanion;
    final float WakelockPlusApi;
    final float WakelockPlusApiCompanion = 1.0f;
    final float WakelockPlusApiCompanionExternalSyntheticLambda0;

    static {
        float[] fArr = CamUtils.FlutterError;
        float fIsEnabledMessageCompanion = (float) ((((double) CamUtils.IsEnabledMessageCompanion(50.0f)) * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = CamUtils.ColorUtilsCompanion;
        float f = fArr[0];
        float[] fArr3 = fArr2[0];
        float f2 = fArr3[0];
        float f3 = fArr[1];
        float f4 = fArr3[1];
        float f5 = fArr[2];
        float f6 = (f2 * f) + (f4 * f3) + (fArr3[2] * f5);
        float[] fArr4 = fArr2[1];
        float f7 = (fArr4[0] * f) + (fArr4[1] * f3) + (fArr4[2] * f5);
        float[] fArr5 = fArr2[2];
        float f8 = (f * fArr5[0]) + (f3 * fArr5[1]) + (f5 * fArr5[2]);
        float fColorUtils = CamUtils.ColorUtils(0.59f, 0.69f, 1.0000002f);
        float fExp = (1.0f - (((float) Math.exp(((-fIsEnabledMessageCompanion) - 42.0f) / 92.0f)) * 0.2777778f)) * 1.0f;
        double d = fExp;
        if (d > 1.0d) {
            fExp = 1.0f;
        } else if (d < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f6) * fExp) + 1.0f) - fExp, (((100.0f / f7) * fExp) + 1.0f) - fExp, (((100.0f / f8) * fExp) + 1.0f) - fExp};
        float f9 = 1.0f / ((5.0f * fIsEnabledMessageCompanion) + 1.0f);
        float f10 = f9 * f9 * f9 * f9;
        float f11 = 1.0f - f10;
        float fCbrt = (0.1f * f11 * f11 * ((float) Math.cbrt(((double) fIsEnabledMessageCompanion) * 5.0d))) + (f10 * fIsEnabledMessageCompanion);
        float fIsEnabledMessageCompanion2 = CamUtils.IsEnabledMessageCompanion(50.0f) / fArr[1];
        double d2 = fIsEnabledMessageCompanion2;
        float fSqrt = (float) Math.sqrt(d2);
        float fPow = 0.725f / ((float) Math.pow(d2, 0.2d));
        float fPow2 = (float) Math.pow(((double) ((fArr6[0] * fCbrt) * f6)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) ((fArr6[1] * fCbrt) * f7)) / 100.0d, 0.42d);
        float fPow4 = (float) Math.pow(((double) ((fArr6[2] * fCbrt) * f8)) / 100.0d, 0.42d);
        float[] fArr7 = {fPow2, fPow3, fPow4};
        float f12 = fArr7[0];
        float f13 = (f12 * 400.0f) / (f12 + 27.13f);
        float f14 = fArr7[1];
        IsEnabledMessage = new ViewingConditions(fIsEnabledMessageCompanion2, ((f13 * 2.0f) + ((f14 * 400.0f) / (f14 + 27.13f)) + (((400.0f * fPow4) / (fPow4 + 27.13f)) * 0.05f)) * fPow, fPow, fPow, fColorUtils, 1.0f, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt + 1.48f);
    }

    private ViewingConditions(float f, float f2, float f3, float f4, float f5, float f6, float[] fArr, float f7, float f8, float f9) {
        this.ToggleMessageCompanion = f;
        this.ColorUtilsCompanion = f2;
        this.WakelockPlusApi = f3;
        this.ToggleMessage = f4;
        this.IsEnabledMessageCompanion = f5;
        this.Messages_gKt = fArr;
        this.ColorUtils = f7;
        this.FlutterError = f8;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = f9;
    }
}
