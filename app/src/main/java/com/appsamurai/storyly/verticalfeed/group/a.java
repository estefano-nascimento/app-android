package com.appsamurai.storyly.verticalfeed.group;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class a {
    public final ViewGroup a;
    public com.appsamurai.storyly.verticalfeed.core.a b;

    public a(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        this.a = viewGroup;
        this.b = com.appsamurai.storyly.verticalfeed.core.a.HIDE;
        com.appsamurai.storyly.databinding.b bVarA = com.appsamurai.storyly.databinding.b.a(LayoutInflater.from(viewGroup.getContext()));
        Intrinsics.checkNotNullExpressionValue(bVarA, "");
        viewGroup.addView(bVarA.a());
    }

    public final void a(boolean z) {
        if (z) {
            c(this.a);
        } else {
            b(this.a);
        }
    }

    public final void b(final View view) {
        Intrinsics.checkNotNullParameter(view, "");
        view.animate().cancel();
        view.animate().alpha(0.0f).setDuration(200L).withStartAction(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.a$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                a.a(this.f$0);
            }
        }).withEndAction(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.a$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                a.a(view);
            }
        });
    }

    public final void c(final View view) {
        Intrinsics.checkNotNullParameter(view, "");
        view.animate().cancel();
        view.animate().alpha(1.0f).setDuration(200L).withStartAction(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.a$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                a.a(this.f$0, view);
            }
        });
    }

    public static final void a(a aVar, View view) {
        Intrinsics.checkNotNullParameter(aVar, "");
        Intrinsics.checkNotNullParameter(view, "");
        com.appsamurai.storyly.verticalfeed.core.a aVar2 = com.appsamurai.storyly.verticalfeed.core.a.SHOW;
        Intrinsics.checkNotNullParameter(aVar2, "");
        aVar.b = aVar2;
        view.setVisibility(0);
    }

    public static final void a(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "");
        com.appsamurai.storyly.verticalfeed.core.a aVar2 = com.appsamurai.storyly.verticalfeed.core.a.HIDE;
        Intrinsics.checkNotNullParameter(aVar2, "");
        aVar.b = aVar2;
    }

    public static final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        view.setVisibility(8);
    }
}
