package com.appsamurai.storyly.verticalfeed;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class n extends Lambda implements Function0<Unit> {
    public final /* synthetic */ StorylyVerticalFeedPresenterView a;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        if (this.a.getReelsTutorialView().getParent() != null) {
            com.appsamurai.storyly.verticalfeed.reelslist.p reelsTutorialView = this.a.getReelsTutorialView();
            reelsTutorialView.b.cancel();
            reelsTutorialView.b.removeAllListeners();
            this.a.getReelsTutorialView().animate().alpha(0.0f).setDuration(200L).setListener(new m(this.a));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView) {
        super(0);
        this.a = storylyVerticalFeedPresenterView;
    }
}
