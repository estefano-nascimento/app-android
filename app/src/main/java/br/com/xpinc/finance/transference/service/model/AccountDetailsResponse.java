package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000bJ\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/AccountDetailsResponse;", "", "", "brand", "", "accountCode", "Lbr/com/xpinc/finance/transference/service/model/PersonalInformation;", "personalInformation", "<init>", "(ILjava/lang/String;Lbr/com/xpinc/finance/transference/service/model/PersonalInformation;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()Lbr/com/xpinc/finance/transference/service/model/PersonalInformation;", "copy", "(ILjava/lang/String;Lbr/com/xpinc/finance/transference/service/model/PersonalInformation;)Lbr/com/xpinc/finance/transference/service/model/AccountDetailsResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getBrand", "Ljava/lang/String;", "getAccountCode", "Lbr/com/xpinc/finance/transference/service/model/PersonalInformation;", "getPersonalInformation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AccountDetailsResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String accountCode;
    private final int brand;
    private final PersonalInformation personalInformation;

    public AccountDetailsResponse(int i, String str, PersonalInformation personalInformation) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(personalInformation, "");
        this.brand = i;
        this.accountCode = str;
        this.personalInformation = personalInformation;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.brand;
        String str = this.accountCode;
        PersonalInformation personalInformation = this.personalInformation;
        StringBuilder sb = new StringBuilder("AccountDetailsResponse(brand=");
        sb.append(i2);
        sb.append(", accountCode=");
        sb.append(str);
        sb.append(", personalInformation=");
        sb.append(personalInformation);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 9;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        FlutterError = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (((this.brand % 115) + this.accountCode.hashCode()) / 29) - this.personalInformation.hashCode() : (((this.brand * 31) + this.accountCode.hashCode()) * 31) + this.personalInformation.hashCode();
        int i3 = FlutterError + 89;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 55 / 0;
        }
        return iHashCode;
    }

    public final PersonalInformation getPersonalInformation() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        PersonalInformation personalInformation = this.personalInformation;
        int i5 = i3 + 35;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return personalInformation;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getBrand() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.brand;
        int i6 = i3 + 69;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getAccountCode() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.accountCode;
        int i4 = i2 + 71;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountDetailsResponse)) {
            return false;
        }
        AccountDetailsResponse accountDetailsResponse = (AccountDetailsResponse) other;
        if (this.brand != accountDetailsResponse.brand) {
            return false;
        }
        if (!Intrinsics.areEqual(this.accountCode, accountDetailsResponse.accountCode)) {
            int i4 = IsEnabledMessageCompanion + 43;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.personalInformation, accountDetailsResponse.personalInformation)) {
            return true;
        }
        int i6 = FlutterError + 35;
        IsEnabledMessageCompanion = i6 % 128;
        return i6 % 2 == 0;
    }

    public final AccountDetailsResponse copy(int brand, String accountCode, PersonalInformation personalInformation) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(accountCode, "");
        Intrinsics.checkNotNullParameter(personalInformation, "");
        AccountDetailsResponse accountDetailsResponse = new AccountDetailsResponse(brand, accountCode, personalInformation);
        int i2 = IsEnabledMessageCompanion + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 0 / 0;
        }
        return accountDetailsResponse;
    }

    public final PersonalInformation component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        PersonalInformation personalInformation = this.personalInformation;
        int i5 = i3 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 1 / 0;
        }
        return personalInformation;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.accountCode;
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.brand;
        int i5 = i3 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public static /* synthetic */ AccountDetailsResponse copy$default(AccountDetailsResponse accountDetailsResponse, int i, String str, PersonalInformation personalInformation, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            i = accountDetailsResponse.brand;
        }
        if ((i2 & 2) != 0) {
            int i4 = FlutterError;
            int i5 = i4 + 81;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            String str2 = accountDetailsResponse.accountCode;
            int i7 = i4 + 115;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            str = str2;
        }
        if ((i2 & 4) != 0) {
            int i9 = FlutterError + 7;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            personalInformation = accountDetailsResponse.personalInformation;
        }
        return accountDetailsResponse.copy(i, str, personalInformation);
    }
}
