package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public class ContentFrameLayout extends FrameLayout {
    private TypedValue ColorUtils;
    private OnAttachListener ColorUtilsCompanion;
    private final Rect FlutterError;
    private TypedValue IsEnabledMessage;
    private TypedValue IsEnabledMessageCompanion;
    private TypedValue Messages_gKt;
    private TypedValue WakelockPlusApi;
    private TypedValue WakelockPlusApiCompanion;

    public interface OnAttachListener {
        void ColorUtils();

        void IsEnabledMessage();
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.FlutterError = new Rect();
    }

    public void setDecorPadding(int i, int i2, int i3, int i4) {
        this.FlutterError.set(i, i2, i3, i4);
        if (isLaidOut()) {
            requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f3  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public TypedValue ColorUtilsCompanion() {
        if (this.WakelockPlusApiCompanion == null) {
            this.WakelockPlusApiCompanion = new TypedValue();
        }
        return this.WakelockPlusApiCompanion;
    }

    public TypedValue WakelockPlusApiCompanion() {
        if (this.WakelockPlusApi == null) {
            this.WakelockPlusApi = new TypedValue();
        }
        return this.WakelockPlusApi;
    }

    public TypedValue ColorUtils() {
        if (this.ColorUtils == null) {
            this.ColorUtils = new TypedValue();
        }
        return this.ColorUtils;
    }

    public TypedValue FlutterError() {
        if (this.Messages_gKt == null) {
            this.Messages_gKt = new TypedValue();
        }
        return this.Messages_gKt;
    }

    public TypedValue IsEnabledMessageCompanion() {
        if (this.IsEnabledMessageCompanion == null) {
            this.IsEnabledMessageCompanion = new TypedValue();
        }
        return this.IsEnabledMessageCompanion;
    }

    public TypedValue IsEnabledMessage() {
        if (this.IsEnabledMessage == null) {
            this.IsEnabledMessage = new TypedValue();
        }
        return this.IsEnabledMessage;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        OnAttachListener onAttachListener = this.ColorUtilsCompanion;
        if (onAttachListener != null) {
            onAttachListener.ColorUtils();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        OnAttachListener onAttachListener = this.ColorUtilsCompanion;
        if (onAttachListener != null) {
            onAttachListener.IsEnabledMessage();
        }
    }

    public void setAttachListener(OnAttachListener onAttachListener) {
        this.ColorUtilsCompanion = onAttachListener;
    }
}
