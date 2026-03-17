package org.koin.android.scope;

import androidx.view.Lifecycle;
import androidx.view.LifecycleObserver;
import androidx.view.OnLifecycleEvent;
import kotlin.Metadata;
import kotlin.Unit;
import org.koin.core.Koin;
import org.koin.core.KoinComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0007J\b\u0010\u0012\u001a\u00020\u0011H\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lorg/koin/android/scope/ScopeObserver;", "Landroidx/lifecycle/LifecycleObserver;", "Lorg/koin/core/KoinComponent;", "event", "Landroidx/lifecycle/Lifecycle$Event;", "target", "", "scope", "Lorg/koin/core/scope/Scope;", "(Landroid/arch/lifecycle/Lifecycle$Event;Ljava/lang/Object;Lorg/koin/core/scope/Scope;)V", "getEvent", "()Landroid/arch/lifecycle/Lifecycle$Event;", "getScope", "()Lorg/koin/core/scope/Scope;", "getTarget", "()Ljava/lang/Object;", "onDestroy", "", "onStop", "koin-android-scope_release"}, k = 1, mv = {1, 1, 16})
public final class ScopeObserver implements LifecycleObserver, KoinComponent {
    private final Scope ColorUtils;
    private final Lifecycle.Event FlutterError;

    @Override // org.koin.core.KoinComponent
    public final Koin FlutterError() {
        return KoinComponent.DefaultImpls.IsEnabledMessageCompanion();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        if (this.FlutterError == Lifecycle.Event.ON_STOP) {
            Scope scope = this.ColorUtils;
            synchronized (scope) {
                scope.IsEnabledMessageCompanion();
                scope.IsEnabledMessage.IsEnabledMessage.FlutterError.remove(scope.ToggleMessage);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        if (this.FlutterError == Lifecycle.Event.ON_DESTROY) {
            Scope scope = this.ColorUtils;
            synchronized (scope) {
                scope.IsEnabledMessageCompanion();
                scope.IsEnabledMessage.IsEnabledMessage.FlutterError.remove(scope.ToggleMessage);
                Unit unit = Unit.INSTANCE;
            }
        }
    }
}
