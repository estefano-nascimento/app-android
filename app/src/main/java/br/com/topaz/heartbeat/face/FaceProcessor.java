package br.com.topaz.heartbeat.face;

import android.graphics.Bitmap;
import android.media.Image;
import br.com.topaz.heartbeat.FaceAuthorization;
import br.com.topaz.heartbeat.face.FaceStructure;
import br.com.topaz.heartbeat.face.c;
import br.com.topaz.heartbeat.face.d;
import br.com.topaz.heartbeat.telemetry.TelemetryFacePresenter;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.x;
import br.com.topaz.z.e;
import br.com.topaz.z.f;
import br.com.topaz.z.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class FaceProcessor {
    private final b a;
    private final c b;
    private final br.com.topaz.z.c c;
    private final br.com.topaz.y.c d;
    private final FaceStructure e;
    private final List<byte[]> f = new ArrayList();
    private final d g;
    private final TelemetryFacePresenter h;
    private final Map<String, String> i;

    public boolean b() {
        return !this.c.d() && (this.c.b() == null || (this.c.b() instanceof br.com.topaz.z.d));
    }

    public void a(byte[] bArr, int i, int i2, int i3) {
        TelemetryFacePresenter telemetryFacePresenter = this.h;
        if (telemetryFacePresenter != null) {
            telemetryFacePresenter.a(true, this.i);
        }
        this.d.a(bArr, i, i2, i3);
    }

    public void a(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        this.i.put(str, str2);
    }

    public void a(Image image, int i) {
        TelemetryFacePresenter telemetryFacePresenter = this.h;
        if (telemetryFacePresenter != null) {
            telemetryFacePresenter.a(true, this.i);
        }
        this.d.a(image, i);
    }

    public void a(Bitmap bitmap, String str, FaceAuthorization.SendImageCallback sendImageCallback) {
        TelemetryFacePresenter telemetryFacePresenter = this.h;
        if (telemetryFacePresenter != null) {
            telemetryFacePresenter.a(false, this.i);
        }
        this.a.a(bitmap, str, this.e, this.b, sendImageCallback);
    }

    public void a(float f, float f2, float f3, float f4) {
        this.d.a(f, f2, f3, f4);
    }

    public List<byte[]> a() {
        this.f.clear();
        Iterator<c.a> it = this.c.a().a().iterator();
        while (it.hasNext()) {
            this.f.add(it.next().a());
        }
        return this.f;
    }

    private void c() {
        br.com.topaz.z.c cVar;
        br.com.topaz.z.b eVar;
        for (String str : this.e.j()) {
            if (str.equalsIgnoreCase(e.e())) {
                cVar = this.c;
                eVar = new e();
            } else if (str.equalsIgnoreCase(br.com.topaz.z.a.e())) {
                cVar = this.c;
                eVar = new br.com.topaz.z.a();
            } else if (str.equalsIgnoreCase(g.e())) {
                cVar = this.c;
                eVar = new g();
            } else if (str.equalsIgnoreCase(f.e())) {
                cVar = this.c;
                eVar = new f();
            }
            cVar.a(eVar);
        }
        this.c.a(this.e.k(), this.e.B());
        this.c.a(this.e.l(), this.e.q());
    }

    private void a(String str) {
        d.a aVarA;
        String strE;
        if (this.e.J()) {
            for (FaceStructure.a aVar : this.e.m()) {
                try {
                    aVarA = this.g.a().b(aVar.c()).a(aVar.a()).a(aVar.b()).c(aVar.d()).a(aVar.g());
                } catch (Exception unused) {
                }
                if (!aVar.f()) {
                    strE = aVar.e();
                } else if (str != null) {
                    strE = d.a(aVar.e(), str);
                }
                aVarA.b(strE);
            }
            for (x xVar : this.e.o()) {
                try {
                    if (!xVar.c()) {
                        this.g.b(xVar.a(), xVar.b());
                    } else if (str != null) {
                        this.g.b(xVar.a(), d.a(xVar.b(), str));
                    }
                } catch (Exception unused2) {
                }
            }
            this.b.a(this.g);
        }
    }

    public FaceProcessor(FaceStructure faceStructure, Map<String, String> map, b bVar, br.com.topaz.i1.b bVar2, c cVar, br.com.topaz.z.c cVar2, br.com.topaz.y.c cVar3, d dVar, OFDException oFDException, TelemetryFacePresenter telemetryFacePresenter) {
        this.e = faceStructure;
        this.i = map;
        this.a = bVar;
        this.b = cVar;
        this.c = cVar2;
        this.d = cVar3;
        this.g = dVar;
        this.h = telemetryFacePresenter;
        try {
            cVar.a(faceStructure.w()).b(faceStructure.x());
            cVar2.a(cVar);
            StringBuilder sb = new StringBuilder();
            sb.append(bVar2.d());
            sb.append(bVar2.c());
            String string = sb.toString();
            a("MID", string);
            a("LIVENESS_TYPE", faceStructure.C() ? "2" : "1");
            a(string);
            c();
        } catch (Exception e) {
            oFDException.b(e, "064");
        }
    }
}
