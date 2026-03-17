package com.appsamurai.storyly.verticalfeed.reelslist;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class q extends FrameLayout {
    public final g a;
    public com.appsamurai.storyly.databinding.j b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(ViewGroup viewGroup, g gVar) {
        super(viewGroup.getContext());
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(gVar, "");
        this.a = gVar;
        com.appsamurai.storyly.databinding.j jVarA = com.appsamurai.storyly.databinding.j.a(LayoutInflater.from(viewGroup.getContext()));
        Intrinsics.checkNotNullExpressionValue(jVarA, "");
        this.b = jVarA;
        viewGroup.addView(jVarA.a());
    }
}
