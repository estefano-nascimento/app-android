package androidx.media3.extractor.text.cea;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleDecoderException;
import androidx.media3.extractor.text.SubtitleInputBuffer;
import androidx.media3.extractor.text.SubtitleOutputBuffer;
import androidx.media3.extractor.text.cea.Cea708Decoder;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes6.dex */
public final class Cea708Decoder extends CeaDecoder {
    private final int ArtificialStackFrames;
    private List<Cue> ColorUtilsCompanion;
    private final CueInfoBuilder[] FlutterError;
    private CueInfoBuilder Messages_gKt;
    private final boolean ToggleMessage;
    private DtvCcPacket ToggleMessageCompanion;
    private List<Cue> WakelockPlusApi;
    private int WakelockPlusApiCompanion;
    private final ParsableByteArray IsEnabledMessageCompanion = new ParsableByteArray();
    private final ParsableBitArray ColorUtils = new ParsableBitArray();
    private int WakelockPlusApiCodec = -1;

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    public final /* bridge */ /* synthetic */ void IsEnabledMessageCompanion(SubtitleInputBuffer subtitleInputBuffer) throws SubtitleDecoderException {
        super.IsEnabledMessageCompanion(subtitleInputBuffer);
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.decoder.Decoder
    public final /* bridge */ /* synthetic */ void FlutterError() {
        super.FlutterError();
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.extractor.text.SubtitleDecoder
    public final /* bridge */ /* synthetic */ void IsEnabledMessageCompanion(long j) {
        super.IsEnabledMessageCompanion(j);
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: ToggleMessageCompanion */
    public final /* bridge */ /* synthetic */ SubtitleInputBuffer IsEnabledMessageCompanion() throws SubtitleDecoderException {
        return super.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: WakelockPlusApi */
    public final /* bridge */ /* synthetic */ SubtitleOutputBuffer ColorUtils() throws SubtitleDecoderException {
        return super.ColorUtils();
    }

    public Cea708Decoder(int i, List<byte[]> list) {
        this.ArtificialStackFrames = i == -1 ? 1 : i;
        this.ToggleMessage = list != null && CodecSpecificDataUtil.ColorUtils(list);
        this.FlutterError = new CueInfoBuilder[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.FlutterError[i2] = new CueInfoBuilder();
        }
        this.Messages_gKt = this.FlutterError[0];
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.decoder.Decoder
    public final void IsEnabledMessage() {
        super.IsEnabledMessage();
        this.ColorUtilsCompanion = null;
        this.WakelockPlusApi = null;
        this.WakelockPlusApiCompanion = 0;
        this.Messages_gKt = this.FlutterError[0];
        for (int i = 0; i < 8; i++) {
            this.FlutterError[i].ColorUtils();
        }
        this.ToggleMessageCompanion = null;
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    protected final Subtitle ToggleMessage() {
        List<Cue> list = this.ColorUtilsCompanion;
        this.WakelockPlusApi = list;
        return new CeaSubtitle((List) Assertions.FlutterError(list));
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    protected final void IsEnabledMessageCompanion(SubtitleInputBuffer subtitleInputBuffer) {
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.FlutterError(subtitleInputBuffer.IsEnabledMessageCompanion);
        byte[] bArrArray = byteBuffer.array();
        ParsableByteArray parsableByteArray = this.IsEnabledMessageCompanion;
        int iLimit = byteBuffer.limit();
        parsableByteArray.IsEnabledMessage = bArrArray;
        parsableByteArray.ColorUtilsCompanion = iLimit;
        parsableByteArray.ColorUtils = 0;
        while (true) {
            ParsableByteArray parsableByteArray2 = this.IsEnabledMessageCompanion;
            if (parsableByteArray2.ColorUtilsCompanion - parsableByteArray2.ColorUtils < 3) {
                return;
            }
            ParsableByteArray parsableByteArray3 = this.IsEnabledMessageCompanion;
            byte[] bArr = parsableByteArray3.IsEnabledMessage;
            int i = parsableByteArray3.ColorUtils;
            parsableByteArray3.ColorUtils = i + 1;
            byte b = bArr[i];
            int i2 = b & 3;
            boolean z = (b & 4) == 4;
            ParsableByteArray parsableByteArray4 = this.IsEnabledMessageCompanion;
            byte[] bArr2 = parsableByteArray4.IsEnabledMessage;
            int i3 = parsableByteArray4.ColorUtils;
            parsableByteArray4.ColorUtils = i3 + 1;
            byte b2 = (byte) (bArr2[i3] & 255);
            ParsableByteArray parsableByteArray5 = this.IsEnabledMessageCompanion;
            byte[] bArr3 = parsableByteArray5.IsEnabledMessage;
            int i4 = parsableByteArray5.ColorUtils;
            parsableByteArray5.ColorUtils = i4 + 1;
            byte b3 = (byte) (bArr3[i4] & 255);
            if (i2 == 2 || i2 == 3) {
                if (z) {
                    if (i2 == 3) {
                        ColorUtilsCompanion();
                        int i5 = (b2 & 192) >> 6;
                        int i6 = this.WakelockPlusApiCodec;
                        if (i6 != -1 && i5 != (i6 + 1) % 4) {
                            for (int i7 = 0; i7 < 8; i7++) {
                                this.FlutterError[i7].ColorUtils();
                            }
                            StringBuilder sb = new StringBuilder("Sequence number discontinuity. previous=");
                            sb.append(this.WakelockPlusApiCodec);
                            sb.append(" current=");
                            sb.append(i5);
                            Log.ColorUtils("Cea708Decoder", sb.toString());
                        }
                        this.WakelockPlusApiCodec = i5;
                        int i8 = b2 & 63;
                        if (i8 == 0) {
                            i8 = 64;
                        }
                        DtvCcPacket dtvCcPacket = new DtvCcPacket(i5, i8);
                        this.ToggleMessageCompanion = dtvCcPacket;
                        byte[] bArr4 = dtvCcPacket.ColorUtils;
                        DtvCcPacket dtvCcPacket2 = this.ToggleMessageCompanion;
                        int i9 = dtvCcPacket2.IsEnabledMessageCompanion;
                        dtvCcPacket2.IsEnabledMessageCompanion = i9 + 1;
                        bArr4[i9] = b3;
                    } else {
                        Assertions.ColorUtilsCompanion(i2 == 2);
                        DtvCcPacket dtvCcPacket3 = this.ToggleMessageCompanion;
                        if (dtvCcPacket3 == null) {
                            Log.FlutterError("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr5 = dtvCcPacket3.ColorUtils;
                            DtvCcPacket dtvCcPacket4 = this.ToggleMessageCompanion;
                            int i10 = dtvCcPacket4.IsEnabledMessageCompanion;
                            dtvCcPacket4.IsEnabledMessageCompanion = i10 + 1;
                            bArr5[i10] = b2;
                            byte[] bArr6 = this.ToggleMessageCompanion.ColorUtils;
                            DtvCcPacket dtvCcPacket5 = this.ToggleMessageCompanion;
                            int i11 = dtvCcPacket5.IsEnabledMessageCompanion;
                            dtvCcPacket5.IsEnabledMessageCompanion = i11 + 1;
                            bArr6[i11] = b3;
                        }
                    }
                    if (this.ToggleMessageCompanion.IsEnabledMessageCompanion == (this.ToggleMessageCompanion.ColorUtilsCompanion * 2) - 1) {
                        ColorUtilsCompanion();
                    }
                }
            }
        }
    }

    private List<Cue> WakelockPlusApiCompanioncodec2() {
        Cea708CueInfo cea708CueInfoIsEnabledMessage;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            if (!this.FlutterError[i].IsEnabledMessageCompanion() && this.FlutterError[i].ICustomTabsCallbackStubProxy && (cea708CueInfoIsEnabledMessage = this.FlutterError[i].IsEnabledMessage()) != null) {
                arrayList.add(cea708CueInfoIsEnabledMessage);
            }
        }
        Collections.sort(arrayList, Cea708CueInfo.IsEnabledMessage);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList2.add(((Cea708CueInfo) arrayList.get(i2)).FlutterError);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    static final class DtvCcPacket {
        public final byte[] ColorUtils;
        public final int ColorUtilsCompanion;
        public final int IsEnabledMessage;
        int IsEnabledMessageCompanion = 0;

        public DtvCcPacket(int i, int i2) {
            this.IsEnabledMessage = i;
            this.ColorUtilsCompanion = i2;
            this.ColorUtils = new byte[(i2 * 2) - 1];
        }
    }

    static final class CueInfoBuilder {
        public static final int ColorUtils = IsEnabledMessage(2, 2, 2, 0);
        public static final int ColorUtilsCompanion;
        static final int[] FlutterError;
        public static final int IsEnabledMessage;
        static final int[] IsEnabledMessageCompanion;
        static final int[] Messages_gKt;
        static final int[] ToggleMessage;
        static final int[] ToggleMessageCompanion;
        static final int[] WakelockPlusApi;
        static final int[] WakelockPlusApiCompanion;
        static final boolean[] WakelockPlusApiCompanionExternalSyntheticLambda0;
        boolean CoroutineDebuggingKt;
        int ICustomTabsCallback;
        int ICustomTabsCallbackStub;
        boolean ICustomTabsCallbackStubProxy;
        int ICustomTabsCallback_Parcel;
        int ICustomTabsService;
        int ICustomTabsServiceDefault;
        private int ICustomTabsServiceStub;
        int ICustomTabsServiceStubProxy;
        private int ICustomTabsService_Parcel;
        private int IEngagementSignalsCallback;
        private int IEngagementSignalsCallbackDefault;
        private int IEngagementSignalsCallback_Parcel;
        private int IPostMessageService;
        int WakelockPlusApiCodec;
        int WakelockPlusApiCompanionExternalSyntheticLambda1;
        boolean WakelockPlusApiCompanioncodec2;
        int _BOUNDARY;
        int _CREATION;
        final List<SpannableString> ICustomTabsCallbackDefault = new ArrayList();
        final SpannableStringBuilder ArtificialStackFrames = new SpannableStringBuilder();

        static {
            int iIsEnabledMessage = IsEnabledMessage(0, 0, 0, 0);
            IsEnabledMessage = iIsEnabledMessage;
            int iIsEnabledMessage2 = IsEnabledMessage(0, 0, 0, 3);
            ColorUtilsCompanion = iIsEnabledMessage2;
            WakelockPlusApi = new int[]{0, 0, 0, 0, 0, 2, 0};
            WakelockPlusApiCompanion = new int[]{0, 0, 0, 0, 0, 0, 2};
            ToggleMessageCompanion = new int[]{3, 3, 3, 3, 3, 3, 1};
            WakelockPlusApiCompanionExternalSyntheticLambda0 = new boolean[]{false, false, false, true, true, true, false};
            Messages_gKt = new int[]{iIsEnabledMessage, iIsEnabledMessage2, iIsEnabledMessage, iIsEnabledMessage, iIsEnabledMessage2, iIsEnabledMessage, iIsEnabledMessage};
            ToggleMessage = new int[]{0, 1, 2, 3, 4, 3, 4};
            IsEnabledMessageCompanion = new int[]{0, 0, 0, 0, 0, 3, 3};
            FlutterError = new int[]{iIsEnabledMessage, iIsEnabledMessage, iIsEnabledMessage, iIsEnabledMessage, iIsEnabledMessage, iIsEnabledMessage2, iIsEnabledMessage2};
        }

        public CueInfoBuilder() {
            ColorUtils();
        }

        public final void ColorUtils() {
            FlutterError();
            this.WakelockPlusApiCompanioncodec2 = false;
            this.ICustomTabsCallbackStubProxy = false;
            this.ICustomTabsCallback = 4;
            this.CoroutineDebuggingKt = false;
            this.ICustomTabsServiceDefault = 0;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
            this.WakelockPlusApiCodec = 0;
            this.ICustomTabsCallbackStub = 15;
            this._BOUNDARY = 0;
            this.ICustomTabsServiceStubProxy = 0;
            this._CREATION = 0;
            int i = IsEnabledMessage;
            this.ICustomTabsService = i;
            this.ICustomTabsService_Parcel = ColorUtils;
            this.IEngagementSignalsCallback = i;
        }

        public final void FlutterError() {
            this.ICustomTabsCallbackDefault.clear();
            this.ArtificialStackFrames.clear();
            this.IEngagementSignalsCallback_Parcel = -1;
            this.IPostMessageService = -1;
            this.IEngagementSignalsCallbackDefault = -1;
            this.ICustomTabsServiceStub = -1;
            this.ICustomTabsCallback_Parcel = 0;
        }

        public final void IsEnabledMessage(boolean z, boolean z2) {
            if (this.IEngagementSignalsCallback_Parcel != -1) {
                if (!z) {
                    this.ArtificialStackFrames.setSpan(new StyleSpan(2), this.IEngagementSignalsCallback_Parcel, this.ArtificialStackFrames.length(), 33);
                    this.IEngagementSignalsCallback_Parcel = -1;
                }
            } else if (z) {
                this.IEngagementSignalsCallback_Parcel = this.ArtificialStackFrames.length();
            }
            if (this.IPostMessageService == -1) {
                if (z2) {
                    this.IPostMessageService = this.ArtificialStackFrames.length();
                }
            } else {
                if (z2) {
                    return;
                }
                this.ArtificialStackFrames.setSpan(new UnderlineSpan(), this.IPostMessageService, this.ArtificialStackFrames.length(), 33);
                this.IPostMessageService = -1;
            }
        }

        public final void FlutterError(int i, int i2) {
            if (this.IEngagementSignalsCallbackDefault != -1 && this.ICustomTabsService_Parcel != i) {
                this.ArtificialStackFrames.setSpan(new ForegroundColorSpan(this.ICustomTabsService_Parcel), this.IEngagementSignalsCallbackDefault, this.ArtificialStackFrames.length(), 33);
            }
            if (i != ColorUtils) {
                this.IEngagementSignalsCallbackDefault = this.ArtificialStackFrames.length();
                this.ICustomTabsService_Parcel = i;
            }
            if (this.ICustomTabsServiceStub != -1 && this.IEngagementSignalsCallback != i2) {
                this.ArtificialStackFrames.setSpan(new BackgroundColorSpan(this.IEngagementSignalsCallback), this.ICustomTabsServiceStub, this.ArtificialStackFrames.length(), 33);
            }
            if (i2 != IsEnabledMessage) {
                this.ICustomTabsServiceStub = this.ArtificialStackFrames.length();
                this.IEngagementSignalsCallback = i2;
            }
        }

        public final void FlutterError(char c) {
            if (c == '\n') {
                this.ICustomTabsCallbackDefault.add(ColorUtilsCompanion());
                this.ArtificialStackFrames.clear();
                if (this.IEngagementSignalsCallback_Parcel != -1) {
                    this.IEngagementSignalsCallback_Parcel = 0;
                }
                if (this.IPostMessageService != -1) {
                    this.IPostMessageService = 0;
                }
                if (this.IEngagementSignalsCallbackDefault != -1) {
                    this.IEngagementSignalsCallbackDefault = 0;
                }
                if (this.ICustomTabsServiceStub != -1) {
                    this.ICustomTabsServiceStub = 0;
                }
                while (true) {
                    if (this.ICustomTabsCallbackDefault.size() >= this.ICustomTabsCallbackStub || this.ICustomTabsCallbackDefault.size() >= 15) {
                        this.ICustomTabsCallbackDefault.remove(0);
                    } else {
                        this.ICustomTabsCallback_Parcel = this.ICustomTabsCallbackDefault.size();
                        return;
                    }
                }
            } else {
                this.ArtificialStackFrames.append(c);
            }
        }

        private SpannableString ColorUtilsCompanion() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.ArtificialStackFrames);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.IEngagementSignalsCallback_Parcel != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.IEngagementSignalsCallback_Parcel, length, 33);
                }
                if (this.IPostMessageService != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.IPostMessageService, length, 33);
                }
                if (this.IEngagementSignalsCallbackDefault != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.ICustomTabsService_Parcel), this.IEngagementSignalsCallbackDefault, length, 33);
                }
                if (this.ICustomTabsServiceStub != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.IEngagementSignalsCallback), this.ICustomTabsServiceStub, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public final Cea708CueInfo IsEnabledMessage() {
            Layout.Alignment alignment;
            float f;
            float f2;
            if (IsEnabledMessageCompanion()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i = 0; i < this.ICustomTabsCallbackDefault.size(); i++) {
                spannableStringBuilder.append((CharSequence) this.ICustomTabsCallbackDefault.get(i));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) ColorUtilsCompanion());
            int i2 = this._BOUNDARY;
            if (i2 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i2 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i2 != 2) {
                if (i2 != 3) {
                    StringBuilder sb = new StringBuilder("Unexpected justification value: ");
                    sb.append(this._BOUNDARY);
                    throw new IllegalArgumentException(sb.toString());
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            Layout.Alignment alignment2 = alignment;
            if (this.CoroutineDebuggingKt) {
                f = this.WakelockPlusApiCompanionExternalSyntheticLambda1 / 99.0f;
                f2 = this.ICustomTabsServiceDefault / 99.0f;
            } else {
                f = this.WakelockPlusApiCompanionExternalSyntheticLambda1 / 209.0f;
                f2 = this.ICustomTabsServiceDefault / 74.0f;
            }
            int i3 = this.WakelockPlusApiCodec;
            int i4 = i3 / 3;
            int i5 = i3 % 3;
            return new Cea708CueInfo(spannableStringBuilder, alignment2, (f2 * 0.9f) + 0.05f, i4 == 0 ? 0 : i4 == 1 ? 1 : 2, (f * 0.9f) + 0.05f, i5 == 0 ? 0 : i5 == 1 ? 1 : 2, this.ICustomTabsService != IsEnabledMessage, this.ICustomTabsService, this.ICustomTabsCallback);
        }

        public static int ColorUtilsCompanion(int i, int i2, int i3) {
            return IsEnabledMessage(i, i2, i3, 0);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static int IsEnabledMessage(int r4, int r5, int r6, int r7) {
            /*
                r0 = 4
                androidx.media3.common.util.Assertions.ColorUtilsCompanion(r4, r0)
                androidx.media3.common.util.Assertions.ColorUtilsCompanion(r5, r0)
                androidx.media3.common.util.Assertions.ColorUtilsCompanion(r6, r0)
                androidx.media3.common.util.Assertions.ColorUtilsCompanion(r7, r0)
                r0 = 1
                r1 = 255(0xff, float:3.57E-43)
                r2 = 0
                if (r7 == 0) goto L20
                if (r7 == r0) goto L20
                r3 = 2
                if (r7 == r3) goto L1d
                r3 = 3
                if (r7 != r3) goto L20
                r7 = r2
                goto L21
            L1d:
                r7 = 127(0x7f, float:1.78E-43)
                goto L21
            L20:
                r7 = r1
            L21:
                if (r4 <= r0) goto L25
                r4 = r1
                goto L26
            L25:
                r4 = r2
            L26:
                if (r5 <= r0) goto L2a
                r5 = r1
                goto L2b
            L2a:
                r5 = r2
            L2b:
                if (r6 <= r0) goto L2e
                goto L2f
            L2e:
                r1 = r2
            L2f:
                int r4 = android.graphics.Color.argb(r7, r4, r5, r1)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.cea.Cea708Decoder.CueInfoBuilder.IsEnabledMessage(int, int, int, int):int");
        }

        public final boolean IsEnabledMessageCompanion() {
            return !this.WakelockPlusApiCompanioncodec2 || (this.ICustomTabsCallbackDefault.isEmpty() && this.ArtificialStackFrames.length() == 0);
        }
    }

    static final class Cea708CueInfo {
        private static final Comparator<Cea708CueInfo> IsEnabledMessage = new Comparator() { // from class: androidx.media3.extractor.text.cea.Cea708Decoder$Cea708CueInfo$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((Cea708Decoder.Cea708CueInfo) obj2).ColorUtilsCompanion, ((Cea708Decoder.Cea708CueInfo) obj).ColorUtilsCompanion);
            }
        };
        public final int ColorUtilsCompanion;
        public final Cue FlutterError;

        public Cea708CueInfo(CharSequence charSequence, Layout.Alignment alignment, float f, int i, float f2, int i2, boolean z, int i3, int i4) {
            Cue.Builder builder = new Cue.Builder();
            builder.WakelockPlusApiCompanioncodec2 = charSequence;
            builder.WakelockPlusApiCodec = alignment;
            builder.ColorUtilsCompanion = f;
            builder.IsEnabledMessage = 0;
            builder.ColorUtils = i;
            builder.ToggleMessageCompanion = f2;
            builder.WakelockPlusApiCompanion = i2;
            builder.ToggleMessage = -3.4028235E38f;
            if (z) {
                builder._CREATION = i3;
                builder.ICustomTabsCallbackDefault = true;
            }
            this.FlutterError = builder.ColorUtilsCompanion();
            this.ColorUtilsCompanion = i4;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:57:0x0192. Please report as an issue. */
    private void ColorUtilsCompanion() {
        boolean z;
        char c;
        int i;
        int i2;
        int i3;
        DtvCcPacket dtvCcPacket = this.ToggleMessageCompanion;
        if (dtvCcPacket == null) {
            return;
        }
        int i4 = 2;
        if (dtvCcPacket.IsEnabledMessageCompanion != (this.ToggleMessageCompanion.ColorUtilsCompanion * 2) - 1) {
            StringBuilder sb = new StringBuilder("DtvCcPacket ended prematurely; size is ");
            sb.append((this.ToggleMessageCompanion.ColorUtilsCompanion * 2) - 1);
            sb.append(", but current index is ");
            sb.append(this.ToggleMessageCompanion.IsEnabledMessageCompanion);
            sb.append(" (sequence number ");
            sb.append(this.ToggleMessageCompanion.IsEnabledMessage);
            sb.append(");");
            Log.IsEnabledMessage("Cea708Decoder", sb.toString());
        }
        ParsableBitArray parsableBitArray = this.ColorUtils;
        byte[] bArr = this.ToggleMessageCompanion.ColorUtils;
        int i5 = this.ToggleMessageCompanion.IsEnabledMessageCompanion;
        parsableBitArray.ColorUtils = bArr;
        parsableBitArray.FlutterError = 0;
        parsableBitArray.IsEnabledMessage = 0;
        parsableBitArray.ColorUtilsCompanion = i5;
        boolean z2 = false;
        while (true) {
            ParsableBitArray parsableBitArray2 = this.ColorUtils;
            int i6 = 8;
            if (((parsableBitArray2.ColorUtilsCompanion - parsableBitArray2.FlutterError) * 8) - parsableBitArray2.IsEnabledMessage > 0) {
                int i7 = 3;
                int iIsEnabledMessage = this.ColorUtils.IsEnabledMessage(3);
                int iIsEnabledMessage2 = this.ColorUtils.IsEnabledMessage(5);
                if (iIsEnabledMessage == 7) {
                    this.ColorUtils.ColorUtils(i4);
                    iIsEnabledMessage = this.ColorUtils.IsEnabledMessage(6);
                    if (iIsEnabledMessage < 7) {
                        StringBuilder sb2 = new StringBuilder("Invalid extended service number: ");
                        sb2.append(iIsEnabledMessage);
                        Log.ColorUtils("Cea708Decoder", sb2.toString());
                    }
                }
                if (iIsEnabledMessage2 == 0) {
                    if (iIsEnabledMessage != 0) {
                        StringBuilder sb3 = new StringBuilder("serviceNumber is non-zero (");
                        sb3.append(iIsEnabledMessage);
                        sb3.append(") when blockSize is 0");
                        Log.ColorUtils("Cea708Decoder", sb3.toString());
                    }
                } else if (iIsEnabledMessage != this.ArtificialStackFrames) {
                    this.ColorUtils.IsEnabledMessageCompanion(iIsEnabledMessage2);
                } else {
                    ParsableBitArray parsableBitArray3 = this.ColorUtils;
                    int i8 = (parsableBitArray3.FlutterError * 8) + parsableBitArray3.IsEnabledMessage;
                    while (true) {
                        ParsableBitArray parsableBitArray4 = this.ColorUtils;
                        if ((parsableBitArray4.FlutterError * i6) + parsableBitArray4.IsEnabledMessage < (iIsEnabledMessage2 * 8) + i8) {
                            int iIsEnabledMessage3 = this.ColorUtils.IsEnabledMessage(i6);
                            if (iIsEnabledMessage3 == 16) {
                                z = true;
                                int iIsEnabledMessage4 = this.ColorUtils.IsEnabledMessage(8);
                                if (iIsEnabledMessage4 <= 31) {
                                    c = 7;
                                    if (iIsEnabledMessage4 <= 7) {
                                        i = 2;
                                        i2 = 8;
                                    } else if (iIsEnabledMessage4 <= 15) {
                                        this.ColorUtils.ColorUtils(8);
                                        i2 = 8;
                                        i = 2;
                                    } else {
                                        if (iIsEnabledMessage4 <= 23) {
                                            this.ColorUtils.ColorUtils(16);
                                        } else if (iIsEnabledMessage4 <= 31) {
                                            this.ColorUtils.ColorUtils(24);
                                        }
                                        i = 2;
                                        i2 = 8;
                                    }
                                } else {
                                    c = 7;
                                    if (iIsEnabledMessage4 <= 127) {
                                        if (iIsEnabledMessage4 == 32) {
                                            this.Messages_gKt.FlutterError(' ');
                                        } else if (iIsEnabledMessage4 == 33) {
                                            this.Messages_gKt.FlutterError(Typography.nbsp);
                                        } else if (iIsEnabledMessage4 == 37) {
                                            this.Messages_gKt.FlutterError(Typography.ellipsis);
                                        } else if (iIsEnabledMessage4 == 42) {
                                            this.Messages_gKt.FlutterError((char) 352);
                                        } else if (iIsEnabledMessage4 == 44) {
                                            this.Messages_gKt.FlutterError((char) 338);
                                        } else if (iIsEnabledMessage4 == 63) {
                                            this.Messages_gKt.FlutterError((char) 376);
                                        } else if (iIsEnabledMessage4 == 57) {
                                            this.Messages_gKt.FlutterError(Typography.tm);
                                        } else if (iIsEnabledMessage4 == 58) {
                                            this.Messages_gKt.FlutterError((char) 353);
                                        } else if (iIsEnabledMessage4 == 60) {
                                            this.Messages_gKt.FlutterError((char) 339);
                                        } else if (iIsEnabledMessage4 != 61) {
                                            switch (iIsEnabledMessage4) {
                                                case 48:
                                                    this.Messages_gKt.FlutterError((char) 9608);
                                                    break;
                                                case 49:
                                                    this.Messages_gKt.FlutterError(Typography.leftSingleQuote);
                                                    break;
                                                case 50:
                                                    this.Messages_gKt.FlutterError(Typography.rightSingleQuote);
                                                    break;
                                                case 51:
                                                    this.Messages_gKt.FlutterError(Typography.leftDoubleQuote);
                                                    break;
                                                case 52:
                                                    this.Messages_gKt.FlutterError(Typography.rightDoubleQuote);
                                                    break;
                                                case 53:
                                                    this.Messages_gKt.FlutterError(Typography.bullet);
                                                    break;
                                                default:
                                                    switch (iIsEnabledMessage4) {
                                                        case 118:
                                                            this.Messages_gKt.FlutterError((char) 8539);
                                                            break;
                                                        case 119:
                                                            this.Messages_gKt.FlutterError((char) 8540);
                                                            break;
                                                        case 120:
                                                            this.Messages_gKt.FlutterError((char) 8541);
                                                            break;
                                                        case 121:
                                                            this.Messages_gKt.FlutterError((char) 8542);
                                                            break;
                                                        case 122:
                                                            this.Messages_gKt.FlutterError((char) 9474);
                                                            break;
                                                        case 123:
                                                            this.Messages_gKt.FlutterError((char) 9488);
                                                            break;
                                                        case 124:
                                                            this.Messages_gKt.FlutterError((char) 9492);
                                                            break;
                                                        case 125:
                                                            this.Messages_gKt.FlutterError((char) 9472);
                                                            break;
                                                        case 126:
                                                            this.Messages_gKt.FlutterError((char) 9496);
                                                            break;
                                                        case 127:
                                                            this.Messages_gKt.FlutterError((char) 9484);
                                                            break;
                                                        default:
                                                            StringBuilder sb4 = new StringBuilder("Invalid G2 character: ");
                                                            sb4.append(iIsEnabledMessage4);
                                                            Log.ColorUtils("Cea708Decoder", sb4.toString());
                                                            break;
                                                    }
                                                    break;
                                            }
                                        } else {
                                            this.Messages_gKt.FlutterError((char) 8480);
                                        }
                                        i = 2;
                                        i2 = 8;
                                        z2 = z;
                                    } else if (iIsEnabledMessage4 <= 159) {
                                        if (iIsEnabledMessage4 <= 135) {
                                            this.ColorUtils.ColorUtils(32);
                                        } else if (iIsEnabledMessage4 <= 143) {
                                            this.ColorUtils.ColorUtils(40);
                                        } else if (iIsEnabledMessage4 <= 159) {
                                            i = 2;
                                            this.ColorUtils.ColorUtils(2);
                                            i2 = 8;
                                            this.ColorUtils.ColorUtils(this.ColorUtils.IsEnabledMessage(6) * 8);
                                        }
                                        i = 2;
                                        i2 = 8;
                                    } else {
                                        i = 2;
                                        i2 = 8;
                                        if (iIsEnabledMessage4 <= 255) {
                                            if (iIsEnabledMessage4 == 160) {
                                                this.Messages_gKt.FlutterError((char) 13252);
                                            } else {
                                                StringBuilder sb5 = new StringBuilder("Invalid G3 character: ");
                                                sb5.append(iIsEnabledMessage4);
                                                Log.ColorUtils("Cea708Decoder", sb5.toString());
                                                this.Messages_gKt.FlutterError('_');
                                            }
                                            z2 = z;
                                        } else {
                                            StringBuilder sb6 = new StringBuilder("Invalid extended command: ");
                                            sb6.append(iIsEnabledMessage4);
                                            Log.ColorUtils("Cea708Decoder", sb6.toString());
                                        }
                                    }
                                }
                            } else if (iIsEnabledMessage3 <= 31) {
                                if (iIsEnabledMessage3 != 0) {
                                    if (iIsEnabledMessage3 == i7) {
                                        this.ColorUtilsCompanion = WakelockPlusApiCompanioncodec2();
                                    } else if (iIsEnabledMessage3 == i6) {
                                        CueInfoBuilder cueInfoBuilder = this.Messages_gKt;
                                        int length = cueInfoBuilder.ArtificialStackFrames.length();
                                        if (length > 0) {
                                            cueInfoBuilder.ArtificialStackFrames.delete(length - 1, length);
                                        }
                                    } else {
                                        switch (iIsEnabledMessage3) {
                                            case 12:
                                                for (int i9 = 0; i9 < i6; i9++) {
                                                    this.FlutterError[i9].ColorUtils();
                                                }
                                                break;
                                            case 13:
                                                this.Messages_gKt.FlutterError('\n');
                                                break;
                                            case 14:
                                                break;
                                            default:
                                                if (iIsEnabledMessage3 >= 17 && iIsEnabledMessage3 <= 23) {
                                                    StringBuilder sb7 = new StringBuilder("Currently unsupported COMMAND_EXT1 Command: ");
                                                    sb7.append(iIsEnabledMessage3);
                                                    Log.ColorUtils("Cea708Decoder", sb7.toString());
                                                    this.ColorUtils.ColorUtils(i6);
                                                } else if (iIsEnabledMessage3 >= 24 && iIsEnabledMessage3 <= 31) {
                                                    StringBuilder sb8 = new StringBuilder("Currently unsupported COMMAND_P16 Command: ");
                                                    sb8.append(iIsEnabledMessage3);
                                                    Log.ColorUtils("Cea708Decoder", sb8.toString());
                                                    this.ColorUtils.ColorUtils(16);
                                                } else {
                                                    StringBuilder sb9 = new StringBuilder("Invalid C0 command: ");
                                                    sb9.append(iIsEnabledMessage3);
                                                    Log.ColorUtils("Cea708Decoder", sb9.toString());
                                                }
                                                break;
                                        }
                                    }
                                }
                                i2 = i6;
                                z = true;
                                i = i4;
                                c = 7;
                            } else {
                                if (iIsEnabledMessage3 <= 127) {
                                    if (iIsEnabledMessage3 == 127) {
                                        this.Messages_gKt.FlutterError((char) 9835);
                                    } else {
                                        this.Messages_gKt.FlutterError((char) (iIsEnabledMessage3 & 255));
                                    }
                                    i2 = i6;
                                    z = true;
                                    i = i4;
                                    c = 7;
                                } else {
                                    if (iIsEnabledMessage3 <= 159) {
                                        switch (iIsEnabledMessage3) {
                                            case 128:
                                            case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
                                            case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                                            case 131:
                                            case 132:
                                            case 133:
                                            case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                                            case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                                                z = true;
                                                int i10 = iIsEnabledMessage3 - 128;
                                                if (this.WakelockPlusApiCompanion != i10) {
                                                    this.WakelockPlusApiCompanion = i10;
                                                    this.Messages_gKt = this.FlutterError[i10];
                                                }
                                                break;
                                            case 136:
                                                z = true;
                                                int i11 = 1;
                                                for (int i12 = i6; i11 <= i12; i12 = 8) {
                                                    if (this.ColorUtils.ColorUtilsCompanion()) {
                                                        this.FlutterError[8 - i11].FlutterError();
                                                    }
                                                    i11++;
                                                }
                                                break;
                                            case 137:
                                                int i13 = 1;
                                                for (int i14 = i6; i13 <= i14; i14 = 8) {
                                                    if (this.ColorUtils.ColorUtilsCompanion()) {
                                                        this.FlutterError[8 - i13].ICustomTabsCallbackStubProxy = true;
                                                    }
                                                    i13++;
                                                }
                                                z = true;
                                                break;
                                            case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                                                int i15 = 1;
                                                for (int i16 = i6; i15 <= i16; i16 = 8) {
                                                    if (this.ColorUtils.ColorUtilsCompanion()) {
                                                        this.FlutterError[8 - i15].ICustomTabsCallbackStubProxy = false;
                                                    }
                                                    i15++;
                                                }
                                                z = true;
                                                break;
                                            case 139:
                                                int i17 = 1;
                                                for (int i18 = i6; i17 <= i18; i18 = 8) {
                                                    if (this.ColorUtils.ColorUtilsCompanion()) {
                                                        this.FlutterError[8 - i17].ICustomTabsCallbackStubProxy = !r1.ICustomTabsCallbackStubProxy;
                                                    }
                                                    i17++;
                                                }
                                                z = true;
                                                break;
                                            case 140:
                                                int i19 = 1;
                                                for (int i20 = i6; i19 <= i20; i20 = 8) {
                                                    if (this.ColorUtils.ColorUtilsCompanion()) {
                                                        this.FlutterError[8 - i19].ColorUtils();
                                                    }
                                                    i19++;
                                                }
                                                z = true;
                                                break;
                                            case 141:
                                                i3 = i6;
                                                this.ColorUtils.ColorUtils(i3);
                                                i2 = i3;
                                                c = 7;
                                                i = 2;
                                                z = true;
                                                break;
                                            case 142:
                                                z = true;
                                                break;
                                            case 143:
                                                i3 = i6;
                                                for (int i21 = 0; i21 < i3; i21++) {
                                                    this.FlutterError[i21].ColorUtils();
                                                }
                                                i2 = i3;
                                                c = 7;
                                                i = 2;
                                                z = true;
                                                break;
                                            case 144:
                                                if (!this.Messages_gKt.WakelockPlusApiCompanioncodec2) {
                                                    this.ColorUtils.ColorUtils(16);
                                                    c = 7;
                                                    i7 = 3;
                                                    i = 2;
                                                    z = true;
                                                    i2 = 8;
                                                } else {
                                                    this.ColorUtils.IsEnabledMessage(4);
                                                    this.ColorUtils.IsEnabledMessage(2);
                                                    this.ColorUtils.IsEnabledMessage(2);
                                                    boolean zColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion();
                                                    boolean zColorUtilsCompanion2 = this.ColorUtils.ColorUtilsCompanion();
                                                    i7 = 3;
                                                    this.ColorUtils.IsEnabledMessage(3);
                                                    this.ColorUtils.IsEnabledMessage(3);
                                                    this.Messages_gKt.IsEnabledMessage(zColorUtilsCompanion, zColorUtilsCompanion2);
                                                    c = 7;
                                                    i = 2;
                                                    z = true;
                                                    i2 = 8;
                                                }
                                                break;
                                            case 145:
                                                if (!this.Messages_gKt.WakelockPlusApiCompanioncodec2) {
                                                    this.ColorUtils.ColorUtils(24);
                                                } else {
                                                    int iIsEnabledMessage5 = CueInfoBuilder.IsEnabledMessage(this.ColorUtils.IsEnabledMessage(2), this.ColorUtils.IsEnabledMessage(2), this.ColorUtils.IsEnabledMessage(2), this.ColorUtils.IsEnabledMessage(2));
                                                    int iIsEnabledMessage6 = CueInfoBuilder.IsEnabledMessage(this.ColorUtils.IsEnabledMessage(2), this.ColorUtils.IsEnabledMessage(2), this.ColorUtils.IsEnabledMessage(2), this.ColorUtils.IsEnabledMessage(2));
                                                    this.ColorUtils.ColorUtils(2);
                                                    CueInfoBuilder.ColorUtilsCompanion(this.ColorUtils.IsEnabledMessage(2), this.ColorUtils.IsEnabledMessage(2), this.ColorUtils.IsEnabledMessage(2));
                                                    this.Messages_gKt.FlutterError(iIsEnabledMessage5, iIsEnabledMessage6);
                                                }
                                                c = 7;
                                                i7 = 3;
                                                i = 2;
                                                z = true;
                                                i2 = 8;
                                                break;
                                            case 146:
                                                if (!this.Messages_gKt.WakelockPlusApiCompanioncodec2) {
                                                    this.ColorUtils.ColorUtils(16);
                                                } else {
                                                    this.ColorUtils.ColorUtils(4);
                                                    int iIsEnabledMessage7 = this.ColorUtils.IsEnabledMessage(4);
                                                    this.ColorUtils.ColorUtils(2);
                                                    this.ColorUtils.IsEnabledMessage(6);
                                                    CueInfoBuilder cueInfoBuilder2 = this.Messages_gKt;
                                                    if (cueInfoBuilder2.ICustomTabsCallback_Parcel != iIsEnabledMessage7) {
                                                        cueInfoBuilder2.FlutterError('\n');
                                                    }
                                                    cueInfoBuilder2.ICustomTabsCallback_Parcel = iIsEnabledMessage7;
                                                }
                                                c = 7;
                                                i7 = 3;
                                                i = 2;
                                                z = true;
                                                i2 = 8;
                                                break;
                                            case 147:
                                            case 148:
                                            case 149:
                                            case ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS /* 150 */:
                                            default:
                                                z = true;
                                                StringBuilder sb10 = new StringBuilder("Invalid C1 command: ");
                                                sb10.append(iIsEnabledMessage3);
                                                Log.ColorUtils("Cea708Decoder", sb10.toString());
                                                break;
                                            case 151:
                                                if (!this.Messages_gKt.WakelockPlusApiCompanioncodec2) {
                                                    this.ColorUtils.ColorUtils(32);
                                                } else {
                                                    int iIsEnabledMessage8 = CueInfoBuilder.IsEnabledMessage(this.ColorUtils.IsEnabledMessage(2), this.ColorUtils.IsEnabledMessage(2), this.ColorUtils.IsEnabledMessage(2), this.ColorUtils.IsEnabledMessage(2));
                                                    this.ColorUtils.IsEnabledMessage(2);
                                                    CueInfoBuilder.ColorUtilsCompanion(this.ColorUtils.IsEnabledMessage(2), this.ColorUtils.IsEnabledMessage(2), this.ColorUtils.IsEnabledMessage(2));
                                                    this.ColorUtils.ColorUtilsCompanion();
                                                    this.ColorUtils.ColorUtilsCompanion();
                                                    this.ColorUtils.IsEnabledMessage(2);
                                                    this.ColorUtils.IsEnabledMessage(2);
                                                    int iIsEnabledMessage9 = this.ColorUtils.IsEnabledMessage(2);
                                                    this.ColorUtils.ColorUtils(8);
                                                    CueInfoBuilder cueInfoBuilder3 = this.Messages_gKt;
                                                    cueInfoBuilder3.ICustomTabsService = iIsEnabledMessage8;
                                                    cueInfoBuilder3._BOUNDARY = iIsEnabledMessage9;
                                                }
                                                c = 7;
                                                i7 = 3;
                                                i = 2;
                                                z = true;
                                                i2 = 8;
                                                break;
                                            case 152:
                                            case 153:
                                            case 154:
                                            case 155:
                                            case 156:
                                            case 157:
                                            case 158:
                                            case 159:
                                                int i22 = iIsEnabledMessage3 - 152;
                                                CueInfoBuilder cueInfoBuilder4 = this.FlutterError[i22];
                                                this.ColorUtils.ColorUtils(i4);
                                                boolean zColorUtilsCompanion3 = this.ColorUtils.ColorUtilsCompanion();
                                                this.ColorUtils.ColorUtils(i4);
                                                int iIsEnabledMessage10 = this.ColorUtils.IsEnabledMessage(i7);
                                                boolean zColorUtilsCompanion4 = this.ColorUtils.ColorUtilsCompanion();
                                                int iIsEnabledMessage11 = this.ColorUtils.IsEnabledMessage(7);
                                                int iIsEnabledMessage12 = this.ColorUtils.IsEnabledMessage(i6);
                                                int iIsEnabledMessage13 = this.ColorUtils.IsEnabledMessage(4);
                                                int iIsEnabledMessage14 = this.ColorUtils.IsEnabledMessage(4);
                                                this.ColorUtils.ColorUtils(i4);
                                                this.ColorUtils.ColorUtils(6);
                                                this.ColorUtils.ColorUtils(i4);
                                                int iIsEnabledMessage15 = this.ColorUtils.IsEnabledMessage(3);
                                                int iIsEnabledMessage16 = this.ColorUtils.IsEnabledMessage(3);
                                                cueInfoBuilder4.WakelockPlusApiCompanioncodec2 = true;
                                                cueInfoBuilder4.ICustomTabsCallbackStubProxy = zColorUtilsCompanion3;
                                                cueInfoBuilder4.ICustomTabsCallback = iIsEnabledMessage10;
                                                cueInfoBuilder4.CoroutineDebuggingKt = zColorUtilsCompanion4;
                                                cueInfoBuilder4.ICustomTabsServiceDefault = iIsEnabledMessage11;
                                                cueInfoBuilder4.WakelockPlusApiCompanionExternalSyntheticLambda1 = iIsEnabledMessage12;
                                                cueInfoBuilder4.WakelockPlusApiCodec = iIsEnabledMessage13;
                                                int i23 = iIsEnabledMessage14 + 1;
                                                if (cueInfoBuilder4.ICustomTabsCallbackStub != i23) {
                                                    cueInfoBuilder4.ICustomTabsCallbackStub = i23;
                                                    while (true) {
                                                        if (cueInfoBuilder4.ICustomTabsCallbackDefault.size() >= cueInfoBuilder4.ICustomTabsCallbackStub || cueInfoBuilder4.ICustomTabsCallbackDefault.size() >= 15) {
                                                            cueInfoBuilder4.ICustomTabsCallbackDefault.remove(0);
                                                        }
                                                    }
                                                }
                                                if (iIsEnabledMessage15 != 0 && cueInfoBuilder4.ICustomTabsServiceStubProxy != iIsEnabledMessage15) {
                                                    cueInfoBuilder4.ICustomTabsServiceStubProxy = iIsEnabledMessage15;
                                                    int i24 = iIsEnabledMessage15 - 1;
                                                    int i25 = CueInfoBuilder.Messages_gKt[i24];
                                                    boolean z3 = CueInfoBuilder.WakelockPlusApiCompanionExternalSyntheticLambda0[i24];
                                                    int i26 = CueInfoBuilder.WakelockPlusApiCompanion[i24];
                                                    int i27 = CueInfoBuilder.ToggleMessageCompanion[i24];
                                                    int i28 = CueInfoBuilder.WakelockPlusApi[i24];
                                                    cueInfoBuilder4.ICustomTabsService = i25;
                                                    cueInfoBuilder4._BOUNDARY = i28;
                                                }
                                                if (iIsEnabledMessage16 != 0 && cueInfoBuilder4._CREATION != iIsEnabledMessage16) {
                                                    cueInfoBuilder4._CREATION = iIsEnabledMessage16;
                                                    int i29 = iIsEnabledMessage16 - 1;
                                                    int i30 = CueInfoBuilder.IsEnabledMessageCompanion[i29];
                                                    int i31 = CueInfoBuilder.ToggleMessage[i29];
                                                    cueInfoBuilder4.IsEnabledMessage(false, false);
                                                    cueInfoBuilder4.FlutterError(CueInfoBuilder.ColorUtils, CueInfoBuilder.FlutterError[i29]);
                                                }
                                                if (this.WakelockPlusApiCompanion != i22) {
                                                    this.WakelockPlusApiCompanion = i22;
                                                    this.Messages_gKt = this.FlutterError[i22];
                                                    c = 7;
                                                    i7 = 3;
                                                    i = 2;
                                                    z = true;
                                                    i2 = 8;
                                                } else {
                                                    i7 = 3;
                                                    z = true;
                                                }
                                                break;
                                        }
                                    } else {
                                        z = true;
                                        if (iIsEnabledMessage3 > 255) {
                                            StringBuilder sb11 = new StringBuilder("Invalid base command: ");
                                            sb11.append(iIsEnabledMessage3);
                                            Log.ColorUtils("Cea708Decoder", sb11.toString());
                                            c = 7;
                                            i = 2;
                                            i2 = 8;
                                        } else {
                                            this.Messages_gKt.FlutterError((char) (iIsEnabledMessage3 & 255));
                                        }
                                    }
                                    c = 7;
                                    i = 2;
                                    i2 = 8;
                                }
                                z2 = z;
                            }
                            i4 = i;
                            i6 = i2;
                        }
                    }
                }
            }
        }
        if (z2) {
            this.ColorUtilsCompanion = WakelockPlusApiCompanioncodec2();
        }
        this.ToggleMessageCompanion = null;
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    protected final boolean WakelockPlusApiCompanion() {
        return this.ColorUtilsCompanion != this.WakelockPlusApi;
    }
}
