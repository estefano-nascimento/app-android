package com.tencent.cloud.ai.network.okhttp3;

import com.fasterxml.jackson.core.JsonPointer;
import com.google.common.base.Ascii;
import com.tencent.youtu.sdkkitframework.common.WeJson;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes10.dex */
public final class p {
    public static final char[] ColorUtils = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String ColorUtilsCompanion;
    public final String FlutterError;
    public final String IsEnabledMessage;
    public final String IsEnabledMessageCompanion;

    @Nullable
    public final List<String> Messages_gKt;
    public final String ToggleMessageCompanion;

    @Nullable
    public final String WakelockPlusApi;
    public final int WakelockPlusApiCompanion;

    public p(a aVar) {
        this.FlutterError = aVar.ColorUtils;
        String str = aVar.ColorUtilsCompanion;
        this.IsEnabledMessage = ColorUtils(str, 0, str.length(), false);
        String str2 = aVar.FlutterError;
        this.IsEnabledMessageCompanion = ColorUtils(str2, 0, str2.length(), false);
        this.ColorUtilsCompanion = aVar.IsEnabledMessageCompanion;
        int i = aVar.IsEnabledMessage;
        if (i == -1) {
            String str3 = aVar.ColorUtils;
            i = str3.equals("http") ? 80 : str3.equals("https") ? 443 : -1;
        }
        this.WakelockPlusApiCompanion = i;
        FlutterError(aVar.WakelockPlusApi, false);
        List<String> list = aVar.ToggleMessage;
        this.Messages_gKt = list != null ? FlutterError(list, true) : null;
        String str4 = aVar.Messages_gKt;
        this.WakelockPlusApi = str4 != null ? ColorUtils(str4, 0, str4.length(), false) : null;
        this.ToggleMessageCompanion = aVar.toString();
    }

    public final List<String> ColorUtils() {
        int iIndexOf = this.ToggleMessageCompanion.indexOf(47, this.FlutterError.length() + 3);
        String str = this.ToggleMessageCompanion;
        int iColorUtils = com.tencent.cloud.ai.network.okhttp3.internal.c.ColorUtils(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iColorUtils) {
            int i = iIndexOf + 1;
            int iIsEnabledMessage = com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessage(this.ToggleMessageCompanion, i, iColorUtils, JsonPointer.SEPARATOR);
            arrayList.add(this.ToggleMessageCompanion.substring(i, iIsEnabledMessage));
            iIndexOf = iIsEnabledMessage;
        }
        return arrayList;
    }

    public final String ColorUtilsCompanion() {
        int iIndexOf = this.ToggleMessageCompanion.indexOf(47, this.FlutterError.length() + 3);
        String str = this.ToggleMessageCompanion;
        return this.ToggleMessageCompanion.substring(iIndexOf, com.tencent.cloud.ai.network.okhttp3.internal.c.ColorUtils(str, iIndexOf, str.length(), "?#"));
    }

    public final String FlutterError() {
        if (this.IsEnabledMessage.isEmpty()) {
            return "";
        }
        int length = this.FlutterError.length() + 3;
        String str = this.ToggleMessageCompanion;
        return this.ToggleMessageCompanion.substring(length, com.tencent.cloud.ai.network.okhttp3.internal.c.ColorUtils(str, length, str.length(), ":@"));
    }

    public final String IsEnabledMessage() {
        if (this.IsEnabledMessageCompanion.isEmpty()) {
            return "";
        }
        int iIndexOf = this.ToggleMessageCompanion.indexOf(58, this.FlutterError.length() + 3);
        return this.ToggleMessageCompanion.substring(iIndexOf + 1, this.ToggleMessageCompanion.indexOf(64));
    }

