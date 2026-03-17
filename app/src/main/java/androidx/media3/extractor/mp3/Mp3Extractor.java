package androidx.media3.extractor.mp3;

import android.net.Uri;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.DiscardingTrackOutput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.Id3Peeker;
import androidx.media3.extractor.MpegAudioUtil;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.metadata.id3.Id3Decoder;
import androidx.media3.extractor.metadata.id3.TextInformationFrame;
import androidx.media3.extractor.text.SubtitleParser;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.EOFException;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class Mp3Extractor implements Extractor {
    public static final ExtractorsFactory ColorUtils = new ExtractorsFactory() { // from class: androidx.media3.extractor.mp3.Mp3Extractor$$ExternalSyntheticLambda0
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
            return Mp3Extractor.FlutterError();
        }
    };
    private static final Id3Decoder.FramePredicate FlutterError = new Id3Decoder.FramePredicate() { // from class: androidx.media3.extractor.mp3.Mp3Extractor$$ExternalSyntheticLambda1
        @Override // androidx.media3.extractor.metadata.id3.Id3Decoder.FramePredicate
        public final boolean IsEnabledMessage(int i, int i2, int i3, int i4, int i5) {
            return Mp3Extractor.ColorUtils(i, i2, i3, i4, i5);
        }
    };
    private TrackOutput ArtificialStackFrames;
    public boolean ColorUtilsCompanion;
    private long CoroutineDebuggingKt;
    private Seeker ICustomTabsCallback;
    private final ParsableByteArray ICustomTabsCallbackDefault;
    private final MpegAudioUtil.Header ICustomTabsCallbackStubProxy;
    private int ICustomTabsService;
    private TrackOutput IsEnabledMessage;
    private long IsEnabledMessageCompanion;
    private ExtractorOutput Messages_gKt;
    private final long ToggleMessage;
    private final int ToggleMessageCompanion;
    private final GaplessInfoHolder WakelockPlusApi;
    private boolean WakelockPlusApiCodec;
    private long WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private Metadata WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Id3Peeker WakelockPlusApiCompanioncodec2;
    private final TrackOutput _BOUNDARY;
    private long _CREATION;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    static /* synthetic */ boolean ColorUtils(int i, int i2, int i3, int i4, int i5) {
        return (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) || (i2 == 77 && i3 == 76 && i4 == 76 && (i5 == 84 || i == 2));
    }

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
    }

    static /* synthetic */ Extractor[] FlutterError() {
        return new Extractor[]{new Mp3Extractor()};
    }

    public Mp3Extractor() {
        this(0);
    }

    public Mp3Extractor(int i) {
        this(i, C.TIME_UNSET);
    }

    public Mp3Extractor(int i, long j) {
        this.ToggleMessageCompanion = (i & 2) != 0 ? i | 1 : i;
        this.ToggleMessage = j;
        this.ICustomTabsCallbackDefault = new ParsableByteArray(10);
        this.ICustomTabsCallbackStubProxy = new MpegAudioUtil.Header();
        this.WakelockPlusApi = new GaplessInfoHolder();
        this.IsEnabledMessageCompanion = C.TIME_UNSET;
        this.WakelockPlusApiCompanioncodec2 = new Id3Peeker();
        DiscardingTrackOutput discardingTrackOutput = new DiscardingTrackOutput();
        this._BOUNDARY = discardingTrackOutput;
        this.IsEnabledMessage = discardingTrackOutput;
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        return IsEnabledMessage(extractorInput, true);
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        this.Messages_gKt = extractorOutput;
        TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(0, 1);
        this.ArtificialStackFrames = trackOutputIsEnabledMessage;
        this.IsEnabledMessage = trackOutputIsEnabledMessage;
        this.Messages_gKt.ColorUtilsCompanion();
    }

    @Override // androidx.media3.extractor.Extractor
    public final void ColorUtils(long j, long j2) {
        this.ICustomTabsService = 0;
        this.IsEnabledMessageCompanion = C.TIME_UNSET;
        this._CREATION = 0L;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
        this.CoroutineDebuggingKt = j2;
        Seeker seeker = this.ICustomTabsCallback;
        if (!(seeker instanceof IndexSeeker) || ((IndexSeeker) seeker).ColorUtilsCompanion(j2)) {
            return;
        }
        this.WakelockPlusApiCodec = true;
        this.IsEnabledMessage = this._BOUNDARY;
    }

    @Override // androidx.media3.extractor.Extractor
    public final int IsEnabledMessage(ExtractorInput extractorInput, PositionHolder positionHolder) throws Throwable {
        Assertions.IsEnabledMessageCompanion(this.ArtificialStackFrames);
        Util.ColorUtilsCompanion(this.Messages_gKt);
        int iIsEnabledMessage = IsEnabledMessage(extractorInput);
        if (iIsEnabledMessage == -1 && (this.ICustomTabsCallback instanceof IndexSeeker)) {
            long j = this.IsEnabledMessageCompanion + ((this._CREATION * 1000000) / ((long) this.ICustomTabsCallbackStubProxy.ColorUtilsCompanion));
            if (this.ICustomTabsCallback.FlutterError() != j) {
                ((IndexSeeker) this.ICustomTabsCallback).IsEnabledMessage = j;
                this.Messages_gKt.IsEnabledMessageCompanion(this.ICustomTabsCallback);
            }
        }
        return iIsEnabledMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ac  */
    @org.checkerframework.checker.nullness.qual.RequiresNonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int IsEnabledMessage(androidx.media3.extractor.ExtractorInput r34) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 936
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.mp3.Mp3Extractor.IsEnabledMessage(androidx.media3.extractor.ExtractorInput):int");
    }

    private boolean IsEnabledMessage(ExtractorInput extractorInput, boolean z) throws Throwable {
        int iFlutterError;
        int iColorUtilsCompanion;
        int i = z ? 32768 : 131072;
        extractorInput.IsEnabledMessageCompanion();
        if (extractorInput.ColorUtilsCompanion() == 0) {
            Metadata metadataIsEnabledMessage = this.WakelockPlusApiCompanioncodec2.IsEnabledMessage(extractorInput, (this.ToggleMessageCompanion & 8) == 0 ? null : FlutterError);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = metadataIsEnabledMessage;
            if (metadataIsEnabledMessage != null) {
                this.WakelockPlusApi.ColorUtils(metadataIsEnabledMessage);
            }
            iFlutterError = (int) extractorInput.FlutterError();
            if (!z) {
                extractorInput.IsEnabledMessageCompanion(iFlutterError);
            }
        } else {
            iFlutterError = 0;
        }
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (!FlutterError(extractorInput)) {
                ParsableByteArray parsableByteArray = this.ICustomTabsCallbackDefault;
                Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
                parsableByteArray.ColorUtils = 0;
                int iFlutterError2 = this.ICustomTabsCallbackDefault.FlutterError();
                if ((i3 == 0 || ((-128000) & iFlutterError2) == (((long) i3) & (-128000))) && (iColorUtilsCompanion = MpegAudioUtil.ColorUtilsCompanion(iFlutterError2)) != -1) {
                    i2++;
                    if (i2 != 1) {
                        if (i2 == 4) {
                            break;
                        }
                    } else {
                        this.ICustomTabsCallbackStubProxy.ColorUtils(iFlutterError2);
                        i3 = iFlutterError2;
                    }
                    extractorInput.IsEnabledMessage(iColorUtilsCompanion - 4);
                } else {
                    int i5 = i4 + 1;
                    if (i4 == i) {
                        if (z) {
                            return false;
                        }
                        throw ParserException.ColorUtils("Searched too many bytes.", null);
                    }
                    if (z) {
                        extractorInput.IsEnabledMessageCompanion();
                        extractorInput.IsEnabledMessage(iFlutterError + i5);
                    } else {
                        extractorInput.IsEnabledMessageCompanion(1);
                    }
                    i3 = 0;
                    i4 = i5;
                    i2 = 0;
                }
            } else if (i2 <= 0) {
                throw new EOFException();
            }
        }
        if (z) {
            extractorInput.IsEnabledMessageCompanion(iFlutterError + i4);
        } else {
            extractorInput.IsEnabledMessageCompanion();
        }
        this.ICustomTabsService = i3;
        return true;
    }

    private boolean FlutterError(ExtractorInput extractorInput) throws IOException {
        Seeker seeker = this.ICustomTabsCallback;
        if (seeker != null) {
            long jColorUtils = seeker.ColorUtils();
            if (jColorUtils != -1 && extractorInput.FlutterError() > jColorUtils - 4) {
                return true;
            }
        }
        try {
            return !extractorInput.ColorUtils(this.ICustomTabsCallbackDefault.IsEnabledMessage, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private static long ColorUtils(Metadata metadata) {
        if (metadata == null) {
            return C.TIME_UNSET;
        }
        int length = metadata.entries.length;
        for (int i = 0; i < length; i++) {
            Metadata.Entry entry = metadata.entries[i];
            if (entry instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) entry;
                if (textInformationFrame.id.equals("TLEN")) {
                    return Util.ColorUtilsCompanion(Long.parseLong(textInformationFrame.values.get(0)));
                }
            }
        }
        return C.TIME_UNSET;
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
