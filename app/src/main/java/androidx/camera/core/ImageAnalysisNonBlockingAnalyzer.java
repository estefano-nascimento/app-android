package androidx.camera.core;

import androidx.camera.core.ForwardingImageProxy;
import androidx.camera.core.impl.ImageReaderProxy;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
final class ImageAnalysisNonBlockingAnalyzer extends ImageAnalysisAbstractAnalyzer {
    private final Object ColorUtils;
    final Executor ColorUtilsCompanion;
    ImageProxy FlutterError;
    private CacheAnalyzingImageProxy WakelockPlusApi;

    @Override // androidx.camera.core.ImageAnalysisAbstractAnalyzer
    final ImageProxy FlutterError(ImageReaderProxy imageReaderProxy) {
        return imageReaderProxy.IsEnabledMessage();
    }

    @Override // androidx.camera.core.ImageAnalysisAbstractAnalyzer
    final void ColorUtilsCompanion(ImageProxy imageProxy) {
        synchronized (this.ColorUtils) {
            if (!this.IsEnabledMessageCompanion) {
                imageProxy.close();
                return;
            }
            if (this.WakelockPlusApi == null) {
                final CacheAnalyzingImageProxy cacheAnalyzingImageProxy = new CacheAnalyzingImageProxy(imageProxy, this);
                this.WakelockPlusApi = cacheAnalyzingImageProxy;
                Futures.ColorUtils(FlutterError(cacheAnalyzingImageProxy), new FutureCallback<Void>() { // from class: androidx.camera.core.ImageAnalysisNonBlockingAnalyzer.1
                    @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                    public final /* bridge */ /* synthetic */ void IsEnabledMessageCompanion(Void r1) {
                    }

                    @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                    public final void FlutterError(Throwable th) {
                        cacheAnalyzingImageProxy.close();
                    }
                }, CameraXExecutors.FlutterError());
            } else {
                if (imageProxy.IsEnabledMessage().FlutterError() <= this.WakelockPlusApi.IsEnabledMessage().FlutterError()) {
                    imageProxy.close();
                } else {
                    ImageProxy imageProxy2 = this.FlutterError;
                    if (imageProxy2 != null) {
                        imageProxy2.close();
                    }
                    this.FlutterError = imageProxy;
                }
            }
        }
    }

    @Override // androidx.camera.core.ImageAnalysisAbstractAnalyzer
    final void FlutterError() {
        synchronized (this.ColorUtils) {
            ImageProxy imageProxy = this.FlutterError;
            if (imageProxy != null) {
                imageProxy.close();
                this.FlutterError = null;
            }
        }
    }

    final void IsEnabledMessage() {
        synchronized (this.ColorUtils) {
            this.WakelockPlusApi = null;
            ImageProxy imageProxy = this.FlutterError;
            if (imageProxy != null) {
                this.FlutterError = null;
                ColorUtilsCompanion(imageProxy);
            }
        }
    }

    static class CacheAnalyzingImageProxy extends ForwardingImageProxy {
        final WeakReference<ImageAnalysisNonBlockingAnalyzer> IsEnabledMessage;

        CacheAnalyzingImageProxy(ImageProxy imageProxy, ImageAnalysisNonBlockingAnalyzer imageAnalysisNonBlockingAnalyzer) {
            super(imageProxy);
            this.IsEnabledMessage = new WeakReference<>(imageAnalysisNonBlockingAnalyzer);
            ForwardingImageProxy.OnImageCloseListener onImageCloseListener = new ForwardingImageProxy.OnImageCloseListener() { // from class: androidx.camera.core.ImageAnalysisNonBlockingAnalyzer$CacheAnalyzingImageProxy$$ExternalSyntheticLambda1
                @Override // androidx.camera.core.ForwardingImageProxy.OnImageCloseListener
                public final void ColorUtilsCompanion(ImageProxy imageProxy2) {
                    final ImageAnalysisNonBlockingAnalyzer imageAnalysisNonBlockingAnalyzer2 = this.ColorUtils.IsEnabledMessage.get();
                    if (imageAnalysisNonBlockingAnalyzer2 != null) {
                        Executor executor = imageAnalysisNonBlockingAnalyzer2.ColorUtilsCompanion;
                        Objects.requireNonNull(imageAnalysisNonBlockingAnalyzer2);
                        executor.execute(new Runnable() { // from class: androidx.camera.core.ImageAnalysisNonBlockingAnalyzer$CacheAnalyzingImageProxy$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                imageAnalysisNonBlockingAnalyzer2.IsEnabledMessage();
                            }
                        });
                    }
                }
            };
            synchronized (this) {
                this.FlutterError.add(onImageCloseListener);
            }
        }
    }
}
