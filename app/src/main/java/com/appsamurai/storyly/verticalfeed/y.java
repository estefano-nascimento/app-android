package com.appsamurai.storyly.verticalfeed;

import com.appsamurai.storyly.Story;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryGroup;
import com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedPresenterListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class y extends Lambda implements Function3<StoryGroup, Story, StoryComponent, Unit> {
    public final /* synthetic */ StorylyVerticalFeedPresenterView a;

    @Override // kotlin.jvm.functions.Function3
    public final Unit invoke(StoryGroup storyGroup, Story story, StoryComponent storyComponent) {
        StoryGroup storyGroup2 = storyGroup;
        Story story2 = story;
        StoryComponent storyComponent2 = storyComponent;
        Intrinsics.checkNotNullParameter(storyGroup2, "");
        Intrinsics.checkNotNullParameter(story2, "");
        Intrinsics.checkNotNullParameter(storyComponent2, "");
        StorylyVerticalFeedPresenterListener storylyVerticalFeedListener = this.a.getStorylyVerticalFeedListener();
        if (storylyVerticalFeedListener != null) {
            storylyVerticalFeedListener.verticalFeedUserInteracted(this.a, com.appsamurai.storyly.analytics.b.a(storyGroup2), com.appsamurai.storyly.analytics.b.a(story2), com.appsamurai.storyly.analytics.b.a(storyComponent2));
        }
        this.a.getReelsDataManager().a(storyComponent2, this.a.getStorylyGroupItems());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView) {
        super(3);
        this.a = storylyVerticalFeedPresenterView;
    }
}
