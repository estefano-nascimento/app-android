package androidx.media3.extractor.amr;

import android.net.Uri;
import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ConstantBitrateSeekMap;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.text.SubtitleParser;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.appsamurai.storyly.exoplayer2.core.audio.SilenceSkippingAudioProcessor;
import com.appsamurai.storyly.exoplayer2.extractor.audio.AacUtil;
import java.io.EOFException;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
public final class AmrExtractor implements Extractor {
    private static final int IsEnabledMessage;
    private static final int[] WakelockPlusApi;
    private boolean ArtificialStackFrames;
    private boolean CoroutineDebuggingKt;
    private final byte[] ICustomTabsCallback;
    private long ICustomTabsCallbackDefault;
    private TrackOutput ICustomTabsCallbackStub;
    private ExtractorOutput Messages_gKt;
    private int ToggleMessage;
    private long ToggleMessageCompanion;
    private int WakelockPlusApiCodec;
    private int WakelockPlusApiCompanion;
    private final int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;
    private boolean WakelockPlusApiCompanioncodec2;
    private SeekMap _BOUNDARY;
    private int _CREATION;
    public static final ExtractorsFactory ColorUtils = new ExtractorsFactory() { // from class: androidx.media3.extractor.amr.AmrExtractor$$ExternalSyntheticLambda0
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
            return AmrExtractor.IsEnabledMessageCompanion();
        }
    };
    private static final int[] FlutterError = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    private static final byte[] IsEnabledMessageCompanion = Util.IsEnabledMessage("#!AMR\n");
    private static final byte[] ColorUtilsCompanion = Util.IsEnabledMessage("#!AMR-WB\n");

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
    }

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        WakelockPlusApi = iArr;
        IsEnabledMessage = iArr[8];
    }

    static /* synthetic */ Extractor[] IsEnabledMessageCompanion() {
        return new Extractor[]{new AmrExtractor()};
    }

    public AmrExtractor() {
        this(0);
    }

    public AmrExtractor(int i) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = (i & 2) != 0 ? i | 1 : i;
        this.ICustomTabsCallback = new byte[1];
        this.WakelockPlusApiCodec = -1;
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        return FlutterError(extractorInput);
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        this.Messages_gKt = extractorOutput;
        this.ICustomTabsCallbackStub = extractorOutput.IsEnabledMessage(0, 1);
        extractorOutput.ColorUtilsCompanion();
    }

    @Override // androidx.media3.extractor.Extractor
    public final int IsEnabledMessage(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        int i;
        Assertions.IsEnabledMessageCompanion(this.ICustomTabsCallbackStub);
        Util.ColorUtilsCompanion(this.Messages_gKt);
        if (extractorInput.ColorUtilsCompanion() == 0 && !FlutterError(extractorInput)) {
            throw ParserException.ColorUtils("Could not find AMR header.", null);
        }
        if (!this.ArtificialStackFrames) {
            this.ArtificialStackFrames = true;
            boolean z = this.CoroutineDebuggingKt;
            String str = z ? MimeTypes.AUDIO_AMR_WB : MimeTypes.AUDIO_AMR_NB;
            int i2 = z ? AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND : 8000;
            TrackOutput trackOutput = this.ICustomTabsCallbackStub;
            Format.Builder builder = new Format.Builder();
            builder.IEngagementSignalsCallback = androidx.media3.common.MimeTypes.ArtificialStackFrames(str);
            builder.ICustomTabsCallback = IsEnabledMessage;
            builder.FlutterError = 1;
            builder.ICustomTabsServiceStubProxy = i2;
            trackOutput.ColorUtilsCompanion(new Format(builder, (byte) 0));
        }
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(extractorInput);
        long jColorUtils = extractorInput.ColorUtils();
        if (!this.WakelockPlusApiCompanioncodec2) {
            int i3 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if ((i3 & 1) == 0 || jColorUtils == -1 || !((i = this.WakelockPlusApiCodec) == -1 || i == this.WakelockPlusApiCompanion)) {
                SeekMap.Unseekable unseekable = new SeekMap.Unseekable(C.TIME_UNSET);
                this._BOUNDARY = unseekable;
                this.Messages_gKt.IsEnabledMessageCompanion(unseekable);
                this.WakelockPlusApiCompanioncodec2 = true;
            } else if (this._CREATION >= 20 || iIsEnabledMessageCompanion == -1) {
                ConstantBitrateSeekMap constantBitrateSeekMap = new ConstantBitrateSeekMap(jColorUtils, this.WakelockPlusApiCompanionExternalSyntheticLambda1, (int) ((((long) i) * 8000000) / SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US), i, (i3 & 2) != 0);
                this._BOUNDARY = constantBitrateSeekMap;
                this.Messages_gKt.IsEnabledMessageCompanion(constantBitrateSeekMap);
                this.WakelockPlusApiCompanioncodec2 = true;
            }
        }
        return iIsEnabledMessageCompanion;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void ColorUtils(long j, long j2) {
        this.ToggleMessageCompanion = 0L;
        this.WakelockPlusApiCompanion = 0;
        this.ToggleMessage = 0;
        if (j != 0) {
            SeekMap seekMap = this._BOUNDARY;
            if (seekMap instanceof ConstantBitrateSeekMap) {
                this.ICustomTabsCallbackDefault = ((ConstantBitrateSeekMap) seekMap).ColorUtilsCompanion(j);
                return;
            }
        }
        this.ICustomTabsCallbackDefault = 0L;
    }

    private boolean FlutterError(ExtractorInput extractorInput) throws IOException {
        byte[] bArr = IsEnabledMessageCompanion;
        extractorInput.IsEnabledMessageCompanion();
        byte[] bArr2 = new byte[bArr.length];
        extractorInput.IsEnabledMessageCompanion(bArr2, 0, bArr.length);
        if (Arrays.equals(bArr2, bArr)) {
            this.CoroutineDebuggingKt = false;
            extractorInput.IsEnabledMessageCompanion(bArr.length);
            return true;
        }
        byte[] bArr3 = ColorUtilsCompanion;
        extractorInput.IsEnabledMessageCompanion();
        byte[] bArr4 = new byte[bArr3.length];
        extractorInput.IsEnabledMessageCompanion(bArr4, 0, bArr3.length);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.CoroutineDebuggingKt = true;
        extractorInput.IsEnabledMessageCompanion(bArr3.length);
        return true;
    }

    @RequiresNonNull
    private int IsEnabledMessageCompanion(ExtractorInput extractorInput) throws IOException {
        boolean z;
        if (this.ToggleMessage == 0) {
            try {
                extractorInput.IsEnabledMessageCompanion();
                extractorInput.IsEnabledMessageCompanion(this.ICustomTabsCallback, 0, 1);
                byte b = this.ICustomTabsCallback[0];
                if ((b & 131) > 0) {
                    StringBuilder sb = new StringBuilder("Invalid padding bits for frame header ");
                    sb.append((int) b);
                    throw ParserException.ColorUtils(sb.toString(), null);
                }
                int i = (b >> 3) & 15;
                if (i < 0 || i > 15 || ((!(z = this.CoroutineDebuggingKt) || (i >= 10 && i <= 13)) && (z || (i >= 12 && i <= 14)))) {
                    StringBuilder sb2 = new StringBuilder("Illegal AMR ");
                    sb2.append(this.CoroutineDebuggingKt ? "WB" : "NB");
                    sb2.append(" frame type ");
                    sb2.append(i);
                    throw ParserException.ColorUtils(sb2.toString(), null);
                }
                int i2 = z ? WakelockPlusApi[i] : FlutterError[i];
                this.WakelockPlusApiCompanion = i2;
                this.ToggleMessage = i2;
                if (this.WakelockPlusApiCodec == -1) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 = extractorInput.ColorUtilsCompanion();
                    this.WakelockPlusApiCodec = this.WakelockPlusApiCompanion;
                }
                if (this.WakelockPlusApiCodec == this.WakelockPlusApiCompanion) {
                    this._CREATION++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iColorUtils = this.ICustomTabsCallbackStub.ColorUtils(extractorInput, this.ToggleMessage, true);
        if (iColorUtils == -1) {
            return -1;
        }
        int i3 = this.ToggleMessage - iColorUtils;
        this.ToggleMessage = i3;
        if (i3 > 0) {
            return 0;
        }
        this.ICustomTabsCallbackStub.ColorUtilsCompanion(this.ToggleMessageCompanion + this.ICustomTabsCallbackDefault, 1, this.WakelockPlusApiCompanion, 0, null);
        this.ToggleMessageCompanion += SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US;
        return 0;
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
