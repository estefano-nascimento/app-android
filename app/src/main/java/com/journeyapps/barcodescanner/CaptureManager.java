package com.journeyapps.barcodescanner;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Handler;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import br.com.xpinc.financecomponenents.success.model.ListViewHelper;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.client.android.BeepManager;
import com.google.zxing.client.android.InactivityTimer;
import com.google.zxing.client.android.Intents;
import com.google.zxing.client.android.R;
import com.journeyapps.barcodescanner.CameraPreview;
import com.journeyapps.barcodescanner.camera.CameraInstance;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class CaptureManager {
    private static int ColorUtils = 250;
    private static final String FlutterError = "CaptureManager";
    private InactivityTimer ArtificialStackFrames;
    public DecoratedBarcodeView ColorUtilsCompanion;
    private final CameraPreview.StateListener ICustomTabsCallback;
    Activity IsEnabledMessage;
    private boolean Messages_gKt;
    private BeepManager WakelockPlusApi;
    private Handler WakelockPlusApiCompanionExternalSyntheticLambda1;
    public int ToggleMessageCompanion = -1;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
    public boolean WakelockPlusApiCompanion = true;
    public String ToggleMessage = "";
    private boolean WakelockPlusApiCompanioncodec2 = false;
    private boolean WakelockPlusApiCodec = false;
    public BarcodeCallback IsEnabledMessageCompanion = new AnonymousClass1();

    static /* synthetic */ void WakelockPlusApiCompanion(CaptureManager captureManager) {
        captureManager.IsEnabledMessage.finish();
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.CaptureManager$1 */
    class AnonymousClass1 implements BarcodeCallback {
        @Override // com.journeyapps.barcodescanner.BarcodeCallback
        public final void ColorUtilsCompanion(List<ResultPoint> list) {
        }

        AnonymousClass1() {
        }

        @Override // com.journeyapps.barcodescanner.BarcodeCallback
        public final void IsEnabledMessage(final BarcodeResult barcodeResult) {
            CaptureManager.this.ColorUtilsCompanion.ColorUtilsCompanion.FlutterError();
            CaptureManager.this.WakelockPlusApi.playBeepSoundAndVibrate();
            CaptureManager.this.WakelockPlusApiCompanionExternalSyntheticLambda1.post(new Runnable() { // from class: com.journeyapps.barcodescanner.CaptureManager$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.ColorUtilsCompanion.ColorUtilsCompanion(barcodeResult);
                }
            });
        }

        final /* synthetic */ void ColorUtilsCompanion(BarcodeResult barcodeResult) {
            CaptureManager.this.ColorUtilsCompanion(barcodeResult);
        }
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.CaptureManager$2 */
    class AnonymousClass2 implements CameraPreview.StateListener {
        @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
        public final void ColorUtilsCompanion() {
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
        public final void FlutterError() {
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
        public final void IsEnabledMessageCompanion() {
        }

        AnonymousClass2() {
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
        public final void ColorUtilsCompanion(Exception exc) {
            CaptureManager captureManager = CaptureManager.this;
            captureManager.IsEnabledMessageCompanion(captureManager.IsEnabledMessage.getString(R.string.zxing_msg_camera_framework_bug));
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
        public final void IsEnabledMessage() {
            if (CaptureManager.this.WakelockPlusApiCodec) {
                String unused = CaptureManager.FlutterError;
                CaptureManager.WakelockPlusApiCompanion(CaptureManager.this);
            }
        }
    }

    public CaptureManager(Activity activity, DecoratedBarcodeView decoratedBarcodeView) {
        AnonymousClass2 anonymousClass2 = new CameraPreview.StateListener() { // from class: com.journeyapps.barcodescanner.CaptureManager.2
            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void ColorUtilsCompanion() {
            }

            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void FlutterError() {
            }

            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void IsEnabledMessageCompanion() {
            }

            AnonymousClass2() {
            }

            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void ColorUtilsCompanion(Exception exc) {
                CaptureManager captureManager = CaptureManager.this;
                captureManager.IsEnabledMessageCompanion(captureManager.IsEnabledMessage.getString(R.string.zxing_msg_camera_framework_bug));
            }

            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void IsEnabledMessage() {
                if (CaptureManager.this.WakelockPlusApiCodec) {
                    String unused = CaptureManager.FlutterError;
                    CaptureManager.WakelockPlusApiCompanion(CaptureManager.this);
                }
            }
        };
        this.ICustomTabsCallback = anonymousClass2;
        this.Messages_gKt = false;
        this.IsEnabledMessage = activity;
        this.ColorUtilsCompanion = decoratedBarcodeView;
        ((BarcodeView) decoratedBarcodeView.findViewById(R.id.zxing_barcode_surface)).WakelockPlusApi.add(anonymousClass2);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new Handler();
        this.ArtificialStackFrames = new InactivityTimer(activity, new Runnable() { // from class: com.journeyapps.barcodescanner.CaptureManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.IsEnabledMessageCompanion.IsEnabledMessage.finish();
            }
        });
        this.WakelockPlusApi = new BeepManager(activity);
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(android.content.Intent r9, android.os.Bundle r10) {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.journeyapps.barcodescanner.CaptureManager.IsEnabledMessageCompanion(android.content.Intent, android.os.Bundle):void");
    }

    public void onResume() {
        if (ContextCompat.checkSelfPermission(this.IsEnabledMessage, "android.permission.CAMERA") != 0) {
            if (!this.Messages_gKt) {
                ActivityCompat.FlutterError(this.IsEnabledMessage, new String[]{"android.permission.CAMERA"}, ColorUtils);
                this.Messages_gKt = true;
            }
        } else {
            this.ColorUtilsCompanion.ColorUtilsCompanion.WakelockPlusApi();
        }
        this.ArtificialStackFrames.start();
    }

    public final void FlutterError(int i, int[] iArr) {
        if (i == ColorUtils) {
            if (iArr.length > 0 && iArr[0] == 0) {
                this.ColorUtilsCompanion.ColorUtilsCompanion.WakelockPlusApi();
                return;
            }
            Intent intent = new Intent(Intents.Scan.ACTION);
            intent.putExtra(Intents.Scan.MISSING_CAMERA_PERMISSION, true);
            this.IsEnabledMessage.setResult(0, intent);
            if (this.WakelockPlusApiCompanion) {
                IsEnabledMessageCompanion(this.ToggleMessage);
            } else {
                FlutterError();
            }
        }
    }

    public void onPause() {
        this.ArtificialStackFrames.cancel();
        BarcodeView barcodeView = this.ColorUtilsCompanion.ColorUtilsCompanion;
        CameraInstance cameraInstance = barcodeView.IsEnabledMessage;
        barcodeView.FlutterError();
        long jNanoTime = System.nanoTime();
        while (cameraInstance != null && !cameraInstance.ColorUtils && System.nanoTime() - jNanoTime <= 2000000000) {
            try {
                Thread.sleep(1L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    public void onDestroy() {
        this.WakelockPlusApiCompanioncodec2 = true;
        this.ArtificialStackFrames.cancel();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.removeCallbacksAndMessages(null);
    }

    private String IsEnabledMessageCompanion(BarcodeResult barcodeResult) {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            Bitmap bitmapIsEnabledMessageCompanion = barcodeResult.IsEnabledMessageCompanion();
            try {
                File fileCreateTempFile = File.createTempFile("barcodeimage", ListViewHelper.IMAGE_TYPE, this.IsEnabledMessage.getCacheDir());
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                bitmapIsEnabledMessageCompanion.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                fileOutputStream.close();
                return fileCreateTempFile.getAbsolutePath();
            } catch (IOException unused) {
            }
        }
        return null;
    }

    protected void ColorUtilsCompanion(BarcodeResult barcodeResult) {
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(barcodeResult);
        Intent intent = new Intent(Intents.Scan.ACTION);
        intent.addFlags(524288);
        intent.putExtra(Intents.Scan.RESULT, barcodeResult.toString());
        intent.putExtra(Intents.Scan.RESULT_FORMAT, barcodeResult.IsEnabledMessage().toString());
        byte[] bArrFlutterError = barcodeResult.FlutterError();
        if (bArrFlutterError != null && bArrFlutterError.length > 0) {
            intent.putExtra(Intents.Scan.RESULT_BYTES, bArrFlutterError);
        }
        Map<ResultMetadataType, Object> mapColorUtilsCompanion = barcodeResult.ColorUtilsCompanion();
        if (mapColorUtilsCompanion != null) {
            if (mapColorUtilsCompanion.containsKey(ResultMetadataType.UPC_EAN_EXTENSION)) {
                intent.putExtra(Intents.Scan.RESULT_UPC_EAN_EXTENSION, mapColorUtilsCompanion.get(ResultMetadataType.UPC_EAN_EXTENSION).toString());
            }
            Number number = (Number) mapColorUtilsCompanion.get(ResultMetadataType.ORIENTATION);
            if (number != null) {
                intent.putExtra(Intents.Scan.RESULT_ORIENTATION, number.intValue());
            }
            String str = (String) mapColorUtilsCompanion.get(ResultMetadataType.ERROR_CORRECTION_LEVEL);
            if (str != null) {
                intent.putExtra(Intents.Scan.RESULT_ERROR_CORRECTION_LEVEL, str);
            }
            Iterable<byte[]> iterable = (Iterable) mapColorUtilsCompanion.get(ResultMetadataType.BYTE_SEGMENTS);
            if (iterable != null) {
                int i = 0;
                for (byte[] bArr : iterable) {
                    StringBuilder sb = new StringBuilder(Intents.Scan.RESULT_BYTE_SEGMENTS_PREFIX);
                    sb.append(i);
                    intent.putExtra(sb.toString(), bArr);
                    i++;
                }
            }
        }
        if (strIsEnabledMessageCompanion != null) {
            intent.putExtra(Intents.Scan.RESULT_BARCODE_IMAGE_PATH, strIsEnabledMessageCompanion);
        }
        this.IsEnabledMessage.setResult(-1, intent);
        FlutterError();
    }

    protected final void IsEnabledMessageCompanion(String str) {
        if (this.IsEnabledMessage.isFinishing() || this.WakelockPlusApiCompanioncodec2 || this.WakelockPlusApiCodec) {
            return;
        }
        if (str.isEmpty()) {
            str = this.IsEnabledMessage.getString(R.string.zxing_msg_camera_framework_bug);
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.IsEnabledMessage);
        builder.setTitle(this.IsEnabledMessage.getString(R.string.zxing_app_name));
        builder.setMessage(str);
        builder.setPositiveButton(R.string.zxing_button_ok, new DialogInterface.OnClickListener() { // from class: com.journeyapps.barcodescanner.CaptureManager$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.IsEnabledMessage.IsEnabledMessage.finish();
            }
        });
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.journeyapps.barcodescanner.CaptureManager$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.ColorUtils.IsEnabledMessage.finish();
            }
        });
        builder.show();
    }

    void FlutterError() {
        CameraInstance cameraInstance = ((BarcodeView) this.ColorUtilsCompanion.findViewById(R.id.zxing_barcode_surface)).IsEnabledMessage;
        if (cameraInstance != null && !cameraInstance.ColorUtils) {
            this.WakelockPlusApiCodec = true;
        } else {
            this.IsEnabledMessage.finish();
        }
        this.ColorUtilsCompanion.ColorUtilsCompanion.FlutterError();
        this.ArtificialStackFrames.cancel();
    }
}