    public final String ToggleMessage() {
        a aVarFlutterError;
        try {
            aVarFlutterError = new a().FlutterError(this, "/...");
        } catch (IllegalArgumentException unused) {
            aVarFlutterError = null;
        }
        aVarFlutterError.ColorUtilsCompanion = ColorUtilsCompanion("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
        aVarFlutterError.FlutterError = ColorUtilsCompanion("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
        return aVarFlutterError.ColorUtilsCompanion().ToggleMessageCompanion;
    }

    public final URI WakelockPlusApiCompanion() {
        a aVar = new a();
        aVar.ColorUtils = this.FlutterError;
        aVar.ColorUtilsCompanion = FlutterError();
        aVar.FlutterError = IsEnabledMessage();
        aVar.IsEnabledMessageCompanion = this.ColorUtilsCompanion;
        int i = this.WakelockPlusApiCompanion;
        String str = this.FlutterError;
        aVar.IsEnabledMessage = i != (str.equals("http") ? 80 : str.equals("https") ? 443 : -1) ? this.WakelockPlusApiCompanion : -1;
        aVar.WakelockPlusApi.clear();
        aVar.WakelockPlusApi.addAll(ColorUtils());
        aVar.IsEnabledMessageCompanion(IsEnabledMessageCompanion());
        aVar.Messages_gKt = this.WakelockPlusApi == null ? null : this.ToggleMessageCompanion.substring(this.ToggleMessageCompanion.indexOf(35) + 1);
        int size = aVar.WakelockPlusApi.size();
        for (int i2 = 0; i2 < size; i2++) {
            String str2 = aVar.WakelockPlusApi.get(i2);
            aVar.WakelockPlusApi.set(i2, ColorUtilsCompanion(str2, 0, str2.length(), WeJson.EMPTY_ARR, true, true, false, true));
        }
        List<String> list = aVar.ToggleMessage;
        if (list != null) {
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                String str3 = aVar.ToggleMessage.get(i3);
                if (str3 != null) {
                    aVar.ToggleMessage.set(i3, ColorUtilsCompanion(str3, 0, str3.length(), "\\^`{|}", true, true, true, true));
                }
            }
        }
        String str4 = aVar.Messages_gKt;
        if (str4 != null) {
            aVar.Messages_gKt = ColorUtilsCompanion(str4, 0, str4.length(), " \"#<>\\^`{|}", true, true, false, false);
        }
        String string = aVar.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                return URI.create(string.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof p) && ((p) obj).ToggleMessageCompanion.equals(this.ToggleMessageCompanion);
    }

    public final int hashCode() {
        return this.ToggleMessageCompanion.hashCode();
    }

    @Nullable
    public final String IsEnabledMessageCompanion() {
        if (this.Messages_gKt == null) {
            return null;
        }
        int iIndexOf = this.ToggleMessageCompanion.indexOf(63) + 1;
        String str = this.ToggleMessageCompanion;
        return this.ToggleMessageCompanion.substring(iIndexOf, com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessage(str, iIndexOf, str.length(), '#'));
    }

    public static final class a {

        @Nullable
        public String ColorUtils;
        public String ColorUtilsCompanion = "";
        public String FlutterError = "";
        public int IsEnabledMessage = -1;

        @Nullable
        public String IsEnabledMessageCompanion;

        @Nullable
        public String Messages_gKt;

        @Nullable
        public List<String> ToggleMessage;
        public final List<String> WakelockPlusApi;

        public a() {
            ArrayList arrayList = new ArrayList();
            this.WakelockPlusApi = arrayList;
            arrayList.add("");
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.ColorUtils;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (!this.ColorUtilsCompanion.isEmpty() || !this.FlutterError.isEmpty()) {
                sb.append(this.ColorUtilsCompanion);
                if (!this.FlutterError.isEmpty()) {
                    sb.append(':');
                    sb.append(this.FlutterError);
                }
                sb.append('@');
            }
            String str2 = this.IsEnabledMessageCompanion;
            if (str2 != null) {
                if (str2.indexOf(58) != -1) {
                    sb.append('[');
                    sb.append(this.IsEnabledMessageCompanion);
                    sb.append(']');
                } else {
                    sb.append(this.IsEnabledMessageCompanion);
                }
            }
            int iFlutterError = this.IsEnabledMessage;
            if (iFlutterError != -1 || this.ColorUtils != null) {
                if (iFlutterError == -1) {
                    iFlutterError = p.FlutterError(this.ColorUtils);
                }
                String str3 = this.ColorUtils;
                if (str3 == null || iFlutterError != p.FlutterError(str3)) {
                    sb.append(':');
                    sb.append(iFlutterError);
                }
            }
            List<String> list = this.WakelockPlusApi;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                sb.append(JsonPointer.SEPARATOR);
                sb.append(list.get(i));
            }
            if (this.ToggleMessage != null) {
                sb.append('?');
                p.IsEnabledMessageCompanion(sb, this.ToggleMessage);
            }
            if (this.Messages_gKt != null) {
                sb.append('#');
                sb.append(this.Messages_gKt);
            }
            return sb.toString();
        }

        public final p ColorUtilsCompanion() {
            if (this.ColorUtils == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.IsEnabledMessageCompanion != null) {
                return new p(this);
            }
            throw new IllegalStateException("host == null");
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x005f A[EDGE_INSN: B:177:0x005f->B:30:0x005f BREAK  A[LOOP:0: B:10:0x0035->B:29:0x005c]] */
        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.tencent.cloud.ai.network.okhttp3.p.a FlutterError(@javax.annotation.Nullable com.tencent.cloud.ai.network.okhttp3.p r24, java.lang.String r25) {
            /*
                Method dump skipped, instruction units count: 902
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okhttp3.p.a.FlutterError(com.tencent.cloud.ai.network.okhttp3.p, java.lang.String):com.tencent.cloud.ai.network.okhttp3.p$a");
        }

        @Nullable
        public static String IsEnabledMessage(String str, int i, int i2) {
            return com.tencent.cloud.ai.network.okhttp3.internal.c.ColorUtilsCompanion(p.ColorUtils(str, 0, i2, false));
        }

        public final a IsEnabledMessageCompanion(@Nullable String str) {
            this.ToggleMessage = str != null ? p.IsEnabledMessageCompanion(p.ColorUtilsCompanion(str, 0, str.length(), " \"'<>#", true, false, true, true)) : null;
            return this;
        }
    }

    public static List<String> IsEnabledMessageCompanion(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iIndexOf = str.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i);
            if (iIndexOf2 != -1 && iIndexOf2 <= iIndexOf) {
                arrayList.add(str.substring(i, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            } else {
                arrayList.add(str.substring(i, iIndexOf));
                arrayList.add(null);
            }
            i = iIndexOf + 1;
        }
        return arrayList;
    }

    public static int FlutterError(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    public static void IsEnabledMessageCompanion(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append(Typography.amp);
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    private static List<String> FlutterError(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? ColorUtils(str, 0, str.length(), z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String ColorUtils(java.lang.String r8, int r9, int r10, boolean r11) {
        /*
            r0 = r9
        L1:
            if (r0 >= r10) goto L5f
            char r1 = r8.charAt(r0)
            r2 = 43
            r3 = 37
            if (r1 == r3) goto L14
            if (r1 != r2) goto L11
            if (r11 != 0) goto L14
        L11:
            int r0 = r0 + 1
            goto L1
        L14:
            com.tencent.cloud.ai.network.okio.e r1 = new com.tencent.cloud.ai.network.okio.e
            r1.<init>()
            r1.ColorUtils(r8, r9, r0)
        L1c:
            if (r0 >= r10) goto L5a
            int r9 = r8.codePointAt(r0)
            if (r9 != r3) goto L47
            int r4 = r0 + 2
            if (r4 >= r10) goto L47
            int r5 = r0 + 1
            char r5 = r8.charAt(r5)
            int r5 = com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessage(r5)
            char r6 = r8.charAt(r4)
            int r6 = com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessage(r6)
            r7 = -1
            if (r5 == r7) goto L51
            if (r6 == r7) goto L51
            int r0 = r5 << 4
            int r0 = r0 + r6
            r1.IsEnabledMessage(r0)
            r0 = r4
            goto L54
        L47:
            if (r9 != r2) goto L51
            if (r11 == 0) goto L51
            r4 = 32
            r1.IsEnabledMessage(r4)
            goto L54
        L51:
            r1.WakelockPlusApiCompanion(r9)
        L54:
            int r9 = java.lang.Character.charCount(r9)
            int r0 = r0 + r9
            goto L1c
        L5a:
            java.lang.String r8 = r1.WakelockPlusApiCodec()
            return r8
        L5f:
            java.lang.String r8 = r8.substring(r9, r10)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okhttp3.p.ColorUtils(java.lang.String, int, int, boolean):java.lang.String");
    }

    private static boolean FlutterError(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessage(str.charAt(i + 1)) != -1 && com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessage(str.charAt(i3)) != -1;
    }

    public static String ColorUtilsCompanion(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt != 127 && ((iCodePointAt < 128 || !z4) && str2.indexOf(iCodePointAt) == -1 && ((iCodePointAt != 37 || (z && (!z2 || FlutterError(str, iCharCount, i2)))) && (iCodePointAt != 43 || !z3)))) {
                iCharCount += Character.charCount(iCodePointAt);
            } else {
                com.tencent.cloud.ai.network.okio.e eVar = new com.tencent.cloud.ai.network.okio.e();
                eVar.ColorUtils(str, i, iCharCount);
                com.tencent.cloud.ai.network.okio.e eVar2 = null;
                while (iCharCount < i2) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 != 43 || !z3) {
                            if (iCodePointAt2 >= 32 && iCodePointAt2 != 127 && ((iCodePointAt2 < 128 || !z4) && str2.indexOf(iCodePointAt2) == -1 && (iCodePointAt2 != 37 || (z && (!z2 || FlutterError(str, iCharCount, i2)))))) {
                                eVar.WakelockPlusApiCompanion(iCodePointAt2);
                            } else {
                                if (eVar2 == null) {
                                    eVar2 = new com.tencent.cloud.ai.network.okio.e();
                                }
                                eVar2.WakelockPlusApiCompanion(iCodePointAt2);
                                while (eVar2.IsEnabledMessage != 0) {
                                    byte bWakelockPlusApiCompanioncodec2 = eVar2.WakelockPlusApiCompanioncodec2();
                                    eVar.IsEnabledMessage(37);
                                    char[] cArr = ColorUtils;
                                    eVar.IsEnabledMessage((int) cArr[((bWakelockPlusApiCompanioncodec2 & 255) >> 4) & 15]);
                                    eVar.IsEnabledMessage((int) cArr[bWakelockPlusApiCompanioncodec2 & Ascii.SI]);
                                }
                            }
                        } else {
                            String str3 = z ? "+" : "%2B";
                            eVar.ColorUtils(str3, 0, str3.length());
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                }
                return eVar.WakelockPlusApiCodec();
            }
        }
        return str.substring(i, i2);
    }

    public final String toString() {
        return this.ToggleMessageCompanion;
    }
}
