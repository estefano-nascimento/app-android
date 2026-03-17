package androidx.media3.extractor.text.tx3g;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Ascii;
import com.google.common.base.Charsets;
import com.google.common.collect.ImmutableList;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class Tx3gParser implements SubtitleParser {
    private final String ColorUtils;
    private final int ColorUtilsCompanion;
    private final int FlutterError;
    private final int IsEnabledMessage;
    private final boolean IsEnabledMessageCompanion;
    private final ParsableByteArray WakelockPlusApi = new ParsableByteArray();
    private final float WakelockPlusApiCompanion;

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final int IsEnabledMessageCompanion() {
        return 2;
    }

    public Tx3gParser(List<byte[]> list) {
        int size = list.size();
        String str = C.SANS_SERIF_NAME;
        if (size != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.FlutterError = 0;
            this.IsEnabledMessage = -1;
            this.ColorUtils = C.SANS_SERIF_NAME;
            this.IsEnabledMessageCompanion = false;
            this.WakelockPlusApiCompanion = 0.85f;
            this.ColorUtilsCompanion = -1;
            return;
        }
        byte[] bArr = list.get(0);
        this.FlutterError = bArr[24];
        this.IsEnabledMessage = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.ColorUtils = "Serif".equals(Util.ColorUtilsCompanion(bArr, 43, bArr.length - 43)) ? C.SERIF_NAME : str;
        int i = bArr[25] * Ascii.DC4;
        this.ColorUtilsCompanion = i;
        boolean z = (bArr[0] & 32) != 0;
        this.IsEnabledMessageCompanion = z;
        if (z) {
            this.WakelockPlusApiCompanion = Util.ColorUtilsCompanion(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i, 0.0f, 0.95f);
        } else {
            this.WakelockPlusApiCompanion = 0.85f;
        }
    }

    private static void IsEnabledMessage(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i6 = i5 | 33;
            boolean z = (i & 1) != 0;
            boolean z2 = (i & 2) != 0;
            if (z) {
                if (z2) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i3, i4, i6);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, i6);
                }
            } else if (z2) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, i6);
            }
            boolean z3 = (i & 4) != 0;
            if (z3) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i6);
            }
            if (z3 || z || z2) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i6);
        }
    }

    private static void ColorUtilsCompanion(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(((i & 255) << 24) | (i >>> 8)), i3, i4, i5 | 33);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.extractor.text.SubtitleParser
    public final void IsEnabledMessage(byte[] bArr, int i, int i2, SubtitleParser.OutputOptions outputOptions, Consumer<CuesWithTiming> consumer) {
        String str;
        int i3;
        int length;
        ParsableByteArray parsableByteArray = this.WakelockPlusApi;
        parsableByteArray.IsEnabledMessage = bArr;
        parsableByteArray.ColorUtilsCompanion = i + i2;
        int i4 = 0;
        parsableByteArray.ColorUtils = 0;
        ParsableByteArray parsableByteArray2 = this.WakelockPlusApi;
        int i5 = 1;
        Assertions.ColorUtilsCompanion(i >= 0 && i <= parsableByteArray2.ColorUtilsCompanion);
        parsableByteArray2.ColorUtils = i;
        ParsableByteArray parsableByteArray3 = this.WakelockPlusApi;
        int i6 = 2;
        Assertions.ColorUtilsCompanion(parsableByteArray3.ColorUtilsCompanion - parsableByteArray3.ColorUtils >= 2);
        int i_CREATION = parsableByteArray3._CREATION();
        if (i_CREATION == 0) {
            str = "";
        } else {
            int i7 = parsableByteArray3.ColorUtils;
            Charset charsetICustomTabsService = parsableByteArray3.ICustomTabsService();
            int i8 = parsableByteArray3.ColorUtils;
            if (charsetICustomTabsService == null) {
                charsetICustomTabsService = Charsets.UTF_8;
            }
            int i9 = i_CREATION - (i8 - i7);
            String str2 = new String(parsableByteArray3.IsEnabledMessage, parsableByteArray3.ColorUtils, i9, charsetICustomTabsService);
            parsableByteArray3.ColorUtils += i9;
            str = str2;
        }
        if (str.isEmpty()) {
            consumer.FlutterError(new CuesWithTiming(ImmutableList.of(), C.TIME_UNSET, C.TIME_UNSET));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        IsEnabledMessage(spannableStringBuilder, this.FlutterError, 0, 0, spannableStringBuilder.length(), 16711680);
        ColorUtilsCompanion(spannableStringBuilder, this.IsEnabledMessage, -1, 0, spannableStringBuilder.length(), 16711680);
        String str3 = this.ColorUtils;
        int length2 = spannableStringBuilder.length();
        if (str3 != C.SANS_SERIF_NAME) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str3), 0, length2, 16711713);
        }
        float fColorUtilsCompanion = this.WakelockPlusApiCompanion;
        while (true) {
            ParsableByteArray parsableByteArray4 = this.WakelockPlusApi;
            if (parsableByteArray4.ColorUtilsCompanion - parsableByteArray4.ColorUtils < 8) {
                Cue.Builder builder = new Cue.Builder();
                builder.WakelockPlusApiCompanioncodec2 = spannableStringBuilder;
                builder.ColorUtilsCompanion = fColorUtilsCompanion;
                builder.IsEnabledMessage = 0;
                builder.ColorUtils = 0;
                consumer.FlutterError(new CuesWithTiming(ImmutableList.of(builder.ColorUtilsCompanion()), C.TIME_UNSET, C.TIME_UNSET));
                return;
            }
            int i10 = this.WakelockPlusApi.ColorUtils;
            int iFlutterError = this.WakelockPlusApi.FlutterError();
            int iFlutterError2 = this.WakelockPlusApi.FlutterError();
            if (iFlutterError2 == 1937013100) {
                ParsableByteArray parsableByteArray5 = this.WakelockPlusApi;
                Assertions.ColorUtilsCompanion(parsableByteArray5.ColorUtilsCompanion - parsableByteArray5.ColorUtils < i6 ? i4 : i5);
                int i_CREATION2 = this.WakelockPlusApi._CREATION();
                int i11 = i4;
                while (i11 < i_CREATION2) {
                    ParsableByteArray parsableByteArray6 = this.WakelockPlusApi;
                    Assertions.ColorUtilsCompanion(parsableByteArray6.ColorUtilsCompanion - parsableByteArray6.ColorUtils >= 12 ? i5 : i4);
                    int i_CREATION3 = parsableByteArray6._CREATION();
                    int i_CREATION4 = parsableByteArray6._CREATION();
                    parsableByteArray6.IsEnabledMessageCompanion(i6);
                    byte[] bArr2 = parsableByteArray6.IsEnabledMessage;
                    int i12 = parsableByteArray6.ColorUtils;
                    parsableByteArray6.ColorUtils = i12 + 1;
                    int i13 = bArr2[i12] & 255;
                    parsableByteArray6.IsEnabledMessageCompanion(i5);
                    int iFlutterError3 = parsableByteArray6.FlutterError();
                    if (i_CREATION4 > spannableStringBuilder.length()) {
                        StringBuilder sb = new StringBuilder("Truncating styl end (");
                        sb.append(i_CREATION4);
                        sb.append(") to cueText.length() (");
                        sb.append(spannableStringBuilder.length());
                        sb.append(").");
                        Log.ColorUtils("Tx3gParser", sb.toString());
                        length = spannableStringBuilder.length();
                    } else {
                        length = i_CREATION4;
                    }
                    if (i_CREATION3 >= length) {
                        StringBuilder sb2 = new StringBuilder("Ignoring styl with start (");
                        sb2.append(i_CREATION3);
                        sb2.append(") >= end (");
                        sb2.append(length);
                        sb2.append(").");
                        Log.ColorUtils("Tx3gParser", sb2.toString());
                    } else {
                        int i14 = length;
                        IsEnabledMessage(spannableStringBuilder, i13, this.FlutterError, i_CREATION3, i14, 0);
                        ColorUtilsCompanion(spannableStringBuilder, iFlutterError3, this.IsEnabledMessage, i_CREATION3, i14, 0);
                    }
                    i11++;
                    i4 = 0;
                    i5 = 1;
                    i6 = 2;
                }
                i3 = i6;
            } else if (iFlutterError2 == 1952608120 && this.IsEnabledMessageCompanion) {
                ParsableByteArray parsableByteArray7 = this.WakelockPlusApi;
                i3 = 2;
                Assertions.ColorUtilsCompanion(parsableByteArray7.ColorUtilsCompanion - parsableByteArray7.ColorUtils >= 2);
                fColorUtilsCompanion = Util.ColorUtilsCompanion(this.WakelockPlusApi._CREATION() / this.ColorUtilsCompanion, 0.0f, 0.95f);
            } else {
                i3 = 2;
            }
            ParsableByteArray parsableByteArray8 = this.WakelockPlusApi;
            int i15 = i10 + iFlutterError;
            Assertions.ColorUtilsCompanion(i15 >= 0 && i15 <= parsableByteArray8.ColorUtilsCompanion);
            parsableByteArray8.ColorUtils = i15;
            i6 = i3;
            i4 = 0;
            i5 = 1;
        }
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final /* synthetic */ void ColorUtils() {
        SubtitleParser.CC.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final /* synthetic */ Subtitle FlutterError(byte[] bArr, int i, int i2) {
        return SubtitleParser.CC.ColorUtilsCompanion(this, bArr, i, i2);
    }
}
