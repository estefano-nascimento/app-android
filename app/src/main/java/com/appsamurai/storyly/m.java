package com.appsamurai.storyly;

import com.appsamurai.storyly.storylylist.c0;
import com.appsamurai.storyly.storylylist.g0;
import com.appsamurai.storyly.storylylist.j;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
public final class m extends Lambda implements Function2<g0, Boolean, Boolean> {
    public final /* synthetic */ StorylyView a;

    @Override // kotlin.jvm.functions.Function2
    public final Boolean invoke(g0 g0Var, Boolean bool) {
        com.appsamurai.storyly.storylylist.n nVar;
        StorylyView storylyView;
        StorylyListener storylyListener;
        g0 g0Var2 = g0Var;
        boolean zBooleanValue = bool.booleanValue();
        if (StringsKt.isBlank(this.a.getStorylyInit().getStorylyId())) {
            return Boolean.FALSE;
        }
        com.appsamurai.storyly.storylylist.j jVarD = this.a.getStorylyInit().getConfig().getGroup().getGroupViewFactory$storyly_release() != null ? new j.a(this.a.getStorylyInit().getConfig(), null, null).d() : null;
        if (jVarD == null) {
            StorylyView storylyView2 = this.a;
            jVarD = new j.a(storylyView2.getStorylyInit().getConfig(), storylyView2.getStorylyInit().getConfig().getStorylyStyle(), g0Var2).d();
        }
        this.a.n = jVarD;
        this.a.setupView(zBooleanValue);
        g0 g0Var3 = jVarD.a;
        if (g0Var3 != null && (nVar = g0Var3.a) != null && (storylyListener = (storylyView = this.a).getStorylyListener()) != null) {
            storylyListener.storylySizeChanged(storylyView, new Pair<>(Integer.valueOf((int) nVar.a), Integer.valueOf((int) nVar.b)));
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(StorylyView storylyView, c0 c0Var) {
        super(2);
        this.a = storylyView;
    }
}
