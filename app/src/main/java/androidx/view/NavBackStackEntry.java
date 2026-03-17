package androidx.view;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.view.AbstractSavedStateViewModelFactory;
import androidx.view.HasDefaultViewModelProviderFactory;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.LifecycleRegistry;
import androidx.view.NavBackStackEntry;
import androidx.view.SavedStateHandle;
import androidx.view.SavedStateHandleSupport;
import androidx.view.SavedStateRegistry;
import androidx.view.SavedStateRegistryController;
import androidx.view.SavedStateRegistryOwner;
import androidx.view.SavedStateViewModelFactory;
import androidx.view.ViewModel;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.ViewModelStoreOwner;
import androidx.view.viewmodel.CreationExtras;
import androidx.view.viewmodel.MutableCreationExtras;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 M2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0003MNOB\u001d\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0000\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tBS\b\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0007\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0005\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\r\u0010)\u001a\u00020(¢\u0006\u0004\b)\u0010*R\u001c\u0010.\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u0016\u00101\u001a\u0004\u0018\u00010\n8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001b\u0010+\u001a\u0002028CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b1\u00105R\u0016\u00106\u001a\u00020\u000b8\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010)\u001a\u00020\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b)\u00108R\u001a\u0010<\u001a\u00020\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b6\u0010;R\u0016\u00109\u001a\u00020=8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010/\u001a\u00020\r8G@GX\u0087\f¢\u0006\u0006\n\u0004\b.\u00108R\u0016\u00103\u001a\u0004\u0018\u00010\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b<\u0010,R\u0015\u0010>\u001a\u00020@8FX\u0087\u0084\u0002¢\u0006\u0006\n\u0004\bA\u00104R\u0014\u0010E\u001a\u00020B8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0016\u0010H\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010A\u001a\u00020I8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b1\u0010JR\u0016\u0010F\u001a\u0004\u0018\u00010\u000f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bK\u0010L"}, d2 = {"Landroidx/navigation/NavBackStackEntry;", "Landroidx/lifecycle/LifecycleOwner;", "Landroidx/lifecycle/ViewModelStoreOwner;", "Landroidx/lifecycle/HasDefaultViewModelProviderFactory;", "Landroidx/savedstate/SavedStateRegistryOwner;", "p0", "Landroid/os/Bundle;", "p1", "<init>", "(Landroidx/navigation/NavBackStackEntry;Landroid/os/Bundle;)V", "Landroid/content/Context;", "Landroidx/navigation/NavDestination;", "p2", "Landroidx/lifecycle/Lifecycle$State;", "p3", "Landroidx/navigation/NavViewModelStoreProvider;", "p4", "", "p5", "p6", "(Landroid/content/Context;Landroidx/navigation/NavDestination;Landroid/os/Bundle;Landroidx/lifecycle/Lifecycle$State;Landroidx/navigation/NavViewModelStoreProvider;Ljava/lang/String;Landroid/os/Bundle;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/lifecycle/viewmodel/CreationExtras;", "getDefaultViewModelCreationExtras", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getDefaultViewModelProviderFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "Landroidx/lifecycle/Lifecycle;", "getLifecycle", "()Landroidx/lifecycle/Lifecycle;", "Landroidx/lifecycle/ViewModelStore;", "getViewModelStore", "()Landroidx/lifecycle/ViewModelStore;", "", "hashCode", "()I", "", "FlutterError", "()V", "IsEnabledMessageCompanion", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "ColorUtils", "ToggleMessageCompanion", "Landroid/content/Context;", "IsEnabledMessage", "Landroidx/lifecycle/SavedStateViewModelFactory;", "Messages_gKt", "Lkotlin/Lazy;", "()Landroidx/lifecycle/SavedStateViewModelFactory;", "ColorUtilsCompanion", "Landroidx/navigation/NavDestination;", "Landroidx/lifecycle/Lifecycle$State;", "WakelockPlusApi", "Ljava/lang/String;", "()Ljava/lang/String;", "WakelockPlusApiCompanion", "Landroidx/lifecycle/LifecycleRegistry;", "ToggleMessage", "Landroidx/lifecycle/LifecycleRegistry;", "Landroidx/lifecycle/SavedStateHandle;", "ArtificialStackFrames", "Landroidx/savedstate/SavedStateRegistry;", "getSavedStateRegistry", "()Landroidx/savedstate/SavedStateRegistry;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec", "Z", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/savedstate/SavedStateRegistryController;", "Landroidx/savedstate/SavedStateRegistryController;", "WakelockPlusApiCompanioncodec2", "Landroidx/navigation/NavViewModelStoreProvider;", "Companion", "NavResultSavedStateFactory", "SavedStateViewModel"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NavBackStackEntry implements LifecycleOwner, ViewModelStoreOwner, HasDefaultViewModelProviderFactory, SavedStateRegistryOwner {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Lazy ToggleMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    Lifecycle.State ToggleMessageCompanion;
    public NavDestination ColorUtilsCompanion;
    Lifecycle.State FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final SavedStateRegistryController ArtificialStackFrames;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Bundle ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private LifecycleRegistry WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Context IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Bundle Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final NavViewModelStoreProvider WakelockPlusApiCodec;

    private NavBackStackEntry(Context context, NavDestination navDestination, Bundle bundle, Lifecycle.State state, NavViewModelStoreProvider navViewModelStoreProvider, String str, Bundle bundle2) {
        this.IsEnabledMessage = context;
        this.ColorUtilsCompanion = navDestination;
        this.ColorUtils = bundle;
        this.FlutterError = state;
        this.WakelockPlusApiCodec = navViewModelStoreProvider;
        this.WakelockPlusApiCompanion = str;
        this.Messages_gKt = bundle2;
        this.WakelockPlusApi = new LifecycleRegistry(this);
        SavedStateRegistryController.Companion companion = SavedStateRegistryController.INSTANCE;
        NavBackStackEntry navBackStackEntry = this;
        Intrinsics.checkNotNullParameter(navBackStackEntry, "");
        this.ArtificialStackFrames = new SavedStateRegistryController(navBackStackEntry, null);
        this.IsEnabledMessageCompanion = LazyKt.lazy(new Function0<SavedStateViewModelFactory>() { // from class: androidx.navigation.NavBackStackEntry$defaultFactory$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final SavedStateViewModelFactory invoke() {
                Context context2 = this.ColorUtilsCompanion.IsEnabledMessage;
                Context applicationContext = context2 != null ? context2.getApplicationContext() : null;
                Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                NavBackStackEntry navBackStackEntry2 = this.ColorUtilsCompanion;
                return new SavedStateViewModelFactory(application, navBackStackEntry2, navBackStackEntry2.getColorUtils());
            }

            {
                super(0);
            }
        });
        this.ToggleMessage = LazyKt.lazy(new Function0<SavedStateHandle>() { // from class: androidx.navigation.NavBackStackEntry$savedStateHandle$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final SavedStateHandle invoke() {
                if (this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                    if (this.IsEnabledMessage.WakelockPlusApi.getState() == Lifecycle.State.DESTROYED) {
                        throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.".toString());
                    }
                    return ((NavBackStackEntry.SavedStateViewModel) new ViewModelProvider(this.IsEnabledMessage, new NavBackStackEntry.NavResultSavedStateFactory(this.IsEnabledMessage)).get(NavBackStackEntry.SavedStateViewModel.class)).getFlutterError();
                }
                throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).".toString());
            }

            {
                super(0);
            }
        });
        this.ToggleMessageCompanion = Lifecycle.State.INITIALIZED;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavBackStackEntry(NavBackStackEntry navBackStackEntry, Bundle bundle) {
        this(navBackStackEntry.IsEnabledMessage, navBackStackEntry.ColorUtilsCompanion, bundle, navBackStackEntry.FlutterError, navBackStackEntry.WakelockPlusApiCodec, navBackStackEntry.WakelockPlusApiCompanion, navBackStackEntry.Messages_gKt);
        Intrinsics.checkNotNullParameter(navBackStackEntry, "");
        this.FlutterError = navBackStackEntry.FlutterError;
        Lifecycle.State state = navBackStackEntry.ToggleMessageCompanion;
        Intrinsics.checkNotNullParameter(state, "");
        this.ToggleMessageCompanion = state;
        FlutterError();
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JR\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0007¨\u0006\u0012"}, d2 = {"Landroidx/navigation/NavBackStackEntry$Companion;", "", "()V", "create", "Landroidx/navigation/NavBackStackEntry;", "context", "Landroid/content/Context;", FirebaseAnalytics.Param.DESTINATION, "Landroidx/navigation/NavDestination;", "arguments", "Landroid/os/Bundle;", "hostLifecycleState", "Landroidx/lifecycle/Lifecycle$State;", "viewModelStoreProvider", "Landroidx/navigation/NavViewModelStoreProvider;", "id", "", "savedState", "navigation-common_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ NavBackStackEntry ColorUtils(Context context, NavDestination navDestination, Bundle bundle, Lifecycle.State state, NavViewModelStoreProvider navViewModelStoreProvider) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            return ColorUtilsCompanion(context, navDestination, bundle, state, navViewModelStoreProvider, string, null);
        }

        public static NavBackStackEntry ColorUtilsCompanion(Context context, NavDestination navDestination, Bundle bundle, Lifecycle.State state, NavViewModelStoreProvider navViewModelStoreProvider, String str, Bundle bundle2) {
            Intrinsics.checkNotNullParameter(navDestination, "");
            Intrinsics.checkNotNullParameter(state, "");
            Intrinsics.checkNotNullParameter(str, "");
            return new NavBackStackEntry(context, navDestination, bundle, state, navViewModelStoreProvider, str, bundle2, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final SavedStateViewModelFactory IsEnabledMessage() {
        return (SavedStateViewModelFactory) this.IsEnabledMessageCompanion.getValue();
    }

    @Override // androidx.view.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.WakelockPlusApi;
    }

    public final void FlutterError() {
        if (!this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            this.ArtificialStackFrames.ColorUtils();
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
            if (this.WakelockPlusApiCodec != null) {
                SavedStateHandleSupport.enableSavedStateHandles(this);
            }
            this.ArtificialStackFrames.ColorUtils(this.Messages_gKt);
        }
        if (this.FlutterError.ordinal() < this.ToggleMessageCompanion.ordinal()) {
            this.WakelockPlusApi.setCurrentState(this.FlutterError);
        } else {
            this.WakelockPlusApi.setCurrentState(this.ToggleMessageCompanion);
        }
    }

    @Override // androidx.view.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        if (!this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).".toString());
        }
        if (this.WakelockPlusApi.getState() == Lifecycle.State.DESTROYED) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.".toString());
        }
        NavViewModelStoreProvider navViewModelStoreProvider = this.WakelockPlusApiCodec;
        if (navViewModelStoreProvider == null) {
            throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.".toString());
        }
        return navViewModelStoreProvider.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion);
    }

    @Override // androidx.view.HasDefaultViewModelProviderFactory
    public final ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return IsEnabledMessage();
    }

    @Override // androidx.view.HasDefaultViewModelProviderFactory
    public final CreationExtras getDefaultViewModelCreationExtras() {
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras(null, 1, null);
        Context context = this.IsEnabledMessage;
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            mutableCreationExtras.set(ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY, application);
        }
        mutableCreationExtras.set(SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY, this);
        mutableCreationExtras.set(SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY, this);
        Bundle bundle = this.ColorUtils;
        if (bundle != null) {
            mutableCreationExtras.set(SavedStateHandleSupport.DEFAULT_ARGS_KEY, bundle);
        }
        return mutableCreationExtras;
    }

    @Override // androidx.view.SavedStateRegistryOwner
    public final SavedStateRegistry getSavedStateRegistry() {
        return this.ArtificialStackFrames.getIsEnabledMessageCompanion();
    }

    public final boolean equals(Object p0) {
        Set<String> setKeySet;
        if (p0 == null || !(p0 instanceof NavBackStackEntry)) {
            return false;
        }
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) p0;
        if (!Intrinsics.areEqual(this.WakelockPlusApiCompanion, navBackStackEntry.WakelockPlusApiCompanion) || !Intrinsics.areEqual(this.ColorUtilsCompanion, navBackStackEntry.ColorUtilsCompanion) || !Intrinsics.areEqual(this.WakelockPlusApi, navBackStackEntry.WakelockPlusApi) || !Intrinsics.areEqual(getSavedStateRegistry(), navBackStackEntry.getSavedStateRegistry())) {
            return false;
        }
        if (!Intrinsics.areEqual(this.ColorUtils, navBackStackEntry.ColorUtils)) {
            Bundle bundle = this.ColorUtils;
            if (bundle == null || (setKeySet = bundle.keySet()) == null) {
                return false;
            }
            Set<String> set = setKeySet;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                for (String str : set) {
                    Object obj = this.ColorUtils.get(str);
                    Bundle bundle2 = navBackStackEntry.ColorUtils;
                    if (!Intrinsics.areEqual(obj, bundle2 != null ? bundle2.get(str) : null)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        Set<String> setKeySet;
        int iHashCode = (this.WakelockPlusApiCompanion.hashCode() * 31) + this.ColorUtilsCompanion.hashCode();
        Bundle bundle = this.ColorUtils;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                Object obj = this.ColorUtils.get((String) it.next());
                iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
            }
        }
        return (((iHashCode * 31) + this.WakelockPlusApi.hashCode()) * 31) + getSavedStateRegistry().hashCode();
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\r\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/navigation/NavBackStackEntry$NavResultSavedStateFactory;", "Landroidx/lifecycle/AbstractSavedStateViewModelFactory;", "Landroidx/savedstate/SavedStateRegistryOwner;", "p0", "<init>", "(Landroidx/savedstate/SavedStateRegistryOwner;)V", "Landroidx/lifecycle/ViewModel;", "T", "", "Ljava/lang/Class;", "p1", "Landroidx/lifecycle/SavedStateHandle;", "p2", "create", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/SavedStateHandle;)Landroidx/lifecycle/ViewModel;"}, k = 1, mv = {1, 6, 0}, xi = 48)
    static final class NavResultSavedStateFactory extends AbstractSavedStateViewModelFactory {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavResultSavedStateFactory(SavedStateRegistryOwner savedStateRegistryOwner) {
            super(savedStateRegistryOwner, null);
            Intrinsics.checkNotNullParameter(savedStateRegistryOwner, "");
        }

        @Override // androidx.view.AbstractSavedStateViewModelFactory
        public final <T extends ViewModel> T create(String p0, Class<T> p1, SavedStateHandle p2) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            return new SavedStateViewModel(p2);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\t\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b"}, d2 = {"Landroidx/navigation/NavBackStackEntry$SavedStateViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/SavedStateHandle;", "p0", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "ColorUtils", "Landroidx/lifecycle/SavedStateHandle;", "()Landroidx/lifecycle/SavedStateHandle;", "FlutterError"}, k = 1, mv = {1, 6, 0}, xi = 48)
    static final class SavedStateViewModel extends ViewModel {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final SavedStateHandle FlutterError;

        public SavedStateViewModel(SavedStateHandle savedStateHandle) {
            Intrinsics.checkNotNullParameter(savedStateHandle, "");
            this.FlutterError = savedStateHandle;
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final SavedStateHandle getFlutterError() {
            return this.FlutterError;
        }
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final String getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final Bundle getColorUtils() {
        return this.ColorUtils;
    }

    public /* synthetic */ NavBackStackEntry(Context context, NavDestination navDestination, Bundle bundle, Lifecycle.State state, NavViewModelStoreProvider navViewModelStoreProvider, String str, Bundle bundle2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, navDestination, bundle, state, navViewModelStoreProvider, str, bundle2);
    }
}
