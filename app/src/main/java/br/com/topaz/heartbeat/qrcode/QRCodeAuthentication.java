package br.com.topaz.heartbeat.qrcode;

import android.content.Context;
import br.com.topaz.heartbeat.crypto.MidCrypt;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.m;
import br.com.topaz.o.p;
import br.com.topaz.o.q;
import br.com.topaz.o0.d;
import java.io.IOException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public class QRCodeAuthentication {
    private static final int START_FAILURE = -46;
    private static final int START_QRCODE_ACTION = 0;
    private MidCrypt midCrypt;
    private OFDException ofdException;
    private QRCodeData qrCodeData;
    private QRCodePresenter qrCodePresenter;
    private QRCodeStructure qrCodeStructure;

    public interface QRCodeCallback {
        void onFinish(int i, int i2);
    }

    public void setQrCodeData(String str) {
        QRCodeData qRCodeDataDecriptData = decriptData(str);
        this.qrCodeData = qRCodeDataDecriptData;
        this.qrCodePresenter.a(qRCodeDataDecriptData);
    }

    public void send() {
        this.qrCodePresenter.b();
    }

    public String getMessage() {
        return this.qrCodePresenter.a();
    }

    public void addParameter(String str, String str2) {
        this.qrCodePresenter.a(str, str2);
    }

    private QRCodeData decriptData(String str) {
        return new QRCodeData().a(this.midCrypt.b(str, this.qrCodeStructure.a()));
    }

    public QRCodeAuthentication(Context context, QRCodeCallback qRCodeCallback) {
        try {
            d dVar = new d();
            m mVar = new m();
            p pVarA = q.a(context);
            this.midCrypt = new MidCryptImpl();
            QRCodeStructure qRCodeStructureS = pVarA.l().S();
            this.qrCodeStructure = qRCodeStructureS;
            this.qrCodePresenter = new QRCodePresenter(this.midCrypt, qRCodeStructureS, dVar, mVar, context, qRCodeCallback);
            this.ofdException = new OFDException(pVarA);
        } catch (IOException | JSONException e) {
            this.ofdException.b(e, "078");
            qRCodeCallback.onFinish(0, -46);
        }
    }
}
