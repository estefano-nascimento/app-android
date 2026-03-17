package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes2.dex */
public class ActionBarContainer extends FrameLayout {
    boolean ColorUtils;
    boolean ColorUtilsCompanion;
    Drawable FlutterError;
    Drawable IsEnabledMessage;
    Drawable IsEnabledMessageCompanion;
    private boolean Messages_gKt;
    View ToggleMessage;
    private View ToggleMessageCompanion;
    private int WakelockPlusApi;
    private View WakelockPlusApiCompanion;

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new ActionBarBackgroundDrawable(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ColorUtils);
        this.FlutterError = typedArrayObtainStyledAttributes.getDrawable(R.styleable.IsEnabledMessage);
        this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getDrawable(R.styleable.ToggleMessageCompanion);
        this.WakelockPlusApi = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ArtificialStackFrames, -1);
        boolean z = true;
        if (getId() == R.id.ITrustedWebActivityCallbackDefault) {
            this.ColorUtils = true;
            this.IsEnabledMessage = typedArrayObtainStyledAttributes.getDrawable(R.styleable.ColorUtilsCompanion);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.ColorUtils ? this.FlutterError != null || this.IsEnabledMessageCompanion != null : this.IsEnabledMessage != null) {
            z = false;
        }
        setWillNotDraw(z);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.ToggleMessageCompanion = findViewById(R.id.ColorUtils);
        this.WakelockPlusApiCompanion = findViewById(R.id.ToggleMessageCompanion);
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.FlutterError;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.FlutterError);
        }
        this.FlutterError = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.ToggleMessageCompanion;
            if (view != null) {
                this.FlutterError.setBounds(view.getLeft(), this.ToggleMessageCompanion.getTop(), this.ToggleMessageCompanion.getRight(), this.ToggleMessageCompanion.getBottom());
            }
        }
        setWillNotDraw(!this.ColorUtils ? !(this.FlutterError == null && this.IsEnabledMessageCompanion == null) : this.IsEnabledMessage != null);
        invalidate();
        Api21Impl.IsEnabledMessageCompanion(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.IsEnabledMessageCompanion;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.IsEnabledMessageCompanion);
        }
        this.IsEnabledMessageCompanion = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.ColorUtilsCompanion && (drawable2 = this.IsEnabledMessageCompanion) != null) {
                drawable2.setBounds(this.ToggleMessage.getLeft(), this.ToggleMessage.getTop(), this.ToggleMessage.getRight(), this.ToggleMessage.getBottom());
            }
        }
        setWillNotDraw(!this.ColorUtils ? !(this.FlutterError == null && this.IsEnabledMessageCompanion == null) : this.IsEnabledMessage != null);
        invalidate();
        Api21Impl.IsEnabledMessageCompanion(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.IsEnabledMessage;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.IsEnabledMessage);
        }
        this.IsEnabledMessage = drawable;
        boolean z = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.ColorUtils && (drawable2 = this.IsEnabledMessage) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.ColorUtils ? !(this.FlutterError != null || this.IsEnabledMessageCompanion != null) : this.IsEnabledMessage == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
        Api21Impl.IsEnabledMessageCompanion(this);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.FlutterError;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.IsEnabledMessageCompanion;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.IsEnabledMessage;
        if (drawable3 != null) {
            drawable3.setVisible(z, false);
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return (drawable == this.FlutterError && !this.ColorUtils) || (drawable == this.IsEnabledMessageCompanion && this.ColorUtilsCompanion) || ((drawable == this.IsEnabledMessage && this.ColorUtils) || super.verifyDrawable(drawable));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.FlutterError;
        if (drawable != null && drawable.isStateful()) {
            this.FlutterError.setState(getDrawableState());
        }
        Drawable drawable2 = this.IsEnabledMessageCompanion;
        if (drawable2 != null && drawable2.isStateful()) {
            this.IsEnabledMessageCompanion.setState(getDrawableState());
        }
        Drawable drawable3 = this.IsEnabledMessage;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.IsEnabledMessage.setState(getDrawableState());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.FlutterError;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.IsEnabledMessageCompanion;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.IsEnabledMessage;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    public void setTransitioning(boolean z) {
        this.Messages_gKt = z;
        setDescendantFocusability(z ? 393216 : 262144);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.Messages_gKt || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    public void setTabContainer(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.ToggleMessage;
        if (view != null) {
            removeView(view);
        }
        this.ToggleMessage = scrollingTabContainerView;
        if (scrollingTabContainerView != null) {
            addView(scrollingTabContainerView);
            ViewGroup.LayoutParams layoutParams = scrollingTabContainerView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            scrollingTabContainerView.setAllowCollapse(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 0) {
            return super.startActionModeForChild(view, callback, i);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r5, int r6) {
        /*
            r4 = this;
            android.view.View r0 = r4.ToggleMessageCompanion
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != 0) goto L1c
            int r0 = android.view.View.MeasureSpec.getMode(r6)
            if (r0 != r1) goto L1c
            int r0 = r4.WakelockPlusApi
            if (r0 < 0) goto L1c
            int r6 = android.view.View.MeasureSpec.getSize(r6)
            int r6 = java.lang.Math.min(r0, r6)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r1)
        L1c:
            super.onMeasure(r5, r6)
            android.view.View r5 = r4.ToggleMessageCompanion
            if (r5 != 0) goto L24
            return
        L24:
            int r5 = android.view.View.MeasureSpec.getMode(r6)
            android.view.View r0 = r4.ToggleMessage
            if (r0 == 0) goto La6
            int r0 = r0.getVisibility()
            r2 = 8
            if (r0 == r2) goto La6
            r0 = 1073741824(0x40000000, float:2.0)
            if (r5 == r0) goto La6
            android.view.View r0 = r4.ToggleMessageCompanion
            if (r0 == 0) goto L5b
            int r3 = r0.getVisibility()
            if (r3 == r2) goto L5b
            int r0 = r0.getMeasuredHeight()
            if (r0 == 0) goto L5b
            android.view.View r0 = r4.ToggleMessageCompanion
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r2 = (android.widget.FrameLayout.LayoutParams) r2
            int r0 = r0.getMeasuredHeight()
            int r3 = r2.topMargin
            int r0 = r0 + r3
            int r2 = r2.bottomMargin
        L59:
            int r0 = r0 + r2
            goto L7e
        L5b:
            android.view.View r0 = r4.WakelockPlusApiCompanion
            if (r0 == 0) goto L7d
            int r3 = r0.getVisibility()
            if (r3 == r2) goto L7d
            int r0 = r0.getMeasuredHeight()
            if (r0 == 0) goto L7d
            android.view.View r0 = r4.WakelockPlusApiCompanion
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r2 = (android.widget.FrameLayout.LayoutParams) r2
            int r0 = r0.getMeasuredHeight()
            int r3 = r2.topMargin
            int r0 = r0 + r3
            int r2 = r2.bottomMargin
            goto L59
        L7d:
            r0 = 0
        L7e:
            if (r5 != r1) goto L85
            int r5 = android.view.View.MeasureSpec.getSize(r6)
            goto L88
        L85:
            r5 = 2147483647(0x7fffffff, float:NaN)
        L88:
            int r6 = r4.getMeasuredWidth()
            android.view.View r1 = r4.ToggleMessage
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r2 = (android.widget.FrameLayout.LayoutParams) r2
            int r1 = r1.getMeasuredHeight()
            int r3 = r2.topMargin
            int r1 = r1 + r3
            int r2 = r2.bottomMargin
            int r1 = r1 + r2
            int r0 = r0 + r1
            int r5 = java.lang.Math.min(r0, r5)
            r4.setMeasuredDimension(r6, r5)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContainer.onMeasure(int, int):void");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Drawable drawable;
        super.onLayout(z, i, i2, i3, i4);
        View view = this.ToggleMessage;
        boolean z2 = true;
        boolean z3 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            view.layout(i, (measuredHeight - view.getMeasuredHeight()) - layoutParams.bottomMargin, i3, measuredHeight - layoutParams.bottomMargin);
        }
        if (this.ColorUtils) {
            Drawable drawable2 = this.IsEnabledMessage;
            if (drawable2 == null) {
                return;
            } else {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        } else {
            if (this.FlutterError == null) {
                z2 = false;
            } else if (this.ToggleMessageCompanion.getVisibility() == 0) {
                this.FlutterError.setBounds(this.ToggleMessageCompanion.getLeft(), this.ToggleMessageCompanion.getTop(), this.ToggleMessageCompanion.getRight(), this.ToggleMessageCompanion.getBottom());
            } else {
                View view2 = this.WakelockPlusApiCompanion;
                if (view2 != null && view2.getVisibility() == 0) {
                    this.FlutterError.setBounds(this.WakelockPlusApiCompanion.getLeft(), this.WakelockPlusApiCompanion.getTop(), this.WakelockPlusApiCompanion.getRight(), this.WakelockPlusApiCompanion.getBottom());
                } else {
                    this.FlutterError.setBounds(0, 0, 0, 0);
                }
            }
            this.ColorUtilsCompanion = z3;
            if (z3 && (drawable = this.IsEnabledMessageCompanion) != null) {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            } else if (!z2) {
                return;
            }
        }
        invalidate();
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        public static void IsEnabledMessageCompanion(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }
}
