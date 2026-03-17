package androidx.media3.extractor.text;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.IndexSeekMap;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.text.SubtitleExtractor;
import androidx.media3.extractor.text.SubtitleParser;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class SubtitleExtractor implements Extractor {
    long ColorUtilsCompanion;
    private final Format FlutterError;
    private int IsEnabledMessage;
    final List<Sample> IsEnabledMessageCompanion;
    private int Messages_gKt;
    private final SubtitleParser ToggleMessage;
    private long[] WakelockPlusApi;
    private TrackOutput WakelockPlusApiCompanionExternalSyntheticLambda0;
    final CueEncoder ColorUtils = new CueEncoder();
    private byte[] WakelockPlusApiCompanion = Util.ColorUtilsCompanion;
    private final ParsableByteArray ToggleMessageCompanion = new ParsableByteArray();

    @Override // androidx.media3.extractor.Extractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        return true;
    }

    public SubtitleExtractor(SubtitleParser subtitleParser, Format format) {
        this.ToggleMessage = subtitleParser;
        Format.Builder builder = new Format.Builder(format, (byte) 0);
        builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames("application/x-media3-cues");
        builder.ColorUtilsCompanion = format.MediaBrowserCompatApi21Impl;
        builder.WakelockPlusApiCompanion = subtitleParser.IsEnabledMessageCompanion();
        this.FlutterError = new Format(builder, (byte) 0);
        this.IsEnabledMessageCompanion = new ArrayList();
        this.Messages_gKt = 0;
        this.WakelockPlusApi = Util.IsEnabledMessageCompanion;
        this.ColorUtilsCompanion = C.TIME_UNSET;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        Assertions.FlutterError(this.Messages_gKt == 0);
        TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(0, 3);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = trackOutputIsEnabledMessage;
        trackOutputIsEnabledMessage.ColorUtilsCompanion(this.FlutterError);
        extractorOutput.ColorUtilsCompanion();
        extractorOutput.IsEnabledMessageCompanion(new IndexSeekMap(new long[]{0}, new long[]{0}, C.TIME_UNSET));
        this.Messages_gKt = 1;
    }

    @Override // androidx.media3.extractor.Extractor
    public final int IsEnabledMessage(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        SubtitleParser.OutputOptions outputOptionsColorUtilsCompanion;
        int i = this.Messages_gKt;
        Assertions.FlutterError((i == 0 || i == 5) ? false : true);
        if (this.Messages_gKt == 1) {
            int iCheckedCast = extractorInput.ColorUtils() != -1 ? Ints.checkedCast(extractorInput.ColorUtils()) : 1024;
            if (iCheckedCast > this.WakelockPlusApiCompanion.length) {
                this.WakelockPlusApiCompanion = new byte[iCheckedCast];
            }
            this.IsEnabledMessage = 0;
            this.Messages_gKt = 2;
        }
        if (this.Messages_gKt == 2) {
            byte[] bArr = this.WakelockPlusApiCompanion;
            if (bArr.length == this.IsEnabledMessage) {
                this.WakelockPlusApiCompanion = Arrays.copyOf(bArr, bArr.length + 1024);
            }
            byte[] bArr2 = this.WakelockPlusApiCompanion;
            int i2 = this.IsEnabledMessage;
            int iColorUtilsCompanion = extractorInput.ColorUtilsCompanion(bArr2, i2, bArr2.length - i2);
            if (iColorUtilsCompanion != -1) {
                this.IsEnabledMessage += iColorUtilsCompanion;
            }
            long jColorUtils = extractorInput.ColorUtils();
            if ((jColorUtils != -1 && this.IsEnabledMessage == jColorUtils) || iColorUtilsCompanion == -1) {
                try {
                    long j = this.ColorUtilsCompanion;
                    if (j != C.TIME_UNSET) {
                        outputOptionsColorUtilsCompanion = SubtitleParser.OutputOptions.ColorUtilsCompanion(j);
                    } else {
                        outputOptionsColorUtilsCompanion = SubtitleParser.OutputOptions.ColorUtilsCompanion();
                    }
                    this.ToggleMessage.IsEnabledMessage(this.WakelockPlusApiCompanion, 0, this.IsEnabledMessage, outputOptionsColorUtilsCompanion, new Consumer() { // from class: androidx.media3.extractor.text.SubtitleExtractor$$ExternalSyntheticLambda0
                        @Override // androidx.media3.common.util.Consumer
                        public final void FlutterError(Object obj) {
                            SubtitleExtractor subtitleExtractor = this.ColorUtilsCompanion;
                            CuesWithTiming cuesWithTiming = (CuesWithTiming) obj;
                            long j2 = cuesWithTiming.ColorUtils;
                            CueEncoder cueEncoder = subtitleExtractor.ColorUtils;
                            SubtitleExtractor.Sample sample = new SubtitleExtractor.Sample(j2, CueEncoder.IsEnabledMessageCompanion(cuesWithTiming.IsEnabledMessage, cuesWithTiming.ColorUtilsCompanion), (byte) 0);
                            subtitleExtractor.IsEnabledMessageCompanion.add(sample);
                            if (subtitleExtractor.ColorUtilsCompanion == C.TIME_UNSET || cuesWithTiming.ColorUtils >= subtitleExtractor.ColorUtilsCompanion) {
                                subtitleExtractor.IsEnabledMessage(sample);
                            }
                        }
                    });
                    Collections.sort(this.IsEnabledMessageCompanion);
                    this.WakelockPlusApi = new long[this.IsEnabledMessageCompanion.size()];
                    for (int i3 = 0; i3 < this.IsEnabledMessageCompanion.size(); i3++) {
                        this.WakelockPlusApi[i3] = this.IsEnabledMessageCompanion.get(i3).ColorUtilsCompanion;
                    }
                    this.WakelockPlusApiCompanion = Util.ColorUtilsCompanion;
                    this.Messages_gKt = 4;
                } catch (RuntimeException e) {
                    throw ParserException.ColorUtils("SubtitleParser failed.", e);
                }
            }
        }
        if (this.Messages_gKt == 3) {
            if (extractorInput.FlutterError(extractorInput.ColorUtils() != -1 ? Ints.checkedCast(extractorInput.ColorUtils()) : 1024) == -1) {
                long j2 = this.ColorUtilsCompanion;
                for (int iColorUtilsCompanion2 = j2 == C.TIME_UNSET ? 0 : Util.ColorUtilsCompanion(this.WakelockPlusApi, j2, true); iColorUtilsCompanion2 < this.IsEnabledMessageCompanion.size(); iColorUtilsCompanion2++) {
                    IsEnabledMessage(this.IsEnabledMessageCompanion.get(iColorUtilsCompanion2));
                }
                this.Messages_gKt = 4;
            }
        }
        return this.Messages_gKt == 4 ? -1 : 0;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void ColorUtils(long j, long j2) {
        int i = this.Messages_gKt;
        Assertions.FlutterError((i == 0 || i == 5) ? false : true);
        this.ColorUtilsCompanion = j2;
        if (this.Messages_gKt == 2) {
            this.Messages_gKt = 1;
        }
        if (this.Messages_gKt == 4) {
            this.Messages_gKt = 3;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
        if (this.Messages_gKt == 5) {
            return;
        }
        this.ToggleMessage.ColorUtils();
        this.Messages_gKt = 5;
    }

    final void IsEnabledMessage(Sample sample) {
        Assertions.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        int length = sample.ColorUtils.length;
        ParsableByteArray parsableByteArray = this.ToggleMessageCompanion;
        byte[] bArr = sample.ColorUtils;
        int length2 = bArr.length;
        parsableByteArray.IsEnabledMessage = bArr;
        parsableByteArray.ColorUtilsCompanion = length2;
        parsableByteArray.ColorUtils = 0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError(this.ToggleMessageCompanion, length);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(sample.ColorUtilsCompanion, 1, length, 0, null);
    }

    static class Sample implements Comparable<Sample> {
        private final byte[] ColorUtils;
        private final long ColorUtilsCompanion;

        /* synthetic */ Sample(long j, byte[] bArr, byte b) {
            this(j, bArr);
        }

        @Override // java.lang.Comparable
        public /* synthetic */ int compareTo(Sample sample) {
            return Long.compare(this.ColorUtilsCompanion, sample.ColorUtilsCompanion);
        }

        private Sample(long j, byte[] bArr) {
            this.ColorUtilsCompanion = j;
            this.ColorUtils = bArr;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final /* synthetic */ Extractor ColorUtils() {
        return Extractor.CC.ColorUtilsCompanion(this);
    }

    @Override // androidx.media3.extractor.Extractor
    public final /* synthetic */ List IsEnabledMessage() {
        return Extractor.CC.FlutterError();
    }
}
