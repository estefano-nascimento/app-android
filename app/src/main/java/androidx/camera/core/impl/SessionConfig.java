package androidx.camera.core.impl;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.CaptureConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class SessionConfig {
    final List<CameraCaptureCallback> ColorUtils;
    public final List<CameraDevice.StateCallback> ColorUtilsCompanion;
    public final List<ErrorListener> FlutterError;
    public final CaptureConfig IsEnabledMessage;
    public final List<CameraCaptureSession.StateCallback> IsEnabledMessageCompanion;
    public final List<DeferrableSurface> WakelockPlusApiCompanion;

    public interface ErrorListener {
        void FlutterError(SessionConfig sessionConfig, SessionError sessionError);
    }

    public interface OptionUnpacker {
        void ColorUtils(UseCaseConfig<?> useCaseConfig, Builder builder);
    }

    /* JADX INFO: loaded from: classes6.dex */
    public enum SessionError {
        SESSION_ERROR_SURFACE_NEEDS_RESET,
        SESSION_ERROR_UNKNOWN
    }

    SessionConfig(List<DeferrableSurface> list, List<CameraDevice.StateCallback> list2, List<CameraCaptureSession.StateCallback> list3, List<CameraCaptureCallback> list4, List<ErrorListener> list5, CaptureConfig captureConfig) {
        this.WakelockPlusApiCompanion = list;
        this.ColorUtilsCompanion = Collections.unmodifiableList(list2);
        this.IsEnabledMessageCompanion = Collections.unmodifiableList(list3);
        this.ColorUtils = Collections.unmodifiableList(list4);
        this.FlutterError = Collections.unmodifiableList(list5);
        this.IsEnabledMessage = captureConfig;
    }

    public static SessionConfig FlutterError() {
        return new SessionConfig(new ArrayList(), new ArrayList(0), new ArrayList(0), new ArrayList(0), new ArrayList(0), new CaptureConfig.Builder().FlutterError());
    }

    public static class BaseBuilder {
        public final Set<DeferrableSurface> WakelockPlusApi = new HashSet();
        public final CaptureConfig.Builder ColorUtilsCompanion = new CaptureConfig.Builder();
        final List<CameraDevice.StateCallback> IsEnabledMessageCompanion = new ArrayList();
        final List<CameraCaptureSession.StateCallback> IsEnabledMessage = new ArrayList();
        public final List<ErrorListener> ColorUtils = new ArrayList();
        public final List<CameraCaptureCallback> FlutterError = new ArrayList();

        BaseBuilder() {
        }
    }

    public static class Builder extends BaseBuilder {
        public static Builder ColorUtils(UseCaseConfig<?> useCaseConfig) {
            OptionUnpacker optionUnpackerWakelockPlusApi = useCaseConfig.WakelockPlusApi();
            if (optionUnpackerWakelockPlusApi == null) {
                StringBuilder sb = new StringBuilder("Implementation is missing option unpacker for ");
                sb.append(useCaseConfig.ColorUtilsCompanion(useCaseConfig.toString()));
                throw new IllegalStateException(sb.toString());
            }
            Builder builder = new Builder();
            optionUnpackerWakelockPlusApi.ColorUtils(useCaseConfig, builder);
            return builder;
        }

        public final void IsEnabledMessageCompanion(CameraDevice.StateCallback stateCallback) {
            if (this.IsEnabledMessageCompanion.contains(stateCallback)) {
                throw new IllegalArgumentException("Duplicate device state callback.");
            }
            this.IsEnabledMessageCompanion.add(stateCallback);
        }

        public final void ColorUtils(CameraCaptureSession.StateCallback stateCallback) {
            if (this.IsEnabledMessage.contains(stateCallback)) {
                throw new IllegalArgumentException("Duplicate session state callback.");
            }
            this.IsEnabledMessage.add(stateCallback);
        }

        public final SessionConfig FlutterError() {
            return new SessionConfig(new ArrayList(this.WakelockPlusApi), this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.FlutterError, this.ColorUtils, this.ColorUtilsCompanion.FlutterError());
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class ValidatingBuilder extends BaseBuilder {
        public boolean ToggleMessageCompanion = true;
        public boolean WakelockPlusApiCompanion = false;

        public final SessionConfig IsEnabledMessage() {
            if (!this.ToggleMessageCompanion) {
                throw new IllegalArgumentException("Unsupported session configuration combination");
            }
            return new SessionConfig(new ArrayList(this.WakelockPlusApi), this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.FlutterError, this.ColorUtils, this.ColorUtilsCompanion.FlutterError());
        }

        public final void ColorUtilsCompanion(SessionConfig sessionConfig) {
            CaptureConfig captureConfig = sessionConfig.IsEnabledMessage;
            if (captureConfig.WakelockPlusApiCompanion != -1) {
                if (!this.WakelockPlusApiCompanion) {
                    this.ColorUtilsCompanion.FlutterError = captureConfig.WakelockPlusApiCompanion;
                    this.WakelockPlusApiCompanion = true;
                } else if (this.ColorUtilsCompanion.FlutterError != captureConfig.WakelockPlusApiCompanion) {
                    int i = this.ColorUtilsCompanion.FlutterError;
                    int i2 = captureConfig.WakelockPlusApiCompanion;
                    Logger.ColorUtilsCompanion();
                    this.ToggleMessageCompanion = false;
                }
            }
            this.ColorUtilsCompanion.ColorUtilsCompanion.ColorUtils(sessionConfig.IsEnabledMessage.Messages_gKt);
            this.IsEnabledMessageCompanion.addAll(sessionConfig.ColorUtilsCompanion);
            this.IsEnabledMessage.addAll(sessionConfig.IsEnabledMessageCompanion);
            this.ColorUtilsCompanion.FlutterError(sessionConfig.IsEnabledMessage.ColorUtils);
            this.FlutterError.addAll(sessionConfig.ColorUtils);
            this.ColorUtils.addAll(sessionConfig.FlutterError);
            this.WakelockPlusApi.addAll(Collections.unmodifiableList(sessionConfig.WakelockPlusApiCompanion));
            this.ColorUtilsCompanion.IsEnabledMessageCompanion.addAll(Collections.unmodifiableList(captureConfig.ColorUtilsCompanion));
            if (!this.WakelockPlusApi.containsAll(this.ColorUtilsCompanion.IsEnabledMessageCompanion)) {
                Logger.ColorUtilsCompanion();
                this.ToggleMessageCompanion = false;
            }
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(captureConfig.FlutterError);
        }
    }
}
