package androidx.camera.core;

import android.media.Image;
import android.media.ImageReader;
import android.view.Surface;
import androidx.camera.core.impl.ImageReaderProxy;
import androidx.camera.core.impl.utils.MainThreadAsyncHandler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class AndroidImageReaderProxy implements ImageReaderProxy {
    private final ImageReader ColorUtilsCompanion;

    AndroidImageReaderProxy(ImageReader imageReader) {
        this.ColorUtilsCompanion = imageReader;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final ImageProxy IsEnabledMessage() {
        Image imageAcquireLatestImage;
        synchronized (this) {
            try {
                imageAcquireLatestImage = this.ColorUtilsCompanion.acquireLatestImage();
            } catch (RuntimeException e) {
                if (!"ImageReaderContext is not initialized".equals(e.getMessage())) {
                    throw e;
                }
                imageAcquireLatestImage = null;
            }
            if (imageAcquireLatestImage == null) {
                return null;
            }
            return new AndroidImageProxy(imageAcquireLatestImage);
        }
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final ImageProxy ColorUtilsCompanion() {
        Image imageAcquireNextImage;
        synchronized (this) {
            try {
                imageAcquireNextImage = this.ColorUtilsCompanion.acquireNextImage();
            } catch (RuntimeException e) {
                if (!"ImageReaderContext is not initialized".equals(e.getMessage())) {
                    throw e;
                }
                imageAcquireNextImage = null;
            }
            if (imageAcquireNextImage == null) {
                return null;
            }
            return new AndroidImageProxy(imageAcquireNextImage);
        }
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final void IsEnabledMessageCompanion() {
        synchronized (this) {
            this.ColorUtilsCompanion.close();
        }
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final int ColorUtils() {
        int height;
        synchronized (this) {
            height = this.ColorUtilsCompanion.getHeight();
        }
        return height;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final int WakelockPlusApi() {
        int width;
        synchronized (this) {
            width = this.ColorUtilsCompanion.getWidth();
        }
        return width;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final int WakelockPlusApiCompanion() {
        int maxImages;
        synchronized (this) {
            maxImages = this.ColorUtilsCompanion.getMaxImages();
        }
        return maxImages;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final Surface Messages_gKt() {
        Surface surface;
        synchronized (this) {
            surface = this.ColorUtilsCompanion.getSurface();
        }
        return surface;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final void IsEnabledMessage(final ImageReaderProxy.OnImageAvailableListener onImageAvailableListener, final Executor executor) {
        synchronized (this) {
            this.ColorUtilsCompanion.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: androidx.camera.core.AndroidImageReaderProxy$$ExternalSyntheticLambda1
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    final AndroidImageReaderProxy androidImageReaderProxy = this.ColorUtilsCompanion;
                    Executor executor2 = executor;
                    final ImageReaderProxy.OnImageAvailableListener onImageAvailableListener2 = onImageAvailableListener;
                    executor2.execute(new Runnable() { // from class: androidx.camera.core.AndroidImageReaderProxy$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            onImageAvailableListener2.ColorUtilsCompanion(androidImageReaderProxy);
                        }
                    });
                }
            }, MainThreadAsyncHandler.ColorUtils());
        }
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final void FlutterError() {
        synchronized (this) {
            this.ColorUtilsCompanion.setOnImageAvailableListener(null, null);
        }
    }
}
