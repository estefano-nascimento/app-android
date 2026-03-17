package br.com.topaz.heartbeat.ocr;

import android.graphics.Bitmap;
import br.com.topaz.heartbeat.OCRFile;
import br.com.topaz.heartbeat.OFDOCR;
import br.com.topaz.heartbeat.ocr.c;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class Processor implements c.a {
    private final OFDOCR.OFDOCRResponseCallback a;
    private final c b;
    private final e c;
    private Bitmap d;
    private final AtomicBoolean e = new AtomicBoolean(false);
    private AtomicBoolean f;
    private long g;

    @Override // br.com.topaz.heartbeat.ocr.c.a
    public void b(boolean z) {
        OFDOCR.OFDOCRResponseCallback oFDOCRResponseCallback;
        int i;
        if (z) {
            oFDOCRResponseCallback = this.a;
            i = 113;
        } else {
            oFDOCRResponseCallback = this.a;
            i = 112;
        }
        oFDOCRResponseCallback.onProgress(i);
    }

    @Override // br.com.topaz.heartbeat.ocr.c.a
    public void b(int i, br.com.topaz.g0.c cVar) {
        this.d = cVar.e();
        this.e.set(false);
        this.f.set(false);
        this.a.onFailure(i);
    }

    @Override // br.com.topaz.heartbeat.ocr.c.a
    public void a(boolean z) {
        OFDOCR.OFDOCRResponseCallback oFDOCRResponseCallback;
        int i;
        if (z) {
            oFDOCRResponseCallback = this.a;
            i = 111;
        } else {
            oFDOCRResponseCallback = this.a;
            i = 110;
        }
        oFDOCRResponseCallback.onProgress(i);
    }

    public void a(List<OCRFile> list) {
        this.c.a(list, this);
    }

    public void a(Bitmap bitmap) {
        if (this.e.getAndSet(true)) {
            return;
        }
        br.com.topaz.g0.c cVar = new br.com.topaz.g0.c();
        cVar.a(bitmap);
        if (this.g == 0) {
            this.g = System.currentTimeMillis();
        }
        cVar.a(this.g);
        this.b.a(cVar, this);
    }

    @Override // br.com.topaz.heartbeat.ocr.c.a
    public void a(int i, br.com.topaz.g0.c cVar) {
        this.d = cVar.e();
        this.e.set(false);
        this.f.set(false);
        this.a.onSuccess(i, (HashMap) new Gson().fromJson(cVar.f(), new a().getType()));
    }

    public void a(int i, int i2, int i3, int i4, float f) {
        this.b.a(i, i2, i3, i4, f);
    }

    class a extends TypeToken<HashMap<String, String>> {
        a() {
        }
    }

    public Bitmap a() {
        return this.d;
    }

    public Processor(c cVar, e eVar, OFDOCR.OFDOCRResponseCallback oFDOCRResponseCallback, AtomicBoolean atomicBoolean) {
        this.b = cVar;
        this.c = eVar;
        this.a = oFDOCRResponseCallback;
        this.f = atomicBoolean;
    }
}
