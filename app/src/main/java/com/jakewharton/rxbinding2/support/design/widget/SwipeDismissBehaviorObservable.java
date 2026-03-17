package com.jakewharton.rxbinding2.support.design.widget;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.jakewharton.rxbinding2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;

/* JADX INFO: loaded from: classes10.dex */
final class SwipeDismissBehaviorObservable extends Observable<View> {
    private final View IsEnabledMessage;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super View> observer) {
        if (Preconditions.IsEnabledMessage(observer)) {
            if (!(this.IsEnabledMessage.getLayoutParams() instanceof CoordinatorLayout.LayoutParams)) {
                throw new IllegalArgumentException("The view is not in a Coordinator Layout.");
            }
            SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) ((CoordinatorLayout.LayoutParams) this.IsEnabledMessage.getLayoutParams()).ToggleMessageCompanion;
            if (swipeDismissBehavior == null) {
                throw new IllegalStateException("There's no behavior set on this view.");
            }
            Listener listener = new Listener(swipeDismissBehavior, observer);
            observer.onSubscribe(listener);
            swipeDismissBehavior.setListener(listener);
        }
    }

    static final class Listener extends MainThreadDisposable implements SwipeDismissBehavior.OnDismissListener {
        private final SwipeDismissBehavior ColorUtils;
        private final Observer<? super View> IsEnabledMessageCompanion;

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.OnDismissListener
        public final void onDragStateChanged(int i) {
        }

        Listener(SwipeDismissBehavior swipeDismissBehavior, Observer<? super View> observer) {
            this.ColorUtils = swipeDismissBehavior;
            this.IsEnabledMessageCompanion = observer;
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.OnDismissListener
        public final void onDismiss(View view) {
            if (isDisposed()) {
                return;
            }
            this.IsEnabledMessageCompanion.onNext(view);
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void K_() {
            this.ColorUtils.setListener(null);
        }
    }
}
