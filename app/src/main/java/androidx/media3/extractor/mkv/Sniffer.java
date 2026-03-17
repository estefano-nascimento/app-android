package androidx.media3.extractor.mkv;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorInput;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class Sniffer {
    int ColorUtils;
    final ParsableByteArray IsEnabledMessage = new ParsableByteArray(8);

    final long FlutterError(ExtractorInput extractorInput) throws IOException {
        int i = 0;
        extractorInput.IsEnabledMessageCompanion(this.IsEnabledMessage.IsEnabledMessage, 0, 1);
        int i2 = this.IsEnabledMessage.IsEnabledMessage[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        extractorInput.IsEnabledMessageCompanion(this.IsEnabledMessage.IsEnabledMessage, 1, i4);
        while (i < i4) {
            i++;
            i5 = (i5 << 8) + (this.IsEnabledMessage.IsEnabledMessage[i] & 255);
        }
        this.ColorUtils += i4 + 1;
        return i5;
    }
}
