package com.appsamurai.storyly.verticalfeed.group;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class f {
    public final ViewGroup a;
    public final com.appsamurai.storyly.localization.a b;
    public com.appsamurai.storyly.databinding.c c;

    public f(ViewGroup viewGroup, com.appsamurai.storyly.localization.a aVar) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.a = viewGroup;
        this.b = aVar;
        com.appsamurai.storyly.databinding.c cVarA = com.appsamurai.storyly.databinding.c.a(LayoutInflater.from(viewGroup.getContext()));
        Intrinsics.checkNotNullExpressionValue(cVarA, "");
        this.c = cVarA;
        viewGroup.addView(cVarA.a());
    }

    public static final void a(f fVar, View view) {
        Intrinsics.checkNotNullParameter(fVar, "");
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(com.appsamurai.storyly.verticalfeed.core.a.SHOW, "");
        view.setVisibility(0);
    }

    public final void b(final View view) {
        Intrinsics.checkNotNullParameter(view, "");
        view.animate().cancel();
        view.animate().alpha(0.0f).setDuration(200L).withStartAction(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.f$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                f.a(this.f$0);
            }
        }).withEndAction(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.f$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                f.a(view);
            }
        });
    }

    public final void c(final View view) {
        Intrinsics.checkNotNullParameter(view, "");
        view.animate().cancel();
        view.animate().alpha(1.0f).setDuration(200L).withStartAction(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.f$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                f.a(this.f$0, view);
            }
        });
    }

    public static final void a(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "");
        Intrinsics.checkNotNullParameter(com.appsamurai.storyly.verticalfeed.core.a.HIDE, "");
    }

    public static final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        view.setVisibility(8);
    }

    public final void a(boolean z) {
        if (z) {
            c(this.a);
        } else {
            b(this.a);
        }
    }
}
