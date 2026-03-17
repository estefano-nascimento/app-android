package com.bumptech.glide.request.transition;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import com.bumptech.glide.request.transition.Transition;

/* JADX INFO: loaded from: classes4.dex */
public class DrawableCrossFadeTransition implements Transition<Drawable> {
    private final boolean ColorUtilsCompanion;
    private final int FlutterError;

    @Override // com.bumptech.glide.request.transition.Transition
    public final /* synthetic */ boolean ColorUtilsCompanion(Drawable drawable, Transition.ViewAdapter viewAdapter) {
        Drawable drawable2 = drawable;
        Drawable drawableIsEnabledMessageCompanion = viewAdapter.IsEnabledMessageCompanion();
        if (drawableIsEnabledMessageCompanion == null) {
            drawableIsEnabledMessageCompanion = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawableIsEnabledMessageCompanion, drawable2});
        transitionDrawable.setCrossFadeEnabled(this.ColorUtilsCompanion);
        transitionDrawable.startTransition(this.FlutterError);
        viewAdapter.IsEnabledMessageCompanion(transitionDrawable);
        return true;
    }

    public DrawableCrossFadeTransition(int i, boolean z) {
        this.FlutterError = i;
        this.ColorUtilsCompanion = z;
    }
}
