package com.appsamurai.storyly.verticalfeed.core;

import com.appsamurai.storyly.storylylist.g0;
import com.appsamurai.storyly.verticalfeed.config.StorylyVerticalFeedConfig;
import com.appsamurai.storyly.verticalfeed.reelslist.o;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
public final class j extends Lambda implements Function2<g0, Boolean, Boolean> {
    public final /* synthetic */ STRVerticalFeedView a;

    @Override // kotlin.jvm.functions.Function2
    public final Boolean invoke(g0 g0Var, Boolean bool) {
        g0 g0Var2 = g0Var;
        if (StringsKt.isBlank(this.a.getStorylyVerticalFeedInit().getStorylyId())) {
            return Boolean.FALSE;
        }
        StorylyVerticalFeedConfig config = this.a.getStorylyVerticalFeedInit().getConfig();
        this.a.getStorylyVerticalFeedInit().getConfig().getStorylyStyle();
        Intrinsics.checkNotNullParameter(config, "");
        Intrinsics.checkNotNullParameter(config, "");
        com.appsamurai.storyly.verticalfeed.reelslist.d dVar = new com.appsamurai.storyly.verticalfeed.reelslist.d(config.getBar().getOrientation$storyly_release(), config.getBar().getSection$storyly_release(), config.getBar().getHorizontalPaddingBetweenItems$storyly_release(), config.getBar().getVerticalPaddingBetweenItems$storyly_release(), config.getBar().getVerticalEdgePadding$storyly_release(), config.getBar().getVerticalEdgePadding$storyly_release(), config.getBar().getHorizontalEdgePadding$storyly_release(), config.getBar().getHorizontalEdgePadding$storyly_release());
        Intrinsics.checkNotNullParameter(config, "");
        int iconHeight$storyly_release = config.getGroup().getIconHeight$storyly_release();
        int iconWidth$storyly_release = config.getGroup().getIconWidth$storyly_release();
        int iconBackgroundColor$storyly_release = config.getGroup().getIconBackgroundColor$storyly_release();
        String iconThematicImageLabel$storyly_release = config.getGroup().getIconThematicImageLabel$storyly_release();
        int iconCornerRadius$storyly_release = config.getGroup().getIconCornerRadius$storyly_release();
        Intrinsics.checkNotNullParameter(config, "");
        this.a.settings = new com.appsamurai.storyly.verticalfeed.reelslist.g(g0Var2, dVar, new com.appsamurai.storyly.verticalfeed.reelslist.e(iconHeight$storyly_release, iconWidth$storyly_release, iconBackgroundColor$storyly_release, iconThematicImageLabel$storyly_release, iconCornerRadius$storyly_release, new o(config.getGroup().getTypeface$storyly_release(), config.getGroup().isTitleVisible$storyly_release()), config.getGroup().getImpressionIcon$storyly_release(), config.getGroup().getLikeIcon$storyly_release(), config.getGroup().getTextColor$storyly_release(), config.getGroup().getMinImpressionCountToShowIcon$storyly_release(), config.getGroup().getMinLikeCountToShowIcon$storyly_release(), config.getGroup().getTypeIndicatorVisibility$storyly_release()));
        this.a.setupView();
        return Boolean.TRUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(STRVerticalFeedView sTRVerticalFeedView) {
        super(2);
        this.a = sTRVerticalFeedView;
    }
}
