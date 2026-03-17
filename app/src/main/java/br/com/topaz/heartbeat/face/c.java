package br.com.topaz.heartbeat.face;

import android.graphics.Bitmap;
import br.com.topaz.z.c;
import com.google.mlkit.vision.common.InputImage;
import java.util.ArrayList;
import java.util.Calendar;

/* JADX INFO: loaded from: classes6.dex */
public class c implements c.a {
    private d a;
    private int b;
    private int c;
    private ArrayList<a> d = new ArrayList<>();

    public d d() {
        return this.a;
    }

    public int c() {
        return this.c;
    }

    public c b(int i) {
        this.c = i;
        return this;
    }

    public static class a {
        private byte[] a;
        private byte[] b;
        private long c;

        public long c() {
            return this.c;
        }

        public byte[] b() {
            return this.b;
        }

        public void b(byte[] bArr) {
            this.b = bArr;
        }

        public byte[] a() {
            return this.a;
        }

        public void a(byte[] bArr) {
            this.a = bArr;
        }

        public void a(long j) {
            this.c = j;
        }
    }

    public int b() {
        return this.b;
    }

    public byte[] a(Bitmap bitmap) {
        return d() != null ? d().a(bitmap) : br.com.topaz.f1.c.a(bitmap, b());
    }

    @Override // br.com.topaz.z.c.a
    public void a(InputImage inputImage) {
        Bitmap bitmapB = b(inputImage);
        Bitmap bitmapC = br.com.topaz.f1.c.c(bitmapB, c());
        bitmapB.recycle();
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        a aVar = new a();
        aVar.a(br.com.topaz.f1.c.a(bitmapC, b()));
        aVar.a(timeInMillis);
        aVar.b(a(bitmapC));
        bitmapC.recycle();
        this.d.add(aVar);
    }

    public void a(d dVar) {
        this.a = dVar;
        dVar.b(b());
    }

    @Override // br.com.topaz.z.c.a
    public ArrayList<a> a() {
        return this.d;
    }

    public c a(int i) {
        this.b = i;
        d dVar = this.a;
        if (dVar != null) {
            dVar.b(i);
        }
        return this;
    }

    private Bitmap b(InputImage inputImage) {
        return br.com.topaz.f1.c.a(inputImage.getByteBuffer(), inputImage.getWidth(), inputImage.getHeight(), inputImage.getRotationDegrees(), 100);
    }
}
