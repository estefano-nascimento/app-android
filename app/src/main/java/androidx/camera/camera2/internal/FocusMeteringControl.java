package androidx.camera.camera2.internal;

import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.util.Rational;
import androidx.camera.camera2.impl.Camera2ImplConfig;
import androidx.camera.camera2.internal.Camera2CameraControlImpl;
import androidx.camera.core.CameraControl;
import androidx.camera.core.FocusMeteringResult;
import androidx.camera.core.MeteringPoint;
import androidx.camera.core.impl.CameraCaptureCallback;
import androidx.camera.core.impl.CameraCaptureFailure;
import androidx.camera.core.impl.CameraCaptureResult;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.impl.OptionsBundle;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.Collections;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes6.dex */
class FocusMeteringControl {
    ScheduledFuture<?> FlutterError;
    final Camera2CameraControlImpl IsEnabledMessageCompanion;
    final Executor ToggleMessageCompanion;
    final ScheduledExecutorService _BOUNDARY;
    volatile boolean WakelockPlusApiCompanioncodec2 = false;
    boolean ArtificialStackFrames = false;
    Integer WakelockPlusApi = 0;
    long WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    boolean WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
    boolean WakelockPlusApiCodec = false;
    Camera2CameraControlImpl.CaptureResultListener ICustomTabsCallbackDefault = null;
    private Camera2CameraControlImpl.CaptureResultListener _CREATION = null;
    MeteringRectangle[] IsEnabledMessage = new MeteringRectangle[0];
    MeteringRectangle[] ColorUtilsCompanion = new MeteringRectangle[0];
    MeteringRectangle[] ColorUtils = new MeteringRectangle[0];
    MeteringRectangle[] WakelockPlusApiCompanion = new MeteringRectangle[0];
    MeteringRectangle[] Messages_gKt = new MeteringRectangle[0];
    MeteringRectangle[] ToggleMessage = new MeteringRectangle[0];
    CallbackToFutureAdapter.Completer<FocusMeteringResult> ICustomTabsCallback = null;
    CallbackToFutureAdapter.Completer<Void> CoroutineDebuggingKt = null;

    FocusMeteringControl(Camera2CameraControlImpl camera2CameraControlImpl, ScheduledExecutorService scheduledExecutorService, Executor executor) {
        this.IsEnabledMessageCompanion = camera2CameraControlImpl;
        this.ToggleMessageCompanion = executor;
        this._BOUNDARY = scheduledExecutorService;
    }

    static MeteringRectangle IsEnabledMessage(MeteringPoint meteringPoint, PointF pointF, Rect rect) {
        int iWidth = (int) (rect.left + (pointF.x * rect.width()));
        int iHeight = (int) (rect.top + (pointF.y * rect.height()));
        int iWidth2 = ((int) (meteringPoint.FlutterError * rect.width())) / 2;
        int iHeight2 = ((int) (meteringPoint.FlutterError * rect.height())) / 2;
        Rect rect2 = new Rect(iWidth - iWidth2, iHeight - iHeight2, iWidth + iWidth2, iHeight + iHeight2);
        rect2.left = Math.min(Math.max(rect2.left, rect.left), rect.right);
        rect2.right = Math.min(Math.max(rect2.right, rect.left), rect.right);
        rect2.top = Math.min(Math.max(rect2.top, rect.top), rect.bottom);
        rect2.bottom = Math.min(Math.max(rect2.bottom, rect.top), rect.bottom);
        return new MeteringRectangle(rect2, 1000);
    }

