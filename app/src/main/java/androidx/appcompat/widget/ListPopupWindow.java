package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.core.widget.PopupWindowCompat;
import com.dynatrace.android.callback.Callback;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class ListPopupWindow implements ShowableListMenu {
    private static Method FlutterError;
    private static Method IsEnabledMessageCompanion;
    private static Method ToggleMessage;
    private boolean ArtificialStackFrames;
    DropDownListView ColorUtils;
    final Handler ColorUtilsCompanion;
    private boolean CoroutineDebuggingKt;
    private int ICustomTabsCallback;
    private Drawable ICustomTabsCallbackDefault;
    private final ListSelectorHider ICustomTabsCallbackStub;
    private boolean ICustomTabsCallbackStubProxy;
    private AdapterView.OnItemSelectedListener ICustomTabsCallback_Parcel;
    private AdapterView.OnItemClickListener ICustomTabsService;
    private Rect ICustomTabsServiceDefault;
    private int ICustomTabsServiceStub;
    private boolean ICustomTabsServiceStubProxy;
    private DataSetObserver ICustomTabsService_Parcel;
    private boolean IEngagementSignalsCallback;
    private boolean IEngagementSignalsCallbackDefault;
    private View IEngagementSignalsCallbackStub;
    private final Rect IEngagementSignalsCallbackStubProxy;
    private final PopupTouchInterceptor IEngagementSignalsCallback_Parcel;
    private Runnable IPostMessageService;
    private final PopupScrollListener IPostMessageServiceDefault;
    int IsEnabledMessage;
    public PopupWindow Messages_gKt;
    final ResizePopupRunnable ToggleMessageCompanion;
    private Context WakelockPlusApi;
    private int WakelockPlusApiCodec;
    private ListAdapter WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private View WakelockPlusApiCompanioncodec2;
    private int _BOUNDARY;
    private int _CREATION;

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                IsEnabledMessageCompanion = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
            try {
                ToggleMessage = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                FlutterError = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
            }
        }
    }

    public ListPopupWindow(Context context) {
        this(context, null, R.attr.IconCompatParcelizer);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.IconCompatParcelizer);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ListPopupWindow(Context context, AttributeSet attributeSet, int i, int i2) {
        this.WakelockPlusApiCodec = -2;
        this.ICustomTabsCallback = -2;
        this._BOUNDARY = 1002;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
        this.ArtificialStackFrames = false;
        this.ICustomTabsCallbackStubProxy = false;
        this.IsEnabledMessage = Integer.MAX_VALUE;
        this.ICustomTabsServiceStub = 0;
        this.ToggleMessageCompanion = new ResizePopupRunnable();
        this.IEngagementSignalsCallback_Parcel = new PopupTouchInterceptor();
        this.IPostMessageServiceDefault = new PopupScrollListener();
        this.ICustomTabsCallbackStub = new ListSelectorHider();
        this.IEngagementSignalsCallbackStubProxy = new Rect();
        this.WakelockPlusApi = context;
        this.ColorUtilsCompanion = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaControllerCompatCallbackMessageHandler, i, i2);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.MediaControllerCompatCallback, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21, 0);
        this._CREATION = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.CoroutineDebuggingKt = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        AppCompatPopupWindow appCompatPopupWindow = new AppCompatPopupWindow(context, attributeSet, i, i2);
        this.Messages_gKt = appCompatPopupWindow;
        appCompatPopupWindow.setInputMethodMode(1);
    }

    public void IsEnabledMessageCompanion(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.ICustomTabsService_Parcel;
        if (dataSetObserver == null) {
            this.ICustomTabsService_Parcel = new PopupDataSetObserver();
        } else {
            ListAdapter listAdapter2 = this.WakelockPlusApiCompanion;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.WakelockPlusApiCompanion = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.ICustomTabsService_Parcel);
        }
        DropDownListView dropDownListView = this.ColorUtils;
        if (dropDownListView != null) {
            dropDownListView.setAdapter(this.WakelockPlusApiCompanion);
        }
    }

    public void ColorUtilsCompanion(boolean z) {
        this.ICustomTabsServiceStubProxy = z;
        this.Messages_gKt.setFocusable(z);
    }

    public Drawable ColorUtilsCompanion() {
        return this.Messages_gKt.getBackground();
    }

    public void ColorUtilsCompanion(Drawable drawable) {
        this.Messages_gKt.setBackgroundDrawable(drawable);
    }

    public void IsEnabledMessage(int i) {
        this.Messages_gKt.setAnimationStyle(i);
    }

    public void FlutterError(Rect rect) {
        this.ICustomTabsServiceDefault = rect != null ? new Rect(rect) : null;
    }

    public void ColorUtils(int i) {
        Drawable background = this.Messages_gKt.getBackground();
        if (background != null) {
            background.getPadding(this.IEngagementSignalsCallbackStubProxy);
            this.ICustomTabsCallback = this.IEngagementSignalsCallbackStubProxy.left + this.IEngagementSignalsCallbackStubProxy.right + i;
        } else {
            Messages_gKt(i);
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void g_() {
        int iWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        boolean zCoroutineDebuggingKt = CoroutineDebuggingKt();
        PopupWindowCompat.ColorUtilsCompanion(this.Messages_gKt, this._BOUNDARY);
        boolean z = false;
        if (this.Messages_gKt.isShowing()) {
            if (ToggleMessage().isAttachedToWindow()) {
                int width = this.ICustomTabsCallback;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = ToggleMessage().getWidth();
                }
                int i = this.WakelockPlusApiCodec;
                if (i == -1) {
                    if (!zCoroutineDebuggingKt) {
                        iWakelockPlusApiCompanion = -1;
                    }
                    if (zCoroutineDebuggingKt) {
                        this.Messages_gKt.setWidth(this.ICustomTabsCallback == -1 ? -1 : 0);
                        this.Messages_gKt.setHeight(0);
                    } else {
                        this.Messages_gKt.setWidth(this.ICustomTabsCallback == -1 ? -1 : 0);
                        this.Messages_gKt.setHeight(-1);
                    }
                } else if (i != -2) {
                    iWakelockPlusApiCompanion = i;
                }
                PopupWindow popupWindow = this.Messages_gKt;
                if (!this.ICustomTabsCallbackStubProxy && !this.ArtificialStackFrames) {
                    z = true;
                }
                popupWindow.setOutsideTouchable(z);
                this.Messages_gKt.update(ToggleMessage(), this.WakelockPlusApiCompanionExternalSyntheticLambda0, this._CREATION, width < 0 ? -1 : width, iWakelockPlusApiCompanion < 0 ? -1 : iWakelockPlusApiCompanion);
                return;
            }
            return;
        }
        int width2 = this.ICustomTabsCallback;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = ToggleMessage().getWidth();
        }
        int i2 = this.WakelockPlusApiCodec;
        if (i2 == -1) {
            iWakelockPlusApiCompanion = -1;
        } else if (i2 != -2) {
            iWakelockPlusApiCompanion = i2;
        }
        this.Messages_gKt.setWidth(width2);
        this.Messages_gKt.setHeight(iWakelockPlusApiCompanion);
        ColorUtils(true);
        this.Messages_gKt.setOutsideTouchable((this.ICustomTabsCallbackStubProxy || this.ArtificialStackFrames) ? false : true);
        this.Messages_gKt.setTouchInterceptor(this.IEngagementSignalsCallback_Parcel);
        if (this.IEngagementSignalsCallbackDefault) {
            PopupWindowCompat.IsEnabledMessage(this.Messages_gKt, this.IEngagementSignalsCallback);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = ToggleMessage;
            if (method != null) {
                try {
                    method.invoke(this.Messages_gKt, this.ICustomTabsServiceDefault);
                } catch (Exception unused) {
                }
            }
        } else {
            Api29Impl.IsEnabledMessageCompanion(this.Messages_gKt, this.ICustomTabsServiceDefault);
        }
        PopupWindowCompat.IsEnabledMessage(this.Messages_gKt, ToggleMessage(), this.WakelockPlusApiCompanionExternalSyntheticLambda0, this._CREATION, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        this.ColorUtils.setSelection(-1);
        if (!this.ICustomTabsServiceStubProxy || this.ColorUtils.isInTouchMode()) {
            ToggleMessageCompanion();
        }
        if (this.ICustomTabsServiceStubProxy) {
            return;
        }
        this.ColorUtilsCompanion.post(this.ICustomTabsCallbackStub);
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public void ColorUtils() {
        this.Messages_gKt.dismiss();
        Messages_gKt();
        this.Messages_gKt.setContentView(null);
        this.ColorUtils = null;
        this.ColorUtilsCompanion.removeCallbacks(this.ToggleMessageCompanion);
    }

    public void IsEnabledMessage(PopupWindow.OnDismissListener onDismissListener) {
        this.Messages_gKt.setOnDismissListener(onDismissListener);
    }

    private void Messages_gKt() {
        View view = this.IEngagementSignalsCallbackStub;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.IEngagementSignalsCallbackStub);
            }
        }
    }

    public void ToggleMessage(int i) {
        this.Messages_gKt.setInputMethodMode(i);
    }

    public void WakelockPlusApi(int i) {
        DropDownListView dropDownListView = this.ColorUtils;
        if (!FlutterError() || dropDownListView == null) {
            return;
        }
        dropDownListView.IsEnabledMessageCompanion = false;
        dropDownListView.setSelection(i);
        if (dropDownListView.getChoiceMode() != 0) {
            dropDownListView.setItemChecked(i, true);
        }
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public boolean FlutterError() {
        return this.Messages_gKt.isShowing();
    }

    public boolean CoroutineDebuggingKt() {
        return this.Messages_gKt.getInputMethodMode() == 2;
    }

    public Object WakelockPlusApiCompanionExternalSyntheticLambda0() {
        if (FlutterError()) {
            return this.ColorUtils.getSelectedItem();
        }
        return null;
    }

    public int WakelockPlusApiCompanionExternalSyntheticLambda1() {
        if (FlutterError()) {
            return this.ColorUtils.getSelectedItemPosition();
        }
        return -1;
    }

    public long WakelockPlusApiCodec() {
        if (FlutterError()) {
            return this.ColorUtils.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public View ArtificialStackFrames() {
        if (FlutterError()) {
            return this.ColorUtils.getSelectedView();
        }
        return null;
    }

    DropDownListView FlutterError(Context context, boolean z) {
        return new DropDownListView(context, z);
    }

    private int WakelockPlusApiCompanion() {
        int measuredHeight;
        int i;
        int iMakeMeasureSpec;
        View view;
        int i2;
        if (this.ColorUtils == null) {
            Context context = this.WakelockPlusApi;
            this.IPostMessageService = new Runnable() { // from class: androidx.appcompat.widget.ListPopupWindow.2
                @Override // java.lang.Runnable
                public void run() {
                    View viewToggleMessage = ListPopupWindow.this.ToggleMessage();
                    if (viewToggleMessage == null || viewToggleMessage.getWindowToken() == null) {
                        return;
                    }
                    ListPopupWindow.this.g_();
                }
            };
            DropDownListView dropDownListViewFlutterError = FlutterError(context, !this.ICustomTabsServiceStubProxy);
            this.ColorUtils = dropDownListViewFlutterError;
            Drawable drawable = this.ICustomTabsCallbackDefault;
            if (drawable != null) {
                dropDownListViewFlutterError.setSelector(drawable);
            }
            this.ColorUtils.setAdapter(this.WakelockPlusApiCompanion);
            this.ColorUtils.setOnItemClickListener(this.ICustomTabsService);
            this.ColorUtils.setFocusable(true);
            this.ColorUtils.setFocusableInTouchMode(true);
            this.ColorUtils.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: androidx.appcompat.widget.ListPopupWindow.3
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> adapterView) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> adapterView, View view2, int i3, long j) {
                    Callback.onItemSelected_enter(view2, i3);
                    if (i3 != -1) {
                        try {
                            DropDownListView dropDownListView = ListPopupWindow.this.ColorUtils;
                            if (dropDownListView != null) {
                                dropDownListView.IsEnabledMessageCompanion = false;
                            }
                        } finally {
                            Callback.onItemSelected_exit();
                        }
                    }
                }
            });
            this.ColorUtils.setOnScrollListener(this.IPostMessageServiceDefault);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.ICustomTabsCallback_Parcel;
            if (onItemSelectedListener != null) {
                this.ColorUtils.setOnItemSelectedListener(onItemSelectedListener);
            }
            DropDownListView dropDownListView = this.ColorUtils;
            View view2 = this.IEngagementSignalsCallbackStub;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i3 = this.ICustomTabsServiceStub;
                if (i3 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(dropDownListView, layoutParams);
                } else if (i3 == 1) {
                    linearLayout.addView(dropDownListView, layoutParams);
                    linearLayout.addView(view2);
                }
                int i4 = this.ICustomTabsCallback;
                if (i4 >= 0) {
                    i2 = Integer.MIN_VALUE;
                } else {
                    i4 = 0;
                    i2 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i4, i2), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = dropDownListView;
            }
            this.Messages_gKt.setContentView(view);
        } else {
            View view3 = this.IEngagementSignalsCallbackStub;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.Messages_gKt.getBackground();
        if (background != null) {
            background.getPadding(this.IEngagementSignalsCallbackStubProxy);
            i = this.IEngagementSignalsCallbackStubProxy.top + this.IEngagementSignalsCallbackStubProxy.bottom;
            if (!this.CoroutineDebuggingKt) {
                this._CREATION = -this.IEngagementSignalsCallbackStubProxy.top;
            }
        } else {
            this.IEngagementSignalsCallbackStubProxy.setEmpty();
            i = 0;
        }
        int iIsEnabledMessage = IsEnabledMessage(ToggleMessage(), this._CREATION, this.Messages_gKt.getInputMethodMode() == 2);
        if (this.ArtificialStackFrames || this.WakelockPlusApiCodec == -1) {
            return iIsEnabledMessage + i;
        }
        int i5 = this.ICustomTabsCallback;
        if (i5 == -2) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.WakelockPlusApi.getResources().getDisplayMetrics().widthPixels - (this.IEngagementSignalsCallbackStubProxy.left + this.IEngagementSignalsCallbackStubProxy.right), Integer.MIN_VALUE);
        } else if (i5 == -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.WakelockPlusApi.getResources().getDisplayMetrics().widthPixels - (this.IEngagementSignalsCallbackStubProxy.left + this.IEngagementSignalsCallbackStubProxy.right), 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        int iColorUtils = this.ColorUtils.ColorUtils(iMakeMeasureSpec, 0, -1, iIsEnabledMessage - measuredHeight, -1);
        if (iColorUtils > 0) {
            measuredHeight += i + this.ColorUtils.getPaddingTop() + this.ColorUtils.getPaddingBottom();
        }
        return iColorUtils + measuredHeight;
    }

    class PopupDataSetObserver extends DataSetObserver {
        PopupDataSetObserver() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (ListPopupWindow.this.FlutterError()) {
                ListPopupWindow.this.g_();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ListPopupWindow.this.ColorUtils();
        }
    }

    class ListSelectorHider implements Runnable {
        ListSelectorHider() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListPopupWindow.this.ToggleMessageCompanion();
        }
    }

    class ResizePopupRunnable implements Runnable {
        ResizePopupRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ListPopupWindow.this.ColorUtils == null || !ListPopupWindow.this.ColorUtils.isAttachedToWindow() || ListPopupWindow.this.ColorUtils.getCount() <= ListPopupWindow.this.ColorUtils.getChildCount() || ListPopupWindow.this.ColorUtils.getChildCount() > ListPopupWindow.this.IsEnabledMessage) {
                return;
            }
            ListPopupWindow.this.Messages_gKt.setInputMethodMode(2);
            ListPopupWindow.this.g_();
        }
    }

    class PopupTouchInterceptor implements View.OnTouchListener {
        PopupTouchInterceptor() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            int x2 = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0 && ListPopupWindow.this.Messages_gKt != null && ListPopupWindow.this.Messages_gKt.isShowing() && x2 >= 0 && x2 < ListPopupWindow.this.Messages_gKt.getWidth() && y >= 0 && y < ListPopupWindow.this.Messages_gKt.getHeight()) {
                ListPopupWindow.this.ColorUtilsCompanion.postDelayed(ListPopupWindow.this.ToggleMessageCompanion, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            ListPopupWindow.this.ColorUtilsCompanion.removeCallbacks(ListPopupWindow.this.ToggleMessageCompanion);
            return false;
        }
    }

    class PopupScrollListener implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        PopupScrollListener() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            if (i != 1 || ListPopupWindow.this.CoroutineDebuggingKt() || ListPopupWindow.this.Messages_gKt.getContentView() == null) {
                return;
            }
            ListPopupWindow.this.ColorUtilsCompanion.removeCallbacks(ListPopupWindow.this.ToggleMessageCompanion);
            ListPopupWindow.this.ToggleMessageCompanion.run();
        }
    }

    private void ColorUtils(boolean z) {
        if (Build.VERSION.SDK_INT > 28) {
            Api29Impl.ColorUtilsCompanion(this.Messages_gKt, z);
            return;
        }
        Method method = IsEnabledMessageCompanion;
        if (method != null) {
            try {
                method.invoke(this.Messages_gKt, Boolean.valueOf(z));
            } catch (Exception unused) {
            }
        }
    }

    private int IsEnabledMessage(View view, int i, boolean z) {
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = FlutterError;
            if (method != null) {
                try {
                    return ((Integer) method.invoke(this.Messages_gKt, view, Integer.valueOf(i), Boolean.valueOf(z))).intValue();
                } catch (Exception unused) {
                }
            }
            return this.Messages_gKt.getMaxAvailableHeight(view, i);
        }
        return Api24Impl.IsEnabledMessageCompanion(this.Messages_gKt, view, i, z);
    }

    static class Api29Impl {
        private Api29Impl() {
        }

        static void IsEnabledMessageCompanion(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        static void ColorUtilsCompanion(PopupWindow popupWindow, boolean z) {
            popupWindow.setIsClippedToScreen(z);
        }
    }

    static class Api24Impl {
        private Api24Impl() {
        }

        static int IsEnabledMessageCompanion(PopupWindow popupWindow, View view, int i, boolean z) {
            return popupWindow.getMaxAvailableHeight(view, i, z);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ListPopupWindow$1, reason: invalid class name */
    class AnonymousClass1 extends ForwardingListener {
        final /* synthetic */ ListPopupWindow ColorUtilsCompanion;

        @Override // androidx.appcompat.widget.ForwardingListener
        public /* bridge */ /* synthetic */ ShowableListMenu IsEnabledMessageCompanion() {
            return this.ColorUtilsCompanion;
        }
    }

    public void ToggleMessageCompanion() {
        DropDownListView dropDownListView = this.ColorUtils;
        if (dropDownListView != null) {
            dropDownListView.IsEnabledMessageCompanion = true;
            dropDownListView.requestLayout();
        }
    }

    public void Messages_gKt(int i) {
        this.ICustomTabsCallback = i;
    }

    public void FlutterError(int i) {
        this._CREATION = i;
        this.CoroutineDebuggingKt = true;
    }

    public void WakelockPlusApiCompanion(int i) {
        this.ICustomTabsServiceStub = i;
    }

    public void IsEnabledMessage(boolean z) {
        this.IEngagementSignalsCallbackDefault = true;
        this.IEngagementSignalsCallback = z;
    }

    public void ColorUtils(AdapterView.OnItemClickListener onItemClickListener) {
        this.ICustomTabsService = onItemClickListener;
    }

    public void ColorUtilsCompanion(int i) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i;
    }

    public void ToggleMessageCompanion(int i) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i;
    }

    public void IsEnabledMessageCompanion(View view) {
        this.WakelockPlusApiCompanioncodec2 = view;
    }

    public boolean _BOUNDARY() {
        return this.ICustomTabsServiceStubProxy;
    }

    public int WakelockPlusApiCompanioncodec2() {
        return this.ICustomTabsCallback;
    }

    public int WakelockPlusApi() {
        if (this.CoroutineDebuggingKt) {
            return this._CREATION;
        }
        return 0;
    }

    @Override // androidx.appcompat.view.menu.ShowableListMenu
    public ListView f_() {
        return this.ColorUtils;
    }

    public int IsEnabledMessageCompanion() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public View ToggleMessage() {
        return this.WakelockPlusApiCompanioncodec2;
    }
}
