package com.appsamurai.storyly.verticalfeed;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJL\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b!\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b$\u0010\r"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroupBadgeStyle;", "", "", "text", "", "textColor", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "", "endTime", MessagingConstants.ContentCard.UIKeys.TEMPLATE, "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "()Ljava/lang/Long;", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;)Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroupBadgeStyle;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "Ljava/lang/Integer;", "getTextColor", "getBackgroundColor", "Ljava/lang/Long;", "getEndTime", "getTemplate"}, k = 1, mv = {1, 5, 1})
public final /* data */ class VerticalFeedGroupBadgeStyle {
    private final Integer backgroundColor;
    private final Long endTime;
    private final String template;
    private final String text;
    private final Integer textColor;

    public VerticalFeedGroupBadgeStyle(String str, Integer num, Integer num2, Long l, String str2) {
        this.text = str;
        this.textColor = num;
        this.backgroundColor = num2;
        this.endTime = l;
        this.template = str2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VerticalFeedGroupBadgeStyle(text=");
        sb.append((Object) this.text);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", template=");
        sb.append((Object) this.template);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.text;
        int iHashCode = str == null ? 0 : str.hashCode();
        Integer num = this.textColor;
        int iHashCode2 = num == null ? 0 : num.hashCode();
        Integer num2 = this.backgroundColor;
        int iHashCode3 = num2 == null ? 0 : num2.hashCode();
        Long l = this.endTime;
        int iHashCode4 = l == null ? 0 : l.hashCode();
        String str2 = this.template;
        return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final Integer getTextColor() {
        return this.textColor;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTemplate() {
        return this.template;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final Integer getBackgroundColor() {
        return this.backgroundColor;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerticalFeedGroupBadgeStyle)) {
            return false;
        }
        VerticalFeedGroupBadgeStyle verticalFeedGroupBadgeStyle = (VerticalFeedGroupBadgeStyle) other;
        return Intrinsics.areEqual(this.text, verticalFeedGroupBadgeStyle.text) && Intrinsics.areEqual(this.textColor, verticalFeedGroupBadgeStyle.textColor) && Intrinsics.areEqual(this.backgroundColor, verticalFeedGroupBadgeStyle.backgroundColor) && Intrinsics.areEqual(this.endTime, verticalFeedGroupBadgeStyle.endTime) && Intrinsics.areEqual(this.template, verticalFeedGroupBadgeStyle.template);
    }

    public final VerticalFeedGroupBadgeStyle copy(String text, Integer textColor, Integer backgroundColor, Long endTime, String template) {
        return new VerticalFeedGroupBadgeStyle(text, textColor, backgroundColor, endTime, template);
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTemplate() {
        return this.template;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public static /* synthetic */ VerticalFeedGroupBadgeStyle copy$default(VerticalFeedGroupBadgeStyle verticalFeedGroupBadgeStyle, String str, Integer num, Integer num2, Long l, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = verticalFeedGroupBadgeStyle.text;
        }
        if ((i & 2) != 0) {
            num = verticalFeedGroupBadgeStyle.textColor;
        }
        Integer num3 = num;
        if ((i & 4) != 0) {
            num2 = verticalFeedGroupBadgeStyle.backgroundColor;
        }
        Integer num4 = num2;
        if ((i & 8) != 0) {
            l = verticalFeedGroupBadgeStyle.endTime;
        }
        Long l2 = l;
        if ((i & 16) != 0) {
            str2 = verticalFeedGroupBadgeStyle.template;
        }
        return verticalFeedGroupBadgeStyle.copy(str, num3, num4, l2, str2);
    }
}
