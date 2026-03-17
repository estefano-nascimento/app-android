package com.facetec.sdk;

import android.graphics.ImageFormat;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.dynatrace.android.agent.Global;
import com.facetec.sdk.ol;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.reflect.Method;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes4.dex */
public final class nl extends ol.e {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static long r;
    Socket a;
    Socket b;
    final nc c;
    mn d;
    final mk e;
    pr f;
    public boolean g;
    ol h;
    na i;
    pj j;
    public int n;
    public int k = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final List<Reference<nu>> f204o = new ArrayList();
    public long m = Long.MAX_VALUE;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(byte r6, short r7, byte r8) {
        /*
            int r7 = r7 + 4
            int r6 = r6 * 4
            int r6 = r6 + 1
            byte[] r0 = com.facetec.sdk.nl.$$a
            int r8 = 110 - r8
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L12
            r3 = r6
            r4 = r2
            goto L24
        L12:
            r3 = r2
        L13:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            int r7 = r7 + 1
            if (r4 != r6) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L22:
            r3 = r0[r7]
        L24:
            int r8 = r8 + r3
            r3 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.nl.$$c(byte, short, byte):java.lang.String");
    }

    static {
        init$0();
        r = 8624109254224888301L;
    }

    static void init$0() {
        $$a = new byte[]{112, 116, 56, -106};
        $$b = 110;
    }

    public final Socket a() {
        return this.b;
    }

    public final boolean b() {
        return this.h != null;
    }

    public final mn c() {
        return this.d;
    }

    public final nc e() {
        return this.c;
    }

    private static void p(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray = str != null ? str.toCharArray() : str;
        hu huVar = new hu();
        char[] cArrB = hu.b(r ^ 4732878740741522786L, charArray, i);
        int i2 = 4;
        huVar.b = 4;
        while (huVar.b < cArrB.length) {
            huVar.e = huVar.b - i2;
            int i3 = huVar.b;
            try {
                Object[] objArr2 = {Long.valueOf(cArrB[huVar.b] ^ cArrB[huVar.b % i2]), Long.valueOf(huVar.e), Long.valueOf(r)};
                Object objD = al.d(-474326228);
                if (objD == null) {
                    byte b = (byte) 0;
                    byte b2 = (byte) (b - 1);
                    objD = al.c((char) (6934 - ImageFormat.getBitsPerPixel(0)), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 2388, TextUtils.indexOf("", "", 0) + 23, 1146429908, false, $$c(b, b2, (byte) (-b2)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE});
                }
                cArrB[i3] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {huVar, huVar};
                Object objD2 = al.d(-57140341);
                if (objD2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 - 1);
                    objD2 = al.c((char) View.MeasureSpec.getMode(0), Process.getGidForName("") + 886, (ViewConfiguration.getTouchSlop() >> 8) + 32, 1534550387, false, $$c(b3, b4, (byte) (b4 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objD2).invoke(null, objArr3);
                i2 = 4;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArrB, 4, cArrB.length - 4);
    }

    public nl(mk mkVar, nc ncVar) {
        this.e = mkVar;
        this.c = ncVar;
    }

    final void c(int i, int i2) throws IOException {
        Socket socketCreateSocket;
        Proxy proxyE = this.c.e();
        lz lzVarD = this.c.d();
        if (proxyE.type() == Proxy.Type.DIRECT || proxyE.type() == Proxy.Type.HTTP) {
            socketCreateSocket = lzVarD.c.createSocket();
        } else {
            socketCreateSocket = new Socket(proxyE);
        }
        this.a = socketCreateSocket;
        this.c.b();
        this.a.setSoTimeout(i2);
        try {
            pa.d().c(this.a, this.c.b(), i);
            try {
                this.f = pt.d(pt.d(this.a));
                this.j = pt.e(pt.a(this.a));
            } catch (NullPointerException e) {
                if ("throw with null exception".equals(e.getMessage())) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            StringBuilder sb = new StringBuilder("Failed to connect to ");
            sb.append(this.c.b());
            ConnectException connectException = new ConnectException(sb.toString());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    final void c(int i) throws IOException {
        this.b.setSoTimeout(0);
        ol.b bVar = new ol.b();
        Socket socket = this.b;
        String strG = this.c.d().b().g();
        pr prVar = this.f;
        pj pjVar = this.j;
        bVar.b = socket;
        bVar.c = strG;
        bVar.a = prVar;
        bVar.e = pjVar;
        bVar.d = this;
        bVar.i = i;
        ol olVar = new ol(bVar);
        this.h = olVar;
        olVar.n.d();
        olVar.n.c(olVar.l);
        if (olVar.l.e() != 65535) {
            olVar.n.c(0, r0 - 65535);
        }
        new Thread(olVar.r).start();
    }

    public final boolean a(lz lzVar, @Nullable nc ncVar) {
        if (this.f204o.size() >= this.k || this.g || !nd.d.e(this.c.d(), lzVar)) {
            return false;
        }
        if (lzVar.b().g().equals(e().d().b().g())) {
            return true;
        }
        if (this.h == null || ncVar == null || ncVar.e().type() != Proxy.Type.DIRECT || this.c.e().type() != Proxy.Type.DIRECT || !this.c.b().equals(ncVar.b()) || ncVar.d().j() != pf.d || !b(lzVar.b())) {
            return false;
        }
        try {
            lzVar.f().e(lzVar.b().g(), c().a());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public final boolean b(mv mvVar) {
        if (mvVar.h() != this.c.d().b().h()) {
            return false;
        }
        if (mvVar.g().equals(this.c.d().b().g())) {
            return true;
        }
        return this.d != null && pf.d.a(mvVar.g(), (X509Certificate) this.d.a().get(0));
    }

    public final void d() {
        nh.c(this.a);
    }

    public final boolean a(boolean z) throws Throwable {
        if (this.b.isClosed() || this.b.isInputShutdown() || this.b.isOutputShutdown()) {
            return false;
        }
        ol olVar = this.h;
        if (olVar == null) {
            if (z) {
                try {
                    int soTimeout = this.b.getSoTimeout();
                    try {
                        this.b.setSoTimeout(1);
                        return !this.f.b();
                    } finally {
                        this.b.setSoTimeout(soTimeout);
                    }
                } catch (SocketTimeoutException unused) {
                } catch (IOException unused2) {
                    return false;
                }
            }
            return true;
        }
        try {
            Object[] objArr = new Object[1];
            p("诰ҡ\ueef5뜛讚䁏枝竗駢分痎梜꿯消䌰䕇봷羖兂댗", -TextUtils.indexOf((CharSequence) "", '0', 0, 0), objArr);
            Class<?> cls = Class.forName((String) objArr[0]);
            Object[] objArr2 = new Object[1];
            p("㪙伌\udff8\udf9f㫷\u0be2嚈ቝ⣱\u19ae䓏\u0013", -(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), objArr2);
            return olVar.e(((Long) cls.getMethod((String) objArr2[0], null).invoke(null, null)).longValue());
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    @Override // com.facetec.sdk.ol.e
    public final void d(os osVar) throws IOException {
        osVar.c(og.REFUSED_STREAM);
    }

    @Override // com.facetec.sdk.ol.e
    public final void e(ol olVar) {
        synchronized (this.e) {
            this.k = olVar.d();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        sb.append(this.c.d().b().g());
        sb.append(Global.COLON);
        sb.append(this.c.d().b().h());
        sb.append(", proxy=");
        sb.append(this.c.e());
        sb.append(" hostAddress=");
        sb.append(this.c.b());
        sb.append(" cipherSuite=");
        mn mnVar = this.d;
        sb.append(mnVar != null ? mnVar.e : "none");
        sb.append(" protocol=");
        sb.append(this.i);
        sb.append('}');
        return sb.toString();
    }
}
