package com.appsamurai.storyly.verticalfeed.reelslist;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class f {
    public final g a;
    public Pair<Integer, Integer> b;
    public final com.appsamurai.storyly.databinding.e c;

    public f(ViewGroup viewGroup, g gVar) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(gVar, "");
        this.a = gVar;
        com.appsamurai.storyly.databinding.e eVarA = com.appsamurai.storyly.databinding.e.a(LayoutInflater.from(viewGroup.getContext()));
        Intrinsics.checkNotNullExpressionValue(eVarA, "");
        this.c = eVarA;
        viewGroup.addView(eVarA.a());
    }

    public final void a(Pair<Integer, Integer> pair) {
        this.b = pair;
    }
}
