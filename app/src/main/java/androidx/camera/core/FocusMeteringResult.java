package androidx.camera.core;

/* JADX INFO: loaded from: classes2.dex */
public final class FocusMeteringResult {
    public boolean FlutterError;

    public static FocusMeteringResult IsEnabledMessage() {
        return new FocusMeteringResult(false);
    }

    public static FocusMeteringResult FlutterError(boolean z) {
        return new FocusMeteringResult(z);
    }

    private FocusMeteringResult(boolean z) {
        this.FlutterError = z;
    }
}
