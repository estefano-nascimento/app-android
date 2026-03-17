package com.appsamurai.storyly.verticalfeed.config;

import com.appsamurai.storyly.StoryGroupListOrientation;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.config.styling.story.a;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.appsamurai.storyly.verticalfeed.config.bar.StorylyVerticalFeedBarStyling;
import com.appsamurai.storyly.verticalfeed.config.customization.StorylyVerticalFeedCustomization;
import com.appsamurai.storyly.verticalfeed.config.group.StorylyVerticalFeedGroupStyling;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001(B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\"\u001a\u0004\u0018\u00010!8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/config/StorylyVerticalFeedConfig;", "Lcom/appsamurai/storyly/config/STRConfig;", "Lcom/appsamurai/storyly/verticalfeed/config/StorylyVerticalFeedConfig$Builder;", "builder", "<init>", "(Lcom/appsamurai/storyly/verticalfeed/config/StorylyVerticalFeedConfig$Builder;)V", "Lcom/appsamurai/storyly/StoryGroupListOrientation;", "orientation", "", "setOrientation$storyly_release", "(Lcom/appsamurai/storyly/StoryGroupListOrientation;)V", "getOrientation$storyly_release", "()Lcom/appsamurai/storyly/StoryGroupListOrientation;", "Lcom/appsamurai/storyly/verticalfeed/config/customization/StorylyVerticalFeedCustomization;", "getVerticalFeedStyling$storyly_release", "()Lcom/appsamurai/storyly/verticalfeed/config/customization/StorylyVerticalFeedCustomization;", "", "hasSidebar$storyly_release", "()Z", "Lcom/appsamurai/storyly/verticalfeed/config/bar/StorylyVerticalFeedBarStyling;", "bar", "Lcom/appsamurai/storyly/verticalfeed/config/bar/StorylyVerticalFeedBarStyling;", "getBar$storyly_release", "()Lcom/appsamurai/storyly/verticalfeed/config/bar/StorylyVerticalFeedBarStyling;", "setBar$storyly_release", "(Lcom/appsamurai/storyly/verticalfeed/config/bar/StorylyVerticalFeedBarStyling;)V", "Lcom/appsamurai/storyly/verticalfeed/config/group/StorylyVerticalFeedGroupStyling;", "group", "Lcom/appsamurai/storyly/verticalfeed/config/group/StorylyVerticalFeedGroupStyling;", "getGroup$storyly_release", "()Lcom/appsamurai/storyly/verticalfeed/config/group/StorylyVerticalFeedGroupStyling;", "setGroup$storyly_release", "(Lcom/appsamurai/storyly/verticalfeed/config/group/StorylyVerticalFeedGroupStyling;)V", "", "maxItemCount", "Ljava/lang/Integer;", "getMaxItemCount$storyly_release", "()Ljava/lang/Integer;", "setMaxItemCount$storyly_release", "(Ljava/lang/Integer;)V", "Builder"}, k = 1, mv = {1, 5, 1})
public final class StorylyVerticalFeedConfig extends STRConfig {
    private StorylyVerticalFeedBarStyling bar;
    private StorylyVerticalFeedGroupStyling group;
    private Integer maxItemCount;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0011@\u0011X\u0090\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\u00020\u00048\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\"\u001a\u00020\b8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010(\u001a\u0004\u0018\u00010\u000e8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/config/StorylyVerticalFeedConfig$Builder;", "Lcom/appsamurai/storyly/config/STRConfig$Builder;", "<init>", "()V", "Lcom/appsamurai/storyly/verticalfeed/config/group/StorylyVerticalFeedGroupStyling;", TtmlNode.TAG_STYLING, "setVerticalFeedGroupStyling", "(Lcom/appsamurai/storyly/verticalfeed/config/group/StorylyVerticalFeedGroupStyling;)Lcom/appsamurai/storyly/verticalfeed/config/StorylyVerticalFeedConfig$Builder;", "Lcom/appsamurai/storyly/verticalfeed/config/bar/StorylyVerticalFeedBarStyling;", "setVerticalFeedBarStyling", "(Lcom/appsamurai/storyly/verticalfeed/config/bar/StorylyVerticalFeedBarStyling;)Lcom/appsamurai/storyly/verticalfeed/config/StorylyVerticalFeedConfig$Builder;", "Lcom/appsamurai/storyly/verticalfeed/config/customization/StorylyVerticalFeedCustomization;", "setVerticalFeedStyling", "(Lcom/appsamurai/storyly/verticalfeed/config/customization/StorylyVerticalFeedCustomization;)Lcom/appsamurai/storyly/verticalfeed/config/StorylyVerticalFeedConfig$Builder;", "", "count", "setMaxItemCount", "(I)Lcom/appsamurai/storyly/verticalfeed/config/StorylyVerticalFeedConfig$Builder;", "Lcom/appsamurai/storyly/verticalfeed/config/StorylyVerticalFeedConfig;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/appsamurai/storyly/verticalfeed/config/StorylyVerticalFeedConfig;", "Lcom/appsamurai/storyly/config/styling/story/a;", "storyStyling", "Lcom/appsamurai/storyly/config/styling/story/a;", "getStoryStyling$storyly_release", "()Lcom/appsamurai/storyly/config/styling/story/a;", "setStoryStyling$storyly_release", "(Lcom/appsamurai/storyly/config/styling/story/a;)V", "groupStyling", "Lcom/appsamurai/storyly/verticalfeed/config/group/StorylyVerticalFeedGroupStyling;", "getGroupStyling$storyly_release", "()Lcom/appsamurai/storyly/verticalfeed/config/group/StorylyVerticalFeedGroupStyling;", "setGroupStyling$storyly_release", "(Lcom/appsamurai/storyly/verticalfeed/config/group/StorylyVerticalFeedGroupStyling;)V", "barStyling", "Lcom/appsamurai/storyly/verticalfeed/config/bar/StorylyVerticalFeedBarStyling;", "getBarStyling$storyly_release", "()Lcom/appsamurai/storyly/verticalfeed/config/bar/StorylyVerticalFeedBarStyling;", "setBarStyling$storyly_release", "(Lcom/appsamurai/storyly/verticalfeed/config/bar/StorylyVerticalFeedBarStyling;)V", "maxItemCount", "Ljava/lang/Integer;", "getMaxItemCount$storyly_release", "()Ljava/lang/Integer;", "setMaxItemCount$storyly_release", "(Ljava/lang/Integer;)V"}, k = 1, mv = {1, 5, 1})
    public static final class Builder extends STRConfig.Builder<Builder> {
        private Integer maxItemCount;
        private a storyStyling = new StorylyVerticalFeedCustomization.Builder().build();
        private StorylyVerticalFeedGroupStyling groupStyling = new StorylyVerticalFeedGroupStyling.Builder().build();
        private StorylyVerticalFeedBarStyling barStyling = new StorylyVerticalFeedBarStyling.Builder().build();

        public final Builder setMaxItemCount(int count) {
            this.maxItemCount = Integer.valueOf(count);
            return this;
        }

        public final Builder setVerticalFeedStyling(StorylyVerticalFeedCustomization storylyVerticalFeedCustomization) {
            Intrinsics.checkNotNullParameter(storylyVerticalFeedCustomization, "");
            setStoryStyling$storyly_release(storylyVerticalFeedCustomization);
            return this;
        }

        @Override // com.appsamurai.storyly.config.STRConfig.Builder
        public final StorylyVerticalFeedConfig build() {
            return new StorylyVerticalFeedConfig(this);
        }

        public final Builder setVerticalFeedGroupStyling(StorylyVerticalFeedGroupStyling storylyVerticalFeedGroupStyling) {
            Intrinsics.checkNotNullParameter(storylyVerticalFeedGroupStyling, "");
            this.groupStyling = storylyVerticalFeedGroupStyling;
            return this;
        }

        public final Builder setVerticalFeedBarStyling(StorylyVerticalFeedBarStyling storylyVerticalFeedBarStyling) {
            Intrinsics.checkNotNullParameter(storylyVerticalFeedBarStyling, "");
            this.barStyling = storylyVerticalFeedBarStyling;
            return this;
        }

        @Override // com.appsamurai.storyly.config.STRConfig.Builder
        public final void setStoryStyling$storyly_release(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "");
            this.storyStyling = aVar;
        }

        public final void setMaxItemCount$storyly_release(Integer num) {
            this.maxItemCount = num;
        }

        public final void setGroupStyling$storyly_release(StorylyVerticalFeedGroupStyling storylyVerticalFeedGroupStyling) {
            Intrinsics.checkNotNullParameter(storylyVerticalFeedGroupStyling, "");
            this.groupStyling = storylyVerticalFeedGroupStyling;
        }

        public final void setBarStyling$storyly_release(StorylyVerticalFeedBarStyling storylyVerticalFeedBarStyling) {
            Intrinsics.checkNotNullParameter(storylyVerticalFeedBarStyling, "");
            this.barStyling = storylyVerticalFeedBarStyling;
        }

        @Override // com.appsamurai.storyly.config.STRConfig.Builder
        /* JADX INFO: renamed from: getStoryStyling$storyly_release, reason: from getter */
        public final a getStoryStyling() {
            return this.storyStyling;
        }

        /* JADX INFO: renamed from: getMaxItemCount$storyly_release, reason: from getter */
        public final Integer getMaxItemCount() {
            return this.maxItemCount;
        }

        /* JADX INFO: renamed from: getGroupStyling$storyly_release, reason: from getter */
        public final StorylyVerticalFeedGroupStyling getGroupStyling() {
            return this.groupStyling;
        }

        /* JADX INFO: renamed from: getBarStyling$storyly_release, reason: from getter */
        public final StorylyVerticalFeedBarStyling getBarStyling() {
            return this.barStyling;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StorylyVerticalFeedConfig(Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "");
        this.bar = builder.getBarStyling();
        this.group = builder.getGroupStyling();
        this.maxItemCount = builder.getMaxItemCount();
    }

    @Override // com.appsamurai.storyly.config.STRConfig
    public final StoryGroupListOrientation getOrientation$storyly_release() {
        return this.bar.getOrientation$storyly_release();
    }

    public final StorylyVerticalFeedCustomization getVerticalFeedStyling$storyly_release() {
        a story = getStory();
        StorylyVerticalFeedCustomization storylyVerticalFeedCustomization = story instanceof StorylyVerticalFeedCustomization ? (StorylyVerticalFeedCustomization) story : null;
        return storylyVerticalFeedCustomization == null ? new StorylyVerticalFeedCustomization.Builder().build() : storylyVerticalFeedCustomization;
    }

    public final boolean hasSidebar$storyly_release() {
        return getVerticalFeedStyling$storyly_release().getIsLikeButtonVisible() || getVerticalFeedStyling$storyly_release().getIsShareButtonVisible();
    }

    public final void setOrientation$storyly_release(StoryGroupListOrientation orientation) {
        Intrinsics.checkNotNullParameter(orientation, "");
        this.bar.setOrientation$storyly_release(orientation);
    }

    public final void setMaxItemCount$storyly_release(Integer num) {
        this.maxItemCount = num;
    }

    public final void setGroup$storyly_release(StorylyVerticalFeedGroupStyling storylyVerticalFeedGroupStyling) {
        Intrinsics.checkNotNullParameter(storylyVerticalFeedGroupStyling, "");
        this.group = storylyVerticalFeedGroupStyling;
    }

    public final void setBar$storyly_release(StorylyVerticalFeedBarStyling storylyVerticalFeedBarStyling) {
        Intrinsics.checkNotNullParameter(storylyVerticalFeedBarStyling, "");
        this.bar = storylyVerticalFeedBarStyling;
    }

    /* JADX INFO: renamed from: getMaxItemCount$storyly_release, reason: from getter */
    public final Integer getMaxItemCount() {
        return this.maxItemCount;
    }

    /* JADX INFO: renamed from: getGroup$storyly_release, reason: from getter */
    public final StorylyVerticalFeedGroupStyling getGroup() {
        return this.group;
    }

    /* JADX INFO: renamed from: getBar$storyly_release, reason: from getter */
    public final StorylyVerticalFeedBarStyling getBar() {
        return this.bar;
    }
}
