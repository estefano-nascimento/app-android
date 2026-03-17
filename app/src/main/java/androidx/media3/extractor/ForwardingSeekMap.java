package androidx.media3.extractor;

import androidx.media3.extractor.SeekMap;

/* JADX INFO: loaded from: classes6.dex */
public class ForwardingSeekMap implements SeekMap {
    private final SeekMap IsEnabledMessageCompanion;

    public ForwardingSeekMap(SeekMap seekMap) {
        this.IsEnabledMessageCompanion = seekMap;
    }

    @Override // androidx.media3.extractor.SeekMap
    public final boolean ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion.ColorUtilsCompanion();
    }

    @Override // androidx.media3.extractor.SeekMap
    public long FlutterError() {
        return this.IsEnabledMessageCompanion.FlutterError();
    }

    @Override // androidx.media3.extractor.SeekMap
    public SeekMap.SeekPoints ColorUtils(long j) {
        return this.IsEnabledMessageCompanion.ColorUtils(j);
    }
}
