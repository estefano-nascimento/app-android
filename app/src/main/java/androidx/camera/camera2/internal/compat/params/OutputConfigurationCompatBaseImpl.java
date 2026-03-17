package androidx.camera.camera2.internal.compat.params;

import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.params.OutputConfigurationCompat;
import androidx.camera.core.Logger;
import androidx.core.util.Preconditions;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
class OutputConfigurationCompatBaseImpl implements OutputConfigurationCompat.OutputConfigurationCompatImpl {
    final Object IsEnabledMessage;

    @Override // androidx.camera.camera2.internal.compat.params.OutputConfigurationCompat.OutputConfigurationCompatImpl
    public Object ColorUtilsCompanion() {
        return null;
    }

    OutputConfigurationCompatBaseImpl(Surface surface) {
        this.IsEnabledMessage = new OutputConfigurationParamsApi21(surface);
    }

    OutputConfigurationCompatBaseImpl(Object obj) {
        this.IsEnabledMessage = obj;
    }

    @Override // androidx.camera.camera2.internal.compat.params.OutputConfigurationCompat.OutputConfigurationCompatImpl
    public String FlutterError() {
        return ((OutputConfigurationParamsApi21) this.IsEnabledMessage).ColorUtils;
    }

    @Override // androidx.camera.camera2.internal.compat.params.OutputConfigurationCompat.OutputConfigurationCompatImpl
    public Surface IsEnabledMessageCompanion() {
        List<Surface> list = ((OutputConfigurationParamsApi21) this.IsEnabledMessage).Messages_gKt;
        if (list.size() == 0) {
            return null;
        }
        return list.get(0);
    }

    public boolean equals(Object obj) {
        if (obj instanceof OutputConfigurationCompatBaseImpl) {
            return Objects.equals(this.IsEnabledMessage, ((OutputConfigurationCompatBaseImpl) obj).IsEnabledMessage);
        }
        return false;
    }

    public int hashCode() {
        return this.IsEnabledMessage.hashCode();
    }

    static final class OutputConfigurationParamsApi21 {
        String ColorUtils;
        final int ColorUtilsCompanion;
        final int FlutterError;
        boolean IsEnabledMessage = false;
        final Size IsEnabledMessageCompanion;
        final List<Surface> Messages_gKt;

        OutputConfigurationParamsApi21(Surface surface) {
            Preconditions.IsEnabledMessageCompanion(surface, "Surface must not be null");
            this.Messages_gKt = Collections.singletonList(surface);
            this.IsEnabledMessageCompanion = ColorUtilsCompanion(surface);
            this.FlutterError = IsEnabledMessageCompanion(surface);
            this.ColorUtilsCompanion = ColorUtils(surface);
        }

        private static Size ColorUtilsCompanion(Surface surface) {
            try {
                Method declaredMethod = Class.forName("android.hardware.camera2.legacy.LegacyCameraDevice").getDeclaredMethod("getSurfaceSize", Surface.class);
                declaredMethod.setAccessible(true);
                return (Size) declaredMethod.invoke(null, surface);
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                Logger.IsEnabledMessage("OutputConfigCompat");
                return null;
            }
        }

        private static int IsEnabledMessageCompanion(Surface surface) {
            try {
                return ((Integer) Class.forName("android.hardware.camera2.legacy.LegacyCameraDevice").getDeclaredMethod("detectSurfaceType", Surface.class).invoke(null, surface)).intValue();
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                Logger.IsEnabledMessage("OutputConfigCompat");
                return 0;
            }
        }

        private static int ColorUtils(Surface surface) {
            try {
                return ((Integer) Surface.class.getDeclaredMethod("getGenerationId", new Class[0]).invoke(surface, new Object[0])).intValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                Logger.IsEnabledMessage("OutputConfigCompat");
                return -1;
            }
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof OutputConfigurationParamsApi21)) {
                return false;
            }
            OutputConfigurationParamsApi21 outputConfigurationParamsApi21 = (OutputConfigurationParamsApi21) obj;
            if (!this.IsEnabledMessageCompanion.equals(outputConfigurationParamsApi21.IsEnabledMessageCompanion) || this.FlutterError != outputConfigurationParamsApi21.FlutterError || this.ColorUtilsCompanion != outputConfigurationParamsApi21.ColorUtilsCompanion || this.IsEnabledMessage != outputConfigurationParamsApi21.IsEnabledMessage || !Objects.equals(this.ColorUtils, outputConfigurationParamsApi21.ColorUtils)) {
                return false;
            }
            int iMin = Math.min(this.Messages_gKt.size(), outputConfigurationParamsApi21.Messages_gKt.size());
            for (int i = 0; i < iMin; i++) {
                if (this.Messages_gKt.get(i) != outputConfigurationParamsApi21.Messages_gKt.get(i)) {
                    return false;
                }
            }
            return true;
        }

        public final int hashCode() {
            int iHashCode = this.Messages_gKt.hashCode() ^ 31;
            int i = this.ColorUtilsCompanion ^ ((iHashCode << 5) - iHashCode);
            int iHashCode2 = this.IsEnabledMessageCompanion.hashCode() ^ ((i << 5) - i);
            int i2 = this.FlutterError ^ ((iHashCode2 << 5) - iHashCode2);
            int i3 = (this.IsEnabledMessage ? 1 : 0) ^ ((i2 << 5) - i2);
            String str = this.ColorUtils;
            return (str == null ? 0 : str.hashCode()) ^ ((i3 << 5) - i3);
        }
    }
}
