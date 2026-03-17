package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.ForwardingImageProxy;
import androidx.camera.core.impl.ImageReaderProxy;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
class SafeCloseImageReaderProxy implements ImageReaderProxy {
    final ImageReaderProxy ColorUtils;
    private final Surface ToggleMessageCompanion;
    final Object IsEnabledMessage = new Object();
    volatile int ColorUtilsCompanion = 0;
    volatile boolean IsEnabledMessageCompanion = false;
    private ForwardingImageProxy.OnImageCloseListener FlutterError = new ForwardingImageProxy.OnImageCloseListener() { // from class: androidx.camera.core.SafeCloseImageReaderProxy$$ExternalSyntheticLambda0
        @Override // androidx.camera.core.ForwardingImageProxy.OnImageCloseListener
        public final void ColorUtilsCompanion(ImageProxy imageProxy) {
            SafeCloseImageReaderProxy safeCloseImageReaderProxy = this.ColorUtilsCompanion;
            synchronized (safeCloseImageReaderProxy.IsEnabledMessage) {
                safeCloseImageReaderProxy.ColorUtilsCompanion--;
                if (safeCloseImageReaderProxy.IsEnabledMessageCompanion && safeCloseImageReaderProxy.ColorUtilsCompanion == 0) {
                    safeCloseImageReaderProxy.IsEnabledMessageCompanion();
                }
            }
        }
    };

    SafeCloseImageReaderProxy(ImageReaderProxy imageReaderProxy) {
        this.ColorUtils = imageReaderProxy;
        this.ToggleMessageCompanion = imageReaderProxy.Messages_gKt();
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final ImageProxy IsEnabledMessage() {
        ImageProxy imageProxyIsEnabledMessageCompanion;
        synchronized (this.IsEnabledMessage) {
            imageProxyIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils.IsEnabledMessage());
        }
        return imageProxyIsEnabledMessageCompanion;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final ImageProxy ColorUtilsCompanion() {
        ImageProxy imageProxyIsEnabledMessageCompanion;
        synchronized (this.IsEnabledMessage) {
            imageProxyIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils.ColorUtilsCompanion());
        }
        return imageProxyIsEnabledMessageCompanion;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final void IsEnabledMessageCompanion() {
        synchronized (this.IsEnabledMessage) {
            Surface surface = this.ToggleMessageCompanion;
            if (surface != null) {
                surface.release();
            }
            this.ColorUtils.IsEnabledMessageCompanion();
        }
    }

    private ImageProxy IsEnabledMessageCompanion(ImageProxy imageProxy) {
        synchronized (this.IsEnabledMessage) {
            if (imageProxy == null) {
                return null;
            }
            this.ColorUtilsCompanion++;
            SingleCloseImageProxy singleCloseImageProxy = new SingleCloseImageProxy(imageProxy);
            ForwardingImageProxy.OnImageCloseListener onImageCloseListener = this.FlutterError;
            synchronized (singleCloseImageProxy) {
                singleCloseImageProxy.FlutterError.add(onImageCloseListener);
            }
            return singleCloseImageProxy;
        }
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final int ColorUtils() {
        int iColorUtils;
        synchronized (this.IsEnabledMessage) {
            iColorUtils = this.ColorUtils.ColorUtils();
        }
        return iColorUtils;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final int WakelockPlusApi() {
        int iWakelockPlusApi;
        synchronized (this.IsEnabledMessage) {
            iWakelockPlusApi = this.ColorUtils.WakelockPlusApi();
        }
        return iWakelockPlusApi;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final int WakelockPlusApiCompanion() {
        int iWakelockPlusApiCompanion;
        synchronized (this.IsEnabledMessage) {
            iWakelockPlusApiCompanion = this.ColorUtils.WakelockPlusApiCompanion();
        }
        return iWakelockPlusApiCompanion;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final Surface Messages_gKt() {
        Surface surfaceMessages_gKt;
        synchronized (this.IsEnabledMessage) {
            surfaceMessages_gKt = this.ColorUtils.Messages_gKt();
        }
        return surfaceMessages_gKt;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final void IsEnabledMessage(final ImageReaderProxy.OnImageAvailableListener onImageAvailableListener, Executor executor) {
        synchronized (this.IsEnabledMessage) {
            this.ColorUtils.IsEnabledMessage(new ImageReaderProxy.OnImageAvailableListener() { // from class: androidx.camera.core.SafeCloseImageReaderProxy$$ExternalSyntheticLambda1
                @Override // androidx.camera.core.impl.ImageReaderProxy.OnImageAvailableListener
                public final void ColorUtilsCompanion(ImageReaderProxy imageReaderProxy) {
                    onImageAvailableListener.ColorUtilsCompanion(this.FlutterError);
                }
            }, executor);
        }
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final void FlutterError() {
        synchronized (this.IsEnabledMessage) {
            this.ColorUtils.FlutterError();
        }
    }
}
