package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.ActionBarPolicy;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes2.dex */
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {
    private static final Interpolator WakelockPlusApi = new DecelerateInterpolator();
    int ColorUtils;
    int ColorUtilsCompanion;
    Runnable FlutterError;
    int IsEnabledMessage;
    LinearLayoutCompat IsEnabledMessageCompanion;
    private int Messages_gKt;
    protected ViewPropertyAnimator ToggleMessage;
    private boolean ToggleMessageCompanion;
    private Spinner WakelockPlusApiCodec;
    protected final VisibilityAnimListener WakelockPlusApiCompanion;

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public ScrollingTabContainerView(Context context) {
        super(context);
        this.WakelockPlusApiCompanion = new VisibilityAnimListener();
        setHorizontalScrollBarEnabled(false);
        ActionBarPolicy actionBarPolicyFlutterError = ActionBarPolicy.FlutterError(context);
        setContentHeight(actionBarPolicyFlutterError.ColorUtils());
        this.ColorUtils = actionBarPolicyFlutterError.ColorUtilsCompanion.getResources().getDimensionPixelSize(R.dimen.IsEnabledMessageCompanion);
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext(), null, R.attr.IsEnabledMessage);
        linearLayoutCompat.setMeasureWithLargestChildEnabled(true);
        linearLayoutCompat.setGravity(17);
        linearLayoutCompat.setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -1));
        this.IsEnabledMessageCompanion = linearLayoutCompat;
        addView(linearLayoutCompat, new ViewGroup.LayoutParams(-2, -1));
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        boolean z = mode == 1073741824;
        setFillViewport(z);
        int childCount = this.IsEnabledMessageCompanion.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.IsEnabledMessage = -1;
        } else {
            if (childCount > 2) {
                this.IsEnabledMessage = (int) (View.MeasureSpec.getSize(i) * 0.4f);
            } else {
                this.IsEnabledMessage = View.MeasureSpec.getSize(i) / 2;
            }
            this.IsEnabledMessage = Math.min(this.IsEnabledMessage, this.ColorUtils);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.ColorUtilsCompanion, 1073741824);
        if (!z && this.ToggleMessageCompanion) {
            this.IsEnabledMessageCompanion.measure(0, iMakeMeasureSpec);
            if (this.IsEnabledMessageCompanion.getMeasuredWidth() <= View.MeasureSpec.getSize(i)) {
                FlutterError();
            } else {
                Spinner spinner = this.WakelockPlusApiCodec;
                if (spinner == null || spinner.getParent() != this) {
                    if (this.WakelockPlusApiCodec == null) {
                        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, R.attr.Messages_gKt);
                        appCompatSpinner.setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -1));
                        appCompatSpinner.setOnItemSelectedListener(this);
                        this.WakelockPlusApiCodec = appCompatSpinner;
                    }
                    removeView(this.IsEnabledMessageCompanion);
                    addView(this.WakelockPlusApiCodec, new ViewGroup.LayoutParams(-2, -1));
                    if (this.WakelockPlusApiCodec.getAdapter() == null) {
                        this.WakelockPlusApiCodec.setAdapter((SpinnerAdapter) new TabAdapter());
                    }
                    Runnable runnable = this.FlutterError;
                    if (runnable != null) {
                        removeCallbacks(runnable);
                        this.FlutterError = null;
                    }
                    this.WakelockPlusApiCodec.setSelection(this.Messages_gKt);
                }
            }
        } else {
            FlutterError();
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.Messages_gKt);
    }

    private boolean FlutterError() {
        Spinner spinner = this.WakelockPlusApiCodec;
        if (spinner != null && spinner.getParent() == this) {
            removeView(this.WakelockPlusApiCodec);
            addView(this.IsEnabledMessageCompanion, new ViewGroup.LayoutParams(-2, -1));
            setTabSelected(this.WakelockPlusApiCodec.getSelectedItemPosition());
        }
        return false;
    }

    public void setTabSelected(int i) {
        this.Messages_gKt = i;
        int childCount = this.IsEnabledMessageCompanion.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = this.IsEnabledMessageCompanion.getChildAt(i2);
            boolean z = i2 == i;
            childAt.setSelected(z);
            if (z) {
                IsEnabledMessage(i);
            }
            i2++;
        }
        Spinner spinner = this.WakelockPlusApiCodec;
        if (spinner == null || i < 0) {
            return;
        }
        spinner.setSelection(i);
    }

    public void setContentHeight(int i) {
        this.ColorUtilsCompanion = i;
        requestLayout();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionBarPolicy actionBarPolicyFlutterError = ActionBarPolicy.FlutterError(getContext());
        setContentHeight(actionBarPolicyFlutterError.ColorUtils());
        this.ColorUtils = actionBarPolicyFlutterError.ColorUtilsCompanion.getResources().getDimensionPixelSize(R.dimen.IsEnabledMessageCompanion);
    }

    public final void IsEnabledMessage(int i) {
        View childAt = this.IsEnabledMessageCompanion.getChildAt(i);
        Runnable runnable = this.FlutterError;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        AnonymousClass1 anonymousClass1 = new Runnable() { // from class: androidx.appcompat.widget.ScrollingTabContainerView.1
            final /* synthetic */ View ColorUtils;

            AnonymousClass1(View childAt2) {
                view = childAt2;
            }

            @Override // java.lang.Runnable
            public void run() {
                ScrollingTabContainerView.this.smoothScrollTo(view.getLeft() - ((ScrollingTabContainerView.this.getWidth() - view.getWidth()) / 2), 0);
                ScrollingTabContainerView.this.FlutterError = null;
            }
        };
        this.FlutterError = anonymousClass1;
        post(anonymousClass1);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ScrollingTabContainerView$1 */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ View ColorUtils;

        AnonymousClass1(View childAt2) {
            view = childAt2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ScrollingTabContainerView.this.smoothScrollTo(view.getLeft() - ((ScrollingTabContainerView.this.getWidth() - view.getWidth()) / 2), 0);
            ScrollingTabContainerView.this.FlutterError = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.FlutterError;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.FlutterError;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        Callback.onItemSelected_enter(view, i);
        try {
            ((TabView) view).IsEnabledMessageCompanion.ToggleMessage();
        } finally {
            Callback.onItemSelected_exit();
        }
    }

    class TabView extends LinearLayout {
        private ImageView ColorUtils;
        private final int[] FlutterError;
        private View IsEnabledMessage;
        ActionBar.Tab IsEnabledMessageCompanion;
        private TextView WakelockPlusApi;

        public TabView(Context context, ActionBar.Tab tab, boolean z) {
            super(context, null, R.attr.FlutterError);
            int[] iArr = {android.R.attr.background};
            this.FlutterError = iArr;
            this.IsEnabledMessageCompanion = tab;
            TintTypedArray tintTypedArrayColorUtils = TintTypedArray.ColorUtils(context, null, iArr, R.attr.FlutterError, 0);
            if (tintTypedArrayColorUtils.ColorUtilsCompanion.hasValue(0)) {
                setBackgroundDrawable(tintTypedArrayColorUtils.ColorUtilsCompanion(0));
            }
            tintTypedArrayColorUtils.ColorUtilsCompanion.recycle();
            setGravity(8388627);
            ColorUtilsCompanion();
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            boolean z2 = isSelected() != z;
            super.setSelected(z);
            if (z2 && z) {
                sendAccessibilityEvent(4);
            }
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (ScrollingTabContainerView.this.IsEnabledMessage <= 0 || getMeasuredWidth() <= ScrollingTabContainerView.this.IsEnabledMessage) {
                return;
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(ScrollingTabContainerView.this.IsEnabledMessage, 1073741824), i2);
        }

        public final void ColorUtilsCompanion() {
            ActionBar.Tab tab = this.IsEnabledMessageCompanion;
            View viewIsEnabledMessageCompanion = tab.IsEnabledMessageCompanion();
            if (viewIsEnabledMessageCompanion != null) {
                ViewParent parent = viewIsEnabledMessageCompanion.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewIsEnabledMessageCompanion);
                    }
                    addView(viewIsEnabledMessageCompanion);
                }
                this.IsEnabledMessage = viewIsEnabledMessageCompanion;
                TextView textView = this.WakelockPlusApi;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.ColorUtils;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.ColorUtils.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.IsEnabledMessage;
            if (view != null) {
                removeView(view);
                this.IsEnabledMessage = null;
            }
            Drawable drawableColorUtilsCompanion = tab.ColorUtilsCompanion();
            CharSequence charSequenceFlutterError = tab.FlutterError();
            if (drawableColorUtilsCompanion != null) {
                if (this.ColorUtils == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.ColorUtils = appCompatImageView;
                }
                this.ColorUtils.setImageDrawable(drawableColorUtilsCompanion);
                this.ColorUtils.setVisibility(0);
            } else {
                ImageView imageView2 = this.ColorUtils;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.ColorUtils.setImageDrawable(null);
                }
            }
            boolean z = !TextUtils.isEmpty(charSequenceFlutterError);
            if (z) {
                if (this.WakelockPlusApi == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null, R.attr.ToggleMessageCompanion);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.WakelockPlusApi = appCompatTextView;
                }
                this.WakelockPlusApi.setText(charSequenceFlutterError);
                this.WakelockPlusApi.setVisibility(0);
            } else {
                TextView textView2 = this.WakelockPlusApi;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.WakelockPlusApi.setText((CharSequence) null);
                }
            }
            ImageView imageView3 = this.ColorUtils;
            if (imageView3 != null) {
                imageView3.setContentDescription(tab.IsEnabledMessage());
            }
            TooltipCompat.FlutterError(this, z ? null : tab.IsEnabledMessage());
        }
    }

    class TabAdapter extends BaseAdapter {
        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        TabAdapter() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return ScrollingTabContainerView.this.IsEnabledMessageCompanion.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return ((TabView) ScrollingTabContainerView.this.IsEnabledMessageCompanion.getChildAt(i)).IsEnabledMessageCompanion;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                ScrollingTabContainerView scrollingTabContainerView = ScrollingTabContainerView.this;
                TabView tabView = scrollingTabContainerView.new TabView(scrollingTabContainerView.getContext(), (ActionBar.Tab) getItem(i), true);
                tabView.setBackgroundDrawable(null);
                tabView.setLayoutParams(new AbsListView.LayoutParams(-1, scrollingTabContainerView.ColorUtilsCompanion));
                return tabView;
            }
            TabView tabView2 = (TabView) view;
            tabView2.IsEnabledMessageCompanion = (ActionBar.Tab) getItem(i);
            tabView2.ColorUtilsCompanion();
            return view;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    class TabClickListener implements View.OnClickListener {
        final /* synthetic */ ScrollingTabContainerView ColorUtils;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Callback.onClick_enter(view);
            try {
                ((TabView) view).IsEnabledMessageCompanion.ToggleMessage();
                int childCount = this.ColorUtils.IsEnabledMessageCompanion.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.ColorUtils.IsEnabledMessageCompanion.getChildAt(i);
                    childAt.setSelected(childAt == view);
                }
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    protected class VisibilityAnimListener extends AnimatorListenerAdapter {
        private int ColorUtilsCompanion;
        private boolean IsEnabledMessage = false;

        protected VisibilityAnimListener() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ScrollingTabContainerView.this.setVisibility(0);
            this.IsEnabledMessage = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.IsEnabledMessage) {
                return;
            }
            ScrollingTabContainerView.this.ToggleMessage = null;
            ScrollingTabContainerView.this.setVisibility(this.ColorUtilsCompanion);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.IsEnabledMessage = true;
        }
    }

    public void setAllowCollapse(boolean z) {
        this.ToggleMessageCompanion = z;
    }
}
