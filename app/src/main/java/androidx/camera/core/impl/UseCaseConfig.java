package androidx.camera.core.impl;

import androidx.camera.core.CameraSelector;
import androidx.camera.core.ExtendableBuilder;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.internal.TargetConfig;
import androidx.camera.core.internal.UseCaseEventConfig;

/* JADX INFO: loaded from: classes2.dex */
public interface UseCaseConfig<T extends UseCase> extends TargetConfig<T>, UseCaseEventConfig, ImageInputConfig {
    public static final Config.Option<SessionConfig> WakelockPlusApiCodec = Config.Option.IsEnabledMessageCompanion("camerax.core.useCase.defaultSessionConfig", SessionConfig.class);
    public static final Config.Option<CaptureConfig> WakelockPlusApiCompanioncodec2 = Config.Option.IsEnabledMessageCompanion("camerax.core.useCase.defaultCaptureConfig", CaptureConfig.class);
    public static final Config.Option<SessionConfig.OptionUnpacker> WakelockPlusApiCompanionExternalSyntheticLambda0 = Config.Option.IsEnabledMessageCompanion("camerax.core.useCase.sessionConfigUnpacker", SessionConfig.OptionUnpacker.class);
    public static final Config.Option<CaptureConfig.OptionUnpacker> WakelockPlusApiCompanionExternalSyntheticLambda1 = Config.Option.IsEnabledMessageCompanion("camerax.core.useCase.captureConfigUnpacker", CaptureConfig.OptionUnpacker.class);
    public static final Config.Option<Integer> ArtificialStackFrames = Config.Option.IsEnabledMessageCompanion("camerax.core.useCase.surfaceOccupancyPriority", Integer.TYPE);
    public static final Config.Option<CameraSelector> ToggleMessage = Config.Option.IsEnabledMessageCompanion("camerax.core.useCase.cameraSelector", CameraSelector.class);

    public interface Builder<T extends UseCase, C extends UseCaseConfig<T>, B> extends TargetConfig.Builder<T, B>, ExtendableBuilder<T>, UseCaseEventConfig.Builder<B> {
        C ColorUtilsCompanion();
    }

    CameraSelector ColorUtilsCompanion();

    CaptureConfig FlutterError();

    SessionConfig IsEnabledMessage();

    CaptureConfig.OptionUnpacker IsEnabledMessageCompanion();

    int ToggleMessage();

    SessionConfig.OptionUnpacker WakelockPlusApi();

    /* JADX INFO: renamed from: androidx.camera.core.impl.UseCaseConfig$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static SessionConfig ColorUtilsCompanion(UseCaseConfig useCaseConfig, SessionConfig sessionConfig) {
            return (SessionConfig) useCaseConfig.IsEnabledMessageCompanion(UseCaseConfig.WakelockPlusApiCodec, (Object) null);
        }

        public static CaptureConfig IsEnabledMessageCompanion(UseCaseConfig useCaseConfig, CaptureConfig captureConfig) {
            return (CaptureConfig) useCaseConfig.IsEnabledMessageCompanion(UseCaseConfig.WakelockPlusApiCompanioncodec2, (Object) null);
        }

        public static SessionConfig.OptionUnpacker IsEnabledMessageCompanion(UseCaseConfig useCaseConfig, SessionConfig.OptionUnpacker optionUnpacker) {
            return (SessionConfig.OptionUnpacker) useCaseConfig.IsEnabledMessageCompanion(UseCaseConfig.WakelockPlusApiCompanionExternalSyntheticLambda0, (Object) null);
        }

        public static CaptureConfig.OptionUnpacker ColorUtils(UseCaseConfig useCaseConfig, CaptureConfig.OptionUnpacker optionUnpacker) {
            return (CaptureConfig.OptionUnpacker) useCaseConfig.IsEnabledMessageCompanion(UseCaseConfig.WakelockPlusApiCompanionExternalSyntheticLambda1, (Object) null);
        }

        public static int ColorUtils(UseCaseConfig useCaseConfig, int i) {
            return ((Integer) useCaseConfig.IsEnabledMessageCompanion((Config.Option<int>) UseCaseConfig.ArtificialStackFrames, 0)).intValue();
        }

        public static CameraSelector IsEnabledMessageCompanion(UseCaseConfig useCaseConfig, CameraSelector cameraSelector) {
            return (CameraSelector) useCaseConfig.IsEnabledMessageCompanion(UseCaseConfig.ToggleMessage, (Object) null);
        }
    }
}
