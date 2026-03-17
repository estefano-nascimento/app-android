package com.facetec.sdk;

/* JADX INFO: loaded from: classes4.dex */
public final class hg implements fb {
    private static final hb c = new hb();
    private static final he d = new he();

    @Override // com.facetec.sdk.fb
    public final <T> fd<T> d(eo eoVar, gw<T> gwVar) {
        try {
            if (gwVar.a() == o.class) {
                return new ci(eoVar, c, d);
            }
        } catch (NoClassDefFoundError unused) {
        }
        try {
            if (p.class.isAssignableFrom(gwVar.a())) {
                return new cj(eoVar, c, d);
            }
            return null;
        } catch (NoClassDefFoundError unused2) {
            return null;
        }
    }
}
