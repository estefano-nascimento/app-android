package com.appsamurai.storyly.verticalfeed.listener;

import com.appsamurai.storyly.StorylyDataSource;
import com.appsamurai.storyly.analytics.VerticalFeedEvent;
import com.appsamurai.storyly.verticalfeed.VerticalFeedGroup;
import com.appsamurai.storyly.verticalfeed.VerticalFeedItem;
import com.appsamurai.storyly.verticalfeed.VerticalFeedItemComponent;
import com.appsamurai.storyly.verticalfeed.core.STRVerticalFeedView;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J/\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ=\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001f\u0010 "}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/listener/StorylyVerticalFeedListener;", "", "Lcom/appsamurai/storyly/verticalfeed/core/STRVerticalFeedView;", Promotion.ACTION_VIEW, "Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItem;", "feedItem", "", "verticalFeedActionClicked", "(Lcom/appsamurai/storyly/verticalfeed/core/STRVerticalFeedView;Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItem;)V", "", "Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroup;", "feedGroupList", "Lcom/appsamurai/storyly/StorylyDataSource;", "dataSource", "verticalFeedLoaded", "(Lcom/appsamurai/storyly/verticalfeed/core/STRVerticalFeedView;Ljava/util/List;Lcom/appsamurai/storyly/StorylyDataSource;)V", "", "errorMessage", "verticalFeedLoadFailed", "(Lcom/appsamurai/storyly/verticalfeed/core/STRVerticalFeedView;Ljava/lang/String;)V", "verticalFeedShown", "(Lcom/appsamurai/storyly/verticalfeed/core/STRVerticalFeedView;)V", "verticalFeedShowFailed", "verticalFeedDismissed", "feedGroup", "Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemComponent;", "feedItemComponent", "verticalFeedUserInteracted", "(Lcom/appsamurai/storyly/verticalfeed/core/STRVerticalFeedView;Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroup;Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItem;Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemComponent;)V", "Lcom/appsamurai/storyly/analytics/VerticalFeedEvent;", "event", "verticalFeedEvent", "(Lcom/appsamurai/storyly/verticalfeed/core/STRVerticalFeedView;Lcom/appsamurai/storyly/analytics/VerticalFeedEvent;Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroup;Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItem;Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemComponent;)V"}, k = 1, mv = {1, 5, 1})
public interface StorylyVerticalFeedListener {
    void verticalFeedActionClicked(STRVerticalFeedView view, VerticalFeedItem feedItem);

    void verticalFeedDismissed(STRVerticalFeedView view);

    void verticalFeedEvent(STRVerticalFeedView view, VerticalFeedEvent event, VerticalFeedGroup feedGroup, VerticalFeedItem feedItem, VerticalFeedItemComponent feedItemComponent);

    void verticalFeedLoadFailed(STRVerticalFeedView view, String errorMessage);

    void verticalFeedLoaded(STRVerticalFeedView view, List<VerticalFeedGroup> feedGroupList, StorylyDataSource dataSource);

    void verticalFeedShowFailed(STRVerticalFeedView view, String errorMessage);

    void verticalFeedShown(STRVerticalFeedView view);

    void verticalFeedUserInteracted(STRVerticalFeedView view, VerticalFeedGroup feedGroup, VerticalFeedItem feedItem, VerticalFeedItemComponent feedItemComponent);

    @Metadata(bv = {1, 0, 3}, d1 = {}, d2 = {}, k = 3, mv = {1, 5, 1})
    public static final class DefaultImpls {
        public static void verticalFeedUserInteracted(StorylyVerticalFeedListener storylyVerticalFeedListener, STRVerticalFeedView sTRVerticalFeedView, VerticalFeedGroup verticalFeedGroup, VerticalFeedItem verticalFeedItem, VerticalFeedItemComponent verticalFeedItemComponent) {
            Intrinsics.checkNotNullParameter(storylyVerticalFeedListener, "");
            Intrinsics.checkNotNullParameter(sTRVerticalFeedView, "");
            Intrinsics.checkNotNullParameter(verticalFeedGroup, "");
            Intrinsics.checkNotNullParameter(verticalFeedItem, "");
            Intrinsics.checkNotNullParameter(verticalFeedItemComponent, "");
        }

        public static void verticalFeedShown(StorylyVerticalFeedListener storylyVerticalFeedListener, STRVerticalFeedView sTRVerticalFeedView) {
            Intrinsics.checkNotNullParameter(storylyVerticalFeedListener, "");
            Intrinsics.checkNotNullParameter(sTRVerticalFeedView, "");
        }

        public static void verticalFeedShowFailed(StorylyVerticalFeedListener storylyVerticalFeedListener, STRVerticalFeedView sTRVerticalFeedView, String str) {
            Intrinsics.checkNotNullParameter(storylyVerticalFeedListener, "");
            Intrinsics.checkNotNullParameter(sTRVerticalFeedView, "");
            Intrinsics.checkNotNullParameter(str, "");
        }

        public static void verticalFeedLoaded(StorylyVerticalFeedListener storylyVerticalFeedListener, STRVerticalFeedView sTRVerticalFeedView, List<VerticalFeedGroup> list, StorylyDataSource storylyDataSource) {
            Intrinsics.checkNotNullParameter(storylyVerticalFeedListener, "");
            Intrinsics.checkNotNullParameter(sTRVerticalFeedView, "");
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(storylyDataSource, "");
        }

        public static void verticalFeedLoadFailed(StorylyVerticalFeedListener storylyVerticalFeedListener, STRVerticalFeedView sTRVerticalFeedView, String str) {
            Intrinsics.checkNotNullParameter(storylyVerticalFeedListener, "");
            Intrinsics.checkNotNullParameter(sTRVerticalFeedView, "");
            Intrinsics.checkNotNullParameter(str, "");
        }

        public static void verticalFeedEvent(StorylyVerticalFeedListener storylyVerticalFeedListener, STRVerticalFeedView sTRVerticalFeedView, VerticalFeedEvent verticalFeedEvent, VerticalFeedGroup verticalFeedGroup, VerticalFeedItem verticalFeedItem, VerticalFeedItemComponent verticalFeedItemComponent) {
            Intrinsics.checkNotNullParameter(storylyVerticalFeedListener, "");
            Intrinsics.checkNotNullParameter(sTRVerticalFeedView, "");
            Intrinsics.checkNotNullParameter(verticalFeedEvent, "");
        }

        public static void verticalFeedDismissed(StorylyVerticalFeedListener storylyVerticalFeedListener, STRVerticalFeedView sTRVerticalFeedView) {
            Intrinsics.checkNotNullParameter(storylyVerticalFeedListener, "");
            Intrinsics.checkNotNullParameter(sTRVerticalFeedView, "");
        }

        public static void verticalFeedActionClicked(StorylyVerticalFeedListener storylyVerticalFeedListener, STRVerticalFeedView sTRVerticalFeedView, VerticalFeedItem verticalFeedItem) {
            Intrinsics.checkNotNullParameter(storylyVerticalFeedListener, "");
            Intrinsics.checkNotNullParameter(sTRVerticalFeedView, "");
            Intrinsics.checkNotNullParameter(verticalFeedItem, "");
        }
    }
}
