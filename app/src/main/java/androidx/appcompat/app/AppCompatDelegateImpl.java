package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.StandaloneActionMode;
import androidx.appcompat.view.SupportActionModeWrapper;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.WindowCallbackWrapper;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.view.menu.ListMenuPresenter;
import androidx.appcompat.view.menu.ListMenuPresenter.MenuAdapter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.DecorContentParent;
import androidx.appcompat.widget.FitWindowsViewGroup;
import androidx.appcompat.widget.TintTypedArray;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.ViewUtils;
import androidx.collection.SimpleArrayMap;
import androidx.core.app.NavUtils;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.os.LocaleListCompat;
import androidx.core.util.ObjectsCompat;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.LayoutInflaterCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.PopupWindowCompat;
import androidx.view.ComponentDialog$$ExternalSyntheticApiModelOutline0;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import java.lang.Thread;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
class AppCompatDelegateImpl extends AppCompatDelegate implements MenuBuilder.Callback, LayoutInflater.Factory2 {
    MenuInflater ArtificialStackFrames;
    private CharSequence AudioAttributesCompatParcelizer;
    private TextView AudioAttributesImplApi21Parcelizer;
    ActionBarContextView ColorUtils;
    PopupWindow ColorUtilsCompanion;
    Window CoroutineDebuggingKt;
    boolean ICustomTabsCallback;
    Runnable ICustomTabsCallbackDefault;
    boolean ICustomTabsService;
    private ActionMenuPresenterCallback ICustomTabsServiceStub;
    private AppCompatViewInflater ICustomTabsServiceStubProxy;
    private boolean ICustomTabsService_Parcel;
    private int IEngagementSignalsCallback;
    private AppCompatWindowCallback IEngagementSignalsCallbackDefault;
    private boolean IEngagementSignalsCallbackStub;
    private AutoNightModeManager IEngagementSignalsCallbackStubProxy;
    private OnBackInvokedCallback IEngagementSignalsCallback_Parcel;
    private PanelFeatureState[] INotificationSideChannel;
    private int INotificationSideChannelDefault;
    private View INotificationSideChannelStub;
    private Rect INotificationSideChannelStubProxy;
    private int INotificationSideChannel_Parcel;
    private AutoNightModeManager IPostMessageService;
    private boolean IPostMessageServiceDefault;
    private boolean IPostMessageServiceStub;
    private DecorContentParent IPostMessageServiceStubProxy;
    private OnBackInvokedDispatcher IPostMessageService_Parcel;
    private Configuration ITrustedWebActivityCallback;
    private boolean ITrustedWebActivityCallbackDefault;
    private boolean ITrustedWebActivityCallbackStub;
    private boolean ITrustedWebActivityCallbackStubProxy;
    private final Runnable ITrustedWebActivityCallback_Parcel;
    private boolean ITrustedWebActivityService;
    private LayoutIncludeDetector ITrustedWebActivityServiceDefault;
    private PanelFeatureState ITrustedWebActivityServiceStub;
    private PanelMenuPresenterCallback ITrustedWebActivityServiceStubProxy;
    private boolean ITrustedWebActivityService_Parcel;
    ActionBar IsEnabledMessage;
    ActionMode IsEnabledMessageCompanion;
    final Context Messages_gKt;
    private Rect RemoteActionCompatParcelizer;
    boolean ToggleMessage;
    ViewPropertyAnimatorCompat ToggleMessageCompanion;
    boolean WakelockPlusApi;
    int WakelockPlusApiCodec;
    final AppCompatCallback WakelockPlusApiCompanion;
    boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    final Object WakelockPlusApiCompanioncodec2;
    ViewGroup _BOUNDARY;
    boolean _CREATION;
    private boolean read;
    private static final SimpleArrayMap<String, Integer> ICustomTabsCallbackStub = new SimpleArrayMap<>();
    private static final boolean ICustomTabsCallback_Parcel = false;
    private static final int[] ICustomTabsCallbackStubProxy = {R.attr.windowBackground};
    private static final boolean ICustomTabsServiceDefault = !"robolectric".equals(Build.FINGERPRINT);

    interface ActionBarMenuCallback {
        boolean ColorUtilsCompanion(int i);

        View IsEnabledMessageCompanion(int i);
    }

