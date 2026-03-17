package androidx.media3.extractor.mp4;

import androidx.media3.extractor.SniffFailure;

/* JADX INFO: loaded from: classes6.dex */
public final class IncorrectFragmentationSniffFailure implements SniffFailure {
    public final boolean IsEnabledMessage;
    public static final IncorrectFragmentationSniffFailure IsEnabledMessageCompanion = new IncorrectFragmentationSniffFailure(true);
    public static final IncorrectFragmentationSniffFailure ColorUtilsCompanion = new IncorrectFragmentationSniffFailure(false);

    private IncorrectFragmentationSniffFailure(boolean z) {
        this.IsEnabledMessage = z;
    }
}
