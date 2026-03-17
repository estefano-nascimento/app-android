package com.tencent.turingcam;

import android.graphics.Bitmap;
import android.hardware.Camera;
import android.view.View;
import com.dynatrace.android.agent.AdkSettings;
import com.tencent.turingcam.DO0IX;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public class DdNBW extends spXPg {
    public WeakReference<View> b;
    public int c;
    public int d;
    public long e;
    public long f;

    public DdNBW() {
        super("3");
        this.c = 0;
        this.d = 180;
    }

    @Override // com.tencent.turingcam.spXPg
    public long a(DO0IX.spXPg spxpg) {
        try {
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            if (Camera.getNumberOfCameras() == 1) {
                Camera.getCameraInfo(1, cameraInfo);
            }
            View viewB = spxpg.b();
            this.e = System.currentTimeMillis();
            this.f = spxpg.d();
            if (viewB == null) {
                BijG2.b().a("checker_start_codes", a(), "-1001");
                return -1001L;
            }
            if (!(viewB instanceof YunKQ)) {
                BijG2.b().a("checker_start_codes", a(), "-1002");
                return -1002L;
            }
            int iA = spxpg.a(180);
            if (iA > 0) {
                this.d = iA;
            }
            this.b = new WeakReference<>(viewB);
            this.c = 0;
            BijG2.b().a("checker_start_codes", a(), AdkSettings.PLATFORM_TYPE_MOBILE);
            return 0L;
        } catch (Exception unused) {
            BijG2.b().a("checker_start_codes", a(), "-1002");
            return -1002L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    @Override // com.tencent.turingcam.spXPg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(com.tencent.turingcam.spXPg.C0266spXPg r20, android.hardware.Camera r21, com.tencent.turingcam.EQsUZ r22) {
        /*
            Method dump skipped, instruction units count: 342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.turingcam.DdNBW.a(com.tencent.turingcam.spXPg$spXPg, android.hardware.Camera, com.tencent.turingcam.EQsUZ):boolean");
    }

    private uAnWx a(Bitmap bitmap, int i) {
        uAnWx uanwx = new uAnWx();
        uanwx.a = a();
        uanwx.b = i;
        uanwx.d = bitmap.getWidth();
        uanwx.e = bitmap.getHeight();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, byteArrayOutputStream);
        uanwx.c = byteArrayOutputStream.toByteArray();
        return uanwx;
    }
}
