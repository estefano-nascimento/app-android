package br.com.topaz.heartbeat.token;

import br.com.topaz.f1.u;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o.m;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public class f extends br.com.topaz.d1.a {
    private a b;
    private m c;
    private g0 d;
    private PreferenceStorage e;
    private MidCryptImpl f;
    private br.com.topaz.c1.a g;
    private OFDException h;
    private u i;

    interface a {
        void onFailure(int i);

        void onSuccess(TokenResponse tokenResponse);
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        a aVar;
        int i;
        OFDException oFDException;
        String str;
        try {
            br.com.topaz.c1.c cVarJ0 = this.d.l().j0();
            if (cVarJ0.l()) {
                br.com.topaz.c1.b bVarA = new br.com.topaz.c1.b(this.i).a(this.f.b(new String(this.d.e(this.f.a(this.c.a().getBytes()))), cVarJ0.f()));
                if (!bVarA.f()) {
                    throw new NoSuchMethodException();
                }
                long jCurrentTimeMillis = (System.currentTimeMillis() + this.e.r0()) / 1000;
                int iA = bVarA.a();
                this.b.onSuccess(new TokenResponse(this.g.a(bVarA.e(), jCurrentTimeMillis, bVarA.c(), bVarA.a(), bVarA.d()), bVarA.a() - (((int) jCurrentTimeMillis) % iA)));
            }
        } catch (IOException e) {
            e = e;
            this.h.b(e, "037");
            aVar = this.b;
            i = 100;
            aVar.onFailure(i);
        } catch (IllegalArgumentException e2) {
            e = e2;
            oFDException = this.h;
            str = "067";
            oFDException.b(e, str);
            this.b.onFailure(101);
        } catch (NoSuchMethodException e3) {
            e = e3;
            oFDException = this.h;
            str = "049";
            oFDException.b(e, str);
            this.b.onFailure(101);
        } catch (NullPointerException e4) {
            this.h.b(e4, "048");
            aVar = this.b;
            i = 103;
            aVar.onFailure(i);
        } catch (InvalidKeyException e5) {
            e = e5;
            this.h.b(e, "046");
            aVar = this.b;
            i = 102;
            aVar.onFailure(i);
        } catch (NoSuchAlgorithmException e6) {
            e = e6;
            this.h.b(e, "046");
            aVar = this.b;
            i = 102;
            aVar.onFailure(i);
        } catch (JSONException e7) {
            e = e7;
            this.h.b(e, "037");
            aVar = this.b;
            i = 100;
            aVar.onFailure(i);
        }
    }

    public void a(a aVar) {
        this.b = aVar;
    }

    public f(br.com.topaz.x.a aVar, m mVar, g0 g0Var, PreferenceStorage preferenceStorage, MidCryptImpl midCryptImpl, br.com.topaz.c1.a aVar2, OFDException oFDException, u uVar) {
        super(aVar);
        this.c = mVar;
        this.d = g0Var;
        this.e = preferenceStorage;
        this.f = midCryptImpl;
        this.g = aVar2;
        this.h = oFDException;
        this.i = uVar;
    }
}
