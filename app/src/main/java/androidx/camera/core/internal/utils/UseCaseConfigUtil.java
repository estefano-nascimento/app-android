package androidx.camera.core.internal.utils;

import android.util.Size;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.UseCaseConfig;
import androidx.camera.core.impl.utils.CameraOrientationUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class UseCaseConfigUtil {
    private UseCaseConfigUtil() {
    }

    public static void ColorUtilsCompanion(UseCaseConfig.Builder<?, ?, ?> builder, int i) {
        Size sizeWakelockPlusApiCompanioncodec2;
        ImageOutputConfig imageOutputConfig = (ImageOutputConfig) builder.ColorUtilsCompanion();
        int iColorUtils = imageOutputConfig.ColorUtils(-1);
        if (iColorUtils == -1 || iColorUtils != i) {
            ((ImageOutputConfig.Builder) builder).ColorUtils(i);
        }
        if (iColorUtils == -1 || i == -1 || iColorUtils == i) {
            return;
        }
        if (Math.abs(CameraOrientationUtil.IsEnabledMessageCompanion(i) - CameraOrientationUtil.IsEnabledMessageCompanion(iColorUtils)) % 180 != 90 || (sizeWakelockPlusApiCompanioncodec2 = imageOutputConfig.WakelockPlusApiCompanioncodec2()) == null) {
            return;
        }
        ((ImageOutputConfig.Builder) builder).FlutterError(new Size(sizeWakelockPlusApiCompanioncodec2.getHeight(), sizeWakelockPlusApiCompanioncodec2.getWidth()));
    }
}
