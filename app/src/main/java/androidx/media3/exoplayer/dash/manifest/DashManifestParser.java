package androidx.media3.exoplayer.dash.manifest;

import android.text.TextUtils;
import android.util.Pair;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UriUtil;
import androidx.media3.common.util.Util;
import androidx.media3.common.util.XmlPullParserUtil;
import androidx.media3.exoplayer.dash.manifest.SegmentBase;
import androidx.media3.exoplayer.upstream.ParsingLoadable;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.dynatrace.android.agent.Global;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import io.ktor.http.LinkHeader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes6.dex */
public class DashManifestParser extends DefaultHandler implements ParsingLoadable.Parser<DashManifest> {
    private static final Pattern ColorUtilsCompanion = Pattern.compile("(\\d+)(?:/(\\d+))?");
    private static final Pattern FlutterError = Pattern.compile("CC([1-4])=.*");
    private static final Pattern IsEnabledMessage = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");
    private static final int[] IsEnabledMessageCompanion = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};
    private final XmlPullParserFactory ColorUtils;

    public DashManifestParser() {
        try {
            this.ColorUtils = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0a1b  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0a5e  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0a6c  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0b4d  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0d1b A[LOOP:11: B:288:0x074c->B:506:0x0d1b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:548:0x0f1f A[Catch: XmlPullParserException -> 0x0191, TRY_ENTER, TryCatch #2 {XmlPullParserException -> 0x0191, blocks: (B:75:0x0161, B:76:0x0167, B:85:0x01a0, B:89:0x01ae, B:94:0x01bc, B:96:0x01c9, B:105:0x01f0, B:107:0x01f6, B:97:0x01ce, B:99:0x01d6, B:101:0x01de, B:103:0x01e6, B:104:0x01ec, B:113:0x020f, B:117:0x0229, B:123:0x026b, B:125:0x0276, B:130:0x028b, B:135:0x029d, B:137:0x02a5, B:150:0x02dd, B:152:0x02ef, B:139:0x02b0, B:141:0x02ba, B:146:0x02cc, B:148:0x02d4, B:182:0x03a0, B:184:0x03ab, B:190:0x03f3, B:194:0x03fe, B:196:0x0405, B:198:0x040c, B:200:0x042b, B:202:0x0431, B:204:0x043c, B:206:0x0443, B:213:0x0461, B:214:0x04c2, B:217:0x04cd, B:219:0x04d8, B:534:0x0ee5, B:536:0x0eed, B:537:0x0ef7, B:539:0x0efd, B:549:0x0f25, B:552:0x0f2b, B:554:0x0f38, B:556:0x0f3e, B:558:0x0f52, B:560:0x0f56, B:565:0x0f6b, B:567:0x0f71, B:569:0x0f83, B:571:0x0f87, B:573:0x0f9a, B:574:0x0fa1, B:576:0x0faf, B:579:0x0fbc, B:581:0x0fc2, B:583:0x0fce, B:585:0x0fd4, B:587:0x0fdc, B:588:0x0fe0, B:589:0x0fe3, B:590:0x0fe6, B:592:0x0ff9, B:561:0x0f5c, B:548:0x0f1f, B:593:0x1026, B:223:0x0530, B:225:0x053a, B:227:0x0544, B:228:0x054a, B:230:0x054e, B:232:0x058a, B:234:0x0594, B:240:0x05a7, B:248:0x05b9, B:239:0x05a0, B:250:0x05f4, B:252:0x05fd, B:254:0x060b, B:256:0x0613, B:257:0x061a, B:259:0x0622, B:260:0x062c, B:262:0x0634, B:263:0x063e, B:265:0x0646, B:267:0x0698, B:270:0x06a4, B:274:0x06b4, B:279:0x06d1, B:283:0x06de, B:287:0x06eb, B:288:0x074c, B:291:0x0757, B:293:0x0762, B:336:0x09c7, B:338:0x09cf, B:340:0x09d5, B:357:0x0a13, B:360:0x0a1c, B:362:0x0a22, B:364:0x0a32, B:373:0x0a56, B:366:0x0a3c, B:368:0x0a44, B:371:0x0a51, B:377:0x0a64, B:381:0x0a6e, B:383:0x0a82, B:392:0x0a9d, B:386:0x0a88, B:388:0x0a93, B:393:0x0a9e, B:395:0x0aaf, B:397:0x0ab5, B:399:0x0ac5, B:400:0x0acd, B:402:0x0ad6, B:404:0x0adc, B:406:0x0af2, B:445:0x0b69, B:446:0x0b6b, B:407:0x0afc, B:409:0x0b08, B:412:0x0b0f, B:413:0x0b17, B:415:0x0b1b, B:418:0x0b25, B:421:0x0b2f, B:424:0x0b39, B:427:0x0b43, B:447:0x0b77, B:449:0x0bbe, B:451:0x0bc9, B:453:0x0bcd, B:455:0x0bd8, B:457:0x0be0, B:497:0x0cc8, B:499:0x0cce, B:501:0x0cd8, B:505:0x0ce3, B:458:0x0bf3, B:460:0x0bfd, B:461:0x0c08, B:463:0x0c0e, B:466:0x0c17, B:468:0x0c1d, B:470:0x0c2d, B:472:0x0c31, B:474:0x0c3f, B:493:0x0cb7, B:476:0x0c4a, B:477:0x0c5f, B:478:0x0c62, B:481:0x0c6b, B:483:0x0c71, B:485:0x0c81, B:487:0x0c85, B:489:0x0c93, B:490:0x0c9d, B:491:0x0cb2, B:494:0x0cbb, B:496:0x0cc1, B:342:0x09dd, B:344:0x09e3, B:345:0x09e8, B:348:0x09ef, B:351:0x09f9, B:353:0x0a03, B:294:0x076a, B:296:0x0774, B:298:0x077d, B:303:0x078f, B:307:0x0803, B:309:0x0811, B:310:0x08a5, B:312:0x08fa, B:314:0x0934, B:316:0x0956, B:318:0x095e, B:319:0x0964, B:321:0x0968, B:325:0x097e, B:327:0x0988, B:328:0x0996, B:330:0x09a0, B:331:0x09ac, B:333:0x09b6, B:334:0x09c0, B:507:0x0d94, B:511:0x0dec, B:514:0x0e0f, B:516:0x0e19, B:517:0x0e4b, B:519:0x0e5f, B:521:0x0e94, B:523:0x0ea0, B:524:0x0eaf, B:530:0x0ed6, B:599:0x10d7, B:600:0x1103, B:602:0x110e, B:603:0x1152, B:605:0x115a, B:606:0x115e, B:622:0x11d8, B:608:0x1163, B:609:0x116c, B:610:0x1174, B:611:0x117c, B:612:0x1184, B:613:0x118c, B:614:0x1194, B:615:0x119c, B:616:0x11a8, B:617:0x11b4, B:619:0x11ba, B:620:0x11ce, B:621:0x11d2, B:623:0x11df, B:625:0x11e8, B:627:0x11f1, B:629:0x1226, B:631:0x122e, B:632:0x123b, B:634:0x1241, B:635:0x125a, B:628:0x121a, B:650:0x12c8, B:656:0x1307, B:662:0x133b), top: B:721:0x0161 }] */
    /* JADX WARN: Removed duplicated region for block: B:595:0x1053 A[LOOP:5: B:214:0x04c2->B:595:0x1053, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:751:0x0eed A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:770:0x09cf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:776:0x0aa7 A[SYNTHETIC] */
    @Override // androidx.media3.exoplayer.upstream.ParsingLoadable.Parser
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.media3.exoplayer.dash.manifest.DashManifest IsEnabledMessageCompanion(android.net.Uri r155, java.io.InputStream r156) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 5284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.dash.manifest.DashManifestParser.IsEnabledMessageCompanion(android.net.Uri, java.io.InputStream):androidx.media3.exoplayer.dash.manifest.DashManifest");
    }

    private static int WakelockPlusApi(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (!TextUtils.isEmpty(attributeValue)) {
            if (MimeTypes.BASE_TYPE_AUDIO.equals(attributeValue)) {
                return 1;
            }
            if (MimeTypes.BASE_TYPE_VIDEO.equals(attributeValue)) {
                return 2;
            }
            if ("text".equals(attributeValue)) {
                return 3;
            }
            if ("image".equals(attributeValue)) {
                return 4;
            }
        }
        return -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.util.Pair<java.lang.String, androidx.media3.common.DrmInitData.SchemeData> ToggleMessageCompanion(org.xmlpull.v1.XmlPullParser r9) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.dash.manifest.DashManifestParser.ToggleMessageCompanion(org.xmlpull.v1.XmlPullParser):android.util.Pair");
    }

    private SegmentBase.SingleSegmentBase ColorUtils(XmlPullParser xmlPullParser, SegmentBase.SingleSegmentBase singleSegmentBase) throws XmlPullParserException, IOException {
        long j;
        long j2;
        long j3 = singleSegmentBase != null ? singleSegmentBase.IsEnabledMessageCompanion : 1L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j3 = Long.parseLong(attributeValue);
        }
        long j4 = j3;
        long j5 = singleSegmentBase != null ? singleSegmentBase.IsEnabledMessage : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j5 = Long.parseLong(attributeValue2);
        }
        long j6 = j5;
        long j7 = singleSegmentBase != null ? singleSegmentBase.ColorUtilsCompanion : 0L;
        long j8 = singleSegmentBase != null ? singleSegmentBase.ColorUtils : 0L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue3 != null) {
            String[] strArrSplit = attributeValue3.split(Global.HYPHEN);
            long j9 = Long.parseLong(strArrSplit[0]);
            j2 = j9;
            j = (Long.parseLong(strArrSplit[1]) - j9) + 1;
        } else {
            j = j8;
            j2 = j7;
        }
        RangedUri rangedUriColorUtils = singleSegmentBase != null ? singleSegmentBase.FlutterError : null;
        do {
            xmlPullParser.next();
            if (!XmlPullParserUtil.FlutterError(xmlPullParser, "Initialization")) {
                ColorUtils(xmlPullParser);
            } else {
                rangedUriColorUtils = ColorUtils(xmlPullParser, "sourceURL", "range");
            }
        } while (!XmlPullParserUtil.ColorUtils(xmlPullParser, "SegmentBase"));
        return new SegmentBase.SingleSegmentBase(rangedUriColorUtils, j4, j6, j2, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00d4 A[PHI: r5 r19
      0x00d4: PHI (r5v4 java.util.List<androidx.media3.exoplayer.dash.manifest.SegmentBase$SegmentTimelineElement>) = 
      (r5v3 java.util.List<androidx.media3.exoplayer.dash.manifest.SegmentBase$SegmentTimelineElement>)
      (r5v6 java.util.List<androidx.media3.exoplayer.dash.manifest.SegmentBase$SegmentTimelineElement>)
     binds: [B:52:0x00c2, B:57:0x00ce] A[DONT_GENERATE, DONT_INLINE]
      0x00d4: PHI (r19v3 androidx.media3.exoplayer.dash.manifest.RangedUri) = (r19v2 androidx.media3.exoplayer.dash.manifest.RangedUri), (r19v6 androidx.media3.exoplayer.dash.manifest.RangedUri) binds: [B:52:0x00c2, B:57:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private androidx.media3.exoplayer.dash.manifest.SegmentBase.SegmentList IsEnabledMessageCompanion(org.xmlpull.v1.XmlPullParser r24, androidx.media3.exoplayer.dash.manifest.SegmentBase.SegmentList r25, long r26, long r28, long r30, long r32, long r34) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.dash.manifest.DashManifestParser.IsEnabledMessageCompanion(org.xmlpull.v1.XmlPullParser, androidx.media3.exoplayer.dash.manifest.SegmentBase$SegmentList, long, long, long, long, long):androidx.media3.exoplayer.dash.manifest.SegmentBase$SegmentList");
    }

    private static SegmentBase.SegmentList ColorUtilsCompanion(RangedUri rangedUri, long j, long j2, long j3, long j4, List<SegmentBase.SegmentTimelineElement> list, long j5, List<RangedUri> list2, long j6, long j7) {
        return new SegmentBase.SegmentList(rangedUri, j, j2, j3, j4, list, j5, list2, Util.ColorUtilsCompanion(j6), Util.ColorUtilsCompanion(j7));
    }

    private SegmentBase.SegmentTemplate IsEnabledMessage(XmlPullParser xmlPullParser, SegmentBase.SegmentTemplate segmentTemplate, List<Descriptor> list, long j, long j2, long j3, long j4, long j5) throws XmlPullParserException, IOException {
        long j6 = segmentTemplate != null ? segmentTemplate.IsEnabledMessageCompanion : 1L;
        List<SegmentBase.SegmentTimelineElement> listIsEnabledMessage = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j6 = Long.parseLong(attributeValue);
        }
        long j7 = j6;
        long j8 = segmentTemplate != null ? segmentTemplate.IsEnabledMessage : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j8 = Long.parseLong(attributeValue2);
        }
        long j9 = j8;
        long j10 = segmentTemplate != null ? segmentTemplate.ColorUtils : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j10 = Long.parseLong(attributeValue3);
        }
        long j11 = j10;
        long j12 = segmentTemplate != null ? segmentTemplate.WakelockPlusApi : 1L;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "startNumber");
        if (attributeValue4 != null) {
            j12 = Long.parseLong(attributeValue4);
        }
        long j13 = j12;
        long jIsEnabledMessageCompanion = IsEnabledMessageCompanion(list);
        long j14 = j4 != C.TIME_UNSET ? j4 : j3;
        long j15 = j14 == Long.MAX_VALUE ? -9223372036854775807L : j14;
        UrlTemplate urlTemplateIsEnabledMessageCompanion = segmentTemplate != null ? segmentTemplate.Messages_gKt : null;
        String attributeValue5 = xmlPullParser.getAttributeValue(null, LinkHeader.Parameters.Media);
        if (attributeValue5 != null) {
            urlTemplateIsEnabledMessageCompanion = UrlTemplate.IsEnabledMessageCompanion(attributeValue5);
        }
        UrlTemplate urlTemplate = urlTemplateIsEnabledMessageCompanion;
        UrlTemplate urlTemplateIsEnabledMessageCompanion2 = segmentTemplate != null ? segmentTemplate.ToggleMessage : null;
        String attributeValue6 = xmlPullParser.getAttributeValue(null, "initialization");
        if (attributeValue6 != null) {
            urlTemplateIsEnabledMessageCompanion2 = UrlTemplate.IsEnabledMessageCompanion(attributeValue6);
        }
        UrlTemplate urlTemplate2 = urlTemplateIsEnabledMessageCompanion2;
        RangedUri rangedUriColorUtils = null;
        do {
            xmlPullParser.next();
            if (!XmlPullParserUtil.FlutterError(xmlPullParser, "Initialization")) {
                if (XmlPullParserUtil.FlutterError(xmlPullParser, "SegmentTimeline")) {
                    listIsEnabledMessage = IsEnabledMessage(xmlPullParser, j7, j2);
                } else {
                    ColorUtils(xmlPullParser);
                }
            } else {
                rangedUriColorUtils = ColorUtils(xmlPullParser, "sourceURL", "range");
            }
        } while (!XmlPullParserUtil.ColorUtils(xmlPullParser, "SegmentTemplate"));
        if (segmentTemplate != null) {
            if (rangedUriColorUtils == null) {
                rangedUriColorUtils = segmentTemplate.FlutterError;
            }
            if (listIsEnabledMessage == null) {
                listIsEnabledMessage = segmentTemplate.WakelockPlusApiCompanion;
            }
        }
        return IsEnabledMessage(rangedUriColorUtils, j7, j9, j13, jIsEnabledMessageCompanion, j11, listIsEnabledMessage, j15, urlTemplate2, urlTemplate, j5, j);
    }

    private static SegmentBase.SegmentTemplate IsEnabledMessage(RangedUri rangedUri, long j, long j2, long j3, long j4, long j5, List<SegmentBase.SegmentTimelineElement> list, long j6, UrlTemplate urlTemplate, UrlTemplate urlTemplate2, long j7, long j8) {
        return new SegmentBase.SegmentTemplate(rangedUri, j, j2, j3, j4, j5, list, j6, urlTemplate, urlTemplate2, Util.ColorUtilsCompanion(j7), Util.ColorUtilsCompanion(j8));
    }

    private List<SegmentBase.SegmentTimelineElement> IsEnabledMessage(XmlPullParser xmlPullParser, long j, long j2) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        long jIsEnabledMessage = 0;
        long j3 = -9223372036854775807L;
        boolean z = false;
        int i = 0;
        do {
            xmlPullParser.next();
            if (!XmlPullParserUtil.FlutterError(xmlPullParser, "S")) {
                ColorUtils(xmlPullParser);
            } else {
                String attributeValue = xmlPullParser.getAttributeValue(null, "t");
                long j4 = attributeValue != null ? Long.parseLong(attributeValue) : -9223372036854775807L;
                if (z) {
                    jIsEnabledMessage = IsEnabledMessage(arrayList, jIsEnabledMessage, j3, i, j4);
                }
                if (j4 == C.TIME_UNSET) {
                    j4 = jIsEnabledMessage;
                }
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "d");
                long j5 = attributeValue2 != null ? Long.parseLong(attributeValue2) : -9223372036854775807L;
                String attributeValue3 = xmlPullParser.getAttributeValue(null, "r");
                i = attributeValue3 != null ? Integer.parseInt(attributeValue3) : 0;
                long j6 = j5;
                z = true;
                j3 = j6;
                jIsEnabledMessage = j4;
            }
        } while (!XmlPullParserUtil.ColorUtils(xmlPullParser, "SegmentTimeline"));
        if (z) {
            IsEnabledMessage(arrayList, jIsEnabledMessage, j3, i, Util.ColorUtils(j2, j, 1000L));
        }
        return arrayList;
    }

    private static long IsEnabledMessage(List<SegmentBase.SegmentTimelineElement> list, long j, long j2, int i, long j3) {
        int iColorUtilsCompanion = i >= 0 ? i + 1 : (int) Util.ColorUtilsCompanion(j3 - j, j2);
        for (int i2 = 0; i2 < iColorUtilsCompanion; i2++) {
            list.add(new SegmentBase.SegmentTimelineElement(j, j2));
            j += j2;
        }
        return j;
    }

    private static RangedUri ColorUtils(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        if (attributeValue2 != null) {
            String[] strArrSplit = attributeValue2.split(Global.HYPHEN);
            j = Long.parseLong(strArrSplit[0]);
            long j2 = strArrSplit.length == 2 ? (Long.parseLong(strArrSplit[1]) - j) + 1 : -1L;
            return new RangedUri(attributeValue, j, j2);
        }
        j = 0;
        return new RangedUri(attributeValue, j, j2);
    }

    private static List<BaseUrl> ColorUtilsCompanion(XmlPullParser xmlPullParser, List<BaseUrl> list, boolean z) throws XmlPullParserException, IOException {
        int i;
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        if (attributeValue != null) {
            i = Integer.parseInt(attributeValue);
        } else {
            i = z ? 1 : Integer.MIN_VALUE;
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        int i2 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 1;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String strColorUtils = ColorUtils(xmlPullParser, "BaseURL");
        if (UriUtil.IsEnabledMessageCompanion(strColorUtils)) {
            if (attributeValue3 == null) {
                attributeValue3 = strColorUtils;
            }
            return Lists.newArrayList(new BaseUrl(strColorUtils, attributeValue3, i, i2));
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            BaseUrl baseUrl = list.get(i3);
            String strColorUtils2 = UriUtil.ColorUtils(baseUrl.ColorUtilsCompanion, strColorUtils);
            String str = attributeValue3 == null ? strColorUtils2 : attributeValue3;
            if (z) {
                i = baseUrl.IsEnabledMessage;
                i2 = baseUrl.ColorUtils;
                str = baseUrl.IsEnabledMessageCompanion;
            }
            arrayList.add(new BaseUrl(strColorUtils2, str, i, i2));
        }
        return arrayList;
    }

    private static long IsEnabledMessageCompanion(XmlPullParser xmlPullParser, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return (long) (Float.parseFloat(attributeValue) * 1000000.0f);
    }

    private static int ColorUtilsCompanion(List<Descriptor> list) {
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (Ascii.equalsIgnoreCase("http://dashif.org/guidelines/trickmode", list.get(i2).ColorUtils)) {
                i = 16384;
            }
        }
        return i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int ColorUtils(java.lang.String r6) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.dash.manifest.DashManifestParser.ColorUtils(java.lang.String):int");
    }

    private static Pair<Integer, Integer> ColorUtils(List<Descriptor> list) {
        for (int i = 0; i < list.size(); i++) {
            Descriptor descriptor = list.get(i);
            if ((Ascii.equalsIgnoreCase("http://dashif.org/thumbnail_tile", descriptor.ColorUtils) || Ascii.equalsIgnoreCase("http://dashif.org/guidelines/thumbnail_tile", descriptor.ColorUtils)) && descriptor.ColorUtilsCompanion != null) {
                String[] strArrColorUtilsCompanion = Util.ColorUtilsCompanion(descriptor.ColorUtilsCompanion, "x");
                if (strArrColorUtilsCompanion.length == 2) {
                    try {
                        return Pair.create(Integer.valueOf(Integer.parseInt(strArrColorUtilsCompanion[0])), Integer.valueOf(Integer.parseInt(strArrColorUtilsCompanion[1])));
                    } catch (NumberFormatException unused) {
                        continue;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    private static void ColorUtils(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (XmlPullParserUtil.ColorUtils(xmlPullParser)) {
            int i = 1;
            while (i != 0) {
                xmlPullParser.next();
                if (XmlPullParserUtil.ColorUtils(xmlPullParser)) {
                    i++;
                } else if (XmlPullParserUtil.ColorUtilsCompanion(xmlPullParser)) {
                    i--;
                }
            }
        }
    }

    private static int FlutterError(int i, int i2) {
        if (i == -1) {
            return i2;
        }
        if (i2 == -1) {
            return i;
        }
        Assertions.FlutterError(i == i2);
        return i;
    }

    private static float IsEnabledMessageCompanion(XmlPullParser xmlPullParser, float f) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue == null) {
            return f;
        }
        Matcher matcher = ColorUtilsCompanion.matcher(attributeValue);
        if (!matcher.matches()) {
            return f;
        }
        int i = Integer.parseInt(matcher.group(1));
        return !TextUtils.isEmpty(matcher.group(2)) ? i / Integer.parseInt(r2) : i;
    }

    private static String ColorUtils(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String text = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                text = xmlPullParser.getText();
            } else {
                ColorUtils(xmlPullParser);
            }
        } while (!XmlPullParserUtil.ColorUtils(xmlPullParser, str));
        return text;
    }

    private static int ColorUtils(XmlPullParser xmlPullParser, String str, int i) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? Integer.parseInt(attributeValue) : i;
    }

    private static long IsEnabledMessageCompanion(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? Long.parseLong(attributeValue) : j;
    }

    private static String IsEnabledMessageCompanion(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? attributeValue : str2;
    }

    private static int ColorUtilsCompanion(XmlPullParser xmlPullParser) {
        int iBitCount;
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null || (iBitCount = Integer.bitCount(Integer.parseInt(attributeValue, 16))) == 0) {
            return -1;
        }
        return iBitCount;
    }

    private static int IsEnabledMessage(XmlPullParser xmlPullParser) {
        byte b;
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null) {
            return -1;
        }
        String lowerCase = Ascii.toLowerCase(attributeValue);
        lowerCase.hashCode();
        switch (lowerCase.hashCode()) {
            case 1596796:
                b = !lowerCase.equals("4000") ? (byte) -1 : (byte) 0;
                break;
            case 2937391:
                b = !lowerCase.equals("a000") ? (byte) -1 : (byte) 1;
                break;
            case 3094034:
                b = !lowerCase.equals("f800") ? (byte) -1 : (byte) 2;
                break;
            case 3094035:
                b = !lowerCase.equals("f801") ? (byte) -1 : (byte) 3;
                break;
            case 3133436:
                b = !lowerCase.equals("fa01") ? (byte) -1 : (byte) 4;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0) {
            return 1;
        }
        if (b == 1) {
            return 2;
        }
        if (b == 2) {
            return 5;
        }
        if (b != 3) {
            return b != 4 ? -1 : 8;
        }
        return 6;
    }

    private static long IsEnabledMessageCompanion(List<Descriptor> list) {
        for (int i = 0; i < list.size(); i++) {
            Descriptor descriptor = list.get(i);
            if (Ascii.equalsIgnoreCase("http://dashif.org/guidelines/last-segment-number", descriptor.ColorUtils)) {
                return Long.parseLong(descriptor.ColorUtilsCompanion);
            }
        }
        return -1L;
    }

    protected static final class RepresentationInfo {
        public final List<Descriptor> ColorUtils;
        public final ImmutableList<BaseUrl> ColorUtilsCompanion;
        public final String FlutterError;
        public final Format IsEnabledMessage;
        public final ArrayList<DrmInitData.SchemeData> IsEnabledMessageCompanion;
        public final long Messages_gKt = -1;
        public final SegmentBase ToggleMessage;
        public final ArrayList<Descriptor> ToggleMessageCompanion;
        public final List<Descriptor> WakelockPlusApi;

        public RepresentationInfo(Format format, List<BaseUrl> list, SegmentBase segmentBase, String str, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<Descriptor> arrayList2, List<Descriptor> list2, List<Descriptor> list3) {
            this.IsEnabledMessage = format;
            this.ColorUtilsCompanion = ImmutableList.copyOf((Collection) list);
            this.ToggleMessage = segmentBase;
            this.FlutterError = str;
            this.IsEnabledMessageCompanion = arrayList;
            this.ToggleMessageCompanion = arrayList2;
            this.ColorUtils = list2;
            this.WakelockPlusApi = list3;
        }
    }

    private static Descriptor FlutterError(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = "";
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue2 == null) {
            attributeValue2 = null;
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "id");
        String str2 = attributeValue3 != null ? attributeValue3 : null;
        do {
            xmlPullParser.next();
        } while (!XmlPullParserUtil.ColorUtils(xmlPullParser, str));
        return new Descriptor(attributeValue, attributeValue2, str2);
    }

    private static int IsEnabledMessageCompanion(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        int i = attributeValue != null ? Integer.parseInt(attributeValue) : -1;
        if (i <= 0 || i >= 33) {
            return -1;
        }
        return i;
    }

    private static int FlutterError(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        int i = attributeValue != null ? Integer.parseInt(attributeValue) : -1;
        if (i < 0) {
            return -1;
        }
        int[] iArr = IsEnabledMessageCompanion;
        if (i < iArr.length) {
            return iArr[i];
        }
        return -1;
    }

    private static int Messages_gKt(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        byte b;
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = null;
        }
        attributeValue.hashCode();
        int iIsEnabledMessageCompanion = -1;
        switch (attributeValue.hashCode()) {
            case -2128649360:
                b = !attributeValue.equals("urn:dts:dash:audio_channel_configuration:2012") ? (byte) -1 : (byte) 0;
                break;
            case -1352850286:
                b = !attributeValue.equals("urn:mpeg:dash:23003:3:audio_channel_configuration:2011") ? (byte) -1 : (byte) 1;
                break;
            case -1138141449:
                b = !attributeValue.equals("tag:dolby.com,2014:dash:audio_channel_configuration:2011") ? (byte) -1 : (byte) 2;
                break;
            case -986633423:
                b = !attributeValue.equals("urn:mpeg:mpegB:cicp:ChannelConfiguration") ? (byte) -1 : (byte) 3;
                break;
            case -79006963:
                b = !attributeValue.equals("tag:dts.com,2014:dash:audio_channel_configuration:2012") ? (byte) -1 : (byte) 4;
                break;
            case 312179081:
                b = !attributeValue.equals("tag:dts.com,2018:uhd:audio_channel_configuration") ? (byte) -1 : (byte) 5;
                break;
            case 2036691300:
                b = !attributeValue.equals("urn:dolby:dash:audio_channel_configuration:2011") ? (byte) -1 : (byte) 6;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
            case 4:
                iIsEnabledMessageCompanion = IsEnabledMessageCompanion(xmlPullParser);
                break;
            case 1:
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue2 != null) {
                    iIsEnabledMessageCompanion = Integer.parseInt(attributeValue2);
                }
                break;
            case 2:
            case 6:
                iIsEnabledMessageCompanion = IsEnabledMessage(xmlPullParser);
                break;
            case 3:
                iIsEnabledMessageCompanion = FlutterError(xmlPullParser);
                break;
            case 5:
                iIsEnabledMessageCompanion = ColorUtilsCompanion(xmlPullParser);
                break;
        }
        do {
            xmlPullParser.next();
        } while (!XmlPullParserUtil.ColorUtils(xmlPullParser, "AudioChannelConfiguration"));
        return iIsEnabledMessageCompanion;
    }
}
