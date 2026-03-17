package com.appsamurai.storyly.verticalfeed;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019J\u0010\u0010\u001e\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\nHÆ\u0003¢\u0006\u0004\b \u0010!J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b$\u0010!J\u0010\u0010%\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u0019J\u0010\u0010*\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b*\u0010!J¢\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0015\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b-\u0010\u0019J\u0010\u0010.\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b.\u0010\u001fJ\u001a\u00100\u001a\u00020\n2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b4\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b5\u0010\u0019R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00102\u001a\u0004\b6\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b7\u0010\u0019R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00108\u001a\u0004\b9\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010:\u001a\u0004\b;\u0010!R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010<\u001a\u0004\b=\u0010#R\u001a\u0010\u000f\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010:\u001a\u0004\b>\u0010!R\u001a\u0010\u0011\u001a\u00020\u00108\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010?\u001a\u0004\b@\u0010&R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010A\u001a\u0004\bB\u0010(R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00102\u001a\u0004\bC\u0010\u0019R\u001a\u0010\u0015\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010:\u001a\u0004\bD\u0010!"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroup;", "", "", "uniqueId", "title", "iconUrl", "iconVideoUrl", "iconVideoThumbnailUrl", "", FirebaseAnalytics.Param.INDEX, "", "seen", "", "Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItem;", "feedList", "pinned", "Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroupType;", "type", "Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroupStyle;", "style", "name", "nudge", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/util/List;ZLcom/appsamurai/storyly/verticalfeed/VerticalFeedGroupType;Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroupStyle;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()I", "component7", "()Z", "component8", "()Ljava/util/List;", "component9", "component10", "()Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroupType;", "component11", "()Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroupStyle;", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/util/List;ZLcom/appsamurai/storyly/verticalfeed/VerticalFeedGroupType;Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroupStyle;Ljava/lang/String;Z)Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroup;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUniqueId", "getTitle", "getIconUrl", "getIconVideoUrl", "getIconVideoThumbnailUrl", "I", "getIndex", "Z", "getSeen", "Ljava/util/List;", "getFeedList", "getPinned", "Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroupType;", "getType", "Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroupStyle;", "getStyle", "getName", "getNudge"}, k = 1, mv = {1, 5, 1})
public final /* data */ class VerticalFeedGroup {
    private final List<VerticalFeedItem> feedList;
    private final String iconUrl;
    private final String iconVideoThumbnailUrl;
    private final String iconVideoUrl;
    private final int index;
    private final String name;
    private final boolean nudge;
    private final boolean pinned;
    private final boolean seen;
    private final VerticalFeedGroupStyle style;
    private final String title;
    private final VerticalFeedGroupType type;
    private final String uniqueId;

    public VerticalFeedGroup(String str, String str2, String str3, String str4, String str5, int i, boolean z, List<VerticalFeedItem> list, boolean z2, VerticalFeedGroupType verticalFeedGroupType, VerticalFeedGroupStyle verticalFeedGroupStyle, String str6, boolean z3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(verticalFeedGroupType, "");
        this.uniqueId = str;
        this.title = str2;
        this.iconUrl = str3;
        this.iconVideoUrl = str4;
        this.iconVideoThumbnailUrl = str5;
        this.index = i;
        this.seen = z;
        this.feedList = list;
        this.pinned = z2;
        this.type = verticalFeedGroupType;
        this.style = verticalFeedGroupStyle;
        this.name = str6;
        this.nudge = z3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VerticalFeedGroup(uniqueId=");
        sb.append(this.uniqueId);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", iconUrl=");
        sb.append((Object) this.iconUrl);
        sb.append(", iconVideoUrl=");
        sb.append((Object) this.iconVideoUrl);
        sb.append(", iconVideoThumbnailUrl=");
        sb.append((Object) this.iconVideoThumbnailUrl);
        sb.append(", index=");
        sb.append(this.index);
        sb.append(", seen=");
        sb.append(this.seen);
        sb.append(", feedList=");
        sb.append(this.feedList);
        sb.append(", pinned=");
        sb.append(this.pinned);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", style=");
        sb.append(this.style);
        sb.append(", name=");
        sb.append((Object) this.name);
        sb.append(", nudge=");
        sb.append(this.nudge);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [int] */
    /* JADX WARN: Type inference failed for: r8v2 */
    public final int hashCode() {
        int iHashCode = this.uniqueId.hashCode();
        int iHashCode2 = this.title.hashCode();
        String str = this.iconUrl;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        String str2 = this.iconVideoUrl;
        int iHashCode4 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.iconVideoThumbnailUrl;
        int iHashCode5 = str3 == null ? 0 : str3.hashCode();
        int i = this.index;
        boolean z = this.seen;
        ?? r7 = z;
        if (z) {
            r7 = 1;
        }
        int iHashCode6 = this.feedList.hashCode();
        boolean z2 = this.pinned;
        ?? r10 = z2;
        if (z2) {
            r10 = 1;
        }
        int iHashCode7 = this.type.hashCode();
        VerticalFeedGroupStyle verticalFeedGroupStyle = this.style;
        int iHashCode8 = verticalFeedGroupStyle == null ? 0 : verticalFeedGroupStyle.hashCode();
        String str4 = this.name;
        int iHashCode9 = str4 != null ? str4.hashCode() : 0;
        boolean z3 = this.nudge;
        return (((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + i) * 31) + r7) * 31) + iHashCode6) * 31) + r10) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + (z3 ? 1 : z3);
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public final VerticalFeedGroupType getType() {
        return this.type;
    }

    public final String getTitle() {
        return this.title;
    }

    public final VerticalFeedGroupStyle getStyle() {
        return this.style;
    }

    public final boolean getSeen() {
        return this.seen;
    }

    public final boolean getPinned() {
        return this.pinned;
    }

    public final boolean getNudge() {
        return this.nudge;
    }

    public final String getName() {
        return this.name;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getIconVideoUrl() {
        return this.iconVideoUrl;
    }

    public final String getIconVideoThumbnailUrl() {
        return this.iconVideoThumbnailUrl;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final List<VerticalFeedItem> getFeedList() {
        return this.feedList;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerticalFeedGroup)) {
            return false;
        }
        VerticalFeedGroup verticalFeedGroup = (VerticalFeedGroup) other;
        return Intrinsics.areEqual(this.uniqueId, verticalFeedGroup.uniqueId) && Intrinsics.areEqual(this.title, verticalFeedGroup.title) && Intrinsics.areEqual(this.iconUrl, verticalFeedGroup.iconUrl) && Intrinsics.areEqual(this.iconVideoUrl, verticalFeedGroup.iconVideoUrl) && Intrinsics.areEqual(this.iconVideoThumbnailUrl, verticalFeedGroup.iconVideoThumbnailUrl) && this.index == verticalFeedGroup.index && this.seen == verticalFeedGroup.seen && Intrinsics.areEqual(this.feedList, verticalFeedGroup.feedList) && this.pinned == verticalFeedGroup.pinned && this.type == verticalFeedGroup.type && Intrinsics.areEqual(this.style, verticalFeedGroup.style) && Intrinsics.areEqual(this.name, verticalFeedGroup.name) && this.nudge == verticalFeedGroup.nudge;
    }

    public final VerticalFeedGroup copy(String uniqueId, String title, String iconUrl, String iconVideoUrl, String iconVideoThumbnailUrl, int index, boolean seen, List<VerticalFeedItem> feedList, boolean pinned, VerticalFeedGroupType type, VerticalFeedGroupStyle style, String name, boolean nudge) {
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(feedList, "");
        Intrinsics.checkNotNullParameter(type, "");
        return new VerticalFeedGroup(uniqueId, title, iconUrl, iconVideoUrl, iconVideoThumbnailUrl, index, seen, feedList, pinned, type, style, name, nudge);
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getPinned() {
        return this.pinned;
    }

    public final List<VerticalFeedItem> component8() {
        return this.feedList;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getSeen() {
        return this.seen;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIconVideoThumbnailUrl() {
        return this.iconVideoThumbnailUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIconVideoUrl() {
        return this.iconVideoUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getNudge() {
        return this.nudge;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final VerticalFeedGroupStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final VerticalFeedGroupType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUniqueId() {
        return this.uniqueId;
    }
}
