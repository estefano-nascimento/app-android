package androidx.media3.extractor.text.ttml;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.XmlPullParserUtil;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.LegacySubtitleUtil;
import androidx.media3.extractor.text.SubtitleParser;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes6.dex */
public final class TtmlParser implements SubtitleParser {
    private final XmlPullParserFactory WakelockPlusApiCompanion;
    private static final Pattern IsEnabledMessageCompanion = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    private static final Pattern ToggleMessage = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    private static final Pattern WakelockPlusApi = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    static final Pattern ColorUtils = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    static final Pattern IsEnabledMessage = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
    private static final Pattern Messages_gKt = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");
    private static final Pattern FlutterError = Pattern.compile("^(\\d+) (\\d+)$");
    private static final FrameAndTickRate ColorUtilsCompanion = new FrameAndTickRate(30.0f, 1, 1);

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final int IsEnabledMessageCompanion() {
        return 1;
    }

    public TtmlParser() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.WakelockPlusApiCompanion = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final void IsEnabledMessage(byte[] bArr, int i, int i2, SubtitleParser.OutputOptions outputOptions, Consumer<CuesWithTiming> consumer) {
        LegacySubtitleUtil.IsEnabledMessage(FlutterError(bArr, i, i2), outputOptions, consumer);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0364 A[Catch: SubtitleDecoderException -> 0x0377, IOException -> 0x040d, XmlPullParserException -> 0x0416, TryCatch #4 {SubtitleDecoderException -> 0x0377, blocks: (B:196:0x035f, B:198:0x0364, B:200:0x0368, B:201:0x036f), top: B:250:0x035f }] */
    @Override // androidx.media3.extractor.text.SubtitleParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.media3.extractor.text.Subtitle FlutterError(byte[] r39, int r40, int r41) {
        /*
            Method dump skipped, instruction units count: 1082
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.ttml.TtmlParser.FlutterError(byte[], int, int):androidx.media3.extractor.text.Subtitle");
    }

    private static int IsEnabledMessage(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return 15;
        }
        Matcher matcher = FlutterError.matcher(attributeValue);
        if (!matcher.matches()) {
            StringBuilder sb = new StringBuilder("Ignoring malformed cell resolution: ");
            sb.append(attributeValue);
            Log.ColorUtils("TtmlParser", sb.toString());
            return 15;
        }
        try {
            int i = Integer.parseInt((String) Assertions.FlutterError(matcher.group(1)));
            int i2 = Integer.parseInt((String) Assertions.FlutterError(matcher.group(2)));
            boolean z = (i == 0 || i2 == 0) ? false : true;
            StringBuilder sb2 = new StringBuilder("Invalid cell resolution ");
            sb2.append(i);
            sb2.append(" ");
            sb2.append(i2);
            Assertions.FlutterError(z, sb2.toString());
            return i2;
        } catch (NumberFormatException unused) {
            StringBuilder sb3 = new StringBuilder("Ignoring malformed cell resolution: ");
            sb3.append(attributeValue);
            Log.ColorUtils("TtmlParser", sb3.toString());
            return 15;
        }
    }

    private static TtsExtent IsEnabledMessageCompanion(XmlPullParser xmlPullParser) {
        String strColorUtilsCompanion = XmlPullParserUtil.ColorUtilsCompanion(xmlPullParser, com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode.ATTR_TTS_EXTENT);
        if (strColorUtilsCompanion == null) {
            return null;
        }
        Matcher matcher = Messages_gKt.matcher(strColorUtilsCompanion);
        if (!matcher.matches()) {
            StringBuilder sb = new StringBuilder("Ignoring non-pixel tts extent: ");
            sb.append(strColorUtilsCompanion);
            Log.ColorUtils("TtmlParser", sb.toString());
            return null;
        }
        try {
            return new TtsExtent(Integer.parseInt((String) Assertions.FlutterError(matcher.group(1))), Integer.parseInt((String) Assertions.FlutterError(matcher.group(2))));
        } catch (NumberFormatException unused) {
            StringBuilder sb2 = new StringBuilder("Ignoring malformed tts extent: ");
            sb2.append(strColorUtilsCompanion);
            Log.ColorUtils("TtmlParser", sb2.toString());
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static androidx.media3.extractor.text.ttml.TtmlRegion FlutterError(org.xmlpull.v1.XmlPullParser r17, int r18, androidx.media3.extractor.text.ttml.TtmlParser.TtsExtent r19) {
        /*
            Method dump skipped, instruction units count: 523
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.ttml.TtmlParser.FlutterError(org.xmlpull.v1.XmlPullParser, int, androidx.media3.extractor.text.ttml.TtmlParser$TtsExtent):androidx.media3.extractor.text.ttml.TtmlRegion");
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x01e0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014f A[Catch: SubtitleDecoderException -> 0x0211, TryCatch #1 {SubtitleDecoderException -> 0x0211, blocks: (B:79:0x0140, B:80:0x0146, B:82:0x014f, B:86:0x0166, B:89:0x016e, B:108:0x01af, B:113:0x01ce, B:109:0x01b2, B:110:0x01c8, B:111:0x01c9, B:112:0x01cc, B:96:0x018c, B:99:0x0196, B:102:0x01a0, B:114:0x01e0, B:115:0x01f6, B:83:0x0156, B:85:0x0159, B:116:0x01f7, B:117:0x0210), top: B:236:0x0140 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0156 A[Catch: SubtitleDecoderException -> 0x0211, TryCatch #1 {SubtitleDecoderException -> 0x0211, blocks: (B:79:0x0140, B:80:0x0146, B:82:0x014f, B:86:0x0166, B:89:0x016e, B:108:0x01af, B:113:0x01ce, B:109:0x01b2, B:110:0x01c8, B:111:0x01c9, B:112:0x01cc, B:96:0x018c, B:99:0x0196, B:102:0x01a0, B:114:0x01e0, B:115:0x01f6, B:83:0x0156, B:85:0x0159, B:116:0x01f7, B:117:0x0210), top: B:236:0x0140 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016e A[Catch: SubtitleDecoderException -> 0x0211, TRY_ENTER, TryCatch #1 {SubtitleDecoderException -> 0x0211, blocks: (B:79:0x0140, B:80:0x0146, B:82:0x014f, B:86:0x0166, B:89:0x016e, B:108:0x01af, B:113:0x01ce, B:109:0x01b2, B:110:0x01c8, B:111:0x01c9, B:112:0x01cc, B:96:0x018c, B:99:0x0196, B:102:0x01a0, B:114:0x01e0, B:115:0x01f6, B:83:0x0156, B:85:0x0159, B:116:0x01f7, B:117:0x0210), top: B:236:0x0140 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static androidx.media3.extractor.text.ttml.TtmlStyle FlutterError(org.xmlpull.v1.XmlPullParser r14, androidx.media3.extractor.text.ttml.TtmlStyle r15) {
        /*
            Method dump skipped, instruction units count: 1110
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.ttml.TtmlParser.FlutterError(org.xmlpull.v1.XmlPullParser, androidx.media3.extractor.text.ttml.TtmlStyle):androidx.media3.extractor.text.ttml.TtmlStyle");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.text.Layout.Alignment FlutterError(java.lang.String r5) {
        /*
            java.lang.String r5 = com.google.common.base.Ascii.toLowerCase(r5)
            r5.hashCode()
            int r0 = r5.hashCode()
            r1 = 4
            r2 = 3
            r3 = 2
            r4 = 1
            switch(r0) {
                case -1364013995: goto L3b;
                case 100571: goto L31;
                case 3317767: goto L27;
                case 108511772: goto L1d;
                case 109757538: goto L13;
                default: goto L12;
            }
        L12:
            goto L45
        L13:
            java.lang.String r0 = "start"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L45
            r5 = r1
            goto L46
        L1d:
            java.lang.String r0 = "right"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L45
            r5 = r2
            goto L46
        L27:
            java.lang.String r0 = "left"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L45
            r5 = r3
            goto L46
        L31:
            java.lang.String r0 = "end"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L45
            r5 = r4
            goto L46
        L3b:
            java.lang.String r0 = "center"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L45
            r5 = 0
            goto L46
        L45:
            r5 = -1
        L46:
            if (r5 == 0) goto L58
            if (r5 == r4) goto L55
            if (r5 == r3) goto L52
            if (r5 == r2) goto L55
            if (r5 == r1) goto L52
            r5 = 0
            return r5
        L52:
            android.text.Layout$Alignment r5 = android.text.Layout.Alignment.ALIGN_NORMAL
            return r5
        L55:
            android.text.Layout$Alignment r5 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            return r5
        L58:
            android.text.Layout$Alignment r5 = android.text.Layout.Alignment.ALIGN_CENTER
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.ttml.TtmlParser.FlutterError(java.lang.String):android.text.Layout$Alignment");
    }

    private static float ColorUtils(String str) {
        Matcher matcher = ColorUtils.matcher(str);
        if (!matcher.matches()) {
            StringBuilder sb = new StringBuilder("Invalid value for shear: ");
            sb.append(str);
            Log.ColorUtils("TtmlParser", sb.toString());
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) Assertions.FlutterError(matcher.group(1)))));
        } catch (NumberFormatException e) {
            StringBuilder sb2 = new StringBuilder("Failed to parse shear: ");
            sb2.append(str);
            Log.IsEnabledMessage("TtmlParser", sb2.toString(), e);
            return Float.MAX_VALUE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static long IsEnabledMessage(java.lang.String r18, androidx.media3.extractor.text.ttml.TtmlParser.FrameAndTickRate r19) throws androidx.media3.extractor.text.SubtitleDecoderException {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.ttml.TtmlParser.IsEnabledMessage(java.lang.String, androidx.media3.extractor.text.ttml.TtmlParser$FrameAndTickRate):long");
    }

    static final class FrameAndTickRate {
        final int ColorUtilsCompanion;
        final float FlutterError;
        final int IsEnabledMessage;

        FrameAndTickRate(float f, int i, int i2) {
            this.FlutterError = f;
            this.IsEnabledMessage = i;
            this.ColorUtilsCompanion = i2;
        }
    }

    static final class TtsExtent {
        final int ColorUtils;
        final int ColorUtilsCompanion;

        TtsExtent(int i, int i2) {
            this.ColorUtils = i;
            this.ColorUtilsCompanion = i2;
        }
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final /* synthetic */ void ColorUtils() {
        SubtitleParser.CC.IsEnabledMessageCompanion();
    }
}
