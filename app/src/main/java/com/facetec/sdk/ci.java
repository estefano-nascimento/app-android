package com.facetec.sdk;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class ci extends fd implements ha {
    private gz a;
    private gy d;
    private eo e;

    public ci(eo eoVar, gz gzVar, gy gyVar) {
        this.e = eoVar;
        this.a = gzVar;
        this.d = gyVar;
    }

    @Override // com.facetec.sdk.fd
    public final void a(gu guVar, Object obj) throws IOException {
        if (obj == null) {
            guVar.g();
            return;
        }
        o oVar = (o) obj;
        eo eoVar = this.e;
        gy gyVar = this.d;
        guVar.e();
        if (oVar != oVar.a) {
            gyVar.e(guVar, 10);
            guVar.d(oVar.a);
        }
        if (oVar != oVar.d) {
            gyVar.e(guVar, 4);
            p pVar = oVar.d;
            Type typeB = gx.b(p.class, pVar);
            fd fdVarA = eoVar.a((gw) gw.d(typeB));
            if (p.class != typeB && !gx.a(fdVarA)) {
                fd fdVarE = eoVar.e(p.class);
                if (gx.a(fdVarE)) {
                    fdVarA = fdVarE;
                }
            }
            fdVarA.a(guVar, pVar);
        }
        if (oVar != oVar.e) {
            gyVar.e(guVar, 3);
            l lVar = new l();
            ArrayList<String> arrayList = oVar.e;
            Type typeB2 = lVar.b();
            Type typeB3 = gx.b(typeB2, arrayList);
            fd fdVarA2 = eoVar.a((gw) gw.d(typeB3));
            if (typeB2 != typeB3 && !gx.a(fdVarA2)) {
                fd fdVarA3 = eoVar.a((gw) lVar);
                if (gx.a(fdVarA3)) {
                    fdVarA2 = fdVarA3;
                }
            }
            fdVarA2.a(guVar, arrayList);
        }
        if (oVar != oVar.c) {
            gyVar.e(guVar, 6);
            guVar.d(oVar.c);
        }
        if (oVar != oVar.b) {
            gyVar.e(guVar, 9);
            guVar.d(oVar.b);
        }
        if (oVar != oVar.i) {
            gyVar.e(guVar, 7);
            guVar.d(oVar.i);
        }
        if (oVar != oVar.h) {
            gyVar.e(guVar, 2);
            guVar.d(oVar.h);
        }
        if (oVar != oVar.g) {
            gyVar.e(guVar, 8);
            guVar.d(oVar.g);
        }
        gyVar.e(guVar, 1);
        guVar.b(oVar.j);
        gyVar.e(guVar, 12);
        guVar.e(Integer.valueOf(oVar.f));
        guVar.d();
    }

    @Override // com.facetec.sdk.fd
    public final Object b(gt gtVar) throws Throwable {
        if (gtVar.f() == gs.NULL) {
            gtVar.n();
            return null;
        }
        o oVar = new o();
        eo eoVar = this.e;
        gz gzVar = this.a;
        gtVar.b();
        while (gtVar.d()) {
            int iC = gzVar.c(gtVar);
            boolean z = gtVar.f() != gs.NULL;
            switch (iC) {
                case 1:
                    if (!z) {
                        oVar.a = null;
                    } else {
                        oVar.a = gtVar.f() != gs.BOOLEAN ? gtVar.g() : Boolean.toString(gtVar.j());
                    }
                    break;
                case 2:
                case 10:
                default:
                    gtVar.n();
                    continue;
                case 3:
                    if (z) {
                        try {
                            oVar.f = gtVar.o();
                        } catch (NumberFormatException e) {
                            throw new ev(e);
                        }
                    }
                    break;
                case 4:
                    if (!z) {
                        oVar.b = null;
                    } else {
                        oVar.b = gtVar.f() != gs.BOOLEAN ? gtVar.g() : Boolean.toString(gtVar.j());
                    }
                    break;
                case 5:
                    if (!z) {
                        oVar.h = null;
                    } else {
                        oVar.h = gtVar.f() != gs.BOOLEAN ? gtVar.g() : Boolean.toString(gtVar.j());
                    }
                    break;
                case 6:
                    if (!z) {
                        oVar.d = null;
                    } else {
                        oVar.d = (p) eoVar.e(p.class).b(gtVar);
                    }
                    break;
                case 7:
                    if (!z) {
                        oVar.i = null;
                    } else {
                        oVar.i = gtVar.f() != gs.BOOLEAN ? gtVar.g() : Boolean.toString(gtVar.j());
                    }
                    break;
                case 8:
                    if (!z) {
                        oVar.g = null;
                    } else {
                        oVar.g = gtVar.f() != gs.BOOLEAN ? gtVar.g() : Boolean.toString(gtVar.j());
                    }
                    break;
                case 9:
                    if (!z) {
                        oVar.e = null;
                    } else {
                        oVar.e = (ArrayList) eoVar.a((gw) new l()).b(gtVar);
                    }
                    break;
                case 11:
                    if (!z) {
                        oVar.c = null;
                    } else {
                        oVar.c = gtVar.f() != gs.BOOLEAN ? gtVar.g() : Boolean.toString(gtVar.j());
                    }
                    break;
                case 12:
                    if (z) {
                        oVar.j = ((Boolean) eoVar.e(Boolean.class).b(gtVar)).booleanValue();
                    }
                    break;
            }
            gtVar.k();
        }
        gtVar.c();
        return oVar;
    }
}
