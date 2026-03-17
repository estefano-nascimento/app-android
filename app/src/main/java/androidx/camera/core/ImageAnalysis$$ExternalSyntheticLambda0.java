package androidx.camera.core;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ImageAnalysis$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ SafeCloseImageReaderProxy IsEnabledMessageCompanion;

    @Override // java.lang.Runnable
    public final void run() {
        SafeCloseImageReaderProxy safeCloseImageReaderProxy = this.IsEnabledMessageCompanion;
        synchronized (safeCloseImageReaderProxy.IsEnabledMessage) {
            safeCloseImageReaderProxy.IsEnabledMessageCompanion = true;
            safeCloseImageReaderProxy.ColorUtils.FlutterError();
            if (safeCloseImageReaderProxy.ColorUtilsCompanion == 0) {
                safeCloseImageReaderProxy.IsEnabledMessageCompanion();
            }
        }
    }
}
