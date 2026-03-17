package androidx.camera.camera2.interop;

import androidx.camera.camera2.interop.CaptureRequestOptions;
import androidx.camera.core.ExtendableBuilder;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.MutableConfig;
import androidx.camera.core.impl.MutableOptionsBundle;
import androidx.camera.core.impl.ReadableConfig;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class CaptureRequestOptions implements ReadableConfig {
    public final Config ToggleMessage;

    public CaptureRequestOptions(Config config) {
        this.ToggleMessage = config;
    }

    public static final class Builder implements ExtendableBuilder<CaptureRequestOptions> {
        public final MutableOptionsBundle IsEnabledMessageCompanion = MutableOptionsBundle.ColorUtils();

        public static Builder FlutterError(final Config config) {
            final Builder builder = new Builder();
            config.IsEnabledMessageCompanion("camera2.captureRequest.option.", new Config.OptionMatcher() { // from class: androidx.camera.camera2.interop.CaptureRequestOptions$Builder$$ExternalSyntheticLambda0
                @Override // androidx.camera.core.impl.Config.OptionMatcher
                public final boolean ColorUtils(Config.Option option) {
                    return CaptureRequestOptions.Builder.IsEnabledMessage(this.ColorUtilsCompanion, config, option);
                }
            });
            return builder;
        }

        static /* synthetic */ boolean IsEnabledMessage(Builder builder, Config config, Config.Option option) {
            builder.IsEnabledMessageCompanion.ColorUtilsCompanion(option, config.IsEnabledMessage(option), config.FlutterError(option));
            return true;
        }

        @Override // androidx.camera.core.ExtendableBuilder
        public final MutableConfig IsEnabledMessage() {
            return this.IsEnabledMessageCompanion;
        }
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

    @Override // androidx.camera.core.impl.Config
    public final /* synthetic */ Set IsEnabledMessageCompanion(Config.Option option) {
        return ReadableConfig.CC.FlutterError(this, option);
    }

    @Override // androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    public final /* synthetic */ Config.OptionPriority IsEnabledMessage(Config.Option option) {
        return ReadableConfig.CC.ColorUtils(this, option);
    }

    @Override // androidx.camera.core.impl.ReadableConfig
    public final Config ColorUtils() {
        return this.ToggleMessage;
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
