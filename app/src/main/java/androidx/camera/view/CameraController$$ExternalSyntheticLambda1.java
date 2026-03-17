package androidx.camera.view;

import androidx.arch.core.util.Function;
import androidx.camera.lifecycle.ProcessCameraProvider;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class CameraController$$ExternalSyntheticLambda1 implements Function {
    public final /* synthetic */ CameraController FlutterError;

    @Override // androidx.arch.core.util.Function
    public final Object FlutterError(Object obj) {
        CameraController cameraController = this.FlutterError;
        cameraController.FlutterError = (ProcessCameraProvider) obj;
        cameraController.IsEnabledMessageCompanion();
        return null;
    }
}
