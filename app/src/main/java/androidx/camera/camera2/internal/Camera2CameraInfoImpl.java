package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Pair;
import androidx.camera.camera2.internal.Camera2CameraControlImpl;
import androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat;
import androidx.camera.camera2.internal.compat.quirk.CameraQuirks;
import androidx.camera.camera2.interop.Camera2CameraInfo;
import androidx.camera.core.Logger;
import androidx.camera.core.ZoomState;
import androidx.camera.core.impl.CameraCaptureCallback;
import androidx.camera.core.impl.CameraInfoInternal;
import androidx.camera.core.impl.Quirks;
import androidx.core.util.Preconditions;
import androidx.view.LiveData;
import androidx.view.MediatorLiveData;
import androidx.view.Observer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public final class Camera2CameraInfoImpl implements CameraInfoInternal {
    private Camera2CameraControlImpl ColorUtils;
    final Quirks FlutterError;
    final String IsEnabledMessage;
    final CameraCharacteristicsCompat IsEnabledMessageCompanion;
    private final Object ToggleMessage = new Object();
    private RedirectableLiveData<Integer> Messages_gKt = null;
    private RedirectableLiveData<ZoomState> WakelockPlusApi = null;
    private List<Pair<CameraCaptureCallback, Executor>> WakelockPlusApiCompanion = null;
    public final Camera2CameraInfo ColorUtilsCompanion = new Camera2CameraInfo(this);

    Camera2CameraInfoImpl(String str, CameraCharacteristicsCompat cameraCharacteristicsCompat) {
        this.IsEnabledMessage = (String) Preconditions.IsEnabledMessage(str);
        this.IsEnabledMessageCompanion = cameraCharacteristicsCompat;
        this.FlutterError = CameraQuirks.IsEnabledMessage(cameraCharacteristicsCompat);
    }

    final void FlutterError(Camera2CameraControlImpl camera2CameraControlImpl) {
        synchronized (this.ToggleMessage) {
            this.ColorUtils = camera2CameraControlImpl;
            RedirectableLiveData<ZoomState> redirectableLiveData = this.WakelockPlusApi;
            if (redirectableLiveData != null) {
                redirectableLiveData.ColorUtils(camera2CameraControlImpl.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApi);
            }
            RedirectableLiveData<Integer> redirectableLiveData2 = this.Messages_gKt;
            if (redirectableLiveData2 != null) {
                redirectableLiveData2.ColorUtils(this.ColorUtils.WakelockPlusApi.WakelockPlusApiCompanion);
            }
            List<Pair<CameraCaptureCallback, Executor>> list = this.WakelockPlusApiCompanion;
            if (list != null) {
                for (Pair<CameraCaptureCallback, Executor> pair : list) {
                    Camera2CameraControlImpl camera2CameraControlImpl2 = this.ColorUtils;
                    camera2CameraControlImpl2.ColorUtils.execute(new Camera2CameraControlImpl$$ExternalSyntheticLambda7(camera2CameraControlImpl2, (Executor) pair.second, (CameraCaptureCallback) pair.first));
                }
                this.WakelockPlusApiCompanion = null;
            }
        }
        Preconditions.IsEnabledMessage((Integer) this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL));
        Logger.IsEnabledMessage();
    }

    @Override // androidx.camera.core.impl.CameraInfoInternal
    public final Integer ColorUtilsCompanion() {
        Integer num = (Integer) this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(CameraCharacteristics.LENS_FACING);
        Preconditions.IsEnabledMessage(num);
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            return iIntValue != 1 ? null : 1;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0022  */
    @Override // androidx.camera.core.CameraInfo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int FlutterError(int r4) {
        /*
            r3 = this;
            androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat r0 = r3.IsEnabledMessageCompanion
            android.hardware.camera2.CameraCharacteristics$Key r1 = android.hardware.camera2.CameraCharacteristics.SENSOR_ORIENTATION
            java.lang.Object r0 = r0.IsEnabledMessageCompanion(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            androidx.core.util.Preconditions.IsEnabledMessage(r0)
            int r0 = r0.intValue()
            int r4 = androidx.camera.core.impl.utils.CameraOrientationUtil.IsEnabledMessageCompanion(r4)
            java.lang.Integer r1 = r3.ColorUtilsCompanion()
            if (r1 == 0) goto L22
            int r1 = r1.intValue()
            r2 = 1
            if (r2 == r1) goto L23
        L22:
            r2 = 0
        L23:
            int r4 = androidx.camera.core.impl.utils.CameraOrientationUtil.ColorUtilsCompanion(r4, r0, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.Camera2CameraInfoImpl.FlutterError(int):int");
    }

    @Override // androidx.camera.core.CameraInfo
    public final LiveData<Integer> IsEnabledMessage() {
        synchronized (this.ToggleMessage) {
            Camera2CameraControlImpl camera2CameraControlImpl = this.ColorUtils;
            if (camera2CameraControlImpl == null) {
                if (this.Messages_gKt == null) {
                    this.Messages_gKt = new RedirectableLiveData<>(0);
                }
                return this.Messages_gKt;
            }
            RedirectableLiveData<Integer> redirectableLiveData = this.Messages_gKt;
            if (redirectableLiveData != null) {
                return redirectableLiveData;
            }
            return camera2CameraControlImpl.WakelockPlusApi.WakelockPlusApiCompanion;
        }
    }

    @Override // androidx.camera.core.CameraInfo
    public final LiveData<ZoomState> WakelockPlusApiCompanion() {
        synchronized (this.ToggleMessage) {
            Camera2CameraControlImpl camera2CameraControlImpl = this.ColorUtils;
            if (camera2CameraControlImpl == null) {
                if (this.WakelockPlusApi == null) {
                    this.WakelockPlusApi = new RedirectableLiveData<>(ZoomControl.ColorUtils(this.IsEnabledMessageCompanion));
                }
                return this.WakelockPlusApi;
            }
            RedirectableLiveData<ZoomState> redirectableLiveData = this.WakelockPlusApi;
            if (redirectableLiveData != null) {
                return redirectableLiveData;
            }
            return camera2CameraControlImpl.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApi;
        }
    }

    @Override // androidx.camera.core.CameraInfo
    public final String IsEnabledMessageCompanion() {
        Integer num = (Integer) this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        Preconditions.IsEnabledMessage(num);
        return num.intValue() == 2 ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    @Override // androidx.camera.core.impl.CameraInfoInternal
    public final void IsEnabledMessageCompanion(Executor executor, CameraCaptureCallback cameraCaptureCallback) {
        synchronized (this.ToggleMessage) {
            Camera2CameraControlImpl camera2CameraControlImpl = this.ColorUtils;
            if (camera2CameraControlImpl == null) {
                if (this.WakelockPlusApiCompanion == null) {
                    this.WakelockPlusApiCompanion = new ArrayList();
                }
                this.WakelockPlusApiCompanion.add(new Pair<>(cameraCaptureCallback, executor));
                return;
            }
            camera2CameraControlImpl.ColorUtils.execute(new Camera2CameraControlImpl$$ExternalSyntheticLambda7(camera2CameraControlImpl, executor, cameraCaptureCallback));
        }
    }

    @Override // androidx.camera.core.impl.CameraInfoInternal
    public final void FlutterError(final CameraCaptureCallback cameraCaptureCallback) {
        synchronized (this.ToggleMessage) {
            final Camera2CameraControlImpl camera2CameraControlImpl = this.ColorUtils;
            if (camera2CameraControlImpl != null) {
                camera2CameraControlImpl.ColorUtils.execute(new Runnable() { // from class: androidx.camera.camera2.internal.Camera2CameraControlImpl$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        Camera2CameraControlImpl camera2CameraControlImpl2 = camera2CameraControlImpl;
                        CameraCaptureCallback cameraCaptureCallback2 = cameraCaptureCallback;
                        Camera2CameraControlImpl.CameraCaptureCallbackSet cameraCaptureCallbackSet = camera2CameraControlImpl2.ColorUtilsCompanion;
                        cameraCaptureCallbackSet.ColorUtils.remove(cameraCaptureCallback2);
                        cameraCaptureCallbackSet.ColorUtilsCompanion.remove(cameraCaptureCallback2);
                    }
                });
                return;
            }
            List<Pair<CameraCaptureCallback, Executor>> list = this.WakelockPlusApiCompanion;
            if (list == null) {
                return;
            }
            Iterator<Pair<CameraCaptureCallback, Executor>> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().first == cameraCaptureCallback) {
                    it.remove();
                }
            }
        }
    }

    static class RedirectableLiveData<T> extends MediatorLiveData<T> {
        private LiveData<T> ColorUtils;
        private T IsEnabledMessageCompanion;

        RedirectableLiveData(T t) {
            this.IsEnabledMessageCompanion = t;
        }

        /* JADX WARN: Multi-variable type inference failed */
        final void ColorUtils(LiveData<T> liveData) {
            LiveData<T> liveData2 = this.ColorUtils;
            if (liveData2 != null) {
                super.removeSource(liveData2);
            }
            this.ColorUtils = liveData;
            super.addSource(liveData, new Observer() { // from class: androidx.camera.camera2.internal.Camera2CameraInfoImpl$RedirectableLiveData$$ExternalSyntheticLambda0
                @Override // androidx.view.Observer
                public final void onChanged(Object obj) {
                    this.ColorUtilsCompanion.setValue(obj);
                }
            });
        }

        @Override // androidx.view.MediatorLiveData
        public <S> void addSource(LiveData<S> liveData, Observer<? super S> observer) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.view.LiveData
        public T getValue() {
            LiveData<T> liveData = this.ColorUtils;
            return liveData == null ? this.IsEnabledMessageCompanion : liveData.getValue();
        }
    }

    @Override // androidx.camera.core.impl.CameraInfoInternal
    public final Quirks ColorUtils() {
        return this.FlutterError;
    }

    @Override // androidx.camera.core.impl.CameraInfoInternal
    public final String FlutterError() {
        return this.IsEnabledMessage;
    }
}
