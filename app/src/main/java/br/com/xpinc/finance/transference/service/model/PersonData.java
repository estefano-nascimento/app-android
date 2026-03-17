package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/PersonData;", "", "", "beneficiaryDocument", "beneficiaryName", "Lbr/com/xpinc/finance/transference/service/model/PersonType;", "personType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/transference/service/model/PersonType;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/finance/transference/service/model/PersonType;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/transference/service/model/PersonType;)Lbr/com/xpinc/finance/transference/service/model/PersonData;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getBeneficiaryDocument", "getBeneficiaryName", "Lbr/com/xpinc/finance/transference/service/model/PersonType;", "getPersonType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PersonData {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String beneficiaryDocument;
    private final String beneficiaryName;
    private final PersonType personType;

    public PersonData(String str, String str2, PersonType personType) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(personType, "");
        this.beneficiaryDocument = str;
        this.beneficiaryName = str2;
        this.personType = personType;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.beneficiaryDocument;
        String str2 = this.beneficiaryName;
        PersonType personType = this.personType;
        StringBuilder sb = new StringBuilder("PersonData(beneficiaryDocument=");
        sb.append(str);
        sb.append(", beneficiaryName=");
        sb.append(str2);
        sb.append(", personType=");
        sb.append(personType);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.beneficiaryDocument.hashCode() * 31) + this.beneficiaryName.hashCode()) * 31) + this.personType.hashCode();
        int i4 = ColorUtils + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PersonType getPersonType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        PersonType personType = this.personType;
        int i5 = i3 + 69;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return personType;
    }

    public final String getBeneficiaryName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.beneficiaryName;
        int i5 = i3 + 3;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBeneficiaryDocument() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.beneficiaryDocument;
            int i4 = 64 / 0;
        } else {
            str = this.beneficiaryDocument;
        }
        int i5 = i3 + 79;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 46 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 89;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof PersonData)) {
            int i4 = ColorUtils + 33;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        PersonData personData = (PersonData) other;
        if (!Intrinsics.areEqual(this.beneficiaryDocument, personData.beneficiaryDocument)) {
            int i6 = IsEnabledMessage + 71;
            int i7 = i6 % 128;
            ColorUtils = i7;
            int i8 = i6 % 2;
            int i9 = i7 + 101;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.beneficiaryName, personData.beneficiaryName)) {
            int i11 = IsEnabledMessage + 37;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (this.personType == personData.personType) {
            return true;
        }
        int i13 = IsEnabledMessage + 93;
        ColorUtils = i13 % 128;
        return i13 % 2 == 0;
    }

    public final PersonData copy(String beneficiaryDocument, String beneficiaryName, PersonType personType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(beneficiaryDocument, "");
        Intrinsics.checkNotNullParameter(beneficiaryName, "");
        Intrinsics.checkNotNullParameter(personType, "");
        PersonData personData = new PersonData(beneficiaryDocument, beneficiaryName, personType);
        int i2 = IsEnabledMessage + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return personData;
    }

    public final PersonType component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.personType;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.beneficiaryName;
        int i5 = i3 + 65;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.beneficiaryDocument;
        int i5 = i2 + 37;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ PersonData copy$default(PersonData personData, String str, String str2, PersonType personType, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 51;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 63;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                String str3 = personData.beneficiaryDocument;
                throw null;
            }
            str = personData.beneficiaryDocument;
        }
        if ((i & 2) != 0) {
            str2 = personData.beneficiaryName;
        }
        if ((i & 4) != 0) {
            personType = personData.personType;
        }
        return personData.copy(str, str2, personType);
    }
}
