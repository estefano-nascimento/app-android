package com.facetec.sdk;

import com.facetec.sdk.ga;
import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public final class gn {
    public static final boolean a;
    public static final ga.c<? extends Date> b;
    public static final fb c;
    public static final ga.c<? extends Date> d;
    public static final fb e;
    public static final fb f;

    static {
        boolean z;
        fb fbVar;
        try {
            Class.forName("java.sql.Date");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        a = z;
        if (z) {
            d = new ga.c<java.sql.Date>(java.sql.Date.class) { // from class: com.facetec.sdk.gn.3
                @Override // com.facetec.sdk.ga.c
                public final /* synthetic */ Date b(Date date) {
                    return new java.sql.Date(date.getTime());
                }
            };
            b = new ga.c<Timestamp>(Timestamp.class) { // from class: com.facetec.sdk.gn.1
                @Override // com.facetec.sdk.ga.c
                public final /* synthetic */ Date b(Date date) {
                    return new Timestamp(date.getTime());
                }
            };
            e = gq.d;
            c = go.d;
            fbVar = gp.a;
        } else {
            fbVar = null;
            d = null;
            b = null;
            e = null;
            c = null;
        }
        f = fbVar;
    }
}
