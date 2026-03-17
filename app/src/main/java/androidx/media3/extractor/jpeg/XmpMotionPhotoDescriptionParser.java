package androidx.media3.extractor.jpeg;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.XmlPullParserUtil;
import androidx.media3.extractor.jpeg.MotionPhotoDescription;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes6.dex */
final class XmpMotionPhotoDescriptionParser {
    private static final String[] FlutterError = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    private static final String[] IsEnabledMessage = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    private static final String[] ColorUtilsCompanion = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static MotionPhotoDescription IsEnabledMessageCompanion(String str) throws IOException {
        long j;
        try {
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            xmlPullParserNewPullParser.setInput(new StringReader(str));
            xmlPullParserNewPullParser.next();
            if (!XmlPullParserUtil.FlutterError(xmlPullParserNewPullParser, "x:xmpmeta")) {
                throw ParserException.ColorUtils("Couldn't find xmp metadata", null);
            }
            ImmutableList<MotionPhotoDescription.ContainerItem> immutableListOf = ImmutableList.of();
            long j2 = -9223372036854775807L;
            do {
                xmlPullParserNewPullParser.next();
                if (XmlPullParserUtil.FlutterError(xmlPullParserNewPullParser, "rdf:Description")) {
                    int i = 0;
                    for (String str2 : FlutterError) {
                        String strColorUtilsCompanion = XmlPullParserUtil.ColorUtilsCompanion(xmlPullParserNewPullParser, str2);
                        if (strColorUtilsCompanion != null) {
                            if (Integer.parseInt(strColorUtilsCompanion) != 1) {
                                return null;
                            }
                            String[] strArr = IsEnabledMessage;
                            int length = strArr.length;
                            int i2 = 0;
                            while (true) {
                                if (i2 >= length) {
                                    break;
                                }
                                String strColorUtilsCompanion2 = XmlPullParserUtil.ColorUtilsCompanion(xmlPullParserNewPullParser, strArr[i2]);
                                if (strColorUtilsCompanion2 != null) {
                                    j = Long.parseLong(strColorUtilsCompanion2);
                                    if (j != -1) {
                                    }
                                } else {
                                    i2++;
                                }
                            }
                            j = -9223372036854775807L;
                            String[] strArr2 = ColorUtilsCompanion;
                            int length2 = strArr2.length;
                            while (true) {
                                if (i < length2) {
                                    String strColorUtilsCompanion3 = XmlPullParserUtil.ColorUtilsCompanion(xmlPullParserNewPullParser, strArr2[i]);
                                    if (strColorUtilsCompanion3 != null) {
                                        immutableListOf = ImmutableList.of(new MotionPhotoDescription.ContainerItem(MimeTypes.IMAGE_JPEG, "Primary", 0L, 0L), new MotionPhotoDescription.ContainerItem(MimeTypes.VIDEO_MP4, "MotionPhoto", Long.parseLong(strColorUtilsCompanion3), 0L));
                                        break;
                                    }
                                    i++;
                                } else {
                                    immutableListOf = ImmutableList.of();
                                    break;
                                }
                            }
                            j2 = j;
                        }
                    }
                    return null;
                }
                if (XmlPullParserUtil.FlutterError(xmlPullParserNewPullParser, "Container:Directory")) {
                    immutableListOf = FlutterError(xmlPullParserNewPullParser, "Container", "Item");
                } else if (XmlPullParserUtil.FlutterError(xmlPullParserNewPullParser, "GContainer:Directory")) {
                    immutableListOf = FlutterError(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
                }
            } while (!XmlPullParserUtil.ColorUtils(xmlPullParserNewPullParser, "x:xmpmeta"));
            if (immutableListOf.isEmpty()) {
                return null;
            }
            return new MotionPhotoDescription(j2, immutableListOf);
        } catch (ParserException | NumberFormatException | XmlPullParserException unused) {
            Log.ColorUtils("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    private static ImmutableList<MotionPhotoDescription.ContainerItem> FlutterError(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        ImmutableList.Builder builder = ImmutableList.builder();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(":Item");
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(":Directory");
        String string2 = sb2.toString();
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.FlutterError(xmlPullParser, string)) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str2);
                sb3.append(":Mime");
                String string3 = sb3.toString();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(str2);
                sb4.append(":Semantic");
                String string4 = sb4.toString();
                StringBuilder sb5 = new StringBuilder();
                sb5.append(str2);
                sb5.append(":Length");
                String string5 = sb5.toString();
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str2);
                sb6.append(":Padding");
                String string6 = sb6.toString();
                String strColorUtilsCompanion = XmlPullParserUtil.ColorUtilsCompanion(xmlPullParser, string3);
                String strColorUtilsCompanion2 = XmlPullParserUtil.ColorUtilsCompanion(xmlPullParser, string4);
                String strColorUtilsCompanion3 = XmlPullParserUtil.ColorUtilsCompanion(xmlPullParser, string5);
                String strColorUtilsCompanion4 = XmlPullParserUtil.ColorUtilsCompanion(xmlPullParser, string6);
                if (strColorUtilsCompanion == null || strColorUtilsCompanion2 == null) {
                    return ImmutableList.of();
                }
                builder.add(new MotionPhotoDescription.ContainerItem(strColorUtilsCompanion, strColorUtilsCompanion2, strColorUtilsCompanion3 != null ? Long.parseLong(strColorUtilsCompanion3) : 0L, strColorUtilsCompanion4 != null ? Long.parseLong(strColorUtilsCompanion4) : 0L));
            }
        } while (!XmlPullParserUtil.ColorUtils(xmlPullParser, string2));
        return builder.build();
    }

    private XmpMotionPhotoDescriptionParser() {
    }
}
