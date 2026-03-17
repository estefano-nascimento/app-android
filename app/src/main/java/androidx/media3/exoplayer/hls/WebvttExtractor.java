package androidx.media3.exoplayer.hls;

import android.text.TextUtils;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.SubtitleTranscodingExtractorOutput;
import androidx.media3.extractor.text.webvtt.WebvttParserUtil;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Charsets;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
public final class WebvttExtractor implements Extractor {
    private static final Pattern IsEnabledMessage = Pattern.compile("LOCAL:([^,]+)");
    private static final Pattern IsEnabledMessageCompanion = Pattern.compile("MPEGTS:(-?\\d+)");
    private final String ColorUtils;
    private ExtractorOutput ColorUtilsCompanion;
    private final boolean FlutterError;
    private final SubtitleParser.Factory Messages_gKt;
    private final TimestampAdjuster ToggleMessageCompanion;
    private int WakelockPlusApi;
    private final ParsableByteArray ToggleMessage = new ParsableByteArray();
    private byte[] WakelockPlusApiCompanion = new byte[1024];

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
    }

    public WebvttExtractor(String str, TimestampAdjuster timestampAdjuster, SubtitleParser.Factory factory, boolean z) {
        this.ColorUtils = str;
        this.ToggleMessageCompanion = timestampAdjuster;
        this.Messages_gKt = factory;
        this.FlutterError = z;
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        extractorInput.ColorUtils(this.WakelockPlusApiCompanion, 0, 6, false);
        ParsableByteArray parsableByteArray = this.ToggleMessage;
        parsableByteArray.IsEnabledMessage = this.WakelockPlusApiCompanion;
        parsableByteArray.ColorUtilsCompanion = 6;
        parsableByteArray.ColorUtils = 0;
        if (WebvttParserUtil.IsEnabledMessage(this.ToggleMessage)) {
            return true;
        }
        extractorInput.ColorUtils(this.WakelockPlusApiCompanion, 6, 3, false);
        ParsableByteArray parsableByteArray2 = this.ToggleMessage;
        parsableByteArray2.IsEnabledMessage = this.WakelockPlusApiCompanion;
        parsableByteArray2.ColorUtilsCompanion = 9;
        parsableByteArray2.ColorUtils = 0;
        return WebvttParserUtil.IsEnabledMessage(this.ToggleMessage);
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        this.ColorUtilsCompanion = this.FlutterError ? new SubtitleTranscodingExtractorOutput(extractorOutput, this.Messages_gKt) : extractorOutput;
        extractorOutput.IsEnabledMessageCompanion(new SeekMap.Unseekable(C.TIME_UNSET));
    }

    @Override // androidx.media3.extractor.Extractor
    public final void ColorUtils(long j, long j2) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.extractor.Extractor
    public final int IsEnabledMessage(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        Assertions.FlutterError(this.ColorUtilsCompanion);
        int iColorUtils = (int) extractorInput.ColorUtils();
        int i = this.WakelockPlusApi;
        byte[] bArr = this.WakelockPlusApiCompanion;
        if (i == bArr.length) {
            this.WakelockPlusApiCompanion = Arrays.copyOf(bArr, ((iColorUtils != -1 ? iColorUtils : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.WakelockPlusApiCompanion;
        int i2 = this.WakelockPlusApi;
        int iColorUtilsCompanion = extractorInput.ColorUtilsCompanion(bArr2, i2, bArr2.length - i2);
        if (iColorUtilsCompanion != -1) {
            int i3 = this.WakelockPlusApi + iColorUtilsCompanion;
            this.WakelockPlusApi = i3;
            if (iColorUtils == -1 || i3 != iColorUtils) {
                return 0;
            }
        }
        ParsableByteArray parsableByteArray = new ParsableByteArray(this.WakelockPlusApiCompanion);
        WebvttParserUtil.FlutterError(parsableByteArray);
        long jIsEnabledMessageCompanion = 0;
        long jColorUtilsCompanion = 0;
        for (String strIsEnabledMessageCompanion = parsableByteArray.IsEnabledMessageCompanion(Charsets.UTF_8); !TextUtils.isEmpty(strIsEnabledMessageCompanion); strIsEnabledMessageCompanion = parsableByteArray.IsEnabledMessageCompanion(Charsets.UTF_8)) {
            if (strIsEnabledMessageCompanion.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = IsEnabledMessage.matcher(strIsEnabledMessageCompanion);
                if (!matcher.find()) {
                    StringBuilder sb = new StringBuilder("X-TIMESTAMP-MAP doesn't contain local timestamp: ");
                    sb.append(strIsEnabledMessageCompanion);
                    throw ParserException.ColorUtils(sb.toString(), null);
                }
                Matcher matcher2 = IsEnabledMessageCompanion.matcher(strIsEnabledMessageCompanion);
                if (!matcher2.find()) {
                    StringBuilder sb2 = new StringBuilder("X-TIMESTAMP-MAP doesn't contain media timestamp: ");
                    sb2.append(strIsEnabledMessageCompanion);
                    throw ParserException.ColorUtils(sb2.toString(), null);
                }
                jColorUtilsCompanion = WebvttParserUtil.ColorUtilsCompanion((String) Assertions.FlutterError(matcher.group(1)));
                jIsEnabledMessageCompanion = TimestampAdjuster.IsEnabledMessageCompanion(Long.parseLong((String) Assertions.FlutterError(matcher2.group(1))));
            }
        }
        Matcher matcherColorUtils = WebvttParserUtil.ColorUtils(parsableByteArray);
        if (matcherColorUtils == null) {
            IsEnabledMessageCompanion(0L);
        } else {
            long jColorUtilsCompanion2 = WebvttParserUtil.ColorUtilsCompanion((String) Assertions.FlutterError(matcherColorUtils.group(1)));
            long jFlutterError = this.ToggleMessageCompanion.FlutterError(TimestampAdjuster.ColorUtilsCompanion((jIsEnabledMessageCompanion + jColorUtilsCompanion2) - jColorUtilsCompanion));
            TrackOutput trackOutputIsEnabledMessageCompanion = IsEnabledMessageCompanion(jFlutterError - jColorUtilsCompanion2);
            ParsableByteArray parsableByteArray2 = this.ToggleMessage;
            byte[] bArr3 = this.WakelockPlusApiCompanion;
            int i4 = this.WakelockPlusApi;
            parsableByteArray2.IsEnabledMessage = bArr3;
            parsableByteArray2.ColorUtilsCompanion = i4;
            parsableByteArray2.ColorUtils = 0;
            trackOutputIsEnabledMessageCompanion.FlutterError(this.ToggleMessage, this.WakelockPlusApi);
            trackOutputIsEnabledMessageCompanion.ColorUtilsCompanion(jFlutterError, 1, this.WakelockPlusApi, 0, null);
        }
        return -1;
    }

    @RequiresNonNull
    private TrackOutput IsEnabledMessageCompanion(long j) {
        TrackOutput trackOutputIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage(0, 3);
        Format.Builder builder = new Format.Builder();
        builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.TEXT_VTT);
        builder._BOUNDARY = this.ColorUtils;
        builder.IPostMessageService = j;
        trackOutputIsEnabledMessage.ColorUtilsCompanion(new Format(builder, (byte) 0));
        this.ColorUtilsCompanion.ColorUtilsCompanion();
        return trackOutputIsEnabledMessage;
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
