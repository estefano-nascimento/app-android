package com.facetec.sdk;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.facetec.sdk.mu;
import com.facetec.sdk.nq;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.net.Proxy;
import java.net.Socket;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class nu {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    public static final /* synthetic */ boolean g;
    private static char[] q;
    private static long r;
    public nl a;
    public final md b;
    public final mo c;
    public nc d;
    public final mk e;
    private lz f;
    public boolean h;
    private nq.d i;
    public nx j;
    private int k;
    private boolean l;
    private final Object m;
    private boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final nq f205o;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(int r6, int r7, int r8) {
        /*
            byte[] r0 = com.facetec.sdk.nu.$$a
            int r7 = r7 * 3
            int r7 = r7 + 4
            int r6 = 106 - r6
            int r8 = r8 * 3
            int r1 = 1 - r8
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            r3 = -1
            if (r0 != 0) goto L17
            r4 = r3
            r3 = r7
            goto L2d
        L17:
            r5 = r7
            r7 = r6
            r6 = r5
        L1a:
            int r3 = r3 + 1
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r8) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L27:
            r4 = r0[r6]
            r5 = r3
            r3 = r6
            r6 = r4
            r4 = r5
        L2d:
            int r7 = r7 + r6
            int r6 = r3 + 1
            r3 = r4
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.nu.$$c(int, int, int):java.lang.String");
    }

    static {
        init$0();
        i();
        g = true;
    }

    static void i() {
        q = new char[]{14064, 1518, 20678, 44996, 64224, 51615, 1157, 21351, 44629, 64777, 51227, 1796, 21013, 44799, 64985, 51404, 27764, 24430, 2654, 62794, 40986, 37658, 24073, 2540};
        r = 2979712820565925647L;
    }

    static void init$0() {
        $$a = new byte[]{Ascii.SO, -110, -105, 88};
        $$b = 239;
    }

    private static void p(char c, int i, int i2, Object[] objArr) throws Throwable {
        hh hhVar = new hh();
        long[] jArr = new long[i2];
        hhVar.e = 0;
        while (hhVar.e < i2) {
            int i3 = hhVar.e;
            try {
                Object[] objArr2 = {Integer.valueOf(q[i + i3])};
                Object objD = al.d(-719238807);
                if (objD == null) {
                    char c2 = (char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 45150);
                    int minimumFlingVelocity = ViewConfiguration.getMinimumFlingVelocity();
                    int iMyTid = Process.myTid();
                    byte b2 = (byte) ($$b & 1);
                    byte b3 = (byte) (b2 - 1);
                    objD = al.c(c2, (minimumFlingVelocity >> 16) + 2150, (iMyTid >> 22) + 24, 1926116241, false, $$c(b2, b3, b3), new Class[]{Integer.TYPE});
                }
                Object[] objArr3 = {Long.valueOf(((Long) ((Method) objD).invoke(null, objArr2)).longValue()), Long.valueOf(i3), Long.valueOf(r), Integer.valueOf(c)};
                Object objD2 = al.d(671690243);
                if (objD2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objD2 = al.c((char) Color.green(0), (ViewConfiguration.getWindowTouchSlop() >> 8) + 1834, KeyEvent.getDeadChar(0, 0) + 24, -1880730373, false, $$c(b4, b5, b5), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i3] = ((Long) ((Method) objD2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {hhVar, hhVar};
                Object objD3 = al.d(898558648);
                if (objD3 == null) {
                    char capsMode = (char) TextUtils.getCapsMode("", 0, 0);
                    int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0);
                    int iGreen = Color.green(0);
                    byte length = (byte) $$a.length;
                    byte b6 = (byte) (length - 4);
                    objD3 = al.c(capsMode, 2340 - iIndexOf, iGreen + 24, -1839099840, false, $$c(length, b6, b6), new Class[]{Object.class, Object.class});
                }
                ((Method) objD3).invoke(null, objArr4);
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
            cArr[hhVar.e] = (char) jArr[hhVar.e];
            Object[] objArr5 = {hhVar, hhVar};
            Object objD4 = al.d(898558648);
            if (objD4 == null) {
                char cRed = (char) Color.red(0);
                int tapTimeout = ViewConfiguration.getTapTimeout();
                int maxKeyCode = KeyEvent.getMaxKeyCode();
                byte length2 = (byte) $$a.length;
                byte b7 = (byte) (length2 - 4);
                objD4 = al.c(cRed, 2341 - (tapTimeout >> 16), 24 - (maxKeyCode >> 16), -1839099840, false, $$c(length2, b7, b7), new Class[]{Object.class, Object.class});
            }
            ((Method) objD4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr);
    }

    public nu(mk mkVar, lz lzVar, md mdVar, mo moVar, Object obj) {
        this.e = mkVar;
        this.f = lzVar;
        this.b = mdVar;
        this.c = moVar;
        this.f205o = new nq(lzVar, f(), mdVar, moVar);
        this.m = obj;
    }

    public final nx a(ms msVar, mu.e eVar, boolean z) throws Throwable {
        nx ohVar;
        try {
            nl nlVarE = e(eVar.e(), eVar.c(), eVar.b(), msVar.f198o, msVar.l(), z);
            if (nlVarE.h != null) {
                ohVar = new ok(msVar, eVar, this, nlVarE.h);
            } else {
                nlVarE.b.setSoTimeout(eVar.c());
                nlVarE.f.d().a(eVar.c(), TimeUnit.MILLISECONDS);
                nlVarE.j.d().a(eVar.b(), TimeUnit.MILLISECONDS);
                ohVar = new oh(msVar, this, nlVarE.f, nlVarE.j);
            }
            synchronized (this.e) {
                this.j = ohVar;
            }
            return ohVar;
        } catch (IOException e) {
            throw new ns(e);
        }
    }

    private nl e(int i, int i2, int i3, int i4, boolean z, boolean z2) throws Throwable {
        while (true) {
            nl nlVarA = a(i, i2, i3, i4, z);
            synchronized (this.e) {
                if (nlVarA.n == 0 && !nlVarA.b()) {
                    return nlVarA;
                }
                if (nlVarA.a(z2)) {
                    return nlVarA;
                }
                b();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:162:0x0457, code lost:
    
        throw new java.io.IOException("TLS tunnel buffered too many bytes!");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0712  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x073d A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v69, types: [com.facetec.sdk.pa] */
    /* JADX WARN: Type inference failed for: r0v71, types: [com.facetec.sdk.pa] */
    /* JADX WARN: Type inference failed for: r10v29, types: [com.facetec.sdk.mj] */
    /* JADX WARN: Type inference failed for: r11v13, types: [com.facetec.sdk.mj] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [com.facetec.sdk.mj] */
    /* JADX WARN: Type inference failed for: r12v17, types: [com.facetec.sdk.nd] */
    /* JADX WARN: Type inference failed for: r7v17, types: [com.facetec.sdk.nd] */
    /* JADX WARN: Type inference failed for: r7v33, types: [com.facetec.sdk.pa] */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.facetec.sdk.pa] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.net.Socket, javax.net.ssl.SSLSocket] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.net.Socket, javax.net.ssl.SSLSocket] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35, types: [int] */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v38, types: [com.facetec.sdk.nc] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v52 */
    /* JADX WARN: Type inference failed for: r8v53 */
    /* JADX WARN: Type inference failed for: r8v54 */
    /* JADX WARN: Type inference failed for: r8v55 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.facetec.sdk.nl a(int r19, int r20, int r21, int r22, boolean r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1913
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.nu.a(int, int, int, int, boolean):com.facetec.sdk.nl");
    }

    public final void d(boolean z, nx nxVar, IOException iOException) {
        Socket socketD;
        boolean z2;
        synchronized (this.e) {
            if (nxVar != null) {
                if (nxVar == this.j) {
                    if (!z) {
                        this.a.n++;
                    }
                    socketD = d(z, false, true);
                    z2 = this.n;
                }
            }
            StringBuilder sb = new StringBuilder("expected ");
            sb.append(this.j);
            sb.append(" but was ");
            sb.append(nxVar);
            throw new IllegalStateException(sb.toString());
        }
        nh.c(socketD);
        if (iOException != null) {
            nd.d.a(this.b, iOException);
        } else if (z2) {
            nd.d.a(this.b, null);
        }
    }

    public final nx e() {
        nx nxVar;
        synchronized (this.e) {
            nxVar = this.j;
        }
        return nxVar;
    }

    private nr f() {
        return nd.d.c(this.e);
    }

    public final nl a() {
        nl nlVar;
        synchronized (this) {
            nlVar = this.a;
        }
        return nlVar;
    }

    public final void d() {
        nl nlVar;
        Socket socketD;
        synchronized (this.e) {
            nlVar = this.a;
            socketD = d(false, true, false);
            if (this.a != null) {
                nlVar = null;
            }
        }
        nh.c(socketD);
        if (nlVar != null) {
            nd.d.a(this.b, null);
        }
    }

    public final void b() {
        Socket socketD;
        synchronized (this.e) {
            socketD = d(true, false, false);
        }
        nh.c(socketD);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.net.Socket d(boolean r7, boolean r8, boolean r9) {
        /*
            r6 = this;
            boolean r0 = com.facetec.sdk.nu.g
            if (r0 != 0) goto L13
            com.facetec.sdk.mk r0 = r6.e
            boolean r0 = java.lang.Thread.holdsLock(r0)
            if (r0 == 0) goto Ld
            goto L13
        Ld:
            java.lang.AssertionError r7 = new java.lang.AssertionError
            r7.<init>()
            throw r7
        L13:
            r0 = 0
            if (r9 == 0) goto L18
            r6.j = r0
        L18:
            r9 = 1
            if (r8 == 0) goto L1d
            r6.n = r9
        L1d:
            com.facetec.sdk.nl r8 = r6.a
            if (r8 == 0) goto Lb9
            if (r7 == 0) goto L25
            r8.g = r9
        L25:
            com.facetec.sdk.nx r7 = r6.j
            if (r7 != 0) goto Lb9
            boolean r7 = r6.n
            if (r7 != 0) goto L33
            com.facetec.sdk.nl r7 = r6.a
            boolean r7 = r7.g
            if (r7 == 0) goto Lb9
        L33:
            com.facetec.sdk.nl r7 = r6.a
            r6.b(r7)
            com.facetec.sdk.nl r7 = r6.a
            java.util.List<java.lang.ref.Reference<com.facetec.sdk.nu>> r7 = r7.f204o
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto Lb5
            com.facetec.sdk.nl r7 = r6.a
            long r1 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> Lac
            r3 = 0
            int r8 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            int r8 = r8 + 23167
            char r8 = (char) r8     // Catch: java.lang.Throwable -> Lac
            java.lang.String r1 = ""
            int r1 = android.os.Process.getGidForName(r1)     // Catch: java.lang.Throwable -> Lac
            r2 = 48
            char r2 = android.text.AndroidCharacter.getMirror(r2)     // Catch: java.lang.Throwable -> Lac
            java.lang.Object[] r3 = new java.lang.Object[r9]     // Catch: java.lang.Throwable -> Lac
            int r1 = r1 + r9
            int r2 = 64 - r2
            p(r8, r1, r2, r3)     // Catch: java.lang.Throwable -> Lac
            r8 = 0
            r1 = r3[r8]     // Catch: java.lang.Throwable -> Lac
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Lac
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> Lac
            int r2 = android.graphics.drawable.Drawable.resolveOpacity(r8, r8)     // Catch: java.lang.Throwable -> Lac
            char r2 = (char) r2     // Catch: java.lang.Throwable -> Lac
            r3 = 0
            float r4 = android.graphics.PointF.length(r3, r3)     // Catch: java.lang.Throwable -> Lac
            int r5 = android.graphics.Color.argb(r8, r8, r8, r8)     // Catch: java.lang.Throwable -> Lac
            java.lang.Object[] r9 = new java.lang.Object[r9]     // Catch: java.lang.Throwable -> Lac
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            int r3 = 16 - r3
            int r4 = 8 - r5
            p(r2, r3, r4, r9)     // Catch: java.lang.Throwable -> Lac
            r8 = r9[r8]     // Catch: java.lang.Throwable -> Lac
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> Lac
            java.lang.reflect.Method r8 = r1.getMethod(r8, r0)     // Catch: java.lang.Throwable -> Lac
            java.lang.Object r8 = r8.invoke(r0, r0)     // Catch: java.lang.Throwable -> Lac
            java.lang.Long r8 = (java.lang.Long) r8     // Catch: java.lang.Throwable -> Lac
            long r8 = r8.longValue()     // Catch: java.lang.Throwable -> Lac
            r7.m = r8
            com.facetec.sdk.nd r7 = com.facetec.sdk.nd.d
            com.facetec.sdk.mk r8 = r6.e
            com.facetec.sdk.nl r9 = r6.a
            boolean r7 = r7.c(r8, r9)
            if (r7 == 0) goto Lb5
            com.facetec.sdk.nl r7 = r6.a
            java.net.Socket r7 = r7.a()
            goto Lb6
        Lac:
            r7 = move-exception
            java.lang.Throwable r8 = r7.getCause()
            if (r8 == 0) goto Lb4
            throw r8
        Lb4:
            throw r7
        Lb5:
            r7 = r0
        Lb6:
            r6.a = r0
            r0 = r7
        Lb9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.nu.d(boolean, boolean, boolean):java.net.Socket");
    }

    public final void a(IOException iOException) {
        boolean z;
        Socket socketD;
        synchronized (this.e) {
            if (iOException instanceof ou) {
                og ogVar = ((ou) iOException).b;
                if (ogVar == og.REFUSED_STREAM) {
                    int i = this.k + 1;
                    this.k = i;
                    if (i > 1) {
                        this.d = null;
                        z = true;
                        socketD = d(z, false, true);
                    }
                } else if (ogVar != og.CANCEL) {
                    this.d = null;
                    z = true;
                    socketD = d(z, false, true);
                }
                z = false;
                socketD = d(z, false, true);
            } else {
                nl nlVar = this.a;
                if (nlVar != null && (!nlVar.b() || (iOException instanceof oj))) {
                    if (this.a.n == 0) {
                        nc ncVar = this.d;
                        if (ncVar != null && iOException != null) {
                            nq nqVar = this.f205o;
                            if (ncVar.e().type() != Proxy.Type.DIRECT && nqVar.b.c() != null) {
                                nqVar.b.c().connectFailed(nqVar.b.b().d(), ncVar.e().address(), iOException);
                            }
                            nqVar.d.b(ncVar);
                        }
                        this.d = null;
                    }
                    z = true;
                    socketD = d(z, false, true);
                }
                z = false;
                socketD = d(z, false, true);
            }
        }
        nh.c(socketD);
    }

    public final void e(nl nlVar, boolean z) {
        if (!g && !Thread.holdsLock(this.e)) {
            throw new AssertionError();
        }
        if (this.a != null) {
            throw new IllegalStateException();
        }
        this.a = nlVar;
        this.l = z;
        nlVar.f204o.add(new b(this, this.m));
    }

    private void b(nl nlVar) {
        int size = nlVar.f204o.size();
        for (int i = 0; i < size; i++) {
            if (nlVar.f204o.get(i).get() == this) {
                nlVar.f204o.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public final boolean c() {
        if (this.d != null) {
            return true;
        }
        nq.d dVar = this.i;
        return (dVar != null && dVar.c()) || this.f205o.b();
    }

    public final String toString() {
        nl nlVarA = a();
        return nlVarA != null ? nlVarA.toString() : this.f.toString();
    }

    public static final class b extends WeakReference<nu> {
        public final Object d;

        b(nu nuVar, Object obj) {
            super(nuVar);
            this.d = obj;
        }
    }
}
