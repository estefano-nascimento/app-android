package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.common.base.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class ThumbRating extends Rating {
    private final boolean ColorUtilsCompanion;
    private final boolean IsEnabledMessageCompanion;
    private static final String IsEnabledMessage = Util.WakelockPlusApi(1);
    private static final String FlutterError = Util.WakelockPlusApi(2);

    public ThumbRating() {
        this.IsEnabledMessageCompanion = false;
        this.ColorUtilsCompanion = false;
    }

    private ThumbRating(boolean z) {
        this.IsEnabledMessageCompanion = true;
        this.ColorUtilsCompanion = z;
    }

    public final int hashCode() {
        return Objects.hashCode(Boolean.valueOf(this.IsEnabledMessageCompanion), Boolean.valueOf(this.ColorUtilsCompanion));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ThumbRating)) {
            return false;
        }
        ThumbRating thumbRating = (ThumbRating) obj;
        return this.ColorUtilsCompanion == thumbRating.ColorUtilsCompanion && this.IsEnabledMessageCompanion == thumbRating.IsEnabledMessageCompanion;
    }

    public static ThumbRating ColorUtilsCompanion(Bundle bundle) {
        Assertions.ColorUtilsCompanion(bundle.getInt(ColorUtils, -1) == 3);
        if (bundle.getBoolean(IsEnabledMessage, false)) {
            return new ThumbRating(bundle.getBoolean(FlutterError, false));
        }
        return new ThumbRating();
    }
}
