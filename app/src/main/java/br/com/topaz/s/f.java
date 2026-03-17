package br.com.topaz.s;

import br.com.topaz.f1.u;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.s.k;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private final k a;
    private final OFDException b;
    private final u c;

    public h a(c cVar) {
        try {
            int iA = a(cVar.g());
            if (iA == 0) {
                this.b.b("174");
                return null;
            }
            k.a aVarA = this.a.a(this.c.a(iA), cVar.f(), cVar.d().a(), cVar.a(), cVar.b());
            return new h(cVar.c(), System.currentTimeMillis(), aVarA.b(), !aVarA.a() ? 2 : 1, cVar.e());
        } catch (Exception e) {
            this.b.b(e, "172");
            return null;
        }
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[g.values().length];
            a = iArr;
            try {
                iArr[g.MEMORY_MAPS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[g.ENVIRONMENT_VARS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[g.ANDROID_MANIFEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private int a(g gVar) {
        try {
            int i = a.a[gVar.ordinal()];
            if (i == 1) {
                return 188;
            }
            if (i == 2) {
                return 187;
            }
            if (i != 3) {
                return 0;
            }
            return PsExtractor.PRIVATE_STREAM_1;
        } catch (NullPointerException e) {
            this.b.b(e, "176");
            return 0;
        }
    }

    public f(k kVar, OFDException oFDException, u uVar) {
        this.a = kVar;
        this.b = oFDException;
        this.c = uVar;
    }
}
