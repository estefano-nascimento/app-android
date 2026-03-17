package androidx.media3.extractor.ts;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.google.common.base.Ascii;
import io.ktor.util.cio.ByteBufferPoolKt;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class SectionReader implements TsPayloadReader {
    private final ParsableByteArray ColorUtils = new ParsableByteArray(32);
    private int ColorUtilsCompanion;
    private boolean FlutterError;
    private final SectionPayloadReader IsEnabledMessage;
    private int IsEnabledMessageCompanion;
    private boolean Messages_gKt;

    public SectionReader(SectionPayloadReader sectionPayloadReader) {
        this.IsEnabledMessage = sectionPayloadReader;
    }

    @Override // androidx.media3.extractor.ts.TsPayloadReader
    public final void ColorUtils(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        this.IsEnabledMessage.IsEnabledMessage(timestampAdjuster, extractorOutput, trackIdGenerator);
        this.Messages_gKt = true;
    }

    @Override // androidx.media3.extractor.ts.TsPayloadReader
    public final void ColorUtilsCompanion(ParsableByteArray parsableByteArray, int i) {
        int i2;
        boolean z = (i & 1) != 0;
        if (z) {
            byte[] bArr = parsableByteArray.IsEnabledMessage;
            int i3 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i3 + 1;
            i2 = parsableByteArray.ColorUtils + (bArr[i3] & 255);
        } else {
            i2 = 0;
        }
        if (this.Messages_gKt) {
            if (!z) {
                return;
            }
            this.Messages_gKt = false;
            Assertions.ColorUtilsCompanion(i2 >= 0 && i2 <= parsableByteArray.ColorUtilsCompanion);
            parsableByteArray.ColorUtils = i2;
            this.IsEnabledMessageCompanion = 0;
        }
        while (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils > 0) {
            int i4 = this.IsEnabledMessageCompanion;
            if (i4 < 3) {
                if (i4 == 0) {
                    byte[] bArr2 = parsableByteArray.IsEnabledMessage;
                    int i5 = parsableByteArray.ColorUtils;
                    parsableByteArray.ColorUtils = i5 + 1;
                    int i6 = bArr2[i5] & 255;
                    int i7 = parsableByteArray.ColorUtils - 1;
                    Assertions.ColorUtilsCompanion(i7 >= 0 && i7 <= parsableByteArray.ColorUtilsCompanion);
                    parsableByteArray.ColorUtils = i7;
                    if (i6 == 255) {
                        this.Messages_gKt = true;
                        return;
                    }
                }
                int iMin = Math.min(parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils, 3 - this.IsEnabledMessageCompanion);
                parsableByteArray.IsEnabledMessageCompanion(this.ColorUtils.IsEnabledMessage, this.IsEnabledMessageCompanion, iMin);
                int i8 = this.IsEnabledMessageCompanion + iMin;
                this.IsEnabledMessageCompanion = i8;
                if (i8 == 3) {
                    ParsableByteArray parsableByteArray2 = this.ColorUtils;
                    Assertions.ColorUtilsCompanion(parsableByteArray2.ColorUtilsCompanion >= 0);
                    parsableByteArray2.ColorUtils = 0;
                    ParsableByteArray parsableByteArray3 = this.ColorUtils;
                    Assertions.ColorUtilsCompanion(3 <= parsableByteArray3.IsEnabledMessage.length);
                    parsableByteArray3.ColorUtilsCompanion = 3;
                    this.ColorUtils.IsEnabledMessageCompanion(1);
                    ParsableByteArray parsableByteArray4 = this.ColorUtils;
                    byte[] bArr3 = parsableByteArray4.IsEnabledMessage;
                    int i9 = parsableByteArray4.ColorUtils;
                    parsableByteArray4.ColorUtils = i9 + 1;
                    byte b = bArr3[i9];
                    ParsableByteArray parsableByteArray5 = this.ColorUtils;
                    byte[] bArr4 = parsableByteArray5.IsEnabledMessage;
                    int i10 = parsableByteArray5.ColorUtils;
                    parsableByteArray5.ColorUtils = i10 + 1;
                    int i11 = bArr4[i10] & 255;
                    this.FlutterError = (b & 128) != 0;
                    this.ColorUtilsCompanion = (((b & Ascii.SI) << 8) | i11) + 3;
                    int length = this.ColorUtils.IsEnabledMessage.length;
                    int i12 = this.ColorUtilsCompanion;
                    if (length < i12) {
                        int iMin2 = Math.min(ByteBufferPoolKt.DEFAULT_BUFFER_SIZE, Math.max(i12, this.ColorUtils.IsEnabledMessage.length * 2));
                        ParsableByteArray parsableByteArray6 = this.ColorUtils;
                        if (iMin2 > parsableByteArray6.IsEnabledMessage.length) {
                            parsableByteArray6.IsEnabledMessage = Arrays.copyOf(parsableByteArray6.IsEnabledMessage, iMin2);
                        }
                    }
                }
            } else {
                int iMin3 = Math.min(parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils, this.ColorUtilsCompanion - this.IsEnabledMessageCompanion);
                parsableByteArray.IsEnabledMessageCompanion(this.ColorUtils.IsEnabledMessage, this.IsEnabledMessageCompanion, iMin3);
                int i13 = this.IsEnabledMessageCompanion + iMin3;
                this.IsEnabledMessageCompanion = i13;
                int i14 = this.ColorUtilsCompanion;
                if (i13 != i14) {
                    continue;
                } else {
                    if (this.FlutterError) {
                        if (Util.ColorUtilsCompanion(this.ColorUtils.IsEnabledMessage, 0, this.ColorUtilsCompanion, -1) != 0) {
                            this.Messages_gKt = true;
                            return;
                        }
                        ParsableByteArray parsableByteArray7 = this.ColorUtils;
                        int i15 = this.ColorUtilsCompanion - 4;
                        Assertions.ColorUtilsCompanion(i15 >= 0 && i15 <= parsableByteArray7.IsEnabledMessage.length);
                        parsableByteArray7.ColorUtilsCompanion = i15;
                    } else {
                        ParsableByteArray parsableByteArray8 = this.ColorUtils;
                        Assertions.ColorUtilsCompanion(i14 >= 0 && i14 <= parsableByteArray8.IsEnabledMessage.length);
                        parsableByteArray8.ColorUtilsCompanion = i14;
                    }
                    ParsableByteArray parsableByteArray9 = this.ColorUtils;
                    Assertions.ColorUtilsCompanion(parsableByteArray9.ColorUtilsCompanion >= 0);
                    parsableByteArray9.ColorUtils = 0;
                    this.IsEnabledMessage.ColorUtilsCompanion(this.ColorUtils);
                    this.IsEnabledMessageCompanion = 0;
                }
            }
        }
    }

    @Override // androidx.media3.extractor.ts.TsPayloadReader
    public final void ColorUtils() {
        this.Messages_gKt = true;
    }
}