    final void ColorUtils(final CallbackToFutureAdapter.Completer<CameraCaptureResult> completer) {
        if (!this.WakelockPlusApiCompanioncodec2) {
            if (completer != null) {
                completer.FlutterError(new CameraControl.OperationCanceledException("Camera is not active."));
                return;
            }
            return;
        }
        CaptureConfig.Builder builder = new CaptureConfig.Builder();
        builder.FlutterError = 1;
        builder.ColorUtils = true;
        Camera2ImplConfig.Builder builder2 = new Camera2ImplConfig.Builder();
        builder2.ColorUtils.FlutterError(Camera2ImplConfig.ColorUtilsCompanion(CaptureRequest.CONTROL_AF_TRIGGER), 1);
        builder.IsEnabledMessageCompanion(new Camera2ImplConfig(OptionsBundle.ColorUtils(builder2.ColorUtils)));
        builder.IsEnabledMessageCompanion(new CameraCaptureCallback() { // from class: androidx.camera.camera2.internal.FocusMeteringControl.1
            @Override // androidx.camera.core.impl.CameraCaptureCallback
            public final void IsEnabledMessageCompanion(CameraCaptureResult cameraCaptureResult) {
                CallbackToFutureAdapter.Completer completer2 = completer;
                if (completer2 != null) {
                    completer2.FlutterError(cameraCaptureResult);
                }
            }

            @Override // androidx.camera.core.impl.CameraCaptureCallback
            public final void IsEnabledMessageCompanion(CameraCaptureFailure cameraCaptureFailure) {
                CallbackToFutureAdapter.Completer completer2 = completer;
                if (completer2 != null) {
                    completer2.FlutterError((Throwable) new CameraControlInternal.CameraControlException(cameraCaptureFailure));
                }
            }

            @Override // androidx.camera.core.impl.CameraCaptureCallback
            public final void IsEnabledMessage() {
                CallbackToFutureAdapter.Completer completer2 = completer;
                if (completer2 != null) {
                    completer2.FlutterError((Throwable) new CameraControl.OperationCanceledException("Camera is closed"));
                }
            }
        });
        Camera2CameraControlImpl camera2CameraControlImpl = this.IsEnabledMessageCompanion;
        camera2CameraControlImpl.FlutterError.FlutterError(Collections.singletonList(builder.FlutterError()));
    }

    final void IsEnabledMessage(boolean z, boolean z2) {
        if (this.WakelockPlusApiCompanioncodec2) {
            CaptureConfig.Builder builder = new CaptureConfig.Builder();
            builder.ColorUtils = true;
            builder.FlutterError = 1;
            Camera2ImplConfig.Builder builder2 = new Camera2ImplConfig.Builder();
            if (z) {
                builder2.ColorUtils.FlutterError(Camera2ImplConfig.ColorUtilsCompanion(CaptureRequest.CONTROL_AF_TRIGGER), 2);
            }
            if (z2) {
                builder2.ColorUtils.FlutterError(Camera2ImplConfig.ColorUtilsCompanion(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER), 2);
            }
            builder.IsEnabledMessageCompanion(new Camera2ImplConfig(OptionsBundle.ColorUtils(builder2.ColorUtils)));
            Camera2CameraControlImpl camera2CameraControlImpl = this.IsEnabledMessageCompanion;
            camera2CameraControlImpl.FlutterError.FlutterError(Collections.singletonList(builder.FlutterError()));
        }
    }

    final void ColorUtils(String str) {
        Camera2CameraControlImpl camera2CameraControlImpl = this.IsEnabledMessageCompanion;
        camera2CameraControlImpl.WakelockPlusApiCompanion.IsEnabledMessageCompanion.remove(this.ICustomTabsCallbackDefault);
        CallbackToFutureAdapter.Completer<FocusMeteringResult> completer = this.ICustomTabsCallback;
        if (completer != null) {
            completer.FlutterError(new CameraControl.OperationCanceledException(str));
            this.ICustomTabsCallback = null;
        }
    }

    final void IsEnabledMessage(String str) {
        Camera2CameraControlImpl camera2CameraControlImpl = this.IsEnabledMessageCompanion;
        camera2CameraControlImpl.WakelockPlusApiCompanion.IsEnabledMessageCompanion.remove(this._CREATION);
        CallbackToFutureAdapter.Completer<Void> completer = this.CoroutineDebuggingKt;
        if (completer != null) {
            completer.FlutterError(new CameraControl.OperationCanceledException(str));
            this.CoroutineDebuggingKt = null;
        }
    }

