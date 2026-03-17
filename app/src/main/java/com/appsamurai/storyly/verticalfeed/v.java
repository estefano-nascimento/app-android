package com.appsamurai.storyly.verticalfeed;

import com.appsamurai.storyly.Story;
import com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedPresenterListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class v extends Lambda implements Function1<Story, Unit> {
    public final /* synthetic */ StorylyVerticalFeedPresenterView a;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Story story) {
        Story story2 = story;
        Intrinsics.checkNotNullParameter(story2, "");
        StorylyVerticalFeedPresenterListener storylyVerticalFeedListener = this.a.getStorylyVerticalFeedListener();
        if (storylyVerticalFeedListener != null) {
            storylyVerticalFeedListener.verticalFeedActionClicked(this.a, com.appsamurai.storyly.analytics.b.a(story2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView) {
        super(1);
        this.a = storylyVerticalFeedPresenterView;
    }
}
