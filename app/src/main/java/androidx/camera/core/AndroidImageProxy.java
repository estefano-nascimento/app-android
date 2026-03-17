package androidx.camera.core;

import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.impl.TagBundle;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
final class AndroidImageProxy implements ImageProxy {
    private final Image ColorUtilsCompanion;
    private final ImageInfo FlutterError;
    private final PlaneProxy[] IsEnabledMessage;

    AndroidImageProxy(Image image) {
        this.ColorUtilsCompanion = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.IsEnabledMessage = new PlaneProxy[planes.length];
            for (int i = 0; i < planes.length; i++) {
                this.IsEnabledMessage[i] = new PlaneProxy(planes[i]);
            }
        } else {
            this.IsEnabledMessage = new PlaneProxy[0];
        }
        this.FlutterError = ImmutableImageInfo.FlutterError(TagBundle.IsEnabledMessageCompanion(), image.getTimestamp(), 0);
    }

    @Override // androidx.camera.core.ImageProxy, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            this.ColorUtilsCompanion.close();
        }
    }

    @Override // androidx.camera.core.ImageProxy
    public final Rect ColorUtils() {
        Rect cropRect;
        synchronized (this) {
            cropRect = this.ColorUtilsCompanion.getCropRect();
        }
        return cropRect;
    }

    @Override // androidx.camera.core.ImageProxy
    public final void ColorUtils(Rect rect) {
        synchronized (this) {
            this.ColorUtilsCompanion.setCropRect(rect);
        }
    }

    @Override // androidx.camera.core.ImageProxy
    public final int ColorUtilsCompanion() {
        int format;
        synchronized (this) {
            format = this.ColorUtilsCompanion.getFormat();
        }
        return format;
    }

    @Override // androidx.camera.core.ImageProxy
    public final int IsEnabledMessageCompanion() {
        int height;
        synchronized (this) {
            height = this.ColorUtilsCompanion.getHeight();
        }
        return height;
    }

    @Override // androidx.camera.core.ImageProxy
    public final int ToggleMessage() {
        int width;
        synchronized (this) {
            width = this.ColorUtilsCompanion.getWidth();
        }
        return width;
    }

    @Override // androidx.camera.core.ImageProxy
    public final ImageProxy.PlaneProxy[] FlutterError() {
        PlaneProxy[] planeProxyArr;
        synchronized (this) {
            planeProxyArr = this.IsEnabledMessage;
        }
        return planeProxyArr;
    }

    static final class PlaneProxy implements ImageProxy.PlaneProxy {
        private final Image.Plane FlutterError;

        PlaneProxy(Image.Plane plane) {
            this.FlutterError = plane;
        }

        @Override // androidx.camera.core.ImageProxy.PlaneProxy
        public final int FlutterError() {
            int rowStride;
            synchronized (this) {
                rowStride = this.FlutterError.getRowStride();
            }
            return rowStride;
        }

        @Override // androidx.camera.core.ImageProxy.PlaneProxy
        public final int ColorUtils() {
            int pixelStride;
            synchronized (this) {
                pixelStride = this.FlutterError.getPixelStride();
            }
            return pixelStride;
        }

        @Override // androidx.camera.core.ImageProxy.PlaneProxy
        public final ByteBuffer IsEnabledMessage() {
            ByteBuffer buffer;
            synchronized (this) {
                buffer = this.FlutterError.getBuffer();
            }
            return buffer;
        }
    }

    @Override // androidx.camera.core.ImageProxy
    public final ImageInfo IsEnabledMessage() {
        return this.FlutterError;
    }
}
