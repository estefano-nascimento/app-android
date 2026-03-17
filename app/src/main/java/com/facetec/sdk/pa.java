package com.facetec.sdk;

import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes4.dex */
public class pa {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final pa a;
    private static final Logger c;
    private static char[] d;

    private static String $$c(byte b, byte b2, int i) {
        byte[] bArr = $$a;
        int i2 = i * 3;
        int i3 = (b * 3) + 4;
        int i4 = b2 + 98;
        byte[] bArr2 = new byte[i2 + 1];
        int i5 = -1;
        if (bArr == null) {
            i3++;
            i4 += i2;
        }
        while (true) {
            i5++;
            bArr2[i5] = (byte) i4;
            if (i5 == i2) {
                return new String(bArr2, 0);
            }
            int i6 = bArr[i3];
            i3++;
            i4 += i6;
        }
    }

    public static pa d() {
        return a;
    }

    static void init$0() {
        $$a = new byte[]{121, 74, -2, Ascii.EM};
        $$b = 11;
    }

    static void j() {
        d = new char[]{47251, 47310, 47342, 47331, 47330, 47305, 47299, 47343, 47343, 47329, 47343, 47341, 47336, 47351, 47346, 47330, 47288, 47346, 47351, 47343, 47342, 47339, 47348, 47333, 47334, 47336, 47330};
    }

    @Nullable
    public String b(SSLSocket sSLSocket) {
        return null;
    }

    public void b(SSLSocket sSLSocket, @Nullable String str, List<na> list) throws IOException {
    }

    public boolean b(String str) {
        return true;
    }

    public void d(SSLSocket sSLSocket) {
    }

    public void e(SSLSocketFactory sSLSocketFactory) {
    }

    public void c(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.connect(inetSocketAddress, i);
    }

