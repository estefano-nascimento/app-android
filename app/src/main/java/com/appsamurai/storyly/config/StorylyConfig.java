package com.appsamurai.storyly.config;

import com.appsamurai.storyly.StoryGroupListOrientation;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.config.styling.bar.StorylyBarStyling;
import com.appsamurai.storyly.config.styling.group.StorylyStoryGroupStyling;
import com.appsamurai.storyly.config.styling.story.StorylyStoryStyling;
import com.appsamurai.storyly.config.styling.story.a;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\u00020\f8\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019"}, d2 = {"Lcom/appsamurai/storyly/config/StorylyConfig;", "Lcom/appsamurai/storyly/config/STRConfig;", "Lcom/appsamurai/storyly/config/StorylyConfig$Builder;", "builder", "<init>", "(Lcom/appsamurai/storyly/config/StorylyConfig$Builder;)V", "Lcom/appsamurai/storyly/StoryGroupListOrientation;", "getOrientation$storyly_release", "()Lcom/appsamurai/storyly/StoryGroupListOrientation;", "Lcom/appsamurai/storyly/config/styling/story/StorylyStoryStyling;", "getStoryStyling$storyly_release", "()Lcom/appsamurai/storyly/config/styling/story/StorylyStoryStyling;", "Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling;", "group", "Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling;", "getGroup$storyly_release", "()Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling;", "setGroup$storyly_release", "(Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling;)V", "Lcom/appsamurai/storyly/config/styling/bar/StorylyBarStyling;", "bar", "Lcom/appsamurai/storyly/config/styling/bar/StorylyBarStyling;", "getBar$storyly_release", "()Lcom/appsamurai/storyly/config/styling/bar/StorylyBarStyling;", "setBar$storyly_release", "(Lcom/appsamurai/storyly/config/styling/bar/StorylyBarStyling;)V", "Builder"}, k = 1, mv = {1, 5, 1})
public final class StorylyConfig extends STRConfig {
    private StorylyBarStyling bar;
    private StorylyStoryGroupStyling group;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0011@\u0011X\u0090\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\u00020\u00048\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001e\u001a\u00020\u000b8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#"}, d2 = {"Lcom/appsamurai/storyly/config/StorylyConfig$Builder;", "Lcom/appsamurai/storyly/config/STRConfig$Builder;", "<init>", "()V", "Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling;", TtmlNode.TAG_STYLING, "setStoryGroupStyling", "(Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling;)Lcom/appsamurai/storyly/config/StorylyConfig$Builder;", "Lcom/appsamurai/storyly/config/styling/story/StorylyStoryStyling;", "setStoryStyling", "(Lcom/appsamurai/storyly/config/styling/story/StorylyStoryStyling;)Lcom/appsamurai/storyly/config/StorylyConfig$Builder;", "Lcom/appsamurai/storyly/config/styling/bar/StorylyBarStyling;", "setBarStyling", "(Lcom/appsamurai/storyly/config/styling/bar/StorylyBarStyling;)Lcom/appsamurai/storyly/config/StorylyConfig$Builder;", "Lcom/appsamurai/storyly/config/StorylyConfig;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/appsamurai/storyly/config/StorylyConfig;", "Lcom/appsamurai/storyly/config/styling/story/a;", "storyStyling", "Lcom/appsamurai/storyly/config/styling/story/a;", "getStoryStyling$storyly_release", "()Lcom/appsamurai/storyly/config/styling/story/a;", "setStoryStyling$storyly_release", "(Lcom/appsamurai/storyly/config/styling/story/a;)V", "groupStyling", "Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling;", "getGroupStyling$storyly_release", "()Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling;", "setGroupStyling$storyly_release", "(Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling;)V", "barStyling", "Lcom/appsamurai/storyly/config/styling/bar/StorylyBarStyling;", "getBarStyling$storyly_release", "()Lcom/appsamurai/storyly/config/styling/bar/StorylyBarStyling;", "setBarStyling$storyly_release", "(Lcom/appsamurai/storyly/config/styling/bar/StorylyBarStyling;)V"}, k = 1, mv = {1, 5, 1})
    public static final class Builder extends STRConfig.Builder<Builder> {
        private a storyStyling = new StorylyStoryStyling.Builder().build();
        private StorylyStoryGroupStyling groupStyling = new StorylyStoryGroupStyling.Builder().build();
        private StorylyBarStyling barStyling = new StorylyBarStyling.Builder().build();

