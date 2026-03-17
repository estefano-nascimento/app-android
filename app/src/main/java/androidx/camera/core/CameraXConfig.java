package androidx.camera.core;

import android.os.Handler;
import androidx.camera.core.impl.CameraDeviceSurfaceManager;
import androidx.camera.core.impl.CameraFactory;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.MutableOptionsBundle;
import androidx.camera.core.impl.OptionsBundle;
import androidx.camera.core.impl.ReadableConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.internal.TargetConfig;
import com.dynatrace.android.agent.Global;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public final class CameraXConfig implements TargetConfig<CameraX> {
    final OptionsBundle ToggleMessage;
    public static final Config.Option<CameraFactory.Provider> ColorUtilsCompanion = Config.Option.IsEnabledMessageCompanion("camerax.core.appConfig.cameraFactoryProvider", CameraFactory.Provider.class);
    public static final Config.Option<CameraDeviceSurfaceManager.Provider> IsEnabledMessageCompanion = Config.Option.IsEnabledMessageCompanion("camerax.core.appConfig.deviceSurfaceManagerProvider", CameraDeviceSurfaceManager.Provider.class);
    public static final Config.Option<UseCaseConfigFactory.Provider> Messages_gKt = Config.Option.IsEnabledMessageCompanion("camerax.core.appConfig.useCaseConfigFactoryProvider", UseCaseConfigFactory.Provider.class);
    static final Config.Option<Executor> ColorUtils = Config.Option.IsEnabledMessageCompanion("camerax.core.appConfig.cameraExecutor", Executor.class);
    static final Config.Option<Handler> ToggleMessageCompanion = Config.Option.IsEnabledMessageCompanion("camerax.core.appConfig.schedulerHandler", Handler.class);
    static final Config.Option<Integer> IsEnabledMessage = Config.Option.IsEnabledMessageCompanion("camerax.core.appConfig.minimumLoggingLevel", Integer.TYPE);
    static final Config.Option<CameraSelector> FlutterError = Config.Option.IsEnabledMessageCompanion("camerax.core.appConfig.availableCamerasLimiter", CameraSelector.class);

    public interface Provider {
        CameraXConfig getCameraXConfig();
    }

    public CameraXConfig(OptionsBundle optionsBundle) {
        this.ToggleMessage = optionsBundle;
    }

    public static final class Builder implements TargetConfig.Builder<CameraX, Builder> {
        public final MutableOptionsBundle ColorUtils;

        public Builder() {
            this(MutableOptionsBundle.ColorUtils());
        }

        private Builder(MutableOptionsBundle mutableOptionsBundle) {
            this.ColorUtils = mutableOptionsBundle;
            Class cls = (Class) mutableOptionsBundle.IsEnabledMessageCompanion(TargetConfig.ICustomTabsCallback, (Object) null);
            if (cls != null && !cls.equals(CameraX.class)) {
                StringBuilder sb = new StringBuilder("Invalid target class configuration for ");
                sb.append(this);
                sb.append(": ");
                sb.append(cls);
                throw new IllegalArgumentException(sb.toString());
            }
            mutableOptionsBundle.FlutterError(TargetConfig.ICustomTabsCallback, CameraX.class);
            if (mutableOptionsBundle.IsEnabledMessageCompanion(TargetConfig._BOUNDARY, (Object) null) == null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(CameraX.class.getCanonicalName());
                sb2.append(Global.HYPHEN);
                sb2.append(UUID.randomUUID());
                mutableOptionsBundle.FlutterError(TargetConfig._BOUNDARY, sb2.toString());
            }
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

    @Override // androidx.camera.core.internal.TargetConfig
    public final /* synthetic */ String ColorUtilsCompanion(String str) {
        return TargetConfig.CC.IsEnabledMessageCompanion(this, str);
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
