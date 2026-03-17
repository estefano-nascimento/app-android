package br.com.xpinc.finance.transference.service.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0005HÂ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÂ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000fJ\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001c"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/ToOwnAccountWithdrawalResponse;", "Lbr/com/xpinc/finance/transference/service/model/DoWithdrawalResponse;", "", "_amount", "_date", "", "_status", "", "_isBalanceBelowOneHundred", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZ)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;IZ)Lbr/com/xpinc/finance/transference/service/model/ToOwnAccountWithdrawalResponse;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "I", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToOwnAccountWithdrawalResponse extends DoWithdrawalResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String _amount;
    private final String _date;
    private final boolean _isBalanceBelowOneHundred;
    private final int _status;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ToOwnAccountWithdrawalResponse(String str, String str2, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 8) != 0) {
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 107;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 37;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 % 2;
            }
            z = false;
        }
        this(str, str2, i, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToOwnAccountWithdrawalResponse(@Json(name = "amount") String str, @Json(name = "date") String str2, @Json(name = "status") int i, @Json(name = "isBalanceBelowOneHundred") boolean z) {
        super(str, str2, i, z);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this._amount = str;
        this._date = str2;
        this._status = i;
        this._isBalanceBelowOneHundred = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this._amount;
        String str2 = this._date;
        int i2 = this._status;
        boolean z = this._isBalanceBelowOneHundred;
        StringBuilder sb = new StringBuilder("ToOwnAccountWithdrawalResponse(_amount=");
        sb.append(str);
        sb.append(", _date=");
        sb.append(str2);
        sb.append(", _status=");
        sb.append(i2);
        sb.append(", _isBalanceBelowOneHundred=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 97;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this._amount.hashCode() * 31) + this._date.hashCode()) * 31) + this._status) * 31) + UByte$$ExternalSyntheticBackport0.m(this._isBalanceBelowOneHundred);
        int i4 = IsEnabledMessageCompanion + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 7 / 0;
        }
        return iHashCode;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 23;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToOwnAccountWithdrawalResponse)) {
            int i4 = i2 + 37;
            IsEnabledMessageCompanion = i4 % 128;
            return i4 % 2 == 0;
        }
        ToOwnAccountWithdrawalResponse toOwnAccountWithdrawalResponse = (ToOwnAccountWithdrawalResponse) other;
        if (!Intrinsics.areEqual(this._amount, toOwnAccountWithdrawalResponse._amount) || !Intrinsics.areEqual(this._date, toOwnAccountWithdrawalResponse._date) || this._status != toOwnAccountWithdrawalResponse._status) {
            return false;
        }
        if (this._isBalanceBelowOneHundred == toOwnAccountWithdrawalResponse._isBalanceBelowOneHundred) {
            return true;
        }
        int i5 = IsEnabledMessageCompanion + 99;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final ToOwnAccountWithdrawalResponse copy(@Json(name = "amount") String _amount, @Json(name = "date") String _date, @Json(name = "status") int _status, @Json(name = "isBalanceBelowOneHundred") boolean _isBalanceBelowOneHundred) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(_amount, "");
        Intrinsics.checkNotNullParameter(_date, "");
        ToOwnAccountWithdrawalResponse toOwnAccountWithdrawalResponse = new ToOwnAccountWithdrawalResponse(_amount, _date, _status, _isBalanceBelowOneHundred);
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return toOwnAccountWithdrawalResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ToOwnAccountWithdrawalResponse copy$default(ToOwnAccountWithdrawalResponse toOwnAccountWithdrawalResponse, String str, String str2, int i, boolean z, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = FlutterError;
        int i5 = i4 + 31;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0 && (i2 & 1) != 0) {
            str = toOwnAccountWithdrawalResponse._amount;
        }
        if ((i2 & 2) != 0) {
            str2 = toOwnAccountWithdrawalResponse._date;
        }
        if ((i2 & 4) != 0) {
            int i6 = i4 + 115;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            i = toOwnAccountWithdrawalResponse._status;
        }
        if ((i2 & 8) != 0) {
            int i8 = IsEnabledMessageCompanion + 59;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            z = toOwnAccountWithdrawalResponse._isBalanceBelowOneHundred;
        }
        return toOwnAccountWithdrawalResponse.copy(str, str2, i, z);
    }

    private final boolean component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this._isBalanceBelowOneHundred;
        }
        throw null;
    }

    private final int component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this._status;
        int i6 = i2 + 67;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 23 / 0;
        }
        return i5;
    }

    private final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 35;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this._date;
        int i5 = i2 + 113;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 82 / 0;
        }
        return str;
    }

    private final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 15;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this._amount;
            int i4 = 54 / 0;
        } else {
            str = this._amount;
        }
        int i5 = i2 + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }
}
