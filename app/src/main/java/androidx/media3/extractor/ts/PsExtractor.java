package androidx.media3.extractor.ts;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.core.audio.SilenceSkippingAudioProcessor;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class PsExtractor implements Extractor {
    public static final ExtractorsFactory ColorUtilsCompanion = new ExtractorsFactory() { // from class: androidx.media3.extractor.ts.PsExtractor$$ExternalSyntheticLambda0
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
            return PsExtractor.FlutterError();
        }
    };
    private final PsDurationReader ColorUtils;
    private boolean FlutterError;
    private boolean IsEnabledMessage;
    private boolean IsEnabledMessageCompanion;
    private ExtractorOutput Messages_gKt;
    private PsBinarySearchSeeker ToggleMessage;
    private long ToggleMessageCompanion;
    private boolean WakelockPlusApi;
    private final ParsableByteArray WakelockPlusApiCompanion;
    private final TimestampAdjuster WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final SparseArray<PesReader> WakelockPlusApiCompanionExternalSyntheticLambda1;

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
    }

    static /* synthetic */ Extractor[] FlutterError() {
        return new Extractor[]{new PsExtractor()};
    }

    public PsExtractor() {
        this(new TimestampAdjuster(0L));
    }

    private PsExtractor(TimestampAdjuster timestampAdjuster) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = timestampAdjuster;
        this.WakelockPlusApiCompanion = new ParsableByteArray(4096);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new SparseArray<>();
        this.ColorUtils = new PsDurationReader();
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        byte[] bArr = new byte[14];
        extractorInput.IsEnabledMessageCompanion(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        extractorInput.IsEnabledMessage(bArr[13] & 7);
        extractorInput.IsEnabledMessageCompanion(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    @Override // androidx.media3.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils(long r3, long r5) {
        /*
            r2 = this;
            androidx.media3.common.util.TimestampAdjuster r3 = r2.WakelockPlusApiCompanionExternalSyntheticLambda0
            long r3 = r3.ColorUtils()
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L10
            goto L24
        L10:
            androidx.media3.common.util.TimestampAdjuster r3 = r2.WakelockPlusApiCompanionExternalSyntheticLambda0
            long r3 = r3.IsEnabledMessage()
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L29
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L29
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L29
        L24:
            androidx.media3.common.util.TimestampAdjuster r3 = r2.WakelockPlusApiCompanionExternalSyntheticLambda0
            r3.WakelockPlusApiCompanion(r5)
        L29:
            androidx.media3.extractor.ts.PsBinarySearchSeeker r3 = r2.ToggleMessage
            r4 = 0
            if (r3 == 0) goto L31
            r3.ColorUtils(r5)
        L31:
            r3 = r4
        L32:
            android.util.SparseArray<androidx.media3.extractor.ts.PsExtractor$PesReader> r5 = r2.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r5 = r5.size()
            if (r3 >= r5) goto L4c
            android.util.SparseArray<androidx.media3.extractor.ts.PsExtractor$PesReader> r5 = r2.WakelockPlusApiCompanionExternalSyntheticLambda1
            java.lang.Object r5 = r5.valueAt(r3)
            androidx.media3.extractor.ts.PsExtractor$PesReader r5 = (androidx.media3.extractor.ts.PsExtractor.PesReader) r5
            r5.Messages_gKt = r4
            androidx.media3.extractor.ts.ElementaryStreamReader r5 = r5.ColorUtilsCompanion
            r5.IsEnabledMessage()
            int r3 = r3 + 1
            goto L32
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.ts.PsExtractor.ColorUtils(long, long):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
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
    @Override // androidx.media3.extractor.Extractor
    public final int IsEnabledMessage(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        int i;
        ?? r15;
        long j;
        long jFlutterError;
        ParsableByteArray parsableByteArray;
        char c;
        ElementaryStreamReader h262Reader;
        long j2;
        long j3;
        Assertions.IsEnabledMessageCompanion(this.Messages_gKt);
        long jColorUtils = extractorInput.ColorUtils();
        if (jColorUtils != -1 && !this.ColorUtils.FlutterError) {
            PsDurationReader psDurationReader = this.ColorUtils;
            if (!psDurationReader.IsEnabledMessage) {
                long jColorUtils2 = extractorInput.ColorUtils();
                int iMin = (int) Math.min(SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US, jColorUtils2);
                long j4 = jColorUtils2 - ((long) iMin);
                if (extractorInput.ColorUtilsCompanion() != j4) {
                    positionHolder.ColorUtils = j4;
                    return 1;
                }
                psDurationReader.WakelockPlusApiCompanion.ColorUtilsCompanion(iMin);
                extractorInput.IsEnabledMessageCompanion();
                extractorInput.IsEnabledMessageCompanion(psDurationReader.WakelockPlusApiCompanion.IsEnabledMessage, 0, iMin);
                ParsableByteArray parsableByteArray2 = psDurationReader.WakelockPlusApiCompanion;
                int i2 = parsableByteArray2.ColorUtils;
                int i3 = parsableByteArray2.ColorUtilsCompanion - 4;
                while (true) {
                    if (i3 < i2) {
                        j3 = C.TIME_UNSET;
                        break;
                    }
                    if (PsDurationReader.FlutterError(parsableByteArray2.IsEnabledMessage, i3) == 442) {
                        int i4 = i3 + 4;
                        Assertions.ColorUtilsCompanion(i4 >= 0 && i4 <= parsableByteArray2.ColorUtilsCompanion);
                        parsableByteArray2.ColorUtils = i4;
                        long jFlutterError2 = PsDurationReader.FlutterError(parsableByteArray2);
                        if (jFlutterError2 != C.TIME_UNSET) {
                            j3 = jFlutterError2;
                            break;
                        }
                    }
                    i3--;
                }
                psDurationReader.WakelockPlusApi = j3;
                psDurationReader.IsEnabledMessage = true;
                return 0;
            }
            if (psDurationReader.WakelockPlusApi == C.TIME_UNSET) {
                return psDurationReader.FlutterError(extractorInput);
            }
            if (psDurationReader.IsEnabledMessageCompanion) {
                long j5 = psDurationReader.ColorUtils;
                if (j5 == C.TIME_UNSET) {
                    return psDurationReader.FlutterError(extractorInput);
                }
                psDurationReader.ColorUtilsCompanion = psDurationReader.Messages_gKt.ColorUtils(psDurationReader.WakelockPlusApi) - psDurationReader.Messages_gKt.FlutterError(j5);
                return psDurationReader.FlutterError(extractorInput);
            }
            int iMin2 = (int) Math.min(SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US, extractorInput.ColorUtils());
            if (extractorInput.ColorUtilsCompanion() != 0) {
                positionHolder.ColorUtils = 0L;
                return 1;
            }
            psDurationReader.WakelockPlusApiCompanion.ColorUtilsCompanion(iMin2);
            extractorInput.IsEnabledMessageCompanion();
            extractorInput.IsEnabledMessageCompanion(psDurationReader.WakelockPlusApiCompanion.IsEnabledMessage, 0, iMin2);
            ParsableByteArray parsableByteArray3 = psDurationReader.WakelockPlusApiCompanion;
            int i5 = parsableByteArray3.ColorUtils;
            int i6 = parsableByteArray3.ColorUtilsCompanion;
            while (true) {
                if (i5 >= i6 - 3) {
                    j2 = C.TIME_UNSET;
                    break;
                }
                if (PsDurationReader.FlutterError(parsableByteArray3.IsEnabledMessage, i5) == 442) {
                    int i7 = i5 + 4;
                    Assertions.ColorUtilsCompanion(i7 >= 0 && i7 <= parsableByteArray3.ColorUtilsCompanion);
                    parsableByteArray3.ColorUtils = i7;
                    long jFlutterError3 = PsDurationReader.FlutterError(parsableByteArray3);
                    if (jFlutterError3 != C.TIME_UNSET) {
                        j2 = jFlutterError3;
                        break;
                    }
                }
                i5++;
            }
            psDurationReader.ColorUtils = j2;
            psDurationReader.IsEnabledMessageCompanion = true;
            return 0;
        }
        if (this.WakelockPlusApi) {
            i = 4;
            r15 = 1;
        } else {
            this.WakelockPlusApi = true;
            if (this.ColorUtils.ColorUtilsCompanion != C.TIME_UNSET) {
                i = 4;
                r15 = 1;
                PsBinarySearchSeeker psBinarySearchSeeker = new PsBinarySearchSeeker(this.ColorUtils.Messages_gKt, this.ColorUtils.ColorUtilsCompanion, jColorUtils);
                this.ToggleMessage = psBinarySearchSeeker;
                this.Messages_gKt.IsEnabledMessageCompanion(psBinarySearchSeeker.FlutterError());
            } else {
                i = 4;
                r15 = 1;
                this.Messages_gKt.IsEnabledMessageCompanion(new SeekMap.Unseekable(this.ColorUtils.ColorUtilsCompanion));
            }
        }
        PsBinarySearchSeeker psBinarySearchSeeker2 = this.ToggleMessage;
        if (psBinarySearchSeeker2 != null && psBinarySearchSeeker2.ColorUtils()) {
            return this.ToggleMessage.ColorUtils(extractorInput, positionHolder);
        }
        extractorInput.IsEnabledMessageCompanion();
        if (jColorUtils != -1) {
            jFlutterError = jColorUtils - extractorInput.FlutterError();
            j = -1;
        } else {
            j = -1;
            jFlutterError = -1;
        }
        if ((jFlutterError != j && jFlutterError < 4) || !extractorInput.ColorUtils(this.WakelockPlusApiCompanion.IsEnabledMessage, 0, i, r15)) {
            return -1;
        }
        ParsableByteArray parsableByteArray4 = this.WakelockPlusApiCompanion;
        Assertions.ColorUtilsCompanion(parsableByteArray4.ColorUtilsCompanion >= 0 ? r15 : 0);
        parsableByteArray4.ColorUtils = 0;
        int iFlutterError = this.WakelockPlusApiCompanion.FlutterError();
        if (iFlutterError == 441) {
            return -1;
        }
        if (iFlutterError == 442) {
            extractorInput.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion.IsEnabledMessage, 0, 10);
            ParsableByteArray parsableByteArray5 = this.WakelockPlusApiCompanion;
            Assertions.ColorUtilsCompanion(9 <= parsableByteArray5.ColorUtilsCompanion ? r15 : 0);
            parsableByteArray5.ColorUtils = 9;
            ParsableByteArray parsableByteArray6 = this.WakelockPlusApiCompanion;
            byte[] bArr = parsableByteArray6.IsEnabledMessage;
            int i8 = parsableByteArray6.ColorUtils;
            parsableByteArray6.ColorUtils = i8 + 1;
            extractorInput.IsEnabledMessageCompanion((bArr[i8] & 7) + 14);
            return 0;
        }
        if (iFlutterError == 443) {
            extractorInput.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion.IsEnabledMessage, 0, 2);
            ParsableByteArray parsableByteArray7 = this.WakelockPlusApiCompanion;
            Assertions.ColorUtilsCompanion(parsableByteArray7.ColorUtilsCompanion >= 0 ? r15 : 0);
            parsableByteArray7.ColorUtils = 0;
            extractorInput.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion._CREATION() + 6);
            return 0;
        }
        if (((iFlutterError & (-256)) >> 8) != r15) {
            extractorInput.IsEnabledMessageCompanion(r15);
            return 0;
        }
        int i9 = iFlutterError & 255;
        PesReader pesReader = this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(i9);
        if (!this.FlutterError) {
            if (pesReader == null) {
                if (i9 == 189) {
                    h262Reader = new Ac3Reader();
                    this.IsEnabledMessageCompanion = r15;
                    this.ToggleMessageCompanion = extractorInput.ColorUtilsCompanion();
                } else if ((iFlutterError & 224) == 192) {
                    h262Reader = new MpegAudioReader();
                    this.IsEnabledMessageCompanion = r15;
                    this.ToggleMessageCompanion = extractorInput.ColorUtilsCompanion();
                } else if ((iFlutterError & com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor.VIDEO_STREAM_MASK) == 224) {
                    h262Reader = new H262Reader();
                    this.IsEnabledMessage = r15;
                    this.ToggleMessageCompanion = extractorInput.ColorUtilsCompanion();
                } else {
                    h262Reader = null;
                }
                if (h262Reader != null) {
                    h262Reader.FlutterError(this.Messages_gKt, new TsPayloadReader.TrackIdGenerator(i9, 256));
                    pesReader = new PesReader(h262Reader, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.put(i9, pesReader);
                }
            }
            if (extractorInput.ColorUtilsCompanion() > ((this.IsEnabledMessageCompanion && this.IsEnabledMessage) ? this.ToggleMessageCompanion + PlaybackStateCompat.ACTION_PLAY_FROM_URI : PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED)) {
                this.FlutterError = r15;
                this.Messages_gKt.ColorUtilsCompanion();
            }
        }
        extractorInput.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion.IsEnabledMessage, 0, 2);
        ParsableByteArray parsableByteArray8 = this.WakelockPlusApiCompanion;
        Assertions.ColorUtilsCompanion(parsableByteArray8.ColorUtilsCompanion >= 0 ? r15 : 0);
        parsableByteArray8.ColorUtils = 0;
        int i_CREATION = this.WakelockPlusApiCompanion._CREATION() + 6;
        if (pesReader == null) {
            extractorInput.IsEnabledMessageCompanion(i_CREATION);
            return 0;
        }
        this.WakelockPlusApiCompanion.ColorUtilsCompanion(i_CREATION);
        extractorInput.IsEnabledMessage(this.WakelockPlusApiCompanion.IsEnabledMessage, 0, i_CREATION);
        ParsableByteArray parsableByteArray9 = this.WakelockPlusApiCompanion;
        Assertions.ColorUtilsCompanion(6 <= parsableByteArray9.ColorUtilsCompanion ? r15 : 0);
        parsableByteArray9.ColorUtils = 6;
        ParsableByteArray parsableByteArray10 = this.WakelockPlusApiCompanion;
        parsableByteArray10.IsEnabledMessageCompanion(pesReader.IsEnabledMessageCompanion.ColorUtils, 0, 3);
        ParsableBitArray parsableBitArray = pesReader.IsEnabledMessageCompanion;
        int i10 = 0 / 8;
        parsableBitArray.FlutterError = 0;
        parsableBitArray.IsEnabledMessage = 0;
        parsableBitArray.FlutterError();
        pesReader.IsEnabledMessageCompanion.ColorUtils(8);
        pesReader.ColorUtils = pesReader.IsEnabledMessageCompanion.ColorUtilsCompanion();
        pesReader.IsEnabledMessage = pesReader.IsEnabledMessageCompanion.ColorUtilsCompanion();
        pesReader.IsEnabledMessageCompanion.ColorUtils(6);
        pesReader.FlutterError = pesReader.IsEnabledMessageCompanion.IsEnabledMessage(8);
        parsableByteArray10.IsEnabledMessageCompanion(pesReader.IsEnabledMessageCompanion.ColorUtils, 0, pesReader.FlutterError);
        ParsableBitArray parsableBitArray2 = pesReader.IsEnabledMessageCompanion;
        parsableBitArray2.FlutterError = 0;
        parsableBitArray2.IsEnabledMessage = 0;
        parsableBitArray2.FlutterError();
        pesReader.ToggleMessageCompanion = 0L;
        if (pesReader.ColorUtils) {
            pesReader.IsEnabledMessageCompanion.ColorUtils(i);
            long jIsEnabledMessage = pesReader.IsEnabledMessageCompanion.IsEnabledMessage(3);
            pesReader.IsEnabledMessageCompanion.ColorUtils(r15);
            long jIsEnabledMessage2 = pesReader.IsEnabledMessageCompanion.IsEnabledMessage(15) << 15;
            pesReader.IsEnabledMessageCompanion.ColorUtils(r15);
            long jIsEnabledMessage3 = pesReader.IsEnabledMessageCompanion.IsEnabledMessage(15);
            pesReader.IsEnabledMessageCompanion.ColorUtils(r15);
            if (pesReader.Messages_gKt || !pesReader.IsEnabledMessage) {
                parsableByteArray = parsableByteArray10;
                c = 30;
            } else {
                pesReader.IsEnabledMessageCompanion.ColorUtils(i);
                long jIsEnabledMessage4 = pesReader.IsEnabledMessageCompanion.IsEnabledMessage(3);
                pesReader.IsEnabledMessageCompanion.ColorUtils(r15);
                long jIsEnabledMessage5 = pesReader.IsEnabledMessageCompanion.IsEnabledMessage(15) << 15;
                pesReader.IsEnabledMessageCompanion.ColorUtils(r15);
                parsableByteArray = parsableByteArray10;
                long jIsEnabledMessage6 = pesReader.IsEnabledMessageCompanion.IsEnabledMessage(15);
                pesReader.IsEnabledMessageCompanion.ColorUtils(r15);
                c = 30;
                pesReader.ToggleMessage.FlutterError(jIsEnabledMessage6 | jIsEnabledMessage5 | (jIsEnabledMessage4 << 30));
                pesReader.Messages_gKt = r15;
            }
            pesReader.ToggleMessageCompanion = pesReader.ToggleMessage.FlutterError((jIsEnabledMessage << c) | jIsEnabledMessage2 | jIsEnabledMessage3);
        } else {
            parsableByteArray = parsableByteArray10;
        }
        pesReader.ColorUtilsCompanion.FlutterError(pesReader.ToggleMessageCompanion, 4);
        pesReader.ColorUtilsCompanion.IsEnabledMessage(parsableByteArray);
        pesReader.ColorUtilsCompanion.ColorUtilsCompanion(false);
        ParsableByteArray parsableByteArray11 = this.WakelockPlusApiCompanion;
        int length = parsableByteArray11.IsEnabledMessage.length;
        Assertions.ColorUtilsCompanion((length < 0 || length > parsableByteArray11.IsEnabledMessage.length) ? 0 : r15);
        parsableByteArray11.ColorUtilsCompanion = length;
        return 0;
    }

    static final class PesReader {
        boolean ColorUtils;
        final ElementaryStreamReader ColorUtilsCompanion;
        int FlutterError;
        boolean IsEnabledMessage;
        final ParsableBitArray IsEnabledMessageCompanion = new ParsableBitArray(new byte[64]);
        boolean Messages_gKt;
        final TimestampAdjuster ToggleMessage;
        long ToggleMessageCompanion;

        public PesReader(ElementaryStreamReader elementaryStreamReader, TimestampAdjuster timestampAdjuster) {
            this.ColorUtilsCompanion = elementaryStreamReader;
            this.ToggleMessage = timestampAdjuster;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        this.Messages_gKt = extractorOutput;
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
