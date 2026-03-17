package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.common.base.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class HeartRating extends Rating {
    private final boolean IsEnabledMessage;
    private final boolean IsEnabledMessageCompanion;
    private static final String FlutterError = Util.WakelockPlusApi(1);
    private static final String ColorUtilsCompanion = Util.WakelockPlusApi(2);

    public HeartRating() {
        this.IsEnabledMessageCompanion = false;
        this.IsEnabledMessage = false;
    }

    private HeartRating(boolean z) {
        this.IsEnabledMessageCompanion = true;
        this.IsEnabledMessage = z;
    }

    public final int hashCode() {
        return Objects.hashCode(Boolean.valueOf(this.IsEnabledMessageCompanion), Boolean.valueOf(this.IsEnabledMessage));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof HeartRating)) {
            return false;
        }
        HeartRating heartRating = (HeartRating) obj;
        return this.IsEnabledMessage == heartRating.IsEnabledMessage && this.IsEnabledMessageCompanion == heartRating.IsEnabledMessageCompanion;
    }

    public static HeartRating FlutterError(Bundle bundle) {
        Assertions.ColorUtilsCompanion(bundle.getInt(ColorUtils, -1) == 0);
        if (bundle.getBoolean(FlutterError, false)) {
            return new HeartRating(bundle.getBoolean(ColorUtilsCompanion, false));
        }
        return new HeartRating();
    }
}
