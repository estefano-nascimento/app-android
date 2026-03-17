package androidx.camera.camera2.internal;

import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.Camera2CameraControlImpl;
import androidx.camera.core.CameraControl;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ExposureControl$$ExternalSyntheticLambda1 implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ int ColorUtils;
    public final /* synthetic */ ExposureControl IsEnabledMessage;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(final CallbackToFutureAdapter.Completer completer) {
        final ExposureControl exposureControl = this.IsEnabledMessage;
        final int i = this.ColorUtils;
        exposureControl.ColorUtilsCompanion.execute(new Runnable() { // from class: androidx.camera.camera2.internal.ExposureControl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ExposureControl exposureControl2 = exposureControl;
                final CallbackToFutureAdapter.Completer<Integer> completer2 = completer;
                final int i2 = i;
                if (!exposureControl2.FlutterError) {
                    ExposureStateImpl exposureStateImpl = exposureControl2.IsEnabledMessage;
                    synchronized (exposureStateImpl.IsEnabledMessageCompanion) {
                        exposureStateImpl.ColorUtils = 0;
                    }
                    completer2.FlutterError(new CameraControl.OperationCanceledException("Camera is not active."));
                    return;
                }
                exposureControl2.ColorUtilsCompanion();
                Preconditions.IsEnabledMessage(exposureControl2.WakelockPlusApiCompanion == null, "mRunningCompleter should be null when starting set a new exposure compensation value");
                Preconditions.IsEnabledMessage(exposureControl2.IsEnabledMessageCompanion == null, "mRunningCaptureResultListener should be null when starting set a new exposure compensation value");
                Camera2CameraControlImpl.CaptureResultListener captureResultListener = new Camera2CameraControlImpl.CaptureResultListener() { // from class: androidx.camera.camera2.internal.ExposureControl$$ExternalSyntheticLambda2
                    @Override // androidx.camera.camera2.internal.Camera2CameraControlImpl.CaptureResultListener
                    public final boolean FlutterError(TotalCaptureResult totalCaptureResult) {
                        return ExposureControl.IsEnabledMessage(i2, completer2, totalCaptureResult);
                    }
                };
                exposureControl2.IsEnabledMessageCompanion = captureResultListener;
                exposureControl2.WakelockPlusApiCompanion = completer2;
                exposureControl2.ColorUtils.WakelockPlusApiCompanion.IsEnabledMessageCompanion.add(captureResultListener);
                exposureControl2.ColorUtils.ToggleMessageCompanion();
            }
        });
        StringBuilder sb = new StringBuilder("setExposureCompensationIndex[");
        sb.append(i);
        sb.append("]");
        return sb.toString();
    }
}
