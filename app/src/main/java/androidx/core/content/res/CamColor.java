package androidx.core.content.res;

/* JADX INFO: loaded from: classes2.dex */
public class CamColor {
    private final float ColorUtils;
    private final float ColorUtilsCompanion;
    final float FlutterError;
    final float IsEnabledMessage;
    private final float IsEnabledMessageCompanion;
    private final float ToggleMessage;
    private final float ToggleMessageCompanion;
    private final float WakelockPlusApi;
    private final float WakelockPlusApiCompanion;

    private CamColor(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.FlutterError = f;
        this.IsEnabledMessage = f2;
        this.IsEnabledMessageCompanion = f3;
        this.WakelockPlusApi = f4;
        this.ToggleMessage = f5;
        this.WakelockPlusApiCompanion = f6;
        this.ToggleMessageCompanion = f7;
        this.ColorUtilsCompanion = f8;
        this.ColorUtils = f9;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int ColorUtilsCompanion(float r21, float r22, float r23) {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.CamColor.ColorUtilsCompanion(float, float, float):int");
    }

    static CamColor IsEnabledMessage(int i) {
        float[] fArr = new float[3];
        ViewingConditions viewingConditions = ViewingConditions.IsEnabledMessage;
        CamUtils.ColorUtils(i, fArr);
        float[][] fArr2 = CamUtils.ColorUtilsCompanion;
        float f = fArr[0];
        float[] fArr3 = fArr2[0];
        float f2 = fArr3[0];
        float f3 = fArr[1];
        float f4 = fArr3[1];
        float f5 = fArr[2];
        float f6 = fArr3[2];
        float[] fArr4 = fArr2[1];
        float f7 = fArr4[0];
        float f8 = fArr4[1];
        float f9 = fArr4[2];
        float[] fArr5 = fArr2[2];
        float f10 = fArr5[0];
        float f11 = fArr5[1];
        float f12 = fArr5[2];
        float f13 = viewingConditions.Messages_gKt[0] * ((f2 * f) + (f4 * f3) + (f6 * f5));
        float f14 = viewingConditions.Messages_gKt[1] * ((f7 * f) + (f8 * f3) + (f9 * f5));
        float f15 = viewingConditions.Messages_gKt[2] * ((f * f10) + (f3 * f11) + (f5 * f12));
        float fPow = (float) Math.pow(((double) (viewingConditions.ColorUtils * Math.abs(f13))) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (viewingConditions.ColorUtils * Math.abs(f14))) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (viewingConditions.ColorUtils * Math.abs(f15))) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f13) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f14) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f15) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d = fSignum3;
        float f16 = ((float) (((((double) fSignum) * 11.0d) + (((double) fSignum2) * (-12.0d))) + d)) / 11.0f;
        float f17 = ((float) (((double) (fSignum + fSignum2)) - (d * 2.0d))) / 9.0f;
        float f18 = fSignum2 * 20.0f;
        float f19 = (((fSignum * 20.0f) + f18) + (21.0f * fSignum3)) / 20.0f;
        float f20 = (((fSignum * 40.0f) + f18) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f17, f16)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f21 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f20 * viewingConditions.WakelockPlusApi) / viewingConditions.ColorUtilsCompanion, viewingConditions.IsEnabledMessageCompanion * viewingConditions.WakelockPlusApiCompanionExternalSyntheticLambda0)) * 100.0f;
        float f22 = 4.0f / viewingConditions.IsEnabledMessageCompanion;
        float fSqrt = (float) Math.sqrt(fPow4 / 100.0f);
        float f23 = viewingConditions.ColorUtilsCompanion;
        float f24 = viewingConditions.FlutterError;
        float fSqrt2 = ((float) Math.sqrt(((double) fPow4) / 100.0d)) * ((float) Math.pow(1.64d - Math.pow(0.29d, viewingConditions.ToggleMessageCompanion), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * viewingConditions.WakelockPlusApiCompanion) * viewingConditions.ToggleMessage) * ((float) Math.sqrt((f16 * f16) + (f17 * f17)))) / (f19 + 0.305f), 0.9d));
        float f25 = viewingConditions.FlutterError * fSqrt2;
        float fSqrt3 = (float) Math.sqrt((r5 * viewingConditions.IsEnabledMessageCompanion) / (viewingConditions.ColorUtilsCompanion + 4.0f));
        float f26 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * f25) + 1.0f)) * 43.85965f;
        double d2 = f21;
        float fCos = (float) Math.cos(d2);
        float fSin = (float) Math.sin(d2);
        fArr[0] = fAtan2;
        fArr[1] = fSqrt2;
        return new CamColor(fArr[0], fArr[1], fPow4, f22 * fSqrt * (f23 + 4.0f) * f24, f25, fSqrt3 * 50.0f, f26, fCos * fLog, fLog * fSin);
    }

    private static CamColor ColorUtils(float f, float f2, float f3, ViewingConditions viewingConditions) {
        float f4 = 4.0f / viewingConditions.IsEnabledMessageCompanion;
        float fSqrt = (float) Math.sqrt(((double) f) / 100.0d);
        float f5 = viewingConditions.ColorUtilsCompanion;
        float f6 = viewingConditions.FlutterError;
        float f7 = viewingConditions.FlutterError * f2;
        float fSqrt2 = (float) Math.sqrt(((f2 / ((float) Math.sqrt(r4))) * viewingConditions.IsEnabledMessageCompanion) / (viewingConditions.ColorUtilsCompanion + 4.0f));
        float f8 = (1.7f * f) / ((0.007f * f) + 1.0f);
        float fLog = ((float) Math.log((((double) f7) * 0.0228d) + 1.0d)) * 43.85965f;
        double d = (3.1415927f * f3) / 180.0f;
        return new CamColor(f3, f2, f, f4 * fSqrt * (f5 + 4.0f) * f6, f7, fSqrt2 * 50.0f, f8, fLog * ((float) Math.cos(d)), ((float) Math.sin(d)) * fLog);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int ColorUtils(androidx.core.content.res.ViewingConditions r22) {
        /*
            Method dump skipped, instruction units count: 406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.CamColor.ColorUtils(androidx.core.content.res.ViewingConditions):int");
    }
}
