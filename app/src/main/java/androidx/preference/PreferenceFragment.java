package androidx.preference;

import android.app.Fragment;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.TypedArrayUtils;
import androidx.preference.DialogPreference;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public abstract class PreferenceFragment extends Fragment implements PreferenceManager.OnPreferenceTreeClickListener, PreferenceManager.OnDisplayPreferenceDialogListener, PreferenceManager.OnNavigateToScreenListener, DialogPreference.TargetFragment {
    private boolean ColorUtils;
    RecyclerView ColorUtilsCompanion;
    private boolean IsEnabledMessage;
    private Context Messages_gKt;
    private Runnable WakelockPlusApi;
    private PreferenceManager WakelockPlusApiCompanion;
    private final DividerDecoration IsEnabledMessageCompanion = new DividerDecoration();
    private int ToggleMessage = R.layout.IsEnabledMessage;
    private final Handler FlutterError = new Handler() { // from class: androidx.preference.PreferenceFragment.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                PreferenceFragment.this.IsEnabledMessageCompanion();
            }
        }
    };
    private final Runnable ToggleMessageCompanion = new Runnable() { // from class: androidx.preference.PreferenceFragment.2
        @Override // java.lang.Runnable
        public void run() {
            PreferenceFragment.this.ColorUtilsCompanion.focusableViewAvailable(PreferenceFragment.this.ColorUtilsCompanion);
        }
    };

    public interface OnPreferenceDisplayDialogCallback {
    }

    public interface OnPreferenceStartFragmentCallback {
    }

    public interface OnPreferenceStartScreenCallback {
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TypedValue typedValue = new TypedValue();
        getActivity().getTheme().resolveAttribute(R.attr.WakelockPlusApi, typedValue, true);
        int i = typedValue.resourceId;
        if (i == 0) {
            i = R.style.IsEnabledMessageCompanion;
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getActivity(), i);
        this.Messages_gKt = contextThemeWrapper;
        PreferenceManager preferenceManager = new PreferenceManager(contextThemeWrapper);
        this.WakelockPlusApiCompanion = preferenceManager;
        preferenceManager.ColorUtils = this;
        if (getArguments() != null) {
            getArguments().getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT");
        }
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerView;
        TypedArray typedArrayObtainStyledAttributes = this.Messages_gKt.obtainStyledAttributes(null, R.styleable.IPostMessageService_Parcel, TypedArrayUtils.IsEnabledMessageCompanion(this.Messages_gKt, R.attr.ToggleMessage, android.R.attr.preferenceFragmentStyle), 0);
        this.ToggleMessage = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ITrustedWebActivityService_Parcel, this.ToggleMessage);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.ITrustedWebActivityCallback_Parcel);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ITrustedWebActivityService, -1);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ITrustedWebActivityServiceDefault, true);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(this.Messages_gKt);
        View viewInflate = layoutInflaterCloneInContext.inflate(this.ToggleMessage, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(android.R.id.list_container);
        if (!(viewFindViewById instanceof ViewGroup)) {
            throw new RuntimeException("Content has view with id attribute 'android.R.id.list_container' that is not a ViewGroup class");
        }
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
        if (!this.Messages_gKt.getPackageManager().hasSystemFeature("android.hardware.type.automotive") || (recyclerView = (RecyclerView) viewGroup2.findViewById(R.id.IsEnabledMessageCompanion)) == null) {
            recyclerView = (RecyclerView) layoutInflaterCloneInContext.inflate(R.layout.ColorUtilsCompanion, viewGroup2, false);
            recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
            recyclerView.setAccessibilityDelegateCompat(new PreferenceRecyclerViewAccessibilityDelegate(recyclerView));
        }
        if (recyclerView != null) {
            this.ColorUtilsCompanion = recyclerView;
            recyclerView.addItemDecoration(this.IsEnabledMessageCompanion);
            DividerDecoration dividerDecoration = this.IsEnabledMessageCompanion;
            dividerDecoration.IsEnabledMessageCompanion = drawable != null ? drawable.getIntrinsicHeight() : 0;
            dividerDecoration.IsEnabledMessage = drawable;
            PreferenceFragment.this.ColorUtilsCompanion.invalidateItemDecorations();
            if (dimensionPixelSize != -1) {
                DividerDecoration dividerDecoration2 = this.IsEnabledMessageCompanion;
                dividerDecoration2.IsEnabledMessageCompanion = dimensionPixelSize;
                PreferenceFragment.this.ColorUtilsCompanion.invalidateItemDecorations();
            }
            this.IsEnabledMessageCompanion.FlutterError = z;
            if (this.ColorUtilsCompanion.getParent() == null) {
                viewGroup2.addView(this.ColorUtilsCompanion);
            }
            this.FlutterError.post(this.ToggleMessageCompanion);
            return viewInflate;
        }
        throw new RuntimeException("Could not create RecyclerView");
    }

    @Override // android.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Bundle bundle2;
        PreferenceScreen preferenceScreen;
        super.onViewCreated(view, bundle);
        if (bundle != null && (bundle2 = bundle.getBundle("android:preferences")) != null && (preferenceScreen = this.WakelockPlusApiCompanion.WakelockPlusApiCompanion) != null) {
            preferenceScreen.IsEnabledMessage(bundle2);
        }
        if (this.IsEnabledMessage) {
            IsEnabledMessageCompanion();
            Runnable runnable = this.WakelockPlusApi;
            if (runnable != null) {
                runnable.run();
                this.WakelockPlusApi = null;
            }
        }
        this.ColorUtils = true;
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.WakelockPlusApiCompanion.FlutterError = this;
        this.WakelockPlusApiCompanion.IsEnabledMessageCompanion = this;
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.WakelockPlusApiCompanion.FlutterError = null;
        this.WakelockPlusApiCompanion.IsEnabledMessageCompanion = null;
    }

    @Override // android.app.Fragment
    public void onDestroyView() {
        PreferenceScreen preferenceScreen;
        this.FlutterError.removeCallbacks(this.ToggleMessageCompanion);
        this.FlutterError.removeMessages(1);
        if (this.IsEnabledMessage && (preferenceScreen = this.WakelockPlusApiCompanion.WakelockPlusApiCompanion) != null) {
            preferenceScreen.IEngagementSignalsCallback_Parcel();
        }
        this.ColorUtilsCompanion = null;
        super.onDestroyView();
    }

    @Override // android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        PreferenceScreen preferenceScreen = this.WakelockPlusApiCompanion.WakelockPlusApiCompanion;
        if (preferenceScreen != null) {
            Bundle bundle2 = new Bundle();
            preferenceScreen.ColorUtils(bundle2);
            bundle.putBundle("android:preferences", bundle2);
        }
    }

    final void IsEnabledMessageCompanion() {
        PreferenceScreen preferenceScreen = this.WakelockPlusApiCompanion.WakelockPlusApiCompanion;
        if (preferenceScreen != null) {
            this.ColorUtilsCompanion.setAdapter(new PreferenceGroupAdapter(preferenceScreen));
            preferenceScreen.ICustomTabsServiceStub();
        }
    }

    /* JADX INFO: renamed from: androidx.preference.PreferenceFragment$3, reason: invalid class name */
    class AnonymousClass3 implements Runnable {
        final /* synthetic */ Preference ColorUtils;
        final /* synthetic */ String FlutterError;
        final /* synthetic */ PreferenceFragment IsEnabledMessageCompanion;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            int iIsEnabledMessageCompanion;
            RecyclerView.Adapter adapter = this.IsEnabledMessageCompanion.ColorUtilsCompanion.getAdapter();
            if (!(adapter instanceof PreferenceGroup.PreferencePositionCallback)) {
                if (adapter != 0) {
                    throw new IllegalStateException("Adapter must implement PreferencePositionCallback");
                }
                return;
            }
            Preference preference = this.ColorUtils;
            if (preference != null) {
                iIsEnabledMessageCompanion = ((PreferenceGroup.PreferencePositionCallback) adapter).ColorUtilsCompanion(preference);
            } else {
                iIsEnabledMessageCompanion = ((PreferenceGroup.PreferencePositionCallback) adapter).IsEnabledMessageCompanion(this.FlutterError);
            }
            if (iIsEnabledMessageCompanion != -1) {
                this.IsEnabledMessageCompanion.ColorUtilsCompanion.scrollToPosition(iIsEnabledMessageCompanion);
            } else {
                adapter.registerAdapterDataObserver(new ScrollToPreferenceObserver(adapter, this.IsEnabledMessageCompanion.ColorUtilsCompanion, this.ColorUtils, this.FlutterError));
            }
        }
    }

    static class ScrollToPreferenceObserver extends RecyclerView.AdapterDataObserver {
        private final Preference ColorUtils;
        private final RecyclerView.Adapter<?> ColorUtilsCompanion;
        private final RecyclerView FlutterError;
        private final String IsEnabledMessage;

        ScrollToPreferenceObserver(RecyclerView.Adapter<?> adapter, RecyclerView recyclerView, Preference preference, String str) {
            this.ColorUtilsCompanion = adapter;
            this.FlutterError = recyclerView;
            this.ColorUtils = preference;
            this.IsEnabledMessage = str;
        }

        private void IsEnabledMessageCompanion() {
            int iIsEnabledMessageCompanion;
            this.ColorUtilsCompanion.unregisterAdapterDataObserver(this);
            Preference preference = this.ColorUtils;
            if (preference != null) {
                iIsEnabledMessageCompanion = ((PreferenceGroup.PreferencePositionCallback) this.ColorUtilsCompanion).ColorUtilsCompanion(preference);
            } else {
                iIsEnabledMessageCompanion = ((PreferenceGroup.PreferencePositionCallback) this.ColorUtilsCompanion).IsEnabledMessageCompanion(this.IsEnabledMessage);
            }
            if (iIsEnabledMessageCompanion != -1) {
                this.FlutterError.scrollToPosition(iIsEnabledMessageCompanion);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            IsEnabledMessageCompanion();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i, int i2) {
            IsEnabledMessageCompanion();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i, int i2, Object obj) {
            IsEnabledMessageCompanion();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i, int i2) {
            IsEnabledMessageCompanion();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i, int i2) {
            IsEnabledMessageCompanion();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i, int i2, int i3) {
            IsEnabledMessageCompanion();
        }
    }

    class DividerDecoration extends RecyclerView.ItemDecoration {
        boolean FlutterError = true;
        Drawable IsEnabledMessage;
        int IsEnabledMessageCompanion;

        DividerDecoration() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
            if (this.IsEnabledMessage == null) {
                return;
            }
            int childCount = recyclerView.getChildCount();
            int width = recyclerView.getWidth();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                if (FlutterError(childAt, recyclerView)) {
                    int y = ((int) childAt.getY()) + childAt.getHeight();
                    this.IsEnabledMessage.setBounds(0, y, width, this.IsEnabledMessageCompanion + y);
                    this.IsEnabledMessage.draw(canvas);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            if (FlutterError(view, recyclerView)) {
                rect.bottom = this.IsEnabledMessageCompanion;
            }
        }

        private boolean FlutterError(View view, RecyclerView recyclerView) {
            RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(view);
            if (!(childViewHolder instanceof PreferenceViewHolder) || !((PreferenceViewHolder) childViewHolder).IsEnabledMessageCompanion) {
                return false;
            }
            boolean z = this.FlutterError;
            int iIndexOfChild = recyclerView.indexOfChild(view);
            if (iIndexOfChild >= recyclerView.getChildCount() - 1) {
                return z;
            }
            RecyclerView.ViewHolder childViewHolder2 = recyclerView.getChildViewHolder(recyclerView.getChildAt(iIndexOfChild + 1));
            return (childViewHolder2 instanceof PreferenceViewHolder) && ((PreferenceViewHolder) childViewHolder2).FlutterError;
        }
    }
}
