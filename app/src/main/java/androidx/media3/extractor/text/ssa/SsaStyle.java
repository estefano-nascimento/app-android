package androidx.media3.extractor.text.ssa;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.common.base.Ascii;
import com.google.common.primitives.Ints;
import io.flutter.embedding.android.KeyboardMap;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
final class SsaStyle {
    public final boolean ColorUtils;
    public final boolean ColorUtilsCompanion;
    public final int FlutterError;
    public final float IsEnabledMessage;
    public final int IsEnabledMessageCompanion;
    public final String Messages_gKt;
    public final Integer ToggleMessage;
    public final boolean ToggleMessageCompanion;
    public final Integer WakelockPlusApi;
    public final boolean WakelockPlusApiCompanion;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SsaAlignment {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SsaBorderStyle {
    }

    private SsaStyle(String str, int i, Integer num, Integer num2, float f, boolean z, boolean z2, boolean z3, boolean z4, int i2) {
        this.Messages_gKt = str;
        this.FlutterError = i;
        this.ToggleMessage = num;
        this.WakelockPlusApi = num2;
        this.IsEnabledMessage = f;
        this.ColorUtilsCompanion = z;
        this.ColorUtils = z2;
        this.ToggleMessageCompanion = z3;
        this.WakelockPlusApiCompanion = z4;
        this.IsEnabledMessageCompanion = i2;
    }

    public static SsaStyle IsEnabledMessageCompanion(String str, Format format) {
        Assertions.ColorUtilsCompanion(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), ",");
        if (strArrSplit.length != format.ToggleMessageCompanion) {
            Log.ColorUtils("SsaStyle", Util.IsEnabledMessage("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(format.ToggleMessageCompanion), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            return new SsaStyle(strArrSplit[format.WakelockPlusApiCompanion].trim(), format.IsEnabledMessageCompanion != -1 ? FlutterError(strArrSplit[format.IsEnabledMessageCompanion].trim()) : -1, format.WakelockPlusApi != -1 ? ColorUtilsCompanion(strArrSplit[format.WakelockPlusApi].trim()) : null, format.Messages_gKt != -1 ? ColorUtilsCompanion(strArrSplit[format.Messages_gKt].trim()) : null, format.IsEnabledMessage != -1 ? Messages_gKt(strArrSplit[format.IsEnabledMessage].trim()) : -3.4028235E38f, format.FlutterError != -1 && IsEnabledMessage(strArrSplit[format.FlutterError].trim()), format.ColorUtils != -1 && IsEnabledMessage(strArrSplit[format.ColorUtils].trim()), format.ArtificialStackFrames != -1 && IsEnabledMessage(strArrSplit[format.ArtificialStackFrames].trim()), format.ToggleMessage != -1 && IsEnabledMessage(strArrSplit[format.ToggleMessage].trim()), format.ColorUtilsCompanion != -1 ? IsEnabledMessageCompanion(strArrSplit[format.ColorUtilsCompanion].trim()) : -1);
        } catch (RuntimeException e) {
            StringBuilder sb = new StringBuilder("Skipping malformed 'Style:' line: '");
            sb.append(str);
            sb.append("'");
            Log.IsEnabledMessage("SsaStyle", sb.toString(), e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int FlutterError(String str) {
        int i;
        try {
            i = Integer.parseInt(str.trim());
        } catch (NumberFormatException unused) {
        }
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return i;
            default:
                StringBuilder sb = new StringBuilder("Ignoring unknown alignment: ");
                sb.append(str);
                Log.ColorUtils("SsaStyle", sb.toString());
                return -1;
        }
    }

    private static int IsEnabledMessageCompanion(String str) {
        try {
            int i = Integer.parseInt(str.trim());
            if (i == 1 || i == 3) {
                return i;
            }
        } catch (NumberFormatException unused) {
        }
        StringBuilder sb = new StringBuilder("Ignoring unknown BorderStyle: ");
        sb.append(str);
        Log.ColorUtils("SsaStyle", sb.toString());
        return -1;
    }

    private static Integer ColorUtilsCompanion(String str) {
        long j;
        try {
            if (str.startsWith("&H")) {
                j = Long.parseLong(str.substring(2), 16);
            } else {
                j = Long.parseLong(str);
            }
            Assertions.ColorUtilsCompanion(j <= KeyboardMap.kValueMask);
            return Integer.valueOf(Color.argb(Ints.checkedCast(((j >> 24) & 255) ^ 255), Ints.checkedCast(j & 255), Ints.checkedCast((j >> 8) & 255), Ints.checkedCast((j >> 16) & 255)));
        } catch (IllegalArgumentException e) {
            StringBuilder sb = new StringBuilder("Failed to parse color expression: '");
            sb.append(str);
            sb.append("'");
            Log.IsEnabledMessage("SsaStyle", sb.toString(), e);
            return null;
        }
    }

    private static float Messages_gKt(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e) {
            StringBuilder sb = new StringBuilder("Failed to parse font size: '");
            sb.append(str);
            sb.append("'");
            Log.IsEnabledMessage("SsaStyle", sb.toString(), e);
            return -3.4028235E38f;
        }
    }

    private static boolean IsEnabledMessage(String str) {
        try {
            int i = Integer.parseInt(str);
            return i == 1 || i == -1;
        } catch (NumberFormatException e) {
            StringBuilder sb = new StringBuilder("Failed to parse boolean value: '");
            sb.append(str);
            sb.append("'");
            Log.IsEnabledMessage("SsaStyle", sb.toString(), e);
            return false;
        }
    }

    static final class Format {
        public final int ArtificialStackFrames;
        public final int ColorUtils;
        public final int ColorUtilsCompanion;
        public final int FlutterError;
        public final int IsEnabledMessage;
        public final int IsEnabledMessageCompanion;
        public final int Messages_gKt;
        public final int ToggleMessage;
        public final int ToggleMessageCompanion;
        public final int WakelockPlusApi;
        public final int WakelockPlusApiCompanion;

        private Format(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
            this.WakelockPlusApiCompanion = i;
            this.IsEnabledMessageCompanion = i2;
            this.WakelockPlusApi = i3;
            this.Messages_gKt = i4;
            this.IsEnabledMessage = i5;
            this.FlutterError = i6;
            this.ColorUtils = i7;
            this.ArtificialStackFrames = i8;
            this.ToggleMessage = i9;
            this.ColorUtilsCompanion = i10;
            this.ToggleMessageCompanion = i11;
        }

        public static Format ColorUtilsCompanion(String str) {
            byte b;
            String[] strArrSplit = TextUtils.split(str.substring(7), ",");
            int i = -1;
            int i2 = -1;
            int i3 = -1;
            int i4 = -1;
            int i5 = -1;
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                String lowerCase = Ascii.toLowerCase(strArrSplit[i11].trim());
                lowerCase.hashCode();
                switch (lowerCase.hashCode()) {
                    case -1178781136:
                        b = lowerCase.equals(TtmlNode.ITALIC) ? (byte) 0 : (byte) -1;
                        break;
                    case -1026963764:
                        b = lowerCase.equals("underline") ? (byte) 1 : (byte) -1;
                        break;
                    case -192095652:
                        b = lowerCase.equals("strikeout") ? (byte) 2 : (byte) -1;
                        break;
                    case -70925746:
                        b = lowerCase.equals("primarycolour") ? (byte) 3 : (byte) -1;
                        break;
                    case 3029637:
                        b = lowerCase.equals(TtmlNode.BOLD) ? (byte) 4 : (byte) -1;
                        break;
                    case 3373707:
                        b = lowerCase.equals("name") ? (byte) 5 : (byte) -1;
                        break;
                    case 366554320:
                        b = lowerCase.equals("fontsize") ? (byte) 6 : (byte) -1;
                        break;
                    case 767321349:
                        b = lowerCase.equals("borderstyle") ? (byte) 7 : (byte) -1;
                        break;
                    case 1767875043:
                        b = lowerCase.equals("alignment") ? (byte) 8 : (byte) -1;
                        break;
                    case 1988365454:
                        b = lowerCase.equals("outlinecolour") ? (byte) 9 : (byte) -1;
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                        i7 = i11;
                        break;
                    case 1:
                        i8 = i11;
                        break;
                    case 2:
                        i9 = i11;
                        break;
                    case 3:
                        i3 = i11;
                        break;
                    case 4:
                        i6 = i11;
                        break;
                    case 5:
                        i = i11;
                        break;
                    case 6:
                        i5 = i11;
                        break;
                    case 7:
                        i10 = i11;
                        break;
                    case 8:
                        i2 = i11;
                        break;
                    case 9:
                        i4 = i11;
                        break;
                }
            }
            if (i != -1) {
                return new Format(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, strArrSplit.length);
            }
            return null;
        }
    }

    static final class Overrides {
        public final PointF FlutterError;
        public final int IsEnabledMessage;
        private static final Pattern ColorUtilsCompanion = Pattern.compile("\\{([^}]*)\\}");
        private static final Pattern ToggleMessage = Pattern.compile(Util.IsEnabledMessage("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        private static final Pattern IsEnabledMessageCompanion = Pattern.compile(Util.IsEnabledMessage("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        private static final Pattern ColorUtils = Pattern.compile("\\\\an(\\d+)");

        private Overrides(int i, PointF pointF) {
            this.IsEnabledMessage = i;
            this.FlutterError = pointF;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(12:5|(2:29|6)|(2:(1:9)|10)(1:(1:12)(8:15|(1:17)|31|18|35|(1:20)(1:22)|(3:34|24|38)(1:37)|36))|13|(0)|31|18|35|(0)(0)|(0)(0)|36|3) */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0087  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0094 A[Catch: RuntimeException -> 0x000a, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x000a, blocks: (B:18:0x0088, B:20:0x0094), top: B:31:0x0088 }] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00a3  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00a6 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x000a A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static androidx.media3.extractor.text.ssa.SsaStyle.Overrides IsEnabledMessageCompanion(java.lang.String r12) {
            /*
                java.util.regex.Pattern r0 = androidx.media3.extractor.text.ssa.SsaStyle.Overrides.ColorUtilsCompanion
                java.util.regex.Matcher r12 = r0.matcher(r12)
                r0 = 0
                r1 = -1
                r3 = r0
                r2 = r1
            La:
                boolean r4 = r12.find()
                if (r4 == 0) goto La9
                r4 = 1
                java.lang.String r5 = r12.group(r4)
                java.lang.Object r5 = androidx.media3.common.util.Assertions.FlutterError(r5)
                java.lang.String r5 = (java.lang.String) r5
                java.util.regex.Pattern r6 = androidx.media3.extractor.text.ssa.SsaStyle.Overrides.ToggleMessage     // Catch: java.lang.RuntimeException -> L88
                java.util.regex.Matcher r6 = r6.matcher(r5)     // Catch: java.lang.RuntimeException -> L88
                java.util.regex.Pattern r7 = androidx.media3.extractor.text.ssa.SsaStyle.Overrides.IsEnabledMessageCompanion     // Catch: java.lang.RuntimeException -> L88
                java.util.regex.Matcher r7 = r7.matcher(r5)     // Catch: java.lang.RuntimeException -> L88
                boolean r8 = r6.find()     // Catch: java.lang.RuntimeException -> L88
                boolean r9 = r7.find()     // Catch: java.lang.RuntimeException -> L88
                r10 = 2
                if (r8 == 0) goto L55
                if (r9 == 0) goto L4c
                java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.RuntimeException -> L88
                java.lang.String r8 = "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='"
                r7.<init>(r8)     // Catch: java.lang.RuntimeException -> L88
                r7.append(r5)     // Catch: java.lang.RuntimeException -> L88
                java.lang.String r8 = "'"
                r7.append(r8)     // Catch: java.lang.RuntimeException -> L88
                java.lang.String r8 = "SsaStyle.Overrides"
                java.lang.String r7 = r7.toString()     // Catch: java.lang.RuntimeException -> L88
                androidx.media3.common.util.Log.IsEnabledMessageCompanion(r8, r7)     // Catch: java.lang.RuntimeException -> L88
            L4c:
                java.lang.String r7 = r6.group(r4)     // Catch: java.lang.RuntimeException -> L88
                java.lang.String r6 = r6.group(r10)     // Catch: java.lang.RuntimeException -> L88
                goto L62
            L55:
                if (r9 == 0) goto L84
                java.lang.String r6 = r7.group(r4)     // Catch: java.lang.RuntimeException -> L88
                java.lang.String r7 = r7.group(r10)     // Catch: java.lang.RuntimeException -> L88
                r11 = r7
                r7 = r6
                r6 = r11
            L62:
                java.lang.Object r7 = androidx.media3.common.util.Assertions.FlutterError(r7)     // Catch: java.lang.RuntimeException -> L88
                java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.RuntimeException -> L88
                java.lang.String r7 = r7.trim()     // Catch: java.lang.RuntimeException -> L88
                float r7 = java.lang.Float.parseFloat(r7)     // Catch: java.lang.RuntimeException -> L88
                android.graphics.PointF r8 = new android.graphics.PointF     // Catch: java.lang.RuntimeException -> L88
                java.lang.Object r6 = androidx.media3.common.util.Assertions.FlutterError(r6)     // Catch: java.lang.RuntimeException -> L88
                java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.RuntimeException -> L88
                java.lang.String r6 = r6.trim()     // Catch: java.lang.RuntimeException -> L88
                float r6 = java.lang.Float.parseFloat(r6)     // Catch: java.lang.RuntimeException -> L88
                r8.<init>(r7, r6)     // Catch: java.lang.RuntimeException -> L88
                goto L85
            L84:
                r8 = r0
            L85:
                if (r8 == 0) goto L88
                r3 = r8
            L88:
                java.util.regex.Pattern r6 = androidx.media3.extractor.text.ssa.SsaStyle.Overrides.ColorUtils     // Catch: java.lang.RuntimeException -> La
                java.util.regex.Matcher r5 = r6.matcher(r5)     // Catch: java.lang.RuntimeException -> La
                boolean r6 = r5.find()     // Catch: java.lang.RuntimeException -> La
                if (r6 == 0) goto La3
                java.lang.String r4 = r5.group(r4)     // Catch: java.lang.RuntimeException -> La
                java.lang.Object r4 = androidx.media3.common.util.Assertions.FlutterError(r4)     // Catch: java.lang.RuntimeException -> La
                java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.RuntimeException -> La
                int r4 = androidx.media3.extractor.text.ssa.SsaStyle.ColorUtils(r4)     // Catch: java.lang.RuntimeException -> La
                goto La4
            La3:
                r4 = r1
            La4:
                if (r4 == r1) goto La
                r2 = r4
                goto La
            La9:
                androidx.media3.extractor.text.ssa.SsaStyle$Overrides r12 = new androidx.media3.extractor.text.ssa.SsaStyle$Overrides
                r12.<init>(r2, r3)
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.ssa.SsaStyle.Overrides.IsEnabledMessageCompanion(java.lang.String):androidx.media3.extractor.text.ssa.SsaStyle$Overrides");
        }

        public static String ColorUtilsCompanion(String str) {
            return ColorUtilsCompanion.matcher(str).replaceAll("");
        }
    }
}
