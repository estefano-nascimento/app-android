package androidx.media3.extractor.mp3;

import androidx.media3.extractor.ConstantBitrateSeekMap;
import androidx.media3.extractor.MpegAudioUtil;

/* JADX INFO: loaded from: classes6.dex */
final class ConstantBitrateSeeker extends ConstantBitrateSeekMap implements Seeker {
    private final long ColorUtilsCompanion;
    private final int IsEnabledMessageCompanion;

    public ConstantBitrateSeeker(long j, long j2, MpegAudioUtil.Header header, boolean z) {
        this(j, j2, header.IsEnabledMessageCompanion, header.ColorUtils, z);
    }

    public ConstantBitrateSeeker(long j, long j2, int i, int i2, boolean z) {
        super(j, j2, i, i2, z);
        this.IsEnabledMessageCompanion = i;
        this.ColorUtilsCompanion = j == -1 ? -1L : j;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public final long FlutterError(long j) {
        return ColorUtilsCompanion(j);
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public final long ColorUtils() {
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public final int IsEnabledMessage() {
        return this.IsEnabledMessageCompanion;
    }
}
