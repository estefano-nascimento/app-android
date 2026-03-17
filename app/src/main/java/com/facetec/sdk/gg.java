package com.facetec.sdk;

import android.graphics.Color;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class gg extends fd<Number> {
    private static final fb c = a((fa) fc.LAZILY_PARSED_NUMBER);
    private final fa a;

    @Override // com.facetec.sdk.fd
    public final /* synthetic */ void a(gu guVar, Number number) throws IOException {
        guVar.e(number);
    }

    private gg(fa faVar) {
        this.a = faVar;
    }

    private static fb a(fa faVar) {
        return new fb() { // from class: com.facetec.sdk.gg.5
            private static final byte[] $$a = null;
            private static final int $$b = 0;
            private static final byte[] $$c = null;
            private static final int $$d = 0;
            private static int $10;
            private static int $11;
            private static char[] a;
            private static int b;
            private static long d;
            private static int e;

            /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static java.lang.String $$e(short r5, short r6, short r7) {
                /*
                    int r5 = r5 * 2
                    int r5 = 4 - r5
                    int r6 = r6 * 3
                    int r6 = 1 - r6
                    int r7 = r7 + 102
                    byte[] r0 = com.facetec.sdk.gg.AnonymousClass5.$$c
                    byte[] r1 = new byte[r6]
                    r2 = 0
                    if (r0 != 0) goto L14
                    r4 = r5
                    r3 = r2
                    goto L24
                L14:
                    r3 = r2
                L15:
                    byte r4 = (byte) r7
                    r1[r3] = r4
                    int r3 = r3 + 1
                    if (r3 != r6) goto L22
                    java.lang.String r5 = new java.lang.String
                    r5.<init>(r1, r2)
                    return r5
                L22:
                    r4 = r0[r5]
                L24:
                    int r5 = r5 + 1
                    int r7 = r7 + r4
                    goto L15
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gg.AnonymousClass5.$$e(short, short, short):java.lang.String");
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002c). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static void g(short r6, short r7, int r8, java.lang.Object[] r9) {
                /*
                    int r7 = r7 + 4
                    byte[] r0 = com.facetec.sdk.gg.AnonymousClass5.$$a
                    int r6 = 101 - r6
                    int r8 = r8 * 2
                    int r1 = 1 - r8
                    byte[] r1 = new byte[r1]
                    r2 = 0
                    int r8 = 0 - r8
                    if (r0 != 0) goto L14
                    r3 = r7
                    r4 = r2
                    goto L2c
                L14:
                    r3 = r2
                L15:
                    byte r4 = (byte) r6
                    r1[r3] = r4
                    if (r3 != r8) goto L22
                    java.lang.String r6 = new java.lang.String
                    r6.<init>(r1, r2)
                    r9[r2] = r6
                    return
                L22:
                    int r7 = r7 + 1
                    r4 = r0[r7]
                    int r3 = r3 + 1
                    r5 = r3
                    r3 = r7
                    r7 = r4
                    r4 = r5
                L2c:
                    int r6 = r6 + r7
                    r7 = r3
                    r3 = r4
                    goto L15
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gg.AnonymousClass5.g(short, short, int, java.lang.Object[]):void");
            }

            static void init$0() {
                $$a = new byte[]{5, 107, 51, 106};
                $$b = 15;
            }

            static void init$1() {
                $$c = new byte[]{80, 103, -1, -67};
                $$d = 195;
            }

            @Override // com.facetec.sdk.fb
            public final <T> fd<T> d(eo eoVar, gw<T> gwVar) {
                e = (b + 79) % 128;
                if (gwVar.a() != Number.class) {
                    return null;
                }
                gg ggVar = gg.this;
                e = (b + 125) % 128;
                return ggVar;
            }

            private static void f(char c2, int i, int i2, Object[] objArr) throws Throwable {
                hh hhVar = new hh();
                long[] jArr = new long[i2];
                hhVar.e = 0;
                while (hhVar.e < i2) {
                    int i3 = hhVar.e;
                    try {
                        Object[] objArr2 = {Integer.valueOf(a[i + i3])};
                        Object objD = al.d(-719238807);
                        if (objD == null) {
                            char cNormalizeMetaState = (char) (KeyEvent.normalizeMetaState(0) + 45150);
                            int iIndexOf = TextUtils.indexOf("", "");
                            int packedPositionType = ExpandableListView.getPackedPositionType(0L);
                            byte b2 = (byte) ($$c[2] + 1);
                            byte b3 = b2;
                            objD = al.c(cNormalizeMetaState, 2150 - iIndexOf, packedPositionType + 24, 1926116241, false, $$e(b2, b3, (byte) (b3 + 3)), new Class[]{Integer.TYPE});
                        }
                        Object[] objArr3 = {Long.valueOf(((Long) ((Method) objD).invoke(null, objArr2)).longValue()), Long.valueOf(i3), Long.valueOf(d), Integer.valueOf(c2)};
                        Object objD2 = al.d(671690243);
                        if (objD2 == null) {
                            char mirror = (char) ('0' - AndroidCharacter.getMirror('0'));
                            int iGreen = Color.green(0);
                            int maximumFlingVelocity = ViewConfiguration.getMaximumFlingVelocity();
                            byte[] bArr = $$c;
                            byte b4 = (byte) (bArr[2] + 1);
                            objD2 = al.c(mirror, 1834 - iGreen, (maximumFlingVelocity >> 16) + 24, -1880730373, false, $$e(b4, b4, (byte) bArr.length), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                        }
                        jArr[i3] = ((Long) ((Method) objD2).invoke(null, objArr3)).longValue();
                        Object[] objArr4 = {hhVar, hhVar};
                        Object objD3 = al.d(898558648);
                        if (objD3 == null) {
                            char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                            char mirror2 = AndroidCharacter.getMirror('0');
                            int gidForName = Process.getGidForName("");
                            byte b5 = (byte) ($$c[2] + 1);
                            byte b6 = b5;
                            objD3 = al.c(scrollBarFadeDuration, mirror2 + 2293, 23 - gidForName, -1839099840, false, $$e(b5, b6, b6), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objD3).invoke(null, objArr4);
                        $10 = ($11 + 63) % 128;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                }
                char[] cArr = new char[i2];
                hhVar.e = 0;
                while (hhVar.e < i2) {
                    $11 = ($10 + 41) % 128;
                    cArr[hhVar.e] = (char) jArr[hhVar.e];
                    Object[] objArr5 = {hhVar, hhVar};
                    Object objD4 = al.d(898558648);
                    if (objD4 == null) {
                        char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
                        int maximumDrawingCacheSize = ViewConfiguration.getMaximumDrawingCacheSize();
                        int doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout();
                        byte b7 = (byte) ($$c[2] + 1);
                        byte b8 = b7;
                        objD4 = al.c(maxKeyCode, (maximumDrawingCacheSize >> 24) + 2341, (doubleTapTimeout >> 16) + 24, -1839099840, false, $$e(b7, b8, b8), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objD4).invoke(null, objArr5);
                    $10 = ($11 + 19) % 128;
                }
                objArr[0] = new String(cArr);
            }

            static {
                init$1();
                $10 = 0;
                $11 = 1;
                init$0();
                e = 0;
                b = 1;
                char[] cArr = new char[2156];
                ByteBuffer.wrap("ô\u0099Ùç®¹s_@M\u0016ØûçÈ©\u009dzb\r0Í\u0005\u0082ê¢¿X\u008c1RÉ'\u0082ôAÙi®*|áA°\u0016Kû\u0005È/\u009eøc±¥\u0004\u0088zÿ$\"Â\u0011ÐGEªz\u00994Ìç3\u0090aPT\u001f»?îÅÝ½\u0003Yv\u000b¥Ë\u0088Îÿ -\u007f\u0010\u0000GÆª\u009c\u0099·l5AK6\u0015ëóØá\u008etcKP\u0005\u0005Öú¡¨a\u009d.r\u000e'ô\u0014\u008fÊx¿$lül5A\\6\tëöØá\u008e~cKP\r\u0005Çú«¨m\u009drr\u0001'Ä\u0014\u0090Êe¿,löAÓ6\u009däaÙ!\u008eõc\u00adP\u0096\u0006Rû\n¨ôl5AJ6\u0004ëæØá\u008ewcCPG\u0005Âúµ¨g\u009d-l5AJ6\u0004ëæØá\u008e`cMP\u0004\u0005\u009cú·¨z\u009d2r\u0016l5A\\6\u0014ëæØ¯\u008eac@PF\u0005àú\u0081¨E\u009d2r\u0010'Î\u0014¸Ê`¿>lþU\u0098xæ\u000f¼Ò\\á\u0002·\u0091Z§i§<oÃ\u001f\u0091Ì¤\u009eK\u00ad\u001eilhA@6^ëçØ¡\u008e|cPPG\u0005Àú¢¨l\u009d/r\t'Â\u0014\u0098Ê^¿$lúAÔ6ªäZÙ-\u008eçcèÿuÒ]¥CxúK¼\u001daðMÃZ\u0096Ýi¿;q\u000e2á\u0014´ß\u0087\u0085YC,9ÿçÒÉ¥·wGJ0\u001dúðöl5A\\6\tëöØº\u008evcIPF\u0005Þú®¨j\u009drr\n'Â\u0014\u009eÊo¿(l±AÓ6\u009a7a\u001a_m\u000e°ò\u0083¸Õrl5A\\6\tëöØº\u008evcIPF\u0005Ðú®¨f\u009drr\b'Î\u0014\u0091Êt¿\u001clÒA\u008d6\u009bä[Ù.\u008eácôP\u0081\u0006Xû\u0016¨ù\u009d¤st @ßyò\u0010\u0085EXºkö=:Ð\u0005ã\n¶\u009cIâ\u001b*.>ÁD\u0094\u0082§Ýy8\fPß\u009eòÁ\u0085ÉW\u0000j`=¨l5A\\6\tëöØº\u008evcIPF\u0005Þú®¨j\u009drr\n'Â\u0014\u009eÊo¿/lòAÕ6£äsÙ3\u008eæc¶P\u0092\u0006\u0019û\u000b¨âl5AK6\u0015ëóØá\u008e}cAP\u0004\u0005Çú ¨}\u009d8r\u0015'ßlhA@6^ëçØ»\u008ezcHP\r\u0005\u009cú¯¨g\u009d.r\u0012ltAJ6\u0011ëöØ«\u008e=cJP\f\u0005Æl5A_6\u0002ëêØ\u00ad\u008e<cBP\u0000\u0005Þú¢¨{\u009d$r\u0015'ß\u0014\u0099Êl¿9ltAJ6\u001dëðØ½\u008eulFAnlhA@6^ëõØ¼\u008e|c@P\u001c\u0005Ñú³¨&\u009d0r\u0007'Å\u0014\u0089Êg¿+lüAÔ6\u0080äLÙ&\u008eæ\u0007O*x],\u0080ÎljAJ6\u0002ëöØ§\u008e`cPPG\u0005Áú¾¨{\u009dsr\u0004'Ï\u0014ÒÊe¿/lýAÕ6\u0092ä\u0010Ù$\u008eäc¬PÌ\u0006Qû\u0019¨æ\u009d³sD K\u0015\u0001ÊÏ¿\u0090mbB@7\u0000ä×Ù¡\u008f{|7Q\u0015iDDd3,îØÝ\u0089\u008bNf~Ui\u0000ïÿ\u0090\u00adU\u0098]w*\"á\u0011üÏKº\u0001iÓDû3¼á>Ü\n\u008bÊf\u0082Uâ\u0003\u007fþ7\u00adÈ\u0098\u009dvj%e\u0010/Ïáº¾hHGn2.áùÜ\u0085\u008aUljAJ6\u0002ëöØ§\u008e`cPPG\u0005Áú¾¨{\u009dsr\u0004'Ï\u0014ÒÊe¿/lýAÕ6\u0092ä\u0010Ù1\u008eûc÷P\u0081\u0006Fû\u0011¦U\u008buü=!É\u0012\u0098D_©o\u009axÏþ0\u0081bDWL¸;íðÞí\u0000Zu\u0010¦Â\u008bêü\u00ad./\u0013\u000eDÄ©È\u009a±Ìi1$\"ý\u000fÝx\u0095¥a\u00960À÷-Ç\u001eÐKV´)æìÓä<\u0093iXZE\u0084òñ¸\"j\u000fBx\u0005ª\u0087\u0097¦Àl-`\u001e\u0018HÃµ\u008cljAJ6\u0002ëöØ§\u008e`cPPG\u0005Áú¾¨{\u009dsr\u0004'Ï\u0014ÒÊe¿/lýAÕ6\u0092ä\u0010Ù1\u008eûc÷P\u008f\u0006Yû\u001b½y\u0090Xç\n:è\t¨_`\\sq\u0019\u0006DÛ¬èë¾zS\u000f`@5\u0090Êô\u0098\"\u00ad~BSllAM6\u001fëýØ©\u008efcAP\u001a\u0005Æà\u008eÍçº²gMT\u0001\u0002ÍïòÜý\u0089ov\u000e$Ò\u0011\u008bþ¸«g\u0098(FÈ3\u009aà\u000bÍlº'hëU\u009c\u0002@ï\u0015Ü*\u008a¡w°$O\u0011\u001eÿÔ¬ò\u0099§F^3\u0007áÎÎì»£hmU\r\u0003\u009cð\u0083Ý½\u008aal5AY6\u0015ëëØª\u008e|cVPF\u0005Þú®¨j\u009dkrR'\u0084\u0014\u0094Êv¿elþAÕ6\u0091äWÙ,\u008eºc©P\u0090\u0006^û\u0015¨ì\u009d¤sb \u0002\u0015\u0006ÊÓ¿¡mtBJ7\u0019äÀÙê\u008fz|=l5AY6\u0015ëëØª\u008e|cVPF\u0005Þú®¨j\u009dkrR'\u0084\u0014\u0094Êv¿el÷A×6\u0096äQÙ.\u008eäc¶P\u0091\u0006Rû\n¨£\u009d¡sr B\u0015\u0015ÊÕ¿¸mcB\u000b7\u001däÜl5A\\6\tëöØº\u008evcIPF\u0005Þú®¨j\u009dkrR'\u0084\u0014\u009fÊm¿%lêAÄ6ªä_Ù*\u008eðcµP½\u0006^û\u0016¨ù\u009d³si J\u0015\u0010ÊÙ¿ªm=BF7\u001eäÃÙê\u008fz|=ãûÎ\u0084¹Êd(W/\u0001´ì\u0084ßÎ\u008a\bu&'¯\u0012ýýÁ¨\u0011\u009b\u001cE¬0èã>Î\u001b¹_k\u0083Vè\u0001(ìaßE\u0089\u009atÓ'm\u0012jü¶\u0096+»<Ìh\u0011\u008a\"Õt\n\u0099&ªvÿ«\u0000ßµÜ\u0098òï¨2X\u0001\u0012W×ºùÂ\u001fï!\u0098dE\u008cvÅ \u001cÍ7þblhA@6^ëõØ¼\u008e|c@P\u001c\u0005Ñú³¨&\u009d9r\u0003'Ý\u0014\u0095Êb¿/\u0094\r¹,Î~\u0013\u009c \u0097vD\u009b5áäÌÓ»\u0087fyU%\u0003ãîÞl}AJ6\u001eëàØ¼\u008ezcGP6\u0005Êúÿ¨>l}AJ6\u001eëàØ¼\u008ezcGP6\u0005Êúÿ¨>\u009d\u0002rP'\u009f#\u008c\u000e¤yº¤\u0011\u0097XÁ\u0098,¤\u001føJ5µWçÂÒÔ=íh+[}\u0085\u0089]8p\u001a\u0007Jl\u007fAB6\u0005ëéØ¯\u008egcKP\u001bl[A_6\u0000ë¥Ø\u009c\u008efcJP\u001d\u0005Ûúª¨m\u009d}r\u0000'Ä\u0014\u008eÊ!¿\tl÷AÒ6\u009aäSÙ&mÓ@É7\u009cê\u007fÙ)\u008fòbÈQÁ\u0004iû\u000b©Ë\u009cõs\u008c&V\u0015\u001dËå¾¶m7@N7\u0012åÄØë\u008fdbiQ\\l[AA6\u0014ë÷Ø¡\u008ezc@PI\u0005áú\u0083¨C\u009d}r\u0004'Þ\u0014\u0095Êm¿>l¿AÆ6\u009aäLÙc\u008eìcáPÔ\u0006hûN¨¹\u0003À.èYö\u0084E·\u0007áÉ\fè?¶j{\u0095\u001dÇÅl}A@6\u001cëáØ¨\u008ezcWP\u0001Q\u0082|£\u000bñÖ\u0013å\u0018³Ë4Û\u0019ýn\u00ad³U\u0080\u0015ÖÕo\u001dB55+è\u0080ÛÉ\u008d\t`5Si\u0006¤ùÆ«S\u009eJqa$¿\u0017çÉ\u0010k\u000bF#1=ì\u008dßÈ\u0089\u0002d)Wo\u0002½ý\u008a¯\u001a\u009a[uh ½FçlhA@6^ëöØ«\u008epcQP\u001b\u0005×l*£g\u008eOùQ$è\u0017´Au¬G\u009f\u0002Ê\u00935¸guR=½\rèÑÛ\u0090\u0005zl|AZ6\u001cëéØ\u0091\u008ekc\u001cP_\u0097QºyÍg\u0010Þ#\u0082uC\u0098q«4þ¥\u0001\u0098SXf\n\u00898Ü÷ï·1HD\u0001\u0097Ïº÷Í¸l}AJ6\u001eëàØ¼\u008ezcGPF\u0005Áú£¨c\u009drr\u0001'Î\u0014\u0092Êd¿8löAÃ¿¾\u0092\u0089åÝ8#\u000b\u007f]¹°\u0084\u0083õÖ\t)<{ýN±¡Öô\fÇT\u0019\u009dlñ¿d\u0092Uå\u00197\u009a\nå]9°\u007f\u0083SÕ\u009d(Ø{\u0011Nm àóÙl}AJ6\u001eëàØ¼\u008ezcGPF\u0005Õú¨¨g\u009d:r\n'Î\u0014£Êr¿.lôA\u008f6\u0092ä[Ù-\u008eñc«P\u008b\u0006T¾ñ\u0093Æä\u00929l\n0\\ö±Ë\u0082Ê×H()zëO© Òõ\u0011Æ\u0000\u0018¢m°¾q\u0093Cä\u00016\u008a\u000bù\\hl}A@6\u001fëâØ¢\u008evc\u000bP\u001a\u0005Öú¬¨W\u009d:r\u0016'Ã\u0014\u0093Êo¿/lÀAØ6Íä\bÙl\u008eóc¼P\u008c\u0006Rû\n¨ä\u009dµsD T\u0015IÊ\u008c±4\u009c\u001cë\u00026»\u0005ýS ¾\f\u008dYØ\u0081'úu0@d¯HlhA@6^ëçØ¡\u008e|cPP\u0000\u0005ßú¦¨o\u009d8rH'É\u0014\u0089Êh¿&lûA\u008e6\u0093äWÙ-\u008eóc¼P\u0090\u0006Gû\n¨ä\u009d¸sol[AA6\u0014ë÷Ø¡\u008ezc@PD\u0005Êúÿ¨>lhA@6^ëçØ»\u008ezcHP\r\u0005\u009cú£¨a\u009d.r\u0016'Ç\u0014\u009dÊx¿dlöAÄlnAJ6\u0003ëñØãlsAA6\u0019ëñØà\u008e`cRP\n\u0005\u009cú¶¨m\u009d0r\u0013'\u0086\u0014\u008cÊs¿%lïAÓ\u0089|¤]Ó\n\u000eç=÷kl\u0086DµPàÈ\u001f±Mvx$\u0097\u001aÂÙñ\u0092/eé\u0003Ä\"³un\u0098]\u0088\u000b\bæ*Õ/\u0080¼\u007fÎ-\u000b\u0018P÷Q¢ \u0091õO\u0004:Gé\u0085Ä©lkAJ6\u001dëðØà\u008e`cBPG\u0005Þú¤¨l\u009d\u0002r\u0002'Î\u0014\u0092Êr¿#lëAÙ\u0014ì9ÄNÚ\u0093j /öå\u001bÎ(\u0088}Z\u0082mÐíå·\n\u0086_]l\u0017²ìÇª\u001459UN\u0014\u009c×¡²ötlhA@6^ëçØ¡\u008e|cPPG\u0005Ãú¢¨e\u009d(rH'Ê\u0014\u008aÊe¿\u0015lñAÁ6\u0098ä[\u009cc±KÆU\u001bá(¡~u\u0093\u0001 \u0000õÌ\n¥Xom2\u0082C×Æä\u009e:dO&\u009cñ±ÙÆ\u008e\u0014G)!~ñ\u0093¦7¨\u001a\u0080m\u009e°5\u0083|Õ¼8\u0080\u000bÜ^\u0011¡sóæÆÿ)Ó|\u0002OP\u0091¥ä¤79\u001a\tm[¿\u0099\u0082æÕ&8i\u000bP]\u009e Öó9lhA@6^ëöØ·\u008e`cPP\f\u0005ßúé¨j\u009d(r\u000f'Ç\u0014\u0098Ê/¿,löAÎ6\u0092ä[Ù1\u008eäc«P\u008b\u0006Yû\fµ\u009e\u0098¶ï¨2\u0000\u0001AW\u0096º¦\u0089úÜ)#nq\u009bDÓ«äþsÍh\u0013\u0082fÕµ\u0005\u00982ï-=®\u0000ÜW\fºH\u0089qß³\"þq\tDIª\u0083ù®lhA@6^ëóØ«\u008e}c@P\u0006\u0005Àúé¨j\u009d(r\u000f'Ç\u0014\u0098Ê/¿,löAÎ6\u0092ä[Ù1\u008eäc«P\u008b\u0006Yû\f=Í\u0010ågûºV\u0089\u000eßØ2å\u0001£Te«=ùÉÌ\u0094#¨vcEw\u009bÆî\u009a=S\u0010ig4µµ\u0088\u0080ßX2\u0012\u0001 W÷ª¯ùXÌ\u0001\"×qçD yGl6A\u000fo\u0085l3l5AK6\u0015ëóØá\u008ebcAP\u0004\u0005Çú\u0098¨x\u009d4r\u0016'ÎÿUÒ+¥ux\u0093K\u0081\u001d\u0000ð+Ãj\u0096¹iÂ;\u001c\u000e\u0012ád´ª\u0087ïY\u0004,Hÿ\u009eÒ®¥ñw\u0001JD\u001d\u0091ð×Ãû\u00953Y\u0013tm\u00033ÞÕíÇ»FVme,0ÿÏ\u0084\u009dZ¨TG'\u0012è!´ÿ^\u008a\b½Þ\u0090 çþ:\u0018\t\n_\u008b² \u0081áÔ2+Iy\u0097L\u0099£üö%Åz\u001b\u009fnÅ\u0096Q»8Ìm\u0011\u0092\"\u0085t\u0006\u0099%ª`ÿ£\u0000üR\u0018gK\u0088cÝ¬îýl5A\\6\tëöØº\u008evcIPF\u0005Þú®¨j\u009drr\n'Â\u0014\u009eÊb¿\u0015lòAÁ6\u0099äRÙ,\u008e÷c\u0086P\u0086\u0006Rû\u001a¨ø\u009d±sD ]\u0015\u0014Ê×¿ºm>BV7\u0001QB|<\u000bbÖ\u0084å\u0096³\u0006^ mj8\u009aÇ×\u0095\u000f Yl5AK6\u0015ëóØá\u008eqcWP\u001d\u0005íú³¨a\u009d0r\u0003d6IH>\u0016ãðÐâ\u0086ckHX\t\rÚò¡ \u007f\u0095qz\u0007/Û\u001c\u008bÂd·&dðIÇ>\u0093ìOÑ$à\bÍaº4gËT\u0087\u0002KïtÜ{\u0089ãv\u0093$W\u0011Oþ7«ÿ\u0098£F^3\u0004àÖÍûº§hoU\u001a\u0002Ìï\u0096Ü\u0080\u008a`w+$Ù\u0011ÅÿU¬~l5AK6\u0015ëóØá\u008eqcWP\u001d\u0005Óú¤¨k\u009d8N\"c\\\u0014\u0002Éäúö¬fA@r\n'ÂØ©\u008am¿%:\u001c\u0017b`<½Ú\u008eÈØX5~\u00064Sö¬\u008bþFË\u001al5AK6\u0015ëóØá\u008eqcWP\u001d\u0005Ýúµ¨a\u009d8Ó+þU\u0089\u000bTígÿ1oÜIï\u0003ºÚE´\u0017e\"$U½xÃ\u000f\u009dÒ{ái·ùZßi\u0095<JÃ(\u0091á¤¼K\u009e\u001e@¼Î\u0091°æî;\b\b\u001a^\u008a³¬\u0080æÕ\u0016*Ux\u009eMÃò;ßE¨\u001fuÿF¡\u00102ýNÎ\b\u009bËd§6j\u0003<ì\t¹Á\u008a\u0081T !jòéßÌ¨ÔzRG>\u0010îý¼àCÍ4ºhg\u0087T\u0097\u0002\u0012ï;Üq\u0089 vÞ$\t\u0011Xþ?«\u009f\u0098ùF\u00033oà\u0081Í·ºñh-UQ\u0002¤ïÀÜø\u008a%wk$\u0089¿\u0005\u0092oå28Ú\u000b\u009d]\f°}\u00836Öò)\u0098{JN\u0019¡%¤Õ\u0089¶þé#Z\u0010\u000bl5A_6\u0002ëêØ\u00ad\u008e<cWP\f\u0005Þú¡¨'\u009d0r\u0007'Û\u0014\u008fl}A]6\u0011ëéØ¢\u008e|cGPG\u0005Õú¨¨d\u009d9r\u0000'Â\u0014\u008fÊi¿dlìAÏ\u0092Ê¿úÈ®\u0015~&>pê\u009dË®\u008aûl\u0004\bVÀcÏ\u008c©Ùxl5AJ6\u0004ëæØá\u008e~cAP\r\u0005Ûú¦¨W\u009d>r\t'Ï\u0014\u0099Êb¿9l±AØ6\u0098äRlxAC6\u0005ëàØ½\u008egcEP\n\u0005Ùú´Ýæð\u0099\u0087×Z5i2?\u00adÒ\u0098áÏ´\u000fK`\u0019¨°M\u009d3êi7\u0089\u0004×RD¿8\u008c~Ù½&Ñt\u001cAJ®\u007fû·È÷\u0016Vc\u001c°\u0083\u009d¨ê¢8'\u0005KR\u009c¿Ò\u008c´Ú7'mt\u0099l5A_6\u0002ëêØ\u00ad\u008e<cGP\u0019\u0005Çú®¨f\u009d;r\t\u009f\u0012²\u000fÅS\u0018®+ç}5\u0090\u0018£Nl5AK6\u0011ëñØ¯\u008e<cIP\u0000\u0005Áú¤¨'\u009d-r\u0014'Ä\u0014\u009aÊh¿&lúAÓ6Úä]Ù6\u008eæcöPÒ\u0006\u0018û\u001b¨â\u009d»s5 A\u0015\u0018ÊÙ¿½m\u007fBS7\u0007äÁÙ°\u008f'|?Q\u0002\u0006Åû\u0088©o\u009e&sù".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 2156);
                a = cArr;
                d = 1876879112512749871L;
            }

            /* JADX WARN: Removed duplicated region for block: B:103:0x0d15 A[Catch: all -> 0x0231, TryCatch #1 {all -> 0x0231, blocks: (B:6:0x00ef, B:8:0x00fc, B:9:0x013f, B:23:0x02d1, B:25:0x02df, B:26:0x0327, B:44:0x053a, B:46:0x0547, B:47:0x0583, B:77:0x0886, B:79:0x088c, B:80:0x08c4, B:82:0x09da, B:84:0x09ea, B:85:0x0a39, B:90:0x0b9f, B:92:0x0bac, B:94:0x0bf5, B:101:0x0d08, B:103:0x0d15, B:104:0x0d53, B:133:0x0ed6, B:135:0x0ee3, B:136:0x0f26, B:145:0x10a7, B:147:0x10b5, B:149:0x10fb, B:197:0x14a0, B:199:0x14ad, B:200:0x14f3, B:211:0x1698, B:213:0x16a5, B:214:0x16e5, B:221:0x179e, B:223:0x17a4, B:224:0x17e4, B:227:0x188a, B:229:0x189c, B:231:0x18db, B:237:0x19d5, B:239:0x19e2, B:240:0x1a1d, B:242:0x1a28, B:244:0x1a40, B:245:0x1a84, B:293:0x2b2c, B:295:0x2b39, B:296:0x2b7e, B:315:0x31b1, B:317:0x31be, B:319:0x3209, B:397:0x3a72, B:399:0x3a7f, B:400:0x3abf, B:329:0x33d2, B:331:0x33df, B:332:0x3419, B:299:0x2b8b, B:301:0x2ba3, B:302:0x2bea, B:257:0x283a, B:259:0x2847, B:261:0x2894, B:269:0x28b1, B:271:0x28c1, B:273:0x290e, B:182:0x1297, B:184:0x12a7, B:185:0x12f4, B:52:0x06b2, B:54:0x06bf, B:55:0x06f3, B:66:0x0805, B:68:0x0812, B:70:0x084e, B:31:0x03c2, B:33:0x03d0, B:34:0x040b), top: B:417:0x00ef }] */
            /* JADX WARN: Removed duplicated region for block: B:106:0x0d5e  */
            /* JADX WARN: Removed duplicated region for block: B:113:0x0dbb  */
            /* JADX WARN: Removed duplicated region for block: B:117:0x0e2f  */
            /* JADX WARN: Removed duplicated region for block: B:127:0x0e8b  */
            /* JADX WARN: Removed duplicated region for block: B:130:0x0e92  */
            /* JADX WARN: Removed duplicated region for block: B:131:0x0e98  */
            /* JADX WARN: Removed duplicated region for block: B:135:0x0ee3 A[Catch: all -> 0x0231, TryCatch #1 {all -> 0x0231, blocks: (B:6:0x00ef, B:8:0x00fc, B:9:0x013f, B:23:0x02d1, B:25:0x02df, B:26:0x0327, B:44:0x053a, B:46:0x0547, B:47:0x0583, B:77:0x0886, B:79:0x088c, B:80:0x08c4, B:82:0x09da, B:84:0x09ea, B:85:0x0a39, B:90:0x0b9f, B:92:0x0bac, B:94:0x0bf5, B:101:0x0d08, B:103:0x0d15, B:104:0x0d53, B:133:0x0ed6, B:135:0x0ee3, B:136:0x0f26, B:145:0x10a7, B:147:0x10b5, B:149:0x10fb, B:197:0x14a0, B:199:0x14ad, B:200:0x14f3, B:211:0x1698, B:213:0x16a5, B:214:0x16e5, B:221:0x179e, B:223:0x17a4, B:224:0x17e4, B:227:0x188a, B:229:0x189c, B:231:0x18db, B:237:0x19d5, B:239:0x19e2, B:240:0x1a1d, B:242:0x1a28, B:244:0x1a40, B:245:0x1a84, B:293:0x2b2c, B:295:0x2b39, B:296:0x2b7e, B:315:0x31b1, B:317:0x31be, B:319:0x3209, B:397:0x3a72, B:399:0x3a7f, B:400:0x3abf, B:329:0x33d2, B:331:0x33df, B:332:0x3419, B:299:0x2b8b, B:301:0x2ba3, B:302:0x2bea, B:257:0x283a, B:259:0x2847, B:261:0x2894, B:269:0x28b1, B:271:0x28c1, B:273:0x290e, B:182:0x1297, B:184:0x12a7, B:185:0x12f4, B:52:0x06b2, B:54:0x06bf, B:55:0x06f3, B:66:0x0805, B:68:0x0812, B:70:0x084e, B:31:0x03c2, B:33:0x03d0, B:34:0x040b), top: B:417:0x00ef }] */
            /* JADX WARN: Removed duplicated region for block: B:139:0x0f68  */
            /* JADX WARN: Removed duplicated region for block: B:140:0x0f6e  */
            /* JADX WARN: Removed duplicated region for block: B:144:0x1098  */
            /* JADX WARN: Removed duplicated region for block: B:158:0x11aa  */
            /* JADX WARN: Removed duplicated region for block: B:181:0x123c  */
            /* JADX WARN: Removed duplicated region for block: B:193:0x13c4  */
            /* JADX WARN: Removed duplicated region for block: B:207:0x15e6  */
            /* JADX WARN: Removed duplicated region for block: B:210:0x1695  */
            /* JADX WARN: Removed duplicated region for block: B:223:0x17a4 A[Catch: all -> 0x0231, TryCatch #1 {all -> 0x0231, blocks: (B:6:0x00ef, B:8:0x00fc, B:9:0x013f, B:23:0x02d1, B:25:0x02df, B:26:0x0327, B:44:0x053a, B:46:0x0547, B:47:0x0583, B:77:0x0886, B:79:0x088c, B:80:0x08c4, B:82:0x09da, B:84:0x09ea, B:85:0x0a39, B:90:0x0b9f, B:92:0x0bac, B:94:0x0bf5, B:101:0x0d08, B:103:0x0d15, B:104:0x0d53, B:133:0x0ed6, B:135:0x0ee3, B:136:0x0f26, B:145:0x10a7, B:147:0x10b5, B:149:0x10fb, B:197:0x14a0, B:199:0x14ad, B:200:0x14f3, B:211:0x1698, B:213:0x16a5, B:214:0x16e5, B:221:0x179e, B:223:0x17a4, B:224:0x17e4, B:227:0x188a, B:229:0x189c, B:231:0x18db, B:237:0x19d5, B:239:0x19e2, B:240:0x1a1d, B:242:0x1a28, B:244:0x1a40, B:245:0x1a84, B:293:0x2b2c, B:295:0x2b39, B:296:0x2b7e, B:315:0x31b1, B:317:0x31be, B:319:0x3209, B:397:0x3a72, B:399:0x3a7f, B:400:0x3abf, B:329:0x33d2, B:331:0x33df, B:332:0x3419, B:299:0x2b8b, B:301:0x2ba3, B:302:0x2bea, B:257:0x283a, B:259:0x2847, B:261:0x2894, B:269:0x28b1, B:271:0x28c1, B:273:0x290e, B:182:0x1297, B:184:0x12a7, B:185:0x12f4, B:52:0x06b2, B:54:0x06bf, B:55:0x06f3, B:66:0x0805, B:68:0x0812, B:70:0x084e, B:31:0x03c2, B:33:0x03d0, B:34:0x040b), top: B:417:0x00ef }] */
            /* JADX WARN: Removed duplicated region for block: B:227:0x188a A[Catch: all -> 0x0231, TRY_ENTER, TryCatch #1 {all -> 0x0231, blocks: (B:6:0x00ef, B:8:0x00fc, B:9:0x013f, B:23:0x02d1, B:25:0x02df, B:26:0x0327, B:44:0x053a, B:46:0x0547, B:47:0x0583, B:77:0x0886, B:79:0x088c, B:80:0x08c4, B:82:0x09da, B:84:0x09ea, B:85:0x0a39, B:90:0x0b9f, B:92:0x0bac, B:94:0x0bf5, B:101:0x0d08, B:103:0x0d15, B:104:0x0d53, B:133:0x0ed6, B:135:0x0ee3, B:136:0x0f26, B:145:0x10a7, B:147:0x10b5, B:149:0x10fb, B:197:0x14a0, B:199:0x14ad, B:200:0x14f3, B:211:0x1698, B:213:0x16a5, B:214:0x16e5, B:221:0x179e, B:223:0x17a4, B:224:0x17e4, B:227:0x188a, B:229:0x189c, B:231:0x18db, B:237:0x19d5, B:239:0x19e2, B:240:0x1a1d, B:242:0x1a28, B:244:0x1a40, B:245:0x1a84, B:293:0x2b2c, B:295:0x2b39, B:296:0x2b7e, B:315:0x31b1, B:317:0x31be, B:319:0x3209, B:397:0x3a72, B:399:0x3a7f, B:400:0x3abf, B:329:0x33d2, B:331:0x33df, B:332:0x3419, B:299:0x2b8b, B:301:0x2ba3, B:302:0x2bea, B:257:0x283a, B:259:0x2847, B:261:0x2894, B:269:0x28b1, B:271:0x28c1, B:273:0x290e, B:182:0x1297, B:184:0x12a7, B:185:0x12f4, B:52:0x06b2, B:54:0x06bf, B:55:0x06f3, B:66:0x0805, B:68:0x0812, B:70:0x084e, B:31:0x03c2, B:33:0x03d0, B:34:0x040b), top: B:417:0x00ef }] */
            /* JADX WARN: Removed duplicated region for block: B:295:0x2b39 A[Catch: all -> 0x0231, TryCatch #1 {all -> 0x0231, blocks: (B:6:0x00ef, B:8:0x00fc, B:9:0x013f, B:23:0x02d1, B:25:0x02df, B:26:0x0327, B:44:0x053a, B:46:0x0547, B:47:0x0583, B:77:0x0886, B:79:0x088c, B:80:0x08c4, B:82:0x09da, B:84:0x09ea, B:85:0x0a39, B:90:0x0b9f, B:92:0x0bac, B:94:0x0bf5, B:101:0x0d08, B:103:0x0d15, B:104:0x0d53, B:133:0x0ed6, B:135:0x0ee3, B:136:0x0f26, B:145:0x10a7, B:147:0x10b5, B:149:0x10fb, B:197:0x14a0, B:199:0x14ad, B:200:0x14f3, B:211:0x1698, B:213:0x16a5, B:214:0x16e5, B:221:0x179e, B:223:0x17a4, B:224:0x17e4, B:227:0x188a, B:229:0x189c, B:231:0x18db, B:237:0x19d5, B:239:0x19e2, B:240:0x1a1d, B:242:0x1a28, B:244:0x1a40, B:245:0x1a84, B:293:0x2b2c, B:295:0x2b39, B:296:0x2b7e, B:315:0x31b1, B:317:0x31be, B:319:0x3209, B:397:0x3a72, B:399:0x3a7f, B:400:0x3abf, B:329:0x33d2, B:331:0x33df, B:332:0x3419, B:299:0x2b8b, B:301:0x2ba3, B:302:0x2bea, B:257:0x283a, B:259:0x2847, B:261:0x2894, B:269:0x28b1, B:271:0x28c1, B:273:0x290e, B:182:0x1297, B:184:0x12a7, B:185:0x12f4, B:52:0x06b2, B:54:0x06bf, B:55:0x06f3, B:66:0x0805, B:68:0x0812, B:70:0x084e, B:31:0x03c2, B:33:0x03d0, B:34:0x040b), top: B:417:0x00ef }] */
            /* JADX WARN: Removed duplicated region for block: B:298:0x2b87  */
            /* JADX WARN: Removed duplicated region for block: B:299:0x2b8b A[Catch: all -> 0x0231, TryCatch #1 {all -> 0x0231, blocks: (B:6:0x00ef, B:8:0x00fc, B:9:0x013f, B:23:0x02d1, B:25:0x02df, B:26:0x0327, B:44:0x053a, B:46:0x0547, B:47:0x0583, B:77:0x0886, B:79:0x088c, B:80:0x08c4, B:82:0x09da, B:84:0x09ea, B:85:0x0a39, B:90:0x0b9f, B:92:0x0bac, B:94:0x0bf5, B:101:0x0d08, B:103:0x0d15, B:104:0x0d53, B:133:0x0ed6, B:135:0x0ee3, B:136:0x0f26, B:145:0x10a7, B:147:0x10b5, B:149:0x10fb, B:197:0x14a0, B:199:0x14ad, B:200:0x14f3, B:211:0x1698, B:213:0x16a5, B:214:0x16e5, B:221:0x179e, B:223:0x17a4, B:224:0x17e4, B:227:0x188a, B:229:0x189c, B:231:0x18db, B:237:0x19d5, B:239:0x19e2, B:240:0x1a1d, B:242:0x1a28, B:244:0x1a40, B:245:0x1a84, B:293:0x2b2c, B:295:0x2b39, B:296:0x2b7e, B:315:0x31b1, B:317:0x31be, B:319:0x3209, B:397:0x3a72, B:399:0x3a7f, B:400:0x3abf, B:329:0x33d2, B:331:0x33df, B:332:0x3419, B:299:0x2b8b, B:301:0x2ba3, B:302:0x2bea, B:257:0x283a, B:259:0x2847, B:261:0x2894, B:269:0x28b1, B:271:0x28c1, B:273:0x290e, B:182:0x1297, B:184:0x12a7, B:185:0x12f4, B:52:0x06b2, B:54:0x06bf, B:55:0x06f3, B:66:0x0805, B:68:0x0812, B:70:0x084e, B:31:0x03c2, B:33:0x03d0, B:34:0x040b), top: B:417:0x00ef }] */
            /* JADX WARN: Removed duplicated region for block: B:306:0x2c97  */
            /* JADX WARN: Removed duplicated region for block: B:342:0x352d  */
            /* JADX WARN: Removed duplicated region for block: B:366:0x3845  */
            /* JADX WARN: Removed duplicated region for block: B:399:0x3a7f A[Catch: all -> 0x0231, TryCatch #1 {all -> 0x0231, blocks: (B:6:0x00ef, B:8:0x00fc, B:9:0x013f, B:23:0x02d1, B:25:0x02df, B:26:0x0327, B:44:0x053a, B:46:0x0547, B:47:0x0583, B:77:0x0886, B:79:0x088c, B:80:0x08c4, B:82:0x09da, B:84:0x09ea, B:85:0x0a39, B:90:0x0b9f, B:92:0x0bac, B:94:0x0bf5, B:101:0x0d08, B:103:0x0d15, B:104:0x0d53, B:133:0x0ed6, B:135:0x0ee3, B:136:0x0f26, B:145:0x10a7, B:147:0x10b5, B:149:0x10fb, B:197:0x14a0, B:199:0x14ad, B:200:0x14f3, B:211:0x1698, B:213:0x16a5, B:214:0x16e5, B:221:0x179e, B:223:0x17a4, B:224:0x17e4, B:227:0x188a, B:229:0x189c, B:231:0x18db, B:237:0x19d5, B:239:0x19e2, B:240:0x1a1d, B:242:0x1a28, B:244:0x1a40, B:245:0x1a84, B:293:0x2b2c, B:295:0x2b39, B:296:0x2b7e, B:315:0x31b1, B:317:0x31be, B:319:0x3209, B:397:0x3a72, B:399:0x3a7f, B:400:0x3abf, B:329:0x33d2, B:331:0x33df, B:332:0x3419, B:299:0x2b8b, B:301:0x2ba3, B:302:0x2bea, B:257:0x283a, B:259:0x2847, B:261:0x2894, B:269:0x28b1, B:271:0x28c1, B:273:0x290e, B:182:0x1297, B:184:0x12a7, B:185:0x12f4, B:52:0x06b2, B:54:0x06bf, B:55:0x06f3, B:66:0x0805, B:68:0x0812, B:70:0x084e, B:31:0x03c2, B:33:0x03d0, B:34:0x040b), top: B:417:0x00ef }] */
            /* JADX WARN: Removed duplicated region for block: B:39:0x04cf  */
            /* JADX WARN: Removed duplicated region for block: B:402:0x3b93  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x04d9  */
            /* JADX WARN: Removed duplicated region for block: B:434:0x11c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:443:0x0ccb A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:445:0x112b A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:450:0x1784 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:46:0x0547 A[Catch: all -> 0x0231, TryCatch #1 {all -> 0x0231, blocks: (B:6:0x00ef, B:8:0x00fc, B:9:0x013f, B:23:0x02d1, B:25:0x02df, B:26:0x0327, B:44:0x053a, B:46:0x0547, B:47:0x0583, B:77:0x0886, B:79:0x088c, B:80:0x08c4, B:82:0x09da, B:84:0x09ea, B:85:0x0a39, B:90:0x0b9f, B:92:0x0bac, B:94:0x0bf5, B:101:0x0d08, B:103:0x0d15, B:104:0x0d53, B:133:0x0ed6, B:135:0x0ee3, B:136:0x0f26, B:145:0x10a7, B:147:0x10b5, B:149:0x10fb, B:197:0x14a0, B:199:0x14ad, B:200:0x14f3, B:211:0x1698, B:213:0x16a5, B:214:0x16e5, B:221:0x179e, B:223:0x17a4, B:224:0x17e4, B:227:0x188a, B:229:0x189c, B:231:0x18db, B:237:0x19d5, B:239:0x19e2, B:240:0x1a1d, B:242:0x1a28, B:244:0x1a40, B:245:0x1a84, B:293:0x2b2c, B:295:0x2b39, B:296:0x2b7e, B:315:0x31b1, B:317:0x31be, B:319:0x3209, B:397:0x3a72, B:399:0x3a7f, B:400:0x3abf, B:329:0x33d2, B:331:0x33df, B:332:0x3419, B:299:0x2b8b, B:301:0x2ba3, B:302:0x2bea, B:257:0x283a, B:259:0x2847, B:261:0x2894, B:269:0x28b1, B:271:0x28c1, B:273:0x290e, B:182:0x1297, B:184:0x12a7, B:185:0x12f4, B:52:0x06b2, B:54:0x06bf, B:55:0x06f3, B:66:0x0805, B:68:0x0812, B:70:0x084e, B:31:0x03c2, B:33:0x03d0, B:34:0x040b), top: B:417:0x00ef }] */
            /* JADX WARN: Removed duplicated region for block: B:50:0x0644  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x0650  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x088c A[Catch: all -> 0x0231, TryCatch #1 {all -> 0x0231, blocks: (B:6:0x00ef, B:8:0x00fc, B:9:0x013f, B:23:0x02d1, B:25:0x02df, B:26:0x0327, B:44:0x053a, B:46:0x0547, B:47:0x0583, B:77:0x0886, B:79:0x088c, B:80:0x08c4, B:82:0x09da, B:84:0x09ea, B:85:0x0a39, B:90:0x0b9f, B:92:0x0bac, B:94:0x0bf5, B:101:0x0d08, B:103:0x0d15, B:104:0x0d53, B:133:0x0ed6, B:135:0x0ee3, B:136:0x0f26, B:145:0x10a7, B:147:0x10b5, B:149:0x10fb, B:197:0x14a0, B:199:0x14ad, B:200:0x14f3, B:211:0x1698, B:213:0x16a5, B:214:0x16e5, B:221:0x179e, B:223:0x17a4, B:224:0x17e4, B:227:0x188a, B:229:0x189c, B:231:0x18db, B:237:0x19d5, B:239:0x19e2, B:240:0x1a1d, B:242:0x1a28, B:244:0x1a40, B:245:0x1a84, B:293:0x2b2c, B:295:0x2b39, B:296:0x2b7e, B:315:0x31b1, B:317:0x31be, B:319:0x3209, B:397:0x3a72, B:399:0x3a7f, B:400:0x3abf, B:329:0x33d2, B:331:0x33df, B:332:0x3419, B:299:0x2b8b, B:301:0x2ba3, B:302:0x2bea, B:257:0x283a, B:259:0x2847, B:261:0x2894, B:269:0x28b1, B:271:0x28c1, B:273:0x290e, B:182:0x1297, B:184:0x12a7, B:185:0x12f4, B:52:0x06b2, B:54:0x06bf, B:55:0x06f3, B:66:0x0805, B:68:0x0812, B:70:0x084e, B:31:0x03c2, B:33:0x03d0, B:34:0x040b), top: B:417:0x00ef }] */
            /* JADX WARN: Removed duplicated region for block: B:84:0x09ea A[Catch: all -> 0x0231, TryCatch #1 {all -> 0x0231, blocks: (B:6:0x00ef, B:8:0x00fc, B:9:0x013f, B:23:0x02d1, B:25:0x02df, B:26:0x0327, B:44:0x053a, B:46:0x0547, B:47:0x0583, B:77:0x0886, B:79:0x088c, B:80:0x08c4, B:82:0x09da, B:84:0x09ea, B:85:0x0a39, B:90:0x0b9f, B:92:0x0bac, B:94:0x0bf5, B:101:0x0d08, B:103:0x0d15, B:104:0x0d53, B:133:0x0ed6, B:135:0x0ee3, B:136:0x0f26, B:145:0x10a7, B:147:0x10b5, B:149:0x10fb, B:197:0x14a0, B:199:0x14ad, B:200:0x14f3, B:211:0x1698, B:213:0x16a5, B:214:0x16e5, B:221:0x179e, B:223:0x17a4, B:224:0x17e4, B:227:0x188a, B:229:0x189c, B:231:0x18db, B:237:0x19d5, B:239:0x19e2, B:240:0x1a1d, B:242:0x1a28, B:244:0x1a40, B:245:0x1a84, B:293:0x2b2c, B:295:0x2b39, B:296:0x2b7e, B:315:0x31b1, B:317:0x31be, B:319:0x3209, B:397:0x3a72, B:399:0x3a7f, B:400:0x3abf, B:329:0x33d2, B:331:0x33df, B:332:0x3419, B:299:0x2b8b, B:301:0x2ba3, B:302:0x2bea, B:257:0x283a, B:259:0x2847, B:261:0x2894, B:269:0x28b1, B:271:0x28c1, B:273:0x290e, B:182:0x1297, B:184:0x12a7, B:185:0x12f4, B:52:0x06b2, B:54:0x06bf, B:55:0x06f3, B:66:0x0805, B:68:0x0812, B:70:0x084e, B:31:0x03c2, B:33:0x03d0, B:34:0x040b), top: B:417:0x00ef }] */
            /* JADX WARN: Removed duplicated region for block: B:89:0x0b9c  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public static java.lang.Object[] c(android.content.Context r62, int r63, int r64, int r65) throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 15387
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gg.AnonymousClass5.c(android.content.Context, int, int, int):java.lang.Object[]");
            }
        };
    }

    public static fb e(fa faVar) {
        return faVar == fc.LAZILY_PARSED_NUMBER ? c : a(faVar);
    }

    /* JADX INFO: renamed from: com.facetec.sdk.gg$2, reason: invalid class name */
    static final /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] e;

        static {
            int[] iArr = new int[gs.values().length];
            e = iArr;
            try {
                iArr[gs.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                e[gs.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                e[gs.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.facetec.sdk.fd
    public final /* synthetic */ Number b(gt gtVar) throws Throwable {
        gs gsVarF = gtVar.f();
        int i = AnonymousClass2.e[gsVarF.ordinal()];
        if (i == 1) {
            gtVar.k();
            return null;
        }
        if (i == 2 || i == 3) {
            return this.a.c(gtVar);
        }
        StringBuilder sb = new StringBuilder("Expecting number, got: ");
        sb.append(gsVarF);
        sb.append("; at path ");
        sb.append(gtVar.t());
        throw new ev(sb.toString());
    }
}
