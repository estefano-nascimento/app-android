package androidx.media3.extractor.text.cea;

import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.extractor.text.Subtitle;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class CeaSubtitle implements Subtitle {
    private final List<Cue> ColorUtilsCompanion;

    @Override // androidx.media3.extractor.text.Subtitle
    public final int IsEnabledMessage() {
        return 1;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public final int IsEnabledMessageCompanion(long j) {
        return j < 0 ? 0 : -1;
    }

    public CeaSubtitle(List<Cue> list) {
        this.ColorUtilsCompanion = list;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public final long IsEnabledMessage(int i) {
        Assertions.ColorUtilsCompanion(i == 0);
        return 0L;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public final List<Cue> FlutterError(long j) {
        return j >= 0 ? this.ColorUtilsCompanion : Collections.emptyList();
    }
}
