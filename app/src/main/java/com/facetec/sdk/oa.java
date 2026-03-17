package com.facetec.sdk;

/* JADX INFO: loaded from: classes4.dex */
public final class oa {
    public static String b(mv mvVar) {
        String strF = mvVar.f();
        String strJ = mvVar.j();
        if (strJ == null) {
            return strF;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strF);
        sb.append('?');
        sb.append(strJ);
        return sb.toString();
    }
}
