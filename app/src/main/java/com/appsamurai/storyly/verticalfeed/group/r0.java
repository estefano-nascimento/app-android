package com.appsamurai.storyly.verticalfeed.group;

import android.content.Context;
import com.appsamurai.storyly.ShareType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class r0 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ g a;
    public final /* synthetic */ Context b;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        com.appsamurai.storyly.data.m0 storylyItem = this.a.getStorylyItem();
        ShareType shareType = storylyItem == null ? null : storylyItem.h;
        com.appsamurai.storyly.data.m0 storylyItem2 = this.a.getStorylyItem();
        com.appsamurai.storyly.storylypresenter.share.d dVar = new com.appsamurai.storyly.storylypresenter.share.d(shareType, storylyItem2 != null ? storylyItem2.j : null, this.b, this.a.b.getShare(), this.a.b.getLayoutDirection(), this.a.c);
        dVar.h = false;
        dVar.g = new q0(this.a);
        dVar.show();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(g gVar, Context context) {
        super(0);
        this.a = gVar;
        this.b = context;
    }
}
