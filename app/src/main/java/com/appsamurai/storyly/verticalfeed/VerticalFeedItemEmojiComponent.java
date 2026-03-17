package com.appsamurai.storyly.verticalfeed;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJ@\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0010J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b!\u0010\f"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemEmojiComponent;", "Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemComponent;", "", "id", "", "emojiCodes", "", "selectedEmojiIndex", "customPayload", "<init>", "(Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()I", "component4", "copy", "(Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemEmojiComponent;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Ljava/util/List;", "getEmojiCodes", "I", "getSelectedEmojiIndex", "getCustomPayload"}, k = 1, mv = {1, 5, 1})
public final /* data */ class VerticalFeedItemEmojiComponent extends VerticalFeedItemComponent {
    private final String customPayload;
    private final List<String> emojiCodes;
    private final String id;
    private final int selectedEmojiIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalFeedItemEmojiComponent(String str, List<String> list, int i, String str2) {
        super(str, VerticalFeedItemComponentType.Emoji, str2);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.id = str;
        this.emojiCodes = list;
        this.selectedEmojiIndex = i;
        this.customPayload = str2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VerticalFeedItemEmojiComponent(id=");
        sb.append(getId());
        sb.append(", emojiCodes=");
        sb.append(this.emojiCodes);
        sb.append(", selectedEmojiIndex=");
        sb.append(this.selectedEmojiIndex);
        sb.append(", customPayload=");
        sb.append((Object) getCustomPayload());
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = getId().hashCode();
        int iHashCode2 = this.emojiCodes.hashCode();
        return (((((iHashCode * 31) + iHashCode2) * 31) + this.selectedEmojiIndex) * 31) + (getCustomPayload() == null ? 0 : getCustomPayload().hashCode());
    }

    public final int getSelectedEmojiIndex() {
        return this.selectedEmojiIndex;
    }

    @Override // com.appsamurai.storyly.verticalfeed.VerticalFeedItemComponent
    public final String getId() {
        return this.id;
    }

    public final List<String> getEmojiCodes() {
        return this.emojiCodes;
    }

    @Override // com.appsamurai.storyly.verticalfeed.VerticalFeedItemComponent
    public final String getCustomPayload() {
        return this.customPayload;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerticalFeedItemEmojiComponent)) {
            return false;
        }
        VerticalFeedItemEmojiComponent verticalFeedItemEmojiComponent = (VerticalFeedItemEmojiComponent) other;
        return Intrinsics.areEqual(getId(), verticalFeedItemEmojiComponent.getId()) && Intrinsics.areEqual(this.emojiCodes, verticalFeedItemEmojiComponent.emojiCodes) && this.selectedEmojiIndex == verticalFeedItemEmojiComponent.selectedEmojiIndex && Intrinsics.areEqual(getCustomPayload(), verticalFeedItemEmojiComponent.getCustomPayload());
    }

    public final VerticalFeedItemEmojiComponent copy(String id, List<String> emojiCodes, int selectedEmojiIndex, String customPayload) {
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(emojiCodes, "");
        return new VerticalFeedItemEmojiComponent(id, emojiCodes, selectedEmojiIndex, customPayload);
    }

    public final String component4() {
        return getCustomPayload();
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSelectedEmojiIndex() {
        return this.selectedEmojiIndex;
    }

    public final List<String> component2() {
        return this.emojiCodes;
    }

    public final String component1() {
        return getId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VerticalFeedItemEmojiComponent copy$default(VerticalFeedItemEmojiComponent verticalFeedItemEmojiComponent, String str, List list, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = verticalFeedItemEmojiComponent.getId();
        }
        if ((i2 & 2) != 0) {
            list = verticalFeedItemEmojiComponent.emojiCodes;
        }
        if ((i2 & 4) != 0) {
            i = verticalFeedItemEmojiComponent.selectedEmojiIndex;
        }
        if ((i2 & 8) != 0) {
            str2 = verticalFeedItemEmojiComponent.getCustomPayload();
        }
        return verticalFeedItemEmojiComponent.copy(str, list, i, str2);
    }
}
