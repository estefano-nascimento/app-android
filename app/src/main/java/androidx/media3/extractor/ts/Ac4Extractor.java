package androidx.media3.extractor.ts;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.Ac4Util;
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
public final class Ac4Extractor implements Extractor {
    public static final ExtractorsFactory IsEnabledMessageCompanion = new ExtractorsFactory() { // from class: androidx.media3.extractor.ts.Ac4Extractor$$ExternalSyntheticLambda0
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
            return Ac4Extractor.FlutterError();
        }
    };
    private boolean ColorUtils;
    private final Ac4Reader ColorUtilsCompanion = new Ac4Reader();
    private final ParsableByteArray IsEnabledMessage = new ParsableByteArray(16384);

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
    }

    static /* synthetic */ Extractor[] FlutterError() {
        return new Extractor[]{new Ac4Extractor()};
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
            extractorInput.IsEnabledMessageCompanion(parsableByteArray.IsEnabledMessage, 0, 7);
            Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
            parsableByteArray.ColorUtils = 0;
            int i_CREATION = parsableByteArray._CREATION();
            if (i_CREATION == 44096 || i_CREATION == 44097) {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                int iIsEnabledMessageCompanion = Ac4Util.IsEnabledMessageCompanion(parsableByteArray.IsEnabledMessage, i_CREATION);
                if (iIsEnabledMessageCompanion == -1) {
                    return false;
                }
                extractorInput.IsEnabledMessage(iIsEnabledMessageCompanion - 7);
            } else {
                extractorInput.IsEnabledMessageCompanion();
                i3++;
                if (i3 - i >= 8192) {
                    return false;
                }
                extractorInput.IsEnabledMessage(i3);
                i2 = 0;
            }
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        Ac4Reader ac4Reader = this.ColorUtilsCompanion;
        TsPayloadReader.TrackIdGenerator trackIdGenerator = new TsPayloadReader.TrackIdGenerator(0, 1);
        trackIdGenerator.FlutterError();
        if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
            ac4Reader.IsEnabledMessage = trackIdGenerator.IsEnabledMessage;
            if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
                ac4Reader.ColorUtilsCompanion = extractorOutput.IsEnabledMessage(trackIdGenerator.ColorUtils, 1);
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
        int iColorUtilsCompanion = extractorInput.ColorUtilsCompanion(this.IsEnabledMessage.IsEnabledMessage, 0, 16384);
        if (iColorUtilsCompanion == -1) {
            return -1;
        }
        ParsableByteArray parsableByteArray = this.IsEnabledMessage;
        Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
        parsableByteArray.ColorUtils = 0;
        ParsableByteArray parsableByteArray2 = this.IsEnabledMessage;
        Assertions.ColorUtilsCompanion(iColorUtilsCompanion >= 0 && iColorUtilsCompanion <= parsableByteArray2.IsEnabledMessage.length);
        parsableByteArray2.ColorUtilsCompanion = iColorUtilsCompanion;
        if (!this.ColorUtils) {
            this.ColorUtilsCompanion.ToggleMessageCompanion = 0L;
            this.ColorUtils = true;
        }
        this.ColorUtilsCompanion.IsEnabledMessage(this.IsEnabledMessage);
        return 0;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void ColorUtils(long j, long j2) {
        this.ColorUtils = false;
        Ac4Reader ac4Reader = this.ColorUtilsCompanion;
        ac4Reader.ToggleMessage = 0;
        ac4Reader.ColorUtils = 0;
        ac4Reader.FlutterError = false;
        ac4Reader.IsEnabledMessageCompanion = false;
        ac4Reader.ToggleMessageCompanion = C.TIME_UNSET;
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
