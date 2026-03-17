package androidx.camera.camera2.interop;

import androidx.concurrent.futures.CallbackToFutureAdapter;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class Camera2CameraControl$$ExternalSyntheticLambda5 implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ Camera2CameraControl FlutterError;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(final CallbackToFutureAdapter.Completer completer) {
        final Camera2CameraControl camera2CameraControl = this.FlutterError;
        camera2CameraControl.IsEnabledMessage.execute(new Runnable() { // from class: androidx.camera.camera2.interop.Camera2CameraControl$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                camera2CameraControl.ColorUtilsCompanion(completer);
            }
        });
        return "setCaptureRequestOptions";
    }
}
