package com.appsamurai.storyly;

import com.appsamurai.storyly.analytics.StorylyEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class q extends FunctionReferenceImpl implements Function4<StorylyEvent, StoryGroup, Story, StoryComponent, Unit> {
    @Override // kotlin.jvm.functions.Function4
    public final Unit invoke(StorylyEvent storylyEvent, StoryGroup storyGroup, Story story, StoryComponent storyComponent) {
        StorylyEvent storylyEvent2 = storylyEvent;
        Intrinsics.checkNotNullParameter(storylyEvent2, "");
        StorylyView.access$onStoryEvent((StorylyView) this.receiver, storylyEvent2, storyGroup, story, storyComponent);
        return Unit.INSTANCE;
    }

    public q(Object obj) {
        super(4, obj, StorylyView.class, "onStoryEvent", "onStoryEvent(Lcom/appsamurai/storyly/analytics/StorylyEvent;Lcom/appsamurai/storyly/StoryGroup;Lcom/appsamurai/storyly/Story;Lcom/appsamurai/storyly/StoryComponent;)V", 0);
    }
}