    final void ColorUtilsCompanion(CallbackToFutureAdapter.Completer<Void> completer) {
        IsEnabledMessage("Cancelled by another cancelFocusAndMetering()");
        ColorUtils("Cancelled by cancelFocusAndMetering()");
        this.CoroutineDebuggingKt = completer;
        ScheduledFuture<?> scheduledFuture = this.FlutterError;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.FlutterError = null;
        }
        if (this.CoroutineDebuggingKt != null) {
            final int iColorUtils = this.IsEnabledMessageCompanion.ColorUtils(4);
            Camera2CameraControlImpl.CaptureResultListener captureResultListener = new Camera2CameraControlImpl.CaptureResultListener() { // from class: androidx.camera.camera2.internal.FocusMeteringControl$$ExternalSyntheticLambda5
                @Override // androidx.camera.camera2.internal.Camera2CameraControlImpl.CaptureResultListener
                public final boolean FlutterError(TotalCaptureResult totalCaptureResult) {
                    FocusMeteringControl focusMeteringControl = this.ColorUtilsCompanion;
                    int i = iColorUtils;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE);
                    CaptureRequest request = totalCaptureResult.getRequest();
                    MeteringRectangle[] meteringRectangleArr = (MeteringRectangle[]) request.get(CaptureRequest.CONTROL_AF_REGIONS);
                    MeteringRectangle[] meteringRectangleArr2 = (MeteringRectangle[]) request.get(CaptureRequest.CONTROL_AE_REGIONS);
                    MeteringRectangle[] meteringRectangleArr3 = (MeteringRectangle[]) request.get(CaptureRequest.CONTROL_AWB_REGIONS);
                    if (num.intValue() != i || !FocusMeteringControl.ColorUtils(meteringRectangleArr, focusMeteringControl.WakelockPlusApiCompanion) || !FocusMeteringControl.ColorUtils(meteringRectangleArr2, focusMeteringControl.Messages_gKt) || !FocusMeteringControl.ColorUtils(meteringRectangleArr3, focusMeteringControl.ToggleMessage)) {
                        return false;
                    }
                    CallbackToFutureAdapter.Completer<Void> completer2 = focusMeteringControl.CoroutineDebuggingKt;
                    if (completer2 == null) {
                        return true;
                    }
                    completer2.FlutterError((Void) null);
                    focusMeteringControl.CoroutineDebuggingKt = null;
                    return true;
                }
            };
            this._CREATION = captureResultListener;
            this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.IsEnabledMessageCompanion.add(captureResultListener);
        }
        if (this.IsEnabledMessage.length > 0) {
            IsEnabledMessage(true, false);
        }
        this.IsEnabledMessage = new MeteringRectangle[0];
        this.ColorUtilsCompanion = new MeteringRectangle[0];
        this.ColorUtils = new MeteringRectangle[0];
        this.ArtificialStackFrames = false;
        this.IsEnabledMessageCompanion.ToggleMessageCompanion();
    }

    static PointF IsEnabledMessageCompanion(MeteringPoint meteringPoint, Rational rational, Rational rational2) {
        if (meteringPoint.IsEnabledMessage != null) {
            rational2 = meteringPoint.IsEnabledMessage;
        }
        PointF pointF = new PointF(meteringPoint.ColorUtilsCompanion, meteringPoint.IsEnabledMessageCompanion);
        if (!rational2.equals(rational)) {
            if (rational2.compareTo(rational) > 0) {
                float fDoubleValue = (float) (rational2.doubleValue() / rational.doubleValue());
                pointF.y = (((float) ((((double) fDoubleValue) - 1.0d) / 2.0d)) + pointF.y) * (1.0f / fDoubleValue);
            } else {
                float fDoubleValue2 = (float) (rational.doubleValue() / rational2.doubleValue());
                pointF.x = (((float) ((((double) fDoubleValue2) - 1.0d) / 2.0d)) + pointF.x) * (1.0f / fDoubleValue2);
            }
        }
        return pointF;
    }

    static boolean ColorUtils(MeteringRectangle[] meteringRectangleArr, MeteringRectangle[] meteringRectangleArr2) {
        if ((meteringRectangleArr == null || meteringRectangleArr.length == 0) && (meteringRectangleArr2 == null || meteringRectangleArr2.length == 0)) {
            return true;
        }
        if ((meteringRectangleArr == null ? 0 : meteringRectangleArr.length) != (meteringRectangleArr2 == null ? 0 : meteringRectangleArr2.length)) {
            return false;
        }
        if (meteringRectangleArr != null && meteringRectangleArr2 != null) {
            for (int i = 0; i < meteringRectangleArr.length; i++) {
                if (!meteringRectangleArr[i].equals(meteringRectangleArr2[i])) {
                    return false;
                }
            }
        }
        return true;
    }

    static boolean IsEnabledMessage(MeteringPoint meteringPoint) {
        return meteringPoint.ColorUtilsCompanion >= 0.0f && meteringPoint.ColorUtilsCompanion <= 1.0f && meteringPoint.IsEnabledMessageCompanion >= 0.0f && meteringPoint.IsEnabledMessageCompanion <= 1.0f;
    }
}
