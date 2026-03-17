package com.bumptech.glide.request.transition;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.transition.ViewTransition;

/* JADX INFO: loaded from: classes9.dex */
public class ViewAnimationFactory<R> implements TransitionFactory<R> {
    private final ViewTransition.ViewTransitionAnimationFactory IsEnabledMessage;
    private Transition<R> IsEnabledMessageCompanion;

    @Override // com.bumptech.glide.request.transition.TransitionFactory
    public final Transition<R> FlutterError(DataSource dataSource, boolean z) {
        if (dataSource == DataSource.MEMORY_CACHE || !z) {
            return NoTransition.ColorUtilsCompanion();
        }
        if (this.IsEnabledMessageCompanion == null) {
            this.IsEnabledMessageCompanion = new ViewTransition(this.IsEnabledMessage);
        }
        return this.IsEnabledMessageCompanion;
    }

    static class ResourceViewTransitionAnimationFactory implements ViewTransition.ViewTransitionAnimationFactory {
        private final int IsEnabledMessageCompanion;

        @Override // com.bumptech.glide.request.transition.ViewTransition.ViewTransitionAnimationFactory
        public final Animation FlutterError(Context context) {
            return AnimationUtils.loadAnimation(context, this.IsEnabledMessageCompanion);
        }
    }

    static class ConcreteViewTransitionAnimationFactory implements ViewTransition.ViewTransitionAnimationFactory {
        private final Animation IsEnabledMessage;

        @Override // com.bumptech.glide.request.transition.ViewTransition.ViewTransitionAnimationFactory
        public final Animation FlutterError(Context context) {
            return this.IsEnabledMessage;
        }
    }
}
