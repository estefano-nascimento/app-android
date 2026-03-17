package com.tencent.turingface.sdk.mfa_pri;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.tencent.turingcam.Ckq8l;
import com.tencent.turingcam.KKOXW;
import com.tencent.turingcam.RYhXO;
import com.tencent.turingcam.TUmP8;
import com.tencent.turingcam.VoByK;
import com.tencent.turingcam.YVsFX;
import com.tencent.turingcam.ZY08E;
import com.tencent.turingcam.k7FCJ;
import com.tencent.turingcam.lkZFD;
import com.tencent.turingcam.sUvea;
import com.tencent.turingcam.tfWT8;
import com.tencent.turingcam.usfPi;
import com.tencent.turingcam.yMdp8;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public class Bi3eT {
    public static final Bi3eT g = new Bi3eT();
    public static final Set<Integer> h;
    public k7FCJ d;
    public sUvea e;
    public final Set<Integer> a = new HashSet();
    public final Set<Integer> b = new HashSet();
    public final Object c = new Object();
    public final RYhXO f = new spXPg();

    public class spXPg implements RYhXO {
        @Override // com.tencent.turingcam.RYhXO
        public boolean a(y8N3A y8n3a) {
            if (y8n3a.a == -7) {
                return false;
            }
            return !y8n3a.a();
        }
    }

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(2);
        hashSet.add(6);
        hashSet.add(3);
        hashSet.add(32);
        hashSet.add(5);
        hashSet.add(4);
        hashSet.add(40);
        hashSet.add(43);
        hashSet.add(19);
        hashSet.add(36);
        hashSet.add(45);
        hashSet.add(136);
        hashSet.add(143);
        hashSet.add(144);
        hashSet.add(10002);
        hashSet.add(10003);
        int i = KKOXW.a;
        if (i == 105668 || i == 105928 || i == 108168) {
            hashSet.add(18);
        }
        h = Collections.unmodifiableSet(hashSet);
    }

    public long a(Context context) {
        long jCurrentTimeMillis = 0;
        if (lkZFD.f.d()) {
            return 0L;
        }
        try {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            b(context);
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            b();
            return jCurrentTimeMillis;
        } catch (Throwable unused) {
            return jCurrentTimeMillis;
        }
    }

    public final void b() {
        Map<Integer, Integer> mapEmptyMap;
        try {
            VoByK voByKB = lkZFD.f.b();
            if (voByKB == null || (mapEmptyMap = voByKB.e) == null) {
                mapEmptyMap = Collections.emptyMap();
            }
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            for (Map.Entry<Integer, Integer> entry : mapEmptyMap.entrySet()) {
                if (entry.getValue().intValue() == 0) {
                    hashSet.add(entry.getKey());
                } else {
                    hashSet2.add(entry.getKey());
                }
            }
            synchronized (this.b) {
                this.b.clear();
                this.b.addAll(h);
                this.b.addAll(hashSet);
                this.b.removeAll(hashSet2);
                synchronized (this.a) {
                    this.b.addAll(this.a);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final byte[] a(Context context, boolean z) {
        byte[] bArr = new byte[0];
        HashMap map = new HashMap();
        String str = "";
        StringBuilder sbA = yMdp8.a("");
        sbA.append(KKOXW.a);
        map.put("1", sbA.toString());
        k7FCJ k7fcj = this.d;
        if (!TextUtils.isEmpty(k7fcj.f244o)) {
            str = k7fcj.f244o;
        }
        map.put("101", str);
        VoByK voByKB = lkZFD.f.b();
        if (voByKB != null) {
            map.put("2026", String.valueOf(voByKB.a));
            map.put("2027", String.valueOf(voByKB.c));
        }
        map.put("207", TUmP8.l.a(context).a);
        if (z) {
            map.put("264", YVsFX.a());
        } else {
            map.put("264", "PPNA");
        }
        try {
            SparseArray sparseArray = new SparseArray();
            String str2 = Ckq8l.a;
            SparseArray<Object> sparseArrayE90_2E8CB56FE7DFB648 = TNative$aa.e90_2E8CB56FE7DFB648(sparseArray, context, map, 0);
            return ZY08E.b(sparseArrayE90_2E8CB56FE7DFB648) != 0 ? bArr : ZY08E.a(sparseArrayE90_2E8CB56FE7DFB648);
        } catch (Throwable unused) {
            return bArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(android.content.Context r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.c     // Catch: java.lang.Throwable -> L84
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L84
            com.tencent.turingcam.lkZFD r1 = com.tencent.turingcam.lkZFD.f     // Catch: java.lang.Throwable -> L81
            boolean r2 = r1.d()     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto L36
            com.tencent.turingcam.sUvea r2 = r9.e     // Catch: java.lang.Throwable -> L81
            java.lang.String r3 = "501"
            long r2 = r2.a(r10, r3)     // Catch: java.lang.Throwable -> L81
            com.tencent.turingcam.VoByK r4 = r1.b()     // Catch: java.lang.Throwable -> L81
            if (r4 == 0) goto L21
            long r4 = r4.f     // Catch: java.lang.Throwable -> L81
            r6 = 0
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 > 0) goto L24
        L21:
            r4 = 57600(0xe100, double:2.8458E-319)
        L24:
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L81
            long r6 = r6 - r2
            long r2 = java.lang.Math.abs(r6)     // Catch: java.lang.Throwable -> L81
            r6 = 1000(0x3e8, double:4.94E-321)
            long r4 = r4 * r6
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 > 0) goto L36
            monitor-exit(r0)
            return
        L36:
            com.tencent.turingcam.k7FCJ r2 = r9.d     // Catch: java.lang.Throwable -> L81
            com.tencent.turingcam.JD1Ej r2 = r2.c()     // Catch: java.lang.Throwable -> L81
            boolean r2 = r2.a()     // Catch: java.lang.Throwable -> L81
            byte[] r5 = r9.a(r10, r2)     // Catch: java.lang.Throwable -> L81
            int r3 = r5.length     // Catch: java.lang.Throwable -> L81
            if (r3 != 0) goto L49
            monitor-exit(r0)
            return
        L49:
            com.tencent.turingface.sdk.mfa_pri.z5VDt r3 = com.tencent.turingface.sdk.mfa_pri.z5VDt.a     // Catch: java.lang.Throwable -> L81
            r4 = 4
            r6 = 8120(0x1fb8, float:1.1379E-41)
            r7 = 18120(0x46c8, float:2.5392E-41)
            com.tencent.turingcam.RYhXO r8 = r9.f     // Catch: java.lang.Throwable -> L81
            com.tencent.turingcam.jfo8q r3 = r3.a(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L81
            byte[] r3 = r3.d     // Catch: java.lang.Throwable -> L81
            com.tencent.turingcam.VoByK r3 = r9.a(r3)     // Catch: java.lang.Throwable -> L81
            if (r3 != 0) goto L60
            monitor-exit(r0)
            return
        L60:
            r1.a(r3, r2)     // Catch: java.lang.Throwable -> L81
            if (r2 == 0) goto L7f
            com.tencent.turingcam.sUvea r1 = r9.e     // Catch: java.lang.Throwable -> L81
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L81
            java.lang.String r3 = ""
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L81
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L81
            r2.append(r3)     // Catch: java.lang.Throwable -> L81
            java.lang.String r3 = "501"
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L81
            r4 = 1
            r1.a(r10, r3, r2, r4)     // Catch: java.lang.Throwable -> L81
        L7f:
            monitor-exit(r0)
            return
        L81:
            r10 = move-exception
            monitor-exit(r0)
            throw r10     // Catch: java.lang.Throwable -> L84
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.turingface.sdk.mfa_pri.Bi3eT.b(android.content.Context):void");
    }

    public final VoByK a(byte[] bArr) {
        String str = Ckq8l.a;
        try {
            usfPi usfpi = new usfPi();
            usfpi.a(new tfWT8(bArr));
            int i = usfpi.a;
            if (i < 0) {
                return null;
            }
            if (i == 1) {
                return new VoByK();
            }
            VoByK voByK = usfpi.b;
            if (voByK == null) {
                return new VoByK();
            }
            int i2 = KKOXW.a;
            long j = voByK.a;
            long j2 = voByK.c;
            for (Map.Entry<Integer, Integer> entry : voByK.e.entrySet()) {
            }
            Map<String, String> map = voByK.g;
            if (map != null) {
                for (String str2 : map.keySet()) {
                }
            }
            return voByK;
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean a(int i) {
        boolean zContains;
        synchronized (this.b) {
            zContains = this.b.contains(Integer.valueOf(i));
        }
        return !zContains;
    }

    public String a() {
        StringBuilder sb = new StringBuilder();
        synchronized (this.b) {
            for (Integer num : this.b) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(num);
            }
        }
        return sb.toString();
    }
}
