package com.facetec.sdk;

import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import com.facetec.sdk.mv;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
final class mz implements md {
    final ms a;

    @Nullable
    mo b;
    final mx c;
    final pn d;
    final oe e;
    final boolean g;
    private boolean i;

    private mz(ms msVar, mx mxVar, boolean z) {
        this.a = msVar;
        this.c = mxVar;
        this.g = z;
        this.e = new oe(msVar, z);
        pn pnVar = new pn() { // from class: com.facetec.sdk.mz.5
            @Override // com.facetec.sdk.pn
            public final void a() {
                mz.this.d();
            }
        };
        this.d = pnVar;
        pnVar.a(msVar.l, TimeUnit.MILLISECONDS);
    }

    static mz a(ms msVar, mx mxVar, boolean z) {
        mz mzVar = new mz(msVar, mxVar, z);
        mzVar.b = msVar.e.c();
        return mzVar;
    }

    @Nullable
    final IOException a(@Nullable IOException iOException) {
        if (!this.d.e()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT);
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    @Override // com.facetec.sdk.md
    public final void a(mg mgVar) {
        synchronized (this) {
            if (this.i) {
                throw new IllegalStateException("Already Executed");
            }
            this.i = true;
        }
        this.e.e = pa.d().d("response.body().close()");
        mh mhVarM = this.a.m();
        a aVar = new a(mgVar);
        synchronized (mhVarM) {
            mhVarM.c.add(aVar);
        }
        mhVarM.a();
    }

    final class a extends ne {
        static final /* synthetic */ boolean c = true;
        final mg a;

        a(mg mgVar) {
            super("OkHttp %s", mz.this.c());
            this.a = mgVar;
        }

        final String b() {
            return mz.this.c.c().g();
        }

        @Override // com.facetec.sdk.ne
        public final void c() {
            mz mzVar;
            mw mwVarE;
            mz.this.d.b();
            try {
                try {
                    mzVar = mz.this;
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(mzVar.a.b);
                    arrayList.add(mzVar.e);
                    arrayList.add(new nt(mzVar.a.c()));
                    ms msVar = mzVar.a;
                    arrayList.add(new ni(msVar.f != null ? msVar.f.d : msVar.h));
                    arrayList.add(new nn(mzVar.a));
                    if (!mzVar.g) {
                        arrayList.addAll(mzVar.a.d);
                    }
                    arrayList.add(new nw(mzVar.g));
                    mwVarE = new oc(arrayList, null, null, null, 0, mzVar.c, mzVar, mzVar.b, mzVar.a.n, mzVar.a.m, mzVar.a.k).e(mzVar.c);
                } catch (IOException e) {
                    IOException iOExceptionA = mz.this.a(e);
                    if (0 == 0) {
                        mo unused = mz.this.b;
                        this.a.c(iOExceptionA);
                    } else {
                        pa paVarD = pa.d();
                        StringBuilder sb = new StringBuilder("Callback failure for ");
                        mz mzVar2 = mz.this;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(mzVar2.e.a() ? "canceled " : "");
                        sb2.append(mzVar2.g ? "web socket" : "call");
                        sb2.append(" to ");
                        sb2.append(mzVar2.c());
                        sb.append(sb2.toString());
                        paVarD.d(4, sb.toString(), iOExceptionA);
                    }
                } catch (Throwable th) {
                    mz.this.d();
                    if (0 == 0) {
                        this.a.c(new IOException("canceled due to ".concat(String.valueOf(th))));
                    }
                    throw th;
                }
                if (!mzVar.e.a()) {
                    this.a.d(mwVarE);
                } else {
                    nh.c(mwVarE);
                    throw new IOException("Canceled");
                }
            } finally {
                mz.this.a.m().c(this);
            }
        }
    }

    final String c() {
        mv.d dVarB = this.c.c().b("/...");
        dVarB.c = mv.d("", " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
        dVarB.b = mv.d("", " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
        return dVarB.a().toString();
    }

    public final void d() {
        nx nxVar;
        nl nlVar;
        oe oeVar = this.e;
        oeVar.b = true;
        nu nuVar = oeVar.c;
        if (nuVar != null) {
            synchronized (nuVar.e) {
                nuVar.h = true;
                nxVar = nuVar.j;
                nlVar = nuVar.a;
            }
            if (nxVar != null) {
                nxVar.b();
            } else if (nlVar != null) {
                nlVar.d();
            }
        }
    }

    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        return a(this.a, this.c, this.g);
    }
}
