package androidx.camera.view.video;

import android.location.Location;
import androidx.camera.view.video.AutoValue_Metadata;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Metadata {
    public abstract Location ColorUtils();

    public static Builder IsEnabledMessageCompanion() {
        return new AutoValue_Metadata.Builder();
    }

    Metadata() {
    }

    public static abstract class Builder {
        public abstract Metadata IsEnabledMessageCompanion();

        Builder() {
        }
    }
}
