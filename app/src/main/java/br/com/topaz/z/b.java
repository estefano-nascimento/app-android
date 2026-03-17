package br.com.topaz.z;

import android.graphics.RectF;
import br.com.topaz.heartbeat.face.FaceStructure;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.face.Face;
import com.google.mlkit.vision.face.FaceLandmark;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {
    private InputImage b;
    private FaceStructure c;
    private boolean d;
    private float e;
    private float f;
    private float g;
    private float h;
    private int a = 0;
    protected boolean i = true;

    public abstract int a();

    public abstract boolean e(Face face);

    /* JADX WARN: Removed duplicated region for block: B:17:0x0037 A[PHI: r0
      0x0037: PHI (r0v3 com.google.mlkit.vision.face.Face) = (r0v2 com.google.mlkit.vision.face.Face), (r0v4 com.google.mlkit.vision.face.Face) binds: [B:15:0x0032, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(java.util.List<com.google.mlkit.vision.face.Face> r5) {
        /*
            r4 = this;
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto La
            r5 = -1
            goto L8f
        La:
            java.lang.Object r0 = r5.get(r1)
            com.google.mlkit.vision.face.Face r0 = (com.google.mlkit.vision.face.Face) r0
            boolean r2 = r4.d
            r3 = 1
            if (r2 == 0) goto L2e
            boolean r2 = r4.d()
            if (r2 == 0) goto L2e
            int r2 = r5.size()
            if (r2 <= r3) goto L2e
            com.google.mlkit.vision.face.Face r0 = r4.a(r5)
            boolean r5 = r4.b(r5)
            if (r5 == 0) goto L37
            r5 = 105(0x69, float:1.47E-43)
            goto L8f
        L2e:
            int r5 = r5.size()
            if (r5 <= r3) goto L37
            r5 = 107(0x6b, float:1.5E-43)
            goto L8f
        L37:
            br.com.topaz.heartbeat.face.FaceStructure r5 = r4.c
            boolean r5 = r5.H()
            if (r5 == 0) goto L4e
            boolean r5 = r4.d()
            if (r5 == 0) goto L4e
            boolean r5 = r4.b(r0)
            if (r5 == 0) goto L4e
            r5 = 110(0x6e, float:1.54E-43)
            goto L8f
        L4e:
            boolean r5 = r4.i
            if (r5 == 0) goto L69
            br.com.topaz.heartbeat.face.FaceStructure r5 = r4.c
            boolean r5 = r5.G()
            if (r5 == 0) goto L69
            boolean r5 = r4.d()
            if (r5 == 0) goto L69
            boolean r5 = r4.d(r0)
            if (r5 != 0) goto L69
            r5 = 111(0x6f, float:1.56E-43)
            goto L8f
        L69:
            br.com.topaz.heartbeat.face.FaceStructure r5 = r4.c
            boolean r5 = r5.F()
            if (r5 == 0) goto L79
            boolean r5 = r4.f(r0)
            if (r5 != 0) goto L79
            r5 = -2
            goto L8f
        L79:
            br.com.topaz.heartbeat.face.FaceStructure r5 = r4.c
            boolean r5 = r5.I()
            if (r5 == 0) goto L93
            boolean r5 = r4.d()
            if (r5 == 0) goto L93
            boolean r5 = r4.c(r0)
            if (r5 == 0) goto L93
            r5 = 109(0x6d, float:1.53E-43)
        L8f:
            r4.a(r5)
            return r1
        L93:
            r5 = 106(0x6a, float:1.49E-43)
            r4.a(r5)
            boolean r5 = r4.e(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.topaz.z.b.c(java.util.List):boolean");
    }

    public int c() {
        return this.a;
    }

    public InputImage b() {
        return this.b;
    }

    public void a(boolean z) {
        this.d = z;
    }

    public void a(InputImage inputImage) {
        this.b = inputImage;
    }

    public void a(FaceStructure faceStructure) {
        this.c = faceStructure;
    }

    public void a(int i) {
        this.a = i;
    }

    public void a(float f, float f2, float f3, float f4) {
        this.e = f;
        this.f = f2;
        this.g = f3;
        this.h = f4;
    }

    private boolean f(Face face) {
        int i;
        FaceLandmark landmark = face.getLandmark(10);
        FaceLandmark landmark2 = face.getLandmark(4);
        FaceLandmark landmark3 = face.getLandmark(0);
        if (landmark == null) {
            i = -4;
        } else if (landmark2 == null) {
            i = -5;
        } else {
            if (landmark3 != null) {
                return true;
            }
            i = -6;
        }
        a(i);
        return false;
    }

    private boolean d(Face face) {
        RectF rectF = new RectF(face.getBoundingBox());
        if (rectF.left < 0.0f) {
            rectF.left = 0.0f;
        }
        return new RectF(this.e, this.f, this.g, this.h).contains(rectF);
    }

    private boolean d() {
        return (this.e == 0.0f || this.f == 0.0f || this.g == 0.0f || this.h == 0.0f) ? false : true;
    }

    private boolean c(Face face) {
        return a(face) < ((float) this.c.p());
    }

    private boolean b(List<Face> list) {
        Iterator<Face> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (d(it.next())) {
                i++;
            }
        }
        return i > 1;
    }

    private boolean b(Face face) {
        return a(face) > ((float) this.c.n());
    }

    private Face a(List<Face> list) {
        Face face = list.get(0);
        for (Face face2 : list) {
            if (face.getBoundingBox().width() < face2.getBoundingBox().width()) {
                face = face2;
            }
        }
        return face;
    }

    private float a(Face face) {
        RectF rectF = new RectF(this.e, this.f, this.g, this.h);
        RectF rectF2 = new RectF(face.getBoundingBox());
        float f = rectF.right;
        float f2 = rectF.left;
        float f3 = rectF.bottom;
        float f4 = rectF.top;
        return (((rectF2.bottom - rectF2.top) * (rectF2.right - rectF2.left)) * 100.0f) / ((f3 - f4) * (f - f2));
    }
}
