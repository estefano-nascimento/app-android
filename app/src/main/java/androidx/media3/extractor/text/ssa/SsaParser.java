package androidx.media3.extractor.text.ssa;

import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.ssa.SsaStyle;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.dynatrace.android.agent.Global;
import com.google.android.recaptcha.RecaptchaDefinitions;
import com.google.common.base.Ascii;
import com.google.common.base.Charsets;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public final class SsaParser implements SubtitleParser {
    private static final Pattern ColorUtilsCompanion = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    private final SsaDialogueFormat ColorUtils;
    private final boolean FlutterError;
    private float IsEnabledMessage;
    private final ParsableByteArray IsEnabledMessageCompanion;
    private Map<String, SsaStyle> ToggleMessage;
    private float WakelockPlusApi;

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final int IsEnabledMessageCompanion() {
        return 1;
    }

    public SsaParser() {
        this(null);
    }

    public SsaParser(List<byte[]> list) {
        this.WakelockPlusApi = -3.4028235E38f;
        this.IsEnabledMessage = -3.4028235E38f;
        this.IsEnabledMessageCompanion = new ParsableByteArray();
        if (list == null || list.isEmpty()) {
            this.FlutterError = false;
            this.ColorUtils = null;
            return;
        }
        this.FlutterError = true;
        String strIsEnabledMessage = Util.IsEnabledMessage(list.get(0));
        Assertions.ColorUtilsCompanion(strIsEnabledMessage.startsWith("Format:"));
        this.ColorUtils = (SsaDialogueFormat) Assertions.FlutterError(SsaDialogueFormat.FlutterError(strIsEnabledMessage));
        IsEnabledMessageCompanion(new ParsableByteArray(list.get(1)), Charsets.UTF_8);
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x02c5 A[LOOP:1: B:129:0x02c3->B:130:0x02c5, LOOP_END] */
    @Override // androidx.media3.extractor.text.SubtitleParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(byte[] r25, int r26, int r27, androidx.media3.extractor.text.SubtitleParser.OutputOptions r28, androidx.media3.common.util.Consumer<androidx.media3.extractor.text.CuesWithTiming> r29) {
        /*
            Method dump skipped, instruction units count: 980
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.ssa.SsaParser.IsEnabledMessage(byte[], int, int, androidx.media3.extractor.text.SubtitleParser$OutputOptions, androidx.media3.common.util.Consumer):void");
    }

    private void IsEnabledMessageCompanion(ParsableByteArray parsableByteArray, Charset charset) {
        while (true) {
            String strIsEnabledMessageCompanion = parsableByteArray.IsEnabledMessageCompanion(charset);
            if (strIsEnabledMessageCompanion == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strIsEnabledMessageCompanion)) {
                ColorUtilsCompanion(parsableByteArray, charset);
            } else if ("[V4+ Styles]".equalsIgnoreCase(strIsEnabledMessageCompanion)) {
                this.ToggleMessage = IsEnabledMessage(parsableByteArray, charset);
            } else if ("[V4 Styles]".equalsIgnoreCase(strIsEnabledMessageCompanion)) {
                Log.IsEnabledMessageCompanion("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strIsEnabledMessageCompanion)) {
                return;
            }
        }
    }

    private void ColorUtilsCompanion(ParsableByteArray parsableByteArray, Charset charset) {
        while (true) {
            String strIsEnabledMessageCompanion = parsableByteArray.IsEnabledMessageCompanion(charset);
            if (strIsEnabledMessageCompanion == null) {
                return;
            }
            if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils != 0 && parsableByteArray.IsEnabledMessage(charset) == '[') {
                return;
            }
            String[] strArrSplit = strIsEnabledMessageCompanion.split(Global.COLON);
            if (strArrSplit.length == 2) {
                String lowerCase = Ascii.toLowerCase(strArrSplit[0].trim());
                lowerCase.hashCode();
                if (lowerCase.equals("playresx")) {
                    this.WakelockPlusApi = Float.parseFloat(strArrSplit[1].trim());
                } else if (lowerCase.equals("playresy")) {
                    try {
                        this.IsEnabledMessage = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    private static Map<String, SsaStyle> IsEnabledMessage(ParsableByteArray parsableByteArray, Charset charset) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SsaStyle.Format formatColorUtilsCompanion = null;
        while (true) {
            String strIsEnabledMessageCompanion = parsableByteArray.IsEnabledMessageCompanion(charset);
            if (strIsEnabledMessageCompanion == null || (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils != 0 && parsableByteArray.IsEnabledMessage(charset) == '[')) {
                break;
            }
            if (strIsEnabledMessageCompanion.startsWith("Format:")) {
                formatColorUtilsCompanion = SsaStyle.Format.ColorUtilsCompanion(strIsEnabledMessageCompanion);
            } else if (strIsEnabledMessageCompanion.startsWith("Style:")) {
                if (formatColorUtilsCompanion == null) {
                    StringBuilder sb = new StringBuilder("Skipping 'Style:' line before 'Format:' line: ");
                    sb.append(strIsEnabledMessageCompanion);
                    Log.ColorUtils("SsaParser", sb.toString());
                } else {
                    SsaStyle ssaStyleIsEnabledMessageCompanion = SsaStyle.IsEnabledMessageCompanion(strIsEnabledMessageCompanion, formatColorUtilsCompanion);
                    if (ssaStyleIsEnabledMessageCompanion != null) {
                        linkedHashMap.put(ssaStyleIsEnabledMessageCompanion.Messages_gKt, ssaStyleIsEnabledMessageCompanion);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    private static long ColorUtilsCompanion(String str) {
        Matcher matcher = ColorUtilsCompanion.matcher(str.trim());
        if (!matcher.matches()) {
            return C.TIME_UNSET;
        }
        return (Long.parseLong((String) Util.ColorUtilsCompanion(matcher.group(1))) * 3600000000L) + (Long.parseLong((String) Util.ColorUtilsCompanion(matcher.group(2))) * 60000000) + (Long.parseLong((String) Util.ColorUtilsCompanion(matcher.group(3))) * 1000000) + (Long.parseLong((String) Util.ColorUtilsCompanion(matcher.group(4))) * RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT);
    }

    private static int IsEnabledMessage(long j, List<Long> list, List<List<Cue>> list2) {
        int i;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i = 0;
                break;
            }
            if (list.get(size).longValue() == j) {
                return size;
            }
            if (list.get(size).longValue() < j) {
                i = size + 1;
                break;
            }
            size--;
        }
        list.add(i, Long.valueOf(j));
        list2.add(i, i == 0 ? new ArrayList() : new ArrayList(list2.get(i - 1)));
        return i;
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
