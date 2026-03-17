package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.ReadableConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class CameraConfigs {
    private static final CameraConfig IsEnabledMessageCompanion = new EmptyCameraConfig();

    static final class EmptyCameraConfig implements CameraConfig {
        private final UseCaseConfigFactory ColorUtilsCompanion = new UseCaseConfigFactory() { // from class: androidx.camera.core.impl.CameraConfigs.EmptyCameraConfig.1
            @Override // androidx.camera.core.impl.UseCaseConfigFactory
            public final Config ColorUtilsCompanion(UseCaseConfigFactory.CaptureType captureType) {
                return null;
            }
        };

        EmptyCameraConfig() {
        }

        @Override // androidx.camera.core.impl.ReadableConfig
        public final Config ColorUtils() {
            return OptionsBundle.FlutterError();
        }

        @Override // androidx.camera.core.impl.Config
        public final /* synthetic */ Object IsEnabledMessage(Config.Option option, Config.OptionPriority optionPriority) {
            return ReadableConfig.CC.ColorUtilsCompanion((ReadableConfig) this, option, optionPriority);
        }

        @Override // androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
        public final /* synthetic */ Object IsEnabledMessageCompanion(Config.Option option, Object obj) {
            return ReadableConfig.CC.ColorUtilsCompanion(this, option, obj);
        }

        @Override // androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
        public final /* synthetic */ Object FlutterError(Config.Option option) {
            return ReadableConfig.CC.ColorUtilsCompanion(this, option);
        }

        @Override // androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
        public final /* synthetic */ Set Messages_gKt() {
            return ReadableConfig.CC.IsEnabledMessage(this);
        }

        @Override // androidx.camera.core.impl.CameraConfig
        public final UseCaseConfigFactory FlutterError() {
            return this.ColorUtilsCompanion;
        }

        @Override // androidx.camera.core.impl.Config
        public final /* synthetic */ Set IsEnabledMessageCompanion(Config.Option option) {
            return ReadableConfig.CC.FlutterError(this, option);
        }

        @Override // androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
        public final /* synthetic */ Config.OptionPriority IsEnabledMessage(Config.Option option) {
            return ReadableConfig.CC.ColorUtils(this, option);
        }

        @Override // androidx.camera.core.impl.Config
        public final /* synthetic */ void IsEnabledMessageCompanion(String str, Config.OptionMatcher optionMatcher) {
            ReadableConfig.CC.FlutterError(this, str, optionMatcher);
        }

        @Override // androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
        public final /* synthetic */ boolean ColorUtils(Config.Option option) {
            return ReadableConfig.CC.IsEnabledMessage(this, option);
        }
    }

    private CameraConfigs() {
    }

    public static CameraConfig ColorUtils() {
        return IsEnabledMessageCompanion;
    }
}
