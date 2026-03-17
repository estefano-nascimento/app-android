package com.appsamurai.storyly.verticalfeed.layer;

import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import androidx.core.view.ViewGroupKt;
import com.appsamurai.storyly.util.ui.l;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class g implements l.f {
    public final /* synthetic */ c a;

    public static final class a extends com.appsamurai.storyly.util.c {
        public final /* synthetic */ c a;

        public a(c cVar) {
            this.a = cVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            this.a.getOnDismissed$storyly_release().invoke();
        }
    }

    public g(c cVar) {
        this.a = cVar;
    }

    @Override // com.appsamurai.storyly.util.ui.l.f
    public final void a(float f, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "");
        View childAt = this.a.getChildAt(0);
        h hVar = childAt instanceof h ? (h) childAt : null;
        if (hVar == null) {
            return;
        }
        if (motionEvent.getRawX() - f <= this.a.getMeasuredWidth() * 0.35f) {
            Iterator<View> it = ViewGroupKt.IsEnabledMessageCompanion(this.a).iterator();
            while (it.hasNext()) {
                com.appsamurai.storyly.util.ui.a.a(it.next());
            }
            this.a.setHorizontalScrollActive$storyly_release(false);
            return;
        }
        Integer storylyCurrentIndex$storyly_release = this.a.getStorylyCurrentIndex$storyly_release();
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 0, (storylyCurrentIndex$storyly_release == null || storylyCurrentIndex$storyly_release.intValue() != this.a.getStories().size() + (-1)) ? this.a.getWidth() : 0.0f, 0, this.a.getHeight() / 2);
        scaleAnimation.setAnimationListener(new a(this.a));
        scaleAnimation.setDuration(200L);
        Unit unit = Unit.INSTANCE;
        hVar.startAnimation(scaleAnimation);
    }
}
