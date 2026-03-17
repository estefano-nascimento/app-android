package br.com.xpinc.termspolicy.core.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0010\u0010\u0016\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0010\u0010\u0017\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018JL\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0003¢\u0006\u0004\b\u001b\u0010\u0010J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b!\u0010\u0010J\u0010\u0010\"\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\"\u0010\u0012J\u001d\u0010'\u001a\u00020&2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b*\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b/\u0010\u0012R\u001a\u0010\n\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b0\u0010\u0012R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b2\u0010\u0018"}, d2 = {"Lbr/com/xpinc/termspolicy/core/data/model/TermsDetail;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "", "id", "", "name", "", EventHubConstants.EventDataKeys.VERSION, "title", "text", "", "unixEpochAccordanceDeadline", "<init>", "(ILjava/lang/String;DLjava/lang/String;Ljava/lang/String;J)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()D", "component4", "component5", "component6", "()J", "copy", "(ILjava/lang/String;DLjava/lang/String;Ljava/lang/String;J)Lbr/com/xpinc/termspolicy/core/data/model/TermsDetail;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getId", "Ljava/lang/String;", "getName", "D", "getVersion", "getTitle", "getText", "J", "getUnixEpochAccordanceDeadline"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TermsDetail implements Parcelable, Serializable {
    public static final Parcelable.Creator<TermsDetail> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final int id;
    private final String name;
    private final String text;
    private final String title;
    private final long unixEpochAccordanceDeadline;
    private final double version;

    public TermsDetail(int i, String str, double d, String str2, String str3, long j) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.id = i;
        this.name = str;
        this.version = d;
        this.title = str2;
        this.text = str3;
        this.unixEpochAccordanceDeadline = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeInt(this.id);
        dest.writeString(this.name);
        dest.writeDouble(this.version);
        dest.writeString(this.title);
        dest.writeString(this.text);
        dest.writeLong(this.unixEpochAccordanceDeadline);
        int i4 = IsEnabledMessageCompanion + 95;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        String str = this.name;
        double d = this.version;
        String str2 = this.title;
        String str3 = this.text;
        long j = this.unixEpochAccordanceDeadline;
        StringBuilder sb = new StringBuilder("TermsDetail(id=");
        sb.append(i2);
        sb.append(", name=");
        sb.append(str);
        sb.append(", version=");
        sb.append(d);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", text=");
        sb.append(str3);
        sb.append(", unixEpochAccordanceDeadline=");
        sb.append(j);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessageCompanion + 11;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 75 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.id * 31) + this.name.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.version)) * 31) + this.title.hashCode()) * 31) + this.text.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.unixEpochAccordanceDeadline);
        int i4 = ColorUtils + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final double getVersion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 39;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.version;
        int i5 = i2 + 55;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long getUnixEpochAccordanceDeadline() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 95;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        long j = this.unixEpochAccordanceDeadline;
        int i5 = i2 + 61;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return j;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 45;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 68 / 0;
        }
        return str;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.text;
        int i5 = i3 + 83;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.id;
        int i6 = i3 + 39;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 63;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i2 + 5;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof TermsDetail)) {
            return false;
        }
        TermsDetail termsDetail = (TermsDetail) other;
        if (this.id != termsDetail.id) {
            int i8 = i4 + 41;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.name, termsDetail.name)) {
            return false;
        }
        if (Double.compare(this.version, termsDetail.version) != 0) {
            int i10 = ColorUtils + 75;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, termsDetail.title)) {
            int i12 = ColorUtils + 113;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.text, termsDetail.text)) {
            int i14 = ColorUtils + 49;
            IsEnabledMessageCompanion = i14 % 128;
            return i14 % 2 != 0;
        }
        if (this.unixEpochAccordanceDeadline == termsDetail.unixEpochAccordanceDeadline) {
            return true;
        }
        int i15 = ColorUtils + 121;
        IsEnabledMessageCompanion = i15 % 128;
        return i15 % 2 != 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2 != 0 ? 1 : 0;
        int i5 = i3 + 57;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final TermsDetail copy(int id, String name, double version, String title, String text, long unixEpochAccordanceDeadline) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(text, "");
        TermsDetail termsDetail = new TermsDetail(id, name, version, title, text, unixEpochAccordanceDeadline);
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return termsDetail;
    }

    public final long component6() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        long j = this.unixEpochAccordanceDeadline;
        int i5 = i2 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 33 / 0;
        }
        return j;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.text;
        int i4 = i2 + 63;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<TermsDetail> {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TermsDetail[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 115;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            TermsDetail[] termsDetailArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i5 = ColorUtilsCompanion + 33;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return termsDetailArrColorUtilsCompanion;
        }

        private static TermsDetail[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 71;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            TermsDetail[] termsDetailArr = new TermsDetail[i];
            int i6 = i3 + 91;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return termsDetailArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TermsDetail createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 25;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            TermsDetail termsDetailFlutterError = FlutterError(parcel);
            int i4 = ColorUtilsCompanion + 81;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return termsDetailFlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static TermsDetail FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            TermsDetail termsDetail = new TermsDetail(parcel.readInt(), parcel.readString(), parcel.readDouble(), parcel.readString(), parcel.readString(), parcel.readLong());
            int i2 = ColorUtils + 99;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 77 / 0;
            }
            return termsDetail;
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 115;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 43;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.version;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.name;
        }
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 23;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.id;
        int i6 = i2 + 33;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public static /* synthetic */ TermsDetail copy$default(TermsDetail termsDetail, int i, String str, double d, String str2, String str3, long j, int i2, Object obj) {
        int i3;
        String str4;
        long j2;
        int i4 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i5 = IsEnabledMessageCompanion + 87;
            int i6 = i5 % 128;
            ColorUtils = i6;
            int i7 = i5 % 2;
            i3 = termsDetail.id;
            int i8 = i6 + 119;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 3 % 4;
            }
        } else {
            i3 = i;
        }
        String str5 = (i2 & 2) != 0 ? termsDetail.name : str;
        double d2 = (i2 & 4) != 0 ? termsDetail.version : d;
        Object obj2 = null;
        if ((i2 & 8) != 0) {
            int i10 = ColorUtils + 27;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 != 0) {
                String str6 = termsDetail.title;
                obj2.hashCode();
                throw null;
            }
            str4 = termsDetail.title;
        } else {
            str4 = str2;
        }
        String str7 = (i2 & 16) != 0 ? termsDetail.text : str3;
        if ((i2 & 32) != 0) {
            int i11 = ColorUtils + 57;
            IsEnabledMessageCompanion = i11 % 128;
            if (i11 % 2 != 0) {
                long j3 = termsDetail.unixEpochAccordanceDeadline;
                throw null;
            }
            j2 = termsDetail.unixEpochAccordanceDeadline;
        } else {
            j2 = j;
        }
        return termsDetail.copy(i3, str5, d2, str4, str7, j2);
    }

    static {
        int i = ColorUtilsCompanion + 77;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
