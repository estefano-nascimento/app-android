package br.com.xp.shared.repositories.auth.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.Json;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f\u0012\u000e\b\u0001\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003¢\u0006\u0004\b\u001f\u0010 Jf\u0010!\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00042\b\b\u0003\u0010\t\u001a\u00020\b2\b\b\u0003\u0010\u000b\u001a\u00020\n2\b\b\u0003\u0010\r\u001a\u00020\f2\u000e\b\u0003\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0001¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0002¢\u0006\u0004\b#\u0010\u0014J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010\u0014J\u0010\u0010*\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b*\u0010\u0016J\u001d\u0010/\u001a\u00020.2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0002¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00101\u001a\u0004\b2\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00103\u001a\u0004\b4\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00101\u001a\u0004\b5\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00103\u001a\u0004\b6\u0010\u0016R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00107\u001a\u0004\b8\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00109\u001a\u0004\b:\u0010\u001cR\u001a\u0010\r\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010;\u001a\u0004\b<\u0010\u001eR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010=\u001a\u0004\b>\u0010 "}, d2 = {"Lbr/com/xp/shared/repositories/auth/model/CustomerInfo;", "Landroid/os/Parcelable;", "", "customerId", "", "cdAssessor", "clientCode", "cpf", "Lbr/com/xp/shared/repositories/auth/model/BasicData;", "basicData", "Lbr/com/xp/shared/repositories/auth/model/PersonData;", "personData", "Lbr/com/xp/shared/repositories/auth/model/FinancialData;", "financialData", "", "Lbr/com/xp/shared/repositories/auth/model/AccountData;", "accountDatas", "<init>", "(ILjava/lang/String;ILjava/lang/String;Lbr/com/xp/shared/repositories/auth/model/BasicData;Lbr/com/xp/shared/repositories/auth/model/PersonData;Lbr/com/xp/shared/repositories/auth/model/FinancialData;Ljava/util/List;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Lbr/com/xp/shared/repositories/auth/model/BasicData;", "component6", "()Lbr/com/xp/shared/repositories/auth/model/PersonData;", "component7", "()Lbr/com/xp/shared/repositories/auth/model/FinancialData;", "component8", "()Ljava/util/List;", "copy", "(ILjava/lang/String;ILjava/lang/String;Lbr/com/xp/shared/repositories/auth/model/BasicData;Lbr/com/xp/shared/repositories/auth/model/PersonData;Lbr/com/xp/shared/repositories/auth/model/FinancialData;Ljava/util/List;)Lbr/com/xp/shared/repositories/auth/model/CustomerInfo;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getCustomerId", "Ljava/lang/String;", "getCdAssessor", "getClientCode", "getCpf", "Lbr/com/xp/shared/repositories/auth/model/BasicData;", "getBasicData", "Lbr/com/xp/shared/repositories/auth/model/PersonData;", "getPersonData", "Lbr/com/xp/shared/repositories/auth/model/FinancialData;", "getFinancialData", "Ljava/util/List;", "getAccountDatas"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CustomerInfo implements Parcelable {
    public static final Parcelable.Creator<CustomerInfo> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final List<AccountData> accountDatas;
    private final BasicData basicData;
    private final String cdAssessor;
    private final int clientCode;
    private final String cpf;
    private final int customerId;
    private final FinancialData financialData;
    private final PersonData personData;

    public CustomerInfo(@Json(name = "idCliente") int i, @Json(name = "cdAssessor") String str, @Json(name = "cdCliente") int i2, @Json(name = "cpf") String str2, @Json(name = "dadosBasicos") BasicData basicData, @Json(name = "dadosPessoais") PersonData personData, @Json(name = "dadosFinanceiros") FinancialData financialData, @Json(name = "dadosConta") List<AccountData> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(basicData, "");
        Intrinsics.checkNotNullParameter(personData, "");
        Intrinsics.checkNotNullParameter(financialData, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.customerId = i;
        this.cdAssessor = str;
        this.clientCode = i2;
        this.cpf = str2;
        this.basicData = basicData;
        this.personData = personData;
        this.financialData = financialData;
        this.accountDatas = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeInt(this.customerId);
        dest.writeString(this.cdAssessor);
        dest.writeInt(this.clientCode);
        dest.writeString(this.cpf);
        this.basicData.writeToParcel(dest, flags);
        this.personData.writeToParcel(dest, flags);
        this.financialData.writeToParcel(dest, flags);
        List<AccountData> list = this.accountDatas;
        dest.writeInt(list.size());
        Iterator<AccountData> it = list.iterator();
        while (!(!it.hasNext())) {
            int i2 = ColorUtils + 67;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                it.next().writeToParcel(dest, flags);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            it.next().writeToParcel(dest, flags);
            int i3 = ColorUtils + 7;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.customerId;
        String str = this.cdAssessor;
        int i3 = this.clientCode;
        String str2 = this.cpf;
        BasicData basicData = this.basicData;
        PersonData personData = this.personData;
        FinancialData financialData = this.financialData;
        List<AccountData> list = this.accountDatas;
        StringBuilder sb = new StringBuilder("CustomerInfo(customerId=");
        sb.append(i2);
        sb.append(", cdAssessor=");
        sb.append(str);
        sb.append(", clientCode=");
        sb.append(i3);
        sb.append(", cpf=");
        sb.append(str2);
        sb.append(", basicData=");
        sb.append(basicData);
        sb.append(", personData=");
        sb.append(personData);
        sb.append(", financialData=");
        sb.append(financialData);
        sb.append(", accountDatas=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i4 = IsEnabledMessage + 73;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 83 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((this.customerId * 31) + this.cdAssessor.hashCode()) * 31) + this.clientCode) * 31) + this.cpf.hashCode()) * 31) + this.basicData.hashCode()) * 31) + this.personData.hashCode()) * 31) + this.financialData.hashCode()) * 31) + this.accountDatas.hashCode();
        int i4 = ColorUtils + 23;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final PersonData getPersonData() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 29;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        PersonData personData = this.personData;
        int i5 = i2 + 99;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return personData;
    }

    public final FinancialData getFinancialData() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.financialData;
        }
        throw null;
    }

    public final int getCustomerId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.customerId;
        }
        throw null;
    }

    public final String getCpf() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 5;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.cpf;
        int i5 = i2 + 49;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getClientCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.clientCode;
        int i5 = i3 + 39;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 83 / 0;
        }
        return i4;
    }

    public final String getCdAssessor() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.cdAssessor;
        }
        throw null;
    }

    public final BasicData getBasicData() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 17;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        BasicData basicData = this.basicData;
        int i4 = i2 + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return basicData;
        }
        obj.hashCode();
        throw null;
    }

    public final List<AccountData> getAccountDatas() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 47;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<AccountData> list = this.accountDatas;
        int i4 = i2 + 93;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 80 / 0;
        }
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 85;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomerInfo)) {
            int i5 = i4 + 19;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        CustomerInfo customerInfo = (CustomerInfo) other;
        if (this.customerId != customerInfo.customerId) {
            int i7 = i2 + 85;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 15 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.cdAssessor, customerInfo.cdAssessor)) {
            int i9 = IsEnabledMessage + 31;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (this.clientCode != customerInfo.clientCode || !Intrinsics.areEqual(this.cpf, customerInfo.cpf)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.basicData, customerInfo.basicData)) {
            int i11 = IsEnabledMessage + 107;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.personData, customerInfo.personData)) {
            return false;
        }
        if (Intrinsics.areEqual(this.financialData, customerInfo.financialData)) {
            return Intrinsics.areEqual(this.accountDatas, customerInfo.accountDatas);
        }
        int i13 = IsEnabledMessage;
        int i14 = i13 + 69;
        ColorUtils = i14 % 128;
        int i15 = i14 % 2;
        int i16 = i13 + 51;
        ColorUtils = i16 % 128;
        if (i16 % 2 != 0) {
            return false;
        }
        obj.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtils = i2 % 128;
        return i2 % 2 == 0 ? 1 : 0;
    }

    public final CustomerInfo copy(@Json(name = "idCliente") int customerId, @Json(name = "cdAssessor") String cdAssessor, @Json(name = "cdCliente") int clientCode, @Json(name = "cpf") String cpf, @Json(name = "dadosBasicos") BasicData basicData, @Json(name = "dadosPessoais") PersonData personData, @Json(name = "dadosFinanceiros") FinancialData financialData, @Json(name = "dadosConta") List<AccountData> accountDatas) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(cdAssessor, "");
        Intrinsics.checkNotNullParameter(cpf, "");
        Intrinsics.checkNotNullParameter(basicData, "");
        Intrinsics.checkNotNullParameter(personData, "");
        Intrinsics.checkNotNullParameter(financialData, "");
        Intrinsics.checkNotNullParameter(accountDatas, "");
        CustomerInfo customerInfo = new CustomerInfo(customerId, cdAssessor, clientCode, cpf, basicData, personData, financialData, accountDatas);
        int i2 = IsEnabledMessage + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return customerInfo;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<AccountData> component8() {
        List<AccountData> list;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 55;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            list = this.accountDatas;
            int i4 = 5 / 0;
        } else {
            list = this.accountDatas;
        }
        int i5 = i2 + 49;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final FinancialData component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 93;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        FinancialData financialData = this.financialData;
        int i5 = i2 + 67;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return financialData;
    }

    public final PersonData component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 59;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        PersonData personData = this.personData;
        int i4 = i2 + 29;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 83 / 0;
        }
        return personData;
    }

    public final BasicData component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 19;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        BasicData basicData = this.basicData;
        int i5 = i2 + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 72 / 0;
        }
        return basicData;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CustomerInfo> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CustomerInfo[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 75;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            CustomerInfo[] customerInfoArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = IsEnabledMessageCompanion + 35;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 54 / 0;
            }
            return customerInfoArrIsEnabledMessage;
        }

        private static CustomerInfo[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 115;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            CustomerInfo[] customerInfoArr = new CustomerInfo[i];
            int i6 = i3 + 41;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return customerInfoArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CustomerInfo createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 29;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            CustomerInfo customerInfoFlutterError = FlutterError(parcel);
            int i4 = ColorUtilsCompanion + 121;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return customerInfoFlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static CustomerInfo FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            int i2 = parcel.readInt();
            String string = parcel.readString();
            int i3 = parcel.readInt();
            String string2 = parcel.readString();
            BasicData basicDataCreateFromParcel = BasicData.CREATOR.createFromParcel(parcel);
            PersonData personDataCreateFromParcel = PersonData.CREATOR.createFromParcel(parcel);
            FinancialData financialDataCreateFromParcel = FinancialData.CREATOR.createFromParcel(parcel);
            int i4 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i4);
            int i5 = IsEnabledMessageCompanion + 59;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            for (int i7 = 0; i7 != i4; i7++) {
                int i8 = IsEnabledMessageCompanion + 107;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                arrayList.add(AccountData.CREATOR.createFromParcel(parcel));
            }
            return new CustomerInfo(i2, string, i3, string2, basicDataCreateFromParcel, personDataCreateFromParcel, financialDataCreateFromParcel, arrayList);
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 105;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.cpf;
        int i5 = i2 + 67;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.clientCode;
        int i6 = i2 + 93;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.cdAssessor;
        int i4 = i3 + 15;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.customerId;
        int i5 = i3 + 55;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CustomerInfo copy$default(CustomerInfo customerInfo, int i, String str, int i2, String str2, BasicData basicData, PersonData personData, FinancialData financialData, List list, int i3, Object obj) {
        int i4;
        int i5;
        FinancialData financialData2;
        List list2;
        int i6 = 2 % 2;
        int i7 = IsEnabledMessage;
        int i8 = i7 + 99;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        Object obj2 = null;
        if ((i3 & 1) != 0) {
            int i10 = i7 + 9;
            ColorUtils = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = customerInfo.customerId;
                throw null;
            }
            i4 = customerInfo.customerId;
        } else {
            i4 = i;
        }
        String str3 = (i3 & 2) != 0 ? customerInfo.cdAssessor : str;
        if ((i3 & 4) != 0) {
            int i12 = i7 + 89;
            ColorUtils = i12 % 128;
            int i13 = i12 % 2;
            i5 = customerInfo.clientCode;
        } else {
            i5 = i2;
        }
        String str4 = (i3 & 8) != 0 ? customerInfo.cpf : str2;
        BasicData basicData2 = (i3 & 16) != 0 ? customerInfo.basicData : basicData;
        PersonData personData2 = (i3 & 32) != 0 ? customerInfo.personData : personData;
        if ((i3 & 64) != 0) {
            int i14 = i7 + 119;
            ColorUtils = i14 % 128;
            int i15 = i14 % 2;
            financialData2 = customerInfo.financialData;
        } else {
            financialData2 = financialData;
        }
        if ((i3 & 128) != 0) {
            int i16 = i7 + 75;
            int i17 = i16 % 128;
            ColorUtils = i17;
            if (i16 % 2 == 0) {
                List<AccountData> list3 = customerInfo.accountDatas;
                obj2.hashCode();
                throw null;
            }
            list2 = customerInfo.accountDatas;
            int i18 = i17 + 9;
            IsEnabledMessage = i18 % 128;
            int i19 = i18 % 2;
        } else {
            list2 = list;
        }
        return customerInfo.copy(i4, str3, i5, str4, basicData2, personData2, financialData2, list2);
    }

    static {
        int i = FlutterError + 63;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
