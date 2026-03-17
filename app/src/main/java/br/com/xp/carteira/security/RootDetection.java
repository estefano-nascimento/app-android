package br.com.xp.carteira.security;

import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import br.com.xpinc.mobile.commons.rasp.domain.model.RaspDetectionReport;
import com.google.android.gms.internal.gtm.zznx;
import com.google.common.base.Ascii;
import io.reactivex.subjects.PublishSubject;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import o.ArtificialStackFrames;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u000e\u001a\u00020\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xp/carteira/security/RootDetection;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lio/reactivex/subjects/PublishSubject;", "Lbr/com/xpinc/mobile/commons/rasp/domain/model/RaspDetectionReport;", "p1", "", "ColorUtils", "(Landroid/content/Context;Lio/reactivex/subjects/PublishSubject;)V", "", "p2", "IsEnabledMessageCompanion", "(Lio/reactivex/subjects/PublishSubject;II)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RootDetection {
    private static int ColorUtils;
    private static int ColorUtilsCompanion;
    private static int FlutterError;
    public static final RootDetection INSTANCE;
    private static int IsEnabledMessageCompanion;
    private static final int ToggleMessage;
    private static char[] ToggleMessageCompanion;
    private static long WakelockPlusApi;
    private static final byte[] WakelockPlusApiCompanion;
    private static final byte[] $$c = {6, Ascii.DC4, -20, -84};
    private static final int $$d = 116;
    private static final byte[] $$a = {52, -83, 77, -119, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 235;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r6, byte r7, int r8) {
        /*
            byte[] r0 = br.com.xp.carteira.security.RootDetection.$$c
            int r8 = r8 * 3
            int r1 = 1 - r8
            int r6 = r6 * 3
            int r6 = r6 + 98
            int r7 = r7 + 4
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            if (r0 != 0) goto L16
            r3 = r7
            r4 = r2
            goto L2c
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r4 = r3 + 1
            int r7 = r7 + 1
            if (r3 != r8) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L26:
            r3 = r0[r7]
            r5 = r7
            r7 = r6
            r6 = r3
            r3 = r5
        L2c:
            int r6 = r6 + r7
            r7 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.security.RootDetection.$$e(short, byte, int):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtilsCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i5;
        int i9 = (~(i7 | i3)) | (~(i7 | i8));
        int i10 = ~i3;
        int i11 = (~(i5 | i10 | i2)) | i9;
        int i12 = ~(i8 | i10);
        int i13 = i3 + i2 + i6 + ((-1228711472) * i) + ((-141981132) * i4);
        int i14 = i13 * i13;
        int i15 = (((-639131287) * i3) - 2072313856) + (1118068377 * i2) + (i11 * (-1268883816)) + ((-1757199664) * i9) + ((-1268883816) * i12) + ((-1908015104) * i6) + ((-287309824) * i) + ((-1573388288) * i4) + ((-2138374144) * i14);
        int i16 = ((i3 * (-646461497)) - 273503129) + (i2 * (-646460521)) + (i11 * 488) + (i9 * (-976)) + (i12 * 488) + (i6 * (-646461009)) + (i * 1623110960) + (i4 * (-2035004020)) + (i14 * 33882112);
        int i17 = i15 + (i16 * i16 * (-1051394048));
        return i17 != 1 ? i17 != 2 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(int r6, short r7, short r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 2
            int r7 = 70 - r7
            int r6 = r6 * 2
            int r6 = 4 - r6
            byte[] r0 = br.com.xp.carteira.security.RootDetection.$$a
            int r8 = r8 * 4
            int r8 = r8 + 12
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r6
            r4 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r8) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L26:
            r3 = r0[r6]
        L28:
            int r6 = r6 + 1
            int r7 = r7 + r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.security.RootDetection.c(int, short, short, java.lang.Object[]):void");
    }

    private RootDetection() {
    }

    private static void b(int i, int i2, char c, Object[] objArr) throws Throwable {
        ArtificialStackFrames artificialStackFrames = new ArtificialStackFrames();
        long[] jArr = new long[i];
        artificialStackFrames.IsEnabledMessage = 0;
        while (artificialStackFrames.IsEnabledMessage < i) {
            int i3 = artificialStackFrames.IsEnabledMessage;
            try {
                Object[] objArr2 = {Integer.valueOf(ToggleMessageCompanion[i2 + i3])};
                Object objColorUtils = ICustomTabsService.ColorUtils(749395485);
                if (objColorUtils == null) {
                    byte b = (byte) 1;
                    byte b2 = (byte) (-b);
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (46918 - TextUtils.indexOf("", "", 0, 0)), (ViewConfiguration.getEdgeSlop() >> 16) + 1682, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 34, -686210087, false, $$e(b, b2, (byte) (b2 + 1)), new Class[]{Integer.TYPE});
                }
                Object[] objArr3 = {Long.valueOf(((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue()), Long.valueOf(i3), Long.valueOf(WakelockPlusApi), Integer.valueOf(c)};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1912295340);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 - 1);
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) KeyEvent.keyCodeFromString(""), View.getDefaultSize(0, 0) + 2638, 42 - ExpandableListView.getPackedPositionType(0L), -1974939032, false, $$e(b3, b4, (byte) (b4 + 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i3] = ((Long) ((Method) objColorUtils2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {artificialStackFrames, artificialStackFrames};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(1612511129);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getEdgeSlop() >> 16), (ViewConfiguration.getTouchSlop() >> 8) + 5125, MotionEvent.axisFromString("") + 80, -1683002787, false, "d", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        char[] cArr = new char[i];
        artificialStackFrames.IsEnabledMessage = 0;
        while (artificialStackFrames.IsEnabledMessage < i) {
            cArr[artificialStackFrames.IsEnabledMessage] = (char) jArr[artificialStackFrames.IsEnabledMessage];
            Object[] objArr5 = {artificialStackFrames, artificialStackFrames};
            Object objColorUtils4 = ICustomTabsService.ColorUtils(1612511129);
            if (objColorUtils4 == null) {
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 5124, 79 - (ViewConfiguration.getKeyRepeatDelay() >> 16), -1683002787, false, "d", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x04a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x04ca A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0601  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessageCompanion(java.lang.Object[] r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1666
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.security.RootDetection.IsEnabledMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x049e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object FlutterError(java.lang.Object[] r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1600
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.security.RootDetection.FlutterError(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x06cf  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0722  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0772  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x07a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessage(java.lang.Object[] r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2172
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.security.RootDetection.IsEnabledMessage(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r7, short r8, int r9, java.lang.Object[] r10) {
        /*
            int r9 = r9 + 97
            int r8 = 861 - r8
            byte[] r0 = br.com.xp.carteira.security.RootDetection.WakelockPlusApiCompanion
            int r7 = 39 - r7
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L11
            r3 = r9
            r4 = r2
            r9 = r8
            goto L27
        L11:
            r3 = r2
        L12:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            if (r4 != r7) goto L21
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L21:
            r3 = r0[r8]
            r6 = r9
            r9 = r8
            r8 = r3
            r3 = r6
        L27:
            int r8 = -r8
            int r3 = r3 + r8
            int r8 = r9 + 1
            int r9 = r3 + (-1)
            r3 = r4
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.security.RootDetection.a(short, short, int, java.lang.Object[]):void");
    }

    static void IsEnabledMessage() {
        char[] cArr = new char[1518];
        ByteBuffer.wrap("3\u0003ÿ\u009cª\u0004V\u0096\u0001\u000eÍ\u0094ø\u0010¤\u0096W\u0004\u0003\u0099Î\u001dú¼¥&Q¿\u001c(È´û2§°R,\u001e»É*õ½ AlÞ\u001fJËÈöV¢ÓmK\u0019ÉÄXðÂ£\u007foá\u001ayÆõñn½ðho\u0014÷Çgóá¾|i\u001e\u0015\u009fÀ\u0005\u008c\u0095¿\u0015k\u0092\u0016\fÂ\u008f\u008d\u001b¹\u0083d\t\u0010 Ã:\u008f¿º)f²\u0011/Ý¶\u0088+´¥g?\u0013ÜÞ_\u008aÄµUaÑ,MØÎ\u008bO·ÚbG.ÅÙc\u0085ø°\u007f|è/nÛé\u0086q²ê}`)þÔ|\u0087\u0014³\u0087~\u000b*\u009cÕ\f\u0081\u0092L\u000bx\u0089+\u0018×\u009e\u0082?N¼y$%¿Ð.\u009c²O,{·&%Ò¤\u009d<IÜtX ÅÓI\u009fÖJRvÐ!IíÅ\u0098^DÂw\u007f#çîu\u009añElqì<oèõ\u009bgGår\u0082=\u001eé\u009f\u0094\u000b@\u0090s\u0010?\u0090ê\t\u0096\u0084A\u0019\r\u008387ä¦\u0097:C½\u000e/:¬å+\u0091´\\:\b£;\"çÀ\u0092Y^Ñ\tI5ÍàN¬Î_U\u000bÙ6Bâû\u00adaYå\u0004v0ôãm¯ñZj\u0006ç1yýä¨\u009e[\u0006\u0007\u009d2\u0016þ\u008f©\u0013U\u008f\u0000\u0014Ì\u0083ÿ\u0001«\u009dV!\u0002ºÍ1ù©¤3P\u00ad\u00036Ï´ú'¦¿QC\u001dÜÈPôË§VSÔ\u001ePÊÖõG¡Ìl\\\u0018ûË|÷å¢inò\u0019gÅñðu¼åob\u001býÆ\u0098ñ\u001c½\u008ah\b\u0014\u0092Ç\u000eó\u0096¾\nj\u008c\u0015\u001fÁ£\u008c?¸¹k+\u0017¯Â0\u008e\u00ad¹7e»\u0010$Ü¡ê\u0081l\u009f \u0000õ\u0098\t\u000f^\u0087\u0092\u0011§\u0095û\u0017\b\u0086\\\u0004\u0091\u009e¥?ú®\u000e9Cµ\u0097,¤®ø0\r¨A&\u0096ºª!ÿÝ3B@Ö\u0094T©ÊýO2ÓFW\u009bÄ¯Büå0}Eù\u0099c®òâp7ùKk\u0098ÿ¬záà6\u0086J\u0002\u009f\u0099Ó\rà\u008a4\u000eI\u0094\u009d\u0012Ò\u0087æ\u001b;\u009aO<\u009c¢Ð\"åµ9-N´\u0082*×´ë=8£LG\u0081ÈÕXêÉ>NsÑ\u0087VÔ×èF=ßq]\u0086ÿÚeïí#tpé\u0084pÙíír\"øvb\u008bàØ\u0081ì\u0007!\u0096u\r\u008a\u0085Þ\u000f\u0013\u0094'\u0013t\u0084\u0088\u0002Ý£\u0011 &¸z6\u008f¯Ã/\u0010¬$*y»\u008d:Â \u0016^+Ç\u007fA\u008cÔÀG\u0015Î)W~Ð²GÇØ\u001bX(ü|a±ìÅu\u001aï.qcê·hÄû\u0018c-\u001fb\u0088¶\u0018Ë\u008d\u001f\t,\u0091`\u0016µ\u009fÉ\u0006\u001e\u009bR\u0018g¿» È¦\u001c4Q²e3º±Î(\u0003¿W7d¡¸BÍÁ\u0001VVÔjM¿ÖóJ\u0000ÈTYiÙ½~òü\u0006e[ìor¼ððq\u0005óYfnø¢`÷\u001e\u0004\u0082X\u0019m\u0095¡\nö\u008e\n\f_\u0092\u0093\u0007 \u009aô\u001c\t¼]#\u0092¨¦5û±\u000f4\\ª\u00903¥±ù#\u000eÁBC\u0097Ø«VøÆ\fQAÍ\u0095VªÒþE3ØGd\u0094ú¨xýé1fFî\u009ar¯üãg0ãD|\u0099\t®\u009bâ\u00177\u008bK\f\u0098\u008f¬\u0015á\u009d5\u0004J\u0082\u009e Ó ç84¯H)\u009d±Ñ-æµ:;O¥\u0083!ÐÂäB9ÙMU\u0082ÎÖV3\u0003ÿ\u009cª\u0004V\u0093\u0001\u0010Í\u008dø\u000b¤\u008aW\u001a\u0003\u0098Î\u0002ú£¥'Qº\u001c(È®û*§±R+\u001e¯É>õ¦ ^lÇ\u001fKËÐöL¢ÈmI\u0019ÕÄYðÅ£boù\u001aqÆëñw½ñhp\u0014öÇaóù¾fi\u0003\u0015\u0098À\u001f\u008c\u0088¿\u0010k\u008c\u0016\u0011Â\u0095\u008d\u000f¹\u009ed\t\u0010 Ã&\u008f¿º)f¶\u00113Ý¨\u0088/´¸g \u0013ÜÞA\u008aÅµ_aÎ,VØÈ\u008bW·ÂbB.ÜÙx\u0085ÿ°e|ð/tÛò\u0086j²î}{)æÔb\u0087\u0000³\u0086~\u0017*\u0095Õ\f\u0081\u0092L\u000bx\u0088+\u0018×\u009e\u0082?N¿y$%ªÐ3\u009c²O0{¶&'Ò¡\u009d<IØt] ÅÓS\u009fÛJRvÊ!AíÛ\u0098CDÉw`#óîv\u009aéEqqì<vèá\u009beGÿr\u009b=\u001aé\u0084\u0094\u0014@\u0090s\r?\u0084ê\t\u0096\u009aA\r\r\u00838#ä»\u0097<C¨\u000e;:ªå1\u0091 \\\"\b¾;<çÝ\u0092^^Ê\tW5×àS¬×_H\u000bÂ6_âã\u00ad|Yÿ\u0004k0ïãp¯äZw\u0006û1dýé¨\u0083[\u0012\u0007\u00852\u0010þ\u0090©\u0012U\u0090\u0000\nÌ\u0087ÿ\u001e«\u0082V>\u0002§Í+ù¼¤,P²\u0003+Ï\u00adú8¦«QX\u001dÁÈ]ôÓ§NSÔ\u001eJÊ×õC¡Âl\\\u0018üËx÷å¢|nô\u0019rÅåðh¼ûod\u001béÆ\u0080ñ\u0013½\u009eh\t\u0014\u0092Ç\tó\u0096¾\u0014j\u0085\u0015\u0006Á¢\u008c?¸¿k+\u0017¯Â3\u008e\u00ad¹7e»\u0010'Ü¢\u008fC»Çf[\u0012×ÝO\u0089Æ´D`Ô\u0013NßÂ\u008a]¶þa{-êØp\u0084ö·scë.nÚø\u0085f°\u0019|\u0081/\u0011Û\u0096\u0086\u000e²\u0093}\f)\u0097Ô\u000f\u0080\u0087³\u001c\u007fº*=Ö¥\u00817M±x2$¤×+\u0083»N$z¡%@ÑÝ\u009cWHÉ{Y'ËÒV\u009eÀIAuß \u007fìõ\u009fdKôvz\"ííe\u0099íDzpæ#bî\u0003\u009a\u0093E\u001eq\u0088<\u0010è\u008c\u009b\u0011G\u0095r\u000f>\u009eé\u001c\u0095¾@?\fª?<ë¸\u00963B£\r 9¸ä*\u0090ØCA\u000fÙ:WæÒ\u0091M]Ä\bH4ÚçD\u0093Å^c\nû5qáè¬uXæ\u000bq7àâo®þYc\u0004\u001a0\u0087ã\u000b¯\u0097Z\u0015\u0006\u00931\u000eý\u0080¨\u0018T\u0081\u000783¡þ%ªµU4\u0001\u00adÌ1ø©«!W¹\u0002=ÎÝùR¥ÅPI\u001cÑÏFûÑ¦URÅ\u001dFÉÝô} ûSw\u001féÊuöæ¡vmì\u0018`Äÿ÷\u009f¢\u001dn\u009a\u0019\u000bÅ\u009að\u0016¼\u0090o\u0003\u001b\u0086Æ\u0019ò\u0086½7i¦\u0014;À°ó/¿¨j.\u0016´Á:\u008d ¸$dÀ\u0017YÃÑ\u008eIºÍeM\u0011ÃÜU\u0088Ù»@gþ\u0012aÞå\u0089tµó`m,íßk\u008bå¶ybý-\u009aØ\u0006\u0084\u0084·\u0015c\u0097.\u0012Ú\u008c\u0085\b±\u0083|\u001e(\u0088Û9\u0087§²7~µ)5Õ³\u0080(L©\u007f8+¢Ö^\u0082ÛMDyÞ$SÐÍ\u0083NOËzZ&ÄÑ@\u009døHftø'tÓû\u009erJèul!ûìa\u0098åK\u0080v\u001e\"\u0090í\t\u0099\u0091D\u000fp\u0083#\u0015ï\u0087\u009a\u000bF¢q<=ºè+\u0094³G0s¬>7ê§\u0095%A¢\fC8Òë^\u0097ÈBP\u000eÆ9QåÎ\u0090E\\Þ\u000fG;ÿæg\u0092ë]t\tõ4sàî\u0093`_ø\na5\u0018á\u0081¬\u0005X\u0094\u000b\u00107\u008dâ\u0011®\u0088Y\u0005\u0005\u00990\u001dü¼¯>[¥\u0006)2²ý'©±T5\u0000¦3 ÿ½ª]VÚ\u0001WÍÉøS¤ÍWV\u0003ÔÎEúÀ¥bQà\u001cyÈóûn§ðRm\u001eéÉzõä `S\u001a\u001f\u0086Ê\u001cö\u0092¡\u000fm\u008b\u0018\nÄ\u0094÷\u0004£\u0080n\u001d\u001a½Å:ñµ¼)h±\u001b-Ç¶ò(¾¡i?\u0015ßÀ]\u008cÝ¿KkÓ\u0016VÂÐ\u008dI¹ÆdY\u0010ÅÃy\u008fæº|fó\u0011oÝí\u0088o´ôgf\u0013êÞ}\u0089\u001dµ\u009c`\n,\u0090ß\u0019\u008b\u0093¶\u000bb\u0088-\u0000Ù\u009f\u0084=°¿c$/¿Ú6\u0086\u00ad±.}¯(:Ô£\u0087#³Ã~G*ØÕQ\u0081ÏLJxÄ+T×Å\u0082DNÝya%øÐs\u009céOm{ì&lÒõ\u009dyIàt\u0099'\u0001Ó\u0085\u009e\u0016J\u009bu\r!\u0088ì\t\u0098\u009aK\u0002w\u0081\"#î¾\u0099:E¨p2<¯ï(\u009b´F$r ==éÁ\u0094X@ÞsI?ÍêL\u0096ÃAU\rÙ8Gäþ\u0097aCå\u000es:óåm\u0091è\\l\bú;xçä\u0092\u009d]\u0006\t\u009a4\u001cà\u008f\u0093\u0013_\u0089\n\n6\u009bá\u001f\u00ad\u0085X?\u0004§75ã½®,Z²\u0005.1\u00adü8¨§[Y\u0007Á2EþÓ©VUÍ\u0000QÌÏÿC«ÙVA\u0002þÍ|ùå¤iP÷\u0003hÏñúi¦æQe\u001dýÈ\u0081û\u001f§\u0090R\t\u001e\u008dÉ\u000bõ\u008d \u0015l\u0085\u001f\u0002Ë¶ö!¢¥m3\u0019ºÄ-ð\u00ad£*o¯\u001a9Æ½ñ[½ÒhE\u0014ÉÇWóÇ¾QjÉ\u0015EÁÂ\u008c]¸ák~\u0017öÂi\u008eñ¹meë\u0010uÜù\u008ffº\u001ef\u0081\u0011\u0005Ý\u0092\u0088\u0013´\u008dg\u000f\u0013\u0083Þ\u001a\u008a\u0098µ\u0005a½,&Ø½\u008b3·¯b3.¨Ù*\u0085»°?|¤/_ÛÇ\u0086W²×}R)ÓÔW\u0080Ì³@\u007fß*\u007fÖÿ\u0081{Mëxo$ô×h\u0083÷N{zä%iÐ\u0003\u009c\u0087O\u0018{\u009dm*¡µô-\b¸_'\u0093¿¦9ú¿\t-]°\u0090!¤\u008aû\u000e\u000f\u0093B\u0001\u0096\u009b¥\u0005ù\u0080\f\u001d@\u0093\u0097\u000f«\u0094þh2÷Ac\u0095ý¨{üã3\u007fGý\u009ai®öýJ1ÑDM\u0098ß¯YãÜ6YJÃ\u0099M\u00adÉàU7+Kµ\u009e,Ò á=5»H9\u009c©Ó2ç¶:!N\u0089\u009d\u000fÑ\u009eä\u001c8\u0085O\u0007\u0083\u0081Ö\u0003ê\u00919\u000bMö\u0080tÔíë\u007f?ürd\u0086äÕgéó<ipí\u0087JÛÒîX\"Áq[\u0085ÅØBìÝ#LwÍ\u008aTÙ(í³ >t \u008b;ß¡\u0012?&½u,\u0089¨Ü\u000b\u0010\u0089'\u0010{\u009d\u008e\u0007Â\u0085\u0011\u0004%\u0086x\u0013\u008c\u0091Ã\b\u0017ò*o~í\u008d|Áú\u0014{(å\u007fc³éÆw\u001aé)U}×°CÄÝ\u001bY/Ãb_¶ÂÅM\u0019Ö,²c2·\u00adÊ?\u001e¹-0a¹´#È®\u001f(Sµf\u0017º\u0091É\u0019\u001d\u0081P\u001bd\u0087»\u0006Ï\u009d\u0002\u000fV\u0088e\b¹éÌt\u0000÷W`kû¾bòÿ\u0001bUèhv¼ÕóR\u0007ÍZCnÚ½YñÙ\u0004@XÈoP£Ôö·\u00056Y¬l  »÷!\u000b¸^<\u0092¯¡,õ´\b\b\\\u0093\u0093\u0017§\u0080ú\u0011\u000e\u009a]\u0002\u0091\u0083¤\fø\u0096\u000ftCõ\u0096mªýùy\rä@x\u0094á«sÿñ2hFß\u0095O©ÔüZ0ÆGZ\u009bÆ®AâÒ1HEÀ\u0098©¯/ã½6<J¥\u0099;\u00ad¢à(4±K7\u009f\u0096Ò\u001c".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1518);
        ToggleMessageCompanion = cArr;
        WakelockPlusApi = -8341348116773404755L;
    }

    public final void ColorUtils(Context p0, PublishSubject<RaspDetectionReport> p1) {
        ColorUtilsCompanion(zznx.ColorUtils(), new Object[]{this, p0, p1}, 1588921660, -1588921658, zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils());
    }

    private final void IsEnabledMessageCompanion(PublishSubject<RaspDetectionReport> p0, int p1, int p2) {
        ColorUtilsCompanion(zznx.ColorUtils(), new Object[]{this, p0, Integer.valueOf(p1), Integer.valueOf(p2)}, 30460525, -30460525, zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils());
    }

    private static final void ColorUtils(PublishSubject publishSubject, int i, int i2) {
        ColorUtilsCompanion(zznx.ColorUtils(), new Object[]{publishSubject, Integer.valueOf(i), Integer.valueOf(i2)}, 2094574993, -2094574992, zznx.ColorUtils(), zznx.ColorUtils(), zznx.ColorUtils());
    }

    static {
        byte[] bArr = new byte[878];
        System.arraycopy("\\\u0089\u009aÇò\tñ\u0002\u0005\u00045·\f\u0003íHàÝú\nù\u0000(Î\u0010öùè\u000eõ,Ó\u0002\u0001\u0019Þ\u0001\bú\u0006\bê\u00142Á\nò\u00068ÚÞ\u0001\bú\u0006ò\tñ\u0002\u0005\u00045Æô\u0010ð\u0007þ\u0005ïDêÓ\u0002üüî\n\u0004ò\tñ\u0002\u0005\u00045¹\u000eì\u0003EÙîì\u0003\u001eà\nüø\níþ*Ú\tþì(è\bê\u00142Á\nò\u00068êÚ\u0006î\u001eíóû\u000fö\nýò\tñ\u0002\u0005\u00045·\f\u0003íH×ì\u0003í\u0001ð/Þþ\u0004ë\b÷ éî\u0014ò\tñ\u0002\u0005\u00045·\f\u0003íH×ì\u0003í3Ó\u0000\u0007ü\u0001ñ\u0002\u0010ì\nù\u0000\u0001ð\u001fäù\u0011ú\u0014æüþ\u0001ð#Ý\fñÿ\r\u0000\u0010Þ\u0012ì\u000e Î\u0002\u0010ì\nù\u0000\u0002\u0003\u0002ô\bê\u00142Á\nò\u00068äÚù\u000eý\u0001ò\u0014ôö\u000f\u0015èúù\u001dôôö\u000f\bê\u00142Á\nò\u00068äÜÿ\u0006ý\u0005ô*Î\nñ\u0007\u0007öù.Ì\u0014ýôû\nù\u0000\bê\u00142Á\nò\u00068äÚ\tþì(Ù\u0000$è#Òù\u0006\tð-Ì\u0014ýôû\nù\u0000\bê\u00142Á\nò\u00068ßØ\u0007\nüò+Öü\u0004\u000bì.Ì\u0014ýôû\nù\u0000\bê\u00142Á\nò\u00068êÖ\níÿ/áíþ.Ì\u0014ýôû\nù\u0000\u0001ð ïð\u0002\u0002ÿ%Ó\b\u0005î\nù\u0000ò\tñ\u0002\u0005\u00045Æô\u0010ð\u0007þ\u0005ïDÉñ\u0010é\u0015þõ\u00066éÑ\u0010é\u0015þõ\u0006\fñ\u0003\u0002õ\u0010\u0015Þ\u000eýùôúò\tñ\u0002\u0005\u00045¹\u000eì\u0003EìÒ\tñ\u0002\u0005\u0004 Ú\u0006î\u0010ýî\u000eò\u0001ð&ãöÿ\u0002üò\tñ\u0002\u0005\u00045¶\r\u0004ü\u0001ðEèÌ\u0007\u000eò\t\u0002þõ\u0006\u0018âõþ\u001dì\u0003í\u0001ð#îý÷\u0005\u0000\u0013àû\tô\nù\u0000*Úþü\u0007\u0001ð#îý÷\u0005\u0000\u0013àû\tô\nù\u0000&Ô\u0002ù\u0004\bê\u00142Á\nò\u00068Øæúý\u0004ÿ\u0000üý\u000e\u0000\u0014Þ\nò\u0010ì\nù\u0000(Ì\u0014ýôû\nù\u0000\bê\u00142Á\nò\u00068äÜÿ\u0006ý\u0005ô\u0018Þ\u0012ì\u000e\u001fÌ\u0014ýôû\nù\u0000\bê\u00142Á\nò\u00068èÌ\u0014ýôû\nù\u0000ú\tþì(è\u0001ð$èÿò\rð2Úñ\u000eò\fñ\u0003\u0002õ\u0010\u0011éî\u0014ô\fÿöò\tñ\u0002\u0005\u00045¾ûDÚÙ\u0005þ\u000e÷)Öü\u000b÷ø\nðü\r\u0000\u0011ì\u0003ô÷\nû\u0007\bê\u00142Á\nò\u00068ÛÜ\u0006ù\nû\u0007\u001fÌ\u0014ýôû\nù\u0000\bê\u00142Á\nò\u00068ßØ\bÿ\u001bà\u0005úù\u000eò,Ì\u0014ýôû\nù\u0000\u0001ð'Ü\u0000\u0006\u0016Ý\fñÿ\u001eêû\u0007õù\u0000ò\tñ\u0002\u0005\u00045¹\u000eø\u0006ô\u0007ø\u0000ôJÊþö\u000b2êÞö\u000b\u001dÝøÿ\u001fÜ\u000b\u0001ì\nù\u0000ó\u0000÷\u0010òý\"Û\u0013îý í\u0001\u000eä*Þ\u0001\u001eÞýô\fÿñò\tñ\u0002\u0005\u00045·\f\u0003íHâåë3Î\u0010öùþü\u0004\u000bô\u0002î\u0014\u0017çð\u0012\rÞ\u0012ì\u000e".getBytes("ISO-8859-1"), 0, bArr, 0, 878);
        WakelockPlusApiCompanion = bArr;
        ToggleMessage = 16;
        IsEnabledMessage();
        ColorUtilsCompanion = 0;
        IsEnabledMessageCompanion = 1;
        FlutterError = 0;
        ColorUtils = 1;
        RootDetection rootDetection = new RootDetection();
        int i = IsEnabledMessageCompanion;
        int i2 = (i & 12) + (i | 12);
        int i3 = (i2 ^ (-1)) + (i2 << 1);
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        INSTANCE = rootDetection;
        if (i5 != 0) {
            throw null;
        }
        int i6 = i4 & 111;
        int i7 = (((i4 ^ 111) | i6) << 1) - ((~i6) & (i4 | 111));
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0523, code lost:
    
        if (r5 >= 40) goto L103;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x051d  */
    /* JADX INFO: renamed from: $r8$lambda$jjFSOmb71uh4-5ncpU6LwpQCidM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void m86$r8$lambda$jjFSOmb71uh45ncpU6LwpQCidM(io.reactivex.subjects.PublishSubject r25, int r26, int r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1486
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.security.RootDetection.m86$r8$lambda$jjFSOmb71uh45ncpU6LwpQCidM(io.reactivex.subjects.PublishSubject, int, int):void");
    }
}
