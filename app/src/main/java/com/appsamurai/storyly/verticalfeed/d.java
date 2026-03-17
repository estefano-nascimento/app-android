package com.appsamurai.storyly.verticalfeed;

import com.appsamurai.storyly.ad.StorylyAdViewListener;
import com.appsamurai.storyly.ad.StorylyAdViewProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends Lambda implements Function1<StorylyAdViewListener, Unit> {
    public final /* synthetic */ StorylyVerticalFeedPresenterView a;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(StorylyAdViewListener storylyAdViewListener) {
        StorylyAdViewListener storylyAdViewListener2 = storylyAdViewListener;
        Intrinsics.checkNotNullParameter(storylyAdViewListener2, "");
        StorylyAdViewProvider storylyVerticalFeedAdViewProvider = this.a.getStorylyVerticalFeedAdViewProvider();
        if (storylyVerticalFeedAdViewProvider != null) {
            storylyVerticalFeedAdViewProvider.onRequest(storylyAdViewListener2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView) {
        super(1);
        this.a = storylyVerticalFeedPresenterView;
    }
}
