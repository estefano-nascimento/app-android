package androidx.preference;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.preference.DialogPreference;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class PreferenceFragmentCompat extends Fragment implements PreferenceManager.OnPreferenceTreeClickListener, PreferenceManager.OnDisplayPreferenceDialogListener, PreferenceManager.OnNavigateToScreenListener, DialogPreference.TargetFragment {
    RecyclerView FlutterError;
    private boolean IsEnabledMessage;
    private boolean IsEnabledMessageCompanion;
    private PreferenceManager ToggleMessage;
    private Runnable ToggleMessageCompanion;
    private final DividerDecoration ColorUtilsCompanion = new DividerDecoration();
    private int WakelockPlusApiCompanion = R.layout.IsEnabledMessage;
    private final Handler ColorUtils = new Handler(Looper.getMainLooper()) { // from class: androidx.preference.PreferenceFragmentCompat.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                PreferenceFragmentCompat.this.IsEnabledMessageCompanion();
            }
        }
    };
    private final Runnable WakelockPlusApi = new Runnable() { // from class: androidx.preference.PreferenceFragmentCompat.2
        @Override // java.lang.Runnable
        public void run() {
            PreferenceFragmentCompat.this.FlutterError.focusableViewAvailable(PreferenceFragmentCompat.this.FlutterError);
        }
    };

    public interface OnPreferenceDisplayDialogCallback {
    }

    public interface OnPreferenceStartFragmentCallback {
    }

    public interface OnPreferenceStartScreenCallback {
    }

    protected void ColorUtils() {
    }

    public abstract void FlutterError(Bundle bundle, String str);

    protected void Messages_gKt() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TypedValue typedValue = new TypedValue();
        requireContext().getTheme().resolveAttribute(R.attr.WakelockPlusApi, typedValue, true);
        int i = typedValue.resourceId;
        if (i == 0) {
            i = R.style.IsEnabledMessageCompanion;
        }
        requireContext().getTheme().applyStyle(i, false);
        PreferenceManager preferenceManager = new PreferenceManager(requireContext());
        this.ToggleMessage = preferenceManager;
        preferenceManager.ColorUtils = this;
        FlutterError(bundle, getArguments() != null ? getArguments().getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT") : null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        TypedArray typedArrayObtainStyledAttributes = requireContext().obtainStyledAttributes(null, R.styleable.IPostMessageServiceStub, R.attr.WakelockPlusApiCompanion, 0);
        this.WakelockPlusApiCompanion = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ITrustedWebActivityCallbackStubProxy, this.WakelockPlusApiCompanion);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.ITrustedWebActivityCallback);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ITrustedWebActivityCallbackStub, -1);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.IPostMessageServiceStubProxy, true);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(requireContext());
        View viewInflate = layoutInflaterCloneInContext.inflate(this.WakelockPlusApiCompanion, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(android.R.id.list_container);
        if (!(viewFindViewById instanceof ViewGroup)) {
            throw new IllegalStateException("Content has view with id attribute 'android.R.id.list_container' that is not a ViewGroup class");
        }
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
        RecyclerView recyclerViewIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflaterCloneInContext, viewGroup2, bundle);
        if (recyclerViewIsEnabledMessageCompanion == null) {
            throw new RuntimeException("Could not create RecyclerView");
        }
        this.FlutterError = recyclerViewIsEnabledMessageCompanion;
        recyclerViewIsEnabledMessageCompanion.addItemDecoration(this.ColorUtilsCompanion);
        IsEnabledMessageCompanion(drawable);
        if (dimensionPixelSize != -1) {
            ColorUtils(dimensionPixelSize);
        }
        this.ColorUtilsCompanion.ColorUtilsCompanion(z);
        if (this.FlutterError.getParent() == null) {
            viewGroup2.addView(this.FlutterError);
        }
        this.ColorUtils.post(this.WakelockPlusApi);
        return viewInflate;
    }

    public void IsEnabledMessageCompanion(Drawable drawable) {
        this.ColorUtilsCompanion.ColorUtilsCompanion(drawable);
    }

    public void ColorUtils(int i) {
        this.ColorUtilsCompanion.ColorUtils(i);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Bundle bundle2;
        PreferenceScreen preferenceScreenFlutterError;
        super.onViewCreated(view, bundle);
        if (bundle != null && (bundle2 = bundle.getBundle("android:preferences")) != null && (preferenceScreenFlutterError = FlutterError()) != null) {
            preferenceScreenFlutterError.IsEnabledMessage(bundle2);
        }
        if (this.IsEnabledMessage) {
            IsEnabledMessageCompanion();
            Runnable runnable = this.ToggleMessageCompanion;
            if (runnable != null) {
                runnable.run();
                this.ToggleMessageCompanion = null;
            }
        }
        this.IsEnabledMessageCompanion = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.ToggleMessage.FlutterError = this;
        this.ToggleMessage.IsEnabledMessageCompanion = this;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.ToggleMessage.FlutterError = null;
        this.ToggleMessage.IsEnabledMessageCompanion = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.ColorUtils.removeCallbacks(this.WakelockPlusApi);
        this.ColorUtils.removeMessages(1);
        if (this.IsEnabledMessage) {
            ToggleMessageCompanion();
        }
        this.FlutterError = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        PreferenceScreen preferenceScreenFlutterError = FlutterError();
        if (preferenceScreenFlutterError != null) {
            Bundle bundle2 = new Bundle();
            preferenceScreenFlutterError.ColorUtils(bundle2);
            bundle.putBundle("android:preferences", bundle2);
        }
    }

    void IsEnabledMessageCompanion() {
        PreferenceScreen preferenceScreenFlutterError = FlutterError();
        if (preferenceScreenFlutterError != null) {
            ColorUtilsCompanion().setAdapter(ColorUtils(preferenceScreenFlutterError));
            preferenceScreenFlutterError.ICustomTabsServiceStub();
        }
        ColorUtils();
    }

    private void ToggleMessageCompanion() {
        ColorUtilsCompanion().setAdapter(null);
        PreferenceScreen preferenceScreenFlutterError = FlutterError();
        if (preferenceScreenFlutterError != null) {
            preferenceScreenFlutterError.IEngagementSignalsCallback_Parcel();
        }
        Messages_gKt();
    }

    public RecyclerView IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerView;
        if (requireContext().getPackageManager().hasSystemFeature("android.hardware.type.automotive") && (recyclerView = (RecyclerView) viewGroup.findViewById(R.id.IsEnabledMessageCompanion)) != null) {
            return recyclerView;
        }
        RecyclerView recyclerView2 = (RecyclerView) layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false);
        recyclerView2.setLayoutManager(WakelockPlusApi());
        recyclerView2.setAccessibilityDelegateCompat(new PreferenceRecyclerViewAccessibilityDelegate(recyclerView2));
        return recyclerView2;
    }

    public RecyclerView.LayoutManager WakelockPlusApi() {
        return new LinearLayoutManager(requireContext());
    }

    protected RecyclerView.Adapter ColorUtils(PreferenceScreen preferenceScreen) {
        return new PreferenceGroupAdapter(preferenceScreen);
    }

    /* JADX INFO: renamed from: androidx.preference.PreferenceFragmentCompat$3, reason: invalid class name */
    class AnonymousClass3 implements Runnable {
        final /* synthetic */ String ColorUtils;
        final /* synthetic */ PreferenceFragmentCompat ColorUtilsCompanion;
        final /* synthetic */ Preference FlutterError;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            int iIsEnabledMessageCompanion;
            RecyclerView.Adapter adapter = this.ColorUtilsCompanion.FlutterError.getAdapter();
            if (!(adapter instanceof PreferenceGroup.PreferencePositionCallback)) {
                if (adapter != 0) {
                    throw new IllegalStateException("Adapter must implement PreferencePositionCallback");
                }
                return;
            }
            Preference preference = this.FlutterError;
            if (preference != null) {
                iIsEnabledMessageCompanion = ((PreferenceGroup.PreferencePositionCallback) adapter).ColorUtilsCompanion(preference);
            } else {
                iIsEnabledMessageCompanion = ((PreferenceGroup.PreferencePositionCallback) adapter).IsEnabledMessageCompanion(this.ColorUtils);
            }
            if (iIsEnabledMessageCompanion != -1) {
                this.ColorUtilsCompanion.FlutterError.scrollToPosition(iIsEnabledMessageCompanion);
            } else {
                adapter.registerAdapterDataObserver(new ScrollToPreferenceObserver(adapter, this.ColorUtilsCompanion.FlutterError, this.FlutterError, this.ColorUtils));
            }
        }
    }

    static class ScrollToPreferenceObserver extends RecyclerView.AdapterDataObserver {
        private final RecyclerView.Adapter<?> ColorUtils;
        private final Preference ColorUtilsCompanion;
        private final String FlutterError;
        private final RecyclerView IsEnabledMessage;

        ScrollToPreferenceObserver(RecyclerView.Adapter<?> adapter, RecyclerView recyclerView, Preference preference, String str) {
            this.ColorUtils = adapter;
            this.IsEnabledMessage = recyclerView;
            this.ColorUtilsCompanion = preference;
            this.FlutterError = str;
        }

        private void ColorUtilsCompanion() {
            int iIsEnabledMessageCompanion;
            this.ColorUtils.unregisterAdapterDataObserver(this);
            Preference preference = this.ColorUtilsCompanion;
            if (preference != null) {
                iIsEnabledMessageCompanion = ((PreferenceGroup.PreferencePositionCallback) this.ColorUtils).ColorUtilsCompanion(preference);
            } else {
                iIsEnabledMessageCompanion = ((PreferenceGroup.PreferencePositionCallback) this.ColorUtils).IsEnabledMessageCompanion(this.FlutterError);
            }
            if (iIsEnabledMessageCompanion != -1) {
                this.IsEnabledMessage.scrollToPosition(iIsEnabledMessageCompanion);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            ColorUtilsCompanion();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i, int i2) {
            ColorUtilsCompanion();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i, int i2, Object obj) {
            ColorUtilsCompanion();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i, int i2) {
            ColorUtilsCompanion();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i, int i2) {
            ColorUtilsCompanion();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i, int i2, int i3) {
            ColorUtilsCompanion();
        }
    }

    class DividerDecoration extends RecyclerView.ItemDecoration {
        private int ColorUtils;
        private boolean ColorUtilsCompanion = true;
        private Drawable IsEnabledMessageCompanion;

        DividerDecoration() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
            if (this.IsEnabledMessageCompanion == null) {
                return;
            }
            int childCount = recyclerView.getChildCount();
            int width = recyclerView.getWidth();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                if (IsEnabledMessage(childAt, recyclerView)) {
                    int y = ((int) childAt.getY()) + childAt.getHeight();
                    this.IsEnabledMessageCompanion.setBounds(0, y, width, this.ColorUtils + y);
                    this.IsEnabledMessageCompanion.draw(canvas);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            if (IsEnabledMessage(view, recyclerView)) {
                rect.bottom = this.ColorUtils;
            }
        }

        private boolean IsEnabledMessage(View view, RecyclerView recyclerView) {
            RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(view);
            if (!(childViewHolder instanceof PreferenceViewHolder) || !((PreferenceViewHolder) childViewHolder).IsEnabledMessageCompanion) {
                return false;
            }
            boolean z = this.ColorUtilsCompanion;
            int iIndexOfChild = recyclerView.indexOfChild(view);
            if (iIndexOfChild >= recyclerView.getChildCount() - 1) {
                return z;
            }
            RecyclerView.ViewHolder childViewHolder2 = recyclerView.getChildViewHolder(recyclerView.getChildAt(iIndexOfChild + 1));
            return (childViewHolder2 instanceof PreferenceViewHolder) && ((PreferenceViewHolder) childViewHolder2).FlutterError;
        }

        public void ColorUtilsCompanion(Drawable drawable) {
            this.ColorUtils = drawable != null ? drawable.getIntrinsicHeight() : 0;
            this.IsEnabledMessageCompanion = drawable;
            PreferenceFragmentCompat.this.FlutterError.invalidateItemDecorations();
        }

        public void ColorUtils(int i) {
            this.ColorUtils = i;
            PreferenceFragmentCompat.this.FlutterError.invalidateItemDecorations();
        }

        public void ColorUtilsCompanion(boolean z) {
            this.ColorUtilsCompanion = z;
        }
    }

    public PreferenceScreen FlutterError() {
        return this.ToggleMessage.WakelockPlusApiCompanion;
    }

    public final RecyclerView ColorUtilsCompanion() {
        return this.FlutterError;
    }
}
