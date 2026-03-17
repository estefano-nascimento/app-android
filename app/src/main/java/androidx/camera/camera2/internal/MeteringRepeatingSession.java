package androidx.camera.camera2.internal;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.Logger;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.ImageInputConfig;
import androidx.camera.core.impl.ImmediateSurface;
import androidx.camera.core.impl.MutableOptionsBundle;
import androidx.camera.core.impl.ReadableConfig;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfig;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.camera.core.internal.TargetConfig;
import androidx.camera.core.internal.UseCaseEventConfig;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
class MeteringRepeatingSession {
    DeferrableSurface ColorUtils;
    final SessionConfig IsEnabledMessage;

    MeteringRepeatingSession(CameraCharacteristicsCompat cameraCharacteristicsCompat) {
        Size[] outputSizes;
        Size size;
        MeteringRepeatingConfig meteringRepeatingConfig = new MeteringRepeatingConfig();
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristicsCompat.IsEnabledMessageCompanion(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null || (outputSizes = streamConfigurationMap.getOutputSizes(34)) == null) {
            Logger.FlutterError();
            size = new Size(0, 0);
        } else {
            size = (Size) Collections.min(Arrays.asList(outputSizes), new Comparator() { // from class: androidx.camera.camera2.internal.MeteringRepeatingSession$$ExternalSyntheticLambda0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Size size2 = (Size) obj;
                    Size size3 = (Size) obj2;
                    return Long.signum((((long) size2.getWidth()) * ((long) size2.getHeight())) - (((long) size3.getWidth()) * ((long) size3.getHeight())));
                }
            });
        }
        Logger.ColorUtilsCompanion();
        surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
        final Surface surface = new Surface(surfaceTexture);
        SessionConfig.Builder builderColorUtils = SessionConfig.Builder.ColorUtils(meteringRepeatingConfig);
        builderColorUtils.ColorUtilsCompanion.FlutterError = 1;
        ImmediateSurface immediateSurface = new ImmediateSurface(surface);
        this.ColorUtils = immediateSurface;
        Futures.ColorUtils(Futures.ColorUtils(immediateSurface.WakelockPlusApiCompanioncodec2), new FutureCallback<Void>() { // from class: androidx.camera.camera2.internal.MeteringRepeatingSession.1
            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public final /* synthetic */ void IsEnabledMessageCompanion(Void r1) {
                surface.release();
                surfaceTexture.release();
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public final void FlutterError(Throwable th) {
                throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th);
            }
        }, CameraXExecutors.FlutterError());
        DeferrableSurface deferrableSurface = this.ColorUtils;
        builderColorUtils.WakelockPlusApi.add(deferrableSurface);
        builderColorUtils.ColorUtilsCompanion.IsEnabledMessageCompanion.add(deferrableSurface);
        this.IsEnabledMessage = builderColorUtils.FlutterError();
    }

    static class MeteringRepeatingConfig implements UseCaseConfig<UseCase> {
        private final Config ColorUtilsCompanion;

        MeteringRepeatingConfig() {
            MutableOptionsBundle mutableOptionsBundleColorUtils = MutableOptionsBundle.ColorUtils();
            mutableOptionsBundleColorUtils.FlutterError(UseCaseConfig.WakelockPlusApiCompanionExternalSyntheticLambda0, new Camera2SessionOptionUnpacker());
            this.ColorUtilsCompanion = mutableOptionsBundleColorUtils;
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

        @Override // androidx.camera.core.internal.UseCaseEventConfig
        public final /* synthetic */ UseCase.EventCallback ToggleMessageCompanion() {
            return UseCaseEventConfig.CC.IsEnabledMessage(this, null);
        }

        @Override // androidx.camera.core.internal.TargetConfig
        public final /* synthetic */ String ColorUtilsCompanion(String str) {
            return TargetConfig.CC.IsEnabledMessageCompanion(this, str);
        }

        @Override // androidx.camera.core.impl.UseCaseConfig
        public final /* synthetic */ int ToggleMessage() {
            return UseCaseConfig.CC.ColorUtils(this, 0);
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

        @Override // androidx.camera.core.impl.ImageInputConfig
        public final /* synthetic */ int WakelockPlusApiCompanion() {
            return ImageInputConfig.CC.ColorUtils(this);
        }

        @Override // androidx.camera.core.impl.UseCaseConfig
        public final /* synthetic */ SessionConfig IsEnabledMessage() {
            return UseCaseConfig.CC.ColorUtilsCompanion(this, null);
        }

        @Override // androidx.camera.core.impl.UseCaseConfig
        public final /* synthetic */ CaptureConfig FlutterError() {
            return UseCaseConfig.CC.IsEnabledMessageCompanion(this, (CaptureConfig) null);
        }

        @Override // androidx.camera.core.impl.ReadableConfig
        public final Config ColorUtils() {
            return this.ColorUtilsCompanion;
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

    static String ColorUtilsCompanion() {
        return "MeteringRepeating";
    }
}
