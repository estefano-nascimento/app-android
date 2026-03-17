package androidx.camera.view.video;

import android.location.Location;
import androidx.camera.view.video.Metadata;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_Metadata extends Metadata {
    private final Location IsEnabledMessage;

    /* synthetic */ AutoValue_Metadata(Location location, byte b) {
        this(location);
    }

    private AutoValue_Metadata(Location location) {
        this.IsEnabledMessage = location;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata{location=");
        sb.append(this.IsEnabledMessage);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Metadata)) {
            return false;
        }
        Location location = this.IsEnabledMessage;
        Location locationColorUtils = ((Metadata) obj).ColorUtils();
        return location == null ? locationColorUtils == null : location.equals(locationColorUtils);
    }

    public final int hashCode() {
        Location location = this.IsEnabledMessage;
        return (location == null ? 0 : location.hashCode()) ^ 1000003;
    }

    static final class Builder extends Metadata.Builder {
        private Location ColorUtilsCompanion;

        Builder() {
        }

        @Override // androidx.camera.view.video.Metadata.Builder
        public final Metadata IsEnabledMessageCompanion() {
            return new AutoValue_Metadata(this.ColorUtilsCompanion, (byte) 0);
        }
    }

    @Override // androidx.camera.view.video.Metadata
    public final Location ColorUtils() {
        return this.IsEnabledMessage;
    }
}
