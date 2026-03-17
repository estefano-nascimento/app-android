package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.common.base.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class PercentageRating extends Rating {
    private static final String IsEnabledMessage = Util.WakelockPlusApi(1);
    private final float ColorUtilsCompanion;

    public PercentageRating() {
        this.ColorUtilsCompanion = -1.0f;
    }

    private PercentageRating(float f) {
        Assertions.FlutterError(f >= 0.0f && f <= 100.0f, "percent must be in the range of [0, 100]");
        this.ColorUtilsCompanion = f;
    }

    public final int hashCode() {
        return Objects.hashCode(Float.valueOf(this.ColorUtilsCompanion));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof PercentageRating) && this.ColorUtilsCompanion == ((PercentageRating) obj).ColorUtilsCompanion;
    }

    public static PercentageRating ColorUtils(Bundle bundle) {
        Assertions.ColorUtilsCompanion(bundle.getInt(ColorUtils, -1) == 1);
        float f = bundle.getFloat(IsEnabledMessage, -1.0f);
        return f == -1.0f ? new PercentageRating() : new PercentageRating(f);
    }
}
