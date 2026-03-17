package br.com.xp.productoperations.acquisition.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\bJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/CustomerBoundCompany;", "Landroid/os/Parcelable;", "", FirebaseAnalytics.Param.TERM, "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/productoperations/acquisition/domain/model/CustomerBoundCompany;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTerm", "getTitle"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CustomerBoundCompany implements Parcelable {
    public static final Parcelable.Creator<CustomerBoundCompany> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String term;
    private final String title;

    public CustomerBoundCompany(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.term = str;
        this.title = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.term);
        dest.writeString(this.title);
        int i4 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.term;
        String str2 = this.title;
        StringBuilder sb = new StringBuilder("CustomerBoundCompany(term=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.term.hashCode() >>> 118) / this.title.hashCode() : (this.term.hashCode() * 31) + this.title.hashCode();
        int i3 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getTerm() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 5;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.term;
            int i4 = 86 / 0;
        } else {
            str = this.term;
        }
        int i5 = i2 + 59;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomerBoundCompany)) {
            return false;
        }
        CustomerBoundCompany customerBoundCompany = (CustomerBoundCompany) other;
        if (!Intrinsics.areEqual(this.term, customerBoundCompany.term)) {
            return false;
        }
        if (Intrinsics.areEqual(this.title, customerBoundCompany.title)) {
            return true;
        }
        int i3 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return false;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CustomerBoundCompany> {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CustomerBoundCompany[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 41;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            CustomerBoundCompany[] customerBoundCompanyArrColorUtils = ColorUtils(i);
            int i5 = IsEnabledMessageCompanion + 17;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return customerBoundCompanyArrColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static CustomerBoundCompany[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 35;
            IsEnabledMessageCompanion = i3 % 128;
            CustomerBoundCompany[] customerBoundCompanyArr = new CustomerBoundCompany[i];
            if (i3 % 2 == 0) {
                return customerBoundCompanyArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CustomerBoundCompany createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 83;
            FlutterError = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                ColorUtilsCompanion(parcel);
                throw null;
            }
            CustomerBoundCompany customerBoundCompanyColorUtilsCompanion = ColorUtilsCompanion(parcel);
            int i3 = IsEnabledMessageCompanion + 13;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return customerBoundCompanyColorUtilsCompanion;
            }
            obj.hashCode();
            throw null;
        }

        private static CustomerBoundCompany ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            CustomerBoundCompany customerBoundCompany = new CustomerBoundCompany(parcel.readString(), parcel.readString());
            int i2 = IsEnabledMessageCompanion + 69;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return customerBoundCompany;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 73;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final CustomerBoundCompany copy(String term, String title) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(term, "");
        Intrinsics.checkNotNullParameter(title, "");
        CustomerBoundCompany customerBoundCompany = new CustomerBoundCompany(term, title);
        int i2 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return customerBoundCompany;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 53;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.term;
        int i4 = i3 + 83;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ CustomerBoundCompany copy$default(CustomerBoundCompany customerBoundCompany, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 17;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = customerBoundCompany.term;
        }
        if ((i & 2) != 0) {
            int i6 = i3 + 123;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str2 = customerBoundCompany.title;
        }
        return customerBoundCompany.copy(str, str2);
    }

    static {
        int i = FlutterError + 21;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
