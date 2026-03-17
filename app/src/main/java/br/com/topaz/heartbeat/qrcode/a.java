package br.com.topaz.heartbeat.qrcode;

import br.com.topaz.heartbeat.crypto.MidCrypt;
import br.com.topaz.heartbeat.qrcode.QRCodeAuthentication;
import br.com.topaz.o.m;
import br.com.topaz.o0.d;
import com.google.gson.Gson;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class a extends br.com.topaz.d1.a {
    private QRCodeData b;
    private MidCrypt c;
    private QRCodeStructure d;
    private d e;
    private m f;
    private QRCodeAuthentication.QRCodeCallback g;

    /* JADX INFO: renamed from: br.com.topaz.heartbeat.qrcode.a$a, reason: collision with other inner class name */
    class C0107a implements d.a {
        @Override // br.com.topaz.o0.d.a
        public void onFailure(int i) {
            a.this.g.onFinish(1, i);
        }

        @Override // br.com.topaz.o0.d.a
        public void a(int i, byte[] bArr) {
            a.this.g.onFinish(1, i);
        }

        C0107a() {
        }
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        if (this.b == null || !this.d.e() || this.b.a().isEmpty()) {
            return;
        }
        this.f.a("6", "QRC");
        this.f.a("7", this.b);
        String strC = this.c.c(b(this.f), this.d.b());
        HashMap<String, String> map = new HashMap<>();
        map.put("Content-Type", "application/octet-stream");
        map.put("x-k-id", String.valueOf(this.d.c()));
        map.put("x-ci-id", "1");
        this.e.b(this.d.d(), map, strC, new C0107a());
    }

    private String b(m mVar) {
        return new Gson().toJson(mVar);
    }

    public a(br.com.topaz.x.a aVar, QRCodeData qRCodeData, MidCrypt midCrypt, QRCodeStructure qRCodeStructure, d dVar, m mVar, QRCodeAuthentication.QRCodeCallback qRCodeCallback) {
        super(aVar);
        this.b = qRCodeData;
        this.c = midCrypt;
        this.d = qRCodeStructure;
        this.e = dVar;
        this.f = mVar;
        this.g = qRCodeCallback;
    }
}
