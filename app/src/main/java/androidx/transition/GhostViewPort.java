package androidx.transition;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes6.dex */
class GhostViewPort extends ViewGroup implements GhostView {
    View ColorUtils;
    int ColorUtilsCompanion;
    ViewGroup FlutterError;
    final View IsEnabledMessage;
    private Matrix IsEnabledMessageCompanion;
    private final ViewTreeObserver.OnPreDrawListener WakelockPlusApiCompanion;

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    private GhostViewPort(View view) {
        super(view.getContext());
        this.WakelockPlusApiCompanion = new ViewTreeObserver.OnPreDrawListener() { // from class: androidx.transition.GhostViewPort.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                ViewCompat.IPostMessageServiceStubProxy(GhostViewPort.this);
                if (GhostViewPort.this.FlutterError == null || GhostViewPort.this.ColorUtils == null) {
                    return true;
                }
                GhostViewPort.this.FlutterError.endViewTransition(GhostViewPort.this.ColorUtils);
                ViewCompat.IPostMessageServiceStubProxy(GhostViewPort.this.FlutterError);
                GhostViewPort.this.FlutterError = null;
                GhostViewPort.this.ColorUtils = null;
                return true;
            }
        };
        this.IsEnabledMessage = view;
        setWillNotDraw(false);
        setClipChildren(false);
        setLayerType(2, null);
    }

    @Override // android.view.View, androidx.transition.GhostView
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (((GhostViewPort) this.IsEnabledMessage.getTag(R.id.IsEnabledMessage)) == this) {
            ViewUtils.FlutterError(this.IsEnabledMessage, i == 0 ? 4 : 0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.IsEnabledMessage.setTag(R.id.IsEnabledMessage, this);
        this.IsEnabledMessage.getViewTreeObserver().addOnPreDrawListener(this.WakelockPlusApiCompanion);
        ViewUtils.FlutterError(this.IsEnabledMessage, 4);
        if (this.IsEnabledMessage.getParent() != null) {
            ((View) this.IsEnabledMessage.getParent()).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.IsEnabledMessage.getViewTreeObserver().removeOnPreDrawListener(this.WakelockPlusApiCompanion);
        ViewUtils.FlutterError(this.IsEnabledMessage, 0);
        this.IsEnabledMessage.setTag(R.id.IsEnabledMessage, null);
        if (this.IsEnabledMessage.getParent() != null) {
            ((View) this.IsEnabledMessage.getParent()).invalidate();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        CanvasUtils.IsEnabledMessageCompanion(canvas, true);
        canvas.setMatrix(this.IsEnabledMessageCompanion);
        ViewUtils.FlutterError(this.IsEnabledMessage, 0);
        this.IsEnabledMessage.invalidate();
        ViewUtils.FlutterError(this.IsEnabledMessage, 4);
        drawChild(canvas, this.IsEnabledMessage, getDrawingTime());
        CanvasUtils.IsEnabledMessageCompanion(canvas, false);
    }

    private static void ColorUtils(View view, View view2) {
        ViewUtils.IsEnabledMessageCompanion(view2, view2.getLeft(), view2.getTop(), view2.getLeft() + view.getWidth(), view2.getTop() + view.getHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0114, code lost:
    
        r15 = r6 - 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static androidx.transition.GhostViewPort IsEnabledMessageCompanion(android.view.View r13, android.view.ViewGroup r14, android.graphics.Matrix r15) {
        /*
            Method dump skipped, instruction units count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.GhostViewPort.IsEnabledMessageCompanion(android.view.View, android.view.ViewGroup, android.graphics.Matrix):androidx.transition.GhostViewPort");
    }

    static void ColorUtilsCompanion(View view) {
        GhostViewPort ghostViewPort = (GhostViewPort) view.getTag(R.id.IsEnabledMessage);
        if (ghostViewPort != null) {
            int i = ghostViewPort.ColorUtilsCompanion - 1;
            ghostViewPort.ColorUtilsCompanion = i;
            if (i <= 0) {
                ((GhostViewHolder) ghostViewPort.getParent()).removeView(ghostViewPort);
            }
        }
    }

    @Override // androidx.transition.GhostView
    public final void FlutterError(ViewGroup viewGroup, View view) {
        this.FlutterError = viewGroup;
        this.ColorUtils = view;
    }
}
