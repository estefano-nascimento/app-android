package com.appsamurai.storyly.verticalfeed.group;

import com.appsamurai.storyly.Story;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: loaded from: classes9.dex */
public final class n0 extends Lambda implements Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, ? extends Unit>, Unit> {
    public final /* synthetic */ g a;

    @Override // kotlin.jvm.functions.Function5
    public final Unit invoke(com.appsamurai.storyly.analytics.a aVar, com.appsamurai.storyly.data.q0 q0Var, StoryComponent storyComponent, JsonObject jsonObject, Function1<? super Boolean, ? extends Unit> function1) {
        com.appsamurai.storyly.analytics.a aVar2 = aVar;
        StoryComponent storyComponent2 = storyComponent;
        Intrinsics.checkNotNullParameter(aVar2, "");
        g gVar = this.a;
        com.appsamurai.storyly.analytics.f.a(gVar.a, aVar2, gVar.getStorylyGroupItem$storyly_release(), this.a.getStorylyItem(), q0Var, storyComponent2, jsonObject, function1, null, null, null, null, 1920);
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = this.a.getStorylyGroupItem$storyly_release();
        StoryGroup storyGroupE = storylyGroupItem$storyly_release == null ? null : storylyGroupItem$storyly_release.e();
        com.appsamurai.storyly.data.m0 storylyItem = this.a.getStorylyItem();
        Story storyB = storylyItem != null ? storylyItem.b() : null;
        if (storyGroupE != null && storyB != null && storyComponent2 != null) {
            this.a.getOnStoryLayerInteraction$storyly_release().invoke(storyGroupE, storyB, storyComponent2);
            this.a.b();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(g gVar) {
        super(5);
        this.a = gVar;
    }
}
