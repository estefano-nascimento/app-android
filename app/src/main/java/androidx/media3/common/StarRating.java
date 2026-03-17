package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.common.base.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class StarRating extends Rating {
    private final float ColorUtilsCompanion;
    private final int IsEnabledMessageCompanion;
    private static final String IsEnabledMessage = Util.WakelockPlusApi(1);
    private static final String FlutterError = Util.WakelockPlusApi(2);

    private StarRating(int i) {
        Assertions.FlutterError(i > 0, "maxStars must be a positive integer");
        this.IsEnabledMessageCompanion = i;
        this.ColorUtilsCompanion = -1.0f;
    }

    private StarRating(int i, float f) {
        Assertions.FlutterError(i > 0, "maxStars must be a positive integer");
        Assertions.FlutterError(f >= 0.0f && f <= ((float) i), "starRating is out of range [0, maxStars]");
        this.IsEnabledMessageCompanion = i;
        this.ColorUtilsCompanion = f;
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.IsEnabledMessageCompanion), Float.valueOf(this.ColorUtilsCompanion));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof StarRating)) {
            return false;
        }
        StarRating starRating = (StarRating) obj;
        return this.IsEnabledMessageCompanion == starRating.IsEnabledMessageCompanion && this.ColorUtilsCompanion == starRating.ColorUtilsCompanion;
    }

    public static StarRating ColorUtilsCompanion(Bundle bundle) {
        Assertions.ColorUtilsCompanion(bundle.getInt(ColorUtils, -1) == 2);
        int i = bundle.getInt(IsEnabledMessage, 5);
        float f = bundle.getFloat(FlutterError, -1.0f);
        if (f == -1.0f) {
            return new StarRating(i);
        }
        return new StarRating(i, f);
    }
}
