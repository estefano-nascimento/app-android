package x;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import o.ArtificialStackFrames;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes6.dex */
public final class j {
    private static int ColorUtils;
    private static long ColorUtilsCompanion;
    public static final HashMap<String, String> IsEnabledMessage;
    private static char[] IsEnabledMessageCompanion;
    private static final byte[] $$a = {46, 4, -30, -61};
    private static final int $$b = 20;
    private static int $10 = 0;
    private static int $11 = 1;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int FlutterError = 0;

    /* JADX WARN: Removed duplicated region for block: B:20:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(byte r6, int r7, short r8) {
        /*
            int r8 = r8 * 3
            int r8 = 4 - r8
            int r6 = r6 * 3
            int r0 = r6 + 1
            int r7 = r7 * 3
            int r7 = 101 - r7
            byte[] r1 = x.j.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L17
            r3 = r8
            r4 = r2
            r8 = r6
            goto L2b
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L25:
            r3 = r1[r8]
            r5 = r8
            r8 = r7
            r7 = r3
            r3 = r5
        L2b:
            int r7 = -r7
            int r7 = r7 + r8
            int r8 = r3 + 1
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: x.j.$$c(byte, int, short):java.lang.String");
    }

    private static void a(int i, int i2, char c, Object[] objArr) throws Throwable {
        int i3 = 2 % 2;
        ArtificialStackFrames artificialStackFrames = new ArtificialStackFrames();
        long[] jArr = new long[i];
        artificialStackFrames.IsEnabledMessage = 0;
        int i4 = $10 + 27;
        $11 = i4 % 128;
        int i5 = i4 % 2;
        while (artificialStackFrames.IsEnabledMessage < i) {
            int i6 = artificialStackFrames.IsEnabledMessage;
            try {
                Object[] objArr2 = {Integer.valueOf(IsEnabledMessageCompanion[i2 + i6])};
                Object objColorUtils = ICustomTabsService.ColorUtils(749395485);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = b;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (Color.blue(0) + 46918), KeyEvent.normalizeMetaState(0) + 1682, 33 - TextUtils.getCapsMode("", 0, 0), -686210087, false, $$c(b, b2, b2), new Class[]{Integer.TYPE});
                }
                Object[] objArr3 = {Long.valueOf(((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue()), Long.valueOf(i6), Long.valueOf(ColorUtilsCompanion), Integer.valueOf(c)};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1912295340);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 + 1);
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.lastIndexOf("", '0')), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 2638, (ViewConfiguration.getScrollBarSize() >> 8) + 42, -1974939032, false, $$c(b3, b4, (byte) (b4 - 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i6] = ((Long) ((Method) objColorUtils2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {artificialStackFrames, artificialStackFrames};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(1612511129);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), 5126 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 79, -1683002787, false, "d", new Class[]{Object.class, Object.class});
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
            int i7 = $11 + 113;
            $10 = i7 % 128;
            if (i7 % 2 != 0) {
                cArr[artificialStackFrames.IsEnabledMessage] = (char) jArr[artificialStackFrames.IsEnabledMessage];
                Object[] objArr5 = {artificialStackFrames, artificialStackFrames};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(1612511129);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-16777216) - Color.rgb(0, 0, 0)), 5124 - Process.getGidForName(""), Gravity.getAbsoluteGravity(0, 0) + 79, -1683002787, false, "d", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
                int i8 = 44 / 0;
            } else {
                cArr[artificialStackFrames.IsEnabledMessage] = (char) jArr[artificialStackFrames.IsEnabledMessage];
                try {
                    Object[] objArr6 = {artificialStackFrames, artificialStackFrames};
                    Object objColorUtils5 = ICustomTabsService.ColorUtils(1612511129);
                    if (objColorUtils5 == null) {
                        objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), (ViewConfiguration.getTapTimeout() >> 16) + 5125, 79 - ExpandableListView.getPackedPositionType(0L), -1683002787, false, "d", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils5).invoke(null, objArr6);
                } catch (Throwable th2) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 == null) {
                        throw th2;
                    }
                    throw cause2;
                }
            }
        }
        objArr[0] = new String(cArr);
    }

    static void IsEnabledMessageCompanion() {
        char[] cArr = new char[1794];
        ByteBuffer.wrap("3\u001dINÇ¬\\\u001cÚFP±í\u0015k~á¯~\rôyr£\u008f\r\u0005i\u0083Û\u0018\u0002\u0096r,Þ©\u0005'w½Ô:?°xÎËK5Á}_ÀÔ5R\u0086èÁe+ã\u008byúö+\f\u008c\u008aú\u0007#\u009d\u008d\u001bè\u0090\\.\u0080¤í!^¿\u009f5â²\\È FæÃOY½×ülMê»g\u0001ýL{ªð\n\u000e@\u0084 \u0001\u000f\u009f{\u0015¥\u0092\b(k¦Ø#\u0000¹l7ÛL\u001eÊl@ÝÝ#[gÑÍn1äabÖÿ1u\u0095óÛ\b/\u0086\u0099\u001cÉ\u00997\u0017\u0093\u00adý*$ \u0093>ÿ»$1\u0094OöÄZB\u0099ØíUUÓ½iõæU|»úþwL\u008d´\n\u0017\u0080Z\u001e·\u009b\u0004\u0011B¯¨$\u0016¢`8¢µ\u00073eI¤Æ\f\\nÚÜW\fískÒà\u0000~tôÛq<\u008fy\u0005Í\u00822\u0018\u0082\u0096È\u00134©\u0087'Ã¼/:\u0090°ãÍ.K\u00993\u0016IAÇ¬\\\u0019ÚBP±í\u001dkváº~\u0010ôyrª\u008f\u0016\u0005}\u0083Ô\u0018\u001b\u0096o,Û©\u0007'w½Ö:9°xÎÊK1Á}_ÎÔ1R\u0086èÀe.ã\u008byöö*\f\u008c\u008aø\u0007#\u009d\u0091\u001bõ\u0090^.\u008f¤í!P¿\u00815ö²SÈ¼FûÃKY½×ülIê²g\u0001ýE{¦ð\n\u000eH\u0084 \u0001\u000f\u009fx\u0015\u00ad\u0092\u0010(p¦Ø#\u0015¹w7ÙL\u001eÊi@ÒÝ#[`Ñ×n$ä`bÍÿ)u\u009aóÃ\b2\u0086\u009e\u001cÈ\u00997\u0017\u0095\u00adú*8 \u0089>ð»=1\u008bOûÄFB\u0084ØðUVÓ¿iïæL|ºúãwQ\u008d³\n\u0017\u0080Z\u001e¶\u009b\u0011\u0011_¯«$\t¢~8®µ\u00123qI¦Æ\u0017\\sÚÜW\u0018ífkÓà\u001d~iôÒq>\u008fy\u0005Í\u00825\u0018\u009c\u0096Õ\u00138©\u009a'Þ¼$:\u00913\u001cIOÇ¬\\\u001aÚ@P¯í\bk~á ~\rôzrª\u008f\u0016\u0005w\u0083Ü\u0018\u001b\u0096h,Ð©\u001c'j½Ó:9°xÎÈK0Á}_ÉÔ2R\u0092èÙe%ã\u0095yâö(\f\u0095\u008aç\u0007#\u009d\u008c\u001bð\u0090C.\u0087¤ñ![¿\u009f5ë²UÈµFûÃIY¾×ülJê²g\u001dýX{¨ð\u0011\u000e]\u0084«\u0001\u001a\u009ff\u0015¤\u0092\n(k¦Û#\u000b¹l7ÜL\u001eÊd@ÓÝ#[cÑÒn$äabËÿ)u\u0099óÃ\b2\u0086\u0098\u001cÁ\u0099)\u0017\u008e\u00adú*! \u0093>ÿ»'1\u0094OñÄSB\u0099ØéUVÓ¢ièæP|½úþwL\u008dµ\n\u0016\u0080Z\u001e³\u009b\u001a\u0011_¯«$\u0014¢y8»µ\n3{I¼Æ\t\\pÚÁW\u0002íkkÊà\b~jôÏq;\u008fe\u0005Ä\u0082+\u0018\u009b\u0096À\u0013,©\u009d'Æ¼1:\u0097°úÍ:K\u0092Áÿ^?Ô\u0088Rý3\u001fIHÇµ\\\u0007ÚGPªí\bk~á¦~\u0018ôdr§\u008f\u000f\u0005i\u0083Ú\u0018\u0000\u0096r,ß©\t'w½Ö:!°bÎÈK*Ád_ÎÔ/R\u0098èÃe0ã\u0095y÷ö5\f\u0099\u008aü\u0007>\u009d\u008a\u001bñ\u0090C.\u0083¤÷!D¿\u00865ì²IÈ¹FæÃRY»×ælWê°g\u001fýX{\u00adð\u0012\u000e]\u0084©\u0001\u0011\u009fz\u0015¹\u0092\u000b(s¦Â#\r¹x7ÇL\u0003Êl@ÝÝ#[nÑÕn$äfbÍÿ)u\u009aóÄ\b2\u0086\u009e\u001cÇ\u00997\u0017\u0094\u00adü*8 \u0087>ò»=1\u0089OòÄFB\u008dØéUKÓ¿iéæQ|§úêwE\u008d¨\n\u001d\u0080C\u001e\u00ad\u009b\u001c\u0011C¯¶$\u0010¢{8»µ\u000b3}I¼Æ\u0002\\rÚÁW\u0000íjkÊà\u0004~hôÏq;\u008fg\u0005É\u0082+\u0018\u009f\u0096É\u00132©\u0087'Ã¼-:\u0096°ãÍ'K\u0093Áø3\u001fIIÇ¹\\\u0007ÚGP¯í\bkyá ~\rôyr¥\u008f\u0016\u0005s\u0083Õ\u0018\u001b\u0096g,Ú©\u001c'i½Û:!°eÎÏK0Á}_ËÔ5R\u0086èÀe%ã\u008byùö(\f\u008c\u008aò\u0007%\u009d\u0091\u001bõ\u0090^.\u0082¤í!\\¿\u00845ö²PÈ»FûÃNY¥×álWê²g\u0001ýE{\u00adð\u0013\u000e]\u0084\u00ad\u0001\u0013\u009ff\u0015¤\u0092\u000f(k¦ß#\b¹x7ÇL\u0003Êm@ÕÝ#[gÑÓn8ä\u007fbÃÿ0u\u0080óÏ\b(\u0086\u0085\u001cÂ\u0099\"\u0017\u008e\u00adú*  \u0093>ó»&1\u0094OûÄ\\B\u0099ØéU^Ó¢ièæQ|¹úþwI\u008d³\n\u0003\u0080E\u001e²\u009b\u0004\u0011@¯«$\t¢u8¥µ\u00123|I¥Æ\u0017\\sÚßW\u0001ískÒà\u0007~tôÛq:\u008fy\u0005Ä\u00824\u0018\u0082\u0096È\u00132©\u0099'Þ¼%:\u0094°ãÍ!K\u0090\u00adë×µYPÂæD¾ÎSsôõ\u0084\u007f[àñj\u008cì_\u0011ê\u009b\u0088\u001d \u0086ç\b\u0093²$7ü¹\u008b#/¤Á.\u009dP/ÕÏ_\u0094Á(JÉÌdv%ûØ}iç\u001ehÒ\u0092j\u0014\u001b\u0099Ú\u0003u\u0085\u0014\u000e«°y:\u0011¿¬!\u007f«\n,¨VBØ\u001f]®ÇAI\u0014ò«tOùäc¤å[nâ\u0090¡\u001aU\u009fï\u0001\u008f\u008bE\fñ¶\u008a8 ½é'\u008b©/ÒâT\u0096Þ.CßÅ\u009eO.ðØz\u009aü1aÕëam:\u0096Î\u0018d\u0082 \u0007Ó\u0089j3\u001d´ß>s \u0016%Ú¯rÑ\u0013Z£Ü}F\fË©MC÷\tx\u00adâFd\u001eé\u00ad\u0013@\u0094à\u001e¦\u0080L\u0005å\u008f½1Jºí<\u0088¦G+ñ\u00ad\u0082×@XöÂ\u008fD\"Éäs\u0091õ.~áà\u0095j-ïÄ\u0011\u0085\u009b3\u001cÌ\u0086~\b6\u008dÉ7{¹=\"Ö¤t.\u0000SÆÕm«ÖÑ\u0087_bÄÒB\u0084È\u007fuØó¶ytæÞl¶êe\u0017Ø\u009d¿\u001b\u0010\u0080Õ\u000e¥´\u001f1Ò¿¦%\u001b¢ï(£V\bÓäY©Ç\u0005LáÊQp\rýþ{Xá0nî\u0094B\u00122\u009fë\u0005_\u0083;\b\u0093¶N<#¹\u0092'L\u00ad8*\u0098PzÞ5[\u0088ÁqO2ô\u008cryÿÏe\u008bãchÝ\u0096\u0093\u001co\u0099Þ\u0007¨\u008dh\nÀ°¥>\u0011»Æ!¿¯\tÔÍR¢Ø\u001fEíÃªI\u001döê|©ú\u0006gçíSk\u000f\u0090ü\u001eR\u0084\r\u0001ù\u008fY51²ö8B¦>#ó©C×9\\\u0088ÚC@&Í\u0085Ksñ$~\u0082ävb0ï\u0081\u0015f\u0092×\u0018\u008a\u0086c\u0003ß\u0089\u00847x¼Ó:· u-Æ«´Ñr^ÌÄ B\u0012ÏÊu½ó\u001bxÇæºl\u001céô\u0017·\u009d\n\u001aù\u0080L\u000e\u0006\u008bþ1S¿\u0010$â¢[(63\u0018IIÇ¬\\\u0013ÚEP±í\u0016kzáº~\u0014ôpr¿\u008f\u000b\u0005t\u0083Ø\u0018\u001b\u0096f,Ü©\u001c'o½×:!°`ÎÇK*Ác_ÌÔ/R\u0092èÃe0ã\u0092y÷ö5\f\u0097\u008aü\u0007>\u009d\u008c\u001bõ\u0090^.\u009a¤õ!X¿\u009f5ë²QÈ FáÃHY¥×ãlKê®g\u001eýG{³ð\u0017\u000eA\u0084©\u0001\u000f\u009fx\u0015¢\u0092\u0010(~¦Ú#\u0015¹r7ÇL\u0003Êl@ÐÝ#[dÑÖn$äbbËÿ7u\u0080óÆ\b,\u0086\u009d\u001cÜ\u0099*\u0017\u0092\u00adþ*8 \u0089>ö»=1\u008bOðÄFB\u0087ØéUKÓºiéæL|²úæwQ\u008d²\n\u0003\u0080A\u001e³\u009b\u0004\u0011F¯\u00ad$\t¢u8£µ\u00123~I¼Æ\u000f\\qÚÁW\u0005ímkÓà\u001d~lô×q&\u008f`\u0005É\u0082+\u0018\u0097\u0096Ì\u0013,©\u0099'Â¼1:\u0095°þÍ 3\u0016IAÇ¬\\\u001eÚCP±í\u001ckcá£~\u0010ôdrª\u008f\u000e\u0005i\u0083Õ\u0018\u0006\u0096r,ß©\u0003'w½Õ:5°xÎÊK1Á}_ÊÔ/R\u009bèÇe*ã\u008by÷ö \f\u008c\u008aò\u0007>\u009d\u008c\u001bõ\u0090Z.\u009a¤ð!X¿\u00825ö²PÈ¾FûÃLY°×ülJê²g\u001eýX{¦ð\u0016\u000e]\u0084¬\u0001\u0010\u009ff\u0015¦\u0092\r(k¦Ö#\b¹l7ßL\nÊq@ÖÝ?[zÑÙn8ä\u007fbÍÿ3u\u0080óÆ\b/\u0086\u009f\u001cÜ\u0099.\u0017\u0094\u00adá*- \u0093>ÿ»'1\u0094O÷Ä_B\u0099ØèUPÓ¢ièæR|ºúþwI\u008d´\n\u0003\u0080O\u001e\u00ad\u009b\u0019\u0011A¯¶$\u0016¢~8»µ\u00063|I¼Æ\u0002\\pÚÁW\u0003ískÞà\u0002~tô×q9\u008fy\u0005Ä\u00823\u0018\u0082\u0096Ê\u001313\u001fIIÇ°\\\u0007ÚDP¬í\bk~á¦~\u0017ôdr¤\u008f\u0003\u0005i\u0083Ý\u0018\u0006\u0096m,Å©\b'o½Î:<°`ÎÓK7Ác_ÎÔ/R\u009eèÁe0ã\u0096yüö5\f\u0091\u008aû\u0007$\u009d\u0091\u001bõ\u0090^.\u008f¤í!Y¿\u00865ö²TÈ¼FîÃRY¸×âlIê®g\u0018ý@{³ð\u0011\u000eI\u0084´\u0001\u001b\u009fx\u0015¹\u0092\n(\u007f¦Â#\u000b¹y7ÇL\u0003Ên@ÈÝ:[fÑÍn:ä\u007fbÃÿ6u\u0080óÎ\b/\u0086\u0085\u001cÅ\u0099*\u0017\u008e\u00adÿ*' \u0093>ò»'1\u0094OûÄ]B\u0099ØíUVÓ·iõæX|¼úþwL\u008d¶\n\u001e\u0080Z\u001e²\u009b\u0019\u0011_¯¯$\t¢~8¯µ\u00123}I¤Æ\u0017\\wÚßW\u0018ínkÖà\u0007~tôÛq3\u008fy\u0005Í\u00825\u0018\u009a\u0096Õ\u00138©\u009a'Þ¼+:\u0095°ãÍ$K\u0097Áä^\"Ô\u0088Rö±kË0EÐÞbX:ÒÍoié\u0002cÓüqv\u0000ðÜ\rj\u0087\n\u0001¡\u009ag\u0014\u0013®§+y¥\u000b?«¸I2\u0004L°ÉMC\u0001Ý½VLÐúj¼çTa÷û\u0086tU\u008eð\b\u0086\u0085^\u001fø\u0099\u0094\u0012\"¬û&\u0088£8=ú·\u009405JÃÄ\u009eA.ÛÌU\u0098î+hÏåa\u007f:ùÏrk\u008c:\u0006È\u0083l\u001d\u0006\u0097Å\u0010rª\u0003$¾¡t;\rµ¡ÎbH\u0019Â«__Ù\u0019S¨ìXf\u001cà±}U÷áqº\u008aU\u0004ù\u009e´\u001bR\u0095ò/\u0083¨]\"ï¼\u008b9]³ðÍ\u0093F'ÀûZ\u0097×7QÊë\u0092d0þÄx\u0096õ-\u000fÁ\u0088k\u0002&\u009cÏ\u0019m\u0093#-×¦i \u0007ºÇ7z±\u0006ËÀDvÞ\u000eX¤Õdo\u0011é¶byü\u0010v³óE\r\u001e\u0087¬\u0000M\u009aâ\u0014©\u0091N+ã¥¢>X¸è2\u009fO[ÉìC\u0080ÜCVÿÐ\u008bäL\u009e\u001c\u0010ÿ\u008bI\r\u0010\u0087ÿ:[¼.6ö©^#(¥óXEÒ\"T\u008eÏHA5û\u0082~Oð0j\u0080írg3\u0019\u009e\u009cy\u00161\u0088\u009b\u0003|\u0085É?\u008a²~4Å®®!fÛÀ]©ÐmJßÌ§G\u000bùÉs¥ö\fhÌâ¾e\u0000\u001fó\u0091µ\u0014\u001f\u008eê\u0000¯»\u001e=é°R*\u0016¬þ'AÙ\u000eSøÖCH5ÂóEZÿ8q\u0084ôXn?à\u008b\u009bM\u001d<\u0097\u0087\np\u008c<\u0006\u008a¹w31µ\u009c(z¢Í$\u0090ßaQÃË\u008fN}ÀÃz²ýswÜé¹lsæß\u0098¼\u0013\u000e\u0095Õ\u000f£\u0082\u0005\u0004ï¾¦1\u0006«á-\u00ad \u001fZïÝPW\u0013ÉêLWÆ\u0011xûó@u3ïðbAä.\u009eû\u0011D\u008b&\r\u0087\u0080K:=¼\u00857V©'#\u0081¦iX4Ò\u0083UaÏÑA\u009cÄd~Ôð\u0098k}øx\u0082,\fÌ\u0097x\u0011$\u009bÑ&u \u001e*Úµp?\u0018¹ÄDvÎ\u0014H¾Óa]\u0012ç¸bdì\u0017v³ñ_{\u0006\u0005³\u0080W\n\u0000\u0094¡\u001fO\u0099ý#§®P(ö²\u0082=OÇ÷A\u0087ÌCVëÐ\u0088[>åîo\u008dê<tÿþ\u008by4\u0003Ü\u008d\u009b\b,\u0092Ñ\u001c\u009c§(!Ñ¬a6!°Ë;jÅ\"OÀÊoT\u001eÞÁYpã\u001em·èur\u0011ü»\u0087d\u0001\u0011\u008bµ\u0016]\u0090\u0004\u001a\u00ad¥Y/\u0001©©4I¾ý8£ÃRMú×¡RWÜóf\u009báXkîõ\u0097pGúô\u0084\u0095\u000f=\u0089ù\u0013\u0089\u009e3\u0018Â¢\u008e-6·Ç1\u0085¼,FÈÁ~K&ÕÓPdÚ+dÃïii\u001dóÀ~rø\u001d\u0082Æ\rw\u0097\u0013\u0011¼\u009ca&\u0013 ³+hµ\u0014?²ºXD\u0004Î°I^Óÿ]µØQbÿì¾wEñô{\u0083\u0006G\u0080ó\n\u009c\u0095_\u001fï\u0099\u0090".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1794);
        IsEnabledMessageCompanion = cArr;
        ColorUtilsCompanion = -8854821527855871623L;
    }

    public static String ColorUtils(String str, String str2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        try {
            String str3 = IsEnabledMessage.get(str);
            if (str3 != null) {
                List listSplit$default = StringsKt.split$default((CharSequence) str2, new String[]{","}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    int i2 = ToggleMessageCompanion + 51;
                    Messages_gKt = i2 % 128;
                    int i3 = i2 % 2;
                    arrayList.add(Byte.valueOf(Byte.parseByte(StringsKt.trim((CharSequence) it.next()).toString())));
                }
                List listSplit$default2 = StringsKt.split$default((CharSequence) str3, new String[]{","}, false, 0, 6, (Object) null);
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default2, 10));
                Iterator it2 = listSplit$default2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Byte.valueOf(Byte.parseByte(StringsKt.trim((CharSequence) it2.next()).toString())));
                }
                str2 = y4.IsEnabledMessage(arrayList2, arrayList);
                int i4 = Messages_gKt + 125;
                ToggleMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        } catch (Exception unused) {
        }
        return str2;
    }

    static {
        ColorUtils = 1;
        IsEnabledMessageCompanion();
        Object[] objArr = new Object[1];
        a(139 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), KeyEvent.getDeadChar(0, 0), (char) Gravity.getAbsoluteGravity(0, 0), objArr);
        Pair pair = TuplesKt.to("ㅊ", ((String) objArr[0]).intern());
        Object[] objArr2 = new Object[1];
        a(TextUtils.lastIndexOf("", '0', 0) + 136, KeyEvent.getDeadChar(0, 0) + TsExtractor.TS_STREAM_TYPE_DTS, (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr2);
        Pair pair2 = TuplesKt.to("あ", ((String) objArr2[0]).intern());
        Object[] objArr3 = new Object[1];
        a((ViewConfiguration.getEdgeSlop() >> 16) + 142, (ViewConfiguration.getScrollBarSize() >> 8) + 273, (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), objArr3);
        Pair pair3 = TuplesKt.to("え", ((String) objArr3[0]).intern());
        Object[] objArr4 = new Object[1];
        a((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 139, 416 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) KeyEvent.normalizeMetaState(0), objArr4);
        Pair pair4 = TuplesKt.to("す", ((String) objArr4[0]).intern());
        Object[] objArr5 = new Object[1];
        a(138 - (ViewConfiguration.getScrollBarSize() >> 8), 554 - TextUtils.getOffsetBefore("", 0), (char) ((Process.getThreadPriority(0) + 20) >> 6), objArr5);
        Pair pair5 = TuplesKt.to("⾹", ((String) objArr5[0]).intern());
        Object[] objArr6 = new Object[1];
        a((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 139, Gravity.getAbsoluteGravity(0, 0) + 692, (char) (TextUtils.getTrimmedLength("") + 40700), objArr6);
        Pair pair6 = TuplesKt.to("〩", ((String) objArr6[0]).intern());
        Object[] objArr7 = new Object[1];
        a(TextUtils.getCapsMode("", 0, 0) + 136, 829 - TextUtils.lastIndexOf("", '0', 0, 0), (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 39118), objArr7);
        Pair pair7 = TuplesKt.to("ﾓ", ((String) objArr7[0]).intern());
        Object[] objArr8 = new Object[1];
        a(137 - (ViewConfiguration.getTouchSlop() >> 8), 966 - KeyEvent.getDeadChar(0, 0), (char) (TextUtils.lastIndexOf("", '0', 0) + 1), objArr8);
        Pair pair8 = TuplesKt.to("女", ((String) objArr8[0]).intern());
        Object[] objArr9 = new Object[1];
        a((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 131, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1103, (char) TextUtils.getOffsetAfter("", 0), objArr9);
        Pair pair9 = TuplesKt.to("子", ((String) objArr9[0]).intern());
        Object[] objArr10 = new Object[1];
        a(142 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), ImageFormat.getBitsPerPixel(0) + 1235, (char) Color.argb(0, 0, 0, 0), objArr10);
        Pair pair10 = TuplesKt.to("ア", ((String) objArr10[0]).intern());
        Object[] objArr11 = new Object[1];
        a((ViewConfiguration.getTapTimeout() >> 16) + 142, Drawable.resolveOpacity(0, 0) + 1376, (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 33404), objArr11);
        Pair pair11 = TuplesKt.to("や", ((String) objArr11[0]).intern());
        Object[] objArr12 = new Object[1];
        a(ImageFormat.getBitsPerPixel(0) + TsExtractor.TS_STREAM_TYPE_E_AC3, 1518 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (55122 - TextUtils.lastIndexOf("", '0', 0)), objArr12);
        Pair pair12 = TuplesKt.to("げ", ((String) objArr12[0]).intern());
        Object[] objArr13 = new Object[1];
        a(((byte) KeyEvent.getModifierMetaStateMask()) + 143, TextUtils.getOffsetBefore("", 0) + 1652, (char) (52064 - View.combineMeasuredStates(0, 0)), objArr13);
        IsEnabledMessage = MapsKt.hashMapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, TuplesKt.to("サ", ((String) objArr13[0]).intern()));
        int i = FlutterError + 83;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
