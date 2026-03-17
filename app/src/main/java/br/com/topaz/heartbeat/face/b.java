package br.com.topaz.heartbeat.face;

import android.graphics.Bitmap;
import br.com.topaz.heartbeat.FaceAuthorization;
import br.com.topaz.heartbeat.crypto.MidCrypt;
import br.com.topaz.heartbeat.face.c;
import br.com.topaz.heartbeat.telemetry.TelemetryFacePresenter;
import br.com.topaz.o0.g;
import br.com.xpinc.financecomponenents.success.model.ListViewHelper;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class b {
    private final String a = "5";
    private final MidCrypt b;
    private final Gson c;
    private final FaceStructure d;
    private final g e;
    private final Map<String, String> f;
    private final br.com.topaz.f1.d g;
    private final TelemetryFacePresenter h;

    public interface c {
        void onFinish(int i);
    }

    public void a(List<c.a> list, br.com.topaz.y.b bVar, FaceStructure faceStructure, c cVar) {
        String strA = a();
        a aVar = new a(cVar);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (c.a aVar2 : list) {
            g.a aVar3 = new g.a();
            StringBuilder sb = new StringBuilder("i");
            i++;
            sb.append(i);
            aVar3.c = sb.toString();
            aVar3.a = a(aVar2.b(), faceStructure.r());
            StringBuilder sb2 = new StringBuilder("ts_");
            sb2.append(aVar2.c());
            sb2.append(ListViewHelper.IMAGE_TYPE);
            aVar3.b = sb2.toString();
            arrayList.add(aVar3);
        }
        String json = this.c.toJson(bVar);
        g.a aVar4 = new g.a();
        aVar4.c = "d";
        aVar4.a = a(json.getBytes(), faceStructure.r());
        aVar4.b = "d.raw";
        arrayList.add(aVar4);
        this.e.b(faceStructure.u(), strA, arrayList, "5", faceStructure.s(), faceStructure.t(), aVar);
    }

    public void a(Bitmap bitmap, String str, FaceStructure faceStructure, br.com.topaz.heartbeat.face.c cVar, FaceAuthorization.SendImageCallback sendImageCallback) {
        try {
            String strA = a();
            if (cVar.c() < bitmap.getWidth()) {
                bitmap = br.com.topaz.f1.c.c(bitmap, cVar.c());
            }
            long timeInMillis = Calendar.getInstance().getTimeInMillis();
            byte[] bArrA = cVar.a(bitmap);
            c.a aVar = new c.a();
            aVar.a(timeInMillis);
            aVar.b(bArrA);
            C0106b c0106b = new C0106b(sendImageCallback);
            g.a aVar2 = new g.a();
            aVar2.b = "d";
            aVar2.c = str;
            aVar2.a = a(aVar.b(), faceStructure.r());
            ArrayList arrayList = new ArrayList();
            arrayList.add(aVar2);
            this.e.b(faceStructure.a(), strA, arrayList, "5", faceStructure.s(), faceStructure.t(), c0106b);
        } catch (Exception unused) {
            sendImageCallback.onFinish(FaceAuthorization.STATUS_UNKNOWN_SENDIMAGE_ERROR);
        }
    }

    private byte[] a(byte[] bArr, String str) {
        return this.g.b(bArr, str);
    }

    class a implements g.b {
        final /* synthetic */ c a;

        @Override // br.com.topaz.o0.g.b
        public void onFinish(int i) {
            this.a.onFinish(i);
        }

        a(c cVar) {
            this.a = cVar;
        }
    }

    /* JADX INFO: renamed from: br.com.topaz.heartbeat.face.b$b, reason: collision with other inner class name */
    class C0106b implements g.b {
        final /* synthetic */ FaceAuthorization.SendImageCallback a;

        @Override // br.com.topaz.o0.g.b
        public void onFinish(int i) {
            if (b.this.h != null) {
                b.this.h.a(System.currentTimeMillis(), i);
            }
            this.a.onFinish(i);
        }

        C0106b(FaceAuthorization.SendImageCallback sendImageCallback) {
            this.a = sendImageCallback;
        }
    }

    private String a() {
        return this.b.c(this.c.toJson(this.f), this.d.r());
    }

    public b(FaceStructure faceStructure, MidCrypt midCrypt, Gson gson, g gVar, TelemetryFacePresenter telemetryFacePresenter, Map<String, String> map) {
        this.d = faceStructure;
        this.b = midCrypt;
        this.c = gson;
        this.e = gVar;
        this.h = telemetryFacePresenter;
        this.f = map;
        this.g = new br.com.topaz.f1.d(midCrypt, new br.com.topaz.f1.b());
    }
}
