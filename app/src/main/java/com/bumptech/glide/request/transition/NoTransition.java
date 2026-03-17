package com.bumptech.glide.request.transition;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.transition.Transition;

/* JADX INFO: loaded from: classes4.dex */
public class NoTransition<R> implements Transition<R> {
    static final NoTransition<?> ColorUtilsCompanion = new NoTransition<>();
    private static final TransitionFactory<?> IsEnabledMessage = new NoAnimationFactory();

    @Override // com.bumptech.glide.request.transition.Transition
    public final boolean ColorUtilsCompanion(Object obj, Transition.ViewAdapter viewAdapter) {
        return false;
    }

    public static class NoAnimationFactory<R> implements TransitionFactory<R> {
        @Override // com.bumptech.glide.request.transition.TransitionFactory
        public final Transition<R> FlutterError(DataSource dataSource, boolean z) {
            return NoTransition.ColorUtilsCompanion;
        }
    }

    public static <R> TransitionFactory<R> ColorUtils() {
        return (TransitionFactory<R>) IsEnabledMessage;
    }

    public static <R> Transition<R> ColorUtilsCompanion() {
        return ColorUtilsCompanion;
    }
}
