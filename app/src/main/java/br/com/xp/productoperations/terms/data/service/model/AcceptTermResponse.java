package br.com.xp.productoperations.terms.data.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u000b"}, d2 = {"Lbr/com/xp/productoperations/terms/data/service/model/AcceptTermResponse;", "Landroid/os/Parcelable;", "", "id", "", "signed", "<init>", "(Ljava/lang/Long;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/Long;", "component2", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/Long;Ljava/lang/Boolean;)Lbr/com/xp/productoperations/terms/data/service/model/AcceptTermResponse;", "", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/Long;", "getId", "Ljava/lang/Boolean;", "getSigned"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcceptTermResponse implements Parcelable {
    public static final Parcelable.Creator<AcceptTermResponse> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Long id;
    private final Boolean signed;

    public AcceptTermResponse(@Json(name = "fund") Long l, Boolean bool) {
        this.id = l;
        this.signed = bool;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        Long l = this.id;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
            int i4 = IsEnabledMessageCompanion + 65;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        Boolean bool = this.signed;
        if (bool != null) {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        } else {
            int i6 = IsEnabledMessage + 67;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            dest.writeInt(0);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        Long l = this.id;
        Boolean bool = this.signed;
        StringBuilder sb = new StringBuilder("AcceptTermResponse(id=");
        sb.append(l);
        sb.append(", signed=");
        sb.append(bool);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        Long l = this.id;
        int iHashCode = 0;
        int iHashCode2 = l == null ? 0 : l.hashCode();
        Boolean bool = this.signed;
        Object obj = null;
        if (bool != null) {
            int i2 = IsEnabledMessage + 17;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                bool.hashCode();
                obj.hashCode();
                throw null;
            }
            iHashCode = bool.hashCode();
        }
        int i3 = (iHashCode2 * 31) + iHashCode;
        int i4 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return i3;
        }
        obj.hashCode();
        throw null;
    }

    public final Boolean getSigned() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Boolean bool = this.signed;
        int i5 = i3 + 51;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return bool;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Long getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 3;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Long l = this.id;
        int i5 = i2 + 19;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 3 / 0;
        }
        return l;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 117;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AcceptTermResponse)) {
            return false;
        }
        AcceptTermResponse acceptTermResponse = (AcceptTermResponse) other;
        if (!Intrinsics.areEqual(this.id, acceptTermResponse.id)) {
            return false;
        }
        if (Intrinsics.areEqual(this.signed, acceptTermResponse.signed)) {
            return true;
        }
        int i4 = IsEnabledMessage + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AcceptTermResponse> {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ AcceptTermResponse[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 111;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                newArray(i);
                throw null;
            }
            AcceptTermResponse[] acceptTermResponseArrNewArray = newArray(i);
            int i4 = IsEnabledMessage + 57;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return acceptTermResponseArrNewArray;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AcceptTermResponse[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 15;
            ColorUtilsCompanion = i4 % 128;
            Object obj = null;
            AcceptTermResponse[] acceptTermResponseArr = new AcceptTermResponse[i];
            if (i4 % 2 == 0) {
                throw null;
            }
            int i5 = i3 + 25;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return acceptTermResponseArr;
            }
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ AcceptTermResponse createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 119;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            AcceptTermResponse acceptTermResponseCreateFromParcel = createFromParcel(parcel);
            if (i3 != 0) {
                int i4 = 20 / 0;
            }
            return acceptTermResponseCreateFromParcel;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AcceptTermResponse createFromParcel(Parcel parcel) {
            Long lValueOf;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            Boolean boolValueOf = null;
            if (parcel.readInt() == 0) {
                int i2 = ColorUtilsCompanion + 25;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
                int i4 = ColorUtilsCompanion + 103;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
            if (parcel.readInt() == 0) {
                int i6 = IsEnabledMessage + 59;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new AcceptTermResponse(lValueOf, boolValueOf);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2 != 0 ? 0 : 1;
        int i5 = i3 + 27;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        throw null;
    }

    public final AcceptTermResponse copy(@Json(name = "fund") Long id, Boolean signed) {
        int i = 2 % 2;
        AcceptTermResponse acceptTermResponse = new AcceptTermResponse(id, signed);
        int i2 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return acceptTermResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 119;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.signed;
        int i5 = i2 + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final Long component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.id;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcceptTermResponse copy$default(AcceptTermResponse acceptTermResponse, Long l, Boolean bool, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 1;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i6 = i3 + 123;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                Long l2 = acceptTermResponse.id;
                obj2.hashCode();
                throw null;
            }
            l = acceptTermResponse.id;
        }
        if ((i & 2) != 0) {
            int i7 = i3 + 13;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            bool = acceptTermResponse.signed;
        }
        AcceptTermResponse acceptTermResponseCopy = acceptTermResponse.copy(l, bool);
        int i9 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i9 % 128;
        if (i9 % 2 != 0) {
            return acceptTermResponseCopy;
        }
        throw null;
    }

    static {
        int i = FlutterError + 101;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
