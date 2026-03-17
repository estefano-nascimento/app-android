package br.com.xpinc.stock.services.list.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J>\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0015J\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\fJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0013¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010\fR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/services/list/data/model/NewServiceAcceptanceResponse;", "Landroid/os/Parcelable;", "", "title", "description", "titleButton", "", "Lbr/com/xpinc/stock/services/list/data/model/TagAnalyticsItem;", "tagAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/stock/services/list/data/model/NewServiceAcceptanceResponse;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getDescription", "getTitleButton", "Ljava/util/List;", "getTagAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NewServiceAcceptanceResponse implements Parcelable {
    public static final Parcelable.Creator<NewServiceAcceptanceResponse> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String description;
    private final List<TagAnalyticsItem> tagAnalytics;
    private final String title;
    private final String titleButton;

    public NewServiceAcceptanceResponse(String str, String str2, String str3, List<TagAnalyticsItem> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.description = str2;
        this.titleButton = str3;
        this.tagAnalytics = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.title);
        dest.writeString(this.description);
        dest.writeString(this.titleButton);
        List<TagAnalyticsItem> list = this.tagAnalytics;
        dest.writeInt(list.size());
        Iterator<TagAnalyticsItem> it = list.iterator();
        int i4 = FlutterError + 93;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 5 / 4;
        }
        while (it.hasNext()) {
            int i6 = FlutterError + 75;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            it.next().writeToParcel(dest, flags);
            int i8 = ColorUtils + 45;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.titleButton;
        List<TagAnalyticsItem> list = this.tagAnalytics;
        StringBuilder sb = new StringBuilder("NewServiceAcceptanceResponse(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", titleButton=");
        sb.append(str3);
        sb.append(", tagAnalytics=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.title.hashCode();
        return i3 == 0 ? (((((iHashCode >> 77) % this.description.hashCode()) >> 22) % this.titleButton.hashCode()) << 49) * this.tagAnalytics.hashCode() : (((((iHashCode * 31) + this.description.hashCode()) * 31) + this.titleButton.hashCode()) * 31) + this.tagAnalytics.hashCode();
    }

    public final String getTitleButton() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.titleButton;
        int i4 = i3 + 103;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<TagAnalyticsItem> getTagAnalytics() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 39;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<TagAnalyticsItem> list = this.tagAnalytics;
        int i5 = i2 + 51;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 77;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewServiceAcceptanceResponse)) {
            int i5 = i2 + 45;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        NewServiceAcceptanceResponse newServiceAcceptanceResponse = (NewServiceAcceptanceResponse) other;
        if (!Intrinsics.areEqual(this.title, newServiceAcceptanceResponse.title)) {
            int i7 = FlutterError;
            int i8 = i7 + 125;
            ColorUtils = i8 % 128;
            boolean z = i8 % 2 != 0;
            int i9 = i7 + 41;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            return z;
        }
        if (Intrinsics.areEqual(this.description, newServiceAcceptanceResponse.description)) {
            return Intrinsics.areEqual(this.titleButton, newServiceAcceptanceResponse.titleButton) && Intrinsics.areEqual(this.tagAnalytics, newServiceAcceptanceResponse.tagAnalytics);
        }
        int i11 = FlutterError;
        int i12 = i11 + 117;
        ColorUtils = i12 % 128;
        int i13 = i12 % 2;
        int i14 = i11 + 115;
        ColorUtils = i14 % 128;
        int i15 = i14 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 115;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 17;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final NewServiceAcceptanceResponse copy(String title, String description, String titleButton, List<TagAnalyticsItem> tagAnalytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(titleButton, "");
        Intrinsics.checkNotNullParameter(tagAnalytics, "");
        NewServiceAcceptanceResponse newServiceAcceptanceResponse = new NewServiceAcceptanceResponse(title, description, titleButton, tagAnalytics);
        int i2 = FlutterError + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return newServiceAcceptanceResponse;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<NewServiceAcceptanceResponse> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ NewServiceAcceptanceResponse[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 23;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            NewServiceAcceptanceResponse[] newServiceAcceptanceResponseArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i5 = IsEnabledMessage + 97;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 21 / 0;
            }
            return newServiceAcceptanceResponseArrIsEnabledMessageCompanion;
        }

        private static NewServiceAcceptanceResponse[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 71;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            NewServiceAcceptanceResponse[] newServiceAcceptanceResponseArr = new NewServiceAcceptanceResponse[i];
            int i6 = i4 + 3;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 42 / 0;
            }
            return newServiceAcceptanceResponseArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ NewServiceAcceptanceResponse createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 121;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            NewServiceAcceptanceResponse newServiceAcceptanceResponseIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            int i4 = IsEnabledMessage + 45;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return newServiceAcceptanceResponseIsEnabledMessageCompanion;
        }

        private static NewServiceAcceptanceResponse IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int i3 = 0;
            while (i3 != i2) {
                int i4 = ColorUtils + 91;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                arrayList.add(TagAnalyticsItem.CREATOR.createFromParcel(parcel));
                i3++;
                int i6 = ColorUtils + 55;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
            }
            NewServiceAcceptanceResponse newServiceAcceptanceResponse = new NewServiceAcceptanceResponse(string, string2, string3, arrayList);
            int i8 = IsEnabledMessage + 33;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                return newServiceAcceptanceResponse;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final List<TagAnalyticsItem> component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 7;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<TagAnalyticsItem> list = this.tagAnalytics;
        int i5 = i2 + 71;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 46 / 0;
        }
        return list;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.titleButton;
        int i5 = i3 + 97;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 72 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.description;
        if (i3 == 0) {
            int i4 = 55 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 101;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 119;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 88 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NewServiceAcceptanceResponse copy$default(NewServiceAcceptanceResponse newServiceAcceptanceResponse, String str, String str2, String str3, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 53;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            str = newServiceAcceptanceResponse.title;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 57;
            int i6 = i5 % 128;
            FlutterError = i6;
            int i7 = i5 % 2;
            String str4 = newServiceAcceptanceResponse.description;
            int i8 = i6 + 85;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            str2 = str4;
        }
        if ((i & 4) != 0) {
            int i10 = ColorUtils + 53;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            str3 = newServiceAcceptanceResponse.titleButton;
        }
        if ((i & 8) != 0) {
            list = newServiceAcceptanceResponse.tagAnalytics;
        }
        return newServiceAcceptanceResponse.copy(str, str2, str3, list);
    }

    static {
        int i = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
