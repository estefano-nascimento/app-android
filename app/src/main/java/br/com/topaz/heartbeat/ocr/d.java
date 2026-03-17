package br.com.topaz.heartbeat.ocr;

import br.com.topaz.g0.f;
import br.com.topaz.heartbeat.OFDOCR;
import br.com.topaz.heartbeat.ocr.c;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class d implements c, c.a {
    private final f a;
    private final b b;
    private final e c;
    private final OFDOCR.OFDOCRResponseCallback d;
    private final HashMap<String, Object> e;
    private int f;
    private c.a g;
    private int h;

    @Override // br.com.topaz.heartbeat.ocr.c.a
    public void b(boolean z) {
        this.g.b(z);
    }

    @Override // br.com.topaz.heartbeat.ocr.c.a
    public void b(int i, br.com.topaz.g0.c cVar) {
        if (i == -48) {
            this.h = -52;
            if (a(cVar)) {
                this.f = 0;
                this.g.b(this.h, cVar);
                return;
            } else if (cVar.j()) {
                b(cVar);
                return;
            } else if (this.a.B()) {
                this.e.put("EC", "-48");
                b(cVar);
                return;
            }
        }
        this.g.b(i, cVar);
    }

    @Override // br.com.topaz.heartbeat.ocr.c.a
    public void a(boolean z) {
        this.g.a(z);
    }

    @Override // br.com.topaz.heartbeat.ocr.c
    public void a(br.com.topaz.g0.c cVar, c.a aVar) {
        this.g = aVar;
        this.b.a(cVar, this);
    }

    @Override // br.com.topaz.heartbeat.ocr.c.a
    public void a(int i, br.com.topaz.g0.c cVar) {
        this.f = 0;
        b(cVar);
    }

    @Override // br.com.topaz.heartbeat.ocr.c
    public void a(int i, int i2, int i3, int i4, float f) {
        this.b.a(i, i2, i3, i4, f);
    }

    private boolean c(br.com.topaz.g0.c cVar) {
        boolean z = this.a.a() > 0 && ((long) this.a.a()) < System.currentTimeMillis() - cVar.a();
        if (z) {
            this.h = -57;
        }
        return z;
    }

    private void b(br.com.topaz.g0.c cVar) {
        this.f = 0;
        OFDOCR.OFDOCRResponseCallback oFDOCRResponseCallback = this.d;
        if (oFDOCRResponseCallback != null) {
            oFDOCRResponseCallback.onProgress(1);
        }
        this.c.a(cVar, this.g);
    }

    private boolean a(br.com.topaz.g0.c cVar) {
        int i = this.f;
        this.f = i + 1;
        if (i < this.a.c() && !c(cVar)) {
            return false;
        }
        if (this.a.y()) {
            return true;
        }
        cVar.b(true);
        return false;
    }

    public d(f fVar, b bVar, e eVar, HashMap<String, Object> map, OFDOCR.OFDOCRResponseCallback oFDOCRResponseCallback) {
        this.a = fVar;
        this.b = bVar;
        this.c = eVar;
        this.e = map;
        this.d = oFDOCRResponseCallback;
    }
}
