package com.tencent.turingcam;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.turingcam.rGcZC;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public class Gc2mM {
    public static final Gc2mM b = new Gc2mM();
    public static final String c = Build.MODEL;
    public Context a;

    public static class spXPg {
        public int a = 0;
        public String b = "";
    }

    public static /* synthetic */ boolean c() {
        return true;
    }

    public int a(TuringFaceBuilder turingFaceBuilder) {
        this.a = turingFaceBuilder.getContext().getApplicationContext();
        ArrayList arrayList = new ArrayList();
        AssetManager assets = this.a.getResources().getAssets();
        String licenseFile = turingFaceBuilder.getLicenseFile();
        if (TextUtils.isEmpty(licenseFile)) {
            licenseFile = "turing_risk.lic";
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(assets.open(licenseFile)));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    arrayList.add(line);
                } finally {
                }
            }
            bufferedReader.close();
        } catch (Exception unused) {
        }
        String packageName = this.a.getPackageName();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (wFc5K.a(packageName, (String) it.next())) {
                HashSet hashSet = new HashSet();
                hashSet.add(17);
                hashSet.add(43);
                hashSet.add(40);
                hashSet.add(102);
                hashSet.add(114);
                hashSet.add(5);
                hashSet.add(4);
                rGcZC.spXPg spxpg = new rGcZC.spXPg(this.a, new q9NV2() { // from class: com.tencent.turingcam.Gc2mM$$ExternalSyntheticLambda0
                    @Override // com.tencent.turingcam.JD1Ej
                    public final boolean a() {
                        return Gc2mM.c();
                    }
                });
                spxpg.p = hashSet;
                spxpg.b = turingFaceBuilder.getChannel();
                spxpg.m = new String[]{turingFaceBuilder.getHostUrl()};
                spxpg.h = false;
                spxpg.k = turingFaceBuilder.getTuringDeviceInfoProvider();
                spxpg.l = turingFaceBuilder.getTuringPkgProvider();
                spxpg.f246o = 0L;
                spxpg.q = c;
                spxpg.n = turingFaceBuilder.getTuringNetwork();
                rGcZC rgczc = new rGcZC(spxpg);
                AtomicBoolean atomicBoolean = ljcUp.c;
                synchronized (atomicBoolean) {
                    if (atomicBoolean.get()) {
                        return 0;
                    }
                    if (Build.VERSION.SDK_INT == 23) {
                        L32b7.a("M String fixed1".getBytes(), "UTF-8");
                        L32b7.a("M String fixed2".getBytes(), null);
                    }
                    int i = rgczc.e;
                    if (i > 0) {
                        KKOXW.a = i;
                    }
                    if (KKOXW.a == 0) {
                        return -10018;
                    }
                    synchronized (k7FCJ.class) {
                        k7FCJ.z = rgczc;
                    }
                    ljcUp.b();
                    String str = rgczc.y;
                    AtomicReference<String> atomicReference = YVsFX.a;
                    if (!TextUtils.isEmpty(str)) {
                        synchronized (atomicReference) {
                            atomicReference.set(str);
                        }
                    }
                    int iB = ljcUp.b(rgczc);
                    if (iB != 0 || (iB = ljcUp.c(rgczc)) != 0) {
                        return iB;
                    }
                    ljcUp.d(rgczc);
                    ljcUp.a(rgczc);
                    atomicBoolean.set(true);
                    return 0;
                }
            }
        }
        throw new RuntimeException("License not allow");
    }

    public spXPg b() {
        Context context = this.a;
        int iA = ljcUp.a();
        vzMV2 vzmv2A = iA != 0 ? vzMV2.a(iA) : TUmP8.l.a(context, true, 1);
        spXPg spxpg = new spXPg();
        spxpg.b = vzmv2A.a;
        spxpg.a = vzmv2A.c;
        return spxpg;
    }

    public byte[] a(String str) {
        HashMap map = new HashMap();
        map.put(100, str);
        Context context = this.a;
        String str2 = OF1Jz.a;
        xEKdO xekdo = new xEKdO();
        xekdo.b = 0;
        return OF1Jz.a(context, map, xekdo, false);
    }

    public static Gc2mM a() {
        return b;
    }
}
