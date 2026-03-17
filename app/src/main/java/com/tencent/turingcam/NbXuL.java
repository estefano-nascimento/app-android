package com.tencent.turingcam;

import android.hardware.Camera;
import com.tencent.turingcam.DO0IX;
import com.tencent.turingcam.spXPg;

/* JADX INFO: loaded from: classes10.dex */
public class NbXuL extends spXPg {
    public int b;
    public long c;
    public int d;
    public float e;
    public int f;
    public int g;
    public int h;
    public long i;

    public NbXuL() {
        super("5");
        this.c = 0L;
        this.d = 0;
    }

    @Override // com.tencent.turingcam.spXPg
    public long a(DO0IX.spXPg spxpg) {
        Camera.Parameters parameters = spxpg.a().getParameters();
        if (parameters.getMaxExposureCompensation() == parameters.getMinExposureCompensation()) {
            return -1002L;
        }
        this.b = parameters.getExposureCompensation();
        this.f = spxpg.d(300);
        this.g = spxpg.c(1000);
        this.h = spxpg.b(300);
        this.e = spxpg.c();
        this.d = 0;
        this.c = System.currentTimeMillis();
        this.i = System.currentTimeMillis();
        return 0L;
    }

    @Override // com.tencent.turingcam.spXPg
    public boolean a(spXPg.C0266spXPg c0266spXPg, Camera camera, EQsUZ eQsUZ) {
        if (System.currentTimeMillis() - this.i < this.h) {
            return false;
        }
        float f = this.e;
        Camera.Parameters parameters = camera.getParameters();
        parameters.setExposureCompensation(Math.max(Math.min(Math.round(f / parameters.getExposureCompensationStep()), parameters.getMaxExposureCompensation()), parameters.getMinExposureCompensation()));
        camera.setParameters(parameters);
        Camera.Parameters parameters2 = camera.getParameters();
        int i = parameters2.getPreviewSize().width;
        int i2 = parameters2.getPreviewSize().height;
        if (System.currentTimeMillis() - this.c > this.f) {
            int i3 = (int) (i * 0.1f);
            int i4 = (int) (i2 * 0.1f);
            byte[] bArr = new byte[i3 * i4];
            byte[] bArr2 = c0266spXPg.b;
            int i5 = (i2 - i4) / 2;
            int i6 = (i - i3) / 2;
            for (int i7 = 0; i7 < i4; i7++) {
                System.arraycopy(bArr2, ((i5 + i7) * i) + i6, bArr, i3 * i7, i3);
            }
            uAnWx uanwx = new uAnWx();
            uanwx.a = a();
            int i8 = this.d;
            this.d = i8 + 1;
            uanwx.b = i8;
            uanwx.d = i3;
            uanwx.e = i4;
            uanwx.c = bArr;
            eQsUZ.a.add(uanwx);
            this.c = System.currentTimeMillis();
            if (this.d >= this.g / this.f) {
                parameters2.setExposureCompensation(this.b);
                camera.setParameters(parameters2);
                return true;
            }
        }
        return false;
    }
}
