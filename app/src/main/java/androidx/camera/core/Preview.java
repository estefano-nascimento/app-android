package androidx.camera.core;

import android.graphics.Rect;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.CameraCaptureCallback;
import androidx.camera.core.impl.CameraCaptureResult;
import androidx.camera.core.impl.CameraInfoInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.CaptureProcessor;
import androidx.camera.core.impl.CaptureStage;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.ConfigProvider;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.ImageInfoProcessor;
import androidx.camera.core.impl.ImageInputConfig;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.MutableConfig;
import androidx.camera.core.impl.MutableOptionsBundle;
import androidx.camera.core.impl.OptionsBundle;
import androidx.camera.core.impl.PreviewConfig;
import androidx.camera.core.impl.ReadableConfig;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.utils.Threads;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.camera.core.internal.CameraCaptureResultImageInfo;
import androidx.camera.core.internal.TargetConfig;
import androidx.camera.core.internal.ThreadConfig;
import com.dynatrace.android.agent.Global;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class Preview extends UseCase {
    private boolean FlutterError;
    private DeferrableSurface IsEnabledMessage;
    SurfaceRequest IsEnabledMessageCompanion;
    private SurfaceProvider ToggleMessage;
    private Size ToggleMessageCompanion;
    private Executor WakelockPlusApi;
    public static final Defaults ColorUtilsCompanion = new Defaults();
    private static final Executor ColorUtils = CameraXExecutors.ColorUtilsCompanion();

    public interface SurfaceProvider {
        void ColorUtils(SurfaceRequest surfaceRequest);
    }

    Preview(PreviewConfig previewConfig) {
        super(previewConfig);
        this.WakelockPlusApi = ColorUtils;
        this.FlutterError = false;
    }

    private SessionConfig.Builder ColorUtils(final String str, final PreviewConfig previewConfig, final Size size) {
        Threads.FlutterError();
        SessionConfig.Builder builderColorUtils = SessionConfig.Builder.ColorUtils(previewConfig);
        CaptureProcessor captureProcessor = (CaptureProcessor) previewConfig.IsEnabledMessageCompanion(PreviewConfig.IsEnabledMessageCompanion, (Object) null);
        DeferrableSurface deferrableSurface = this.IsEnabledMessage;
        if (deferrableSurface != null) {
            deferrableSurface.ColorUtils();
        }
        SurfaceRequest surfaceRequest = new SurfaceRequest(size, WakelockPlusApi(), captureProcessor != null);
        this.IsEnabledMessageCompanion = surfaceRequest;
        if (FlutterError()) {
            IsEnabledMessageCompanion();
        } else {
            this.FlutterError = true;
        }
        if (captureProcessor != null) {
            CaptureStage.DefaultCaptureStage defaultCaptureStage = new CaptureStage.DefaultCaptureStage();
            final HandlerThread handlerThread = new HandlerThread("CameraX-preview_processing");
            handlerThread.start();
            String string = Integer.toString(defaultCaptureStage.hashCode());
            ProcessingSurface processingSurface = new ProcessingSurface(size.getWidth(), size.getHeight(), ((Integer) ReadableConfig.CC.ColorUtilsCompanion(previewConfig, PreviewConfig.a_)).intValue(), new Handler(handlerThread.getLooper()), defaultCaptureStage, captureProcessor, surfaceRequest.IsEnabledMessageCompanion, string);
            CameraCaptureCallback cameraCaptureCallbackColorUtilsCompanion = processingSurface.ColorUtilsCompanion();
            builderColorUtils.ColorUtilsCompanion.IsEnabledMessageCompanion(cameraCaptureCallbackColorUtilsCompanion);
            builderColorUtils.FlutterError.add(cameraCaptureCallbackColorUtilsCompanion);
            Futures.ColorUtils(processingSurface.WakelockPlusApiCompanioncodec2).addListener(new Runnable() { // from class: androidx.camera.core.Preview$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    handlerThread.quitSafely();
                }
            }, CameraXExecutors.FlutterError());
            this.IsEnabledMessage = processingSurface;
            builderColorUtils.ColorUtilsCompanion.ColorUtilsCompanion.FlutterError(string, Integer.valueOf(defaultCaptureStage.FlutterError()));
        } else {
            ImageInfoProcessor imageInfoProcessor = (ImageInfoProcessor) previewConfig.IsEnabledMessageCompanion(PreviewConfig.ColorUtilsCompanion, (Object) null);
            if (imageInfoProcessor != null) {
                AnonymousClass1 anonymousClass1 = new CameraCaptureCallback() { // from class: androidx.camera.core.Preview.1
                    final /* synthetic */ ImageInfoProcessor IsEnabledMessage;

                    AnonymousClass1(ImageInfoProcessor imageInfoProcessor2) {
                        imageInfoProcessor = imageInfoProcessor2;
                    }

                    @Override // androidx.camera.core.impl.CameraCaptureCallback
                    public final void IsEnabledMessageCompanion(CameraCaptureResult cameraCaptureResult) {
                        super.IsEnabledMessageCompanion(cameraCaptureResult);
                        ImageInfoProcessor imageInfoProcessor2 = imageInfoProcessor;
                        new CameraCaptureResultImageInfo(cameraCaptureResult);
                        if (imageInfoProcessor2.ColorUtilsCompanion()) {
                            Preview preview = Preview.this;
                            Iterator<UseCase.StateChangeCallback> it = preview._BOUNDARY.iterator();
                            while (it.hasNext()) {
                                it.next().ColorUtilsCompanion(preview);
                            }
                        }
                    }
                };
                builderColorUtils.ColorUtilsCompanion.IsEnabledMessageCompanion(anonymousClass1);
                builderColorUtils.FlutterError.add(anonymousClass1);
            }
            this.IsEnabledMessage = surfaceRequest.IsEnabledMessageCompanion;
        }
        DeferrableSurface deferrableSurface2 = this.IsEnabledMessage;
        builderColorUtils.WakelockPlusApi.add(deferrableSurface2);
        builderColorUtils.ColorUtilsCompanion.IsEnabledMessageCompanion.add(deferrableSurface2);
        builderColorUtils.ColorUtils.add(new SessionConfig.ErrorListener() { // from class: androidx.camera.core.Preview$$ExternalSyntheticLambda1
            @Override // androidx.camera.core.impl.SessionConfig.ErrorListener
            public final void FlutterError(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
                this.FlutterError.IsEnabledMessageCompanion(str, previewConfig, size);
            }
        });
        return builderColorUtils;
    }

    /* JADX INFO: renamed from: androidx.camera.core.Preview$1 */
    class AnonymousClass1 extends CameraCaptureCallback {
        final /* synthetic */ ImageInfoProcessor IsEnabledMessage;

        AnonymousClass1(ImageInfoProcessor imageInfoProcessor2) {
            imageInfoProcessor = imageInfoProcessor2;
        }

        @Override // androidx.camera.core.impl.CameraCaptureCallback
        public final void IsEnabledMessageCompanion(CameraCaptureResult cameraCaptureResult) {
            super.IsEnabledMessageCompanion(cameraCaptureResult);
            ImageInfoProcessor imageInfoProcessor2 = imageInfoProcessor;
            new CameraCaptureResultImageInfo(cameraCaptureResult);
            if (imageInfoProcessor2.ColorUtilsCompanion()) {
                Preview preview = Preview.this;
                Iterator<UseCase.StateChangeCallback> it = preview._BOUNDARY.iterator();
                while (it.hasNext()) {
                    it.next().ColorUtilsCompanion(preview);
                }
            }
        }
    }

    final /* synthetic */ void IsEnabledMessageCompanion(String str, PreviewConfig previewConfig, Size size) {
        if (ColorUtilsCompanion(str)) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = ColorUtils(str, previewConfig, size).FlutterError();
            _CREATION();
        }
    }

    public final void IsEnabledMessageCompanion(int i) {
        if (IsEnabledMessage(i)) {
            IsEnabledMessageCompanion();
        }
    }

    private void IsEnabledMessageCompanion() {
        Rect rect;
        CameraInternal cameraInternalWakelockPlusApi = WakelockPlusApi();
        SurfaceProvider surfaceProvider = this.ToggleMessage;
        Size size = this.ToggleMessageCompanion;
        if (this._CREATION == null) {
            rect = size != null ? new Rect(0, 0, size.getWidth(), size.getHeight()) : null;
        } else {
            rect = this._CREATION;
        }
        SurfaceRequest surfaceRequest = this.IsEnabledMessageCompanion;
        if (cameraInternalWakelockPlusApi == null || surfaceProvider == null || rect == null) {
            return;
        }
        final SurfaceRequest.TransformationInfo transformationInfoIsEnabledMessageCompanion = SurfaceRequest.TransformationInfo.IsEnabledMessageCompanion(rect, cameraInternalWakelockPlusApi.WakelockPlusApi().FlutterError(((ImageOutputConfig) this.WakelockPlusApiCompanionExternalSyntheticLambda0).ColorUtils(0)), ((ImageOutputConfig) this.WakelockPlusApiCompanionExternalSyntheticLambda0).ColorUtils(0));
        surfaceRequest.WakelockPlusApiCompanion = transformationInfoIsEnabledMessageCompanion;
        final SurfaceRequest.TransformationInfoListener transformationInfoListener = surfaceRequest.WakelockPlusApi;
        if (transformationInfoListener != null) {
            surfaceRequest.ToggleMessageCompanion.execute(new Runnable() { // from class: androidx.camera.core.SurfaceRequest$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    transformationInfoListener.IsEnabledMessageCompanion(transformationInfoIsEnabledMessageCompanion);
                }
            });
        }
    }

    private boolean FlutterError() {
        final SurfaceRequest surfaceRequest = this.IsEnabledMessageCompanion;
        final SurfaceProvider surfaceProvider = this.ToggleMessage;
        if (surfaceProvider == null || surfaceRequest == null) {
            return false;
        }
        this.WakelockPlusApi.execute(new Runnable() { // from class: androidx.camera.core.Preview$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                surfaceProvider.ColorUtils(surfaceRequest);
            }
        });
        return true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Preview:");
        sb.append(ArtificialStackFrames());
        return sb.toString();
    }

    @Override // androidx.camera.core.UseCase
    public final UseCaseConfig<?> ColorUtils(boolean z, UseCaseConfigFactory useCaseConfigFactory) {
        Config configColorUtilsCompanion = useCaseConfigFactory.ColorUtilsCompanion(UseCaseConfigFactory.CaptureType.PREVIEW);
        if (z) {
            configColorUtilsCompanion = Config.CC.IsEnabledMessageCompanion(configColorUtilsCompanion, Defaults.ColorUtilsCompanion());
        }
        if (configColorUtilsCompanion == null) {
            return null;
        }
        return Builder.IsEnabledMessageCompanion(configColorUtilsCompanion).ColorUtilsCompanion();
    }

    @Override // androidx.camera.core.UseCase
    final UseCaseConfig<?> IsEnabledMessage(CameraInfoInternal cameraInfoInternal, UseCaseConfig.Builder<?, ?, ?> builder) {
        if (builder.IsEnabledMessage().IsEnabledMessageCompanion(PreviewConfig.IsEnabledMessageCompanion, (Object) null) != null) {
            builder.IsEnabledMessage().FlutterError(ImageInputConfig.a_, 35);
        } else {
            builder.IsEnabledMessage().FlutterError(ImageInputConfig.a_, 34);
        }
        return builder.ColorUtilsCompanion();
    }

    @Override // androidx.camera.core.UseCase
    public final UseCaseConfig.Builder<?, ?, ?> ColorUtils(Config config) {
        return Builder.IsEnabledMessageCompanion(config);
    }

    @Override // androidx.camera.core.UseCase
    public final void ColorUtils() {
        DeferrableSurface deferrableSurface = this.IsEnabledMessage;
        if (deferrableSurface != null) {
            deferrableSurface.ColorUtils();
        }
        this.IsEnabledMessageCompanion = null;
    }

    @Override // androidx.camera.core.UseCase
    protected final Size IsEnabledMessage(Size size) {
        this.ToggleMessageCompanion = size;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = ColorUtils(WakelockPlusApiCodec(), (PreviewConfig) this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.ToggleMessageCompanion).FlutterError();
        return size;
    }

    @Override // androidx.camera.core.UseCase
    public final void ColorUtils(Rect rect) {
        super.ColorUtils(rect);
        IsEnabledMessageCompanion();
    }

    public static final class Defaults implements ConfigProvider<PreviewConfig> {
        private static final PreviewConfig IsEnabledMessageCompanion;

        static {
            Builder builder = new Builder();
            builder.ColorUtilsCompanion.FlutterError(PreviewConfig.ArtificialStackFrames, 2);
            builder.ColorUtilsCompanion.FlutterError(PreviewConfig.g_, 0);
            IsEnabledMessageCompanion = new PreviewConfig(OptionsBundle.ColorUtils(builder.ColorUtilsCompanion));
        }

        public static PreviewConfig ColorUtilsCompanion() {
            return IsEnabledMessageCompanion;
        }
    }

    public static final class Builder implements UseCaseConfig.Builder<Preview, PreviewConfig, Builder>, ImageOutputConfig.Builder<Builder>, ThreadConfig.Builder<Builder> {
        final MutableOptionsBundle ColorUtilsCompanion;

        public Builder() {
            this(MutableOptionsBundle.ColorUtils());
        }

        private Builder(MutableOptionsBundle mutableOptionsBundle) {
            this.ColorUtilsCompanion = mutableOptionsBundle;
            Class cls = (Class) mutableOptionsBundle.IsEnabledMessageCompanion(TargetConfig.ICustomTabsCallback, (Object) null);
            if (cls != null && !cls.equals(Preview.class)) {
                StringBuilder sb = new StringBuilder("Invalid target class configuration for ");
                sb.append(this);
                sb.append(": ");
                sb.append(cls);
                throw new IllegalArgumentException(sb.toString());
            }
            mutableOptionsBundle.FlutterError(PreviewConfig.ICustomTabsCallback, Preview.class);
            if (mutableOptionsBundle.IsEnabledMessageCompanion(PreviewConfig._BOUNDARY, (Object) null) == null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Preview.class.getCanonicalName());
                sb2.append(Global.HYPHEN);
                sb2.append(UUID.randomUUID());
                mutableOptionsBundle.FlutterError(PreviewConfig._BOUNDARY, sb2.toString());
            }
        }

        static Builder IsEnabledMessageCompanion(Config config) {
            return new Builder(MutableOptionsBundle.ColorUtilsCompanion(config));
        }

        public final Preview ColorUtils() {
            if (this.ColorUtilsCompanion.IsEnabledMessageCompanion(PreviewConfig.g_, (Object) null) != null && this.ColorUtilsCompanion.IsEnabledMessageCompanion(PreviewConfig.h_, (Object) null) != null) {
                throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
            }
            return new Preview(new PreviewConfig(OptionsBundle.ColorUtils(this.ColorUtilsCompanion)));
        }

        @Override // androidx.camera.core.impl.UseCaseConfig.Builder
        public final /* synthetic */ UseCaseConfig ColorUtilsCompanion() {
            return new PreviewConfig(OptionsBundle.ColorUtils(this.ColorUtilsCompanion));
        }

        @Override // androidx.camera.core.impl.ImageOutputConfig.Builder
        public final /* bridge */ /* synthetic */ Builder FlutterError(Size size) {
            this.ColorUtilsCompanion.FlutterError(ImageOutputConfig.h_, size);
            return this;
        }

        @Override // androidx.camera.core.impl.ImageOutputConfig.Builder
        public final /* synthetic */ Builder ColorUtils(int i) {
            this.ColorUtilsCompanion.FlutterError(PreviewConfig.i_, Integer.valueOf(i));
            return this;
        }

        @Override // androidx.camera.core.ExtendableBuilder
        public final MutableConfig IsEnabledMessage() {
            return this.ColorUtilsCompanion;
        }
    }

    public final void IsEnabledMessage(SurfaceProvider surfaceProvider) {
        Executor executor = ColorUtils;
        Threads.FlutterError();
        if (surfaceProvider == null) {
            this.ToggleMessage = null;
            WakelockPlusApiCompanioncodec2();
            return;
        }
        this.ToggleMessage = surfaceProvider;
        this.WakelockPlusApi = executor;
        WakelockPlusApiCompanionExternalSyntheticLambda0();
        if (this.FlutterError) {
            if (FlutterError()) {
                IsEnabledMessageCompanion();
                this.FlutterError = false;
                return;
            }
            return;
        }
        if (this.Messages_gKt != null) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = ColorUtils(WakelockPlusApiCodec(), (PreviewConfig) this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.Messages_gKt).FlutterError();
            _CREATION();
        }
    }
}
