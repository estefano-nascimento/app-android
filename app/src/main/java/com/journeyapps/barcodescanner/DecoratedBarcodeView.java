package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.zxing.ResultPoint;
import com.google.zxing.client.android.R;
import com.journeyapps.barcodescanner.camera.CameraSettings;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DecoratedBarcodeView extends FrameLayout {
    private TextView ColorUtils;
    public BarcodeView ColorUtilsCompanion;
    private ViewfinderView FlutterError;
    private TorchListener IsEnabledMessageCompanion;

    /* JADX INFO: loaded from: classes10.dex */
    public interface TorchListener {
    }

    public class WrappedCallback implements BarcodeCallback {
        private BarcodeCallback IsEnabledMessage;

        public WrappedCallback(BarcodeCallback barcodeCallback) {
            this.IsEnabledMessage = barcodeCallback;
        }

        @Override // com.journeyapps.barcodescanner.BarcodeCallback
        public final void IsEnabledMessage(BarcodeResult barcodeResult) {
            this.IsEnabledMessage.IsEnabledMessage(barcodeResult);
        }

        @Override // com.journeyapps.barcodescanner.BarcodeCallback
        public final void ColorUtilsCompanion(List<ResultPoint> list) {
            Iterator<ResultPoint> it = list.iterator();
            while (it.hasNext()) {
                DecoratedBarcodeView.this.FlutterError.IsEnabledMessage(it.next());
            }
            this.IsEnabledMessage.ColorUtilsCompanion(list);
        }
    }

    public DecoratedBarcodeView(Context context) {
        super(context);
        FlutterError(null);
    }

    public DecoratedBarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        FlutterError(attributeSet);
    }

    public DecoratedBarcodeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        FlutterError(attributeSet);
    }

    private void FlutterError(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.zxing_view);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.zxing_view_zxing_scanner_layout, R.layout.zxing_barcode_scanner);
        typedArrayObtainStyledAttributes.recycle();
        inflate(getContext(), resourceId, this);
        BarcodeView barcodeView = (BarcodeView) findViewById(R.id.zxing_barcode_surface);
        this.ColorUtilsCompanion = barcodeView;
        if (barcodeView == null) {
            throw new IllegalArgumentException("There is no a com.journeyapps.barcodescanner.BarcodeView on provided layout with the id \"zxing_barcode_surface\".");
        }
        barcodeView.ColorUtils(attributeSet);
        ViewfinderView viewfinderView = (ViewfinderView) findViewById(R.id.zxing_viewfinder_view);
        this.FlutterError = viewfinderView;
        if (viewfinderView == null) {
            throw new IllegalArgumentException("There is no a com.journeyapps.barcodescanner.ViewfinderView on provided layout with the id \"zxing_viewfinder_view\".");
        }
        viewfinderView.setCameraPreview(this.ColorUtilsCompanion);
        this.ColorUtils = (TextView) findViewById(R.id.zxing_status_view);
    }

    public void setCameraSettings(CameraSettings cameraSettings) {
        this.ColorUtilsCompanion.setCameraSettings(cameraSettings);
    }

    public void setDecoderFactory(DecoderFactory decoderFactory) {
        this.ColorUtilsCompanion.setDecoderFactory(decoderFactory);
    }

    public void setStatusText(String str) {
        TextView textView = this.ColorUtils;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setTorchOn() {
        this.ColorUtilsCompanion.setTorch(true);
    }

    public void setTorchOff() {
        this.ColorUtilsCompanion.setTorch(false);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 24) {
            setTorchOn();
            return true;
        }
        if (i == 25) {
            setTorchOff();
            return true;
        }
        if (i == 27 || i == 80) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setTorchListener(TorchListener torchListener) {
        this.IsEnabledMessageCompanion = torchListener;
    }
}