    public void d(int i, String str, @Nullable Throwable th) {
        c.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public Object d(String str) {
        if (c.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public void a(String str, Object obj) {
        if (obj == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
            str = sb.toString();
        }
        d(5, str, (Throwable) obj);
    }

    public static List<String> e(List<na> list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            na naVar = list.get(i);
            if (naVar != na.HTTP_1_0) {
                arrayList.add(naVar.toString());
            }
        }
        return arrayList;
    }

    private static void h(String str, int[] iArr, boolean z, Object[] objArr) throws Throwable {
        byte[] bArr;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr2 = (byte[]) bytes;
        hj hjVar = new hj();
        int i = 0;
        int i2 = iArr[0];
        byte b = 1;
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        char[] cArr = d;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i6 = 0;
            while (i6 < length) {
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = Integer.valueOf(cArr[i6]);
                    Object objD = al.d(-1287922392);
                    if (objD == null) {
                        objD = al.c((char) KeyEvent.normalizeMetaState(i), KeyEvent.keyCodeFromString("") + 2460, (KeyEvent.getMaxKeyCode() >> 16) + 24, 349480912, false, com.appsamurai.storyly.util.ui.blur.c.c, new Class[]{Integer.TYPE});
                    }
                    cArr2[i6] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                    i6++;
                    i = 0;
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
        char[] cArr3 = new char[i3];
        System.arraycopy(cArr, i2, cArr3, 0, i3);
        if (bArr2 != null) {
            char[] cArr4 = new char[i3];
            hjVar.c = 0;
            char c2 = 0;
            while (hjVar.c < i3) {
                if (bArr2[hjVar.c] == b) {
                    int i7 = hjVar.c;
                    char c3 = cArr3[hjVar.c];
                    Object[] objArr3 = new Object[2];
                    objArr3[b] = Integer.valueOf(c2);
                    objArr3[0] = Integer.valueOf(c3);
                    Object objD2 = al.d(966199657);
                    if (objD2 == null) {
                        char maximumFlingVelocity = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                        int scrollDefaultDelay = ViewConfiguration.getScrollDefaultDelay();
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        byte b2 = (byte) 0;
                        String str$$c = $$c(b2, b2, b2);
                        Class[] clsArr = new Class[2];
                        clsArr[0] = Integer.TYPE;
                        clsArr[b] = Integer.TYPE;
                        objD2 = al.c(maximumFlingVelocity, (scrollDefaultDelay >> 16) + 2054, 25 - (jUptimeMillis > 0L ? 1 : (jUptimeMillis == 0L ? 0 : -1)), -1636273263, false, str$$c, clsArr);
                    }
                    cArr4[i7] = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
                } else {
                    int i8 = hjVar.c;
                    char c4 = cArr3[hjVar.c];
                    Object[] objArr4 = new Object[2];
                    objArr4[b] = Integer.valueOf(c2);
                    objArr4[0] = Integer.valueOf(c4);
                    Object objD3 = al.d(-1755423365);
                    if (objD3 == null) {
                        byte b3 = (byte) 0;
                        objD3 = al.c((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - b), 963 - TextUtils.lastIndexOf("", '0', 0), View.MeasureSpec.getSize(0) + 24, 816916355, false, $$c(b3, (byte) (b3 | 6), b3), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i8] = ((Character) ((Method) objD3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr4[hjVar.c];
                Object[] objArr5 = {hjVar, hjVar};
                Object objD4 = al.d(-1890346561);
                if (objD4 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = (byte) (b4 + 5);
                    bArr = bArr2;
                    objD4 = al.c((char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 58394), 1763 - (ViewConfiguration.getTapTimeout() >> 16), 25 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 683467591, false, $$c(b4, b5, (byte) (b5 - 5)), new Class[]{Object.class, Object.class});
                } else {
                    bArr = bArr2;
                }
                ((Method) objD4).invoke(null, objArr5);
                bArr2 = bArr;
                b = 1;
            }
            cArr3 = cArr4;
        }
        if (i5 > 0) {
            char[] cArr5 = new char[i3];
            System.arraycopy(cArr3, 0, cArr5, 0, i3);
            int i9 = i3 - i5;
            System.arraycopy(cArr5, 0, cArr3, i9, i5);
            System.arraycopy(cArr5, i5, cArr3, 0, i9);
        }
        if (z) {
            char[] cArr6 = new char[i3];
            int i10 = 0;
            while (true) {
                hjVar.c = i10;
                if (hjVar.c >= i3) {
                    break;
                }
                cArr6[hjVar.c] = cArr3[(i3 - hjVar.c) - 1];
                i10 = hjVar.c + 1;
            }
            cArr3 = cArr6;
        }
        if (i4 > 0) {
            int i11 = 0;
            while (true) {
                hjVar.c = i11;
                if (hjVar.c >= i3) {
                    break;
                }
                cArr3[hjVar.c] = (char) (cArr3[hjVar.c] - iArr[2]);
                i11 = hjVar.c + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    public pg a(X509TrustManager x509TrustManager) {
        return new pi(e(x509TrustManager));
    }

    public static boolean g() throws Throwable {
        try {
            Object[] objArr = {"java.vm.name"};
            Object[] objArr2 = new Object[1];
            h("\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000", new int[]{0, 16, 0, 10}, true, objArr2);
            Class<?> cls = Class.forName((String) objArr2[0]);
            Object[] objArr3 = new Object[1];
            h("\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000", new int[]{16, 11, 0, 0}, true, objArr3);
            return "Dalvik".equals(cls.getMethod((String) objArr3[0], String.class).invoke(null, objArr));
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public SSLContext b() {
        try {
            Object[] objArr = {"java.specification.version"};
            Object[] objArr2 = new Object[1];
            h("\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000", new int[]{0, 16, 0, 10}, true, objArr2);
            Class<?> cls = Class.forName((String) objArr2[0]);
            Object[] objArr3 = new Object[1];
            h("\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000", new int[]{16, 11, 0, 0}, true, objArr3);
            if ("1.7".equals(cls.getMethod((String) objArr3[0], String.class).invoke(null, objArr))) {
                try {
                    return SSLContext.getInstance("TLSv1.2");
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            try {
                return SSLContext.getInstance("TLS");
            } catch (NoSuchAlgorithmException e) {
                throw new IllegalStateException("No TLS provider", e);
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public pm e(X509TrustManager x509TrustManager) {
        return new ph(x509TrustManager.getAcceptedIssuers());
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    static {
        pa paVarC;
        init$0();
        j();
        if (g()) {
            paVarC = ov.c();
            if (paVarC == null && (paVarC = oy.a()) == null) {
                throw new NullPointerException("No platform found on Android");
            }
        } else {
            try {
                Object[] objArr = {"okhttp.platform"};
                Object[] objArr2 = new Object[1];
                h("\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000", new int[]{0, 16, 0, 10}, true, objArr2);
                Class<?> cls = Class.forName((String) objArr2[0]);
                Object[] objArr3 = new Object[1];
                h("\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000", new int[]{16, 11, 0, 0}, true, objArr3);
                if (((!"conscrypt".equals(cls.getMethod((String) objArr3[0], String.class).invoke(null, objArr)) && !"Conscrypt".equals(Security.getProviders()[0].getName())) || (paVarC = ox.c()) == null) && (paVarC = pb.a()) == null && (paVarC = pd.c()) == null) {
                    paVarC = new pa();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        a = paVarC;
        c = Logger.getLogger(ms.class.getName());
    }
}
