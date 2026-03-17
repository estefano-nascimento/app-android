package br.com.topaz.x0;

import android.content.Context;
import android.content.pm.Signature;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.heartbeat.wrapper.SignatureWrapper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class c extends b {
    private final SignatureWrapper c;
    private final OFDException d;

    @Override // br.com.topaz.x0.b, br.com.topaz.x0.e
    public Signature[] a() {
        try {
            ArrayList arrayList = new ArrayList();
            if (this.c.a() != null) {
                arrayList.add(this.c.a());
            }
            return (Signature[]) arrayList.toArray(new Signature[0]);
        } catch (Exception e) {
            this.d.b(e, "200");
            return null;
        }
    }

    @Override // br.com.topaz.x0.b, br.com.topaz.x0.e
    public d a(Signature signature) {
        d dVar = new d();
        dVar.b(c(signature));
        dVar.c(d(signature));
        dVar.a(b(signature));
        dVar.a(2);
        return dVar;
    }

    public c(SignatureWrapper signatureWrapper, Context context, OFDException oFDException) {
        super(context, oFDException);
        this.c = signatureWrapper;
        this.d = oFDException;
    }
}
