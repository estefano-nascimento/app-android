package androidx.media3.exoplayer.trackselection;

import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class TrackSelectionArray {
    private final TrackSelection[] ColorUtils;
    private int ColorUtilsCompanion;

    public final int hashCode() {
        if (this.ColorUtilsCompanion == 0) {
            this.ColorUtilsCompanion = Arrays.hashCode(this.ColorUtils) + 527;
        }
        return this.ColorUtilsCompanion;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.ColorUtils, ((TrackSelectionArray) obj).ColorUtils);
    }
}
