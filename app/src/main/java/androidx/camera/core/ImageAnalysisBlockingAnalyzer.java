package androidx.camera.core;

import androidx.camera.core.impl.ImageReaderProxy;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;

/* JADX INFO: loaded from: classes6.dex */
final class ImageAnalysisBlockingAnalyzer extends ImageAnalysisAbstractAnalyzer {
    @Override // androidx.camera.core.ImageAnalysisAbstractAnalyzer
    final void FlutterError() {
    }

    ImageAnalysisBlockingAnalyzer() {
    }

    @Override // androidx.camera.core.ImageAnalysisAbstractAnalyzer
    final ImageProxy FlutterError(ImageReaderProxy imageReaderProxy) {
        return imageReaderProxy.ColorUtilsCompanion();
    }

    @Override // androidx.camera.core.ImageAnalysisAbstractAnalyzer
    final void ColorUtilsCompanion(final ImageProxy imageProxy) {
        Futures.ColorUtils(FlutterError(imageProxy), new FutureCallback<Void>() { // from class: androidx.camera.core.ImageAnalysisBlockingAnalyzer.1
            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public final /* bridge */ /* synthetic */ void IsEnabledMessageCompanion(Void r1) {
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public final void FlutterError(Throwable th) {
                imageProxy.close();
            }
        }, CameraXExecutors.FlutterError());
    }
}
