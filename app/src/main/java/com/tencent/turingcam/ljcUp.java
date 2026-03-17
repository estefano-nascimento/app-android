package com.tencent.turingcam;

import android.content.Context;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.Global;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.tencent.turingcam.TUmP8.spXPg;
import com.tencent.turingface.sdk.mfa_pri.B9LVG;
import com.tencent.turingface.sdk.mfa_pri.TNative$aa;
import java.util.HashMap;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes10.dex */
public class ljcUp {
    private static final byte[] $$d = {44, ByteSourceJsonBootstrapper.UTF8_BOM_1, -39, -107, 37, -10, -4, -4, -36, Ascii.CAN, -18, -4, 0};
    private static final int $$e = 33;
    private static final byte[] $$a = {80, 67, 127, 62, 6, 2, -4, 10, -2, Ascii.VT, -2, 0, 3, Ascii.SYN, 7, -4, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, 41, 40, -2, Ascii.VT, -6, 9, -3, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, Ascii.SUB, 46, -6, Ascii.ETB, 5, -34, 40, -9, 8, 6, Ascii.DC2, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, 42, 38, 3, -4, 10, -2, 3, Ascii.DC4, -29, 40, -2, Ascii.VT, -6, 9, -3, -4, Ascii.SUB, -16, -46, 67, -6, Ascii.DC2, -2, -52, Ascii.SUB, 46, -6, Ascii.ETB, 5, 3, Ascii.DC4, -44, 46, -6, Ascii.ETB, 5, -34, 40, -9, 8, 6, Ascii.DC2, 8, -9, 8, -19, 34, -2, Ascii.NAK, -12, Ascii.SYN, Ascii.FF, 8, -9, 8, -19, 34, -2, Ascii.NAK, -12, Ascii.SYN, Ascii.FF, PSSSigner.TRAILER_IMPLICIT, 16, -30, 40, -9, 8, -8, Ascii.CAN, -6, Ascii.DC2, -12, -20, 40, -9, 8};
    private static final int $$b = 249;
    public static final long a = System.currentTimeMillis();
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final B9LVG d = new B9LVG(false);
    public static final B9LVG e = new B9LVG(true);