    private int ToggleMessage(int i) {
        if (i == 8) {
            return 108;
        }
        if (i == 9) {
            return 109;
        }
        return i;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void IsEnabledMessage(Bundle bundle) {
    }

    void IsEnabledMessageCompanion(ViewGroup viewGroup) {
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$1 */
    class AnonymousClass1 implements Thread.UncaughtExceptionHandler {
        final /* synthetic */ Thread.UncaughtExceptionHandler IsEnabledMessageCompanion;

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            if (IsEnabledMessage(th)) {
                StringBuilder sb = new StringBuilder();
                sb.append(th.getMessage());
                sb.append(". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.");
                Resources.NotFoundException notFoundException = new Resources.NotFoundException(sb.toString());
                notFoundException.initCause(th.getCause());
                notFoundException.setStackTrace(th.getStackTrace());
                this.IsEnabledMessageCompanion.uncaughtException(thread, notFoundException);
                return;
            }
            this.IsEnabledMessageCompanion.uncaughtException(thread, th);
        }

        private boolean IsEnabledMessage(Throwable th) {
            String message;
            if (!(th instanceof Resources.NotFoundException) || (message = th.getMessage()) == null) {
                return false;
            }
            return message.contains("drawable") || message.contains("Drawable");
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$2 */
    class AnonymousClass2 implements Runnable {
        AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if ((AppCompatDelegateImpl.this.WakelockPlusApiCodec & 1) != 0) {
                AppCompatDelegateImpl.this.WakelockPlusApi(0);
            }
            if ((AppCompatDelegateImpl.this.WakelockPlusApiCodec & 4096) != 0) {
                AppCompatDelegateImpl.this.WakelockPlusApi(108);
            }
            AppCompatDelegateImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
            AppCompatDelegateImpl.this.WakelockPlusApiCodec = 0;
        }
    }

    AppCompatDelegateImpl(Activity activity, AppCompatCallback appCompatCallback) {
        this(activity, null, appCompatCallback, activity);
    }

    AppCompatDelegateImpl(Dialog dialog, AppCompatCallback appCompatCallback) {
        this(dialog.getContext(), dialog.getWindow(), appCompatCallback, dialog);
    }

    private AppCompatDelegateImpl(Context context, Window window, AppCompatCallback appCompatCallback, Object obj) {
        SimpleArrayMap<String, Integer> simpleArrayMap;
        Integer num;
        AppCompatActivity appCompatActivityITrustedWebActivityCallbackDefault;
        this.ToggleMessageCompanion = null;
        this.ITrustedWebActivityCallbackStubProxy = true;
        this.INotificationSideChannelDefault = -100;
        this.ITrustedWebActivityCallback_Parcel = new Runnable() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.2
            AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if ((AppCompatDelegateImpl.this.WakelockPlusApiCodec & 1) != 0) {
                    AppCompatDelegateImpl.this.WakelockPlusApi(0);
                }
                if ((AppCompatDelegateImpl.this.WakelockPlusApiCodec & 4096) != 0) {
                    AppCompatDelegateImpl.this.WakelockPlusApi(108);
                }
                AppCompatDelegateImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
                AppCompatDelegateImpl.this.WakelockPlusApiCodec = 0;
            }
        };
        this.Messages_gKt = context;
        this.WakelockPlusApiCompanion = appCompatCallback;
        this.WakelockPlusApiCompanioncodec2 = obj;
        if (this.INotificationSideChannelDefault == -100 && (obj instanceof Dialog) && (appCompatActivityITrustedWebActivityCallbackDefault = ITrustedWebActivityCallbackDefault()) != null) {
            this.INotificationSideChannelDefault = appCompatActivityITrustedWebActivityCallbackDefault.getDelegate().WakelockPlusApiCompanion();
        }
        if (this.INotificationSideChannelDefault == -100 && (num = (simpleArrayMap = ICustomTabsCallbackStub).get(obj.getClass().getName())) != null) {
            this.INotificationSideChannelDefault = num.intValue();
            simpleArrayMap.remove(obj.getClass().getName());
        }
        if (window != null) {
            ColorUtils(window);
        }
        AppCompatDrawableManager.ColorUtilsCompanion();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void bz_(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.bz_(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.IPostMessageService_Parcel;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.IEngagementSignalsCallback_Parcel) != null) {
            Api33Impl.ColorUtilsCompanion(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.IEngagementSignalsCallback_Parcel = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.WakelockPlusApiCompanioncodec2;
            if ((obj instanceof Activity) && ((Activity) obj).getWindow() != null) {
                onBackInvokedDispatcher = Api33Impl.bA_((Activity) this.WakelockPlusApiCompanioncodec2);
            }
        }
        this.IPostMessageService_Parcel = onBackInvokedDispatcher;
        ICustomTabsServiceStub();
    }

    void ICustomTabsServiceStub() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zIEngagementSignalsCallbackDefault = IEngagementSignalsCallbackDefault();
            if (zIEngagementSignalsCallbackDefault && this.IEngagementSignalsCallback_Parcel == null) {
                this.IEngagementSignalsCallback_Parcel = Api33Impl.bB_(this.IPostMessageService_Parcel, this);
            } else {
                if (zIEngagementSignalsCallbackDefault || (onBackInvokedCallback = this.IEngagementSignalsCallback_Parcel) == null) {
                    return;
                }
                Api33Impl.ColorUtilsCompanion(this.IPostMessageService_Parcel, onBackInvokedCallback);
                this.IEngagementSignalsCallback_Parcel = null;
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public Context Messages_gKt(Context context) {
        this.IEngagementSignalsCallbackStub = true;
        int iColorUtils = ColorUtils(context, ICustomTabsService_Parcel());
        if (FlutterError(context)) {
            IsEnabledMessage(context);
        }
        LocaleListCompat localeListCompatToggleMessageCompanion = ToggleMessageCompanion(context);
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(ColorUtilsCompanion(context, iColorUtils, localeListCompatToggleMessageCompanion, null, false));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof androidx.appcompat.view.ContextThemeWrapper) {
            try {
                ((androidx.appcompat.view.ContextThemeWrapper) context).IsEnabledMessage(ColorUtilsCompanion(context, iColorUtils, localeListCompatToggleMessageCompanion, null, false));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!ICustomTabsServiceDefault) {
            return super.Messages_gKt(context);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = context.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationColorUtilsCompanion = ColorUtilsCompanion(context, iColorUtils, localeListCompatToggleMessageCompanion, !configuration2.equals(configuration3) ? IsEnabledMessageCompanion(configuration2, configuration3) : null, true);
        androidx.appcompat.view.ContextThemeWrapper contextThemeWrapper = new androidx.appcompat.view.ContextThemeWrapper(context, androidx.appcompat.R.style.WakelockPlusApiCompanion);
        contextThemeWrapper.IsEnabledMessage(configurationColorUtilsCompanion);
        try {
            if (context.getTheme() != null) {
                ResourcesCompat.ThemeCompat.ColorUtils(contextThemeWrapper.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.Messages_gKt(contextThemeWrapper);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void ColorUtilsCompanion(Bundle bundle) {
        String strColorUtilsCompanion;
        this.IEngagementSignalsCallbackStub = true;
        ColorUtilsCompanion(false);
        IEngagementSignalsCallbackStub();
        Object obj = this.WakelockPlusApiCompanioncodec2;
        if (obj instanceof Activity) {
            try {
                strColorUtilsCompanion = NavUtils.ColorUtilsCompanion((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strColorUtilsCompanion = null;
            }
            if (strColorUtilsCompanion != null) {
                ActionBar actionBarICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel();
                if (actionBarICustomTabsCallback_Parcel == null) {
                    this.ITrustedWebActivityCallbackDefault = true;
                } else {
                    actionBarICustomTabsCallback_Parcel.IsEnabledMessageCompanion(true);
                }
            }
            IsEnabledMessage(this);
        }
        this.ITrustedWebActivityCallback = new Configuration(this.Messages_gKt.getResources().getConfiguration());
        this.IPostMessageServiceStub = true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void ColorUtils(Bundle bundle) {
        IEngagementSignalsCallbackStubProxy();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public ActionBar Messages_gKt() {
        IPostMessageServiceDefault();
        return this.IsEnabledMessage;
    }

    final Window.Callback ICustomTabsService() {
        return this.CoroutineDebuggingKt.getCallback();
    }

    private void IPostMessageServiceDefault() {
        IEngagementSignalsCallbackStubProxy();
        if (this.ToggleMessage && this.IsEnabledMessage == null) {
            Object obj = this.WakelockPlusApiCompanioncodec2;
            if (obj instanceof Activity) {
                this.IsEnabledMessage = new WindowDecorActionBar((Activity) this.WakelockPlusApiCompanioncodec2, this.ICustomTabsCallback);
            } else if (obj instanceof Dialog) {
                this.IsEnabledMessage = new WindowDecorActionBar((Dialog) this.WakelockPlusApiCompanioncodec2);
            }
            ActionBar actionBar = this.IsEnabledMessage;
            if (actionBar != null) {
                actionBar.IsEnabledMessageCompanion(this.ITrustedWebActivityCallbackDefault);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void ColorUtilsCompanion(Toolbar toolbar) {
        if (this.WakelockPlusApiCompanioncodec2 instanceof Activity) {
            ActionBar actionBarMessages_gKt = Messages_gKt();
            if (actionBarMessages_gKt instanceof WindowDecorActionBar) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.ArtificialStackFrames = null;
            if (actionBarMessages_gKt != null) {
                actionBarMessages_gKt.ToggleMessage();
            }
            this.IsEnabledMessage = null;
            if (toolbar != null) {
                ToolbarActionBar toolbarActionBar = new ToolbarActionBar(toolbar, ICustomTabsCallbackDefault(), this.IEngagementSignalsCallbackDefault);
                this.IsEnabledMessage = toolbarActionBar;
                this.IEngagementSignalsCallbackDefault.FlutterError(toolbarActionBar.IsEnabledMessage);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.IEngagementSignalsCallbackDefault.FlutterError(null);
            }
            WakelockPlusApiCompanionExternalSyntheticLambda1();
        }
    }

    final Context _CREATION() {
        ActionBar actionBarMessages_gKt = Messages_gKt();
        Context contextFlutterError = actionBarMessages_gKt != null ? actionBarMessages_gKt.FlutterError() : null;
        return contextFlutterError == null ? this.Messages_gKt : contextFlutterError;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public MenuInflater ToggleMessageCompanion() {
        if (this.ArtificialStackFrames == null) {
            IPostMessageServiceDefault();
            ActionBar actionBar = this.IsEnabledMessage;
            this.ArtificialStackFrames = new SupportMenuInflater(actionBar != null ? actionBar.FlutterError() : this.Messages_gKt);
        }
        return this.ArtificialStackFrames;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public <T extends View> T FlutterError(int i) {
        IEngagementSignalsCallbackStubProxy();
        return (T) this.CoroutineDebuggingKt.findViewById(i);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void FlutterError(Configuration configuration) {
        ActionBar actionBarMessages_gKt;
        if (this.ToggleMessage && this.read && (actionBarMessages_gKt = Messages_gKt()) != null) {
            actionBarMessages_gKt.FlutterError(configuration);
        }
        AppCompatDrawableManager.IsEnabledMessage().FlutterError(this.Messages_gKt);
        this.ITrustedWebActivityCallback = new Configuration(this.Messages_gKt.getResources().getConfiguration());
        IsEnabledMessageCompanion(false, false);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void WakelockPlusApiCodec() {
        IsEnabledMessageCompanion(true, false);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void WakelockPlusApiCompanioncodec2() {
        ActionBar actionBarMessages_gKt = Messages_gKt();
        if (actionBarMessages_gKt != null) {
            actionBarMessages_gKt.ColorUtils(false);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        ActionBar actionBarMessages_gKt = Messages_gKt();
        if (actionBarMessages_gKt != null) {
            actionBarMessages_gKt.ColorUtils(true);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void FlutterError(View view) {
        IEngagementSignalsCallbackStubProxy();
        ViewGroup viewGroup = (ViewGroup) this._BOUNDARY.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.IEngagementSignalsCallbackDefault.ColorUtils(this.CoroutineDebuggingKt.getCallback());
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void IsEnabledMessageCompanion(int i) {
        IEngagementSignalsCallbackStubProxy();
        ViewGroup viewGroup = (ViewGroup) this._BOUNDARY.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.Messages_gKt).inflate(i, viewGroup);
        this.IEngagementSignalsCallbackDefault.ColorUtils(this.CoroutineDebuggingKt.getCallback());
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void ColorUtils(View view, ViewGroup.LayoutParams layoutParams) {
        IEngagementSignalsCallbackStubProxy();
        ViewGroup viewGroup = (ViewGroup) this._BOUNDARY.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.IEngagementSignalsCallbackDefault.ColorUtils(this.CoroutineDebuggingKt.getCallback());
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void IsEnabledMessage(View view, ViewGroup.LayoutParams layoutParams) {
        IEngagementSignalsCallbackStubProxy();
        ((ViewGroup) this._BOUNDARY.findViewById(R.id.content)).addView(view, layoutParams);
        this.IEngagementSignalsCallbackDefault.ColorUtils(this.CoroutineDebuggingKt.getCallback());
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0045  */
    @Override // androidx.appcompat.app.AppCompatDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ArtificialStackFrames() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.WakelockPlusApiCompanioncodec2
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L9
            ColorUtilsCompanion(r3)
        L9:
            boolean r0 = r3.WakelockPlusApiCompanionExternalSyntheticLambda1
            if (r0 == 0) goto L18
            android.view.Window r0 = r3.CoroutineDebuggingKt
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.ITrustedWebActivityCallback_Parcel
            r0.removeCallbacks(r1)
        L18:
            r0 = 1
            r3.WakelockPlusApi = r0
            int r0 = r3.INotificationSideChannelDefault
            r1 = -100
            if (r0 == r1) goto L45
            java.lang.Object r0 = r3.WakelockPlusApiCompanioncodec2
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L45
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L45
            androidx.collection.SimpleArrayMap<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.AppCompatDelegateImpl.ICustomTabsCallbackStub
            java.lang.Object r1 = r3.WakelockPlusApiCompanioncodec2
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.INotificationSideChannelDefault
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L54
        L45:
            androidx.collection.SimpleArrayMap<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.AppCompatDelegateImpl.ICustomTabsCallbackStub
            java.lang.Object r1 = r3.WakelockPlusApiCompanioncodec2
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L54:
            androidx.appcompat.app.ActionBar r0 = r3.IsEnabledMessage
            if (r0 == 0) goto L5b
            r0.ToggleMessage()
        L5b:
            r3.IEngagementSignalsCallback()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.ArtificialStackFrames():void");
    }

    private void IEngagementSignalsCallback() {
        AutoNightModeManager autoNightModeManager = this.IEngagementSignalsCallbackStubProxy;
        if (autoNightModeManager != null) {
            autoNightModeManager.IsEnabledMessageCompanion();
        }
        AutoNightModeManager autoNightModeManager2 = this.IPostMessageService;
        if (autoNightModeManager2 != null) {
            autoNightModeManager2.IsEnabledMessageCompanion();
        }
    }

    private void IEngagementSignalsCallbackStub() {
        if (this.CoroutineDebuggingKt == null) {
            Object obj = this.WakelockPlusApiCompanioncodec2;
            if (obj instanceof Activity) {
                ColorUtils(((Activity) obj).getWindow());
            }
        }
        if (this.CoroutineDebuggingKt == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private void ColorUtils(Window window) {
        if (this.CoroutineDebuggingKt != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof AppCompatWindowCallback) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        AppCompatWindowCallback appCompatWindowCallback = new AppCompatWindowCallback(callback);
        this.IEngagementSignalsCallbackDefault = appCompatWindowCallback;
        window.setCallback(appCompatWindowCallback);
        TintTypedArray tintTypedArrayIsEnabledMessage = TintTypedArray.IsEnabledMessage(this.Messages_gKt, (AttributeSet) null, ICustomTabsCallbackStubProxy);
        Drawable drawableFlutterError = tintTypedArrayIsEnabledMessage.FlutterError(0);
        if (drawableFlutterError != null) {
            window.setBackgroundDrawable(drawableFlutterError);
        }
        tintTypedArrayIsEnabledMessage.ColorUtilsCompanion.recycle();
        this.CoroutineDebuggingKt = window;
        if (Build.VERSION.SDK_INT < 33 || this.IPostMessageService_Parcel != null) {
            return;
        }
        bz_(null);
    }

    private void IEngagementSignalsCallbackStubProxy() {
        if (this.read) {
            return;
        }
        this._BOUNDARY = IPostMessageService();
        CharSequence charSequenceICustomTabsCallbackDefault = ICustomTabsCallbackDefault();
        if (!TextUtils.isEmpty(charSequenceICustomTabsCallbackDefault)) {
            DecorContentParent decorContentParent = this.IPostMessageServiceStubProxy;
            if (decorContentParent != null) {
                decorContentParent.setWindowTitle(charSequenceICustomTabsCallbackDefault);
            } else if (ICustomTabsCallback_Parcel() != null) {
                ICustomTabsCallback_Parcel().ColorUtilsCompanion(charSequenceICustomTabsCallbackDefault);
            } else {
                TextView textView = this.AudioAttributesImplApi21Parcelizer;
                if (textView != null) {
                    textView.setText(charSequenceICustomTabsCallbackDefault);
                }
            }
        }
        ICustomTabsServiceStubProxy();
        IsEnabledMessageCompanion(this._BOUNDARY);
        this.read = true;
        PanelFeatureState panelFeatureStateColorUtils = ColorUtils(0, false);
        if (this.WakelockPlusApi) {
            return;
        }
        if (panelFeatureStateColorUtils == null || panelFeatureStateColorUtils.ArtificialStackFrames == null) {
            ToggleMessageCompanion(108);
        }
    }

    private ViewGroup IPostMessageService() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.Messages_gKt.obtainStyledAttributes(androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplApi216);
        if (!typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplApi23)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserServiceCallbackImpl, false)) {
            ColorUtils(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplApi23, false)) {
            ColorUtils(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplApi217, false)) {
            ColorUtils(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplBase2, false)) {
            ColorUtils(10);
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplBase, false);
        typedArrayObtainStyledAttributes.recycle();
        IEngagementSignalsCallbackStub();
        this.CoroutineDebuggingKt.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.Messages_gKt);
        if (this.ICustomTabsService) {
            viewGroup = this._CREATION ? (ViewGroup) layoutInflaterFrom.inflate(androidx.appcompat.R.layout.CoroutineDebuggingKt, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(androidx.appcompat.R.layout.ICustomTabsCallbackDefault, (ViewGroup) null);
        } else if (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(androidx.appcompat.R.layout.ToggleMessageCompanion, (ViewGroup) null);
            this.ICustomTabsCallback = false;
            this.ToggleMessage = false;
        } else if (this.ToggleMessage) {
            TypedValue typedValue = new TypedValue();
            this.Messages_gKt.getTheme().resolveAttribute(androidx.appcompat.R.attr.WakelockPlusApiCompanion, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.view.ContextThemeWrapper(this.Messages_gKt, typedValue.resourceId) : this.Messages_gKt).inflate(androidx.appcompat.R.layout._BOUNDARY, (ViewGroup) null);
            DecorContentParent decorContentParent = (DecorContentParent) viewGroup.findViewById(androidx.appcompat.R.id._BOUNDARY);
            this.IPostMessageServiceStubProxy = decorContentParent;
            decorContentParent.setWindowCallback(ICustomTabsService());
            if (this.ICustomTabsCallback) {
                this.IPostMessageServiceStubProxy.FlutterError(109);
            }
            if (this.ITrustedWebActivityCallbackStub) {
                this.IPostMessageServiceStubProxy.FlutterError(2);
            }
            if (this.ITrustedWebActivityService) {
                this.IPostMessageServiceStubProxy.FlutterError(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            StringBuilder sb = new StringBuilder("AppCompat does not support the current theme features: { windowActionBar: ");
            sb.append(this.ToggleMessage);
            sb.append(", windowActionBarOverlay: ");
            sb.append(this.ICustomTabsCallback);
            sb.append(", android:windowIsFloating: ");
            sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            sb.append(", windowActionModeOverlay: ");
            sb.append(this._CREATION);
            sb.append(", windowNoTitle: ");
            sb.append(this.ICustomTabsService);
            sb.append(" }");
            throw new IllegalArgumentException(sb.toString());
        }
        ViewCompat.ColorUtilsCompanion(viewGroup, new OnApplyWindowInsetsListener() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.3
            AnonymousClass3() {
            }

            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                int iWakelockPlusApiCodec = windowInsetsCompat.WakelockPlusApiCodec();
                int iFlutterError = AppCompatDelegateImpl.this.FlutterError(windowInsetsCompat, (Rect) null);
                if (iWakelockPlusApiCodec != iFlutterError) {
                    windowInsetsCompat = windowInsetsCompat.ColorUtilsCompanion(windowInsetsCompat.Messages_gKt(), iFlutterError, windowInsetsCompat.WakelockPlusApi(), windowInsetsCompat.ToggleMessageCompanion());
                }
                return ViewCompat.IsEnabledMessageCompanion(view, windowInsetsCompat);
            }
        });
        if (this.IPostMessageServiceStubProxy == null) {
            this.AudioAttributesImplApi21Parcelizer = (TextView) viewGroup.findViewById(androidx.appcompat.R.id.ITrustedWebActivityService);
        }
        ViewUtils.IsEnabledMessage(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(androidx.appcompat.R.id.FlutterError);
        ViewGroup viewGroup2 = (ViewGroup) this.CoroutineDebuggingKt.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.CoroutineDebuggingKt.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new ContentFrameLayout.OnAttachListener() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.5
            @Override // androidx.appcompat.widget.ContentFrameLayout.OnAttachListener
            public void ColorUtils() {
            }

            AnonymousClass5() {
            }

            @Override // androidx.appcompat.widget.ContentFrameLayout.OnAttachListener
            public void IsEnabledMessage() {
                AppCompatDelegateImpl.this._BOUNDARY();
            }
        });
        return viewGroup;
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$3 */
    class AnonymousClass3 implements OnApplyWindowInsetsListener {
        AnonymousClass3() {
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
            int iWakelockPlusApiCodec = windowInsetsCompat.WakelockPlusApiCodec();
            int iFlutterError = AppCompatDelegateImpl.this.FlutterError(windowInsetsCompat, (Rect) null);
            if (iWakelockPlusApiCodec != iFlutterError) {
                windowInsetsCompat = windowInsetsCompat.ColorUtilsCompanion(windowInsetsCompat.Messages_gKt(), iFlutterError, windowInsetsCompat.WakelockPlusApi(), windowInsetsCompat.ToggleMessageCompanion());
            }
            return ViewCompat.IsEnabledMessageCompanion(view, windowInsetsCompat);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$4 */
    class AnonymousClass4 implements FitWindowsViewGroup.OnFitSystemWindowsListener {
        final /* synthetic */ AppCompatDelegateImpl IsEnabledMessage;

        @Override // androidx.appcompat.widget.FitWindowsViewGroup.OnFitSystemWindowsListener
        public void ColorUtilsCompanion(Rect rect) {
            rect.top = this.IsEnabledMessage.FlutterError((WindowInsetsCompat) null, rect);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$5 */
    class AnonymousClass5 implements ContentFrameLayout.OnAttachListener {
        @Override // androidx.appcompat.widget.ContentFrameLayout.OnAttachListener
        public void ColorUtils() {
        }

        AnonymousClass5() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.OnAttachListener
        public void IsEnabledMessage() {
            AppCompatDelegateImpl.this._BOUNDARY();
        }
    }

    private void ICustomTabsServiceStubProxy() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this._BOUNDARY.findViewById(R.id.content);
        View decorView = this.CoroutineDebuggingKt.getDecorView();
        contentFrameLayout.setDecorPadding(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.Messages_gKt.obtainStyledAttributes(androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplApi216);
        typedArrayObtainStyledAttributes.getValue(androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2, contentFrameLayout.ColorUtilsCompanion());
        typedArrayObtainStyledAttributes.getValue(androidx.appcompat.R.styleable.MediaBrowserCompatMediaItem, contentFrameLayout.WakelockPlusApiCompanion());
        if (typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplBase3)) {
            typedArrayObtainStyledAttributes.getValue(androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplBase3, contentFrameLayout.ColorUtils());
        }
        if (typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplBase4)) {
            typedArrayObtainStyledAttributes.getValue(androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplBase4, contentFrameLayout.FlutterError());
        }
        if (typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplBase5)) {
            typedArrayObtainStyledAttributes.getValue(androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplBase5, contentFrameLayout.IsEnabledMessageCompanion());
        }
        if (typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplBase6)) {
            typedArrayObtainStyledAttributes.getValue(androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplBase6, contentFrameLayout.IsEnabledMessage());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public boolean ColorUtils(int i) {
        int iToggleMessage = ToggleMessage(i);
        if (this.ICustomTabsService && iToggleMessage == 108) {
            return false;
        }
        if (this.ToggleMessage && iToggleMessage == 1) {
            this.ToggleMessage = false;
        }
        if (iToggleMessage == 1) {
            IEngagementSignalsCallback_Parcel();
            this.ICustomTabsService = true;
            return true;
        }
        if (iToggleMessage == 2) {
            IEngagementSignalsCallback_Parcel();
            this.ITrustedWebActivityCallbackStub = true;
            return true;
        }
        if (iToggleMessage == 5) {
            IEngagementSignalsCallback_Parcel();
            this.ITrustedWebActivityService = true;
            return true;
        }
        if (iToggleMessage == 10) {
            IEngagementSignalsCallback_Parcel();
            this._CREATION = true;
            return true;
        }
        if (iToggleMessage == 108) {
            IEngagementSignalsCallback_Parcel();
            this.ToggleMessage = true;
            return true;
        }
        if (iToggleMessage == 109) {
            IEngagementSignalsCallback_Parcel();
            this.ICustomTabsCallback = true;
            return true;
        }
        return this.CoroutineDebuggingKt.requestFeature(iToggleMessage);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final void IsEnabledMessageCompanion(CharSequence charSequence) {
        this.AudioAttributesCompatParcelizer = charSequence;
        DecorContentParent decorContentParent = this.IPostMessageServiceStubProxy;
        if (decorContentParent != null) {
            decorContentParent.setWindowTitle(charSequence);
            return;
        }
        if (ICustomTabsCallback_Parcel() != null) {
            ICustomTabsCallback_Parcel().ColorUtilsCompanion(charSequence);
            return;
        }
        TextView textView = this.AudioAttributesImplApi21Parcelizer;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    final CharSequence ICustomTabsCallbackDefault() {
        Object obj = this.WakelockPlusApiCompanioncodec2;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.AudioAttributesCompatParcelizer;
    }

    void WakelockPlusApiCompanion(int i) {
        if (i == 108) {
            ActionBar actionBarMessages_gKt = Messages_gKt();
            if (actionBarMessages_gKt != null) {
                actionBarMessages_gKt.IsEnabledMessage(false);
                return;
            }
            return;
        }
        if (i == 0) {
            PanelFeatureState panelFeatureStateColorUtils = ColorUtils(i, true);
            if (panelFeatureStateColorUtils.Messages_gKt) {
                FlutterError(panelFeatureStateColorUtils, false);
            }
        }
    }

    void Messages_gKt(int i) {
        ActionBar actionBarMessages_gKt;
        if (i != 108 || (actionBarMessages_gKt = Messages_gKt()) == null) {
            return;
        }
        actionBarMessages_gKt.IsEnabledMessage(true);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
        PanelFeatureState panelFeatureStateFlutterError;
        Window.Callback callbackICustomTabsService = ICustomTabsService();
        if (callbackICustomTabsService == null || this.WakelockPlusApi || (panelFeatureStateFlutterError = FlutterError(menuBuilder.getRootMenu())) == null) {
            return false;
        }
        return callbackICustomTabsService.onMenuItemSelected(panelFeatureStateFlutterError.ColorUtils, menuItem);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    public void onMenuModeChange(MenuBuilder menuBuilder) {
        FlutterError(true);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public ActionMode IsEnabledMessageCompanion(ActionMode.Callback callback) {
        AppCompatCallback appCompatCallback;
        if (callback == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        ActionMode actionMode = this.IsEnabledMessageCompanion;
        if (actionMode != null) {
            actionMode.IsEnabledMessageCompanion();
        }
        ActionModeCallbackWrapperV9 actionModeCallbackWrapperV9 = new ActionModeCallbackWrapperV9(callback);
        ActionBar actionBarMessages_gKt = Messages_gKt();
        if (actionBarMessages_gKt != null) {
            ActionMode actionModeIsEnabledMessage = actionBarMessages_gKt.IsEnabledMessage(actionModeCallbackWrapperV9);
            this.IsEnabledMessageCompanion = actionModeIsEnabledMessage;
            if (actionModeIsEnabledMessage != null && (appCompatCallback = this.WakelockPlusApiCompanion) != null) {
                appCompatCallback.onSupportActionModeStarted(actionModeIsEnabledMessage);
            }
        }
        if (this.IsEnabledMessageCompanion == null) {
            this.IsEnabledMessageCompanion = FlutterError(actionModeCallbackWrapperV9);
        }
        ICustomTabsServiceStub();
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        if (ICustomTabsCallback_Parcel() == null || Messages_gKt().WakelockPlusApiCompanion()) {
            return;
        }
        ToggleMessageCompanion(0);
    }

    ActionMode FlutterError(ActionMode.Callback callback) {
        ActionMode actionModeOnWindowStartingSupportActionMode;
        Context contextThemeWrapper;
        AppCompatCallback appCompatCallback;
        ICustomTabsCallback();
        ActionMode actionMode = this.IsEnabledMessageCompanion;
        if (actionMode != null) {
            actionMode.IsEnabledMessageCompanion();
        }
        if (!(callback instanceof ActionModeCallbackWrapperV9)) {
            callback = new ActionModeCallbackWrapperV9(callback);
        }
        AppCompatCallback appCompatCallback2 = this.WakelockPlusApiCompanion;
        if (appCompatCallback2 == null || this.WakelockPlusApi) {
            actionModeOnWindowStartingSupportActionMode = null;
        } else {
            try {
                actionModeOnWindowStartingSupportActionMode = appCompatCallback2.onWindowStartingSupportActionMode(callback);
            } catch (AbstractMethodError unused) {
                actionModeOnWindowStartingSupportActionMode = null;
            }
        }
        if (actionModeOnWindowStartingSupportActionMode != null) {
            this.IsEnabledMessageCompanion = actionModeOnWindowStartingSupportActionMode;
        } else {
            if (this.ColorUtils == null) {
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.Messages_gKt.getTheme();
                    theme.resolveAttribute(androidx.appcompat.R.attr.WakelockPlusApiCompanion, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.Messages_gKt.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        contextThemeWrapper = new androidx.appcompat.view.ContextThemeWrapper(this.Messages_gKt, 0);
                        contextThemeWrapper.getTheme().setTo(themeNewTheme);
                    } else {
                        contextThemeWrapper = this.Messages_gKt;
                    }
                    this.ColorUtils = new ActionBarContextView(contextThemeWrapper);
                    PopupWindow popupWindow = new PopupWindow(contextThemeWrapper, (AttributeSet) null, androidx.appcompat.R.attr.WakelockPlusApi);
                    this.ColorUtilsCompanion = popupWindow;
                    PopupWindowCompat.ColorUtilsCompanion(popupWindow, 2);
                    this.ColorUtilsCompanion.setContentView(this.ColorUtils);
                    this.ColorUtilsCompanion.setWidth(-1);
                    contextThemeWrapper.getTheme().resolveAttribute(androidx.appcompat.R.attr.IsEnabledMessageCompanion, typedValue, true);
                    this.ColorUtils.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, contextThemeWrapper.getResources().getDisplayMetrics()));
                    this.ColorUtilsCompanion.setHeight(-2);
                    this.ICustomTabsCallbackDefault = new Runnable() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.6
                        AnonymousClass6() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            AppCompatDelegateImpl.this.ColorUtilsCompanion.showAtLocation(AppCompatDelegateImpl.this.ColorUtils, 55, 0, 0);
                            AppCompatDelegateImpl.this.ICustomTabsCallback();
                            if (AppCompatDelegateImpl.this.ICustomTabsCallbackStubProxy()) {
                                AppCompatDelegateImpl.this.ColorUtils.setAlpha(0.0f);
                                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                                appCompatDelegateImpl.ToggleMessageCompanion = ViewCompat.ColorUtilsCompanion(appCompatDelegateImpl.ColorUtils).ColorUtilsCompanion(1.0f);
                                AppCompatDelegateImpl.this.ToggleMessageCompanion.IsEnabledMessageCompanion(new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.6.1
                                    AnonymousClass1() {
                                    }

                                    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                                    public void ColorUtils(View view) {
                                        AppCompatDelegateImpl.this.ColorUtils.setVisibility(0);
                                    }

                                    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                                    public void ColorUtilsCompanion(View view) {
                                        AppCompatDelegateImpl.this.ColorUtils.setAlpha(1.0f);
                                        AppCompatDelegateImpl.this.ToggleMessageCompanion.IsEnabledMessageCompanion(null);
                                        AppCompatDelegateImpl.this.ToggleMessageCompanion = null;
                                    }
                                });
                                return;
                            }
                            AppCompatDelegateImpl.this.ColorUtils.setAlpha(1.0f);
                            AppCompatDelegateImpl.this.ColorUtils.setVisibility(0);
                        }

                        /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$6$1 */
                        class AnonymousClass1 extends ViewPropertyAnimatorListenerAdapter {
                            AnonymousClass1() {
                            }

                            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                            public void ColorUtils(View view) {
                                AppCompatDelegateImpl.this.ColorUtils.setVisibility(0);
                            }

                            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                            public void ColorUtilsCompanion(View view) {
                                AppCompatDelegateImpl.this.ColorUtils.setAlpha(1.0f);
                                AppCompatDelegateImpl.this.ToggleMessageCompanion.IsEnabledMessageCompanion(null);
                                AppCompatDelegateImpl.this.ToggleMessageCompanion = null;
                            }
                        }
                    };
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this._BOUNDARY.findViewById(androidx.appcompat.R.id.ToggleMessage);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(_CREATION()));
                        this.ColorUtils = (ActionBarContextView) viewStubCompat.FlutterError();
                    }
                }
            }
            if (this.ColorUtils != null) {
                ICustomTabsCallback();
                this.ColorUtils.ColorUtils();
                StandaloneActionMode standaloneActionMode = new StandaloneActionMode(this.ColorUtils.getContext(), this.ColorUtils, callback, this.ColorUtilsCompanion == null);
                if (callback.ColorUtilsCompanion(standaloneActionMode, standaloneActionMode.ColorUtilsCompanion())) {
                    standaloneActionMode.ToggleMessageCompanion();
                    this.ColorUtils.FlutterError(standaloneActionMode);
                    this.IsEnabledMessageCompanion = standaloneActionMode;
                    if (ICustomTabsCallbackStubProxy()) {
                        this.ColorUtils.setAlpha(0.0f);
                        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatColorUtilsCompanion = ViewCompat.ColorUtilsCompanion(this.ColorUtils).ColorUtilsCompanion(1.0f);
                        this.ToggleMessageCompanion = viewPropertyAnimatorCompatColorUtilsCompanion;
                        viewPropertyAnimatorCompatColorUtilsCompanion.IsEnabledMessageCompanion(new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.7
                            AnonymousClass7() {
                            }

                            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                            public void ColorUtils(View view) {
                                AppCompatDelegateImpl.this.ColorUtils.setVisibility(0);
                                if (AppCompatDelegateImpl.this.ColorUtils.getParent() instanceof View) {
                                    ViewCompat.ITrustedWebActivityCallbackDefault((View) AppCompatDelegateImpl.this.ColorUtils.getParent());
                                }
                            }

                            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                            public void ColorUtilsCompanion(View view) {
                                AppCompatDelegateImpl.this.ColorUtils.setAlpha(1.0f);
                                AppCompatDelegateImpl.this.ToggleMessageCompanion.IsEnabledMessageCompanion(null);
                                AppCompatDelegateImpl.this.ToggleMessageCompanion = null;
                            }
                        });
                    } else {
                        this.ColorUtils.setAlpha(1.0f);
                        this.ColorUtils.setVisibility(0);
                        if (this.ColorUtils.getParent() instanceof View) {
                            ViewCompat.ITrustedWebActivityCallbackDefault((View) this.ColorUtils.getParent());
                        }
                    }
                    if (this.ColorUtilsCompanion != null) {
                        this.CoroutineDebuggingKt.getDecorView().post(this.ICustomTabsCallbackDefault);
                    }
                } else {
                    this.IsEnabledMessageCompanion = null;
                }
            }
        }
        ActionMode actionMode2 = this.IsEnabledMessageCompanion;
        if (actionMode2 != null && (appCompatCallback = this.WakelockPlusApiCompanion) != null) {
            appCompatCallback.onSupportActionModeStarted(actionMode2);
        }
        ICustomTabsServiceStub();
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$6 */
    class AnonymousClass6 implements Runnable {
        AnonymousClass6() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl.this.ColorUtilsCompanion.showAtLocation(AppCompatDelegateImpl.this.ColorUtils, 55, 0, 0);
            AppCompatDelegateImpl.this.ICustomTabsCallback();
            if (AppCompatDelegateImpl.this.ICustomTabsCallbackStubProxy()) {
                AppCompatDelegateImpl.this.ColorUtils.setAlpha(0.0f);
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                appCompatDelegateImpl.ToggleMessageCompanion = ViewCompat.ColorUtilsCompanion(appCompatDelegateImpl.ColorUtils).ColorUtilsCompanion(1.0f);
                AppCompatDelegateImpl.this.ToggleMessageCompanion.IsEnabledMessageCompanion(new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.6.1
                    AnonymousClass1() {
                    }

                    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                    public void ColorUtils(View view) {
                        AppCompatDelegateImpl.this.ColorUtils.setVisibility(0);
                    }

                    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                    public void ColorUtilsCompanion(View view) {
                        AppCompatDelegateImpl.this.ColorUtils.setAlpha(1.0f);
                        AppCompatDelegateImpl.this.ToggleMessageCompanion.IsEnabledMessageCompanion(null);
                        AppCompatDelegateImpl.this.ToggleMessageCompanion = null;
                    }
                });
                return;
            }
            AppCompatDelegateImpl.this.ColorUtils.setAlpha(1.0f);
            AppCompatDelegateImpl.this.ColorUtils.setVisibility(0);
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$6$1 */
        class AnonymousClass1 extends ViewPropertyAnimatorListenerAdapter {
            AnonymousClass1() {
            }

            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
            public void ColorUtils(View view) {
                AppCompatDelegateImpl.this.ColorUtils.setVisibility(0);
            }

            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
            public void ColorUtilsCompanion(View view) {
                AppCompatDelegateImpl.this.ColorUtils.setAlpha(1.0f);
                AppCompatDelegateImpl.this.ToggleMessageCompanion.IsEnabledMessageCompanion(null);
                AppCompatDelegateImpl.this.ToggleMessageCompanion = null;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$7 */
    class AnonymousClass7 extends ViewPropertyAnimatorListenerAdapter {
        AnonymousClass7() {
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public void ColorUtils(View view) {
            AppCompatDelegateImpl.this.ColorUtils.setVisibility(0);
            if (AppCompatDelegateImpl.this.ColorUtils.getParent() instanceof View) {
                ViewCompat.ITrustedWebActivityCallbackDefault((View) AppCompatDelegateImpl.this.ColorUtils.getParent());
            }
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public void ColorUtilsCompanion(View view) {
            AppCompatDelegateImpl.this.ColorUtils.setAlpha(1.0f);
            AppCompatDelegateImpl.this.ToggleMessageCompanion.IsEnabledMessageCompanion(null);
            AppCompatDelegateImpl.this.ToggleMessageCompanion = null;
        }
    }

    final boolean ICustomTabsCallbackStubProxy() {
        ViewGroup viewGroup;
        return this.read && (viewGroup = this._BOUNDARY) != null && viewGroup.isLaidOut();
    }

    void ICustomTabsCallback() {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.ToggleMessageCompanion;
        if (viewPropertyAnimatorCompat != null) {
            viewPropertyAnimatorCompat.ColorUtilsCompanion();
        }
    }

    boolean IEngagementSignalsCallbackDefault() {
        if (this.IPostMessageService_Parcel == null) {
            return false;
        }
        PanelFeatureState panelFeatureStateColorUtils = ColorUtils(0, false);
        return (panelFeatureStateColorUtils != null && panelFeatureStateColorUtils.Messages_gKt) || this.IsEnabledMessageCompanion != null;
    }

    boolean ICustomTabsServiceDefault() {
        boolean z = this.ITrustedWebActivityService_Parcel;
        this.ITrustedWebActivityService_Parcel = false;
        PanelFeatureState panelFeatureStateColorUtils = ColorUtils(0, false);
        if (panelFeatureStateColorUtils != null && panelFeatureStateColorUtils.Messages_gKt) {
            if (!z) {
                FlutterError(panelFeatureStateColorUtils, true);
            }
            return true;
        }
        ActionMode actionMode = this.IsEnabledMessageCompanion;
        if (actionMode != null) {
            actionMode.IsEnabledMessageCompanion();
            return true;
        }
        ActionBar actionBarMessages_gKt = Messages_gKt();
        return actionBarMessages_gKt != null && actionBarMessages_gKt.ColorUtilsCompanion();
    }

    boolean FlutterError(int i, KeyEvent keyEvent) {
        ActionBar actionBarMessages_gKt = Messages_gKt();
        if (actionBarMessages_gKt != null && actionBarMessages_gKt.IsEnabledMessageCompanion(i, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.ITrustedWebActivityServiceStub;
        if (panelFeatureState != null && FlutterError(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            PanelFeatureState panelFeatureState2 = this.ITrustedWebActivityServiceStub;
            if (panelFeatureState2 != null) {
                panelFeatureState2.WakelockPlusApi = true;
            }
            return true;
        }
        if (this.ITrustedWebActivityServiceStub == null) {
            PanelFeatureState panelFeatureStateColorUtils = ColorUtils(0, true);
            ColorUtilsCompanion(panelFeatureStateColorUtils, keyEvent);
            boolean zFlutterError = FlutterError(panelFeatureStateColorUtils, keyEvent.getKeyCode(), keyEvent, 1);
            panelFeatureStateColorUtils.WakelockPlusApiCompanion = false;
            if (zFlutterError) {
                return true;
            }
        }
        return false;
    }

    boolean FlutterError(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.WakelockPlusApiCompanioncodec2;
        if (((obj instanceof KeyEventDispatcher.Component) || (obj instanceof AppCompatDialog)) && (decorView = this.CoroutineDebuggingKt.getDecorView()) != null && KeyEventDispatcher.ColorUtils(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.IEngagementSignalsCallbackDefault.ColorUtilsCompanion(this.CoroutineDebuggingKt.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? IsEnabledMessage(keyCode, keyEvent) : ColorUtilsCompanion(keyCode, keyEvent);
    }

    boolean ColorUtilsCompanion(int i, KeyEvent keyEvent) {
        if (i != 4) {
            if (i == 82) {
                ColorUtils(0, keyEvent);
                return true;
            }
        } else if (ICustomTabsServiceDefault()) {
            return true;
        }
        return false;
    }

    boolean IsEnabledMessage(int i, KeyEvent keyEvent) {
        if (i == 4) {
            this.ITrustedWebActivityService_Parcel = (keyEvent.getFlags() & 128) != 0;
        } else if (i == 82) {
            IsEnabledMessageCompanion(0, keyEvent);
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View ColorUtilsCompanion(android.view.View r12, java.lang.String r13, android.content.Context r14, android.util.AttributeSet r15) {
        /*
            r11 = this;
            androidx.appcompat.app.AppCompatViewInflater r0 = r11.ICustomTabsServiceStubProxy
            r1 = 0
            if (r0 != 0) goto L42
            android.content.Context r0 = r11.Messages_gKt
            int[] r2 = androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplApi216
            android.content.res.TypedArray r0 = r0.obtainStyledAttributes(r2)
            int r2 = androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplApi26
            java.lang.String r2 = r0.getString(r2)
            r0.recycle()
            if (r2 != 0) goto L20
            androidx.appcompat.app.AppCompatViewInflater r0 = new androidx.appcompat.app.AppCompatViewInflater
            r0.<init>()
            r11.ICustomTabsServiceStubProxy = r0
            goto L42
        L20:
            android.content.Context r0 = r11.Messages_gKt     // Catch: java.lang.Throwable -> L3b
            java.lang.ClassLoader r0 = r0.getClassLoader()     // Catch: java.lang.Throwable -> L3b
            java.lang.Class r0 = r0.loadClass(r2)     // Catch: java.lang.Throwable -> L3b
            java.lang.Class[] r2 = new java.lang.Class[r1]     // Catch: java.lang.Throwable -> L3b
            java.lang.reflect.Constructor r0 = r0.getDeclaredConstructor(r2)     // Catch: java.lang.Throwable -> L3b
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r0 = r0.newInstance(r2)     // Catch: java.lang.Throwable -> L3b
            androidx.appcompat.app.AppCompatViewInflater r0 = (androidx.appcompat.app.AppCompatViewInflater) r0     // Catch: java.lang.Throwable -> L3b
            r11.ICustomTabsServiceStubProxy = r0     // Catch: java.lang.Throwable -> L3b
            goto L42
        L3b:
            androidx.appcompat.app.AppCompatViewInflater r0 = new androidx.appcompat.app.AppCompatViewInflater
            r0.<init>()
            r11.ICustomTabsServiceStubProxy = r0
        L42:
            boolean r8 = androidx.appcompat.app.AppCompatDelegateImpl.ICustomTabsCallback_Parcel
            if (r8 == 0) goto L8c
            androidx.appcompat.app.LayoutIncludeDetector r0 = r11.ITrustedWebActivityServiceDefault
            if (r0 != 0) goto L51
            androidx.appcompat.app.LayoutIncludeDetector r0 = new androidx.appcompat.app.LayoutIncludeDetector
            r0.<init>()
            r11.ITrustedWebActivityServiceDefault = r0
        L51:
            androidx.appcompat.app.LayoutIncludeDetector r0 = r11.ITrustedWebActivityServiceDefault
            boolean r2 = r15 instanceof org.xmlpull.v1.XmlPullParser
            r3 = 1
            if (r2 == 0) goto L79
            r4 = r15
            org.xmlpull.v1.XmlPullParser r4 = (org.xmlpull.v1.XmlPullParser) r4
            int r5 = r4.getDepth()
            if (r5 != r3) goto L79
            java.util.Deque<java.lang.ref.WeakReference<org.xmlpull.v1.XmlPullParser>> r5 = r0.ColorUtilsCompanion
            org.xmlpull.v1.XmlPullParser r5 = androidx.appcompat.app.LayoutIncludeDetector.FlutterError(r5)
            java.util.Deque<java.lang.ref.WeakReference<org.xmlpull.v1.XmlPullParser>> r0 = r0.ColorUtilsCompanion
            java.lang.ref.WeakReference r6 = new java.lang.ref.WeakReference
            r6.<init>(r4)
            r0.push(r6)
            boolean r0 = androidx.appcompat.app.LayoutIncludeDetector.IsEnabledMessageCompanion(r4, r5)
            if (r0 == 0) goto L79
        L77:
            r7 = r3
            goto L8d
        L79:
            if (r2 == 0) goto L85
            r0 = r15
            org.xmlpull.v1.XmlPullParser r0 = (org.xmlpull.v1.XmlPullParser) r0
            int r0 = r0.getDepth()
            if (r0 <= r3) goto L8c
            goto L77
        L85:
            r0 = r12
            android.view.ViewParent r0 = (android.view.ViewParent) r0
            boolean r1 = r11.ColorUtils(r0)
        L8c:
            r7 = r1
        L8d:
            androidx.appcompat.app.AppCompatViewInflater r2 = r11.ICustomTabsServiceStubProxy
            androidx.appcompat.widget.VectorEnabledTintResources.IsEnabledMessage()
            r9 = 1
            r10 = 0
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            android.view.View r12 = r2.createView(r3, r4, r5, r6, r7, r8, r9, r10)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.ColorUtilsCompanion(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    private boolean ColorUtils(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.CoroutineDebuggingKt.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ((View) viewParent).isAttachedToWindow()) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void WakelockPlusApi() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.Messages_gKt);
        if (layoutInflaterFrom.getFactory() == null) {
            LayoutInflaterCompat.ColorUtils(layoutInflaterFrom, this);
        } else {
            layoutInflaterFrom.getFactory2();
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return ColorUtilsCompanion(view, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private AppCompatActivity ITrustedWebActivityCallbackDefault() {
        for (Context baseContext = this.Messages_gKt; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof AppCompatActivity) {
                return (AppCompatActivity) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void IsEnabledMessage(androidx.appcompat.app.AppCompatDelegateImpl.PanelFeatureState r12, android.view.KeyEvent r13) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.IsEnabledMessage(androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState, android.view.KeyEvent):void");
    }

    private boolean ColorUtils(PanelFeatureState panelFeatureState) {
        panelFeatureState.IsEnabledMessageCompanion(_CREATION());
        panelFeatureState.ColorUtilsCompanion = new ListMenuDecorView(panelFeatureState.WakelockPlusApiCompanioncodec2);
        panelFeatureState.ToggleMessageCompanion = 81;
        return true;
    }

    private void FlutterError(boolean z) {
        DecorContentParent decorContentParent = this.IPostMessageServiceStubProxy;
        if (decorContentParent != null && decorContentParent.ColorUtilsCompanion() && (!ViewConfiguration.get(this.Messages_gKt).hasPermanentMenuKey() || this.IPostMessageServiceStubProxy.ColorUtils())) {
            Window.Callback callbackICustomTabsService = ICustomTabsService();
            if (this.IPostMessageServiceStubProxy.WakelockPlusApiCompanion() && z) {
                this.IPostMessageServiceStubProxy.FlutterError();
                if (this.WakelockPlusApi) {
                    return;
                }
                callbackICustomTabsService.onPanelClosed(108, ColorUtils(0, true).ArtificialStackFrames);
                return;
            }
            if (callbackICustomTabsService == null || this.WakelockPlusApi) {
                return;
            }
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 && (this.WakelockPlusApiCodec & 1) != 0) {
                this.CoroutineDebuggingKt.getDecorView().removeCallbacks(this.ITrustedWebActivityCallback_Parcel);
                this.ITrustedWebActivityCallback_Parcel.run();
            }
            PanelFeatureState panelFeatureStateColorUtils = ColorUtils(0, true);
            if (panelFeatureStateColorUtils.ArtificialStackFrames == null || panelFeatureStateColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1 || !callbackICustomTabsService.onPreparePanel(0, panelFeatureStateColorUtils.IsEnabledMessageCompanion, panelFeatureStateColorUtils.ArtificialStackFrames)) {
                return;
            }
            callbackICustomTabsService.onMenuOpened(108, panelFeatureStateColorUtils.ArtificialStackFrames);
            this.IPostMessageServiceStubProxy.ToggleMessage();
            return;
        }
        PanelFeatureState panelFeatureStateColorUtils2 = ColorUtils(0, true);
        panelFeatureStateColorUtils2.WakelockPlusApiCodec = true;
        FlutterError(panelFeatureStateColorUtils2, false);
        IsEnabledMessage(panelFeatureStateColorUtils2, (KeyEvent) null);
    }

    private boolean IsEnabledMessage(PanelFeatureState panelFeatureState) {
        Resources.Theme themeNewTheme;
        Context context = this.Messages_gKt;
        if ((panelFeatureState.ColorUtils == 0 || panelFeatureState.ColorUtils == 108) && this.IPostMessageServiceStubProxy != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(androidx.appcompat.R.attr.WakelockPlusApiCompanion, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(androidx.appcompat.R.attr.ToggleMessage, typedValue, true);
            } else {
                theme.resolveAttribute(androidx.appcompat.R.attr.ToggleMessage, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                androidx.appcompat.view.ContextThemeWrapper contextThemeWrapper = new androidx.appcompat.view.ContextThemeWrapper(context, 0);
                contextThemeWrapper.getTheme().setTo(themeNewTheme);
                context = contextThemeWrapper;
            }
        }
        MenuBuilder menuBuilder = new MenuBuilder(context);
        menuBuilder.setCallback(this);
        panelFeatureState.IsEnabledMessage(menuBuilder);
        return true;
    }

    private boolean FlutterError(PanelFeatureState panelFeatureState) {
        if (panelFeatureState.IsEnabledMessageCompanion != null) {
            panelFeatureState._BOUNDARY = panelFeatureState.IsEnabledMessageCompanion;
            return true;
        }
        if (panelFeatureState.ArtificialStackFrames == null) {
            return false;
        }
        if (this.ITrustedWebActivityServiceStubProxy == null) {
            this.ITrustedWebActivityServiceStubProxy = new PanelMenuPresenterCallback();
        }
        panelFeatureState._BOUNDARY = (View) panelFeatureState.ColorUtilsCompanion(this.ITrustedWebActivityServiceStubProxy);
        return panelFeatureState._BOUNDARY != null;
    }

    private boolean ColorUtilsCompanion(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        DecorContentParent decorContentParent;
        DecorContentParent decorContentParent2;
        DecorContentParent decorContentParent3;
        if (this.WakelockPlusApi) {
            return false;
        }
        if (panelFeatureState.WakelockPlusApiCompanion) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.ITrustedWebActivityServiceStub;
        if (panelFeatureState2 != null && panelFeatureState2 != panelFeatureState) {
            FlutterError(panelFeatureState2, false);
        }
        Window.Callback callbackICustomTabsService = ICustomTabsService();
        if (callbackICustomTabsService != null) {
            panelFeatureState.IsEnabledMessageCompanion = callbackICustomTabsService.onCreatePanelView(panelFeatureState.ColorUtils);
        }
        boolean z = panelFeatureState.ColorUtils == 0 || panelFeatureState.ColorUtils == 108;
        if (z && (decorContentParent3 = this.IPostMessageServiceStubProxy) != null) {
            decorContentParent3.setMenuPrepared();
        }
        if (panelFeatureState.IsEnabledMessageCompanion == null && (!z || !(ICustomTabsCallback_Parcel() instanceof ToolbarActionBar))) {
            if (panelFeatureState.ArtificialStackFrames == null || panelFeatureState.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                if (panelFeatureState.ArtificialStackFrames == null && (!IsEnabledMessage(panelFeatureState) || panelFeatureState.ArtificialStackFrames == null)) {
                    return false;
                }
                if (z && this.IPostMessageServiceStubProxy != null) {
                    if (this.ICustomTabsServiceStub == null) {
                        this.ICustomTabsServiceStub = new ActionMenuPresenterCallback();
                    }
                    this.IPostMessageServiceStubProxy.setMenu(panelFeatureState.ArtificialStackFrames, this.ICustomTabsServiceStub);
                }
                panelFeatureState.ArtificialStackFrames.stopDispatchingItemsChanged();
                if (!callbackICustomTabsService.onCreatePanelMenu(panelFeatureState.ColorUtils, panelFeatureState.ArtificialStackFrames)) {
                    panelFeatureState.IsEnabledMessage(null);
                    if (z && (decorContentParent = this.IPostMessageServiceStubProxy) != null) {
                        decorContentParent.setMenu(null, this.ICustomTabsServiceStub);
                    }
                    return false;
                }
                panelFeatureState.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
            }
            panelFeatureState.ArtificialStackFrames.stopDispatchingItemsChanged();
            if (panelFeatureState.IsEnabledMessage != null) {
                panelFeatureState.ArtificialStackFrames.restoreActionViewStates(panelFeatureState.IsEnabledMessage);
                panelFeatureState.IsEnabledMessage = null;
            }
            if (!callbackICustomTabsService.onPreparePanel(0, panelFeatureState.IsEnabledMessageCompanion, panelFeatureState.ArtificialStackFrames)) {
                if (z && (decorContentParent2 = this.IPostMessageServiceStubProxy) != null) {
                    decorContentParent2.setMenu(null, this.ICustomTabsServiceStub);
                }
                panelFeatureState.ArtificialStackFrames.startDispatchingItemsChanged();
                return false;
            }
            panelFeatureState.WakelockPlusApiCompanionExternalSyntheticLambda0 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            panelFeatureState.ArtificialStackFrames.setQwertyMode(panelFeatureState.WakelockPlusApiCompanionExternalSyntheticLambda0);
            panelFeatureState.ArtificialStackFrames.startDispatchingItemsChanged();
        }
        panelFeatureState.WakelockPlusApiCompanion = true;
        panelFeatureState.WakelockPlusApi = false;
        this.ITrustedWebActivityServiceStub = panelFeatureState;
        return true;
    }

    void IsEnabledMessage(MenuBuilder menuBuilder) {
        if (this.IPostMessageServiceDefault) {
            return;
        }
        this.IPostMessageServiceDefault = true;
        this.IPostMessageServiceStubProxy.IsEnabledMessage();
        Window.Callback callbackICustomTabsService = ICustomTabsService();
        if (callbackICustomTabsService != null && !this.WakelockPlusApi) {
            callbackICustomTabsService.onPanelClosed(108, menuBuilder);
        }
        this.IPostMessageServiceDefault = false;
    }

    void IsEnabledMessage(int i) {
        FlutterError(ColorUtils(i, true), true);
    }

    void FlutterError(PanelFeatureState panelFeatureState, boolean z) {
        DecorContentParent decorContentParent;
        if (z && panelFeatureState.ColorUtils == 0 && (decorContentParent = this.IPostMessageServiceStubProxy) != null && decorContentParent.WakelockPlusApiCompanion()) {
            IsEnabledMessage(panelFeatureState.ArtificialStackFrames);
            return;
        }
        WindowManager windowManager = (WindowManager) this.Messages_gKt.getSystemService("window");
        if (windowManager != null && panelFeatureState.Messages_gKt && panelFeatureState.ColorUtilsCompanion != null) {
            windowManager.removeView(panelFeatureState.ColorUtilsCompanion);
            if (z) {
                ColorUtils(panelFeatureState.ColorUtils, panelFeatureState, null);
            }
        }
        panelFeatureState.WakelockPlusApiCompanion = false;
        panelFeatureState.WakelockPlusApi = false;
        panelFeatureState.Messages_gKt = false;
        panelFeatureState._BOUNDARY = null;
        panelFeatureState.WakelockPlusApiCodec = true;
        if (this.ITrustedWebActivityServiceStub == panelFeatureState) {
            this.ITrustedWebActivityServiceStub = null;
        }
        if (panelFeatureState.ColorUtils == 0) {
            ICustomTabsServiceStub();
        }
    }

    private boolean IsEnabledMessageCompanion(int i, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        PanelFeatureState panelFeatureStateColorUtils = ColorUtils(i, true);
        if (panelFeatureStateColorUtils.Messages_gKt) {
            return false;
        }
        return ColorUtilsCompanion(panelFeatureStateColorUtils, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean ColorUtils(int r4, android.view.KeyEvent r5) {
        /*
            r3 = this;
            androidx.appcompat.view.ActionMode r0 = r3.IsEnabledMessageCompanion
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            r0 = 1
            androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState r2 = r3.ColorUtils(r4, r0)
            if (r4 != 0) goto L43
            androidx.appcompat.widget.DecorContentParent r4 = r3.IPostMessageServiceStubProxy
            if (r4 == 0) goto L43
            boolean r4 = r4.ColorUtilsCompanion()
            if (r4 == 0) goto L43
            android.content.Context r4 = r3.Messages_gKt
            android.view.ViewConfiguration r4 = android.view.ViewConfiguration.get(r4)
            boolean r4 = r4.hasPermanentMenuKey()
            if (r4 != 0) goto L43
            androidx.appcompat.widget.DecorContentParent r4 = r3.IPostMessageServiceStubProxy
            boolean r4 = r4.WakelockPlusApiCompanion()
            if (r4 != 0) goto L3c
            boolean r4 = r3.WakelockPlusApi
            if (r4 != 0) goto L5f
            boolean r4 = r3.ColorUtilsCompanion(r2, r5)
            if (r4 == 0) goto L5f
            androidx.appcompat.widget.DecorContentParent r4 = r3.IPostMessageServiceStubProxy
            boolean r0 = r4.ToggleMessage()
            goto L67
        L3c:
            androidx.appcompat.widget.DecorContentParent r4 = r3.IPostMessageServiceStubProxy
            boolean r0 = r4.FlutterError()
            goto L67
        L43:
            boolean r4 = r2.Messages_gKt
            if (r4 != 0) goto L61
            boolean r4 = r2.WakelockPlusApi
            if (r4 != 0) goto L61
            boolean r4 = r2.WakelockPlusApiCompanion
            if (r4 == 0) goto L5f
            boolean r4 = r2.WakelockPlusApiCompanionExternalSyntheticLambda1
            if (r4 == 0) goto L5b
            r2.WakelockPlusApiCompanion = r1
            boolean r4 = r3.ColorUtilsCompanion(r2, r5)
            if (r4 == 0) goto L5f
        L5b:
            r3.IsEnabledMessage(r2, r5)
            goto L67
        L5f:
            r0 = r1
            goto L67
        L61:
            boolean r4 = r2.Messages_gKt
            r3.FlutterError(r2, r0)
            r0 = r4
        L67:
            if (r0 == 0) goto L7c
            android.content.Context r4 = r3.Messages_gKt
            android.content.Context r4 = r4.getApplicationContext()
            java.lang.String r5 = "audio"
            java.lang.Object r4 = r4.getSystemService(r5)
            android.media.AudioManager r4 = (android.media.AudioManager) r4
            if (r4 == 0) goto L7c
            r4.playSoundEffect(r1)
        L7c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.ColorUtils(int, android.view.KeyEvent):boolean");
    }

    void ColorUtils(int i, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.INotificationSideChannel;
                if (i < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.ArtificialStackFrames;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.Messages_gKt) && !this.WakelockPlusApi) {
            this.IEngagementSignalsCallbackDefault.FlutterError(this.CoroutineDebuggingKt.getCallback(), i, menu);
        }
    }

    PanelFeatureState FlutterError(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.INotificationSideChannel;
        int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
        for (int i = 0; i < length; i++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i];
            if (panelFeatureState != null && panelFeatureState.ArtificialStackFrames == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    protected PanelFeatureState ColorUtils(int i, boolean z) {
        PanelFeatureState[] panelFeatureStateArr = this.INotificationSideChannel;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.INotificationSideChannel = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i];
        if (panelFeatureState != null) {
            return panelFeatureState;
        }
        PanelFeatureState panelFeatureState2 = new PanelFeatureState(i);
        panelFeatureStateArr[i] = panelFeatureState2;
        return panelFeatureState2;
    }

    private boolean FlutterError(PanelFeatureState panelFeatureState, int i, KeyEvent keyEvent, int i2) {
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.WakelockPlusApiCompanion || ColorUtilsCompanion(panelFeatureState, keyEvent)) && panelFeatureState.ArtificialStackFrames != null) {
            zPerformShortcut = panelFeatureState.ArtificialStackFrames.performShortcut(i, keyEvent, i2);
        }
        if (zPerformShortcut && (i2 & 1) == 0 && this.IPostMessageServiceStubProxy == null) {
            FlutterError(panelFeatureState, true);
        }
        return zPerformShortcut;
    }

    private void ToggleMessageCompanion(int i) {
        this.WakelockPlusApiCodec = (1 << i) | this.WakelockPlusApiCodec;
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            return;
        }
        ViewCompat.ColorUtils(this.CoroutineDebuggingKt.getDecorView(), this.ITrustedWebActivityCallback_Parcel);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
    }

    void WakelockPlusApi(int i) {
        PanelFeatureState panelFeatureStateColorUtils;
        PanelFeatureState panelFeatureStateColorUtils2 = ColorUtils(i, true);
        if (panelFeatureStateColorUtils2.ArtificialStackFrames != null) {
            Bundle bundle = new Bundle();
            panelFeatureStateColorUtils2.ArtificialStackFrames.saveActionViewStates(bundle);
            if (bundle.size() > 0) {
                panelFeatureStateColorUtils2.IsEnabledMessage = bundle;
            }
            panelFeatureStateColorUtils2.ArtificialStackFrames.stopDispatchingItemsChanged();
            panelFeatureStateColorUtils2.ArtificialStackFrames.clear();
        }
        panelFeatureStateColorUtils2.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
        panelFeatureStateColorUtils2.WakelockPlusApiCodec = true;
        if ((i != 108 && i != 0) || this.IPostMessageServiceStubProxy == null || (panelFeatureStateColorUtils = ColorUtils(0, false)) == null) {
            return;
        }
        panelFeatureStateColorUtils.WakelockPlusApiCompanion = false;
        ColorUtilsCompanion(panelFeatureStateColorUtils, (KeyEvent) null);
    }

    final int FlutterError(WindowInsetsCompat windowInsetsCompat, Rect rect) {
        int iWakelockPlusApiCodec;
        boolean z;
        boolean z2;
        if (windowInsetsCompat != null) {
            iWakelockPlusApiCodec = windowInsetsCompat.WakelockPlusApiCodec();
        } else {
            iWakelockPlusApiCodec = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.ColorUtils;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.ColorUtils.getLayoutParams();
            if (this.ColorUtils.isShown()) {
                if (this.RemoteActionCompatParcelizer == null) {
                    this.RemoteActionCompatParcelizer = new Rect();
                    this.INotificationSideChannelStubProxy = new Rect();
                }
                Rect rect2 = this.RemoteActionCompatParcelizer;
                Rect rect3 = this.INotificationSideChannelStubProxy;
                if (windowInsetsCompat == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(windowInsetsCompat.Messages_gKt(), windowInsetsCompat.WakelockPlusApiCodec(), windowInsetsCompat.WakelockPlusApi(), windowInsetsCompat.ToggleMessageCompanion());
                }
                ViewUtils.ColorUtils(this._BOUNDARY, rect2, rect3);
                int i = rect2.top;
                int i2 = rect2.left;
                int i3 = rect2.right;
                WindowInsetsCompat windowInsetsCompatICustomTabsCallbackStubProxy = ViewCompat.ICustomTabsCallbackStubProxy(this._BOUNDARY);
                int iMessages_gKt = windowInsetsCompatICustomTabsCallbackStubProxy == null ? 0 : windowInsetsCompatICustomTabsCallbackStubProxy.Messages_gKt();
                int iWakelockPlusApi = windowInsetsCompatICustomTabsCallbackStubProxy == null ? 0 : windowInsetsCompatICustomTabsCallbackStubProxy.WakelockPlusApi();
                if (marginLayoutParams.topMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i;
                    marginLayoutParams.leftMargin = i2;
                    marginLayoutParams.rightMargin = i3;
                    z2 = true;
                }
                if (i <= 0 || this.INotificationSideChannelStub != null) {
                    View view = this.INotificationSideChannelStub;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        if (marginLayoutParams2.height != marginLayoutParams.topMargin || marginLayoutParams2.leftMargin != iMessages_gKt || marginLayoutParams2.rightMargin != iWakelockPlusApi) {
                            marginLayoutParams2.height = marginLayoutParams.topMargin;
                            marginLayoutParams2.leftMargin = iMessages_gKt;
                            marginLayoutParams2.rightMargin = iWakelockPlusApi;
                            this.INotificationSideChannelStub.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.Messages_gKt);
                    this.INotificationSideChannelStub = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iMessages_gKt;
                    layoutParams.rightMargin = iWakelockPlusApi;
                    this._BOUNDARY.addView(this.INotificationSideChannelStub, -1, layoutParams);
                }
                View view3 = this.INotificationSideChannelStub;
                z = view3 != null;
                if (z && view3.getVisibility() != 0) {
                    IsEnabledMessage(this.INotificationSideChannelStub);
                }
                if (!this._CREATION && z) {
                    iWakelockPlusApiCodec = 0;
                }
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z2 = true;
                z = false;
            } else {
                z2 = false;
                z = false;
            }
            if (z2) {
                this.ColorUtils.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.INotificationSideChannelStub;
        if (view4 != null) {
            view4.setVisibility(z ? 0 : 8);
        }
        return iWakelockPlusApiCodec;
    }

    private void IsEnabledMessage(View view) {
        int color;
        if ((ViewCompat.ICustomTabsServiceDefault(view) & 8192) != 0) {
            color = ContextCompat.getColor(this.Messages_gKt, androidx.appcompat.R.color.ColorUtils);
        } else {
            color = ContextCompat.getColor(this.Messages_gKt, androidx.appcompat.R.color.ColorUtilsCompanion);
        }
        view.setBackgroundColor(color);
    }

    private void IEngagementSignalsCallback_Parcel() {
        if (this.read) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    void _BOUNDARY() {
        DecorContentParent decorContentParent = this.IPostMessageServiceStubProxy;
        if (decorContentParent != null) {
            decorContentParent.IsEnabledMessage();
        }
        if (this.ColorUtilsCompanion != null) {
            this.CoroutineDebuggingKt.getDecorView().removeCallbacks(this.ICustomTabsCallbackDefault);
            if (this.ColorUtilsCompanion.isShowing()) {
                try {
                    this.ColorUtilsCompanion.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.ColorUtilsCompanion = null;
        }
        ICustomTabsCallback();
        PanelFeatureState panelFeatureStateColorUtils = ColorUtils(0, false);
        if (panelFeatureStateColorUtils == null || panelFeatureStateColorUtils.ArtificialStackFrames == null) {
            return;
        }
        panelFeatureStateColorUtils.ArtificialStackFrames.close();
    }

    public boolean CoroutineDebuggingKt() {
        return ColorUtilsCompanion(true);
    }

    private boolean ColorUtilsCompanion(boolean z) {
        return IsEnabledMessageCompanion(z, true);
    }

    private boolean IsEnabledMessageCompanion(boolean z, boolean z2) {
        if (this.WakelockPlusApi) {
            return false;
        }
        int iICustomTabsService_Parcel = ICustomTabsService_Parcel();
        int iColorUtils = ColorUtils(this.Messages_gKt, iICustomTabsService_Parcel);
        LocaleListCompat localeListCompatToggleMessageCompanion = Build.VERSION.SDK_INT < 33 ? ToggleMessageCompanion(this.Messages_gKt) : null;
        if (!z2 && localeListCompatToggleMessageCompanion != null) {
            localeListCompatToggleMessageCompanion = IsEnabledMessageCompanion(this.Messages_gKt.getResources().getConfiguration());
        }
        boolean zColorUtilsCompanion = ColorUtilsCompanion(iColorUtils, localeListCompatToggleMessageCompanion, z);
        if (iICustomTabsService_Parcel == 0) {
            ArtificialStackFrames(this.Messages_gKt).FlutterError();
        } else {
            AutoNightModeManager autoNightModeManager = this.IEngagementSignalsCallbackStubProxy;
            if (autoNightModeManager != null) {
                autoNightModeManager.IsEnabledMessageCompanion();
            }
        }
        if (iICustomTabsService_Parcel == 3) {
            WakelockPlusApiCompanion(this.Messages_gKt).FlutterError();
        } else {
            AutoNightModeManager autoNightModeManager2 = this.IPostMessageService;
            if (autoNightModeManager2 != null) {
                autoNightModeManager2.IsEnabledMessageCompanion();
            }
        }
        return zColorUtilsCompanion;
    }

    LocaleListCompat ToggleMessageCompanion(Context context) {
        LocaleListCompat localeListCompatIsEnabledMessageCompanion;
        LocaleListCompat localeListCompatFlutterError;
        if (Build.VERSION.SDK_INT >= 33 || (localeListCompatIsEnabledMessageCompanion = IsEnabledMessageCompanion()) == null) {
            return null;
        }
        LocaleListCompat localeListCompatIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(context.getApplicationContext().getResources().getConfiguration());
        if (Build.VERSION.SDK_INT >= 24) {
            localeListCompatFlutterError = LocaleOverlayHelper.IsEnabledMessage(localeListCompatIsEnabledMessageCompanion, localeListCompatIsEnabledMessageCompanion2);
        } else if (localeListCompatIsEnabledMessageCompanion.FlutterError()) {
            localeListCompatFlutterError = LocaleListCompat.IsEnabledMessage();
        } else {
            localeListCompatFlutterError = LocaleListCompat.FlutterError(Api21Impl.ColorUtils(localeListCompatIsEnabledMessageCompanion.IsEnabledMessage(0)));
        }
        return localeListCompatFlutterError.FlutterError() ? localeListCompatIsEnabledMessageCompanion2 : localeListCompatFlutterError;
    }

    int ColorUtils(Context context, int i) {
        if (i == -100) {
            return -1;
        }
        if (i != -1) {
            if (i == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return ArtificialStackFrames(context).IsEnabledMessage();
            }
            if (i != 1 && i != 2) {
                if (i == 3) {
                    return WakelockPlusApiCompanion(context).IsEnabledMessage();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i;
    }

    private int ICustomTabsService_Parcel() {
        int i = this.INotificationSideChannelDefault;
        return i == -100 ? ColorUtils() : i;
    }

    void ColorUtils(Configuration configuration, LocaleListCompat localeListCompat) {
        if (Build.VERSION.SDK_INT >= 24) {
            Api24Impl.FlutterError(configuration, localeListCompat);
        } else {
            configuration.setLocale(localeListCompat.IsEnabledMessage(0));
            configuration.setLayoutDirection(localeListCompat.IsEnabledMessage(0));
        }
    }

    LocaleListCompat IsEnabledMessageCompanion(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return Api24Impl.ColorUtils(configuration);
        }
        return LocaleListCompat.FlutterError(Api21Impl.ColorUtils(configuration.locale));
    }

    void IsEnabledMessageCompanion(LocaleListCompat localeListCompat) {
        if (Build.VERSION.SDK_INT >= 24) {
            Api24Impl.IsEnabledMessage(localeListCompat);
        } else {
            Locale.setDefault(localeListCompat.IsEnabledMessage(0));
        }
    }

    private Configuration ColorUtilsCompanion(Context context, int i, LocaleListCompat localeListCompat, Configuration configuration, boolean z) {
        int i2;
        if (i == 1) {
            i2 = 16;
        } else if (i != 2) {
            i2 = z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i2 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (localeListCompat != null) {
            ColorUtils(configuration2, localeListCompat);
        }
        return configuration2;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean ColorUtilsCompanion(int r10, androidx.core.os.LocaleListCompat r11, boolean r12) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.ColorUtilsCompanion(int, androidx.core.os.LocaleListCompat, boolean):boolean");
    }

    private void ColorUtilsCompanion(int i, LocaleListCompat localeListCompat, boolean z, Configuration configuration) {
        Resources resources = this.Messages_gKt.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i | (resources.getConfiguration().uiMode & (-49));
        if (localeListCompat != null) {
            ColorUtils(configuration2, localeListCompat);
        }
        resources.updateConfiguration(configuration2, null);
        if (Build.VERSION.SDK_INT < 26) {
            ResourcesFlusher.ColorUtilsCompanion(resources);
        }
        int i2 = this.INotificationSideChannel_Parcel;
        if (i2 != 0) {
            this.Messages_gKt.setTheme(i2);
            this.Messages_gKt.getTheme().applyStyle(this.INotificationSideChannel_Parcel, true);
        }
        if (z && (this.WakelockPlusApiCompanioncodec2 instanceof Activity)) {
            ColorUtilsCompanion(configuration2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void ColorUtilsCompanion(Configuration configuration) {
        Activity activity = (Activity) this.WakelockPlusApiCompanioncodec2;
        if (activity instanceof LifecycleOwner) {
            if (((LifecycleOwner) activity).getLifecycle().getState().isAtLeast(Lifecycle.State.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.IPostMessageServiceStub || this.WakelockPlusApi) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    private AutoNightModeManager ArtificialStackFrames(Context context) {
        if (this.IEngagementSignalsCallbackStubProxy == null) {
            this.IEngagementSignalsCallbackStubProxy = new AutoTimeNightModeManager(TwilightManager.ColorUtils(context));
        }
        return this.IEngagementSignalsCallbackStubProxy;
    }

    private AutoNightModeManager WakelockPlusApiCompanion(Context context) {
        if (this.IPostMessageService == null) {
            this.IPostMessageService = new AutoBatteryNightModeManager(context);
        }
        return this.IPostMessageService;
    }

    private int WakelockPlusApi(Context context) {
        if (!this.ICustomTabsService_Parcel && (this.WakelockPlusApiCompanioncodec2 instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.WakelockPlusApiCompanioncodec2.getClass()), Build.VERSION.SDK_INT >= 29 ? 269221888 : Build.VERSION.SDK_INT >= 24 ? 786432 : 0);
                if (activityInfo != null) {
                    this.IEngagementSignalsCallback = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                this.IEngagementSignalsCallback = 0;
            }
        }
        this.ICustomTabsService_Parcel = true;
        return this.IEngagementSignalsCallback;
    }

    class ActionModeCallbackWrapperV9 implements ActionMode.Callback {
        private ActionMode.Callback IsEnabledMessage;

        public ActionModeCallbackWrapperV9(ActionMode.Callback callback) {
            this.IsEnabledMessage = callback;
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public boolean ColorUtilsCompanion(ActionMode actionMode, Menu menu) {
            return this.IsEnabledMessage.ColorUtilsCompanion(actionMode, menu);
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public boolean FlutterError(ActionMode actionMode, Menu menu) {
            ViewCompat.ITrustedWebActivityCallbackDefault(AppCompatDelegateImpl.this._BOUNDARY);
            return this.IsEnabledMessage.FlutterError(actionMode, menu);
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public boolean IsEnabledMessageCompanion(ActionMode actionMode, MenuItem menuItem) {
            return this.IsEnabledMessage.IsEnabledMessageCompanion(actionMode, menuItem);
        }

        @Override // androidx.appcompat.view.ActionMode.Callback
        public void ColorUtilsCompanion(ActionMode actionMode) {
            this.IsEnabledMessage.ColorUtilsCompanion(actionMode);
            if (AppCompatDelegateImpl.this.ColorUtilsCompanion != null) {
                AppCompatDelegateImpl.this.CoroutineDebuggingKt.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.ICustomTabsCallbackDefault);
            }
            if (AppCompatDelegateImpl.this.ColorUtils != null) {
                AppCompatDelegateImpl.this.ICustomTabsCallback();
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                appCompatDelegateImpl.ToggleMessageCompanion = ViewCompat.ColorUtilsCompanion(appCompatDelegateImpl.ColorUtils).ColorUtilsCompanion(0.0f);
                AppCompatDelegateImpl.this.ToggleMessageCompanion.IsEnabledMessageCompanion(new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.ActionModeCallbackWrapperV9.1
                    AnonymousClass1() {
                    }

                    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
                    public void ColorUtilsCompanion(View view) {
                        AppCompatDelegateImpl.this.ColorUtils.setVisibility(8);
                        if (AppCompatDelegateImpl.this.ColorUtilsCompanion != null) {
                            AppCompatDelegateImpl.this.ColorUtilsCompanion.dismiss();
                        } else if (AppCompatDelegateImpl.this.ColorUtils.getParent() instanceof View) {
                            ViewCompat.ITrustedWebActivityCallbackDefault((View) AppCompatDelegateImpl.this.ColorUtils.getParent());
                        }
                        AppCompatDelegateImpl.this.ColorUtils.ColorUtils();
                        AppCompatDelegateImpl.this.ToggleMessageCompanion.IsEnabledMessageCompanion(null);
                        AppCompatDelegateImpl.this.ToggleMessageCompanion = null;
                        ViewCompat.ITrustedWebActivityCallbackDefault(AppCompatDelegateImpl.this._BOUNDARY);
                    }
                });
            }
            if (AppCompatDelegateImpl.this.WakelockPlusApiCompanion != null) {
                AppCompatDelegateImpl.this.WakelockPlusApiCompanion.onSupportActionModeFinished(AppCompatDelegateImpl.this.IsEnabledMessageCompanion);
            }
            AppCompatDelegateImpl.this.IsEnabledMessageCompanion = null;
            ViewCompat.ITrustedWebActivityCallbackDefault(AppCompatDelegateImpl.this._BOUNDARY);
            AppCompatDelegateImpl.this.ICustomTabsServiceStub();
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$ActionModeCallbackWrapperV9$1 */
        class AnonymousClass1 extends ViewPropertyAnimatorListenerAdapter {
            AnonymousClass1() {
            }

            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
            public void ColorUtilsCompanion(View view) {
                AppCompatDelegateImpl.this.ColorUtils.setVisibility(8);
                if (AppCompatDelegateImpl.this.ColorUtilsCompanion != null) {
                    AppCompatDelegateImpl.this.ColorUtilsCompanion.dismiss();
                } else if (AppCompatDelegateImpl.this.ColorUtils.getParent() instanceof View) {
                    ViewCompat.ITrustedWebActivityCallbackDefault((View) AppCompatDelegateImpl.this.ColorUtils.getParent());
                }
                AppCompatDelegateImpl.this.ColorUtils.ColorUtils();
                AppCompatDelegateImpl.this.ToggleMessageCompanion.IsEnabledMessageCompanion(null);
                AppCompatDelegateImpl.this.ToggleMessageCompanion = null;
                ViewCompat.ITrustedWebActivityCallbackDefault(AppCompatDelegateImpl.this._BOUNDARY);
            }
        }
    }

    final class PanelMenuPresenterCallback implements MenuPresenter.Callback {
        PanelMenuPresenterCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public final void IsEnabledMessage(MenuBuilder menuBuilder, boolean z) {
            MenuBuilder rootMenu = menuBuilder.getRootMenu();
            boolean z2 = rootMenu != menuBuilder;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z2) {
                menuBuilder = rootMenu;
            }
            PanelFeatureState panelFeatureStateFlutterError = appCompatDelegateImpl.FlutterError(menuBuilder);
            if (panelFeatureStateFlutterError != null) {
                if (z2) {
                    AppCompatDelegateImpl.this.ColorUtils(panelFeatureStateFlutterError.ColorUtils, panelFeatureStateFlutterError, rootMenu);
                    AppCompatDelegateImpl.this.FlutterError(panelFeatureStateFlutterError, true);
                } else {
                    AppCompatDelegateImpl.this.FlutterError(panelFeatureStateFlutterError, z);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public final boolean IsEnabledMessage(MenuBuilder menuBuilder) {
            Window.Callback callbackICustomTabsService;
            if (menuBuilder != menuBuilder.getRootMenu() || !AppCompatDelegateImpl.this.ToggleMessage || (callbackICustomTabsService = AppCompatDelegateImpl.this.ICustomTabsService()) == null || AppCompatDelegateImpl.this.WakelockPlusApi) {
                return true;
            }
            callbackICustomTabsService.onMenuOpened(108, menuBuilder);
            return true;
        }
    }

    final class ActionMenuPresenterCallback implements MenuPresenter.Callback {
        ActionMenuPresenterCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public final boolean IsEnabledMessage(MenuBuilder menuBuilder) {
            Window.Callback callbackICustomTabsService = AppCompatDelegateImpl.this.ICustomTabsService();
            if (callbackICustomTabsService == null) {
                return true;
            }
            callbackICustomTabsService.onMenuOpened(108, menuBuilder);
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public final void IsEnabledMessage(MenuBuilder menuBuilder, boolean z) {
            AppCompatDelegateImpl.this.IsEnabledMessage(menuBuilder);
        }
    }

    protected static final class PanelFeatureState {
        MenuBuilder ArtificialStackFrames;
        int ColorUtils;
        ViewGroup ColorUtilsCompanion;
        int CoroutineDebuggingKt;
        int FlutterError;
        int ICustomTabsCallback;
        Bundle IsEnabledMessage;
        View IsEnabledMessageCompanion;
        boolean Messages_gKt;
        ListMenuPresenter ToggleMessage;
        int ToggleMessageCompanion;
        boolean WakelockPlusApi;
        boolean WakelockPlusApiCodec = false;
        boolean WakelockPlusApiCompanion;
        public boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
        boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
        Context WakelockPlusApiCompanioncodec2;
        View _BOUNDARY;
        int _CREATION;

        PanelFeatureState(int i) {
            this.ColorUtils = i;
        }

        public final boolean IsEnabledMessageCompanion() {
            if (this._BOUNDARY == null) {
                return false;
            }
            if (this.IsEnabledMessageCompanion != null) {
                return true;
            }
            ListMenuPresenter listMenuPresenter = this.ToggleMessage;
            if (listMenuPresenter.FlutterError == null) {
                listMenuPresenter.FlutterError = listMenuPresenter.new MenuAdapter();
            }
            return listMenuPresenter.FlutterError.getCount() > 0;
        }

        final void IsEnabledMessageCompanion(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(androidx.appcompat.R.attr.ColorUtilsCompanion, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            themeNewTheme.resolveAttribute(androidx.appcompat.R.attr.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            } else {
                themeNewTheme.applyStyle(androidx.appcompat.R.style.FlutterError, true);
            }
            androidx.appcompat.view.ContextThemeWrapper contextThemeWrapper = new androidx.appcompat.view.ContextThemeWrapper(context, 0);
            contextThemeWrapper.getTheme().setTo(themeNewTheme);
            this.WakelockPlusApiCompanioncodec2 = contextThemeWrapper;
            TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplApi216);
            this.FlutterError = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplBase1, 0);
            this._CREATION = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.R.styleable.MediaBrowserCompatMediaBrowserImplApi212, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        final void IsEnabledMessage(MenuBuilder menuBuilder) {
            ListMenuPresenter listMenuPresenter;
            MenuBuilder menuBuilder2 = this.ArtificialStackFrames;
            if (menuBuilder == menuBuilder2) {
                return;
            }
            if (menuBuilder2 != null) {
                menuBuilder2.removeMenuPresenter(this.ToggleMessage);
            }
            this.ArtificialStackFrames = menuBuilder;
            if (menuBuilder == null || (listMenuPresenter = this.ToggleMessage) == null) {
                return;
            }
            menuBuilder.addMenuPresenter(listMenuPresenter);
        }

        final MenuView ColorUtilsCompanion(MenuPresenter.Callback callback) {
            if (this.ArtificialStackFrames == null) {
                return null;
            }
            if (this.ToggleMessage == null) {
                ListMenuPresenter listMenuPresenter = new ListMenuPresenter(this.WakelockPlusApiCompanioncodec2, androidx.appcompat.R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0);
                this.ToggleMessage = listMenuPresenter;
                listMenuPresenter.setCallback(callback);
                this.ArtificialStackFrames.addMenuPresenter(this.ToggleMessage);
            }
            ListMenuPresenter listMenuPresenter2 = this.ToggleMessage;
            ViewGroup viewGroup = this.ColorUtilsCompanion;
            if (listMenuPresenter2.WakelockPlusApi == null) {
                listMenuPresenter2.WakelockPlusApi = (ExpandedMenuView) listMenuPresenter2.IsEnabledMessage.inflate(androidx.appcompat.R.layout.ToggleMessage, viewGroup, false);
                if (listMenuPresenter2.FlutterError == null) {
                    listMenuPresenter2.FlutterError = listMenuPresenter2.new MenuAdapter();
                }
                listMenuPresenter2.WakelockPlusApi.setAdapter((ListAdapter) listMenuPresenter2.FlutterError);
                listMenuPresenter2.WakelockPlusApi.setOnItemClickListener(listMenuPresenter2);
            }
            return listMenuPresenter2.WakelockPlusApi;
        }

        /* JADX INFO: loaded from: classes6.dex */
        static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.PanelFeatureState.SavedState.1
                AnonymousClass1() {
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* JADX INFO: renamed from: IsEnabledMessageCompanion */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.ColorUtils(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: FlutterError */
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.ColorUtils(parcel, null);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: IsEnabledMessage */
                public SavedState[] newArray(int i) {
                    return new SavedState[i];
                }
            };
            int featureId;
            boolean isOpen;
            Bundle menuState;

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            SavedState() {
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.featureId);
                parcel.writeInt(this.isOpen ? 1 : 0);
                if (this.isOpen) {
                    parcel.writeBundle(this.menuState);
                }
            }

            static SavedState ColorUtils(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.featureId = parcel.readInt();
                boolean z = parcel.readInt() == 1;
                savedState.isOpen = z;
                if (z) {
                    savedState.menuState = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState$1 */
            class AnonymousClass1 implements Parcelable.ClassLoaderCreator<SavedState> {
                AnonymousClass1() {
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* JADX INFO: renamed from: IsEnabledMessageCompanion */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.ColorUtils(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: FlutterError */
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.ColorUtils(parcel, null);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: IsEnabledMessage */
                public SavedState[] newArray(int i) {
                    return new SavedState[i];
                }
            }
        }
    }

    class ListMenuDecorView extends ContentFrameLayout {
        public ListMenuDecorView(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.FlutterError(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0 && IsEnabledMessageCompanion((int) motionEvent.getX(), (int) motionEvent.getY())) {
                AppCompatDelegateImpl.this.IsEnabledMessage(0);
                return true;
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(AppCompatResources.ColorUtilsCompanion(getContext(), i));
        }

        private boolean IsEnabledMessageCompanion(int i, int i2) {
            return i < -5 || i2 < -5 || i > getWidth() + 5 || i2 > getHeight() + 5;
        }
    }

    class AppCompatWindowCallback extends WindowCallbackWrapper {
        private boolean ColorUtilsCompanion;
        private ActionBarMenuCallback FlutterError;
        private boolean IsEnabledMessage;
        private boolean ToggleMessageCompanion;

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public android.view.ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        AppCompatWindowCallback(Window.Callback callback) {
            super(callback);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.ColorUtilsCompanion) {
                return ColorUtils().dispatchKeyEvent(keyEvent);
            }
            return AppCompatDelegateImpl.this.FlutterError(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.FlutterError(keyEvent.getKeyCode(), keyEvent);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof MenuBuilder)) {
                return super.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public View onCreatePanelView(int i) {
            View viewIsEnabledMessageCompanion;
            ActionBarMenuCallback actionBarMenuCallback = this.FlutterError;
            return (actionBarMenuCallback == null || (viewIsEnabledMessageCompanion = actionBarMenuCallback.IsEnabledMessageCompanion(i)) == null) ? super.onCreatePanelView(i) : viewIsEnabledMessageCompanion;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onContentChanged() {
            if (this.IsEnabledMessage) {
                ColorUtils().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            MenuBuilder menuBuilder = menu instanceof MenuBuilder ? (MenuBuilder) menu : null;
            if (i == 0 && menuBuilder == null) {
                return false;
            }
            if (menuBuilder != null) {
                menuBuilder.setOverrideVisibleItems(true);
            }
            ActionBarMenuCallback actionBarMenuCallback = this.FlutterError;
            boolean zOnPreparePanel = actionBarMenuCallback != null && actionBarMenuCallback.ColorUtilsCompanion(i);
            if (!zOnPreparePanel) {
                zOnPreparePanel = super.onPreparePanel(i, view, menu);
            }
            if (menuBuilder != null) {
                menuBuilder.setOverrideVisibleItems(false);
            }
            return zOnPreparePanel;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            AppCompatDelegateImpl.this.Messages_gKt(i);
            return true;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            if (this.ToggleMessageCompanion) {
                ColorUtils().onPanelClosed(i, menu);
            } else {
                super.onPanelClosed(i, menu);
                AppCompatDelegateImpl.this.WakelockPlusApiCompanion(i);
            }
        }

        final android.view.ActionMode ColorUtilsCompanion(ActionMode.Callback callback) {
            SupportActionModeWrapper.CallbackWrapper callbackWrapper = new SupportActionModeWrapper.CallbackWrapper(AppCompatDelegateImpl.this.Messages_gKt, callback);
            androidx.appcompat.view.ActionMode actionModeIsEnabledMessageCompanion = AppCompatDelegateImpl.this.IsEnabledMessageCompanion(callbackWrapper);
            if (actionModeIsEnabledMessageCompanion != null) {
                return callbackWrapper.ColorUtils(actionModeIsEnabledMessageCompanion);
            }
            return null;
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public android.view.ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            if (AppCompatDelegateImpl.this.ICustomTabsCallbackStub() && i == 0) {
                return ColorUtilsCompanion(callback);
            }
            return super.onWindowStartingActionMode(callback, i);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            PanelFeatureState panelFeatureStateColorUtils = AppCompatDelegateImpl.this.ColorUtils(0, true);
            if (panelFeatureStateColorUtils != null && panelFeatureStateColorUtils.ArtificialStackFrames != null) {
                super.onProvideKeyboardShortcuts(list, panelFeatureStateColorUtils.ArtificialStackFrames, i);
            } else {
                super.onProvideKeyboardShortcuts(list, menu, i);
            }
        }

        public void ColorUtils(Window.Callback callback) {
            try {
                this.IsEnabledMessage = true;
                callback.onContentChanged();
            } finally {
                this.IsEnabledMessage = false;
            }
        }

        public boolean ColorUtilsCompanion(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.ColorUtilsCompanion = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.ColorUtilsCompanion = false;
            }
        }

        public void FlutterError(Window.Callback callback, int i, Menu menu) {
            try {
                this.ToggleMessageCompanion = true;
                callback.onPanelClosed(i, menu);
            } finally {
                this.ToggleMessageCompanion = false;
            }
        }

        void FlutterError(ActionBarMenuCallback actionBarMenuCallback) {
            this.FlutterError = actionBarMenuCallback;
        }
    }

    abstract class AutoNightModeManager {
        private BroadcastReceiver ColorUtilsCompanion;

        abstract void ColorUtils();

        abstract IntentFilter ColorUtilsCompanion();

        abstract int IsEnabledMessage();

        AutoNightModeManager() {
        }

        void FlutterError() {
            IsEnabledMessageCompanion();
            IntentFilter intentFilterColorUtilsCompanion = ColorUtilsCompanion();
            if (intentFilterColorUtilsCompanion == null || intentFilterColorUtilsCompanion.countActions() == 0) {
                return;
            }
            if (this.ColorUtilsCompanion == null) {
                this.ColorUtilsCompanion = new BroadcastReceiver() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager.1
                    AnonymousClass1() {
                    }

                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        AutoNightModeManager.this.ColorUtils();
                    }
                };
            }
            AppCompatDelegateImpl.this.Messages_gKt.registerReceiver(this.ColorUtilsCompanion, intentFilterColorUtilsCompanion);
        }

        /* JADX INFO: renamed from: androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager$1 */
        class AnonymousClass1 extends BroadcastReceiver {
            AnonymousClass1() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                AutoNightModeManager.this.ColorUtils();
            }
        }

        void IsEnabledMessageCompanion() {
            if (this.ColorUtilsCompanion != null) {
                try {
                    AppCompatDelegateImpl.this.Messages_gKt.unregisterReceiver(this.ColorUtilsCompanion);
                } catch (IllegalArgumentException unused) {
                }
                this.ColorUtilsCompanion = null;
            }
        }
    }

    class AutoTimeNightModeManager extends AutoNightModeManager {
        private final TwilightManager IsEnabledMessageCompanion;

        AutoTimeNightModeManager(TwilightManager twilightManager) {
            super();
            this.IsEnabledMessageCompanion = twilightManager;
        }

        /* JADX WARN: Removed duplicated region for block: B:94:0x00d8 A[ORIG_RETURN, RETURN] */
        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int IsEnabledMessage() {
            /*
                Method dump skipped, instruction units count: 218
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.AutoTimeNightModeManager.IsEnabledMessage():int");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        public void ColorUtils() {
            AppCompatDelegateImpl.this.CoroutineDebuggingKt();
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        IntentFilter ColorUtilsCompanion() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }
    }

    class AutoBatteryNightModeManager extends AutoNightModeManager {
        private final PowerManager FlutterError;

        AutoBatteryNightModeManager(Context context) {
            super();
            this.FlutterError = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        public int IsEnabledMessage() {
            return Api21Impl.ColorUtilsCompanion(this.FlutterError) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        public void ColorUtils() {
            AppCompatDelegateImpl.this.CoroutineDebuggingKt();
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        IntentFilter ColorUtilsCompanion() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public final ActionBarDrawerToggle.Delegate ToggleMessage() {
        return new ActionBarDrawableToggleImpl();
    }

    /* JADX INFO: loaded from: classes6.dex */
    class ActionBarDrawableToggleImpl implements ActionBarDrawerToggle.Delegate {
        ActionBarDrawableToggleImpl() {
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.Delegate
        public void IsEnabledMessageCompanion(Drawable drawable, int i) {
            ActionBar actionBarMessages_gKt = AppCompatDelegateImpl.this.Messages_gKt();
            if (actionBarMessages_gKt != null) {
                actionBarMessages_gKt.ColorUtils(drawable);
                actionBarMessages_gKt.FlutterError(i);
            }
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.Delegate
        public void IsEnabledMessage(int i) {
            ActionBar actionBarMessages_gKt = AppCompatDelegateImpl.this.Messages_gKt();
            if (actionBarMessages_gKt != null) {
                actionBarMessages_gKt.FlutterError(i);
            }
        }
    }

    private static Configuration IsEnabledMessageCompanion(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            if (configuration.fontScale != configuration2.fontScale) {
                configuration3.fontScale = configuration2.fontScale;
            }
            if (configuration.mcc != configuration2.mcc) {
                configuration3.mcc = configuration2.mcc;
            }
            if (configuration.mnc != configuration2.mnc) {
                configuration3.mnc = configuration2.mnc;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                Api24Impl.ColorUtils(configuration, configuration2, configuration3);
            } else if (!ObjectsCompat.IsEnabledMessageCompanion(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            if (configuration.touchscreen != configuration2.touchscreen) {
                configuration3.touchscreen = configuration2.touchscreen;
            }
            if (configuration.keyboard != configuration2.keyboard) {
                configuration3.keyboard = configuration2.keyboard;
            }
            if (configuration.keyboardHidden != configuration2.keyboardHidden) {
                configuration3.keyboardHidden = configuration2.keyboardHidden;
            }
            if (configuration.navigation != configuration2.navigation) {
                configuration3.navigation = configuration2.navigation;
            }
            if (configuration.navigationHidden != configuration2.navigationHidden) {
                configuration3.navigationHidden = configuration2.navigationHidden;
            }
            if (configuration.orientation != configuration2.orientation) {
                configuration3.orientation = configuration2.orientation;
            }
            if ((configuration.screenLayout & 15) != (configuration2.screenLayout & 15)) {
                configuration3.screenLayout |= configuration2.screenLayout & 15;
            }
            if ((configuration.screenLayout & 192) != (configuration2.screenLayout & 192)) {
                configuration3.screenLayout |= configuration2.screenLayout & 192;
            }
            if ((configuration.screenLayout & 48) != (configuration2.screenLayout & 48)) {
                configuration3.screenLayout |= configuration2.screenLayout & 48;
            }
            if ((configuration.screenLayout & 768) != (configuration2.screenLayout & 768)) {
                configuration3.screenLayout |= configuration2.screenLayout & 768;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                Api26Impl.ColorUtilsCompanion(configuration, configuration2, configuration3);
            }
            if ((configuration.uiMode & 15) != (configuration2.uiMode & 15)) {
                configuration3.uiMode |= configuration2.uiMode & 15;
            }
            if ((configuration.uiMode & 48) != (configuration2.uiMode & 48)) {
                configuration3.uiMode |= configuration2.uiMode & 48;
            }
            if (configuration.screenWidthDp != configuration2.screenWidthDp) {
                configuration3.screenWidthDp = configuration2.screenWidthDp;
            }
            if (configuration.screenHeightDp != configuration2.screenHeightDp) {
                configuration3.screenHeightDp = configuration2.screenHeightDp;
            }
            if (configuration.smallestScreenWidthDp != configuration2.smallestScreenWidthDp) {
                configuration3.smallestScreenWidthDp = configuration2.smallestScreenWidthDp;
            }
            if (configuration.densityDpi != configuration2.densityDpi) {
                configuration3.densityDpi = configuration2.densityDpi;
            }
        }
        return configuration3;
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        static boolean ColorUtilsCompanion(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        static String ColorUtils(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    static class Api24Impl {
        private Api24Impl() {
        }

        static void ColorUtils(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        static LocaleListCompat ColorUtils(Configuration configuration) {
            return LocaleListCompat.FlutterError(configuration.getLocales().toLanguageTags());
        }

        static void FlutterError(Configuration configuration, LocaleListCompat localeListCompat) {
            configuration.setLocales(LocaleList.forLanguageTags(localeListCompat.ColorUtilsCompanion()));
        }

        public static void IsEnabledMessage(LocaleListCompat localeListCompat) {
            LocaleList.setDefault(LocaleList.forLanguageTags(localeListCompat.ColorUtilsCompanion()));
        }
    }

    static class Api26Impl {
        private Api26Impl() {
        }

        static void ColorUtilsCompanion(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                configuration3.colorMode |= configuration2.colorMode & 3;
            }
            if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                configuration3.colorMode |= configuration2.colorMode & 12;
            }
        }
    }

    static class Api33Impl {
        private Api33Impl() {
        }

        static OnBackInvokedCallback bB_(Object obj, final AppCompatDelegateImpl appCompatDelegateImpl) {
            Objects.requireNonNull(appCompatDelegateImpl);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.AppCompatDelegateImpl$Api33Impl$$ExternalSyntheticLambda5
                public final void onBackInvoked() {
                    appCompatDelegateImpl.ICustomTabsServiceDefault();
                }
            };
            ComponentDialog$$ExternalSyntheticApiModelOutline0.aD_(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        static void ColorUtilsCompanion(Object obj, Object obj2) {
            ComponentDialog$$ExternalSyntheticApiModelOutline0.aD_(obj).unregisterOnBackInvokedCallback(ComponentDialog$$ExternalSyntheticApiModelOutline0.aA_(obj2));
        }

        static OnBackInvokedDispatcher bA_(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void ColorUtilsCompanion(int i) {
        this.INotificationSideChannel_Parcel = i;
    }

    final ActionBar ICustomTabsCallback_Parcel() {
        return this.IsEnabledMessage;
    }

    public boolean ICustomTabsCallbackStub() {
        return this.ITrustedWebActivityCallbackStubProxy;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public int WakelockPlusApiCompanion() {
        return this.INotificationSideChannelDefault;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public Context IsEnabledMessage() {
        return this.Messages_gKt;
    }
}
