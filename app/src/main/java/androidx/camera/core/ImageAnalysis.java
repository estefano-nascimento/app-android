package androidx.camera.core;

import android.util.Size;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.ConfigProvider;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.ImageAnalysisConfig;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.ImmediateSurface;
import androidx.camera.core.impl.MutableConfig;
import androidx.camera.core.impl.MutableOptionsBundle;
import androidx.camera.core.impl.OptionsBundle;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.utils.Threads;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.camera.core.internal.TargetConfig;
import androidx.camera.core.internal.ThreadConfig;
import androidx.core.util.Preconditions;
import com.dynatrace.android.agent.Global;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class ImageAnalysis extends UseCase {
    public static final Defaults IsEnabledMessageCompanion = new Defaults();
    final ImageAnalysisAbstractAnalyzer ColorUtils;
    private DeferrableSurface FlutterError;

    /* JADX INFO: loaded from: classes6.dex */
    public interface Analyzer {
        void ColorUtils(ImageProxy imageProxy);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface BackpressureStrategy {
    }

    private SessionConfig.Builder IsEnabledMessageCompanion(final String str, final ImageAnalysisConfig imageAnalysisConfig, final Size size) {
        SafeCloseImageReaderProxy safeCloseImageReaderProxy;
        Threads.FlutterError();
        Executor executor = (Executor) Preconditions.IsEnabledMessage(ThreadConfig.CC.FlutterError(imageAnalysisConfig, CameraXExecutors.ColorUtils()));
        int iIntValue = ((Integer) ((ImageAnalysisConfig) this.WakelockPlusApiCompanionExternalSyntheticLambda0).IsEnabledMessageCompanion((Config.Option) ImageAnalysisConfig.ColorUtils, (Object) 0)).intValue() == 1 ? ((Integer) ((ImageAnalysisConfig) this.WakelockPlusApiCompanionExternalSyntheticLambda0).IsEnabledMessageCompanion((Config.Option) ImageAnalysisConfig.IsEnabledMessage, (Object) 6)).intValue() : 4;
        if (((ImageReaderProxyProvider) imageAnalysisConfig.IsEnabledMessageCompanion(ImageAnalysisConfig.FlutterError, (Object) null)) == null) {
            safeCloseImageReaderProxy = new SafeCloseImageReaderProxy(ImageReaderProxys.IsEnabledMessageCompanion(size.getWidth(), size.getHeight(), this.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion(), iIntValue));
        } else {
            ImageReaderProxyProvider imageReaderProxyProvider = (ImageReaderProxyProvider) imageAnalysisConfig.IsEnabledMessageCompanion(ImageAnalysisConfig.FlutterError, (Object) null);
            size.getWidth();
            size.getHeight();
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion();
            safeCloseImageReaderProxy = new SafeCloseImageReaderProxy(imageReaderProxyProvider.IsEnabledMessageCompanion());
        }
        CameraInternal cameraInternalWakelockPlusApi = WakelockPlusApi();
        if (cameraInternalWakelockPlusApi != null) {
            this.ColorUtils.IsEnabledMessage = cameraInternalWakelockPlusApi.WakelockPlusApi().FlutterError(((ImageOutputConfig) this.WakelockPlusApiCompanionExternalSyntheticLambda0).ColorUtils(0));
        }
        safeCloseImageReaderProxy.IsEnabledMessage(this.ColorUtils, executor);
        SessionConfig.Builder builderColorUtils = SessionConfig.Builder.ColorUtils(imageAnalysisConfig);
        DeferrableSurface deferrableSurface = this.FlutterError;
        if (deferrableSurface != null) {
            deferrableSurface.ColorUtils();
        }
        ImmediateSurface immediateSurface = new ImmediateSurface(safeCloseImageReaderProxy.Messages_gKt());
        this.FlutterError = immediateSurface;
        Futures.ColorUtils(immediateSurface.WakelockPlusApiCompanioncodec2).addListener(new ImageAnalysis$$ExternalSyntheticLambda0(safeCloseImageReaderProxy), CameraXExecutors.ColorUtilsCompanion());
        DeferrableSurface deferrableSurface2 = this.FlutterError;
        builderColorUtils.WakelockPlusApi.add(deferrableSurface2);
        builderColorUtils.ColorUtilsCompanion.IsEnabledMessageCompanion.add(deferrableSurface2);
        builderColorUtils.ColorUtils.add(new SessionConfig.ErrorListener() { // from class: androidx.camera.core.ImageAnalysis$$ExternalSyntheticLambda1
            @Override // androidx.camera.core.impl.SessionConfig.ErrorListener
            public final void FlutterError(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
                this.ColorUtilsCompanion.ColorUtilsCompanion(str, imageAnalysisConfig, size);
            }
        });
        return builderColorUtils;
    }

    public final void ColorUtils(int i) {
        CameraInternal cameraInternalWakelockPlusApi;
        if (!IsEnabledMessage(i) || (cameraInternalWakelockPlusApi = WakelockPlusApi()) == null) {
            return;
        }
        this.ColorUtils.IsEnabledMessage = cameraInternalWakelockPlusApi.WakelockPlusApi().FlutterError(((ImageOutputConfig) this.WakelockPlusApiCompanionExternalSyntheticLambda0).ColorUtils(0));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageAnalysis:");
        sb.append(ArtificialStackFrames());
        return sb.toString();
    }

    @Override // androidx.camera.core.UseCase
    public final UseCaseConfig<?> ColorUtils(boolean z, UseCaseConfigFactory useCaseConfigFactory) {
        Config configColorUtilsCompanion = useCaseConfigFactory.ColorUtilsCompanion(UseCaseConfigFactory.CaptureType.IMAGE_ANALYSIS);
        if (z) {
            configColorUtilsCompanion = Config.CC.IsEnabledMessageCompanion(configColorUtilsCompanion, Defaults.ColorUtilsCompanion());
        }
        if (configColorUtilsCompanion == null) {
            return null;
        }
        return Builder.ColorUtils(configColorUtilsCompanion).ColorUtilsCompanion();
    }

    @Override // androidx.camera.core.UseCase
    public final void ColorUtilsCompanion() {
        this.ColorUtils.IsEnabledMessageCompanion();
    }

    @Override // androidx.camera.core.UseCase
    public final UseCaseConfig.Builder<?, ?, ?> ColorUtils(Config config) {
        return Builder.ColorUtils(config);
    }

    public static final class Defaults implements ConfigProvider<ImageAnalysisConfig> {
        private static final Size ColorUtilsCompanion;
        private static final ImageAnalysisConfig IsEnabledMessage;
        private static final Size IsEnabledMessageCompanion;

        static {
            Size size = new Size(640, 480);
            IsEnabledMessageCompanion = size;
            Size size2 = new Size(1920, 1080);
            ColorUtilsCompanion = size2;
            Builder builder = new Builder();
            builder.IsEnabledMessage.FlutterError(ImageOutputConfig.b_, size);
            builder.IsEnabledMessage.FlutterError(ImageOutputConfig.c_, size2);
            builder.IsEnabledMessage.FlutterError(UseCaseConfig.ArtificialStackFrames, 1);
            builder.IsEnabledMessage.FlutterError(ImageOutputConfig.g_, 0);
            IsEnabledMessage = new ImageAnalysisConfig(OptionsBundle.ColorUtils(builder.IsEnabledMessage));
        }

        public static ImageAnalysisConfig ColorUtilsCompanion() {
            return IsEnabledMessage;
        }
    }

    public static final class Builder implements ImageOutputConfig.Builder<Builder>, ThreadConfig.Builder<Builder>, UseCaseConfig.Builder<ImageAnalysis, ImageAnalysisConfig, Builder> {
        final MutableOptionsBundle IsEnabledMessage;

        public Builder() {
            this(MutableOptionsBundle.ColorUtils());
        }

        private Builder(MutableOptionsBundle mutableOptionsBundle) {
            this.IsEnabledMessage = mutableOptionsBundle;
            Class cls = (Class) mutableOptionsBundle.IsEnabledMessageCompanion(TargetConfig.ICustomTabsCallback, (Object) null);
            if (cls != null && !cls.equals(ImageAnalysis.class)) {
                StringBuilder sb = new StringBuilder("Invalid target class configuration for ");
                sb.append(this);
                sb.append(": ");
                sb.append(cls);
                throw new IllegalArgumentException(sb.toString());
            }
            mutableOptionsBundle.FlutterError(UseCaseConfig.ICustomTabsCallback, ImageAnalysis.class);
            if (mutableOptionsBundle.IsEnabledMessageCompanion(UseCaseConfig._BOUNDARY, (Object) null) == null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(ImageAnalysis.class.getCanonicalName());
                sb2.append(Global.HYPHEN);
                sb2.append(UUID.randomUUID());
                mutableOptionsBundle.FlutterError(UseCaseConfig._BOUNDARY, sb2.toString());
            }
        }

        static Builder ColorUtils(Config config) {
            return new Builder(MutableOptionsBundle.ColorUtilsCompanion(config));
        }

        @Override // androidx.camera.core.impl.UseCaseConfig.Builder
        public final /* synthetic */ UseCaseConfig ColorUtilsCompanion() {
            return new ImageAnalysisConfig(OptionsBundle.ColorUtils(this.IsEnabledMessage));
        }

        @Override // androidx.camera.core.impl.ImageOutputConfig.Builder
        public final /* bridge */ /* synthetic */ Builder FlutterError(Size size) {
            this.IsEnabledMessage.FlutterError(ImageOutputConfig.h_, size);
            return this;
        }

        @Override // androidx.camera.core.impl.ImageOutputConfig.Builder
        public final /* synthetic */ Builder ColorUtils(int i) {
            this.IsEnabledMessage.FlutterError(ImageOutputConfig.i_, Integer.valueOf(i));
            return this;
        }

        @Override // androidx.camera.core.ExtendableBuilder
        public final MutableConfig IsEnabledMessage() {
            return this.IsEnabledMessage;
        }
    }

    final /* synthetic */ void ColorUtilsCompanion(String str, ImageAnalysisConfig imageAnalysisConfig, Size size) {
        Threads.FlutterError();
        DeferrableSurface deferrableSurface = this.FlutterError;
        if (deferrableSurface != null) {
            deferrableSurface.ColorUtils();
            this.FlutterError = null;
        }
        this.ColorUtils.FlutterError();
        if (ColorUtilsCompanion(str)) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = IsEnabledMessageCompanion(str, imageAnalysisConfig, size).FlutterError();
            _CREATION();
        }
    }

    @Override // androidx.camera.core.UseCase
    public final void ColorUtils() {
        Threads.FlutterError();
        DeferrableSurface deferrableSurface = this.FlutterError;
        if (deferrableSurface != null) {
            deferrableSurface.ColorUtils();
            this.FlutterError = null;
        }
        this.ColorUtils.ColorUtilsCompanion();
    }

    @Override // androidx.camera.core.UseCase
    protected final Size IsEnabledMessage(Size size) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = IsEnabledMessageCompanion(WakelockPlusApiCodec(), (ImageAnalysisConfig) this.WakelockPlusApiCompanionExternalSyntheticLambda0, size).FlutterError();
        return size;
    }
}
