package org.koin.androidx.scope;

import androidx.view.Lifecycle;
import androidx.view.LifecycleObserver;
import androidx.view.OnLifecycleEvent;
import kotlin.Metadata;
import kotlin.Unit;
import org.koin.core.Koin;
import org.koin.core.KoinComponent;
import org.koin.core.logger.Level;
import org.koin.core.logger.Logger;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00078\u0006¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\n8\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0011\u0010\u000b\u001a\u00020\u000e8\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000f"}, d2 = {"Lorg/koin/androidx/scope/ScopeObserver;", "Landroidx/lifecycle/LifecycleObserver;", "Lorg/koin/core/KoinComponent;", "", "onDestroy", "()V", "onStop", "Landroidx/lifecycle/Lifecycle$Event;", "FlutterError", "Landroidx/lifecycle/Lifecycle$Event;", "Lorg/koin/core/scope/Scope;", "ColorUtilsCompanion", "Lorg/koin/core/scope/Scope;", "IsEnabledMessage", "", "Ljava/lang/Object;"}, k = 1, mv = {2, 2, 0})
public final class ScopeObserver implements LifecycleObserver, KoinComponent {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Scope IsEnabledMessage;
    private final Lifecycle.Event FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Object ColorUtilsCompanion;

    @Override // org.koin.core.KoinComponent
    public final Koin FlutterError() {
        return KoinComponent.DefaultImpls.IsEnabledMessageCompanion();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        if (this.FlutterError == Lifecycle.Event.ON_STOP) {
            Logger logger = this.IsEnabledMessage.IsEnabledMessage.ColorUtils;
            StringBuilder sb = new StringBuilder();
            sb.append(this.ColorUtilsCompanion);
            sb.append(" received ON_STOP");
            logger.FlutterError(Level.DEBUG, sb.toString());
            Scope scope = this.IsEnabledMessage;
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
            Logger logger = this.IsEnabledMessage.IsEnabledMessage.ColorUtils;
            StringBuilder sb = new StringBuilder();
            sb.append(this.ColorUtilsCompanion);
            sb.append(" received ON_DESTROY");
            logger.FlutterError(Level.DEBUG, sb.toString());
            Scope scope = this.IsEnabledMessage;
            synchronized (scope) {
                scope.IsEnabledMessageCompanion();
                scope.IsEnabledMessage.IsEnabledMessage.FlutterError.remove(scope.ToggleMessage);
                Unit unit = Unit.INSTANCE;
            }
        }
    }
}
