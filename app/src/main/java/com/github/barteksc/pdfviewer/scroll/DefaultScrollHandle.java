package com.github.barteksc.pdfviewer.scroll;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.github.barteksc.pdfviewer.PDFView;
import com.github.barteksc.pdfviewer.R;
import com.github.barteksc.pdfviewer.util.Util;

/* JADX INFO: loaded from: classes9.dex */
public class DefaultScrollHandle extends RelativeLayout implements ScrollHandle {
    protected TextView ColorUtils;
    private Handler ColorUtilsCompanion;
    private Runnable FlutterError;
    protected Context IsEnabledMessage;
    private float IsEnabledMessageCompanion;
    private boolean Messages_gKt;
    private PDFView ToggleMessageCompanion;
    private float WakelockPlusApi;

    public DefaultScrollHandle(Context context) {
        this(context, (byte) 0);
    }

    private DefaultScrollHandle(Context context, byte b) {
        super(context);
        this.WakelockPlusApi = 0.0f;
        this.ColorUtilsCompanion = new Handler();
        this.FlutterError = new Runnable() { // from class: com.github.barteksc.pdfviewer.scroll.DefaultScrollHandle.1
            @Override // java.lang.Runnable
            public void run() {
                DefaultScrollHandle.this.setVisibility(4);
            }
        };
        this.IsEnabledMessage = context;
        this.Messages_gKt = false;
        this.ColorUtils = new TextView(context);
        setVisibility(4);
        setTextColor(-16777216);
        setTextSize(16);
    }

