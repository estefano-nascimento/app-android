package androidx.camera.core;

/* JADX INFO: loaded from: classes2.dex */
final class SingleCloseImageProxy extends ForwardingImageProxy {
    private boolean IsEnabledMessage;

    SingleCloseImageProxy(ImageProxy imageProxy) {
        super(imageProxy);
        this.IsEnabledMessage = false;
    }

    @Override // androidx.camera.core.ForwardingImageProxy, androidx.camera.core.ImageProxy, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            if (!this.IsEnabledMessage) {
                this.IsEnabledMessage = true;
                super.close();
            }
        }
    }
}
