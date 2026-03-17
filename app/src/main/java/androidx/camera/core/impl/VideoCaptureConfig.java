package androidx.camera.core.impl;

import android.util.Size;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.UseCase;
import androidx.camera.core.VideoCapture;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.ReadableConfig;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfig;
import androidx.camera.core.internal.TargetConfig;
import androidx.camera.core.internal.ThreadConfig;
import androidx.camera.core.internal.UseCaseEventConfig;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class VideoCaptureConfig implements UseCaseConfig<VideoCapture>, ImageOutputConfig, ThreadConfig {
    private final OptionsBundle _CREATION;
    public static final Config.Option<Integer> WakelockPlusApiCompanion = Config.Option.IsEnabledMessageCompanion("camerax.core.videoCapture.recordingFrameRate", Integer.TYPE);
    public static final Config.Option<Integer> ToggleMessageCompanion = Config.Option.IsEnabledMessageCompanion("camerax.core.videoCapture.bitRate", Integer.TYPE);
    public static final Config.Option<Integer> WakelockPlusApi = Config.Option.IsEnabledMessageCompanion("camerax.core.videoCapture.intraFrameInterval", Integer.TYPE);
    public static final Config.Option<Integer> IsEnabledMessageCompanion = Config.Option.IsEnabledMessageCompanion("camerax.core.videoCapture.audioBitRate", Integer.TYPE);
    public static final Config.Option<Integer> ColorUtils = Config.Option.IsEnabledMessageCompanion("camerax.core.videoCapture.audioSampleRate", Integer.TYPE);
    public static final Config.Option<Integer> ColorUtilsCompanion = Config.Option.IsEnabledMessageCompanion("camerax.core.videoCapture.audioChannelCount", Integer.TYPE);
    public static final Config.Option<Integer> IsEnabledMessage = Config.Option.IsEnabledMessageCompanion("camerax.core.videoCapture.audioRecordSource", Integer.TYPE);
    public static final Config.Option<Integer> FlutterError = Config.Option.IsEnabledMessageCompanion("camerax.core.videoCapture.audioMinBufferSize", Integer.TYPE);

    @Override // androidx.camera.core.impl.ImageInputConfig
    public final int WakelockPlusApiCompanion() {
        return 34;
    }

    public VideoCaptureConfig(OptionsBundle optionsBundle) {
        this._CREATION = optionsBundle;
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

    @Override // androidx.camera.core.impl.ImageOutputConfig
    public final /* synthetic */ boolean _CREATION() {
        return ImageOutputConfig.CC.ColorUtilsCompanion(this);
    }

    @Override // androidx.camera.core.internal.UseCaseEventConfig
    public final /* synthetic */ UseCase.EventCallback ToggleMessageCompanion() {
        return UseCaseEventConfig.CC.IsEnabledMessage(this, null);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    public final /* synthetic */ int ColorUtils(int i) {
        return ImageOutputConfig.CC.IsEnabledMessageCompanion(this, i);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    public final /* synthetic */ Size WakelockPlusApiCompanioncodec2() {
        return ImageOutputConfig.CC.ColorUtilsCompanion(this, null);
    }

    @Override // androidx.camera.core.internal.TargetConfig
    public final /* synthetic */ String ColorUtilsCompanion(String str) {
        return TargetConfig.CC.IsEnabledMessageCompanion(this, str);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    public final /* synthetic */ int ArtificialStackFrames() {
        return ImageOutputConfig.CC.FlutterError(this);
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    public final /* synthetic */ int ToggleMessage() {
        return UseCaseConfig.CC.ColorUtils(this, 0);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    public final /* synthetic */ List WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return ImageOutputConfig.CC.FlutterError(this, null);
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    public final /* synthetic */ SessionConfig.OptionUnpacker WakelockPlusApi() {
        return UseCaseConfig.CC.IsEnabledMessageCompanion(this, (SessionConfig.OptionUnpacker) null);
    }

    @Override // androidx.camera.core.impl.Config
    public final /* synthetic */ Set IsEnabledMessageCompanion(Config.Option option) {
        return ReadableConfig.CC.FlutterError(this, option);
    }

    @Override // androidx.camera.core.impl.ReadableConfig, androidx.camera.core.impl.Config
    public final /* synthetic */ Config.OptionPriority IsEnabledMessage(Config.Option option) {
        return ReadableConfig.CC.ColorUtils(this, option);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    public final /* synthetic */ Size WakelockPlusApiCodec() {
        return ImageOutputConfig.CC.IsEnabledMessageCompanion(this, (Size) null);
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    public final /* synthetic */ SessionConfig IsEnabledMessage() {
        return UseCaseConfig.CC.ColorUtilsCompanion(this, null);
    }

    @Override // androidx.camera.core.impl.ImageOutputConfig
    public final /* synthetic */ Size WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return ImageOutputConfig.CC.IsEnabledMessage(this, null);
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    public final /* synthetic */ CaptureConfig FlutterError() {
        return UseCaseConfig.CC.IsEnabledMessageCompanion(this, (CaptureConfig) null);
    }

    @Override // androidx.camera.core.impl.ReadableConfig
    public final Config ColorUtils() {
        return this._CREATION;
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    public final /* synthetic */ CaptureConfig.OptionUnpacker IsEnabledMessageCompanion() {
        return UseCaseConfig.CC.ColorUtils(this, (CaptureConfig.OptionUnpacker) null);
    }

    @Override // androidx.camera.core.impl.UseCaseConfig
    public final /* synthetic */ CameraSelector ColorUtilsCompanion() {
        return UseCaseConfig.CC.IsEnabledMessageCompanion(this, (CameraSelector) null);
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
