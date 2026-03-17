package androidx.camera.camera2.internal;

import androidx.camera.camera2.impl.Camera2ImplConfig;
import androidx.camera.camera2.internal.compat.workaround.ImageCapturePixelHDRPlus;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.impl.ImageCaptureConfig;
import androidx.camera.core.impl.OptionsBundle;
import androidx.camera.core.impl.ReadableConfig;
import androidx.camera.core.impl.UseCaseConfig;

/* JADX INFO: loaded from: classes6.dex */
final class ImageCaptureOptionUnpacker extends Camera2CaptureOptionUnpacker {
    static final ImageCaptureOptionUnpacker FlutterError = new ImageCaptureOptionUnpacker(new ImageCapturePixelHDRPlus());
    private final ImageCapturePixelHDRPlus ColorUtilsCompanion;

    private ImageCaptureOptionUnpacker(ImageCapturePixelHDRPlus imageCapturePixelHDRPlus) {
        this.ColorUtilsCompanion = imageCapturePixelHDRPlus;
    }

    @Override // androidx.camera.camera2.internal.Camera2CaptureOptionUnpacker, androidx.camera.core.impl.CaptureConfig.OptionUnpacker
    public final void ColorUtilsCompanion(UseCaseConfig<?> useCaseConfig, CaptureConfig.Builder builder) {
        super.ColorUtilsCompanion(useCaseConfig, builder);
        if (!(useCaseConfig instanceof ImageCaptureConfig)) {
            throw new IllegalArgumentException("config is not ImageCaptureConfig");
        }
        ImageCaptureConfig imageCaptureConfig = (ImageCaptureConfig) useCaseConfig;
        Camera2ImplConfig.Builder builder2 = new Camera2ImplConfig.Builder();
        if (imageCaptureConfig.ColorUtils(ImageCaptureConfig.ColorUtilsCompanion)) {
            ImageCapturePixelHDRPlus.ColorUtils(((Integer) ReadableConfig.CC.ColorUtilsCompanion(imageCaptureConfig, ImageCaptureConfig.ColorUtilsCompanion)).intValue(), builder2);
        }
        builder.IsEnabledMessageCompanion(new Camera2ImplConfig(OptionsBundle.ColorUtils(builder2.ColorUtils)));
    }
}
