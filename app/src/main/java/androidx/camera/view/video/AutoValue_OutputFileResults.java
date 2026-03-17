package androidx.camera.view.video;

import android.net.Uri;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_OutputFileResults extends OutputFileResults {
    private final Uri ColorUtilsCompanion;

    AutoValue_OutputFileResults(Uri uri) {
        this.ColorUtilsCompanion = uri;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutputFileResults{savedUri=");
        sb.append(this.ColorUtilsCompanion);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OutputFileResults)) {
            return false;
        }
        Uri uri = this.ColorUtilsCompanion;
        Uri uriIsEnabledMessageCompanion = ((OutputFileResults) obj).IsEnabledMessageCompanion();
        return uri == null ? uriIsEnabledMessageCompanion == null : uri.equals(uriIsEnabledMessageCompanion);
    }

    public final int hashCode() {
        Uri uri = this.ColorUtilsCompanion;
        return (uri == null ? 0 : uri.hashCode()) ^ 1000003;
    }

    @Override // androidx.camera.view.video.OutputFileResults
    public final Uri IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }
}
