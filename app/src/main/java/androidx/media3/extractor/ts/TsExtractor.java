package androidx.media3.extractor.ts;

import android.net.Uri;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.media3.common.ParserException;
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
import androidx.media3.extractor.text.SubtitleTranscodingExtractorOutput;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.primitives.SignedBytes;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class TsExtractor implements Extractor {

    @Deprecated
    public static final ExtractorsFactory IsEnabledMessage = new ExtractorsFactory() { // from class: androidx.media3.extractor.ts.TsExtractor$$ExternalSyntheticLambda1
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
            return TsExtractor.FlutterError();
        }
    };
    private final List<TimestampAdjuster> ArtificialStackFrames;
    private final TsDurationReader ColorUtils;
    private int ColorUtilsCompanion;
    private final SparseBooleanArray CoroutineDebuggingKt;
    private final SparseIntArray FlutterError;
    private final SparseBooleanArray ICustomTabsCallback;
    private final int ICustomTabsCallbackDefault;
    private final SparseArray<TsPayloadReader> ICustomTabsCallbackStub;
    private final ParsableByteArray ICustomTabsCallbackStubProxy;
    private final int IsEnabledMessageCompanion;
    private TsPayloadReader Messages_gKt;
    private final int ToggleMessage;
    private final TsPayloadReader.Factory ToggleMessageCompanion;
    private boolean WakelockPlusApi;
    private int WakelockPlusApiCodec;
    private ExtractorOutput WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final SubtitleParser.Factory WakelockPlusApiCompanionExternalSyntheticLambda1;
    private boolean WakelockPlusApiCompanioncodec2;
    private TsBinarySearchSeeker _BOUNDARY;
    private boolean _CREATION;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
    }

    static /* synthetic */ int ColorUtils(TsExtractor tsExtractor) {
        int i = tsExtractor.WakelockPlusApiCodec;
        tsExtractor.WakelockPlusApiCodec = i + 1;
        return i;
    }

    static /* synthetic */ boolean ColorUtilsCompanion(TsExtractor tsExtractor) {
        tsExtractor._CREATION = true;
        return true;
    }

    static /* synthetic */ Extractor[] ColorUtils(SubtitleParser.Factory factory) {
        return new Extractor[]{new TsExtractor(factory)};
    }

    static /* synthetic */ Extractor[] FlutterError() {
        return new Extractor[]{new TsExtractor(SubtitleParser.Factory.ColorUtilsCompanion, (byte) 0)};
    }

    @Deprecated
    public TsExtractor() {
        this(1, 1, SubtitleParser.Factory.ColorUtilsCompanion, new TimestampAdjuster(0L), new DefaultTsPayloadReaderFactory((byte) 0), com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor.DEFAULT_TIMESTAMP_SEARCH_BYTES);
    }

    private TsExtractor(SubtitleParser.Factory factory) {
        this(1, 0, factory, new TimestampAdjuster(0L), new DefaultTsPayloadReaderFactory((byte) 0), com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor.DEFAULT_TIMESTAMP_SEARCH_BYTES);
    }

    private TsExtractor(SubtitleParser.Factory factory, byte b) {
        this(1, 1, factory, new TimestampAdjuster(0L), new DefaultTsPayloadReaderFactory((byte) 0), com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor.DEFAULT_TIMESTAMP_SEARCH_BYTES);
    }

    public TsExtractor(int i, int i2, SubtitleParser.Factory factory, TimestampAdjuster timestampAdjuster, TsPayloadReader.Factory factory2, int i3) {
        TsPayloadReader.Factory factory3 = (TsPayloadReader.Factory) Assertions.FlutterError(factory2);
        this.ToggleMessageCompanion = factory3;
        this.ICustomTabsCallbackDefault = i3;
        this.ToggleMessage = i;
        this.IsEnabledMessageCompanion = i2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = factory;
        if (i == 1 || i == 2) {
            this.ArtificialStackFrames = Collections.singletonList(timestampAdjuster);
        } else {
            ArrayList arrayList = new ArrayList();
            this.ArtificialStackFrames = arrayList;
            arrayList.add(timestampAdjuster);
        }
        this.ICustomTabsCallbackStubProxy = new ParsableByteArray(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.CoroutineDebuggingKt = sparseBooleanArray;
        this.ICustomTabsCallback = new SparseBooleanArray();
        SparseArray<TsPayloadReader> sparseArray = new SparseArray<>();
        this.ICustomTabsCallbackStub = sparseArray;
        this.FlutterError = new SparseIntArray();
        this.ColorUtils = new TsDurationReader(i3);
        this.WakelockPlusApiCompanion = ExtractorOutput.IEngagementSignalsCallbackStubProxy;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray<TsPayloadReader> sparseArrayFlutterError = factory3.FlutterError();
        int size = sparseArrayFlutterError.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.ICustomTabsCallbackStub.put(sparseArrayFlutterError.keyAt(i4), sparseArrayFlutterError.valueAt(i4));
        }
        this.ICustomTabsCallbackStub.put(0, new SectionReader(new PatReader()));
        this.Messages_gKt = null;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        if ((this.IsEnabledMessageCompanion & 1) == 0) {
            extractorOutput = new SubtitleTranscodingExtractorOutput(extractorOutput, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
        this.WakelockPlusApiCompanion = extractorOutput;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    @Override // androidx.media3.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils(long r10, long r12) {
        /*
            r9 = this;
            int r10 = r9.ToggleMessage
            r11 = 2
            r0 = 1
            r1 = 0
            if (r10 == r11) goto L9
            r10 = r0
            goto La
        L9:
            r10 = r1
        La:
            androidx.media3.common.util.Assertions.FlutterError(r10)
            java.util.List<androidx.media3.common.util.TimestampAdjuster> r10 = r9.ArtificialStackFrames
            int r10 = r10.size()
            r11 = r1
        L14:
            r2 = 0
            if (r11 >= r10) goto L4b
            java.util.List<androidx.media3.common.util.TimestampAdjuster> r4 = r9.ArtificialStackFrames
            java.lang.Object r4 = r4.get(r11)
            androidx.media3.common.util.TimestampAdjuster r4 = (androidx.media3.common.util.TimestampAdjuster) r4
            long r5 = r4.ColorUtils()
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto L2f
            r5 = r0
            goto L30
        L2f:
            r5 = r1
        L30:
            if (r5 != 0) goto L43
            long r5 = r4.IsEnabledMessage()
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 == 0) goto L48
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 == 0) goto L48
            int r2 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r2 == 0) goto L48
            goto L45
        L43:
            if (r5 == 0) goto L48
        L45:
            r4.WakelockPlusApiCompanion(r12)
        L48:
            int r11 = r11 + 1
            goto L14
        L4b:
            int r10 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r10 == 0) goto L56
            androidx.media3.extractor.ts.TsBinarySearchSeeker r10 = r9._BOUNDARY
            if (r10 == 0) goto L56
            r10.ColorUtils(r12)
        L56:
            androidx.media3.common.util.ParsableByteArray r10 = r9.ICustomTabsCallbackStubProxy
            r10.ColorUtilsCompanion(r1)
            android.util.SparseIntArray r10 = r9.FlutterError
            r10.clear()
            r10 = r1
        L61:
            android.util.SparseArray<androidx.media3.extractor.ts.TsPayloadReader> r11 = r9.ICustomTabsCallbackStub
            int r11 = r11.size()
            if (r10 >= r11) goto L77
            android.util.SparseArray<androidx.media3.extractor.ts.TsPayloadReader> r11 = r9.ICustomTabsCallbackStub
            java.lang.Object r11 = r11.valueAt(r10)
            androidx.media3.extractor.ts.TsPayloadReader r11 = (androidx.media3.extractor.ts.TsPayloadReader) r11
            r11.ColorUtils()
            int r10 = r10 + 1
            goto L61
        L77:
            r9.ColorUtilsCompanion = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.ts.TsExtractor.ColorUtils(long, long):void");
    }

    @Override // androidx.media3.extractor.Extractor
    public final int IsEnabledMessage(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        long jColorUtils = extractorInput.ColorUtils();
        boolean z = this.ToggleMessage == 2;
        if (this._CREATION) {
            long j = C.TIME_UNSET;
            if (jColorUtils != -1 && !z && !this.ColorUtils.ColorUtils) {
                TsDurationReader tsDurationReader = this.ColorUtils;
                int i = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                if (i <= 0) {
                    return tsDurationReader.IsEnabledMessage(extractorInput);
                }
                if (!tsDurationReader.FlutterError) {
                    long jColorUtils2 = extractorInput.ColorUtils();
                    int iMin = (int) Math.min(tsDurationReader.ToggleMessageCompanion, jColorUtils2);
                    long j2 = jColorUtils2 - ((long) iMin);
                    if (extractorInput.ColorUtilsCompanion() != j2) {
                        positionHolder.ColorUtils = j2;
                        return 1;
                    }
                    tsDurationReader.WakelockPlusApi.ColorUtilsCompanion(iMin);
                    extractorInput.IsEnabledMessageCompanion();
                    extractorInput.IsEnabledMessageCompanion(tsDurationReader.WakelockPlusApi.IsEnabledMessage, 0, iMin);
                    ParsableByteArray parsableByteArray = tsDurationReader.WakelockPlusApi;
                    int i2 = parsableByteArray.ColorUtils;
                    int i3 = parsableByteArray.ColorUtilsCompanion;
                    int i4 = i3 - 188;
                    while (true) {
                        if (i4 < i2) {
                            break;
                        }
                        if (TsUtil.IsEnabledMessage(parsableByteArray.IsEnabledMessage, i2, i3, i4)) {
                            long jColorUtilsCompanion = TsUtil.ColorUtilsCompanion(parsableByteArray, i4, i);
                            if (jColorUtilsCompanion != C.TIME_UNSET) {
                                j = jColorUtilsCompanion;
                                break;
                            }
                        }
                        i4--;
                    }
                    tsDurationReader.Messages_gKt = j;
                    tsDurationReader.FlutterError = true;
                    return 0;
                }
                if (tsDurationReader.Messages_gKt == C.TIME_UNSET) {
                    return tsDurationReader.IsEnabledMessage(extractorInput);
                }
                if (tsDurationReader.IsEnabledMessage) {
                    long j3 = tsDurationReader.IsEnabledMessageCompanion;
                    if (j3 == C.TIME_UNSET) {
                        return tsDurationReader.IsEnabledMessage(extractorInput);
                    }
                    tsDurationReader.ColorUtilsCompanion = tsDurationReader.WakelockPlusApiCompanion.ColorUtils(tsDurationReader.Messages_gKt) - tsDurationReader.WakelockPlusApiCompanion.FlutterError(j3);
                    return tsDurationReader.IsEnabledMessage(extractorInput);
                }
                int iMin2 = (int) Math.min(tsDurationReader.ToggleMessageCompanion, extractorInput.ColorUtils());
                if (extractorInput.ColorUtilsCompanion() != 0) {
                    positionHolder.ColorUtils = 0L;
                    return 1;
                }
                tsDurationReader.WakelockPlusApi.ColorUtilsCompanion(iMin2);
                extractorInput.IsEnabledMessageCompanion();
                extractorInput.IsEnabledMessageCompanion(tsDurationReader.WakelockPlusApi.IsEnabledMessage, 0, iMin2);
                ParsableByteArray parsableByteArray2 = tsDurationReader.WakelockPlusApi;
                int i5 = parsableByteArray2.ColorUtils;
                int i6 = parsableByteArray2.ColorUtilsCompanion;
                while (true) {
                    if (i5 >= i6) {
                        break;
                    }
                    if (parsableByteArray2.IsEnabledMessage[i5] == 71) {
                        long jColorUtilsCompanion2 = TsUtil.ColorUtilsCompanion(parsableByteArray2, i5, i);
                        if (jColorUtilsCompanion2 != C.TIME_UNSET) {
                            j = jColorUtilsCompanion2;
                            break;
                        }
                    }
                    i5++;
                }
                tsDurationReader.IsEnabledMessageCompanion = j;
                tsDurationReader.IsEnabledMessage = true;
                return 0;
            }
            if (!this.WakelockPlusApi) {
                this.WakelockPlusApi = true;
                if (this.ColorUtils.ColorUtilsCompanion != C.TIME_UNSET) {
                    TsBinarySearchSeeker tsBinarySearchSeeker = new TsBinarySearchSeeker(this.ColorUtils.WakelockPlusApiCompanion, this.ColorUtils.ColorUtilsCompanion, jColorUtils, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.ICustomTabsCallbackDefault);
                    this._BOUNDARY = tsBinarySearchSeeker;
                    this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(tsBinarySearchSeeker.FlutterError());
                } else {
                    this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(new SeekMap.Unseekable(this.ColorUtils.ColorUtilsCompanion));
                }
            }
            if (this.WakelockPlusApiCompanioncodec2) {
                this.WakelockPlusApiCompanioncodec2 = false;
                ColorUtils(0L, 0L);
                if (extractorInput.ColorUtilsCompanion() != 0) {
                    positionHolder.ColorUtils = 0L;
                    return 1;
                }
            }
            TsBinarySearchSeeker tsBinarySearchSeeker2 = this._BOUNDARY;
            if (tsBinarySearchSeeker2 != null && tsBinarySearchSeeker2.ColorUtils()) {
                return this._BOUNDARY.ColorUtils(extractorInput, positionHolder);
            }
        }
        byte[] bArr = this.ICustomTabsCallbackStubProxy.IsEnabledMessage;
        if (9400 - this.ICustomTabsCallbackStubProxy.ColorUtils < 188) {
            ParsableByteArray parsableByteArray3 = this.ICustomTabsCallbackStubProxy;
            int i7 = parsableByteArray3.ColorUtilsCompanion - parsableByteArray3.ColorUtils;
            if (i7 > 0) {
                System.arraycopy(bArr, this.ICustomTabsCallbackStubProxy.ColorUtils, bArr, 0, i7);
            }
            ParsableByteArray parsableByteArray4 = this.ICustomTabsCallbackStubProxy;
            parsableByteArray4.IsEnabledMessage = bArr;
            parsableByteArray4.ColorUtilsCompanion = i7;
            parsableByteArray4.ColorUtils = 0;
        }
        while (true) {
            ParsableByteArray parsableByteArray5 = this.ICustomTabsCallbackStubProxy;
            if (parsableByteArray5.ColorUtilsCompanion - parsableByteArray5.ColorUtils < 188) {
                int i8 = this.ICustomTabsCallbackStubProxy.ColorUtilsCompanion;
                int iColorUtilsCompanion = extractorInput.ColorUtilsCompanion(bArr, i8, 9400 - i8);
                if (iColorUtilsCompanion == -1) {
                    for (int i9 = 0; i9 < this.ICustomTabsCallbackStub.size(); i9++) {
                        TsPayloadReader tsPayloadReaderValueAt = this.ICustomTabsCallbackStub.valueAt(i9);
                        if (tsPayloadReaderValueAt instanceof PesReader) {
                            PesReader pesReader = (PesReader) tsPayloadReaderValueAt;
                            if (pesReader.IsEnabledMessageCompanion == 3 && pesReader.IsEnabledMessage == -1 && (!z || !(pesReader.ColorUtilsCompanion instanceof H262Reader))) {
                                pesReader.ColorUtilsCompanion(new ParsableByteArray(), 1);
                            }
                        }
                    }
                    return -1;
                }
                ParsableByteArray parsableByteArray6 = this.ICustomTabsCallbackStubProxy;
                int i10 = i8 + iColorUtilsCompanion;
                Assertions.ColorUtilsCompanion(i10 >= 0 && i10 <= parsableByteArray6.IsEnabledMessage.length);
                parsableByteArray6.ColorUtilsCompanion = i10;
            } else {
                int i11 = this.ICustomTabsCallbackStubProxy.ColorUtils;
                int i12 = this.ICustomTabsCallbackStubProxy.ColorUtilsCompanion;
                int iFlutterError = TsUtil.FlutterError(this.ICustomTabsCallbackStubProxy.IsEnabledMessage, i11, i12);
                ParsableByteArray parsableByteArray7 = this.ICustomTabsCallbackStubProxy;
                Assertions.ColorUtilsCompanion(iFlutterError >= 0 && iFlutterError <= parsableByteArray7.ColorUtilsCompanion);
                parsableByteArray7.ColorUtils = iFlutterError;
                int i13 = iFlutterError + 188;
                if (i13 > i12) {
                    int i14 = this.ColorUtilsCompanion + (iFlutterError - i11);
                    this.ColorUtilsCompanion = i14;
                    if (this.ToggleMessage == 2 && i14 > 376) {
                        throw ParserException.ColorUtils("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    this.ColorUtilsCompanion = 0;
                }
                int i15 = this.ICustomTabsCallbackStubProxy.ColorUtilsCompanion;
                if (i13 > i15) {
                    return 0;
                }
                int iFlutterError2 = this.ICustomTabsCallbackStubProxy.FlutterError();
                if ((8388608 & iFlutterError2) == 0) {
                    int i16 = (4194304 & iFlutterError2) != 0 ? 1 : 0;
                    int i17 = (2096896 & iFlutterError2) >> 8;
                    boolean z2 = (iFlutterError2 & 32) != 0;
                    TsPayloadReader tsPayloadReader = (iFlutterError2 & 16) != 0 ? this.ICustomTabsCallbackStub.get(i17) : null;
                    if (tsPayloadReader != null) {
                        if (this.ToggleMessage != 2) {
                            int i18 = iFlutterError2 & 15;
                            int i19 = this.FlutterError.get(i17, i18 - 1);
                            this.FlutterError.put(i17, i18);
                            if (i19 == i18) {
                                ParsableByteArray parsableByteArray8 = this.ICustomTabsCallbackStubProxy;
                                Assertions.ColorUtilsCompanion(i13 >= 0 && i13 <= parsableByteArray8.ColorUtilsCompanion);
                                parsableByteArray8.ColorUtils = i13;
                                return 0;
                            }
                            if (i18 != ((i19 + 1) & 15)) {
                                tsPayloadReader.ColorUtils();
                            }
                        }
                        if (z2) {
                            ParsableByteArray parsableByteArray9 = this.ICustomTabsCallbackStubProxy;
                            byte[] bArr2 = parsableByteArray9.IsEnabledMessage;
                            int i20 = parsableByteArray9.ColorUtils;
                            parsableByteArray9.ColorUtils = i20 + 1;
                            int i21 = bArr2[i20] & 255;
                            ParsableByteArray parsableByteArray10 = this.ICustomTabsCallbackStubProxy;
                            byte[] bArr3 = parsableByteArray10.IsEnabledMessage;
                            int i22 = parsableByteArray10.ColorUtils;
                            parsableByteArray10.ColorUtils = i22 + 1;
                            i16 |= (bArr3[i22] & SignedBytes.MAX_POWER_OF_TWO) != 0 ? 2 : 0;
                            this.ICustomTabsCallbackStubProxy.IsEnabledMessageCompanion(i21 - 1);
                        }
                        boolean z3 = this._CREATION;
                        if (this.ToggleMessage == 2 || z3 || !this.ICustomTabsCallback.get(i17, false)) {
                            ParsableByteArray parsableByteArray11 = this.ICustomTabsCallbackStubProxy;
                            Assertions.ColorUtilsCompanion(i13 >= 0 && i13 <= parsableByteArray11.IsEnabledMessage.length);
                            parsableByteArray11.ColorUtilsCompanion = i13;
                            tsPayloadReader.ColorUtilsCompanion(this.ICustomTabsCallbackStubProxy, i16);
                            ParsableByteArray parsableByteArray12 = this.ICustomTabsCallbackStubProxy;
                            Assertions.ColorUtilsCompanion(i15 >= 0 && i15 <= parsableByteArray12.IsEnabledMessage.length);
                            parsableByteArray12.ColorUtilsCompanion = i15;
                        }
                        if (this.ToggleMessage != 2 && !z3 && this._CREATION && jColorUtils != -1) {
                            this.WakelockPlusApiCompanioncodec2 = true;
                        }
                        ParsableByteArray parsableByteArray13 = this.ICustomTabsCallbackStubProxy;
                        Assertions.ColorUtilsCompanion(i13 >= 0 && i13 <= parsableByteArray13.ColorUtilsCompanion);
                        parsableByteArray13.ColorUtils = i13;
                        return 0;
                    }
                    ParsableByteArray parsableByteArray14 = this.ICustomTabsCallbackStubProxy;
                    Assertions.ColorUtilsCompanion(i13 >= 0 && i13 <= parsableByteArray14.ColorUtilsCompanion);
                    parsableByteArray14.ColorUtils = i13;
                    return 0;
                }
                ParsableByteArray parsableByteArray15 = this.ICustomTabsCallbackStubProxy;
                Assertions.ColorUtilsCompanion(i13 >= 0 && i13 <= parsableByteArray15.ColorUtilsCompanion);
                parsableByteArray15.ColorUtils = i13;
                return 0;
            }
        }
    }

    class PatReader implements SectionPayloadReader {
        private final ParsableBitArray ColorUtils = new ParsableBitArray(new byte[4]);

        @Override // androidx.media3.extractor.ts.SectionPayloadReader
        public final void IsEnabledMessage(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        }

        public PatReader() {
        }

        @Override // androidx.media3.extractor.ts.SectionPayloadReader
        public final void ColorUtilsCompanion(ParsableByteArray parsableByteArray) {
            byte[] bArr = parsableByteArray.IsEnabledMessage;
            int i = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i + 1;
            if ((bArr[i] & 255) != 0) {
                return;
            }
            byte[] bArr2 = parsableByteArray.IsEnabledMessage;
            int i2 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i2 + 1;
            if ((bArr2[i2] & 128) == 0) {
                return;
            }
            parsableByteArray.IsEnabledMessageCompanion(6);
            int i3 = (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils) / 4;
            for (int i4 = 0; i4 < i3; i4++) {
                ParsableBitArray parsableBitArray = this.ColorUtils;
                parsableByteArray.IsEnabledMessageCompanion(parsableBitArray.ColorUtils, 0, 4);
                int i5 = 0 / 8;
                parsableBitArray.FlutterError = 0;
                parsableBitArray.IsEnabledMessage = 0;
                parsableBitArray.FlutterError();
                int iIsEnabledMessage = this.ColorUtils.IsEnabledMessage(16);
                this.ColorUtils.ColorUtils(3);
                if (iIsEnabledMessage == 0) {
                    this.ColorUtils.ColorUtils(13);
                } else {
                    int iIsEnabledMessage2 = this.ColorUtils.IsEnabledMessage(13);
                    if (TsExtractor.this.ICustomTabsCallbackStub.get(iIsEnabledMessage2) == null) {
                        TsExtractor.this.ICustomTabsCallbackStub.put(iIsEnabledMessage2, new SectionReader(TsExtractor.this.new PmtReader(iIsEnabledMessage2)));
                        TsExtractor.ColorUtils(TsExtractor.this);
                    }
                }
            }
            if (TsExtractor.this.ToggleMessage != 2) {
                TsExtractor.this.ICustomTabsCallbackStub.remove(0);
            }
        }
    }

    class PmtReader implements SectionPayloadReader {
        private final int FlutterError;
        private final ParsableBitArray ColorUtils = new ParsableBitArray(new byte[5]);
        private final SparseArray<TsPayloadReader> IsEnabledMessage = new SparseArray<>();
        private final SparseIntArray ColorUtilsCompanion = new SparseIntArray();

        @Override // androidx.media3.extractor.ts.SectionPayloadReader
        public final void IsEnabledMessage(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        }

        public PmtReader(int i) {
            this.FlutterError = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:107:0x02c7  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x019b  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x01a8  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x01cb  */
        @Override // androidx.media3.extractor.ts.SectionPayloadReader
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void ColorUtilsCompanion(androidx.media3.common.util.ParsableByteArray r33) {
            /*
                Method dump skipped, instruction units count: 937
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.ts.TsExtractor.PmtReader.ColorUtilsCompanion(androidx.media3.common.util.ParsableByteArray):void");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        r1 = r1 + 1;
     */
    @Override // androidx.media3.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean ColorUtilsCompanion(androidx.media3.extractor.ExtractorInput r7) throws java.io.IOException {
        /*
            r6 = this;
            androidx.media3.common.util.ParsableByteArray r0 = r6.ICustomTabsCallbackStubProxy
            byte[] r0 = r0.IsEnabledMessage
            r1 = 940(0x3ac, float:1.317E-42)
            r2 = 0
            r7.IsEnabledMessageCompanion(r0, r2, r1)
            r1 = r2
        Lb:
            r3 = 188(0xbc, float:2.63E-43)
            if (r1 >= r3) goto L27
            r3 = r2
        L10:
            r4 = 5
            if (r3 >= r4) goto L22
            int r4 = r3 * 188
            int r4 = r4 + r1
            r4 = r0[r4]
            r5 = 71
            if (r4 == r5) goto L1f
            int r1 = r1 + 1
            goto Lb
        L1f:
            int r3 = r3 + 1
            goto L10
        L22:
            r7.IsEnabledMessageCompanion(r1)
            r7 = 1
            return r7
        L27:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.ts.TsExtractor.ColorUtilsCompanion(androidx.media3.extractor.ExtractorInput):boolean");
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
