package androidx.camera.view;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.util.Size;
import android.view.Display;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.Logger;
import androidx.camera.core.Preview;
import androidx.camera.core.UseCaseGroup;
import androidx.camera.core.VideoCapture;
import androidx.camera.core.ViewPort;
import androidx.camera.core.ZoomState;
import androidx.camera.core.impl.utils.Threads;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.RotationProvider;
import androidx.camera.view.video.OnVideoSavedCallback;
import androidx.camera.view.video.OutputFileResults;
import androidx.core.util.Preconditions;
import androidx.view.MutableLiveData;
import com.google.firebase.messaging.Constants;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CameraController {
    final RotationProvider ArtificialStackFrames;
    Camera ColorUtils;
    final Context ColorUtilsCompanion;
    VideoCapture CoroutineDebuggingKt;
    ProcessCameraProvider FlutterError;
    final MutableLiveData<Integer> ICustomTabsCallback;
    ViewPort ICustomTabsCallbackDefault;
    private final ForwardingLiveData<Integer> ICustomTabsCallback_Parcel;
    CameraSelector IsEnabledMessage;
    final RotationProvider.Listener IsEnabledMessageCompanion;
    final DisplayRotationListener Messages_gKt;
    boolean ToggleMessage;
    ImageCapture ToggleMessageCompanion;
    int WakelockPlusApi;
    Preview WakelockPlusApiCodec;
    ImageAnalysis WakelockPlusApiCompanion;
    boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    Preview.SurfaceProvider WakelockPlusApiCompanionExternalSyntheticLambda1;
    Display WakelockPlusApiCompanioncodec2;
    final ForwardingLiveData<ZoomState> _BOUNDARY;
    final AtomicBoolean _CREATION;

    @Retention(RetentionPolicy.SOURCE)
    public @interface TapToFocusStates {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface UseCases {
    }

    abstract Camera ColorUtilsCompanion();

    final void IsEnabledMessage() {
        Threads.FlutterError();
        ProcessCameraProvider processCameraProvider = this.FlutterError;
        if (processCameraProvider != null) {
            processCameraProvider.ColorUtilsCompanion(this.WakelockPlusApiCodec, this.ToggleMessageCompanion, this.WakelockPlusApiCompanion, this.CoroutineDebuggingKt);
        }
        this.WakelockPlusApiCodec.IsEnabledMessage((Preview.SurfaceProvider) null);
        this.ColorUtils = null;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
        this.ICustomTabsCallbackDefault = null;
        this.WakelockPlusApiCompanioncodec2 = null;
        ((DisplayManager) this.ColorUtilsCompanion.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION)).unregisterDisplayListener(this.Messages_gKt);
        RotationProvider rotationProvider = this.ArtificialStackFrames;
        RotationProvider.Listener listener = this.IsEnabledMessageCompanion;
        synchronized (rotationProvider.FlutterError) {
            RotationProvider.ListenerWrapper listenerWrapper = rotationProvider.ColorUtils.get(listener);
            if (listenerWrapper != null) {
                listenerWrapper.FlutterError.set(false);
                rotationProvider.ColorUtils.remove(listener);
            }
            if (rotationProvider.ColorUtils.isEmpty()) {
                rotationProvider.IsEnabledMessageCompanion.disable();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.camera.view.CameraController$1, reason: invalid class name */
    class AnonymousClass1 implements VideoCapture.OnVideoSavedCallback {
        final /* synthetic */ OnVideoSavedCallback ColorUtilsCompanion;
        final /* synthetic */ CameraController IsEnabledMessage;

        @Override // androidx.camera.core.VideoCapture.OnVideoSavedCallback
        public final void IsEnabledMessageCompanion(VideoCapture.OutputFileResults outputFileResults) {
            this.IsEnabledMessage._CREATION.set(false);
            OutputFileResults.ColorUtils(outputFileResults.ColorUtils);
        }

        @Override // androidx.camera.core.VideoCapture.OnVideoSavedCallback
        public final void IsEnabledMessageCompanion(int i, String str, Throwable th) {
            this.IsEnabledMessage._CREATION.set(false);
        }
    }

    final void IsEnabledMessageCompanion() {
        try {
            Camera cameraColorUtilsCompanion = ColorUtilsCompanion();
            this.ColorUtils = cameraColorUtilsCompanion;
            if (cameraColorUtilsCompanion == null) {
                Logger.ColorUtilsCompanion();
            } else {
                this._BOUNDARY.IsEnabledMessageCompanion(cameraColorUtilsCompanion.ToggleMessage().WakelockPlusApiCompanion());
                this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion(this.ColorUtils.ToggleMessage().IsEnabledMessage());
            }
        } catch (IllegalArgumentException e) {
            throw new IllegalStateException("The selected camera does not support the enabled use cases. Please disable use case and/or select a different camera. e.g. #setVideoCaptureEnabled(false)", e);
        }
    }

    class DisplayRotationListener implements DisplayManager.DisplayListener {
        final /* synthetic */ CameraController ColorUtils;

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            if (this.ColorUtils.WakelockPlusApiCompanioncodec2 == null || this.ColorUtils.WakelockPlusApiCompanioncodec2.getDisplayId() != i) {
                return;
            }
            this.ColorUtils.WakelockPlusApiCodec.IsEnabledMessageCompanion(this.ColorUtils.WakelockPlusApiCompanioncodec2.getRotation());
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api30Impl {
        private Api30Impl() {
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class OutputSize {
        private final int ColorUtils;
        private final Size IsEnabledMessage;

        /* JADX INFO: loaded from: classes2.dex */
        @Retention(RetentionPolicy.SOURCE)
        public @interface OutputAspectRatio {
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("aspect ratio: ");
            sb.append(this.ColorUtils);
            sb.append(" resolution: ");
            sb.append(this.IsEnabledMessage);
            return sb.toString();
        }
    }

    protected final UseCaseGroup ColorUtils() {
        if (this.FlutterError == null) {
            Logger.ColorUtilsCompanion();
            return null;
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 == null || this.ICustomTabsCallbackDefault == null || this.WakelockPlusApiCompanioncodec2 == null) {
            Logger.ColorUtilsCompanion();
            return null;
        }
        UseCaseGroup.Builder builder = new UseCaseGroup.Builder();
        builder.ColorUtilsCompanion.add(this.WakelockPlusApiCodec);
        Threads.FlutterError();
        if ((this.WakelockPlusApi & 1) == 0) {
            this.FlutterError.ColorUtilsCompanion(this.ToggleMessageCompanion);
        } else {
            builder.ColorUtilsCompanion.add(this.ToggleMessageCompanion);
        }
        Threads.FlutterError();
        if ((this.WakelockPlusApi & 2) == 0) {
            this.FlutterError.ColorUtilsCompanion(this.WakelockPlusApiCompanion);
        } else {
            builder.ColorUtilsCompanion.add(this.WakelockPlusApiCompanion);
        }
        Threads.FlutterError();
        if ((this.WakelockPlusApi & 4) == 0) {
            this.FlutterError.ColorUtilsCompanion(this.CoroutineDebuggingKt);
        } else {
            builder.ColorUtilsCompanion.add(this.CoroutineDebuggingKt);
        }
        builder.ColorUtils = this.ICustomTabsCallbackDefault;
        Preconditions.FlutterError(!builder.ColorUtilsCompanion.isEmpty(), "UseCase must not be empty.");
        return new UseCaseGroup(builder.ColorUtils, builder.ColorUtilsCompanion);
    }
}
