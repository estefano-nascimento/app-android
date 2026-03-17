package br.com.topaz.heartbeat;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.Image;
import br.com.topaz.a1.g;
import br.com.topaz.heartbeat.face.FaceProcessor;
import br.com.topaz.heartbeat.face.FaceStructure;
import br.com.topaz.heartbeat.face.a;
import br.com.topaz.heartbeat.telemetry.TelemetryFacePresenter;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.p;
import br.com.topaz.o.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class FaceAuthorization {
    public static final int STATUS_FACEAUTHORIZATION_CONFIGURATION_DISABLED = 104;
    public static final int STATUS_FACEAUTHORIZATION_INIT_FAILURE = 103;
    public static final int STATUS_FACEAUTHORIZATION_INVALID_IMAGE_SIZE = 108;
    public static final int STATUS_INSTRUCTIONS_FINISH = 101;
    public static final int STATUS_INSTRUCTION_FACE_NOT_CENTERED = 111;
    public static final int STATUS_INSTRUCTION_FACE_TOO_CLOSE = 110;
    public static final int STATUS_INSTRUCTION_FACE_TOO_FAR = 109;
    public static final int STATUS_INSTRUCTION_SEVERAL_FACES = 107;
    public static final int STATUS_INSTRUCTION_SEVERAL_FACES_INSIDE_MASK = 105;
    public static final int STATUS_INSTRUCTION_SUCCESS = 100;
    public static final int STATUS_INSTRUCTION_VALIDATION_OK = 106;
    public static final int STATUS_UNKNOWN_SENDIMAGE_ERROR = 442;
    private FaceAuthorizationCallback callback;
    private final FaceProcessor faceProcessor;
    private FaceStructure faceStructure;
    private final TelemetryFacePresenter telemetryFacePresenter;

    public interface FaceAuthorizationCallback {
        void onFailure(int i);

        void onFinish(int i);

        void onFinishInstruction(int i);

        void onFinishLiveness();

        void onNewInstruction(String str);
    }

    public interface SendImageCallback {
        void onFinish(int i);
    }

    @Deprecated
    public static void init(Context context) {
    }

    @Deprecated
    public static void prepare(Context context) {
    }

    public void setMaskAttributes(float f, float f2, float f3, float f4) {
        this.faceProcessor.a(f, f2, f3, f4);
    }

    public void sendImage(Bitmap bitmap, String str, SendImageCallback sendImageCallback) {
        try {
            if (!this.faceStructure.y()) {
                callFailureCallbackConfigurationDisabled();
            } else {
                if (isFaceProcessorInvalid()) {
                    return;
                }
                TelemetryFacePresenter telemetryFacePresenter = this.telemetryFacePresenter;
                if (telemetryFacePresenter != null) {
                    telemetryFacePresenter.c();
                }
                this.faceProcessor.a(bitmap, str, sendImageCallback);
            }
        } catch (Exception unused) {
        }
    }

    public boolean isLastInstruction() {
        try {
            if (isFaceProcessorInvalid()) {
                return true;
            }
            return this.faceProcessor.b();
        } catch (Exception unused) {
            return true;
        }
    }

    public List<byte[]> getCapturedImages() {
        try {
            return isFaceProcessorInvalid() ? new ArrayList() : this.faceProcessor.a();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public void checkImage(byte[] bArr, int i, int i2, int i3) {
        try {
            if (!this.faceStructure.y()) {
                callFailureCallbackConfigurationDisabled();
            } else {
                if (isFaceProcessorInvalid()) {
                    return;
                }
                TelemetryFacePresenter telemetryFacePresenter = this.telemetryFacePresenter;
                if (telemetryFacePresenter != null) {
                    telemetryFacePresenter.c();
                }
                this.faceProcessor.a(bArr, i, i2, i3);
            }
        } catch (Exception unused) {
        }
    }

    public void checkImage(Image image, int i) {
        try {
            if (!this.faceStructure.y()) {
                callFailureCallbackConfigurationDisabled();
            } else {
                if (isFaceProcessorInvalid()) {
                    return;
                }
                TelemetryFacePresenter telemetryFacePresenter = this.telemetryFacePresenter;
                if (telemetryFacePresenter != null) {
                    telemetryFacePresenter.c();
                }
                this.faceProcessor.a(image, i);
            }
        } catch (Exception unused) {
        }
    }

    public void addParameter(String str, String str2) {
        try {
            if (!this.faceStructure.y()) {
                callFailureCallbackConfigurationDisabled();
            } else {
                if (isFaceProcessorInvalid()) {
                    return;
                }
                this.faceProcessor.a(str, str2);
            }
        } catch (Exception unused) {
        }
    }

    private boolean isFaceProcessorInvalid() {
        boolean z = this.faceProcessor == null;
        if (z) {
            FaceAuthorizationCallback faceAuthorizationCallback = this.callback;
            if (faceAuthorizationCallback != null) {
                faceAuthorizationCallback.onFailure(103);
                this.callback = null;
            }
            System.err.println("OFDHB:064");
        }
        return z;
    }

    private void callFailureCallbackConfigurationDisabled() {
        FaceAuthorizationCallback faceAuthorizationCallback = this.callback;
        if (faceAuthorizationCallback != null) {
            faceAuthorizationCallback.onFailure(104);
            this.callback = null;
        }
    }

    public FaceAuthorization(Context context, HashMap<String, Object> map, FaceAuthorizationCallback faceAuthorizationCallback) {
        this.callback = faceAuthorizationCallback;
        p pVarA = q.a(context);
        try {
            this.faceStructure = pVarA.l().z();
        } catch (Exception unused) {
            this.faceStructure = new FaceStructure();
        }
        OFDException oFDException = new OFDException(pVarA);
        this.faceStructure.a(map);
        TelemetryFacePresenter telemetryFacePresenterA = g.a(context, pVarA, oFDException);
        this.telemetryFacePresenter = telemetryFacePresenterA;
        this.faceProcessor = a.a(context, faceAuthorizationCallback, telemetryFacePresenterA, this.faceStructure);
        isFaceProcessorInvalid();
    }

    public FaceAuthorization(Context context, FaceAuthorizationCallback faceAuthorizationCallback) {
        this(context, null, faceAuthorizationCallback);
    }
}
