package androidx.camera.view.video;

import android.net.Uri;

/* JADX INFO: loaded from: classes6.dex */
public abstract class OutputFileResults {
    public abstract Uri IsEnabledMessageCompanion();

    OutputFileResults() {
    }

    public static OutputFileResults ColorUtils(Uri uri) {
        return new AutoValue_OutputFileResults(uri);
    }
}
