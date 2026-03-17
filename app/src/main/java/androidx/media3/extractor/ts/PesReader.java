package androidx.media3.extractor.ts;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
public final class PesReader implements TsPayloadReader {
    private TimestampAdjuster ArtificialStackFrames;
    private int ColorUtils;
    final ElementaryStreamReader ColorUtilsCompanion;
    private boolean FlutterError;
    int IsEnabledMessage;
    private boolean Messages_gKt;
    private int ToggleMessageCompanion;
    private boolean WakelockPlusApi;
    private long WakelockPlusApiCodec;
    private boolean WakelockPlusApiCompanion;
    private final ParsableBitArray ToggleMessage = new ParsableBitArray(new byte[10]);
    int IsEnabledMessageCompanion = 0;

    public PesReader(ElementaryStreamReader elementaryStreamReader) {
        this.ColorUtilsCompanion = elementaryStreamReader;
    }

    @Override // androidx.media3.extractor.ts.TsPayloadReader
    public final void ColorUtils(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        this.ArtificialStackFrames = timestampAdjuster;
        this.ColorUtilsCompanion.FlutterError(extractorOutput, trackIdGenerator);
    }

    @Override // androidx.media3.extractor.ts.TsPayloadReader
    public final void ColorUtils() {
        this.IsEnabledMessageCompanion = 0;
        this.ColorUtils = 0;
        this.WakelockPlusApiCompanion = false;
        this.ColorUtilsCompanion.IsEnabledMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v6, types: [int] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r9v10, types: [androidx.media3.extractor.ts.ElementaryStreamReader] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.media3.extractor.ts.TsPayloadReader
    public final void ColorUtilsCompanion(ParsableByteArray parsableByteArray, int i) throws ParserException {
        int i2;
        int i3;
        ?? r6;
        ?? r62;
        int i4;
        long j;
        Assertions.IsEnabledMessageCompanion(this.ArtificialStackFrames);
        int i5 = 2;
        int i6 = -1;
        int i7 = 3;
        ?? r7 = 0;
        if ((i & 1) != 0) {
            int i8 = this.IsEnabledMessageCompanion;
            if (i8 != 0 && i8 != 1) {
                if (i8 == 2) {
                    Log.ColorUtils("PesReader", "Unexpected start indicator reading extended header");
                } else if (i8 == 3) {
                    if (this.IsEnabledMessage != -1) {
                        StringBuilder sb = new StringBuilder("Unexpected start indicator: expected ");
                        sb.append(this.IsEnabledMessage);
                        sb.append(" more bytes");
                        Log.ColorUtils("PesReader", sb.toString());
                    }
                    this.ColorUtilsCompanion.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion == 0);
                } else {
                    throw new IllegalStateException();
                }
            }
            this.IsEnabledMessageCompanion = 1;
            this.ColorUtils = 0;
        }
        int i9 = i;
        while (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils > 0) {
            int i10 = this.IsEnabledMessageCompanion;
            if (i10 == 0) {
                ?? r19 = r7;
                i2 = i5;
                i3 = i7;
                r6 = r19 == true ? 1 : 0;
                parsableByteArray.IsEnabledMessageCompanion(parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils);
            } else if (i10 == 1) {
                i3 = i7;
                if (IsEnabledMessageCompanion(parsableByteArray, this.ToggleMessage.ColorUtils, 9)) {
                    ParsableBitArray parsableBitArray = this.ToggleMessage;
                    int i11 = 0 / 8;
                    parsableBitArray.FlutterError = 0;
                    parsableBitArray.IsEnabledMessage = 0;
                    parsableBitArray.FlutterError();
                    int iIsEnabledMessage = this.ToggleMessage.IsEnabledMessage(24);
                    if (iIsEnabledMessage != 1) {
                        StringBuilder sb2 = new StringBuilder("Unexpected start code prefix: ");
                        sb2.append(iIsEnabledMessage);
                        Log.ColorUtils("PesReader", sb2.toString());
                        this.IsEnabledMessage = -1;
                        i6 = -1;
                        i4 = 0;
                        i2 = 2;
                    } else {
                        this.ToggleMessage.ColorUtils(8);
                        int iIsEnabledMessage2 = this.ToggleMessage.IsEnabledMessage(16);
                        this.ToggleMessage.ColorUtils(5);
                        this.FlutterError = this.ToggleMessage.ColorUtilsCompanion();
                        i2 = 2;
                        this.ToggleMessage.ColorUtils(2);
                        this.WakelockPlusApi = this.ToggleMessage.ColorUtilsCompanion();
                        this.Messages_gKt = this.ToggleMessage.ColorUtilsCompanion();
                        this.ToggleMessage.ColorUtils(6);
                        int iIsEnabledMessage3 = this.ToggleMessage.IsEnabledMessage(8);
                        this.ToggleMessageCompanion = iIsEnabledMessage3;
                        if (iIsEnabledMessage2 == 0) {
                            this.IsEnabledMessage = -1;
                            i6 = -1;
                        } else {
                            int i12 = (iIsEnabledMessage2 - 3) - iIsEnabledMessage3;
                            this.IsEnabledMessage = i12;
                            if (i12 < 0) {
                                StringBuilder sb3 = new StringBuilder("Found negative packet payload size: ");
                                sb3.append(this.IsEnabledMessage);
                                Log.ColorUtils("PesReader", sb3.toString());
                                i6 = -1;
                                this.IsEnabledMessage = -1;
                            } else {
                                i6 = -1;
                            }
                        }
                        i4 = 2;
                    }
                    this.IsEnabledMessageCompanion = i4;
                    r6 = 0;
                    this.ColorUtils = 0;
                } else {
                    i6 = -1;
                    r62 = 0;
                    i2 = 2;
                    r6 = r62;
                }
            } else if (i10 == i5) {
                if (IsEnabledMessageCompanion(parsableByteArray, this.ToggleMessage.ColorUtils, Math.min(10, this.ToggleMessageCompanion)) && IsEnabledMessageCompanion(parsableByteArray, null, this.ToggleMessageCompanion)) {
                    ParsableBitArray parsableBitArray2 = this.ToggleMessage;
                    int i13 = 0 / 8;
                    parsableBitArray2.FlutterError = r7;
                    parsableBitArray2.IsEnabledMessage = r7;
                    parsableBitArray2.FlutterError();
                    this.WakelockPlusApiCodec = C.TIME_UNSET;
                    if (this.WakelockPlusApi) {
                        this.ToggleMessage.ColorUtils(4);
                        long jIsEnabledMessage = this.ToggleMessage.IsEnabledMessage(i7);
                        this.ToggleMessage.ColorUtils(1);
                        long jIsEnabledMessage2 = this.ToggleMessage.IsEnabledMessage(15) << 15;
                        this.ToggleMessage.ColorUtils(1);
                        long jIsEnabledMessage3 = this.ToggleMessage.IsEnabledMessage(15);
                        this.ToggleMessage.ColorUtils(1);
                        if (this.WakelockPlusApiCompanion || !this.Messages_gKt) {
                            j = jIsEnabledMessage;
                        } else {
                            this.ToggleMessage.ColorUtils(4);
                            long jIsEnabledMessage4 = this.ToggleMessage.IsEnabledMessage(i7);
                            this.ToggleMessage.ColorUtils(1);
                            j = jIsEnabledMessage;
                            long jIsEnabledMessage5 = this.ToggleMessage.IsEnabledMessage(15) << 15;
                            this.ToggleMessage.ColorUtils(1);
                            long jIsEnabledMessage6 = this.ToggleMessage.IsEnabledMessage(15);
                            this.ToggleMessage.ColorUtils(1);
                            this.ArtificialStackFrames.FlutterError((jIsEnabledMessage4 << 30) | jIsEnabledMessage5 | jIsEnabledMessage6);
                            this.WakelockPlusApiCompanion = true;
                        }
                        this.WakelockPlusApiCodec = this.ArtificialStackFrames.FlutterError(jIsEnabledMessage3 | (j << 30) | jIsEnabledMessage2);
                    }
                    i9 |= this.FlutterError ? 4 : 0;
                    this.ColorUtilsCompanion.FlutterError(this.WakelockPlusApiCodec, i9);
                    this.IsEnabledMessageCompanion = 3;
                    this.ColorUtils = 0;
                    i7 = 3;
                    r7 = 0;
                    i5 = 2;
                    i6 = -1;
                } else {
                    i3 = i7;
                    r62 = r7;
                    i2 = 2;
                    r6 = r62;
                }
            } else {
                if (i10 != i7) {
                    throw new IllegalStateException();
                }
                int i14 = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils;
                int i15 = this.IsEnabledMessage;
                ?? r10 = i15 == i6 ? r7 : i14 - i15;
                if (r10 > 0) {
                    i14 -= r10;
                    int i16 = parsableByteArray.ColorUtils + i14;
                    Assertions.ColorUtilsCompanion((i16 < 0 || i16 > parsableByteArray.IsEnabledMessage.length) ? r7 : 1);
                    parsableByteArray.ColorUtilsCompanion = i16;
                }
                this.ColorUtilsCompanion.IsEnabledMessage(parsableByteArray);
                int i17 = this.IsEnabledMessage;
                if (i17 != i6) {
                    int i18 = i17 - i14;
                    this.IsEnabledMessage = i18;
                    if (i18 == 0) {
                        this.ColorUtilsCompanion.ColorUtilsCompanion(r7);
                        this.IsEnabledMessageCompanion = 1;
                        this.ColorUtils = r7;
                    }
                }
                ?? r192 = r7;
                i2 = i5;
                i3 = i7;
                r6 = r192 == true ? 1 : 0;
            }
            ?? r193 = r6;
            i7 = i3;
            i5 = i2;
            r7 = r193 == true ? 1 : 0;
        }
    }

    private boolean IsEnabledMessageCompanion(ParsableByteArray parsableByteArray, byte[] bArr, int i) {
        int iMin = Math.min(parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils, i - this.ColorUtils);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            parsableByteArray.IsEnabledMessageCompanion(iMin);
        } else {
            parsableByteArray.IsEnabledMessageCompanion(bArr, this.ColorUtils, iMin);
        }
        int i2 = this.ColorUtils + iMin;
        this.ColorUtils = i2;
        return i2 == i;
    }
}
