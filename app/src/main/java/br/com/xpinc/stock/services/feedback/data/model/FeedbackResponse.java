package br.com.xpinc.stock.services.feedback.data.model;

import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import br.com.xpinc.stock.services.feedback.domain.model.FeedbackType;
import br.com.xpinc.stock.services.feedback.domain.model.Link;
import br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem;
import com.google.firebase.dynamiclinks.DynamicLink;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0018\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019JN\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\u0013R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b+\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/services/feedback/data/model/FeedbackResponse;", "", "", "title", "description", "titleButton", "", "Lbr/com/xpinc/stock/services/list/data/model/TagAnalyticsItem;", "tagAnalytics", "Lbr/com/xpinc/stock/services/feedback/data/model/LinkResponse;", DynamicLink.Builder.KEY_LINK, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/stock/services/feedback/data/model/LinkResponse;)V", "Lbr/com/xpinc/stock/services/feedback/domain/model/FeedbackType;", "type", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "toDomain", "(Lbr/com/xpinc/stock/services/feedback/domain/model/FeedbackType;)Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "component5", "()Lbr/com/xpinc/stock/services/feedback/data/model/LinkResponse;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/stock/services/feedback/data/model/LinkResponse;)Lbr/com/xpinc/stock/services/feedback/data/model/FeedbackResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getTitleButton", "Ljava/util/List;", "getTagAnalytics", "Lbr/com/xpinc/stock/services/feedback/data/model/LinkResponse;", "getLink"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FeedbackResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String description;
    private final LinkResponse link;
    private final List<TagAnalyticsItem> tagAnalytics;
    private final String title;
    private final String titleButton;

    public FeedbackResponse(String str, String str2, String str3, List<TagAnalyticsItem> list, LinkResponse linkResponse) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.title = str;
        this.description = str2;
        this.titleButton = str3;
        this.tagAnalytics = list;
        this.link = linkResponse;
    }

    public static /* synthetic */ Feedback toDomain$default(FeedbackResponse feedbackResponse, FeedbackType feedbackType, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 23;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                feedbackType = FeedbackType.SUCCESS;
                int i4 = 90 / 0;
            } else {
                feedbackType = FeedbackType.SUCCESS;
            }
        }
        Feedback domain = feedbackResponse.toDomain(feedbackType);
        int i5 = IsEnabledMessageCompanion + 43;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return domain;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public final Feedback toDomain(FeedbackType type) {
        Link domain;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(type, "");
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(type, "");
        String str = this.title;
        String str2 = this.description;
        String str3 = this.titleButton;
        List<TagAnalyticsItem> list = this.tagAnalytics;
        LinkResponse linkResponse = this.link;
        if (linkResponse != null) {
            int i3 = IsEnabledMessageCompanion + 21;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            domain = linkResponse.toDomain();
        } else {
            domain = null;
        }
        Feedback feedback = new Feedback(type, str, str2, str3, list, domain);
        int i5 = FlutterError + 93;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return feedback;
        }
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.titleButton;
        List<TagAnalyticsItem> list = this.tagAnalytics;
        LinkResponse linkResponse = this.link;
        StringBuilder sb = new StringBuilder("FeedbackResponse(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", titleButton=");
        sb.append(str3);
        sb.append(", tagAnalytics=");
        sb.append(list);
        sb.append(", link=");
        sb.append(linkResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.title.hashCode();
        String str = this.description;
        int i2 = 0;
        if (str == null) {
            int i3 = FlutterError + 65;
            IsEnabledMessageCompanion = i3 % 128;
            iHashCode = i3 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
        }
        int iHashCode3 = this.titleButton.hashCode();
        List<TagAnalyticsItem> list = this.tagAnalytics;
        int iHashCode4 = list == null ? 0 : list.hashCode();
        LinkResponse linkResponse = this.link;
        if (linkResponse != null) {
            int i4 = IsEnabledMessageCompanion + 7;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            int iHashCode5 = linkResponse.hashCode();
            if (i5 == 0) {
                int i6 = 9 / 0;
            }
            i2 = iHashCode5;
        }
        return (((((((iHashCode2 * 31) + iHashCode) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + i2;
    }

    public final String getTitleButton() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.titleButton;
        int i5 = i2 + 121;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 26 / 0;
        }
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 73;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 113;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<TagAnalyticsItem> getTagAnalytics() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<TagAnalyticsItem> list = this.tagAnalytics;
        int i4 = i3 + 99;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final LinkResponse getLink() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 33;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        LinkResponse linkResponse = this.link;
        int i5 = i2 + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return linkResponse;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackResponse)) {
            int i2 = IsEnabledMessageCompanion + 119;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        FeedbackResponse feedbackResponse = (FeedbackResponse) other;
        if (!Intrinsics.areEqual(this.title, feedbackResponse.title) || !Intrinsics.areEqual(this.description, feedbackResponse.description) || !Intrinsics.areEqual(this.titleButton, feedbackResponse.titleButton)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.tagAnalytics, feedbackResponse.tagAnalytics)) {
            int i4 = IsEnabledMessageCompanion + 1;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.link, feedbackResponse.link)) {
            return false;
        }
        int i6 = IsEnabledMessageCompanion + 89;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 28 / 0;
        }
        return true;
    }

    public final FeedbackResponse copy(String title, String description, String titleButton, List<TagAnalyticsItem> tagAnalytics, LinkResponse link) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(titleButton, "");
        FeedbackResponse feedbackResponse = new FeedbackResponse(title, description, titleButton, tagAnalytics, link);
        int i2 = IsEnabledMessageCompanion + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return feedbackResponse;
    }

    public final LinkResponse component5() {
        LinkResponse linkResponse;
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            linkResponse = this.link;
            int i4 = 19 / 0;
        } else {
            linkResponse = this.link;
        }
        int i5 = i3 + 25;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return linkResponse;
        }
        throw null;
    }

    public final List<TagAnalyticsItem> component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<TagAnalyticsItem> list = this.tagAnalytics;
        int i5 = i3 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.titleButton;
        if (i3 == 0) {
            int i4 = 21 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 55;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 63;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 46 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeedbackResponse copy$default(FeedbackResponse feedbackResponse, String str, String str2, String str3, List list, LinkResponse linkResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 53;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        Object obj2 = null;
        if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            int i5 = i4 + 99;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                String str4 = feedbackResponse.title;
                obj2.hashCode();
                throw null;
            }
            str = feedbackResponse.title;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            str2 = feedbackResponse.description;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            int i6 = FlutterError + 5;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str3 = feedbackResponse.titleButton;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            int i8 = FlutterError + 7;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                List<TagAnalyticsItem> list2 = feedbackResponse.tagAnalytics;
                throw null;
            }
            list = feedbackResponse.tagAnalytics;
        }
        List list3 = list;
        if ((i & 16) != 0) {
            linkResponse = feedbackResponse.link;
        }
        return feedbackResponse.copy(str5, str6, str7, list3, linkResponse);
    }
}
