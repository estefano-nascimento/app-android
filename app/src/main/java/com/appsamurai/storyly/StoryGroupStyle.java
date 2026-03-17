package com.appsamurai.storyly;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ:\u0010\u0010\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f"}, d2 = {"Lcom/appsamurai/storyly/StoryGroupStyle;", "", "", "", "borderUnseenColors", "textUnseenColor", "Lcom/appsamurai/storyly/StoryGroupBadgeStyle;", "badge", "<init>", "(Ljava/util/List;Ljava/lang/Integer;Lcom/appsamurai/storyly/StoryGroupBadgeStyle;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/Integer;", "component3", "()Lcom/appsamurai/storyly/StoryGroupBadgeStyle;", "copy", "(Ljava/util/List;Ljava/lang/Integer;Lcom/appsamurai/storyly/StoryGroupBadgeStyle;)Lcom/appsamurai/storyly/StoryGroupStyle;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getBorderUnseenColors", "Ljava/lang/Integer;", "getTextUnseenColor", "Lcom/appsamurai/storyly/StoryGroupBadgeStyle;", "getBadge"}, k = 1, mv = {1, 5, 1})
public final /* data */ class StoryGroupStyle {
    private final StoryGroupBadgeStyle badge;
    private final List<Integer> borderUnseenColors;
    private final Integer textUnseenColor;

    public StoryGroupStyle(List<Integer> list, Integer num, StoryGroupBadgeStyle storyGroupBadgeStyle) {
        this.borderUnseenColors = list;
        this.textUnseenColor = num;
        this.badge = storyGroupBadgeStyle;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StoryGroupStyle(borderUnseenColors=");
        sb.append(this.borderUnseenColors);
        sb.append(", textUnseenColor=");
        sb.append(this.textUnseenColor);
        sb.append(", badge=");
        sb.append(this.badge);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        List<Integer> list = this.borderUnseenColors;
        int iHashCode = list == null ? 0 : list.hashCode();
        Integer num = this.textUnseenColor;
        int iHashCode2 = num == null ? 0 : num.hashCode();
        StoryGroupBadgeStyle storyGroupBadgeStyle = this.badge;
        return (((iHashCode * 31) + iHashCode2) * 31) + (storyGroupBadgeStyle != null ? storyGroupBadgeStyle.hashCode() : 0);
    }

    public final Integer getTextUnseenColor() {
        return this.textUnseenColor;
    }

    public final List<Integer> getBorderUnseenColors() {
        return this.borderUnseenColors;
    }

    public final StoryGroupBadgeStyle getBadge() {
        return this.badge;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoryGroupStyle)) {
            return false;
        }
        StoryGroupStyle storyGroupStyle = (StoryGroupStyle) other;
        return Intrinsics.areEqual(this.borderUnseenColors, storyGroupStyle.borderUnseenColors) && Intrinsics.areEqual(this.textUnseenColor, storyGroupStyle.textUnseenColor) && Intrinsics.areEqual(this.badge, storyGroupStyle.badge);
    }

    public final StoryGroupStyle copy(List<Integer> borderUnseenColors, Integer textUnseenColor, StoryGroupBadgeStyle badge) {
        return new StoryGroupStyle(borderUnseenColors, textUnseenColor, badge);
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StoryGroupBadgeStyle getBadge() {
        return this.badge;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getTextUnseenColor() {
        return this.textUnseenColor;
    }

    public final List<Integer> component1() {
        return this.borderUnseenColors;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoryGroupStyle copy$default(StoryGroupStyle storyGroupStyle, List list, Integer num, StoryGroupBadgeStyle storyGroupBadgeStyle, int i, Object obj) {
        if ((i & 1) != 0) {
            list = storyGroupStyle.borderUnseenColors;
        }
        if ((i & 2) != 0) {
            num = storyGroupStyle.textUnseenColor;
        }
        if ((i & 4) != 0) {
            storyGroupBadgeStyle = storyGroupStyle.badge;
        }
        return storyGroupStyle.copy(list, num, storyGroupBadgeStyle);
    }
}
