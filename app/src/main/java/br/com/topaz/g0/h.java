package br.com.topaz.g0;

import android.content.Context;
import br.com.topaz.f1.i;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.telemetry.TelemetryOCRPresenter;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.h0;
import br.com.topaz.o0.j;
import com.google.gson.Gson;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class h {
    public static br.com.topaz.heartbeat.ocr.e a(Context context, f fVar, HashMap<String, Object> map, OFDException oFDException, TelemetryOCRPresenter telemetryOCRPresenter) {
        MidCryptImpl midCryptImpl = new MidCryptImpl();
        br.com.topaz.i1.b bVarA = br.com.topaz.i1.c.a(context);
        i iVar = new i();
        h0 h0Var = new h0(context, midCryptImpl, bVarA, iVar, oFDException);
        return new br.com.topaz.heartbeat.ocr.e(br.com.topaz.x.c.a(), bVarA, new br.com.topaz.f1.d(midCryptImpl, new br.com.topaz.f1.b()), new j(fVar.u(), telemetryOCRPresenter), iVar, h0Var, fVar, map, new Gson(), new br.com.topaz.f1.b(), new br.com.topaz.heartbeat.face.d().a(context), oFDException, telemetryOCRPresenter);
    }
}