        public final Builder setStoryStyling(StorylyStoryStyling storylyStoryStyling) {
            Intrinsics.checkNotNullParameter(storylyStoryStyling, "");
            setStoryStyling$storyly_release(storylyStoryStyling);
            return this;
        }

        @Override // com.appsamurai.storyly.config.STRConfig.Builder
        public final StorylyConfig build() {
            return new StorylyConfig(this);
        }

        @Override // com.appsamurai.storyly.config.STRConfig.Builder
        public final void setStoryStyling$storyly_release(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "");
            this.storyStyling = aVar;
        }

        public final Builder setStoryGroupStyling(StorylyStoryGroupStyling storylyStoryGroupStyling) {
            Intrinsics.checkNotNullParameter(storylyStoryGroupStyling, "");
            this.groupStyling = storylyStoryGroupStyling;
            return this;
        }

        public final void setGroupStyling$storyly_release(StorylyStoryGroupStyling storylyStoryGroupStyling) {
            Intrinsics.checkNotNullParameter(storylyStoryGroupStyling, "");
            this.groupStyling = storylyStoryGroupStyling;
        }

        public final void setBarStyling$storyly_release(StorylyBarStyling storylyBarStyling) {
            Intrinsics.checkNotNullParameter(storylyBarStyling, "");
            this.barStyling = storylyBarStyling;
        }

        public final Builder setBarStyling(StorylyBarStyling storylyBarStyling) {
            Intrinsics.checkNotNullParameter(storylyBarStyling, "");
            this.barStyling = storylyBarStyling;
            return this;
        }

        @Override // com.appsamurai.storyly.config.STRConfig.Builder
        /* JADX INFO: renamed from: getStoryStyling$storyly_release, reason: from getter */
        public final a getStoryStyling() {
            return this.storyStyling;
        }

        /* JADX INFO: renamed from: getGroupStyling$storyly_release, reason: from getter */
        public final StorylyStoryGroupStyling getGroupStyling() {
            return this.groupStyling;
        }

        /* JADX INFO: renamed from: getBarStyling$storyly_release, reason: from getter */
        public final StorylyBarStyling getBarStyling() {
            return this.barStyling;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StorylyConfig(Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "");
        this.group = builder.getGroupStyling();
        this.bar = builder.getBarStyling();
    }

    @Override // com.appsamurai.storyly.config.STRConfig
    public final StoryGroupListOrientation getOrientation$storyly_release() {
        return this.bar.getOrientation$storyly_release();
    }

    public final StorylyStoryStyling getStoryStyling$storyly_release() {
        a story = getStory();
        StorylyStoryStyling storylyStoryStyling = story instanceof StorylyStoryStyling ? (StorylyStoryStyling) story : null;
        return storylyStoryStyling == null ? new StorylyStoryStyling.Builder().build() : storylyStoryStyling;
    }

    public final void setGroup$storyly_release(StorylyStoryGroupStyling storylyStoryGroupStyling) {
        Intrinsics.checkNotNullParameter(storylyStoryGroupStyling, "");
        this.group = storylyStoryGroupStyling;
    }

    public final void setBar$storyly_release(StorylyBarStyling storylyBarStyling) {
        Intrinsics.checkNotNullParameter(storylyBarStyling, "");
        this.bar = storylyBarStyling;
    }

    /* JADX INFO: renamed from: getGroup$storyly_release, reason: from getter */
    public final StorylyStoryGroupStyling getGroup() {
        return this.group;
    }

    /* JADX INFO: renamed from: getBar$storyly_release, reason: from getter */
    public final StorylyBarStyling getBar() {
        return this.bar;
    }
}
