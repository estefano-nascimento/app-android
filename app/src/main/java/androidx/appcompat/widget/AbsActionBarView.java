package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListener;

/* JADX INFO: loaded from: classes2.dex */
abstract class AbsActionBarView extends ViewGroup {
    protected final VisibilityAnimListener ColorUtils;
    protected ActionMenuPresenter ColorUtilsCompanion;
    protected ActionMenuView FlutterError;
    protected int IsEnabledMessage;
    protected final Context IsEnabledMessageCompanion;
    protected ViewPropertyAnimatorCompat Messages_gKt;
    private boolean ToggleMessage;
    private boolean WakelockPlusApi;

    AbsActionBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ColorUtils = new VisibilityAnimListener();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.ColorUtilsCompanion, typedValue, true) || typedValue.resourceId == 0) {
            this.IsEnabledMessageCompanion = context;
        } else {
            this.IsEnabledMessageCompanion = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, R.styleable.ColorUtils, R.attr.ColorUtils, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.ArtificialStackFrames, 0));
        typedArrayObtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.ColorUtilsCompanion;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.IsEnabledMessage();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.ToggleMessage = false;
        }
        if (!this.ToggleMessage) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.ToggleMessage = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.ToggleMessage = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.WakelockPlusApi = false;
        }
        if (!this.WakelockPlusApi) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.WakelockPlusApi = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.WakelockPlusApi = false;
        }
        return true;
    }

    public void setContentHeight(int i) {
        this.IsEnabledMessage = i;
        requestLayout();
    }

    public ViewPropertyAnimatorCompat ColorUtilsCompanion(int i, long j) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.Messages_gKt;
        if (viewPropertyAnimatorCompat != null) {
            viewPropertyAnimatorCompat.ColorUtilsCompanion();
        }
        if (i == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompatColorUtilsCompanion = ViewCompat.ColorUtilsCompanion(this).ColorUtilsCompanion(1.0f);
            viewPropertyAnimatorCompatColorUtilsCompanion.ColorUtils(j);
            viewPropertyAnimatorCompatColorUtilsCompanion.IsEnabledMessageCompanion(this.ColorUtils.ColorUtils(viewPropertyAnimatorCompatColorUtilsCompanion, i));
            return viewPropertyAnimatorCompatColorUtilsCompanion;
        }
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatColorUtilsCompanion2 = ViewCompat.ColorUtilsCompanion(this).ColorUtilsCompanion(0.0f);
        viewPropertyAnimatorCompatColorUtilsCompanion2.ColorUtils(j);
        viewPropertyAnimatorCompatColorUtilsCompanion2.IsEnabledMessageCompanion(this.ColorUtils.ColorUtils(viewPropertyAnimatorCompatColorUtilsCompanion2, i));
        return viewPropertyAnimatorCompatColorUtilsCompanion2;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.Messages_gKt;
            if (viewPropertyAnimatorCompat != null) {
                viewPropertyAnimatorCompat.ColorUtilsCompanion();
            }
            super.setVisibility(i);
        }
    }

    public boolean ColorUtilsCompanion() {
        ActionMenuPresenter actionMenuPresenter = this.ColorUtilsCompanion;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.ColorUtilsCompanion();
        }
        return false;
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.AbsActionBarView$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ AbsActionBarView ColorUtils;

        @Override // java.lang.Runnable
        public void run() {
            this.ColorUtils.ColorUtilsCompanion();
        }
    }

    protected static int IsEnabledMessage(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = i2 + ((i3 - measuredHeight) / 2);
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    protected class VisibilityAnimListener implements ViewPropertyAnimatorListener {
        int ColorUtilsCompanion;
        private boolean FlutterError = false;

        protected VisibilityAnimListener() {
        }

        public final VisibilityAnimListener ColorUtils(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat, int i) {
            AbsActionBarView.this.Messages_gKt = viewPropertyAnimatorCompat;
            this.ColorUtilsCompanion = i;
            return this;
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        public void ColorUtils(View view) {
            AbsActionBarView.super.setVisibility(0);
            this.FlutterError = false;
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        public void ColorUtilsCompanion(View view) {
            if (this.FlutterError) {
                return;
            }
            AbsActionBarView.this.Messages_gKt = null;
            AbsActionBarView.super.setVisibility(this.ColorUtilsCompanion);
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        public void FlutterError(View view) {
            this.FlutterError = true;
        }
    }
}