    @Override // com.github.barteksc.pdfviewer.scroll.ScrollHandle
    public void setupLayout(PDFView pDFView) {
        Drawable drawable;
        int i;
        int i2 = 65;
        int i3 = 40;
        if (!pDFView.isSwipeVertical()) {
            if (this.Messages_gKt) {
                drawable = ContextCompat.getDrawable(this.IsEnabledMessage, R.drawable.default_scroll_handle_top);
                i = 10;
            } else {
                drawable = ContextCompat.getDrawable(this.IsEnabledMessage, R.drawable.default_scroll_handle_bottom);
                i = 12;
            }
            i3 = 65;
            i2 = 40;
        } else if (this.Messages_gKt) {
            drawable = ContextCompat.getDrawable(this.IsEnabledMessage, R.drawable.default_scroll_handle_left);
            i = 9;
        } else {
            drawable = ContextCompat.getDrawable(this.IsEnabledMessage, R.drawable.default_scroll_handle_right);
            i = 11;
        }
        setBackground(drawable);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(Util.FlutterError(this.IsEnabledMessage, i2), Util.FlutterError(this.IsEnabledMessage, i3));
        layoutParams.setMargins(0, 0, 0, 0);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13, -1);
        addView(this.ColorUtils, layoutParams2);
        layoutParams.addRule(i);
        pDFView.addView(this, layoutParams);
        this.ToggleMessageCompanion = pDFView;
    }

    @Override // com.github.barteksc.pdfviewer.scroll.ScrollHandle
    public final void ColorUtils() {
        this.ToggleMessageCompanion.removeView(this);
    }

    private void ColorUtils(float f) {
        int width;
        float x2;
        float width2;
        int width3;
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            return;
        }
        if (this.ToggleMessageCompanion.isSwipeVertical()) {
            width = this.ToggleMessageCompanion.getHeight();
        } else {
            width = this.ToggleMessageCompanion.getWidth();
        }
        float f2 = width;
        float fFlutterError = f - this.WakelockPlusApi;
        if (fFlutterError < 0.0f) {
            fFlutterError = 0.0f;
        } else if (fFlutterError > f2 - Util.FlutterError(this.IsEnabledMessage, 40)) {
            fFlutterError = f2 - Util.FlutterError(this.IsEnabledMessage, 40);
        }
        if (this.ToggleMessageCompanion.isSwipeVertical()) {
            setY(fFlutterError);
        } else {
            setX(fFlutterError);
        }
        if (this.ToggleMessageCompanion.isSwipeVertical()) {
            x2 = getY();
            width2 = getHeight();
            width3 = this.ToggleMessageCompanion.getHeight();
        } else {
            x2 = getX();
            width2 = getWidth();
            width3 = this.ToggleMessageCompanion.getWidth();
        }
        this.WakelockPlusApi = ((x2 + this.WakelockPlusApi) / width3) * width2;
        invalidate();
    }

    @Override // com.github.barteksc.pdfviewer.scroll.ScrollHandle
    public final void FlutterError() {
        this.ColorUtilsCompanion.postDelayed(this.FlutterError, 1000L);
    }

    @Override // com.github.barteksc.pdfviewer.scroll.ScrollHandle
    public void setPageNum(int i) {
        String strValueOf = String.valueOf(i);
        if (this.ColorUtils.getText().equals(strValueOf)) {
            return;
        }
        this.ColorUtils.setText(strValueOf);
    }

    @Override // com.github.barteksc.pdfviewer.scroll.ScrollHandle
    public final boolean IsEnabledMessageCompanion() {
        return getVisibility() == 0;
    }

    @Override // com.github.barteksc.pdfviewer.scroll.ScrollHandle
    public final void IsEnabledMessage() {
        setVisibility(0);
    }

    @Override // com.github.barteksc.pdfviewer.scroll.ScrollHandle
    public final void ColorUtilsCompanion() {
        setVisibility(4);
    }

    public void setTextColor(int i) {
        this.ColorUtils.setTextColor(i);
    }

    public void setTextSize(int i) {
        this.ColorUtils.setTextSize(1, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            com.github.barteksc.pdfviewer.PDFView r0 = r4.ToggleMessageCompanion
            if (r0 == 0) goto La5
            int r0 = r0.getPageCount()
            if (r0 <= 0) goto La5
            com.github.barteksc.pdfviewer.PDFView r0 = r4.ToggleMessageCompanion
            boolean r0 = r0.documentFitsView()
            if (r0 != 0) goto La5
            int r0 = r5.getAction()
            r1 = 1
            if (r0 == 0) goto L3b
            if (r0 == r1) goto L2c
            r2 = 2
            if (r0 == r2) goto L66
            r2 = 3
            if (r0 == r2) goto L2c
            r2 = 5
            if (r0 == r2) goto L3b
            r2 = 6
            if (r0 == r2) goto L2c
            boolean r5 = super.onTouchEvent(r5)
            return r5
        L2c:
            android.os.Handler r5 = r4.ColorUtilsCompanion
            java.lang.Runnable r0 = r4.FlutterError
            r2 = 1000(0x3e8, double:4.94E-321)
            r5.postDelayed(r0, r2)
            com.github.barteksc.pdfviewer.PDFView r5 = r4.ToggleMessageCompanion
            r5.performPageSnap()
            return r1
        L3b:
            com.github.barteksc.pdfviewer.PDFView r0 = r4.ToggleMessageCompanion
            r0.stopFling()
            android.os.Handler r0 = r4.ColorUtilsCompanion
            java.lang.Runnable r2 = r4.FlutterError
            r0.removeCallbacks(r2)
            com.github.barteksc.pdfviewer.PDFView r0 = r4.ToggleMessageCompanion
            boolean r0 = r0.isSwipeVertical()
            if (r0 == 0) goto L5b
            float r0 = r5.getRawY()
            float r2 = r4.getY()
            float r0 = r0 - r2
            r4.IsEnabledMessageCompanion = r0
            goto L66
        L5b:
            float r0 = r5.getRawX()
            float r2 = r4.getX()
            float r0 = r0 - r2
            r4.IsEnabledMessageCompanion = r0
        L66:
            com.github.barteksc.pdfviewer.PDFView r0 = r4.ToggleMessageCompanion
            boolean r0 = r0.isSwipeVertical()
            r2 = 0
            if (r0 == 0) goto L8a
            float r5 = r5.getRawY()
            float r0 = r4.IsEnabledMessageCompanion
            float r5 = r5 - r0
            float r0 = r4.WakelockPlusApi
            float r5 = r5 + r0
            r4.ColorUtils(r5)
            com.github.barteksc.pdfviewer.PDFView r5 = r4.ToggleMessageCompanion
            float r0 = r4.WakelockPlusApi
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r0 = r0 / r3
            r5.setPositionOffset(r0, r2)
            goto La4
        L8a:
            float r5 = r5.getRawX()
            float r0 = r4.IsEnabledMessageCompanion
            float r5 = r5 - r0
            float r0 = r4.WakelockPlusApi
            float r5 = r5 + r0
            r4.ColorUtils(r5)
            com.github.barteksc.pdfviewer.PDFView r5 = r4.ToggleMessageCompanion
            float r0 = r4.WakelockPlusApi
            int r3 = r4.getWidth()
            float r3 = (float) r3
            float r0 = r0 / r3
            r5.setPositionOffset(r0, r2)
        La4:
            return r1
        La5:
            boolean r5 = super.onTouchEvent(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.barteksc.pdfviewer.scroll.DefaultScrollHandle.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // com.github.barteksc.pdfviewer.scroll.ScrollHandle
    public void setScroll(float f) {
        if (getVisibility() == 0) {
            this.ColorUtilsCompanion.removeCallbacks(this.FlutterError);
        } else {
            setVisibility(0);
        }
        PDFView pDFView = this.ToggleMessageCompanion;
        if (pDFView != null) {
            ColorUtils((pDFView.isSwipeVertical() ? this.ToggleMessageCompanion.getHeight() : this.ToggleMessageCompanion.getWidth()) * f);
        }
    }
}
