package com.appsamurai.storyly.storylypresenter;

import android.content.pm.PackageManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r0 extends FunctionReferenceImpl implements Function1<com.appsamurai.storyly.storylypresenter.share.c, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(com.appsamurai.storyly.storylypresenter.share.c cVar) throws PackageManager.NameNotFoundException {
        com.appsamurai.storyly.storylypresenter.share.c cVar2 = cVar;
        Intrinsics.checkNotNullParameter(cVar2, "");
        m.a((m) this.receiver, cVar2);
        return Unit.INSTANCE;
    }

    public r0(Object obj) {
        super(1, obj, m.class, "shareStory", "shareStory(Lcom/appsamurai/storyly/storylypresenter/share/StoryShareType;)V", 0);
    }
}
