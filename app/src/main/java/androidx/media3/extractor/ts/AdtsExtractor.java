package androidx.media3.extractor.ts;

import android.net.Uri;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ConstantBitrateSeekMap;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.EOFException;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class AdtsExtractor implements Extractor {
    public static final ExtractorsFactory IsEnabledMessageCompanion = new ExtractorsFactory() { // from class: androidx.media3.extractor.ts.AdtsExtractor$$ExternalSyntheticLambda0
        @Override // androidx.media3.extractor.ExtractorsFactory
        public final /* synthetic */ ExtractorsFactory ColorUtils(SubtitleParser.Factory factory) {
            return ExtractorsFactory.CC.ColorUtilsCompanion(this);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final /* synthetic */ ExtractorsFactory FlutterError(boolean z) {
            return ExtractorsFactory.CC.ColorUtils(this);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final /* synthetic */ Extractor[] FlutterError(Uri uri, Map map) {
            return ExtractorsFactory.CC.IsEnabledMessageCompanion(this);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final Extractor[] ColorUtils() {
            return AdtsExtractor.IsEnabledMessageCompanion();
        }
    };
    private final ParsableBitArray ArtificialStackFrames;
    private ExtractorOutput ColorUtils;
    private int ColorUtilsCompanion;
    private long FlutterError;
    private long IsEnabledMessage;
    private final AdtsReader Messages_gKt;
    private final int ToggleMessage;
    private final ParsableByteArray ToggleMessageCompanion;
    private boolean WakelockPlusApi;
    private boolean WakelockPlusApiCodec;
    private boolean WakelockPlusApiCompanion;
    private final ParsableByteArray WakelockPlusApiCompanioncodec2;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
    }

    static /* synthetic */ Extractor[] IsEnabledMessageCompanion() {
        return new Extractor[]{new AdtsExtractor()};
    }

    public AdtsExtractor() {
        this(0);
    }

    public AdtsExtractor(int i) {
        this.ToggleMessage = (i & 2) != 0 ? i | 1 : i;
        this.Messages_gKt = new AdtsReader();
        this.ToggleMessageCompanion = new ParsableByteArray(2048);
        this.ColorUtilsCompanion = -1;
        this.FlutterError = -1L;
        ParsableByteArray parsableByteArray = new ParsableByteArray(10);
        this.WakelockPlusApiCompanioncodec2 = parsableByteArray;
        this.ArtificialStackFrames = new ParsableBitArray(parsableByteArray.IsEnabledMessage);
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        int iIsEnabledMessage = IsEnabledMessage(extractorInput);
        int i = iIsEnabledMessage;
        int i2 = 0;
        int i3 = 0;
        do {
            extractorInput.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2.IsEnabledMessage, 0, 2);
            ParsableByteArray parsableByteArray = this.WakelockPlusApiCompanioncodec2;
            Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
            parsableByteArray.ColorUtils = 0;
            if (AdtsReader.FlutterError(this.WakelockPlusApiCompanioncodec2._CREATION())) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                extractorInput.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2.IsEnabledMessage, 0, 4);
                ParsableBitArray parsableBitArray = this.ArtificialStackFrames;
                int i4 = 14 / 8;
                parsableBitArray.FlutterError = 1;
                parsableBitArray.IsEnabledMessage = 6;
                parsableBitArray.FlutterError();
                int iIsEnabledMessage2 = this.ArtificialStackFrames.IsEnabledMessage(13);
                if (iIsEnabledMessage2 <= 6) {
                    i++;
                    extractorInput.IsEnabledMessageCompanion();
                    extractorInput.IsEnabledMessage(i);
                } else {
                    extractorInput.IsEnabledMessage(iIsEnabledMessage2 - 6);
                    i3 += iIsEnabledMessage2;
                }
            } else {
                i++;
                extractorInput.IsEnabledMessageCompanion();
                extractorInput.IsEnabledMessage(i);
            }
            i2 = 0;
            i3 = 0;
        } while (i - iIsEnabledMessage < 8192);
        return false;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        this.ColorUtils = extractorOutput;
        this.Messages_gKt.FlutterError(extractorOutput, new TsPayloadReader.TrackIdGenerator(0, 1));
        extractorOutput.ColorUtilsCompanion();
    }

    @Override // androidx.media3.extractor.Extractor
    public final void ColorUtils(long j, long j2) {
        this.WakelockPlusApiCodec = false;
        AdtsReader adtsReader = this.Messages_gKt;
        adtsReader.WakelockPlusApiCompanion = C.TIME_UNSET;
        adtsReader.ColorUtilsCompanion = false;
        adtsReader.IsEnabledMessageCompanion = 0;
        adtsReader.ColorUtils = 0;
        adtsReader.IsEnabledMessage = 256;
        this.IsEnabledMessage = j2;
    }

    @Override // androidx.media3.extractor.Extractor
    public final int IsEnabledMessage(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        Assertions.IsEnabledMessageCompanion(this.ColorUtils);
        long jColorUtils = extractorInput.ColorUtils();
        int i = this.ToggleMessage;
        if (((i & 2) != 0 || ((i & 1) != 0 && jColorUtils != -1)) && !this.WakelockPlusApi) {
            this.ColorUtilsCompanion = -1;
            extractorInput.IsEnabledMessageCompanion();
            long j = 0;
            if (extractorInput.ColorUtilsCompanion() == 0) {
                IsEnabledMessage(extractorInput);
            }
            int i2 = 0;
            while (true) {
                try {
                    if (!extractorInput.ColorUtils(this.WakelockPlusApiCompanioncodec2.IsEnabledMessage, 0, 2, true)) {
                        break;
                    }
                    ParsableByteArray parsableByteArray = this.WakelockPlusApiCompanioncodec2;
                    Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
                    parsableByteArray.ColorUtils = 0;
                    if (!AdtsReader.FlutterError(this.WakelockPlusApiCompanioncodec2._CREATION())) {
                        i2 = 0;
                        break;
                    }
                    if (!extractorInput.ColorUtils(this.WakelockPlusApiCompanioncodec2.IsEnabledMessage, 0, 4, true)) {
                        break;
                    }
                    ParsableBitArray parsableBitArray = this.ArtificialStackFrames;
                    int i3 = 14 / 8;
                    parsableBitArray.FlutterError = 1;
                    parsableBitArray.IsEnabledMessage = 6;
                    parsableBitArray.FlutterError();
                    int iIsEnabledMessage = this.ArtificialStackFrames.IsEnabledMessage(13);
                    if (iIsEnabledMessage <= 6) {
                        this.WakelockPlusApi = true;
                        throw ParserException.ColorUtils("Malformed ADTS stream", null);
                    }
                    j += (long) iIsEnabledMessage;
                    i2++;
                    if (i2 == 1000 || !extractorInput.FlutterError(iIsEnabledMessage - 6, true)) {
                        break;
                    }
                } catch (EOFException unused) {
                }
            }
            extractorInput.IsEnabledMessageCompanion();
            if (i2 > 0) {
                this.ColorUtilsCompanion = (int) (j / ((long) i2));
            } else {
                this.ColorUtilsCompanion = -1;
            }
            this.WakelockPlusApi = true;
        }
        int iColorUtilsCompanion = extractorInput.ColorUtilsCompanion(this.ToggleMessageCompanion.IsEnabledMessage, 0, 2048);
        boolean z = iColorUtilsCompanion == -1;
        if (!this.WakelockPlusApiCompanion) {
            boolean z2 = (this.ToggleMessage & 1) != 0 && this.ColorUtilsCompanion > 0;
            if (!z2 || this.Messages_gKt.FlutterError != C.TIME_UNSET || z) {
                if (z2 && this.Messages_gKt.FlutterError != C.TIME_UNSET) {
                    this.ColorUtils.IsEnabledMessageCompanion(new ConstantBitrateSeekMap(jColorUtils, this.FlutterError, (int) ((((long) this.ColorUtilsCompanion) * 8000000) / this.Messages_gKt.FlutterError), this.ColorUtilsCompanion, (this.ToggleMessage & 2) != 0));
                } else {
                    this.ColorUtils.IsEnabledMessageCompanion(new SeekMap.Unseekable(C.TIME_UNSET));
                }
                this.WakelockPlusApiCompanion = true;
            }
        }
        if (z) {
            return -1;
        }
        ParsableByteArray parsableByteArray2 = this.ToggleMessageCompanion;
        Assertions.ColorUtilsCompanion(parsableByteArray2.ColorUtilsCompanion >= 0);
        parsableByteArray2.ColorUtils = 0;
        ParsableByteArray parsableByteArray3 = this.ToggleMessageCompanion;
        Assertions.ColorUtilsCompanion(iColorUtilsCompanion >= 0 && iColorUtilsCompanion <= parsableByteArray3.IsEnabledMessage.length);
        parsableByteArray3.ColorUtilsCompanion = iColorUtilsCompanion;
        if (!this.WakelockPlusApiCodec) {
            this.Messages_gKt.WakelockPlusApiCompanion = this.IsEnabledMessage;
            this.WakelockPlusApiCodec = true;
        }
        this.Messages_gKt.IsEnabledMessage(this.ToggleMessageCompanion);
        return 0;
    }

    private int IsEnabledMessage(ExtractorInput extractorInput) throws IOException {
        int i = 0;
        while (true) {
            extractorInput.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2.IsEnabledMessage, 0, 10);
            ParsableByteArray parsableByteArray = this.WakelockPlusApiCompanioncodec2;
            Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
            parsableByteArray.ColorUtils = 0;
            if (this.WakelockPlusApiCompanioncodec2.CoroutineDebuggingKt() != 4801587) {
                break;
            }
            this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(3);
            int iWakelockPlusApiCompanionExternalSyntheticLambda0 = this.WakelockPlusApiCompanioncodec2.WakelockPlusApiCompanionExternalSyntheticLambda0();
            i += iWakelockPlusApiCompanionExternalSyntheticLambda0 + 10;
            extractorInput.IsEnabledMessage(iWakelockPlusApiCompanionExternalSyntheticLambda0);
        }
        extractorInput.IsEnabledMessageCompanion();
        extractorInput.IsEnabledMessage(i);
        if (this.FlutterError == -1) {
            this.FlutterError = i;
        }
        return i;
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
