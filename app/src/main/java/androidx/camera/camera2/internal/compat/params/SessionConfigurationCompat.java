package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import androidx.view.ComponentDialog$$ExternalSyntheticApiModelOutline0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public final class SessionConfigurationCompat {
    private final SessionConfigurationCompatImpl ColorUtils;

    interface SessionConfigurationCompatImpl {
        Executor ColorUtils();

        void ColorUtils(CaptureRequest captureRequest);

        List<OutputConfigurationCompat> ColorUtilsCompanion();

        int FlutterError();

        Object IsEnabledMessage();

        InputConfigurationCompat IsEnabledMessageCompanion();

        CameraCaptureSession.StateCallback WakelockPlusApi();
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface SessionMode {
    }

    public SessionConfigurationCompat(int i, List<OutputConfigurationCompat> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
        if (Build.VERSION.SDK_INT < 28) {
            this.ColorUtils = new SessionConfigurationCompatBaseImpl(i, list, executor, stateCallback);
        } else {
            this.ColorUtils = new SessionConfigurationCompatApi28Impl(i, list, executor, stateCallback);
        }
    }

    static List<OutputConfigurationCompat> IsEnabledMessageCompanion(List<OutputConfiguration> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<OutputConfiguration> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(OutputConfigurationCompat.FlutterError(ComponentDialog$$ExternalSyntheticApiModelOutline0.as_(it.next())));
        }
        return arrayList;
    }

    public static List<OutputConfiguration> ColorUtilsCompanion(List<OutputConfigurationCompat> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<OutputConfigurationCompat> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(ComponentDialog$$ExternalSyntheticApiModelOutline0.as_(it.next().ColorUtils()));
        }
        return arrayList;
    }

    public final int ColorUtils() {
        return this.ColorUtils.FlutterError();
    }

    public final List<OutputConfigurationCompat> ColorUtilsCompanion() {
        return this.ColorUtils.ColorUtilsCompanion();
    }

    public final CameraCaptureSession.StateCallback FlutterError() {
        return this.ColorUtils.WakelockPlusApi();
    }

    public final Executor IsEnabledMessage() {
        return this.ColorUtils.ColorUtils();
    }

    public final InputConfigurationCompat IsEnabledMessageCompanion() {
        return this.ColorUtils.IsEnabledMessageCompanion();
    }

    public final void ColorUtils(CaptureRequest captureRequest) {
        this.ColorUtils.ColorUtils(captureRequest);
    }

    public final Object WakelockPlusApiCompanion() {
        return this.ColorUtils.IsEnabledMessage();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SessionConfigurationCompat) {
            return this.ColorUtils.equals(((SessionConfigurationCompat) obj).ColorUtils);
        }
        return false;
    }

    public final int hashCode() {
        return this.ColorUtils.hashCode();
    }

    static final class SessionConfigurationCompatBaseImpl implements SessionConfigurationCompatImpl {
        private final Executor ColorUtils;
        private int ColorUtilsCompanion;
        private final List<OutputConfigurationCompat> FlutterError;
        private InputConfigurationCompat IsEnabledMessage = null;
        private CaptureRequest IsEnabledMessageCompanion = null;
        private final CameraCaptureSession.StateCallback ToggleMessage;

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.SessionConfigurationCompatImpl
        public final Object IsEnabledMessage() {
            return null;
        }

        SessionConfigurationCompatBaseImpl(int i, List<OutputConfigurationCompat> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this.ColorUtilsCompanion = i;
            this.FlutterError = Collections.unmodifiableList(new ArrayList(list));
            this.ToggleMessage = stateCallback;
            this.ColorUtils = executor;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SessionConfigurationCompatBaseImpl) {
                SessionConfigurationCompatBaseImpl sessionConfigurationCompatBaseImpl = (SessionConfigurationCompatBaseImpl) obj;
                if (Objects.equals(this.IsEnabledMessage, sessionConfigurationCompatBaseImpl.IsEnabledMessage) && this.ColorUtilsCompanion == sessionConfigurationCompatBaseImpl.ColorUtilsCompanion && this.FlutterError.size() == sessionConfigurationCompatBaseImpl.FlutterError.size()) {
                    for (int i = 0; i < this.FlutterError.size(); i++) {
                        if (!this.FlutterError.get(i).equals(sessionConfigurationCompatBaseImpl.FlutterError.get(i))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            int iHashCode = this.FlutterError.hashCode() ^ 31;
            InputConfigurationCompat inputConfigurationCompat = this.IsEnabledMessage;
            int iHashCode2 = (inputConfigurationCompat == null ? 0 : inputConfigurationCompat.hashCode()) ^ ((iHashCode << 5) - iHashCode);
            return this.ColorUtilsCompanion ^ ((iHashCode2 << 5) - iHashCode2);
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.SessionConfigurationCompatImpl
        public final void ColorUtils(CaptureRequest captureRequest) {
            this.IsEnabledMessageCompanion = captureRequest;
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.SessionConfigurationCompatImpl
        public final CameraCaptureSession.StateCallback WakelockPlusApi() {
            return this.ToggleMessage;
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.SessionConfigurationCompatImpl
        public final int FlutterError() {
            return this.ColorUtilsCompanion;
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.SessionConfigurationCompatImpl
        public final List<OutputConfigurationCompat> ColorUtilsCompanion() {
            return this.FlutterError;
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.SessionConfigurationCompatImpl
        public final InputConfigurationCompat IsEnabledMessageCompanion() {
            return this.IsEnabledMessage;
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.SessionConfigurationCompatImpl
        public final Executor ColorUtils() {
            return this.ColorUtils;
        }
    }

    static final class SessionConfigurationCompatApi28Impl implements SessionConfigurationCompatImpl {
        private final SessionConfiguration FlutterError;
        private final List<OutputConfigurationCompat> IsEnabledMessage;

        SessionConfigurationCompatApi28Impl(Object obj) {
            SessionConfiguration sessionConfiguration = (SessionConfiguration) obj;
            this.FlutterError = sessionConfiguration;
            this.IsEnabledMessage = Collections.unmodifiableList(SessionConfigurationCompat.IsEnabledMessageCompanion(sessionConfiguration.getOutputConfigurations()));
        }

        SessionConfigurationCompatApi28Impl(int i, List<OutputConfigurationCompat> list, Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this(new SessionConfiguration(i, SessionConfigurationCompat.ColorUtilsCompanion(list), executor, stateCallback));
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.SessionConfigurationCompatImpl
        public final int FlutterError() {
            return this.FlutterError.getSessionType();
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.SessionConfigurationCompatImpl
        public final CameraCaptureSession.StateCallback WakelockPlusApi() {
            return this.FlutterError.getStateCallback();
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.SessionConfigurationCompatImpl
        public final Executor ColorUtils() {
            return this.FlutterError.getExecutor();
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.SessionConfigurationCompatImpl
        public final InputConfigurationCompat IsEnabledMessageCompanion() {
            return InputConfigurationCompat.FlutterError(this.FlutterError.getInputConfiguration());
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.SessionConfigurationCompatImpl
        public final void ColorUtils(CaptureRequest captureRequest) {
            this.FlutterError.setSessionParameters(captureRequest);
        }

        public final boolean equals(Object obj) {
            if (obj instanceof SessionConfigurationCompatApi28Impl) {
                return Objects.equals(this.FlutterError, ((SessionConfigurationCompatApi28Impl) obj).FlutterError);
            }
            return false;
        }

        public final int hashCode() {
            return this.FlutterError.hashCode();
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.SessionConfigurationCompatImpl
        public final Object IsEnabledMessage() {
            return this.FlutterError;
        }

        @Override // androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat.SessionConfigurationCompatImpl
        public final List<OutputConfigurationCompat> ColorUtilsCompanion() {
            return this.IsEnabledMessage;
        }
    }
}
