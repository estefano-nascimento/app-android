package androidx.camera.core;

/* JADX INFO: loaded from: classes2.dex */
public class ImageCaptureException extends Exception {
    private final int ColorUtilsCompanion;

    public ImageCaptureException(int i, String str, Throwable th) {
        super(str, th);
        this.ColorUtilsCompanion = i;
    }
}
