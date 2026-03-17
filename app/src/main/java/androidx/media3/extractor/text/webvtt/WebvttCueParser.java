package androidx.media3.extractor.text.webvtt;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.webvtt.WebvttCueParser;
import com.dynatrace.android.agent.Global;
import com.google.common.base.Charsets;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.http.ContentDisposition;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public final class WebvttCueParser {
    private static final Map<String, Integer> ColorUtils;
    public static final Pattern ColorUtilsCompanion = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");
    private static final Pattern FlutterError = Pattern.compile("(\\S+?):(\\S+)");
    private static final Map<String, Integer> IsEnabledMessageCompanion;

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        IsEnabledMessageCompanion = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        ColorUtils = Collections.unmodifiableMap(map2);
    }

    static Cue.Builder IsEnabledMessage(String str) {
        WebvttCueInfoBuilder webvttCueInfoBuilder = new WebvttCueInfoBuilder();
        ColorUtilsCompanion(str, webvttCueInfoBuilder);
        return webvttCueInfoBuilder.IsEnabledMessageCompanion();
    }

    public static Cue ColorUtils(CharSequence charSequence) {
        WebvttCueInfoBuilder webvttCueInfoBuilder = new WebvttCueInfoBuilder();
        webvttCueInfoBuilder.ToggleMessageCompanion = charSequence;
        return webvttCueInfoBuilder.IsEnabledMessageCompanion().ColorUtilsCompanion();
    }

    static SpannedString IsEnabledMessage(String str, String str2, List<WebvttCssStyle> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        byte b = 0;
        int i = 0;
        while (i < str2.length()) {
            char cCharAt = str2.charAt(i);
            if (cCharAt == '&') {
                i++;
                int iIndexOf = str2.indexOf(59, i);
                int iIndexOf2 = str2.indexOf(32, i);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    ColorUtilsCompanion(str2.substring(i, iIndexOf), spannableStringBuilder);
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt == '<') {
                int length = i + 1;
                if (length < str2.length()) {
                    boolean z = str2.charAt(length) == '/';
                    int iIndexOf3 = str2.indexOf(62, length);
                    length = iIndexOf3 == -1 ? str2.length() : iIndexOf3 + 1;
                    int i2 = length - 2;
                    boolean z2 = str2.charAt(i2) == '/';
                    int i3 = z ? 2 : 1;
                    if (!z2) {
                        i2 = length - 1;
                    }
                    String strSubstring = str2.substring(i + i3, i2);
                    if (!strSubstring.trim().isEmpty()) {
                        String strTrim = strSubstring.trim();
                        Assertions.ColorUtilsCompanion(true ^ strTrim.isEmpty());
                        String str3 = Util.ColorUtils(strTrim, "[ \\.]")[0];
                        if (ColorUtils(str3)) {
                            if (z) {
                                while (!arrayDeque.isEmpty()) {
                                    StartTag startTag = (StartTag) arrayDeque.pop();
                                    FlutterError(str, startTag, arrayList, spannableStringBuilder, list);
                                    if (!arrayDeque.isEmpty()) {
                                        arrayList.add(new Element(startTag, spannableStringBuilder.length(), b));
                                    } else {
                                        arrayList.clear();
                                    }
                                    if (startTag.FlutterError.equals(str3)) {
                                        break;
                                    }
                                }
                            } else if (!z2) {
                                arrayDeque.push(StartTag.ColorUtils(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i = length;
            } else {
                spannableStringBuilder.append(cCharAt);
                i++;
            }
        }
        while (!arrayDeque.isEmpty()) {
            FlutterError(str, (StartTag) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        FlutterError(str, StartTag.FlutterError(), Collections.emptyList(), spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    private static WebvttCueInfo IsEnabledMessageCompanion(String str, Matcher matcher, ParsableByteArray parsableByteArray, List<WebvttCssStyle> list) {
        WebvttCueInfoBuilder webvttCueInfoBuilder = new WebvttCueInfoBuilder();
        try {
            webvttCueInfoBuilder.ToggleMessage = WebvttParserUtil.ColorUtilsCompanion((String) Assertions.FlutterError(matcher.group(1)));
            webvttCueInfoBuilder.FlutterError = WebvttParserUtil.ColorUtilsCompanion((String) Assertions.FlutterError(matcher.group(2)));
            ColorUtilsCompanion((String) Assertions.FlutterError(matcher.group(3)), webvttCueInfoBuilder);
            StringBuilder sb = new StringBuilder();
            String strIsEnabledMessageCompanion = parsableByteArray.IsEnabledMessageCompanion(Charsets.UTF_8);
            while (!TextUtils.isEmpty(strIsEnabledMessageCompanion)) {
                if (sb.length() > 0) {
                    sb.append(Global.NEWLINE);
                }
                sb.append(strIsEnabledMessageCompanion.trim());
                strIsEnabledMessageCompanion = parsableByteArray.IsEnabledMessageCompanion(Charsets.UTF_8);
            }
            webvttCueInfoBuilder.ToggleMessageCompanion = IsEnabledMessage(str, sb.toString(), list);
            return new WebvttCueInfo(webvttCueInfoBuilder.IsEnabledMessageCompanion().ColorUtilsCompanion(), webvttCueInfoBuilder.ToggleMessage, webvttCueInfoBuilder.FlutterError);
        } catch (NumberFormatException unused) {
            StringBuilder sb2 = new StringBuilder("Skipping cue with bad header: ");
            sb2.append(matcher.group());
            Log.ColorUtils("WebvttCueParser", sb2.toString());
            return null;
        }
    }

    private static void ColorUtilsCompanion(String str, WebvttCueInfoBuilder webvttCueInfoBuilder) {
        Matcher matcher = FlutterError.matcher(str);
        while (matcher.find()) {
            String str2 = (String) Assertions.FlutterError(matcher.group(1));
            String str3 = (String) Assertions.FlutterError(matcher.group(2));
            try {
                if (Constants.LINE.equals(str2)) {
                    ColorUtils(str3, webvttCueInfoBuilder);
                } else if ("align".equals(str2)) {
                    webvttCueInfoBuilder.Messages_gKt = IsEnabledMessageCompanion(str3);
                } else if ("position".equals(str2)) {
                    FlutterError(str3, webvttCueInfoBuilder);
                } else if (ContentDisposition.Parameters.Size.equals(str2)) {
                    webvttCueInfoBuilder.WakelockPlusApiCompanion = WebvttParserUtil.ColorUtils(str3);
                } else if ("vertical".equals(str2)) {
                    webvttCueInfoBuilder.WakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanion(str3);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Unknown cue setting ");
                    sb.append(str2);
                    sb.append(Global.COLON);
                    sb.append(str3);
                    Log.ColorUtils("WebvttCueParser", sb.toString());
                }
            } catch (NumberFormatException unused) {
                StringBuilder sb2 = new StringBuilder("Skipping bad cue setting: ");
                sb2.append(matcher.group());
                Log.ColorUtils("WebvttCueParser", sb2.toString());
            }
        }
    }

    private static void ColorUtils(String str, WebvttCueInfoBuilder webvttCueInfoBuilder) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            webvttCueInfoBuilder.IsEnabledMessageCompanion = FlutterError(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            webvttCueInfoBuilder.ColorUtilsCompanion = WebvttParserUtil.ColorUtils(str);
            webvttCueInfoBuilder.ColorUtils = 0;
        } else {
            webvttCueInfoBuilder.ColorUtilsCompanion = Integer.parseInt(str);
            webvttCueInfoBuilder.ColorUtils = 1;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int FlutterError(java.lang.String r5) {
        /*
            r5.hashCode()
            int r0 = r5.hashCode()
            r1 = 0
            r2 = 3
            r3 = 2
            r4 = 1
            switch(r0) {
                case -1364013995: goto L2d;
                case -1074341483: goto L23;
                case 100571: goto L19;
                case 109757538: goto Lf;
                default: goto Le;
            }
        Le:
            goto L37
        Lf:
            java.lang.String r0 = "start"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L37
            r0 = r2
            goto L38
        L19:
            java.lang.String r0 = "end"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L37
            r0 = r3
            goto L38
        L23:
            java.lang.String r0 = "middle"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L37
            r0 = r4
            goto L38
        L2d:
            java.lang.String r0 = "center"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L37
            r0 = r1
            goto L38
        L37:
            r0 = -1
        L38:
            if (r0 == 0) goto L58
            if (r0 == r4) goto L58
            if (r0 == r3) goto L57
            if (r0 == r2) goto L56
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid anchor value: "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = "WebvttCueParser"
            java.lang.String r0 = r0.toString()
            androidx.media3.common.util.Log.ColorUtils(r5, r0)
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            return r5
        L56:
            return r1
        L57:
            return r3
        L58:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.webvtt.WebvttCueParser.FlutterError(java.lang.String):int");
    }

    private static void FlutterError(String str, WebvttCueInfoBuilder webvttCueInfoBuilder) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            webvttCueInfoBuilder.WakelockPlusApi = ColorUtilsCompanion(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        webvttCueInfoBuilder.IsEnabledMessage = WebvttParserUtil.ColorUtils(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int ColorUtilsCompanion(java.lang.String r7) {
        /*
            r7.hashCode()
            int r0 = r7.hashCode()
            r1 = 0
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            switch(r0) {
                case -1842484672: goto L43;
                case -1364013995: goto L39;
                case -1276788989: goto L2f;
                case -1074341483: goto L25;
                case 100571: goto L1b;
                case 109757538: goto L11;
                default: goto L10;
            }
        L10:
            goto L4d
        L11:
            java.lang.String r0 = "start"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L4d
            r0 = r2
            goto L4e
        L1b:
            java.lang.String r0 = "end"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L4d
            r0 = r3
            goto L4e
        L25:
            java.lang.String r0 = "middle"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L4d
            r0 = r4
            goto L4e
        L2f:
            java.lang.String r0 = "line-right"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L4d
            r0 = r5
            goto L4e
        L39:
            java.lang.String r0 = "center"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L4d
            r0 = r6
            goto L4e
        L43:
            java.lang.String r0 = "line-left"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L4d
            r0 = r1
            goto L4e
        L4d:
            r0 = -1
        L4e:
            if (r0 == 0) goto L72
            if (r0 == r6) goto L71
            if (r0 == r5) goto L70
            if (r0 == r4) goto L71
            if (r0 == r3) goto L70
            if (r0 == r2) goto L72
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid anchor value: "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r7 = "WebvttCueParser"
            java.lang.String r0 = r0.toString()
            androidx.media3.common.util.Log.ColorUtils(r7, r0)
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            return r7
        L70:
            return r5
        L71:
            return r6
        L72:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.webvtt.WebvttCueParser.ColorUtilsCompanion(java.lang.String):int");
    }

    private static int WakelockPlusApiCompanion(String str) {
        str.hashCode();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        StringBuilder sb = new StringBuilder("Invalid 'vertical' value: ");
        sb.append(str);
        Log.ColorUtils("WebvttCueParser", sb.toString());
        return Integer.MIN_VALUE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int IsEnabledMessageCompanion(java.lang.String r6) {
        /*
            r6.hashCode()
            int r0 = r6.hashCode()
            r1 = 5
            r2 = 4
            r3 = 3
            r4 = 1
            r5 = 2
            switch(r0) {
                case -1364013995: goto L42;
                case -1074341483: goto L38;
                case 100571: goto L2e;
                case 3317767: goto L24;
                case 108511772: goto L1a;
                case 109757538: goto L10;
                default: goto Lf;
            }
        Lf:
            goto L4c
        L10:
            java.lang.String r0 = "start"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L4c
            r0 = r1
            goto L4d
        L1a:
            java.lang.String r0 = "right"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L4c
            r0 = r2
            goto L4d
        L24:
            java.lang.String r0 = "left"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L4c
            r0 = r3
            goto L4d
        L2e:
            java.lang.String r0 = "end"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L4c
            r0 = r5
            goto L4d
        L38:
            java.lang.String r0 = "middle"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L4c
            r0 = r4
            goto L4d
        L42:
            java.lang.String r0 = "center"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L4c
            r0 = 0
            goto L4d
        L4c:
            r0 = -1
        L4d:
            if (r0 == 0) goto L71
            if (r0 == r4) goto L71
            if (r0 == r5) goto L70
            if (r0 == r3) goto L6f
            if (r0 == r2) goto L6e
            if (r0 == r1) goto L6d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid alignment value: "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r6 = "WebvttCueParser"
            java.lang.String r0 = r0.toString()
            androidx.media3.common.util.Log.ColorUtils(r6, r0)
            return r5
        L6d:
            return r4
        L6e:
            return r1
        L6f:
            return r2
        L70:
            return r3
        L71:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.webvtt.WebvttCueParser.IsEnabledMessageCompanion(java.lang.String):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void ColorUtilsCompanion(java.lang.String r5, android.text.SpannableStringBuilder r6) {
        /*
            r5.hashCode()
            int r0 = r5.hashCode()
            r1 = 3309(0xced, float:4.637E-42)
            r2 = 3
            r3 = 2
            r4 = 1
            if (r0 == r1) goto L3b
            r1 = 3464(0xd88, float:4.854E-42)
            if (r0 == r1) goto L31
            r1 = 96708(0x179c4, float:1.35517E-40)
            if (r0 == r1) goto L27
            r1 = 3374865(0x337f11, float:4.729193E-39)
            if (r0 == r1) goto L1d
            goto L45
        L1d:
            java.lang.String r0 = "nbsp"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L45
            r0 = r2
            goto L46
        L27:
            java.lang.String r0 = "amp"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L45
            r0 = r3
            goto L46
        L31:
            java.lang.String r0 = "lt"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L45
            r0 = r4
            goto L46
        L3b:
            java.lang.String r0 = "gt"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L45
            r0 = 0
            goto L46
        L45:
            r0 = -1
        L46:
            if (r0 == 0) goto L79
            if (r0 == r4) goto L73
            if (r0 == r3) goto L6d
            if (r0 == r2) goto L67
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "ignoring unsupported entity: '&"
            r6.<init>(r0)
            r6.append(r5)
            java.lang.String r5 = ";'"
            r6.append(r5)
            java.lang.String r5 = "WebvttCueParser"
            java.lang.String r6 = r6.toString()
            androidx.media3.common.util.Log.ColorUtils(r5, r6)
            return
        L67:
            r5 = 32
            r6.append(r5)
            return
        L6d:
            r5 = 38
            r6.append(r5)
            return
        L73:
            r5 = 60
            r6.append(r5)
            return
        L79:
            r5 = 62
            r6.append(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.webvtt.WebvttCueParser.ColorUtilsCompanion(java.lang.String, android.text.SpannableStringBuilder):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean ColorUtils(java.lang.String r4) {
        /*
            r4.hashCode()
            int r0 = r4.hashCode()
            r1 = 98
            r2 = 1
            r3 = 0
            if (r0 == r1) goto L72
            r1 = 99
            if (r0 == r1) goto L68
            r1 = 105(0x69, float:1.47E-43)
            if (r0 == r1) goto L5e
            r1 = 3650(0xe42, float:5.115E-42)
            if (r0 == r1) goto L54
            r1 = 3314158(0x3291ee, float:4.644125E-39)
            if (r0 == r1) goto L4a
            r1 = 3511770(0x3595da, float:4.921038E-39)
            if (r0 == r1) goto L40
            r1 = 117(0x75, float:1.64E-43)
            if (r0 == r1) goto L36
            r1 = 118(0x76, float:1.65E-43)
            if (r0 == r1) goto L2c
            goto L7c
        L2c:
            java.lang.String r0 = "v"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L7c
            r4 = 4
            goto L7d
        L36:
            java.lang.String r0 = "u"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L7c
            r4 = 3
            goto L7d
        L40:
            java.lang.String r0 = "ruby"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L7c
            r4 = 7
            goto L7d
        L4a:
            java.lang.String r0 = "lang"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L7c
            r4 = 6
            goto L7d
        L54:
            java.lang.String r0 = "rt"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L7c
            r4 = 5
            goto L7d
        L5e:
            java.lang.String r0 = "i"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L7c
            r4 = 2
            goto L7d
        L68:
            java.lang.String r0 = "c"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L7c
            r4 = r2
            goto L7d
        L72:
            java.lang.String r0 = "b"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L7c
            r4 = r3
            goto L7d
        L7c:
            r4 = -1
        L7d:
            switch(r4) {
                case 0: goto L81;
                case 1: goto L81;
                case 2: goto L81;
                case 3: goto L81;
                case 4: goto L81;
                case 5: goto L81;
                case 6: goto L81;
                case 7: goto L81;
                default: goto L80;
            }
        L80:
            return r3
        L81:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.webvtt.WebvttCueParser.ColorUtils(java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void FlutterError(java.lang.String r18, androidx.media3.extractor.text.webvtt.WebvttCueParser.StartTag r19, java.util.List<androidx.media3.extractor.text.webvtt.WebvttCueParser.Element> r20, android.text.SpannableStringBuilder r21, java.util.List<androidx.media3.extractor.text.webvtt.WebvttCssStyle> r22) {
        /*
            Method dump skipped, instruction units count: 592
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.webvtt.WebvttCueParser.FlutterError(java.lang.String, androidx.media3.extractor.text.webvtt.WebvttCueParser$StartTag, java.util.List, android.text.SpannableStringBuilder, java.util.List):void");
    }

    private static int ColorUtilsCompanion(List<WebvttCssStyle> list, String str, StartTag startTag) {
        List<StyleMatch> listIsEnabledMessageCompanion = IsEnabledMessageCompanion(list, str, startTag);
        for (int i = 0; i < listIsEnabledMessageCompanion.size(); i++) {
            WebvttCssStyle webvttCssStyle = listIsEnabledMessageCompanion.get(i).IsEnabledMessage;
            if (webvttCssStyle.WakelockPlusApiCompanioncodec2 != -1) {
                return webvttCssStyle.WakelockPlusApiCompanioncodec2;
            }
        }
        return -1;
    }

    private static List<StyleMatch> IsEnabledMessageCompanion(List<WebvttCssStyle> list, String str, StartTag startTag) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            WebvttCssStyle webvttCssStyle = list.get(i);
            int iColorUtils = webvttCssStyle.ColorUtils(str, startTag.FlutterError, startTag.ColorUtils, startTag.IsEnabledMessage);
            if (iColorUtils > 0) {
                arrayList.add(new StyleMatch(iColorUtils, webvttCssStyle));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    static final class WebvttCueInfoBuilder {
        public CharSequence ToggleMessageCompanion;
        public long ToggleMessage = 0;
        public long FlutterError = 0;
        public int Messages_gKt = 2;
        public float ColorUtilsCompanion = -3.4028235E38f;
        public int ColorUtils = 1;
        public int IsEnabledMessageCompanion = 0;
        public float IsEnabledMessage = -3.4028235E38f;
        public int WakelockPlusApi = Integer.MIN_VALUE;
        public float WakelockPlusApiCompanion = 1.0f;
        public int WakelockPlusApiCompanionExternalSyntheticLambda1 = Integer.MIN_VALUE;

        private static float ColorUtilsCompanion(float f, int i) {
            if (f == -3.4028235E38f || i != 0 || (f >= 0.0f && f <= 1.0f)) {
                return f != -3.4028235E38f ? f : i == 0 ? 1.0f : -3.4028235E38f;
            }
            return 1.0f;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x002c  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x002e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final androidx.media3.common.text.Cue.Builder IsEnabledMessageCompanion() {
            /*
                r6 = this;
                float r0 = r6.IsEnabledMessage
                r1 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
                int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                r2 = 5
                r3 = 4
                if (r1 != 0) goto L18
                int r0 = r6.Messages_gKt
                if (r0 == r3) goto L17
                if (r0 == r2) goto L14
                r0 = 1056964608(0x3f000000, float:0.5)
                goto L18
            L14:
                r0 = 1065353216(0x3f800000, float:1.0)
                goto L18
            L17:
                r0 = 0
            L18:
                int r1 = r6.WakelockPlusApi
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r1 != r4) goto L2f
                int r1 = r6.Messages_gKt
                r4 = 1
                if (r1 == r4) goto L2e
                r5 = 3
                if (r1 == r5) goto L2c
                if (r1 == r3) goto L2e
                if (r1 == r2) goto L2c
                r1 = r4
                goto L2f
            L2c:
                r1 = 2
                goto L2f
            L2e:
                r1 = 0
            L2f:
                androidx.media3.common.text.Cue$Builder r2 = new androidx.media3.common.text.Cue$Builder
                r2.<init>()
                int r3 = r6.Messages_gKt
                android.text.Layout$Alignment r3 = ColorUtils(r3)
                r2.WakelockPlusApiCodec = r3
                float r3 = r6.ColorUtilsCompanion
                int r4 = r6.ColorUtils
                float r3 = ColorUtilsCompanion(r3, r4)
                int r4 = r6.ColorUtils
                r2.ColorUtilsCompanion = r3
                r2.IsEnabledMessage = r4
                int r3 = r6.IsEnabledMessageCompanion
                r2.ColorUtils = r3
                r2.ToggleMessageCompanion = r0
                r2.WakelockPlusApiCompanion = r1
                float r3 = r6.WakelockPlusApiCompanion
                float r0 = IsEnabledMessageCompanion(r1, r0)
                float r0 = java.lang.Math.min(r3, r0)
                r2.ToggleMessage = r0
                int r0 = r6.WakelockPlusApiCompanionExternalSyntheticLambda1
                r2.ArtificialStackFrames = r0
                java.lang.CharSequence r0 = r6.ToggleMessageCompanion
                if (r0 == 0) goto L68
                r2.WakelockPlusApiCompanioncodec2 = r0
            L68:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.webvtt.WebvttCueParser.WebvttCueInfoBuilder.IsEnabledMessageCompanion():androidx.media3.common.text.Cue$Builder");
        }

        private static Layout.Alignment ColorUtils(int i) {
            if (i != 1) {
                if (i == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            StringBuilder sb = new StringBuilder("Unknown textAlignment: ");
                            sb.append(i);
                            Log.ColorUtils("WebvttCueParser", sb.toString());
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        private static float IsEnabledMessageCompanion(int i, float f) {
            if (i == 0) {
                return 1.0f - f;
            }
            if (i == 1) {
                return f <= 0.5f ? f * 2.0f : (1.0f - f) * 2.0f;
            }
            if (i == 2) {
                return f;
            }
            throw new IllegalStateException(String.valueOf(i));
        }
    }

    static final class StyleMatch implements Comparable<StyleMatch> {
        public final WebvttCssStyle IsEnabledMessage;
        public final int IsEnabledMessageCompanion;

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(StyleMatch styleMatch) {
            return Integer.compare(this.IsEnabledMessageCompanion, styleMatch.IsEnabledMessageCompanion);
        }

        public StyleMatch(int i, WebvttCssStyle webvttCssStyle) {
            this.IsEnabledMessageCompanion = i;
            this.IsEnabledMessage = webvttCssStyle;
        }
    }

    static final class StartTag {
        public final Set<String> ColorUtils;
        public final int ColorUtilsCompanion;
        public final String FlutterError;
        public final String IsEnabledMessage;

        private StartTag(String str, int i, String str2, Set<String> set) {
            this.ColorUtilsCompanion = i;
            this.FlutterError = str;
            this.IsEnabledMessage = str2;
            this.ColorUtils = set;
        }

        public static StartTag ColorUtils(String str, int i) {
            String str2;
            String strTrim = str.trim();
            Assertions.ColorUtilsCompanion(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(" ");
            if (iIndexOf == -1) {
                str2 = "";
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str2 = strTrim2;
            }
            String[] strArrColorUtilsCompanion = Util.ColorUtilsCompanion(strTrim, "\\.");
            String str3 = strArrColorUtilsCompanion[0];
            HashSet hashSet = new HashSet();
            for (int i2 = 1; i2 < strArrColorUtilsCompanion.length; i2++) {
                hashSet.add(strArrColorUtilsCompanion[i2]);
            }
            return new StartTag(str3, i, str2, hashSet);
        }

        public static StartTag FlutterError() {
            return new StartTag("", 0, "", Collections.emptySet());
        }
    }

    static class Element {
        private static final Comparator<Element> ColorUtils = new Comparator() { // from class: androidx.media3.extractor.text.webvtt.WebvttCueParser$Element$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((WebvttCueParser.Element) obj).FlutterError.ColorUtilsCompanion, ((WebvttCueParser.Element) obj2).FlutterError.ColorUtilsCompanion);
            }
        };
        private final int ColorUtilsCompanion;
        private final StartTag FlutterError;

        /* synthetic */ Element(StartTag startTag, int i, byte b) {
            this(startTag, i);
        }

        private Element(StartTag startTag, int i) {
            this.FlutterError = startTag;
            this.ColorUtilsCompanion = i;
        }
    }

    public static WebvttCueInfo IsEnabledMessageCompanion(ParsableByteArray parsableByteArray, List<WebvttCssStyle> list) {
        String strIsEnabledMessageCompanion = parsableByteArray.IsEnabledMessageCompanion(Charsets.UTF_8);
        if (strIsEnabledMessageCompanion == null) {
            return null;
        }
        Pattern pattern = ColorUtilsCompanion;
        Matcher matcher = pattern.matcher(strIsEnabledMessageCompanion);
        if (matcher.matches()) {
            return IsEnabledMessageCompanion(null, matcher, parsableByteArray, list);
        }
        String strIsEnabledMessageCompanion2 = parsableByteArray.IsEnabledMessageCompanion(Charsets.UTF_8);
        if (strIsEnabledMessageCompanion2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(strIsEnabledMessageCompanion2);
        if (matcher2.matches()) {
            return IsEnabledMessageCompanion(strIsEnabledMessageCompanion.trim(), matcher2, parsableByteArray, list);
        }
        return null;
    }
}
