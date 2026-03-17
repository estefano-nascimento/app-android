package com.facetec.sdk;

import android.os.SystemClock;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class nq {
    List<Proxy> a;
    final lz b;
    final mo c;
    final nr d;
    final md e;
    int j;
    List<InetSocketAddress> h = Collections.emptyList();
    final List<nc> f = new ArrayList();

    public nq(lz lzVar, nr nrVar, md mdVar, mo moVar) {
        List<Proxy> listC;
        this.a = Collections.emptyList();
        this.b = lzVar;
        this.d = nrVar;
        this.e = mdVar;
        this.c = moVar;
        mv mvVarB = lzVar.b();
        Proxy proxy = lzVar.a;
        if (proxy != null) {
            listC = Collections.singletonList(proxy);
        } else {
            List<Proxy> listSelect = lzVar.c().select(mvVarB.d());
            if (listSelect != null && !listSelect.isEmpty()) {
                listC = nh.e(listSelect);
            } else {
                listC = nh.c(Proxy.NO_PROXY);
            }
        }
        this.a = listC;
        this.j = 0;
    }

    public final boolean b() {
        return d() || !this.f.isEmpty();
    }

    final boolean d() {
        return this.j < this.a.size();
    }

    public static final class d {
        public static int a;
        public static int b;
        int d = 0;
        final List<nc> e;

        d(List<nc> list) {
            this.e = list;
        }

        public final boolean c() {
            return this.d < this.e.size();
        }

        public static int d() {
            int i = a;
            a = i + 1;
            if (i % 6079093 != 0) {
                return b;
            }
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            b = iElapsedRealtime;
            return iElapsedRealtime;
        }
    }
}
