package com.appsamurai.storyly.storylypresenter.storylylayer;

import com.appsamurai.storyly.StoryComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: loaded from: classes4.dex */
public final class v1 extends Lambda implements Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, ? extends Unit>, Unit> {
    public final /* synthetic */ d0 a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function5
    public final Unit invoke(com.appsamurai.storyly.analytics.a aVar, com.appsamurai.storyly.data.q0 q0Var, StoryComponent storyComponent, JsonObject jsonObject, Function1<? super Boolean, ? extends Unit> function1) {
        com.appsamurai.storyly.analytics.a aVar2 = aVar;
        com.appsamurai.storyly.data.q0 q0Var2 = q0Var;
        StoryComponent storyComponent2 = storyComponent;
        JsonObject jsonObject2 = jsonObject;
        Function1<? super Boolean, ? extends Unit> function12 = function1;
        Intrinsics.checkNotNullParameter(aVar2, "");
        Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> onUserReaction$storyly_release = this.a.getOnUserReaction$storyly_release();
        if (onUserReaction$storyly_release != 0) {
            onUserReaction$storyly_release.invoke(aVar2, q0Var2, storyComponent2, jsonObject2, function12);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(d0 d0Var) {
        super(5);
        this.a = d0Var;
    }
}
