package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Handler;
import android.util.ArrayMap;
import androidx.camera.core.impl.utils.MainThreadAsyncHandler;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public final class CameraManagerCompat {
    private final CameraManagerCompatImpl ColorUtilsCompanion;
    private final Map<String, CameraCharacteristicsCompat> IsEnabledMessage = new ArrayMap(4);

    private CameraManagerCompat(CameraManagerCompatImpl cameraManagerCompatImpl) {
        this.ColorUtilsCompanion = cameraManagerCompatImpl;
    }

    public static CameraManagerCompat IsEnabledMessage(Context context) {
        return ColorUtils(context, MainThreadAsyncHandler.ColorUtils());
    }

    public static CameraManagerCompat ColorUtils(Context context, Handler handler) {
        return new CameraManagerCompat(CameraManagerCompatImpl.CC.IsEnabledMessage(context, handler));
    }

    public final String[] IsEnabledMessageCompanion() throws CameraAccessExceptionCompat {
        return this.ColorUtilsCompanion.FlutterError();
    }

    public final void ColorUtilsCompanion(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.ColorUtilsCompanion.IsEnabledMessage(executor, availabilityCallback);
    }

    public final void FlutterError(CameraManager.AvailabilityCallback availabilityCallback) {
        this.ColorUtilsCompanion.FlutterError(availabilityCallback);
    }

    public final CameraCharacteristicsCompat FlutterError(String str) throws CameraAccessExceptionCompat {
        CameraCharacteristicsCompat cameraCharacteristicsCompatIsEnabledMessageCompanion;
        synchronized (this.IsEnabledMessage) {
            cameraCharacteristicsCompatIsEnabledMessageCompanion = this.IsEnabledMessage.get(str);
            if (cameraCharacteristicsCompatIsEnabledMessageCompanion == null) {
                cameraCharacteristicsCompatIsEnabledMessageCompanion = CameraCharacteristicsCompat.IsEnabledMessageCompanion(this.ColorUtilsCompanion.IsEnabledMessageCompanion(str));
                this.IsEnabledMessage.put(str, cameraCharacteristicsCompatIsEnabledMessageCompanion);
            }
        }
        return cameraCharacteristicsCompatIsEnabledMessageCompanion;
    }

    public final void ColorUtils(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat {
        this.ColorUtilsCompanion.ColorUtils(str, executor, stateCallback);
    }

    public interface CameraManagerCompatImpl {
        void ColorUtils(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat;

        void FlutterError(CameraManager.AvailabilityCallback availabilityCallback);

        String[] FlutterError() throws CameraAccessExceptionCompat;

        void IsEnabledMessage(Executor executor, CameraManager.AvailabilityCallback availabilityCallback);

        CameraCharacteristics IsEnabledMessageCompanion(String str) throws CameraAccessExceptionCompat;

        /* JADX INFO: renamed from: androidx.camera.camera2.internal.compat.CameraManagerCompat$CameraManagerCompatImpl$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static CameraManagerCompatImpl IsEnabledMessage(Context context, Handler handler) {
                return Build.VERSION.SDK_INT >= 29 ? new CameraManagerCompatApi29Impl(context) : Build.VERSION.SDK_INT >= 28 ? CameraManagerCompatApi28Impl.IsEnabledMessageCompanion(context) : CameraManagerCompatBaseImpl.IsEnabledMessage(context, handler);
            }
        }
    }

    static final class AvailabilityCallbackExecutorWrapper extends CameraManager.AvailabilityCallback {
        final CameraManager.AvailabilityCallback ColorUtils;
        private final Executor IsEnabledMessage;
        private final Object FlutterError = new Object();
        private boolean IsEnabledMessageCompanion = false;

        AvailabilityCallbackExecutorWrapper(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
            this.IsEnabledMessage = executor;
            this.ColorUtils = availabilityCallback;
        }

        final void ColorUtils() {
            synchronized (this.FlutterError) {
                this.IsEnabledMessageCompanion = true;
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public final void onCameraAccessPrioritiesChanged() {
            synchronized (this.FlutterError) {
                if (!this.IsEnabledMessageCompanion) {
                    this.IsEnabledMessage.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.CameraManagerCompat.AvailabilityCallbackExecutorWrapper.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AvailabilityCallbackExecutorWrapper.this.ColorUtils.onCameraAccessPrioritiesChanged();
                        }
                    });
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public final void onCameraAvailable(final String str) {
            synchronized (this.FlutterError) {
                if (!this.IsEnabledMessageCompanion) {
                    this.IsEnabledMessage.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.CameraManagerCompat.AvailabilityCallbackExecutorWrapper.2
                        @Override // java.lang.Runnable
                        public void run() {
                            AvailabilityCallbackExecutorWrapper.this.ColorUtils.onCameraAvailable(str);
                        }
                    });
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public final void onCameraUnavailable(final String str) {
            synchronized (this.FlutterError) {
                if (!this.IsEnabledMessageCompanion) {
                    this.IsEnabledMessage.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.CameraManagerCompat.AvailabilityCallbackExecutorWrapper.3
                        @Override // java.lang.Runnable
                        public void run() {
                            AvailabilityCallbackExecutorWrapper.this.ColorUtils.onCameraUnavailable(str);
                        }
                    });
                }
            }
        }
    }
}
