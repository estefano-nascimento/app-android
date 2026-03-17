package com.appsamurai.storyly.config.styling.bar;

import com.appsamurai.storyly.StoryGroupListOrientation;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001'BE\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÀ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÀ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÀ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÀ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÀ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÀ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJX\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b#\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b$\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b%\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b&\u0010\u000f"}, d2 = {"Lcom/appsamurai/storyly/config/styling/bar/StorylyBarStyling;", "", "Lcom/appsamurai/storyly/StoryGroupListOrientation;", "orientation", "", "section", "horizontalEdgePadding", "verticalEdgePadding", "horizontalPaddingBetweenItems", "verticalPaddingBetweenItems", "<init>", "(Lcom/appsamurai/storyly/StoryGroupListOrientation;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "component1$storyly_release", "()Lcom/appsamurai/storyly/StoryGroupListOrientation;", "component2$storyly_release", "()Ljava/lang/Integer;", "component3$storyly_release", "component4$storyly_release", "component5$storyly_release", "component6$storyly_release", "copy", "(Lcom/appsamurai/storyly/StoryGroupListOrientation;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/appsamurai/storyly/config/styling/bar/StorylyBarStyling;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/appsamurai/storyly/StoryGroupListOrientation;", "getOrientation$storyly_release", "Ljava/lang/Integer;", "getSection$storyly_release", "getHorizontalEdgePadding$storyly_release", "getVerticalEdgePadding$storyly_release", "getHorizontalPaddingBetweenItems$storyly_release", "getVerticalPaddingBetweenItems$storyly_release", "Builder"}, k = 1, mv = {1, 5, 1})
public final /* data */ class StorylyBarStyling {
    private final Integer horizontalEdgePadding;
    private final Integer horizontalPaddingBetweenItems;
    private final StoryGroupListOrientation orientation;
    private final Integer section;
    private final Integer verticalEdgePadding;
    private final Integer verticalPaddingBetweenItems;

    public StorylyBarStyling(StoryGroupListOrientation storyGroupListOrientation, Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.orientation = storyGroupListOrientation;
        this.section = num;
        this.horizontalEdgePadding = num2;
        this.verticalEdgePadding = num3;
        this.horizontalPaddingBetweenItems = num4;
        this.verticalPaddingBetweenItems = num5;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyBarStyling(orientation=");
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

    public final int hashCode() {
        StoryGroupListOrientation storyGroupListOrientation = this.orientation;
        int iHashCode = storyGroupListOrientation == null ? 0 : storyGroupListOrientation.hashCode();
        Integer num = this.section;
        int iHashCode2 = num == null ? 0 : num.hashCode();
        Integer num2 = this.horizontalEdgePadding;
        int iHashCode3 = num2 == null ? 0 : num2.hashCode();
        Integer num3 = this.verticalEdgePadding;
        int iHashCode4 = num3 == null ? 0 : num3.hashCode();
        Integer num4 = this.horizontalPaddingBetweenItems;
        int iHashCode5 = num4 == null ? 0 : num4.hashCode();
        Integer num5 = this.verticalPaddingBetweenItems;
        return (((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + (num5 != null ? num5.hashCode() : 0);
    }

    public final Integer getVerticalPaddingBetweenItems$storyly_release() {
        return this.verticalPaddingBetweenItems;
    }

    public final Integer getVerticalEdgePadding$storyly_release() {
        return this.verticalEdgePadding;
    }

    public final Integer getSection$storyly_release() {
        return this.section;
    }

    public final StoryGroupListOrientation getOrientation$storyly_release() {
        return this.orientation;
    }

    public final Integer getHorizontalPaddingBetweenItems$storyly_release() {
        return this.horizontalPaddingBetweenItems;
    }

    public final Integer getHorizontalEdgePadding$storyly_release() {
        return this.horizontalEdgePadding;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StorylyBarStyling)) {
            return false;
        }
        StorylyBarStyling storylyBarStyling = (StorylyBarStyling) other;
        return this.orientation == storylyBarStyling.orientation && Intrinsics.areEqual(this.section, storylyBarStyling.section) && Intrinsics.areEqual(this.horizontalEdgePadding, storylyBarStyling.horizontalEdgePadding) && Intrinsics.areEqual(this.verticalEdgePadding, storylyBarStyling.verticalEdgePadding) && Intrinsics.areEqual(this.horizontalPaddingBetweenItems, storylyBarStyling.horizontalPaddingBetweenItems) && Intrinsics.areEqual(this.verticalPaddingBetweenItems, storylyBarStyling.verticalPaddingBetweenItems);
    }

    public final StorylyBarStyling copy(StoryGroupListOrientation orientation, Integer section, Integer horizontalEdgePadding, Integer verticalEdgePadding, Integer horizontalPaddingBetweenItems, Integer verticalPaddingBetweenItems) {
        return new StorylyBarStyling(orientation, section, horizontalEdgePadding, verticalEdgePadding, horizontalPaddingBetweenItems, verticalPaddingBetweenItems);
    }

    /* JADX INFO: renamed from: component6$storyly_release, reason: from getter */
    public final Integer getVerticalPaddingBetweenItems() {
        return this.verticalPaddingBetweenItems;
    }

    /* JADX INFO: renamed from: component5$storyly_release, reason: from getter */
    public final Integer getHorizontalPaddingBetweenItems() {
        return this.horizontalPaddingBetweenItems;
    }

    /* JADX INFO: renamed from: component4$storyly_release, reason: from getter */
    public final Integer getVerticalEdgePadding() {
        return this.verticalEdgePadding;
    }

    /* JADX INFO: renamed from: component3$storyly_release, reason: from getter */
    public final Integer getHorizontalEdgePadding() {
        return this.horizontalEdgePadding;
    }

    /* JADX INFO: renamed from: component2$storyly_release, reason: from getter */
    public final Integer getSection() {
        return this.section;
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u000bJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u000bJ\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016"}, d2 = {"Lcom/appsamurai/storyly/config/styling/bar/StorylyBarStyling$Builder;", "", "<init>", "()V", "Lcom/appsamurai/storyly/StoryGroupListOrientation;", "orientation", "setOrientation", "(Lcom/appsamurai/storyly/StoryGroupListOrientation;)Lcom/appsamurai/storyly/config/styling/bar/StorylyBarStyling$Builder;", "", "count", "setSection", "(I)Lcom/appsamurai/storyly/config/styling/bar/StorylyBarStyling$Builder;", "padding", "setHorizontalEdgePadding", "setVerticalEdgePadding", "setHorizontalPaddingBetweenItems", "setVerticalPaddingBetweenItems", "Lcom/appsamurai/storyly/config/styling/bar/StorylyBarStyling;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/appsamurai/storyly/config/styling/bar/StorylyBarStyling;", "Lcom/appsamurai/storyly/StoryGroupListOrientation;", "section", "Ljava/lang/Integer;", "horizontalEdgePadding", "verticalEdgePadding", "horizontalPaddingBetweenItems", "verticalPaddingBetweenItems"}, k = 1, mv = {1, 5, 1})
    public static final class Builder {
        private Integer horizontalEdgePadding;
        private Integer horizontalPaddingBetweenItems;
        private StoryGroupListOrientation orientation;
        private Integer section;
        private Integer verticalEdgePadding;
        private Integer verticalPaddingBetweenItems;

        public final StorylyBarStyling build() {
            return new StorylyBarStyling(this.orientation, this.section, this.horizontalEdgePadding, this.verticalEdgePadding, this.horizontalPaddingBetweenItems, this.verticalPaddingBetweenItems);
        }

        public final Builder setHorizontalEdgePadding(int padding) {
            this.horizontalEdgePadding = Integer.valueOf(padding);
            return this;
        }

        public final Builder setHorizontalPaddingBetweenItems(int padding) {
            this.horizontalPaddingBetweenItems = Integer.valueOf(padding);
            return this;
        }

        public final Builder setSection(int count) {
            this.section = Integer.valueOf(count);
            return this;
        }

        public final Builder setVerticalEdgePadding(int padding) {
            this.verticalEdgePadding = Integer.valueOf(padding);
            return this;
        }

        public final Builder setVerticalPaddingBetweenItems(int padding) {
            this.verticalPaddingBetweenItems = Integer.valueOf(padding);
            return this;
        }

        public final Builder setOrientation(StoryGroupListOrientation orientation) {
            Intrinsics.checkNotNullParameter(orientation, "");
            this.orientation = orientation;
            return this;
        }
    }

    /* JADX INFO: renamed from: component1$storyly_release, reason: from getter */
    public final StoryGroupListOrientation getOrientation() {
        return this.orientation;
    }

    public static /* synthetic */ StorylyBarStyling copy$default(StorylyBarStyling storylyBarStyling, StoryGroupListOrientation storyGroupListOrientation, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, int i, Object obj) {
        if ((i & 1) != 0) {
            storyGroupListOrientation = storylyBarStyling.orientation;
        }
        if ((i & 2) != 0) {
            num = storylyBarStyling.section;
        }
        Integer num6 = num;
        if ((i & 4) != 0) {
            num2 = storylyBarStyling.horizontalEdgePadding;
        }
        Integer num7 = num2;
        if ((i & 8) != 0) {
            num3 = storylyBarStyling.verticalEdgePadding;
        }
        Integer num8 = num3;
        if ((i & 16) != 0) {
            num4 = storylyBarStyling.horizontalPaddingBetweenItems;
        }
        Integer num9 = num4;
        if ((i & 32) != 0) {
            num5 = storylyBarStyling.verticalPaddingBetweenItems;
        }
        return storylyBarStyling.copy(storyGroupListOrientation, num6, num7, num8, num9, num5);
    }
}
