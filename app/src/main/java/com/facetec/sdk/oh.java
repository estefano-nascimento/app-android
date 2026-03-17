package com.facetec.sdk;

import android.os.Process;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.dynatrace.android.agent.Global;
import com.facetec.sdk.mm;
import com.facetec.sdk.mw;
import com.google.common.base.Ascii;
import com.google.common.net.HttpHeaders;
import java.io.EOFException;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class oh implements nx {
    final ms a;
    final pr b;
    final nu c;
    final pj d;
    int e = 0;
    private long f = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;

    public oh(ms msVar, nu nuVar, pr prVar, pj pjVar) {
        this.a = msVar;
        this.c = nuVar;
        this.b = prVar;
        this.d = pjVar;
    }

    @Override // com.facetec.sdk.nx
    public final qa e(mx mxVar, long j) {
        if ("chunked".equalsIgnoreCase(mxVar.d(HttpHeaders.TRANSFER_ENCODING))) {
            if (this.e != 1) {
                StringBuilder sb = new StringBuilder("state: ");
                sb.append(this.e);
                throw new IllegalStateException(sb.toString());
            }
            this.e = 2;
            return new a();
        }
        if (j == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.e != 1) {
            StringBuilder sb2 = new StringBuilder("state: ");
            sb2.append(this.e);
            throw new IllegalStateException(sb2.toString());
        }
        this.e = 2;
        return new e(j);
    }

    @Override // com.facetec.sdk.nx
    public final void b() {
        nl nlVarA = this.c.a();
        if (nlVarA != null) {
            nlVarA.d();
        }
    }

    @Override // com.facetec.sdk.nx
    public final void b(mx mxVar) throws IOException {
        Proxy.Type type = this.c.a().e().e().type();
        StringBuilder sb = new StringBuilder();
        sb.append(mxVar.a());
        sb.append(' ');
        if (!mxVar.g() && type == Proxy.Type.HTTP) {
            sb.append(mxVar.c());
        } else {
            sb.append(oa.b(mxVar.c()));
        }
        sb.append(" HTTP/1.1");
        e(mxVar.d(), sb.toString());
    }

    @Override // com.facetec.sdk.nx
    public final nf c(mw mwVar) throws IOException {
        mo moVar = this.c.c;
        md mdVar = this.c.b;
        String strB = mwVar.b("Content-Type");
        if (!nz.a(mwVar)) {
            return new ob(strB, 0L, pt.d(b(0L)));
        }
        if ("chunked".equalsIgnoreCase(mwVar.b(HttpHeaders.TRANSFER_ENCODING))) {
            mv mvVarC = mwVar.d().c();
            if (this.e == 4) {
                this.e = 5;
                return new ob(strB, -1L, pt.d(new c(mvVarC)));
            }
            StringBuilder sb = new StringBuilder("state: ");
            sb.append(this.e);
            throw new IllegalStateException(sb.toString());
        }
        long jE = nz.e(mwVar);
        if (jE != -1) {
            return new ob(strB, jE, pt.d(b(jE)));
        }
        if (this.e != 4) {
            StringBuilder sb2 = new StringBuilder("state: ");
            sb2.append(this.e);
            throw new IllegalStateException(sb2.toString());
        }
        nu nuVar = this.c;
        if (nuVar == null) {
            throw new IllegalStateException("streamAllocation == null");
        }
        this.e = 5;
        nuVar.b();
        return new ob(strB, -1L, pt.d(new i()));
    }

    @Override // com.facetec.sdk.nx
    public final void e() throws IOException {
        this.d.flush();
    }

    @Override // com.facetec.sdk.nx
    public final void a() throws IOException {
        this.d.flush();
    }

    public final void e(mm mmVar, String str) throws IOException {
        if (this.e != 0) {
            StringBuilder sb = new StringBuilder("state: ");
            sb.append(this.e);
            throw new IllegalStateException(sb.toString());
        }
        this.d.c(str).c("\r\n");
        int iE = mmVar.e();
        for (int i2 = 0; i2 < iE; i2++) {
            this.d.c(mmVar.a(i2)).c(": ").c(mmVar.e(i2)).c("\r\n");
        }
        this.d.c("\r\n");
        this.e = 1;
    }

    @Override // com.facetec.sdk.nx
    public final mw.c d(boolean z) throws IOException {
        int i2 = this.e;
        if (i2 != 1 && i2 != 3) {
            StringBuilder sb = new StringBuilder("state: ");
            sb.append(this.e);
            throw new IllegalStateException(sb.toString());
        }
        try {
            od odVarB = od.b(d());
            mw.c cVarA = new mw.c().c(odVarB.a).d(odVarB.d).d(odVarB.e).a(c());
            if (z && odVarB.d == 100) {
                return null;
            }
            if (odVarB.d == 100) {
                this.e = 3;
                return cVarA;
            }
            this.e = 4;
            return cVarA;
        } catch (EOFException e2) {
            StringBuilder sb2 = new StringBuilder("unexpected end of stream on ");
            sb2.append(this.c);
            IOException iOException = new IOException(sb2.toString());
            iOException.initCause(e2);
            throw iOException;
        }
    }

    public abstract class d implements pz {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static char[] d;
        private static int f;
        private static char h;
        private static int i;
        protected boolean a;
        private long b;
        private pp c;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002b). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$e(int r6, int r7, short r8) {
            /*
                int r7 = r7 * 4
                int r7 = r7 + 121
                int r8 = r8 * 2
                int r6 = r6 * 4
                int r6 = r6 + 4
                byte[] r0 = com.facetec.sdk.oh.d.$$c
                int r1 = 1 - r8
                byte[] r1 = new byte[r1]
                r2 = 0
                int r8 = 0 - r8
                if (r0 != 0) goto L18
                r3 = r8
                r4 = r2
                goto L2b
            L18:
                r3 = r2
            L19:
                byte r4 = (byte) r7
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r8) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L26:
                r3 = r0[r6]
                r5 = r3
                r3 = r7
                r7 = r5
            L2b:
                int r7 = -r7
                int r7 = r7 + r3
                int r6 = r6 + 1
                r3 = r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.oh.d.$$e(int, int, short):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            i = 0;
            f = 1;
            d = new char[]{9391, 4422, 9386, 4435, 4376, 4418, 4466, 4437, 4419, 4359, 4440, 9380, 4445, 9382, 4417, 4377, 4420, 4469, 4431, 9390, 4421, 4432, 9381, 4447, 4442, 4464, 4436, 4457, 9385, 9389, 4434, 4441, 9387, 9384, 4439, 4433};
            h = (char) 9386;
        }

        static void init$0() {
            $$a = new byte[]{60, -113, -47, Ascii.EM};
            $$b = 206;
        }

        static void init$1() {
            $$c = new byte[]{41, -22, -104, -77};
            $$d = 53;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void j(byte r6, int r7, byte r8, java.lang.Object[] r9) {
            /*
                int r6 = r6 * 3
                int r6 = r6 + 99
                int r8 = r8 * 2
                int r8 = 1 - r8
                int r7 = r7 * 2
                int r7 = 4 - r7
                byte[] r0 = com.facetec.sdk.oh.d.$$a
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L16
                r3 = r8
                r4 = r2
                goto L28
            L16:
                r3 = r2
            L17:
                int r4 = r3 + 1
                byte r5 = (byte) r6
                r1[r3] = r5
                if (r4 != r8) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L26:
                r3 = r0[r7]
            L28:
                int r7 = r7 + 1
                int r3 = -r3
                int r6 = r6 + r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.oh.d.j(byte, int, byte, java.lang.Object[]):void");
        }

        private static void g(int i2, String str, byte b, Object[] objArr) throws Throwable {
            int i3;
            long j;
            char[] charArray = str != null ? str.toCharArray() : str;
            hr hrVar = new hr();
            char[] cArr = d;
            int i4 = -1887519861;
            long j2 = 0;
            if (cArr != null) {
                $10 = ($11 + 13) % 128;
                int length = cArr.length;
                char[] cArr2 = new char[length];
                int i5 = 0;
                while (i5 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i5])};
                        Object objD = al.d(i4);
                        if (objD == null) {
                            byte b2 = (byte) 0;
                            byte b3 = b2;
                            objD = al.c((char) ((-1) - ExpandableListView.getPackedPositionChild(0L)), 1859 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 33 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 680640883, false, $$e(b2, b3, b3), new Class[]{Integer.TYPE});
                        }
                        cArr2[i5] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                        i5++;
                        i4 = -1887519861;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                }
                cArr = cArr2;
            }
            Object[] objArr3 = {Integer.valueOf(h)};
            Object objD2 = al.d(-1887519861);
            char c = '\b';
            if (objD2 == null) {
                byte b4 = (byte) 0;
                byte b5 = b4;
                objD2 = al.c((char) (ViewConfiguration.getPressedStateDuration() >> 16), 1858 - (ViewConfiguration.getEdgeSlop() >> 16), 32 - (ViewConfiguration.getScrollBarSize() >> 8), 680640883, false, $$e(b4, b5, b5), new Class[]{Integer.TYPE});
            }
            char cCharValue = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
            char[] cArr3 = new char[i2];
            if (i2 % 2 != 0) {
                $10 = ($11 + 71) % 128;
                i3 = i2 - 1;
                cArr3[i3] = (char) (charArray[i3] - b);
            } else {
                i3 = i2;
            }
            if (i3 > 1) {
                hrVar.c = 0;
                while (hrVar.c < i3) {
                    $10 = ($11 + 73) % 128;
                    hrVar.a = charArray[hrVar.c];
                    hrVar.d = charArray[hrVar.c + 1];
                    if (hrVar.a != hrVar.d) {
                        Object[] objArr4 = new Object[13];
                        objArr4[12] = hrVar;
                        objArr4[11] = Integer.valueOf(cCharValue);
                        objArr4[10] = hrVar;
                        objArr4[9] = hrVar;
                        objArr4[c] = Integer.valueOf(cCharValue);
                        objArr4[7] = hrVar;
                        objArr4[6] = hrVar;
                        objArr4[5] = Integer.valueOf(cCharValue);
                        objArr4[4] = hrVar;
                        objArr4[3] = hrVar;
                        objArr4[2] = Integer.valueOf(cCharValue);
                        objArr4[1] = hrVar;
                        objArr4[0] = hrVar;
                        Object objD3 = al.d(1053249030);
                        if (objD3 == null) {
                            char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                            long globalActionKeyTimeout = ViewConfiguration.getGlobalActionKeyTimeout();
                            int scrollBarSize = ViewConfiguration.getScrollBarSize();
                            Class[] clsArr = new Class[13];
                            clsArr[0] = Object.class;
                            clsArr[1] = Object.class;
                            clsArr[2] = Integer.TYPE;
                            clsArr[3] = Object.class;
                            clsArr[4] = Object.class;
                            clsArr[5] = Integer.TYPE;
                            clsArr[6] = Object.class;
                            clsArr[7] = Object.class;
                            clsArr[c] = Integer.TYPE;
                            clsArr[9] = Object.class;
                            clsArr[10] = Object.class;
                            clsArr[11] = Integer.TYPE;
                            clsArr[12] = Object.class;
                            objD3 = al.c(doubleTapTimeout, 235 - (globalActionKeyTimeout > 0L ? 1 : (globalActionKeyTimeout == 0L ? 0 : -1)), (scrollBarSize >> 8) + 24, -1725418242, false, "u", clsArr);
                        }
                        if (((Integer) ((Method) objD3).invoke(null, objArr4)).intValue() == hrVar.i) {
                            Object[] objArr5 = new Object[11];
                            objArr5[10] = hrVar;
                            objArr5[9] = Integer.valueOf(cCharValue);
                            objArr5[c] = hrVar;
                            objArr5[7] = Integer.valueOf(cCharValue);
                            objArr5[6] = Integer.valueOf(cCharValue);
                            objArr5[5] = hrVar;
                            objArr5[4] = hrVar;
                            objArr5[3] = Integer.valueOf(cCharValue);
                            objArr5[2] = Integer.valueOf(cCharValue);
                            objArr5[1] = hrVar;
                            objArr5[0] = hrVar;
                            Object objD4 = al.d(764455884);
                            if (objD4 == null) {
                                j = 0;
                                char c2 = (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                                int deadChar = KeyEvent.getDeadChar(0, 0);
                                int packedPositionChild = ExpandableListView.getPackedPositionChild(0L);
                                Class[] clsArr2 = new Class[11];
                                clsArr2[0] = Object.class;
                                clsArr2[1] = Object.class;
                                clsArr2[2] = Integer.TYPE;
                                clsArr2[3] = Integer.TYPE;
                                clsArr2[4] = Object.class;
                                clsArr2[5] = Object.class;
                                clsArr2[6] = Integer.TYPE;
                                clsArr2[7] = Integer.TYPE;
                                clsArr2[c] = Object.class;
                                clsArr2[9] = Integer.TYPE;
                                clsArr2[10] = Object.class;
                                objD4 = al.c(c2, deadChar + 141, 23 - packedPositionChild, -1971334860, false, CoreConstants.Wrapper.Type.CORDOVA, clsArr2);
                            } else {
                                j = 0;
                            }
                            int iIntValue = ((Integer) ((Method) objD4).invoke(null, objArr5)).intValue();
                            int i6 = hrVar.e;
                            int i7 = hrVar.i;
                            cArr3[hrVar.c] = cArr[iIntValue];
                            cArr3[hrVar.c + 1] = cArr[(i6 * cCharValue) + i7];
                        } else {
                            j = 0;
                            if (hrVar.b == hrVar.e) {
                                hrVar.j = ((hrVar.j + cCharValue) - 1) % cCharValue;
                                hrVar.i = ((hrVar.i + cCharValue) - 1) % cCharValue;
                                int i8 = hrVar.b;
                                int i9 = hrVar.j;
                                int i10 = hrVar.e;
                                int i11 = hrVar.i;
                                cArr3[hrVar.c] = cArr[(i8 * cCharValue) + i9];
                                cArr3[hrVar.c + 1] = cArr[(i10 * cCharValue) + i11];
                            } else {
                                int i12 = hrVar.b;
                                int i13 = hrVar.i;
                                int i14 = hrVar.e;
                                int i15 = hrVar.j;
                                cArr3[hrVar.c] = cArr[(i12 * cCharValue) + i13];
                                cArr3[hrVar.c + 1] = cArr[(i14 * cCharValue) + i15];
                            }
                        }
                    } else {
                        $10 = ($11 + 75) % 128;
                        cArr3[hrVar.c] = (char) (hrVar.a - b);
                        cArr3[hrVar.c + 1] = (char) (hrVar.d - b);
                        j = j2;
                    }
                    hrVar.c += 2;
                    j2 = j;
                    c = '\b';
                }
            }
            int i16 = 0;
            while (i16 < i2) {
                int i17 = $10 + 35;
                $11 = i17 % 128;
                if (i17 % 2 == 0) {
                    cArr3[i16] = (char) (cArr3[i16] ^ 5788);
                    i16 += 12;
                } else {
                    cArr3[i16] = (char) (cArr3[i16] ^ 13722);
                    i16++;
                }
            }
            objArr[0] = new String(cArr3);
        }

        private d() {
            this.c = new pp(oh.this.b.d());
            this.b = 0L;
        }

        /* synthetic */ d(oh ohVar, byte b) {
            this();
        }

        @Override // com.facetec.sdk.pz
        public final qe d() {
            int i2 = i;
            f = (i2 + 17) % 128;
            pp ppVar = this.c;
            f = (i2 + 21) % 128;
            return ppVar;
        }

        @Override // com.facetec.sdk.pz
        public long b(pk pkVar, long j) throws IOException {
            try {
                long jB = oh.this.b.b(pkVar, j);
                if (jB > 0) {
                    int i2 = f + 113;
                    i = i2 % 128;
                    if (i2 % 2 != 0) {
                        this.b ^= jB;
                    } else {
                        this.b += jB;
                    }
                }
                f = (i + 99) % 128;
                return jB;
            } catch (IOException e) {
                e(false, e);
                throw e;
            }
        }

        protected final void e(boolean z, IOException iOException) throws IOException {
            if (oh.this.e == 6) {
                return;
            }
            if (oh.this.e != 5) {
                StringBuilder sb = new StringBuilder("state: ");
                sb.append(oh.this.e);
                throw new IllegalStateException(sb.toString());
            }
            oh.a(this.c);
            oh.this.e = 6;
            Object obj = null;
            if (oh.this.c != null) {
                int i2 = f + 17;
                i = i2 % 128;
                if (i2 % 2 != 0) {
                    nu nuVar = oh.this.c;
                    obj.hashCode();
                    throw null;
                }
                oh.this.c.d(!z, oh.this, iOException);
            }
            int i3 = f + 9;
            i = i3 % 128;
            if (i3 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(12:100|30|31|99|32|(4:34|90|35|(7:37|(2:39|40)(1:41)|87|49|(6:51|88|52|53|(4:55|61|62|(1:64)(6:65|92|66|67|68|(1:73)(2:71|72)))|77)(2:59|(4:61|62|(0)(0)|77)(1:77))|78|79)(1:42))(1:46)|48|87|49|(0)(0)|78|79) */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0709 A[Catch: Exception -> 0x097f, TRY_LEAVE, TryCatch #0 {Exception -> 0x097f, blocks: (B:49:0x06d6, B:51:0x0709, B:53:0x077b, B:61:0x079d, B:65:0x0821, B:67:0x0850, B:75:0x0978, B:76:0x097e, B:57:0x0785, B:58:0x078b, B:52:0x0713, B:66:0x082b), top: B:87:0x06d6, inners: #1, #3 }] */
        /* JADX WARN: Removed duplicated region for block: B:59:0x078c  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0809  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x0821 A[Catch: Exception -> 0x097f, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x097f, blocks: (B:49:0x06d6, B:51:0x0709, B:53:0x077b, B:61:0x079d, B:65:0x0821, B:67:0x0850, B:75:0x0978, B:76:0x097e, B:57:0x0785, B:58:0x078b, B:52:0x0713, B:66:0x082b), top: B:87:0x06d6, inners: #1, #3 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static java.lang.Object[] e(int r27, int r28) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 2592
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.oh.d.e(int, int):java.lang.Object[]");
        }
    }

    private String d() throws IOException {
        String strE = this.b.e(this.f);
        this.f -= (long) strE.length();
        return strE;
    }

    public final mm c() throws IOException {
        mm.b bVar = new mm.b();
        while (true) {
            String strD = d();
            if (strD.length() != 0) {
                nd.d.c(bVar, strD);
            } else {
                return bVar.b();
            }
        }
    }

    public final pz b(long j) throws IOException {
        if (this.e != 4) {
            StringBuilder sb = new StringBuilder("state: ");
            sb.append(this.e);
            throw new IllegalStateException(sb.toString());
        }
        this.e = 5;
        return new b(j);
    }

    final class e implements qa {
        private final pp a;
        private boolean b;
        private long e;

        @Override // com.facetec.sdk.qa
        public final qe d() {
            return this.a;
        }

        e(long j) {
            this.a = new pp(oh.this.d.d());
            this.e = j;
        }

        @Override // com.facetec.sdk.qa
        public final void c(pk pkVar, long j) throws IOException {
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            nh.d(pkVar.e(), 0L, j);
            if (j > this.e) {
                StringBuilder sb = new StringBuilder("expected ");
                sb.append(this.e);
                sb.append(" bytes but received ");
                sb.append(j);
                throw new ProtocolException(sb.toString());
            }
            oh.this.d.c(pkVar, j);
            this.e -= j;
        }

        @Override // com.facetec.sdk.qa, java.io.Flushable
        public final void flush() throws IOException {
            if (this.b) {
                return;
            }
            oh.this.d.flush();
        }

        @Override // com.facetec.sdk.qa, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.b) {
                return;
            }
            this.b = true;
            if (this.e > 0) {
                throw new ProtocolException("unexpected end of stream");
            }
            oh.a(this.a);
            oh.this.e = 3;
        }
    }

    final class a implements qa {
        public static int b;
        public static int d;
        private final pp a;
        private boolean e;

        @Override // com.facetec.sdk.qa
        public final qe d() {
            return this.a;
        }

        a() {
            this.a = new pp(oh.this.d.d());
        }

        @Override // com.facetec.sdk.qa
        public final void c(pk pkVar, long j) throws IOException {
            if (this.e) {
                throw new IllegalStateException("closed");
            }
            if (j == 0) {
                return;
            }
            oh.this.d.h(j);
            oh.this.d.c("\r\n");
            oh.this.d.c(pkVar, j);
            oh.this.d.c("\r\n");
        }

        @Override // com.facetec.sdk.qa, java.io.Flushable
        public final void flush() throws IOException {
            synchronized (this) {
                if (this.e) {
                    return;
                }
                oh.this.d.flush();
            }
        }

        @Override // com.facetec.sdk.qa, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            synchronized (this) {
                if (this.e) {
                    return;
                }
                this.e = true;
                oh.this.d.c("0\r\n\r\n");
                oh.a(this.a);
                oh.this.e = 3;
            }
        }

        public static int c() {
            int i = b;
            b = i + 1;
            if (i % 9387697 != 0) {
                return d;
            }
            int iMyPid = Process.myPid();
            d = iMyPid;
            return iMyPid;
        }
    }

    final class b extends d {
        private long e;

        b(long j) throws IOException {
            super(oh.this, (byte) 0);
            this.e = j;
            if (j == 0) {
                e(true, (IOException) null);
            }
        }

        @Override // com.facetec.sdk.oh.d, com.facetec.sdk.pz
        public final long b(pk pkVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            }
            if (this.a) {
                throw new IllegalStateException("closed");
            }
            long j2 = this.e;
            if (j2 == 0) {
                return -1L;
            }
            long jB = super.b(pkVar, Math.min(j2, j));
            if (jB == -1) {
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                e(false, (IOException) protocolException);
                throw protocolException;
            }
            long j3 = this.e - jB;
            this.e = j3;
            if (j3 == 0) {
                e(true, (IOException) null);
            }
            return jB;
        }

        @Override // com.facetec.sdk.pz, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.a) {
                return;
            }
            if (this.e != 0 && !nh.b(this, TimeUnit.MILLISECONDS)) {
                e(false, (IOException) null);
            }
            this.a = true;
        }
    }

    final class c extends d {
        private final mv c;
        private boolean d;
        private long e;

        c(mv mvVar) {
            super(oh.this, (byte) 0);
            this.e = -1L;
            this.d = true;
            this.c = mvVar;
        }

        @Override // com.facetec.sdk.oh.d, com.facetec.sdk.pz
        public final long b(pk pkVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            }
            if (this.a) {
                throw new IllegalStateException("closed");
            }
            if (!this.d) {
                return -1L;
            }
            long j2 = this.e;
            if (j2 == 0 || j2 == -1) {
                if (j2 != -1) {
                    oh.this.b.m();
                }
                try {
                    this.e = oh.this.b.l();
                    String strTrim = oh.this.b.m().trim();
                    if (this.e < 0 || !(strTrim.isEmpty() || strTrim.startsWith(Global.SEMICOLON))) {
                        StringBuilder sb = new StringBuilder("expected chunk size and optional extensions but was \"");
                        sb.append(this.e);
                        sb.append(strTrim);
                        sb.append("\"");
                        throw new ProtocolException(sb.toString());
                    }
                    if (this.e == 0) {
                        this.d = false;
                        nz.a(oh.this.a.c(), this.c, oh.this.c());
                        e(true, (IOException) null);
                    }
                    if (!this.d) {
                        return -1L;
                    }
                } catch (NumberFormatException e) {
                    throw new ProtocolException(e.getMessage());
                }
            }
            long jB = super.b(pkVar, Math.min(j, this.e));
            if (jB != -1) {
                this.e -= jB;
                return jB;
            }
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            e(false, (IOException) protocolException);
            throw protocolException;
        }

        @Override // com.facetec.sdk.pz, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.a) {
                return;
            }
            if (this.d && !nh.b(this, TimeUnit.MILLISECONDS)) {
                e(false, (IOException) null);
            }
            this.a = true;
        }
    }

    final class i extends d {
        private boolean e;

        i() {
            super(oh.this, (byte) 0);
        }

        @Override // com.facetec.sdk.oh.d, com.facetec.sdk.pz
        public final long b(pk pkVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            }
            if (this.a) {
                throw new IllegalStateException("closed");
            }
            if (this.e) {
                return -1L;
            }
            long jB = super.b(pkVar, j);
            if (jB != -1) {
                return jB;
            }
            this.e = true;
            e(true, (IOException) null);
            return -1L;
        }

        @Override // com.facetec.sdk.pz, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.a) {
                return;
            }
            if (!this.e) {
                e(false, (IOException) null);
            }
            this.a = true;
        }
    }

    static void a(pp ppVar) {
        qe qeVar = ppVar.b;
        qe qeVar2 = qe.c;
        if (qeVar2 == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        ppVar.b = qeVar2;
        qeVar.d_();
        qeVar.c_();
    }
}
