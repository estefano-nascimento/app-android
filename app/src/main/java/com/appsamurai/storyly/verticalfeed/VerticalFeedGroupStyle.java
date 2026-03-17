package com.appsamurai.storyly.verticalfeed;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ:\u0010\u0010\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroupStyle;", "", "", "", "borderUnseenColors", "textUnseenColor", "Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroupBadgeStyle;", "badge", "<init>", "(Ljava/util/List;Ljava/lang/Integer;Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroupBadgeStyle;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/Integer;", "component3", "()Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroupBadgeStyle;", "copy", "(Ljava/util/List;Ljava/lang/Integer;Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroupBadgeStyle;)Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroupStyle;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getBorderUnseenColors", "Ljava/lang/Integer;", "getTextUnseenColor", "Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroupBadgeStyle;", "getBadge"}, k = 1, mv = {1, 5, 1})
public final /* data */ class VerticalFeedGroupStyle {
    private final VerticalFeedGroupBadgeStyle badge;
    private final List<Integer> borderUnseenColors;
    private final Integer textUnseenColor;

    public VerticalFeedGroupStyle(List<Integer> list, Integer num, VerticalFeedGroupBadgeStyle verticalFeedGroupBadgeStyle) {
        this.borderUnseenColors = list;
        this.textUnseenColor = num;
        this.badge = verticalFeedGroupBadgeStyle;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VerticalFeedGroupStyle(borderUnseenColors=");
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
        VerticalFeedGroupBadgeStyle verticalFeedGroupBadgeStyle = this.badge;
        return (((iHashCode * 31) + iHashCode2) * 31) + (verticalFeedGroupBadgeStyle != null ? verticalFeedGroupBadgeStyle.hashCode() : 0);
    }

    public final Integer getTextUnseenColor() {
        return this.textUnseenColor;
    }

    public final List<Integer> getBorderUnseenColors() {
        return this.borderUnseenColors;
    }

    public final VerticalFeedGroupBadgeStyle getBadge() {
        return this.badge;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerticalFeedGroupStyle)) {
            return false;
        }
        VerticalFeedGroupStyle verticalFeedGroupStyle = (VerticalFeedGroupStyle) other;
        return Intrinsics.areEqual(this.borderUnseenColors, verticalFeedGroupStyle.borderUnseenColors) && Intrinsics.areEqual(this.textUnseenColor, verticalFeedGroupStyle.textUnseenColor) && Intrinsics.areEqual(this.badge, verticalFeedGroupStyle.badge);
    }

    public final VerticalFeedGroupStyle copy(List<Integer> borderUnseenColors, Integer textUnseenColor, VerticalFeedGroupBadgeStyle badge) {
        return new VerticalFeedGroupStyle(borderUnseenColors, textUnseenColor, badge);
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final VerticalFeedGroupBadgeStyle getBadge() {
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
    public static /* synthetic */ VerticalFeedGroupStyle copy$default(VerticalFeedGroupStyle verticalFeedGroupStyle, List list, Integer num, VerticalFeedGroupBadgeStyle verticalFeedGroupBadgeStyle, int i, Object obj) {
        if ((i & 1) != 0) {
            list = verticalFeedGroupStyle.borderUnseenColors;
        }
        if ((i & 2) != 0) {
            num = verticalFeedGroupStyle.textUnseenColor;
        }
        if ((i & 4) != 0) {
            verticalFeedGroupBadgeStyle = verticalFeedGroupStyle.badge;
        }
        return verticalFeedGroupStyle.copy(list, num, verticalFeedGroupBadgeStyle);
    }
}
