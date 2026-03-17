package br.com.xpinc.finance.transference.service.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0005HÂ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\\\u0010\u001a\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b!\u0010\u0013J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010$R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b'\u0010\u0015R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b(\u0010\u0010R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b*\u0010\u0019"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/ToThirdPartyAccountWithdrawalResponse;", "Lbr/com/xpinc/finance/transference/service/model/DoWithdrawalResponse;", "", "_amount", "_date", "", "_status", "Lbr/com/xpinc/finance/transference/service/model/Person;", "beneficiary", "sender", "authCode", "Lbr/com/xpinc/finance/transference/service/model/RequestInfo;", "requestInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILbr/com/xpinc/finance/transference/service/model/Person;Lbr/com/xpinc/finance/transference/service/model/Person;Ljava/lang/String;Lbr/com/xpinc/finance/transference/service/model/RequestInfo;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "()Lbr/com/xpinc/finance/transference/service/model/Person;", "component5", "component6", "component7", "()Lbr/com/xpinc/finance/transference/service/model/RequestInfo;", "copy", "(Ljava/lang/String;Ljava/lang/String;ILbr/com/xpinc/finance/transference/service/model/Person;Lbr/com/xpinc/finance/transference/service/model/Person;Ljava/lang/String;Lbr/com/xpinc/finance/transference/service/model/RequestInfo;)Lbr/com/xpinc/finance/transference/service/model/ToThirdPartyAccountWithdrawalResponse;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "I", "Lbr/com/xpinc/finance/transference/service/model/Person;", "getBeneficiary", "getSender", "getAuthCode", "Lbr/com/xpinc/finance/transference/service/model/RequestInfo;", "getRequestInfo"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToThirdPartyAccountWithdrawalResponse extends DoWithdrawalResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String _amount;
    private final String _date;
    private final int _status;
    private final String authCode;
    private final Person beneficiary;
    private final RequestInfo requestInfo;
    private final Person sender;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToThirdPartyAccountWithdrawalResponse(@Json(name = "amount") String str, @Json(name = "date") String str2, @Json(name = "status") int i, Person person, Person person2, String str3, RequestInfo requestInfo) {
        super(str, str2, i, false);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(requestInfo, "");
        this._amount = str;
        this._date = str2;
        this._status = i;
        this.beneficiary = person;
        this.sender = person2;
        this.authCode = str3;
        this.requestInfo = requestInfo;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this._amount;
        String str2 = this._date;
        int i2 = this._status;
        Person person = this.beneficiary;
        Person person2 = this.sender;
        String str3 = this.authCode;
        RequestInfo requestInfo = this.requestInfo;
        StringBuilder sb = new StringBuilder("ToThirdPartyAccountWithdrawalResponse(_amount=");
        sb.append(str);
        sb.append(", _date=");
        sb.append(str2);
        sb.append(", _status=");
        sb.append(i2);
        sb.append(", beneficiary=");
        sb.append(person);
        sb.append(", sender=");
        sb.append(person2);
        sb.append(", authCode=");
        sb.append(str3);
        sb.append(", requestInfo=");
        sb.append(requestInfo);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 101;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this._amount.hashCode();
        int iHashCode3 = this._date.hashCode();
        int i2 = this._status;
        Person person = this.beneficiary;
        int iHashCode4 = 0;
        int iHashCode5 = person == null ? 0 : person.hashCode();
        Person person2 = this.sender;
        if (person2 == null) {
            iHashCode = 0;
        } else {
            iHashCode = person2.hashCode();
            int i3 = IsEnabledMessage + 119;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        String str = this.authCode;
        if (str != null) {
            int i5 = IsEnabledMessage + 61;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 98 / 0;
                iHashCode4 = str.hashCode();
            } else {
                iHashCode4 = str.hashCode();
            }
            int i7 = FlutterError + 23;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        return (((((((((((iHashCode2 * 31) + iHashCode3) * 31) + i2) * 31) + iHashCode5) * 31) + iHashCode) * 31) + iHashCode4) * 31) + this.requestInfo.hashCode();
    }

    public final Person getSender() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.sender;
        }
        throw null;
    }

    public final RequestInfo getRequestInfo() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        RequestInfo requestInfo = this.requestInfo;
        int i5 = i3 + 65;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return requestInfo;
        }
        throw null;
    }

    public final Person getBeneficiary() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Person person = this.beneficiary;
        int i5 = i3 + 69;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return person;
    }

    public final String getAuthCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.authCode;
        int i5 = i3 + 19;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToThirdPartyAccountWithdrawalResponse)) {
            int i2 = IsEnabledMessage + 11;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        ToThirdPartyAccountWithdrawalResponse toThirdPartyAccountWithdrawalResponse = (ToThirdPartyAccountWithdrawalResponse) other;
        if (!Intrinsics.areEqual(this._amount, toThirdPartyAccountWithdrawalResponse._amount)) {
            int i4 = FlutterError + 101;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this._date, toThirdPartyAccountWithdrawalResponse._date) || this._status != toThirdPartyAccountWithdrawalResponse._status) {
            return false;
        }
        if (!Intrinsics.areEqual(this.beneficiary, toThirdPartyAccountWithdrawalResponse.beneficiary)) {
            int i6 = FlutterError + 87;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.sender, toThirdPartyAccountWithdrawalResponse.sender) || !Intrinsics.areEqual(this.authCode, toThirdPartyAccountWithdrawalResponse.authCode)) {
            return false;
        }
        if (Intrinsics.areEqual(this.requestInfo, toThirdPartyAccountWithdrawalResponse.requestInfo)) {
            return true;
        }
        int i8 = IsEnabledMessage + 21;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final ToThirdPartyAccountWithdrawalResponse copy(@Json(name = "amount") String _amount, @Json(name = "date") String _date, @Json(name = "status") int _status, Person beneficiary, Person sender, String authCode, RequestInfo requestInfo) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(_amount, "");
        Intrinsics.checkNotNullParameter(_date, "");
        Intrinsics.checkNotNullParameter(requestInfo, "");
        ToThirdPartyAccountWithdrawalResponse toThirdPartyAccountWithdrawalResponse = new ToThirdPartyAccountWithdrawalResponse(_amount, _date, _status, beneficiary, sender, authCode, requestInfo);
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return toThirdPartyAccountWithdrawalResponse;
    }

    public final RequestInfo component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        RequestInfo requestInfo = this.requestInfo;
        int i5 = i3 + 47;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return requestInfo;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.authCode;
        int i5 = i3 + 59;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Person component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Person person = this.sender;
        int i5 = i3 + 63;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return person;
    }

    public final Person component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Person person = this.beneficiary;
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
        return person;
    }

    public static /* synthetic */ ToThirdPartyAccountWithdrawalResponse copy$default(ToThirdPartyAccountWithdrawalResponse toThirdPartyAccountWithdrawalResponse, String str, String str2, int i, Person person, Person person2, String str3, RequestInfo requestInfo, int i2, Object obj) {
        String str4;
        Person person3;
        RequestInfo requestInfo2;
        int i3 = 2 % 2;
        int i4 = FlutterError;
        int i5 = i4 + 53;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0 || (i2 & 1) == 0) {
            str4 = str;
        } else {
            str4 = toThirdPartyAccountWithdrawalResponse._amount;
            int i6 = i4 + 111;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        String str5 = (i2 & 2) != 0 ? toThirdPartyAccountWithdrawalResponse._date : str2;
        int i8 = (i2 & 4) != 0 ? toThirdPartyAccountWithdrawalResponse._status : i;
        if ((i2 & 8) != 0) {
            person3 = toThirdPartyAccountWithdrawalResponse.beneficiary;
            int i9 = IsEnabledMessage + 101;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
        } else {
            person3 = person;
        }
        Person person4 = (i2 & 16) != 0 ? toThirdPartyAccountWithdrawalResponse.sender : person2;
        String str6 = (i2 & 32) != 0 ? toThirdPartyAccountWithdrawalResponse.authCode : str3;
        if ((i2 & 64) != 0) {
            int i11 = FlutterError + 53;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            requestInfo2 = toThirdPartyAccountWithdrawalResponse.requestInfo;
            if (i12 == 0) {
                int i13 = 75 / 0;
            }
        } else {
            requestInfo2 = requestInfo;
        }
        return toThirdPartyAccountWithdrawalResponse.copy(str4, str5, i8, person3, person4, str6, requestInfo2);
    }

    private final int component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this._status;
        int i5 = i3 + 55;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 89 / 0;
        }
        return i4;
    }

    private final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this._date;
        int i5 = i2 + 33;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    private final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this._amount;
        }
        throw null;
    }
}
