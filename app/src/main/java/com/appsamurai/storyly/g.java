package com.appsamurai.storyly;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends Lambda implements Function3<StoryGroup, Story, StoryComponent, Unit> {
    public final /* synthetic */ StorylyView a;

    @Override // kotlin.jvm.functions.Function3
    public final Unit invoke(StoryGroup storyGroup, Story story, StoryComponent storyComponent) {
        StoryGroup storyGroup2 = storyGroup;
        Story story2 = story;
        StoryComponent storyComponent2 = storyComponent;
        Intrinsics.checkNotNullParameter(storyGroup2, "");
        Intrinsics.checkNotNullParameter(story2, "");
        Intrinsics.checkNotNullParameter(storyComponent2, "");
        StorylyListener storylyListener = this.a.getStorylyListener();
        if (storylyListener != null) {
            storylyListener.storylyUserInteracted(this.a, storyGroup2, story2, storyComponent2);
        }
        com.appsamurai.storyly.data.managers.processing.g storylyDataManager = this.a.getStorylyDataManager();
        com.appsamurai.storyly.storylypresenter.b bVar = this.a.s;
        storylyDataManager.a(storyComponent2, bVar == null ? null : bVar.c());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(StorylyView storylyView) {
        super(3);
        this.a = storylyView;
    }
}
