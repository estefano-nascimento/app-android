package androidx.media3.extractor;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.metadata.id3.Id3Decoder;
import java.io.EOFException;

/* JADX INFO: loaded from: classes6.dex */
public final class Id3Peeker {
    private final ParsableByteArray ColorUtilsCompanion = new ParsableByteArray(10);

    public final Metadata IsEnabledMessage(ExtractorInput extractorInput, Id3Decoder.FramePredicate framePredicate) throws Throwable {
        Metadata metadataFlutterError = null;
        int i = 0;
        while (true) {
            try {
                extractorInput.IsEnabledMessageCompanion(this.ColorUtilsCompanion.IsEnabledMessage, 0, 10);
                ParsableByteArray parsableByteArray = this.ColorUtilsCompanion;
                Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
                parsableByteArray.ColorUtils = 0;
                if (this.ColorUtilsCompanion.CoroutineDebuggingKt() != 4801587) {
                    break;
                }
                this.ColorUtilsCompanion.IsEnabledMessageCompanion(3);
                int iWakelockPlusApiCompanionExternalSyntheticLambda0 = this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0();
                int i2 = iWakelockPlusApiCompanionExternalSyntheticLambda0 + 10;
                if (metadataFlutterError == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.ColorUtilsCompanion.IsEnabledMessage, 0, bArr, 0, 10);
                    extractorInput.IsEnabledMessageCompanion(bArr, 10, iWakelockPlusApiCompanionExternalSyntheticLambda0);
                    metadataFlutterError = new Id3Decoder(framePredicate).FlutterError(bArr, i2);
                } else {
                    extractorInput.IsEnabledMessage(iWakelockPlusApiCompanionExternalSyntheticLambda0);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        extractorInput.IsEnabledMessageCompanion();
        extractorInput.IsEnabledMessage(i);
        return metadataFlutterError;
    }
}
