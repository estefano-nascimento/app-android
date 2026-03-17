package com.facetec.sdk;

import android.os.Process;
import com.facetec.sdk.gr;
import com.google.maps.android.BuildConfig;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class gh implements fb {
    private final fl b;
    final boolean d;

    public gh(fl flVar, boolean z) {
        this.b = flVar;
        this.d = z;
    }

    @Override // com.facetec.sdk.fb
    public final <T> fd<T> d(eo eoVar, gw<T> gwVar) {
        fd<Boolean> fdVarA;
        Type typeB = gwVar.b();
        Class<? super T> clsA = gwVar.a();
        if (!Map.class.isAssignableFrom(clsA)) {
            return null;
        }
        Type[] typeArrB = fn.b(typeB, clsA);
        Type type = typeArrB[0];
        if (type == Boolean.TYPE || type == Boolean.class) {
            fdVarA = gj.e;
        } else {
            fdVarA = eoVar.a((gw) gw.d(type));
        }
        fd<T> fdVarA2 = eoVar.a((gw) gw.d(typeArrB[1]));
        fs<T> fsVarD = this.b.d(gwVar);
        return new b(eoVar, typeArrB[0], fdVarA, typeArrB[1], fdVarA2, fsVarD);
    }

    final class b<K, V> extends fd<Map<K, V>> {
        public static int a;
        public static int d;
        private final fd<V> b;
        private final fd<K> c;
        private final fs<? extends Map<K, V>> e;

        @Override // com.facetec.sdk.fd
        public final /* synthetic */ void a(gu guVar, Object obj) throws IOException {
            String strC;
            Map map = (Map) obj;
            if (map == null) {
                guVar.g();
                return;
            }
            if (!gh.this.d) {
                guVar.e();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    guVar.c(String.valueOf(entry.getKey()));
                    this.b.a(guVar, entry.getValue());
                }
                guVar.d();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
            boolean z = false;
            while (true) {
                boolean z2 = true;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<K, V> next = it.next();
                es esVarA = this.c.a(next.getKey());
                arrayList.add(esVarA);
                arrayList2.add(next.getValue());
                if (!esVarA.j() && !esVarA.f()) {
                    z2 = false;
                }
                z |= z2;
            }
            if (z) {
                guVar.a();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    guVar.a();
                    fv.c((es) arrayList.get(i), guVar);
                    this.b.a(guVar, (V) arrayList2.get(i));
                    guVar.b();
                }
                guVar.b();
                return;
            }
            guVar.e();
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                es esVar = (es) arrayList.get(i2);
                if (esVar.g()) {
                    ex exVarN = esVar.n();
                    if (exVarN.o()) {
                        strC = String.valueOf(exVarN.b());
                    } else if (exVarN.m()) {
                        strC = Boolean.toString(exVarN.h());
                    } else {
                        if (((Boolean) ex.b(132102006, new Object[]{exVarN}, -132102006, gr.b.c(), gr.b.c(), gr.b.c(), gr.b.c())).booleanValue()) {
                            strC = exVarN.c();
                        } else {
                            throw new AssertionError();
                        }
                    }
                } else {
                    if (!esVar.i()) {
                        throw new AssertionError();
                    }
                    strC = BuildConfig.TRAVIS;
                }
                guVar.c(strC);
                this.b.a(guVar, (V) arrayList2.get(i2));
            }
            guVar.d();
        }

        public b(eo eoVar, Type type, fd<K> fdVar, Type type2, fd<V> fdVar2, fs<? extends Map<K, V>> fsVar) {
            this.c = new gk(eoVar, fdVar, type);
            this.b = new gk(eoVar, fdVar2, type2);
            this.e = fsVar;
        }

        @Override // com.facetec.sdk.fd
        public final /* synthetic */ Object b(gt gtVar) throws Throwable {
            gs gsVarF = gtVar.f();
            if (gsVarF == gs.NULL) {
                gtVar.k();
                return null;
            }
            Map<K, V> mapE = this.e.e();
            if (gsVarF == gs.BEGIN_ARRAY) {
                gtVar.a();
                while (gtVar.d()) {
                    gtVar.a();
                    K kB = this.c.b(gtVar);
                    if (mapE.put(kB, this.b.b(gtVar)) != null) {
                        throw new ev("duplicate key: ".concat(String.valueOf(kB)));
                    }
                    gtVar.e();
                }
                gtVar.e();
            } else {
                gtVar.b();
                while (gtVar.d()) {
                    fr.d.a(gtVar);
                    K kB2 = this.c.b(gtVar);
                    if (mapE.put(kB2, this.b.b(gtVar)) != null) {
                        throw new ev("duplicate key: ".concat(String.valueOf(kB2)));
                    }
                }
                gtVar.c();
            }
            return mapE;
        }

        public static int d() {
            int i = a;
            a = i + 1;
            if (i % 8430356 != 0) {
                return d;
            }
            int iMyPid = Process.myPid();
            d = iMyPid;
            return iMyPid;
        }
    }
}
