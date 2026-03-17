package br.com.xpinc.finance.navigations.model.payment;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/payment/ToPaymentHubNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Landroid/os/Parcelable;", "Lbr/com/xpinc/finance/navigations/model/payment/HubType;", "hubType", "<init>", "(Lbr/com/xpinc/finance/navigations/model/payment/HubType;)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/payment/HubType;", "copy", "(Lbr/com/xpinc/finance/navigations/model/payment/HubType;)Lbr/com/xpinc/finance/navigations/model/payment/ToPaymentHubNavDirection;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lbr/com/xpinc/finance/navigations/model/payment/HubType;", "getHubType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToPaymentHubNavDirection implements NavDirection, Parcelable {
    public static final Parcelable.Creator<ToPaymentHubNavDirection> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final HubType hubType;

    public ToPaymentHubNavDirection(HubType hubType) {
        Intrinsics.checkNotNullParameter(hubType, "");
        this.hubType = hubType;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.hubType.name());
        int i4 = ColorUtils + 79;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        HubType hubType = this.hubType;
        StringBuilder sb = new StringBuilder("ToPaymentHubNavDirection(hubType=");
        sb.append(hubType);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 35 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.hubType.hashCode();
            obj.hashCode();
            throw null;
        }
        int iHashCode = this.hubType.hashCode();
        int i3 = ColorUtils + 43;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final HubType getHubType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.hubType;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ToPaymentHubNavDirection> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ToPaymentHubNavDirection[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 13;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            ToPaymentHubNavDirection[] toPaymentHubNavDirectionArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = IsEnabledMessageCompanion + 69;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return toPaymentHubNavDirectionArrIsEnabledMessage;
        }

        private static ToPaymentHubNavDirection[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 95;
            IsEnabledMessageCompanion = i4 % 128;
            ToPaymentHubNavDirection[] toPaymentHubNavDirectionArr = new ToPaymentHubNavDirection[i];
            if (i4 % 2 == 0) {
                int i5 = 45 / 0;
            }
            int i6 = i3 + 77;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return toPaymentHubNavDirectionArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ToPaymentHubNavDirection createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 85;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return IsEnabledMessageCompanion(parcel);
            }
            IsEnabledMessageCompanion(parcel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static ToPaymentHubNavDirection IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            ToPaymentHubNavDirection toPaymentHubNavDirection = new ToPaymentHubNavDirection(HubType.valueOf(parcel.readString()));
            int i2 = ColorUtilsCompanion + 89;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return toPaymentHubNavDirection;
            }
            throw null;
        }
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToPaymentHubNavDirection)) {
            int i4 = i3 + 115;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 0 / 0;
            }
            return false;
        }
        if (this.hubType == ((ToPaymentHubNavDirection) other).hubType) {
            return true;
        }
        int i6 = i3 + 59;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 119;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final ToPaymentHubNavDirection copy(HubType hubType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(hubType, "");
        ToPaymentHubNavDirection toPaymentHubNavDirection = new ToPaymentHubNavDirection(hubType);
        int i2 = ColorUtils + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return toPaymentHubNavDirection;
    }

    public final HubType component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.hubType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ToPaymentHubNavDirection copy$default(ToPaymentHubNavDirection toPaymentHubNavDirection, HubType hubType, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError;
            int i4 = i3 + 103;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            HubType hubType2 = toPaymentHubNavDirection.hubType;
            int i6 = i3 + 85;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            hubType = hubType2;
        }
        return toPaymentHubNavDirection.copy(hubType);
    }

    static {
        int i = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 9 / 0;
        }
    }
}
