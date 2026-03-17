package androidx.media3.extractor.text.subrip;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Charsets;
import com.google.common.collect.ImmutableList;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public final class SubripParser implements SubtitleParser {
    private static final Pattern IsEnabledMessageCompanion = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");
    private static final Pattern IsEnabledMessage = Pattern.compile("\\{\\\\.*?\\}");
    private final StringBuilder ColorUtilsCompanion = new StringBuilder();
    private final ArrayList<String> ColorUtils = new ArrayList<>();
    private final ParsableByteArray FlutterError = new ParsableByteArray();

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final int IsEnabledMessageCompanion() {
        return 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static androidx.media3.common.text.Cue IsEnabledMessage(android.text.Spanned r16, java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.subrip.SubripParser.IsEnabledMessage(android.text.Spanned, java.lang.String):androidx.media3.common.text.Cue");
    }

    private static long IsEnabledMessage(Matcher matcher, int i) {
        String strGroup = matcher.group(i + 1);
        long j = (strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L) + (Long.parseLong((String) Assertions.FlutterError(matcher.group(i + 2))) * 60000) + (Long.parseLong((String) Assertions.FlutterError(matcher.group(i + 3))) * 1000);
        String strGroup2 = matcher.group(i + 4);
        if (strGroup2 != null) {
            j += Long.parseLong(strGroup2);
        }
        return j * 1000;
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final void IsEnabledMessage(byte[] bArr, int i, int i2, SubtitleParser.OutputOptions outputOptions, Consumer<CuesWithTiming> consumer) {
        long j;
        String str;
        ParsableByteArray parsableByteArray = this.FlutterError;
        parsableByteArray.IsEnabledMessage = bArr;
        parsableByteArray.ColorUtilsCompanion = i + i2;
        int i3 = 0;
        parsableByteArray.ColorUtils = 0;
        ParsableByteArray parsableByteArray2 = this.FlutterError;
        int i4 = 1;
        Assertions.ColorUtilsCompanion(i >= 0 && i <= parsableByteArray2.ColorUtilsCompanion);
        parsableByteArray2.ColorUtils = i;
        Charset charsetICustomTabsService = this.FlutterError.ICustomTabsService();
        if (charsetICustomTabsService == null) {
            charsetICustomTabsService = Charsets.UTF_8;
        }
        long j2 = outputOptions.ColorUtils;
        long j3 = C.TIME_UNSET;
        ArrayList arrayList = (j2 == C.TIME_UNSET || !outputOptions.IsEnabledMessage) ? null : new ArrayList();
        while (true) {
            String strIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion(charsetICustomTabsService);
            if (strIsEnabledMessageCompanion == null) {
                break;
            }
            if (strIsEnabledMessageCompanion.length() != 0) {
                try {
                    Integer.parseInt(strIsEnabledMessageCompanion);
                    String strIsEnabledMessageCompanion2 = this.FlutterError.IsEnabledMessageCompanion(charsetICustomTabsService);
                    if (strIsEnabledMessageCompanion2 == null) {
                        Log.ColorUtils("SubripParser", "Unexpected end");
                        break;
                    }
                    Matcher matcher = IsEnabledMessageCompanion.matcher(strIsEnabledMessageCompanion2);
                    if (matcher.matches()) {
                        long jIsEnabledMessage = IsEnabledMessage(matcher, i4);
                        long jIsEnabledMessage2 = IsEnabledMessage(matcher, 6);
                        this.ColorUtilsCompanion.setLength(i3);
                        this.ColorUtils.clear();
                        String strIsEnabledMessageCompanion3 = this.FlutterError.IsEnabledMessageCompanion(charsetICustomTabsService);
                        while (!TextUtils.isEmpty(strIsEnabledMessageCompanion3)) {
                            if (this.ColorUtilsCompanion.length() > 0) {
                                this.ColorUtilsCompanion.append("<br>");
                            }
                            StringBuilder sb = this.ColorUtilsCompanion;
                            ArrayList<String> arrayList2 = this.ColorUtils;
                            String strTrim = strIsEnabledMessageCompanion3.trim();
                            StringBuilder sb2 = new StringBuilder(strTrim);
                            int i5 = 0;
                            for (Matcher matcher2 = IsEnabledMessage.matcher(strTrim); matcher2.find(); matcher2 = matcher2) {
                                String strGroup = matcher2.group();
                                arrayList2.add(strGroup);
                                int iStart = matcher2.start() - i5;
                                int length = strGroup.length();
                                sb2.replace(iStart, iStart + length, "");
                                i5 += length;
                            }
                            sb.append(sb2.toString());
                            strIsEnabledMessageCompanion3 = this.FlutterError.IsEnabledMessageCompanion(charsetICustomTabsService);
                        }
                        Spanned spannedFromHtml = Html.fromHtml(this.ColorUtilsCompanion.toString());
                        int i6 = 0;
                        while (true) {
                            if (i6 >= this.ColorUtils.size()) {
                                str = null;
                                break;
                            }
                            str = this.ColorUtils.get(i6);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            } else {
                                i6++;
                            }
                        }
                        long j4 = outputOptions.ColorUtils;
                        j = C.TIME_UNSET;
                        if (j4 == C.TIME_UNSET || jIsEnabledMessage >= outputOptions.ColorUtils) {
                            consumer.FlutterError(new CuesWithTiming(ImmutableList.of(IsEnabledMessage(spannedFromHtml, str)), jIsEnabledMessage, jIsEnabledMessage2 - jIsEnabledMessage));
                        } else if (arrayList != null) {
                            arrayList.add(new CuesWithTiming(ImmutableList.of(IsEnabledMessage(spannedFromHtml, str)), jIsEnabledMessage, jIsEnabledMessage2 - jIsEnabledMessage));
                        }
                    } else {
                        j = j3;
                        StringBuilder sb3 = new StringBuilder("Skipping invalid timing: ");
                        sb3.append(strIsEnabledMessageCompanion2);
                        Log.ColorUtils("SubripParser", sb3.toString());
                    }
                } catch (NumberFormatException unused) {
                    j = j3;
                    StringBuilder sb4 = new StringBuilder("Skipping invalid index: ");
                    sb4.append(strIsEnabledMessageCompanion);
                    Log.ColorUtils("SubripParser", sb4.toString());
                }
            } else {
                j = j3;
            }
            j3 = j;
            i3 = 0;
            i4 = 1;
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                consumer.FlutterError((CuesWithTiming) it.next());
            }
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
