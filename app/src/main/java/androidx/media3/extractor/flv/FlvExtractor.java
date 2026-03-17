package androidx.media3.extractor.flv;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.text.SubtitleParser;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class FlvExtractor implements Extractor {
    public static final ExtractorsFactory ColorUtils = new ExtractorsFactory() { // from class: androidx.media3.extractor.flv.FlvExtractor$$ExternalSyntheticLambda0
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
            return FlvExtractor.FlutterError();
        }
    };
    private int ArtificialStackFrames;
    private VideoTagPayloadReader CoroutineDebuggingKt;
    private AudioTagPayloadReader FlutterError;
    private int ICustomTabsCallbackDefault;
    private ExtractorOutput IsEnabledMessage;
    private int IsEnabledMessageCompanion;
    private boolean Messages_gKt;
    private long WakelockPlusApi;
    private boolean WakelockPlusApiCompanion;
    private long WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final ParsableByteArray ToggleMessage = new ParsableByteArray(4);
    private final ParsableByteArray ColorUtilsCompanion = new ParsableByteArray(9);
    private final ParsableByteArray WakelockPlusApiCompanioncodec2 = new ParsableByteArray(11);
    private final ParsableByteArray WakelockPlusApiCompanionExternalSyntheticLambda1 = new ParsableByteArray();
    private final ScriptTagPayloadReader ToggleMessageCompanion = new ScriptTagPayloadReader();
    private int WakelockPlusApiCodec = 1;

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
    }

    static /* synthetic */ Extractor[] FlutterError() {
        return new Extractor[]{new FlvExtractor()};
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0009 A[SYNTHETIC] */
    @Override // androidx.media3.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int IsEnabledMessage(androidx.media3.extractor.ExtractorInput r17, androidx.media3.extractor.PositionHolder r18) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.flv.FlvExtractor.IsEnabledMessage(androidx.media3.extractor.ExtractorInput, androidx.media3.extractor.PositionHolder):int");
    }

    private ParsableByteArray ColorUtils(ExtractorInput extractorInput) throws IOException {
        if (this.ArtificialStackFrames > this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage.length) {
            ParsableByteArray parsableByteArray = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            parsableByteArray.IsEnabledMessage = new byte[Math.max(parsableByteArray.IsEnabledMessage.length * 2, this.ArtificialStackFrames)];
            parsableByteArray.ColorUtilsCompanion = 0;
            parsableByteArray.ColorUtils = 0;
        } else {
            ParsableByteArray parsableByteArray2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Assertions.ColorUtilsCompanion(parsableByteArray2.ColorUtilsCompanion >= 0);
            parsableByteArray2.ColorUtils = 0;
        }
        ParsableByteArray parsableByteArray3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i = this.ArtificialStackFrames;
        Assertions.ColorUtilsCompanion(i >= 0 && i <= parsableByteArray3.IsEnabledMessage.length);
        parsableByteArray3.ColorUtilsCompanion = i;
        extractorInput.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage, 0, this.ArtificialStackFrames);
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        extractorInput.IsEnabledMessageCompanion(this.ToggleMessage.IsEnabledMessage, 0, 3);
        ParsableByteArray parsableByteArray = this.ToggleMessage;
        Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
        parsableByteArray.ColorUtils = 0;
        if (this.ToggleMessage.CoroutineDebuggingKt() != 4607062) {
            return false;
        }
        extractorInput.IsEnabledMessageCompanion(this.ToggleMessage.IsEnabledMessage, 0, 2);
        ParsableByteArray parsableByteArray2 = this.ToggleMessage;
        Assertions.ColorUtilsCompanion(parsableByteArray2.ColorUtilsCompanion >= 0);
        parsableByteArray2.ColorUtils = 0;
        if ((this.ToggleMessage._CREATION() & 250) != 0) {
            return false;
        }
        extractorInput.IsEnabledMessageCompanion(this.ToggleMessage.IsEnabledMessage, 0, 4);
        ParsableByteArray parsableByteArray3 = this.ToggleMessage;
        Assertions.ColorUtilsCompanion(parsableByteArray3.ColorUtilsCompanion >= 0);
        parsableByteArray3.ColorUtils = 0;
        int iFlutterError = this.ToggleMessage.FlutterError();
        extractorInput.IsEnabledMessageCompanion();
        extractorInput.IsEnabledMessage(iFlutterError);
        extractorInput.IsEnabledMessageCompanion(this.ToggleMessage.IsEnabledMessage, 0, 4);
        ParsableByteArray parsableByteArray4 = this.ToggleMessage;
        Assertions.ColorUtilsCompanion(parsableByteArray4.ColorUtilsCompanion >= 0);
        parsableByteArray4.ColorUtils = 0;
        return this.ToggleMessage.FlutterError() == 0;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void ColorUtils(long j, long j2) {
        if (j == 0) {
            this.WakelockPlusApiCodec = 1;
            this.WakelockPlusApiCompanion = false;
        } else {
            this.WakelockPlusApiCodec = 3;
        }
        this.IsEnabledMessageCompanion = 0;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        this.IsEnabledMessage = extractorOutput;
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
