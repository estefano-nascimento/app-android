package androidx.camera.camera2.internal.compat.params;

import android.os.Build;
import android.view.Surface;
import androidx.view.ComponentDialog$$ExternalSyntheticApiModelOutline0;

/* JADX INFO: loaded from: classes6.dex */
public final class OutputConfigurationCompat {
    private final OutputConfigurationCompatImpl IsEnabledMessageCompanion;

    interface OutputConfigurationCompatImpl {
        Object ColorUtilsCompanion();

        String FlutterError();

        Surface IsEnabledMessageCompanion();
    }

    public OutputConfigurationCompat(Surface surface) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.IsEnabledMessageCompanion = new OutputConfigurationCompatApi28Impl(surface);
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.IsEnabledMessageCompanion = new OutputConfigurationCompatApi26Impl(surface);
        } else if (Build.VERSION.SDK_INT >= 24) {
            this.IsEnabledMessageCompanion = new OutputConfigurationCompatApi24Impl(surface);
        } else {
            this.IsEnabledMessageCompanion = new OutputConfigurationCompatBaseImpl(surface);
        }
    }

    private OutputConfigurationCompat(OutputConfigurationCompatImpl outputConfigurationCompatImpl) {
        this.IsEnabledMessageCompanion = outputConfigurationCompatImpl;
    }

    public static OutputConfigurationCompat FlutterError(Object obj) {
        OutputConfigurationCompatImpl outputConfigurationCompatImplCJ_;
        if (obj == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            outputConfigurationCompatImplCJ_ = OutputConfigurationCompatApi28Impl.cL_(ComponentDialog$$ExternalSyntheticApiModelOutline0.as_(obj));
        } else if (Build.VERSION.SDK_INT >= 26) {
            outputConfigurationCompatImplCJ_ = OutputConfigurationCompatApi26Impl.cK_(ComponentDialog$$ExternalSyntheticApiModelOutline0.as_(obj));
        } else {
            outputConfigurationCompatImplCJ_ = Build.VERSION.SDK_INT >= 24 ? OutputConfigurationCompatApi24Impl.cJ_(ComponentDialog$$ExternalSyntheticApiModelOutline0.as_(obj)) : null;
        }
        if (outputConfigurationCompatImplCJ_ == null) {
            return null;
        }
        return new OutputConfigurationCompat(outputConfigurationCompatImplCJ_);
    }

    public final String FlutterError() {
        return this.IsEnabledMessageCompanion.FlutterError();
    }

    public final Surface ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof OutputConfigurationCompat) {
            return this.IsEnabledMessageCompanion.equals(((OutputConfigurationCompat) obj).IsEnabledMessageCompanion);
        }
        return false;
    }

    public final int hashCode() {
        return this.IsEnabledMessageCompanion.hashCode();
    }

    public final Object ColorUtils() {
        return this.IsEnabledMessageCompanion.ColorUtilsCompanion();
    }
}
