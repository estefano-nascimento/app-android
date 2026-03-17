package com.appsamurai.storyly;

import com.appsamurai.storyly.analytics.StorylyEvent;
import io.ktor.http.ContentDisposition;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J/\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ=\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001f\u0010 J+\u0010$\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0!H\u0016¢\u0006\u0004\b$\u0010%"}, d2 = {"Lcom/appsamurai/storyly/StorylyListener;", "", "Lcom/appsamurai/storyly/StorylyView;", "storylyView", "Lcom/appsamurai/storyly/Story;", "story", "", "storylyActionClicked", "(Lcom/appsamurai/storyly/StorylyView;Lcom/appsamurai/storyly/Story;)V", "", "Lcom/appsamurai/storyly/StoryGroup;", "storyGroupList", "Lcom/appsamurai/storyly/StorylyDataSource;", "dataSource", "storylyLoaded", "(Lcom/appsamurai/storyly/StorylyView;Ljava/util/List;Lcom/appsamurai/storyly/StorylyDataSource;)V", "", "errorMessage", "storylyLoadFailed", "(Lcom/appsamurai/storyly/StorylyView;Ljava/lang/String;)V", "storylyStoryShown", "(Lcom/appsamurai/storyly/StorylyView;)V", "storylyStoryShowFailed", "storylyStoryDismissed", "storyGroup", "Lcom/appsamurai/storyly/StoryComponent;", "storyComponent", "storylyUserInteracted", "(Lcom/appsamurai/storyly/StorylyView;Lcom/appsamurai/storyly/StoryGroup;Lcom/appsamurai/storyly/Story;Lcom/appsamurai/storyly/StoryComponent;)V", "Lcom/appsamurai/storyly/analytics/StorylyEvent;", "event", "storylyEvent", "(Lcom/appsamurai/storyly/StorylyView;Lcom/appsamurai/storyly/analytics/StorylyEvent;Lcom/appsamurai/storyly/StoryGroup;Lcom/appsamurai/storyly/Story;Lcom/appsamurai/storyly/StoryComponent;)V", "Lkotlin/Pair;", "", ContentDisposition.Parameters.Size, "storylySizeChanged", "(Lcom/appsamurai/storyly/StorylyView;Lkotlin/Pair;)V"}, k = 1, mv = {1, 5, 1})
public interface StorylyListener {
    void storylyActionClicked(StorylyView storylyView, Story story);

    void storylyEvent(StorylyView storylyView, StorylyEvent event, StoryGroup storyGroup, Story story, StoryComponent storyComponent);

    void storylyLoadFailed(StorylyView storylyView, String errorMessage);

    void storylyLoaded(StorylyView storylyView, List<StoryGroup> storyGroupList, StorylyDataSource dataSource);

    void storylySizeChanged(StorylyView storylyView, Pair<Integer, Integer> size);

    void storylyStoryDismissed(StorylyView storylyView);

    void storylyStoryShowFailed(StorylyView storylyView, String errorMessage);

    void storylyStoryShown(StorylyView storylyView);

    void storylyUserInteracted(StorylyView storylyView, StoryGroup storyGroup, Story story, StoryComponent storyComponent);

    @Metadata(bv = {1, 0, 3}, d1 = {}, d2 = {}, k = 3, mv = {1, 5, 1})
    public static final class DefaultImpls {
        public static void storylyUserInteracted(StorylyListener storylyListener, StorylyView storylyView, StoryGroup storyGroup, Story story, StoryComponent storyComponent) {
            Intrinsics.checkNotNullParameter(storylyListener, "");
            Intrinsics.checkNotNullParameter(storylyView, "");
            Intrinsics.checkNotNullParameter(storyGroup, "");
            Intrinsics.checkNotNullParameter(story, "");
            Intrinsics.checkNotNullParameter(storyComponent, "");
        }

        public static void storylyStoryShown(StorylyListener storylyListener, StorylyView storylyView) {
            Intrinsics.checkNotNullParameter(storylyListener, "");
            Intrinsics.checkNotNullParameter(storylyView, "");
        }

        public static void storylyStoryShowFailed(StorylyListener storylyListener, StorylyView storylyView, String str) {
            Intrinsics.checkNotNullParameter(storylyListener, "");
            Intrinsics.checkNotNullParameter(storylyView, "");
            Intrinsics.checkNotNullParameter(str, "");
        }

        public static void storylyStoryDismissed(StorylyListener storylyListener, StorylyView storylyView) {
            Intrinsics.checkNotNullParameter(storylyListener, "");
            Intrinsics.checkNotNullParameter(storylyView, "");
        }

        public static void storylySizeChanged(StorylyListener storylyListener, StorylyView storylyView, Pair<Integer, Integer> pair) {
            Intrinsics.checkNotNullParameter(storylyListener, "");
            Intrinsics.checkNotNullParameter(storylyView, "");
            Intrinsics.checkNotNullParameter(pair, "");
        }

        public static void storylyLoaded(StorylyListener storylyListener, StorylyView storylyView, List<StoryGroup> list, StorylyDataSource storylyDataSource) {
            Intrinsics.checkNotNullParameter(storylyListener, "");
            Intrinsics.checkNotNullParameter(storylyView, "");
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(storylyDataSource, "");
        }

        public static void storylyLoadFailed(StorylyListener storylyListener, StorylyView storylyView, String str) {
            Intrinsics.checkNotNullParameter(storylyListener, "");
            Intrinsics.checkNotNullParameter(storylyView, "");
            Intrinsics.checkNotNullParameter(str, "");
        }

        public static void storylyEvent(StorylyListener storylyListener, StorylyView storylyView, StorylyEvent storylyEvent, StoryGroup storyGroup, Story story, StoryComponent storyComponent) {
            Intrinsics.checkNotNullParameter(storylyListener, "");
            Intrinsics.checkNotNullParameter(storylyView, "");
            Intrinsics.checkNotNullParameter(storylyEvent, "");
        }

        public static void storylyActionClicked(StorylyListener storylyListener, StorylyView storylyView, Story story) {
            Intrinsics.checkNotNullParameter(storylyListener, "");
            Intrinsics.checkNotNullParameter(storylyView, "");
            Intrinsics.checkNotNullParameter(story, "");
        }
    }
}
