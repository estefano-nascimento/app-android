package com.appsamurai.storyly.verticalfeed;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ0\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\t"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemPromoCodeComponent;", "Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemComponent;", "", "id", "text", "customPayload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemPromoCodeComponent;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getText", "getCustomPayload"}, k = 1, mv = {1, 5, 1})
public final /* data */ class VerticalFeedItemPromoCodeComponent extends VerticalFeedItemComponent {
    private final String customPayload;
    private final String id;
    private final String text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalFeedItemPromoCodeComponent(String str, String str2, String str3) {
        super(str, VerticalFeedItemComponentType.PromoCode, str3);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.id = str;
        this.text = str2;
        this.customPayload = str3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VerticalFeedItemPromoCodeComponent(id=");
        sb.append(getId());
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", customPayload=");
        sb.append((Object) getCustomPayload());
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = getId().hashCode();
        return (((iHashCode * 31) + this.text.hashCode()) * 31) + (getCustomPayload() == null ? 0 : getCustomPayload().hashCode());
    }

    public final String getText() {
        return this.text;
    }

    @Override // com.appsamurai.storyly.verticalfeed.VerticalFeedItemComponent
    public final String getId() {
        return this.id;
    }

    @Override // com.appsamurai.storyly.verticalfeed.VerticalFeedItemComponent
    public final String getCustomPayload() {
        return this.customPayload;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerticalFeedItemPromoCodeComponent)) {
            return false;
        }
        VerticalFeedItemPromoCodeComponent verticalFeedItemPromoCodeComponent = (VerticalFeedItemPromoCodeComponent) other;
        return Intrinsics.areEqual(getId(), verticalFeedItemPromoCodeComponent.getId()) && Intrinsics.areEqual(this.text, verticalFeedItemPromoCodeComponent.text) && Intrinsics.areEqual(getCustomPayload(), verticalFeedItemPromoCodeComponent.getCustomPayload());
    }

    public final VerticalFeedItemPromoCodeComponent copy(String id, String text, String customPayload) {
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(text, "");
        return new VerticalFeedItemPromoCodeComponent(id, text, customPayload);
    }

    public final String component3() {
        return getCustomPayload();
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final String component1() {
        return getId();
    }

    public static /* synthetic */ VerticalFeedItemPromoCodeComponent copy$default(VerticalFeedItemPromoCodeComponent verticalFeedItemPromoCodeComponent, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = verticalFeedItemPromoCodeComponent.getId();
        }
        if ((i & 2) != 0) {
            str2 = verticalFeedItemPromoCodeComponent.text;
        }
        if ((i & 4) != 0) {
            str3 = verticalFeedItemPromoCodeComponent.getCustomPayload();
        }
        return verticalFeedItemPromoCodeComponent.copy(str, str2, str3);
    }
}
