package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: loaded from: classes2.dex */
final class SettableImageProxy extends ForwardingImageProxy {
    private final ImageInfo ColorUtils;
    private Rect ColorUtilsCompanion;
    private final int IsEnabledMessage;
    private final int WakelockPlusApi;

    SettableImageProxy(ImageProxy imageProxy, ImageInfo imageInfo) {
        this(imageProxy, null, imageInfo);
    }

    SettableImageProxy(ImageProxy imageProxy, Size size, ImageInfo imageInfo) {
        super(imageProxy);
        if (size == null) {
            this.WakelockPlusApi = super.ToggleMessage();
            this.IsEnabledMessage = super.IsEnabledMessageCompanion();
        } else {
            this.WakelockPlusApi = size.getWidth();
            this.IsEnabledMessage = size.getHeight();
        }
        this.ColorUtils = imageInfo;
    }

    @Override // androidx.camera.core.ForwardingImageProxy, androidx.camera.core.ImageProxy
    public final Rect ColorUtils() {
        synchronized (this) {
            if (this.ColorUtilsCompanion == null) {
                return new Rect(0, 0, ToggleMessage(), IsEnabledMessageCompanion());
            }
            return new Rect(this.ColorUtilsCompanion);
        }
    }

    @Override // androidx.camera.core.ForwardingImageProxy, androidx.camera.core.ImageProxy
    public final void ColorUtils(Rect rect) {
        synchronized (this) {
            if (rect != null) {
                Rect rect2 = new Rect(rect);
                if (!rect2.intersect(0, 0, ToggleMessage(), IsEnabledMessageCompanion())) {
                    rect2.setEmpty();
                }
                rect = rect2;
                this.ColorUtilsCompanion = rect;
            } else {
                this.ColorUtilsCompanion = rect;
            }
        }
    }

    @Override // androidx.camera.core.ForwardingImageProxy, androidx.camera.core.ImageProxy
    public final int ToggleMessage() {
        int i;
        synchronized (this) {
            i = this.WakelockPlusApi;
        }
        return i;
    }

    @Override // androidx.camera.core.ForwardingImageProxy, androidx.camera.core.ImageProxy
    public final int IsEnabledMessageCompanion() {
        int i;
        synchronized (this) {
            i = this.IsEnabledMessage;
        }
        return i;
    }

    @Override // androidx.camera.core.ForwardingImageProxy, androidx.camera.core.ImageProxy
    public final ImageInfo IsEnabledMessage() {
        return this.ColorUtils;
    }
}
