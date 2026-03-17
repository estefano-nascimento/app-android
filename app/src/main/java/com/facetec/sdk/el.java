package com.facetec.sdk;

import com.facetec.sdk.ga;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public final class el {
    public static int b;
    public static int e;
    private fm a = fm.c;
    private ey d = ey.DEFAULT;
    private ek c = eg.IDENTITY;
    private final Map<Type, em<?>> h = new HashMap();
    private final List<fb> i = new ArrayList();
    private final List<fb> g = new ArrayList();
    private boolean f = false;
    private String j = eo.b;
    private int l = 2;

    /* JADX INFO: renamed from: o */
    private int f183o = 2;
    private boolean k = false;
    private boolean n = false;
    private boolean m = true;
    private boolean q = false;
    private boolean s = false;
    private boolean r = false;
    private boolean p = true;
    private fa t = eo.d;

    /* JADX INFO: renamed from: x */
    private fa f184x = eo.c;
    private final LinkedList<ez> v = new LinkedList<>();

    public final el d() {
        this.m = false;
        return this;
    }

    public final eo c() {
        ArrayList arrayList = new ArrayList(this.i.size() + this.g.size() + 3);
        arrayList.addAll(this.i);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.g);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        e(this.j, this.l, this.f183o, arrayList);
        return new eo(this.a, this.c, new HashMap(this.h), this.f, this.k, this.s, this.m, this.q, this.r, this.n, this.p, this.d, this.j, this.l, this.f183o, new ArrayList(this.i), new ArrayList(this.g), arrayList, this.t, this.f184x, new ArrayList(this.v));
    }

    private static void e(String str, int i, int i2, List<fb> list) {
        fb fbVarB;
        fb fbVarB2;
        fb fbVarB3;
        boolean z = gn.a;
        if (str != null && !str.trim().isEmpty()) {
            fbVarB = ga.c.a.b(str);
            if (z) {
                fbVarB2 = gn.b.b(str);
                fbVarB3 = gn.d.b(str);
            } else {
                fbVarB2 = null;
                fbVarB3 = null;
            }
        } else {
            if (i == 2 || i2 == 2) {
                return;
            }
            fb fbVarB4 = ga.c.a.b(i, i2);
            if (z) {
                fb fbVarB5 = gn.b.b(i, i2);
                fb fbVarB6 = gn.d.b(i, i2);
                fbVarB2 = fbVarB5;
                fbVarB = fbVarB4;
                fbVarB3 = fbVarB6;
            } else {
                fbVarB = fbVarB4;
                fbVarB2 = null;
                fbVarB3 = null;
            }
        }
        list.add(fbVarB);
        if (z) {
            list.add(fbVarB2);
            list.add(fbVarB3);
        }
    }

    public static int e() {
        int i = b;
        b = i + 1;
        if (i % 5825665 != 0) {
            return e;
        }
        int iNextInt = new Random().nextInt();
        e = iNextInt;
        return iNextInt;
    }
}
