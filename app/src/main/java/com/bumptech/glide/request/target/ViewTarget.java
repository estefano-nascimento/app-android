package com.bumptech.glide.request.target;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bumptech.glide.R;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.util.Preconditions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class ViewTarget<T extends View, Z> extends BaseTarget<Z> {
    private static int ColorUtils = R.id.FlutterError;
    private static boolean FlutterError;
    boolean ColorUtilsCompanion;
    protected final T IsEnabledMessage;
    private View.OnAttachStateChangeListener IsEnabledMessageCompanion;
    private final SizeDeterminer ToggleMessage;
    private boolean WakelockPlusApi;

    public ViewTarget(T t) {
        this.IsEnabledMessage = (T) Preconditions.IsEnabledMessage(t);
        this.ToggleMessage = new SizeDeterminer(t);
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public void ColorUtilsCompanion(Drawable drawable) {
        super.ColorUtilsCompanion(drawable);
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.IsEnabledMessageCompanion;
        if (onAttachStateChangeListener == null || this.WakelockPlusApi) {
            return;
        }
        this.IsEnabledMessage.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.WakelockPlusApi = true;
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void ColorUtils(SizeReadyCallback sizeReadyCallback) {
        this.ToggleMessage.IsEnabledMessage.remove(sizeReadyCallback);
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public void ColorUtils(Drawable drawable) {
        View.OnAttachStateChangeListener onAttachStateChangeListener;
        super.ColorUtils(drawable);
        this.ToggleMessage.FlutterError();
        if (this.ColorUtilsCompanion || (onAttachStateChangeListener = this.IsEnabledMessageCompanion) == null || !this.WakelockPlusApi) {
            return;
        }
        this.IsEnabledMessage.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.WakelockPlusApi = false;
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public final void IsEnabledMessageCompanion(Request request) {
        FlutterError = true;
        this.IsEnabledMessage.setTag(ColorUtils, request);
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public final Request ColorUtilsCompanion() {
        Object tag = this.IsEnabledMessage.getTag(ColorUtils);
        if (tag == null) {
            return null;
        }
        if (tag instanceof Request) {
            return (Request) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Target for: ");
        sb.append(this.IsEnabledMessage);
        return sb.toString();
    }

    static final class SizeDeterminer {
        static Integer IsEnabledMessageCompanion;
        SizeDeterminerLayoutListener ColorUtils;
        final View ColorUtilsCompanion;
        boolean FlutterError;
        final List<SizeReadyCallback> IsEnabledMessage = new ArrayList();

        static boolean IsEnabledMessageCompanion(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        static boolean IsEnabledMessageCompanion(int i, int i2) {
            return (i > 0 || i == Integer.MIN_VALUE) && (i2 > 0 || i2 == Integer.MIN_VALUE);
        }

        SizeDeterminer(View view) {
            this.ColorUtilsCompanion = view;
        }

        final void FlutterError() {
            ViewTreeObserver viewTreeObserver = this.ColorUtilsCompanion.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.ColorUtils);
            }
            this.ColorUtils = null;
            this.IsEnabledMessage.clear();
        }

        final int ColorUtils() {
            int paddingTop = this.ColorUtilsCompanion.getPaddingTop();
            int paddingBottom = this.ColorUtilsCompanion.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.ColorUtilsCompanion.getLayoutParams();
            return IsEnabledMessageCompanion(this.ColorUtilsCompanion.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop + paddingBottom);
        }

        final int IsEnabledMessageCompanion() {
            int paddingLeft = this.ColorUtilsCompanion.getPaddingLeft();
            int paddingRight = this.ColorUtilsCompanion.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.ColorUtilsCompanion.getLayoutParams();
            return IsEnabledMessageCompanion(this.ColorUtilsCompanion.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft + paddingRight);
        }

        private int IsEnabledMessageCompanion(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.FlutterError && this.ColorUtilsCompanion.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.ColorUtilsCompanion.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            Context context = this.ColorUtilsCompanion.getContext();
            if (IsEnabledMessageCompanion == null) {
                Display defaultDisplay = ((WindowManager) Preconditions.IsEnabledMessage((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                IsEnabledMessageCompanion = Integer.valueOf(Math.max(point.x, point.y));
            }
            return IsEnabledMessageCompanion.intValue();
        }

        static final class SizeDeterminerLayoutListener implements ViewTreeObserver.OnPreDrawListener {
            private final WeakReference<SizeDeterminer> ColorUtilsCompanion;

            SizeDeterminerLayoutListener(SizeDeterminer sizeDeterminer) {
                this.ColorUtilsCompanion = new WeakReference<>(sizeDeterminer);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                SizeDeterminer sizeDeterminer = this.ColorUtilsCompanion.get();
                if (sizeDeterminer == null || sizeDeterminer.IsEnabledMessage.isEmpty()) {
                    return true;
                }
                int iIsEnabledMessageCompanion = sizeDeterminer.IsEnabledMessageCompanion();
                int iColorUtils = sizeDeterminer.ColorUtils();
                if (!SizeDeterminer.IsEnabledMessageCompanion(iIsEnabledMessageCompanion, iColorUtils)) {
                    return true;
                }
                Iterator it = new ArrayList(sizeDeterminer.IsEnabledMessage).iterator();
                while (it.hasNext()) {
                    ((SizeReadyCallback) it.next()).ColorUtilsCompanion(iIsEnabledMessageCompanion, iColorUtils);
                }
                sizeDeterminer.FlutterError();
                return true;
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.request.target.ViewTarget$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnAttachStateChangeListener {
        final /* synthetic */ ViewTarget ColorUtils;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Request requestColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion();
            if (requestColorUtilsCompanion == null || !requestColorUtilsCompanion.IsEnabledMessageCompanion()) {
                return;
            }
            requestColorUtilsCompanion.FlutterError();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTarget viewTarget = this.ColorUtils;
            Request requestColorUtilsCompanion = viewTarget.ColorUtilsCompanion();
            if (requestColorUtilsCompanion != null) {
                viewTarget.ColorUtilsCompanion = true;
                requestColorUtilsCompanion.ColorUtils();
                viewTarget.ColorUtilsCompanion = false;
            }
        }
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void ColorUtilsCompanion(SizeReadyCallback sizeReadyCallback) {
        SizeDeterminer sizeDeterminer = this.ToggleMessage;
        int iIsEnabledMessageCompanion = sizeDeterminer.IsEnabledMessageCompanion();
        int iColorUtils = sizeDeterminer.ColorUtils();
        if (SizeDeterminer.IsEnabledMessageCompanion(iIsEnabledMessageCompanion) && SizeDeterminer.IsEnabledMessageCompanion(iColorUtils)) {
            sizeReadyCallback.ColorUtilsCompanion(iIsEnabledMessageCompanion, iColorUtils);
            return;
        }
        if (!sizeDeterminer.IsEnabledMessage.contains(sizeReadyCallback)) {
            sizeDeterminer.IsEnabledMessage.add(sizeReadyCallback);
        }
        if (sizeDeterminer.ColorUtils == null) {
            ViewTreeObserver viewTreeObserver = sizeDeterminer.ColorUtilsCompanion.getViewTreeObserver();
            SizeDeterminer.SizeDeterminerLayoutListener sizeDeterminerLayoutListener = new SizeDeterminer.SizeDeterminerLayoutListener(sizeDeterminer);
            sizeDeterminer.ColorUtils = sizeDeterminerLayoutListener;
            viewTreeObserver.addOnPreDrawListener(sizeDeterminerLayoutListener);
        }
    }

    public final T ToggleMessageCompanion() {
        return this.IsEnabledMessage;
    }
}
