package br.com.topaz.heartbeat.face;

import android.content.Context;
import br.com.topaz.heartbeat.FaceAuthorization;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.face.a;
import br.com.topaz.heartbeat.face.b;
import br.com.topaz.heartbeat.telemetry.TelemetryFacePresenter;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.q;
import br.com.topaz.o0.g;
import com.google.gson.Gson;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: br.com.topaz.heartbeat.face.a$a, reason: collision with other inner class name */
    class C0105a implements FaceAuthorization.FaceAuthorizationCallback {
        final /* synthetic */ FaceAuthorization.FaceAuthorizationCallback a;
        final /* synthetic */ FaceStructure b;
        final /* synthetic */ TelemetryFacePresenter c;
        final /* synthetic */ b d;
        final /* synthetic */ br.com.topaz.z.c e;

        @Override // br.com.topaz.heartbeat.FaceAuthorization.FaceAuthorizationCallback
        public void onNewInstruction(String str) {
            this.a.onNewInstruction(str);
        }

        @Override // br.com.topaz.heartbeat.FaceAuthorization.FaceAuthorizationCallback
        public void onFinishLiveness() {
            this.a.onFinishLiveness();
        }

        @Override // br.com.topaz.heartbeat.FaceAuthorization.FaceAuthorizationCallback
        public void onFinishInstruction(int i) {
            this.a.onFinishInstruction(i);
        }

        @Override // br.com.topaz.heartbeat.FaceAuthorization.FaceAuthorizationCallback
        public void onFinish(int i) {
            if (!this.b.z()) {
                this.a.onFinish(i);
                return;
            }
            final TelemetryFacePresenter telemetryFacePresenter = this.c;
            final FaceAuthorization.FaceAuthorizationCallback faceAuthorizationCallback = this.a;
            this.d.a(this.e.a().a(), this.e.c(), this.b, new b.c() { // from class: br.com.topaz.heartbeat.face.a$a$$ExternalSyntheticLambda0
                @Override // br.com.topaz.heartbeat.face.b.c
                public final void onFinish(int i2) {
                    a.C0105a.a(telemetryFacePresenter, faceAuthorizationCallback, i2);
                }
            });
        }

        @Override // br.com.topaz.heartbeat.FaceAuthorization.FaceAuthorizationCallback
        public void onFailure(int i) {
            TelemetryFacePresenter telemetryFacePresenter = this.c;
            if (telemetryFacePresenter != null) {
                telemetryFacePresenter.a(System.currentTimeMillis(), i);
            }
            this.a.onFailure(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(TelemetryFacePresenter telemetryFacePresenter, FaceAuthorization.FaceAuthorizationCallback faceAuthorizationCallback, int i) {
            if (telemetryFacePresenter != null) {
                telemetryFacePresenter.a(System.currentTimeMillis(), i);
            }
            faceAuthorizationCallback.onFinish(i);
        }

        C0105a(FaceAuthorization.FaceAuthorizationCallback faceAuthorizationCallback, FaceStructure faceStructure, TelemetryFacePresenter telemetryFacePresenter, b bVar, br.com.topaz.z.c cVar) {
            this.a = faceAuthorizationCallback;
            this.b = faceStructure;
            this.c = telemetryFacePresenter;
            this.d = bVar;
            this.e = cVar;
        }
    }

    public static FaceProcessor a(Context context, FaceAuthorization.FaceAuthorizationCallback faceAuthorizationCallback, TelemetryFacePresenter telemetryFacePresenter, FaceStructure faceStructure) {
        OFDException oFDException;
        try {
            oFDException = new OFDException(q.a(context));
            try {
                HashMap map = new HashMap();
                MidCryptImpl midCryptImpl = new MidCryptImpl();
                br.com.topaz.i1.b bVarA = br.com.topaz.i1.c.a(context);
                br.com.topaz.y.b bVar = new br.com.topaz.y.b(faceStructure.v());
                c cVar = new c();
                br.com.topaz.z.c cVar2 = new br.com.topaz.z.c(bVar);
                d dVarA = new d().a(context);
                b bVar2 = new b(faceStructure, midCryptImpl, new Gson(), new g(telemetryFacePresenter), telemetryFacePresenter, map);
                return new FaceProcessor(faceStructure, map, bVar2, bVarA, cVar, cVar2, new br.com.topaz.y.c(a(faceAuthorizationCallback, faceStructure, bVar2, cVar2, telemetryFacePresenter), cVar2, faceStructure, telemetryFacePresenter), dVarA, oFDException, telemetryFacePresenter);
            } catch (Exception e) {
                e = e;
                if (oFDException != null) {
                    oFDException.b(e, "064");
                    return null;
                }
                System.err.println("OFDHB:064");
                return null;
            }
        } catch (Exception e2) {
            e = e2;
            oFDException = null;
        }
    }

    private static FaceAuthorization.FaceAuthorizationCallback a(FaceAuthorization.FaceAuthorizationCallback faceAuthorizationCallback, FaceStructure faceStructure, b bVar, br.com.topaz.z.c cVar, TelemetryFacePresenter telemetryFacePresenter) {
        return new C0105a(faceAuthorizationCallback, faceStructure, telemetryFacePresenter, bVar, cVar);
    }
}
