package com.appsamurai.storyly.verticalfeed;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJJ\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0012J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\rR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b$\u0010\r"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemPollComponent;", "Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemComponent;", "", "id", "title", "", "options", "", "selectedOptionIndex", "customPayload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "()I", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemPollComponent;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getTitle", "Ljava/util/List;", "getOptions", "I", "getSelectedOptionIndex", "getCustomPayload"}, k = 1, mv = {1, 5, 1})
public final /* data */ class VerticalFeedItemPollComponent extends VerticalFeedItemComponent {
    private final String customPayload;
    private final String id;
    private final List<String> options;
    private final int selectedOptionIndex;
    private final String title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalFeedItemPollComponent(String str, String str2, List<String> list, int i, String str3) {
        super(str, VerticalFeedItemComponentType.Poll, str3);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.id = str;
        this.title = str2;
        this.options = list;
        this.selectedOptionIndex = i;
        this.customPayload = str3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VerticalFeedItemPollComponent(id=");
        sb.append(getId());
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", options=");
        sb.append(this.options);
        sb.append(", selectedOptionIndex=");
        sb.append(this.selectedOptionIndex);
        sb.append(", customPayload=");
        sb.append((Object) getCustomPayload());
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = getId().hashCode();
        int iHashCode2 = this.title.hashCode();
        int iHashCode3 = this.options.hashCode();
        return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + this.selectedOptionIndex) * 31) + (getCustomPayload() == null ? 0 : getCustomPayload().hashCode());
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getSelectedOptionIndex() {
        return this.selectedOptionIndex;
    }

    public final List<String> getOptions() {
        return this.options;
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
        if (!(other instanceof VerticalFeedItemPollComponent)) {
            return false;
        }
        VerticalFeedItemPollComponent verticalFeedItemPollComponent = (VerticalFeedItemPollComponent) other;
        return Intrinsics.areEqual(getId(), verticalFeedItemPollComponent.getId()) && Intrinsics.areEqual(this.title, verticalFeedItemPollComponent.title) && Intrinsics.areEqual(this.options, verticalFeedItemPollComponent.options) && this.selectedOptionIndex == verticalFeedItemPollComponent.selectedOptionIndex && Intrinsics.areEqual(getCustomPayload(), verticalFeedItemPollComponent.getCustomPayload());
    }

    public final VerticalFeedItemPollComponent copy(String id, String title, List<String> options, int selectedOptionIndex, String customPayload) {
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(options, "");
        return new VerticalFeedItemPollComponent(id, title, options, selectedOptionIndex, customPayload);
    }

    public final String component5() {
        return getCustomPayload();
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSelectedOptionIndex() {
        return this.selectedOptionIndex;
    }

    public final List<String> component3() {
        return this.options;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final String component1() {
        return getId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VerticalFeedItemPollComponent copy$default(VerticalFeedItemPollComponent verticalFeedItemPollComponent, String str, String str2, List list, int i, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = verticalFeedItemPollComponent.getId();
        }
        if ((i2 & 2) != 0) {
            str2 = verticalFeedItemPollComponent.title;
        }
        String str4 = str2;
        if ((i2 & 4) != 0) {
            list = verticalFeedItemPollComponent.options;
        }
        List list2 = list;
        if ((i2 & 8) != 0) {
            i = verticalFeedItemPollComponent.selectedOptionIndex;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            str3 = verticalFeedItemPollComponent.getCustomPayload();
        }
        return verticalFeedItemPollComponent.copy(str, str4, list2, i3, str3);
    }
}
