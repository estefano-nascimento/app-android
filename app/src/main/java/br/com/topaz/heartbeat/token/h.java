package br.com.topaz.heartbeat.token;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import br.com.topaz.f1.u;
import br.com.topaz.f1.v;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.token.Token;
import br.com.topaz.heartbeat.token.a;
import br.com.topaz.heartbeat.token.b;
import br.com.topaz.heartbeat.token.c;
import br.com.topaz.heartbeat.token.d;
import br.com.topaz.heartbeat.token.e;
import br.com.topaz.heartbeat.token.f;
import br.com.topaz.heartbeat.token.g;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.h0;
import br.com.topaz.o.m;
import br.com.topaz.o.p;
import br.com.topaz.o.q;
import br.com.topaz.w.b;
import java.io.IOException;
import java.util.Calendar;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public class h implements g.b, a.b {
    private Token.RequestAuthorizationCallback a;
    private Token.AuthorizeCallback b;

    @Override // br.com.topaz.heartbeat.token.g.b
    public void b(int i2) {
        new Handler(Looper.getMainLooper()).post(new f(i2));
    }

    @Override // br.com.topaz.heartbeat.token.g.b
    public void b() {
        new Handler(Looper.getMainLooper()).post(new e());
    }

    public boolean a(Context context, m mVar) {
        try {
            p pVarA = q.a(context);
            MidCryptImpl midCryptImpl = new MidCryptImpl();
            v vVar = new v();
            br.com.topaz.c1.c cVarJ0 = pVarA.l().j0();
            if (!cVarJ0.l()) {
                return false;
            }
            return new br.com.topaz.c1.b(vVar).a(midCryptImpl.b(new String(pVarA.e(midCryptImpl.a(mVar.a().getBytes()))), cVarJ0.f())).f();
        } catch (Exception unused) {
            return false;
        }
    }

    public void a(Context context, m mVar, String str, Token.RequestAuthorizationCallback requestAuthorizationCallback) {
        if (a(context)) {
            requestAuthorizationCallback.onFailure(100);
            return;
        }
        this.a = requestAuthorizationCallback;
        mVar.a("6", "TK_RA");
        mVar.a("INFO", str);
        br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(context, mVar);
        bVarA.a(new a(context));
        bVarA.a();
    }

    public void a(Context context, m mVar, String str, Token.AuthorizeCallback authorizeCallback) {
        if (a(context)) {
            authorizeCallback.onFailure(100);
            return;
        }
        this.b = authorizeCallback;
        mVar.a("6", "TK_AU");
        mVar.a("CODE", str);
        br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(context, mVar);
        bVarA.a(new b(context, authorizeCallback));
        bVarA.a();
    }

    public void a(Context context, m mVar, Token.TokenCallback tokenCallback) {
        if (a(context)) {
            tokenCallback.onFailure(100);
            return;
        }
        p pVarA = q.a(context);
        MidCryptImpl midCryptImpl = new MidCryptImpl();
        OFDException oFDException = new OFDException(pVarA);
        br.com.topaz.o0.d dVar = new br.com.topaz.o0.d();
        v vVar = new v();
        h0 h0Var = new h0(context, new MidCryptImpl(), br.com.topaz.i1.c.a(context), new br.com.topaz.f1.i(), oFDException);
        br.com.topaz.c1.a aVar = new br.com.topaz.c1.a();
        br.com.topaz.heartbeat.token.f fVar = new br.com.topaz.heartbeat.token.f(br.com.topaz.x.c.a(), mVar, pVarA, h0Var, midCryptImpl, aVar, oFDException, vVar);
        fVar.a(new c(tokenCallback, pVarA, h0Var, context, mVar, dVar, aVar, midCryptImpl, oFDException, vVar));
        fVar.a();
    }

    public void a(Context context, m mVar, Token.DismissCallback dismissCallback) {
        if (a(context)) {
            dismissCallback.onFailure(100);
            return;
        }
        br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(context, mVar);
        bVarA.a(new d(context, dismissCallback));
        bVarA.a();
    }

    public void a(Context context, m mVar, Token.CheckTokenCallback checkTokenCallback) {
        if (a(context)) {
            checkTokenCallback.onFailure(100);
            return;
        }
        br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(context, mVar);
        bVarA.a(new i(context, checkTokenCallback));
        bVarA.a();
    }

    class c implements f.a {
        final /* synthetic */ Token.TokenCallback a;
        final /* synthetic */ p b;
        final /* synthetic */ PreferenceStorage c;
        final /* synthetic */ Context d;
        final /* synthetic */ m e;
        final /* synthetic */ br.com.topaz.o0.d f;
        final /* synthetic */ br.com.topaz.c1.a g;
        final /* synthetic */ MidCryptImpl h;
        final /* synthetic */ OFDException i;
        final /* synthetic */ u j;

        /* JADX INFO: renamed from: br.com.topaz.heartbeat.token.h$c$c */
        class C0114c implements b.a {

            /* JADX INFO: renamed from: br.com.topaz.heartbeat.token.h$c$c$a */
            class a implements e.b {
                final /* synthetic */ m a;

                /* JADX INFO: renamed from: br.com.topaz.heartbeat.token.h$c$c$a$a */
                class C0115a implements c.b {

                    /* JADX INFO: renamed from: br.com.topaz.heartbeat.token.h$c$c$a$a$a */
                    class C0116a implements f.a {

                        /* JADX INFO: renamed from: br.com.topaz.heartbeat.token.h$c$c$a$a$a$a */
                        class RunnableC0117a implements Runnable {
                            final /* synthetic */ TokenResponse a;

                            @Override // java.lang.Runnable
                            public void run() {
                                c.this.a.onSuccess(this.a);
                            }

                            RunnableC0117a(TokenResponse tokenResponse) {
                                this.a = tokenResponse;
                            }
                        }

                        /* JADX INFO: renamed from: br.com.topaz.heartbeat.token.h$c$c$a$a$a$b */
                        class b implements Runnable {
                            final /* synthetic */ int a;

                            @Override // java.lang.Runnable
                            public void run() {
                                c.this.a.onFailure(this.a);
                            }

                            b(int i) {
                                this.a = i;
                            }
                        }

                        @Override // br.com.topaz.heartbeat.token.f.a
                        public void onSuccess(TokenResponse tokenResponse) {
                            new Handler(Looper.getMainLooper()).post(new RunnableC0117a(tokenResponse));
                        }

                        @Override // br.com.topaz.heartbeat.token.f.a
                        public void onFailure(int i) {
                            new Handler(Looper.getMainLooper()).post(new b(i));
                        }

                        C0116a() {
                        }
                    }

                    /* JADX INFO: renamed from: br.com.topaz.heartbeat.token.h$c$c$a$a$b */
                    class b implements Runnable {
                        final /* synthetic */ int a;

                        @Override // java.lang.Runnable
                        public void run() {
                            c.this.a.onFailure(this.a);
                        }

                        b(int i) {
                            this.a = i;
                        }
                    }

                    @Override // br.com.topaz.heartbeat.token.c.b
                    public void onSuccess() {
                        br.com.topaz.x.a aVarA = br.com.topaz.x.c.a();
                        a aVar = a.this;
                        m mVar = aVar.a;
                        c cVar = c.this;
                        br.com.topaz.heartbeat.token.f fVar = new br.com.topaz.heartbeat.token.f(aVarA, mVar, cVar.b, cVar.c, cVar.h, cVar.g, cVar.i, cVar.j);
                        fVar.a(new C0116a());
                        fVar.a();
                    }

                    @Override // br.com.topaz.heartbeat.token.c.b
                    public void onFailure(int i) {
                        new Handler(Looper.getMainLooper()).post(new b(i));
                    }

                    C0115a() {
                    }
                }

                /* JADX INFO: renamed from: br.com.topaz.heartbeat.token.h$c$c$a$b */
                class b implements Runnable {
                    final /* synthetic */ int a;

                    @Override // java.lang.Runnable
                    public void run() {
                        c.this.a.onFailure(this.a);
                    }

                    b(int i) {
                        this.a = i;
                    }
                }

                @Override // br.com.topaz.heartbeat.token.e.b
                public void onSuccess() {
                    br.com.topaz.x.a aVarA = br.com.topaz.x.c.a();
                    m mVar = this.a;
                    c cVar = c.this;
                    br.com.topaz.heartbeat.token.c cVar2 = new br.com.topaz.heartbeat.token.c(aVarA, mVar, cVar.f, cVar.b, cVar.c, cVar.g, cVar.h, cVar.i, cVar.j);
                    cVar2.a(new C0115a());
                    cVar2.a();
                }

                @Override // br.com.topaz.heartbeat.token.e.b
                public void onFailure(int i) {
                    new Handler(Looper.getMainLooper()).post(new b(i));
                }

                a(m mVar) {
                    this.a = mVar;
                }
            }

            @Override // br.com.topaz.w.b.a
            public void a(m mVar) {
                br.com.topaz.x.a aVarA = br.com.topaz.x.c.a();
                c cVar = c.this;
                br.com.topaz.heartbeat.token.e eVar = new br.com.topaz.heartbeat.token.e(aVarA, cVar.b, cVar.f, mVar, cVar.h, cVar.i, cVar.j);
                eVar.a(new a(mVar));
                eVar.a();
            }

            C0114c() {
            }
        }

        class a implements Runnable {
            final /* synthetic */ TokenResponse a;

            @Override // java.lang.Runnable
            public void run() {
                c.this.a.onSuccess(this.a);
            }

            a(TokenResponse tokenResponse) {
                this.a = tokenResponse;
            }
        }

        class b implements b.a {

            class a implements c.b {
                @Override // br.com.topaz.heartbeat.token.c.b
                public void onFailure(int i) {
                }

                @Override // br.com.topaz.heartbeat.token.c.b
                public void onSuccess() {
                }

                a() {
                }
            }

            @Override // br.com.topaz.w.b.a
            public void a(m mVar) {
                br.com.topaz.x.a aVarA = br.com.topaz.x.c.a();
                c cVar = c.this;
                br.com.topaz.heartbeat.token.c cVar2 = new br.com.topaz.heartbeat.token.c(aVarA, mVar, cVar.f, cVar.b, cVar.c, cVar.g, cVar.h, cVar.i, cVar.j);
                cVar2.a(new a());
                cVar2.a();
            }

            b() {
            }
        }

        @Override // br.com.topaz.heartbeat.token.f.a
        public void onSuccess(TokenResponse tokenResponse) {
            new Handler(Looper.getMainLooper()).post(new a(tokenResponse));
            try {
                long jB = this.b.l().j0().b();
                if (jB <= 0 || !h.this.a(this.c.s(), jB)) {
                    return;
                }
                br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(this.d, this.e);
                bVarA.a(new b());
                bVarA.a();
            } catch (IOException | JSONException e) {
                this.i.b(e, "080");
            }
        }

        @Override // br.com.topaz.heartbeat.token.f.a
        public void onFailure(int i) {
            br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(this.d, this.e);
            bVarA.a(new C0114c());
            bVarA.a();
        }

        c(Token.TokenCallback tokenCallback, p pVar, PreferenceStorage preferenceStorage, Context context, m mVar, br.com.topaz.o0.d dVar, br.com.topaz.c1.a aVar, MidCryptImpl midCryptImpl, OFDException oFDException, u uVar) {
            this.a = tokenCallback;
            this.b = pVar;
            this.c = preferenceStorage;
            this.d = context;
            this.e = mVar;
            this.f = dVar;
            this.g = aVar;
            this.h = midCryptImpl;
            this.i = oFDException;
            this.j = uVar;
        }
    }

    @Override // br.com.topaz.heartbeat.token.a.b
    public void a(int i2) {
        new Handler(Looper.getMainLooper()).post(new RunnableC0119h(i2));
    }

    @Override // br.com.topaz.heartbeat.token.a.b
    public void a() {
        new Handler(Looper.getMainLooper()).post(new g());
    }

    class b implements b.a {
        final /* synthetic */ Context a;
        final /* synthetic */ Token.AuthorizeCallback b;

        class a implements a.b {
            final /* synthetic */ m a;
            final /* synthetic */ br.com.topaz.o0.d b;
            final /* synthetic */ p c;
            final /* synthetic */ PreferenceStorage d;
            final /* synthetic */ br.com.topaz.c1.a e;
            final /* synthetic */ MidCryptImpl f;
            final /* synthetic */ OFDException g;
            final /* synthetic */ u h;

            /* JADX INFO: renamed from: br.com.topaz.heartbeat.token.h$b$a$a */
            class C0111a implements c.b {

                /* JADX INFO: renamed from: br.com.topaz.heartbeat.token.h$b$a$a$a */
                class RunnableC0112a implements Runnable {
                    @Override // java.lang.Runnable
                    public void run() {
                        b.this.b.onSuccess();
                    }

                    RunnableC0112a() {
                    }
                }

                /* JADX INFO: renamed from: br.com.topaz.heartbeat.token.h$b$a$a$b */
                class RunnableC0113b implements Runnable {
                    final /* synthetic */ int a;

                    @Override // java.lang.Runnable
                    public void run() {
                        b.this.b.onFailure(this.a);
                    }

                    RunnableC0113b(int i) {
                        this.a = i;
                    }
                }

                @Override // br.com.topaz.heartbeat.token.c.b
                public void onSuccess() {
                    new Handler(Looper.getMainLooper()).post(new RunnableC0112a());
                }

                @Override // br.com.topaz.heartbeat.token.c.b
                public void onFailure(int i) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC0113b(i));
                }

                C0111a() {
                }
            }

            @Override // br.com.topaz.heartbeat.token.a.b
            public void a(int i) {
                b.this.b.onFailure(i);
            }

            @Override // br.com.topaz.heartbeat.token.a.b
            public void a() {
                br.com.topaz.heartbeat.token.c cVar = new br.com.topaz.heartbeat.token.c(br.com.topaz.x.c.a(), this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
                cVar.a(new C0111a());
                cVar.a();
            }

            a(m mVar, br.com.topaz.o0.d dVar, p pVar, PreferenceStorage preferenceStorage, br.com.topaz.c1.a aVar, MidCryptImpl midCryptImpl, OFDException oFDException, u uVar) {
                this.a = mVar;
                this.b = dVar;
                this.c = pVar;
                this.d = preferenceStorage;
                this.e = aVar;
                this.f = midCryptImpl;
                this.g = oFDException;
                this.h = uVar;
            }
        }

        @Override // br.com.topaz.w.b.a
        public void a(m mVar) {
            br.com.topaz.o0.d dVar = new br.com.topaz.o0.d();
            p pVarA = q.a(this.a);
            MidCryptImpl midCryptImpl = new MidCryptImpl();
            OFDException oFDException = new OFDException(pVarA);
            br.com.topaz.c1.a aVar = new br.com.topaz.c1.a();
            v vVar = new v();
            h0 h0Var = new h0(this.a, new MidCryptImpl(), br.com.topaz.i1.c.a(this.a), new br.com.topaz.f1.i(), oFDException);
            br.com.topaz.heartbeat.token.a aVar2 = new br.com.topaz.heartbeat.token.a(br.com.topaz.x.c.a(), mVar, dVar, pVarA, midCryptImpl, oFDException, vVar);
            aVar2.a(new a(mVar, dVar, pVarA, h0Var, aVar, midCryptImpl, oFDException, vVar));
            aVar2.a();
        }

        b(Context context, Token.AuthorizeCallback authorizeCallback) {
            this.a = context;
            this.b = authorizeCallback;
        }
    }

    class d implements b.a {
        final /* synthetic */ Context a;
        final /* synthetic */ Token.DismissCallback b;

        class a implements d.b {

            /* JADX INFO: renamed from: br.com.topaz.heartbeat.token.h$d$a$a */
            class RunnableC0118a implements Runnable {
                @Override // java.lang.Runnable
                public void run() {
                    d.this.b.onSuccess();
                }

                RunnableC0118a() {
                }
            }

            class b implements Runnable {
                final /* synthetic */ int a;

                @Override // java.lang.Runnable
                public void run() {
                    d.this.b.onFailure(this.a);
                }

                b(int i) {
                    this.a = i;
                }
            }

            @Override // br.com.topaz.heartbeat.token.d.b
            public void onSuccess() {
                new Handler(Looper.getMainLooper()).post(new RunnableC0118a());
            }

            @Override // br.com.topaz.heartbeat.token.d.b
            public void onFailure(int i) {
                new Handler(Looper.getMainLooper()).post(new b(i));
            }

            a() {
            }
        }

        @Override // br.com.topaz.w.b.a
        public void a(m mVar) {
            br.com.topaz.o0.d dVar = new br.com.topaz.o0.d();
            p pVarA = q.a(this.a);
            br.com.topaz.heartbeat.token.d dVar2 = new br.com.topaz.heartbeat.token.d(br.com.topaz.x.c.a(), mVar, dVar, pVarA, new MidCryptImpl(), new OFDException(pVarA), new v());
            dVar2.a(new a());
            dVar2.a();
        }

        d(Context context, Token.DismissCallback dismissCallback) {
            this.a = context;
            this.b = dismissCallback;
        }
    }

    class i implements b.a {
        final /* synthetic */ Context a;
        final /* synthetic */ Token.CheckTokenCallback b;

        class a implements b.c {

            /* JADX INFO: renamed from: br.com.topaz.heartbeat.token.h$i$a$a */
            class RunnableC0120a implements Runnable {
                @Override // java.lang.Runnable
                public void run() {
                    i.this.b.onSuccess();
                }

                RunnableC0120a() {
                }
            }

            class b implements Runnable {
                final /* synthetic */ int a;

                @Override // java.lang.Runnable
                public void run() {
                    i.this.b.onFailure(this.a);
                }

                b(int i) {
                    this.a = i;
                }
            }

            @Override // br.com.topaz.heartbeat.token.b.c
            public void onSuccess() {
                new Handler(Looper.getMainLooper()).post(new RunnableC0120a());
            }

            @Override // br.com.topaz.heartbeat.token.b.c
            public void onFailure(int i) {
                new Handler(Looper.getMainLooper()).post(new b(i));
            }

            a() {
            }
        }

        @Override // br.com.topaz.w.b.a
        public void a(m mVar) {
            br.com.topaz.o0.d dVar = new br.com.topaz.o0.d();
            p pVarA = q.a(this.a);
            MidCryptImpl midCryptImpl = new MidCryptImpl();
            br.com.topaz.f1.i iVar = new br.com.topaz.f1.i();
            br.com.topaz.c1.a aVar = new br.com.topaz.c1.a();
            OFDException oFDException = new OFDException(pVarA);
            v vVar = new v();
            h0 h0Var = new h0(this.a, midCryptImpl, br.com.topaz.i1.c.a(this.a), iVar, oFDException);
            br.com.topaz.heartbeat.token.b bVar = new br.com.topaz.heartbeat.token.b(br.com.topaz.x.c.a(), mVar, pVarA, midCryptImpl, new br.com.topaz.heartbeat.token.e(br.com.topaz.x.c.a(), pVarA, dVar, mVar, midCryptImpl, oFDException, vVar), new br.com.topaz.b1.g(br.com.topaz.x.c.a(), pVarA, h0Var, dVar, oFDException), new br.com.topaz.heartbeat.token.c(br.com.topaz.x.c.a(), mVar, dVar, pVarA, h0Var, aVar, midCryptImpl, oFDException, vVar), oFDException, vVar);
            bVar.a(new a());
            bVar.a();
        }

        i(Context context, Token.CheckTokenCallback checkTokenCallback) {
            this.a = context;
            this.b = checkTokenCallback;
        }
    }

    private boolean a(Context context) {
        p pVarA;
        br.com.topaz.c1.c cVarJ0 = null;
        try {
            pVarA = q.a(context);
            try {
                cVarJ0 = pVarA.l().j0();
            } catch (Exception e2) {
                e = e2;
                new OFDException(pVarA).b(e, "079");
            }
        } catch (Exception e3) {
            e = e3;
            pVarA = null;
        }
        return cVarJ0 == null || !cVarJ0.l();
    }

    class a implements b.a {
        final /* synthetic */ Context a;

        @Override // br.com.topaz.w.b.a
        public void a(m mVar) {
            br.com.topaz.o0.d dVar = new br.com.topaz.o0.d();
            p pVarA = q.a(this.a);
            br.com.topaz.heartbeat.token.g gVar = new br.com.topaz.heartbeat.token.g(br.com.topaz.x.c.a(), mVar, dVar, pVarA, new MidCryptImpl(), new OFDException(pVarA), new v());
            gVar.a(h.this);
            gVar.a();
        }

        a(Context context) {
            this.a = context;
        }
    }

    class e implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            h.this.a.onSuccess();
        }

        e() {
        }
    }

    class f implements Runnable {
        final /* synthetic */ int a;

        @Override // java.lang.Runnable
        public void run() {
            h.this.a.onFailure(this.a);
        }

        f(int i) {
            this.a = i;
        }
    }

    class g implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            h.this.b.onSuccess();
        }

        g() {
        }
    }

    /* JADX INFO: renamed from: br.com.topaz.heartbeat.token.h$h */
    class RunnableC0119h implements Runnable {
        final /* synthetic */ int a;

        @Override // java.lang.Runnable
        public void run() {
            h.this.b.onFailure(this.a);
        }

        RunnableC0119h(int i) {
            this.a = i;
        }
    }

    public boolean a(long j, long j2) {
        Calendar calendar = Calendar.getInstance();
        br.com.topaz.f1.e eVar = new br.com.topaz.f1.e();
        calendar.setTimeInMillis(j + (j2 * 1000));
        return eVar.a(calendar);
    }
}
