package com.appsamurai.storyly.verticalfeed;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0018\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000eJZ\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0015J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u000eR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010\u0013R\u001a\u0010\t\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010\u0015R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b)\u0010\u000e"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemImageQuizComponent;", "Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemComponent;", "", "id", "title", "", "options", "", "rightAnswerIndex", "selectedOptionIndex", "customPayload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;ILjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "()Ljava/lang/Integer;", "component5", "()I", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;ILjava/lang/String;)Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemImageQuizComponent;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getTitle", "Ljava/util/List;", "getOptions", "Ljava/lang/Integer;", "getRightAnswerIndex", "I", "getSelectedOptionIndex", "getCustomPayload"}, k = 1, mv = {1, 5, 1})
public final /* data */ class VerticalFeedItemImageQuizComponent extends VerticalFeedItemComponent {
    private final String customPayload;
    private final String id;
    private final List<String> options;
    private final Integer rightAnswerIndex;
    private final int selectedOptionIndex;
    private final String title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalFeedItemImageQuizComponent(String str, String str2, List<String> list, Integer num, int i, String str3) {
        super(str, VerticalFeedItemComponentType.ImageQuiz, str3);
        Intrinsics.checkNotNullParameter(str, "");
        this.id = str;
        this.title = str2;
        this.options = list;
        this.rightAnswerIndex = num;
        this.selectedOptionIndex = i;
        this.customPayload = str3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VerticalFeedItemImageQuizComponent(id=");
        sb.append(getId());
        sb.append(", title=");
        sb.append((Object) this.title);
        sb.append(", options=");
        sb.append(this.options);
        sb.append(", rightAnswerIndex=");
        sb.append(this.rightAnswerIndex);
        sb.append(", selectedOptionIndex=");
        sb.append(this.selectedOptionIndex);
        sb.append(", customPayload=");
        sb.append((Object) getCustomPayload());
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = getId().hashCode();
        String str = this.title;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        List<String> list = this.options;
        int iHashCode3 = list == null ? 0 : list.hashCode();
        Integer num = this.rightAnswerIndex;
        int iHashCode4 = num == null ? 0 : num.hashCode();
        return (((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + this.selectedOptionIndex) * 31) + (getCustomPayload() != null ? getCustomPayload().hashCode() : 0);
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getSelectedOptionIndex() {
        return this.selectedOptionIndex;
    }

    public final Integer getRightAnswerIndex() {
        return this.rightAnswerIndex;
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
        if (!(other instanceof VerticalFeedItemImageQuizComponent)) {
            return false;
        }
        VerticalFeedItemImageQuizComponent verticalFeedItemImageQuizComponent = (VerticalFeedItemImageQuizComponent) other;
        return Intrinsics.areEqual(getId(), verticalFeedItemImageQuizComponent.getId()) && Intrinsics.areEqual(this.title, verticalFeedItemImageQuizComponent.title) && Intrinsics.areEqual(this.options, verticalFeedItemImageQuizComponent.options) && Intrinsics.areEqual(this.rightAnswerIndex, verticalFeedItemImageQuizComponent.rightAnswerIndex) && this.selectedOptionIndex == verticalFeedItemImageQuizComponent.selectedOptionIndex && Intrinsics.areEqual(getCustomPayload(), verticalFeedItemImageQuizComponent.getCustomPayload());
    }

    public final VerticalFeedItemImageQuizComponent copy(String id, String title, List<String> options, Integer rightAnswerIndex, int selectedOptionIndex, String customPayload) {
        Intrinsics.checkNotNullParameter(id, "");
        return new VerticalFeedItemImageQuizComponent(id, title, options, rightAnswerIndex, selectedOptionIndex, customPayload);
    }

    public final String component6() {
        return getCustomPayload();
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getSelectedOptionIndex() {
        return this.selectedOptionIndex;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getRightAnswerIndex() {
        return this.rightAnswerIndex;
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
    public static /* synthetic */ VerticalFeedItemImageQuizComponent copy$default(VerticalFeedItemImageQuizComponent verticalFeedItemImageQuizComponent, String str, String str2, List list, Integer num, int i, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = verticalFeedItemImageQuizComponent.getId();
        }
        if ((i2 & 2) != 0) {
            str2 = verticalFeedItemImageQuizComponent.title;
        }
        String str4 = str2;
        if ((i2 & 4) != 0) {
            list = verticalFeedItemImageQuizComponent.options;
        }
        List list2 = list;
        if ((i2 & 8) != 0) {
            num = verticalFeedItemImageQuizComponent.rightAnswerIndex;
        }
        Integer num2 = num;
        if ((i2 & 16) != 0) {
            i = verticalFeedItemImageQuizComponent.selectedOptionIndex;
        }
        int i3 = i;
        if ((i2 & 32) != 0) {
            str3 = verticalFeedItemImageQuizComponent.getCustomPayload();
        }
        return verticalFeedItemImageQuizComponent.copy(str, str4, list2, num2, i3, str3);
    }
}
