package com.tencent.turingcam;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.SparseArray;
import com.dynatrace.android.agent.AdkSettings;
import com.samsung.android.sdk.samsungpay.v2.SpayValidity;
import com.tencent.turingcam.b0J7G;
import com.tencent.turingface.sdk.mfa_pri.TNative$aa;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public class OF1Jz {
    public static final String a = IJMwu.a(IJMwu.a1);
    public static final AtomicReference<HDnuc> b;

    public static class spXPg implements Callable<HDnuc> {
        public static final HashMap<String, FutureTask<HDnuc>> d = new HashMap<>();
        public final String a;
        public final Map<Integer, String> b;
        public final boolean c;

        /* JADX INFO: renamed from: com.tencent.turingcam.OF1Jz$spXPg$spXPg */
        public class C0263spXPg implements Comparator<Integer> {
            @Override // java.util.Comparator
            public int compare(Integer num, Integer num2) {
                return num.intValue() - num2.intValue();
            }
        }

        public spXPg(Map<Integer, String> map, boolean z) {
            String string;
            this.b = map;
            this.c = z;
            if (map == null || map.isEmpty()) {
                string = "";
            } else {
                TreeMap treeMap = new TreeMap(new C0263spXPg());
                treeMap.putAll(map);
                Iterator it = treeMap.keySet().iterator();
                StringBuilder sb = new StringBuilder();
                while (it.hasNext()) {
                    sb.append((String) treeMap.get((Integer) it.next()));
                }
                string = sb.toString();
            }
            this.a = string;
        }

        public FutureTask<HDnuc> a() {
            FutureTask<HDnuc> futureTask;
            HashMap<String, FutureTask<HDnuc>> map = d;
            synchronized (map) {
                Iterator<Map.Entry<String, FutureTask<HDnuc>>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    if (it.next().getValue().isDone()) {
                        it.remove();
                    }
                }
                HashMap<String, FutureTask<HDnuc>> map2 = d;
                futureTask = map2.get(this.a);
                if (futureTask == null || futureTask.isDone()) {
                    futureTask = new FutureTask<>(this);
                    CTNYx.a.submit(futureTask);
                    map2.put(this.a, futureTask);
                }
            }
            return futureTask;
        }

        @Override // java.util.concurrent.Callable
        public HDnuc call() {
            Context context;
            synchronized (arWPM.class) {
                context = arWPM.a;
            }
            xEKdO xekdo = new xEKdO();
            try {
                com.tencent.turingface.sdk.mfa_pri.Bi3eT.g.a(context);
                xekdo.b = 0;
                xekdo.e = System.currentTimeMillis();
                byte[] bArrA = OF1Jz.a(context, this.b, xekdo, this.c);
                xekdo.f = System.currentTimeMillis();
                xekdo.c = bArrA.length;
                HDnuc hDnucA = OF1Jz.a(context, bArrA, xekdo);
                OF1Jz.a(context, hDnucA);
                OF1Jz.a(context, xekdo);
                return hDnucA;
            } catch (Throwable unused) {
                return new HDnuc(-10015);
            }
        }
    }

    static {
        IJMwu.a(IJMwu.e1);
        b = new AtomicReference<>(null);
    }

    public static void a() {
        Context context;
        Method method;
        UMDtK<OViPc> uMDtK = CXNbL.a;
        if (lkZFD.f.a("enable_risk_click", false)) {
            if (Build.VERSION.SDK_INT >= 28) {
                Object obj = Uq36s.a;
                String[] strArr = {"L"};
                if (obj == null || (method = Uq36s.b) == null) {
                    WOMZP.a();
                } else {
                    try {
                        method.invoke(obj, strArr);
                    } catch (Throwable unused) {
                        WOMZP.a();
                    }
                }
            }
            A0y4R a0y4R = CXNbL.e;
            synchronized (b0J7G.class) {
                WeakHashMap<Activity, Object> weakHashMap = b0J7G.a;
                if (a0y4R != null) {
                    synchronized (arWPM.class) {
                        context = arWPM.a;
                    }
                    if (context instanceof Application) {
                        Application application = (Application) context;
                        AtomicReference<b0J7G.spXPg> atomicReference = b0J7G.b;
                        synchronized (atomicReference) {
                            if (atomicReference.get() == null) {
                                HandlerThread handlerThread = new HandlerThread("TuringDispatch");
                                handlerThread.start();
                                b0J7G.spXPg spxpg = new b0J7G.spXPg(new p0hgx(handlerThread.getLooper(), a0y4R));
                                atomicReference.set(spxpg);
                                application.registerActivityLifecycleCallbacks(spxpg);
                            }
                        }
                    }
                }
            }
        }
    }

    public static HDnuc a(Context context, byte[] bArr, xEKdO xekdo) {
        if (bArr.length == 0) {
            return new HDnuc(-1000);
        }
        jfo8q jfo8qVarA = com.tencent.turingface.sdk.mfa_pri.z5VDt.a.a(5, bArr, 8119, 18119, null);
        int i = jfo8qVarA.a;
        if (i != 0) {
            return new HDnuc(i);
        }
        byte[] bArr2 = jfo8qVarA.d;
        try {
            HOiEc hOiEc = new HOiEc();
            hOiEc.a = SpayValidity.ERROR_NONE_INTERNAL;
            if (xekdo.b == 1) {
                hOiEc = (HOiEc) i0xzF.a(hOiEc, bArr2);
            } else {
                tfWT8 tfwt8 = new tfWT8(bArr2);
                tfwt8.b = "UTF-8";
                hOiEc.a(tfwt8);
            }
            if (hOiEc == null) {
                return new HDnuc(-1002);
            }
            int i2 = hOiEc.a;
            if (i2 == 0) {
                if (TextUtils.isEmpty(hOiEc.b)) {
                    return new HDnuc(-1001);
                }
                QjsR0.a(hOiEc.f, hOiEc.e);
                int seconds = (int) TimeUnit.MINUTES.toSeconds(10L);
                if (hOiEc.c < 0) {
                    hOiEc.c = seconds;
                }
                return new HDnuc(0, hOiEc.b, System.currentTimeMillis(), ((long) hOiEc.c) * 1000, hOiEc.d, hOiEc.e);
            }
            return new HDnuc((-2000) - i2);
        } catch (Throwable unused) {
            return new HDnuc(SpayValidity.ERROR_NONE_INTERNAL);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(android.content.Context r6, com.tencent.turingcam.xEKdO r7) {
        /*
            java.lang.String r0 = "5_"
            java.lang.StringBuilder r0 = com.tencent.turingcam.yMdp8.a(r0)
            int r1 = r7.b
            r0.append(r1)
            java.lang.String r1 = "_"
            r0.append(r1)
            int r2 = r7.d
            r0.append(r2)
            r0.append(r1)
            long r2 = java.lang.System.currentTimeMillis()
            long r4 = r7.a
            long r2 = r2 - r4
            r0.append(r2)
            r0.append(r1)
            int r2 = r7.c
            r0.append(r2)
            r0.append(r1)
            long r1 = r7.e
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 < 0) goto L3e
            long r3 = r7.f
            int r7 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r7 >= 0) goto L3c
            goto L3e
        L3c:
            long r3 = r3 - r1
            goto L40
        L3e:
            r3 = -1
        L40:
            r0.append(r3)
            java.lang.String r7 = r0.toString()
            java.lang.String r0 = com.tencent.turingcam.sUvea.b
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "703"
            r0.put(r1, r7)
            com.tencent.turingcam.sUvea.a(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.turingcam.OF1Jz.a(android.content.Context, com.tencent.turingcam.xEKdO):void");
    }

    public static String a(Context context, int i, Bp8QH bp8QH, boolean z, boolean z2) {
        k7FCJ k7fcj;
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("");
        sb.append(i);
        map.put("3", sb.toString());
        map.put("3005", z ? "1" : AdkSettings.PLATFORM_TYPE_MOBILE);
        map.put("3006", z2 ? "1" : AdkSettings.PLATFORM_TYPE_MOBILE);
        if (i == 17 || i == 40) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (k7FCJ.class) {
                k7fcj = k7FCJ.z;
            }
            List<String> listA = ucT3w.a(k7fcj.d);
            bp8QH.a(-i, System.currentTimeMillis() - jCurrentTimeMillis);
            HashSet hashSet = new HashSet();
            if (!nq6Fd.a(listA)) {
                hashSet.addAll(listA);
            }
            if (z) {
                Set<String> setC = lkZFD.f.c();
                if (setC != null) {
                    hashSet.addAll(setC);
                }
                hashSet.add(context.getPackageName());
            }
            if (!hashSet.isEmpty()) {
                map.put("277", ucT3w.a(hashSet));
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            SparseArray<Object> sparseArrayH90_2E8CB56FE7DFB648 = TNative$aa.h90_2E8CB56FE7DFB648(new SparseArray(), context, map, 0);
            if (ZY08E.b(sparseArrayH90_2E8CB56FE7DFB648) != 0) {
                return "";
            }
            String str = (String) ZY08E.a(sparseArrayH90_2E8CB56FE7DFB648, 205, String.class);
            int i2 = L32b7.a;
            if (str == null) {
                str = "";
            }
            bp8QH.a.put(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
            return str;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:781:0x0815  */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19, types: [int] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21, types: [int] */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v43 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] a(android.content.Context r20, java.util.Map<java.lang.Integer, java.lang.String> r21, com.tencent.turingcam.xEKdO r22, boolean r23) {
        /*
            Method dump skipped, instruction units count: 2395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.turingcam.OF1Jz.a(android.content.Context, java.util.Map, com.tencent.turingcam.xEKdO, boolean):byte[]");
    }

    public static HDnuc a(Context context) {
        long j;
        int i;
        Context context2;
        AtomicReference<HDnuc> atomicReference = b;
        synchronized (atomicReference) {
            HDnuc hDnuc = atomicReference.get();
            if (hDnuc == null) {
                String strB = sUvea.b(context, "1001");
                if (TextUtils.isEmpty(strB)) {
                    return null;
                }
                long j2 = 0;
                try {
                    j = Long.parseLong(sUvea.b(context, "1002"));
                } catch (Throwable unused) {
                    j = 0;
                }
                try {
                    j2 = Long.parseLong(sUvea.b(context, "1003"));
                } catch (Throwable unused2) {
                }
                long j3 = j2;
                try {
                    i = Integer.parseInt(sUvea.b(context, "1004"));
                } catch (Throwable unused3) {
                    i = 0;
                }
                int i2 = i;
                synchronized (arWPM.class) {
                    context2 = arWPM.a;
                }
                hDnuc = new HDnuc(0, strB, j, j3, i2, sUvea.b(context2, "1005"));
                b.set(hDnuc);
            }
            return hDnuc;
        }
    }

    public static void a(Context context, HDnuc hDnuc) {
        AtomicReference<HDnuc> atomicReference = b;
        synchronized (atomicReference) {
            if (hDnuc.a != 0) {
                return;
            }
            atomicReference.set(hDnuc);
            String str = sUvea.b;
            if (TextUtils.isEmpty(hDnuc.b)) {
                return;
            }
            HashMap map = new HashMap();
            map.put("1001", hDnuc.b);
            map.put("1002", String.valueOf(hDnuc.c));
            map.put("1003", String.valueOf(hDnuc.d));
            map.put("1004", String.valueOf(hDnuc.e));
            String str2 = hDnuc.f;
            int i = L32b7.a;
            if (str2 == null) {
                str2 = "";
            }
            map.put("1005", str2);
            sUvea.a(context, map);
        }
    }
}
