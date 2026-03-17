package br.com.xpinc.finance.navigations.model.pix;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.actions.SearchIntents;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0016J\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\fJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0014¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b\u0005\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b\u0006\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b&\u0010\fR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b'\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/PixWithdrawSearchData;", "Landroid/os/Parcelable;", "", "state", "", "isPixChangeSelected", "isPixWithdrawSelected", SearchIntents.EXTRA_QUERY, "city", "<init>", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "component4", "component5", "copy", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/pix/PixWithdrawSearchData;", "", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getState", "Z", "getQuery", "getCity"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixWithdrawSearchData implements Parcelable {
    public static final Parcelable.Creator<PixWithdrawSearchData> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String city;
    private final boolean isPixChangeSelected;
    private final boolean isPixWithdrawSelected;
    private final String query;
    private final String state;

    public PixWithdrawSearchData(String str, boolean z, boolean z2, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.state = str;
        this.isPixChangeSelected = z;
        this.isPixWithdrawSelected = z2;
        this.query = str2;
        this.city = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.state);
        dest.writeInt(this.isPixChangeSelected ? 1 : 0);
        dest.writeInt(this.isPixWithdrawSelected ? 1 : 0);
        dest.writeString(this.query);
        dest.writeString(this.city);
        if (i3 == 0) {
            int i4 = 30 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.state;
        boolean z = this.isPixChangeSelected;
        boolean z2 = this.isPixWithdrawSelected;
        String str2 = this.query;
        String str3 = this.city;
        StringBuilder sb = new StringBuilder("PixWithdrawSearchData(state=");
        sb.append(str);
        sb.append(", isPixChangeSelected=");
        sb.append(z);
        sb.append(", isPixWithdrawSelected=");
        sb.append(z2);
        sb.append(", query=");
        sb.append(str2);
        sb.append(", city=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isPixWithdrawSelected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isPixWithdrawSelected;
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
        return z;
    }

    public final boolean isPixChangeSelected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 61;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isPixChangeSelected;
        int i5 = i2 + 21;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.state.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.isPixChangeSelected)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isPixWithdrawSelected)) * 31) + this.query.hashCode()) * 31) + this.city.hashCode();
        int i4 = IsEnabledMessageCompanion + 117;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getState() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.state;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getQuery() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 29;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.query;
        int i4 = i2 + 21;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getCity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.city;
        int i4 = i3 + 81;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
    
        if ((r6 instanceof br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
    
        r6 = (br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.state, r6.state) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        r6 = br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData.IsEnabledMessageCompanion + 45;
        br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
    
        if (r5.isPixChangeSelected == r6.isPixChangeSelected) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        r6 = br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData.IsEnabledMessageCompanion + 37;
        br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r5.isPixWithdrawSelected == r6.isPixWithdrawSelected) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        r6 = br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData.IsEnabledMessageCompanion + 27;
        br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.query, r6.query) != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005d, code lost:
    
        r6 = br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData.ColorUtils + 51;
        br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData.IsEnabledMessageCompanion = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0066, code lost:
    
        if ((r6 % 2) != 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0068, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006a, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0074, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.city, r6.city)) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0076, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0077, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData.IsEnabledMessageCompanion
            int r1 = r1 + 51
            int r2 = r1 % 128
            br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L15
            r1 = 4
            int r1 = r1 / r3
            if (r5 != r6) goto L18
            goto L17
        L15:
            if (r5 != r6) goto L18
        L17:
            return r2
        L18:
            boolean r1 = r6 instanceof br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData
            if (r1 != 0) goto L1d
            return r3
        L1d:
            br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData r6 = (br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData) r6
            java.lang.String r1 = r5.state
            java.lang.String r4 = r6.state
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L33
            int r6 = br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData.IsEnabledMessageCompanion
            int r6 = r6 + 45
            int r1 = r6 % 128
            br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData.ColorUtils = r1
            int r6 = r6 % r0
            return r3
        L33:
            boolean r1 = r5.isPixChangeSelected
            boolean r4 = r6.isPixChangeSelected
            if (r1 == r4) goto L43
            int r6 = br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData.IsEnabledMessageCompanion
            int r6 = r6 + 37
            int r1 = r6 % 128
            br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData.ColorUtils = r1
            int r6 = r6 % r0
            return r3
        L43:
            boolean r1 = r5.isPixWithdrawSelected
            boolean r4 = r6.isPixWithdrawSelected
            if (r1 == r4) goto L53
            int r6 = br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData.IsEnabledMessageCompanion
            int r6 = r6 + 27
            int r1 = r6 % 128
            br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData.ColorUtils = r1
            int r6 = r6 % r0
            return r3
        L53:
            java.lang.String r1 = r5.query
            java.lang.String r4 = r6.query
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L6b
            int r6 = br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData.ColorUtils
            int r6 = r6 + 51
            int r1 = r6 % 128
            br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L69
            return r3
        L69:
            r6 = 0
            throw r6
        L6b:
            java.lang.String r0 = r5.city
            java.lang.String r6 = r6.city
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            r6 = r6 ^ r2
            if (r6 == 0) goto L77
            return r3
        L77:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData.equals(java.lang.Object):boolean");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 11;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2 == 0 ? 1 : 0;
        int i5 = i2 + 11;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final PixWithdrawSearchData copy(String state, boolean isPixChangeSelected, boolean isPixWithdrawSelected, String query, String city) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        Intrinsics.checkNotNullParameter(query, "");
        Intrinsics.checkNotNullParameter(city, "");
        PixWithdrawSearchData pixWithdrawSearchData = new PixWithdrawSearchData(state, isPixChangeSelected, isPixWithdrawSelected, query, city);
        int i2 = ColorUtils + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixWithdrawSearchData;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.city;
        int i5 = i3 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PixWithdrawSearchData> {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PixWithdrawSearchData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 91;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            PixWithdrawSearchData[] pixWithdrawSearchDataArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = FlutterError + 107;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return pixWithdrawSearchDataArrIsEnabledMessage;
        }

        private static PixWithdrawSearchData[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 77;
            FlutterError = i4 % 128;
            PixWithdrawSearchData[] pixWithdrawSearchDataArr = new PixWithdrawSearchData[i];
            if (i4 % 2 == 0) {
                throw null;
            }
            int i5 = i3 + 47;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return pixWithdrawSearchDataArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PixWithdrawSearchData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 125;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                IsEnabledMessageCompanion(parcel);
                throw null;
            }
            PixWithdrawSearchData pixWithdrawSearchDataIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            int i3 = ColorUtilsCompanion + 15;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return pixWithdrawSearchDataIsEnabledMessageCompanion;
        }

        private static PixWithdrawSearchData IsEnabledMessageCompanion(Parcel parcel) {
            boolean z;
            boolean z2;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                int i2 = ColorUtilsCompanion + 25;
                int i3 = i2 % 128;
                FlutterError = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 21;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                int i7 = ColorUtilsCompanion + 97;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                z2 = true;
            } else {
                z2 = false;
            }
            return new PixWithdrawSearchData(string, z, z2, parcel.readString(), parcel.readString());
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.query;
        if (i3 == 0) {
            int i4 = 25 / 0;
        }
        return str;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 71;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isPixWithdrawSelected;
        int i5 = i2 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 117;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isPixChangeSelected;
        int i5 = i2 + 117;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 95;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.state;
        int i5 = i2 + 111;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ PixWithdrawSearchData copy$default(PixWithdrawSearchData pixWithdrawSearchData, String str, boolean z, boolean z2, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = pixWithdrawSearchData.state;
        }
        String str4 = str;
        if ((i & 2) != 0) {
            z = pixWithdrawSearchData.isPixChangeSelected;
        }
        boolean z3 = z;
        if ((i & 4) != 0) {
            z2 = pixWithdrawSearchData.isPixWithdrawSelected;
            int i3 = ColorUtils + 43;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        boolean z4 = z2;
        if ((i & 8) != 0) {
            int i5 = IsEnabledMessageCompanion + 87;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                String str5 = pixWithdrawSearchData.query;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = pixWithdrawSearchData.query;
        }
        String str6 = str2;
        if ((i & 16) != 0) {
            str3 = pixWithdrawSearchData.city;
            int i6 = ColorUtils + 103;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return pixWithdrawSearchData.copy(str4, z3, z4, str6, str3);
    }

    static {
        int i = ColorUtilsCompanion + 123;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
