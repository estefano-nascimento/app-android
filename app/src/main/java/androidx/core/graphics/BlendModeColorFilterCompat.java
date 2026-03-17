package androidx.core.graphics;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import androidx.core.graphics.BlendModeUtils;

/* JADX INFO: loaded from: classes2.dex */
public class BlendModeColorFilterCompat {
    public static ColorFilter ColorUtilsCompanion(int i, BlendModeCompat blendModeCompat) {
        if (Build.VERSION.SDK_INT >= 29) {
            Object objIsEnabledMessage = BlendModeUtils.Api29Impl.IsEnabledMessage(blendModeCompat);
            if (objIsEnabledMessage != null) {
                return Api29Impl.FlutterError(i, objIsEnabledMessage);
            }
            return null;
        }
        PorterDuff.Mode modeIsEnabledMessageCompanion = BlendModeUtils.IsEnabledMessageCompanion(blendModeCompat);
        if (modeIsEnabledMessageCompanion != null) {
            return new PorterDuffColorFilter(i, modeIsEnabledMessageCompanion);
        }
        return null;
    }

    private BlendModeColorFilterCompat() {
    }

    static class Api29Impl {
        private Api29Impl() {
        }

        static ColorFilter FlutterError(int i, Object obj) {
            return new BlendModeColorFilter(i, (BlendMode) obj);
        }
    }
}
