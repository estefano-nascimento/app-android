package br.com.xpinc.termspolicy.core.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ8\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0003¢\u0006\u0004\b\u0015\u0010\rJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001b\u0010\rJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u000fJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0011R\u001a\u0010\t\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b)\u0010\u000f"}, d2 = {"Lbr/com/xpinc/termspolicy/core/data/model/Terms;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "", "id", "", "title", "", "unixEpochAccordanceDeadline", "accordanceDeadline", "<init>", "(ILjava/lang/String;JLjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()J", "component4", "copy", "(ILjava/lang/String;JLjava/lang/String;)Lbr/com/xpinc/termspolicy/core/data/model/Terms;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getId", "Ljava/lang/String;", "getTitle", "J", "getUnixEpochAccordanceDeadline", "getAccordanceDeadline"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Terms implements Parcelable, Serializable {
    public static final Parcelable.Creator<Terms> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String accordanceDeadline;
    private final int id;
    private final String title;
    private final long unixEpochAccordanceDeadline;

    public Terms(int i, String str, long j, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.id = i;
        this.title = str;
        this.unixEpochAccordanceDeadline = j;
        this.accordanceDeadline = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeInt(this.id);
        dest.writeString(this.title);
        if (i3 != 0) {
            dest.writeLong(this.unixEpochAccordanceDeadline);
            dest.writeString(this.accordanceDeadline);
        } else {
            dest.writeLong(this.unixEpochAccordanceDeadline);
            dest.writeString(this.accordanceDeadline);
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        String str = this.title;
        long j = this.unixEpochAccordanceDeadline;
        String str2 = this.accordanceDeadline;
        StringBuilder sb = new StringBuilder("Terms(id=");
        sb.append(i2);
        sb.append(", title=");
        sb.append(str);
        sb.append(", unixEpochAccordanceDeadline=");
        sb.append(j);
        sb.append(", accordanceDeadline=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 87;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        IsEnabledMessageCompanion = i2 % 128;
        return i2 % 2 == 0 ? (((((r0 - 95) % this.title.hashCode()) >> 12) << UByte$$ExternalSyntheticBackport0.m(this.unixEpochAccordanceDeadline)) - 55) >> this.accordanceDeadline.hashCode() : (((((this.id * 31) + this.title.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.unixEpochAccordanceDeadline)) * 31) + this.accordanceDeadline.hashCode();
    }

    public final long getUnixEpochAccordanceDeadline() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        long j = this.unixEpochAccordanceDeadline;
        int i5 = i3 + 21;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return j;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 27;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.title;
            int i4 = 22 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 23;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.id;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAccordanceDeadline() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.accordanceDeadline;
        int i5 = i3 + 125;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Terms)) {
            return false;
        }
        Terms terms = (Terms) other;
        if (this.id != terms.id) {
            return false;
        }
        if (!Intrinsics.areEqual(this.title, terms.title)) {
            int i2 = IsEnabledMessageCompanion + 3;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return false;
            }
            throw null;
        }
        if (this.unixEpochAccordanceDeadline != terms.unixEpochAccordanceDeadline || !Intrinsics.areEqual(this.accordanceDeadline, terms.accordanceDeadline)) {
            return false;
        }
        int i3 = FlutterError + 117;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 65;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 85;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final Terms copy(int id, String title, long unixEpochAccordanceDeadline, String accordanceDeadline) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(accordanceDeadline, "");
        Terms terms = new Terms(id, title, unixEpochAccordanceDeadline, accordanceDeadline);
        int i2 = IsEnabledMessageCompanion + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return terms;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Terms> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Terms[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 19;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Terms[] termsArrColorUtils = ColorUtils(i);
            if (i4 == 0) {
                int i5 = 92 / 0;
            }
            return termsArrColorUtils;
        }

        private static Terms[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 17;
            ColorUtilsCompanion = i4 % 128;
            Terms[] termsArr = new Terms[i];
            if (i4 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i5 = i3 + 11;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return termsArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Terms createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 75;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Terms termsIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            int i4 = IsEnabledMessageCompanion + 11;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return termsIsEnabledMessageCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static Terms IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            Terms terms = new Terms(parcel.readInt(), parcel.readString(), parcel.readLong(), parcel.readString());
            int i2 = IsEnabledMessageCompanion + 43;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return terms;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.accordanceDeadline;
        if (i3 == 0) {
            int i4 = 67 / 0;
        }
        return str;
    }

    public final long component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        long j = this.unixEpochAccordanceDeadline;
        if (i4 != 0) {
            int i5 = 56 / 0;
        }
        int i6 = i3 + 7;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return j;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 67;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.id;
        int i5 = i3 + 95;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public static /* synthetic */ Terms copy$default(Terms terms, int i, String str, long j, String str2, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i4 = FlutterError + 69;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            i = terms.id;
        }
        int i6 = i;
        if ((i2 & 2) != 0) {
            str = terms.title;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            int i7 = FlutterError + 27;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            j = terms.unixEpochAccordanceDeadline;
        }
        long j2 = j;
        if ((i2 & 8) != 0) {
            int i9 = FlutterError + 23;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 == 0) {
                String str4 = terms.accordanceDeadline;
                throw null;
            }
            str2 = terms.accordanceDeadline;
        }
        return terms.copy(i6, str3, j2, str2);
    }

    static {
        int i = ColorUtils + 99;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
