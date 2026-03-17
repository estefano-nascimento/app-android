package com.appsamurai.storyly.verticalfeed.config.bar;

import com.appsamurai.storyly.StoryGroupListOrientation;
import com.appsamurai.storyly.util.o;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001:\u0001.B=\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÂ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÂ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0002HÀ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÀ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0015\u001a\u00020\u0004HÀ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0010\u0010\u0016\u001a\u00020\u0004HÀ\u0003¢\u0006\u0004\b\u0016\u0010\u0010JP\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0010J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0003\u001a\u00020\u00028\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0013\"\u0004\b#\u0010$R\"\u0010\u0005\u001a\u00020\u00048\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0010\"\u0004\b'\u0010(R\"\u0010\u0006\u001a\u00020\u00048\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010%\u001a\u0004\b)\u0010\u0010\"\u0004\b*\u0010(R\"\u0010\u0007\u001a\u00020\u00048\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010%\u001a\u0004\b+\u0010\u0010\"\u0004\b,\u0010(R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010-R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\t\u0010-"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/config/bar/StorylyVerticalFeedBarStyling;", "", "Lcom/appsamurai/storyly/StoryGroupListOrientation;", "orientation", "", "section", "horizontalEdgePadding", "verticalEdgePadding", "horizontalPaddingBetweenItems", "verticalPaddingBetweenItems", "<init>", "(Lcom/appsamurai/storyly/StoryGroupListOrientation;IIILjava/lang/Integer;Ljava/lang/Integer;)V", "component5", "()Ljava/lang/Integer;", "component6", "getHorizontalPaddingBetweenItems$storyly_release", "()I", "getVerticalPaddingBetweenItems$storyly_release", "component1$storyly_release", "()Lcom/appsamurai/storyly/StoryGroupListOrientation;", "component2$storyly_release", "component3$storyly_release", "component4$storyly_release", "copy", "(Lcom/appsamurai/storyly/StoryGroupListOrientation;IIILjava/lang/Integer;Ljava/lang/Integer;)Lcom/appsamurai/storyly/verticalfeed/config/bar/StorylyVerticalFeedBarStyling;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/appsamurai/storyly/StoryGroupListOrientation;", "getOrientation$storyly_release", "setOrientation$storyly_release", "(Lcom/appsamurai/storyly/StoryGroupListOrientation;)V", "I", "getSection$storyly_release", "setSection$storyly_release", "(I)V", "getHorizontalEdgePadding$storyly_release", "setHorizontalEdgePadding$storyly_release", "getVerticalEdgePadding$storyly_release", "setVerticalEdgePadding$storyly_release", "Ljava/lang/Integer;", "Builder"}, k = 1, mv = {1, 5, 1})
public final /* data */ class StorylyVerticalFeedBarStyling {
    private int horizontalEdgePadding;
    private Integer horizontalPaddingBetweenItems;
    private StoryGroupListOrientation orientation;
    private int section;
    private int verticalEdgePadding;
    private Integer verticalPaddingBetweenItems;

    public StorylyVerticalFeedBarStyling(StoryGroupListOrientation storyGroupListOrientation, int i, int i2, int i3, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(storyGroupListOrientation, "");
        this.orientation = storyGroupListOrientation;
        this.section = i;
        this.horizontalEdgePadding = i2;
        this.verticalEdgePadding = i3;
        this.horizontalPaddingBetweenItems = num;
        this.verticalPaddingBetweenItems = num2;
    }

    public final int getHorizontalPaddingBetweenItems$storyly_release() {
        Integer num = this.horizontalPaddingBetweenItems;
        return num == null ? o.a((Number) 12) : num.intValue();
    }

    public final int getVerticalPaddingBetweenItems$storyly_release() {
        Integer num = this.verticalPaddingBetweenItems;
        return num == null ? o.a((Number) 12) : num.intValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyVerticalFeedBarStyling(orientation=");
        sb.append(this.orientation);
        sb.append(", section=");
        sb.append(this.section);
        sb.append(", horizontalEdgePadding=");
        sb.append(this.horizontalEdgePadding);
        sb.append(", verticalEdgePadding=");
        sb.append(this.verticalEdgePadding);
        sb.append(", horizontalPaddingBetweenItems=");
        sb.append(this.horizontalPaddingBetweenItems);
        sb.append(", verticalPaddingBetweenItems=");
        sb.append(this.verticalPaddingBetweenItems);
        sb.append(')');
        return sb.toString();
    }

    public final void setVerticalEdgePadding$storyly_release(int i) {
        this.verticalEdgePadding = i;
    }

    public final void setSection$storyly_release(int i) {
        this.section = i;
    }

    public final void setOrientation$storyly_release(StoryGroupListOrientation storyGroupListOrientation) {
        Intrinsics.checkNotNullParameter(storyGroupListOrientation, "");
        this.orientation = storyGroupListOrientation;
    }

    public final void setHorizontalEdgePadding$storyly_release(int i) {
        this.horizontalEdgePadding = i;
    }

    public final int hashCode() {
        int iHashCode = this.orientation.hashCode();
        int i = this.section;
        int i2 = this.horizontalEdgePadding;
        int i3 = this.verticalEdgePadding;
        Integer num = this.horizontalPaddingBetweenItems;
        int iHashCode2 = num == null ? 0 : num.hashCode();
        Integer num2 = this.verticalPaddingBetweenItems;
        return (((((((((iHashCode * 31) + i) * 31) + i2) * 31) + i3) * 31) + iHashCode2) * 31) + (num2 != null ? num2.hashCode() : 0);
    }

    public final int getVerticalEdgePadding$storyly_release() {
        return this.verticalEdgePadding;
    }

    public final int getSection$storyly_release() {
        return this.section;
    }

    public final StoryGroupListOrientation getOrientation$storyly_release() {
        return this.orientation;
    }

    public final int getHorizontalEdgePadding$storyly_release() {
        return this.horizontalEdgePadding;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StorylyVerticalFeedBarStyling)) {
            return false;
        }
        StorylyVerticalFeedBarStyling storylyVerticalFeedBarStyling = (StorylyVerticalFeedBarStyling) other;
        return this.orientation == storylyVerticalFeedBarStyling.orientation && this.section == storylyVerticalFeedBarStyling.section && this.horizontalEdgePadding == storylyVerticalFeedBarStyling.horizontalEdgePadding && this.verticalEdgePadding == storylyVerticalFeedBarStyling.verticalEdgePadding && Intrinsics.areEqual(this.horizontalPaddingBetweenItems, storylyVerticalFeedBarStyling.horizontalPaddingBetweenItems) && Intrinsics.areEqual(this.verticalPaddingBetweenItems, storylyVerticalFeedBarStyling.verticalPaddingBetweenItems);
    }

    public final StorylyVerticalFeedBarStyling copy(StoryGroupListOrientation orientation, int section, int horizontalEdgePadding, int verticalEdgePadding, Integer horizontalPaddingBetweenItems, Integer verticalPaddingBetweenItems) {
        Intrinsics.checkNotNullParameter(orientation, "");
        return new StorylyVerticalFeedBarStyling(orientation, section, horizontalEdgePadding, verticalEdgePadding, horizontalPaddingBetweenItems, verticalPaddingBetweenItems);
    }

    /* JADX INFO: renamed from: component4$storyly_release, reason: from getter */
    public final int getVerticalEdgePadding() {
        return this.verticalEdgePadding;
    }

    /* JADX INFO: renamed from: component3$storyly_release, reason: from getter */
    public final int getHorizontalEdgePadding() {
        return this.horizontalEdgePadding;
    }

    /* JADX INFO: renamed from: component2$storyly_release, reason: from getter */
    public final int getSection() {
        return this.section;
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0007J\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/config/bar/StorylyVerticalFeedBarStyling$Builder;", "", "<init>", "()V", "", "count", "setSection", "(I)Lcom/appsamurai/storyly/verticalfeed/config/bar/StorylyVerticalFeedBarStyling$Builder;", "padding", "setHorizontalEdgePadding", "setVerticalEdgePadding", "setHorizontalPaddingBetweenItems", "setVerticalPaddingBetweenItems", "Lcom/appsamurai/storyly/verticalfeed/config/bar/StorylyVerticalFeedBarStyling;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/appsamurai/storyly/verticalfeed/config/bar/StorylyVerticalFeedBarStyling;", "Lcom/appsamurai/storyly/StoryGroupListOrientation;", "orientation", "Lcom/appsamurai/storyly/StoryGroupListOrientation;", "section", "I", "horizontalEdgePadding", "verticalEdgePadding", "horizontalPaddingBetweenItems", "Ljava/lang/Integer;", "verticalPaddingBetweenItems"}, k = 1, mv = {1, 5, 1})
    public static final class Builder {
        private Integer horizontalPaddingBetweenItems;
        private Integer verticalPaddingBetweenItems;
        private StoryGroupListOrientation orientation = StoryGroupListOrientation.Horizontal;
        private int section = 1;
        private int horizontalEdgePadding = o.a((Number) 8);
        private int verticalEdgePadding = o.a((Number) 8);

        public final StorylyVerticalFeedBarStyling build() {
            return new StorylyVerticalFeedBarStyling(this.orientation, this.section, this.horizontalEdgePadding, this.verticalEdgePadding, this.horizontalPaddingBetweenItems, this.verticalPaddingBetweenItems);
        }

        public final Builder setHorizontalPaddingBetweenItems(int padding) {
            this.horizontalPaddingBetweenItems = Integer.valueOf(padding);
            return this;
        }

        public final Builder setVerticalPaddingBetweenItems(int padding) {
            this.verticalPaddingBetweenItems = Integer.valueOf(padding);
            return this;
        }

        public final Builder setVerticalEdgePadding(int padding) {
            this.verticalEdgePadding = padding;
            return this;
        }

        public final Builder setSection(int count) {
            this.section = count;
            return this;
        }

        public final Builder setHorizontalEdgePadding(int padding) {
            this.horizontalEdgePadding = padding;
            return this;
        }
    }

    /* JADX INFO: renamed from: component1$storyly_release, reason: from getter */
    public final StoryGroupListOrientation getOrientation() {
        return this.orientation;
    }

    public static /* synthetic */ StorylyVerticalFeedBarStyling copy$default(StorylyVerticalFeedBarStyling storylyVerticalFeedBarStyling, StoryGroupListOrientation storyGroupListOrientation, int i, int i2, int i3, Integer num, Integer num2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            storyGroupListOrientation = storylyVerticalFeedBarStyling.orientation;
        }
        if ((i4 & 2) != 0) {
            i = storylyVerticalFeedBarStyling.section;
        }
        int i5 = i;
        if ((i4 & 4) != 0) {
            i2 = storylyVerticalFeedBarStyling.horizontalEdgePadding;
        }
        int i6 = i2;
        if ((i4 & 8) != 0) {
            i3 = storylyVerticalFeedBarStyling.verticalEdgePadding;
        }
        int i7 = i3;
        if ((i4 & 16) != 0) {
            num = storylyVerticalFeedBarStyling.horizontalPaddingBetweenItems;
        }
        Integer num3 = num;
        if ((i4 & 32) != 0) {
            num2 = storylyVerticalFeedBarStyling.verticalPaddingBetweenItems;
        }
        return storylyVerticalFeedBarStyling.copy(storyGroupListOrientation, i5, i6, i7, num3, num2);
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    private final Integer getVerticalPaddingBetweenItems() {
        return this.verticalPaddingBetweenItems;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final Integer getHorizontalPaddingBetweenItems() {
        return this.horizontalPaddingBetweenItems;
    }
}
