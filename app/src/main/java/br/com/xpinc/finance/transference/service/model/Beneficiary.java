package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/Beneficiary;", "", "Lbr/com/xpinc/finance/transference/service/model/BankDetail;", "bankDetail", "Lbr/com/xpinc/finance/transference/service/model/PersonData;", "personData", "<init>", "(Lbr/com/xpinc/finance/transference/service/model/BankDetail;Lbr/com/xpinc/finance/transference/service/model/PersonData;)V", "component1", "()Lbr/com/xpinc/finance/transference/service/model/BankDetail;", "component2", "()Lbr/com/xpinc/finance/transference/service/model/PersonData;", "copy", "(Lbr/com/xpinc/finance/transference/service/model/BankDetail;Lbr/com/xpinc/finance/transference/service/model/PersonData;)Lbr/com/xpinc/finance/transference/service/model/Beneficiary;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/transference/service/model/BankDetail;", "getBankDetail", "Lbr/com/xpinc/finance/transference/service/model/PersonData;", "getPersonData"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Beneficiary {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final BankDetail bankDetail;
    private final PersonData personData;

    public Beneficiary(BankDetail bankDetail, PersonData personData) {
        Intrinsics.checkNotNullParameter(bankDetail, "");
        Intrinsics.checkNotNullParameter(personData, "");
        this.bankDetail = bankDetail;
        this.personData = personData;
    }

    public final String toString() {
        int i = 2 % 2;
        BankDetail bankDetail = this.bankDetail;
        PersonData personData = this.personData;
        StringBuilder sb = new StringBuilder("Beneficiary(bankDetail=");
        sb.append(bankDetail);
        sb.append(", personData=");
        sb.append(personData);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.bankDetail.hashCode() * 31) + this.personData.hashCode();
        int i4 = FlutterError + 111;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PersonData getPersonData() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.personData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final BankDetail getBankDetail() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        BankDetail bankDetail = this.bankDetail;
        int i5 = i3 + 99;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return bankDetail;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 15;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof Beneficiary)) {
            int i4 = IsEnabledMessage + 57;
            FlutterError = i4 % 128;
            return i4 % 2 != 0;
        }
        Beneficiary beneficiary = (Beneficiary) other;
        if (Intrinsics.areEqual(this.bankDetail, beneficiary.bankDetail)) {
            return Intrinsics.areEqual(this.personData, beneficiary.personData);
        }
        int i5 = IsEnabledMessage + 125;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final Beneficiary copy(BankDetail bankDetail, PersonData personData) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankDetail, "");
        Intrinsics.checkNotNullParameter(personData, "");
        Beneficiary beneficiary = new Beneficiary(bankDetail, personData);
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return beneficiary;
        }
        throw null;
    }

    public final PersonData component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        PersonData personData = this.personData;
        int i4 = i3 + 43;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return personData;
        }
        obj.hashCode();
        throw null;
    }

    public final BankDetail component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bankDetail;
        }
        throw null;
    }

    public static /* synthetic */ Beneficiary copy$default(Beneficiary beneficiary, BankDetail bankDetail, PersonData personData, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 53;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            bankDetail = beneficiary.bankDetail;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 79;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                PersonData personData2 = beneficiary.personData;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            personData = beneficiary.personData;
        }
        return beneficiary.copy(bankDetail, personData);
    }
}
