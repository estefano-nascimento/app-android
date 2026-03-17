package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.DefaultSpecialEffectsController;
import androidx.fragment.app.SpecialEffectsController;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationEffect$onCommit$1;", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "p0", "", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "onAnimationRepeat", "onAnimationStart"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DefaultSpecialEffectsController$AnimationEffect$onCommit$1 implements Animation.AnimationListener {
    final /* synthetic */ DefaultSpecialEffectsController.AnimationEffect ColorUtils;
    final /* synthetic */ SpecialEffectsController.Operation ColorUtilsCompanion;
    final /* synthetic */ ViewGroup FlutterError;
    final /* synthetic */ View IsEnabledMessageCompanion;

    DefaultSpecialEffectsController$AnimationEffect$onCommit$1(SpecialEffectsController.Operation operation, ViewGroup viewGroup, View view, DefaultSpecialEffectsController.AnimationEffect animationEffect) {
        this.ColorUtilsCompanion = operation;
        this.FlutterError = viewGroup;
        this.IsEnabledMessageCompanion = view;
        this.ColorUtils = animationEffect;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentManager.FlutterError(2);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        final ViewGroup viewGroup = this.FlutterError;
        final View view = this.IsEnabledMessageCompanion;
        final DefaultSpecialEffectsController.AnimationEffect animationEffect = this.ColorUtils;
        viewGroup.post(new Runnable() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$AnimationEffect$onCommit$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                DefaultSpecialEffectsController$AnimationEffect$onCommit$1.IsEnabledMessage(viewGroup, view, animationEffect);
            }
        });
        FragmentManager.FlutterError(2);
    }

    public static /* synthetic */ void IsEnabledMessage(ViewGroup viewGroup, View view, DefaultSpecialEffectsController.AnimationEffect animationEffect) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(animationEffect, "");
        viewGroup.endViewTransition(view);
        animationEffect.getColorUtilsCompanion().getColorUtilsCompanion().ColorUtilsCompanion(animationEffect);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation p0) {
        Intrinsics.checkNotNullParameter(p0, "");
    }
}
