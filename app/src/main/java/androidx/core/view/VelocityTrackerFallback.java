package androidx.core.view;

/* JADX INFO: loaded from: classes2.dex */
class VelocityTrackerFallback {
    final float[] FlutterError = new float[20];
    final long[] ColorUtilsCompanion = new long[20];
    float IsEnabledMessageCompanion = 0.0f;
    int ColorUtils = 0;
    int IsEnabledMessage = 0;

    VelocityTrackerFallback() {
    }

    static float ColorUtils(float f) {
        return (f < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f) * 2.0f));
    }
}
