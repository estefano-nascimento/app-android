package androidx.media3.exoplayer.hls;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.mp3.Mp3Extractor;
import androidx.media3.extractor.mp4.FragmentedMp4Extractor;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.ts.Ac3Extractor;
import androidx.media3.extractor.ts.Ac4Extractor;
import androidx.media3.extractor.ts.AdtsExtractor;
import androidx.media3.extractor.ts.TsExtractor;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class BundledHlsMediaChunkExtractor implements HlsMediaChunkExtractor {
    private static final PositionHolder FlutterError = new PositionHolder();
    private final SubtitleParser.Factory ColorUtils;
    private final Format ColorUtilsCompanion;
    private final boolean IsEnabledMessage;
    final Extractor IsEnabledMessageCompanion;
    private final TimestampAdjuster ToggleMessage;

    public BundledHlsMediaChunkExtractor(Extractor extractor, Format format, TimestampAdjuster timestampAdjuster) {
        this(extractor, format, timestampAdjuster, SubtitleParser.Factory.ColorUtilsCompanion, false);
    }

    BundledHlsMediaChunkExtractor(Extractor extractor, Format format, TimestampAdjuster timestampAdjuster, SubtitleParser.Factory factory, boolean z) {
        this.IsEnabledMessageCompanion = extractor;
        this.ColorUtilsCompanion = format;
        this.ToggleMessage = timestampAdjuster;
        this.ColorUtils = factory;
        this.IsEnabledMessage = z;
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    public final void FlutterError(ExtractorOutput extractorOutput) {
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(extractorOutput);
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    public final boolean ColorUtils(ExtractorInput extractorInput) throws IOException {
        return this.IsEnabledMessageCompanion.IsEnabledMessage(extractorInput, FlutterError) == 0;
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    public final boolean IsEnabledMessageCompanion() {
        Extractor extractorColorUtils = this.IsEnabledMessageCompanion.ColorUtils();
        return (extractorColorUtils instanceof AdtsExtractor) || (extractorColorUtils instanceof Ac3Extractor) || (extractorColorUtils instanceof Ac4Extractor) || (extractorColorUtils instanceof Mp3Extractor);
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    public final boolean IsEnabledMessage() {
        Extractor extractorColorUtils = this.IsEnabledMessageCompanion.ColorUtils();
        return (extractorColorUtils instanceof TsExtractor) || (extractorColorUtils instanceof FragmentedMp4Extractor);
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    public final HlsMediaChunkExtractor FlutterError() {
        Extractor mp3Extractor;
        Assertions.FlutterError(!IsEnabledMessage());
        boolean z = this.IsEnabledMessageCompanion.ColorUtils() == this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("Can't recreate wrapped extractors. Outer type: ");
        sb.append(this.IsEnabledMessageCompanion.getClass());
        Assertions.ColorUtilsCompanion(z, sb.toString());
        Extractor extractor = this.IsEnabledMessageCompanion;
        if (extractor instanceof WebvttExtractor) {
            mp3Extractor = new WebvttExtractor(this.ColorUtilsCompanion.INotificationSideChannel_Parcel, this.ToggleMessage, this.ColorUtils, this.IsEnabledMessage);
        } else if (extractor instanceof AdtsExtractor) {
            mp3Extractor = new AdtsExtractor();
        } else if (extractor instanceof Ac3Extractor) {
            mp3Extractor = new Ac3Extractor();
        } else if (extractor instanceof Ac4Extractor) {
            mp3Extractor = new Ac4Extractor();
        } else if (extractor instanceof Mp3Extractor) {
            mp3Extractor = new Mp3Extractor();
        } else {
            StringBuilder sb2 = new StringBuilder("Unexpected extractor type for recreation: ");
            sb2.append(this.IsEnabledMessageCompanion.getClass().getSimpleName());
            throw new IllegalStateException(sb2.toString());
        }
        return new BundledHlsMediaChunkExtractor(mp3Extractor, this.ColorUtilsCompanion, this.ToggleMessage, this.ColorUtils, this.IsEnabledMessage);
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    public final void ColorUtilsCompanion() {
        this.IsEnabledMessageCompanion.ColorUtils(0L, 0L);
    }
}
