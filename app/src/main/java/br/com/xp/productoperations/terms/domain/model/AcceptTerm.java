package br.com.xp.productoperations.terms.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u000b"}, d2 = {"Lbr/com/xp/productoperations/terms/domain/model/AcceptTerm;", "Landroid/os/Parcelable;", "", "id", "", "signed", "<init>", "(JZ)V", "component1", "()J", "component2", "()Z", "copy", "(JZ)Lbr/com/xp/productoperations/terms/domain/model/AcceptTerm;", "", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "J", "getId", "Z", "getSigned"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcceptTerm implements Parcelable {
    public static final Parcelable.Creator<AcceptTerm> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessageCompanion;
    private final long id;
    private final boolean signed;

    public AcceptTerm(long j, boolean z) {
        this.id = j;
        this.signed = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeLong(this.id);
        dest.writeInt(this.signed ? 1 : 0);
        int i4 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        long j = this.id;
        boolean z = this.signed;
        StringBuilder sb = new StringBuilder("AcceptTerm(id=");
        sb.append(j);
        sb.append(", signed=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iM = (ResponseStatus$$ExternalSyntheticBackport0.m(this.id) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.signed);
        int i4 = ColorUtilsCompanion + 51;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final boolean getSigned() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 111;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.signed;
        int i5 = i2 + 21;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final long getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 55;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        long j = this.id;
        int i5 = i2 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return j;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcceptTerm)) {
            int i2 = IsEnabledMessageCompanion + 99;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        AcceptTerm acceptTerm = (AcceptTerm) other;
        if (this.id != acceptTerm.id) {
            int i4 = ColorUtilsCompanion + 119;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.signed == acceptTerm.signed) {
            return true;
        }
        int i6 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AcceptTerm> {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AcceptTerm[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 3;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            AcceptTerm[] acceptTermArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i5 = ColorUtilsCompanion + 121;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 45 / 0;
            }
            return acceptTermArrColorUtilsCompanion;
        }

        private static AcceptTerm[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 11;
            int i4 = i3 % 128;
            FlutterError = i4;
            Object obj = null;
            AcceptTerm[] acceptTermArr = new AcceptTerm[i];
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i5 = i4 + 17;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return acceptTermArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AcceptTerm createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 49;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            AcceptTerm acceptTermColorUtilsCompanion = ColorUtilsCompanion(parcel);
            int i4 = ColorUtilsCompanion + 69;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return acceptTermColorUtilsCompanion;
        }

        private static AcceptTerm ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 87;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            if (i3 != 0) {
                AcceptTerm acceptTerm = new AcceptTerm(parcel.readLong(), parcel.readInt() != 0);
                int i4 = ColorUtilsCompanion + 81;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return acceptTerm;
            }
            parcel.readLong();
            parcel.readInt();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 43;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 27;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final AcceptTerm copy(long id, boolean signed) {
        int i = 2 % 2;
        AcceptTerm acceptTerm = new AcceptTerm(id, signed);
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return acceptTerm;
        }
        throw null;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.signed;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        long j = this.id;
        int i5 = i3 + 31;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return j;
        }
        throw null;
    }

    public static /* synthetic */ AcceptTerm copy$default(AcceptTerm acceptTerm, long j, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 49;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            j = acceptTerm.id;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 21;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            z = acceptTerm.signed;
        }
        return acceptTerm.copy(j, z);
    }

    static {
        int i = ColorUtils + 35;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
