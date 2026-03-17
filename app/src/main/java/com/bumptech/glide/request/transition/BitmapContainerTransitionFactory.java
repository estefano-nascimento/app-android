package com.bumptech.glide.request.transition;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.transition.Transition;

/* JADX INFO: loaded from: classes9.dex */
public abstract class BitmapContainerTransitionFactory<R> implements TransitionFactory<R> {
    private final TransitionFactory<Drawable> ColorUtilsCompanion;

    protected abstract Bitmap FlutterError(R r);

    @Override // com.bumptech.glide.request.transition.TransitionFactory
    public final Transition<R> FlutterError(DataSource dataSource, boolean z) {
        return new BitmapGlideAnimation(this.ColorUtilsCompanion.FlutterError(dataSource, z));
    }

    final class BitmapGlideAnimation implements Transition<R> {
        private final Transition<Drawable> FlutterError;

        BitmapGlideAnimation(Transition<Drawable> transition) {
            this.FlutterError = transition;
        }

        @Override // com.bumptech.glide.request.transition.Transition
        public final boolean ColorUtilsCompanion(R r, Transition.ViewAdapter viewAdapter) {
            return this.FlutterError.ColorUtilsCompanion(new BitmapDrawable(viewAdapter.ToggleMessageCompanion().getResources(), BitmapContainerTransitionFactory.this.FlutterError(r)), viewAdapter);
        }
    }
}
