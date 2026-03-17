package br.com.xp.push.summary.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0086\b\u0018\u0000 72\u00020\u0001:\u00017BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0011J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0011Jf\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u0013J\u001a\u0010!\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010\u0013J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0011J\u001d\u0010)\u001a\u00020(2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0004¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b/\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b0\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b2\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b3\u0010\u0011R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00104\u001a\u0004\b5\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b6\u0010\u0011"}, d2 = {"Lbr/com/xp/push/summary/domain/model/EditPendingOrder;", "Landroid/os/Parcelable;", "", "orderType", "", "productType", "assetId", "assetName", "", "amount", "schedule", "", "closeMobileNotification", "deeplink", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "()D", "component6", "component7", "()Ljava/lang/Boolean;", "component8", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lbr/com/xp/push/summary/domain/model/EditPendingOrder;", "describeContents", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getOrderType", "I", "getProductType", "getAssetId", "getAssetName", "D", "getAmount", "getSchedule", "Ljava/lang/Boolean;", "getCloseMobileNotification", "getDeeplink", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EditPendingOrder implements Parcelable {
    public static final Parcelable.Creator<EditPendingOrder> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    public static final int OFFSHORE_ACATS = 16;
    public static final int OFFSHORE_ACCOUNT_MAINTENANCE = 14;
    public static final int OFFSHORE_WIRE_TRANSFER = 15;
    public static final int PRODUCT_TYPE_DIGITAL_USA = 8;
    public static final int PRODUCT_TYPE_EXCHANGE = 10;
    private final double amount;
    private final String assetId;
    private final String assetName;
    private final Boolean closeMobileNotification;
    private final String deeplink;
    private final String orderType;
    private final int productType;
    private final String schedule;

    public EditPendingOrder(String str, int i, String str2, String str3, double d, String str4, Boolean bool, String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.orderType = str;
        this.productType = i;
        this.assetId = str2;
        this.assetName = str3;
        this.amount = d;
        this.schedule = str4;
        this.closeMobileNotification = bool;
        this.deeplink = str5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ EditPendingOrder(String str, int i, String str2, String str3, double d, String str4, Boolean bool, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        if ((i2 & 128) != 0) {
            int i3 = IsEnabledMessageCompanion + 19;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 17 / 0;
            }
            int i5 = 2 % 2;
            str6 = null;
        } else {
            str6 = str5;
        }
        this(str, i, str2, str3, d, str4, bool, str6);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006"}, d2 = {"Lbr/com/xp/push/summary/domain/model/EditPendingOrder$Companion;", "", "<init>", "()V", "", "PRODUCT_TYPE_DIGITAL_USA", "I", "PRODUCT_TYPE_EXCHANGE", "OFFSHORE_ACCOUNT_MAINTENANCE", "OFFSHORE_WIRE_TRANSFER", "OFFSHORE_ACATS"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.os.Parcel, java.lang.Object] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        ?? r0;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.orderType);
        dest.writeInt(this.productType);
        dest.writeString(this.assetId);
        dest.writeString(this.assetName);
        dest.writeDouble(this.amount);
        dest.writeString(this.schedule);
        Boolean bool = this.closeMobileNotification;
        if (bool == null) {
            int i2 = IsEnabledMessageCompanion + 29;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            r0 = 0;
        } else {
            dest.writeInt(1);
            boolean zBooleanValue = bool.booleanValue();
            int i4 = IsEnabledMessage + 3;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            r0 = zBooleanValue;
        }
        dest.writeInt(r0);
        int i6 = IsEnabledMessage + 121;
        int i7 = i6 % 128;
        IsEnabledMessageCompanion = i7;
        int i8 = i6 % 2;
        int i9 = i7 + 29;
        IsEnabledMessage = i9 % 128;
        if (i9 % 2 == 0) {
            dest.writeString(this.deeplink);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        dest.writeString(this.deeplink);
        int i10 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i10 % 128;
        int i11 = i10 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.orderType;
        int i2 = this.productType;
        String str2 = this.assetId;
        String str3 = this.assetName;
        double d = this.amount;
        String str4 = this.schedule;
        Boolean bool = this.closeMobileNotification;
        String str5 = this.deeplink;
        StringBuilder sb = new StringBuilder("EditPendingOrder(orderType=");
        sb.append(str);
        sb.append(", productType=");
        sb.append(i2);
        sb.append(", assetId=");
        sb.append(str2);
        sb.append(", assetName=");
        sb.append(str3);
        sb.append(", amount=");
        sb.append(d);
        sb.append(", schedule=");
        sb.append(str4);
        sb.append(", closeMobileNotification=");
        sb.append(bool);
        sb.append(", deeplink=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 7 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iHashCode3 = this.orderType.hashCode();
        int i2 = this.productType;
        int iHashCode4 = this.assetId.hashCode();
        int iHashCode5 = this.assetName.hashCode();
        int iM = ResponseStatus$$ExternalSyntheticBackport0.m(this.amount);
        String str = this.schedule;
        int iHashCode6 = str == null ? 0 : str.hashCode();
        Boolean bool = this.closeMobileNotification;
        if (bool == null) {
            int i3 = IsEnabledMessageCompanion + 77;
            IsEnabledMessage = i3 % 128;
            iHashCode = i3 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = bool.hashCode();
            int i4 = IsEnabledMessage + 59;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        String str2 = this.deeplink;
        if (str2 != null) {
            int i6 = IsEnabledMessageCompanion + 55;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                str2.hashCode();
                throw null;
            }
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i7 = (((((((((((((iHashCode3 * 31) + i2) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iM) * 31) + iHashCode6) * 31) + iHashCode) * 31) + iHashCode2;
        int i8 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 61 / 0;
        }
        return i7;
    }

    public final String getSchedule() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.schedule;
        int i5 = i2 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 20 / 0;
        }
        return str;
    }

    public final int getProductType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.productType;
        int i5 = i3 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 81 / 0;
        }
        return i4;
    }

    public final String getOrderType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 115;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.orderType;
        int i5 = i2 + 83;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDeeplink() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 45;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.deeplink;
        int i5 = i2 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Boolean getCloseMobileNotification() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Boolean bool = this.closeMobileNotification;
        int i5 = i3 + 85;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String getAssetName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.assetName;
        int i5 = i3 + 65;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAssetId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.assetId;
        int i4 = i2 + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final double getAmount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.amount;
        int i5 = i3 + 79;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 67;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof EditPendingOrder)) {
            return false;
        }
        EditPendingOrder editPendingOrder = (EditPendingOrder) other;
        if (!Intrinsics.areEqual(this.orderType, editPendingOrder.orderType)) {
            int i4 = IsEnabledMessage + 9;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.productType != editPendingOrder.productType) {
            return false;
        }
        if (!Intrinsics.areEqual(this.assetId, editPendingOrder.assetId)) {
            int i6 = IsEnabledMessage + 53;
            IsEnabledMessageCompanion = i6 % 128;
            return i6 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.assetName, editPendingOrder.assetName)) {
            return false;
        }
        if (Double.compare(this.amount, editPendingOrder.amount) != 0) {
            int i7 = IsEnabledMessage + 93;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.schedule, editPendingOrder.schedule)) {
            if (Intrinsics.areEqual(this.closeMobileNotification, editPendingOrder.closeMobileNotification)) {
                return Intrinsics.areEqual(this.deeplink, editPendingOrder.deeplink);
            }
            int i9 = IsEnabledMessage + 113;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        int i11 = IsEnabledMessageCompanion + 97;
        int i12 = i11 % 128;
        IsEnabledMessage = i12;
        int i13 = i11 % 2;
        int i14 = i12 + 41;
        IsEnabledMessageCompanion = i14 % 128;
        int i15 = i14 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        throw null;
    }

    public final EditPendingOrder copy(String orderType, int productType, String assetId, String assetName, double amount, String schedule, Boolean closeMobileNotification, String deeplink) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orderType, "");
        Intrinsics.checkNotNullParameter(assetId, "");
        Intrinsics.checkNotNullParameter(assetName, "");
        EditPendingOrder editPendingOrder = new EditPendingOrder(orderType, productType, assetId, assetName, amount, schedule, closeMobileNotification, deeplink);
        int i2 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return editPendingOrder;
        }
        throw null;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.deeplink;
        }
        throw null;
    }

    public final Boolean component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 31;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.closeMobileNotification;
        int i5 = i2 + 11;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.schedule;
        int i5 = i2 + 57;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 70 / 0;
        }
        return str;
    }

    public final double component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.amount;
        int i5 = i3 + 103;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 92 / 0;
        }
        return d;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<EditPendingOrder> {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ EditPendingOrder[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 27;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            EditPendingOrder[] editPendingOrderArrColorUtilsCompanion = ColorUtilsCompanion(i);
            if (i4 != 0) {
                int i5 = 65 / 0;
            }
            return editPendingOrderArrColorUtilsCompanion;
        }

        private static EditPendingOrder[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 121;
            ColorUtilsCompanion = i4 % 128;
            EditPendingOrder[] editPendingOrderArr = new EditPendingOrder[i];
            if (i4 % 2 != 0) {
                throw null;
            }
            int i5 = i3 + 11;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return editPendingOrderArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ EditPendingOrder createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 101;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            EditPendingOrder editPendingOrderColorUtils = ColorUtils(parcel);
            int i4 = ColorUtilsCompanion + 99;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return editPendingOrderColorUtils;
        }

        private static EditPendingOrder ColorUtils(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 57;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            int i4 = parcel.readInt();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            double d = parcel.readDouble();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    int i5 = ColorUtilsCompanion + 71;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new EditPendingOrder(string, i4, string2, string3, d, string4, boolValueOf, parcel.readString());
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.assetName;
        int i5 = i2 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 111;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.assetId;
        int i5 = i2 + 107;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 63;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.productType;
        int i5 = i2 + 5;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 10 / 0;
        }
        return i4;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 39;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.orderType;
        int i4 = i2 + 83;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ EditPendingOrder copy$default(EditPendingOrder editPendingOrder, String str, int i, String str2, String str3, double d, String str4, Boolean bool, String str5, int i2, Object obj) {
        int i3;
        double d2;
        String str6;
        Boolean bool2;
        String str7;
        int i4 = 2 % 2;
        int i5 = IsEnabledMessageCompanion + 25;
        int i6 = i5 % 128;
        IsEnabledMessage = i6;
        String str8 = (i5 % 2 != 0 ? (i2 & 1) == 0 : (i2 & 1) == 0) ? str : editPendingOrder.orderType;
        if ((i2 & 2) != 0) {
            int i7 = i6 + 81;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            i3 = editPendingOrder.productType;
        } else {
            i3 = i;
        }
        String str9 = (i2 & 4) != 0 ? editPendingOrder.assetId : str2;
        String str10 = (i2 & 8) != 0 ? editPendingOrder.assetName : str3;
        if ((i2 & 16) != 0) {
            int i9 = IsEnabledMessageCompanion + 23;
            int i10 = i9 % 128;
            IsEnabledMessage = i10;
            if (i9 % 2 == 0) {
                double d3 = editPendingOrder.amount;
                throw null;
            }
            d2 = editPendingOrder.amount;
            int i11 = i10 + 113;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
        } else {
            d2 = d;
        }
        if ((i2 & 32) != 0) {
            int i13 = IsEnabledMessageCompanion + 21;
            IsEnabledMessage = i13 % 128;
            int i14 = i13 % 2;
            str6 = editPendingOrder.schedule;
        } else {
            str6 = str4;
        }
        if ((i2 & 64) != 0) {
            int i15 = IsEnabledMessage + 17;
            IsEnabledMessageCompanion = i15 % 128;
            int i16 = i15 % 2;
            bool2 = editPendingOrder.closeMobileNotification;
        } else {
            bool2 = bool;
        }
        if ((i2 & 128) != 0) {
            int i17 = IsEnabledMessage + 7;
            IsEnabledMessageCompanion = i17 % 128;
            int i18 = i17 % 2;
            str7 = editPendingOrder.deeplink;
        } else {
            str7 = str5;
        }
        return editPendingOrder.copy(str8, i3, str9, str10, d2, str6, bool2, str7);
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtils + 109;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
