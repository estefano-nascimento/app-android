package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import com.dynatrace.android.callback.Callback;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ViewPager extends ViewGroup {
    private int ArtificialStackFrames;
    private VelocityTracker AudioAttributesCompatParcelizer;
    private final ItemInfo AudioAttributesImplApi21Parcelizer;
    private int AudioAttributesImplApi26Parcelizer;
    OnPageChangeListener ColorUtils;
    public List<OnAdapterChangeListener> ColorUtilsCompanion;
    private ArrayList<View> CoroutineDebuggingKt;
    public PagerAdapter FlutterError;
    private int ICustomTabsCallback;
    private int ICustomTabsCallbackDefault;
    private int ICustomTabsCallbackStub;
    private boolean ICustomTabsCallbackStubProxy;
    private boolean ICustomTabsCallback_Parcel;
    private int ICustomTabsService;
    private float ICustomTabsServiceDefault;
    private boolean ICustomTabsServiceStub;
    private float ICustomTabsServiceStubProxy;
    private boolean ICustomTabsService_Parcel;
    private int IEngagementSignalsCallback;
    private float IEngagementSignalsCallbackDefault;
    private boolean IEngagementSignalsCallbackStub;
    private boolean IEngagementSignalsCallbackStubProxy;
    private float IEngagementSignalsCallback_Parcel;
    private Parcelable INotificationSideChannel;
    private PageTransformer INotificationSideChannelDefault;
    private int INotificationSideChannelStub;
    private int INotificationSideChannelStubProxy;
    private Scroller INotificationSideChannel_Parcel;
    private float IPostMessageService;
    private final ArrayList<ItemInfo> IPostMessageServiceDefault;
    private EdgeEffect IPostMessageServiceStub;
    private int IPostMessageServiceStubProxy;
    private float IPostMessageService_Parcel;
    private int ITrustedWebActivityCallback;
    private Drawable ITrustedWebActivityCallbackDefault;
    private PagerObserver ITrustedWebActivityCallbackStub;
    private int ITrustedWebActivityCallbackStubProxy;
    private int ITrustedWebActivityCallback_Parcel;
    private OnPageChangeListener ITrustedWebActivityService;
    private boolean ITrustedWebActivityServiceDefault;
    private boolean ITrustedWebActivityServiceStub;
    private int ITrustedWebActivityServiceStubProxy;
    private ClassLoader ITrustedWebActivityService_Parcel;
    private final Rect IconCompatParcelizer;
    public int IsEnabledMessage;
    private EdgeEffect RemoteActionCompatParcelizer;
    private int ToggleMessage;
    private int WakelockPlusApiCodec;
    public List<OnPageChangeListener> WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    private int WakelockPlusApiCompanioncodec2;
    private final Runnable _BOUNDARY;
    private int _CREATION;
    private boolean read;
    private int write;
    static final int[] IsEnabledMessageCompanion = {R.attr.layout_gravity};
    private static final Comparator<ItemInfo> ToggleMessageCompanion = new Comparator<ItemInfo>() { // from class: androidx.viewpager.widget.ViewPager.1
        @Override // java.util.Comparator
        public final /* bridge */ /* synthetic */ int compare(ItemInfo itemInfo, ItemInfo itemInfo2) {
            return itemInfo.ColorUtilsCompanion - itemInfo2.ColorUtilsCompanion;
        }
    };
    private static final Interpolator Messages_gKt = new Interpolator() { // from class: androidx.viewpager.widget.ViewPager.2
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    private static final ViewPositionComparator WakelockPlusApi = new ViewPositionComparator();

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface DecorView {
    }

    public interface OnAdapterChangeListener {
        void onAdapterChanged(ViewPager viewPager, PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2);
    }

    public interface OnPageChangeListener {
        void onPageScrollStateChanged(int i);

        void onPageScrolled(int i, float f, int i2);

        void onPageSelected(int i);
    }

    public interface PageTransformer {
        void IsEnabledMessageCompanion(View view, float f);
    }

    static class ItemInfo {
        boolean ColorUtils;
        int ColorUtilsCompanion;
        Object FlutterError;
        float IsEnabledMessage;
        float IsEnabledMessageCompanion;

        ItemInfo() {
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static class SimpleOnPageChangeListener implements OnPageChangeListener {
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            Callback.onPageSelected_enter(i);
            try {
            } finally {
                Callback.onPageSelected_exit();
            }
        }
    }

    public ViewPager(Context context) {
        super(context);
        this.IPostMessageServiceDefault = new ArrayList<>();
        this.AudioAttributesImplApi21Parcelizer = new ItemInfo();
        this.IconCompatParcelizer = new Rect();
        this.INotificationSideChannelStub = -1;
        this.INotificationSideChannel = null;
        this.ITrustedWebActivityService_Parcel = null;
        this.ICustomTabsServiceDefault = -3.4028235E38f;
        this.IPostMessageService_Parcel = Float.MAX_VALUE;
        this.ITrustedWebActivityCallback_Parcel = 1;
        this.ToggleMessage = -1;
        this.ICustomTabsCallbackStubProxy = true;
        this.ITrustedWebActivityServiceDefault = false;
        this._BOUNDARY = new Runnable() { // from class: androidx.viewpager.widget.ViewPager.3
            @Override // java.lang.Runnable
            public void run() {
                ViewPager.this.IsEnabledMessageCompanion(0);
                ViewPager viewPager = ViewPager.this;
                viewPager.FlutterError(viewPager.IsEnabledMessage);
            }
        };
        this.INotificationSideChannelStubProxy = 0;
        IsEnabledMessageCompanion();
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.IPostMessageServiceDefault = new ArrayList<>();
        this.AudioAttributesImplApi21Parcelizer = new ItemInfo();
        this.IconCompatParcelizer = new Rect();
        this.INotificationSideChannelStub = -1;
        this.INotificationSideChannel = null;
        this.ITrustedWebActivityService_Parcel = null;
        this.ICustomTabsServiceDefault = -3.4028235E38f;
        this.IPostMessageService_Parcel = Float.MAX_VALUE;
        this.ITrustedWebActivityCallback_Parcel = 1;
        this.ToggleMessage = -1;
        this.ICustomTabsCallbackStubProxy = true;
        this.ITrustedWebActivityServiceDefault = false;
        this._BOUNDARY = new Runnable() { // from class: androidx.viewpager.widget.ViewPager.3
            @Override // java.lang.Runnable
            public void run() {
                ViewPager.this.IsEnabledMessageCompanion(0);
                ViewPager viewPager = ViewPager.this;
                viewPager.FlutterError(viewPager.IsEnabledMessage);
            }
        };
        this.INotificationSideChannelStubProxy = 0;
        IsEnabledMessageCompanion();
    }

    private void IsEnabledMessageCompanion() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.INotificationSideChannel_Parcel = new Scroller(context, Messages_gKt);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.write = viewConfiguration.getScaledPagingTouchSlop();
        this.ITrustedWebActivityCallback = (int) (400.0f * f);
        this.IPostMessageServiceStubProxy = viewConfiguration.getScaledMaximumFlingVelocity();
        this.IPostMessageServiceStub = new EdgeEffect(context);
        this.RemoteActionCompatParcelizer = new EdgeEffect(context);
        this.ICustomTabsService = (int) (25.0f * f);
        this.ArtificialStackFrames = (int) (2.0f * f);
        this.ICustomTabsCallback = (int) (f * 16.0f);
        ViewCompat.ColorUtils(this, new MyAccessibilityDelegate());
        if (ViewCompat.ArtificialStackFrames(this) == 0) {
            ViewCompat.WakelockPlusApi(this, 1);
        }
        ViewCompat.ColorUtilsCompanion(this, new OnApplyWindowInsetsListener() { // from class: androidx.viewpager.widget.ViewPager.4
            private final Rect IsEnabledMessageCompanion = new Rect();

            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat windowInsetsCompatIsEnabledMessageCompanion = ViewCompat.IsEnabledMessageCompanion(view, windowInsetsCompat);
                if (windowInsetsCompatIsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2()) {
                    return windowInsetsCompatIsEnabledMessageCompanion;
                }
                Rect rect = this.IsEnabledMessageCompanion;
                rect.left = windowInsetsCompatIsEnabledMessageCompanion.Messages_gKt();
                rect.top = windowInsetsCompatIsEnabledMessageCompanion.WakelockPlusApiCodec();
                rect.right = windowInsetsCompatIsEnabledMessageCompanion.WakelockPlusApi();
                rect.bottom = windowInsetsCompatIsEnabledMessageCompanion.ToggleMessageCompanion();
                int childCount = ViewPager.this.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    WindowInsetsCompat windowInsetsCompatColorUtils = ViewCompat.ColorUtils(ViewPager.this.getChildAt(i), windowInsetsCompatIsEnabledMessageCompanion);
                    rect.left = Math.min(windowInsetsCompatColorUtils.Messages_gKt(), rect.left);
                    rect.top = Math.min(windowInsetsCompatColorUtils.WakelockPlusApiCodec(), rect.top);
                    rect.right = Math.min(windowInsetsCompatColorUtils.WakelockPlusApi(), rect.right);
                    rect.bottom = Math.min(windowInsetsCompatColorUtils.ToggleMessageCompanion(), rect.bottom);
                }
                return windowInsetsCompatIsEnabledMessageCompanion.ColorUtilsCompanion(rect.left, rect.top, rect.right, rect.bottom);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this._BOUNDARY);
        Scroller scroller = this.INotificationSideChannel_Parcel;
        if (scroller != null && !scroller.isFinished()) {
            this.INotificationSideChannel_Parcel.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    final void IsEnabledMessageCompanion(int i) {
        if (this.INotificationSideChannelStubProxy == i) {
            return;
        }
        this.INotificationSideChannelStubProxy = i;
        if (this.INotificationSideChannelDefault != null) {
            ColorUtilsCompanion(i != 0);
        }
        ColorUtilsCompanion(i);
    }

    private void FlutterError(int i, boolean z, boolean z2, int i2) {
        PagerAdapter pagerAdapter = this.FlutterError;
        if (pagerAdapter != null && pagerAdapter.ColorUtilsCompanion() > 0) {
            if (!z2 && this.IsEnabledMessage == i && this.IPostMessageServiceDefault.size() != 0) {
                if (this.read) {
                    this.read = false;
                    return;
                }
                return;
            }
            if (i < 0) {
                i = 0;
            } else if (i >= this.FlutterError.ColorUtilsCompanion()) {
                i = this.FlutterError.ColorUtilsCompanion() - 1;
            }
            int i3 = this.ITrustedWebActivityCallback_Parcel;
            int i4 = this.IsEnabledMessage;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.IPostMessageServiceDefault.size(); i5++) {
                    this.IPostMessageServiceDefault.get(i5).ColorUtils = true;
                }
            }
            boolean z3 = this.IsEnabledMessage != i;
            if (this.ICustomTabsCallbackStubProxy) {
                this.IsEnabledMessage = i;
                if (z3) {
                    ColorUtils(i);
                }
                requestLayout();
                return;
            }
            FlutterError(i);
            IsEnabledMessageCompanion(i, z, i2, z3);
            return;
        }
        if (this.read) {
            this.read = false;
        }
    }

    private void IsEnabledMessageCompanion(int i, boolean z, int i2, boolean z2) {
        int scrollX;
        int iAbs;
        ItemInfo itemInfoWakelockPlusApiCompanion = WakelockPlusApiCompanion(i);
        int measuredWidth = itemInfoWakelockPlusApiCompanion != null ? (int) (((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) * Math.max(this.ICustomTabsServiceDefault, Math.min(itemInfoWakelockPlusApiCompanion.IsEnabledMessage, this.IPostMessageService_Parcel))) : 0;
        if (!z) {
            if (z2) {
                ColorUtils(i);
            }
            FlutterError(false);
            scrollTo(measuredWidth, 0);
            IsEnabledMessage(measuredWidth);
            return;
        }
        if (getChildCount() != 0) {
            Scroller scroller = this.INotificationSideChannel_Parcel;
            if (scroller != null && !scroller.isFinished()) {
                scrollX = this.IEngagementSignalsCallbackStubProxy ? this.INotificationSideChannel_Parcel.getCurrX() : this.INotificationSideChannel_Parcel.getStartX();
                this.INotificationSideChannel_Parcel.abortAnimation();
                if (this.read) {
                    this.read = false;
                }
            } else {
                scrollX = getScrollX();
            }
            int i3 = scrollX;
            int scrollY = getScrollY();
            int i4 = measuredWidth - i3;
            int i5 = 0 - scrollY;
            if (i4 == 0 && i5 == 0) {
                FlutterError(false);
                FlutterError(this.IsEnabledMessage);
                IsEnabledMessageCompanion(0);
            } else {
                if (!this.read) {
                    this.read = true;
                }
                IsEnabledMessageCompanion(2);
                int measuredWidth2 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                int i6 = measuredWidth2 / 2;
                float f = measuredWidth2;
                float f2 = i6;
                float fSin = (float) Math.sin((Math.min(1.0f, (Math.abs(i4) * 1.0f) / f) - 0.5f) * 0.47123894f);
                int iAbs2 = Math.abs(i2);
                if (iAbs2 > 0) {
                    iAbs = Math.round(Math.abs((f2 + (fSin * f2)) / iAbs2) * 1000.0f) * 4;
                } else {
                    iAbs = (int) (((Math.abs(i4) / ((f * 1.0f) + this.ITrustedWebActivityCallbackStubProxy)) + 1.0f) * 100.0f);
                }
                int iMin = Math.min(iAbs, 600);
                this.IEngagementSignalsCallbackStubProxy = false;
                this.INotificationSideChannel_Parcel.startScroll(i3, scrollY, i4, i5, iMin);
                ViewCompat.IPostMessageServiceStubProxy(this);
            }
        } else if (this.read) {
            this.read = false;
        }
        if (z2) {
            ColorUtils(i);
        }
    }

    public void setPageTransformer(boolean z, PageTransformer pageTransformer) {
        setPageTransformer(z, pageTransformer, 2);
    }

    public void setPageTransformer(boolean z, PageTransformer pageTransformer, int i) {
        boolean z2 = pageTransformer != null;
        boolean z3 = z2 != (this.INotificationSideChannelDefault != null);
        this.INotificationSideChannelDefault = pageTransformer;
        setChildrenDrawingOrderEnabled(z2);
        if (z2) {
            this.ICustomTabsCallbackDefault = z ? 2 : 1;
            this.ITrustedWebActivityServiceStubProxy = i;
        } else {
            this.ICustomTabsCallbackDefault = 0;
        }
        if (z3) {
            FlutterError(this.IsEnabledMessage);
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        if (this.ICustomTabsCallbackDefault == 2) {
            i2 = (i - 1) - i2;
        }
        return ((LayoutParams) this.CoroutineDebuggingKt.get(i2).getLayoutParams()).IsEnabledMessage;
    }

    public void setOffscreenPageLimit(int i) {
        if (i <= 0) {
            i = 1;
        }
        if (i != this.ITrustedWebActivityCallback_Parcel) {
            this.ITrustedWebActivityCallback_Parcel = i;
            FlutterError(this.IsEnabledMessage);
        }
    }

    public void setPageMargin(int i) {
        int i2 = this.ITrustedWebActivityCallbackStubProxy;
        this.ITrustedWebActivityCallbackStubProxy = i;
        int width = getWidth();
        ColorUtilsCompanion(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.ITrustedWebActivityCallbackDefault = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(ContextCompat.getDrawable(getContext(), i));
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.ITrustedWebActivityCallbackDefault;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.ITrustedWebActivityCallbackDefault;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    private ItemInfo IsEnabledMessageCompanion(int i, int i2) {
        ItemInfo itemInfo = new ItemInfo();
        itemInfo.ColorUtilsCompanion = i;
        itemInfo.FlutterError = this.FlutterError.IsEnabledMessageCompanion(this, i);
        itemInfo.IsEnabledMessageCompanion = PagerAdapter.FlutterError();
        if (i2 < 0 || i2 >= this.IPostMessageServiceDefault.size()) {
            this.IPostMessageServiceDefault.add(itemInfo);
        } else {
            this.IPostMessageServiceDefault.add(i2, itemInfo);
        }
        return itemInfo;
    }

    final void ColorUtils() {
        int iColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion();
        this.ICustomTabsCallbackStub = iColorUtilsCompanion;
        boolean z = this.IPostMessageServiceDefault.size() < (this.ITrustedWebActivityCallback_Parcel * 2) + 1 && this.IPostMessageServiceDefault.size() < iColorUtilsCompanion;
        int i = this.IsEnabledMessage;
        for (int i2 = 0; i2 < this.IPostMessageServiceDefault.size(); i2++) {
            Object obj = this.IPostMessageServiceDefault.get(i2).FlutterError;
        }
        Collections.sort(this.IPostMessageServiceDefault, ToggleMessageCompanion);
        if (z) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i3).getLayoutParams();
                if (!layoutParams.IsEnabledMessageCompanion) {
                    layoutParams.ToggleMessageCompanion = 0.0f;
                }
            }
            FlutterError(i, false, true, 0);
            requestLayout();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0104 A[PHI: r7 r10 r15
      0x0104: PHI (r7v7 int) = (r7v6 int), (r7v5 int), (r7v10 int) binds: [B:62:0x00f9, B:59:0x00e3, B:53:0x00cd] A[DONT_GENERATE, DONT_INLINE]
      0x0104: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v12 int) binds: [B:62:0x00f9, B:59:0x00e3, B:53:0x00cd] A[DONT_GENERATE, DONT_INLINE]
      0x0104: PHI (r15v7 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:62:0x00f9, B:59:0x00e3, B:53:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void FlutterError(int r18) {
        /*
            Method dump skipped, instruction units count: 620
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.FlutterError(int):void");
    }

    private void FlutterError() {
        if (this.ICustomTabsCallbackDefault != 0) {
            ArrayList<View> arrayList = this.CoroutineDebuggingKt;
            if (arrayList == null) {
                this.CoroutineDebuggingKt = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.CoroutineDebuggingKt.add(getChildAt(i));
            }
            Collections.sort(this.CoroutineDebuggingKt, WakelockPlusApi);
        }
    }

    private void ColorUtils(ItemInfo itemInfo, int i, ItemInfo itemInfo2) {
        ItemInfo itemInfo3;
        ItemInfo itemInfo4;
        int iColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion();
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        float f = measuredWidth > 0 ? this.ITrustedWebActivityCallbackStubProxy / measuredWidth : 0.0f;
        if (itemInfo2 != null) {
            int i2 = itemInfo2.ColorUtilsCompanion;
            if (i2 < itemInfo.ColorUtilsCompanion) {
                float fFlutterError = itemInfo2.IsEnabledMessage + itemInfo2.IsEnabledMessageCompanion + f;
                int i3 = i2 + 1;
                int i4 = 0;
                while (i3 <= itemInfo.ColorUtilsCompanion && i4 < this.IPostMessageServiceDefault.size()) {
                    ItemInfo itemInfo5 = this.IPostMessageServiceDefault.get(i4);
                    while (true) {
                        itemInfo4 = itemInfo5;
                        if (i3 <= itemInfo4.ColorUtilsCompanion || i4 >= this.IPostMessageServiceDefault.size() - 1) {
                            break;
                        }
                        i4++;
                        itemInfo5 = this.IPostMessageServiceDefault.get(i4);
                    }
                    while (i3 < itemInfo4.ColorUtilsCompanion) {
                        fFlutterError += PagerAdapter.FlutterError() + f;
                        i3++;
                    }
                    itemInfo4.IsEnabledMessage = fFlutterError;
                    fFlutterError += itemInfo4.IsEnabledMessageCompanion + f;
                    i3++;
                }
            } else if (i2 > itemInfo.ColorUtilsCompanion) {
                int size = this.IPostMessageServiceDefault.size() - 1;
                float fFlutterError2 = itemInfo2.IsEnabledMessage;
                while (true) {
                    i2--;
                    if (i2 < itemInfo.ColorUtilsCompanion || size < 0) {
                        break;
                    }
                    ItemInfo itemInfo6 = this.IPostMessageServiceDefault.get(size);
                    while (true) {
                        itemInfo3 = itemInfo6;
                        if (i2 >= itemInfo3.ColorUtilsCompanion || size <= 0) {
                            break;
                        }
                        size--;
                        itemInfo6 = this.IPostMessageServiceDefault.get(size);
                    }
                    while (i2 > itemInfo3.ColorUtilsCompanion) {
                        fFlutterError2 -= PagerAdapter.FlutterError() + f;
                        i2--;
                    }
                    fFlutterError2 -= itemInfo3.IsEnabledMessageCompanion + f;
                    itemInfo3.IsEnabledMessage = fFlutterError2;
                }
            }
        }
        int size2 = this.IPostMessageServiceDefault.size();
        float fFlutterError3 = itemInfo.IsEnabledMessage;
        int i5 = itemInfo.ColorUtilsCompanion - 1;
        this.ICustomTabsServiceDefault = itemInfo.ColorUtilsCompanion == 0 ? itemInfo.IsEnabledMessage : -3.4028235E38f;
        int i6 = iColorUtilsCompanion - 1;
        this.IPostMessageService_Parcel = itemInfo.ColorUtilsCompanion == i6 ? (itemInfo.IsEnabledMessage + itemInfo.IsEnabledMessageCompanion) - 1.0f : Float.MAX_VALUE;
        int i7 = i - 1;
        while (i7 >= 0) {
            ItemInfo itemInfo7 = this.IPostMessageServiceDefault.get(i7);
            while (i5 > itemInfo7.ColorUtilsCompanion) {
                fFlutterError3 -= PagerAdapter.FlutterError() + f;
                i5--;
            }
            fFlutterError3 -= itemInfo7.IsEnabledMessageCompanion + f;
            itemInfo7.IsEnabledMessage = fFlutterError3;
            if (itemInfo7.ColorUtilsCompanion == 0) {
                this.ICustomTabsServiceDefault = fFlutterError3;
            }
            i7--;
            i5--;
        }
        float fFlutterError4 = itemInfo.IsEnabledMessage + itemInfo.IsEnabledMessageCompanion + f;
        int i8 = itemInfo.ColorUtilsCompanion + 1;
        int i9 = i + 1;
        while (i9 < size2) {
            ItemInfo itemInfo8 = this.IPostMessageServiceDefault.get(i9);
            while (i8 < itemInfo8.ColorUtilsCompanion) {
                fFlutterError4 += PagerAdapter.FlutterError() + f;
                i8++;
            }
            if (itemInfo8.ColorUtilsCompanion == i6) {
                this.IPostMessageService_Parcel = (itemInfo8.IsEnabledMessageCompanion + fFlutterError4) - 1.0f;
            }
            itemInfo8.IsEnabledMessage = fFlutterError4;
            fFlutterError4 += itemInfo8.IsEnabledMessageCompanion + f;
            i9++;
            i8++;
        }
        this.ITrustedWebActivityServiceDefault = false;
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.viewpager.widget.ViewPager.SavedState.1
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Object createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final /* synthetic */ SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ Object[] newArray(int i) {
                return new SavedState[i];
            }
        };
        Parcelable adapterState;
        ClassLoader loader;
        int position;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.position);
            parcel.writeParcelable(this.adapterState, i);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("FragmentPager.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" position=");
            sb.append(this.position);
            sb.append("}");
            return sb.toString();
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.position = parcel.readInt();
            this.adapterState = parcel.readParcelable(classLoader);
            this.loader = classLoader;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.position = this.IsEnabledMessage;
        PagerAdapter pagerAdapter = this.FlutterError;
        if (pagerAdapter != null) {
            savedState.adapterState = pagerAdapter.ColorUtils();
        }
        return savedState;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        PagerAdapter pagerAdapter = this.FlutterError;
        if (pagerAdapter != null) {
            pagerAdapter.FlutterError(savedState.adapterState, savedState.loader);
            FlutterError(savedState.position, false, true, 0);
        } else {
            this.INotificationSideChannelStub = savedState.position;
            this.INotificationSideChannel = savedState.adapterState;
            this.ITrustedWebActivityService_Parcel = savedState.loader;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        layoutParams2.IsEnabledMessageCompanion |= view.getClass().getAnnotation(DecorView.class) != null;
        if (this.ICustomTabsService_Parcel) {
            if (layoutParams2 != null && layoutParams2.IsEnabledMessageCompanion) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            layoutParams2.ColorUtils = true;
            addViewInLayout(view, i, layoutParams);
            return;
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.ICustomTabsService_Parcel) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    private ItemInfo FlutterError(View view) {
        for (int i = 0; i < this.IPostMessageServiceDefault.size(); i++) {
            ItemInfo itemInfo = this.IPostMessageServiceDefault.get(i);
            if (this.FlutterError.ColorUtilsCompanion(view, itemInfo.FlutterError)) {
                return itemInfo;
            }
        }
        return null;
    }

    private ItemInfo ColorUtils(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent != this) {
                if (parent == null || !(parent instanceof View)) {
                    return null;
                }
                view = (View) parent;
            } else {
                return FlutterError(view);
            }
        }
    }

    private ItemInfo WakelockPlusApiCompanion(int i) {
        for (int i2 = 0; i2 < this.IPostMessageServiceDefault.size(); i2++) {
            ItemInfo itemInfo = this.IPostMessageServiceDefault.get(i2);
            if (itemInfo.ColorUtilsCompanion == i) {
                return itemInfo;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.ICustomTabsCallbackStubProxy = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        LayoutParams layoutParams;
        LayoutParams layoutParams2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z = false;
        setMeasuredDimension(getDefaultSize(0, i), getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.IEngagementSignalsCallback = Math.min(measuredWidth / 10, this.ICustomTabsCallback);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i7 = 0;
        while (true) {
            boolean z2 = true;
            int i8 = 1073741824;
            if (i7 >= childCount) {
                break;
            }
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8 && (layoutParams2 = (LayoutParams) childAt.getLayoutParams()) != null && layoutParams2.IsEnabledMessageCompanion) {
                int i9 = layoutParams2.ColorUtilsCompanion & 7;
                int i10 = layoutParams2.ColorUtilsCompanion & 112;
                boolean z3 = (i10 == 48 || i10 == 80) ? true : z;
                if (i9 != 3 && i9 != 5) {
                    z2 = z;
                }
                int i11 = Integer.MIN_VALUE;
                if (z3) {
                    i3 = Integer.MIN_VALUE;
                    i11 = 1073741824;
                } else {
                    i3 = z2 ? 1073741824 : Integer.MIN_VALUE;
                }
                if (layoutParams2.width != -2) {
                    i5 = layoutParams2.width != -1 ? layoutParams2.width : paddingLeft;
                    i4 = 1073741824;
                } else {
                    i4 = i11;
                    i5 = paddingLeft;
                }
                if (layoutParams2.height != -2) {
                    i6 = layoutParams2.height != -1 ? layoutParams2.height : measuredHeight;
                } else {
                    i6 = measuredHeight;
                    i8 = i3;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i5, i4), View.MeasureSpec.makeMeasureSpec(i6, i8));
                if (z3) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z2) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i7++;
            z = false;
        }
        this.WakelockPlusApiCompanioncodec2 = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.ICustomTabsService_Parcel = true;
        FlutterError(this.IsEnabledMessage);
        this.ICustomTabsService_Parcel = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((layoutParams = (LayoutParams) childAt2.getLayoutParams()) == null || !layoutParams.IsEnabledMessageCompanion)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * layoutParams.ToggleMessageCompanion), 1073741824), this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.ITrustedWebActivityCallbackStubProxy;
            ColorUtilsCompanion(i, i3, i5, i5);
        }
    }

    private void ColorUtilsCompanion(int i, int i2, int i3, int i4) {
        if (i2 > 0 && !this.IPostMessageServiceDefault.isEmpty()) {
            if (!this.INotificationSideChannel_Parcel.isFinished()) {
                this.INotificationSideChannel_Parcel.setFinalX(this.IsEnabledMessage * ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()));
                return;
            }
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - paddingLeft) - paddingRight) + i3)), getScrollY());
            return;
        }
        ItemInfo itemInfoWakelockPlusApiCompanion = WakelockPlusApiCompanion(this.IsEnabledMessage);
        int iMin = (int) ((itemInfoWakelockPlusApiCompanion != null ? Math.min(itemInfoWakelockPlusApiCompanion.IsEnabledMessage, this.IPostMessageService_Parcel) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            FlutterError(false);
            scrollTo(iMin, getScrollY());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        ItemInfo itemInfoFlutterError;
        int iMax;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.IsEnabledMessageCompanion) {
                    int i9 = layoutParams.ColorUtilsCompanion & 7;
                    int i10 = layoutParams.ColorUtilsCompanion & 112;
                    if (i9 == 1) {
                        iMax = Math.max((i5 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    } else if (i9 == 3) {
                        iMax = paddingLeft;
                        paddingLeft = childAt.getMeasuredWidth() + paddingLeft;
                    } else if (i9 != 5) {
                        iMax = paddingLeft;
                    } else {
                        iMax = (i5 - paddingRight) - childAt.getMeasuredWidth();
                        paddingRight += childAt.getMeasuredWidth();
                    }
                    if (i10 == 16) {
                        iMax2 = Math.max((i6 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    } else {
                        if (i10 == 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i10 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i6 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i11 = iMax + scrollX;
                        childAt.layout(i11, paddingTop, childAt.getMeasuredWidth() + i11, paddingTop + childAt.getMeasuredHeight());
                        i7++;
                        paddingTop = measuredHeight;
                    }
                    int i12 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i12;
                    int i112 = iMax + scrollX;
                    childAt.layout(i112, paddingTop, childAt.getMeasuredWidth() + i112, paddingTop + childAt.getMeasuredHeight());
                    i7++;
                    paddingTop = measuredHeight;
                }
            }
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt2 = getChildAt(i13);
            if (childAt2.getVisibility() != 8) {
                LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                if (!layoutParams2.IsEnabledMessageCompanion && (itemInfoFlutterError = FlutterError(childAt2)) != null) {
                    float f = (i5 - paddingLeft) - paddingRight;
                    int i14 = ((int) (itemInfoFlutterError.IsEnabledMessage * f)) + paddingLeft;
                    if (layoutParams2.ColorUtils) {
                        layoutParams2.ColorUtils = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f * layoutParams2.ToggleMessageCompanion), 1073741824), View.MeasureSpec.makeMeasureSpec((i6 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i14, paddingTop, childAt2.getMeasuredWidth() + i14, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.AudioAttributesImplApi26Parcelizer = paddingTop;
        this.WakelockPlusApiCodec = i6 - paddingBottom;
        this._CREATION = i7;
        if (this.ICustomTabsCallbackStubProxy) {
            z2 = false;
            IsEnabledMessageCompanion(this.IsEnabledMessage, false, 0, false);
        } else {
            z2 = false;
        }
        this.ICustomTabsCallbackStubProxy = z2;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.IEngagementSignalsCallbackStubProxy = true;
        if (!this.INotificationSideChannel_Parcel.isFinished() && this.INotificationSideChannel_Parcel.computeScrollOffset()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.INotificationSideChannel_Parcel.getCurrX();
            int currY = this.INotificationSideChannel_Parcel.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
                if (!IsEnabledMessage(currX)) {
                    this.INotificationSideChannel_Parcel.abortAnimation();
                    scrollTo(0, currY);
                }
            }
            ViewCompat.IPostMessageServiceStubProxy(this);
            return;
        }
        FlutterError(true);
    }

    private boolean IsEnabledMessage(int i) {
        if (this.IPostMessageServiceDefault.size() == 0) {
            if (this.ICustomTabsCallbackStubProxy) {
                return false;
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
            IsEnabledMessage(0, 0.0f, 0);
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        ItemInfo itemInfoColorUtilsCompanion = ColorUtilsCompanion();
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int i2 = this.ITrustedWebActivityCallbackStubProxy;
        float f = measuredWidth;
        int i3 = itemInfoColorUtilsCompanion.ColorUtilsCompanion;
        float f2 = ((i / f) - itemInfoColorUtilsCompanion.IsEnabledMessage) / (itemInfoColorUtilsCompanion.IsEnabledMessageCompanion + (i2 / f));
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
        IsEnabledMessage(i3, f2, (int) ((measuredWidth + i2) * f2));
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void IsEnabledMessage(int r13, float r14, int r15) {
        /*
            r12 = this;
            int r0 = r12._CREATION
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L6a
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = r1
        L1b:
            if (r7 >= r6) goto L6a
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            androidx.viewpager.widget.ViewPager$LayoutParams r9 = (androidx.viewpager.widget.ViewPager.LayoutParams) r9
            boolean r10 = r9.IsEnabledMessageCompanion
            if (r10 == 0) goto L67
            int r9 = r9.ColorUtilsCompanion
            r9 = r9 & 7
            if (r9 == r2) goto L4c
            r10 = 3
            if (r9 == r10) goto L46
            r10 = 5
            if (r9 == r10) goto L39
            r9 = r3
            goto L5b
        L39:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r4 = r4 + r10
            goto L58
        L46:
            int r9 = r8.getWidth()
            int r9 = r9 + r3
            goto L5b
        L4c:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
        L58:
            r11 = r9
            r9 = r3
            r3 = r11
        L5b:
            int r3 = r3 + r0
            int r10 = r8.getLeft()
            int r3 = r3 - r10
            if (r3 == 0) goto L66
            r8.offsetLeftAndRight(r3)
        L66:
            r3 = r9
        L67:
            int r7 = r7 + 1
            goto L1b
        L6a:
            r12.IsEnabledMessageCompanion(r13, r14, r15)
            androidx.viewpager.widget.ViewPager$PageTransformer r13 = r12.INotificationSideChannelDefault
            if (r13 == 0) goto La7
            int r13 = r12.getScrollX()
            int r14 = r12.getChildCount()
        L79:
            if (r1 >= r14) goto La7
            android.view.View r15 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r0 = r15.getLayoutParams()
            androidx.viewpager.widget.ViewPager$LayoutParams r0 = (androidx.viewpager.widget.ViewPager.LayoutParams) r0
            boolean r0 = r0.IsEnabledMessageCompanion
            if (r0 != 0) goto La4
            int r0 = r15.getLeft()
            int r0 = r0 - r13
            float r0 = (float) r0
            int r3 = r12.getMeasuredWidth()
            int r4 = r12.getPaddingLeft()
            int r3 = r3 - r4
            int r4 = r12.getPaddingRight()
            int r3 = r3 - r4
            float r3 = (float) r3
            float r0 = r0 / r3
            androidx.viewpager.widget.ViewPager$PageTransformer r3 = r12.INotificationSideChannelDefault
            r3.IsEnabledMessageCompanion(r15, r0)
        La4:
            int r1 = r1 + 1
            goto L79
        La7:
            r12.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.IsEnabledMessage(int, float, int):void");
    }

    private void IsEnabledMessageCompanion(int i, float f, int i2) {
        OnPageChangeListener onPageChangeListener = this.ITrustedWebActivityService;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(i, f, i2);
        }
        List<OnPageChangeListener> list = this.WakelockPlusApiCompanion;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                OnPageChangeListener onPageChangeListener2 = this.WakelockPlusApiCompanion.get(i3);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.onPageScrolled(i, f, i2);
                }
            }
        }
        OnPageChangeListener onPageChangeListener3 = this.ColorUtils;
        if (onPageChangeListener3 != null) {
            onPageChangeListener3.onPageScrolled(i, f, i2);
        }
    }

    private void ColorUtils(int i) {
        OnPageChangeListener onPageChangeListener = this.ITrustedWebActivityService;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(i);
        }
        List<OnPageChangeListener> list = this.WakelockPlusApiCompanion;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                OnPageChangeListener onPageChangeListener2 = this.WakelockPlusApiCompanion.get(i2);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.onPageSelected(i);
                }
            }
        }
        OnPageChangeListener onPageChangeListener3 = this.ColorUtils;
        if (onPageChangeListener3 != null) {
            onPageChangeListener3.onPageSelected(i);
        }
    }

    private void ColorUtilsCompanion(int i) {
        OnPageChangeListener onPageChangeListener = this.ITrustedWebActivityService;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i);
        }
        List<OnPageChangeListener> list = this.WakelockPlusApiCompanion;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                OnPageChangeListener onPageChangeListener2 = this.WakelockPlusApiCompanion.get(i2);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.onPageScrollStateChanged(i);
                }
            }
        }
        OnPageChangeListener onPageChangeListener3 = this.ColorUtils;
        if (onPageChangeListener3 != null) {
            onPageChangeListener3.onPageScrollStateChanged(i);
        }
    }

    private void ColorUtilsCompanion(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setLayerType(z ? this.ITrustedWebActivityServiceStubProxy : 0, null);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            IsEnabledMessage();
            return false;
        }
        if (action != 0) {
            if (this.ICustomTabsServiceStub) {
                return true;
            }
            if (this.IEngagementSignalsCallbackStub) {
                return false;
            }
        }
        if (action == 0) {
            float x2 = motionEvent.getX();
            this.IEngagementSignalsCallbackDefault = x2;
            this.IEngagementSignalsCallback_Parcel = x2;
            float y = motionEvent.getY();
            this.ICustomTabsServiceStubProxy = y;
            this.IPostMessageService = y;
            this.ToggleMessage = motionEvent.getPointerId(0);
            this.IEngagementSignalsCallbackStub = false;
            this.IEngagementSignalsCallbackStubProxy = true;
            this.INotificationSideChannel_Parcel.computeScrollOffset();
            if (this.INotificationSideChannelStubProxy == 2 && Math.abs(this.INotificationSideChannel_Parcel.getFinalX() - this.INotificationSideChannel_Parcel.getCurrX()) > this.ArtificialStackFrames) {
                this.INotificationSideChannel_Parcel.abortAnimation();
                this.ITrustedWebActivityServiceStub = false;
                FlutterError(this.IsEnabledMessage);
                this.ICustomTabsServiceStub = true;
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                IsEnabledMessageCompanion(1);
            } else {
                FlutterError(false);
                this.ICustomTabsServiceStub = false;
            }
        } else if (action == 2) {
            int i = this.ToggleMessage;
            if (i != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i);
                float x3 = motionEvent.getX(iFindPointerIndex);
                float f = x3 - this.IEngagementSignalsCallback_Parcel;
                float fAbs = Math.abs(f);
                float y2 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y2 - this.ICustomTabsServiceStubProxy);
                if (f != 0.0f) {
                    float f2 = this.IEngagementSignalsCallback_Parcel;
                    if ((f2 >= this.IEngagementSignalsCallback || f <= 0.0f) && ((f2 <= getWidth() - this.IEngagementSignalsCallback || f >= 0.0f) && ColorUtilsCompanion(this, false, (int) f, (int) x3, (int) y2))) {
                        this.IEngagementSignalsCallback_Parcel = x3;
                        this.IPostMessageService = y2;
                        this.IEngagementSignalsCallbackStub = true;
                        return false;
                    }
                }
                float f3 = this.write;
                if (fAbs > f3 && fAbs * 0.5f > fAbs2) {
                    this.ICustomTabsServiceStub = true;
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                    IsEnabledMessageCompanion(1);
                    float f4 = this.IEngagementSignalsCallbackDefault;
                    float f5 = this.write;
                    this.IEngagementSignalsCallback_Parcel = f > 0.0f ? f4 + f5 : f4 - f5;
                    this.IPostMessageService = y2;
                    if (!this.read) {
                        this.read = true;
                    }
                } else if (fAbs2 > f3) {
                    this.IEngagementSignalsCallbackStub = true;
                }
                if (this.ICustomTabsServiceStub && ColorUtils(x3)) {
                    ViewCompat.IPostMessageServiceStubProxy(this);
                }
            }
        } else if (action == 6) {
            FlutterError(motionEvent);
        }
        if (this.AudioAttributesCompatParcelizer == null) {
            this.AudioAttributesCompatParcelizer = VelocityTracker.obtain();
        }
        this.AudioAttributesCompatParcelizer.addMovement(motionEvent);
        return this.ICustomTabsServiceStub;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0191  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instruction units count: 441
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    private boolean IsEnabledMessage() {
        this.ToggleMessage = -1;
        this.ICustomTabsServiceStub = false;
        this.IEngagementSignalsCallbackStub = false;
        VelocityTracker velocityTracker = this.AudioAttributesCompatParcelizer;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.AudioAttributesCompatParcelizer = null;
        }
        this.IPostMessageServiceStub.onRelease();
        this.RemoteActionCompatParcelizer.onRelease();
        return this.IPostMessageServiceStub.isFinished() || this.RemoteActionCompatParcelizer.isFinished();
    }

    private boolean ColorUtils(float f) {
        boolean z;
        boolean z2;
        float f2 = this.IEngagementSignalsCallback_Parcel;
        this.IEngagementSignalsCallback_Parcel = f;
        float scrollX = getScrollX() + (f2 - f);
        float measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        float f3 = this.ICustomTabsServiceDefault * measuredWidth;
        float f4 = this.IPostMessageService_Parcel * measuredWidth;
        boolean z3 = false;
        ItemInfo itemInfo = this.IPostMessageServiceDefault.get(0);
        ArrayList<ItemInfo> arrayList = this.IPostMessageServiceDefault;
        ItemInfo itemInfo2 = arrayList.get(arrayList.size() - 1);
        if (itemInfo.ColorUtilsCompanion != 0) {
            f3 = itemInfo.IsEnabledMessage * measuredWidth;
            z = false;
        } else {
            z = true;
        }
        if (itemInfo2.ColorUtilsCompanion != this.FlutterError.ColorUtilsCompanion() - 1) {
            f4 = itemInfo2.IsEnabledMessage * measuredWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.IPostMessageServiceStub.onPull(Math.abs(f3 - scrollX) / measuredWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.RemoteActionCompatParcelizer.onPull(Math.abs(scrollX - f4) / measuredWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.IEngagementSignalsCallback_Parcel += scrollX - i;
        scrollTo(i, getScrollY());
        IsEnabledMessage(i);
        return z3;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean zDraw;
        PagerAdapter pagerAdapter;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        if (overScrollMode == 0 || (overScrollMode == 1 && (pagerAdapter = this.FlutterError) != null && pagerAdapter.ColorUtilsCompanion() > 1)) {
            if (this.IPostMessageServiceStub.isFinished()) {
                zDraw = false;
            } else {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.ICustomTabsServiceDefault * width);
                this.IPostMessageServiceStub.setSize(height, width);
                zDraw = this.IPostMessageServiceStub.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.RemoteActionCompatParcelizer.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = getHeight();
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.IPostMessageService_Parcel + 1.0f)) * width2);
                this.RemoteActionCompatParcelizer.setSize((height2 - paddingTop) - paddingBottom, width2);
                zDraw |= this.RemoteActionCompatParcelizer.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
            if (zDraw) {
                ViewCompat.IPostMessageServiceStubProxy(this);
                return;
            }
            return;
        }
        this.IPostMessageServiceStub.finish();
        this.RemoteActionCompatParcelizer.finish();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        super.onDraw(canvas);
        if (this.ITrustedWebActivityCallbackStubProxy <= 0 || this.ITrustedWebActivityCallbackDefault == null || this.IPostMessageServiceDefault.size() <= 0 || this.FlutterError == null) {
            return;
        }
        int scrollX = getScrollX();
        float width = getWidth();
        float f4 = this.ITrustedWebActivityCallbackStubProxy / width;
        int i = 0;
        ItemInfo itemInfo = this.IPostMessageServiceDefault.get(0);
        float f5 = itemInfo.IsEnabledMessage;
        int size = this.IPostMessageServiceDefault.size();
        int i2 = itemInfo.ColorUtilsCompanion;
        int i3 = this.IPostMessageServiceDefault.get(size - 1).ColorUtilsCompanion;
        while (i2 < i3) {
            while (i2 > itemInfo.ColorUtilsCompanion && i < size) {
                i++;
                itemInfo = this.IPostMessageServiceDefault.get(i);
            }
            if (i2 == itemInfo.ColorUtilsCompanion) {
                f = (itemInfo.IsEnabledMessage + itemInfo.IsEnabledMessageCompanion) * width;
                f2 = itemInfo.IsEnabledMessage + itemInfo.IsEnabledMessageCompanion + f4;
            } else {
                float f6 = f4 + 1.0f + f5;
                f = (f5 + 1.0f) * width;
                f2 = f6;
            }
            if (this.ITrustedWebActivityCallbackStubProxy + f > scrollX) {
                f3 = f4;
                this.ITrustedWebActivityCallbackDefault.setBounds(Math.round(f), this.AudioAttributesImplApi26Parcelizer, Math.round(this.ITrustedWebActivityCallbackStubProxy + f), this.WakelockPlusApiCodec);
                this.ITrustedWebActivityCallbackDefault.draw(canvas);
            } else {
                f3 = f4;
            }
            if (f > scrollX + r2) {
                return;
            }
            i2++;
            f5 = f2;
            f4 = f3;
        }
    }

    private void FlutterError(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.ToggleMessage) {
            int i = actionIndex == 0 ? 1 : 0;
            this.IEngagementSignalsCallback_Parcel = motionEvent.getX(i);
            this.ToggleMessage = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.AudioAttributesCompatParcelizer;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private boolean ColorUtilsCompanion(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom()) {
                    if (ColorUtilsCompanion(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                        return true;
                    }
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchKeyEvent(android.view.KeyEvent r5) {
        /*
            r4 = this;
            boolean r0 = super.dispatchKeyEvent(r5)
            r1 = 1
            if (r0 != 0) goto L5e
            int r0 = r5.getAction()
            if (r0 != 0) goto L5d
            int r0 = r5.getKeyCode()
            r2 = 21
            r3 = 2
            if (r0 == r2) goto L46
            r2 = 22
            if (r0 == r2) goto L34
            r2 = 61
            if (r0 != r2) goto L5d
            boolean r0 = r5.hasNoModifiers()
            if (r0 == 0) goto L29
            boolean r5 = r4.Messages_gKt(r3)
            goto L5b
        L29:
            boolean r5 = r5.hasModifiers(r1)
            if (r5 == 0) goto L5d
            boolean r5 = r4.Messages_gKt(r1)
            goto L5b
        L34:
            boolean r5 = r5.hasModifiers(r3)
            if (r5 == 0) goto L3f
            boolean r5 = r4.ToggleMessage()
            goto L5b
        L3f:
            r5 = 66
            boolean r5 = r4.Messages_gKt(r5)
            goto L5b
        L46:
            boolean r5 = r5.hasModifiers(r3)
            if (r5 == 0) goto L55
            int r5 = r4.IsEnabledMessage
            if (r5 <= 0) goto L5d
            int r5 = r5 - r1
            r4.setCurrentItem(r5, r1)
            goto L5e
        L55:
            r5 = 17
            boolean r5 = r4.Messages_gKt(r5)
        L5b:
            if (r5 != 0) goto L5e
        L5d:
            r1 = 0
        L5e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    private boolean Messages_gKt(int i) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        } else if (viewFindFocus != null) {
            for (ViewParent parent = viewFindFocus.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                if (parent == this) {
                    break;
                }
            }
            for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
            }
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        boolean zToggleMessage = false;
        if (viewFindNextFocus == null || viewFindNextFocus == viewFindFocus) {
            if (i == 17 || i == 1) {
                int i2 = this.IsEnabledMessage;
                if (i2 > 0) {
                    setCurrentItem(i2 - 1, true);
                    zToggleMessage = true;
                }
            } else if (i == 66 || i == 2) {
                zToggleMessage = ToggleMessage();
            }
        } else if (i == 17) {
            int i3 = IsEnabledMessage(this.IconCompatParcelizer, viewFindNextFocus).left;
            int i4 = IsEnabledMessage(this.IconCompatParcelizer, viewFindFocus).left;
            if (viewFindFocus != null && i3 >= i4) {
                int i5 = this.IsEnabledMessage;
                if (i5 > 0) {
                    setCurrentItem(i5 - 1, true);
                    zToggleMessage = true;
                }
            } else {
                zToggleMessage = viewFindNextFocus.requestFocus();
            }
        } else if (i == 66) {
            int i6 = IsEnabledMessage(this.IconCompatParcelizer, viewFindNextFocus).left;
            int i7 = IsEnabledMessage(this.IconCompatParcelizer, viewFindFocus).left;
            if (viewFindFocus != null && i6 <= i7) {
                zToggleMessage = ToggleMessage();
            } else {
                zToggleMessage = viewFindNextFocus.requestFocus();
            }
        }
        if (zToggleMessage) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return zToggleMessage;
    }

    private Rect IsEnabledMessage(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    private boolean ToggleMessage() {
        PagerAdapter pagerAdapter = this.FlutterError;
        if (pagerAdapter == null || this.IsEnabledMessage >= pagerAdapter.ColorUtilsCompanion() - 1) {
            return false;
        }
        setCurrentItem(this.IsEnabledMessage + 1, true);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        ItemInfo itemInfoFlutterError;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (itemInfoFlutterError = FlutterError(childAt)) != null && itemInfoFlutterError.ColorUtilsCompanion == this.IsEnabledMessage) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if (((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) || arrayList == null) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        ItemInfo itemInfoFlutterError;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (itemInfoFlutterError = FlutterError(childAt)) != null && itemInfoFlutterError.ColorUtilsCompanion == this.IsEnabledMessage) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        ItemInfo itemInfoFlutterError;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = childCount;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (itemInfoFlutterError = FlutterError(childAt)) != null && itemInfoFlutterError.ColorUtilsCompanion == this.IsEnabledMessage && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i4;
        }
        return false;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        ItemInfo itemInfoFlutterError;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (itemInfoFlutterError = FlutterError(childAt)) != null && itemInfoFlutterError.ColorUtilsCompanion == this.IsEnabledMessage && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: loaded from: classes6.dex */
    class MyAccessibilityDelegate extends AccessibilityDelegateCompat {
        MyAccessibilityDelegate() {
        }

        /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
        @Override // androidx.core.view.AccessibilityDelegateCompat
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onInitializeAccessibilityEvent(android.view.View r2, android.view.accessibility.AccessibilityEvent r3) {
            /*
                r1 = this;
                super.onInitializeAccessibilityEvent(r2, r3)
                java.lang.Class<androidx.viewpager.widget.ViewPager> r2 = androidx.viewpager.widget.ViewPager.class
                java.lang.String r2 = r2.getName()
                r3.setClassName(r2)
                androidx.viewpager.widget.ViewPager r2 = androidx.viewpager.widget.ViewPager.this
                androidx.viewpager.widget.PagerAdapter r2 = r2.FlutterError
                if (r2 == 0) goto L1d
                androidx.viewpager.widget.ViewPager r2 = androidx.viewpager.widget.ViewPager.this
                androidx.viewpager.widget.PagerAdapter r2 = r2.FlutterError
                int r2 = r2.ColorUtilsCompanion()
                r0 = 1
                if (r2 > r0) goto L1e
            L1d:
                r0 = 0
            L1e:
                r3.setScrollable(r0)
                int r2 = r3.getEventType()
                r0 = 4096(0x1000, float:5.74E-42)
                if (r2 != r0) goto L48
                androidx.viewpager.widget.ViewPager r2 = androidx.viewpager.widget.ViewPager.this
                androidx.viewpager.widget.PagerAdapter r2 = r2.FlutterError
                if (r2 == 0) goto L48
                androidx.viewpager.widget.ViewPager r2 = androidx.viewpager.widget.ViewPager.this
                androidx.viewpager.widget.PagerAdapter r2 = r2.FlutterError
                int r2 = r2.ColorUtilsCompanion()
                r3.setItemCount(r2)
                androidx.viewpager.widget.ViewPager r2 = androidx.viewpager.widget.ViewPager.this
                int r2 = r2.IsEnabledMessage
                r3.setFromIndex(r2)
                androidx.viewpager.widget.ViewPager r2 = androidx.viewpager.widget.ViewPager.this
                int r2 = r2.IsEnabledMessage
                r3.setToIndex(r2)
            L48:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.MyAccessibilityDelegate.onInitializeAccessibilityEvent(android.view.View, android.view.accessibility.AccessibilityEvent):void");
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.IsEnabledMessage(ViewPager.class.getName());
            accessibilityNodeInfoCompat._CREATION(ViewPager.this.FlutterError != null && ViewPager.this.FlutterError.ColorUtilsCompanion() > 1);
            if (ViewPager.this.canScrollHorizontally(1)) {
                accessibilityNodeInfoCompat.ColorUtils(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                accessibilityNodeInfoCompat.ColorUtils(8192);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            if (i == 4096) {
                if (!ViewPager.this.canScrollHorizontally(1)) {
                    return false;
                }
                ViewPager viewPager = ViewPager.this;
                viewPager.setCurrentItem(viewPager.IsEnabledMessage + 1);
                return true;
            }
            if (i != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                return false;
            }
            ViewPager viewPager2 = ViewPager.this;
            viewPager2.setCurrentItem(viewPager2.IsEnabledMessage - 1);
            return true;
        }
    }

    class PagerObserver extends DataSetObserver {
        PagerObserver() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.ColorUtils();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.ColorUtils();
        }
    }

    public static class LayoutParams extends ViewGroup.LayoutParams {
        boolean ColorUtils;
        public int ColorUtilsCompanion;
        int FlutterError;
        int IsEnabledMessage;
        public boolean IsEnabledMessageCompanion;
        float ToggleMessageCompanion;

        public LayoutParams() {
            super(-1, -1);
            this.ToggleMessageCompanion = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.ToggleMessageCompanion = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.IsEnabledMessageCompanion);
            this.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static class ViewPositionComparator implements Comparator<View> {
        ViewPositionComparator() {
        }

        @Override // java.util.Comparator
        public /* synthetic */ int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            if (layoutParams.IsEnabledMessageCompanion != layoutParams2.IsEnabledMessageCompanion) {
                return layoutParams.IsEnabledMessageCompanion ? 1 : -1;
            }
            return layoutParams.FlutterError - layoutParams2.FlutterError;
        }
    }

    private void FlutterError(boolean z) {
        boolean z2 = this.INotificationSideChannelStubProxy == 2;
        if (z2) {
            if (this.read) {
                this.read = false;
            }
            if (!this.INotificationSideChannel_Parcel.isFinished()) {
                this.INotificationSideChannel_Parcel.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.INotificationSideChannel_Parcel.getCurrX();
                int currY = this.INotificationSideChannel_Parcel.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        IsEnabledMessage(currX);
                    }
                }
            }
        }
        this.ITrustedWebActivityServiceStub = false;
        for (int i = 0; i < this.IPostMessageServiceDefault.size(); i++) {
            ItemInfo itemInfo = this.IPostMessageServiceDefault.get(i);
            if (itemInfo.ColorUtils) {
                itemInfo.ColorUtils = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                ViewCompat.ColorUtils(this, this._BOUNDARY);
            } else {
                this._BOUNDARY.run();
            }
        }
    }

    private ItemInfo ColorUtilsCompanion() {
        int i;
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        float f = 0.0f;
        float scrollX = measuredWidth > 0 ? getScrollX() / measuredWidth : 0.0f;
        float f2 = measuredWidth > 0 ? this.ITrustedWebActivityCallbackStubProxy / measuredWidth : 0.0f;
        int i2 = 0;
        boolean z = true;
        int i3 = -1;
        ItemInfo itemInfo = null;
        float f3 = 0.0f;
        while (i2 < this.IPostMessageServiceDefault.size()) {
            ItemInfo itemInfo2 = this.IPostMessageServiceDefault.get(i2);
            if (!z && itemInfo2.ColorUtilsCompanion != (i = i3 + 1)) {
                itemInfo2 = this.AudioAttributesImplApi21Parcelizer;
                itemInfo2.IsEnabledMessage = f + f3 + f2;
                itemInfo2.ColorUtilsCompanion = i;
                int i4 = itemInfo2.ColorUtilsCompanion;
                itemInfo2.IsEnabledMessageCompanion = PagerAdapter.FlutterError();
                i2--;
            }
            ItemInfo itemInfo3 = itemInfo2;
            f = itemInfo3.IsEnabledMessage;
            float f4 = itemInfo3.IsEnabledMessageCompanion;
            if (!z && scrollX < f) {
                return itemInfo;
            }
            if (scrollX < f4 + f + f2 || i2 == this.IPostMessageServiceDefault.size() - 1) {
                return itemInfo3;
            }
            i3 = itemInfo3.ColorUtilsCompanion;
            i2++;
            z = false;
            itemInfo = itemInfo3;
            f3 = itemInfo3.IsEnabledMessageCompanion;
        }
        return itemInfo;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.FlutterError == null) {
            return false;
        }
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) measuredWidth) * this.ICustomTabsServiceDefault)) : i > 0 && scrollX < ((int) (((float) measuredWidth) * this.IPostMessageService_Parcel));
    }

    public void setAdapter(PagerAdapter pagerAdapter) {
        PagerAdapter pagerAdapter2 = this.FlutterError;
        if (pagerAdapter2 != null) {
            synchronized (pagerAdapter2) {
                pagerAdapter2.FlutterError = null;
            }
            this.FlutterError.ColorUtils((ViewGroup) this);
            for (int i = 0; i < this.IPostMessageServiceDefault.size(); i++) {
                ItemInfo itemInfo = this.IPostMessageServiceDefault.get(i);
                this.FlutterError.ColorUtilsCompanion(itemInfo.ColorUtilsCompanion, itemInfo.FlutterError);
            }
            this.FlutterError.IsEnabledMessage();
            this.IPostMessageServiceDefault.clear();
            int i2 = 0;
            while (i2 < getChildCount()) {
                if (!((LayoutParams) getChildAt(i2).getLayoutParams()).IsEnabledMessageCompanion) {
                    removeViewAt(i2);
                    i2--;
                }
                i2++;
            }
            this.IsEnabledMessage = 0;
            scrollTo(0, 0);
        }
        PagerAdapter pagerAdapter3 = this.FlutterError;
        this.FlutterError = pagerAdapter;
        this.ICustomTabsCallbackStub = 0;
        if (pagerAdapter != null) {
            if (this.ITrustedWebActivityCallbackStub == null) {
                this.ITrustedWebActivityCallbackStub = new PagerObserver();
            }
            PagerAdapter pagerAdapter4 = this.FlutterError;
            PagerObserver pagerObserver = this.ITrustedWebActivityCallbackStub;
            synchronized (pagerAdapter4) {
                pagerAdapter4.FlutterError = pagerObserver;
            }
            this.ITrustedWebActivityServiceStub = false;
            boolean z = this.ICustomTabsCallbackStubProxy;
            this.ICustomTabsCallbackStubProxy = true;
            this.ICustomTabsCallbackStub = this.FlutterError.ColorUtilsCompanion();
            if (this.INotificationSideChannelStub >= 0) {
                this.FlutterError.FlutterError(this.INotificationSideChannel, this.ITrustedWebActivityService_Parcel);
                FlutterError(this.INotificationSideChannelStub, false, true, 0);
                this.INotificationSideChannelStub = -1;
                this.INotificationSideChannel = null;
                this.ITrustedWebActivityService_Parcel = null;
            } else if (z) {
                requestLayout();
            } else {
                FlutterError(this.IsEnabledMessage);
            }
        }
        List<OnAdapterChangeListener> list = this.ColorUtilsCompanion;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.ColorUtilsCompanion.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.ColorUtilsCompanion.get(i3).onAdapterChanged(this, pagerAdapter3, pagerAdapter);
        }
    }

    public void setCurrentItem(int i) {
        this.ITrustedWebActivityServiceStub = false;
        FlutterError(i, !this.ICustomTabsCallbackStubProxy, false, 0);
    }

    public void setCurrentItem(int i, boolean z) {
        this.ITrustedWebActivityServiceStub = false;
        FlutterError(i, z, false, 0);
    }

    @Deprecated
    public void setOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        this.ITrustedWebActivityService = onPageChangeListener;
    }
}
