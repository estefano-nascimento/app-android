package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.ActionBarPolicy;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.ViewPropertyAnimatorCompatSet;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.DecorToolbar;
import androidx.appcompat.widget.ScrollingTabContainerView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListener;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import androidx.core.view.ViewPropertyAnimatorUpdateListener;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.FragmentActivity;
import com.google.maps.android.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class WindowDecorActionBar extends ActionBar implements ActionBarOverlayLayout.ActionBarVisibilityCallback {
    private static final Interpolator ICustomTabsCallback_Parcel = new AccelerateInterpolator();
    private static final Interpolator ICustomTabsService = new DecelerateInterpolator();
    boolean ArtificialStackFrames;
    ActionModeImpl ColorUtilsCompanion;
    TabImpl CoroutineDebuggingKt;
    View FlutterError;
    ScrollingTabContainerView ICustomTabsCallbackDefault;
    private boolean ICustomTabsCallbackStub;
    private boolean ICustomTabsServiceStubProxy;
    private boolean IEngagementSignalsCallback;
    private boolean IEngagementSignalsCallbackDefault;
    private boolean IEngagementSignalsCallbackStub;
    private Context IEngagementSignalsCallbackStubProxy;
    ActionBarContainer IsEnabledMessage;
    Activity IsEnabledMessageCompanion;
    ActionMode Messages_gKt;
    DecorToolbar ToggleMessage;
    ViewPropertyAnimatorCompatSet ToggleMessageCompanion;
    Context WakelockPlusApi;
    ActionMode.Callback WakelockPlusApiCodec;
    ActionBarContextView WakelockPlusApiCompanion;
    boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    boolean WakelockPlusApiCompanioncodec2;
    ActionBarOverlayLayout _BOUNDARY;
    private ArrayList<TabImpl> IPostMessageServiceDefault = new ArrayList<>();
    int _CREATION = -1;
    private ArrayList<ActionBar.OnMenuVisibilityListener> ICustomTabsService_Parcel = new ArrayList<>();
    private int ICustomTabsCallbackStubProxy = 0;
    boolean ColorUtils = true;
    private boolean ICustomTabsServiceStub = true;
    final ViewPropertyAnimatorListener WakelockPlusApiCompanionExternalSyntheticLambda0 = new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.WindowDecorActionBar.1
        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public void ColorUtilsCompanion(View view) {
            if (WindowDecorActionBar.this.ColorUtils && WindowDecorActionBar.this.FlutterError != null) {
                WindowDecorActionBar.this.FlutterError.setTranslationY(0.0f);
                WindowDecorActionBar.this.IsEnabledMessage.setTranslationY(0.0f);
            }
            WindowDecorActionBar.this.IsEnabledMessage.setVisibility(8);
            WindowDecorActionBar.this.IsEnabledMessage.setTransitioning(false);
            WindowDecorActionBar.this.ToggleMessageCompanion = null;
            WindowDecorActionBar windowDecorActionBar = WindowDecorActionBar.this;
            ActionMode.Callback callback = windowDecorActionBar.WakelockPlusApiCodec;
            if (callback != null) {
                callback.ColorUtilsCompanion(windowDecorActionBar.Messages_gKt);
                windowDecorActionBar.Messages_gKt = null;
                windowDecorActionBar.WakelockPlusApiCodec = null;
            }
            if (WindowDecorActionBar.this._BOUNDARY != null) {
                ViewCompat.ITrustedWebActivityCallbackDefault(WindowDecorActionBar.this._BOUNDARY);
            }
        }
    };
    final ViewPropertyAnimatorListener ICustomTabsCallback = new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.WindowDecorActionBar.2
        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public void ColorUtilsCompanion(View view) {
            WindowDecorActionBar.this.ToggleMessageCompanion = null;
            WindowDecorActionBar.this.IsEnabledMessage.requestLayout();
        }
    };
    final ViewPropertyAnimatorUpdateListener ICustomTabsServiceDefault = new ViewPropertyAnimatorUpdateListener() { // from class: androidx.appcompat.app.WindowDecorActionBar.3
        @Override // androidx.core.view.ViewPropertyAnimatorUpdateListener
        public final void IsEnabledMessageCompanion() {
            ((View) WindowDecorActionBar.this.IsEnabledMessage.getParent()).invalidate();
        }
    };

    static boolean IsEnabledMessageCompanion(boolean z, boolean z2, boolean z3) {
        return (z || z2) ? false : true;
    }

    public WindowDecorActionBar(Activity activity, boolean z) {
        this.IsEnabledMessageCompanion = activity;
        View decorView = activity.getWindow().getDecorView();
        IsEnabledMessageCompanion(decorView);
        if (z) {
            return;
        }
        this.FlutterError = decorView.findViewById(R.id.content);
    }

    public WindowDecorActionBar(Dialog dialog) {
        IsEnabledMessageCompanion(dialog.getWindow().getDecorView());
    }

    private void IsEnabledMessageCompanion(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(androidx.appcompat.R.id._BOUNDARY);
        this._BOUNDARY = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.ToggleMessage = FlutterError(view.findViewById(androidx.appcompat.R.id.ColorUtils));
        this.WakelockPlusApiCompanion = (ActionBarContextView) view.findViewById(androidx.appcompat.R.id.ToggleMessageCompanion);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(androidx.appcompat.R.id.IsEnabledMessage);
        this.IsEnabledMessage = actionBarContainer;
        DecorToolbar decorToolbar = this.ToggleMessage;
        if (decorToolbar == null || this.WakelockPlusApiCompanion == null || actionBarContainer == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(getClass().getSimpleName());
            sb.append(" can only be used with a compatible window decor layout");
            throw new IllegalStateException(sb.toString());
        }
        this.WakelockPlusApi = decorToolbar.ColorUtilsCompanion();
        if ((this.ToggleMessage.IsEnabledMessage() & 4) != 0) {
            this.ICustomTabsCallbackStub = true;
        }
        ActionBarPolicy actionBarPolicyFlutterError = ActionBarPolicy.FlutterError(this.WakelockPlusApi);
        int i = actionBarPolicyFlutterError.ColorUtilsCompanion.getApplicationInfo().targetSdkVersion;
        WakelockPlusApiCompanion(actionBarPolicyFlutterError.ColorUtilsCompanion.getResources().getBoolean(androidx.appcompat.R.bool.ColorUtilsCompanion));
        TypedArray typedArrayObtainStyledAttributes = this.WakelockPlusApi.obtainStyledAttributes(null, androidx.appcompat.R.styleable.ColorUtils, androidx.appcompat.R.attr.ColorUtils, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.WakelockPlusApiCompanioncodec2, false)) {
            WakelockPlusApiCompanionExternalSyntheticLambda0();
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.appcompat.R.styleable.WakelockPlusApiCodec, 0);
        if (dimensionPixelSize != 0) {
            ViewCompat.ColorUtils(this.IsEnabledMessage, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static DecorToolbar FlutterError(View view) {
        if (view instanceof DecorToolbar) {
            return (DecorToolbar) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder("Can't make a decor toolbar out of ");
        sb.append(view != 0 ? view.getClass().getSimpleName() : BuildConfig.TRAVIS);
        throw new IllegalStateException(sb.toString());
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void IsEnabledMessageCompanion(float f) {
        ViewCompat.ColorUtils((View) this.IsEnabledMessage, 0.0f);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void FlutterError(Configuration configuration) {
        WakelockPlusApiCompanion(ActionBarPolicy.FlutterError(this.WakelockPlusApi).ColorUtilsCompanion.getResources().getBoolean(androidx.appcompat.R.bool.ColorUtilsCompanion));
    }

    private void WakelockPlusApiCompanion(boolean z) {
        this.ICustomTabsServiceStubProxy = z;
        if (!z) {
            this.ToggleMessage.ColorUtilsCompanion((ScrollingTabContainerView) null);
            this.IsEnabledMessage.setTabContainer(this.ICustomTabsCallbackDefault);
        } else {
            this.IsEnabledMessage.setTabContainer(null);
            this.ToggleMessage.ColorUtilsCompanion(this.ICustomTabsCallbackDefault);
        }
        boolean z2 = this.ToggleMessage.WakelockPlusApi() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.ICustomTabsCallbackDefault;
        if (scrollingTabContainerView != null) {
            if (z2) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this._BOUNDARY;
                if (actionBarOverlayLayout != null) {
                    ViewCompat.ITrustedWebActivityCallbackDefault(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.ToggleMessage.IsEnabledMessage(!this.ICustomTabsServiceStubProxy && z2);
        this._BOUNDARY.setHasNonEmbeddedTabs(!this.ICustomTabsServiceStubProxy && z2);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void ColorUtils(boolean z) {
        ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet;
        this.IEngagementSignalsCallbackDefault = z;
        if (z || (viewPropertyAnimatorCompatSet = this.ToggleMessageCompanion) == null) {
            return;
        }
        viewPropertyAnimatorCompatSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void IsEnabledMessage(boolean z) {
        if (z == this.IEngagementSignalsCallback) {
            return;
        }
        this.IEngagementSignalsCallback = z;
        int size = this.ICustomTabsService_Parcel.size();
        for (int i = 0; i < size; i++) {
            this.ICustomTabsService_Parcel.get(i);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void WakelockPlusApi() {
        FlutterError(2, 2);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void ColorUtilsCompanion(boolean z) {
        FlutterError(z ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void FlutterError(boolean z) {
        FlutterError(z ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void IsEnabledMessage(CharSequence charSequence) {
        this.ToggleMessage.IsEnabledMessage(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void ColorUtilsCompanion(CharSequence charSequence) {
        this.ToggleMessage.ColorUtils(charSequence);
    }

    private void FlutterError(int i, int i2) {
        int iIsEnabledMessage = this.ToggleMessage.IsEnabledMessage();
        if ((i2 & 4) != 0) {
            this.ICustomTabsCallbackStub = true;
        }
        this.ToggleMessage.FlutterError((i & i2) | ((~i2) & iIsEnabledMessage));
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void IsEnabledMessageCompanion(Drawable drawable) {
        this.IsEnabledMessage.setPrimaryBackground(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final int ColorUtils() {
        return this.ToggleMessage.IsEnabledMessage();
    }

    @Override // androidx.appcompat.app.ActionBar
    public final ActionMode IsEnabledMessage(ActionMode.Callback callback) {
        ActionModeImpl actionModeImpl = this.ColorUtilsCompanion;
        if (actionModeImpl != null) {
            actionModeImpl.IsEnabledMessageCompanion();
        }
        this._BOUNDARY.setHideOnContentScrollEnabled(false);
        this.WakelockPlusApiCompanion.ColorUtils();
        ActionModeImpl actionModeImpl2 = new ActionModeImpl(this.WakelockPlusApiCompanion.getContext(), callback);
        if (!actionModeImpl2.ColorUtils()) {
            return null;
        }
        this.ColorUtilsCompanion = actionModeImpl2;
        actionModeImpl2.ToggleMessageCompanion();
        this.WakelockPlusApiCompanion.FlutterError(actionModeImpl2);
        WakelockPlusApi(true);
        return actionModeImpl2;
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void WakelockPlusApiCompanioncodec2() {
        if (this.WakelockPlusApiCompanioncodec2) {
            this.WakelockPlusApiCompanioncodec2 = false;
            Messages_gKt(false);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
            Messages_gKt(true);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void IsEnabledMessageCompanion() {
        if (this.WakelockPlusApiCompanioncodec2) {
            return;
        }
        this.WakelockPlusApiCompanioncodec2 = true;
        Messages_gKt(false);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    public final void ArtificialStackFrames() {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            return;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
        Messages_gKt(true);
    }

    private void Messages_gKt(boolean z) {
        View view;
        View view2;
        View view3;
        boolean z2 = this.WakelockPlusApiCompanioncodec2;
        boolean z3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (this.IEngagementSignalsCallbackStub || (!z2 && !z3)) {
            if (this.ICustomTabsServiceStub) {
                return;
            }
            this.ICustomTabsServiceStub = true;
            ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet = this.ToggleMessageCompanion;
            if (viewPropertyAnimatorCompatSet != null) {
                viewPropertyAnimatorCompatSet.IsEnabledMessageCompanion();
            }
            this.IsEnabledMessage.setVisibility(0);
            if (this.ICustomTabsCallbackStubProxy == 0 && (this.IEngagementSignalsCallbackDefault || z)) {
                this.IsEnabledMessage.setTranslationY(0.0f);
                float f = -this.IsEnabledMessage.getHeight();
                if (z) {
                    this.IsEnabledMessage.getLocationInWindow(new int[]{0, 0});
                    f -= r10[1];
                }
                this.IsEnabledMessage.setTranslationY(f);
                ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet2 = new ViewPropertyAnimatorCompatSet();
                ViewPropertyAnimatorCompat viewPropertyAnimatorCompatIsEnabledMessage = ViewCompat.ColorUtilsCompanion(this.IsEnabledMessage).IsEnabledMessage(0.0f);
                viewPropertyAnimatorCompatIsEnabledMessage.IsEnabledMessage(this.ICustomTabsServiceDefault);
                viewPropertyAnimatorCompatSet2.ColorUtilsCompanion(viewPropertyAnimatorCompatIsEnabledMessage);
                if (this.ColorUtils && (view2 = this.FlutterError) != null) {
                    view2.setTranslationY(f);
                    viewPropertyAnimatorCompatSet2.ColorUtilsCompanion(ViewCompat.ColorUtilsCompanion(this.FlutterError).IsEnabledMessage(0.0f));
                }
                viewPropertyAnimatorCompatSet2.ColorUtilsCompanion(ICustomTabsService);
                viewPropertyAnimatorCompatSet2.IsEnabledMessage(250L);
                viewPropertyAnimatorCompatSet2.FlutterError(this.ICustomTabsCallback);
                this.ToggleMessageCompanion = viewPropertyAnimatorCompatSet2;
                viewPropertyAnimatorCompatSet2.ColorUtilsCompanion();
            } else {
                this.IsEnabledMessage.setAlpha(1.0f);
                this.IsEnabledMessage.setTranslationY(0.0f);
                if (this.ColorUtils && (view = this.FlutterError) != null) {
                    view.setTranslationY(0.0f);
                }
                this.ICustomTabsCallback.ColorUtilsCompanion(null);
            }
            ActionBarOverlayLayout actionBarOverlayLayout = this._BOUNDARY;
            if (actionBarOverlayLayout != null) {
                ViewCompat.ITrustedWebActivityCallbackDefault(actionBarOverlayLayout);
                return;
            }
            return;
        }
        if (this.ICustomTabsServiceStub) {
            this.ICustomTabsServiceStub = false;
            ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet3 = this.ToggleMessageCompanion;
            if (viewPropertyAnimatorCompatSet3 != null) {
                viewPropertyAnimatorCompatSet3.IsEnabledMessageCompanion();
            }
            if (this.ICustomTabsCallbackStubProxy == 0 && (this.IEngagementSignalsCallbackDefault || z)) {
                this.IsEnabledMessage.setAlpha(1.0f);
                this.IsEnabledMessage.setTransitioning(true);
                ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet4 = new ViewPropertyAnimatorCompatSet();
                float f2 = -this.IsEnabledMessage.getHeight();
                if (z) {
                    this.IsEnabledMessage.getLocationInWindow(new int[]{0, 0});
                    f2 -= r10[1];
                }
                ViewPropertyAnimatorCompat viewPropertyAnimatorCompatIsEnabledMessage2 = ViewCompat.ColorUtilsCompanion(this.IsEnabledMessage).IsEnabledMessage(f2);
                viewPropertyAnimatorCompatIsEnabledMessage2.IsEnabledMessage(this.ICustomTabsServiceDefault);
                viewPropertyAnimatorCompatSet4.ColorUtilsCompanion(viewPropertyAnimatorCompatIsEnabledMessage2);
                if (this.ColorUtils && (view3 = this.FlutterError) != null) {
                    viewPropertyAnimatorCompatSet4.ColorUtilsCompanion(ViewCompat.ColorUtilsCompanion(view3).IsEnabledMessage(f2));
                }
                viewPropertyAnimatorCompatSet4.ColorUtilsCompanion(ICustomTabsCallback_Parcel);
                viewPropertyAnimatorCompatSet4.IsEnabledMessage(250L);
                viewPropertyAnimatorCompatSet4.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                this.ToggleMessageCompanion = viewPropertyAnimatorCompatSet4;
                viewPropertyAnimatorCompatSet4.ColorUtilsCompanion();
                return;
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(null);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public final boolean Messages_gKt() {
        int height = this.IsEnabledMessage.getHeight();
        if (!this.ICustomTabsServiceStub) {
            return false;
        }
        if (height != 0) {
            ActionBarContainer actionBarContainer = this._BOUNDARY.FlutterError;
            if ((actionBarContainer != null ? -((int) actionBarContainer.getTranslationY()) : 0) >= height) {
                return false;
            }
        }
        return true;
    }

    public final void WakelockPlusApi(boolean z) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatIsEnabledMessage;
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatColorUtilsCompanion;
        if (z) {
            if (!this.IEngagementSignalsCallbackStub) {
                this.IEngagementSignalsCallbackStub = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this._BOUNDARY;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                Messages_gKt(false);
            }
        } else if (this.IEngagementSignalsCallbackStub) {
            this.IEngagementSignalsCallbackStub = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this._BOUNDARY;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            Messages_gKt(false);
        }
        if (!this.IsEnabledMessage.isLaidOut()) {
            if (z) {
                this.ToggleMessage.WakelockPlusApiCompanion(4);
                this.WakelockPlusApiCompanion.setVisibility(0);
                return;
            } else {
                this.ToggleMessage.WakelockPlusApiCompanion(0);
                this.WakelockPlusApiCompanion.setVisibility(8);
                return;
            }
        }
        if (z) {
            viewPropertyAnimatorCompatColorUtilsCompanion = this.ToggleMessage.IsEnabledMessage(4, 100L);
            viewPropertyAnimatorCompatIsEnabledMessage = this.WakelockPlusApiCompanion.ColorUtilsCompanion(0, 200L);
        } else {
            viewPropertyAnimatorCompatIsEnabledMessage = this.ToggleMessage.IsEnabledMessage(0, 200L);
            viewPropertyAnimatorCompatColorUtilsCompanion = this.WakelockPlusApiCompanion.ColorUtilsCompanion(8, 100L);
        }
        ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet = new ViewPropertyAnimatorCompatSet();
        viewPropertyAnimatorCompatSet.FlutterError(viewPropertyAnimatorCompatColorUtilsCompanion, viewPropertyAnimatorCompatIsEnabledMessage);
        viewPropertyAnimatorCompatSet.ColorUtilsCompanion();
    }

    @Override // androidx.appcompat.app.ActionBar
    public final Context FlutterError() {
        if (this.IEngagementSignalsCallbackStubProxy == null) {
            TypedValue typedValue = new TypedValue();
            this.WakelockPlusApi.getTheme().resolveAttribute(androidx.appcompat.R.attr.ToggleMessage, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.IEngagementSignalsCallbackStubProxy = new ContextThemeWrapper(this.WakelockPlusApi, i);
            } else {
                this.IEngagementSignalsCallbackStubProxy = this.WakelockPlusApi;
            }
        }
        return this.IEngagementSignalsCallbackStubProxy;
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void ColorUtils(Drawable drawable) {
        this.ToggleMessage.ColorUtils(drawable);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void ColorUtilsCompanion(int i) {
        this.ToggleMessage.IsEnabledMessageCompanion(i);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void IsEnabledMessageCompanion(CharSequence charSequence) {
        this.ToggleMessage.FlutterError(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void FlutterError(int i) {
        this.ToggleMessage.ColorUtilsCompanion(i);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    public final void WakelockPlusApiCodec() {
        ViewPropertyAnimatorCompatSet viewPropertyAnimatorCompatSet = this.ToggleMessageCompanion;
        if (viewPropertyAnimatorCompatSet != null) {
            viewPropertyAnimatorCompatSet.IsEnabledMessageCompanion();
            this.ToggleMessageCompanion = null;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public final boolean ColorUtilsCompanion() {
        DecorToolbar decorToolbar = this.ToggleMessage;
        if (decorToolbar == null || !decorToolbar.ToggleMessage()) {
            return false;
        }
        this.ToggleMessage.IsEnabledMessageCompanion();
        return true;
    }

    public class ActionModeImpl extends ActionMode implements MenuBuilder.Callback {
        private final Context IsEnabledMessage;
        final MenuBuilder IsEnabledMessageCompanion;
        private ActionMode.Callback WakelockPlusApi;
        private WeakReference<View> WakelockPlusApiCompanion;

        public ActionModeImpl(Context context, ActionMode.Callback callback) {
            this.IsEnabledMessage = context;
            this.WakelockPlusApi = callback;
            MenuBuilder defaultShowAsAction = new MenuBuilder(context).setDefaultShowAsAction(1);
            this.IsEnabledMessageCompanion = defaultShowAsAction;
            defaultShowAsAction.setCallback(this);
        }

        @Override // androidx.appcompat.view.ActionMode
        public final MenuInflater FlutterError() {
            return new SupportMenuInflater(this.IsEnabledMessage);
        }

        @Override // androidx.appcompat.view.ActionMode
        public final void IsEnabledMessageCompanion() {
            if (WindowDecorActionBar.this.ColorUtilsCompanion != this) {
                return;
            }
            if (!WindowDecorActionBar.IsEnabledMessageCompanion(WindowDecorActionBar.this.WakelockPlusApiCompanioncodec2, WindowDecorActionBar.this.WakelockPlusApiCompanionExternalSyntheticLambda1, false)) {
                WindowDecorActionBar.this.Messages_gKt = this;
                WindowDecorActionBar.this.WakelockPlusApiCodec = this.WakelockPlusApi;
            } else {
                this.WakelockPlusApi.ColorUtilsCompanion(this);
            }
            this.WakelockPlusApi = null;
            WindowDecorActionBar.this.WakelockPlusApi(false);
            ActionBarContextView actionBarContextView = WindowDecorActionBar.this.WakelockPlusApiCompanion;
            if (actionBarContextView.ToggleMessageCompanion == null) {
                actionBarContextView.ColorUtils();
            }
            WindowDecorActionBar.this._BOUNDARY.setHideOnContentScrollEnabled(WindowDecorActionBar.this.ArtificialStackFrames);
            WindowDecorActionBar.this.ColorUtilsCompanion = null;
        }

        @Override // androidx.appcompat.view.ActionMode
        public final void ToggleMessageCompanion() {
            if (WindowDecorActionBar.this.ColorUtilsCompanion != this) {
                return;
            }
            this.IsEnabledMessageCompanion.stopDispatchingItemsChanged();
            try {
                this.WakelockPlusApi.FlutterError(this, this.IsEnabledMessageCompanion);
            } finally {
                this.IsEnabledMessageCompanion.startDispatchingItemsChanged();
            }
        }

        public final boolean ColorUtils() {
            this.IsEnabledMessageCompanion.stopDispatchingItemsChanged();
            try {
                return this.WakelockPlusApi.ColorUtilsCompanion(this, this.IsEnabledMessageCompanion);
            } finally {
                this.IsEnabledMessageCompanion.startDispatchingItemsChanged();
            }
        }

        @Override // androidx.appcompat.view.ActionMode
        public final void IsEnabledMessage(View view) {
            WindowDecorActionBar.this.WakelockPlusApiCompanion.setCustomView(view);
            this.WakelockPlusApiCompanion = new WeakReference<>(view);
        }

        @Override // androidx.appcompat.view.ActionMode
        public final void ColorUtils(CharSequence charSequence) {
            WindowDecorActionBar.this.WakelockPlusApiCompanion.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.ActionMode
        public final void IsEnabledMessageCompanion(CharSequence charSequence) {
            WindowDecorActionBar.this.WakelockPlusApiCompanion.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.ActionMode
        public final void IsEnabledMessage(int i) {
            WindowDecorActionBar.this.WakelockPlusApiCompanion.setTitle(WindowDecorActionBar.this.WakelockPlusApi.getResources().getString(i));
        }

        @Override // androidx.appcompat.view.ActionMode
        public final void IsEnabledMessageCompanion(int i) {
            WindowDecorActionBar.this.WakelockPlusApiCompanion.setSubtitle(WindowDecorActionBar.this.WakelockPlusApi.getResources().getString(i));
        }

        @Override // androidx.appcompat.view.ActionMode
        public final CharSequence WakelockPlusApi() {
            return WindowDecorActionBar.this.WakelockPlusApiCompanion.WakelockPlusApiCompanion;
        }

        @Override // androidx.appcompat.view.ActionMode
        public final CharSequence WakelockPlusApiCompanion() {
            return WindowDecorActionBar.this.WakelockPlusApiCompanion.ToggleMessage;
        }

        @Override // androidx.appcompat.view.ActionMode
        public final void IsEnabledMessageCompanion(boolean z) {
            super.IsEnabledMessageCompanion(z);
            WindowDecorActionBar.this.WakelockPlusApiCompanion.setTitleOptional(z);
        }

        @Override // androidx.appcompat.view.ActionMode
        public final boolean Messages_gKt() {
            return WindowDecorActionBar.this.WakelockPlusApiCompanion.WakelockPlusApi;
        }

        @Override // androidx.appcompat.view.ActionMode
        public final View IsEnabledMessage() {
            WeakReference<View> weakReference = this.WakelockPlusApiCompanion;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
            ActionMode.Callback callback = this.WakelockPlusApi;
            if (callback != null) {
                return callback.IsEnabledMessageCompanion(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public void onMenuModeChange(MenuBuilder menuBuilder) {
            if (this.WakelockPlusApi == null) {
                return;
            }
            ToggleMessageCompanion();
            WindowDecorActionBar.this.WakelockPlusApiCompanion.ColorUtilsCompanion();
        }

        @Override // androidx.appcompat.view.ActionMode
        public final Menu ColorUtilsCompanion() {
            return this.IsEnabledMessageCompanion;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public class TabImpl extends ActionBar.Tab {
        ActionBar.TabListener ColorUtils;
        private View ColorUtilsCompanion;
        final /* synthetic */ WindowDecorActionBar FlutterError;
        private CharSequence IsEnabledMessage;
        private Drawable IsEnabledMessageCompanion;
        private int Messages_gKt;
        private CharSequence WakelockPlusApi;

        @Override // androidx.appcompat.app.ActionBar.Tab
        public final void ToggleMessage() {
            BackStackRecord backStackRecord;
            WindowDecorActionBar windowDecorActionBar = this.FlutterError;
            if (windowDecorActionBar.ToggleMessage.WakelockPlusApi() != 2) {
                windowDecorActionBar._CREATION = ColorUtils();
                return;
            }
            if (!(windowDecorActionBar.IsEnabledMessageCompanion instanceof FragmentActivity) || windowDecorActionBar.ToggleMessage.Messages_gKt().isInEditMode()) {
                backStackRecord = null;
            } else {
                backStackRecord = new BackStackRecord(((FragmentActivity) windowDecorActionBar.IsEnabledMessageCompanion).getSupportFragmentManager());
                if (backStackRecord.ColorUtils) {
                    throw new IllegalStateException("This transaction is already being added to the back stack");
                }
                backStackRecord.ToggleMessage = false;
            }
            TabImpl tabImpl = windowDecorActionBar.CoroutineDebuggingKt;
            if (tabImpl != this) {
                windowDecorActionBar.ICustomTabsCallbackDefault.setTabSelected(ColorUtils());
                TabImpl tabImpl2 = windowDecorActionBar.CoroutineDebuggingKt;
                if (tabImpl2 != null) {
                    ActionBar.TabListener tabListener = tabImpl2.ColorUtils;
                    TabImpl tabImpl3 = windowDecorActionBar.CoroutineDebuggingKt;
                }
                windowDecorActionBar.CoroutineDebuggingKt = this;
                TabImpl tabImpl4 = windowDecorActionBar.CoroutineDebuggingKt;
            } else if (tabImpl != null) {
                ActionBar.TabListener tabListener2 = tabImpl.ColorUtils;
                TabImpl tabImpl5 = windowDecorActionBar.CoroutineDebuggingKt;
                windowDecorActionBar.ICustomTabsCallbackDefault.IsEnabledMessage(ColorUtils());
            }
            if (backStackRecord == null || backStackRecord.ColorUtils()) {
                return;
            }
            backStackRecord.FlutterError();
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        public final CharSequence FlutterError() {
            return this.WakelockPlusApi;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        public final int ColorUtils() {
            return this.Messages_gKt;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        public final Drawable ColorUtilsCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        public final View IsEnabledMessageCompanion() {
            return this.ColorUtilsCompanion;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        public final CharSequence IsEnabledMessage() {
            return this.IsEnabledMessage;
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public final boolean IsEnabledMessageCompanion(int i, KeyEvent keyEvent) {
        MenuBuilder menuBuilder;
        ActionModeImpl actionModeImpl = this.ColorUtilsCompanion;
        if (actionModeImpl == null || (menuBuilder = actionModeImpl.IsEnabledMessageCompanion) == null) {
            return false;
        }
        menuBuilder.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuBuilder.performShortcut(i, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void IsEnabledMessageCompanion(boolean z) {
        if (this.ICustomTabsCallbackStub) {
            return;
        }
        FlutterError(z ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        if (this._BOUNDARY.ColorUtils) {
            this.ArtificialStackFrames = true;
            this._BOUNDARY.setHideOnContentScrollEnabled(true);
            return;
        }
        throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    public final void IsEnabledMessage(int i) {
        this.ICustomTabsCallbackStubProxy = i;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.ActionBarVisibilityCallback
    public final void ToggleMessageCompanion(boolean z) {
        this.ColorUtils = z;
    }
}
