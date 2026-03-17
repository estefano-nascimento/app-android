package com.tencent.turingface.sdk.mfa_pri;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class SkEpO {
    public final URL a;
    public final String b;
    public final Map<String, String> c;
    public final int d;
    public final int e;
    public final boolean f;

    public static class spXPg {
        public final String a;
        public final URL b;
        public final HashMap<String, String> c;
        public int d;
        public int e;
        public boolean f;

        public spXPg(String str) {
            HashMap<String, String> map = new HashMap<>();
            this.c = map;
            this.d = 10000;
            this.e = 10000;
            this.f = true;
            this.a = str;
            this.b = new URL(str);
            map.put("Content-Type", "application/json; charset=utf-8");
        }
    }

    public SkEpO(spXPg spxpg) {
        String unused = spxpg.a;
        this.a = spxpg.b;
        this.b = "GET";
        this.c = spxpg.c;
        this.d = spxpg.d;
        this.e = spxpg.e;
        this.f = spxpg.f;
    }
}
