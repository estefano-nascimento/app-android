package com.journeyapps.barcodescanner;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.AttributeSet;
import com.google.zxing.DecodeHintType;
import com.google.zxing.ResultPoint;
import com.google.zxing.client.android.R;
import com.journeyapps.barcodescanner.camera.CameraInstance;
import com.journeyapps.barcodescanner.camera.CameraInstance$$ExternalSyntheticLambda3;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BarcodeView extends CameraPreview {
    DecodeMode ColorUtilsCompanion;
    BarcodeCallback FlutterError;
    DecoderThread IsEnabledMessageCompanion;
    private final Handler.Callback ToggleMessage;
    private DecoderFactory ToggleMessageCompanion;
    private Handler WakelockPlusApiCompanion;

    /* JADX INFO: loaded from: classes10.dex */
    enum DecodeMode {
        NONE,
        SINGLE,
        CONTINUOUS
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.BarcodeView$1 */
    class AnonymousClass1 implements Handler.Callback {
        AnonymousClass1() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == R.id.zxing_decode_succeeded) {
                BarcodeResult barcodeResult = (BarcodeResult) message.obj;
                if (barcodeResult != null && BarcodeView.this.FlutterError != null && BarcodeView.this.ColorUtilsCompanion != DecodeMode.NONE) {
                    BarcodeView.this.FlutterError.IsEnabledMessage(barcodeResult);
                    if (BarcodeView.this.ColorUtilsCompanion == DecodeMode.SINGLE) {
                        BarcodeView barcodeView = BarcodeView.this;
                        barcodeView.ColorUtilsCompanion = DecodeMode.NONE;
                        barcodeView.FlutterError = null;
                        DecoderThread decoderThread = barcodeView.IsEnabledMessageCompanion;
                        if (decoderThread != null) {
                            decoderThread.ColorUtils();
                            barcodeView.IsEnabledMessageCompanion = null;
                        }
                    }
                }
                return true;
            }
            if (message.what == R.id.zxing_decode_failed) {
                return true;
            }
            if (message.what != R.id.zxing_possible_result_points) {
                return false;
            }
            List<ResultPoint> list = (List) message.obj;
            if (BarcodeView.this.FlutterError != null && BarcodeView.this.ColorUtilsCompanion != DecodeMode.NONE) {
                BarcodeView.this.FlutterError.ColorUtilsCompanion(list);
            }
            return true;
        }
    }

    public BarcodeView(Context context) {
        super(context);
        this.ColorUtilsCompanion = DecodeMode.NONE;
        this.FlutterError = null;
        AnonymousClass1 anonymousClass1 = new Handler.Callback() { // from class: com.journeyapps.barcodescanner.BarcodeView.1
            AnonymousClass1() {
            }

            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what == R.id.zxing_decode_succeeded) {
                    BarcodeResult barcodeResult = (BarcodeResult) message.obj;
                    if (barcodeResult != null && BarcodeView.this.FlutterError != null && BarcodeView.this.ColorUtilsCompanion != DecodeMode.NONE) {
                        BarcodeView.this.FlutterError.IsEnabledMessage(barcodeResult);
                        if (BarcodeView.this.ColorUtilsCompanion == DecodeMode.SINGLE) {
                            BarcodeView barcodeView = BarcodeView.this;
                            barcodeView.ColorUtilsCompanion = DecodeMode.NONE;
                            barcodeView.FlutterError = null;
                            DecoderThread decoderThread = barcodeView.IsEnabledMessageCompanion;
                            if (decoderThread != null) {
                                decoderThread.ColorUtils();
                                barcodeView.IsEnabledMessageCompanion = null;
                            }
                        }
                    }
                    return true;
                }
                if (message.what == R.id.zxing_decode_failed) {
                    return true;
                }
                if (message.what != R.id.zxing_possible_result_points) {
                    return false;
                }
                List<ResultPoint> list = (List) message.obj;
                if (BarcodeView.this.FlutterError != null && BarcodeView.this.ColorUtilsCompanion != DecodeMode.NONE) {
                    BarcodeView.this.FlutterError.ColorUtilsCompanion(list);
                }
                return true;
            }
        };
        this.ToggleMessage = anonymousClass1;
        this.ToggleMessageCompanion = new DefaultDecoderFactory();
        this.WakelockPlusApiCompanion = new Handler(anonymousClass1);
    }

    public BarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ColorUtilsCompanion = DecodeMode.NONE;
        this.FlutterError = null;
        AnonymousClass1 anonymousClass1 = new Handler.Callback() { // from class: com.journeyapps.barcodescanner.BarcodeView.1
            AnonymousClass1() {
            }

            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what == R.id.zxing_decode_succeeded) {
                    BarcodeResult barcodeResult = (BarcodeResult) message.obj;
                    if (barcodeResult != null && BarcodeView.this.FlutterError != null && BarcodeView.this.ColorUtilsCompanion != DecodeMode.NONE) {
                        BarcodeView.this.FlutterError.IsEnabledMessage(barcodeResult);
                        if (BarcodeView.this.ColorUtilsCompanion == DecodeMode.SINGLE) {
                            BarcodeView barcodeView = BarcodeView.this;
                            barcodeView.ColorUtilsCompanion = DecodeMode.NONE;
                            barcodeView.FlutterError = null;
                            DecoderThread decoderThread = barcodeView.IsEnabledMessageCompanion;
                            if (decoderThread != null) {
                                decoderThread.ColorUtils();
                                barcodeView.IsEnabledMessageCompanion = null;
                            }
                        }
                    }
                    return true;
                }
                if (message.what == R.id.zxing_decode_failed) {
                    return true;
                }
                if (message.what != R.id.zxing_possible_result_points) {
                    return false;
                }
                List<ResultPoint> list = (List) message.obj;
                if (BarcodeView.this.FlutterError != null && BarcodeView.this.ColorUtilsCompanion != DecodeMode.NONE) {
                    BarcodeView.this.FlutterError.ColorUtilsCompanion(list);
                }
                return true;
            }
        };
        this.ToggleMessage = anonymousClass1;
        this.ToggleMessageCompanion = new DefaultDecoderFactory();
        this.WakelockPlusApiCompanion = new Handler(anonymousClass1);
    }

    public BarcodeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ColorUtilsCompanion = DecodeMode.NONE;
        this.FlutterError = null;
        AnonymousClass1 anonymousClass1 = new Handler.Callback() { // from class: com.journeyapps.barcodescanner.BarcodeView.1
            AnonymousClass1() {
            }

            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what == R.id.zxing_decode_succeeded) {
                    BarcodeResult barcodeResult = (BarcodeResult) message.obj;
                    if (barcodeResult != null && BarcodeView.this.FlutterError != null && BarcodeView.this.ColorUtilsCompanion != DecodeMode.NONE) {
                        BarcodeView.this.FlutterError.IsEnabledMessage(barcodeResult);
                        if (BarcodeView.this.ColorUtilsCompanion == DecodeMode.SINGLE) {
                            BarcodeView barcodeView = BarcodeView.this;
                            barcodeView.ColorUtilsCompanion = DecodeMode.NONE;
                            barcodeView.FlutterError = null;
                            DecoderThread decoderThread = barcodeView.IsEnabledMessageCompanion;
                            if (decoderThread != null) {
                                decoderThread.ColorUtils();
                                barcodeView.IsEnabledMessageCompanion = null;
                            }
                        }
                    }
                    return true;
                }
                if (message.what == R.id.zxing_decode_failed) {
                    return true;
                }
                if (message.what != R.id.zxing_possible_result_points) {
                    return false;
                }
                List<ResultPoint> list = (List) message.obj;
                if (BarcodeView.this.FlutterError != null && BarcodeView.this.ColorUtilsCompanion != DecodeMode.NONE) {
                    BarcodeView.this.FlutterError.ColorUtilsCompanion(list);
                }
                return true;
            }
        };
        this.ToggleMessage = anonymousClass1;
        this.ToggleMessageCompanion = new DefaultDecoderFactory();
        this.WakelockPlusApiCompanion = new Handler(anonymousClass1);
    }

    public void setDecoderFactory(DecoderFactory decoderFactory) {
        Util.IsEnabledMessage();
        this.ToggleMessageCompanion = decoderFactory;
        DecoderThread decoderThread = this.IsEnabledMessageCompanion;
        if (decoderThread != null) {
            decoderThread.ColorUtils = WakelockPlusApiCompanion();
        }
    }

    public final void ColorUtils(BarcodeCallback barcodeCallback) {
        this.ColorUtilsCompanion = DecodeMode.SINGLE;
        this.FlutterError = barcodeCallback;
        IsEnabledMessageCompanion();
    }

    void IsEnabledMessageCompanion() {
        DecoderThread decoderThread = this.IsEnabledMessageCompanion;
        if (decoderThread != null) {
            decoderThread.ColorUtils();
            this.IsEnabledMessageCompanion = null;
        }
        if (this.ColorUtilsCompanion == DecodeMode.NONE || !ToggleMessage()) {
            return;
        }
        DecoderThread decoderThread2 = new DecoderThread(this.IsEnabledMessage, WakelockPlusApiCompanion(), this.WakelockPlusApiCompanion);
        this.IsEnabledMessageCompanion = decoderThread2;
        decoderThread2.IsEnabledMessage = ColorUtilsCompanion();
        DecoderThread decoderThread3 = this.IsEnabledMessageCompanion;
        Util.IsEnabledMessage();
        HandlerThread handlerThread = new HandlerThread(DecoderThread.IsEnabledMessageCompanion);
        decoderThread3.WakelockPlusApi = handlerThread;
        handlerThread.start();
        decoderThread3.ToggleMessageCompanion = new Handler(decoderThread3.WakelockPlusApi.getLooper(), decoderThread3.ColorUtilsCompanion);
        decoderThread3.WakelockPlusApiCompanion = true;
        CameraInstance cameraInstance = decoderThread3.FlutterError;
        cameraInstance.WakelockPlusApiCompanion.post(new CameraInstance$$ExternalSyntheticLambda3(cameraInstance, decoderThread3.ToggleMessage));
    }

    @Override // com.journeyapps.barcodescanner.CameraPreview
    protected final void IsEnabledMessage() {
        super.IsEnabledMessage();
        IsEnabledMessageCompanion();
    }

    @Override // com.journeyapps.barcodescanner.CameraPreview
    public final void FlutterError() {
        DecoderThread decoderThread = this.IsEnabledMessageCompanion;
        if (decoderThread != null) {
            decoderThread.ColorUtils();
            this.IsEnabledMessageCompanion = null;
        }
        super.FlutterError();
    }

    private Decoder WakelockPlusApiCompanion() {
        if (this.ToggleMessageCompanion == null) {
            this.ToggleMessageCompanion = new DefaultDecoderFactory();
        }
        DecoderResultPointCallback decoderResultPointCallback = new DecoderResultPointCallback();
        HashMap map = new HashMap();
        map.put(DecodeHintType.NEED_RESULT_POINT_CALLBACK, decoderResultPointCallback);
        Decoder decoderColorUtils = this.ToggleMessageCompanion.ColorUtils(map);
        decoderResultPointCallback.IsEnabledMessageCompanion = decoderColorUtils;
        return decoderColorUtils;
    }
}
