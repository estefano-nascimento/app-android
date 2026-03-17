package br.com.topaz.o;

import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import java.util.HashSet;
import java.util.Set;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes2.dex */
public class e0 {
    private final g0 a;
    private final PreferenceStorage b;
    private final OFDException c;
    private final br.com.topaz.q.e d;
    private final br.com.topaz.f1.i e;

    public Set<String> b() {
        try {
            f0 f0VarV = this.a.l().V();
            if (f0VarV.e() && f0VarV.c()) {
                Set<String> setD = this.d.d();
                Set<String> setF = this.d.f();
                setF.removeAll(setD);
                if (setF.isEmpty()) {
                    return null;
                }
                String strA = a(setF);
                if (strA.equals(this.b.g0()) && a(f0VarV.b(), this.b.g())) {
                    return null;
                }
                this.b.i(strA);
                this.b.f(System.currentTimeMillis());
                if (setF.size() <= f0VarV.a()) {
                    return setF;
                }
                HashSet hashSet = new HashSet();
                for (int i = 0; i < f0VarV.a(); i++) {
                    hashSet.add(setF.iterator().next());
                }
                return hashSet;
            }
            return null;
        } catch (Exception e) {
            this.c.b(e, "303");
            return null;
        }
    }

    public Set<String> a() {
        try {
            f0 f0VarV = this.a.l().V();
            if (f0VarV.e() && f0VarV.d()) {
                Set<String> setD = this.d.d();
                if (setD.isEmpty()) {
                    return null;
                }
                String strA = a(setD);
                if (strA.equals(this.b.G()) && a(f0VarV.b(), this.b.I())) {
                    return null;
                }
                this.b.f(strA);
                this.b.g(System.currentTimeMillis());
                return setD;
            }
            return null;
        } catch (Exception e) {
            this.c.b(e, "302");
            return null;
        }
    }

    private boolean a(long j, long j2) {
        return System.currentTimeMillis() < j2 + j;
    }

    private String a(Set<String> set) {
        return this.e.d(UByte$$ExternalSyntheticBackport0.m("", set).getBytes());
    }

    public e0(g0 g0Var, PreferenceStorage preferenceStorage, OFDException oFDException, br.com.topaz.q.e eVar, br.com.topaz.f1.i iVar) {
        this.a = g0Var;
        this.b = preferenceStorage;
        this.c = oFDException;
        this.d = eVar;
        this.e = iVar;
    }
}
