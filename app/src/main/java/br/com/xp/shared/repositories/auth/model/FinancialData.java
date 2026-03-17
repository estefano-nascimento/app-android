package br.com.xp.shared.repositories.auth.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b"}, d2 = {"Lbr/com/xp/shared/repositories/auth/model/FinancialData;", "Landroid/os/Parcelable;", "", "salary", "financialInvestmentsValue", "otherIncomeValue", "movablePropertyValue", "realStateValue", "<init>", "(DDDDD)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "describeContents", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "D", "getSalary", "()D", "getFinancialInvestmentsValue", "getOtherIncomeValue", "getMovablePropertyValue", "getRealStateValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinancialData implements Parcelable {
    public static final Parcelable.Creator<FinancialData> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final double financialInvestmentsValue;
    private final double movablePropertyValue;
    private final double otherIncomeValue;
    private final double realStateValue;
    private final double salary;

    public FinancialData(@Json(name = "salarioCliente") double d, @Json(name = "valorAplicacoesFinanceiras") double d2, @Json(name = "valorOutrosRedimentos") double d3, @Json(name = "valorBensMoveis") double d4, @Json(name = "valorBensImoveis") double d5) {
        this.salary = d;
        this.financialInvestmentsValue = d2;
        this.otherIncomeValue = d3;
        this.movablePropertyValue = d4;
        this.realStateValue = d5;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            Intrinsics.checkNotNull(other, "");
            FinancialData financialData = (FinancialData) other;
            if (this.salary == financialData.salary && this.financialInvestmentsValue == financialData.financialInvestmentsValue && this.otherIncomeValue == financialData.otherIncomeValue) {
                int i2 = IsEnabledMessageCompanion;
                int i3 = i2 + 99;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    double d = financialData.movablePropertyValue;
                    throw null;
                }
                if (this.movablePropertyValue == financialData.movablePropertyValue && this.realStateValue == financialData.realStateValue) {
                    int i4 = i2 + 57;
                    ColorUtilsCompanion = i4 % 128;
                    return i4 % 2 == 0;
                }
            }
            return false;
        }
        int i5 = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.salary);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.financialInvestmentsValue);
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.otherIncomeValue);
        int iM4 = (((((((iM * 31) + iM2) * 31) + iM3) * 31) + UByte$$ExternalSyntheticBackport0.m(this.movablePropertyValue)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.realStateValue);
        int i4 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iM4;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 != 0) {
            dest.writeDouble(this.salary);
            dest.writeDouble(this.financialInvestmentsValue);
            dest.writeDouble(this.otherIncomeValue);
            dest.writeDouble(this.movablePropertyValue);
            dest.writeDouble(this.realStateValue);
            return;
        }
        dest.writeDouble(this.salary);
        dest.writeDouble(this.financialInvestmentsValue);
        dest.writeDouble(this.otherIncomeValue);
        dest.writeDouble(this.movablePropertyValue);
        dest.writeDouble(this.realStateValue);
        throw null;
    }

    public final double getSalary() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 35;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.salary;
        int i5 = i2 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<FinancialData> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ FinancialData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 123;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            FinancialData[] financialDataArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i5 = ColorUtilsCompanion + 27;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 33 / 0;
            }
            return financialDataArrColorUtilsCompanion;
        }

        private static FinancialData[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 53;
            ColorUtilsCompanion = i3 % 128;
            FinancialData[] financialDataArr = new FinancialData[i];
            if (i3 % 2 != 0) {
                return financialDataArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ FinancialData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 93;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            FinancialData financialDataColorUtilsCompanion = ColorUtilsCompanion(parcel);
            int i4 = ColorUtilsCompanion + 29;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return financialDataColorUtilsCompanion;
        }

        private static FinancialData ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            FinancialData financialData = new FinancialData(parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble());
            int i2 = FlutterError + 81;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return financialData;
            }
            throw null;
        }
    }

    public final double getRealStateValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.realStateValue;
        int i5 = i3 + 97;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final double getOtherIncomeValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 47;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.otherIncomeValue;
        int i5 = i2 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getMovablePropertyValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        double d = this.movablePropertyValue;
        int i4 = i2 + 81;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double getFinancialInvestmentsValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 47;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.financialInvestmentsValue;
        int i5 = i2 + 57;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 21;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    static {
        int i = FlutterError + 51;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
