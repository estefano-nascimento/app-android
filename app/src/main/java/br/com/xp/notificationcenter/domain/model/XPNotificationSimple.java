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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJ8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0010J\u001a\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0010J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fJ\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b\u0005\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b&\u0010\f"}, d2 = {"Lbr/com/xp/notificationcenter/domain/model/XPNotificationSimple;", "Landroid/os/Parcelable;", "", "notificationId", "", "isTransaction", "", "category", "customerId", "<init>", "(Ljava/lang/String;ZILjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "()I", "component4", "copy", "(Ljava/lang/String;ZILjava/lang/String;)Lbr/com/xp/notificationcenter/domain/model/XPNotificationSimple;", "describeContents", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getNotificationId", "Z", "I", "getCategory", "getCustomerId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XPNotificationSimple implements Parcelable {
    public static final Parcelable.Creator<XPNotificationSimple> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final int category;
    private final String customerId;
    private final boolean isTransaction;
    private final String notificationId;

    public XPNotificationSimple(String str, boolean z, int i, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.notificationId = str;
        this.isTransaction = z;
        this.category = i;
        this.customerId = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPNotificationSimple(String str, boolean z, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ColorUtils;
            int i4 = i3 + 7;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 47;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 2 % 3;
            } else {
                int i8 = 2 % 2;
            }
            z = false;
        }
        this(str, z, i, str2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            dest.writeString(this.notificationId);
            dest.writeInt(this.isTransaction ? 1 : 0);
            dest.writeInt(this.category);
            dest.writeString(this.customerId);
            throw null;
        }
        dest.writeString(this.notificationId);
        dest.writeInt(this.isTransaction ? 1 : 0);
        dest.writeInt(this.category);
        dest.writeString(this.customerId);
        int i4 = FlutterError + 59;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.notificationId;
        boolean z = this.isTransaction;
        int i2 = this.category;
        String str2 = this.customerId;
        StringBuilder sb = new StringBuilder("XPNotificationSimple(notificationId=");
        sb.append(str);
        sb.append(", isTransaction=");
        sb.append(z);
        sb.append(", category=");
        sb.append(i2);
        sb.append(", customerId=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 23;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final boolean isTransaction() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.isTransaction;
        int i5 = i3 + 87;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.notificationId.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.isTransaction)) * 31) + this.category) * 31) + this.customerId.hashCode();
        int i4 = ColorUtils + 117;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getNotificationId() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 49;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.notificationId;
        int i5 = i2 + 75;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getCustomerId() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.customerId;
        int i5 = i3 + 117;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final int getCategory() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.category;
        int i6 = i3 + 85;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 9;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof XPNotificationSimple)) {
            return false;
        }
        XPNotificationSimple xPNotificationSimple = (XPNotificationSimple) other;
        if (Intrinsics.areEqual(this.notificationId, xPNotificationSimple.notificationId)) {
            return this.isTransaction == xPNotificationSimple.isTransaction && this.category == xPNotificationSimple.category && Intrinsics.areEqual(this.customerId, xPNotificationSimple.customerId);
        }
        int i7 = ColorUtils + 11;
        FlutterError = i7 % 128;
        return i7 % 2 != 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 93;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        throw null;
    }

    public final XPNotificationSimple copy(String notificationId, boolean isTransaction, int category, String customerId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(notificationId, "");
        Intrinsics.checkNotNullParameter(customerId, "");
        XPNotificationSimple xPNotificationSimple = new XPNotificationSimple(notificationId, isTransaction, category, customerId);
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return xPNotificationSimple;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<XPNotificationSimple> {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ XPNotificationSimple[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 65;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                return ColorUtilsCompanion(i);
            }
            ColorUtilsCompanion(i);
            throw null;
        }

        private static XPNotificationSimple[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 107;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            XPNotificationSimple[] xPNotificationSimpleArr = new XPNotificationSimple[i];
            int i6 = i4 + 67;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return xPNotificationSimpleArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ XPNotificationSimple createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 41;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            XPNotificationSimple xPNotificationSimpleColorUtils = ColorUtils(parcel);
            int i4 = FlutterError + 37;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return xPNotificationSimpleColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static XPNotificationSimple ColorUtils(Parcel parcel) {
            boolean z;
            int i = 2 % 2;
            int i2 = FlutterError + 21;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            if (i3 == 0) {
                parcel.readString();
                parcel.readInt();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
                int i4 = IsEnabledMessage + 1;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            } else {
                int i6 = IsEnabledMessage + 81;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                z = false;
            }
            XPNotificationSimple xPNotificationSimple = new XPNotificationSimple(string, z, parcel.readInt(), parcel.readString());
            int i8 = IsEnabledMessage + 11;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return xPNotificationSimple;
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.customerId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 47;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.category;
        int i6 = i2 + 23;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isTransaction;
        int i5 = i2 + 103;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.notificationId;
        int i5 = i3 + 123;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 99 / 0;
        }
        return str;
    }

    public static /* synthetic */ XPNotificationSimple copy$default(XPNotificationSimple xPNotificationSimple, String str, boolean z, int i, String str2, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i4 = FlutterError + 89;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            str = xPNotificationSimple.notificationId;
        }
        if ((i2 & 2) != 0) {
            z = xPNotificationSimple.isTransaction;
        }
        if ((i2 & 4) != 0) {
            int i6 = ColorUtils + 69;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = xPNotificationSimple.category;
                throw null;
            }
            i = xPNotificationSimple.category;
        }
        if ((i2 & 8) != 0) {
            str2 = xPNotificationSimple.customerId;
            int i8 = ColorUtils + 31;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
        }
        XPNotificationSimple xPNotificationSimpleCopy = xPNotificationSimple.copy(str, z, i, str2);
        int i10 = FlutterError + 63;
        ColorUtils = i10 % 128;
        int i11 = i10 % 2;
        return xPNotificationSimpleCopy;
    }

    static {
        int i = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
