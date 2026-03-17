package com.facetec.sdk;

import android.os.Process;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class fm implements fb, Cloneable {
    public static final fm c = new fm();
    public boolean a;
    public double b = -1.0d;
    public int e = 136;
    public boolean d = true;
    public List<ef> g = Collections.emptyList();
    public List<ef> f = Collections.emptyList();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public fm clone() {
        try {
            return (fm) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.facetec.sdk.fb
    public final <T> fd<T> d(eo eoVar, gw<T> gwVar) {
        boolean zA = a(gwVar.a());
        boolean z = zA || e(true);
        boolean z2 = zA || e(false);
        if (z || z2) {
            return new AnonymousClass3(z2, z, eoVar, gwVar);
        }
        return null;
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.facetec.sdk.fm$3, reason: invalid class name */
    final class AnonymousClass3<T> extends fd<T> {
        public static int b;
        public static int d;
        private fd<T> a;
        private /* synthetic */ boolean c;
        private /* synthetic */ boolean e;
        private /* synthetic */ gw f;
        private /* synthetic */ eo j;

        AnonymousClass3(boolean z, boolean z2, eo eoVar, gw gwVar) {
            this.e = z;
            this.c = z2;
            this.j = eoVar;
            this.f = gwVar;
        }

        @Override // com.facetec.sdk.fd
        public final T b(gt gtVar) throws Throwable {
            if (this.e) {
                gtVar.n();
                return null;
            }
            return d().b(gtVar);
        }

        @Override // com.facetec.sdk.fd
        public final void a(gu guVar, T t) throws IOException {
            if (this.c) {
                guVar.g();
            } else {
                d().a(guVar, t);
            }
        }

        private fd<T> d() {
            fd<T> fdVar = this.a;
            if (fdVar != null) {
                return fdVar;
            }
            fd<T> fdVarE = this.j.e(fm.this, this.f);
            this.a = fdVarE;
            return fdVarE;
        }

        public static int b() {
            int i = b;
            b = i + 1;
            if (i % 9710255 != 0) {
                return d;
            }
            int iMyPid = Process.myPid();
            d = iMyPid;
            return iMyPid;
        }
    }

    public final boolean a(Class<?> cls) {
        if (this.b == -1.0d || d((fh) cls.getAnnotation(fh.class), (fe) cls.getAnnotation(fe.class))) {
            return (!this.d && b(cls)) || e(cls);
        }
        return true;
    }

    public final boolean e(boolean z) {
        Iterator<ef> it = (z ? this.g : this.f).iterator();
        while (it.hasNext()) {
            if (it.next().d()) {
                return true;
            }
        }
        return false;
    }

    public static boolean e(Class<?> cls) {
        if (Enum.class.isAssignableFrom(cls) || c(cls)) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    public static boolean b(Class<?> cls) {
        return cls.isMemberClass() && !c(cls);
    }

    private static boolean c(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    public final boolean d(fh fhVar, fe feVar) {
        return c(fhVar) && e(feVar);
    }

    private boolean c(fh fhVar) {
        if (fhVar != null) {
            return this.b >= fhVar.c();
        }
        return true;
    }

    private boolean e(fe feVar) {
        if (feVar != null) {
            return this.b < feVar.c();
        }
        return true;
    }
}
