package androidx.camera.core;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import androidx.camera.core.ForwardingImageProxy;
import androidx.camera.core.impl.CameraCaptureCallback;
import androidx.camera.core.impl.CameraCaptureResult;
import androidx.camera.core.impl.ImageReaderProxy;
import androidx.camera.core.internal.CameraCaptureResultImageInfo;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
class MetadataImageReader implements ImageReaderProxy, ForwardingImageProxy.OnImageCloseListener {
    boolean ColorUtils;
    final Object ColorUtilsCompanion;
    ImageReaderProxy.OnImageAvailableListener FlutterError;
    CameraCaptureCallback IsEnabledMessage;
    Executor IsEnabledMessageCompanion;
    private int Messages_gKt;
    final LongSparseArray<ImageProxy> ToggleMessage;
    private final ImageReaderProxy ToggleMessageCompanion;
    private final List<ImageProxy> WakelockPlusApi;
    final LongSparseArray<ImageInfo> WakelockPlusApiCompanion;
    private final List<ImageProxy> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private ImageReaderProxy.OnImageAvailableListener WakelockPlusApiCompanionExternalSyntheticLambda1;

    private MetadataImageReader(ImageReaderProxy imageReaderProxy) {
        this.ColorUtilsCompanion = new Object();
        this.IsEnabledMessage = new CameraCaptureCallback() { // from class: androidx.camera.core.MetadataImageReader.1
            @Override // androidx.camera.core.impl.CameraCaptureCallback
            public final void IsEnabledMessageCompanion(CameraCaptureResult cameraCaptureResult) {
                super.IsEnabledMessageCompanion(cameraCaptureResult);
                MetadataImageReader metadataImageReader = MetadataImageReader.this;
                synchronized (metadataImageReader.ColorUtilsCompanion) {
                    if (metadataImageReader.ColorUtils) {
                        return;
                    }
                    metadataImageReader.WakelockPlusApiCompanion.put(cameraCaptureResult.ToggleMessageCompanion(), new CameraCaptureResultImageInfo(cameraCaptureResult));
                    metadataImageReader.ToggleMessage();
                }
            }
        };
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new ImageReaderProxy.OnImageAvailableListener() { // from class: androidx.camera.core.MetadataImageReader$$ExternalSyntheticLambda1
            @Override // androidx.camera.core.impl.ImageReaderProxy.OnImageAvailableListener
            public final void ColorUtilsCompanion(ImageReaderProxy imageReaderProxy2) {
                ImageProxy imageProxyColorUtilsCompanion;
                MetadataImageReader metadataImageReader = this.ColorUtils;
                synchronized (metadataImageReader.ColorUtilsCompanion) {
                    if (metadataImageReader.ColorUtils) {
                        return;
                    }
                    int i = 0;
                    do {
                        try {
                            imageProxyColorUtilsCompanion = imageReaderProxy2.ColorUtilsCompanion();
                            if (imageProxyColorUtilsCompanion != null) {
                                i++;
                                metadataImageReader.ToggleMessage.put(imageProxyColorUtilsCompanion.IsEnabledMessage().FlutterError(), imageProxyColorUtilsCompanion);
                                metadataImageReader.ToggleMessage();
                            }
                        } catch (IllegalStateException unused) {
                            Logger.IsEnabledMessageCompanion("MetadataImageReader");
                            imageProxyColorUtilsCompanion = null;
                        }
                        if (imageProxyColorUtilsCompanion == null) {
                            break;
                        }
                    } while (i < imageReaderProxy2.WakelockPlusApiCompanion());
                }
            }
        };
        this.ColorUtils = false;
        this.WakelockPlusApiCompanion = new LongSparseArray<>();
        this.ToggleMessage = new LongSparseArray<>();
        this.WakelockPlusApi = new ArrayList();
        this.ToggleMessageCompanion = imageReaderProxy;
        this.Messages_gKt = 0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new ArrayList(WakelockPlusApiCompanion());
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final ImageProxy IsEnabledMessage() {
        synchronized (this.ColorUtilsCompanion) {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.isEmpty()) {
                return null;
            }
            if (this.Messages_gKt >= this.WakelockPlusApiCompanionExternalSyntheticLambda0.size()) {
                throw new IllegalStateException("Maximum image number reached.");
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.WakelockPlusApiCompanionExternalSyntheticLambda0.size() - 1; i++) {
                if (!this.WakelockPlusApi.contains(this.WakelockPlusApiCompanionExternalSyntheticLambda0.get(i))) {
                    arrayList.add(this.WakelockPlusApiCompanionExternalSyntheticLambda0.get(i));
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ImageProxy) it.next()).close();
            }
            int size = this.WakelockPlusApiCompanionExternalSyntheticLambda0.size();
            List<ImageProxy> list = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            this.Messages_gKt = size;
            ImageProxy imageProxy = list.get(size - 1);
            this.WakelockPlusApi.add(imageProxy);
            return imageProxy;
        }
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final ImageProxy ColorUtilsCompanion() {
        synchronized (this.ColorUtilsCompanion) {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.isEmpty()) {
                return null;
            }
            if (this.Messages_gKt >= this.WakelockPlusApiCompanionExternalSyntheticLambda0.size()) {
                throw new IllegalStateException("Maximum image number reached.");
            }
            List<ImageProxy> list = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            int i = this.Messages_gKt;
            this.Messages_gKt = i + 1;
            ImageProxy imageProxy = list.get(i);
            this.WakelockPlusApi.add(imageProxy);
            return imageProxy;
        }
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final void IsEnabledMessageCompanion() {
        synchronized (this.ColorUtilsCompanion) {
            if (this.ColorUtils) {
                return;
            }
            Iterator it = new ArrayList(this.WakelockPlusApiCompanionExternalSyntheticLambda0).iterator();
            while (it.hasNext()) {
                ((ImageProxy) it.next()).close();
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.clear();
            this.ToggleMessageCompanion.IsEnabledMessageCompanion();
            this.ColorUtils = true;
        }
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final int ColorUtils() {
        int iColorUtils;
        synchronized (this.ColorUtilsCompanion) {
            iColorUtils = this.ToggleMessageCompanion.ColorUtils();
        }
        return iColorUtils;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final int WakelockPlusApi() {
        int iWakelockPlusApi;
        synchronized (this.ColorUtilsCompanion) {
            iWakelockPlusApi = this.ToggleMessageCompanion.WakelockPlusApi();
        }
        return iWakelockPlusApi;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final int WakelockPlusApiCompanion() {
        int iWakelockPlusApiCompanion;
        synchronized (this.ColorUtilsCompanion) {
            iWakelockPlusApiCompanion = this.ToggleMessageCompanion.WakelockPlusApiCompanion();
        }
        return iWakelockPlusApiCompanion;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final Surface Messages_gKt() {
        Surface surfaceMessages_gKt;
        synchronized (this.ColorUtilsCompanion) {
            surfaceMessages_gKt = this.ToggleMessageCompanion.Messages_gKt();
        }
        return surfaceMessages_gKt;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final void IsEnabledMessage(ImageReaderProxy.OnImageAvailableListener onImageAvailableListener, Executor executor) {
        synchronized (this.ColorUtilsCompanion) {
            this.FlutterError = (ImageReaderProxy.OnImageAvailableListener) Preconditions.IsEnabledMessage(onImageAvailableListener);
            this.IsEnabledMessageCompanion = (Executor) Preconditions.IsEnabledMessage(executor);
            this.ToggleMessageCompanion.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1, executor);
        }
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final void FlutterError() {
        synchronized (this.ColorUtilsCompanion) {
            this.FlutterError = null;
            this.IsEnabledMessageCompanion = null;
        }
    }

    @Override // androidx.camera.core.ForwardingImageProxy.OnImageCloseListener
    public final void ColorUtilsCompanion(ImageProxy imageProxy) {
        synchronized (this.ColorUtilsCompanion) {
            synchronized (this.ColorUtilsCompanion) {
                int iIndexOf = this.WakelockPlusApiCompanionExternalSyntheticLambda0.indexOf(imageProxy);
                if (iIndexOf >= 0) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.remove(iIndexOf);
                    int i = this.Messages_gKt;
                    if (iIndexOf <= i) {
                        this.Messages_gKt = i - 1;
                    }
                }
                this.WakelockPlusApi.remove(imageProxy);
            }
        }
    }

    final void ToggleMessage() {
        final ImageReaderProxy.OnImageAvailableListener onImageAvailableListener;
        Executor executor;
        synchronized (this.ColorUtilsCompanion) {
            for (int size = this.WakelockPlusApiCompanion.size() - 1; size >= 0; size--) {
                ImageInfo imageInfoValueAt = this.WakelockPlusApiCompanion.valueAt(size);
                long jFlutterError = imageInfoValueAt.FlutterError();
                ImageProxy imageProxy = this.ToggleMessage.get(jFlutterError);
                if (imageProxy != null) {
                    this.ToggleMessage.remove(jFlutterError);
                    this.WakelockPlusApiCompanion.removeAt(size);
                    SettableImageProxy settableImageProxy = new SettableImageProxy(imageProxy, imageInfoValueAt);
                    synchronized (this.ColorUtilsCompanion) {
                        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.size() < WakelockPlusApiCompanion()) {
                            synchronized (settableImageProxy) {
                                settableImageProxy.FlutterError.add(this);
                            }
                            this.WakelockPlusApiCompanionExternalSyntheticLambda0.add(settableImageProxy);
                            onImageAvailableListener = this.FlutterError;
                            executor = this.IsEnabledMessageCompanion;
                        } else {
                            Logger.ColorUtilsCompanion();
                            settableImageProxy.close();
                            onImageAvailableListener = null;
                            executor = null;
                        }
                    }
                    if (onImageAvailableListener != null) {
                        if (executor != null) {
                            executor.execute(new Runnable() { // from class: androidx.camera.core.MetadataImageReader$$ExternalSyntheticLambda0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    onImageAvailableListener.ColorUtilsCompanion(this.IsEnabledMessage);
                                }
                            });
                        } else {
                            onImageAvailableListener.ColorUtilsCompanion(this);
                        }
                    }
                }
            }
            synchronized (this.ColorUtilsCompanion) {
                if (this.ToggleMessage.size() != 0 && this.WakelockPlusApiCompanion.size() != 0) {
                    Long lValueOf = Long.valueOf(this.ToggleMessage.keyAt(0));
                    Long lValueOf2 = Long.valueOf(this.WakelockPlusApiCompanion.keyAt(0));
                    Preconditions.ColorUtils(!lValueOf2.equals(lValueOf));
                    if (lValueOf2.longValue() > lValueOf.longValue()) {
                        for (int size2 = this.ToggleMessage.size() - 1; size2 >= 0; size2--) {
                            if (this.ToggleMessage.keyAt(size2) < lValueOf2.longValue()) {
                                this.ToggleMessage.valueAt(size2).close();
                                this.ToggleMessage.removeAt(size2);
                            }
                        }
                    } else {
                        for (int size3 = this.WakelockPlusApiCompanion.size() - 1; size3 >= 0; size3--) {
                            if (this.WakelockPlusApiCompanion.keyAt(size3) < lValueOf.longValue()) {
                                this.WakelockPlusApiCompanion.removeAt(size3);
                            }
                        }
                    }
                }
            }
        }
    }

    MetadataImageReader(int i, int i2, int i3, int i4) {
        this(new AndroidImageReaderProxy(ImageReader.newInstance(i, i2, i3, i4)));
    }
}
