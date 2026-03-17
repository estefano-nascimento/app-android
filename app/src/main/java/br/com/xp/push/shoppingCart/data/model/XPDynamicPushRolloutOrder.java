package br.com.xp.push.shoppingCart.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001BE\b\u0007\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JL\u0010\u0013\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\u000e\b\u0003\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0017J\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\rJ\u001d\u0010#\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0015¢\u0006\u0004\b#\u0010$R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b(\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b)\u0010\rR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010\u0012"}, d2 = {"Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushRolloutOrder;", "Landroid/os/Parcelable;", "", "header", "title", "description", "disclaimer", "", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushOrder;", "operations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushRolloutOrder;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getHeader", "getTitle", "getDescription", "getDisclaimer", "Ljava/util/List;", "getOperations"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XPDynamicPushRolloutOrder implements Parcelable {
    public static final Parcelable.Creator<XPDynamicPushRolloutOrder> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String description;
    private final String disclaimer;
    private final String header;
    private final List<XPDynamicPushOrder> operations;
    private final String title;

    @JsonCreator
    public XPDynamicPushRolloutOrder(@JsonProperty("header") String str, @JsonProperty("title") String str2, @JsonProperty("description") String str3, @JsonProperty("disclaimer") String str4, @JsonProperty("operations") List<XPDynamicPushOrder> list) {
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.header = str;
        this.title = str2;
        this.description = str3;
        this.disclaimer = str4;
        this.operations = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPDynamicPushRolloutOrder(String str, String str2, String str3, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        String str6;
        if ((i & 1) != 0) {
            int i2 = 2 % 2;
            str5 = null;
        } else {
            str5 = str;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtils;
            int i4 = i3 + 79;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 11;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 2 % 2;
            }
            str6 = null;
        } else {
            str6 = str2;
        }
        this(str5, str6, str3, str4, list);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.header);
        dest.writeString(this.title);
        dest.writeString(this.description);
        dest.writeString(this.disclaimer);
        List<XPDynamicPushOrder> list = this.operations;
        dest.writeInt(list.size());
        Iterator<XPDynamicPushOrder> it = list.iterator();
        while (it.hasNext()) {
            int i4 = ColorUtils + 117;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            it.next().writeToParcel(dest, flags);
            int i6 = ColorUtilsCompanion + 49;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.header;
        String str2 = this.title;
        String str3 = this.description;
        String str4 = this.disclaimer;
        List<XPDynamicPushOrder> list = this.operations;
        StringBuilder sb = new StringBuilder("XPDynamicPushRolloutOrder(header=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", disclaimer=");
        sb.append(str4);
        sb.append(", operations=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 5;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0 ? (str = this.header) != null : (str = this.header) != null) {
            iHashCode = str.hashCode();
        } else {
            int i4 = i2 + 9;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        }
        String str2 = this.title;
        return (((((((iHashCode * 31) + (str2 != null ? str2.hashCode() : 0)) * 31) + this.description.hashCode()) * 31) + this.disclaimer.hashCode()) * 31) + this.operations.hashCode();
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 91;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 33;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<XPDynamicPushOrder> getOperations() {
        List<XPDynamicPushOrder> list;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 33;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            list = this.operations;
            int i4 = 16 / 0;
        } else {
            list = this.operations;
        }
        int i5 = i2 + 37;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getHeader() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.header;
        int i5 = i3 + 9;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 27 / 0;
        }
        return str;
    }

    public final String getDisclaimer() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.disclaimer;
        int i4 = i3 + 41;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.description;
        if (i3 == 0) {
            int i4 = 41 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 59;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof XPDynamicPushRolloutOrder)) {
            return false;
        }
        XPDynamicPushRolloutOrder xPDynamicPushRolloutOrder = (XPDynamicPushRolloutOrder) other;
        if (!Intrinsics.areEqual(this.header, xPDynamicPushRolloutOrder.header)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.title, xPDynamicPushRolloutOrder.title)) {
            int i4 = ColorUtilsCompanion + 115;
            ColorUtils = i4 % 128;
            return i4 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.description, xPDynamicPushRolloutOrder.description)) {
            int i5 = ColorUtilsCompanion + 69;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.disclaimer, xPDynamicPushRolloutOrder.disclaimer)) {
            int i7 = ColorUtilsCompanion + 81;
            ColorUtils = i7 % 128;
            return i7 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.operations, xPDynamicPushRolloutOrder.operations)) {
            return true;
        }
        int i8 = ColorUtils + 53;
        ColorUtilsCompanion = i8 % 128;
        return i8 % 2 == 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        return i2 % 2 != 0 ? 1 : 0;
    }

    public final XPDynamicPushRolloutOrder copy(@JsonProperty("header") String header, @JsonProperty("title") String title, @JsonProperty("description") String description, @JsonProperty("disclaimer") String disclaimer, @JsonProperty("operations") List<XPDynamicPushOrder> operations) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(disclaimer, "");
        Intrinsics.checkNotNullParameter(operations, "");
        XPDynamicPushRolloutOrder xPDynamicPushRolloutOrder = new XPDynamicPushRolloutOrder(header, title, description, disclaimer, operations);
        int i2 = ColorUtils + 53;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return xPDynamicPushRolloutOrder;
        }
        throw null;
    }

    public final List<XPDynamicPushOrder> component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 67;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<XPDynamicPushOrder> list = this.operations;
        int i5 = i2 + 113;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 90 / 0;
        }
        return list;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<XPDynamicPushRolloutOrder> {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ XPDynamicPushRolloutOrder[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 93;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return IsEnabledMessage(i);
            }
            IsEnabledMessage(i);
            throw null;
        }

        private static XPDynamicPushRolloutOrder[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 81;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            XPDynamicPushRolloutOrder[] xPDynamicPushRolloutOrderArr = new XPDynamicPushRolloutOrder[i];
            int i6 = i4 + 51;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                return xPDynamicPushRolloutOrderArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ XPDynamicPushRolloutOrder createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 39;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            XPDynamicPushRolloutOrder xPDynamicPushRolloutOrderFlutterError = FlutterError(parcel);
            int i4 = FlutterError + 99;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return xPDynamicPushRolloutOrderFlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static XPDynamicPushRolloutOrder FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int i3 = FlutterError + 23;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 0;
            while (i5 != i2) {
                int i6 = FlutterError + 107;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    arrayList.add(XPDynamicPushOrder.CREATOR.createFromParcel(parcel));
                    i5 += 4;
                } else {
                    arrayList.add(XPDynamicPushOrder.CREATOR.createFromParcel(parcel));
                    i5++;
                }
            }
            return new XPDynamicPushRolloutOrder(string, string2, string3, string4, arrayList);
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.disclaimer;
        int i5 = i3 + 123;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 80 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 33;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 1;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.header;
        int i5 = i3 + 41;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XPDynamicPushRolloutOrder copy$default(XPDynamicPushRolloutOrder xPDynamicPushRolloutOrder, String str, String str2, String str3, String str4, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 117;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = xPDynamicPushRolloutOrder.header;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            str2 = xPDynamicPushRolloutOrder.title;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = xPDynamicPushRolloutOrder.description;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            int i6 = i4 + 91;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str4 = xPDynamicPushRolloutOrder.disclaimer;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            list = xPDynamicPushRolloutOrder.operations;
        }
        XPDynamicPushRolloutOrder xPDynamicPushRolloutOrderCopy = xPDynamicPushRolloutOrder.copy(str5, str6, str7, str8, list);
        int i8 = ColorUtils + 85;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            return xPDynamicPushRolloutOrderCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
