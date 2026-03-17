package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.google.zxing.ResultPoint;
import com.google.zxing.client.android.R;
import com.journeyapps.barcodescanner.CameraPreview;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ViewfinderView extends View {
    protected static final int[] ColorUtilsCompanion = {0, 64, 128, 192, 255, 192, 128, 64};
    protected CameraPreview ColorUtils;
    protected Rect FlutterError;
    protected boolean IsEnabledMessage;
    protected final int IsEnabledMessageCompanion;
    protected List<ResultPoint> Messages_gKt;
    protected List<ResultPoint> ToggleMessage;
    protected final Paint ToggleMessageCompanion;
    protected int WakelockPlusApi;
    protected Bitmap WakelockPlusApiCodec;
    protected Size WakelockPlusApiCompanion;
    protected int WakelockPlusApiCompanionExternalSyntheticLambda0;
    protected final int WakelockPlusApiCompanionExternalSyntheticLambda1;
    protected final int WakelockPlusApiCompanioncodec2;

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ToggleMessageCompanion = new Paint(1);
        Resources resources = getResources();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.zxing_finder);
        this.WakelockPlusApi = typedArrayObtainStyledAttributes.getColor(R.styleable.zxing_finder_zxing_viewfinder_mask, resources.getColor(R.color.zxing_viewfinder_mask));
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = typedArrayObtainStyledAttributes.getColor(R.styleable.zxing_finder_zxing_result_view, resources.getColor(R.color.zxing_result_view));
        this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getColor(R.styleable.zxing_finder_zxing_viewfinder_laser, resources.getColor(R.color.zxing_viewfinder_laser));
        this.WakelockPlusApiCompanioncodec2 = typedArrayObtainStyledAttributes.getColor(R.styleable.zxing_finder_zxing_possible_result_points, resources.getColor(R.color.zxing_possible_result_points));
        this.IsEnabledMessage = typedArrayObtainStyledAttributes.getBoolean(R.styleable.zxing_finder_zxing_viewfinder_laser_visibility, true);
        typedArrayObtainStyledAttributes.recycle();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
        this.Messages_gKt = new ArrayList(20);
        this.ToggleMessage = new ArrayList(20);
    }

    public void setCameraPreview(CameraPreview cameraPreview) {
        this.ColorUtils = cameraPreview;
        cameraPreview.WakelockPlusApi.add(new CameraPreview.StateListener() { // from class: com.journeyapps.barcodescanner.ViewfinderView.1
            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void ColorUtilsCompanion(Exception exc) {
            }

            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void FlutterError() {
            }

            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void IsEnabledMessage() {
            }

            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void IsEnabledMessageCompanion() {
            }

            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void ColorUtilsCompanion() {
                ViewfinderView.this.ColorUtilsCompanion();
                ViewfinderView.this.invalidate();
            }
        });
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Size size;
        ColorUtilsCompanion();
        Rect rect = this.FlutterError;
        if (rect == null || (size = this.WakelockPlusApiCompanion) == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        this.ToggleMessageCompanion.setColor(this.WakelockPlusApiCodec != null ? this.WakelockPlusApiCompanionExternalSyntheticLambda1 : this.WakelockPlusApi);
        float f = width;
        canvas.drawRect(0.0f, 0.0f, f, rect.top, this.ToggleMessageCompanion);
        canvas.drawRect(0.0f, rect.top, rect.left, rect.bottom + 1, this.ToggleMessageCompanion);
        canvas.drawRect(rect.right + 1, rect.top, f, rect.bottom + 1, this.ToggleMessageCompanion);
        canvas.drawRect(0.0f, rect.bottom + 1, f, height, this.ToggleMessageCompanion);
        if (this.WakelockPlusApiCodec != null) {
            this.ToggleMessageCompanion.setAlpha(160);
            canvas.drawBitmap(this.WakelockPlusApiCodec, (Rect) null, rect, this.ToggleMessageCompanion);
            return;
        }
        if (this.IsEnabledMessage) {
            this.ToggleMessageCompanion.setColor(this.IsEnabledMessageCompanion);
            Paint paint = this.ToggleMessageCompanion;
            int[] iArr = ColorUtilsCompanion;
            paint.setAlpha(iArr[this.WakelockPlusApiCompanionExternalSyntheticLambda0]);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = (this.WakelockPlusApiCompanionExternalSyntheticLambda0 + 1) % iArr.length;
            int iHeight = (rect.height() / 2) + rect.top;
            canvas.drawRect(rect.left + 2, iHeight - 1, rect.right - 1, iHeight + 2, this.ToggleMessageCompanion);
        }
        float width2 = getWidth() / size.ColorUtilsCompanion;
        float height2 = getHeight() / size.IsEnabledMessage;
        if (!this.ToggleMessage.isEmpty()) {
            this.ToggleMessageCompanion.setAlpha(80);
            this.ToggleMessageCompanion.setColor(this.WakelockPlusApiCompanioncodec2);
            for (ResultPoint resultPoint : this.ToggleMessage) {
                canvas.drawCircle((int) (resultPoint.getX() * width2), (int) (resultPoint.getY() * height2), 3.0f, this.ToggleMessageCompanion);
            }
            this.ToggleMessage.clear();
        }
        if (!this.Messages_gKt.isEmpty()) {
            this.ToggleMessageCompanion.setAlpha(160);
            this.ToggleMessageCompanion.setColor(this.WakelockPlusApiCompanioncodec2);
            for (ResultPoint resultPoint2 : this.Messages_gKt) {
                canvas.drawCircle((int) (resultPoint2.getX() * width2), (int) (resultPoint2.getY() * height2), 6.0f, this.ToggleMessageCompanion);
            }
            List<ResultPoint> list = this.Messages_gKt;
            List<ResultPoint> list2 = this.ToggleMessage;
            this.Messages_gKt = list2;
            this.ToggleMessage = list;
            list2.clear();
        }
        postInvalidateDelayed(80L, rect.left - 6, rect.top - 6, rect.right + 6, rect.bottom + 6);
    }

    public final void IsEnabledMessage(ResultPoint resultPoint) {
        if (this.Messages_gKt.size() < 20) {
            this.Messages_gKt.add(resultPoint);
        }
    }

    protected final void ColorUtilsCompanion() {
        CameraPreview cameraPreview = this.ColorUtils;
        if (cameraPreview == null) {
            return;
        }
        Rect rect = cameraPreview.ColorUtils;
        Size size = this.ColorUtils.Messages_gKt;
        if (rect == null || size == null) {
            return;
        }
        this.FlutterError = rect;
        this.WakelockPlusApiCompanion = size;
    }

    public void setMaskColor(int i) {
        this.WakelockPlusApi = i;
    }

    public void setLaserVisibility(boolean z) {
        this.IsEnabledMessage = z;
    }
}
