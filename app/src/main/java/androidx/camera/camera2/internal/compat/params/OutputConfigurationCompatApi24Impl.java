package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import androidx.core.util.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
class OutputConfigurationCompatApi24Impl extends OutputConfigurationCompatBaseImpl {
    OutputConfigurationCompatApi24Impl(Surface surface) {
        this(new OutputConfigurationParamsApi24(new OutputConfiguration(surface)));
    }

    OutputConfigurationCompatApi24Impl(Object obj) {
        super(obj);
    }

    static OutputConfigurationCompatApi24Impl cJ_(OutputConfiguration outputConfiguration) {
        return new OutputConfigurationCompatApi24Impl(new OutputConfigurationParamsApi24(outputConfiguration));
    }

    @Override // androidx.camera.camera2.internal.compat.params.OutputConfigurationCompatBaseImpl, androidx.camera.camera2.internal.compat.params.OutputConfigurationCompat.OutputConfigurationCompatImpl
    public String FlutterError() {
        return ((OutputConfigurationParamsApi24) this.IsEnabledMessage).FlutterError;
    }

    @Override // androidx.camera.camera2.internal.compat.params.OutputConfigurationCompatBaseImpl, androidx.camera.camera2.internal.compat.params.OutputConfigurationCompat.OutputConfigurationCompatImpl
    public Surface IsEnabledMessageCompanion() {
        return ((OutputConfiguration) ColorUtilsCompanion()).getSurface();
    }

    @Override // androidx.camera.camera2.internal.compat.params.OutputConfigurationCompatBaseImpl, androidx.camera.camera2.internal.compat.params.OutputConfigurationCompat.OutputConfigurationCompatImpl
    public Object ColorUtilsCompanion() {
        Preconditions.ColorUtils(this.IsEnabledMessage instanceof OutputConfigurationParamsApi24);
        return ((OutputConfigurationParamsApi24) this.IsEnabledMessage).ColorUtils;
    }

    static final class OutputConfigurationParamsApi24 {
        final OutputConfiguration ColorUtils;
        String FlutterError;
        boolean IsEnabledMessageCompanion;

        OutputConfigurationParamsApi24(OutputConfiguration outputConfiguration) {
            this.ColorUtils = outputConfiguration;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof OutputConfigurationParamsApi24)) {
                return false;
            }
            OutputConfigurationParamsApi24 outputConfigurationParamsApi24 = (OutputConfigurationParamsApi24) obj;
            return Objects.equals(this.ColorUtils, outputConfigurationParamsApi24.ColorUtils) && this.IsEnabledMessageCompanion == outputConfigurationParamsApi24.IsEnabledMessageCompanion && Objects.equals(this.FlutterError, outputConfigurationParamsApi24.FlutterError);
        }

        public final int hashCode() {
            int iHashCode = this.ColorUtils.hashCode() ^ 31;
            int i = (this.IsEnabledMessageCompanion ? 1 : 0) ^ ((iHashCode << 5) - iHashCode);
            String str = this.FlutterError;
            return (str == null ? 0 : str.hashCode()) ^ ((i << 5) - i);
        }
    }
}
