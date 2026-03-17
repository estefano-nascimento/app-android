package androidx.camera.camera2.internal;

import android.content.Context;
import android.graphics.Point;
import android.util.Size;
import android.view.WindowManager;
import androidx.camera.camera2.internal.compat.workaround.PreviewPixelHDRnet;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.MutableOptionsBundle;
import androidx.camera.core.impl.OptionsBundle;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;

/* JADX INFO: loaded from: classes6.dex */
public final class Camera2UseCaseConfigFactory implements UseCaseConfigFactory {
    private static final Size FlutterError = new Size(1920, 1080);
    final WindowManager ColorUtils;

    public Camera2UseCaseConfigFactory(Context context) {
        this.ColorUtils = (WindowManager) context.getSystemService("window");
    }

    @Override // androidx.camera.core.impl.UseCaseConfigFactory
    public final Config ColorUtilsCompanion(UseCaseConfigFactory.CaptureType captureType) {
        Size size;
        MutableOptionsBundle mutableOptionsBundleColorUtils = MutableOptionsBundle.ColorUtils();
        SessionConfig.Builder builder = new SessionConfig.Builder();
        builder.ColorUtilsCompanion.FlutterError = 1;
        if (captureType == UseCaseConfigFactory.CaptureType.PREVIEW) {
            PreviewPixelHDRnet.IsEnabledMessage(builder);
        }
        mutableOptionsBundleColorUtils.FlutterError(UseCaseConfig.WakelockPlusApiCodec, builder.FlutterError());
        mutableOptionsBundleColorUtils.FlutterError(UseCaseConfig.WakelockPlusApiCompanionExternalSyntheticLambda0, Camera2SessionOptionUnpacker.FlutterError);
        CaptureConfig.Builder builder2 = new CaptureConfig.Builder();
        int i = AnonymousClass1.ColorUtilsCompanion[captureType.ordinal()];
        if (i == 1) {
            builder2.FlutterError = 2;
        } else if (i == 2 || i == 3 || i == 4) {
            builder2.FlutterError = 1;
        }
        mutableOptionsBundleColorUtils.FlutterError(UseCaseConfig.WakelockPlusApiCompanioncodec2, builder2.FlutterError());
        mutableOptionsBundleColorUtils.FlutterError(UseCaseConfig.WakelockPlusApiCompanionExternalSyntheticLambda1, captureType == UseCaseConfigFactory.CaptureType.IMAGE_CAPTURE ? ImageCaptureOptionUnpacker.FlutterError : Camera2CaptureOptionUnpacker.IsEnabledMessage);
        if (captureType == UseCaseConfigFactory.CaptureType.PREVIEW) {
            Config.Option<Size> option = ImageOutputConfig.c_;
            Point point = new Point();
            this.ColorUtils.getDefaultDisplay().getRealSize(point);
            if (point.x > point.y) {
                size = new Size(point.x, point.y);
            } else {
                size = new Size(point.y, point.x);
            }
            int width = size.getWidth();
            int height = size.getHeight();
            Size size2 = FlutterError;
            if (width * height > size2.getWidth() * size2.getHeight()) {
                size = size2;
            }
            mutableOptionsBundleColorUtils.FlutterError(option, size);
        }
        mutableOptionsBundleColorUtils.FlutterError(ImageOutputConfig.i_, Integer.valueOf(this.ColorUtils.getDefaultDisplay().getRotation()));
        return OptionsBundle.ColorUtils(mutableOptionsBundleColorUtils);
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.internal.Camera2UseCaseConfigFactory$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ColorUtilsCompanion;

        static {
            int[] iArr = new int[UseCaseConfigFactory.CaptureType.values().length];
            ColorUtilsCompanion = iArr;
            try {
                iArr[UseCaseConfigFactory.CaptureType.IMAGE_CAPTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtilsCompanion[UseCaseConfigFactory.CaptureType.PREVIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ColorUtilsCompanion[UseCaseConfigFactory.CaptureType.IMAGE_ANALYSIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ColorUtilsCompanion[UseCaseConfigFactory.CaptureType.VIDEO_CAPTURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }
}
