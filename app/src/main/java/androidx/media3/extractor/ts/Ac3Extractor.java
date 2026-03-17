package androidx.media3.extractor.ts;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.Ac3Util;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class Ac3Extractor implements Extractor {
    public static final ExtractorsFactory FlutterError = new ExtractorsFactory() { // from class: androidx.media3.extractor.ts.Ac3Extractor$$ExternalSyntheticLambda0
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
            return Ac3Extractor.IsEnabledMessageCompanion();
        }
    };
    private boolean ColorUtilsCompanion;
    private final Ac3Reader IsEnabledMessage = new Ac3Reader();
    private final ParsableByteArray IsEnabledMessageCompanion = new ParsableByteArray(2786);

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
    }

    static /* synthetic */ Extractor[] IsEnabledMessageCompanion() {
        return new Extractor[]{new Ac3Extractor()};
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        ParsableByteArray parsableByteArray = new ParsableByteArray(10);
        int i = 0;
        while (true) {
            extractorInput.IsEnabledMessageCompanion(parsableByteArray.IsEnabledMessage, 0, 10);
            Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
            parsableByteArray.ColorUtils = 0;
            if (parsableByteArray.CoroutineDebuggingKt() != 4801587) {
                break;
            }
            parsableByteArray.IsEnabledMessageCompanion(3);
            int iWakelockPlusApiCompanionExternalSyntheticLambda0 = parsableByteArray.WakelockPlusApiCompanionExternalSyntheticLambda0();
            i += iWakelockPlusApiCompanionExternalSyntheticLambda0 + 10;
            extractorInput.IsEnabledMessage(iWakelockPlusApiCompanionExternalSyntheticLambda0);
        }
        extractorInput.IsEnabledMessageCompanion();
        extractorInput.IsEnabledMessage(i);
        int i2 = 0;
        int i3 = i;
        while (true) {
            extractorInput.IsEnabledMessageCompanion(parsableByteArray.IsEnabledMessage, 0, 6);
            Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
            parsableByteArray.ColorUtils = 0;
            if (parsableByteArray._CREATION() != 2935) {
                extractorInput.IsEnabledMessageCompanion();
                i3++;
                if (i3 - i >= 8192) {
                    return false;
                }
                extractorInput.IsEnabledMessage(i3);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                int iIsEnabledMessageCompanion = Ac3Util.IsEnabledMessageCompanion(parsableByteArray.IsEnabledMessage);
                if (iIsEnabledMessageCompanion == -1) {
                    return false;
                }
                extractorInput.IsEnabledMessage(iIsEnabledMessageCompanion - 6);
            }
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        Ac3Reader ac3Reader = this.IsEnabledMessage;
        TsPayloadReader.TrackIdGenerator trackIdGenerator = new TsPayloadReader.TrackIdGenerator(0, 1);
        trackIdGenerator.FlutterError();
        if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
            ac3Reader.ColorUtils = trackIdGenerator.IsEnabledMessage;
            if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
                ac3Reader.IsEnabledMessage = extractorOutput.IsEnabledMessage(trackIdGenerator.ColorUtils, 1);
                extractorOutput.ColorUtilsCompanion();
                extractorOutput.IsEnabledMessageCompanion(new SeekMap.Unseekable(C.TIME_UNSET));
                return;
            }
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
        throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
    }

    @Override // androidx.media3.extractor.Extractor
    public final int IsEnabledMessage(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        int iColorUtilsCompanion = extractorInput.ColorUtilsCompanion(this.IsEnabledMessageCompanion.IsEnabledMessage, 0, 2786);
        if (iColorUtilsCompanion == -1) {
            return -1;
        }
        ParsableByteArray parsableByteArray = this.IsEnabledMessageCompanion;
        Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
        parsableByteArray.ColorUtils = 0;
        ParsableByteArray parsableByteArray2 = this.IsEnabledMessageCompanion;
        Assertions.ColorUtilsCompanion(iColorUtilsCompanion >= 0 && iColorUtilsCompanion <= parsableByteArray2.IsEnabledMessage.length);
        parsableByteArray2.ColorUtilsCompanion = iColorUtilsCompanion;
        if (!this.ColorUtilsCompanion) {
            this.IsEnabledMessage.ToggleMessageCompanion = 0L;
            this.ColorUtilsCompanion = true;
        }
        this.IsEnabledMessage.IsEnabledMessage(this.IsEnabledMessageCompanion);
        return 0;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void ColorUtils(long j, long j2) {
        this.ColorUtilsCompanion = false;
        Ac3Reader ac3Reader = this.IsEnabledMessage;
        ac3Reader.FlutterError = 0;
        ac3Reader.IsEnabledMessageCompanion = 0;
        ac3Reader.ColorUtilsCompanion = false;
        ac3Reader.ToggleMessageCompanion = C.TIME_UNSET;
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
