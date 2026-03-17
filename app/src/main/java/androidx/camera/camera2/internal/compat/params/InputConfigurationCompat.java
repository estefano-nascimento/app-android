package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.InputConfiguration;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class InputConfigurationCompat {
    private final InputConfigurationCompatImpl IsEnabledMessage;

    interface InputConfigurationCompatImpl {
        Object ColorUtilsCompanion();
    }

    private InputConfigurationCompat(InputConfigurationCompatImpl inputConfigurationCompatImpl) {
        this.IsEnabledMessage = inputConfigurationCompatImpl;
    }

    public static InputConfigurationCompat FlutterError(Object obj) {
        if (obj == null) {
            return null;
        }
        return new InputConfigurationCompat(new InputConfigurationCompatApi23Impl(obj));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof InputConfigurationCompat) {
            return this.IsEnabledMessage.equals(((InputConfigurationCompat) obj).IsEnabledMessage);
        }
        return false;
    }

    public final int hashCode() {
        return this.IsEnabledMessage.hashCode();
    }

    public final String toString() {
        return this.IsEnabledMessage.toString();
    }

    public final Object IsEnabledMessage() {
        return this.IsEnabledMessage.ColorUtilsCompanion();
    }

    static final class InputConfigurationCompatBaseImpl implements InputConfigurationCompatImpl {
        private final int ColorUtils;
        private final int IsEnabledMessage;
        private final int IsEnabledMessageCompanion;

        @Override // androidx.camera.camera2.internal.compat.params.InputConfigurationCompat.InputConfigurationCompatImpl
        public final Object ColorUtilsCompanion() {
            return null;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof InputConfigurationCompatBaseImpl)) {
                return false;
            }
            InputConfigurationCompatBaseImpl inputConfigurationCompatBaseImpl = (InputConfigurationCompatBaseImpl) obj;
            return inputConfigurationCompatBaseImpl.IsEnabledMessage() == this.ColorUtils && inputConfigurationCompatBaseImpl.IsEnabledMessageCompanion() == this.IsEnabledMessage && inputConfigurationCompatBaseImpl.FlutterError() == this.IsEnabledMessageCompanion;
        }

        public final String toString() {
            return String.format("InputConfiguration(w:%d, h:%d, format:%d)", Integer.valueOf(this.ColorUtils), Integer.valueOf(this.IsEnabledMessage), Integer.valueOf(this.IsEnabledMessageCompanion));
        }

        public final int hashCode() {
            int i = this.ColorUtils ^ 31;
            int i2 = this.IsEnabledMessage ^ ((i << 5) - i);
            return this.IsEnabledMessageCompanion ^ ((i2 << 5) - i2);
        }

        public final int IsEnabledMessage() {
            return this.ColorUtils;
        }

        public final int IsEnabledMessageCompanion() {
            return this.IsEnabledMessage;
        }

        public final int FlutterError() {
            return this.IsEnabledMessageCompanion;
        }
    }

    static final class InputConfigurationCompatApi23Impl implements InputConfigurationCompatImpl {
        private final InputConfiguration IsEnabledMessageCompanion;

        InputConfigurationCompatApi23Impl(Object obj) {
            this.IsEnabledMessageCompanion = (InputConfiguration) obj;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof InputConfigurationCompatImpl) {
                return Objects.equals(this.IsEnabledMessageCompanion, ((InputConfigurationCompatImpl) obj).ColorUtilsCompanion());
            }
            return false;
        }

        public final int hashCode() {
            return this.IsEnabledMessageCompanion.hashCode();
        }

        public final String toString() {
            return this.IsEnabledMessageCompanion.toString();
        }

        @Override // androidx.camera.camera2.internal.compat.params.InputConfigurationCompat.InputConfigurationCompatImpl
        public final Object ColorUtilsCompanion() {
            return this.IsEnabledMessageCompanion;
        }
    }
}
