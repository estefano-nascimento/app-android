package br.com.xpinc.widgets.core.extensions;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006"}, d2 = {"Lbr/com/xpinc/widgets/core/extensions/ViewExtKt$changeAlpha$1;", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "p0", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "onAnimationStart"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ViewExtKt$changeAlpha$1 extends AnimatorListenerAdapter {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    final /* synthetic */ Function1<View, Unit> ColorUtils;
    final /* synthetic */ Function1<View, Unit> ColorUtilsCompanion;
    final /* synthetic */ View FlutterError;

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onAnimationEnd(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        super.onAnimationEnd(p0);
        Function1<View, Unit> function1 = this.ColorUtilsCompanion;
        if (function1 != null) {
            function1.invoke(this.FlutterError);
            int i3 = IsEnabledMessage + 53;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 64 / 0;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onAnimationStart(p0);
        Function1<View, Unit> function1 = this.ColorUtils;
        if (function1 != null) {
            int i2 = IsEnabledMessage + 115;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            function1.invoke(this.FlutterError);
        }
        int i4 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
