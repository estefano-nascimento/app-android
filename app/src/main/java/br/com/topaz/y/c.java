package br.com.topaz.y;

import android.graphics.Rect;
import android.media.Image;
import br.com.topaz.f1.p;
import br.com.topaz.heartbeat.FaceAuthorization;
import br.com.topaz.heartbeat.face.FaceStructure;
import br.com.topaz.heartbeat.telemetry.TelemetryFacePresenter;
import br.com.topaz.z.d;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.face.Face;
import com.google.mlkit.vision.face.FaceDetection;
import com.google.mlkit.vision.face.FaceDetector;
import com.google.mlkit.vision.face.FaceDetectorOptions;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class c implements OnSuccessListener<List<Face>>, OnFailureListener {
    private final FaceDetector a;
    private FaceAuthorization.FaceAuthorizationCallback b;
    private final br.com.topaz.z.c c;
    private final FaceStructure d;
    private final AtomicBoolean e = new AtomicBoolean(false);
    private final TelemetryFacePresenter f;
    private float g;
    private float h;
    private float i;
    private float j;

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        this.e.set(false);
    }

    public void a(byte[] bArr, int i, int i2, int i3) {
        if (this.e.getAndSet(true)) {
            return;
        }
        b(InputImage.fromByteArray(bArr, i2, i3, i, this.d.d()));
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onSuccess(List<Face> list) {
        boolean z;
        try {
            br.com.topaz.z.b bVarB = this.c.b();
            bVarB.a(this.d);
            if (this.d.D()) {
                bVarB.a(true);
            }
            bVarB.a(this.g, this.h, this.i, this.j);
            if (bVarB.c(list)) {
                z = bVarB instanceof d;
                this.b.onFinishInstruction(100);
                this.c.b(null);
                TelemetryFacePresenter telemetryFacePresenter = this.f;
                if (telemetryFacePresenter != null) {
                    telemetryFacePresenter.d();
                }
            } else {
                if (bVarB.c() != 0) {
                    this.b.onFinishInstruction(bVarB.c());
                }
                z = false;
            }
            if (this.d.E()) {
                this.c.a(list, bVarB.a(), z);
            }
        } finally {
            this.e.set(false);
        }
    }

    public void a(Image image, int i) {
        if (this.e.getAndSet(true)) {
            return;
        }
        b(InputImage.fromMediaImage(image, i));
    }

    public void a(float f, float f2, float f3, float f4) {
        this.g = f;
        this.h = f2;
        this.i = f3;
        this.j = f4;
    }

    private void b(InputImage inputImage) {
        while (a(inputImage)) {
            br.com.topaz.z.b bVarB = this.c.b();
            if (bVarB != null) {
                bVarB.a(inputImage);
                this.a.process(inputImage).addOnSuccessListener(this).addOnFailureListener(this);
                return;
            }
            if (!this.c.d()) {
                this.c.b(null);
                FaceAuthorization.FaceAuthorizationCallback faceAuthorizationCallback = this.b;
                if (faceAuthorizationCallback != null) {
                    faceAuthorizationCallback.onFinishLiveness();
                    this.b.onFinish(101);
                    this.b = null;
                    return;
                }
                return;
            }
            if (this.c.e() != null) {
                String string = this.c.b().toString();
                TelemetryFacePresenter telemetryFacePresenter = this.f;
                if (telemetryFacePresenter != null) {
                    telemetryFacePresenter.a(string);
                }
                this.b.onNewInstruction(string);
            }
        }
        this.b.onFailure(108);
    }

    private boolean a(InputImage inputImage) {
        int i = this.d.i();
        int iH = this.d.h();
        Rect rect = new Rect(0, 0, inputImage.getWidth(), inputImage.getHeight());
        p.a(inputImage.getRotationDegrees(), 0, 0, rect);
        rect.offsetTo(0, 0);
        if (i == 0 || iH == 0) {
            return true;
        }
        return rect.right >= i && rect.bottom >= iH;
    }

    public c(FaceAuthorization.FaceAuthorizationCallback faceAuthorizationCallback, br.com.topaz.z.c cVar, FaceStructure faceStructure, TelemetryFacePresenter telemetryFacePresenter) {
        this.d = faceStructure;
        this.f = telemetryFacePresenter;
        FaceDetectorOptions.Builder landmarkMode = new FaceDetectorOptions.Builder().setMinFaceSize((float) faceStructure.f()).setPerformanceMode(faceStructure.g()).setClassificationMode(faceStructure.c()).setLandmarkMode(faceStructure.e());
        if (faceStructure.A()) {
            landmarkMode.enableTracking();
        }
        FaceDetectorOptions faceDetectorOptionsBuild = landmarkMode.build();
        this.b = faceAuthorizationCallback;
        this.c = cVar;
        this.a = FaceDetection.getClient(faceDetectorOptionsBuild);
    }
}
