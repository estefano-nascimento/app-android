package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.view.HasDefaultViewModelProviderFactory;
import androidx.view.Lifecycle;
import androidx.view.LifecycleRegistry;
import androidx.view.SavedStateHandleSupport;
import androidx.view.SavedStateRegistry;
import androidx.view.SavedStateRegistryController;
import androidx.view.SavedStateRegistryOwner;
import androidx.view.SavedStateViewModelFactory;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.ViewModelStoreOwner;
import androidx.view.viewmodel.CreationExtras;
import androidx.view.viewmodel.MutableCreationExtras;

/* JADX INFO: loaded from: classes2.dex */
class FragmentViewLifecycleOwner implements HasDefaultViewModelProviderFactory, SavedStateRegistryOwner, ViewModelStoreOwner {
    private final Runnable ColorUtils;
    private final Fragment ColorUtilsCompanion;
    private ViewModelProvider.Factory IsEnabledMessage;
    private final ViewModelStore WakelockPlusApi;
    private LifecycleRegistry FlutterError = null;
    SavedStateRegistryController IsEnabledMessageCompanion = null;

    FragmentViewLifecycleOwner(Fragment fragment, ViewModelStore viewModelStore, Runnable runnable) {
        this.ColorUtilsCompanion = fragment;
        this.WakelockPlusApi = viewModelStore;
        this.ColorUtils = runnable;
    }

    @Override // androidx.view.ViewModelStoreOwner
    /* JADX INFO: renamed from: getViewModelStore */
    public ViewModelStore getStore() {
        IsEnabledMessage();
        return this.WakelockPlusApi;
    }

    final void IsEnabledMessage() {
        if (this.FlutterError == null) {
            this.FlutterError = new LifecycleRegistry(this);
            SavedStateRegistryController savedStateRegistryControllerFlutterError = SavedStateRegistryController.FlutterError(this);
            this.IsEnabledMessageCompanion = savedStateRegistryControllerFlutterError;
            savedStateRegistryControllerFlutterError.ColorUtils();
            this.ColorUtils.run();
        }
    }

    @Override // androidx.view.LifecycleOwner
    public Lifecycle getLifecycle() {
        IsEnabledMessage();
        return this.FlutterError;
    }

    final void ColorUtilsCompanion(Lifecycle.State state) {
        this.FlutterError.setCurrentState(state);
    }

    final void IsEnabledMessage(Lifecycle.Event event) {
        this.FlutterError.handleLifecycleEvent(event);
    }

    @Override // androidx.view.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        Application application;
        ViewModelProvider.Factory defaultViewModelProviderFactory = this.ColorUtilsCompanion.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.ColorUtilsCompanion.mDefaultFactory)) {
            this.IsEnabledMessage = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.IsEnabledMessage == null) {
            Context applicationContext = this.ColorUtilsCompanion.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            Fragment fragment = this.ColorUtilsCompanion;
            this.IsEnabledMessage = new SavedStateViewModelFactory(application, fragment, fragment.getArguments());
        }
        return this.IsEnabledMessage;
    }

    @Override // androidx.view.HasDefaultViewModelProviderFactory
    public CreationExtras getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.ColorUtilsCompanion.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras();
        if (application != null) {
            mutableCreationExtras.set(ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY, application);
        }
        mutableCreationExtras.set(SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY, this.ColorUtilsCompanion);
        mutableCreationExtras.set(SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY, this);
        if (this.ColorUtilsCompanion.getArguments() != null) {
            mutableCreationExtras.set(SavedStateHandleSupport.DEFAULT_ARGS_KEY, this.ColorUtilsCompanion.getArguments());
        }
        return mutableCreationExtras;
    }

    @Override // androidx.view.SavedStateRegistryOwner
    public SavedStateRegistry getSavedStateRegistry() {
        IsEnabledMessage();
        return this.IsEnabledMessageCompanion.getIsEnabledMessageCompanion();
    }

    final void ColorUtils(Bundle bundle) {
        this.IsEnabledMessageCompanion.ColorUtils(bundle);
    }

    final boolean ColorUtilsCompanion() {
        return this.FlutterError != null;
    }
}
