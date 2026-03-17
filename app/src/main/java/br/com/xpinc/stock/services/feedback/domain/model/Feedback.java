package br.com.xpinc.stock.services.feedback.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem;
import com.google.firebase.dynamiclinks.DynamicLink;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0018\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018JZ\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b#\u0010\u001dJ\u0010\u0010$\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b$\u0010\u0012J\u001d\u0010)\u001a\u00020(2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u001b¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b/\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b0\u0010\u0012R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b2\u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00103\u001a\u0004\b4\u0010\u0018"}, d2 = {"Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "Landroid/os/Parcelable;", "Lbr/com/xpinc/stock/services/feedback/domain/model/FeedbackType;", "type", "", "title", "description", "titleButton", "", "Lbr/com/xpinc/stock/services/list/data/model/TagAnalyticsItem;", "tagAnalytics", "Lbr/com/xpinc/stock/services/feedback/domain/model/Link;", DynamicLink.Builder.KEY_LINK, "<init>", "(Lbr/com/xpinc/stock/services/feedback/domain/model/FeedbackType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/stock/services/feedback/domain/model/Link;)V", "component1", "()Lbr/com/xpinc/stock/services/feedback/domain/model/FeedbackType;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Ljava/util/List;", "component6", "()Lbr/com/xpinc/stock/services/feedback/domain/model/Link;", "copy", "(Lbr/com/xpinc/stock/services/feedback/domain/model/FeedbackType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/stock/services/feedback/domain/model/Link;)Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lbr/com/xpinc/stock/services/feedback/domain/model/FeedbackType;", "getType", "Ljava/lang/String;", "getTitle", "getDescription", "getTitleButton", "Ljava/util/List;", "getTagAnalytics", "Lbr/com/xpinc/stock/services/feedback/domain/model/Link;", "getLink"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Feedback implements Parcelable {
    public static final Parcelable.Creator<Feedback> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessageCompanion;
    private final String description;
    private final Link link;
    private final List<TagAnalyticsItem> tagAnalytics;
    private final String title;
    private final String titleButton;
    private final FeedbackType type;

    public Feedback(FeedbackType feedbackType, String str, String str2, String str3, List<TagAnalyticsItem> list, Link link) {
        Intrinsics.checkNotNullParameter(feedbackType, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.type = feedbackType;
        this.title = str;
        this.description = str2;
        this.titleButton = str3;
        this.tagAnalytics = list;
        this.link = link;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            dest.writeString(this.type.name());
            dest.writeString(this.title);
            dest.writeString(this.description);
            dest.writeString(this.titleButton);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        dest.writeString(this.type.name());
        dest.writeString(this.title);
        dest.writeString(this.description);
        dest.writeString(this.titleButton);
        List<TagAnalyticsItem> list = this.tagAnalytics;
        if (list == null) {
            int i4 = ColorUtilsCompanion + 29;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<TagAnalyticsItem> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        Link link = this.link;
        if (link == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            link.writeToParcel(dest, flags);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        FeedbackType feedbackType = this.type;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.titleButton;
        List<TagAnalyticsItem> list = this.tagAnalytics;
        Link link = this.link;
        StringBuilder sb = new StringBuilder("Feedback(type=");
        sb.append(feedbackType);
        sb.append(", title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", titleButton=");
        sb.append(str3);
        sb.append(", tagAnalytics=");
        sb.append(list);
        sb.append(", link=");
        sb.append(link);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iHashCode3 = this.type.hashCode();
        int iHashCode4 = this.title.hashCode();
        String str = this.description;
        int iHashCode5 = str == null ? 0 : str.hashCode();
        String str2 = this.titleButton;
        if (str2 == null) {
            int i2 = ColorUtilsCompanion + 89;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        List<TagAnalyticsItem> list = this.tagAnalytics;
        if (list == null) {
            int i4 = IsEnabledMessageCompanion + 123;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = list.hashCode();
        }
        Link link = this.link;
        return (((((((((iHashCode3 * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode) * 31) + iHashCode2) * 31) + (link != null ? link.hashCode() : 0);
    }

    public final FeedbackType getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FeedbackType feedbackType = this.type;
        if (i3 == 0) {
            int i4 = 84 / 0;
        }
        return feedbackType;
    }

    public final String getTitleButton() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.titleButton;
        int i5 = i3 + 91;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 1;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 65;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<TagAnalyticsItem> getTagAnalytics() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<TagAnalyticsItem> list = this.tagAnalytics;
        int i5 = i3 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Link getLink() {
        Link link;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            link = this.link;
            int i4 = 40 / 0;
        } else {
            link = this.link;
        }
        int i5 = i3 + 21;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return link;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 97;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i4 + 101;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 47 / 0;
            }
            return true;
        }
        if (!(other instanceof Feedback)) {
            return false;
        }
        Feedback feedback = (Feedback) other;
        if (this.type != feedback.type) {
            int i8 = i2 + 1;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, feedback.title)) {
            int i10 = IsEnabledMessageCompanion + 71;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.description, feedback.description)) {
            int i12 = ColorUtilsCompanion + 109;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.titleButton, feedback.titleButton)) {
            return false;
        }
        if (Intrinsics.areEqual(this.tagAnalytics, feedback.tagAnalytics)) {
            return Intrinsics.areEqual(this.link, feedback.link);
        }
        int i14 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i14 % 128;
        int i15 = i14 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i2 % 128;
        return 1 ^ (i2 % 2 != 0 ? 0 : 1);
    }

    public final Feedback copy(FeedbackType type, String title, String description, String titleButton, List<TagAnalyticsItem> tagAnalytics, Link link) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(title, "");
        Feedback feedback = new Feedback(type, title, description, titleButton, tagAnalytics, link);
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return feedback;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Link component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 31;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Link link = this.link;
        int i5 = i2 + 59;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return link;
    }

    public final List<TagAnalyticsItem> component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 121;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<TagAnalyticsItem> list = this.tagAnalytics;
        int i5 = i2 + 47;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Feedback> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Feedback[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 111;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            Feedback[] feedbackArrFlutterError = FlutterError(i);
            int i5 = ColorUtils + 91;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 73 / 0;
            }
            return feedbackArrFlutterError;
        }

        private static Feedback[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 83;
            ColorUtils = i4 % 128;
            Feedback[] feedbackArr = new Feedback[i];
            if (i4 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i5 = i3 + 63;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return feedbackArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Feedback createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 7;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return ColorUtils(parcel);
            }
            ColorUtils(parcel);
            throw null;
        }

        private static Feedback ColorUtils(Parcel parcel) {
            ArrayList arrayList;
            int i = 2 % 2;
            int i2 = ColorUtils + 93;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            FeedbackType feedbackTypeValueOf = FeedbackType.valueOf(parcel.readString());
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                int i4 = ColorUtils + 5;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                arrayList = null;
            } else {
                int i6 = parcel.readInt();
                arrayList = new ArrayList(i6);
                int i7 = IsEnabledMessage + 103;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                int i9 = 0;
                while (i9 != i6) {
                    int i10 = ColorUtils + 27;
                    IsEnabledMessage = i10 % 128;
                    int i11 = i10 % 2;
                    arrayList.add(TagAnalyticsItem.CREATOR.createFromParcel(parcel));
                    i9++;
                    int i12 = ColorUtils + 49;
                    IsEnabledMessage = i12 % 128;
                    int i13 = i12 % 2;
                }
            }
            return new Feedback(feedbackTypeValueOf, string, string2, string3, arrayList, parcel.readInt() != 0 ? Link.CREATOR.createFromParcel(parcel) : null);
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 5;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.titleButton;
        int i4 = i2 + 17;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 9;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 7;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 9;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final FeedbackType component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FeedbackType feedbackType = this.type;
        if (i3 != 0) {
            int i4 = 77 / 0;
        }
        return feedbackType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Feedback copy$default(Feedback feedback, FeedbackType feedbackType, String str, String str2, String str3, List list, Link link, int i, Object obj) {
        String str4;
        List list2;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 27;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        FeedbackType feedbackType2 = (i & 1) != 0 ? feedback.type : feedbackType;
        if ((i & 2) != 0) {
            int i6 = i4 + 69;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                String str5 = feedback.title;
                throw null;
            }
            str4 = feedback.title;
        } else {
            str4 = str;
        }
        String str6 = (i & 4) != 0 ? feedback.description : str2;
        String str7 = (i & 8) != 0 ? feedback.titleButton : str3;
        if ((i & 16) != 0) {
            int i7 = i4 + 101;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            list2 = feedback.tagAnalytics;
            if (i8 == 0) {
                int i9 = 13 / 0;
            }
        } else {
            list2 = list;
        }
        return feedback.copy(feedbackType2, str4, str6, str7, list2, (i & 32) != 0 ? feedback.link : link);
    }

    static {
        int i = FlutterError + 5;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
