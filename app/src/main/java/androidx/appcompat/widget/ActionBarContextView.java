package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.ActionMenuPresenter;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes2.dex */
public class ActionBarContextView extends AbsActionBarView {
    private View ArtificialStackFrames;
    private int CoroutineDebuggingKt;
    private TextView ICustomTabsCallback;
    private LinearLayout ICustomTabsCallbackDefault;
    public CharSequence ToggleMessage;
    public View ToggleMessageCompanion;
    public boolean WakelockPlusApi;
    private View WakelockPlusApiCodec;
    public CharSequence WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private TextView WakelockPlusApiCompanioncodec2;

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public final /* bridge */ /* synthetic */ ViewPropertyAnimatorCompat ColorUtilsCompanion(int i, long j) {
        return super.ColorUtilsCompanion(i, j);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i) {
        super.setVisibility(i);
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.ArtificialStackFrames);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TintTypedArray tintTypedArrayColorUtils = TintTypedArray.ColorUtils(context, attributeSet, R.styleable.ICustomTabsService, i, 0);
        setBackground(tintTypedArrayColorUtils.ColorUtilsCompanion(R.styleable.ICustomTabsServiceStub));
        this.CoroutineDebuggingKt = tintTypedArrayColorUtils.ColorUtilsCompanion.getResourceId(R.styleable.IEngagementSignalsCallbackDefault, 0);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = tintTypedArrayColorUtils.ColorUtilsCompanion.getResourceId(R.styleable.IEngagementSignalsCallback, 0);
        this.IsEnabledMessage = tintTypedArrayColorUtils.ColorUtilsCompanion.getLayoutDimension(R.styleable.ICustomTabsServiceStubProxy, 0);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = tintTypedArrayColorUtils.ColorUtilsCompanion.getResourceId(R.styleable.ICustomTabsService_Parcel, R.layout.IsEnabledMessage);
        tintTypedArrayColorUtils.ColorUtilsCompanion.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.ColorUtilsCompanion != null) {
            this.ColorUtilsCompanion.ColorUtils();
            ActionMenuPresenter.ActionButtonSubmenu actionButtonSubmenu = this.ColorUtilsCompanion.WakelockPlusApiCompanion;
            if (actionButtonSubmenu != null) {
                actionButtonSubmenu.IsEnabledMessageCompanion();
            }
        }
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public void setContentHeight(int i) {
        this.IsEnabledMessage = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.ArtificialStackFrames;
        if (view2 != null) {
            removeView(view2);
        }
        this.ArtificialStackFrames = view;
        if (view != null && (linearLayout = this.ICustomTabsCallbackDefault) != null) {
            removeView(linearLayout);
            this.ICustomTabsCallbackDefault = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setTitle(CharSequence charSequence) {
        this.WakelockPlusApiCompanion = charSequence;
        FlutterError();
        ViewCompat.IsEnabledMessageCompanion(this, charSequence);
    }

    public void setSubtitle(CharSequence charSequence) {
        this.ToggleMessage = charSequence;
        FlutterError();
    }

    private void FlutterError() {
        if (this.ICustomTabsCallbackDefault == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.IsEnabledMessageCompanion, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.ICustomTabsCallbackDefault = linearLayout;
            this.ICustomTabsCallback = (TextView) linearLayout.findViewById(R.id.ColorUtilsCompanion);
            this.WakelockPlusApiCompanioncodec2 = (TextView) this.ICustomTabsCallbackDefault.findViewById(R.id.IsEnabledMessageCompanion);
            if (this.CoroutineDebuggingKt != 0) {
                this.ICustomTabsCallback.setTextAppearance(getContext(), this.CoroutineDebuggingKt);
            }
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 != 0) {
                this.WakelockPlusApiCompanioncodec2.setTextAppearance(getContext(), this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            }
        }
        this.ICustomTabsCallback.setText(this.WakelockPlusApiCompanion);
        this.WakelockPlusApiCompanioncodec2.setText(this.ToggleMessage);
        boolean zIsEmpty = TextUtils.isEmpty(this.WakelockPlusApiCompanion);
        boolean z = !TextUtils.isEmpty(this.ToggleMessage);
        this.WakelockPlusApiCompanioncodec2.setVisibility(z ? 0 : 8);
        this.ICustomTabsCallbackDefault.setVisibility(((zIsEmpty ^ true) || z) ? 0 : 8);
        if (this.ICustomTabsCallbackDefault.getParent() == null) {
            addView(this.ICustomTabsCallbackDefault);
        }
    }

    public final void FlutterError(final ActionMode actionMode) {
        View view = this.ToggleMessageCompanion;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.WakelockPlusApiCompanionExternalSyntheticLambda0, (ViewGroup) this, false);
            this.ToggleMessageCompanion = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.ToggleMessageCompanion);
        }
        View viewFindViewById = this.ToggleMessageCompanion.findViewById(R.id.Messages_gKt);
        this.WakelockPlusApiCodec = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: androidx.appcompat.widget.ActionBarContextView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Callback.onClick_enter(view2);
                try {
                    actionMode.IsEnabledMessageCompanion();
                } finally {
                    Callback.onClick_exit();
                }
            }
        });
        MenuBuilder menuBuilder = (MenuBuilder) actionMode.ColorUtilsCompanion();
        if (this.ColorUtilsCompanion != null) {
            ActionMenuPresenter actionMenuPresenter = this.ColorUtilsCompanion;
            actionMenuPresenter.ColorUtils();
            ActionMenuPresenter.ActionButtonSubmenu actionButtonSubmenu = actionMenuPresenter.WakelockPlusApiCompanion;
            if (actionButtonSubmenu != null) {
                actionButtonSubmenu.IsEnabledMessageCompanion();
            }
        }
        this.ColorUtilsCompanion = new ActionMenuPresenter(getContext());
        ActionMenuPresenter actionMenuPresenter2 = this.ColorUtilsCompanion;
        actionMenuPresenter2._CREATION = true;
        actionMenuPresenter2._BOUNDARY = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        menuBuilder.addMenuPresenter(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion);
        this.FlutterError = (ActionMenuView) this.ColorUtilsCompanion.ColorUtilsCompanion(this);
        this.FlutterError.setBackground(null);
        addView(this.FlutterError, layoutParams);
    }

    public final void ColorUtils() {
        removeAllViews();
        this.ArtificialStackFrames = null;
        this.FlutterError = null;
        this.ColorUtilsCompanion = null;
        View view = this.WakelockPlusApiCodec;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public final boolean ColorUtilsCompanion() {
        if (this.ColorUtilsCompanion != null) {
            return this.ColorUtilsCompanion.ColorUtilsCompanion();
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            StringBuilder sb = new StringBuilder();
            sb.append(getClass().getSimpleName());
            sb.append(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
            throw new IllegalStateException(sb.toString());
        }
        if (View.MeasureSpec.getMode(i2) == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getClass().getSimpleName());
            sb2.append(" can only be used with android:layout_height=\"wrap_content\"");
            throw new IllegalStateException(sb2.toString());
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = this.IsEnabledMessage > 0 ? this.IsEnabledMessage : View.MeasureSpec.getSize(i2);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.ToggleMessageCompanion;
        if (view != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), iMakeMeasureSpec);
            int iMax = Math.max(0, paddingLeft - view.getMeasuredWidth());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.ToggleMessageCompanion.getLayoutParams();
            paddingLeft = iMax - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        if (this.FlutterError != null && this.FlutterError.getParent() == this) {
            ActionMenuView actionMenuView = this.FlutterError;
            actionMenuView.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), iMakeMeasureSpec);
            paddingLeft = Math.max(0, paddingLeft - actionMenuView.getMeasuredWidth());
        }
        LinearLayout linearLayout = this.ICustomTabsCallbackDefault;
        if (linearLayout != null && this.ArtificialStackFrames == null) {
            if (this.WakelockPlusApi) {
                this.ICustomTabsCallbackDefault.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.ICustomTabsCallbackDefault.getMeasuredWidth();
                boolean z = measuredWidth <= paddingLeft;
                if (z) {
                    paddingLeft -= measuredWidth;
                }
                this.ICustomTabsCallbackDefault.setVisibility(z ? 0 : 8);
            } else {
                linearLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), iMakeMeasureSpec);
                paddingLeft = Math.max(0, paddingLeft - linearLayout.getMeasuredWidth());
            }
        }
        View view2 = this.ArtificialStackFrames;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i3 = layoutParams.width != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (layoutParams.width >= 0) {
                paddingLeft = Math.min(layoutParams.width, paddingLeft);
            }
            int i4 = layoutParams.height == -2 ? Integer.MIN_VALUE : 1073741824;
            if (layoutParams.height >= 0) {
                iMin = Math.min(layoutParams.height, iMin);
            }
            this.ArtificialStackFrames.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i3), View.MeasureSpec.makeMeasureSpec(iMin, i4));
        }
        if (this.IsEnabledMessage <= 0) {
            int childCount = getChildCount();
            int i5 = 0;
            for (int i6 = 0; i6 < childCount; i6++) {
                int measuredHeight = getChildAt(i6).getMeasuredHeight() + paddingTop;
                if (measuredHeight > i5) {
                    i5 = measuredHeight;
                }
            }
            setMeasuredDimension(size, i5);
            return;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean zColorUtils = ViewUtils.ColorUtils(this);
        int paddingRight = zColorUtils ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.ToggleMessageCompanion;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.ToggleMessageCompanion.getLayoutParams();
            int i5 = zColorUtils ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i6 = zColorUtils ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i7 = zColorUtils ? paddingRight - i5 : paddingRight + i5;
            int iIsEnabledMessage = i7 + IsEnabledMessage(this.ToggleMessageCompanion, i7, paddingTop, paddingTop2, zColorUtils);
            paddingRight = zColorUtils ? iIsEnabledMessage - i6 : iIsEnabledMessage + i6;
        }
        LinearLayout linearLayout = this.ICustomTabsCallbackDefault;
        if (linearLayout != null && this.ArtificialStackFrames == null && linearLayout.getVisibility() != 8) {
            paddingRight += IsEnabledMessage(this.ICustomTabsCallbackDefault, paddingRight, paddingTop, paddingTop2, zColorUtils);
        }
        View view2 = this.ArtificialStackFrames;
        if (view2 != null) {
            IsEnabledMessage(view2, paddingRight, paddingTop, paddingTop2, zColorUtils);
        }
        int paddingLeft = zColorUtils ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        if (this.FlutterError != null) {
            IsEnabledMessage(this.FlutterError, paddingLeft, paddingTop, paddingTop2, !zColorUtils);
        }
    }

    public void setTitleOptional(boolean z) {
        if (z != this.WakelockPlusApi) {
            requestLayout();
        }
        this.WakelockPlusApi = z;
    }
}
