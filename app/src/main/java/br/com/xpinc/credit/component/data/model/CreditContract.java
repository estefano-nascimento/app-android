package br.com.xpinc.credit.component.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\\\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\tHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b!\u0010\u001bJ\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u000fJ\u001d\u0010'\u001a\u00020&2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0019¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b+\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b,\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b-\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b/\u0010\u0014R&\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00100\u001a\u0004\b1\u0010\u0016"}, d2 = {"Lbr/com/xpinc/credit/component/data/model/CreditContract;", "Landroid/os/Parcelable;", "", "title", "subtitle", "date", "ccbDownload", "Lbr/com/xpinc/credit/component/data/model/ContractStatusBadge;", "statusBadge", "", "Lbr/com/xpinc/credit/component/data/model/ContractInfo;", "data", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/component/data/model/ContractStatusBadge;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lbr/com/xpinc/credit/component/data/model/ContractStatusBadge;", "component6", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/component/data/model/ContractStatusBadge;Ljava/util/List;)Lbr/com/xpinc/credit/component/data/model/CreditContract;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getSubtitle", "getDate", "getCcbDownload", "Lbr/com/xpinc/credit/component/data/model/ContractStatusBadge;", "getStatusBadge", "Ljava/util/List;", "getData"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CreditContract implements Parcelable {
    public static final Parcelable.Creator<CreditContract> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final String ccbDownload;
    private final List<List<ContractInfo>> data;
    private final String date;
    private final ContractStatusBadge statusBadge;
    private final String subtitle;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public CreditContract(String str, String str2, String str3, String str4, ContractStatusBadge contractStatusBadge, List<? extends List<ContractInfo>> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.subtitle = str2;
        this.date = str3;
        this.ccbDownload = str4;
        this.statusBadge = contractStatusBadge;
        this.data = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004c A[PHI: r1
      0x004c: PHI (r1v11 br.com.xpinc.credit.component.data.model.ContractStatusBadge) = 
      (r1v8 br.com.xpinc.credit.component.data.model.ContractStatusBadge)
      (r1v19 br.com.xpinc.credit.component.data.model.ContractStatusBadge)
     binds: [B:8:0x0046, B:5:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0048  */
    @Override // android.os.Parcelable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void writeToParcel(android.os.Parcel r6, int r7) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.component.data.model.CreditContract.IsEnabledMessageCompanion
            int r1 = r1 + 45
            int r2 = r1 % 128
            br.com.xpinc.credit.component.data.model.CreditContract.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            r3 = 0
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            if (r1 == 0) goto L30
            java.lang.String r1 = r5.title
            r6.writeString(r1)
            java.lang.String r1 = r5.subtitle
            r6.writeString(r1)
            java.lang.String r1 = r5.date
            r6.writeString(r1)
            java.lang.String r1 = r5.ccbDownload
            r6.writeString(r1)
            br.com.xpinc.credit.component.data.model.ContractStatusBadge r1 = r5.statusBadge
            r2 = 31
            int r2 = r2 / r3
            if (r1 != 0) goto L4c
            goto L48
        L30:
            java.lang.String r1 = r5.title
            r6.writeString(r1)
            java.lang.String r1 = r5.subtitle
            r6.writeString(r1)
            java.lang.String r1 = r5.date
            r6.writeString(r1)
            java.lang.String r1 = r5.ccbDownload
            r6.writeString(r1)
            br.com.xpinc.credit.component.data.model.ContractStatusBadge r1 = r5.statusBadge
            if (r1 != 0) goto L4c
        L48:
            r6.writeInt(r3)
            goto L5c
        L4c:
            r2 = 1
            r6.writeInt(r2)
            r1.writeToParcel(r6, r7)
            int r1 = br.com.xpinc.credit.component.data.model.CreditContract.ColorUtilsCompanion
            int r1 = r1 + 33
            int r2 = r1 % 128
            br.com.xpinc.credit.component.data.model.CreditContract.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
        L5c:
            java.util.List<java.util.List<br.com.xpinc.credit.component.data.model.ContractInfo>> r1 = r5.data
            int r2 = r1.size()
            r6.writeInt(r2)
            java.util.Iterator r1 = r1.iterator()
        L69:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lad
            int r2 = br.com.xpinc.credit.component.data.model.CreditContract.ColorUtilsCompanion
            int r2 = r2 + 65
            int r4 = r2 % 128
            br.com.xpinc.credit.component.data.model.CreditContract.IsEnabledMessageCompanion = r4
            int r2 = r2 % r0
            if (r2 == 0) goto L9b
            java.lang.Object r2 = r1.next()
            java.util.List r2 = (java.util.List) r2
            int r4 = r2.size()
            r6.writeInt(r4)
            java.util.Iterator r2 = r2.iterator()
        L8b:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L69
            java.lang.Object r4 = r2.next()
            br.com.xpinc.credit.component.data.model.ContractInfo r4 = (br.com.xpinc.credit.component.data.model.ContractInfo) r4
            r4.writeToParcel(r6, r7)
            goto L8b
        L9b:
            java.lang.Object r7 = r1.next()
            java.util.List r7 = (java.util.List) r7
            int r0 = r7.size()
            r6.writeInt(r0)
            r7.iterator()
            r6 = 0
            throw r6
        Lad:
            int r6 = br.com.xpinc.credit.component.data.model.CreditContract.ColorUtilsCompanion
            int r6 = r6 + 87
            int r7 = r6 % 128
            br.com.xpinc.credit.component.data.model.CreditContract.IsEnabledMessageCompanion = r7
            int r6 = r6 % r0
            if (r6 != 0) goto Lbb
            r6 = 82
            int r6 = r6 / r3
        Lbb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.component.data.model.CreditContract.writeToParcel(android.os.Parcel, int):void");
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.date;
        String str4 = this.ccbDownload;
        ContractStatusBadge contractStatusBadge = this.statusBadge;
        List<List<ContractInfo>> list = this.data;
        StringBuilder sb = new StringBuilder("CreditContract(title=");
        sb.append(str);
        sb.append(", subtitle=");
        sb.append(str2);
        sb.append(", date=");
        sb.append(str3);
        sb.append(", ccbDownload=");
        sb.append(str4);
        sb.append(", statusBadge=");
        sb.append(contractStatusBadge);
        sb.append(", data=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.title.hashCode();
        int iHashCode3 = this.subtitle.hashCode();
        int iHashCode4 = this.date.hashCode();
        String str = this.ccbDownload;
        int iHashCode5 = 0;
        if (str == null) {
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i2 = IsEnabledMessageCompanion + 21;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        ContractStatusBadge contractStatusBadge = this.statusBadge;
        if (contractStatusBadge != null) {
            int i4 = ColorUtilsCompanion + 83;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                contractStatusBadge.hashCode();
                throw null;
            }
            iHashCode5 = contractStatusBadge.hashCode();
            int i5 = IsEnabledMessageCompanion + 67;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        return (((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode) * 31) + iHashCode5) * 31) + this.data.hashCode();
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 109;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.subtitle;
        if (i3 == 0) {
            int i4 = 57 / 0;
        }
        return str;
    }

    public final ContractStatusBadge getStatusBadge() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 33;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        ContractStatusBadge contractStatusBadge = this.statusBadge;
        int i4 = i2 + 73;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return contractStatusBadge;
        }
        throw null;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.date;
        int i5 = i2 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final List<List<ContractInfo>> getData() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<List<ContractInfo>> list = this.data;
        if (i3 != 0) {
            int i4 = 21 / 0;
        }
        return list;
    }

    public final String getCcbDownload() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.ccbDownload;
        int i5 = i3 + 125;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditContract)) {
            return false;
        }
        CreditContract creditContract = (CreditContract) other;
        if (!Intrinsics.areEqual(this.title, creditContract.title)) {
            int i2 = IsEnabledMessageCompanion + 87;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            boolean z = i2 % 2 != 0;
            int i4 = i3 + 77;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }
        if (!Intrinsics.areEqual(this.subtitle, creditContract.subtitle)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.date, creditContract.date)) {
            int i6 = ColorUtilsCompanion + 77;
            IsEnabledMessageCompanion = i6 % 128;
            return i6 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.ccbDownload, creditContract.ccbDownload)) {
            int i7 = ColorUtilsCompanion + 39;
            IsEnabledMessageCompanion = i7 % 128;
            return i7 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.statusBadge, creditContract.statusBadge)) {
            int i8 = IsEnabledMessageCompanion + 121;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.data, creditContract.data)) {
            int i10 = IsEnabledMessageCompanion + 13;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            return true;
        }
        int i12 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i12 % 128;
        int i13 = i12 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final CreditContract copy(String title, String subtitle, String date, String ccbDownload, ContractStatusBadge statusBadge, List<? extends List<ContractInfo>> data) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(subtitle, "");
        Intrinsics.checkNotNullParameter(date, "");
        Intrinsics.checkNotNullParameter(data, "");
        CreditContract creditContract = new CreditContract(title, subtitle, date, ccbDownload, statusBadge, data);
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return creditContract;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<List<ContractInfo>> component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 53;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<List<ContractInfo>> list = this.data;
        int i4 = i2 + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final ContractStatusBadge component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.statusBadge;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CreditContract> {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CreditContract[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 101;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return ColorUtilsCompanion(i);
            }
            ColorUtilsCompanion(i);
            throw null;
        }

        private static CreditContract[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 83;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            CreditContract[] creditContractArr = new CreditContract[i];
            int i6 = i3 + 109;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return creditContractArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CreditContract createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 111;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            CreditContract creditContractIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            if (i3 != 0) {
                int i4 = 49 / 0;
            }
            int i5 = ColorUtilsCompanion + 85;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return creditContractIsEnabledMessageCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static br.com.xpinc.credit.component.data.model.CreditContract IsEnabledMessageCompanion(android.os.Parcel r13) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.credit.component.data.model.CreditContract.Creator.ColorUtilsCompanion
                int r1 = r1 + 91
                int r2 = r1 % 128
                br.com.xpinc.credit.component.data.model.CreditContract.Creator.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                r2 = 0
                java.lang.String r3 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r3)
                if (r1 != 0) goto L7f
                java.lang.String r5 = r13.readString()
                java.lang.String r6 = r13.readString()
                java.lang.String r7 = r13.readString()
                java.lang.String r8 = r13.readString()
                int r1 = r13.readInt()
                if (r1 != 0) goto L34
                int r1 = br.com.xpinc.credit.component.data.model.CreditContract.Creator.ColorUtilsCompanion
                int r1 = r1 + 47
                int r3 = r1 % 128
                br.com.xpinc.credit.component.data.model.CreditContract.Creator.IsEnabledMessageCompanion = r3
            L32:
                int r1 = r1 % r0
                goto L47
            L34:
                android.os.Parcelable$Creator<br.com.xpinc.credit.component.data.model.ContractStatusBadge> r1 = br.com.xpinc.credit.component.data.model.ContractStatusBadge.CREATOR
                java.lang.Object r2 = r1.createFromParcel(r13)
                int r1 = br.com.xpinc.credit.component.data.model.CreditContract.Creator.ColorUtilsCompanion
                int r1 = r1 + 121
                int r3 = r1 % 128
                br.com.xpinc.credit.component.data.model.CreditContract.Creator.IsEnabledMessageCompanion = r3
                int r1 = r1 % r0
                if (r1 == 0) goto L47
                r1 = 4
                goto L32
            L47:
                r9 = r2
                br.com.xpinc.credit.component.data.model.ContractStatusBadge r9 = (br.com.xpinc.credit.component.data.model.ContractStatusBadge) r9
                int r0 = r13.readInt()
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>(r0)
                r2 = 0
                r3 = r2
            L55:
                if (r3 == r0) goto L75
                int r4 = r13.readInt()
                java.util.ArrayList r10 = new java.util.ArrayList
                r10.<init>(r4)
                r11 = r2
            L61:
                if (r11 == r4) goto L6f
                android.os.Parcelable$Creator<br.com.xpinc.credit.component.data.model.ContractInfo> r12 = br.com.xpinc.credit.component.data.model.ContractInfo.CREATOR
                java.lang.Object r12 = r12.createFromParcel(r13)
                r10.add(r12)
                int r11 = r11 + 1
                goto L61
            L6f:
                r1.add(r10)
                int r3 = r3 + 1
                goto L55
            L75:
                br.com.xpinc.credit.component.data.model.CreditContract r13 = new br.com.xpinc.credit.component.data.model.CreditContract
                r10 = r1
                java.util.List r10 = (java.util.List) r10
                r4 = r13
                r4.<init>(r5, r6, r7, r8, r9, r10)
                return r13
            L7f:
                r13.readString()
                r13.readString()
                r13.readString()
                r13.readString()
                r13.readInt()
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.component.data.model.CreditContract.Creator.IsEnabledMessageCompanion(android.os.Parcel):br.com.xpinc.credit.component.data.model.CreditContract");
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.ccbDownload;
        if (i3 != 0) {
            int i4 = 91 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.date;
        int i5 = i3 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.subtitle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 != 0) {
            int i4 = 51 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreditContract copy$default(CreditContract creditContract, String str, String str2, String str3, String str4, ContractStatusBadge contractStatusBadge, List list, int i, Object obj) {
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 9;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                String str5 = creditContract.title;
                obj2.hashCode();
                throw null;
            }
            str = creditContract.title;
        }
        String str6 = str;
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 125;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                String str7 = creditContract.subtitle;
                throw null;
            }
            str2 = creditContract.subtitle;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = creditContract.date;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            int i5 = IsEnabledMessageCompanion + 103;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                String str10 = creditContract.ccbDownload;
                obj2.hashCode();
                throw null;
            }
            str4 = creditContract.ccbDownload;
        }
        String str11 = str4;
        if ((i & 16) != 0) {
            contractStatusBadge = creditContract.statusBadge;
        }
        ContractStatusBadge contractStatusBadge2 = contractStatusBadge;
        if ((i & 32) != 0) {
            list = creditContract.data;
        }
        return creditContract.copy(str6, str8, str9, str11, contractStatusBadge2, list);
    }

    static {
        int i = IsEnabledMessage + 119;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
