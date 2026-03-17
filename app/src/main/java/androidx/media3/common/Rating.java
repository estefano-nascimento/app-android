package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Rating {
    static final String ColorUtils = Util.WakelockPlusApi(0);

    Rating() {
    }

    public static Rating IsEnabledMessage(Bundle bundle) {
        int i = bundle.getInt(ColorUtils, -1);
        if (i == 0) {
            return HeartRating.FlutterError(bundle);
        }
        if (i == 1) {
            return PercentageRating.ColorUtils(bundle);
        }
        if (i == 2) {
            return StarRating.ColorUtilsCompanion(bundle);
        }
        if (i == 3) {
            return ThumbRating.ColorUtilsCompanion(bundle);
        }
        StringBuilder sb = new StringBuilder("Unknown RatingType: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }
}
