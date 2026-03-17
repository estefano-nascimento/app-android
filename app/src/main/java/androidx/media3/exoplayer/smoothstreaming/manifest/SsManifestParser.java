package androidx.media3.exoplayer.smoothstreaming.manifest;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.smoothstreaming.manifest.SsManifest;
import androidx.media3.exoplayer.upstream.ParsingLoadable;
import androidx.media3.extractor.mp4.PsshAtomUtil;
import androidx.media3.extractor.mp4.TrackEncryptionBox;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.appsamurai.storyly.util.ui.blur.c;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes6.dex */
public class SsManifestParser implements ParsingLoadable.Parser<SsManifest> {
    private final XmlPullParserFactory ColorUtils;

    public SsManifestParser() {
        try {
            this.ColorUtils = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // androidx.media3.exoplayer.upstream.ParsingLoadable.Parser
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public SsManifest IsEnabledMessageCompanion(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.ColorUtils.newPullParser();
            xmlPullParserNewPullParser.setInput(inputStream, null);
            return (SsManifest) new SmoothStreamingMediaParser(uri.toString()).ColorUtils(xmlPullParserNewPullParser);
        } catch (XmlPullParserException e) {
            throw ParserException.FlutterError(null, e);
        }
    }

    public static class MissingFieldException extends ParserException {
        public MissingFieldException(String str) {
            StringBuilder sb = new StringBuilder("Missing required field: ");
            sb.append(str);
            super(sb.toString(), null, true, 4);
        }
    }

    static abstract class ElementParser {
        private final List<Pair<String, Object>> ColorUtils = new LinkedList();
        private final String ColorUtilsCompanion;
        private final String FlutterError;
        private final ElementParser IsEnabledMessage;

        protected void ColorUtilsCompanion(XmlPullParser xmlPullParser) {
        }

        protected boolean FlutterError(String str) {
            return false;
        }

        protected void IsEnabledMessage(XmlPullParser xmlPullParser) throws ParserException {
        }

        protected abstract Object IsEnabledMessageCompanion();

        protected void IsEnabledMessageCompanion(Object obj) {
        }

        protected void IsEnabledMessageCompanion(XmlPullParser xmlPullParser) {
        }

        public ElementParser(ElementParser elementParser, String str, String str2) {
            this.IsEnabledMessage = elementParser;
            this.ColorUtilsCompanion = str;
            this.FlutterError = str2;
        }

        public final Object ColorUtils(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
            boolean z = false;
            int i = 0;
            while (true) {
                int eventType = xmlPullParser.getEventType();
                ElementParser streamIndexParser = null;
                if (eventType == 1) {
                    return null;
                }
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (this.FlutterError.equals(name)) {
                        IsEnabledMessage(xmlPullParser);
                        z = true;
                    } else if (z) {
                        if (i > 0) {
                            i++;
                        } else if (FlutterError(name)) {
                            IsEnabledMessage(xmlPullParser);
                        } else {
                            String str = this.ColorUtilsCompanion;
                            if ("QualityLevel".equals(name)) {
                                streamIndexParser = new QualityLevelParser(this, str);
                            } else if ("Protection".equals(name)) {
                                streamIndexParser = new ProtectionParser(this, str);
                            } else if ("StreamIndex".equals(name)) {
                                streamIndexParser = new StreamIndexParser(this, str);
                            }
                            if (streamIndexParser == null) {
                                i = 1;
                            } else {
                                IsEnabledMessageCompanion(streamIndexParser.ColorUtils(xmlPullParser));
                            }
                        }
                    }
                } else if (eventType != 3) {
                    if (eventType == 4 && z && i == 0) {
                        IsEnabledMessageCompanion(xmlPullParser);
                    }
                } else if (!z) {
                    continue;
                } else if (i > 0) {
                    i--;
                } else {
                    String name2 = xmlPullParser.getName();
                    ColorUtilsCompanion(xmlPullParser);
                    if (!FlutterError(name2)) {
                        return IsEnabledMessageCompanion();
                    }
                }
                xmlPullParser.next();
            }
        }

        protected final void FlutterError(String str, Object obj) {
            this.ColorUtils.add(Pair.create(str, obj));
        }

        protected final Object ColorUtilsCompanion(String str) {
            for (int i = 0; i < this.ColorUtils.size(); i++) {
                Pair<String, Object> pair = this.ColorUtils.get(i);
                if (((String) pair.first).equals(str)) {
                    return pair.second;
                }
            }
            ElementParser elementParser = this.IsEnabledMessage;
            if (elementParser == null) {
                return null;
            }
            return elementParser.ColorUtilsCompanion(str);
        }

        protected static int FlutterError(XmlPullParser xmlPullParser, String str) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                return -1;
            }
            try {
                return Integer.parseInt(attributeValue);
            } catch (NumberFormatException e) {
                throw ParserException.FlutterError(null, e);
            }
        }

        protected static int ColorUtils(XmlPullParser xmlPullParser, String str) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                try {
                    return Integer.parseInt(attributeValue);
                } catch (NumberFormatException e) {
                    throw ParserException.FlutterError(null, e);
                }
            }
            throw new MissingFieldException(str);
        }

        protected static long IsEnabledMessageCompanion(XmlPullParser xmlPullParser, String str, long j) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue == null) {
                return j;
            }
            try {
                return Long.parseLong(attributeValue);
            } catch (NumberFormatException e) {
                throw ParserException.FlutterError(null, e);
            }
        }

        protected static long IsEnabledMessageCompanion(XmlPullParser xmlPullParser, String str) throws ParserException {
            String attributeValue = xmlPullParser.getAttributeValue(null, str);
            if (attributeValue != null) {
                try {
                    return Long.parseLong(attributeValue);
                } catch (NumberFormatException e) {
                    throw ParserException.FlutterError(null, e);
                }
            }
            throw new MissingFieldException(str);
        }
    }

    static class SmoothStreamingMediaParser extends ElementParser {
        private int ColorUtils;
        private boolean ColorUtilsCompanion;
        private int FlutterError;
        private long IsEnabledMessage;
        private long IsEnabledMessageCompanion;
        private SsManifest.ProtectionElement Messages_gKt;
        private long ToggleMessageCompanion;
        private int WakelockPlusApi;
        private final List<SsManifest.StreamElement> WakelockPlusApiCompanion;

        public SmoothStreamingMediaParser(String str) {
            super(null, str, "SmoothStreamingMedia");
            this.ColorUtils = -1;
            this.Messages_gKt = null;
            this.WakelockPlusApiCompanion = new LinkedList();
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.ElementParser
        public final void IsEnabledMessage(XmlPullParser xmlPullParser) throws ParserException {
            this.FlutterError = ColorUtils(xmlPullParser, "MajorVersion");
            this.WakelockPlusApi = ColorUtils(xmlPullParser, "MinorVersion");
            this.ToggleMessageCompanion = IsEnabledMessageCompanion(xmlPullParser, "TimeScale", 10000000L);
            this.IsEnabledMessageCompanion = IsEnabledMessageCompanion(xmlPullParser, "Duration");
            this.IsEnabledMessage = IsEnabledMessageCompanion(xmlPullParser, "DVRWindowLength", 0L);
            this.ColorUtils = FlutterError(xmlPullParser, "LookaheadCount");
            String attributeValue = xmlPullParser.getAttributeValue(null, "IsLive");
            this.ColorUtilsCompanion = attributeValue != null ? Boolean.parseBoolean(attributeValue) : false;
            FlutterError("TimeScale", Long.valueOf(this.ToggleMessageCompanion));
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.ElementParser
        public final void IsEnabledMessageCompanion(Object obj) {
            if (obj instanceof SsManifest.StreamElement) {
                this.WakelockPlusApiCompanion.add((SsManifest.StreamElement) obj);
            } else if (obj instanceof SsManifest.ProtectionElement) {
                Assertions.FlutterError(this.Messages_gKt == null);
                this.Messages_gKt = (SsManifest.ProtectionElement) obj;
            }
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.ElementParser
        public final Object IsEnabledMessageCompanion() {
            int size = this.WakelockPlusApiCompanion.size();
            SsManifest.StreamElement[] streamElementArr = new SsManifest.StreamElement[size];
            this.WakelockPlusApiCompanion.toArray(streamElementArr);
            if (this.Messages_gKt != null) {
                DrmInitData drmInitData = new DrmInitData(new DrmInitData.SchemeData(this.Messages_gKt.ColorUtilsCompanion, MimeTypes.VIDEO_MP4, this.Messages_gKt.IsEnabledMessage));
                for (int i = 0; i < size; i++) {
                    SsManifest.StreamElement streamElement = streamElementArr[i];
                    int i2 = streamElement.ArtificialStackFrames;
                    if (i2 == 2 || i2 == 1) {
                        Format[] formatArr = streamElement.ColorUtilsCompanion;
                        for (int i3 = 0; i3 < formatArr.length; i3++) {
                            Format.Builder builder = new Format.Builder(formatArr[i3], (byte) 0);
                            builder.Messages_gKt = drmInitData;
                            formatArr[i3] = new Format(builder, (byte) 0);
                        }
                    }
                }
            }
            return new SsManifest(this.FlutterError, this.WakelockPlusApi, this.ToggleMessageCompanion, this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.ColorUtils, this.ColorUtilsCompanion, this.Messages_gKt, streamElementArr);
        }
    }

    static class ProtectionParser extends ElementParser {
        private UUID ColorUtils;
        private byte[] IsEnabledMessage;
        private boolean IsEnabledMessageCompanion;

        public ProtectionParser(ElementParser elementParser, String str) {
            super(elementParser, str, "Protection");
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.ElementParser
        public final boolean FlutterError(String str) {
            return "ProtectionHeader".equals(str);
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.ElementParser
        public final void IsEnabledMessage(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.IsEnabledMessageCompanion = true;
                String attributeValue = xmlPullParser.getAttributeValue(null, "SystemID");
                if (attributeValue.charAt(0) == '{' && attributeValue.charAt(attributeValue.length() - 1) == '}') {
                    attributeValue = attributeValue.substring(1, attributeValue.length() - 1);
                }
                this.ColorUtils = UUID.fromString(attributeValue);
            }
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.ElementParser
        public final void IsEnabledMessageCompanion(XmlPullParser xmlPullParser) {
            if (this.IsEnabledMessageCompanion) {
                this.IsEnabledMessage = Base64.decode(xmlPullParser.getText(), 0);
            }
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.ElementParser
        public final void ColorUtilsCompanion(XmlPullParser xmlPullParser) {
            if ("ProtectionHeader".equals(xmlPullParser.getName())) {
                this.IsEnabledMessageCompanion = false;
            }
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.ElementParser
        public final Object IsEnabledMessageCompanion() {
            UUID uuid = this.ColorUtils;
            return new SsManifest.ProtectionElement(uuid, PsshAtomUtil.IsEnabledMessageCompanion(uuid, this.IsEnabledMessage), new TrackEncryptionBox[]{new TrackEncryptionBox(true, null, 8, IsEnabledMessageCompanion(this.IsEnabledMessage), 0, 0, null)});
        }

        private static byte[] IsEnabledMessageCompanion(byte[] bArr) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < bArr.length; i += 2) {
                sb.append((char) bArr[i]);
            }
            String string = sb.toString();
            byte[] bArrDecode = Base64.decode(string.substring(string.indexOf("<KID>") + 5, string.indexOf("</KID>")), 0);
            byte b = bArrDecode[0];
            bArrDecode[0] = bArrDecode[3];
            bArrDecode[3] = b;
            byte b2 = bArrDecode[1];
            bArrDecode[1] = bArrDecode[2];
            bArrDecode[2] = b2;
            byte b3 = bArrDecode[4];
            bArrDecode[4] = bArrDecode[5];
            bArrDecode[5] = b3;
            byte b4 = bArrDecode[6];
            bArrDecode[6] = bArrDecode[7];
            bArrDecode[7] = b4;
            return bArrDecode;
        }
    }

    static class StreamIndexParser extends ElementParser {
        private long ArtificialStackFrames;
        private final List<Format> ColorUtils;
        private final String ColorUtilsCompanion;
        private int FlutterError;
        private int IsEnabledMessage;
        private String IsEnabledMessageCompanion;
        private ArrayList<Long> Messages_gKt;
        private int ToggleMessage;
        private String ToggleMessageCompanion;
        private long WakelockPlusApi;
        private int WakelockPlusApiCodec;
        private int WakelockPlusApiCompanion;
        private String WakelockPlusApiCompanionExternalSyntheticLambda1;
        private String WakelockPlusApiCompanioncodec2;

        public StreamIndexParser(ElementParser elementParser, String str) {
            super(elementParser, str, "StreamIndex");
            this.ColorUtilsCompanion = str;
            this.ColorUtils = new LinkedList();
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.ElementParser
        public final boolean FlutterError(String str) {
            return c.c.equals(str);
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.ElementParser
        public final void IsEnabledMessage(XmlPullParser xmlPullParser) throws ParserException {
            int i = 1;
            if (c.c.equals(xmlPullParser.getName())) {
                int size = this.Messages_gKt.size();
                long jIsEnabledMessageCompanion = IsEnabledMessageCompanion(xmlPullParser, "t", C.TIME_UNSET);
                if (jIsEnabledMessageCompanion == C.TIME_UNSET) {
                    if (size == 0) {
                        jIsEnabledMessageCompanion = 0;
                    } else if (this.WakelockPlusApi != -1) {
                        jIsEnabledMessageCompanion = this.WakelockPlusApi + this.Messages_gKt.get(size - 1).longValue();
                    } else {
                        throw ParserException.FlutterError("Unable to infer start time", null);
                    }
                }
                this.Messages_gKt.add(Long.valueOf(jIsEnabledMessageCompanion));
                this.WakelockPlusApi = IsEnabledMessageCompanion(xmlPullParser, "d", C.TIME_UNSET);
                long jIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(xmlPullParser, "r", 1L);
                if (jIsEnabledMessageCompanion2 > 1 && this.WakelockPlusApi == C.TIME_UNSET) {
                    throw ParserException.FlutterError("Repeated chunk with unspecified duration", null);
                }
                while (true) {
                    long j = i;
                    if (j >= jIsEnabledMessageCompanion2) {
                        return;
                    }
                    this.Messages_gKt.add(Long.valueOf((this.WakelockPlusApi * j) + jIsEnabledMessageCompanion));
                    i++;
                }
            } else {
                String attributeValue = xmlPullParser.getAttributeValue(null, "Type");
                if (attributeValue != null) {
                    if (!MimeTypes.BASE_TYPE_AUDIO.equalsIgnoreCase(attributeValue)) {
                        if (MimeTypes.BASE_TYPE_VIDEO.equalsIgnoreCase(attributeValue)) {
                            i = 2;
                        } else {
                            if (!"text".equalsIgnoreCase(attributeValue)) {
                                StringBuilder sb = new StringBuilder("Invalid key value[");
                                sb.append(attributeValue);
                                sb.append("]");
                                throw ParserException.FlutterError(sb.toString(), null);
                            }
                            i = 3;
                        }
                    }
                    this.WakelockPlusApiCodec = i;
                    FlutterError("Type", Integer.valueOf(i));
                    if (this.WakelockPlusApiCodec != 3) {
                        this.WakelockPlusApiCompanioncodec2 = xmlPullParser.getAttributeValue(null, "Subtype");
                    } else {
                        String attributeValue2 = xmlPullParser.getAttributeValue(null, "Subtype");
                        if (attributeValue2 != null) {
                            this.WakelockPlusApiCompanioncodec2 = attributeValue2;
                        } else {
                            throw new MissingFieldException("Subtype");
                        }
                    }
                    FlutterError("Subtype", this.WakelockPlusApiCompanioncodec2);
                    String attributeValue3 = xmlPullParser.getAttributeValue(null, "Name");
                    this.ToggleMessageCompanion = attributeValue3;
                    FlutterError("Name", attributeValue3);
                    String attributeValue4 = xmlPullParser.getAttributeValue(null, "Url");
                    if (attributeValue4 != null) {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = attributeValue4;
                        this.WakelockPlusApiCompanion = FlutterError(xmlPullParser, "MaxWidth");
                        this.ToggleMessage = FlutterError(xmlPullParser, "MaxHeight");
                        this.FlutterError = FlutterError(xmlPullParser, "DisplayWidth");
                        this.IsEnabledMessage = FlutterError(xmlPullParser, "DisplayHeight");
                        String attributeValue5 = xmlPullParser.getAttributeValue(null, "Language");
                        this.IsEnabledMessageCompanion = attributeValue5;
                        FlutterError("Language", attributeValue5);
                        long jFlutterError = FlutterError(xmlPullParser, "TimeScale");
                        this.ArtificialStackFrames = jFlutterError;
                        if (jFlutterError == -1) {
                            this.ArtificialStackFrames = ((Long) ColorUtilsCompanion("TimeScale")).longValue();
                        }
                        this.Messages_gKt = new ArrayList<>();
                        return;
                    }
                    throw new MissingFieldException("Url");
                }
                throw new MissingFieldException("Type");
            }
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.ElementParser
        public final void IsEnabledMessageCompanion(Object obj) {
            if (obj instanceof Format) {
                this.ColorUtils.add((Format) obj);
            }
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.ElementParser
        public final Object IsEnabledMessageCompanion() {
            Format[] formatArr = new Format[this.ColorUtils.size()];
            this.ColorUtils.toArray(formatArr);
            return new SsManifest.StreamElement(this.ColorUtilsCompanion, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.WakelockPlusApiCodec, this.WakelockPlusApiCompanioncodec2, this.ArtificialStackFrames, this.ToggleMessageCompanion, this.WakelockPlusApiCompanion, this.ToggleMessage, this.FlutterError, this.IsEnabledMessage, this.IsEnabledMessageCompanion, formatArr, this.Messages_gKt, this.WakelockPlusApi);
        }
    }

    static class QualityLevelParser extends ElementParser {
        private Format ColorUtils;

        public QualityLevelParser(ElementParser elementParser, String str) {
            super(elementParser, str, "QualityLevel");
        }

        /* JADX WARN: Removed duplicated region for block: B:75:0x015e  */
        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.ElementParser
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void IsEnabledMessage(org.xmlpull.v1.XmlPullParser r10) throws androidx.media3.common.ParserException {
            /*
                Method dump skipped, instruction units count: 422
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.QualityLevelParser.IsEnabledMessage(org.xmlpull.v1.XmlPullParser):void");
        }

        private static List<byte[]> ColorUtils(String str) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                byte[] bArrColorUtilsCompanion = Util.ColorUtilsCompanion(str);
                byte[][] bArrColorUtilsCompanion2 = CodecSpecificDataUtil.ColorUtilsCompanion(bArrColorUtilsCompanion);
                if (bArrColorUtilsCompanion2 == null) {
                    arrayList.add(bArrColorUtilsCompanion);
                } else {
                    Collections.addAll(arrayList, bArrColorUtilsCompanion2);
                }
            }
            return arrayList;
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser.ElementParser
        public final Object IsEnabledMessageCompanion() {
            return this.ColorUtils;
        }
    }
}
