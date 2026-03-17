package br.com.xp.components;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.core.os.ParcelableCompat;
import androidx.core.os.ParcelableCompatCreatorCallbacks;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.VelocityTrackerCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat;
import androidx.core.widget.EdgeEffectCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public class VerticalViewPager extends ViewGroup {
    private static int AudioAttributesImplBaseParcelizer = 1;
    private static int MediaBrowserCompatApi21Impl = 1;
    private static int MediaBrowserCompatCallbackHandler;
    private static int MediaBrowserCompatConnectionCallback;
    private int ArtificialStackFrames;
    private int AudioAttributesCompatParcelizer;
    private VelocityTracker AudioAttributesImplApi21Parcelizer;
    private EdgeEffectCompat AudioAttributesImplApi26Parcelizer;
    private int CoroutineDebuggingKt;
    private boolean FlutterError;
    private ArrayList<View> ICustomTabsCallback;
    private int ICustomTabsCallbackDefault;
    private int ICustomTabsCallbackStub;
    private float ICustomTabsCallbackStubProxy;
    private boolean ICustomTabsCallback_Parcel;
    private int ICustomTabsService;
    private boolean ICustomTabsServiceDefault;
    private int ICustomTabsServiceStub;
    private float ICustomTabsServiceStubProxy;
    private float ICustomTabsService_Parcel;
    private OnPageChangeListener IEngagementSignalsCallback;
    private boolean IEngagementSignalsCallbackDefault;
    private boolean IEngagementSignalsCallbackStub;
    private boolean IEngagementSignalsCallbackStubProxy;
    private float IEngagementSignalsCallback_Parcel;
    private Parcelable INotificationSideChannel;
    private boolean INotificationSideChannelDefault;
    private final ItemInfo INotificationSideChannelStub;
    private final Rect INotificationSideChannelStubProxy;
    private Method INotificationSideChannel_Parcel;
    private float IPostMessageService;
    private final ArrayList<ItemInfo> IPostMessageServiceDefault;
    private int IPostMessageServiceStub;
    private Drawable IPostMessageServiceStubProxy;
    private boolean IPostMessageService_Parcel;
    private int ITrustedWebActivityCallback;
    private float ITrustedWebActivityCallbackDefault;
    private OnPageChangeListener ITrustedWebActivityCallbackStub;
    private ViewPager.PageTransformer ITrustedWebActivityCallbackStubProxy;
    private int ITrustedWebActivityCallback_Parcel;
    private PagerObserver ITrustedWebActivityService;
    private int ITrustedWebActivityServiceDefault;
    private int ITrustedWebActivityServiceStub;
    private ClassLoader ITrustedWebActivityServiceStubProxy;
    private int ITrustedWebActivityService_Parcel;
    private OnPageHiddenListener IconCompatParcelizer;
    private int Messages_gKt;
    private boolean RemoteActionCompatParcelizer;
    private OnAdapterChangeListener ToggleMessage;
    private PagerAdapter ToggleMessageCompanion;
    private EdgeEffectCompat WakelockPlusApi;
    private int WakelockPlusApiCodec;
    private int WakelockPlusApiCompanion;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private int WakelockPlusApiCompanioncodec2;
    private final Runnable _BOUNDARY;
    private int _CREATION;
    private Scroller read;
    private int write;
    private static final int[] IsEnabledMessageCompanion = {R.attr.layout_gravity};
    private static final Comparator<ItemInfo> IsEnabledMessage = new Comparator<ItemInfo>() { // from class: br.com.xp.components.VerticalViewPager.1
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // java.util.Comparator
        public /* synthetic */ int compare(ItemInfo itemInfo, ItemInfo itemInfo2) {
            int i = 2 % 2;
            int i2 = ColorUtils + 63;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iFlutterError = FlutterError(itemInfo, itemInfo2);
            int i4 = ColorUtils + 39;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iFlutterError;
        }

        private static int FlutterError(ItemInfo itemInfo, ItemInfo itemInfo2) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 105;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int i4 = itemInfo.IsEnabledMessage - itemInfo2.IsEnabledMessage;
            int i5 = ColorUtils + 39;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }
    };
    private static final Interpolator ColorUtilsCompanion = new Interpolator() { // from class: br.com.xp.components.VerticalViewPager.2
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 31;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            float f2 = f - 1.0f;
            float f3 = (f2 * f2 * f2 * f2 * f2) + 1.0f;
            int i5 = i3 + 5;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 75 / 0;
            }
            return f3;
        }
    };
    private static final ViewPositionComparator ColorUtils = new ViewPositionComparator();

    interface Decor {
    }

    interface OnAdapterChangeListener {
    }

    public interface OnPageChangeListener {
    }

    public interface OnPageHiddenListener {
    }

    public static class SimpleOnPageChangeListener implements OnPageChangeListener {
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~(i3 | i7);
        int i9 = i2 | i8;
        int i10 = ~i2;
        int i11 = i8 | (~(i7 | i10));
        int i12 = (~(i7 | i2)) | (~(i10 | i4));
        int i13 = i4 + i2 + i6 + (513088896 * i5) + ((-1342203445) * i);
        int i14 = i13 * i13;
        int i15 = (665020156 * i4) + 661520384 + (1303681286 * i2) + ((-638661130) * i9) + (638661130 * i11) + (319330565 * i12) + (984350720 * i6) + ((-771751936) * i5) + (1382285312 * i) + ((-350355456) * i14);
        int i16 = ((i4 * (-363642324)) - 614971735) + (i2 * (-363641282)) + (i9 * (-1042)) + (i11 * 1042) + (i12 * 521) + (i6 * (-363641803)) + (i5 * (-2127225984)) + (i * (-1080704249)) + (i14 * (-1523187712));
        int i17 = 0;
        switch (i15 + (i16 * i16 * (-227409920))) {
            case 1:
                float fFloatValue = ((Number) objArr[0]).floatValue();
                int i18 = 2 % 2;
                int i19 = AudioAttributesImplBaseParcelizer + 59;
                MediaBrowserCompatCallbackHandler = i19 % 128;
                int i20 = i19 % 2;
                float fSin = (float) Math.sin((float) (((double) (fFloatValue - 0.5f)) * 0.4712389167638204d));
                int i21 = MediaBrowserCompatCallbackHandler + 25;
                AudioAttributesImplBaseParcelizer = i21 % 128;
                int i22 = i21 % 2;
                return Float.valueOf(fSin);
            case 2:
                return IsEnabledMessage(objArr);
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                VerticalViewPager verticalViewPager = (VerticalViewPager) objArr[0];
                int i23 = 2 % 2;
                int i24 = MediaBrowserCompatCallbackHandler + 59;
                AudioAttributesImplBaseParcelizer = i24 % 128;
                int i25 = i24 % 2;
                while (i17 < verticalViewPager.getChildCount()) {
                    int i26 = AudioAttributesImplBaseParcelizer + 69;
                    MediaBrowserCompatCallbackHandler = i26 % 128;
                    int i27 = i26 % 2;
                    if (!((LayoutParams) verticalViewPager.getChildAt(i17).getLayoutParams()).IsEnabledMessage) {
                        verticalViewPager.removeViewAt(i17);
                        i17--;
                        int i28 = MediaBrowserCompatCallbackHandler + 43;
                        AudioAttributesImplBaseParcelizer = i28 % 128;
                        int i29 = i28 % 2;
                    }
                    i17++;
                }
                return null;
            case 5:
                return ColorUtilsCompanion(objArr);
            case 6:
                return ColorUtils(objArr);
            case 7:
                return ToggleMessageCompanion(objArr);
            default:
                return FlutterError(objArr);
        }
    }

    static class ItemInfo {
        Object ColorUtils;
        float ColorUtilsCompanion;
        boolean FlutterError;
        int IsEnabledMessage;
        float IsEnabledMessageCompanion;

        ItemInfo() {
        }
    }

    static {
        int i = MediaBrowserCompatConnectionCallback + 43;
        MediaBrowserCompatApi21Impl = i % 128;
        if (i % 2 == 0) {
            int i2 = 18 / 0;
        }
    }

    public VerticalViewPager(Context context) {
        super(context);
        this.FlutterError = true;
        this.IPostMessageServiceDefault = new ArrayList<>();
        this.INotificationSideChannelStub = new ItemInfo();
        this.INotificationSideChannelStubProxy = new Rect();
        this.ITrustedWebActivityServiceStub = -1;
        this.INotificationSideChannel = null;
        this.ITrustedWebActivityServiceStubProxy = null;
        this.ICustomTabsCallbackStubProxy = -3.4028235E38f;
        this.ITrustedWebActivityCallbackDefault = Float.MAX_VALUE;
        this.ITrustedWebActivityServiceDefault = 1;
        this.Messages_gKt = -1;
        this.ICustomTabsCallback_Parcel = true;
        this.IPostMessageService_Parcel = false;
        this._BOUNDARY = new Runnable() { // from class: br.com.xp.components.VerticalViewPager.3
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // java.lang.Runnable
            public void run() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 121;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    Object[] objArr = {VerticalViewPager.this};
                    VerticalViewPager.IsEnabledMessageCompanion(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -226255846, com.xpinc.soma.progress.R.ColorUtilsCompanion(), 226255853, objArr, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion());
                    VerticalViewPager.this.IsEnabledMessageCompanion();
                    return;
                }
                Object[] objArr2 = {VerticalViewPager.this};
                VerticalViewPager.IsEnabledMessageCompanion(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -226255846, com.xpinc.soma.progress.R.ColorUtilsCompanion(), 226255853, objArr2, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion());
                VerticalViewPager.this.IsEnabledMessageCompanion();
                int i3 = 92 / 0;
            }
        };
        this.ITrustedWebActivityService_Parcel = 0;
        WakelockPlusApiCompanion();
    }

    public VerticalViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.FlutterError = true;
        this.IPostMessageServiceDefault = new ArrayList<>();
        this.INotificationSideChannelStub = new ItemInfo();
        this.INotificationSideChannelStubProxy = new Rect();
        this.ITrustedWebActivityServiceStub = -1;
        this.INotificationSideChannel = null;
        this.ITrustedWebActivityServiceStubProxy = null;
        this.ICustomTabsCallbackStubProxy = -3.4028235E38f;
        this.ITrustedWebActivityCallbackDefault = Float.MAX_VALUE;
        this.ITrustedWebActivityServiceDefault = 1;
        this.Messages_gKt = -1;
        this.ICustomTabsCallback_Parcel = true;
        this.IPostMessageService_Parcel = false;
        this._BOUNDARY = new Runnable() { // from class: br.com.xp.components.VerticalViewPager.3
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // java.lang.Runnable
            public void run() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 121;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    Object[] objArr = {VerticalViewPager.this};
                    VerticalViewPager.IsEnabledMessageCompanion(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -226255846, com.xpinc.soma.progress.R.ColorUtilsCompanion(), 226255853, objArr, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion());
                    VerticalViewPager.this.IsEnabledMessageCompanion();
                    return;
                }
                Object[] objArr2 = {VerticalViewPager.this};
                VerticalViewPager.IsEnabledMessageCompanion(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -226255846, com.xpinc.soma.progress.R.ColorUtilsCompanion(), 226255853, objArr2, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion());
                VerticalViewPager.this.IsEnabledMessageCompanion();
                int i3 = 92 / 0;
            }
        };
        this.ITrustedWebActivityService_Parcel = 0;
        WakelockPlusApiCompanion();
    }

    private void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.read = new Scroller(context, ColorUtilsCompanion);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.write = ViewConfigurationCompat.IsEnabledMessageCompanion(viewConfiguration);
        this.IPostMessageServiceStub = (int) (400.0f * f);
        this.ITrustedWebActivityCallback = viewConfiguration.getScaledMaximumFlingVelocity();
        this.AudioAttributesImplApi26Parcelizer = new EdgeEffectCompat(context);
        this.WakelockPlusApi = new EdgeEffectCompat(context);
        this.ICustomTabsService = (int) (25.0f * f);
        this.WakelockPlusApiCodec = (int) (2.0f * f);
        this._CREATION = (int) (f * 16.0f);
        ViewCompat.ColorUtils(this, new MyAccessibilityDelegate());
        if (ViewCompat.ArtificialStackFrames(this) == 0) {
            int i2 = MediaBrowserCompatCallbackHandler + 85;
            AudioAttributesImplBaseParcelizer = i2 % 128;
            if (i2 % 2 == 0) {
                ViewCompat.WakelockPlusApi(this, 0);
            } else {
                ViewCompat.WakelockPlusApi(this, 1);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        int i = 2 % 2;
        int i2 = AudioAttributesImplBaseParcelizer + 79;
        MediaBrowserCompatCallbackHandler = i2 % 128;
        int i3 = i2 % 2;
        removeCallbacks(this._BOUNDARY);
        super.onDetachedFromWindow();
        int i4 = MediaBrowserCompatCallbackHandler + 55;
        AudioAttributesImplBaseParcelizer = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private void ColorUtils(int i) {
        int i2 = 2 % 2;
        int i3 = AudioAttributesImplBaseParcelizer + 9;
        int i4 = i3 % 128;
        MediaBrowserCompatCallbackHandler = i4;
        boolean z = false;
        if (i3 % 2 != 0) {
            int i5 = 93 / 0;
            if (this.ITrustedWebActivityService_Parcel == i) {
                return;
            }
        } else if (this.ITrustedWebActivityService_Parcel == i) {
            return;
        }
        this.ITrustedWebActivityService_Parcel = i;
        if (this.ITrustedWebActivityCallbackStubProxy != null) {
            if (i != 0) {
                int i6 = i4 + 51;
                int i7 = i6 % 128;
                AudioAttributesImplBaseParcelizer = i7;
                int i8 = i6 % 2;
                int i9 = i7 + 77;
                MediaBrowserCompatCallbackHandler = i9 % 128;
                if (i9 % 2 != 0) {
                    int i10 = 3 / 2;
                }
                z = true;
            }
            IsEnabledMessage(z);
        }
        int i11 = MediaBrowserCompatCallbackHandler + 121;
        AudioAttributesImplBaseParcelizer = i11 % 128;
        int i12 = i11 % 2;
    }

    public void setAdapter(PagerAdapter pagerAdapter) {
        int i = 2 % 2;
        PagerAdapter pagerAdapter2 = this.ToggleMessageCompanion;
        byte b = 0;
        if (pagerAdapter2 != null) {
            pagerAdapter2.ColorUtilsCompanion.unregisterObserver(this.ITrustedWebActivityService);
            this.ToggleMessageCompanion.ColorUtils((ViewGroup) this);
            int i2 = 0;
            while (i2 < this.IPostMessageServiceDefault.size()) {
                int i3 = AudioAttributesImplBaseParcelizer + 27;
                MediaBrowserCompatCallbackHandler = i3 % 128;
                int i4 = i3 % 2;
                ItemInfo itemInfo = this.IPostMessageServiceDefault.get(i2);
                this.ToggleMessageCompanion.ColorUtilsCompanion(itemInfo.IsEnabledMessage, itemInfo.ColorUtils);
                i2++;
                int i5 = MediaBrowserCompatCallbackHandler + 7;
                AudioAttributesImplBaseParcelizer = i5 % 128;
                int i6 = i5 % 2;
            }
            this.ToggleMessageCompanion.IsEnabledMessage();
            this.IPostMessageServiceDefault.clear();
            IsEnabledMessageCompanion(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -351323126, com.xpinc.soma.progress.R.ColorUtilsCompanion(), 351323130, new Object[]{this}, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion());
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
            scrollTo(0, 0);
        }
        this.ToggleMessageCompanion = pagerAdapter;
        this.ICustomTabsCallbackStub = 0;
        if (pagerAdapter != null) {
            int i7 = AudioAttributesImplBaseParcelizer + 107;
            MediaBrowserCompatCallbackHandler = i7 % 128;
            int i8 = i7 % 2;
            if (this.ITrustedWebActivityService == null) {
                this.ITrustedWebActivityService = new PagerObserver(this, b);
            }
            this.ToggleMessageCompanion.ColorUtilsCompanion.registerObserver(this.ITrustedWebActivityService);
            this.INotificationSideChannelDefault = false;
            boolean z = this.ICustomTabsCallback_Parcel;
            this.ICustomTabsCallback_Parcel = true;
            this.ICustomTabsCallbackStub = this.ToggleMessageCompanion.ColorUtilsCompanion();
            if (this.ITrustedWebActivityServiceStub < 0) {
                if (z) {
                    requestLayout();
                    return;
                } else {
                    IsEnabledMessageCompanion();
                    return;
                }
            }
            this.ToggleMessageCompanion.FlutterError(this.INotificationSideChannel, this.ITrustedWebActivityServiceStubProxy);
            IsEnabledMessageCompanion(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1312965294, com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1312965292, new Object[]{this, Integer.valueOf(this.ITrustedWebActivityServiceStub), false, true}, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion());
            this.ITrustedWebActivityServiceStub = -1;
            this.INotificationSideChannel = null;
            this.ITrustedWebActivityServiceStubProxy = null;
        }
    }

    private int IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = AudioAttributesImplBaseParcelizer + 113;
        MediaBrowserCompatCallbackHandler = i2 % 128;
        int measuredHeight = i2 % 2 != 0 ? (getMeasuredHeight() >> getPaddingTop()) << getPaddingBottom() : (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int i3 = AudioAttributesImplBaseParcelizer + 101;
        MediaBrowserCompatCallbackHandler = i3 % 128;
        if (i3 % 2 == 0) {
            return measuredHeight;
        }
        throw null;
    }

    public void setCurrentItem(int i) {
        int i2 = 2 % 2;
        int i3 = AudioAttributesImplBaseParcelizer + 117;
        MediaBrowserCompatCallbackHandler = i3 % 128;
        int i4 = i3 % 2;
        this.INotificationSideChannelDefault = false;
        IsEnabledMessageCompanion(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1312965294, com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1312965292, new Object[]{this, Integer.valueOf(i), Boolean.valueOf(!this.ICustomTabsCallback_Parcel), false}, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion());
        int i5 = MediaBrowserCompatCallbackHandler + 7;
        AudioAttributesImplBaseParcelizer = i5 % 128;
        int i6 = i5 % 2;
    }

    public void setCurrentItem(int i, boolean z) {
        int i2 = 2 % 2;
        int i3 = AudioAttributesImplBaseParcelizer + 15;
        MediaBrowserCompatCallbackHandler = i3 % 128;
        int i4 = i3 % 2;
        this.INotificationSideChannelDefault = false;
        Object[] objArr = {this, Integer.valueOf(i), Boolean.valueOf(z), false};
        IsEnabledMessageCompanion(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1312965294, com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1312965292, objArr, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion());
        int i5 = MediaBrowserCompatCallbackHandler + 91;
        AudioAttributesImplBaseParcelizer = i5 % 128;
        int i6 = i5 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        VerticalViewPager verticalViewPager = (VerticalViewPager) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        boolean zBooleanValue2 = ((Boolean) objArr[3]).booleanValue();
        int i = 2 % 2;
        int i2 = AudioAttributesImplBaseParcelizer + 25;
        MediaBrowserCompatCallbackHandler = i2 % 128;
        verticalViewPager.IsEnabledMessage(iIntValue, zBooleanValue, zBooleanValue2, i2 % 2 != 0 ? 5810 : 600);
        int i3 = MediaBrowserCompatCallbackHandler + 119;
        AudioAttributesImplBaseParcelizer = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a A[PHI: r1
      0x001a: PHI (r1v5 androidx.viewpager.widget.PagerAdapter) = (r1v4 androidx.viewpager.widget.PagerAdapter), (r1v14 androidx.viewpager.widget.PagerAdapter) binds: [B:8:0x0018, B:5:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void IsEnabledMessage(int r6, boolean r7, boolean r8, int r9) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.components.VerticalViewPager.AudioAttributesImplBaseParcelizer
            int r1 = r1 + 93
            int r2 = r1 % 128
            br.com.xp.components.VerticalViewPager.MediaBrowserCompatCallbackHandler = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L16
            androidx.viewpager.widget.PagerAdapter r1 = r5.ToggleMessageCompanion
            r3 = 1
            int r3 = r3 / r2
            if (r1 == 0) goto L9b
            goto L1a
        L16:
            androidx.viewpager.widget.PagerAdapter r1 = r5.ToggleMessageCompanion
            if (r1 == 0) goto L9b
        L1a:
            int r1 = r1.ColorUtilsCompanion()
            if (r1 <= 0) goto L9b
            if (r8 != 0) goto L32
            int r8 = r5.WakelockPlusApiCompanionExternalSyntheticLambda1
            if (r8 != r6) goto L32
            java.util.ArrayList<br.com.xp.components.VerticalViewPager$ItemInfo> r8 = r5.IPostMessageServiceDefault
            int r8 = r8.size()
            if (r8 == 0) goto L32
            r5.IsEnabledMessageCompanion(r2)
            return
        L32:
            r8 = 1
            if (r6 >= 0) goto L37
            r6 = r2
            goto L46
        L37:
            androidx.viewpager.widget.PagerAdapter r1 = r5.ToggleMessageCompanion
            int r1 = r1.ColorUtilsCompanion()
            if (r6 < r1) goto L46
            androidx.viewpager.widget.PagerAdapter r6 = r5.ToggleMessageCompanion
            int r6 = r6.ColorUtilsCompanion()
            int r6 = r6 - r8
        L46:
            int r1 = r5.ITrustedWebActivityServiceDefault
            int r3 = r5.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r4 = r3 + r1
            if (r6 > r4) goto L51
            int r3 = r3 - r1
            if (r6 >= r3) goto L67
        L51:
            r1 = r2
        L52:
            java.util.ArrayList<br.com.xp.components.VerticalViewPager$ItemInfo> r3 = r5.IPostMessageServiceDefault
            int r3 = r3.size()
            if (r1 >= r3) goto L67
            java.util.ArrayList<br.com.xp.components.VerticalViewPager$ItemInfo> r3 = r5.IPostMessageServiceDefault
            java.lang.Object r3 = r3.get(r1)
            br.com.xp.components.VerticalViewPager$ItemInfo r3 = (br.com.xp.components.VerticalViewPager.ItemInfo) r3
            r3.FlutterError = r8
            int r1 = r1 + 1
            goto L52
        L67:
            int r1 = r5.WakelockPlusApiCompanionExternalSyntheticLambda1
            if (r1 == r6) goto L6c
            r2 = r8
        L6c:
            boolean r8 = r5.ICustomTabsCallback_Parcel
            if (r8 == 0) goto L94
            r5.WakelockPlusApiCompanionExternalSyntheticLambda1 = r6
            if (r2 == 0) goto L85
            int r6 = br.com.xp.components.VerticalViewPager.AudioAttributesImplBaseParcelizer
            int r6 = r6 + 75
            int r7 = r6 % 128
            br.com.xp.components.VerticalViewPager.MediaBrowserCompatCallbackHandler = r7
            int r6 = r6 % r0
            if (r6 != 0) goto L80
            goto L85
        L80:
            r6 = 0
            r6.hashCode()
            throw r6
        L85:
            if (r2 == 0) goto L90
            int r6 = br.com.xp.components.VerticalViewPager.MediaBrowserCompatCallbackHandler
            int r6 = r6 + 17
            int r7 = r6 % 128
            br.com.xp.components.VerticalViewPager.AudioAttributesImplBaseParcelizer = r7
            int r6 = r6 % r0
        L90:
            r5.requestLayout()
            return
        L94:
            r5.IsEnabledMessageCompanion(r6)
            r5.ColorUtilsCompanion(r6, r7, r9, r2)
            return
        L9b:
            r5.IsEnabledMessageCompanion(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.VerticalViewPager.IsEnabledMessage(int, boolean, boolean, int):void");
    }

    private void ColorUtilsCompanion(int i, boolean z, int i2, boolean z2) {
        int i3 = 2 % 2;
        ItemInfo itemInfoIsEnabledMessage = IsEnabledMessage(i);
        int iIsEnabledMessage = itemInfoIsEnabledMessage != null ? (int) (IsEnabledMessage() * Math.max(this.ICustomTabsCallbackStubProxy, Math.min(itemInfoIsEnabledMessage.ColorUtilsCompanion, this.ITrustedWebActivityCallbackDefault))) : 0;
        if (z) {
            IsEnabledMessageCompanion(iIsEnabledMessage, i2);
            if (!(!z2)) {
                int i4 = AudioAttributesImplBaseParcelizer + 43;
                MediaBrowserCompatCallbackHandler = i4 % 128;
                int i5 = i4 % 2;
            }
            if (z2) {
                int i6 = MediaBrowserCompatCallbackHandler + 83;
                AudioAttributesImplBaseParcelizer = i6 % 128;
                if (i6 % 2 == 0) {
                    throw null;
                }
                return;
            }
            return;
        }
        if (z2) {
            int i7 = AudioAttributesImplBaseParcelizer + 25;
            MediaBrowserCompatCallbackHandler = i7 % 128;
            int i8 = i7 % 2;
        }
        ColorUtilsCompanion(false);
        scrollTo(0, iIsEnabledMessage);
        ColorUtilsCompanion(iIsEnabledMessage);
    }

    public void setPageTransformer(boolean z, ViewPager.PageTransformer pageTransformer) {
        boolean z2;
        boolean z3;
        int i = 2;
        int i2 = 2 % 2;
        boolean z4 = pageTransformer != null;
        if (this.ITrustedWebActivityCallbackStubProxy != null) {
            int i3 = AudioAttributesImplBaseParcelizer + 1;
            MediaBrowserCompatCallbackHandler = i3 % 128;
            int i4 = i3 % 2;
            z2 = true;
        } else {
            z2 = false;
        }
        if (z4 != z2) {
            int i5 = AudioAttributesImplBaseParcelizer + 9;
            MediaBrowserCompatCallbackHandler = i5 % 128;
            int i6 = i5 % 2;
            z3 = true;
        } else {
            int i7 = MediaBrowserCompatCallbackHandler + 63;
            AudioAttributesImplBaseParcelizer = i7 % 128;
            int i8 = i7 % 2;
            z3 = false;
        }
        this.ITrustedWebActivityCallbackStubProxy = pageTransformer;
        ColorUtils(z4);
        if (z4) {
            int i9 = AudioAttributesImplBaseParcelizer;
            int i10 = i9 + 59;
            MediaBrowserCompatCallbackHandler = i10 % 128;
            int i11 = i10 % 2;
            if (!z) {
                i = 1;
            } else {
                int i12 = i9 + 19;
                MediaBrowserCompatCallbackHandler = i12 % 128;
                int i13 = i12 % 2;
            }
            this.CoroutineDebuggingKt = i;
        } else {
            this.CoroutineDebuggingKt = 0;
        }
        if (z3) {
            IsEnabledMessageCompanion();
        }
    }

    private void ColorUtils(boolean z) {
        int i = 2 % 2;
        int i2 = MediaBrowserCompatCallbackHandler + 47;
        AudioAttributesImplBaseParcelizer = i2 % 128;
        int i3 = i2 % 2;
        if (this.INotificationSideChannel_Parcel == null) {
            try {
                this.INotificationSideChannel_Parcel = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
        }
        try {
            this.INotificationSideChannel_Parcel.invoke(this, Boolean.valueOf(z));
            int i4 = AudioAttributesImplBaseParcelizer + 65;
            MediaBrowserCompatCallbackHandler = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Exception unused2) {
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        int i3 = 2 % 2;
        int i4 = MediaBrowserCompatCallbackHandler + 125;
        AudioAttributesImplBaseParcelizer = i4 % 128;
        if (i4 % 2 != 0 ? this.CoroutineDebuggingKt == 2 : this.CoroutineDebuggingKt == 4) {
            i2 = (i - 1) - i2;
        }
        int i5 = ((LayoutParams) this.ICustomTabsCallback.get(i2).getLayoutParams()).FlutterError;
        int i6 = AudioAttributesImplBaseParcelizer + 97;
        MediaBrowserCompatCallbackHandler = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public void setOffscreenPageLimit(int i) {
        int i2 = 2 % 2;
        int i3 = MediaBrowserCompatCallbackHandler + 115;
        int i4 = i3 % 128;
        AudioAttributesImplBaseParcelizer = i4;
        int i5 = i3 % 2;
        if (i <= 0) {
            int i6 = i4 + 13;
            MediaBrowserCompatCallbackHandler = i6 % 128;
            int i7 = i6 % 2;
            i = 1;
        }
        if (i != this.ITrustedWebActivityServiceDefault) {
            this.ITrustedWebActivityServiceDefault = i;
            IsEnabledMessageCompanion();
        }
    }

    public void setPageMargin(int i) {
        int i2 = 2 % 2;
        int i3 = AudioAttributesImplBaseParcelizer + 31;
        MediaBrowserCompatCallbackHandler = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = this.ITrustedWebActivityCallback_Parcel;
            this.ITrustedWebActivityCallback_Parcel = i;
            int height = getHeight();
            IsEnabledMessage(height, height, i, i4);
            requestLayout();
            throw null;
        }
        int i5 = this.ITrustedWebActivityCallback_Parcel;
        this.ITrustedWebActivityCallback_Parcel = i;
        int height2 = getHeight();
        IsEnabledMessage(height2, height2, i, i5);
        requestLayout();
        int i6 = AudioAttributesImplBaseParcelizer + 69;
        MediaBrowserCompatCallbackHandler = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    public void setPageMarginDrawable(Drawable drawable) {
        boolean z;
        int i = 2 % 2;
        int i2 = AudioAttributesImplBaseParcelizer + 49;
        MediaBrowserCompatCallbackHandler = i2 % 128;
        int i3 = i2 % 2;
        this.IPostMessageServiceStubProxy = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        if (drawable == null) {
            z = true;
        } else {
            int i4 = AudioAttributesImplBaseParcelizer + 39;
            MediaBrowserCompatCallbackHandler = i4 % 128;
            int i5 = i4 % 2;
            z = false;
        }
        setWillNotDraw(z);
        invalidate();
    }

    public void setPageMarginDrawable(int i) {
        int i2 = 2 % 2;
        int i3 = MediaBrowserCompatCallbackHandler + 117;
        AudioAttributesImplBaseParcelizer = i3 % 128;
        if (i3 % 2 == 0) {
            setPageMarginDrawable(getContext().getResources().getDrawable(i));
            throw null;
        }
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
        int i4 = MediaBrowserCompatCallbackHandler + 105;
        AudioAttributesImplBaseParcelizer = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        int i = 2 % 2;
        int i2 = MediaBrowserCompatCallbackHandler + 95;
        AudioAttributesImplBaseParcelizer = i2 % 128;
        if (i2 % 2 == 0) {
            super.verifyDrawable(drawable);
            throw null;
        }
        if (!super.verifyDrawable(drawable)) {
            int i3 = AudioAttributesImplBaseParcelizer + 35;
            int i4 = i3 % 128;
            MediaBrowserCompatCallbackHandler = i4;
            if (i3 % 2 != 0) {
                throw null;
            }
            if (drawable != this.IPostMessageServiceStubProxy) {
                int i5 = i4 + 3;
                AudioAttributesImplBaseParcelizer = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        int i = 2 % 2;
        super.drawableStateChanged();
        Drawable drawable = this.IPostMessageServiceStubProxy;
        if (drawable != null && drawable.isStateful()) {
            int i2 = MediaBrowserCompatCallbackHandler + 121;
            AudioAttributesImplBaseParcelizer = i2 % 128;
            int i3 = i2 % 2;
            drawable.setState(getDrawableState());
            int i4 = AudioAttributesImplBaseParcelizer + 121;
            MediaBrowserCompatCallbackHandler = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = MediaBrowserCompatCallbackHandler + 37;
        AudioAttributesImplBaseParcelizer = i6 % 128;
        int i7 = i6 % 2;
    }

    private void IsEnabledMessageCompanion(int i, int i2) {
        int iAbs;
        int i3 = 2 % 2;
        int i4 = MediaBrowserCompatCallbackHandler + 87;
        AudioAttributesImplBaseParcelizer = i4 % 128;
        int i5 = i4 % 2;
        if (getChildCount() != 0) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int i6 = 0 - scrollX;
            int i7 = i - scrollY;
            if (i6 != 0 || i7 != 0) {
                IsEnabledMessageCompanion(true);
                ColorUtils(2);
                int iIsEnabledMessage = IsEnabledMessage();
                int i8 = iIsEnabledMessage / 2;
                float f = iIsEnabledMessage;
                float f2 = i8;
                float fFloatValue = ((Float) IsEnabledMessageCompanion(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 23317490, com.xpinc.soma.progress.R.ColorUtilsCompanion(), -23317489, new Object[]{Float.valueOf(Math.min(1.0f, (Math.abs(i6) * 1.0f) / f))}, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion())).floatValue();
                int iAbs2 = Math.abs(i2);
                if (iAbs2 <= 0) {
                    iAbs = (int) (((Math.abs(i7) / ((f * 1.0f) + this.ITrustedWebActivityCallback_Parcel)) + 1.0f) * 100.0f);
                } else {
                    int i9 = AudioAttributesImplBaseParcelizer + 115;
                    MediaBrowserCompatCallbackHandler = i9 % 128;
                    iAbs = i9 % 2 != 0 ? Math.round(Math.abs((f2 - (fFloatValue * f2)) * iAbs2) % 1000.0f) / 3 : Math.round(Math.abs((f2 + (fFloatValue * f2)) / iAbs2) * 1000.0f) * 4;
                }
                this.read.startScroll(scrollX, scrollY, i6, i7, Math.min(iAbs, 600));
                ViewCompat.IPostMessageServiceStubProxy(this);
                return;
            }
            int i10 = MediaBrowserCompatCallbackHandler + 81;
            AudioAttributesImplBaseParcelizer = i10 % 128;
            if (i10 % 2 == 0) {
                ColorUtilsCompanion(true);
            } else {
                ColorUtilsCompanion(false);
            }
            IsEnabledMessageCompanion();
            ColorUtils(0);
            return;
        }
        int i11 = AudioAttributesImplBaseParcelizer + 59;
        MediaBrowserCompatCallbackHandler = i11 % 128;
        if (i11 % 2 != 0) {
            IsEnabledMessageCompanion(false);
        } else {
            IsEnabledMessageCompanion(false);
        }
    }

    private ItemInfo FlutterError(int i, int i2) {
        int i3 = 2 % 2;
        ItemInfo itemInfo = new ItemInfo();
        itemInfo.IsEnabledMessage = i;
        itemInfo.ColorUtils = this.ToggleMessageCompanion.IsEnabledMessageCompanion(this, i);
        itemInfo.IsEnabledMessageCompanion = PagerAdapter.FlutterError();
        Object obj = null;
        if (i2 < 0 || i2 >= this.IPostMessageServiceDefault.size()) {
            this.IPostMessageServiceDefault.add(itemInfo);
        } else {
            int i4 = AudioAttributesImplBaseParcelizer + 25;
            MediaBrowserCompatCallbackHandler = i4 % 128;
            if (i4 % 2 != 0) {
                this.IPostMessageServiceDefault.add(i2, itemInfo);
                obj.hashCode();
                throw null;
            }
            this.IPostMessageServiceDefault.add(i2, itemInfo);
        }
        int i5 = MediaBrowserCompatCallbackHandler + 33;
        AudioAttributesImplBaseParcelizer = i5 % 128;
        if (i5 % 2 != 0) {
            return itemInfo;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0085 A[PHI: r6
      0x0085: PHI (r6v11 br.com.xp.components.VerticalViewPager$LayoutParams) = 
      (r6v10 br.com.xp.components.VerticalViewPager$LayoutParams)
      (r6v17 br.com.xp.components.VerticalViewPager$LayoutParams)
     binds: [B:22:0x0083, B:19:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtils(java.lang.Object[] r14) {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.VerticalViewPager.ColorUtils(java.lang.Object[]):java.lang.Object");
    }

    final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = AudioAttributesImplBaseParcelizer + 13;
        MediaBrowserCompatCallbackHandler = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        int i4 = AudioAttributesImplBaseParcelizer + 99;
        MediaBrowserCompatCallbackHandler = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0091, code lost:
    
        r10 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0146 A[PHI: r9 r11 r13
      0x0146: PHI (r9v9 int) = (r9v8 int), (r9v7 int), (r9v12 int) binds: [B:73:0x013b, B:70:0x0125, B:64:0x010f] A[DONT_GENERATE, DONT_INLINE]
      0x0146: PHI (r11v12 float) = (r11v10 float), (r11v11 float), (r11v2 float) binds: [B:73:0x013b, B:70:0x0125, B:64:0x010f] A[DONT_GENERATE, DONT_INLINE]
      0x0146: PHI (r13v13 int) = (r13v1 int), (r13v12 int), (r13v16 int) binds: [B:73:0x013b, B:70:0x0125, B:64:0x010f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void IsEnabledMessageCompanion(int r19) {
        /*
            Method dump skipped, instruction units count: 779
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.VerticalViewPager.IsEnabledMessageCompanion(int):void");
    }

    private void Messages_gKt() {
        int i = 2 % 2;
        int i2 = AudioAttributesImplBaseParcelizer + 85;
        int i3 = i2 % 128;
        MediaBrowserCompatCallbackHandler = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this.CoroutineDebuggingKt != 0) {
            int i4 = i3 + 121;
            AudioAttributesImplBaseParcelizer = i4 % 128;
            int i5 = i4 % 2;
            ArrayList<View> arrayList = this.ICustomTabsCallback;
            if (arrayList == null) {
                this.ICustomTabsCallback = new ArrayList<>();
                int i6 = AudioAttributesImplBaseParcelizer + 121;
                MediaBrowserCompatCallbackHandler = i6 % 128;
                int i7 = i6 % 2;
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                this.ICustomTabsCallback.add(getChildAt(i8));
            }
            Collections.sort(this.ICustomTabsCallback, ColorUtils);
        }
    }

    private void IsEnabledMessageCompanion(ItemInfo itemInfo, int i, ItemInfo itemInfo2) {
        float f;
        ItemInfo itemInfo3;
        ItemInfo itemInfo4;
        ItemInfo itemInfo5;
        int i2 = 2 % 2;
        int iColorUtilsCompanion = this.ToggleMessageCompanion.ColorUtilsCompanion();
        int iIsEnabledMessage = IsEnabledMessage();
        float f2 = iIsEnabledMessage > 0 ? this.ITrustedWebActivityCallback_Parcel / iIsEnabledMessage : 0.0f;
        Object obj = null;
        if (itemInfo2 != null) {
            int i3 = itemInfo2.IsEnabledMessage;
            if (i3 < itemInfo.IsEnabledMessage) {
                int i4 = AudioAttributesImplBaseParcelizer + 47;
                MediaBrowserCompatCallbackHandler = i4 % 128;
                int i5 = i4 % 2;
                float fFlutterError = itemInfo2.ColorUtilsCompanion + itemInfo2.IsEnabledMessageCompanion + f2;
                int i6 = i3 + 1;
                int i7 = 0;
                while (i6 <= itemInfo.IsEnabledMessage && i7 < this.IPostMessageServiceDefault.size()) {
                    int i8 = AudioAttributesImplBaseParcelizer + 121;
                    MediaBrowserCompatCallbackHandler = i8 % 128;
                    if (i8 % 2 != 0) {
                        this.IPostMessageServiceDefault.get(i7);
                        obj.hashCode();
                        throw null;
                    }
                    ItemInfo itemInfo6 = this.IPostMessageServiceDefault.get(i7);
                    while (true) {
                        itemInfo5 = itemInfo6;
                        if (i6 <= itemInfo5.IsEnabledMessage || i7 >= this.IPostMessageServiceDefault.size() - 1) {
                            break;
                        }
                        int i9 = MediaBrowserCompatCallbackHandler + 15;
                        AudioAttributesImplBaseParcelizer = i9 % 128;
                        int i10 = i9 % 2;
                        i7++;
                        itemInfo6 = this.IPostMessageServiceDefault.get(i7);
                    }
                    while (i6 < itemInfo5.IsEnabledMessage) {
                        int i11 = AudioAttributesImplBaseParcelizer + 109;
                        MediaBrowserCompatCallbackHandler = i11 % 128;
                        if (i11 % 2 != 0) {
                            fFlutterError *= PagerAdapter.FlutterError() * f2;
                            i6 += 2;
                        } else {
                            fFlutterError += PagerAdapter.FlutterError() + f2;
                            i6++;
                        }
                    }
                    itemInfo5.ColorUtilsCompanion = fFlutterError;
                    fFlutterError += itemInfo5.IsEnabledMessageCompanion + f2;
                    i6++;
                }
            } else if (i3 > itemInfo.IsEnabledMessage) {
                int size = this.IPostMessageServiceDefault.size() - 1;
                float fFlutterError2 = itemInfo2.ColorUtilsCompanion;
                while (true) {
                    i3--;
                    if (i3 < itemInfo.IsEnabledMessage || size < 0) {
                        break;
                    }
                    ItemInfo itemInfo7 = this.IPostMessageServiceDefault.get(size);
                    while (true) {
                        itemInfo4 = itemInfo7;
                        if (i3 >= itemInfo4.IsEnabledMessage) {
                            break;
                        }
                        int i12 = MediaBrowserCompatCallbackHandler + 123;
                        int i13 = i12 % 128;
                        AudioAttributesImplBaseParcelizer = i13;
                        if (i12 % 2 != 0) {
                            if (size <= 0) {
                                break;
                            }
                            int i14 = i13 + 73;
                            MediaBrowserCompatCallbackHandler = i14 % 128;
                            int i15 = i14 % 2;
                            size--;
                            itemInfo7 = this.IPostMessageServiceDefault.get(size);
                        } else {
                            int i16 = 28 / 0;
                            if (size <= 0) {
                                break;
                            }
                            int i142 = i13 + 73;
                            MediaBrowserCompatCallbackHandler = i142 % 128;
                            int i152 = i142 % 2;
                            size--;
                            itemInfo7 = this.IPostMessageServiceDefault.get(size);
                        }
                    }
                    while (i3 > itemInfo4.IsEnabledMessage) {
                        fFlutterError2 -= PagerAdapter.FlutterError() + f2;
                        i3--;
                    }
                    fFlutterError2 -= itemInfo4.IsEnabledMessageCompanion + f2;
                    itemInfo4.ColorUtilsCompanion = fFlutterError2;
                }
            }
        }
        int size2 = this.IPostMessageServiceDefault.size();
        float fFlutterError3 = itemInfo.ColorUtilsCompanion;
        int i17 = itemInfo.IsEnabledMessage - 1;
        if (itemInfo.IsEnabledMessage == 0) {
            int i18 = AudioAttributesImplBaseParcelizer + 109;
            MediaBrowserCompatCallbackHandler = i18 % 128;
            if (i18 % 2 != 0) {
                float f3 = itemInfo.ColorUtilsCompanion;
                obj.hashCode();
                throw null;
            }
            f = itemInfo.ColorUtilsCompanion;
        } else {
            f = -3.4028235E38f;
        }
        this.ICustomTabsCallbackStubProxy = f;
        int i19 = iColorUtilsCompanion - 1;
        this.ITrustedWebActivityCallbackDefault = itemInfo.IsEnabledMessage == i19 ? (itemInfo.ColorUtilsCompanion + itemInfo.IsEnabledMessageCompanion) - 1.0f : Float.MAX_VALUE;
        int i20 = i - 1;
        while (i20 >= 0) {
            int i21 = AudioAttributesImplBaseParcelizer + 71;
            MediaBrowserCompatCallbackHandler = i21 % 128;
            if (i21 % 2 != 0) {
                itemInfo3 = this.IPostMessageServiceDefault.get(i20);
                int i22 = 31 / 0;
            } else {
                itemInfo3 = this.IPostMessageServiceDefault.get(i20);
            }
            while (i17 > itemInfo3.IsEnabledMessage) {
                fFlutterError3 -= PagerAdapter.FlutterError() + f2;
                i17--;
            }
            fFlutterError3 -= itemInfo3.IsEnabledMessageCompanion + f2;
            itemInfo3.ColorUtilsCompanion = fFlutterError3;
            if (itemInfo3.IsEnabledMessage == 0) {
                int i23 = MediaBrowserCompatCallbackHandler + 117;
                AudioAttributesImplBaseParcelizer = i23 % 128;
                if (i23 % 2 == 0) {
                    this.ICustomTabsCallbackStubProxy = fFlutterError3;
                    obj.hashCode();
                    throw null;
                }
                this.ICustomTabsCallbackStubProxy = fFlutterError3;
            }
            i20--;
            i17--;
        }
        float fFlutterError4 = itemInfo.ColorUtilsCompanion + itemInfo.IsEnabledMessageCompanion + f2;
        int i24 = itemInfo.IsEnabledMessage + 1;
        int i25 = i + 1;
        while (i25 < size2) {
            int i26 = MediaBrowserCompatCallbackHandler + 25;
            AudioAttributesImplBaseParcelizer = i26 % 128;
            if (i26 % 2 == 0) {
                this.IPostMessageServiceDefault.get(i25);
                throw null;
            }
            ItemInfo itemInfo8 = this.IPostMessageServiceDefault.get(i25);
            while (i24 < itemInfo8.IsEnabledMessage) {
                fFlutterError4 += PagerAdapter.FlutterError() + f2;
                i24++;
            }
            if (itemInfo8.IsEnabledMessage == i19) {
                this.ITrustedWebActivityCallbackDefault = (itemInfo8.IsEnabledMessageCompanion + fFlutterError4) - 1.0f;
            }
            itemInfo8.ColorUtilsCompanion = fFlutterError4;
            fFlutterError4 += itemInfo8.IsEnabledMessageCompanion + f2;
            i25++;
            i24++;
        }
        this.IPostMessageService_Parcel = false;
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = ParcelableCompat.IsEnabledMessageCompanion(new ParcelableCompatCreatorCallbacks<SavedState>() { // from class: br.com.xp.components.VerticalViewPager.SavedState.1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
            public /* synthetic */ SavedState[] ColorUtils(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 25;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SavedState[] savedStateArrIsEnabledMessage = IsEnabledMessage(i);
                if (i4 != 0) {
                    int i5 = 74 / 0;
                }
                return savedStateArrIsEnabledMessage;
            }

            @Override // androidx.core.os.ParcelableCompatCreatorCallbacks
            public /* synthetic */ SavedState ColorUtilsCompanion(Parcel parcel, ClassLoader classLoader) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 53;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                SavedState savedStateColorUtils = ColorUtils(parcel, classLoader);
                int i4 = FlutterError + 53;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 70 / 0;
                }
                return savedStateColorUtils;
            }

            private static SavedState ColorUtils(Parcel parcel, ClassLoader classLoader) {
                int i = 2 % 2;
                SavedState savedState = new SavedState(parcel, classLoader);
                int i2 = FlutterError + 47;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return savedState;
            }

            private static SavedState[] IsEnabledMessage(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 113;
                int i4 = i3 % 128;
                FlutterError = i4;
                int i5 = i3 % 2;
                SavedState[] savedStateArr = new SavedState[i];
                int i6 = i4 + 103;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 25 / 0;
                }
                return savedStateArr;
            }
        });
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;
        Parcelable adapterState;
        ClassLoader loader;
        int position;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 15;
            ColorUtilsCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                super.writeToParcel(parcel, i);
                parcel.writeInt(this.position);
                parcel.writeParcelable(this.adapterState, i);
                int i4 = FlutterError + 27;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.position);
            parcel.writeParcelable(this.adapterState, i);
            throw null;
        }

        public String toString() {
            int i = 2 % 2;
            StringBuilder sb = new StringBuilder("FragmentPager.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" position=");
            sb.append(this.position);
            sb.append("}");
            String string = sb.toString();
            int i2 = FlutterError + 65;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        static {
            int i = IsEnabledMessageCompanion + 41;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel);
            if (classLoader == null) {
                classLoader = getClass().getClassLoader();
                int i = ColorUtilsCompanion + 109;
                FlutterError = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            }
            this.position = parcel.readInt();
            this.adapterState = parcel.readParcelable(classLoader);
            this.loader = classLoader;
            int i3 = ColorUtilsCompanion + 89;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        int i = 2 % 2;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.position = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        PagerAdapter pagerAdapter = this.ToggleMessageCompanion;
        if (pagerAdapter != null) {
            int i2 = MediaBrowserCompatCallbackHandler + 59;
            AudioAttributesImplBaseParcelizer = i2 % 128;
            int i3 = i2 % 2;
            savedState.adapterState = pagerAdapter.ColorUtils();
        }
        int i4 = AudioAttributesImplBaseParcelizer + 75;
        MediaBrowserCompatCallbackHandler = i4 % 128;
        int i5 = i4 % 2;
        return savedState;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i = 2 % 2;
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            super.onRestoreInstanceState(savedState.getSuperState());
            PagerAdapter pagerAdapter = this.ToggleMessageCompanion;
            if (pagerAdapter != null) {
                int i2 = MediaBrowserCompatCallbackHandler + 61;
                AudioAttributesImplBaseParcelizer = i2 % 128;
                int i3 = i2 % 2;
                pagerAdapter.FlutterError(savedState.adapterState, savedState.loader);
                Object[] objArr = {this, Integer.valueOf(savedState.position), false, true};
                IsEnabledMessageCompanion(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1312965294, com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1312965292, objArr, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion());
                return;
            }
            this.ITrustedWebActivityServiceStub = savedState.position;
            this.INotificationSideChannel = savedState.adapterState;
            this.ITrustedWebActivityServiceStubProxy = savedState.loader;
            return;
        }
        int i4 = AudioAttributesImplBaseParcelizer + 21;
        MediaBrowserCompatCallbackHandler = i4 % 128;
        if (i4 % 2 == 0) {
            super.onRestoreInstanceState(parcelable);
        } else {
            super.onRestoreInstanceState(parcelable);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void addView(android.view.View r7, int r8, android.view.ViewGroup.LayoutParams r9) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.components.VerticalViewPager.AudioAttributesImplBaseParcelizer
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xp.components.VerticalViewPager.MediaBrowserCompatCallbackHandler = r2
            int r1 = r1 % r0
            r2 = 1
            if (r1 == 0) goto L1b
            boolean r1 = r6.checkLayoutParams(r9)
            r3 = 13
            int r3 = r3 / 0
            r1 = r1 ^ r2
            if (r1 == r2) goto L21
            goto L25
        L1b:
            boolean r1 = r6.checkLayoutParams(r9)
            if (r1 != 0) goto L25
        L21:
            android.view.ViewGroup$LayoutParams r9 = r6.generateLayoutParams(r9)
        L25:
            r1 = r9
            br.com.xp.components.VerticalViewPager$LayoutParams r1 = (br.com.xp.components.VerticalViewPager.LayoutParams) r1
            boolean r3 = r1.IsEnabledMessage
            boolean r4 = r7 instanceof br.com.xp.components.VerticalViewPager.Decor
            r3 = r3 | r4
            r1.IsEnabledMessage = r3
            boolean r3 = r6.IEngagementSignalsCallbackDefault
            if (r3 == 0) goto L69
            r3 = 0
            if (r1 == 0) goto L54
            int r4 = br.com.xp.components.VerticalViewPager.AudioAttributesImplBaseParcelizer
            int r4 = r4 + 95
            int r5 = r4 % 128
            br.com.xp.components.VerticalViewPager.MediaBrowserCompatCallbackHandler = r5
            int r4 = r4 % r0
            if (r4 != 0) goto L4e
            boolean r4 = r1.IsEnabledMessage
            if (r4 != 0) goto L46
            goto L54
        L46:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Cannot add pager decor view during layout"
            r7.<init>(r8)
            throw r7
        L4e:
            boolean r7 = r1.IsEnabledMessage
            r3.hashCode()
            throw r3
        L54:
            r1.IsEnabledMessageCompanion = r2
            r6.addViewInLayout(r7, r8, r9)
            int r7 = br.com.xp.components.VerticalViewPager.AudioAttributesImplBaseParcelizer
            int r7 = r7 + 27
            int r8 = r7 % 128
            br.com.xp.components.VerticalViewPager.MediaBrowserCompatCallbackHandler = r8
            int r7 = r7 % r0
            if (r7 != 0) goto L65
            return
        L65:
            r3.hashCode()
            throw r3
        L69:
            super.addView(r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.VerticalViewPager.addView(android.view.View, int, android.view.ViewGroup$LayoutParams):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplBaseParcelizer + 123;
        int i3 = i2 % 128;
        MediaBrowserCompatCallbackHandler = i3;
        int i4 = i2 % 2;
        if (!this.IEngagementSignalsCallbackDefault) {
            super.removeView(view);
            return;
        }
        int i5 = i3 + 125;
        AudioAttributesImplBaseParcelizer = i5 % 128;
        if (i5 % 2 != 0) {
            removeViewInLayout(view);
        } else {
            removeViewInLayout(view);
            throw null;
        }
    }

    private ItemInfo IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplBaseParcelizer + 27;
        MediaBrowserCompatCallbackHandler = i2 % 128;
        for (int i3 = i2 % 2 != 0 ? 1 : 0; i3 < this.IPostMessageServiceDefault.size(); i3++) {
            ItemInfo itemInfo = this.IPostMessageServiceDefault.get(i3);
            if (!(!this.ToggleMessageCompanion.ColorUtilsCompanion(view, itemInfo.ColorUtils))) {
                int i4 = AudioAttributesImplBaseParcelizer;
                int i5 = i4 + 41;
                MediaBrowserCompatCallbackHandler = i5 % 128;
                int i6 = i5 % 2;
                int i7 = i4 + 91;
                MediaBrowserCompatCallbackHandler = i7 % 128;
                int i8 = i7 % 2;
                return itemInfo;
            }
        }
        int i9 = MediaBrowserCompatCallbackHandler + 55;
        AudioAttributesImplBaseParcelizer = i9 % 128;
        Object obj = null;
        if (i9 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private ItemInfo ColorUtilsCompanion(View view) {
        View view2;
        int i = 2 % 2;
        while (true) {
            Object parent = view.getParent();
            if (parent == this) {
                return IsEnabledMessage(view);
            }
            Object obj = null;
            if (parent == null) {
                break;
            }
            int i2 = MediaBrowserCompatCallbackHandler + 69;
            int i3 = i2 % 128;
            AudioAttributesImplBaseParcelizer = i3;
            if (i2 % 2 != 0) {
                if (!(parent instanceof View)) {
                    break;
                }
                int i4 = i3 + 105;
                MediaBrowserCompatCallbackHandler = i4 % 128;
                if (i4 % 2 != 0) {
                    view2 = (View) parent;
                    int i5 = 60 / 0;
                } else {
                    view2 = (View) parent;
                }
                view = view2;
            } else {
                boolean z = parent instanceof View;
                obj.hashCode();
                throw null;
            }
        }
        return null;
    }

    private ItemInfo IsEnabledMessage(int i) {
        int i2 = 2 % 2;
        int i3 = AudioAttributesImplBaseParcelizer + 99;
        MediaBrowserCompatCallbackHandler = i3 % 128;
        int i4 = i3 % 2;
        for (int i5 = 0; i5 < this.IPostMessageServiceDefault.size(); i5++) {
            ItemInfo itemInfo = this.IPostMessageServiceDefault.get(i5);
            if (itemInfo.IsEnabledMessage == i) {
                int i6 = AudioAttributesImplBaseParcelizer + 31;
                MediaBrowserCompatCallbackHandler = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 86 / 0;
                }
                return itemInfo;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        int i = 2 % 2;
        int i2 = MediaBrowserCompatCallbackHandler + 91;
        AudioAttributesImplBaseParcelizer = i2 % 128;
        int i3 = i2 % 2;
        super.onAttachedToWindow();
        this.ICustomTabsCallback_Parcel = true;
        int i4 = AudioAttributesImplBaseParcelizer + 5;
        MediaBrowserCompatCallbackHandler = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r17, int r18) {
        /*
            Method dump skipped, instruction units count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.VerticalViewPager.onMeasure(int, int):void");
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5 = 2 % 2;
        int i6 = MediaBrowserCompatCallbackHandler + 55;
        AudioAttributesImplBaseParcelizer = i6 % 128;
        if (i6 % 2 == 0) {
            super.onSizeChanged(i, i2, i3, i4);
            throw null;
        }
        super.onSizeChanged(i, i2, i3, i4);
        if (i2 != i4) {
            int i7 = this.ITrustedWebActivityCallback_Parcel;
            IsEnabledMessage(i2, i4, i7, i7);
        }
        int i8 = AudioAttributesImplBaseParcelizer + 103;
        MediaBrowserCompatCallbackHandler = i8 % 128;
        int i9 = i8 % 2;
    }

    private void IsEnabledMessage(int i, int i2, int i3, int i4) {
        int i5 = 2 % 2;
        int i6 = AudioAttributesImplBaseParcelizer + 61;
        int i7 = i6 % 128;
        MediaBrowserCompatCallbackHandler = i7;
        int i8 = i6 % 2;
        if (i2 > 0) {
            int i9 = i7 + 101;
            AudioAttributesImplBaseParcelizer = i9 % 128;
            if (i9 % 2 == 0) {
                this.IPostMessageServiceDefault.isEmpty();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (!this.IPostMessageServiceDefault.isEmpty()) {
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int scrollY = (int) ((getScrollY() / (((i2 - getPaddingTop()) - getPaddingBottom()) + i4)) * (((i - paddingTop) - paddingBottom) + i3));
                scrollTo(getScrollX(), scrollY);
                if (!(!this.read.isFinished())) {
                    return;
                }
                this.read.startScroll(0, scrollY, 0, (int) (IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1).ColorUtilsCompanion * i), this.read.getDuration() - this.read.timePassed());
                return;
            }
        }
        ItemInfo itemInfoIsEnabledMessage = IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        int iMin = (int) ((itemInfoIsEnabledMessage != null ? Math.min(itemInfoIsEnabledMessage.ColorUtilsCompanion, this.ITrustedWebActivityCallbackDefault) : 0.0f) * ((i - getPaddingTop()) - getPaddingBottom()));
        if (iMin != getScrollY()) {
            ColorUtilsCompanion(false);
            scrollTo(getScrollX(), iMin);
            int i10 = MediaBrowserCompatCallbackHandler + 31;
            AudioAttributesImplBaseParcelizer = i10 % 128;
            int i11 = i10 % 2;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        ItemInfo itemInfoIsEnabledMessage;
        int iMax;
        int i5;
        int iMax2;
        int measuredHeight;
        int i6 = 2;
        int i7 = 2 % 2;
        int childCount = getChildCount();
        int i8 = i3 - i;
        int i9 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollY = getScrollY();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = 8;
            if (i10 >= childCount) {
                int i13 = 0;
                while (i13 < childCount) {
                    View childAt = getChildAt(i13);
                    if (childAt.getVisibility() != i12) {
                        int i14 = AudioAttributesImplBaseParcelizer + 69;
                        MediaBrowserCompatCallbackHandler = i14 % 128;
                        if (i14 % i6 != 0) {
                            boolean z3 = ((LayoutParams) childAt.getLayoutParams()).IsEnabledMessage;
                            throw null;
                        }
                        LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                        if (!layoutParams.IsEnabledMessage && (itemInfoIsEnabledMessage = IsEnabledMessage(childAt)) != null) {
                            int i15 = ((int) (((i9 - paddingLeft) - paddingRight) * itemInfoIsEnabledMessage.ColorUtilsCompanion)) + paddingTop;
                            if (layoutParams.IsEnabledMessageCompanion) {
                                int i16 = AudioAttributesImplBaseParcelizer + 125;
                                MediaBrowserCompatCallbackHandler = i16 % 128;
                                if (i16 % i6 != 0) {
                                    layoutParams.IsEnabledMessageCompanion = true;
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec((i8 / paddingLeft) >>> paddingRight, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (i9 - layoutParams.ColorUtilsCompanion), 1073741824));
                                } else {
                                    layoutParams.IsEnabledMessageCompanion = false;
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec((i8 - paddingLeft) - paddingRight, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (i9 * layoutParams.ColorUtilsCompanion), 1073741824));
                                }
                            }
                            childAt.layout(paddingLeft, i15, childAt.getMeasuredWidth() + paddingLeft, childAt.getMeasuredHeight() + i15);
                        }
                    }
                    i13++;
                    i6 = 2;
                    i12 = 8;
                }
                this.AudioAttributesCompatParcelizer = paddingTop;
                this.WakelockPlusApiCompanion = i9 - paddingBottom;
                this.ICustomTabsCallbackDefault = i11;
                if (this.ICustomTabsCallback_Parcel) {
                    int i17 = AudioAttributesImplBaseParcelizer + 117;
                    MediaBrowserCompatCallbackHandler = i17 % 128;
                    if (i17 % 2 != 0) {
                        ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1, true, 1, true);
                        z2 = false;
                    } else {
                        z2 = false;
                        ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1, false, 0, false);
                    }
                } else {
                    z2 = false;
                }
                this.ICustomTabsCallback_Parcel = z2;
                return;
            }
            int i18 = MediaBrowserCompatCallbackHandler + 57;
            AudioAttributesImplBaseParcelizer = i18 % 128;
            int i19 = i18 % 2;
            View childAt2 = getChildAt(i10);
            if (childAt2.getVisibility() != 8) {
                LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                if (layoutParams2.IsEnabledMessage) {
                    int i20 = layoutParams2.ColorUtils & 7;
                    int i21 = layoutParams2.ColorUtils & 112;
                    if (i20 == 1) {
                        iMax = Math.max((i8 - childAt2.getMeasuredWidth()) / 2, paddingLeft);
                    } else if (i20 == 3) {
                        iMax = paddingLeft;
                        paddingLeft = childAt2.getMeasuredWidth() + paddingLeft;
                    } else if (i20 != 5) {
                        int i22 = MediaBrowserCompatCallbackHandler + 75;
                        AudioAttributesImplBaseParcelizer = i22 % 128;
                        if (i22 % 2 == 0) {
                            throw null;
                        }
                        iMax = paddingLeft;
                    } else {
                        iMax = (i8 - paddingRight) - childAt2.getMeasuredWidth();
                        paddingRight += childAt2.getMeasuredWidth();
                    }
                    if (i21 != 16) {
                        int i23 = MediaBrowserCompatCallbackHandler + 79;
                        i5 = paddingLeft;
                        AudioAttributesImplBaseParcelizer = i23 % 128;
                        int i24 = i23 % 2;
                        if (i21 == 48) {
                            measuredHeight = childAt2.getMeasuredHeight() + paddingTop;
                            int i25 = MediaBrowserCompatCallbackHandler + 19;
                            AudioAttributesImplBaseParcelizer = i25 % 128;
                            int i26 = i25 % 2;
                        } else if (i21 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i9 - paddingBottom) - childAt2.getMeasuredHeight();
                            paddingBottom += childAt2.getMeasuredHeight();
                        }
                        int i27 = paddingTop + scrollY;
                        childAt2.layout(iMax, i27, childAt2.getMeasuredWidth() + iMax, childAt2.getMeasuredHeight() + i27);
                        i11++;
                        paddingTop = measuredHeight;
                        paddingLeft = i5;
                    } else {
                        i5 = paddingLeft;
                        iMax2 = Math.max((i9 - childAt2.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i28 = paddingTop;
                    paddingTop = iMax2;
                    measuredHeight = i28;
                    int i272 = paddingTop + scrollY;
                    childAt2.layout(iMax, i272, childAt2.getMeasuredWidth() + iMax, childAt2.getMeasuredHeight() + i272);
                    i11++;
                    paddingTop = measuredHeight;
                    paddingLeft = i5;
                } else {
                    continue;
                }
            }
            i10++;
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        int i = 2 % 2;
        int i2 = MediaBrowserCompatCallbackHandler + 43;
        AudioAttributesImplBaseParcelizer = i2 % 128;
        int i3 = i2 % 2;
        if (!this.read.isFinished()) {
            int i4 = MediaBrowserCompatCallbackHandler + 43;
            AudioAttributesImplBaseParcelizer = i4 % 128;
            int i5 = i4 % 2;
            if (this.read.computeScrollOffset()) {
                int i6 = AudioAttributesImplBaseParcelizer + 39;
                MediaBrowserCompatCallbackHandler = i6 % 128;
                int i7 = i6 % 2;
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.read.getCurrX();
                int currY = this.read.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (!ColorUtilsCompanion(currY)) {
                        this.read.abortAnimation();
                        scrollTo(currX, 0);
                    }
                }
                ViewCompat.IPostMessageServiceStubProxy(this);
                return;
            }
        }
        ColorUtilsCompanion(true);
    }

    private boolean ColorUtilsCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = MediaBrowserCompatCallbackHandler + 13;
        AudioAttributesImplBaseParcelizer = i3 % 128;
        int i4 = i3 % 2;
        if (this.IPostMessageServiceDefault.size() == 0) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
            WakelockPlusApiCodec();
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        ItemInfo itemInfoWakelockPlusApi = WakelockPlusApi();
        IsEnabledMessage();
        int i5 = itemInfoWakelockPlusApi.IsEnabledMessage;
        float f = itemInfoWakelockPlusApi.ColorUtilsCompanion;
        float f2 = itemInfoWakelockPlusApi.IsEnabledMessageCompanion;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
        WakelockPlusApiCodec();
        if (!this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        int i6 = MediaBrowserCompatCallbackHandler + 75;
        AudioAttributesImplBaseParcelizer = i6 % 128;
        return i6 % 2 != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void WakelockPlusApiCodec() {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.VerticalViewPager.WakelockPlusApiCodec():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ColorUtilsCompanion(boolean r10) {
        /*
            r9 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = r9.ITrustedWebActivityService_Parcel
            r2 = 1
            r3 = 0
            if (r1 != r0) goto L14
            int r1 = br.com.xp.components.VerticalViewPager.MediaBrowserCompatCallbackHandler
            int r1 = r1 + 3
            int r4 = r1 % 128
            br.com.xp.components.VerticalViewPager.AudioAttributesImplBaseParcelizer = r4
            int r1 = r1 % r0
            r1 = r2
            goto L15
        L14:
            r1 = r3
        L15:
            if (r1 == 0) goto L42
            r9.IsEnabledMessageCompanion(r3)
            android.widget.Scroller r4 = r9.read
            r4.abortAnimation()
            int r4 = r9.getScrollX()
            int r5 = r9.getScrollY()
            android.widget.Scroller r6 = r9.read
            int r6 = r6.getCurrX()
            android.widget.Scroller r7 = r9.read
            int r7 = r7.getCurrY()
            if (r4 != r6) goto L3f
            int r4 = br.com.xp.components.VerticalViewPager.MediaBrowserCompatCallbackHandler
            int r4 = r4 + r2
            int r8 = r4 % 128
            br.com.xp.components.VerticalViewPager.AudioAttributesImplBaseParcelizer = r8
            int r4 = r4 % r0
            if (r5 == r7) goto L42
        L3f:
            r9.scrollTo(r6, r7)
        L42:
            r9.INotificationSideChannelDefault = r3
            int r4 = br.com.xp.components.VerticalViewPager.MediaBrowserCompatCallbackHandler
            int r4 = r4 + 123
            int r5 = r4 % 128
            br.com.xp.components.VerticalViewPager.AudioAttributesImplBaseParcelizer = r5
            int r4 = r4 % r0
            r4 = r3
        L4e:
            java.util.ArrayList<br.com.xp.components.VerticalViewPager$ItemInfo> r5 = r9.IPostMessageServiceDefault
            int r5 = r5.size()
            if (r4 >= r5) goto L71
            java.util.ArrayList<br.com.xp.components.VerticalViewPager$ItemInfo> r5 = r9.IPostMessageServiceDefault
            java.lang.Object r5 = r5.get(r4)
            br.com.xp.components.VerticalViewPager$ItemInfo r5 = (br.com.xp.components.VerticalViewPager.ItemInfo) r5
            boolean r6 = r5.FlutterError
            if (r6 == 0) goto L6e
            int r1 = br.com.xp.components.VerticalViewPager.AudioAttributesImplBaseParcelizer
            int r1 = r1 + 47
            int r6 = r1 % 128
            br.com.xp.components.VerticalViewPager.MediaBrowserCompatCallbackHandler = r6
            int r1 = r1 % r0
            r5.FlutterError = r3
            r1 = r2
        L6e:
            int r4 = r4 + 1
            goto L4e
        L71:
            r1 = r1 ^ r2
            if (r1 == 0) goto L75
            goto L8d
        L75:
            int r1 = br.com.xp.components.VerticalViewPager.MediaBrowserCompatCallbackHandler
            int r1 = r1 + 95
            int r2 = r1 % 128
            br.com.xp.components.VerticalViewPager.AudioAttributesImplBaseParcelizer = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L8e
            if (r10 == 0) goto L88
            java.lang.Runnable r10 = r9._BOUNDARY
            androidx.core.view.ViewCompat.ColorUtils(r9, r10)
            return
        L88:
            java.lang.Runnable r10 = r9._BOUNDARY
            r10.run()
        L8d:
            return
        L8e:
            r10 = 0
            r10.hashCode()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.VerticalViewPager.ColorUtilsCompanion(boolean):void");
    }

    private boolean ColorUtilsCompanion(float f, float f2) {
        boolean z;
        int i = 2 % 2;
        int i2 = AudioAttributesImplBaseParcelizer + 113;
        MediaBrowserCompatCallbackHandler = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if ((f >= this.ICustomTabsServiceStub || f2 <= 0.0f) && (f <= getHeight() - this.ICustomTabsServiceStub || f2 >= 0.0f)) {
            int i3 = MediaBrowserCompatCallbackHandler + 101;
            AudioAttributesImplBaseParcelizer = i3 % 128;
            int i4 = i3 % 2;
            z = false;
        } else {
            z = true;
        }
        int i5 = AudioAttributesImplBaseParcelizer + 119;
        MediaBrowserCompatCallbackHandler = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    private void IsEnabledMessage(boolean z) {
        int i = 2 % 2;
        int childCount = getChildCount();
        int i2 = MediaBrowserCompatCallbackHandler + 91;
        AudioAttributesImplBaseParcelizer = i2 % 128;
        int i3 = i2 % 2;
        for (int i4 = 0; i4 < childCount; i4++) {
            int i5 = AudioAttributesImplBaseParcelizer + 15;
            MediaBrowserCompatCallbackHandler = i5 % 128;
            int i6 = i5 % 2;
            ViewCompat.IsEnabledMessageCompanion(getChildAt(i4), z ^ true ? 0 : 2, (Paint) null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0180  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instruction units count: 423
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.VerticalViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        PagerAdapter pagerAdapter;
        boolean zIsEnabledMessageCompanion;
        boolean zIsEnabledMessageCompanion2;
        boolean zFlutterError;
        int i = 2 % 2;
        int i2 = AudioAttributesImplBaseParcelizer + 79;
        int i3 = i2 % 128;
        MediaBrowserCompatCallbackHandler = i3;
        int i4 = i2 % 2;
        if (this.FlutterError) {
            int i5 = i3 + 117;
            AudioAttributesImplBaseParcelizer = i5 % 128;
            Object obj = null;
            if (i5 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            if (this.ICustomTabsServiceDefault) {
                return true;
            }
            if ((motionEvent.getAction() != 0 || motionEvent.getEdgeFlags() == 0) && (pagerAdapter = this.ToggleMessageCompanion) != null && pagerAdapter.ColorUtilsCompanion() != 0) {
                if (this.AudioAttributesImplApi21Parcelizer == null) {
                    int i6 = AudioAttributesImplBaseParcelizer + 125;
                    MediaBrowserCompatCallbackHandler = i6 % 128;
                    if (i6 % 2 != 0) {
                        this.AudioAttributesImplApi21Parcelizer = VelocityTracker.obtain();
                        int i7 = 65 / 0;
                    } else {
                        this.AudioAttributesImplApi21Parcelizer = VelocityTracker.obtain();
                    }
                }
                this.AudioAttributesImplApi21Parcelizer.addMovement(motionEvent);
                int action = motionEvent.getAction() & 255;
                if (action != 0) {
                    if (action != 1) {
                        if (action == 2) {
                            if (!this.IEngagementSignalsCallbackStub) {
                                int iColorUtilsCompanion = MotionEventCompat.ColorUtilsCompanion(motionEvent, this.Messages_gKt);
                                float fIsEnabledMessageCompanion = MotionEventCompat.IsEnabledMessageCompanion(motionEvent, iColorUtilsCompanion);
                                float fAbs = Math.abs(fIsEnabledMessageCompanion - this.IPostMessageService);
                                float fFlutterError = MotionEventCompat.FlutterError(motionEvent, iColorUtilsCompanion);
                                float fAbs2 = Math.abs(fFlutterError - this.IEngagementSignalsCallback_Parcel);
                                if (fAbs2 > this.write && fAbs2 > fAbs) {
                                    this.IEngagementSignalsCallbackStub = true;
                                    ToggleMessage();
                                    float f = this.ICustomTabsServiceStubProxy;
                                    this.IEngagementSignalsCallback_Parcel = fFlutterError - f > 0.0f ? f + this.write : f - this.write;
                                    this.IPostMessageService = fIsEnabledMessageCompanion;
                                    ColorUtils(1);
                                    IsEnabledMessageCompanion(true);
                                }
                            }
                            if (this.IEngagementSignalsCallbackStub) {
                                int i8 = MediaBrowserCompatCallbackHandler + 33;
                                AudioAttributesImplBaseParcelizer = i8 % 128;
                                if (i8 % 2 == 0) {
                                    FlutterError(MotionEventCompat.FlutterError(motionEvent, MotionEventCompat.ColorUtilsCompanion(motionEvent, this.Messages_gKt)));
                                    throw null;
                                }
                                zFlutterError = FlutterError(MotionEventCompat.FlutterError(motionEvent, MotionEventCompat.ColorUtilsCompanion(motionEvent, this.Messages_gKt)));
                                int i9 = MediaBrowserCompatCallbackHandler + 121;
                                AudioAttributesImplBaseParcelizer = i9 % 128;
                                int i10 = i9 % 2;
                            }
                        } else if (action != 3) {
                            if (action == 5) {
                                int iColorUtilsCompanion2 = MotionEventCompat.ColorUtilsCompanion(motionEvent);
                                this.IEngagementSignalsCallback_Parcel = MotionEventCompat.FlutterError(motionEvent, iColorUtilsCompanion2);
                                this.Messages_gKt = MotionEventCompat.ColorUtils(motionEvent, iColorUtilsCompanion2);
                            } else if (action == 6) {
                                int i11 = AudioAttributesImplBaseParcelizer + 51;
                                MediaBrowserCompatCallbackHandler = i11 % 128;
                                if (i11 % 2 != 0) {
                                    IsEnabledMessageCompanion(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1051057254, com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1051057259, new Object[]{this, motionEvent}, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion());
                                    this.IEngagementSignalsCallback_Parcel = MotionEventCompat.FlutterError(motionEvent, MotionEventCompat.ColorUtilsCompanion(motionEvent, this.Messages_gKt));
                                    int i12 = 53 / 0;
                                } else {
                                    IsEnabledMessageCompanion(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1051057254, com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1051057259, new Object[]{this, motionEvent}, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion());
                                    this.IEngagementSignalsCallback_Parcel = MotionEventCompat.FlutterError(motionEvent, MotionEventCompat.ColorUtilsCompanion(motionEvent, this.Messages_gKt));
                                }
                            }
                        } else if (!(!this.IEngagementSignalsCallbackStub)) {
                            int i13 = AudioAttributesImplBaseParcelizer + 69;
                            MediaBrowserCompatCallbackHandler = i13 % 128;
                            int i14 = i13 % 2;
                            ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1, true, 0, false);
                            this.Messages_gKt = -1;
                            ColorUtilsCompanion();
                            zIsEnabledMessageCompanion = this.AudioAttributesImplApi26Parcelizer.IsEnabledMessageCompanion();
                            zIsEnabledMessageCompanion2 = this.WakelockPlusApi.IsEnabledMessageCompanion();
                            zFlutterError = zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2;
                        }
                    } else if (this.IEngagementSignalsCallbackStub) {
                        int i15 = AudioAttributesImplBaseParcelizer + 5;
                        MediaBrowserCompatCallbackHandler = i15 % 128;
                        int i16 = i15 % 2;
                        VelocityTracker velocityTracker = this.AudioAttributesImplApi21Parcelizer;
                        velocityTracker.computeCurrentVelocity(1000, this.ITrustedWebActivityCallback);
                        int iFlutterError = (int) VelocityTrackerCompat.FlutterError(velocityTracker, this.Messages_gKt);
                        this.INotificationSideChannelDefault = true;
                        int iIsEnabledMessage = IsEnabledMessage();
                        int scrollY = getScrollY();
                        ItemInfo itemInfoWakelockPlusApi = WakelockPlusApi();
                        int i17 = itemInfoWakelockPlusApi.IsEnabledMessage;
                        int iColorUtilsCompanion3 = ColorUtilsCompanion(i17, ((scrollY / iIsEnabledMessage) - itemInfoWakelockPlusApi.ColorUtilsCompanion) / itemInfoWakelockPlusApi.IsEnabledMessageCompanion, iFlutterError, (int) (MotionEventCompat.FlutterError(motionEvent, MotionEventCompat.ColorUtilsCompanion(motionEvent, this.Messages_gKt)) - this.ICustomTabsServiceStubProxy));
                        IsEnabledMessage(iColorUtilsCompanion3, true, true, iFlutterError);
                        if (this.IconCompatParcelizer != null) {
                            if (i17 == iColorUtilsCompanion3) {
                                int iIndexOf = this.IPostMessageServiceDefault.indexOf(itemInfoWakelockPlusApi) + 1;
                                if (this.IPostMessageServiceDefault.size() > iIndexOf) {
                                    Object obj2 = this.IPostMessageServiceDefault.get(iIndexOf).ColorUtils;
                                    int i18 = AudioAttributesImplBaseParcelizer + 53;
                                    MediaBrowserCompatCallbackHandler = i18 % 128;
                                    int i19 = i18 % 2;
                                }
                            } else {
                                Object obj3 = itemInfoWakelockPlusApi.ColorUtils;
                            }
                        }
                        this.Messages_gKt = -1;
                        ColorUtilsCompanion();
                        zIsEnabledMessageCompanion = this.AudioAttributesImplApi26Parcelizer.IsEnabledMessageCompanion();
                        zIsEnabledMessageCompanion2 = this.WakelockPlusApi.IsEnabledMessageCompanion();
                        zFlutterError = zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2;
                    }
                    if (zFlutterError) {
                        ViewCompat.IPostMessageServiceStubProxy(this);
                    }
                } else {
                    this.read.abortAnimation();
                    this.INotificationSideChannelDefault = false;
                    IsEnabledMessageCompanion();
                    float x2 = motionEvent.getX();
                    this.ICustomTabsService_Parcel = x2;
                    this.IPostMessageService = x2;
                    float y = motionEvent.getY();
                    this.ICustomTabsServiceStubProxy = y;
                    this.IEngagementSignalsCallback_Parcel = y;
                    this.Messages_gKt = MotionEventCompat.ColorUtils(motionEvent, 0);
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d A[PHI: r1
      0x001d: PHI (r1v5 android.view.ViewParent) = (r1v4 android.view.ViewParent), (r1v12 android.view.ViewParent) binds: [B:8:0x001b, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ToggleMessage() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.components.VerticalViewPager.AudioAttributesImplBaseParcelizer
            int r1 = r1 + 43
            int r2 = r1 % 128
            br.com.xp.components.VerticalViewPager.MediaBrowserCompatCallbackHandler = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            android.view.ViewParent r1 = r3.getParent()
            int r2 = r0 / 0
            if (r1 == 0) goto L2a
            goto L1d
        L17:
            android.view.ViewParent r1 = r3.getParent()
            if (r1 == 0) goto L2a
        L1d:
            r2 = 1
            r1.requestDisallowInterceptTouchEvent(r2)
            int r1 = br.com.xp.components.VerticalViewPager.AudioAttributesImplBaseParcelizer
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xp.components.VerticalViewPager.MediaBrowserCompatCallbackHandler = r2
            int r1 = r1 % r0
        L2a:
            int r1 = br.com.xp.components.VerticalViewPager.MediaBrowserCompatCallbackHandler
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xp.components.VerticalViewPager.AudioAttributesImplBaseParcelizer = r2
            int r1 = r1 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.VerticalViewPager.ToggleMessage():void");
    }

    private boolean FlutterError(float f) {
        boolean z;
        int i = 2 % 2;
        float f2 = this.IEngagementSignalsCallback_Parcel;
        this.IEngagementSignalsCallback_Parcel = f;
        float scrollY = getScrollY() + (f2 - f);
        float fIsEnabledMessage = IsEnabledMessage();
        float f3 = this.ICustomTabsCallbackStubProxy * fIsEnabledMessage;
        float f4 = this.ITrustedWebActivityCallbackDefault * fIsEnabledMessage;
        ItemInfo itemInfo = this.IPostMessageServiceDefault.get(0);
        ArrayList<ItemInfo> arrayList = this.IPostMessageServiceDefault;
        boolean z2 = true;
        ItemInfo itemInfo2 = arrayList.get(arrayList.size() - 1);
        if (itemInfo.IsEnabledMessage != 0) {
            int i2 = AudioAttributesImplBaseParcelizer + 111;
            MediaBrowserCompatCallbackHandler = i2 % 128;
            int i3 = i2 % 2;
            f3 = itemInfo.ColorUtilsCompanion * fIsEnabledMessage;
            z = false;
        } else {
            int i4 = AudioAttributesImplBaseParcelizer + 35;
            MediaBrowserCompatCallbackHandler = i4 % 128;
            int i5 = i4 % 2;
            z = true;
        }
        if (itemInfo2.IsEnabledMessage != this.ToggleMessageCompanion.ColorUtilsCompanion() - 1) {
            int i6 = MediaBrowserCompatCallbackHandler + 43;
            AudioAttributesImplBaseParcelizer = i6 % 128;
            f4 = i6 % 2 == 0 ? itemInfo2.ColorUtilsCompanion / fIsEnabledMessage : itemInfo2.ColorUtilsCompanion * fIsEnabledMessage;
            z2 = false;
        }
        if (scrollY < f3) {
            int i7 = MediaBrowserCompatCallbackHandler + 87;
            AudioAttributesImplBaseParcelizer = i7 % 128;
            if (i7 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            zColorUtils = z ? this.AudioAttributesImplApi26Parcelizer.ColorUtils(Math.abs(f3 - scrollY) / fIsEnabledMessage) : false;
            int i8 = MediaBrowserCompatCallbackHandler + 47;
            AudioAttributesImplBaseParcelizer = i8 % 128;
            int i9 = i8 % 2;
            scrollY = f3;
        } else if (scrollY > f4) {
            zColorUtils = z2 ? this.WakelockPlusApi.ColorUtils(Math.abs(scrollY - f4) / fIsEnabledMessage) : false;
            scrollY = f4;
        }
        int i10 = (int) scrollY;
        this.IEngagementSignalsCallback_Parcel += scrollY - i10;
        scrollTo(getScrollX(), i10);
        ColorUtilsCompanion(i10);
        return zColorUtils;
    }

    private ItemInfo WakelockPlusApi() {
        float f;
        int i;
        int i2 = 2 % 2;
        int iIsEnabledMessage = IsEnabledMessage();
        float f2 = 0.0f;
        float scrollY = iIsEnabledMessage > 0 ? getScrollY() / iIsEnabledMessage : 0.0f;
        if (iIsEnabledMessage > 0) {
            int i3 = AudioAttributesImplBaseParcelizer + 97;
            MediaBrowserCompatCallbackHandler = i3 % 128;
            f = i3 % 2 != 0 ? this.ITrustedWebActivityCallback_Parcel % iIsEnabledMessage : this.ITrustedWebActivityCallback_Parcel / iIsEnabledMessage;
        } else {
            int i4 = MediaBrowserCompatCallbackHandler + 71;
            AudioAttributesImplBaseParcelizer = i4 % 128;
            int i5 = i4 % 2;
            f = 0.0f;
        }
        int i6 = 0;
        boolean z = true;
        int i7 = -1;
        ItemInfo itemInfo = null;
        float f3 = 0.0f;
        while (i6 < this.IPostMessageServiceDefault.size()) {
            ItemInfo itemInfo2 = this.IPostMessageServiceDefault.get(i6);
            if (!z && itemInfo2.IsEnabledMessage != (i = i7 + 1)) {
                itemInfo2 = this.INotificationSideChannelStub;
                itemInfo2.ColorUtilsCompanion = f2 + f3 + f;
                itemInfo2.IsEnabledMessage = i;
                int i8 = itemInfo2.IsEnabledMessage;
                itemInfo2.IsEnabledMessageCompanion = PagerAdapter.FlutterError();
                i6--;
            }
            ItemInfo itemInfo3 = itemInfo2;
            f2 = itemInfo3.ColorUtilsCompanion;
            float f4 = itemInfo3.IsEnabledMessageCompanion;
            if (!z && scrollY < f2) {
                return itemInfo;
            }
            if (scrollY < f4 + f2 + f || i6 == this.IPostMessageServiceDefault.size() - 1) {
                return itemInfo3;
            }
            i7 = itemInfo3.IsEnabledMessage;
            float f5 = itemInfo3.IsEnabledMessageCompanion;
            i6++;
            int i9 = MediaBrowserCompatCallbackHandler + 11;
            AudioAttributesImplBaseParcelizer = i9 % 128;
            int i10 = i9 % 2;
            z = false;
            itemInfo = itemInfo3;
            f3 = f5;
        }
        return itemInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int ColorUtilsCompanion(int r3, float r4, int r5, int r6) {
        /*
            r2 = this;
            r0 = 2
            int r1 = r0 % r0
            int r6 = java.lang.Math.abs(r6)
            int r1 = r2.ICustomTabsService
            if (r6 <= r1) goto L3f
            int r6 = br.com.xp.components.VerticalViewPager.AudioAttributesImplBaseParcelizer
            int r6 = r6 + 21
            int r1 = r6 % 128
            br.com.xp.components.VerticalViewPager.MediaBrowserCompatCallbackHandler = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L37
            int r6 = java.lang.Math.abs(r5)
            int r1 = r2.IPostMessageServiceStub
            if (r6 <= r1) goto L3f
            if (r5 > 0) goto L64
            int r4 = br.com.xp.components.VerticalViewPager.AudioAttributesImplBaseParcelizer
            int r4 = r4 + 45
            int r5 = r4 % 128
            br.com.xp.components.VerticalViewPager.MediaBrowserCompatCallbackHandler = r5
            int r4 = r4 % r0
            int r3 = r3 + 1
            int r5 = r5 + 31
            int r4 = r5 % 128
            br.com.xp.components.VerticalViewPager.AudioAttributesImplBaseParcelizer = r4
            int r5 = r5 % r0
            if (r5 != 0) goto L64
            r4 = 4
            int r4 = r4 % r4
            goto L64
        L37:
            java.lang.Math.abs(r5)
            r3 = 0
            r3.hashCode()
            throw r3
        L3f:
            int r5 = r2.WakelockPlusApiCompanionExternalSyntheticLambda1
            if (r3 < r5) goto L54
            int r5 = br.com.xp.components.VerticalViewPager.AudioAttributesImplBaseParcelizer
            int r5 = r5 + 103
            int r6 = r5 % 128
            br.com.xp.components.VerticalViewPager.MediaBrowserCompatCallbackHandler = r6
            int r5 = r5 % r0
            if (r5 == 0) goto L50
            r5 = 5
            int r5 = r5 % r0
        L50:
            r5 = 1053609165(0x3ecccccd, float:0.4)
            goto L60
        L54:
            int r5 = br.com.xp.components.VerticalViewPager.MediaBrowserCompatCallbackHandler
            int r5 = r5 + 61
            int r6 = r5 % 128
            br.com.xp.components.VerticalViewPager.AudioAttributesImplBaseParcelizer = r6
            int r5 = r5 % r0
            r5 = 1058642330(0x3f19999a, float:0.6)
        L60:
            float r3 = (float) r3
            float r3 = r3 + r4
            float r3 = r3 + r5
            int r3 = (int) r3
        L64:
            java.util.ArrayList<br.com.xp.components.VerticalViewPager$ItemInfo> r4 = r2.IPostMessageServiceDefault
            int r4 = r4.size()
            if (r4 <= 0) goto L8f
            java.util.ArrayList<br.com.xp.components.VerticalViewPager$ItemInfo> r4 = r2.IPostMessageServiceDefault
            r5 = 0
            java.lang.Object r4 = r4.get(r5)
            br.com.xp.components.VerticalViewPager$ItemInfo r4 = (br.com.xp.components.VerticalViewPager.ItemInfo) r4
            java.util.ArrayList<br.com.xp.components.VerticalViewPager$ItemInfo> r5 = r2.IPostMessageServiceDefault
            int r6 = r5.size()
            int r6 = r6 + (-1)
            java.lang.Object r5 = r5.get(r6)
            br.com.xp.components.VerticalViewPager$ItemInfo r5 = (br.com.xp.components.VerticalViewPager.ItemInfo) r5
            int r4 = r4.IsEnabledMessage
            int r5 = r5.IsEnabledMessage
            int r3 = java.lang.Math.min(r3, r5)
            int r3 = java.lang.Math.max(r4, r3)
        L8f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.VerticalViewPager.ColorUtilsCompanion(int, float, int, int):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r1.ColorUtilsCompanion() <= 1) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002e A[PHI: r1
      0x002e: PHI (r1v15 androidx.viewpager.widget.PagerAdapter) = (r1v14 androidx.viewpager.widget.PagerAdapter), (r1v17 androidx.viewpager.widget.PagerAdapter) binds: [B:12:0x002c, B:9:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void draw(android.graphics.Canvas r9) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.VerticalViewPager.draw(android.graphics.Canvas):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onDraw(android.graphics.Canvas r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.VerticalViewPager.onDraw(android.graphics.Canvas):void");
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        VerticalViewPager verticalViewPager = (VerticalViewPager) objArr[0];
        MotionEvent motionEvent = (MotionEvent) objArr[1];
        int i = 2 % 2;
        int i2 = AudioAttributesImplBaseParcelizer + 9;
        MediaBrowserCompatCallbackHandler = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = MotionEventCompat.ColorUtilsCompanion(motionEvent);
        Object obj = null;
        if (MotionEventCompat.ColorUtils(motionEvent, iColorUtilsCompanion) == verticalViewPager.Messages_gKt) {
            int i4 = AudioAttributesImplBaseParcelizer + 101;
            MediaBrowserCompatCallbackHandler = i4 % 128;
            if (i4 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i5 = iColorUtilsCompanion == 0 ? 1 : 0;
            verticalViewPager.IEngagementSignalsCallback_Parcel = MotionEventCompat.FlutterError(motionEvent, i5);
            verticalViewPager.Messages_gKt = MotionEventCompat.ColorUtils(motionEvent, i5);
            VelocityTracker velocityTracker = verticalViewPager.AudioAttributesImplApi21Parcelizer;
            if (velocityTracker != null) {
                int i6 = AudioAttributesImplBaseParcelizer + 63;
                MediaBrowserCompatCallbackHandler = i6 % 128;
                int i7 = i6 % 2;
                velocityTracker.clear();
                int i8 = AudioAttributesImplBaseParcelizer + 107;
                MediaBrowserCompatCallbackHandler = i8 % 128;
                int i9 = i8 % 2;
            }
        }
        return null;
    }

    private void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = MediaBrowserCompatCallbackHandler + 83;
        int i3 = i2 % 128;
        AudioAttributesImplBaseParcelizer = i3;
        int i4 = i2 % 2;
        this.IEngagementSignalsCallbackStub = false;
        this.IEngagementSignalsCallbackStubProxy = false;
        VelocityTracker velocityTracker = this.AudioAttributesImplApi21Parcelizer;
        if (velocityTracker != null) {
            int i5 = i3 + 113;
            MediaBrowserCompatCallbackHandler = i5 % 128;
            int i6 = i5 % 2;
            velocityTracker.recycle();
            this.AudioAttributesImplApi21Parcelizer = null;
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        int i2 = 2 % 2;
        int i3 = MediaBrowserCompatCallbackHandler + 9;
        AudioAttributesImplBaseParcelizer = i3 % 128;
        if (i3 % 2 != 0 ? this.ToggleMessageCompanion == null : this.ToggleMessageCompanion == null) {
            return false;
        }
        int iIsEnabledMessage = IsEnabledMessage();
        int scrollY = getScrollY();
        if (i >= 0) {
            return i > 0 && scrollY < ((int) (((float) iIsEnabledMessage) * this.ITrustedWebActivityCallbackDefault));
        }
        if (scrollY <= ((int) (iIsEnabledMessage * this.ICustomTabsCallbackStubProxy))) {
            return false;
        }
        int i4 = AudioAttributesImplBaseParcelizer + 35;
        MediaBrowserCompatCallbackHandler = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    private boolean ColorUtilsCompanion(View view, boolean z, int i, int i2, int i3) {
        int i4;
        int i5 = 2 % 2;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            int i6 = MediaBrowserCompatCallbackHandler + 95;
            AudioAttributesImplBaseParcelizer = i6 % 128;
            int i7 = i6 % 2;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                int i8 = MediaBrowserCompatCallbackHandler + 5;
                AudioAttributesImplBaseParcelizer = i8 % 128;
                int i9 = i8 % 2;
                View childAt = viewGroup.getChildAt(childCount);
                int i10 = i2 + scrollX;
                if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop()) {
                    int i11 = MediaBrowserCompatCallbackHandler + 111;
                    AudioAttributesImplBaseParcelizer = i11 % 128;
                    int i12 = i11 % 2;
                    if (i4 >= childAt.getBottom()) {
                        continue;
                    } else if (ColorUtilsCompanion(childAt, true, i, i10 - childAt.getLeft(), i4 - childAt.getTop())) {
                        return true;
                    }
                }
            }
        }
        if (z) {
            int i13 = MediaBrowserCompatCallbackHandler + 89;
            AudioAttributesImplBaseParcelizer = i13 % 128;
            int i14 = i13 % 2;
            if (ViewCompat.IsEnabledMessageCompanion(view, -i)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplBaseParcelizer + 21;
        MediaBrowserCompatCallbackHandler = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 89 / 0;
            if (super.dispatchKeyEvent(keyEvent)) {
                return true;
            }
        } else if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        Object[] objArr = {this, keyEvent};
        if (((Boolean) IsEnabledMessageCompanion(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 233604153, com.xpinc.soma.progress.R.ColorUtilsCompanion(), -233604150, objArr, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion())).booleanValue()) {
            return true;
        }
        int i4 = AudioAttributesImplBaseParcelizer + 105;
        MediaBrowserCompatCallbackHandler = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int keyCode;
        boolean zFlutterError = false;
        VerticalViewPager verticalViewPager = (VerticalViewPager) objArr[0];
        KeyEvent keyEvent = (KeyEvent) objArr[1];
        int i = 2 % 2;
        if (keyEvent.getAction() == 0) {
            int i2 = MediaBrowserCompatCallbackHandler + 29;
            AudioAttributesImplBaseParcelizer = i2 % 128;
            if (i2 % 2 != 0 ? (keyCode = keyEvent.getKeyCode()) == 21 : (keyCode = keyEvent.getKeyCode()) == 71) {
                zFlutterError = verticalViewPager.FlutterError(17);
            } else {
                int i3 = MediaBrowserCompatCallbackHandler + 91;
                AudioAttributesImplBaseParcelizer = i3 % 128;
                if (i3 % 2 != 0 ? keyCode == 22 : keyCode == 8) {
                    zFlutterError = verticalViewPager.FlutterError(66);
                }
            }
        }
        return Boolean.valueOf(zFlutterError);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean FlutterError(int r12) {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.VerticalViewPager.FlutterError(int):boolean");
    }

    private Rect ColorUtilsCompanion(Rect rect, View view) {
        int i = 2 % 2;
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            int i2 = MediaBrowserCompatCallbackHandler + 61;
            AudioAttributesImplBaseParcelizer = i2 % 128;
            int i3 = i2 % 2;
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while (parent instanceof ViewGroup) {
            int i4 = AudioAttributesImplBaseParcelizer + 69;
            int i5 = i4 % 128;
            MediaBrowserCompatCallbackHandler = i5;
            if (i4 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (parent == this) {
                break;
            }
            int i6 = i5 + 83;
            AudioAttributesImplBaseParcelizer = i6 % 128;
            int i7 = i6 % 2;
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
            int i8 = MediaBrowserCompatCallbackHandler + 81;
            AudioAttributesImplBaseParcelizer = i8 % 128;
            int i9 = i8 % 2;
        }
        return rect;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        VerticalViewPager verticalViewPager = (VerticalViewPager) objArr[0];
        int i = 2 % 2;
        int i2 = AudioAttributesImplBaseParcelizer + 35;
        MediaBrowserCompatCallbackHandler = i2 % 128;
        int i3 = i2 % 2;
        int i4 = verticalViewPager.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (i4 <= 0) {
            return false;
        }
        verticalViewPager.setCurrentItem(i4 - 1, true);
        int i5 = MediaBrowserCompatCallbackHandler + 125;
        AudioAttributesImplBaseParcelizer = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002a, code lost:
    
        if (r2 < 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        if (r5.WakelockPlusApiCompanionExternalSyntheticLambda1 < (r1.ColorUtilsCompanion() - 1)) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        setCurrentItem(r5.WakelockPlusApiCompanionExternalSyntheticLambda1 + 1, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b A[PHI: r1
      0x001b: PHI (r1v5 androidx.viewpager.widget.PagerAdapter) = (r1v4 androidx.viewpager.widget.PagerAdapter), (r1v10 androidx.viewpager.widget.PagerAdapter) binds: [B:8:0x0019, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean WakelockPlusApiCompanioncodec2() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.components.VerticalViewPager.MediaBrowserCompatCallbackHandler
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xp.components.VerticalViewPager.AudioAttributesImplBaseParcelizer = r2
            int r1 = r1 % r0
            r3 = 0
            if (r1 != 0) goto L17
            androidx.viewpager.widget.PagerAdapter r1 = r5.ToggleMessageCompanion
            r4 = 72
            int r4 = r4 / r3
            if (r1 == 0) goto L3d
            goto L1b
        L17:
            androidx.viewpager.widget.PagerAdapter r1 = r5.ToggleMessageCompanion
            if (r1 == 0) goto L3d
        L1b:
            int r2 = r2 + 119
            int r4 = r2 % 128
            br.com.xp.components.VerticalViewPager.MediaBrowserCompatCallbackHandler = r4
            int r2 = r2 % r0
            r0 = 1
            if (r2 == 0) goto L2d
            int r2 = r5.WakelockPlusApiCompanionExternalSyntheticLambda1
            r1.ColorUtilsCompanion()
            if (r2 >= 0) goto L3d
            goto L36
        L2d:
            int r2 = r5.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1.ColorUtilsCompanion()
            int r1 = r1 - r0
            if (r2 >= r1) goto L3d
        L36:
            int r1 = r5.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + r0
            r5.setCurrentItem(r1, r0)
            return r0
        L3d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.VerticalViewPager.WakelockPlusApiCompanioncodec2():boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        int i3 = 2 % 2;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                View childAt = getChildAt(i4);
                if (childAt.getVisibility() == 0) {
                    int i5 = AudioAttributesImplBaseParcelizer + 29;
                    MediaBrowserCompatCallbackHandler = i5 % 128;
                    int i6 = i5 % 2;
                    ItemInfo itemInfoIsEnabledMessage = IsEnabledMessage(childAt);
                    if (itemInfoIsEnabledMessage != null && itemInfoIsEnabledMessage.IsEnabledMessage == this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                        int i7 = MediaBrowserCompatCallbackHandler + 41;
                        AudioAttributesImplBaseParcelizer = i7 % 128;
                        int i8 = i7 % 2;
                        childAt.addFocusables(arrayList, i, i2);
                    }
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i2 & 1) == 1 && !(true ^ isInTouchMode()) && !isFocusableInTouchMode()) {
                int i9 = AudioAttributesImplBaseParcelizer + 111;
                MediaBrowserCompatCallbackHandler = i9 % 128;
                if (i9 % 2 != 0) {
                    throw null;
                }
                return;
            }
            if (arrayList != null) {
                int i10 = AudioAttributesImplBaseParcelizer + 53;
                MediaBrowserCompatCallbackHandler = i10 % 128;
                int i11 = i10 % 2;
                arrayList.add(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        int i = 2 % 2;
        int i2 = MediaBrowserCompatCallbackHandler + 39;
        AudioAttributesImplBaseParcelizer = i2 % 128;
        int i3 = i2 % 2;
        int i4 = 0;
        while (i4 < getChildCount()) {
            int i5 = AudioAttributesImplBaseParcelizer + 3;
            MediaBrowserCompatCallbackHandler = i5 % 128;
            Object obj = null;
            if (i5 % 2 != 0) {
                getChildAt(i4).getVisibility();
                obj.hashCode();
                throw null;
            }
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() == 0) {
                int i6 = MediaBrowserCompatCallbackHandler + 87;
                AudioAttributesImplBaseParcelizer = i6 % 128;
                int i7 = i6 % 2;
                ItemInfo itemInfoIsEnabledMessage = IsEnabledMessage(childAt);
                if (itemInfoIsEnabledMessage != null && itemInfoIsEnabledMessage.IsEnabledMessage == this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                    int i8 = AudioAttributesImplBaseParcelizer + 29;
                    MediaBrowserCompatCallbackHandler = i8 % 128;
                    int i9 = i8 % 2;
                    childAt.addTouchables(arrayList);
                    if (i9 != 0) {
                        obj.hashCode();
                        throw null;
                    }
                }
            }
            i4++;
            int i10 = AudioAttributesImplBaseParcelizer + 7;
            MediaBrowserCompatCallbackHandler = i10 % 128;
            int i11 = i10 % 2;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        ItemInfo itemInfoIsEnabledMessage;
        int i5 = 2 % 2;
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
            if (childAt.getVisibility() == 0 && (itemInfoIsEnabledMessage = IsEnabledMessage(childAt)) != null && itemInfoIsEnabledMessage.IsEnabledMessage == this.WakelockPlusApiCompanionExternalSyntheticLambda1 && childAt.requestFocus(i, rect)) {
                int i6 = MediaBrowserCompatCallbackHandler + 81;
                AudioAttributesImplBaseParcelizer = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
            i2 += i4;
            int i8 = AudioAttributesImplBaseParcelizer + 117;
            MediaBrowserCompatCallbackHandler = i8 % 128;
            int i9 = i8 % 2;
        }
        return false;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        ItemInfo itemInfoIsEnabledMessage;
        int i = 2 % 2;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            int i3 = MediaBrowserCompatCallbackHandler + 27;
            AudioAttributesImplBaseParcelizer = i3 % 128;
            int i4 = i3 % 2;
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (itemInfoIsEnabledMessage = IsEnabledMessage(childAt)) != null && itemInfoIsEnabledMessage.IsEnabledMessage == this.WakelockPlusApiCompanionExternalSyntheticLambda1 && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                int i5 = AudioAttributesImplBaseParcelizer + 95;
                MediaBrowserCompatCallbackHandler = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        int i = 2 % 2;
        LayoutParams layoutParams = new LayoutParams();
        int i2 = MediaBrowserCompatCallbackHandler + 49;
        AudioAttributesImplBaseParcelizer = i2 % 128;
        int i3 = i2 % 2;
        return layoutParams;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplBaseParcelizer + 81;
        MediaBrowserCompatCallbackHandler = i2 % 128;
        int i3 = i2 % 2;
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        int i4 = AudioAttributesImplBaseParcelizer + 87;
        MediaBrowserCompatCallbackHandler = i4 % 128;
        int i5 = i4 % 2;
        return layoutParamsGenerateDefaultLayoutParams;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected boolean checkLayoutParams(android.view.ViewGroup.LayoutParams r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.components.VerticalViewPager.MediaBrowserCompatCallbackHandler
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xp.components.VerticalViewPager.AudioAttributesImplBaseParcelizer = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L18
            boolean r1 = r6 instanceof br.com.xp.components.VerticalViewPager.LayoutParams
            r4 = 63
            int r4 = r4 / r3
            if (r1 == 0) goto L2d
            goto L1d
        L18:
            boolean r1 = r6 instanceof br.com.xp.components.VerticalViewPager.LayoutParams
            if (r1 == r2) goto L1d
            goto L2d
        L1d:
            boolean r6 = super.checkLayoutParams(r6)
            if (r6 == 0) goto L2d
            int r6 = br.com.xp.components.VerticalViewPager.AudioAttributesImplBaseParcelizer
            int r6 = r6 + 37
            int r1 = r6 % 128
            br.com.xp.components.VerticalViewPager.MediaBrowserCompatCallbackHandler = r1
            int r6 = r6 % r0
            goto L2e
        L2d:
            r2 = r3
        L2e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.VerticalViewPager.checkLayoutParams(android.view.ViewGroup$LayoutParams):boolean");
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        int i = 2 % 2;
        LayoutParams layoutParams = new LayoutParams(getContext(), attributeSet);
        int i2 = AudioAttributesImplBaseParcelizer + 37;
        MediaBrowserCompatCallbackHandler = i2 % 128;
        if (i2 % 2 == 0) {
            return layoutParams;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    class MyAccessibilityDelegate extends AccessibilityDelegateCompat {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        MyAccessibilityDelegate() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 31;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(VerticalViewPager.class.getName());
            AccessibilityRecordCompat accessibilityRecordCompatColorUtilsCompanion = AccessibilityRecordCompat.ColorUtilsCompanion();
            accessibilityRecordCompatColorUtilsCompanion.IsEnabledMessage(IsEnabledMessageCompanion());
            if (accessibilityEvent.getEventType() != 4096 || VerticalViewPager.FlutterError(VerticalViewPager.this) == null) {
                return;
            }
            int i4 = IsEnabledMessage + 67;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                accessibilityRecordCompatColorUtilsCompanion.FlutterError(VerticalViewPager.FlutterError(VerticalViewPager.this).ColorUtilsCompanion());
                accessibilityRecordCompatColorUtilsCompanion.ColorUtilsCompanion(VerticalViewPager.IsEnabledMessageCompanion(VerticalViewPager.this));
                accessibilityRecordCompatColorUtilsCompanion.IsEnabledMessage(VerticalViewPager.IsEnabledMessageCompanion(VerticalViewPager.this));
            } else {
                accessibilityRecordCompatColorUtilsCompanion.FlutterError(VerticalViewPager.FlutterError(VerticalViewPager.this).ColorUtilsCompanion());
                accessibilityRecordCompatColorUtilsCompanion.ColorUtilsCompanion(VerticalViewPager.IsEnabledMessageCompanion(VerticalViewPager.this));
                accessibilityRecordCompatColorUtilsCompanion.IsEnabledMessage(VerticalViewPager.IsEnabledMessageCompanion(VerticalViewPager.this));
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0046  */
        @Override // androidx.core.view.AccessibilityDelegateCompat
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onInitializeAccessibilityNodeInfo(android.view.View r4, androidx.core.view.accessibility.AccessibilityNodeInfoCompat r5) {
            /*
                r3 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xp.components.VerticalViewPager.MyAccessibilityDelegate.IsEnabledMessage
                int r1 = r1 + 13
                int r2 = r1 % 128
                br.com.xp.components.VerticalViewPager.MyAccessibilityDelegate.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                r2 = 1
                if (r1 == 0) goto L2b
                super.onInitializeAccessibilityNodeInfo(r4, r5)
                java.lang.Class<br.com.xp.components.VerticalViewPager> r4 = br.com.xp.components.VerticalViewPager.class
                java.lang.String r4 = r4.getName()
                r5.IsEnabledMessage(r4)
                boolean r4 = r3.IsEnabledMessageCompanion()
                r5._CREATION(r4)
                br.com.xp.components.VerticalViewPager r4 = br.com.xp.components.VerticalViewPager.this
                boolean r4 = r4.canScrollVertically(r2)
                if (r4 == 0) goto L4b
                goto L46
            L2b:
                super.onInitializeAccessibilityNodeInfo(r4, r5)
                java.lang.Class<br.com.xp.components.VerticalViewPager> r4 = br.com.xp.components.VerticalViewPager.class
                java.lang.String r4 = r4.getName()
                r5.IsEnabledMessage(r4)
                boolean r4 = r3.IsEnabledMessageCompanion()
                r5._CREATION(r4)
                br.com.xp.components.VerticalViewPager r4 = br.com.xp.components.VerticalViewPager.this
                boolean r4 = r4.canScrollVertically(r2)
                if (r4 == 0) goto L4b
            L46:
                r4 = 4096(0x1000, float:5.74E-42)
                r5.ColorUtils(r4)
            L4b:
                br.com.xp.components.VerticalViewPager r4 = br.com.xp.components.VerticalViewPager.this
                r1 = -1
                boolean r4 = r4.canScrollVertically(r1)
                if (r4 == 0) goto L70
                int r4 = br.com.xp.components.VerticalViewPager.MyAccessibilityDelegate.IsEnabledMessage
                int r4 = r4 + 59
                int r1 = r4 % 128
                br.com.xp.components.VerticalViewPager.MyAccessibilityDelegate.IsEnabledMessageCompanion = r1
                int r4 = r4 % r0
                r4 = 8192(0x2000, float:1.148E-41)
                r5.ColorUtils(r4)
                int r4 = br.com.xp.components.VerticalViewPager.MyAccessibilityDelegate.IsEnabledMessage
                int r4 = r4 + 97
                int r5 = r4 % 128
                br.com.xp.components.VerticalViewPager.MyAccessibilityDelegate.IsEnabledMessageCompanion = r5
                int r4 = r4 % r0
                if (r4 == 0) goto L70
                r4 = 3
                int r4 = r4 % 4
            L70:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.VerticalViewPager.MyAccessibilityDelegate.onInitializeAccessibilityNodeInfo(android.view.View, androidx.core.view.accessibility.AccessibilityNodeInfoCompat):void");
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            int i2 = 2 % 2;
            if (super.performAccessibilityAction(view, i, bundle)) {
                int i3 = IsEnabledMessageCompanion + 65;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return true;
            }
            if (i == 4096) {
                if (!VerticalViewPager.this.canScrollVertically(1)) {
                    return false;
                }
                VerticalViewPager verticalViewPager = VerticalViewPager.this;
                verticalViewPager.setCurrentItem(VerticalViewPager.IsEnabledMessageCompanion(verticalViewPager) + 1);
                return true;
            }
            if (i != 8192) {
                int i5 = IsEnabledMessageCompanion + 63;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return false;
                }
                throw null;
            }
            if (!VerticalViewPager.this.canScrollVertically(-1)) {
                return false;
            }
            VerticalViewPager verticalViewPager2 = VerticalViewPager.this;
            verticalViewPager2.setCurrentItem(VerticalViewPager.IsEnabledMessageCompanion(verticalViewPager2) - 1);
            return true;
        }

        private boolean IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 77;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                VerticalViewPager.FlutterError(VerticalViewPager.this);
                throw null;
            }
            if (VerticalViewPager.FlutterError(VerticalViewPager.this) != null) {
                int i3 = IsEnabledMessage + 25;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    if (VerticalViewPager.FlutterError(VerticalViewPager.this).ColorUtilsCompanion() > 0) {
                        return false;
                    }
                } else if (VerticalViewPager.FlutterError(VerticalViewPager.this).ColorUtilsCompanion() > 1) {
                    return true;
                }
            }
            int i4 = IsEnabledMessageCompanion + 11;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
    }

    class PagerObserver extends DataSetObserver {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        private PagerObserver() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            int i = 2 % 2;
            int i2 = ColorUtils + 43;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Object[] objArr = {VerticalViewPager.this};
            VerticalViewPager.IsEnabledMessageCompanion(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1554478514, com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1554478508, objArr, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion());
            int i4 = IsEnabledMessage + 19;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            int i = 2 % 2;
            int i2 = ColorUtils + 9;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Object[] objArr = {VerticalViewPager.this};
            VerticalViewPager.IsEnabledMessageCompanion(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1554478514, com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1554478508, objArr, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion());
            int i4 = IsEnabledMessage + 55;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        /* synthetic */ PagerObserver(VerticalViewPager verticalViewPager, byte b) {
            this();
        }
    }

    public static class LayoutParams extends ViewGroup.LayoutParams {
        public int ColorUtils;
        float ColorUtilsCompanion;
        int FlutterError;
        public boolean IsEnabledMessage;
        boolean IsEnabledMessageCompanion;
        int WakelockPlusApiCompanion;

        public LayoutParams() {
            super(-1, -1);
            this.ColorUtilsCompanion = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.ColorUtilsCompanion = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, VerticalViewPager.ColorUtils());
            this.ColorUtils = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static class ViewPositionComparator implements Comparator<View> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        ViewPositionComparator() {
        }

        @Override // java.util.Comparator
        public /* synthetic */ int compare(View view, View view2) {
            int i = 2 % 2;
            int i2 = ColorUtils + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(view, view2);
            int i4 = IsEnabledMessage + 63;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return iIsEnabledMessageCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static int IsEnabledMessageCompanion(View view, View view2) {
            int i = 2 % 2;
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            if (layoutParams.IsEnabledMessage == layoutParams2.IsEnabledMessage) {
                return layoutParams.WakelockPlusApiCompanion - layoutParams2.WakelockPlusApiCompanion;
            }
            int i2 = IsEnabledMessage + 11;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            if (!layoutParams.IsEnabledMessage) {
                return -1;
            }
            int i4 = IsEnabledMessage + 27;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return 1;
        }
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        VerticalViewPager verticalViewPager = (VerticalViewPager) objArr[0];
        int i = 2 % 2;
        int i2 = MediaBrowserCompatCallbackHandler + 87;
        AudioAttributesImplBaseParcelizer = i2 % 128;
        int i3 = i2 % 2;
        verticalViewPager.ColorUtils(0);
        int i4 = AudioAttributesImplBaseParcelizer + 85;
        MediaBrowserCompatCallbackHandler = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public void setOnPageHiddenListener(OnPageHiddenListener onPageHiddenListener) {
        int i = 2 % 2;
        int i2 = MediaBrowserCompatCallbackHandler + 9;
        int i3 = i2 % 128;
        AudioAttributesImplBaseParcelizer = i3;
        int i4 = i2 % 2;
        this.IconCompatParcelizer = onPageHiddenListener;
        int i5 = i3 + 45;
        MediaBrowserCompatCallbackHandler = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public void setOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        int i = 2 % 2;
        int i2 = MediaBrowserCompatCallbackHandler;
        int i3 = i2 + 9;
        AudioAttributesImplBaseParcelizer = i3 % 128;
        int i4 = i3 % 2;
        this.ITrustedWebActivityCallbackStub = onPageChangeListener;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 93;
        AudioAttributesImplBaseParcelizer = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 43 / 0;
        }
    }

    private void ColorUtils(int i, boolean z, boolean z2) {
        Object[] objArr = {this, Integer.valueOf(i), Boolean.valueOf(z), Boolean.valueOf(z2)};
        IsEnabledMessageCompanion(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1312965294, com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1312965292, objArr, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion());
    }

    public void setCanScroll(boolean z) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplBaseParcelizer;
        int i3 = i2 + 65;
        MediaBrowserCompatCallbackHandler = i3 % 128;
        int i4 = i3 % 2;
        this.FlutterError = z;
        int i5 = i2 + 65;
        MediaBrowserCompatCallbackHandler = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0() {
        Object[] objArr = {this};
        return ((Boolean) IsEnabledMessageCompanion(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -742095832, com.xpinc.soma.progress.R.ColorUtilsCompanion(), 742095832, objArr, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion())).booleanValue();
    }

    private boolean ColorUtilsCompanion(KeyEvent keyEvent) {
        Object[] objArr = {this, keyEvent};
        return ((Boolean) IsEnabledMessageCompanion(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 233604153, com.xpinc.soma.progress.R.ColorUtilsCompanion(), -233604150, objArr, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion())).booleanValue();
    }

    private static float IsEnabledMessage(float f) {
        Object[] objArr = {Float.valueOf(f)};
        return ((Float) IsEnabledMessageCompanion(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 23317490, com.xpinc.soma.progress.R.ColorUtilsCompanion(), -23317489, objArr, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion())).floatValue();
    }

    final void FlutterError() {
        IsEnabledMessageCompanion(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1554478514, com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1554478508, new Object[]{this}, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion());
    }

    private void IsEnabledMessageCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplBaseParcelizer;
        int i3 = i2 + 5;
        MediaBrowserCompatCallbackHandler = i3 % 128;
        int i4 = i3 % 2;
        if (this.RemoteActionCompatParcelizer != z) {
            this.RemoteActionCompatParcelizer = z;
        }
        int i5 = i2 + 19;
        MediaBrowserCompatCallbackHandler = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 5 / 0;
        }
    }

    private void ToggleMessageCompanion() {
        IsEnabledMessageCompanion(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -351323126, com.xpinc.soma.progress.R.ColorUtilsCompanion(), 351323130, new Object[]{this}, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion());
    }

    private void FlutterError(MotionEvent motionEvent) {
        IsEnabledMessageCompanion(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1051057254, com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1051057259, new Object[]{this, motionEvent}, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion());
    }

    static /* bridge */ /* synthetic */ int[] ColorUtils() {
        int i = 2 % 2;
        int i2 = MediaBrowserCompatCallbackHandler;
        int i3 = i2 + 53;
        AudioAttributesImplBaseParcelizer = i3 % 128;
        int i4 = i3 % 2;
        int[] iArr = IsEnabledMessageCompanion;
        int i5 = i2 + 35;
        AudioAttributesImplBaseParcelizer = i5 % 128;
        int i6 = i5 % 2;
        return iArr;
    }

    static /* bridge */ /* synthetic */ int IsEnabledMessageCompanion(VerticalViewPager verticalViewPager) {
        int i = 2 % 2;
        int i2 = MediaBrowserCompatCallbackHandler + 111;
        AudioAttributesImplBaseParcelizer = i2 % 128;
        int i3 = i2 % 2;
        int i4 = verticalViewPager.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (i3 != 0) {
            return i4;
        }
        throw null;
    }

    static /* bridge */ /* synthetic */ PagerAdapter FlutterError(VerticalViewPager verticalViewPager) {
        int i = 2 % 2;
        int i2 = AudioAttributesImplBaseParcelizer + 123;
        int i3 = i2 % 128;
        MediaBrowserCompatCallbackHandler = i3;
        int i4 = i2 % 2;
        PagerAdapter pagerAdapter = verticalViewPager.ToggleMessageCompanion;
        int i5 = i3 + 35;
        AudioAttributesImplBaseParcelizer = i5 % 128;
        int i6 = i5 % 2;
        return pagerAdapter;
    }
}
