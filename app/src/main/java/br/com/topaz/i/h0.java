package br.com.topaz.i;

import br.com.topaz.heartbeat.crypto.MidCrypt;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o0.j;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.google.apphosting.datastore.testing.DatastoreTestTrace;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class h0 {
    private final br.com.topaz.f1.b a;
    private final MidCrypt b;
    private final br.com.topaz.f1.d c;
    private final br.com.topaz.n.c d;
    private final br.com.topaz.o0.j e;
    private final OFDException f;
    private final br.com.topaz.f1.u g;
    private final br.com.topaz.f1.i h;
    private final br.com.topaz.i1.b i;
    private final PreferenceStorage j;
    private final br.com.topaz.w.k k;
    private final br.com.topaz.o.g0 l;
    private final c0 m;
    private final Map<String, String> n;

    /* JADX INFO: renamed from: o */
    private u f14o;
    private String p;

    public interface b {
        void a();

        void a(f0 f0Var);
    }

    public void a(String str, b bVar) {
        try {
            a();
            b(str);
            this.f14o = this.l.l().h();
            this.n.put(this.g.a(DatastoreTestTrace.FirestoreV1Action.MATCHING_DOCUMENTS_FIELD_NUMBER), this.k.a(this.g.a(204)));
            this.n.put(this.g.a(TsExtractor.TS_STREAM_TYPE_SPLICE_INFO), "1");
            this.n.put(this.g.a(133), this.f14o.A());
            this.e.a(this.f14o.B(), this.n, a(this.m.a()).getBytes(), new a(bVar));
        } catch (Exception e) {
            this.f.b(e, "268");
        }
    }

    private void b(String str) {
        this.m.c(this.i.d());
        this.m.d(this.i.c());
        this.m.a(System.currentTimeMillis() + this.j.r0());
        this.m.e(str);
        this.m.b(this.p);
        this.m.a(this.j.H());
    }

    public boolean a(String str, byte[] bArr) {
        return this.c.a(this.a.a(str, 0), this.f14o.z(), this.h.e(this.a.a(new String(bArr), 0))).booleanValue();
    }

    private void a() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        this.p = this.a.a(bArr);
    }

    public String a(byte[] bArr) {
        byte[] bArrA = this.a.a(new String(bArr), 0);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, 0, 16);
        return this.d.a(Arrays.copyOfRange(bArrA, 16, bArrA.length), this.p, bArrCopyOfRange);
    }

    class a implements j.a {
        final /* synthetic */ b a;

        @Override // br.com.topaz.o0.j.a
        public void b(j.b bVar) {
            try {
                int iC = bVar.c();
                String str = bVar.a().get("X-Signature").get(0);
                byte[] bArrB = bVar.b();
                if (iC == 200 && h0.this.a(str, bArrB)) {
                    this.a.a(new f0().a(h0.this.a(bArrB)));
                }
            } catch (Exception e) {
                h0.this.f.b(e, "266");
            }
        }

        @Override // br.com.topaz.o0.j.a
        public void a(j.b bVar) {
            h0.this.f.b("279");
            this.a.a();
        }

        a(b bVar) {
            this.a = bVar;
        }
    }

    private String a(String str) {
        return this.b.c(str, this.f14o.z());
    }

    public h0(br.com.topaz.f1.b bVar, MidCrypt midCrypt, br.com.topaz.f1.d dVar, br.com.topaz.n.c cVar, br.com.topaz.o0.j jVar, OFDException oFDException, br.com.topaz.f1.u uVar, br.com.topaz.f1.i iVar, br.com.topaz.i1.b bVar2, PreferenceStorage preferenceStorage, br.com.topaz.w.k kVar, br.com.topaz.o.g0 g0Var, c0 c0Var, Map<String, String> map) {
        this.a = bVar;
        this.b = midCrypt;
        this.c = dVar;
        this.d = cVar;
        this.e = jVar;
        this.f = oFDException;
        this.g = uVar;
        this.h = iVar;
        this.i = bVar2;
        this.j = preferenceStorage;
        this.k = kVar;
        this.l = g0Var;
        this.m = c0Var;
        this.n = map;
    }
}
