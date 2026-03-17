package androidx.appcompat.widget;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.appcompat.widget.ActivityChooserModel;
import androidx.core.view.ActionProvider;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes6.dex */
public class ActivityChooserView extends ViewGroup implements ActivityChooserModel.ActivityChooserModelClient {
    PopupWindow.OnDismissListener ArtificialStackFrames;
    final View ColorUtils;
    final ActivityChooserViewAdapter ColorUtilsCompanion;
    private ListPopupWindow CoroutineDebuggingKt;
    int FlutterError;
    private final ViewTreeObserver.OnGlobalLayoutListener ICustomTabsCallback;
    final Drawable IsEnabledMessage;
    final FrameLayout IsEnabledMessageCompanion;
    boolean Messages_gKt;
    int ToggleMessage;
    final FrameLayout ToggleMessageCompanion;
    final ImageView WakelockPlusApi;
    ActionProvider WakelockPlusApiCodec;
    final DataSetObserver WakelockPlusApiCompanion;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final ImageView WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Callbacks WakelockPlusApiCompanioncodec2;
    private final int _BOUNDARY;

    public ActivityChooserView(Context context) {
        this(context, null);
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.WakelockPlusApiCompanion = new DataSetObserver() { // from class: androidx.appcompat.widget.ActivityChooserView.1
            @Override // android.database.DataSetObserver
            public void onChanged() {
                super.onChanged();
                ActivityChooserView.this.ColorUtilsCompanion.notifyDataSetChanged();
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                super.onInvalidated();
                ActivityChooserView.this.ColorUtilsCompanion.notifyDataSetInvalidated();
            }
        };
        this.ICustomTabsCallback = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.widget.ActivityChooserView.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                ActionProvider.SubUiVisibilityListener subUiVisibilityListener;
                if (ActivityChooserView.this.IsEnabledMessage().FlutterError()) {
                    if (!ActivityChooserView.this.isShown()) {
                        ActivityChooserView.this.IsEnabledMessage().ColorUtils();
                        return;
                    }
                    ActivityChooserView.this.IsEnabledMessage().g_();
                    if (ActivityChooserView.this.WakelockPlusApiCodec == null || (subUiVisibilityListener = ActivityChooserView.this.WakelockPlusApiCodec.IsEnabledMessage) == null) {
                        return;
                    }
                    subUiVisibilityListener.FlutterError(true);
                }
            }
        };
        this.ToggleMessage = 4;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.IEngagementSignalsCallback_Parcel, i, 0);
        ViewCompat.IsEnabledMessage(this, context, R.styleable.IEngagementSignalsCallback_Parcel, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        this.ToggleMessage = typedArrayObtainStyledAttributes.getInt(R.styleable.IPostMessageServiceDefault, 4);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.IEngagementSignalsCallbackStub);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(R.layout.ColorUtils, (ViewGroup) this, true);
        Callbacks callbacks = new Callbacks();
        this.WakelockPlusApiCompanioncodec2 = callbacks;
        View viewFindViewById = findViewById(R.id.WakelockPlusApi);
        this.ColorUtils = viewFindViewById;
        this.IsEnabledMessage = viewFindViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.CoroutineDebuggingKt);
        this.IsEnabledMessageCompanion = frameLayout;
        frameLayout.setOnClickListener(callbacks);
        frameLayout.setOnLongClickListener(callbacks);
        this.WakelockPlusApi = (ImageView) frameLayout.findViewById(R.id.ICustomTabsCallbackStub);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(R.id._CREATION);
        frameLayout2.setOnClickListener(callbacks);
        frameLayout2.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: androidx.appcompat.widget.ActivityChooserView.3
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                AccessibilityNodeInfoCompat.ColorUtils(accessibilityNodeInfo).ColorUtils(true);
            }
        });
        frameLayout2.setOnTouchListener(new ForwardingListener(frameLayout2) { // from class: androidx.appcompat.widget.ActivityChooserView.4
            @Override // androidx.appcompat.widget.ForwardingListener
            public ShowableListMenu IsEnabledMessageCompanion() {
                return ActivityChooserView.this.IsEnabledMessage();
            }

            @Override // androidx.appcompat.widget.ForwardingListener
            protected boolean FlutterError() {
                ActivityChooserView.this.ColorUtilsCompanion();
                return true;
            }

            @Override // androidx.appcompat.widget.ForwardingListener
            protected boolean IsEnabledMessage() {
                ActivityChooserView.this.FlutterError();
                return true;
            }
        });
        this.ToggleMessageCompanion = frameLayout2;
        ImageView imageView = (ImageView) frameLayout2.findViewById(R.id.ICustomTabsCallbackStub);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = imageView;
        imageView.setImageDrawable(drawable);
        ActivityChooserViewAdapter activityChooserViewAdapter = new ActivityChooserViewAdapter();
        this.ColorUtilsCompanion = activityChooserViewAdapter;
        activityChooserViewAdapter.registerDataSetObserver(new DataSetObserver() { // from class: androidx.appcompat.widget.ActivityChooserView.5
            @Override // android.database.DataSetObserver
            public void onChanged() {
                super.onChanged();
                ActivityChooserView activityChooserView = ActivityChooserView.this;
                if (activityChooserView.ColorUtilsCompanion.getCount() > 0) {
                    activityChooserView.ToggleMessageCompanion.setEnabled(true);
                } else {
                    activityChooserView.ToggleMessageCompanion.setEnabled(false);
                }
                int iColorUtilsCompanion = activityChooserView.ColorUtilsCompanion.ColorUtilsCompanion.ColorUtilsCompanion();
                int iIsEnabledMessageCompanion = activityChooserView.ColorUtilsCompanion.ColorUtilsCompanion.IsEnabledMessageCompanion();
                if (iColorUtilsCompanion == 1 || (iColorUtilsCompanion > 1 && iIsEnabledMessageCompanion > 0)) {
                    activityChooserView.IsEnabledMessageCompanion.setVisibility(0);
                    ResolveInfo resolveInfoFlutterError = activityChooserView.ColorUtilsCompanion.ColorUtilsCompanion.FlutterError();
                    PackageManager packageManager = activityChooserView.getContext().getPackageManager();
                    activityChooserView.WakelockPlusApi.setImageDrawable(resolveInfoFlutterError.loadIcon(packageManager));
                    if (activityChooserView.FlutterError != 0) {
                        activityChooserView.IsEnabledMessageCompanion.setContentDescription(activityChooserView.getContext().getString(activityChooserView.FlutterError, resolveInfoFlutterError.loadLabel(packageManager)));
                    }
                } else {
                    activityChooserView.IsEnabledMessageCompanion.setVisibility(8);
                }
                if (activityChooserView.IsEnabledMessageCompanion.getVisibility() == 0) {
                    activityChooserView.ColorUtils.setBackgroundDrawable(activityChooserView.IsEnabledMessage);
                } else {
                    activityChooserView.ColorUtils.setBackgroundDrawable(null);
                }
            }
        });
        Resources resources = context.getResources();
        this._BOUNDARY = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.ColorUtilsCompanion));
    }

    public void setActivityChooserModel(ActivityChooserModel activityChooserModel) {
        ActivityChooserViewAdapter activityChooserViewAdapter = this.ColorUtilsCompanion;
        ActivityChooserModel activityChooserModel2 = ActivityChooserView.this.ColorUtilsCompanion.ColorUtilsCompanion;
        if (activityChooserModel2 != null && ActivityChooserView.this.isShown()) {
            activityChooserModel2.unregisterObserver(ActivityChooserView.this.WakelockPlusApiCompanion);
        }
        activityChooserViewAdapter.ColorUtilsCompanion = activityChooserModel;
        if (activityChooserModel != null && ActivityChooserView.this.isShown()) {
            activityChooserModel.registerObserver(ActivityChooserView.this.WakelockPlusApiCompanion);
        }
        activityChooserViewAdapter.notifyDataSetChanged();
        if (IsEnabledMessage().FlutterError()) {
            FlutterError();
            ColorUtilsCompanion();
        }
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.setImageDrawable(drawable);
    }

    public void setExpandActivityOverflowButtonContentDescription(int i) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.setContentDescription(getContext().getString(i));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ActivityChooserModel activityChooserModel = this.ColorUtilsCompanion.ColorUtilsCompanion;
        if (activityChooserModel != null) {
            activityChooserModel.registerObserver(this.WakelockPlusApiCompanion);
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActivityChooserModel activityChooserModel = this.ColorUtilsCompanion.ColorUtilsCompanion;
        if (activityChooserModel != null) {
            activityChooserModel.unregisterObserver(this.WakelockPlusApiCompanion);
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.ICustomTabsCallback);
        }
        if (IsEnabledMessage().FlutterError()) {
            FlutterError();
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        View view = this.ColorUtils;
        if (this.IsEnabledMessageCompanion.getVisibility() != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824);
        }
        measureChild(view, i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.ColorUtils.layout(0, 0, i3 - i, i4 - i2);
        if (IsEnabledMessage().FlutterError()) {
            return;
        }
        FlutterError();
    }

    final ListPopupWindow IsEnabledMessage() {
        if (this.CoroutineDebuggingKt == null) {
            ListPopupWindow listPopupWindow = new ListPopupWindow(getContext());
            this.CoroutineDebuggingKt = listPopupWindow;
            listPopupWindow.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
            this.CoroutineDebuggingKt.IsEnabledMessageCompanion(this);
            this.CoroutineDebuggingKt.ColorUtilsCompanion(true);
            this.CoroutineDebuggingKt.ColorUtils(this.WakelockPlusApiCompanioncodec2);
            this.CoroutineDebuggingKt.IsEnabledMessage(this.WakelockPlusApiCompanioncodec2);
        }
        return this.CoroutineDebuggingKt;
    }

    class Callbacks implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {
        Callbacks() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            Callback.onItemClick_enter(view, i);
            try {
                int itemViewType = ((ActivityChooserViewAdapter) adapterView.getAdapter()).getItemViewType(i);
                if (itemViewType == 0) {
                    ActivityChooserView.this.FlutterError();
                    if (!ActivityChooserView.this.Messages_gKt) {
                        if (!ActivityChooserView.this.ColorUtilsCompanion.IsEnabledMessage) {
                            i++;
                        }
                        Intent intentColorUtils = ActivityChooserView.this.ColorUtilsCompanion.ColorUtilsCompanion.ColorUtils(i);
                        if (intentColorUtils != null) {
                            intentColorUtils.addFlags(524288);
                            ActivityChooserView.this.getContext().startActivity(intentColorUtils);
                        }
                    } else if (i > 0) {
                        ActivityChooserModel activityChooserModel = ActivityChooserView.this.ColorUtilsCompanion.ColorUtilsCompanion;
                        synchronized (activityChooserModel.ToggleMessage) {
                            activityChooserModel.ColorUtils();
                            ActivityChooserModel.ActivityResolveInfo activityResolveInfo = activityChooserModel.IsEnabledMessageCompanion.get(i);
                            ActivityChooserModel.ActivityResolveInfo activityResolveInfo2 = activityChooserModel.IsEnabledMessageCompanion.get(0);
                            activityChooserModel.ColorUtilsCompanion(new ActivityChooserModel.HistoricalRecord(new ComponentName(activityResolveInfo.IsEnabledMessage.activityInfo.packageName, activityResolveInfo.IsEnabledMessage.activityInfo.name), System.currentTimeMillis(), activityResolveInfo2 != null ? (activityResolveInfo2.IsEnabledMessageCompanion - activityResolveInfo.IsEnabledMessageCompanion) + 5.0f : 1.0f));
                        }
                    }
                } else if (itemViewType == 1) {
                    ActivityChooserView.this.ColorUtilsCompanion(Integer.MAX_VALUE);
                } else {
                    throw new IllegalArgumentException();
                }
            } finally {
                Callback.onItemClick_exit();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Callback.onClick_enter(view);
            try {
                if (view == ActivityChooserView.this.IsEnabledMessageCompanion) {
                    ActivityChooserView.this.FlutterError();
                    Intent intentColorUtils = ActivityChooserView.this.ColorUtilsCompanion.ColorUtilsCompanion.ColorUtils(ActivityChooserView.this.ColorUtilsCompanion.ColorUtilsCompanion.ColorUtils(ActivityChooserView.this.ColorUtilsCompanion.ColorUtilsCompanion.FlutterError()));
                    if (intentColorUtils != null) {
                        intentColorUtils.addFlags(524288);
                        ActivityChooserView.this.getContext().startActivity(intentColorUtils);
                    }
                } else if (view == ActivityChooserView.this.ToggleMessageCompanion) {
                    ActivityChooserView.this.Messages_gKt = false;
                    ActivityChooserView activityChooserView = ActivityChooserView.this;
                    activityChooserView.ColorUtilsCompanion(activityChooserView.ToggleMessage);
                } else {
                    throw new IllegalArgumentException();
                }
            } finally {
                Callback.onClick_exit();
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (view == ActivityChooserView.this.IsEnabledMessageCompanion) {
                if (ActivityChooserView.this.ColorUtilsCompanion.getCount() > 0) {
                    ActivityChooserView.this.Messages_gKt = true;
                    ActivityChooserView activityChooserView = ActivityChooserView.this;
                    activityChooserView.ColorUtilsCompanion(activityChooserView.ToggleMessage);
                }
                return true;
            }
            throw new IllegalArgumentException();
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            ActionProvider.SubUiVisibilityListener subUiVisibilityListener;
            if (ActivityChooserView.this.ArtificialStackFrames != null) {
                ActivityChooserView.this.ArtificialStackFrames.onDismiss();
            }
            if (ActivityChooserView.this.WakelockPlusApiCodec == null || (subUiVisibilityListener = ActivityChooserView.this.WakelockPlusApiCodec.IsEnabledMessage) == null) {
                return;
            }
            subUiVisibilityListener.FlutterError(false);
        }
    }

    class ActivityChooserViewAdapter extends BaseAdapter {
        int ColorUtils = 4;
        ActivityChooserModel ColorUtilsCompanion;
        boolean FlutterError;
        boolean IsEnabledMessage;
        boolean IsEnabledMessageCompanion;

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }

        ActivityChooserViewAdapter() {
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i) {
            return (this.FlutterError && i == getCount() - 1) ? 1 : 0;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int iColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion();
            if (!this.IsEnabledMessage && this.ColorUtilsCompanion.FlutterError() != null) {
                iColorUtilsCompanion--;
            }
            int iMin = Math.min(iColorUtilsCompanion, this.ColorUtils);
            return this.FlutterError ? iMin + 1 : iMin;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            int itemViewType = getItemViewType(i);
            if (itemViewType != 0) {
                if (itemViewType == 1) {
                    return null;
                }
                throw new IllegalArgumentException();
            }
            if (!this.IsEnabledMessage && this.ColorUtilsCompanion.FlutterError() != null) {
                i++;
            }
            return this.ColorUtilsCompanion.IsEnabledMessageCompanion(i);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            int itemViewType = getItemViewType(i);
            if (itemViewType != 0) {
                if (itemViewType == 1) {
                    if (view != null && view.getId() == 1) {
                        return view;
                    }
                    View viewInflate = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(R.layout.WakelockPlusApi, viewGroup, false);
                    viewInflate.setId(1);
                    ((TextView) viewInflate.findViewById(R.id.ITrustedWebActivityService)).setText(ActivityChooserView.this.getContext().getString(R.string.IsEnabledMessageCompanion));
                    return viewInflate;
                }
                throw new IllegalArgumentException();
            }
            if (view == null || view.getId() != R.id.ICustomTabsCallback_Parcel) {
                view = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(R.layout.WakelockPlusApi, viewGroup, false);
            }
            PackageManager packageManager = ActivityChooserView.this.getContext().getPackageManager();
            ImageView imageView = (ImageView) view.findViewById(R.id.ICustomTabsService);
            ResolveInfo resolveInfo = (ResolveInfo) getItem(i);
            imageView.setImageDrawable(resolveInfo.loadIcon(packageManager));
            ((TextView) view.findViewById(R.id.ITrustedWebActivityService)).setText(resolveInfo.loadLabel(packageManager));
            if (this.IsEnabledMessage && i == 0 && this.IsEnabledMessageCompanion) {
                view.setActivated(true);
            } else {
                view.setActivated(false);
            }
            return view;
        }

        public final int FlutterError() {
            int i = this.ColorUtils;
            this.ColorUtils = Integer.MAX_VALUE;
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            int count = getCount();
            int iMax = 0;
            View view = null;
            for (int i2 = 0; i2 < count; i2++) {
                view = getView(i2, view, null);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                iMax = Math.max(iMax, view.getMeasuredWidth());
            }
            this.ColorUtils = i;
            return iMax;
        }
    }

    public static class InnerLayout extends LinearLayout {
        private static final int[] IsEnabledMessageCompanion = {android.R.attr.background};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TintTypedArray tintTypedArrayIsEnabledMessage = TintTypedArray.IsEnabledMessage(context, attributeSet, IsEnabledMessageCompanion);
            setBackgroundDrawable(tintTypedArrayIsEnabledMessage.ColorUtilsCompanion(0));
            tintTypedArrayIsEnabledMessage.ColorUtilsCompanion.recycle();
        }
    }

    public final boolean FlutterError() {
        if (!IsEnabledMessage().FlutterError()) {
            return true;
        }
        IsEnabledMessage().ColorUtils();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        viewTreeObserver.removeGlobalOnLayoutListener(this.ICustomTabsCallback);
        return true;
    }

    public final boolean ColorUtilsCompanion() {
        if (IsEnabledMessage().FlutterError() || !this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            return false;
        }
        this.Messages_gKt = false;
        ColorUtilsCompanion(this.ToggleMessage);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, int] */
    final void ColorUtilsCompanion(int i) {
        ActionProvider.SubUiVisibilityListener subUiVisibilityListener;
        if (this.ColorUtilsCompanion.ColorUtilsCompanion == null) {
            throw new IllegalStateException("No data model. Did you call #setDataModel?");
        }
        getViewTreeObserver().addOnGlobalLayoutListener(this.ICustomTabsCallback);
        ?? r0 = this.IsEnabledMessageCompanion.getVisibility() == 0 ? 1 : 0;
        int iColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion.ColorUtilsCompanion();
        if (i != Integer.MAX_VALUE && iColorUtilsCompanion > i + r0) {
            ActivityChooserViewAdapter activityChooserViewAdapter = this.ColorUtilsCompanion;
            if (!activityChooserViewAdapter.FlutterError) {
                activityChooserViewAdapter.FlutterError = true;
                activityChooserViewAdapter.notifyDataSetChanged();
            }
            ActivityChooserViewAdapter activityChooserViewAdapter2 = this.ColorUtilsCompanion;
            int i2 = i - 1;
            if (activityChooserViewAdapter2.ColorUtils != i2) {
                activityChooserViewAdapter2.ColorUtils = i2;
                activityChooserViewAdapter2.notifyDataSetChanged();
            }
        } else {
            ActivityChooserViewAdapter activityChooserViewAdapter3 = this.ColorUtilsCompanion;
            if (activityChooserViewAdapter3.FlutterError) {
                activityChooserViewAdapter3.FlutterError = false;
                activityChooserViewAdapter3.notifyDataSetChanged();
            }
            ActivityChooserViewAdapter activityChooserViewAdapter4 = this.ColorUtilsCompanion;
            if (activityChooserViewAdapter4.ColorUtils != i) {
                activityChooserViewAdapter4.ColorUtils = i;
                activityChooserViewAdapter4.notifyDataSetChanged();
            }
        }
        ListPopupWindow listPopupWindowIsEnabledMessage = IsEnabledMessage();
        if (listPopupWindowIsEnabledMessage.FlutterError()) {
            return;
        }
        if (this.Messages_gKt || r0 == 0) {
            ActivityChooserViewAdapter activityChooserViewAdapter5 = this.ColorUtilsCompanion;
            if (!activityChooserViewAdapter5.IsEnabledMessage || activityChooserViewAdapter5.IsEnabledMessageCompanion != r0) {
                activityChooserViewAdapter5.IsEnabledMessage = true;
                activityChooserViewAdapter5.IsEnabledMessageCompanion = r0;
                activityChooserViewAdapter5.notifyDataSetChanged();
            }
        } else {
            ActivityChooserViewAdapter activityChooserViewAdapter6 = this.ColorUtilsCompanion;
            if (activityChooserViewAdapter6.IsEnabledMessage || activityChooserViewAdapter6.IsEnabledMessageCompanion) {
                activityChooserViewAdapter6.IsEnabledMessage = false;
                activityChooserViewAdapter6.IsEnabledMessageCompanion = false;
                activityChooserViewAdapter6.notifyDataSetChanged();
            }
        }
        listPopupWindowIsEnabledMessage.ColorUtils(Math.min(this.ColorUtilsCompanion.FlutterError(), this._BOUNDARY));
        listPopupWindowIsEnabledMessage.g_();
        ActionProvider actionProvider = this.WakelockPlusApiCodec;
        if (actionProvider != null && (subUiVisibilityListener = actionProvider.IsEnabledMessage) != null) {
            subUiVisibilityListener.FlutterError(true);
        }
        listPopupWindowIsEnabledMessage.f_().setContentDescription(getContext().getString(R.string.ColorUtilsCompanion));
        listPopupWindowIsEnabledMessage.f_().setSelector(new ColorDrawable(0));
    }

    public void setProvider(ActionProvider actionProvider) {
        this.WakelockPlusApiCodec = actionProvider;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.ArtificialStackFrames = onDismissListener;
    }

    public void setInitialActivityCount(int i) {
        this.ToggleMessage = i;
    }

    public void setDefaultActionButtonContentDescription(int i) {
        this.FlutterError = i;
    }
}
