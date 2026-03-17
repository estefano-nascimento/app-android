package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.text.method.SingleLineTransformationMethod;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.dynatrace.android.callback.Callback;
import com.google.android.flexbox.FlexItem;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
@ViewPager.DecorView
public class PagerTitleStrip extends ViewGroup {
    private boolean ArtificialStackFrames;
    TextView ColorUtils;
    ViewPager ColorUtilsCompanion;
    TextView FlutterError;
    private WeakReference<PagerAdapter> ICustomTabsCallback;
    float IsEnabledMessage;
    TextView IsEnabledMessageCompanion;
    private int ToggleMessage;
    private int ToggleMessageCompanion;
    private int WakelockPlusApiCodec;
    int WakelockPlusApiCompanion;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final PageListener WakelockPlusApiCompanionExternalSyntheticLambda1;
    private int WakelockPlusApiCompanioncodec2;
    private static final int[] WakelockPlusApi = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.gravity};
    private static final int[] Messages_gKt = {R.attr.textAllCaps};

    static class SingleLineAllCapsTransform extends SingleLineTransformationMethod {
        private Locale FlutterError;

        SingleLineAllCapsTransform(Context context) {
            this.FlutterError = context.getResources().getConfiguration().locale;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            if (transformation != null) {
                return transformation.toString().toUpperCase(this.FlutterError);
            }
            return null;
        }
    }

    public PagerTitleStrip(Context context) {
        this(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public PagerTitleStrip(android.content.Context r5, android.util.AttributeSet r6) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public void setTextSpacing(int i) {
        this.WakelockPlusApiCodec = i;
        requestLayout();
    }

    public void setNonPrimaryAlpha(float f) {
        int i = ((int) (f * 255.0f)) & 255;
        this.WakelockPlusApiCompanioncodec2 = i;
        int i2 = (i << 24) | (this.WakelockPlusApiCompanion & FlexItem.MAX_SIZE);
        this.FlutterError.setTextColor(i2);
        this.ColorUtils.setTextColor(i2);
    }

    public void setTextColor(int i) {
        this.WakelockPlusApiCompanion = i;
        this.IsEnabledMessageCompanion.setTextColor(i);
        int i2 = (this.WakelockPlusApiCompanioncodec2 << 24) | (this.WakelockPlusApiCompanion & FlexItem.MAX_SIZE);
        this.FlutterError.setTextColor(i2);
        this.ColorUtils.setTextColor(i2);
    }

    public void setTextSize(int i, float f) {
        this.FlutterError.setTextSize(i, f);
        this.IsEnabledMessageCompanion.setTextSize(i, f);
        this.ColorUtils.setTextSize(i, f);
    }

    public void setGravity(int i) {
        this.ToggleMessage = i;
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof ViewPager)) {
            throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
        }
        ViewPager viewPager = (ViewPager) parent;
        PagerAdapter pagerAdapter = viewPager.FlutterError;
        PageListener pageListener = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        ViewPager.OnPageChangeListener onPageChangeListener = viewPager.ColorUtils;
        viewPager.ColorUtils = pageListener;
        PageListener pageListener2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (viewPager.ColorUtilsCompanion == null) {
            viewPager.ColorUtilsCompanion = new ArrayList();
        }
        viewPager.ColorUtilsCompanion.add(pageListener2);
        this.ColorUtilsCompanion = viewPager;
        WeakReference<PagerAdapter> weakReference = this.ICustomTabsCallback;
        ColorUtilsCompanion(weakReference != null ? weakReference.get() : null, pagerAdapter);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.ColorUtilsCompanion;
        if (viewPager != null) {
            ColorUtilsCompanion(viewPager.FlutterError, null);
            ViewPager viewPager2 = this.ColorUtilsCompanion;
            ViewPager.OnPageChangeListener onPageChangeListener = viewPager2.ColorUtils;
            viewPager2.ColorUtils = null;
            ViewPager viewPager3 = this.ColorUtilsCompanion;
            PageListener pageListener = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            List<ViewPager.OnAdapterChangeListener> list = viewPager3.ColorUtilsCompanion;
            if (list != null) {
                list.remove(pageListener);
            }
            this.ColorUtilsCompanion = null;
        }
    }

    final void ColorUtils(int i, PagerAdapter pagerAdapter) {
        int iColorUtilsCompanion = pagerAdapter != null ? pagerAdapter.ColorUtilsCompanion() : 0;
        this.ArtificialStackFrames = true;
        CharSequence charSequenceFlutterError = null;
        this.FlutterError.setText((i <= 0 || pagerAdapter == null) ? null : pagerAdapter.FlutterError(i - 1));
        this.IsEnabledMessageCompanion.setText((pagerAdapter == null || i >= iColorUtilsCompanion) ? null : pagerAdapter.FlutterError(i));
        int i2 = i + 1;
        if (i2 < iColorUtilsCompanion && pagerAdapter != null) {
            charSequenceFlutterError = pagerAdapter.FlutterError(i2);
        }
        this.ColorUtils.setText(charSequenceFlutterError);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        this.FlutterError.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.IsEnabledMessageCompanion.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.ColorUtils.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.ToggleMessageCompanion = i;
        if (!this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            FlutterError(i, this.IsEnabledMessage, false);
        }
        this.ArtificialStackFrames = false;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.ArtificialStackFrames) {
            return;
        }
        super.requestLayout();
    }

    final void ColorUtilsCompanion(PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
        if (pagerAdapter != null) {
            pagerAdapter.ColorUtilsCompanion.unregisterObserver(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            this.ICustomTabsCallback = null;
        }
        if (pagerAdapter2 != null) {
            pagerAdapter2.ColorUtilsCompanion.registerObserver(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            this.ICustomTabsCallback = new WeakReference<>(pagerAdapter2);
        }
        ViewPager viewPager = this.ColorUtilsCompanion;
        if (viewPager != null) {
            this.ToggleMessageCompanion = -1;
            this.IsEnabledMessage = -1.0f;
            ColorUtils(viewPager.IsEnabledMessage, pagerAdapter2);
            requestLayout();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int iMax;
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException("Must measure with an exact width");
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = getChildMeasureSpec(i2, paddingTop, -2);
        int size = View.MeasureSpec.getSize(i);
        int childMeasureSpec2 = getChildMeasureSpec(i, (int) (size * 0.2f), -2);
        this.FlutterError.measure(childMeasureSpec2, childMeasureSpec);
        this.IsEnabledMessageCompanion.measure(childMeasureSpec2, childMeasureSpec);
        this.ColorUtils.measure(childMeasureSpec2, childMeasureSpec);
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            iMax = View.MeasureSpec.getSize(i2);
        } else {
            iMax = Math.max(IsEnabledMessageCompanion(), this.IsEnabledMessageCompanion.getMeasuredHeight() + paddingTop);
        }
        setMeasuredDimension(size, View.resolveSizeAndState(iMax, i2, this.IsEnabledMessageCompanion.getMeasuredState() << 16));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.ColorUtilsCompanion != null) {
            float f = this.IsEnabledMessage;
            if (f < 0.0f) {
                f = 0.0f;
            }
            FlutterError(this.ToggleMessageCompanion, f, true);
        }
    }

    int IsEnabledMessageCompanion() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    class PageListener extends DataSetObserver implements ViewPager.OnPageChangeListener, ViewPager.OnAdapterChangeListener {
        private int FlutterError;

        PageListener() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            if (f > 0.5f) {
                i++;
            }
            PagerTitleStrip.this.FlutterError(i, f, false);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            Callback.onPageSelected_enter(i);
            try {
                if (this.FlutterError == 0) {
                    PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
                    pagerTitleStrip.ColorUtils(pagerTitleStrip.ColorUtilsCompanion.IsEnabledMessage, PagerTitleStrip.this.ColorUtilsCompanion.FlutterError);
                    float f = PagerTitleStrip.this.IsEnabledMessage >= 0.0f ? PagerTitleStrip.this.IsEnabledMessage : 0.0f;
                    PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
                    pagerTitleStrip2.FlutterError(pagerTitleStrip2.ColorUtilsCompanion.IsEnabledMessage, f, true);
                }
            } finally {
                Callback.onPageSelected_exit();
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnAdapterChangeListener
        public void onAdapterChanged(ViewPager viewPager, PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
            PagerTitleStrip.this.ColorUtilsCompanion(pagerAdapter, pagerAdapter2);
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PagerTitleStrip pagerTitleStrip = PagerTitleStrip.this;
            pagerTitleStrip.ColorUtils(pagerTitleStrip.ColorUtilsCompanion.IsEnabledMessage, PagerTitleStrip.this.ColorUtilsCompanion.FlutterError);
            float f = PagerTitleStrip.this.IsEnabledMessage >= 0.0f ? PagerTitleStrip.this.IsEnabledMessage : 0.0f;
            PagerTitleStrip pagerTitleStrip2 = PagerTitleStrip.this;
            pagerTitleStrip2.FlutterError(pagerTitleStrip2.ColorUtilsCompanion.IsEnabledMessage, f, true);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            this.FlutterError = i;
        }
    }

    void FlutterError(int i, float f, boolean z) {
        if (i != this.ToggleMessageCompanion) {
            ColorUtils(i, this.ColorUtilsCompanion.FlutterError);
        } else if (!z && f == this.IsEnabledMessage) {
            return;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
        int measuredWidth = this.FlutterError.getMeasuredWidth();
        int measuredWidth2 = this.IsEnabledMessageCompanion.getMeasuredWidth();
        int measuredWidth3 = this.ColorUtils.getMeasuredWidth();
        int i2 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i3 = paddingRight + i2;
        float f2 = 0.5f + f;
        if (f2 > 1.0f) {
            f2 -= 1.0f;
        }
        int i4 = ((width - i3) - ((int) (((width - (paddingLeft + i2)) - i3) * f2))) - i2;
        int i5 = measuredWidth2 + i4;
        int baseline = this.FlutterError.getBaseline();
        int baseline2 = this.IsEnabledMessageCompanion.getBaseline();
        int baseline3 = this.ColorUtils.getBaseline();
        int iMax = Math.max(Math.max(baseline, baseline2), baseline3);
        int i6 = iMax - baseline;
        int i7 = iMax - baseline2;
        int i8 = iMax - baseline3;
        int iMax2 = Math.max(Math.max(this.FlutterError.getMeasuredHeight() + i6, this.IsEnabledMessageCompanion.getMeasuredHeight() + i7), this.ColorUtils.getMeasuredHeight() + i8);
        int i9 = this.ToggleMessage & 112;
        if (i9 == 16) {
            paddingTop = (((height - paddingTop) - paddingBottom) - iMax2) / 2;
        } else if (i9 == 80) {
            paddingTop = (height - paddingBottom) - iMax2;
        }
        int i10 = i6 + paddingTop;
        int i11 = i7 + paddingTop;
        int i12 = paddingTop + i8;
        TextView textView = this.IsEnabledMessageCompanion;
        textView.layout(i4, i11, i5, textView.getMeasuredHeight() + i11);
        int iMin = Math.min(paddingLeft, (i4 - this.WakelockPlusApiCodec) - measuredWidth);
        TextView textView2 = this.FlutterError;
        textView2.layout(iMin, i10, measuredWidth + iMin, textView2.getMeasuredHeight() + i10);
        int iMax3 = Math.max((width - paddingRight) - measuredWidth3, i5 + this.WakelockPlusApiCodec);
        TextView textView3 = this.ColorUtils;
        textView3.layout(iMax3, i12, iMax3 + measuredWidth3, textView3.getMeasuredHeight() + i12);
        this.IsEnabledMessage = f;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
    }

    public final int ColorUtilsCompanion() {
        return this.WakelockPlusApiCodec;
    }
}
