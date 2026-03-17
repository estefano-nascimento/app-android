package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import androidx.core.util.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
class OutputConfigurationCompatApi26Impl extends OutputConfigurationCompatApi24Impl {
    OutputConfigurationCompatApi26Impl(Surface surface) {
        this(new OutputConfigurationParamsApi26(new OutputConfiguration(surface)));
    }

    OutputConfigurationCompatApi26Impl(Object obj) {
        super(obj);
    }

    static OutputConfigurationCompatApi26Impl cK_(OutputConfiguration outputConfiguration) {
        return new OutputConfigurationCompatApi26Impl(new OutputConfigurationParamsApi26(outputConfiguration));
    }

    @Override // androidx.camera.camera2.internal.compat.params.OutputConfigurationCompatApi24Impl, androidx.camera.camera2.internal.compat.params.OutputConfigurationCompatBaseImpl, androidx.camera.camera2.internal.compat.params.OutputConfigurationCompat.OutputConfigurationCompatImpl
    public String FlutterError() {
        return ((OutputConfigurationParamsApi26) this.IsEnabledMessage).IsEnabledMessageCompanion;
    }

    @Override // androidx.camera.camera2.internal.compat.params.OutputConfigurationCompatApi24Impl, androidx.camera.camera2.internal.compat.params.OutputConfigurationCompatBaseImpl, androidx.camera.camera2.internal.compat.params.OutputConfigurationCompat.OutputConfigurationCompatImpl
    public Object ColorUtilsCompanion() {
        Preconditions.ColorUtils(this.IsEnabledMessage instanceof OutputConfigurationParamsApi26);
        return ((OutputConfigurationParamsApi26) this.IsEnabledMessage).ColorUtils;
    }

    static final class OutputConfigurationParamsApi26 {
        final OutputConfiguration ColorUtils;
        String IsEnabledMessageCompanion;

        OutputConfigurationParamsApi26(OutputConfiguration outputConfiguration) {
            this.ColorUtils = outputConfiguration;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof OutputConfigurationParamsApi26)) {
                return false;
            }
            OutputConfigurationParamsApi26 outputConfigurationParamsApi26 = (OutputConfigurationParamsApi26) obj;
            return Objects.equals(this.ColorUtils, outputConfigurationParamsApi26.ColorUtils) && Objects.equals(this.IsEnabledMessageCompanion, outputConfigurationParamsApi26.IsEnabledMessageCompanion);
        }

        public final int hashCode() {
            int iHashCode = this.ColorUtils.hashCode() ^ 31;
            String str = this.IsEnabledMessageCompanion;
            return (str == null ? 0 : str.hashCode()) ^ ((iHashCode << 5) - iHashCode);
        }
    }
}
