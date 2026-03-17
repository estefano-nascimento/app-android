package com.adobe.marketing.mobile.internal.util;

import android.view.View;
import androidx.view.C0288ViewTreeOnBackPressedDispatcherOwner;
import androidx.view.C0311ViewTreeLifecycleOwner;
import androidx.view.C0315ViewTreeViewModelStoreOwner;
import androidx.view.C0326ViewTreeSavedStateRegistryOwner;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.LifecycleRegistry;
import androidx.view.OnBackPressedDispatcher;
import androidx.view.OnBackPressedDispatcherOwner;
import androidx.view.SavedStateRegistry;
import androidx.view.SavedStateRegistryController;
import androidx.view.SavedStateRegistryOwner;
import androidx.view.ViewModelStore;
import androidx.view.ViewModelStoreOwner;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0000¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u000f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020 8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020#8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'"}, d2 = {"Lcom/adobe/marketing/mobile/internal/util/ActivityCompatOwner;", "Landroidx/lifecycle/LifecycleOwner;", "Landroidx/lifecycle/ViewModelStoreOwner;", "Landroidx/savedstate/SavedStateRegistryOwner;", "Landroidx/activity/OnBackPressedDispatcherOwner;", "<init>", "()V", "Landroid/view/View;", Promotion.ACTION_VIEW, "", "attachToView$core_phoneRelease", "(Landroid/view/View;)V", "detachFromView$core_phoneRelease", "onCreate$core_phoneRelease", "onDestroy$core_phoneRelease", "Landroidx/activity/OnBackPressedDispatcher;", "dispatcher", "Landroidx/activity/OnBackPressedDispatcher;", "Landroidx/lifecycle/Lifecycle;", "getLifecycle", "()Landroidx/lifecycle/Lifecycle;", "lifecycle", "Landroidx/lifecycle/LifecycleRegistry;", "lifecycleRegistry", "Landroidx/lifecycle/LifecycleRegistry;", "getOnBackPressedDispatcher", "()Landroidx/activity/OnBackPressedDispatcher;", "onBackPressedDispatcher", "Landroidx/savedstate/SavedStateRegistry;", "getSavedStateRegistry", "()Landroidx/savedstate/SavedStateRegistry;", "savedStateRegistry", "Landroidx/savedstate/SavedStateRegistryController;", "savedStateRegistryController", "Landroidx/savedstate/SavedStateRegistryController;", "Landroidx/lifecycle/ViewModelStore;", "store", "Landroidx/lifecycle/ViewModelStore;", "getViewModelStore", "()Landroidx/lifecycle/ViewModelStore;", "viewModelStore"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ActivityCompatOwner implements LifecycleOwner, ViewModelStoreOwner, SavedStateRegistryOwner, OnBackPressedDispatcherOwner {
    private final OnBackPressedDispatcher dispatcher;
    private final SavedStateRegistryController savedStateRegistryController;
    private final LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
    private final ViewModelStore store = new ViewModelStore();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatcher$lambda$0() {
    }

    public ActivityCompatOwner() {
        SavedStateRegistryController.Companion companion = SavedStateRegistryController.INSTANCE;
        ActivityCompatOwner activityCompatOwner = this;
        Intrinsics.checkNotNullParameter(activityCompatOwner, "");
        this.savedStateRegistryController = new SavedStateRegistryController(activityCompatOwner, null);
        this.dispatcher = new OnBackPressedDispatcher(new Runnable() { // from class: com.adobe.marketing.mobile.internal.util.ActivityCompatOwner$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ActivityCompatOwner.dispatcher$lambda$0();
            }
        });
    }

    @Override // androidx.view.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.lifecycleRegistry;
    }

    @Override // androidx.view.SavedStateRegistryOwner
    public final SavedStateRegistry getSavedStateRegistry() {
        return this.savedStateRegistryController.getIsEnabledMessageCompanion();
    }

    public final void onCreate$core_phoneRelease() {
        this.savedStateRegistryController.ColorUtils(null);
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    public final void onDestroy$core_phoneRelease() {
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        this.store.clear();
    }

    public final void attachToView$core_phoneRelease(View view) {
        if (view != null) {
            C0311ViewTreeLifecycleOwner.set(view, this);
            C0315ViewTreeViewModelStoreOwner.set(view, this);
            C0326ViewTreeSavedStateRegistryOwner.FlutterError(view, this);
            C0288ViewTreeOnBackPressedDispatcherOwner.IsEnabledMessage(view, this);
        }
    }

    public final void detachFromView$core_phoneRelease(View view) {
        if (view != null) {
            C0311ViewTreeLifecycleOwner.set(view, null);
            C0315ViewTreeViewModelStoreOwner.set(view, null);
            C0326ViewTreeSavedStateRegistryOwner.FlutterError(view, null);
        }
    }

    @Override // androidx.view.ViewModelStoreOwner
    /* JADX INFO: renamed from: getViewModelStore, reason: from getter */
    public final ViewModelStore getStore() {
        return this.store;
    }

    @Override // androidx.view.OnBackPressedDispatcherOwner
    /* JADX INFO: renamed from: getOnBackPressedDispatcher, reason: from getter */
    public final OnBackPressedDispatcher getDispatcher() {
        return this.dispatcher;
    }
}
