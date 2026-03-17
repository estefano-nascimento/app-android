package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.DiscardingTrackOutput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.Arrays;
import java.util.Collections;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
public final class AdtsReader implements ElementaryStreamReader {
    private static final byte[] ToggleMessage = {73, 68, 51};
    private long ArtificialStackFrames;
    int ColorUtils;
    boolean ColorUtilsCompanion;
    private final ParsableByteArray CoroutineDebuggingKt;
    long FlutterError;
    private boolean ICustomTabsCallback;
    private boolean ICustomTabsCallbackDefault;
    private final int ICustomTabsCallbackStub;
    private TrackOutput ICustomTabsCallbackStubProxy;
    private int ICustomTabsCallback_Parcel;
    int IsEnabledMessage;
    int IsEnabledMessageCompanion;
    private int Messages_gKt;
    private TrackOutput ToggleMessageCompanion;
    private final ParsableBitArray WakelockPlusApi;
    private final boolean WakelockPlusApiCodec;
    long WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private String WakelockPlusApiCompanioncodec2;
    private final String _BOUNDARY;
    private TrackOutput _CREATION;

    public static boolean FlutterError(int i) {
        return (i & 65526) == 65520;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void ColorUtilsCompanion(boolean z) {
    }

    public AdtsReader() {
        this(true, null, 0);
    }

    public AdtsReader(boolean z, String str, int i) {
        this.WakelockPlusApi = new ParsableBitArray(new byte[7]);
        this.CoroutineDebuggingKt = new ParsableByteArray(Arrays.copyOf(ToggleMessage, 10));
        this.IsEnabledMessageCompanion = 0;
        this.ColorUtils = 0;
        this.IsEnabledMessage = 256;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -1;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1;
        this.FlutterError = C.TIME_UNSET;
        this.WakelockPlusApiCompanion = C.TIME_UNSET;
        this.WakelockPlusApiCodec = z;
        this._BOUNDARY = str;
        this.ICustomTabsCallbackStub = i;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void IsEnabledMessage() {
        this.WakelockPlusApiCompanion = C.TIME_UNSET;
        this.ColorUtilsCompanion = false;
        this.IsEnabledMessageCompanion = 0;
        this.ColorUtils = 0;
        this.IsEnabledMessage = 256;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.FlutterError();
        if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
            this.WakelockPlusApiCompanioncodec2 = trackIdGenerator.IsEnabledMessage;
            if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
                TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(trackIdGenerator.ColorUtils, 1);
                this.ICustomTabsCallbackStubProxy = trackOutputIsEnabledMessage;
                this.ToggleMessageCompanion = trackOutputIsEnabledMessage;
                if (this.WakelockPlusApiCodec) {
                    trackIdGenerator.FlutterError();
                    if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
                        TrackOutput trackOutputIsEnabledMessage2 = extractorOutput.IsEnabledMessage(trackIdGenerator.ColorUtils, 5);
                        this._CREATION = trackOutputIsEnabledMessage2;
                        Format.Builder builder = new Format.Builder();
                        if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
                            builder.WakelockPlusApiCompanioncodec2 = trackIdGenerator.IsEnabledMessage;
                            builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_ID3);
                            trackOutputIsEnabledMessage2.ColorUtilsCompanion(new Format(builder, (byte) 0));
                            return;
                        }
                        throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
                    }
                    throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
                }
                this._CREATION = new DiscardingTrackOutput();
                return;
            }
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
        throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void IsEnabledMessage(ParsableByteArray parsableByteArray) throws ParserException {
        Assertions.FlutterError(this.ICustomTabsCallbackStubProxy);
        Util.ColorUtilsCompanion(this.ToggleMessageCompanion);
        Util.ColorUtilsCompanion(this._CREATION);
        while (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils > 0) {
            int i = this.IsEnabledMessageCompanion;
            if (i == 0) {
                ColorUtilsCompanion(parsableByteArray);
            } else if (i == 1) {
                FlutterError(parsableByteArray);
            } else if (i != 2) {
                if (i == 3) {
                    if (FlutterError(parsableByteArray, this.WakelockPlusApi.ColorUtils, this.ICustomTabsCallback ? 7 : 5)) {
                        ColorUtilsCompanion();
                    }
                } else if (i == 4) {
                    ColorUtils(parsableByteArray);
                } else {
                    throw new IllegalStateException();
                }
            } else if (FlutterError(parsableByteArray, this.CoroutineDebuggingKt.IsEnabledMessage, 10)) {
                IsEnabledMessageCompanion();
            }
        }
    }

    @RequiresNonNull
    private void IsEnabledMessageCompanion() {
        this._CREATION.FlutterError(this.CoroutineDebuggingKt, 10);
        ParsableByteArray parsableByteArray = this.CoroutineDebuggingKt;
        Assertions.ColorUtilsCompanion(6 <= parsableByteArray.ColorUtilsCompanion);
        parsableByteArray.ColorUtils = 6;
        TrackOutput trackOutput = this._CREATION;
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = this.CoroutineDebuggingKt.WakelockPlusApiCompanionExternalSyntheticLambda0() + 10;
        this.IsEnabledMessageCompanion = 4;
        this.ColorUtils = 10;
        this.ToggleMessageCompanion = trackOutput;
        this.ArtificialStackFrames = 0L;
        this.ICustomTabsCallback_Parcel = iWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    private void FlutterError(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils == 0) {
            return;
        }
        this.WakelockPlusApi.ColorUtils[0] = parsableByteArray.IsEnabledMessage[parsableByteArray.ColorUtils];
        ParsableBitArray parsableBitArray = this.WakelockPlusApi;
        int i = 2 / 8;
        parsableBitArray.FlutterError = 0;
        parsableBitArray.IsEnabledMessage = 2;
        parsableBitArray.FlutterError();
        int iIsEnabledMessage = this.WakelockPlusApi.IsEnabledMessage(4);
        int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (i2 == -1 || iIsEnabledMessage == i2) {
            if (!this.ColorUtilsCompanion) {
                this.ColorUtilsCompanion = true;
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = this.Messages_gKt;
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = iIsEnabledMessage;
            }
            this.IsEnabledMessageCompanion = 3;
            this.ColorUtils = 0;
            return;
        }
        this.ColorUtilsCompanion = false;
        this.IsEnabledMessageCompanion = 0;
        this.ColorUtils = 0;
        this.IsEnabledMessage = 256;
    }

    private boolean FlutterError(ParsableByteArray parsableByteArray, byte[] bArr, int i) {
        int iMin = Math.min(parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils, i - this.ColorUtils);
        parsableByteArray.IsEnabledMessageCompanion(bArr, this.ColorUtils, iMin);
        int i2 = this.ColorUtils + iMin;
        this.ColorUtils = i2;
        return i2 == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x011a, code lost:
    
        r16.Messages_gKt = (r8 & 8) >> 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0122, code lost:
    
        if ((r8 & 1) == 0) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0124, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0126, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0127, code lost:
    
        r16.ICustomTabsCallback = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x012b, code lost:
    
        if (r16.ColorUtilsCompanion != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x012d, code lost:
    
        r16.IsEnabledMessageCompanion = 1;
        r16.ColorUtils = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0132, code lost:
    
        r16.IsEnabledMessageCompanion = 3;
        r16.ColorUtils = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0137, code lost:
    
        if (r7 < 0) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x013b, code lost:
    
        if (r7 > r17.ColorUtilsCompanion) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x013d, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x013e, code lost:
    
        androidx.media3.common.util.Assertions.ColorUtilsCompanion(r5);
        r17.ColorUtils = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0143, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ColorUtilsCompanion(androidx.media3.common.util.ParsableByteArray r17) {
        /*
            Method dump skipped, instruction units count: 414
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.ts.AdtsReader.ColorUtilsCompanion(androidx.media3.common.util.ParsableByteArray):void");
    }

    @RequiresNonNull
    private void ColorUtilsCompanion() throws ParserException {
        ParsableBitArray parsableBitArray = this.WakelockPlusApi;
        int i = 0 / 8;
        parsableBitArray.FlutterError = 0;
        parsableBitArray.IsEnabledMessage = 0;
        parsableBitArray.FlutterError();
        if (!this.ICustomTabsCallbackDefault) {
            int i2 = 2;
            int iIsEnabledMessage = this.WakelockPlusApi.IsEnabledMessage(2) + 1;
            if (iIsEnabledMessage != 2) {
                StringBuilder sb = new StringBuilder("Detected audio object type: ");
                sb.append(iIsEnabledMessage);
                sb.append(", but assuming AAC LC.");
                Log.ColorUtils("AdtsReader", sb.toString());
            } else {
                i2 = iIsEnabledMessage;
            }
            this.WakelockPlusApi.ColorUtils(5);
            byte[] bArrIsEnabledMessage = AacUtil.IsEnabledMessage(i2, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.WakelockPlusApi.IsEnabledMessage(3));
            AacUtil.Config configIsEnabledMessageCompanion = AacUtil.IsEnabledMessageCompanion(bArrIsEnabledMessage);
            Format.Builder builder = new Format.Builder();
            builder.WakelockPlusApiCompanioncodec2 = this.WakelockPlusApiCompanioncodec2;
            builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AAC);
            builder.ColorUtilsCompanion = configIsEnabledMessageCompanion.ColorUtils;
            builder.FlutterError = configIsEnabledMessageCompanion.IsEnabledMessageCompanion;
            builder.ICustomTabsServiceStubProxy = configIsEnabledMessageCompanion.FlutterError;
            builder._CREATION = Collections.singletonList(bArrIsEnabledMessage);
            builder._BOUNDARY = this._BOUNDARY;
            builder.ICustomTabsService_Parcel = this.ICustomTabsCallbackStub;
            Format format = new Format(builder, (byte) 0);
            this.FlutterError = 1024000000 / ((long) format.AudioAttributesImplBaseParcelizer);
            this.ICustomTabsCallbackStubProxy.ColorUtilsCompanion(format);
            this.ICustomTabsCallbackDefault = true;
        } else {
            this.WakelockPlusApi.ColorUtils(10);
        }
        this.WakelockPlusApi.ColorUtils(4);
        int iIsEnabledMessage2 = this.WakelockPlusApi.IsEnabledMessage(13);
        int i3 = iIsEnabledMessage2 - 7;
        if (this.ICustomTabsCallback) {
            i3 = iIsEnabledMessage2 - 9;
        }
        TrackOutput trackOutput = this.ICustomTabsCallbackStubProxy;
        long j = this.FlutterError;
        this.IsEnabledMessageCompanion = 4;
        this.ColorUtils = 0;
        this.ToggleMessageCompanion = trackOutput;
        this.ArtificialStackFrames = j;
        this.ICustomTabsCallback_Parcel = i3;
    }

    @RequiresNonNull
    private void ColorUtils(ParsableByteArray parsableByteArray) {
        int iMin = Math.min(parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils, this.ICustomTabsCallback_Parcel - this.ColorUtils);
        this.ToggleMessageCompanion.FlutterError(parsableByteArray, iMin);
        int i = this.ColorUtils + iMin;
        this.ColorUtils = i;
        if (i == this.ICustomTabsCallback_Parcel) {
            Assertions.FlutterError(this.WakelockPlusApiCompanion != C.TIME_UNSET);
            this.ToggleMessageCompanion.ColorUtilsCompanion(this.WakelockPlusApiCompanion, 1, this.ICustomTabsCallback_Parcel, 0, null);
            this.WakelockPlusApiCompanion += this.ArtificialStackFrames;
            this.IsEnabledMessageCompanion = 0;
            this.ColorUtils = 0;
            this.IsEnabledMessage = 256;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(long j, int i) {
        this.WakelockPlusApiCompanion = j;
    }
}
