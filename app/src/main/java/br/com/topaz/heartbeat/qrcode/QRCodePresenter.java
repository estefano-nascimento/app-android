package br.com.topaz.heartbeat.qrcode;

import android.content.Context;
import br.com.topaz.heartbeat.crypto.MidCrypt;
import br.com.topaz.heartbeat.qrcode.QRCodeAuthentication;
import br.com.topaz.o.m;
import br.com.topaz.o0.d;
import br.com.topaz.w.b;
import br.com.topaz.x.c;

/* JADX INFO: loaded from: classes6.dex */
public class QRCodePresenter {
    private QRCodeData a = new QRCodeData();
    private MidCrypt b;
    private QRCodeStructure c;
    private Context d;
    private d e;
    private m f;
    private QRCodeAuthentication.QRCodeCallback g;

    public void b() {
        if (this.a == null || !this.c.e() || this.a.a().isEmpty()) {
            return;
        }
        b bVarA = br.com.topaz.w.a.a(this.d, this.f);
        bVarA.a(new a());
        bVarA.a();
    }

    public void a(String str, String str2) {
        this.f.a(str, str2);
    }

    public void a(QRCodeData qRCodeData) {
        this.a = qRCodeData;
    }

    public String a() {
        return this.c.e() ? this.a.b() : "";
    }

    class a implements b.a {
        @Override // br.com.topaz.w.b.a
        public void a(m mVar) {
            new br.com.topaz.heartbeat.qrcode.a(c.a(), QRCodePresenter.this.a, QRCodePresenter.this.b, QRCodePresenter.this.c, QRCodePresenter.this.e, mVar, QRCodePresenter.this.g).a();
        }

        a() {
        }
    }

    public QRCodePresenter(MidCrypt midCrypt, QRCodeStructure qRCodeStructure, d dVar, m mVar, Context context, QRCodeAuthentication.QRCodeCallback qRCodeCallback) {
        this.b = midCrypt;
        this.c = qRCodeStructure;
        this.d = context;
        this.e = dVar;
        this.f = mVar;
        this.g = qRCodeCallback;
    }
}
