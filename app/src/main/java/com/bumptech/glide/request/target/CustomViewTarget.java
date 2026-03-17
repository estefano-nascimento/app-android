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
public abstract class CustomViewTarget<T extends View, Z> implements Target<Z> {
    private static final int ColorUtilsCompanion = R.id.FlutterError;
    protected final T ColorUtils;
    boolean FlutterError;
    private boolean IsEnabledMessage;
    private View.OnAttachStateChangeListener IsEnabledMessageCompanion;
    private final SizeDeterminer WakelockPlusApiCompanion;

    @Override // com.bumptech.glide.manager.LifecycleListener
    public final void ColorUtils() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public final void FlutterError() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public final void IsEnabledMessage() {
    }

    public CustomViewTarget(T t) {
        this.ColorUtils = (T) Preconditions.IsEnabledMessage(t);
        this.WakelockPlusApiCompanion = new SizeDeterminer(t);
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void ColorUtils(SizeReadyCallback sizeReadyCallback) {
        this.WakelockPlusApiCompanion.ColorUtilsCompanion.remove(sizeReadyCallback);
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void ColorUtilsCompanion(Drawable drawable) {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.IsEnabledMessageCompanion;
        if (onAttachStateChangeListener == null || this.IsEnabledMessage) {
            return;
        }
        this.ColorUtils.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.IsEnabledMessage = true;
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void ColorUtils(Drawable drawable) {
        View.OnAttachStateChangeListener onAttachStateChangeListener;
        this.WakelockPlusApiCompanion.ColorUtils();
        if (this.FlutterError || (onAttachStateChangeListener = this.IsEnabledMessageCompanion) == null || !this.IsEnabledMessage) {
            return;
        }
        this.ColorUtils.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.IsEnabledMessage = false;
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void IsEnabledMessageCompanion(Request request) {
        this.ColorUtils.setTag(ColorUtilsCompanion, request);
    }

    @Override // com.bumptech.glide.request.target.Target
    public final Request ColorUtilsCompanion() {
        Object tag = this.ColorUtils.getTag(ColorUtilsCompanion);
        if (tag == null) {
            return null;
        }
        if (tag instanceof Request) {
            return (Request) tag;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Target for: ");
        sb.append(this.ColorUtils);
        return sb.toString();
    }

    static final class SizeDeterminer {
        static Integer ColorUtils;
        final List<SizeReadyCallback> ColorUtilsCompanion = new ArrayList();
        boolean FlutterError;
        final View IsEnabledMessage;
        SizeDeterminerLayoutListener IsEnabledMessageCompanion;

        static boolean ColorUtilsCompanion(int i, int i2) {
            return (i > 0 || i == Integer.MIN_VALUE) && (i2 > 0 || i2 == Integer.MIN_VALUE);
        }

        static boolean IsEnabledMessage(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        SizeDeterminer(View view) {
            this.IsEnabledMessage = view;
        }

        final void ColorUtils() {
            ViewTreeObserver viewTreeObserver = this.IsEnabledMessage.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.IsEnabledMessageCompanion);
            }
            this.IsEnabledMessageCompanion = null;
            this.ColorUtilsCompanion.clear();
        }

        final int FlutterError() {
            int paddingTop = this.IsEnabledMessage.getPaddingTop();
            int paddingBottom = this.IsEnabledMessage.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.IsEnabledMessage.getLayoutParams();
            return IsEnabledMessageCompanion(this.IsEnabledMessage.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop + paddingBottom);
        }

        final int IsEnabledMessage() {
            int paddingLeft = this.IsEnabledMessage.getPaddingLeft();
            int paddingRight = this.IsEnabledMessage.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.IsEnabledMessage.getLayoutParams();
            return IsEnabledMessageCompanion(this.IsEnabledMessage.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft + paddingRight);
        }

        private int IsEnabledMessageCompanion(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.FlutterError && this.IsEnabledMessage.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.IsEnabledMessage.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            Context context = this.IsEnabledMessage.getContext();
            if (ColorUtils == null) {
                Display defaultDisplay = ((WindowManager) Preconditions.IsEnabledMessage((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                ColorUtils = Integer.valueOf(Math.max(point.x, point.y));
            }
            return ColorUtils.intValue();
        }

        static final class SizeDeterminerLayoutListener implements ViewTreeObserver.OnPreDrawListener {
            private final WeakReference<SizeDeterminer> ColorUtils;

            SizeDeterminerLayoutListener(SizeDeterminer sizeDeterminer) {
                this.ColorUtils = new WeakReference<>(sizeDeterminer);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                SizeDeterminer sizeDeterminer = this.ColorUtils.get();
                if (sizeDeterminer == null || sizeDeterminer.ColorUtilsCompanion.isEmpty()) {
                    return true;
                }
                int iIsEnabledMessage = sizeDeterminer.IsEnabledMessage();
                int iFlutterError = sizeDeterminer.FlutterError();
                if (!SizeDeterminer.ColorUtilsCompanion(iIsEnabledMessage, iFlutterError)) {
                    return true;
                }
                Iterator it = new ArrayList(sizeDeterminer.ColorUtilsCompanion).iterator();
                while (it.hasNext()) {
                    ((SizeReadyCallback) it.next()).ColorUtilsCompanion(iIsEnabledMessage, iFlutterError);
                }
                sizeDeterminer.ColorUtils();
                return true;
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.request.target.CustomViewTarget$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnAttachStateChangeListener {
        final /* synthetic */ CustomViewTarget IsEnabledMessage;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Request requestColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion();
            if (requestColorUtilsCompanion == null || !requestColorUtilsCompanion.IsEnabledMessageCompanion()) {
                return;
            }
            requestColorUtilsCompanion.FlutterError();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            CustomViewTarget customViewTarget = this.IsEnabledMessage;
            Request requestColorUtilsCompanion = customViewTarget.ColorUtilsCompanion();
            if (requestColorUtilsCompanion != null) {
                customViewTarget.FlutterError = true;
                requestColorUtilsCompanion.ColorUtils();
                customViewTarget.FlutterError = false;
            }
        }
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void ColorUtilsCompanion(SizeReadyCallback sizeReadyCallback) {
        SizeDeterminer sizeDeterminer = this.WakelockPlusApiCompanion;
        int iIsEnabledMessage = sizeDeterminer.IsEnabledMessage();
        int iFlutterError = sizeDeterminer.FlutterError();
        if (SizeDeterminer.IsEnabledMessage(iIsEnabledMessage) && SizeDeterminer.IsEnabledMessage(iFlutterError)) {
            sizeReadyCallback.ColorUtilsCompanion(iIsEnabledMessage, iFlutterError);
            return;
        }
        if (!sizeDeterminer.ColorUtilsCompanion.contains(sizeReadyCallback)) {
            sizeDeterminer.ColorUtilsCompanion.add(sizeReadyCallback);
        }
        if (sizeDeterminer.IsEnabledMessageCompanion == null) {
            ViewTreeObserver viewTreeObserver = sizeDeterminer.IsEnabledMessage.getViewTreeObserver();
            SizeDeterminer.SizeDeterminerLayoutListener sizeDeterminerLayoutListener = new SizeDeterminer.SizeDeterminerLayoutListener(sizeDeterminer);
            sizeDeterminer.IsEnabledMessageCompanion = sizeDeterminerLayoutListener;
            viewTreeObserver.addOnPreDrawListener(sizeDeterminerLayoutListener);
        }
    }
}
