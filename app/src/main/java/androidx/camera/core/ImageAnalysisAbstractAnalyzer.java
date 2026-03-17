package androidx.camera.core;

import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.impl.ImageReaderProxy;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.os.OperationCanceledException;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
abstract class ImageAnalysisAbstractAnalyzer implements ImageReaderProxy.OnImageAvailableListener {
    private ImageAnalysis.Analyzer ColorUtils;
    private Executor FlutterError;
    volatile int IsEnabledMessage;
    private final Object ColorUtilsCompanion = new Object();
    protected boolean IsEnabledMessageCompanion = true;

    abstract void ColorUtilsCompanion(ImageProxy imageProxy);

    abstract ImageProxy FlutterError(ImageReaderProxy imageReaderProxy);

    abstract void FlutterError();

    ImageAnalysisAbstractAnalyzer() {
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy.OnImageAvailableListener
    public final void ColorUtilsCompanion(ImageReaderProxy imageReaderProxy) {
        try {
            ImageProxy imageProxyFlutterError = FlutterError(imageReaderProxy);
            if (imageProxyFlutterError != null) {
                ColorUtilsCompanion(imageProxyFlutterError);
            }
        } catch (IllegalStateException unused) {
            Logger.IsEnabledMessage("ImageAnalysisAnalyzer");
        }
    }

    final ListenableFuture<Void> FlutterError(final ImageProxy imageProxy) {
        final Executor executor;
        final ImageAnalysis.Analyzer analyzer;
        synchronized (this.ColorUtilsCompanion) {
            executor = this.FlutterError;
            analyzer = this.ColorUtils;
        }
        if (analyzer != null && executor != null) {
            return CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.ImageAnalysisAbstractAnalyzer$$ExternalSyntheticLambda0
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
                public final Object attachCompleter(final CallbackToFutureAdapter.Completer completer) {
                    final ImageAnalysisAbstractAnalyzer imageAnalysisAbstractAnalyzer = this.IsEnabledMessage;
                    Executor executor2 = executor;
                    final ImageProxy imageProxy2 = imageProxy;
                    final ImageAnalysis.Analyzer analyzer2 = analyzer;
                    executor2.execute(new Runnable() { // from class: androidx.camera.core.ImageAnalysisAbstractAnalyzer$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            imageAnalysisAbstractAnalyzer.ColorUtilsCompanion(imageProxy2, analyzer2, completer);
                        }
                    });
                    return "analyzeImage";
                }
            });
        }
        return Futures.ColorUtils(new OperationCanceledException("No analyzer or executor currently set."));
    }

    final /* synthetic */ void ColorUtilsCompanion(ImageProxy imageProxy, ImageAnalysis.Analyzer analyzer, CallbackToFutureAdapter.Completer completer) {
        if (!this.IsEnabledMessageCompanion) {
            completer.FlutterError((Throwable) new OperationCanceledException("ImageAnalysis is detached"));
        } else {
            analyzer.ColorUtils(new SettableImageProxy(imageProxy, ImmutableImageInfo.FlutterError(imageProxy.IsEnabledMessage().ColorUtils(), imageProxy.IsEnabledMessage().FlutterError(), this.IsEnabledMessage)));
            completer.FlutterError((Object) null);
        }
    }

    final void ColorUtilsCompanion() {
        this.IsEnabledMessageCompanion = false;
        FlutterError();
    }

    final void IsEnabledMessageCompanion() {
        this.IsEnabledMessageCompanion = true;
    }
}
