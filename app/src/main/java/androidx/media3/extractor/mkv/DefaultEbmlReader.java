package androidx.media3.extractor.mkv;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.extractor.ExtractorInput;
import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes6.dex */
final class DefaultEbmlReader implements EbmlReader {
    private int ColorUtils;
    private int FlutterError;
    private EbmlProcessor IsEnabledMessage;
    private long IsEnabledMessageCompanion;
    private final byte[] ToggleMessage = new byte[8];
    private final ArrayDeque<MasterElement> ColorUtilsCompanion = new ArrayDeque<>();
    private final VarintReader WakelockPlusApi = new VarintReader();

    @Override // androidx.media3.extractor.mkv.EbmlReader
    public final void IsEnabledMessageCompanion() {
        this.ColorUtils = 0;
        this.ColorUtilsCompanion.clear();
        VarintReader varintReader = this.WakelockPlusApi;
        varintReader.IsEnabledMessage = 0;
        varintReader.IsEnabledMessageCompanion = 0;
    }

    @Override // androidx.media3.extractor.mkv.EbmlReader
    public final boolean IsEnabledMessage(ExtractorInput extractorInput) throws IOException {
        String str;
        double dLongBitsToDouble;
        int iFlutterError;
        int iColorUtilsCompanion;
        Assertions.IsEnabledMessageCompanion(this.IsEnabledMessage);
        while (true) {
            MasterElement masterElementPeek = this.ColorUtilsCompanion.peek();
            if (masterElementPeek == null || extractorInput.ColorUtilsCompanion() < masterElementPeek.ColorUtilsCompanion) {
                byte b = 0;
                if (this.ColorUtils == 0) {
                    long jIsEnabledMessageCompanion = this.WakelockPlusApi.IsEnabledMessageCompanion(extractorInput, true, false, 4);
                    if (jIsEnabledMessageCompanion == -2) {
                        extractorInput.IsEnabledMessageCompanion();
                        while (true) {
                            extractorInput.IsEnabledMessageCompanion(this.ToggleMessage, 0, 4);
                            iFlutterError = VarintReader.FlutterError(this.ToggleMessage[0]);
                            if (iFlutterError != -1 && iFlutterError <= 4) {
                                iColorUtilsCompanion = (int) VarintReader.ColorUtilsCompanion(this.ToggleMessage, iFlutterError, false);
                                if (this.IsEnabledMessage.ColorUtils(iColorUtilsCompanion)) {
                                    break;
                                }
                            }
                            extractorInput.IsEnabledMessageCompanion(1);
                        }
                        extractorInput.IsEnabledMessageCompanion(iFlutterError);
                        jIsEnabledMessageCompanion = iColorUtilsCompanion;
                    }
                    if (jIsEnabledMessageCompanion == -1) {
                        return false;
                    }
                    this.FlutterError = (int) jIsEnabledMessageCompanion;
                    this.ColorUtils = 1;
                }
                if (this.ColorUtils == 1) {
                    this.IsEnabledMessageCompanion = this.WakelockPlusApi.IsEnabledMessageCompanion(extractorInput, false, true, 8);
                    this.ColorUtils = 2;
                }
                int iFlutterError2 = this.IsEnabledMessage.FlutterError(this.FlutterError);
                if (iFlutterError2 != 0) {
                    if (iFlutterError2 == 1) {
                        long jColorUtilsCompanion = extractorInput.ColorUtilsCompanion();
                        this.ColorUtilsCompanion.push(new MasterElement(this.FlutterError, this.IsEnabledMessageCompanion + jColorUtilsCompanion, b));
                        this.IsEnabledMessage.ColorUtils(this.FlutterError, jColorUtilsCompanion, this.IsEnabledMessageCompanion);
                        this.ColorUtils = 0;
                        return true;
                    }
                    if (iFlutterError2 == 2) {
                        long j = this.IsEnabledMessageCompanion;
                        if (j > 8) {
                            StringBuilder sb = new StringBuilder("Invalid integer size: ");
                            sb.append(this.IsEnabledMessageCompanion);
                            throw ParserException.ColorUtils(sb.toString(), null);
                        }
                        this.IsEnabledMessage.ColorUtilsCompanion(this.FlutterError, IsEnabledMessage(extractorInput, (int) j));
                        this.ColorUtils = 0;
                        return true;
                    }
                    if (iFlutterError2 == 3) {
                        long j2 = this.IsEnabledMessageCompanion;
                        if (j2 > 2147483647L) {
                            StringBuilder sb2 = new StringBuilder("String element size: ");
                            sb2.append(this.IsEnabledMessageCompanion);
                            throw ParserException.ColorUtils(sb2.toString(), null);
                        }
                        EbmlProcessor ebmlProcessor = this.IsEnabledMessage;
                        int i = this.FlutterError;
                        int i2 = (int) j2;
                        if (i2 == 0) {
                            str = "";
                        } else {
                            byte[] bArr = new byte[i2];
                            extractorInput.IsEnabledMessage(bArr, 0, i2);
                            while (i2 > 0 && bArr[i2 - 1] == 0) {
                                i2--;
                            }
                            str = new String(bArr, 0, i2);
                        }
                        ebmlProcessor.IsEnabledMessageCompanion(i, str);
                        this.ColorUtils = 0;
                        return true;
                    }
                    if (iFlutterError2 == 4) {
                        this.IsEnabledMessage.ColorUtils(this.FlutterError, (int) this.IsEnabledMessageCompanion, extractorInput);
                        this.ColorUtils = 0;
                        return true;
                    }
                    if (iFlutterError2 != 5) {
                        StringBuilder sb3 = new StringBuilder("Invalid element type ");
                        sb3.append(iFlutterError2);
                        throw ParserException.ColorUtils(sb3.toString(), null);
                    }
                    long j3 = this.IsEnabledMessageCompanion;
                    if (j3 != 4 && j3 != 8) {
                        StringBuilder sb4 = new StringBuilder("Invalid float size: ");
                        sb4.append(this.IsEnabledMessageCompanion);
                        throw ParserException.ColorUtils(sb4.toString(), null);
                    }
                    EbmlProcessor ebmlProcessor2 = this.IsEnabledMessage;
                    int i3 = this.FlutterError;
                    int i4 = (int) j3;
                    long jIsEnabledMessage = IsEnabledMessage(extractorInput, i4);
                    if (i4 == 4) {
                        dLongBitsToDouble = Float.intBitsToFloat((int) jIsEnabledMessage);
                    } else {
                        dLongBitsToDouble = Double.longBitsToDouble(jIsEnabledMessage);
                    }
                    ebmlProcessor2.ColorUtilsCompanion(i3, dLongBitsToDouble);
                    this.ColorUtils = 0;
                    return true;
                }
                extractorInput.IsEnabledMessageCompanion((int) this.IsEnabledMessageCompanion);
                this.ColorUtils = 0;
            } else {
                this.IsEnabledMessage.IsEnabledMessageCompanion(this.ColorUtilsCompanion.pop().IsEnabledMessage);
                return true;
            }
        }
    }

    private long IsEnabledMessage(ExtractorInput extractorInput, int i) throws IOException {
        extractorInput.IsEnabledMessage(this.ToggleMessage, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | ((long) (this.ToggleMessage[i2] & 255));
        }
        return j;
    }

    static final class MasterElement {
        private final long ColorUtilsCompanion;
        private final int IsEnabledMessage;

        /* synthetic */ MasterElement(int i, long j, byte b) {
            this(i, j);
        }

        private MasterElement(int i, long j) {
            this.IsEnabledMessage = i;
            this.ColorUtilsCompanion = j;
        }
    }

    @Override // androidx.media3.extractor.mkv.EbmlReader
    public final void IsEnabledMessageCompanion(EbmlProcessor ebmlProcessor) {
        this.IsEnabledMessage = ebmlProcessor;
    }
}
