package androidx.media3.extractor.ogg;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorUtil;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
final class OggPacket {
    private int ColorUtilsCompanion;
    boolean IsEnabledMessage;
    final OggPageHeader ColorUtils = new OggPageHeader();
    final ParsableByteArray FlutterError = new ParsableByteArray(new byte[com.appsamurai.storyly.exoplayer2.extractor.extractor.ogg.OggPageHeader.MAX_PAGE_PAYLOAD], 0);
    int IsEnabledMessageCompanion = -1;

    OggPacket() {
    }

    public final boolean IsEnabledMessage(ExtractorInput extractorInput) throws IOException {
        int i;
        Assertions.FlutterError(extractorInput != null);
        if (this.IsEnabledMessage) {
            this.IsEnabledMessage = false;
            this.FlutterError.ColorUtilsCompanion(0);
        }
        while (!this.IsEnabledMessage) {
            if (this.IsEnabledMessageCompanion < 0) {
                if (!this.ColorUtils.FlutterError(extractorInput, -1L) || !this.ColorUtils.ColorUtilsCompanion(extractorInput, true)) {
                    return false;
                }
                int iIsEnabledMessage = this.ColorUtils.FlutterError;
                if ((this.ColorUtils.Messages_gKt & 1) == 1 && this.FlutterError.ColorUtilsCompanion == 0) {
                    iIsEnabledMessage += IsEnabledMessage(0);
                    i = this.ColorUtilsCompanion;
                } else {
                    i = 0;
                }
                if (!ExtractorUtil.ColorUtils(extractorInput, iIsEnabledMessage)) {
                    return false;
                }
                this.IsEnabledMessageCompanion = i;
            }
            int iIsEnabledMessage2 = IsEnabledMessage(this.IsEnabledMessageCompanion);
            int i2 = this.IsEnabledMessageCompanion + this.ColorUtilsCompanion;
            if (iIsEnabledMessage2 > 0) {
                ParsableByteArray parsableByteArray = this.FlutterError;
                int i3 = parsableByteArray.ColorUtilsCompanion + iIsEnabledMessage2;
                if (i3 > parsableByteArray.IsEnabledMessage.length) {
                    parsableByteArray.IsEnabledMessage = Arrays.copyOf(parsableByteArray.IsEnabledMessage, i3);
                }
                if (!ExtractorUtil.IsEnabledMessageCompanion(extractorInput, this.FlutterError.IsEnabledMessage, this.FlutterError.ColorUtilsCompanion, iIsEnabledMessage2)) {
                    return false;
                }
                ParsableByteArray parsableByteArray2 = this.FlutterError;
                int i4 = parsableByteArray2.ColorUtilsCompanion + iIsEnabledMessage2;
                Assertions.ColorUtilsCompanion(i4 >= 0 && i4 <= parsableByteArray2.IsEnabledMessage.length);
                parsableByteArray2.ColorUtilsCompanion = i4;
                this.IsEnabledMessage = this.ColorUtils.IsEnabledMessage[i2 + (-1)] != 255;
            }
            if (i2 == this.ColorUtils.ToggleMessage) {
                i2 = -1;
            }
            this.IsEnabledMessageCompanion = i2;
        }
        return true;
    }

    private int IsEnabledMessage(int i) {
        int i2 = 0;
        this.ColorUtilsCompanion = 0;
        while (this.ColorUtilsCompanion + i < this.ColorUtils.ToggleMessage) {
            int[] iArr = this.ColorUtils.IsEnabledMessage;
            int i3 = this.ColorUtilsCompanion;
            this.ColorUtilsCompanion = i3 + 1;
            int i4 = iArr[i3 + i];
            i2 += i4;
            if (i4 != 255) {
                break;
            }
        }
        return i2;
    }
}
