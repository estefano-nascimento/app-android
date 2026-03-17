package com.tencent.turingcam;

import android.content.Context;
import com.tencent.turingface.sdk.mfa_pri.ITuringDeviceInfoProvider;
import com.tencent.turingface.sdk.mfa_pri.ITuringNetwork;
import com.tencent.turingface.sdk.mfa_pri.ITuringPkgProvider;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public final class rGcZC extends k7FCJ {

    public static final class spXPg {
        public Context a;
        public q9NV2 j;
        public ITuringDeviceInfoProvider k;
        public ITuringPkgProvider l;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public long f246o;
        public Set<Integer> p;
        public String q;
        public int b = 0;
        public Map<Integer, String> c = new HashMap();
        public boolean d = true;
        public String e = "";
        public String f = "";
        public boolean g = true;
        public boolean h = true;
        public boolean i = true;
        public String[] m = null;
        public ITuringNetwork n = null;

        public spXPg(Context context, q9NV2 q9nv2) {
            this.a = context.getApplicationContext();
            this.j = q9nv2;
        }
    }

    public rGcZC(spXPg spxpg) {
        a(spxpg.a);
        this.f = "";
        this.t = 5000L;
        this.u = 60000L;
        this.v = 3;
        this.l = "";
        this.k = "";
        this.m = "";
        this.n = spxpg.c;
        this.e = spxpg.b;
        this.g = spxpg.d;
        this.f244o = spxpg.e;
        this.j = spxpg.f;
        this.r = spxpg.g;
        this.p = spxpg.h;
        this.q = false;
        this.s = spxpg.i;
        this.b = spxpg.j;
        this.c = spxpg.k;
        this.d = spxpg.l;
        this.h = spxpg.m;
        this.a = spxpg.n;
        this.f245x = spxpg.p;
        this.y = spxpg.q;
        a();
    }
}
