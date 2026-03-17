package androidx.camera.core;

import android.os.Looper;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageSaver;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ImageCapture$$ExternalSyntheticLambda14 implements Runnable {
    public final /* synthetic */ ImageCapture.OutputFileOptions ColorUtils;
    public final /* synthetic */ ImageCapture.OnImageSavedCallback ColorUtilsCompanion;
    public final /* synthetic */ Executor FlutterError;
    public final /* synthetic */ ImageCapture IsEnabledMessageCompanion;

    @Override // java.lang.Runnable
    public final void run() {
        ImageCapture imageCapture = this.IsEnabledMessageCompanion;
        ImageCapture.OutputFileOptions outputFileOptions = this.ColorUtils;
        Executor executor = this.FlutterError;
        ImageCapture.OnImageSavedCallback onImageSavedCallback = this.ColorUtilsCompanion;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            CameraXExecutors.ColorUtilsCompanion().execute(new ImageCapture$$ExternalSyntheticLambda14(imageCapture, outputFileOptions, executor, onImageSavedCallback));
        } else {
            imageCapture.IsEnabledMessageCompanion(CameraXExecutors.ColorUtilsCompanion(), new ImageCapture.OnImageCapturedCallback() { // from class: androidx.camera.core.ImageCapture.3
                final /* synthetic */ OutputFileOptions ColorUtils;
                final /* synthetic */ ImageSaver.OnImageSavedCallback ColorUtilsCompanion;
                final /* synthetic */ Executor FlutterError;
                final /* synthetic */ OnImageSavedCallback IsEnabledMessageCompanion;

                @Override // androidx.camera.core.ImageCapture.OnImageCapturedCallback
                public final void FlutterError(ImageCaptureException imageCaptureException) {
                }

                AnonymousClass3(OutputFileOptions outputFileOptions2, Executor executor2, ImageSaver.OnImageSavedCallback onImageSavedCallback2, OnImageSavedCallback onImageSavedCallback3) {
                    outputFileOptions = outputFileOptions2;
                    executor = executor2;
                    onImageSavedCallback = onImageSavedCallback2;
                    onImageSavedCallback = onImageSavedCallback3;
                }

                @Override // androidx.camera.core.ImageCapture.OnImageCapturedCallback
                public final void IsEnabledMessage(ImageProxy imageProxy) {
                    ImageCapture.this.FlutterError.execute(new ImageSaver(imageProxy, outputFileOptions, imageProxy.IsEnabledMessage().IsEnabledMessageCompanion(), executor, ImageCapture.this.ToggleMessageCompanion, onImageSavedCallback));
                }
            });
        }
    }

    private /* synthetic */ ImageCapture$$ExternalSyntheticLambda14(ImageCapture imageCapture, ImageCapture.OutputFileOptions outputFileOptions, Executor executor, ImageCapture.OnImageSavedCallback onImageSavedCallback) {
        this.IsEnabledMessageCompanion = imageCapture;
        this.ColorUtils = outputFileOptions;
        this.FlutterError = executor;
        this.ColorUtilsCompanion = onImageSavedCallback;
    }
}
