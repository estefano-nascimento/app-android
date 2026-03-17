package androidx.camera.core.impl;

/* JADX INFO: loaded from: classes6.dex */
public abstract class SurfaceConfig {

    public enum ConfigType {
        PRIV,
        YUV,
        JPEG,
        RAW
    }

    public abstract ConfigSize FlutterError();

    public abstract ConfigType IsEnabledMessageCompanion();

    SurfaceConfig() {
    }

    public static SurfaceConfig ColorUtils(ConfigType configType, ConfigSize configSize) {
        return new AutoValue_SurfaceConfig(configType, configSize);
    }

    public final boolean IsEnabledMessage(SurfaceConfig surfaceConfig) {
        return surfaceConfig.FlutterError().ToggleMessageCompanion <= FlutterError().ToggleMessageCompanion && surfaceConfig.IsEnabledMessageCompanion() == IsEnabledMessageCompanion();
    }

    public enum ConfigSize {
        ANALYSIS(0),
        PREVIEW(1),
        RECORD(2),
        MAXIMUM(3),
        NOT_SUPPORT(4);

        final int ToggleMessageCompanion;

        ConfigSize(int i) {
            this.ToggleMessageCompanion = i;
        }
    }
}
