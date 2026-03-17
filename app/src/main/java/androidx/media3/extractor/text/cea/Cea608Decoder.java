package androidx.media3.extractor.text.cea;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleDecoderException;
import androidx.media3.extractor.text.SubtitleInputBuffer;
import androidx.media3.extractor.text.SubtitleOutputBuffer;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.google.apphosting.datastore.testing.DatastoreTestTrace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bouncycastle.math.Primes;

/* JADX INFO: loaded from: classes6.dex */
public final class Cea608Decoder extends CeaDecoder {
    private int ArtificialStackFrames;
    private boolean CoroutineDebuggingKt;
    private long ICustomTabsCallback;
    private List<Cue> ICustomTabsCallbackDefault;
    private byte ICustomTabsCallbackStub;
    private final int ICustomTabsCallbackStubProxy;
    private final int ICustomTabsCallback_Parcel;
    private byte ICustomTabsService;
    private boolean ICustomTabsServiceDefault;
    private final long ICustomTabsService_Parcel;
    private final int IEngagementSignalsCallbackDefault;
    private int WakelockPlusApi;
    private List<Cue> WakelockPlusApiCompanionExternalSyntheticLambda1;
    private boolean _CREATION;
    private static final int[] ColorUtils = {11, 1, 3, 12, 14, 5, 7, 9};
    private static final int[] IsEnabledMessageCompanion = {0, 4, 8, 12, 16, 20, 24, 28};
    private static final int[] Messages_gKt = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    private static final int[] FlutterError = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    private static final int[] ToggleMessage = {174, 176, PsExtractor.PRIVATE_STREAM_1, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    private static final int[] WakelockPlusApiCompanion = {193, 201, Primes.SMALL_FACTOR_LIMIT, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, DatastoreTestTrace.FirestoreV1Action.DATABASE_CONTENTS_BEFORE_ACTION_FIELD_NUMBER, DatastoreTestTrace.FirestoreV1Action.MATCHING_DOCUMENTS_FIELD_NUMBER, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};
    private static final int[] ToggleMessageCompanion = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    private static final boolean[] ColorUtilsCompanion = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    private final ParsableByteArray WakelockPlusApiCompanionExternalSyntheticLambda0 = new ParsableByteArray();
    private final ArrayList<CueBuilder> WakelockPlusApiCodec = new ArrayList<>();
    private CueBuilder _BOUNDARY = new CueBuilder(0, 4);
    private int WakelockPlusApiCompanioncodec2 = 0;

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.decoder.Decoder
    public final void FlutterError() {
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    public final /* bridge */ /* synthetic */ void IsEnabledMessageCompanion(SubtitleInputBuffer subtitleInputBuffer) throws SubtitleDecoderException {
        super.IsEnabledMessageCompanion(subtitleInputBuffer);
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

    public Cea608Decoder(String str, int i) {
        Assertions.ColorUtilsCompanion(true);
        this.ICustomTabsService_Parcel = 16000000L;
        this.ICustomTabsCallbackStubProxy = MimeTypes.APPLICATION_MP4CEA608.equals(str) ? 2 : 3;
        if (i == 1) {
            this.ICustomTabsCallback_Parcel = 0;
            this.IEngagementSignalsCallbackDefault = 0;
        } else if (i != 2) {
            if (i == 3) {
                this.ICustomTabsCallback_Parcel = 0;
            } else if (i != 4) {
                Log.ColorUtils("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
                this.ICustomTabsCallback_Parcel = 0;
                this.IEngagementSignalsCallbackDefault = 0;
            } else {
                this.ICustomTabsCallback_Parcel = 1;
            }
            this.IEngagementSignalsCallbackDefault = 1;
        } else {
            this.ICustomTabsCallback_Parcel = 1;
            this.IEngagementSignalsCallbackDefault = 0;
        }
        FlutterError(0);
        ArtificialStackFrames();
        this.CoroutineDebuggingKt = true;
        this.ICustomTabsCallback = C.TIME_UNSET;
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.decoder.Decoder
    public final void IsEnabledMessage() {
        super.IsEnabledMessage();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
        this.ICustomTabsCallbackDefault = null;
        FlutterError(0);
        this.ArtificialStackFrames = 4;
        this._BOUNDARY.IsEnabledMessage = 4;
        ArtificialStackFrames();
        this._CREATION = false;
        this.ICustomTabsServiceDefault = false;
        this.ICustomTabsService = (byte) 0;
        this.ICustomTabsCallbackStub = (byte) 0;
        this.WakelockPlusApiCompanioncodec2 = 0;
        this.CoroutineDebuggingKt = true;
        this.ICustomTabsCallback = C.TIME_UNSET;
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: WakelockPlusApi */
    public final SubtitleOutputBuffer ColorUtils() throws SubtitleDecoderException {
        SubtitleOutputBuffer subtitleOutputBufferPollFirst;
        SubtitleOutputBuffer subtitleOutputBufferColorUtils = super.ColorUtils();
        if (subtitleOutputBufferColorUtils != null) {
            return subtitleOutputBufferColorUtils;
        }
        if (this.ICustomTabsService_Parcel == C.TIME_UNSET || this.ICustomTabsCallback == C.TIME_UNSET || Messages_gKt() - this.ICustomTabsCallback < this.ICustomTabsService_Parcel || (subtitleOutputBufferPollFirst = this.IsEnabledMessage.pollFirst()) == null) {
            return null;
        }
        List<Cue> listEmptyList = Collections.emptyList();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = listEmptyList;
        this.ICustomTabsCallback = C.TIME_UNSET;
        this.ICustomTabsCallbackDefault = listEmptyList;
        subtitleOutputBufferPollFirst.ColorUtilsCompanion(Messages_gKt(), new CeaSubtitle((List) Assertions.FlutterError(listEmptyList)), Long.MAX_VALUE);
        return subtitleOutputBufferPollFirst;
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    protected final Subtitle ToggleMessage() {
        List<Cue> list = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        this.ICustomTabsCallbackDefault = list;
        return new CeaSubtitle((List) Assertions.FlutterError(list));
    }

    /* JADX WARN: Removed duplicated region for block: B:186:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cb A[FALL_THROUGH] */
    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final void IsEnabledMessageCompanion(androidx.media3.extractor.text.SubtitleInputBuffer r14) {
        /*
            Method dump skipped, instruction units count: 776
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.cea.Cea608Decoder.IsEnabledMessageCompanion(androidx.media3.extractor.text.SubtitleInputBuffer):void");
    }

    private List<Cue> WakelockPlusApiCodec() {
        int size = this.WakelockPlusApiCodec.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i = 0; i < size; i++) {
            Cue cueColorUtilsCompanion = this.WakelockPlusApiCodec.get(i).ColorUtilsCompanion(Integer.MIN_VALUE);
            arrayList.add(cueColorUtilsCompanion);
            if (cueColorUtilsCompanion != null) {
                iMin = Math.min(iMin, cueColorUtilsCompanion.WakelockPlusApiCompanioncodec2);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            Cue cue = (Cue) arrayList.get(i2);
            if (cue != null) {
                if (cue.WakelockPlusApiCompanioncodec2 != iMin) {
                    cue = (Cue) Assertions.FlutterError(this.WakelockPlusApiCodec.get(i2).ColorUtilsCompanion(iMin));
                }
                arrayList2.add(cue);
            }
        }
        return arrayList2;
    }

    private void FlutterError(int i) {
        int i2 = this.WakelockPlusApi;
        if (i2 == i) {
            return;
        }
        this.WakelockPlusApi = i;
        if (i == 3) {
            for (int i3 = 0; i3 < this.WakelockPlusApiCodec.size(); i3++) {
                this.WakelockPlusApiCodec.get(i3).ColorUtilsCompanion = i;
            }
            return;
        }
        ArtificialStackFrames();
        if (i2 == 3 || i == 1 || i == 0) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = Collections.emptyList();
        }
    }

    private void ArtificialStackFrames() {
        this._BOUNDARY.IsEnabledMessage(this.WakelockPlusApi);
        this.WakelockPlusApiCodec.clear();
        this.WakelockPlusApiCodec.add(this._BOUNDARY);
    }

    static final class CueBuilder {
        int ColorUtilsCompanion;
        int IsEnabledMessage;
        private int ToggleMessage;
        private int WakelockPlusApi;
        int WakelockPlusApiCompanion;
        final List<CueStyle> IsEnabledMessageCompanion = new ArrayList();
        final List<SpannableString> ColorUtils = new ArrayList();
        final StringBuilder FlutterError = new StringBuilder();

        public CueBuilder(int i, int i2) {
            IsEnabledMessage(i);
            this.IsEnabledMessage = i2;
        }

        public final void IsEnabledMessage(int i) {
            this.ColorUtilsCompanion = i;
            this.IsEnabledMessageCompanion.clear();
            this.ColorUtils.clear();
            this.FlutterError.setLength(0);
            this.WakelockPlusApiCompanion = 15;
            this.ToggleMessage = 0;
            this.WakelockPlusApi = 0;
        }

        public final boolean IsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion.isEmpty() && this.ColorUtils.isEmpty() && this.FlutterError.length() == 0;
        }

        public final void ColorUtilsCompanion() {
            int length = this.FlutterError.length();
            if (length > 0) {
                this.FlutterError.delete(length - 1, length);
                for (int size = this.IsEnabledMessageCompanion.size() - 1; size >= 0; size--) {
                    if (this.IsEnabledMessageCompanion.get(size).FlutterError != length) {
                        return;
                    }
                    r2.FlutterError--;
                }
            }
        }

        public final Cue ColorUtilsCompanion(int i) {
            float f;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i2 = 0; i2 < this.ColorUtils.size(); i2++) {
                spannableStringBuilder.append((CharSequence) this.ColorUtils.get(i2));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) ColorUtils());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i3 = this.ToggleMessage + this.WakelockPlusApi;
            int length = (32 - i3) - spannableStringBuilder.length();
            int i4 = i3 - length;
            if (i == Integer.MIN_VALUE) {
                i = (this.ColorUtilsCompanion != 2 || (Math.abs(i4) >= 3 && length >= 0)) ? (this.ColorUtilsCompanion != 2 || i4 <= 0) ? 0 : 2 : 1;
            }
            if (i != 1) {
                if (i == 2) {
                    i3 = 32 - length;
                }
                f = ((i3 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f = 0.5f;
            }
            int i5 = this.WakelockPlusApiCompanion;
            if (i5 > 7) {
                i5 -= 17;
            } else if (this.ColorUtilsCompanion == 1) {
                i5 -= this.IsEnabledMessage - 1;
            }
            Cue.Builder builder = new Cue.Builder();
            builder.WakelockPlusApiCompanioncodec2 = spannableStringBuilder;
            builder.WakelockPlusApiCodec = Layout.Alignment.ALIGN_NORMAL;
            builder.ColorUtilsCompanion = i5;
            builder.IsEnabledMessage = 1;
            builder.ToggleMessageCompanion = f;
            builder.WakelockPlusApiCompanion = i;
            return builder.ColorUtilsCompanion();
        }

        final SpannableString ColorUtils() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.FlutterError);
            int length = spannableStringBuilder.length();
            int i = -1;
            int i2 = -1;
            int i3 = -1;
            int i4 = -1;
            int i5 = 0;
            boolean z = false;
            int i6 = 0;
            while (i5 < this.IsEnabledMessageCompanion.size()) {
                CueStyle cueStyle = this.IsEnabledMessageCompanion.get(i5);
                boolean z2 = cueStyle.IsEnabledMessage;
                int i7 = cueStyle.ColorUtils;
                if (i7 != 8) {
                    boolean z3 = i7 == 7;
                    if (i7 != 7) {
                        i2 = Cea608Decoder.Messages_gKt[i7];
                    }
                    z = z3;
                }
                int i8 = cueStyle.FlutterError;
                i5++;
                if (i8 != (i5 < this.IsEnabledMessageCompanion.size() ? this.IsEnabledMessageCompanion.get(i5).FlutterError : length)) {
                    if (i != -1 && !z2) {
                        spannableStringBuilder.setSpan(new UnderlineSpan(), i, i8, 33);
                        i = -1;
                    } else if (i == -1 && z2) {
                        i = i8;
                    }
                    if (i3 != -1 && !z) {
                        spannableStringBuilder.setSpan(new StyleSpan(2), i3, i8, 33);
                        i3 = -1;
                    } else if (i3 == -1 && z) {
                        i3 = i8;
                    }
                    if (i2 != i4) {
                        if (i4 != -1) {
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(i4), i6, i8, 33);
                        }
                        i6 = i8;
                        i4 = i2;
                    }
                }
            }
            if (i != -1 && i != length) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
            }
            if (i3 != -1 && i3 != length) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, length, 33);
            }
            if (i6 != length && i4 != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(i4), i6, length, 33);
            }
            return new SpannableString(spannableStringBuilder);
        }

        static class CueStyle {
            public final int ColorUtils;
            public int FlutterError;
            public final boolean IsEnabledMessage;

            public CueStyle(int i, boolean z, int i2) {
                this.ColorUtils = i;
                this.IsEnabledMessage = z;
                this.FlutterError = i2;
            }
        }
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    protected final boolean WakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1 != this.ICustomTabsCallbackDefault;
    }
}
