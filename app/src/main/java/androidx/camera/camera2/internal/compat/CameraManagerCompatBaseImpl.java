package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.CameraDeviceCompat;
import androidx.camera.camera2.internal.compat.CameraManagerCompat;
import androidx.core.util.Preconditions;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
class CameraManagerCompatBaseImpl implements CameraManagerCompat.CameraManagerCompatImpl {
    final Object ColorUtils;
    final CameraManager FlutterError;

    CameraManagerCompatBaseImpl(Context context, Object obj) {
        this.FlutterError = (CameraManager) context.getSystemService("camera");
        this.ColorUtils = obj;
    }

    static CameraManagerCompatBaseImpl IsEnabledMessage(Context context, Handler handler) {
        return new CameraManagerCompatBaseImpl(context, new CameraManagerCompatParamsApi21(handler));
    }

    @Override // androidx.camera.camera2.internal.compat.CameraManagerCompat.CameraManagerCompatImpl
    public String[] FlutterError() throws CameraAccessExceptionCompat {
        try {
            return this.FlutterError.getCameraIdList();
        } catch (CameraAccessException e) {
            throw CameraAccessExceptionCompat.FlutterError(e);
        }
    }

    @Override // androidx.camera.camera2.internal.compat.CameraManagerCompat.CameraManagerCompatImpl
    public void IsEnabledMessage(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        CameraManagerCompat.AvailabilityCallbackExecutorWrapper availabilityCallbackExecutorWrapper;
        if (executor == null) {
            throw new IllegalArgumentException("executor was null");
        }
        CameraManagerCompatParamsApi21 cameraManagerCompatParamsApi21 = (CameraManagerCompatParamsApi21) this.ColorUtils;
        if (availabilityCallback != null) {
            synchronized (cameraManagerCompatParamsApi21.IsEnabledMessage) {
                availabilityCallbackExecutorWrapper = cameraManagerCompatParamsApi21.IsEnabledMessage.get(availabilityCallback);
                if (availabilityCallbackExecutorWrapper == null) {
                    availabilityCallbackExecutorWrapper = new CameraManagerCompat.AvailabilityCallbackExecutorWrapper(executor, availabilityCallback);
                    cameraManagerCompatParamsApi21.IsEnabledMessage.put(availabilityCallback, availabilityCallbackExecutorWrapper);
                }
            }
        } else {
            availabilityCallbackExecutorWrapper = null;
        }
        this.FlutterError.registerAvailabilityCallback(availabilityCallbackExecutorWrapper, cameraManagerCompatParamsApi21.ColorUtilsCompanion);
    }

    @Override // androidx.camera.camera2.internal.compat.CameraManagerCompat.CameraManagerCompatImpl
    public void FlutterError(CameraManager.AvailabilityCallback availabilityCallback) {
        CameraManagerCompat.AvailabilityCallbackExecutorWrapper availabilityCallbackExecutorWrapperRemove;
        if (availabilityCallback != null) {
            CameraManagerCompatParamsApi21 cameraManagerCompatParamsApi21 = (CameraManagerCompatParamsApi21) this.ColorUtils;
            synchronized (cameraManagerCompatParamsApi21.IsEnabledMessage) {
                availabilityCallbackExecutorWrapperRemove = cameraManagerCompatParamsApi21.IsEnabledMessage.remove(availabilityCallback);
            }
        } else {
            availabilityCallbackExecutorWrapperRemove = null;
        }
        if (availabilityCallbackExecutorWrapperRemove != null) {
            availabilityCallbackExecutorWrapperRemove.ColorUtils();
        }
        this.FlutterError.unregisterAvailabilityCallback(availabilityCallbackExecutorWrapperRemove);
    }

    @Override // androidx.camera.camera2.internal.compat.CameraManagerCompat.CameraManagerCompatImpl
    public CameraCharacteristics IsEnabledMessageCompanion(String str) throws CameraAccessExceptionCompat {
        try {
            return this.FlutterError.getCameraCharacteristics(str);
        } catch (CameraAccessException e) {
            throw CameraAccessExceptionCompat.FlutterError(e);
        }
    }

    @Override // androidx.camera.camera2.internal.compat.CameraManagerCompat.CameraManagerCompatImpl
    public void ColorUtils(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat {
        Preconditions.IsEnabledMessage(executor);
        Preconditions.IsEnabledMessage(stateCallback);
        try {
            this.FlutterError.openCamera(str, new CameraDeviceCompat.StateCallbackExecutorWrapper(executor, stateCallback), ((CameraManagerCompatParamsApi21) this.ColorUtils).ColorUtilsCompanion);
        } catch (CameraAccessException e) {
            throw CameraAccessExceptionCompat.FlutterError(e);
        }
    }

    static final class CameraManagerCompatParamsApi21 {
        final Handler ColorUtilsCompanion;
        final Map<CameraManager.AvailabilityCallback, CameraManagerCompat.AvailabilityCallbackExecutorWrapper> IsEnabledMessage = new HashMap();

        CameraManagerCompatParamsApi21(Handler handler) {
            this.ColorUtilsCompanion = handler;
        }
    }
}
