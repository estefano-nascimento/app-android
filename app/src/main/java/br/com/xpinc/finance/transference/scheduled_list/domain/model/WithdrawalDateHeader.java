package br.com.xpinc.finance.transference.scheduled_list.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.financecomponenents.recycler.RemovableHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\bJ\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/WithdrawalDateHeader;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/WithdrawalListable;", "Lbr/com/xpinc/financecomponenents/recycler/RemovableHeader;", "", "date", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/WithdrawalDateHeader;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getDate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WithdrawalDateHeader extends WithdrawalListable implements RemovableHeader {
    public static final Parcelable.Creator<WithdrawalDateHeader> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final String date;

    public WithdrawalDateHeader(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.date = str;
    }

    @Override // br.com.xpinc.finance.transference.scheduled_list.domain.model.WithdrawalListable, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.date);
        int i4 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.date;
        StringBuilder sb = new StringBuilder("WithdrawalDateHeader(date=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.date.hashCode();
        int i4 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 103;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.date;
        int i5 = i2 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<WithdrawalDateHeader> {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ WithdrawalDateHeader[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 71;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            WithdrawalDateHeader[] withdrawalDateHeaderArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = IsEnabledMessageCompanion + 29;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return withdrawalDateHeaderArrIsEnabledMessage;
        }

        private static WithdrawalDateHeader[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 105;
            IsEnabledMessageCompanion = i3 % 128;
            WithdrawalDateHeader[] withdrawalDateHeaderArr = new WithdrawalDateHeader[i];
            if (i3 % 2 != 0) {
                int i4 = 64 / 0;
            }
            return withdrawalDateHeaderArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ WithdrawalDateHeader createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 95;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                IsEnabledMessage(parcel);
                throw null;
            }
            WithdrawalDateHeader withdrawalDateHeaderIsEnabledMessage = IsEnabledMessage(parcel);
            int i3 = IsEnabledMessageCompanion + 17;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return withdrawalDateHeaderIsEnabledMessage;
        }

        private static WithdrawalDateHeader IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            WithdrawalDateHeader withdrawalDateHeader = new WithdrawalDateHeader(parcel.readString());
            int i2 = ColorUtilsCompanion + 63;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return withdrawalDateHeader;
        }
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 77;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 3;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (other instanceof WithdrawalDateHeader) {
            if (Intrinsics.areEqual(this.date, ((WithdrawalDateHeader) other).date)) {
                return true;
            }
            int i7 = ColorUtilsCompanion + 95;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        int i9 = IsEnabledMessageCompanion;
        int i10 = i9 + 77;
        ColorUtilsCompanion = i10 % 128;
        boolean z = i10 % 2 != 0;
        int i11 = i9 + 69;
        ColorUtilsCompanion = i11 % 128;
        if (i11 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.scheduled_list.domain.model.WithdrawalListable, android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i2 % 128;
        return i2 % 2 == 0 ? 1 : 0;
    }

    public final WithdrawalDateHeader copy(String date) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        WithdrawalDateHeader withdrawalDateHeader = new WithdrawalDateHeader(date);
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return withdrawalDateHeader;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.date;
        }
        throw null;
    }

    public static /* synthetic */ WithdrawalDateHeader copy$default(WithdrawalDateHeader withdrawalDateHeader, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 109;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 45;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = withdrawalDateHeader.date;
        }
        return withdrawalDateHeader.copy(str);
    }

    static {
        int i = ColorUtils + 1;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
