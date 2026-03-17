package androidx.media3.exoplayer.hls;

import android.media.MediaFormat;
import android.media.MediaParser;
import android.media.MediaParser$OutputConsumer;
import android.media.MediaParser$SeekableInputReader;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.FileTypes;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.hls.HlsExtractorFactory;
import androidx.media3.exoplayer.source.mediaparser.InputReaderAdapterV30;
import androidx.media3.exoplayer.source.mediaparser.MediaParserUtil;
import androidx.media3.exoplayer.source.mediaparser.OutputConsumerAdapterV30;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.text.SubtitleParser;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class MediaParserHlsMediaChunkExtractor implements HlsMediaChunkExtractor {
    public static final HlsExtractorFactory ColorUtilsCompanion = new HlsExtractorFactory() { // from class: androidx.media3.exoplayer.hls.MediaParserHlsMediaChunkExtractor$$ExternalSyntheticLambda7
        @Override // androidx.media3.exoplayer.hls.HlsExtractorFactory
        public final /* synthetic */ HlsExtractorFactory ColorUtilsCompanion(SubtitleParser.Factory factory) {
            return HlsExtractorFactory.CC.ColorUtilsCompanion(this);
        }

        @Override // androidx.media3.exoplayer.hls.HlsExtractorFactory
        public final /* synthetic */ Format IsEnabledMessage(Format format) {
            return HlsExtractorFactory.CC.IsEnabledMessageCompanion(format);
        }

        @Override // androidx.media3.exoplayer.hls.HlsExtractorFactory
        public final /* synthetic */ HlsExtractorFactory IsEnabledMessageCompanion(boolean z) {
            return HlsExtractorFactory.CC.FlutterError(this);
        }

        @Override // androidx.media3.exoplayer.hls.HlsExtractorFactory
        public final HlsMediaChunkExtractor IsEnabledMessage(Uri uri, Format format, List list, TimestampAdjuster timestampAdjuster, Map map, ExtractorInput extractorInput, PlayerId playerId) {
            return MediaParserHlsMediaChunkExtractor.IsEnabledMessage(format, list, timestampAdjuster, extractorInput, playerId);
        }
    };
    private final Format ColorUtils;
    private final ImmutableList<MediaFormat> FlutterError;
    private final InputReaderAdapterV30 IsEnabledMessage = new InputReaderAdapterV30();
    private final MediaParser IsEnabledMessageCompanion;
    private final boolean Messages_gKt;
    private final PlayerId ToggleMessageCompanion;
    private int WakelockPlusApi;
    private final OutputConsumerAdapterV30 WakelockPlusApiCompanion;

    static /* synthetic */ HlsMediaChunkExtractor IsEnabledMessage(Format format, List list, TimestampAdjuster timestampAdjuster, ExtractorInput extractorInput, PlayerId playerId) throws IOException {
        byte b = 0;
        if (FileTypes.ColorUtils(format.MediaBrowserCompatApi21Impl) == 13) {
            return new BundledHlsMediaChunkExtractor(new WebvttExtractor(format.INotificationSideChannel_Parcel, timestampAdjuster, SubtitleParser.Factory.ColorUtilsCompanion, false), format, timestampAdjuster);
        }
        boolean z = list != null;
        ImmutableList.Builder builder = ImmutableList.builder();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                builder.add(MediaParserUtil.IsEnabledMessage((Format) list.get(i)));
            }
        } else {
            Format.Builder builder2 = new Format.Builder();
            builder2.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_CEA608);
            builder.add(MediaParserUtil.IsEnabledMessage(new Format(builder2, (byte) 0)));
        }
        ImmutableList immutableListBuild = builder.build();
        OutputConsumerAdapterV30 outputConsumerAdapterV30 = new OutputConsumerAdapterV30();
        if (list == null) {
            list = ImmutableList.of();
        }
        outputConsumerAdapterV30.WakelockPlusApiCompanion = list;
        outputConsumerAdapterV30.ToggleMessage = timestampAdjuster;
        MediaParser mediaParserMZ_ = mZ_(outputConsumerAdapterV30, format, z, immutableListBuild, playerId, "android.media.mediaparser.FragmentedMp4Parser", "android.media.mediaparser.Ac3Parser", "android.media.mediaparser.Ac4Parser", "android.media.mediaparser.AdtsParser", "android.media.mediaparser.Mp3Parser", "android.media.mediaparser.TsParser");
        PeekingInputReader peekingInputReader = new PeekingInputReader(extractorInput, b);
        mediaParserMZ_.advance(peekingInputReader);
        outputConsumerAdapterV30.ColorUtils = OutputConsumerAdapterV30.ColorUtils(mediaParserMZ_.getParserName());
        return new MediaParserHlsMediaChunkExtractor(mediaParserMZ_, outputConsumerAdapterV30, format, z, immutableListBuild, peekingInputReader.IsEnabledMessage, playerId);
    }

    private MediaParserHlsMediaChunkExtractor(MediaParser mediaParser, OutputConsumerAdapterV30 outputConsumerAdapterV30, Format format, boolean z, ImmutableList<MediaFormat> immutableList, int i, PlayerId playerId) {
        this.IsEnabledMessageCompanion = mediaParser;
        this.WakelockPlusApiCompanion = outputConsumerAdapterV30;
        this.Messages_gKt = z;
        this.FlutterError = immutableList;
        this.ColorUtils = format;
        this.ToggleMessageCompanion = playerId;
        this.WakelockPlusApi = i;
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    public final boolean ColorUtils(ExtractorInput extractorInput) throws IOException {
        extractorInput.IsEnabledMessageCompanion(this.WakelockPlusApi);
        this.WakelockPlusApi = 0;
        InputReaderAdapterV30 inputReaderAdapterV30 = this.IsEnabledMessage;
        long jColorUtils = extractorInput.ColorUtils();
        inputReaderAdapterV30.ColorUtilsCompanion = extractorInput;
        inputReaderAdapterV30.ColorUtils = jColorUtils;
        inputReaderAdapterV30.IsEnabledMessageCompanion = -1L;
        return this.IsEnabledMessageCompanion.advance(this.IsEnabledMessage);
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    public final boolean IsEnabledMessageCompanion() {
        String parserName = this.IsEnabledMessageCompanion.getParserName();
        return "android.media.mediaparser.Ac3Parser".equals(parserName) || "android.media.mediaparser.Ac4Parser".equals(parserName) || "android.media.mediaparser.AdtsParser".equals(parserName) || "android.media.mediaparser.Mp3Parser".equals(parserName);
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    public final boolean IsEnabledMessage() {
        String parserName = this.IsEnabledMessageCompanion.getParserName();
        return "android.media.mediaparser.FragmentedMp4Parser".equals(parserName) || "android.media.mediaparser.TsParser".equals(parserName);
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    public final HlsMediaChunkExtractor FlutterError() {
        Assertions.FlutterError(!IsEnabledMessage());
        return new MediaParserHlsMediaChunkExtractor(mZ_(this.WakelockPlusApiCompanion, this.ColorUtils, this.Messages_gKt, this.FlutterError, this.ToggleMessageCompanion, this.IsEnabledMessageCompanion.getParserName()), this.WakelockPlusApiCompanion, this.ColorUtils, this.Messages_gKt, this.FlutterError, 0, this.ToggleMessageCompanion);
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    public final void ColorUtilsCompanion() {
        this.IsEnabledMessageCompanion.seek(MediaParser.SeekPoint.START);
    }

    private static MediaParser mZ_(MediaParser$OutputConsumer mediaParser$OutputConsumer, Format format, boolean z, ImmutableList<MediaFormat> immutableList, PlayerId playerId, String... strArr) {
        MediaParser mediaParserCreate;
        int length = strArr.length;
        Boolean bool = Boolean.TRUE;
        if (length == 1) {
            mediaParserCreate = MediaParser.createByName(strArr[0], mediaParser$OutputConsumer);
        } else {
            mediaParserCreate = MediaParser.create(mediaParser$OutputConsumer, strArr);
        }
        mediaParserCreate.setParameter(com.appsamurai.storyly.exoplayer2.core.source.mediaparser.MediaParserUtil.PARAMETER_EXPOSE_CAPTION_FORMATS, immutableList);
        mediaParserCreate.setParameter(com.appsamurai.storyly.exoplayer2.core.source.mediaparser.MediaParserUtil.PARAMETER_OVERRIDE_IN_BAND_CAPTION_DECLARATIONS, Boolean.valueOf(z));
        mediaParserCreate.setParameter(com.appsamurai.storyly.exoplayer2.core.source.mediaparser.MediaParserUtil.PARAMETER_IN_BAND_CRYPTO_INFO, bool);
        mediaParserCreate.setParameter(com.appsamurai.storyly.exoplayer2.core.source.mediaparser.MediaParserUtil.PARAMETER_EAGERLY_EXPOSE_TRACK_TYPE, bool);
        mediaParserCreate.setParameter(com.appsamurai.storyly.exoplayer2.core.source.mediaparser.MediaParserUtil.PARAMETER_IGNORE_TIMESTAMP_OFFSET, bool);
        mediaParserCreate.setParameter("android.media.mediaparser.ts.ignoreSpliceInfoStream", bool);
        mediaParserCreate.setParameter("android.media.mediaparser.ts.mode", "hls");
        String str = format.IPostMessageServiceStub;
        if (!TextUtils.isEmpty(str)) {
            if (!com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AAC.equals(MimeTypes.ColorUtils(str))) {
                mediaParserCreate.setParameter("android.media.mediaparser.ts.ignoreAacStream", bool);
            }
            if (!"video/avc".equals(MimeTypes.ColorUtilsCompanion(str))) {
                mediaParserCreate.setParameter("android.media.mediaparser.ts.ignoreAvcStream", bool);
            }
        }
        if (Util.ToggleMessage >= 31) {
            MediaParserUtil.nb_(mediaParserCreate, playerId);
        }
        return mediaParserCreate;
    }

    static final class PeekingInputReader implements MediaParser$SeekableInputReader {
        private final ExtractorInput FlutterError;
        private int IsEnabledMessage;

        /* synthetic */ PeekingInputReader(ExtractorInput extractorInput, byte b) {
            this(extractorInput);
        }

        private PeekingInputReader(ExtractorInput extractorInput) {
            this.FlutterError = extractorInput;
        }

        public final int read(byte[] bArr, int i, int i2) throws IOException {
            int iFlutterError = this.FlutterError.FlutterError(bArr, i, i2);
            this.IsEnabledMessage += iFlutterError;
            return iFlutterError;
        }

        public final long getPosition() {
            return this.FlutterError.FlutterError();
        }

        public final long getLength() {
            return this.FlutterError.ColorUtils();
        }

        public final void seekToPosition(long j) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // androidx.media3.exoplayer.hls.HlsMediaChunkExtractor
    public final void FlutterError(ExtractorOutput extractorOutput) {
        this.WakelockPlusApiCompanion.IsEnabledMessage = extractorOutput;
    }
}
