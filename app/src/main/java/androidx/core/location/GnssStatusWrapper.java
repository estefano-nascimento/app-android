package androidx.core.location;

import android.location.GnssStatus;
import androidx.core.graphics.ColorKt$$ExternalSyntheticApiModelOutline0;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
class GnssStatusWrapper extends GnssStatusCompat {
    private final GnssStatus ColorUtils;

    GnssStatusWrapper(Object obj) {
        this.ColorUtils = ColorKt$$ExternalSyntheticApiModelOutline0.il_(Preconditions.IsEnabledMessage(ColorKt$$ExternalSyntheticApiModelOutline0.il_(obj)));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GnssStatusWrapper) {
            return this.ColorUtils.equals(((GnssStatusWrapper) obj).ColorUtils);
        }
        return false;
    }

    public int hashCode() {
        return this.ColorUtils.hashCode();
    }

    static class Api26Impl {
        private Api26Impl() {
        }
    }

    static class Api30Impl {
        private Api30Impl() {
        }
    }
}
