package com.appsamurai.storyly;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends Lambda implements Function1<Story, Unit> {
    public final /* synthetic */ StorylyView a;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Story story) {
        Story story2 = story;
        Intrinsics.checkNotNullParameter(story2, "");
        StorylyListener storylyListener = this.a.getStorylyListener();
        if (storylyListener != null) {
            storylyListener.storylyActionClicked(this.a, story2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(StorylyView storylyView) {
        super(1);
        this.a = storylyView;
    }
}
