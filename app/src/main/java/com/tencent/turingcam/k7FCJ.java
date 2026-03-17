package com.tencent.turingcam;

import android.content.Context;
import com.tencent.turingface.sdk.mfa_pri.ITuringDeviceInfoProvider;
import com.tencent.turingface.sdk.mfa_pri.ITuringPkgProvider;
import com.tencent.turingface.sdk.mfa_pri.ShGzN;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public class k7FCJ {
    public static final JD1Ej A = new spXPg();
    public static k7FCJ z;
    public com.tencent.turingface.sdk.mfa_pri.wmqhz a;
    public JD1Ej b;
    public ITuringDeviceInfoProvider c;
    public ITuringPkgProvider d;
    public int e = 0;
    public String f = "";
    public boolean g = true;
    public String[] h = null;
    public int i = 10000;
    public String j = "";
    public String k = "";
    public String l = "";
    public String m = "";
    public Map<Integer, String> n = new HashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f244o = "";
    public boolean p = true;
    public boolean q = false;
    public boolean r = true;
    public boolean s = true;
    public long t = 200000;
    public long u = 60000;
    public int v = 3;
    public boolean w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Set<Integer> f245x;
    public String y;

    public class spXPg implements JD1Ej {
        @Override // com.tencent.turingcam.JD1Ej
        public boolean a() {
            return false;
        }
    }

    public final Context b() {
        Context context;
        synchronized (arWPM.class) {
            context = arWPM.a;
        }
        return context;
    }

    public final void a() {
        String[] strArr = this.h;
        if (strArr != null) {
            if (strArr.length == 0) {
                this.h = null;
            } else {
                ArrayList arrayList = new ArrayList();
                for (String str : this.h) {
                    if (str != null && !str.isEmpty()) {
                        arrayList.add(str);
                    }
                }
                this.h = arrayList.isEmpty() ? null : (String[]) arrayList.toArray(new String[0]);
            }
        }
        if (this.h == null) {
            this.h = new String[]{""};
        }
        if (this.a != null) {
            this.w = true;
            return;
        }
        if (this.i < 1000) {
            this.i = 10000;
        }
        String[] strArr2 = this.h;
        int i = this.i;
        ShGzN.spXPg spxpg = new ShGzN.spXPg(strArr2);
        if (strArr2.length > 1) {
            CTNYx.a.submit(new com.tencent.turingface.sdk.mfa_pri.spXPg(spxpg, i));
        }
        this.a = spxpg;
    }

    public final void a(Context context) {
        arWPM.a(context);
    }

    public JD1Ej c() {
        JD1Ej jD1Ej = this.b;
        return jD1Ej == null ? A : jD1Ej;
    }
}
