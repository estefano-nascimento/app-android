package com.bumptech.glide.request.transition;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import com.bumptech.glide.request.transition.Transition;

/* JADX INFO: loaded from: classes9.dex */
public class ViewTransition<R> implements Transition<R> {
    private final ViewTransitionAnimationFactory IsEnabledMessage;

    interface ViewTransitionAnimationFactory {
        Animation FlutterError(Context context);
    }

    ViewTransition(ViewTransitionAnimationFactory viewTransitionAnimationFactory) {
        this.IsEnabledMessage = viewTransitionAnimationFactory;
    }

    @Override // com.bumptech.glide.request.transition.Transition
    public final boolean ColorUtilsCompanion(R r, Transition.ViewAdapter viewAdapter) {
        View viewToggleMessageCompanion = viewAdapter.ToggleMessageCompanion();
        if (viewToggleMessageCompanion == null) {
            return false;
        }
        viewToggleMessageCompanion.clearAnimation();
        viewToggleMessageCompanion.startAnimation(this.IsEnabledMessage.FlutterError(viewToggleMessageCompanion.getContext()));
        return false;
    }
}
