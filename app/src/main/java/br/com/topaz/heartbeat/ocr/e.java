package br.com.topaz.heartbeat.ocr;

import android.graphics.Bitmap;
import br.com.topaz.f1.i;
import br.com.topaz.g0.f;
import br.com.topaz.heartbeat.OCRFile;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.ocr.c;
import br.com.topaz.heartbeat.telemetry.TelemetryOCRPresenter;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.x;
import br.com.topaz.o0.j;
import com.google.gson.Gson;
import com.samsung.android.sdk.samsungpay.v2.card.AddCardInfo;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public class e extends br.com.topaz.d1.a {
    private final br.com.topaz.i1.b b;
    private final br.com.topaz.f1.d c;
    private final j d;
    private final i e;
    private final PreferenceStorage f;
    private final f g;
    private final HashMap<String, Object> h;
    private final Gson i;
    private final br.com.topaz.f1.b j;
    private d k;
    private byte[] l;
    private byte[] m;
    private byte[] n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final br.com.topaz.heartbeat.face.d f12o;
    private List<OCRFile> p;
    private OFDException q;
    private TelemetryOCRPresenter r;

    public interface d {
        void a(int i, String str);

        void onFailure(int i);
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        byte[] bArrD;
        boolean z;
        try {
            h();
            if (this.p != null) {
                bArrD = g();
                z = false;
            } else {
                bArrD = d();
                if (this.g.A() && this.g.w()) {
                    this.h.put(AddCardInfo.PROVIDER_DISCOVER, Integer.valueOf(this.m.length));
                }
                z = true;
            }
            b(bArrD);
            String strF = f();
            this.r.a(z, this.h);
            a(this.g.v(), strF, bArrD);
        } catch (Exception e) {
            e.printStackTrace();
            this.k.onFailure(-49);
        }
    }

    public void b(br.com.topaz.g0.c cVar) {
        a(cVar);
    }

    public void a(List<String> list, String str, byte[] bArr) {
        this.d.a(list, a(str), this.c.b(bArr, this.g.t()), new a());
    }

    public void a(List<OCRFile> list, c.a aVar) {
        a(new c(aVar));
        a(list);
        a();
    }

    public void a(d dVar) {
        this.k = dVar;
    }

    public void a(br.com.topaz.g0.c cVar, c.a aVar) {
        a(new b(cVar, aVar));
        b(cVar);
        a();
    }

    private void h() {
        this.h.put("MID", this.b.d().concat(this.b.c()));
        this.h.put("CLIENT", this.f.H());
        this.n = new byte[16];
        new Random().nextBytes(this.n);
        this.h.put("P", this.j.a(this.n, 0).trim());
    }

    private byte[] g() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ArrayList arrayList = new ArrayList();
        long length = 0;
        for (OCRFile oCRFile : this.p) {
            length += (long) oCRFile.getData().length;
            HashMap map = new HashMap();
            map.put("i", Long.valueOf(length));
            map.put("n", oCRFile.getFileName());
            map.put("m", oCRFile.getMimeType());
            map.put("h", this.e.a(this.e.e(oCRFile.getData())));
            arrayList.add(map);
            byteArrayOutputStream.write(oCRFile.getData());
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        this.h.put("IS", arrayList);
        return byteArray;
    }

    private String f() {
        return this.c.a(this.i.toJson(this.h), this.g.t());
    }

    private byte[] d() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            if (this.g.A() && this.g.w()) {
                byteArrayOutputStream.write(this.m);
            }
            byteArrayOutputStream.write(this.l);
        } catch (Exception unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        try {
            this.h.remove("SHA256");
            this.h.remove(AddCardInfo.PROVIDER_DISCOVER);
            this.h.remove("IS");
        } catch (Exception unused) {
        }
    }

    private void b(byte[] bArr) {
        this.h.put("SHA256", this.e.a(this.e.e(bArr)));
    }

    private byte[] a(Bitmap bitmap) {
        if (this.g.j().size() == 0) {
            return br.com.topaz.f1.c.a(bitmap, this.g.f());
        }
        String strD = this.b.d();
        String strC = this.b.c();
        if (strD == null) {
            strD = "";
        }
        if (strC == null) {
            strC = "";
        }
        String strConcat = strD.concat(strC);
        for (x xVar : this.g.j()) {
            try {
                if (!xVar.c()) {
                    this.f12o.b(xVar.a(), xVar.b());
                } else if (!strConcat.equals("")) {
                    this.f12o.b(xVar.a(), br.com.topaz.heartbeat.face.d.a(xVar.b(), strConcat));
                }
            } catch (Exception unused) {
            }
        }
        this.f12o.b(this.g.f());
        this.f12o.a(this.g.d());
        return this.f12o.a(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(j.b bVar) {
        return this.c.a(this.j.a(bVar.a().get("X-Signature").get(0), 0), this.g.t(), this.e.e(bVar.b())).booleanValue();
    }

    private void a(List<OCRFile> list) {
        this.p = list;
    }

    private void a(br.com.topaz.g0.c cVar) {
        cVar.a(br.com.topaz.f1.c.b(cVar.e(), this.g.d()));
        this.l = a(cVar.e());
        if (this.g.A() && this.g.w()) {
            this.m = cVar.g().getBytes();
        }
        this.r.a(cVar.h());
    }

    private HashMap<String, String> a(String str) {
        HashMap<String, String> map = new HashMap<>();
        map.put("x-idn-u", str);
        map.put("x-idn-o", "8");
        map.put("Content-Type", "application/octet-stream");
        map.put("x-k-id", String.valueOf(this.g.s()));
        map.put("x-ci-id", "1");
        return map;
    }

    class a implements j.a {
        @Override // br.com.topaz.o0.j.a
        public void b(j.b bVar) {
            try {
                if (e.this.a(bVar)) {
                    String strA = e.this.a(bVar.b());
                    e.this.r.a(System.currentTimeMillis(), bVar.c());
                    e.this.k.a(bVar.c(), strA);
                    return;
                }
            } catch (Exception unused) {
            }
            e.this.r.a(System.currentTimeMillis(), bVar.c());
            e.this.k.onFailure(-53);
        }

        @Override // br.com.topaz.o0.j.a
        public void a(j.b bVar) {
            try {
                try {
                    e.this.q.c("Error from OCR API: ".concat(new String(e.this.j.a(new String(bVar.b())))));
                } catch (Exception unused) {
                    e.this.q.c("Error from OCR API: ".concat(new String(bVar.b())));
                }
            } catch (Exception unused2) {
            }
            e.this.r.a(System.currentTimeMillis(), bVar.c());
            e.this.k.onFailure(bVar.c());
        }

        a() {
        }
    }

    class b implements d {
        final /* synthetic */ br.com.topaz.g0.c a;
        final /* synthetic */ c.a b;

        @Override // br.com.topaz.heartbeat.ocr.e.d
        public void onFailure(int i) {
            this.a.a("");
            this.b.b(i, this.a);
            e.this.c();
        }

        @Override // br.com.topaz.heartbeat.ocr.e.d
        public void a(int i, String str) {
            this.a.a(str);
            this.b.a(i, this.a);
            e.this.c();
        }

        b(br.com.topaz.g0.c cVar, c.a aVar) {
            this.a = cVar;
            this.b = aVar;
        }
    }

    class c implements d {
        final /* synthetic */ c.a a;

        @Override // br.com.topaz.heartbeat.ocr.e.d
        public void onFailure(int i) {
            br.com.topaz.g0.c cVar = new br.com.topaz.g0.c();
            cVar.a("");
            this.a.b(i, cVar);
            e.this.c();
        }

        @Override // br.com.topaz.heartbeat.ocr.e.d
        public void a(int i, String str) {
            br.com.topaz.g0.c cVar = new br.com.topaz.g0.c();
            cVar.a(str);
            this.a.a(i, cVar);
            e.this.c();
        }

        c(c.a aVar) {
            this.a = aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(byte[] bArr) {
        return new String(this.c.a(this.j.a(new String(bArr), 0), this.n));
    }

    public e(br.com.topaz.x.a aVar, br.com.topaz.i1.b bVar, br.com.topaz.f1.d dVar, j jVar, i iVar, PreferenceStorage preferenceStorage, f fVar, HashMap<String, Object> map, Gson gson, br.com.topaz.f1.b bVar2, br.com.topaz.heartbeat.face.d dVar2, OFDException oFDException, TelemetryOCRPresenter telemetryOCRPresenter) {
        super(aVar);
        this.b = bVar;
        this.c = dVar;
        this.d = jVar;
        this.e = iVar;
        this.f = preferenceStorage;
        this.g = fVar;
        this.h = map;
        this.i = gson;
        this.j = bVar2;
        this.f12o = dVar2;
        this.q = oFDException;
        this.l = new byte[0];
        this.m = new byte[0];
        this.r = telemetryOCRPresenter;
    }
}