    public static void a(k7FCJ k7fcj) {
        TUmP8 tUmP8 = TUmP8.l;
        tUmP8.a = k7fcj;
        if (!tUmP8.c) {
            tUmP8.c = true;
            arWPM.a(k7fcj.b());
            StringBuilder sb = new StringBuilder("TuringFdCore_90_");
            sb.append(KKOXW.a);
            sb.append("_mfa_pri");
            HandlerThread handlerThread = new HandlerThread(sb.toString(), -8);
            handlerThread.start();
            tUmP8.b = tUmP8.new spXPg(handlerThread.getLooper(), k7fcj.b());
            sUvea suvea = new sUvea(tUmP8.b);
            tUmP8.d = suvea;
            com.tencent.turingface.sdk.mfa_pri.Bi3eT bi3eT = com.tencent.turingface.sdk.mfa_pri.Bi3eT.g;
            bi3eT.d = k7fcj;
            bi3eT.e = suvea;
            Set<Integer> set = k7fcj.f245x;
            if (set != null) {
                synchronized (bi3eT.a) {
                    bi3eT.a.addAll(set);
                }
            }
            String str = Build.BRAND;
            if ("xiaomi".equalsIgnoreCase(str) || "redmi".equalsIgnoreCase(str)) {
                synchronized (bi3eT.a) {
                    bi3eT.a.add(148);
                }
            }
            int[] iArr = VBlVU.a;
            if (iArr.length > 0) {
                synchronized (bi3eT.a) {
                    for (int i : iArr) {
                        bi3eT.a.add(Integer.valueOf(i));
                    }
                }
            }
            bi3eT.b();
            new wiSNn(tUmP8).start();
        }
        OF1Jz.a();
        com.tencent.turingface.sdk.mfa_pri.F2BEC f2bec = com.tencent.turingface.sdk.mfa_pri.F2BEC.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0336, code lost:
    
        if (r1.invoke(r7, r0, r8) == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x036b, code lost:
    
        if (r1.invoke(r7, r0, r8) != null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x036d, code lost:
    
        r0 = r0.substring(r0.lastIndexOf("/") + 4, r0.length() - 3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int b(com.tencent.turingcam.k7FCJ r33) {
        /*
            Method dump skipped, instruction units count: 1044
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.turingcam.ljcUp.b(com.tencent.turingcam.k7FCJ):int");
    }

    public static int c(k7FCJ k7fcj) {
        Context contextB = k7fcj.b();
        HashMap map = new HashMap();
        lkZFD lkzfd = lkZFD.f;
        boolean zA = FLlEM.a();
        map.put("2008", (zA && lkzfd.a("e_w_d", false)) ? "1" : AdkSettings.PLATFORM_TYPE_MOBILE);
        map.put("2009", (zA && lkzfd.a("e_r_d", true)) ? "1" : AdkSettings.PLATFORM_TYPE_MOBILE);
        map.put("2010", (zA && lkzfd.a("e_w_nd", true)) ? "1" : AdkSettings.PLATFORM_TYPE_MOBILE);
        map.put("2011", (zA && lkzfd.a("e_r_nd", true)) ? "1" : AdkSettings.PLATFORM_TYPE_MOBILE);
        map.put("2025", AdkSettings.PLATFORM_TYPE_MOBILE);
        map.put("2028", AdkSettings.PLATFORM_TYPE_MOBILE);
        try {
            return ZY08E.b(TNative$aa.i90_2E8CB56FE7DFB648(new SparseArray(), contextB, map, d, e, XjdKN.a.b())) != 0 ? -10020 : 0;
        } catch (Throwable unused) {
            return -10020;
        }
    }

    public static void d(k7FCJ k7fcj) {
        if (k7fcj.s) {
            com.tencent.turingface.sdk.mfa_pri.B9LVG b9lvgB = com.tencent.turingface.sdk.mfa_pri.B9LVG.c.b();
            com.tencent.turingface.sdk.mfa_pri.wmqhz wmqhzVar = k7fcj.a;
            int i = k7fcj.v;
            synchronized (b9lvgB) {
                if (wmqhzVar != null) {
                    if (b9lvgB.b.compareAndSet(false, true)) {
                        HandlerThread handlerThread = new HandlerThread("TuringFdTMFShark");
                        handlerThread.start();
                        B9LVG.ShGzN shGzN = new B9LVG.ShGzN(handlerThread.getLooper(), wmqhzVar, new kC0XR(), i);
                        b9lvgB.a = shGzN;
                        String str = com.tencent.turingface.sdk.mfa_pri.SWw7W.a;
                        int i2 = L32b7.a;
                        com.tencent.turingface.sdk.mfa_pri.SWw7W.b = "tmf_";
                        Message.obtain(shGzN, 1).sendToTarget();
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void f(int r6, byte r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 + 100
            int r7 = 128 - r7
            int r0 = r8 + 6
            byte[] r1 = com.tencent.turingcam.ljcUp.$$a
            byte[] r0 = new byte[r0]
            int r8 = r8 + 5
            r2 = 0
            if (r1 != 0) goto L12
            r3 = r7
            r4 = r2
            goto L2a
        L12:
            r3 = r2
        L13:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L22:
            int r7 = r7 + 1
            r3 = r1[r7]
            r5 = r7
            r7 = r6
            r6 = r3
            r3 = r5
        L2a:
            int r7 = r7 + r6
            int r6 = r7 + (-5)
            r7 = r3
            r3 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.turingcam.ljcUp.f(int, byte, byte, java.lang.Object[]):void");
    }

    private static void g(byte b2, byte b3, int i, Object[] objArr) {
        int i2 = (i * 4) + 67;
        int i3 = b2 * 3;
        byte[] bArr = $$d;
        int i4 = (b3 * 2) + 4;
        byte[] bArr2 = new byte[10 - i3];
        int i5 = 9 - i3;
        int i6 = -1;
        if (bArr == null) {
            i2 = i5 + i2 + 7;
            i4++;
        }
        while (true) {
            i6++;
            bArr2[i6] = (byte) i2;
            if (i6 == i5) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                i2 = i2 + bArr[i4] + 7;
                i4++;
            }
        }
    }

    public static String b() {
        k7FCJ k7fcj;
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.SIMPLIFIED_CHINESE, "TuringFD v%d", 90));
        sb.append(" (2E8CB56FE7DFB648, mfa_pri, e7dd475");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("tss");
        if (!sb2.toString().isEmpty()) {
            sb2.append(Global.SEMICOLON);
        }
        sb2.append("rfr");
        if (!sb2.toString().isEmpty()) {
            sb2.append(Global.SEMICOLON);
        }
        sb2.append("ite");
        if (!sb2.toString().isEmpty()) {
            sb2.append(Global.SEMICOLON);
        }
        sb2.append("rs");
        String string = sb2.toString();
        if (!TextUtils.isEmpty(string)) {
            sb.append(", ");
            sb.append(string);
        }
        sb.append(", ");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("pri");
        if (!sb3.toString().isEmpty()) {
            sb3.append(Global.SEMICOLON);
        }
        sb3.append("tmfshark");
        sb.append(sb3.toString());
        sb.append(String.format(Locale.SIMPLIFIED_CHINESE, ", compiled %s)", "2025_07_08_16_08_15"));
        synchronized (k7FCJ.class) {
            k7fcj = k7FCJ.z;
        }
        if (k7fcj != null) {
            sb.append(" [");
            StringBuilder sb4 = new StringBuilder();
            StringBuilder sbA = yMdp8.a("url(");
            sbA.append(TextUtils.join(",", k7fcj.h));
            sbA.append(")");
            sb4.append(sbA.toString());
            StringBuilder sb5 = new StringBuilder("c(");
            sb5.append(k7fcj.e);
            sb5.append(")");
            String string2 = sb5.toString();
            if (!sb4.toString().isEmpty()) {
                sb4.append(Global.SEMICOLON);
            }
            sb4.append(string2);
            if (k7fcj.w) {
                if (!sb4.toString().isEmpty()) {
                    sb4.append(Global.SEMICOLON);
                }
                sb4.append("ext");
            }
            sb.append(sb4.toString());
            sb.append("]");
        }
        return sb.toString();
    }

    public static int a() {
        k7FCJ k7fcj;
        if (!c.get()) {
            return -10002;
        }
        if (KKOXW.a == 0) {
            return -10018;
        }
        if (!b.get()) {
            return -10001;
        }
        synchronized (k7FCJ.class) {
            k7fcj = k7FCJ.z;
        }
        return !k7fcj.c().a() ? -10019 : 0;
    }
}
