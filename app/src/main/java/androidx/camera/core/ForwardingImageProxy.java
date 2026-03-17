package androidx.camera.core;

import android.graphics.Rect;
import androidx.camera.core.ImageProxy;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
abstract class ForwardingImageProxy implements ImageProxy {
    final Set<OnImageCloseListener> FlutterError = new HashSet();
    protected final ImageProxy IsEnabledMessageCompanion;

    interface OnImageCloseListener {
        void ColorUtilsCompanion(ImageProxy imageProxy);
    }

    protected ForwardingImageProxy(ImageProxy imageProxy) {
        this.IsEnabledMessageCompanion = imageProxy;
    }

    @Override // androidx.camera.core.ImageProxy, java.lang.AutoCloseable
    public void close() {
        HashSet hashSet;
        synchronized (this) {
            this.IsEnabledMessageCompanion.close();
        }
        synchronized (this) {
            hashSet = new HashSet(this.FlutterError);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((OnImageCloseListener) it.next()).ColorUtilsCompanion(this);
        }
    }

    @Override // androidx.camera.core.ImageProxy
    public Rect ColorUtils() {
        Rect rectColorUtils;
        synchronized (this) {
            rectColorUtils = this.IsEnabledMessageCompanion.ColorUtils();
        }
        return rectColorUtils;
    }

    @Override // androidx.camera.core.ImageProxy
    public void ColorUtils(Rect rect) {
        synchronized (this) {
            this.IsEnabledMessageCompanion.ColorUtils(rect);
        }
    }

    @Override // androidx.camera.core.ImageProxy
    public final int ColorUtilsCompanion() {
        int iColorUtilsCompanion;
        synchronized (this) {
            iColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        }
        return iColorUtilsCompanion;
    }

    @Override // androidx.camera.core.ImageProxy
    public int IsEnabledMessageCompanion() {
        int iIsEnabledMessageCompanion;
        synchronized (this) {
            iIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        }
        return iIsEnabledMessageCompanion;
    }

    @Override // androidx.camera.core.ImageProxy
    public int ToggleMessage() {
        int iToggleMessage;
        synchronized (this) {
            iToggleMessage = this.IsEnabledMessageCompanion.ToggleMessage();
        }
        return iToggleMessage;
    }

    @Override // androidx.camera.core.ImageProxy
    public ImageProxy.PlaneProxy[] FlutterError() {
        ImageProxy.PlaneProxy[] planeProxyArrFlutterError;
        synchronized (this) {
            planeProxyArrFlutterError = this.IsEnabledMessageCompanion.FlutterError();
        }
        return planeProxyArrFlutterError;
    }

    @Override // androidx.camera.core.ImageProxy
    public ImageInfo IsEnabledMessage() {
        ImageInfo imageInfoIsEnabledMessage;
        synchronized (this) {
            imageInfoIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage();
        }
        return imageInfoIsEnabledMessage;
    }
}
