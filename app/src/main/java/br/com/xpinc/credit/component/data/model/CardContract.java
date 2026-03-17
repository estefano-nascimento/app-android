package br.com.xpinc.credit.component.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u001c\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0012\u0010#\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b#\u0010$J\u008c\u0001\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u000e¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\u00112\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b-\u0010(J\u0010\u0010.\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b.\u0010\u0016J\u001d\u00103\u001a\u0002022\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u000e¢\u0006\u0004\b3\u00104R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00105\u001a\u0004\b6\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00105\u001a\u0004\b7\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00105\u001a\u0004\b8\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00105\u001a\u0004\b9\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010:\u001a\u0004\b;\u0010\u001bR&\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010<\u001a\u0004\b=\u0010\u001dR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010>\u001a\u0004\b?\u0010\u001fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010@\u001a\u0004\bA\u0010!R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010@\u001a\u0004\bB\u0010!R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010C\u001a\u0004\b\u0012\u0010$\"\u0004\bD\u0010E"}, d2 = {"Lbr/com/xpinc/credit/component/data/model/CardContract;", "Landroid/os/Parcelable;", "", "title", "subtitle", "date", "downloadUrl", "Lbr/com/xpinc/credit/component/data/model/CardStatusBadge;", "statusBadge", "", "Lbr/com/xpinc/credit/component/data/model/CardInfo;", "data", "Lbr/com/xpinc/credit/component/data/model/CardButton;", "button", "", "creditType", "status", "", "isLoading", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/component/data/model/CardStatusBadge;Ljava/util/List;Lbr/com/xpinc/credit/component/data/model/CardButton;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lbr/com/xpinc/credit/component/data/model/CardStatusBadge;", "component6", "()Ljava/util/List;", "component7", "()Lbr/com/xpinc/credit/component/data/model/CardButton;", "component8", "()Ljava/lang/Integer;", "component9", "component10", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/component/data/model/CardStatusBadge;Ljava/util/List;Lbr/com/xpinc/credit/component/data/model/CardButton;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)Lbr/com/xpinc/credit/component/data/model/CardContract;", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getSubtitle", "getDate", "getDownloadUrl", "Lbr/com/xpinc/credit/component/data/model/CardStatusBadge;", "getStatusBadge", "Ljava/util/List;", "getData", "Lbr/com/xpinc/credit/component/data/model/CardButton;", "getButton", "Ljava/lang/Integer;", "getCreditType", "getStatus", "Ljava/lang/Boolean;", "setLoading", "(Ljava/lang/Boolean;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CardContract implements Parcelable {
    public static final Parcelable.Creator<CardContract> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final CardButton button;
    private final Integer creditType;
    private final List<List<CardInfo>> data;
    private final String date;
    private final String downloadUrl;
    private Boolean isLoading;
    private final Integer status;
    private final CardStatusBadge statusBadge;
    private final String subtitle;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public CardContract(String str, String str2, String str3, String str4, CardStatusBadge cardStatusBadge, List<? extends List<CardInfo>> list, CardButton cardButton, Integer num, Integer num2, Boolean bool) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.subtitle = str2;
        this.date = str3;
        this.downloadUrl = str4;
        this.statusBadge = cardStatusBadge;
        this.data = list;
        this.button = cardButton;
        this.creditType = num;
        this.status = num2;
        this.isLoading = bool;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.title);
        dest.writeString(this.subtitle);
        dest.writeString(this.date);
        dest.writeString(this.downloadUrl);
        CardStatusBadge cardStatusBadge = this.statusBadge;
        if (cardStatusBadge == null) {
            int i2 = ColorUtilsCompanion + 43;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                dest.writeInt(1);
            } else {
                dest.writeInt(0);
            }
        } else {
            dest.writeInt(1);
            cardStatusBadge.writeToParcel(dest, flags);
        }
        List<List<CardInfo>> list = this.data;
        dest.writeInt(list.size());
        Iterator<List<CardInfo>> it = list.iterator();
        while (it.hasNext()) {
            int i3 = ColorUtilsCompanion + 39;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                List<CardInfo> next = it.next();
                dest.writeInt(next.size());
                next.iterator();
                throw null;
            }
            List<CardInfo> next2 = it.next();
            dest.writeInt(next2.size());
            Iterator<CardInfo> it2 = next2.iterator();
            while (it2.hasNext()) {
                int i4 = IsEnabledMessage + 33;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                it2.next().writeToParcel(dest, flags);
            }
        }
        CardButton cardButton = this.button;
        if (cardButton == null) {
            int i6 = ColorUtilsCompanion + 113;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cardButton.writeToParcel(dest, flags);
        }
        Integer num = this.creditType;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.status;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Boolean bool = this.isLoading;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.date;
        String str4 = this.downloadUrl;
        CardStatusBadge cardStatusBadge = this.statusBadge;
        List<List<CardInfo>> list = this.data;
        CardButton cardButton = this.button;
        Integer num = this.creditType;
        Integer num2 = this.status;
        Boolean bool = this.isLoading;
        StringBuilder sb = new StringBuilder("CardContract(title=");
        sb.append(str);
        sb.append(", subtitle=");
        sb.append(str2);
        sb.append(", date=");
        sb.append(str3);
        sb.append(", downloadUrl=");
        sb.append(str4);
        sb.append(", statusBadge=");
        sb.append(cardStatusBadge);
        sb.append(", data=");
        sb.append(list);
        sb.append(", button=");
        sb.append(cardButton);
        sb.append(", creditType=");
        sb.append(num);
        sb.append(", status=");
        sb.append(num2);
        sb.append(", isLoading=");
        sb.append(bool);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setLoading(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.isLoading = bool;
        if (i3 != 0) {
            int i4 = 84 / 0;
        }
    }

    public final Boolean isLoading() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 73;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.isLoading;
        int i5 = i2 + 95;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iHashCode3 = this.title.hashCode();
        int iHashCode4 = this.subtitle.hashCode();
        int iHashCode5 = this.date.hashCode();
        String str = this.downloadUrl;
        int iHashCode6 = str == null ? 0 : str.hashCode();
        CardStatusBadge cardStatusBadge = this.statusBadge;
        int iHashCode7 = cardStatusBadge == null ? 0 : cardStatusBadge.hashCode();
        int iHashCode8 = this.data.hashCode();
        CardButton cardButton = this.button;
        if (cardButton == null) {
            int i2 = ColorUtilsCompanion + 49;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = cardButton.hashCode();
        }
        Integer num = this.creditType;
        if (num == null) {
            int i4 = ColorUtilsCompanion + 93;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = num.hashCode();
        }
        Integer num2 = this.status;
        int iHashCode9 = num2 == null ? 0 : num2.hashCode();
        Boolean bool = this.isLoading;
        return (((((((((((((((((iHashCode3 * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode9) * 31) + (bool != null ? bool.hashCode() : 0);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 69;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.subtitle;
        int i5 = i3 + 117;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final CardStatusBadge getStatusBadge() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        CardStatusBadge cardStatusBadge = this.statusBadge;
        int i5 = i2 + 89;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return cardStatusBadge;
    }

    public final Integer getStatus() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Integer num = this.status;
        int i5 = i3 + 35;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String getDownloadUrl() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 103;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.downloadUrl;
        int i5 = i2 + 99;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDate() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.date;
            int i4 = 99 / 0;
        } else {
            str = this.date;
        }
        int i5 = i3 + 51;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<List<CardInfo>> getData() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 101;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<List<CardInfo>> list = this.data;
        int i5 = i2 + 7;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final Integer getCreditType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Integer num = this.creditType;
        int i4 = i3 + 37;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final CardButton getButton() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.button;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 13;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof CardContract)) {
            return false;
        }
        CardContract cardContract = (CardContract) other;
        if (Intrinsics.areEqual(this.title, cardContract.title) && Intrinsics.areEqual(this.subtitle, cardContract.subtitle) && !(!Intrinsics.areEqual(this.date, cardContract.date))) {
            if (!Intrinsics.areEqual(this.downloadUrl, cardContract.downloadUrl)) {
                int i4 = ColorUtilsCompanion + 35;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 23 / 0;
                }
                return false;
            }
            if (!Intrinsics.areEqual(this.statusBadge, cardContract.statusBadge)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.data, cardContract.data)) {
                int i6 = IsEnabledMessage + 95;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.button, cardContract.button)) {
                int i8 = ColorUtilsCompanion + 47;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.creditType, cardContract.creditType)) {
                return Intrinsics.areEqual(this.status, cardContract.status) && Intrinsics.areEqual(this.isLoading, cardContract.isLoading);
            }
            int i10 = ColorUtilsCompanion + 63;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i2 % 128;
        return i2 % 2 == 0 ? 1 : 0;
    }

    public final CardContract copy(String title, String subtitle, String date, String downloadUrl, CardStatusBadge statusBadge, List<? extends List<CardInfo>> data, CardButton button, Integer creditType, Integer status, Boolean isLoading) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(subtitle, "");
        Intrinsics.checkNotNullParameter(date, "");
        Intrinsics.checkNotNullParameter(data, "");
        CardContract cardContract = new CardContract(title, subtitle, date, downloadUrl, statusBadge, data, button, creditType, status, isLoading);
        int i2 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 29 / 0;
        }
        return cardContract;
    }

    public final Integer component9() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.status;
        int i5 = i2 + 109;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 33 / 0;
        }
        return num;
    }

    public final Integer component8() {
        Integer num;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            num = this.creditType;
            int i4 = 15 / 0;
        } else {
            num = this.creditType;
        }
        int i5 = i3 + 57;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 74 / 0;
        }
        return num;
    }

    public final CardButton component7() {
        CardButton cardButton;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            cardButton = this.button;
            int i4 = 86 / 0;
        } else {
            cardButton = this.button;
        }
        int i5 = i3 + 79;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return cardButton;
    }

    public final List<List<CardInfo>> component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<List<CardInfo>> list = this.data;
        int i5 = i2 + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final CardStatusBadge component5() {
        CardStatusBadge cardStatusBadge;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            cardStatusBadge = this.statusBadge;
            int i4 = 82 / 0;
        } else {
            cardStatusBadge = this.statusBadge;
        }
        int i5 = i3 + 73;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return cardStatusBadge;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.downloadUrl;
        if (i3 == 0) {
            int i4 = 6 / 0;
        }
        return str;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CardContract> {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CardContract[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 103;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            CardContract[] cardContractArrFlutterError = FlutterError(i);
            if (i4 == 0) {
                int i5 = 65 / 0;
            }
            int i6 = FlutterError + 79;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                return cardContractArrFlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static CardContract[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 85;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            CardContract[] cardContractArr = new CardContract[i];
            int i6 = i4 + 5;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return cardContractArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CardContract createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 105;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            CardContract cardContractIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            int i4 = FlutterError + 17;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return cardContractIsEnabledMessageCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static CardContract IsEnabledMessageCompanion(Parcel parcel) {
            CardButton cardButtonCreateFromParcel;
            Integer numValueOf;
            Integer numValueOf2;
            int i = 2 % 2;
            int i2 = FlutterError + 55;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Boolean boolValueOf = null;
            Intrinsics.checkNotNullParameter(parcel, "");
            if (i3 != 0) {
                parcel.readString();
                parcel.readString();
                parcel.readString();
                parcel.readString();
                parcel.readInt();
                boolValueOf.hashCode();
                throw null;
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            CardStatusBadge cardStatusBadgeCreateFromParcel = parcel.readInt() == 0 ? null : CardStatusBadge.CREATOR.createFromParcel(parcel);
            int i4 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i4);
            boolean z = false;
            for (int i5 = 0; i5 != i4; i5++) {
                int i6 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i6);
                for (int i7 = 0; i7 != i6; i7++) {
                    arrayList2.add(CardInfo.CREATOR.createFromParcel(parcel));
                }
                arrayList.add(arrayList2);
            }
            ArrayList arrayList3 = arrayList;
            if (parcel.readInt() == 0) {
                int i8 = FlutterError + 9;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                cardButtonCreateFromParcel = null;
            } else {
                cardButtonCreateFromParcel = CardButton.CREATOR.createFromParcel(parcel);
            }
            CardButton cardButton = cardButtonCreateFromParcel;
            if (parcel.readInt() == 0) {
                int i10 = ColorUtils + 89;
                FlutterError = i10 % 128;
                if (i10 % 2 == 0) {
                    boolValueOf.hashCode();
                    throw null;
                }
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                int i11 = ColorUtils + 7;
                FlutterError = i11 % 128;
                if (i11 % 2 == 0) {
                    throw null;
                }
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                int i12 = ColorUtils + 17;
                FlutterError = i12 % 128;
                int i13 = i12 % 2;
            } else {
                if (parcel.readInt() != 0) {
                    int i14 = FlutterError + 19;
                    ColorUtils = i14 % 128;
                    int i15 = i14 % 2;
                    z = true;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new CardContract(string, string2, string3, string4, cardStatusBadgeCreateFromParcel, arrayList3, cardButton, numValueOf, numValueOf2, boolValueOf);
        }
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.date;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.subtitle;
        int i5 = i3 + 107;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Boolean component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Boolean bool = this.isLoading;
        int i5 = i3 + 81;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 107;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 65;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CardContract copy$default(CardContract cardContract, String str, String str2, String str3, String str4, CardStatusBadge cardStatusBadge, List list, CardButton cardButton, Integer num, Integer num2, Boolean bool, int i, Object obj) {
        String str5;
        String str6;
        List list2;
        CardButton cardButton2;
        Integer num3;
        int i2 = 2 % 2;
        String str7 = (i & 1) != 0 ? cardContract.title : str;
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion + 95;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            str5 = cardContract.subtitle;
        } else {
            str5 = str2;
        }
        String str8 = (i & 4) != 0 ? cardContract.date : str3;
        if ((i & 8) != 0) {
            int i5 = ColorUtilsCompanion + 81;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str6 = cardContract.downloadUrl;
        } else {
            str6 = str4;
        }
        CardStatusBadge cardStatusBadge2 = (i & 16) != 0 ? cardContract.statusBadge : cardStatusBadge;
        if ((i & 32) != 0) {
            int i7 = ColorUtilsCompanion + 35;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            list2 = cardContract.data;
        } else {
            list2 = list;
        }
        if ((i & 64) != 0) {
            cardButton2 = cardContract.button;
            int i9 = ColorUtilsCompanion + 43;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 3 % 3;
            }
        } else {
            cardButton2 = cardButton;
        }
        Integer num4 = (i & 128) != 0 ? cardContract.creditType : num;
        if ((i & 256) != 0) {
            int i11 = IsEnabledMessage + 31;
            int i12 = i11 % 128;
            ColorUtilsCompanion = i12;
            int i13 = i11 % 2;
            num3 = cardContract.status;
            int i14 = i12 + 51;
            IsEnabledMessage = i14 % 128;
            int i15 = i14 % 2;
        } else {
            num3 = num2;
        }
        return cardContract.copy(str7, str5, str8, str6, cardStatusBadge2, list2, cardButton2, num4, num3, (i & 512) != 0 ? cardContract.isLoading : bool);
    }

    static {
        int i = FlutterError + 121;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            int i2 = 69 / 0;
        }
    }
}
