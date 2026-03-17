package br.com.xp.carteira.splash.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b"}, d2 = {"Lbr/com/xp/carteira/splash/domain/model/FinancialData;", "Landroid/os/Parcelable;", "", "salary", "financialInvestmentsValue", "otherIncomeValue", "movablePropertyValue", "realStateValue", "<init>", "(DDDDD)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "describeContents", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "D", "getSalary", "()D", "getFinancialInvestmentsValue", "getOtherIncomeValue", "getMovablePropertyValue", "getRealStateValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinancialData implements Parcelable {
    public static final Parcelable.Creator<FinancialData> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 0;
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
        Class<?> cls;
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 65;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        Class<?> cls2 = getClass();
        if (other != null) {
            int i4 = IsEnabledMessage + 35;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            cls = other.getClass();
            int i6 = IsEnabledMessage + 67;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            int i8 = IsEnabledMessageCompanion + 1;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        Intrinsics.checkNotNull(other, "");
        FinancialData financialData = (FinancialData) other;
        if (this.salary == financialData.salary) {
            int i10 = IsEnabledMessage + 63;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            if (this.financialInvestmentsValue == financialData.financialInvestmentsValue && this.otherIncomeValue == financialData.otherIncomeValue && this.movablePropertyValue == financialData.movablePropertyValue && this.realStateValue == financialData.realStateValue) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iM = ResponseStatus$$ExternalSyntheticBackport0.m(this.salary);
        int iM2 = ResponseStatus$$ExternalSyntheticBackport0.m(this.financialInvestmentsValue);
        int iM3 = ResponseStatus$$ExternalSyntheticBackport0.m(this.otherIncomeValue);
        int iM4 = (((((((iM * 31) + iM2) * 31) + iM3) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.movablePropertyValue)) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.realStateValue);
        int i4 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iM4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeDouble(this.salary);
        dest.writeDouble(this.financialInvestmentsValue);
        dest.writeDouble(this.otherIncomeValue);
        dest.writeDouble(this.movablePropertyValue);
        dest.writeDouble(this.realStateValue);
        int i4 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final double getSalary() {
        double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            d = this.salary;
            int i4 = 87 / 0;
        } else {
            d = this.salary;
        }
        int i5 = i2 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<FinancialData> {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ FinancialData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 79;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            FinancialData[] financialDataArrNewArray = newArray(i);
            int i5 = FlutterError + 5;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return financialDataArrNewArray;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FinancialData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 1;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            FinancialData[] financialDataArr = new FinancialData[i];
            int i6 = i3 + 25;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return financialDataArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ FinancialData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 73;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            FinancialData financialDataCreateFromParcel = createFromParcel(parcel);
            int i4 = ColorUtils + 83;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return financialDataCreateFromParcel;
            }
            throw null;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FinancialData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            FinancialData financialData = new FinancialData(parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble());
            int i2 = ColorUtils + 97;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return financialData;
        }
    }

    public final double getRealStateValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.realStateValue;
        int i5 = i3 + 77;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getOtherIncomeValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.otherIncomeValue;
        }
        throw null;
    }

    public final double getMovablePropertyValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.movablePropertyValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getFinancialInvestmentsValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 9;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.financialInvestmentsValue;
        int i5 = i2 + 57;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 61;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 41;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
