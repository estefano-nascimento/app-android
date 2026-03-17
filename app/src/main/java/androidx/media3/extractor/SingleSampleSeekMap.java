package androidx.media3.extractor;

import androidx.media3.extractor.SeekMap;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
public final class SingleSampleSeekMap implements SeekMap {
    private final long ColorUtils;
    private final long ColorUtilsCompanion;

    @Override // androidx.media3.extractor.SeekMap
    public final boolean ColorUtilsCompanion() {
        return true;
    }

    public SingleSampleSeekMap() {
        this(C.TIME_UNSET);
    }

    private SingleSampleSeekMap(long j) {
        this.ColorUtils = C.TIME_UNSET;
        this.ColorUtilsCompanion = 0L;
    }

    @Override // androidx.media3.extractor.SeekMap
    public final SeekMap.SeekPoints ColorUtils(long j) {
        return new SeekMap.SeekPoints(new SeekPoint(j, this.ColorUtilsCompanion));
    }

    @Override // androidx.media3.extractor.SeekMap
    public final long FlutterError() {
        return this.ColorUtils;
    }
}
