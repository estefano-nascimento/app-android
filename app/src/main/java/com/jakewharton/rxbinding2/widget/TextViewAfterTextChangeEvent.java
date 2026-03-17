package com.jakewharton.rxbinding2.widget;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.Editable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.TextView;
import com.google.apphosting.datastore.testing.DatastoreTestTrace;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import o.ArtificialStackFrames;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes10.dex */
public abstract class TextViewAfterTextChangeEvent {
    private static char[] ColorUtilsCompanion;
    private static long IsEnabledMessageCompanion;
    private static final byte[] $$c = {81, -48, -90, 59};
    private static final int $$f = DatastoreTestTrace.FirestoreV1Action.MATCHING_DOCUMENTS_FIELD_NUMBER;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {81, -48, -90, 59, -18, 10, Ascii.DC2, 9, 2};
    private static final int $$b = 109;
    private static int IsEnabledMessage = 0;
    private static int FlutterError = 1;

    private static String $$g(short s, int i, short s2) {
        int i2 = 4 - (s2 * 2);
        byte[] bArr = $$c;
        int i3 = 101 - (i * 3);
        int i4 = s * 4;
        byte[] bArr2 = new byte[i4 + 1];
        int i5 = -1;
        if (bArr == null) {
            i3 += i2;
            i2++;
            i5 = -1;
        }
        while (true) {
            int i6 = i5 + 1;
            bArr2[i6] = (byte) i3;
            if (i6 == i4) {
                return new String(bArr2, 0);
            }
            int i7 = i2;
            i3 += bArr[i2];
            i2 = i7 + 1;
            i5 = i6;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(short r7, byte r8, int r9, java.lang.Object[] r10) {
        /*
            byte[] r0 = com.jakewharton.rxbinding2.widget.TextViewAfterTextChangeEvent.$$a
            int r9 = r9 + 4
            int r8 = r8 * 32
            int r8 = r8 + 82
            int r7 = r7 + 1
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L12
            r3 = r9
            r5 = r2
            goto L29
        L12:
            r3 = r2
        L13:
            int r9 = r9 + 1
            byte r4 = (byte) r8
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L24
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L24:
            r3 = r0[r9]
            r6 = r3
            r3 = r9
            r9 = r6
        L29:
            int r9 = -r9
            int r8 = r8 + r9
            int r8 = r8 + 5
            r9 = r3
            r3 = r5
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jakewharton.rxbinding2.widget.TextViewAfterTextChangeEvent.c(short, byte, int, java.lang.Object[]):void");
    }

    public abstract TextView ColorUtilsCompanion();

    public abstract Editable IsEnabledMessage();

    public static TextViewAfterTextChangeEvent ColorUtils(TextView textView, Editable editable) {
        int i = 2 % 2;
        AutoValue_TextViewAfterTextChangeEvent autoValue_TextViewAfterTextChangeEvent = new AutoValue_TextViewAfterTextChangeEvent(textView, editable);
        int i2 = IsEnabledMessage + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return autoValue_TextViewAfterTextChangeEvent;
    }

    TextViewAfterTextChangeEvent() {
    }

    private static void b(int i, int i2, char c, Object[] objArr) throws Throwable {
        int i3 = 2 % 2;
        ArtificialStackFrames artificialStackFrames = new ArtificialStackFrames();
        long[] jArr = new long[i];
        artificialStackFrames.IsEnabledMessage = 0;
        int i4 = $11 + 21;
        $10 = i4 % 128;
        int i5 = i4 % 2;
        while (artificialStackFrames.IsEnabledMessage < i) {
            int i6 = $11 + 105;
            $10 = i6 % 128;
            int i7 = i6 % 2;
            int i8 = artificialStackFrames.IsEnabledMessage;
            try {
                Object[] objArr2 = {Integer.valueOf(ColorUtilsCompanion[i2 + i8])};
                Object objColorUtils = ICustomTabsService.ColorUtils(749395485);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = b;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf((CharSequence) "", '0') + 46919), 1683 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 33 - (Process.myPid() >> 22), -686210087, false, $$g(b, b2, b2), new Class[]{Integer.TYPE});
                }
                try {
                    Object[] objArr3 = {Long.valueOf(((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue()), Long.valueOf(i8), Long.valueOf(IsEnabledMessageCompanion), Integer.valueOf(c)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(1912295340);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = (byte) (b3 + 1);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), (ViewConfiguration.getFadingEdgeLength() >> 16) + 2638, Color.rgb(0, 0, 0) + 16777258, -1974939032, false, $$g(b3, b4, (byte) (b4 - 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                    }
                    jArr[i8] = ((Long) ((Method) objColorUtils2).invoke(null, objArr3)).longValue();
                    try {
                        Object[] objArr4 = {artificialStackFrames, artificialStackFrames};
                        Object objColorUtils3 = ICustomTabsService.ColorUtils(1612511129);
                        if (objColorUtils3 == null) {
                            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.blue(0), 5124 - MotionEvent.axisFromString(""), 80 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), -1683002787, false, "d", new Class[]{Object.class, Object.class});
                        }
                        ((Method) objColorUtils3).invoke(null, objArr4);
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } catch (Throwable th2) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 == null) {
                        throw th2;
                    }
                    throw cause2;
                }
            } catch (Throwable th3) {
                Throwable cause3 = th3.getCause();
                if (cause3 == null) {
                    throw th3;
                }
                throw cause3;
            }
        }
        char[] cArr = new char[i];
        artificialStackFrames.IsEnabledMessage = 0;
        while (artificialStackFrames.IsEnabledMessage < i) {
            cArr[artificialStackFrames.IsEnabledMessage] = (char) jArr[artificialStackFrames.IsEnabledMessage];
            try {
                Object[] objArr5 = {artificialStackFrames, artificialStackFrames};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(1612511129);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0')), 5125 - View.getDefaultSize(0, 0), (ViewConfiguration.getJumpTapTimeout() >> 16) + 79, -1683002787, false, "d", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
            } catch (Throwable th4) {
                Throwable cause4 = th4.getCause();
                if (cause4 == null) {
                    throw th4;
                }
                throw cause4;
            }
        }
        objArr[0] = new String(cArr);
    }

    static {
        char[] cArr = new char[2156];
        ByteBuffer.wrap("º>§\"\u0080ÚâbÏb(Å\ntw\u001cPÍ²x\u009f\u001eøßÚmÇ% ²\u0002lo\u0005H¤ªj\u0097\u0017ð®Òm?\u0018\u0018°zXg\r@¢\u000b³\u0016¯1WSï~ï\u0099H»ùÆ\u0091á@\u0003õ.\u0093IRkàv¨\u0091.³ìÞ\u009cù>\u001bÝ&\u008dA cÍ\u008e\u0085©9ËÐ§\u0082º\u009e\u009dfÿÞÒÞ5y\u0017Èj Mq¯Ä\u0082¢åcÇÑÚ\u0099=\u001c\u001fÍr³U\tùqäzÃ\u0089¡(\u008c-k\u0080I;4[\u0013\u0093ñ=Ü]»Ì\u0099-\u0084ZcðA#,H\u000bðé3ÔC³Í\u0091\u001f|E[û9\u0002$D\u0003úá\nÃ\u0010Þ\rùå\u009bY¶LQèsR\u000ep)÷ËBæ6\u0081ò3\u0001.\u001c\tôkHF]¡î\u0083Mþ\"Ù¸;Q\u0016:qüSJ3\u0001.\n\täkHF\u0013¡ï\u0083@þ`ÙÄ;g\u0016\u0005qüSLN ©¨\u008bVæ*Á\u00883\u0001.\u001d\ták_F\u0013¡²\u0083\nþ,Ùæ;T\u0016!qýS\\N*\u008cR\u0091\u0018¶ ÔGù\u0013\u001eü<^Aofê\u0084J©\"Îïì[ñ\"\u0016\u00864fY>~\u0082\u009cJ¡\nÆ\u0088äm\t).À3\\.\u0016\t®kIF\u001d¡ò\u0083PþaÙä;D\u0016,qáSUN,©\u0088\u008bhæ0Á\u008c#D\u001e\u0004y\u0086[c¶'\u0091ÍZIGB`±\u0002\u0010/NÈ°ê\u0001\u0097(°²R\u0000\u007fb\u0018ô:\u001e'dÀÆâ\u0011\u008ft¨\u008fJ\u000bw|3L.\u0010\tçkEF\u001d¡å¥e¸n\u009f\u009dý<Ðb7\u009c\u0015-h\u0004O\u0090\u00ad,\u0080BçØÅ0ØD?å\u001d&plWÀµy\u0088QïãÍ\u0004 E\u0007¶e\u0001xZ_ò½\u0013\u0090¼÷þÕ\u00143\u0001.\n\tùkXF\u0006¡ø\u0083Iþ`Ùô;H\u0016&q¼STN ©\u0081\u008bBæ\bÁ¤#\u001d\u001e+y\u0090[b¶$3\u0001.\n\tùkXF\u0006¡ø\u0083Iþ`Ùú;H\u0016*q¼SVN,©\u008e\u008bYæ;Á\u0084#E\u001e\ry¯[}¶&\u0091\u0090óvî\u007fÉ\u008b+l\u001dÎ\u0000Ò'*E\u0092h\u0092\u008f<\u00ad\u008eÐí÷,\u0015\u00898ò_9}\u0086`þ\u0000T\u001d\u001e:¦XAu\u000f\u0092ü°@Í#ê°\bA%/Bè`F\u0098`\u0085<¢ÁÀxí7\n\u0093(jU\nrÂ3\u0001.\t\tòkDF\u0011¡²\u0083Bþ&Ùú;D\u0016;qêSIN1©\u0089\u008bZæ-3@.\u001c\tík^F\u0001¡û3r.8+16{\u0011Ãs6^m¹\u009f\u009b-æWÁ\u0098#8\u000e\u000bi\u0093K6VF±ô\u0093<þRÙç;)\u0006CaýC\u0005®K\u009fÆ\u0082\u0093¥aÇÝ¿\u0011¢S\u0085½ç\u0017ÊT-¡\u000f\u001fr.Uª·\u0017\u009atýòß\u0017Ân%\u008d\u0007\u001cjtMÄ¯\n\u0092sõ\u0083×%:k\u001dÅ\u007fgbxEÖ§'\u008a\u0080íåÏ42\u0098\u0015ôw\tZ\u009d½á\u009f3\u0082\u0096åîÇR*\u009c\rü3^.\u001c\tòkXF\u001b¡î\u0083PþaÙå;X\u0016;q½SXN!©Â\u008bSæ;Á\u008b#E\u001e<yÌ[j¶$\u0091\u008aó(î7É\u0099+h\u0006ÏaªC{¾×\u0099»ûFÖÖ1®\u0013|\u000eÙi«K\u001d3^.\u001c\tòkXF\u001b¡î\u0083PþaÙå;X\u0016;q½SXN!©Â\u008bSæ;Á\u008b#E\u001e<yÌ[\u007f¶;\u0091Ñóeî É\u0091<v!4\u0006ÚdpI3®Æ\u008cxñIÖÍ4p\u0019\u0013~\u0095\\pA\t¦ê\u0084{é\u0013Î£,m\u0011\u0014väTW¹\u0013\u009eùüBá\u0018Æ³3^.\u001c\tòkXF\u001b¡î\u0083PþaÙå;X\u0016;q½SXN!©Â\u008bSæ;Á\u008b#E\u001e<yÌ[\u007f¶;\u0091Ñókî2É\u009b#Ö>\u0094\u0019z{ÐV\u0093±f\u0093ØîéÉm+Ð\u0006³a5CÐ^©¹J\u009bÛö³Ñ\u00033Í\u000e´iDK÷¦³\u0081Yããþ·Ù\u0013\u0088Ö\u0095\u0095²aÐÝý\u008f\u001au©^´V\u0093\u00adñ\u001bÜN;í\u0019\u0016d\u007fC\u00ad¡\u000b\u008c{ë©É\u0016á|ü?ÛË¹w\u00941sÌQe,\u0018\u000bÆ3\u0001.\n\tùkXF\u0006¡ø\u0083Iþ`Ùð;S\u0016)qþS_N2©\u0083\u008bEæ5ÁÆ#G\u001e2y\u008c[i¶;\u0091\u0088óuî|É\u008b+z\u0006Ùa\u0081Cy¾Ê\u0099\u0091ûjÖÅ1¹\u0013d\u000eØi¶KA¦Ü\u0081 ã\u001aýBàLÇ¦¥\u0006\u0088Uo±M\u00150#\u0017¹õ\u000bØi¿æ\u009dM\u0080)gÇE\u0003(2\u000fËí\u0006Ð|·È\u0095!x9_Ì=7 {\u0007Öå!È\u009b¯Ï\u008dqp\u0093Wä54\u0018\u0087ÿçÝ&À\u008d§©\u0085_h\u009a3\u0001.\u000f\tåkEF\u0016¡ò\u0083Vþ`Ùú;H\u0016*q¥S\u000eNj©\u0084\u008b@æqÁ\u0081#G\u001e8y\u008d[`¶$\u0091\u0090óuî4É\u008a+-\u0006Ýa\u009cCr¾Ã\u0099¡ûnÖÓ1å\u0013a\u000eÒúÈçÃÀ0¢\u0091\u008fÏh1J\u00807©\u00103ò\u0081ßã¸l\u009aÇ\u0087£`FB\u0092/ø\bUê\u009d×Í°J\u0092\u00ad\u007fùXZ:\u0090'ñ\u0000_â¾Ï\u0006¨N\u008a³w\u000fPd2µ\u001fDøaÚ«Ç\u0004 #\u0082Õo\u00103\u0001.\u001c\tôkHF]¡ô\u0083Jþ&Ùâ;\u000e\u0016!qýSSN1©Â\u008bTæ2Á\u0086#E\u001e?y\u0091[h¶&\u0091\u0089óoî2É\u009d+-\u0006Øa\u00963i.\u001c\tîkRF\u001f¡ò\u0083Pþ&Ùù;O3[.\u0017\tëkEF\u001d¡ê\u0083J3M.\u0011\tòkDF\u001f¡ô\u0083Qþ\"3\\.\u0016\t®k[F\u0000¡ò\u0083@þ:Ùõ;U\u0016fq÷S_N3©\u0085\u008bTæ;\u0007ú\u001a¹=M_ñrè\u0095\t·ö3I.\u001c\tîkNF\u0000¡ô\u0083GEÚX\u008f\u007f}\u001dÝ0\u0093×gõÔ\u0088\u0083¯}M\u008a`í\u0086Ø\u009b\u008d¼\u007fÞßó\u0091\u0014e6ÖK\u0081l\u007f\u008e\u0088£ïÄ]æ\u009dûà\n\u0011\u0017[0ãR\u0016\u007fM\u0098¿º\rÇwà¸\u0002\u0018/+H³j\u0018wl\u0090Ä²\u0016\u0095\u0084\u0088Ä¯2LÈQ\u0097vv\u0014Ä9\u0090ÞjüÈ\u0081¾¹Ò¤´\u0083Má¶Ì\u009d+U\t÷t\u0086SB±ñ\u009c\u0090û\u000eÙáÄ\u0097##\u0001ªl K<©ÿ\u0094\u0089ó2ÑÕ~Ac9DÊ&w\u000b3ìÚÎn³A\u0094ëvK[-<\u009d\u001ev\u0003\u001eä«Æu«\u0004\u008cçnxS\u001a4¾\u0016\u0003û\u0002Üé¾\u001ef\u0089{ñ\\\u0002>¿\u0013ûô\u0012Ö¦«\u0089\u008c#n\u0083Cå$U\u0006¾\u001bÖücÞ½³Ì\u0094/v°KÒ,v\u000eËãÊÄ!¦Ö»è\u009c(~Ñ3\\.\u0016\t®kCF\u0013¡ï\u0083@þ8Ù÷;S\u0016-3I.\u0016\tìkOF\u0014¡ô\u0083Wþ'3X.\u001b\tïkSFJ¡«f.{j\\\u009c>:\u0013hô\u009a3\\.\u0016\t®k[F\u0000¡ò\u0083@þ:Ùõ;U\u0016fqñSHN$©\u0082\u008bSEîX¤\u007f\u001c\u001dò0¥×]õø\u0088\u0098¯HM½`\u008b\u0007D%å8\u00823\u001f¯¿²õ\u0095M÷»Úô=\u001d\u001f²bÞE\u0010\u008cÿô\béBÎú¬\u001d\u0081Sf D\u001c9\u007f\u001eìü\u0005Ñn¶¨\u0094\n\u0089dnÛL\u00173H.\f\tìkGF-¡å\u0083\u001cþy\u007fÀb\u008aE2'Õ\n\u009bíhÏÔ²·\u0095$wÛZ½=a\u001fÁ\u0002¼å\u0002ÇÛª°\u008d\u001coÂR³3I.\u001c\tîkNF\u0000¡ô\u0083Gþ`Ùå;E\u0016#q¼S]N ©\u0082\u008bRæ,Á\u0080#S3I.\u001c\tîkNF\u0000¡ô\u0083Gþ\u0010Ùî;\u0019\u0016~q¼SIN!©\u0087\u008bhæ&ÁÑ#\u0006\u001ety\u0085[h¶:\u0091\u009aótî8É\u009b+\\\u0006ÒaÍC*%T8\u0001\u001fó}SP\u001d·é\u0095Zè}Ïì-S\u0000:géEKX=¿®\u009dYð'×\u009f5\u0002\b!o\u009aM~ ,\u0087\u0090årø/3I.\u001c\tîkNF\u0000¡ô\u0083Gþ`Ùà;C\u0016'qëS\u0002Ns©\u009c\u008b\u0018æ(Á\u008b#_\u001e#yÚ[;¶$q\u000blTK\u00ad)\u000e\u0004\\ãºÁI¼~\u009b°y\bTU3¶\u0011\b\foëÁÉ\u001b¤y\u0083ôa\n\\!;\u0096\u0019`ôqÓØ±*¬v\u008bÈi(D\u008b#è\u0001&üÝÛº\u0018¶\u0005ü\"D@£m÷\u008a\u0018¨ºÕÉò\u0013\u0010ª=ÆZ\u001cx¢3\\.\u0016\t®kIF\u001d¡ò\u0083Pþ&Ùû;@\u0016/qöS\u0014N'©\u0099\u008b^æ2Á\u008d#\u001e\u001e=y\u008b[c¶3\u0091\u009aótî!É\u008a+j\u0006Äa\u0081\u0017÷\n\u008f-|OÁb\u0085\u0085l§ØÚúýv\u001f\u00812æ3\\.\u0016\t®kIF\u0007¡ô\u0083Hþ+Ù¸;E\u0016!qàSJN)©\u008d\u008bNæpÁ\u0080#TØ\u001aÅ\\â³\u0080\u001f\u00ad\u001f3G.\u0017\ték_F\\¡î\u0083Rþ,Ù¸;P\u0016-qþSONh©\u009c\u008bEæ1Á\u0099#C3_.\u001c\tík^F\\¡õ\u0083SþaÙû;@\u0016!qýSQN ©\u0095\u008bD\u0012\"\u000fa(\u0090J#g!\u0080\u0093¢?ß\u001cø\u008d\u001a=7^P\u008br\u0018o[\u0088ðª'ÇFàæ\u0002,NÁS\u0082ts\u0016À;ÂÜpþÜ\u0083ÿ¤dFÜk²\fR.À3¾Ô\u001cöÚ\u009b©¼\u0003^××UÊ\u001fí§\u008fI¢\u001eEægC\u001a#=óß\u0006ò \u0095ô·Wª>M\u008aoW\u00023%ÎÇHú7\u009d\u0086¿qR93\\.\u0016\t®kIF\u001d¡ò\u0083PþaÙç;D\u0016%qæS\u0014N$©\u009a\u008bSæ\u0001Á\u0087#Q\u001e6y\u00873\\.\u0016\t®kDF\u0016¡ð\u0083\nþ-Ùã;H\u0016$q÷S\u0014N#©\u0085\u008bYæ9Á\u008c#B\u001e+y\u0090[d¶:\u0091\u008bÿÂâ\u0088Å0§Å\u008a\u009emlOÞ2¤\u0015k÷ËÚø½o\u009fÑ\u0082²e\u001eGÍ*î\r\u0011ïÇÒ«µ\u001b\u0097öz¸]\u0011?ê\"¦\u0005\bçé§÷º½\u009d\u0005ÿóÒ 5E\u0017ûj\u0081MP¯¤\u0082\u0081åMÇøÚ\u0082=#\u001f²r\u0093U+·õ\u008a\u0097í,ÏÔ\"\u008f\u0005&gÄz\u0094]'3\\.\u0016\t®kXF\u000b¡î\u0083Pþ*Ùû;~\u0016-qëSNNk©\u008e\u008bBæ7Á\u0085#T\u001euy\u0084[d¶:\u0091\u0098ócî#É\u0088+q\u0006Ãa\u009bCh3\\.\u0016\t®k]F\u0017¡ó\u0083@þ Ùä;\u000f\u0016*qæSSN)©\u0088\u008b\u0019æ8Á\u0080#^\u001e<y\u0087[\u007f¶$\u0091\u008dóoî?É\u008cÙDÄ\u000eã¶\u0081E¬\u000fKëiX\u001483üÑfü4\u009bç¹I¤0CÚaM\f3+\u0098ÉDô'\u0093Ô±s\\%{\u0089\u0019y\u0004,#\u0092ÁkìÀ\u008b\u0084©jTË¾rÍ|Ð'6À3\u00072h/t\b\u008cj4G4 \u0085\u0082(ÿKØ\u008a:\u0017\u0017Qp\u0093R#OIUsHoo\u0097\r/ /Ç\u009cå9\u0098^¿\u008f]6pN\u0017Î5*(VÏíí \u0080N§úE,xM\u001fÏ=\u0018ÐC÷ã\u0095\r\u0088G3\u0001.\u001d\tåk]F]¡î\u0083Kþ,Ùý;D\u0016<q¼S]N ©\u0082\u008bNæ:¸\u008f¥\u0093\u0082kàÓÍÓ*`\bÅu¢Rs°Ê\u009d²ú2ØÅÅ®\"\u000f\u0000Ìm´\u0095ä\u0088ï¯\u001cÍ½à¸\u0007\t%¤XÇ\u007f\u0006\u009d\u009b°Ù×\u0004õ¾èÃ\u000fl3\u0001.\n\tùkXF\u0006¡ø\u0083Iþ`Ùú;H\u0016*q¼SVN,©\u008e\u008bTæ\u0001Á\u0084#Q\u001e7y\u008e[b¶7\u0091 óbî4É\u009a+v\u0006ÍaªCm¾Â\u0099£ûlÖ\u008e1¸\u0013}3\u0001.\u001d\tåk]F]¡ÿ\u0083Wþ;ÙÉ;F\u00168qà3\u0001.\u001d\tåk]F]¡ÿ\u0083Wþ;ÙÉ;U\u0016!qþS_3\u0001.\u001d\tåk]F]¡î\u0083Kþ,Ùý;D\u0016<q¼SXN6©\u0098\u008bQæ1Á\u0085#T\u001e>y\u0090[i3\u0001.\n\tùkXF\u0006¡ø\u0083Iþ`Ùú;H\u0016*q¼SVN,©\u008e\u008bUæ-Á\u009d#V\u001e4y\u008e[i¶1\u0091\u008dóYî;É\u0096+j\u0006\u0084a\u0086Cs\u0090\u001d\u008d\u0001ªùÈAåA\u0002ã K]'zë\u0098^µ7Òêh\u001bu\u0007Rÿ0G\u001dGúåØM¥!\u0082ë`BM *æ3\u0001.\u001d\tåk]F]¡ÿ\u0083Wþ;Ùû;D\u0016/qý3\u0001.\u001d\tåk]F]¡ÿ\u0083Wþ;Ùù;S\u0016!qö3\u0001.\u001d\tåk]F]¡ÿ\u0083Wþ;Ùà;L\u0016;qôS\u008dN\u0091ii\u000bÑ&ÑÁsãÛ\u009e·¹j[Êv¥\u0011v3Æ.ª\u0018]\u0005A\"¹@\u0001m\u0001\u008a£¨\u000bÕgò\u0095\u0010\u0014=yZª3\u0001.\u001d\ták_F\u0013¡²\u0083@þ Ùá;O\u0016$qüS[N!©\u009f\u008b\u0018æpÁ\u0091#R\u001ety\u0080[~¶ \u0091\u00943\u0001.\u0014\tîk_F]¡ê\u0083Mþ!Ùò;N\u0016?qàS\u0015N\u0007©\u009f\u008bCæ\rÁ\u0081#Q\u001e)y\u0087[i¶\u0012\u0091\u0090ójî5É\u009d+q3\u0001.\t\tòkDF\u0011¡²\u0083Mþ Ùæ;N\u0016:qçSI3\u001e.\u001f\tæk\u000bFHÒ!Ï)èÒ\u008ad§1@\u0092bw\u001f\n8ÚÚg÷G\u0090Þ²{¯\u0015H¿3I.\u000b\tákGF\u001e¡ò\u0083GþaÙñ;N\u0016$q÷S\\N,©\u009f\u008b_æpÁ\u009a#_3B.\u0010\tâklF>¡Ø\u0083wþ\u0010Ùô;R\u0016<q½SIN*3\u0001.\u001c\tôkHF]¡ð\u0083Aþ+Ùÿ;@\u0016\u0017qðSUN!©\u0089\u008bTæ-ÁÇ#H\u001e6y\u008e\u0098)\u0085p¢\u0090À+íd\n\u008c( UIr\u0098\u009073\u0001.\u001c\tôkHF]¡ð\u0083Kþ:Ùø;U\u0016;3\u0001.\u001d\ták_F\u0013¡²\u0083@þ Ùá;O\u0016$qüS[N!©\u009f\u008b\u0018æpÁ\u008d#@\u001ety\u0083[}¶$\u0091\u008có(î)É\u0095+ol\u0095q\u009dVf4Ð\u0019\u0085þ&ÜÓ¡«\u0086wdÜI².a\fÁ3i.\u0016\tìkOF\u0014¡ô\u0083Wþ'ºI§U\u0080©â\u0017Ï[(ú\n\u0001wnP\u00ad²\n\u009f/ø«Ú\u0000Çb Â\u0002\u0016ozHÄª\u000b\u0097<ðÉÒ0?n\u0018\u0098z~g6@Ó¢$\u008f\u008fè\u0093Ê97\u0086\u0010år#_\u0087¸õ\u009a3\u0087\u0087àøÂ\t/\u0093\bìjMW\u008e°û\u0092@ÿ¡".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 2156);
        ColorUtilsCompanion = cArr;
        IsEnabledMessageCompanion = 5426212548893159033L;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0e05  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x1294  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x139a  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x2a57 A[Catch: all -> 0x01f6, TryCatch #3 {all -> 0x01f6, blocks: (B:6:0x00e5, B:8:0x00f2, B:9:0x0137, B:21:0x0300, B:23:0x030d, B:24:0x0355, B:31:0x047b, B:33:0x0488, B:34:0x04ca, B:59:0x075a, B:61:0x0760, B:62:0x079f, B:64:0x0925, B:66:0x0934, B:68:0x097e, B:72:0x0b04, B:74:0x0b11, B:75:0x0b5c, B:82:0x0c8d, B:84:0x0c9a, B:85:0x0cdc, B:105:0x0e66, B:107:0x0e74, B:108:0x0eb1, B:117:0x107a, B:119:0x1088, B:120:0x10c9, B:164:0x1461, B:166:0x146e, B:168:0x14ba, B:179:0x163f, B:181:0x164c, B:183:0x1699, B:190:0x1764, B:192:0x176a, B:193:0x17aa, B:197:0x1858, B:199:0x186a, B:200:0x18b1, B:206:0x19f2, B:208:0x19ff, B:209:0x1a42, B:211:0x1a4b, B:213:0x1a63, B:214:0x1aad, B:262:0x2a4a, B:264:0x2a57, B:265:0x2a9b, B:282:0x2fc6, B:284:0x2fd4, B:286:0x301f, B:328:0x369e, B:330:0x36ae, B:332:0x370f, B:357:0x3973, B:359:0x3980, B:360:0x39c4, B:299:0x322d, B:301:0x323b, B:302:0x327f, B:307:0x3339, B:309:0x3347, B:310:0x3390, B:268:0x2aa7, B:270:0x2abf, B:271:0x2b0f, B:222:0x270e, B:224:0x271b, B:226:0x276d, B:234:0x278a, B:236:0x279a, B:238:0x27ea, B:39:0x05fc, B:41:0x0609, B:42:0x064d, B:48:0x06d5, B:50:0x06e2, B:51:0x072a), top: B:383:0x00e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x2aa4  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x2aa7 A[Catch: all -> 0x01f6, TryCatch #3 {all -> 0x01f6, blocks: (B:6:0x00e5, B:8:0x00f2, B:9:0x0137, B:21:0x0300, B:23:0x030d, B:24:0x0355, B:31:0x047b, B:33:0x0488, B:34:0x04ca, B:59:0x075a, B:61:0x0760, B:62:0x079f, B:64:0x0925, B:66:0x0934, B:68:0x097e, B:72:0x0b04, B:74:0x0b11, B:75:0x0b5c, B:82:0x0c8d, B:84:0x0c9a, B:85:0x0cdc, B:105:0x0e66, B:107:0x0e74, B:108:0x0eb1, B:117:0x107a, B:119:0x1088, B:120:0x10c9, B:164:0x1461, B:166:0x146e, B:168:0x14ba, B:179:0x163f, B:181:0x164c, B:183:0x1699, B:190:0x1764, B:192:0x176a, B:193:0x17aa, B:197:0x1858, B:199:0x186a, B:200:0x18b1, B:206:0x19f2, B:208:0x19ff, B:209:0x1a42, B:211:0x1a4b, B:213:0x1a63, B:214:0x1aad, B:262:0x2a4a, B:264:0x2a57, B:265:0x2a9b, B:282:0x2fc6, B:284:0x2fd4, B:286:0x301f, B:328:0x369e, B:330:0x36ae, B:332:0x370f, B:357:0x3973, B:359:0x3980, B:360:0x39c4, B:299:0x322d, B:301:0x323b, B:302:0x327f, B:307:0x3339, B:309:0x3347, B:310:0x3390, B:268:0x2aa7, B:270:0x2abf, B:271:0x2b0f, B:222:0x270e, B:224:0x271b, B:226:0x276d, B:234:0x278a, B:236:0x279a, B:238:0x27ea, B:39:0x05fc, B:41:0x0609, B:42:0x064d, B:48:0x06d5, B:50:0x06e2, B:51:0x072a), top: B:383:0x00e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x3479  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x3665  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x3929  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x3980 A[Catch: all -> 0x01f6, TryCatch #3 {all -> 0x01f6, blocks: (B:6:0x00e5, B:8:0x00f2, B:9:0x0137, B:21:0x0300, B:23:0x030d, B:24:0x0355, B:31:0x047b, B:33:0x0488, B:34:0x04ca, B:59:0x075a, B:61:0x0760, B:62:0x079f, B:64:0x0925, B:66:0x0934, B:68:0x097e, B:72:0x0b04, B:74:0x0b11, B:75:0x0b5c, B:82:0x0c8d, B:84:0x0c9a, B:85:0x0cdc, B:105:0x0e66, B:107:0x0e74, B:108:0x0eb1, B:117:0x107a, B:119:0x1088, B:120:0x10c9, B:164:0x1461, B:166:0x146e, B:168:0x14ba, B:179:0x163f, B:181:0x164c, B:183:0x1699, B:190:0x1764, B:192:0x176a, B:193:0x17aa, B:197:0x1858, B:199:0x186a, B:200:0x18b1, B:206:0x19f2, B:208:0x19ff, B:209:0x1a42, B:211:0x1a4b, B:213:0x1a63, B:214:0x1aad, B:262:0x2a4a, B:264:0x2a57, B:265:0x2a9b, B:282:0x2fc6, B:284:0x2fd4, B:286:0x301f, B:328:0x369e, B:330:0x36ae, B:332:0x370f, B:357:0x3973, B:359:0x3980, B:360:0x39c4, B:299:0x322d, B:301:0x323b, B:302:0x327f, B:307:0x3339, B:309:0x3347, B:310:0x3390, B:268:0x2aa7, B:270:0x2abf, B:271:0x2b0f, B:222:0x270e, B:224:0x271b, B:226:0x276d, B:234:0x278a, B:236:0x279a, B:238:0x27ea, B:39:0x05fc, B:41:0x0609, B:42:0x064d, B:48:0x06d5, B:50:0x06e2, B:51:0x072a), top: B:383:0x00e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:363:0x3a67  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x3a6b  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x380c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0d39  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object[] ColorUtilsCompanion(android.content.Context r71, int r72, int r73, int r74) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 15173
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jakewharton.rxbinding2.widget.TextViewAfterTextChangeEvent.ColorUtilsCompanion(android.content.Context, int, int, int):java.lang.Object[]");
    }
}
