package com.appsamurai.storyly.verticalfeed;

import com.appsamurai.storyly.Story;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryGroup;
import com.appsamurai.storyly.analytics.StorylyEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class j extends FunctionReferenceImpl implements Function4<StorylyEvent, StoryGroup, Story, StoryComponent, Unit> {
    @Override // kotlin.jvm.functions.Function4
    public final Unit invoke(StorylyEvent storylyEvent, StoryGroup storyGroup, Story story, StoryComponent storyComponent) {
        StorylyEvent storylyEvent2 = storylyEvent;
        Intrinsics.checkNotNullParameter(storylyEvent2, "");
        StorylyVerticalFeedPresenterView.access$onVerticalFeedEvent((StorylyVerticalFeedPresenterView) this.receiver, storylyEvent2, storyGroup, story, storyComponent);
        return Unit.INSTANCE;
    }

    public j(Object obj) {
        super(4, obj, StorylyVerticalFeedPresenterView.class, "onVerticalFeedEvent", "onVerticalFeedEvent(Lcom/appsamurai/storyly/analytics/StorylyEvent;Lcom/appsamurai/storyly/StoryGroup;Lcom/appsamurai/storyly/Story;Lcom/appsamurai/storyly/StoryComponent;)V", 0);
    }
}
