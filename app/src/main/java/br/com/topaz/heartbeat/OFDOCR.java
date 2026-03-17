package br.com.topaz.heartbeat;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.YuvImage;
import br.com.topaz.a1.e;
import br.com.topaz.g0.g;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.ocr.Processor;
import br.com.topaz.heartbeat.telemetry.TelemetryOCRPresenter;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.p;
import br.com.topaz.o.q;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class OFDOCR {
    public static final int OFDOCR_ERROR_ANALYSIS_TIMEOUT = -57;
    public static final int OFDOCR_ERROR_DISABLED = -46;
    public static final int OFDOCR_ERROR_FB_FAILURE_CLASSIFY = -51;
    public static final int OFDOCR_ERROR_FB_FAILURE_DOWNLOAD_MODEL = -50;
    public static final int OFDOCR_ERROR_HEARTBEAT_NOT_INITIALIZED = -54;
    public static final int OFDOCR_ERROR_INIT_FAILURE = -56;
    public static final int OFDOCR_ERROR_INVALID_SIGNATURE = -53;
    public static final int OFDOCR_ERROR_MAX_IMAGE_ANALYSIS = -52;
    public static final int OFDOCR_ERROR_SEND_OCRDATA_FAILURE = -49;
    public static final int OFDOCR_ERROR_TEXT_DETECTOR_FAILURE = -48;
    public static final int STATUS_INSTRUCTION_DOC_ALIGNED = 111;
    public static final int STATUS_INSTRUCTION_DOC_CENTRALIZED = 113;
    public static final int STATUS_INSTRUCTION_DOC_UNALIGNED = 110;
    public static final int STATUS_INSTRUCTION_DOC_UNCENTRALIZAED = 112;
    private final OFDOCRResponseCallback clientCallback;
    private final AtomicBoolean lock;
    private final HashMap<String, Object> parameters;
    private Processor processor;
    private final TelemetryOCRPresenter telemetryOCRPresenter;

    public interface OFDOCRResponseCallback {
        void onFailure(int i);

        void onProgress(int i);

        void onSuccess(int i, HashMap<String, String> map);
    }

    public void setMaskAttributes(float f, float f2, float f3, float f4, float f5) {
        this.processor.a((int) f, (int) f2, (int) f3, (int) f4, f5);
    }

    public void livePreviewStoped() {
        this.telemetryOCRPresenter.e();
    }

    public void livePreviewStarted() {
        this.telemetryOCRPresenter.c();
    }

    public Bitmap getLastImage() {
        Processor processor = this.processor;
        if (processor != null) {
            return processor.a();
        }
        return null;
    }

    public void checkImage(byte[] bArr, int i, int i2) {
        try {
            if (this.lock.getAndSet(true)) {
                return;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            new YuvImage(bArr, 17, i, i2, null).compressToJpeg(new Rect(0, 0, i, i2), 80, byteArrayOutputStream);
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
            byteArrayOutputStream.close();
            this.processor.a(bitmapDecodeByteArray);
        } catch (Exception unused) {
            fail(-49);
        }
    }

    public void checkImage(Bitmap bitmap) {
        try {
            this.processor.a(bitmap);
        } catch (Exception unused) {
            fail(-49);
        }
    }

    public void checkFiles(List<OCRFile> list) {
        try {
            this.processor.a(list);
        } catch (Exception unused) {
            fail(-49);
        }
    }

    public void addParameter(String str, String str2) {
        this.parameters.put(str, str2);
    }

    private void fail(int i) {
        OFDOCRResponseCallback oFDOCRResponseCallback = this.clientCallback;
        if (oFDOCRResponseCallback != null) {
            oFDOCRResponseCallback.onFailure(i);
        }
    }

    public OFDOCR(Context context, OFDOCRResponseCallback oFDOCRResponseCallback) {
        int i;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.lock = atomicBoolean;
        this.clientCallback = oFDOCRResponseCallback;
        HashMap<String, Object> map = new HashMap<>();
        this.parameters = map;
        p pVarA = q.a(context);
        TelemetryOCRPresenter telemetryOCRPresenter = new TelemetryOCRPresenter(context, new e(), new br.com.topaz.q.e(context, pVarA, new MidCryptImpl(), new OFDException(pVarA)), pVarA);
        this.telemetryOCRPresenter = telemetryOCRPresenter;
        try {
            telemetryOCRPresenter.d();
            this.processor = g.a(context, map, oFDOCRResponseCallback, telemetryOCRPresenter, atomicBoolean);
        } catch (g.a unused) {
            i = -54;
            fail(i);
        } catch (g.b unused2) {
            i = -46;
            fail(i);
        } catch (Exception unused3) {
            i = -56;
            fail(i);
        }
    }
}
