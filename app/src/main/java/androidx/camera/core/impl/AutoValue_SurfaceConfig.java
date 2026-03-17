package androidx.camera.core.impl;

import androidx.camera.core.impl.SurfaceConfig;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_SurfaceConfig extends SurfaceConfig {
    private final SurfaceConfig.ConfigSize ColorUtils;
    private final SurfaceConfig.ConfigType ColorUtilsCompanion;

    AutoValue_SurfaceConfig(SurfaceConfig.ConfigType configType, SurfaceConfig.ConfigSize configSize) {
        if (configType == null) {
            throw new NullPointerException("Null configType");
        }
        this.ColorUtilsCompanion = configType;
        if (configSize == null) {
            throw new NullPointerException("Null configSize");
        }
        this.ColorUtils = configSize;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SurfaceConfig{configType=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", configSize=");
        sb.append(this.ColorUtils);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SurfaceConfig)) {
            return false;
        }
        SurfaceConfig surfaceConfig = (SurfaceConfig) obj;
        return this.ColorUtilsCompanion.equals(surfaceConfig.IsEnabledMessageCompanion()) && this.ColorUtils.equals(surfaceConfig.FlutterError());
    }

    public final int hashCode() {
        return ((this.ColorUtilsCompanion.hashCode() ^ 1000003) * 1000003) ^ this.ColorUtils.hashCode();
    }

    @Override // androidx.camera.core.impl.SurfaceConfig
    public final SurfaceConfig.ConfigType IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.camera.core.impl.SurfaceConfig
    public final SurfaceConfig.ConfigSize FlutterError() {
        return this.ColorUtils;
    }
}
