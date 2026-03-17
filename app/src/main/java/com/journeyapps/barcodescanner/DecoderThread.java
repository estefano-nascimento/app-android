package com.journeyapps.barcodescanner;

import android.graphics.Rect;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.google.zxing.client.android.R;
import com.journeyapps.barcodescanner.camera.CameraInstance;
import com.journeyapps.barcodescanner.camera.CameraInstance$$ExternalSyntheticLambda3;
import com.journeyapps.barcodescanner.camera.PreviewCallback;

/* JADX INFO: loaded from: classes10.dex */
public class DecoderThread {
    static final String IsEnabledMessageCompanion = "DecoderThread";
    Decoder ColorUtils;
    CameraInstance FlutterError;
    Rect IsEnabledMessage;
    Handler ToggleMessageCompanion;
    HandlerThread WakelockPlusApi;
    private Handler WakelockPlusApiCompanionExternalSyntheticLambda0;
    boolean WakelockPlusApiCompanion = false;
    private final Object Messages_gKt = new Object();
    final Handler.Callback ColorUtilsCompanion = new Handler.Callback() { // from class: com.journeyapps.barcodescanner.DecoderThread.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == R.id.zxing_decode) {
                DecoderThread.ColorUtilsCompanion(DecoderThread.this, (SourceData) message.obj);
                return true;
            }
            if (message.what != R.id.zxing_preview_failed) {
                return true;
            }
            DecoderThread.ColorUtilsCompanion(DecoderThread.this);
            return true;
        }
    };
    final PreviewCallback ToggleMessage = new PreviewCallback() { // from class: com.journeyapps.barcodescanner.DecoderThread.2
        @Override // com.journeyapps.barcodescanner.camera.PreviewCallback
        public final void FlutterError(SourceData sourceData) {
            synchronized (DecoderThread.this.Messages_gKt) {
                if (DecoderThread.this.WakelockPlusApiCompanion) {
                    DecoderThread.this.ToggleMessageCompanion.obtainMessage(R.id.zxing_decode, sourceData).sendToTarget();
                }
            }
        }

        @Override // com.journeyapps.barcodescanner.camera.PreviewCallback
        public final void IsEnabledMessage() {
            synchronized (DecoderThread.this.Messages_gKt) {
                if (DecoderThread.this.WakelockPlusApiCompanion) {
                    DecoderThread.this.ToggleMessageCompanion.obtainMessage(R.id.zxing_preview_failed).sendToTarget();
                }
            }
        }
    };

    static /* synthetic */ void ColorUtilsCompanion(DecoderThread decoderThread) {
        CameraInstance cameraInstance = decoderThread.FlutterError;
        cameraInstance.WakelockPlusApiCompanion.post(new CameraInstance$$ExternalSyntheticLambda3(cameraInstance, decoderThread.ToggleMessage));
    }

    public DecoderThread(CameraInstance cameraInstance, Decoder decoder, Handler handler) {
        Util.IsEnabledMessage();
        this.FlutterError = cameraInstance;
        this.ColorUtils = decoder;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = handler;
    }

    public final void ColorUtils() {
        Util.IsEnabledMessage();
        synchronized (this.Messages_gKt) {
            this.WakelockPlusApiCompanion = false;
            this.ToggleMessageCompanion.removeCallbacksAndMessages(null);
            this.WakelockPlusApi.quit();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static /* synthetic */ void ColorUtilsCompanion(com.journeyapps.barcodescanner.DecoderThread r19, com.journeyapps.barcodescanner.SourceData r20) {
        /*
            Method dump skipped, instruction units count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.DecoderThread.ColorUtilsCompanion(com.journeyapps.barcodescanner.DecoderThread, com.journeyapps.barcodescanner.SourceData):void");
    }
}
