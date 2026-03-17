package br.com.xp.notificationcenter.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0014\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JB\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0012J\u001a\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0012J\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u000eJ\u001d\u0010#\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0006¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b\u0005\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b*\u0010\u000eR\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010\u0015"}, d2 = {"Lbr/com/xp/notificationcenter/domain/model/XPNotification;", "Landroid/os/Parcelable;", "", "notificationId", "", "isTransaction", "", "category", "customerId", "Lbr/com/xp/notificationcenter/domain/model/XPNotificationContent;", "content", "<init>", "(Ljava/lang/String;ZILjava/lang/String;Lbr/com/xp/notificationcenter/domain/model/XPNotificationContent;)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "()I", "component4", "component5", "()Lbr/com/xp/notificationcenter/domain/model/XPNotificationContent;", "copy", "(Ljava/lang/String;ZILjava/lang/String;Lbr/com/xp/notificationcenter/domain/model/XPNotificationContent;)Lbr/com/xp/notificationcenter/domain/model/XPNotification;", "describeContents", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getNotificationId", "Z", "I", "getCategory", "getCustomerId", "Lbr/com/xp/notificationcenter/domain/model/XPNotificationContent;", "getContent"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XPNotification implements Parcelable {
    public static final Parcelable.Creator<XPNotification> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessage;
    private final int category;
    private final XPNotificationContent content;
    private final String customerId;
    private final boolean isTransaction;
    private final String notificationId;

    public XPNotification(String str, boolean z, int i, String str2, XPNotificationContent xPNotificationContent) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(xPNotificationContent, "");
        this.notificationId = str;
        this.isTransaction = z;
        this.category = i;
        this.customerId = str2;
        this.content = xPNotificationContent;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPNotification(String str, boolean z, int i, String str2, XPNotificationContent xPNotificationContent, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = FlutterError;
            int i4 = i3 + 125;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 71;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            z = false;
        }
        this(str, z, i, str2, xPNotificationContent);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        String str = this.notificationId;
        if (i3 == 0) {
            dest.writeString(str);
            dest.writeInt(this.isTransaction ? 1 : 0);
            dest.writeInt(this.category);
            dest.writeString(this.customerId);
            this.content.writeToParcel(dest, flags);
            return;
        }
        dest.writeString(str);
        dest.writeInt(this.isTransaction ? 1 : 0);
        dest.writeInt(this.category);
        dest.writeString(this.customerId);
        this.content.writeToParcel(dest, flags);
        int i4 = 80 / 0;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.notificationId;
        boolean z = this.isTransaction;
        int i2 = this.category;
        String str2 = this.customerId;
        XPNotificationContent xPNotificationContent = this.content;
        StringBuilder sb = new StringBuilder("XPNotification(notificationId=");
        sb.append(str);
        sb.append(", isTransaction=");
        sb.append(z);
        sb.append(", category=");
        sb.append(i2);
        sb.append(", customerId=");
        sb.append(str2);
        sb.append(", content=");
        sb.append(xPNotificationContent);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 25;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isTransaction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isTransaction;
        int i5 = i2 + 13;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.notificationId.hashCode();
        return i3 == 0 ? (((((((iHashCode >> 106) << UByte$$ExternalSyntheticBackport0.m(this.isTransaction)) / 15) * this.category) >> 17) % this.customerId.hashCode()) >> 106) - this.content.hashCode() : (((((((iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.isTransaction)) * 31) + this.category) * 31) + this.customerId.hashCode()) * 31) + this.content.hashCode();
    }

    public final String getNotificationId() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.notificationId;
        int i4 = i3 + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getCustomerId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.customerId;
        int i5 = i2 + 5;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 25 / 0;
        }
        return str;
    }

    public final XPNotificationContent getContent() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        XPNotificationContent xPNotificationContent = this.content;
        int i5 = i2 + 55;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return xPNotificationContent;
    }

    public final int getCategory() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 105;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.category;
        int i6 = i2 + 79;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 27;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 119;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i2 + 41;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return true;
        }
        if (!(other instanceof XPNotification)) {
            int i9 = i2 + 45;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        XPNotification xPNotification = (XPNotification) other;
        if (!Intrinsics.areEqual(this.notificationId, xPNotification.notificationId) || this.isTransaction != xPNotification.isTransaction || this.category != xPNotification.category || !Intrinsics.areEqual(this.customerId, xPNotification.customerId)) {
            return false;
        }
        if (Intrinsics.areEqual(this.content, xPNotification.content)) {
            return true;
        }
        int i11 = ColorUtilsCompanion + 59;
        FlutterError = i11 % 128;
        return i11 % 2 != 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 39;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 121;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final XPNotification copy(String notificationId, boolean isTransaction, int category, String customerId, XPNotificationContent content) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(notificationId, "");
        Intrinsics.checkNotNullParameter(customerId, "");
        Intrinsics.checkNotNullParameter(content, "");
        XPNotification xPNotification = new XPNotification(notificationId, isTransaction, category, customerId, content);
        int i2 = FlutterError + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return xPNotification;
    }

    public final XPNotificationContent component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        XPNotificationContent xPNotificationContent = this.content;
        int i5 = i3 + 79;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return xPNotificationContent;
        }
        throw null;
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<XPNotification> {
        private static int ColorUtils = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ XPNotification[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 117;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            XPNotification[] xPNotificationArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i5 = FlutterError + 33;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return xPNotificationArrIsEnabledMessageCompanion;
        }

        private static XPNotification[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 107;
            int i4 = i3 % 128;
            ColorUtils = i4;
            XPNotification[] xPNotificationArr = new XPNotification[i];
            if (i3 % 2 == 0) {
                throw null;
            }
            int i5 = i4 + 31;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return xPNotificationArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ XPNotification createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 97;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return IsEnabledMessage(parcel);
            }
            IsEnabledMessage(parcel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static XPNotification IsEnabledMessage(Parcel parcel) {
            boolean z;
            int i = 2 % 2;
            int i2 = FlutterError + 3;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                int i4 = FlutterError + 75;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                z = true;
            } else {
                z = false;
            }
            return new XPNotification(string, z, parcel.readInt(), parcel.readString(), XPNotificationContent.CREATOR.createFromParcel(parcel));
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.customerId;
        int i4 = i2 + 29;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.category;
        int i6 = i3 + 95;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.isTransaction;
        int i4 = i3 + 19;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 55;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.notificationId;
        int i5 = i2 + 31;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ XPNotification copy$default(XPNotification xPNotification, String str, boolean z, int i, String str2, XPNotificationContent xPNotificationContent, int i2, Object obj) {
        boolean z2;
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion + 25;
        int i5 = i4 % 128;
        FlutterError = i5;
        Object obj2 = null;
        if (i4 % 2 == 0 && (i2 & 1) != 0) {
            int i6 = i5 + 53;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                String str3 = xPNotification.notificationId;
                obj2.hashCode();
                throw null;
            }
            str = xPNotification.notificationId;
        }
        String str4 = str;
        if ((i2 & 2) != 0) {
            int i7 = ColorUtilsCompanion + 73;
            int i8 = i7 % 128;
            FlutterError = i8;
            int i9 = i7 % 2;
            boolean z3 = xPNotification.isTransaction;
            int i10 = i8 + 25;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            z2 = z3;
        } else {
            z2 = z;
        }
        if ((i2 & 4) != 0) {
            i = xPNotification.category;
        }
        int i12 = i;
        if ((i2 & 8) != 0) {
            int i13 = FlutterError;
            int i14 = i13 + 115;
            ColorUtilsCompanion = i14 % 128;
            if (i14 % 2 == 0) {
                String str5 = xPNotification.customerId;
                throw null;
            }
            str2 = xPNotification.customerId;
            int i15 = i13 + 113;
            ColorUtilsCompanion = i15 % 128;
            int i16 = i15 % 2;
        }
        String str6 = str2;
        if ((i2 & 16) != 0) {
            int i17 = ColorUtilsCompanion + 9;
            FlutterError = i17 % 128;
            int i18 = i17 % 2;
            xPNotificationContent = xPNotification.content;
        }
        return xPNotification.copy(str4, z2, i12, str6, xPNotificationContent);
    }

    static {
        int i = IsEnabledMessage + 43;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
