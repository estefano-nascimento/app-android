package com.bumptech.glide.request.transition;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.transition.ViewPropertyTransition;

/* JADX INFO: loaded from: classes9.dex */
public class ViewPropertyAnimationFactory<R> implements TransitionFactory<R> {
    private ViewPropertyTransition<R> ColorUtilsCompanion;
    private final ViewPropertyTransition.Animator FlutterError;

    @Override // com.bumptech.glide.request.transition.TransitionFactory
    public final Transition<R> FlutterError(DataSource dataSource, boolean z) {
        if (dataSource == DataSource.MEMORY_CACHE || !z) {
            return NoTransition.ColorUtilsCompanion();
        }
        if (this.ColorUtilsCompanion == null) {
            this.ColorUtilsCompanion = new ViewPropertyTransition<>(this.FlutterError);
        }
        return this.ColorUtilsCompanion;
    }
}
