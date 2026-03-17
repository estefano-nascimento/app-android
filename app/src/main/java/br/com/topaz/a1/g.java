package br.com.topaz.a1;

import android.content.Context;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.telemetry.TelemetryFacePresenter;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;

/* JADX INFO: loaded from: classes6.dex */
public class g {
    public static TelemetryFacePresenter a(Context context, g0 g0Var, OFDException oFDException) {
        try {
            return new TelemetryFacePresenter(context, new b(), new br.com.topaz.q.e(context, g0Var, new MidCryptImpl(), oFDException), g0Var, new f(context, g0Var.l().z().b().a()));
        } catch (Exception e) {
            if (oFDException != null) {
                oFDException.b(e, "101");
                return null;
            }
            System.err.println("OFDHB:101");
            return null;
        }
    }
}
