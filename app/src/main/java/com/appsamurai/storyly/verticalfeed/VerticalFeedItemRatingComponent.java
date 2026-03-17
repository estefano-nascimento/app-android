package com.appsamurai.storyly.verticalfeed;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ:\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000eJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001e\u0010\u000b"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemRatingComponent;", "Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemComponent;", "", "id", "emojiCode", "", "rating", "customPayload", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemRatingComponent;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getEmojiCode", "I", "getRating", "getCustomPayload"}, k = 1, mv = {1, 5, 1})
public final /* data */ class VerticalFeedItemRatingComponent extends VerticalFeedItemComponent {
    private final String customPayload;
    private final String emojiCode;
    private final String id;
    private final int rating;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalFeedItemRatingComponent(String str, String str2, int i, String str3) {
        super(str, VerticalFeedItemComponentType.Rating, str3);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.id = str;
        this.emojiCode = str2;
        this.rating = i;
        this.customPayload = str3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VerticalFeedItemRatingComponent(id=");
        sb.append(getId());
        sb.append(", emojiCode=");
        sb.append(this.emojiCode);
        sb.append(", rating=");
        sb.append(this.rating);
        sb.append(", customPayload=");
        sb.append((Object) getCustomPayload());
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = getId().hashCode();
        int iHashCode2 = this.emojiCode.hashCode();
        return (((((iHashCode * 31) + iHashCode2) * 31) + this.rating) * 31) + (getCustomPayload() == null ? 0 : getCustomPayload().hashCode());
    }

    public final int getRating() {
        return this.rating;
    }

    @Override // com.appsamurai.storyly.verticalfeed.VerticalFeedItemComponent
    public final String getId() {
        return this.id;
    }

    public final String getEmojiCode() {
        return this.emojiCode;
    }

    @Override // com.appsamurai.storyly.verticalfeed.VerticalFeedItemComponent
    public final String getCustomPayload() {
        return this.customPayload;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerticalFeedItemRatingComponent)) {
            return false;
        }
        VerticalFeedItemRatingComponent verticalFeedItemRatingComponent = (VerticalFeedItemRatingComponent) other;
        return Intrinsics.areEqual(getId(), verticalFeedItemRatingComponent.getId()) && Intrinsics.areEqual(this.emojiCode, verticalFeedItemRatingComponent.emojiCode) && this.rating == verticalFeedItemRatingComponent.rating && Intrinsics.areEqual(getCustomPayload(), verticalFeedItemRatingComponent.getCustomPayload());
    }

    public final VerticalFeedItemRatingComponent copy(String id, String emojiCode, int rating, String customPayload) {
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(emojiCode, "");
        return new VerticalFeedItemRatingComponent(id, emojiCode, rating, customPayload);
    }

    public final String component4() {
        return getCustomPayload();
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRating() {
        return this.rating;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEmojiCode() {
        return this.emojiCode;
    }

    public final String component1() {
        return getId();
    }

    public static /* synthetic */ VerticalFeedItemRatingComponent copy$default(VerticalFeedItemRatingComponent verticalFeedItemRatingComponent, String str, String str2, int i, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = verticalFeedItemRatingComponent.getId();
        }
        if ((i2 & 2) != 0) {
            str2 = verticalFeedItemRatingComponent.emojiCode;
        }
        if ((i2 & 4) != 0) {
            i = verticalFeedItemRatingComponent.rating;
        }
        if ((i2 & 8) != 0) {
            str3 = verticalFeedItemRatingComponent.getCustomPayload();
        }
        return verticalFeedItemRatingComponent.copy(str, str2, i, str3);
    }
}
