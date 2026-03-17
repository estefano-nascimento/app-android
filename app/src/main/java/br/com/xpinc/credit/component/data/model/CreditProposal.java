package br.com.xpinc.credit.component.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u001c\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b \u0010\u001fJ|\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u000e¢\u0006\u0004\b#\u0010\u001fJ\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b)\u0010\u001fJ\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010\u0014J\u001d\u0010/\u001a\u00020.2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u000e¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00101\u001a\u0004\b2\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00101\u001a\u0004\b3\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b4\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00101\u001a\u0004\b5\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00106\u001a\u0004\b7\u0010\u0019R&\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00108\u001a\u0004\b9\u0010\u001bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010:\u001a\u0004\b;\u0010\u001dR\u001a\u0010\u000f\u001a\u00020\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010<\u001a\u0004\b=\u0010\u001fR\u001a\u0010\u0010\u001a\u00020\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010<\u001a\u0004\b>\u0010\u001f"}, d2 = {"Lbr/com/xpinc/credit/component/data/model/CreditProposal;", "Landroid/os/Parcelable;", "", "title", "subtitle", "date", "ccbDownload", "Lbr/com/xpinc/credit/component/data/model/ProposalStatusBadge;", "statusBadge", "", "Lbr/com/xpinc/credit/component/data/model/ProposalInfo;", "data", "Lbr/com/xpinc/credit/component/data/model/ProposalButton;", "button", "", "creditType", "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/component/data/model/ProposalStatusBadge;Ljava/util/List;Lbr/com/xpinc/credit/component/data/model/ProposalButton;II)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lbr/com/xpinc/credit/component/data/model/ProposalStatusBadge;", "component6", "()Ljava/util/List;", "component7", "()Lbr/com/xpinc/credit/component/data/model/ProposalButton;", "component8", "()I", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/component/data/model/ProposalStatusBadge;Ljava/util/List;Lbr/com/xpinc/credit/component/data/model/ProposalButton;II)Lbr/com/xpinc/credit/component/data/model/CreditProposal;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getSubtitle", "getDate", "getCcbDownload", "Lbr/com/xpinc/credit/component/data/model/ProposalStatusBadge;", "getStatusBadge", "Ljava/util/List;", "getData", "Lbr/com/xpinc/credit/component/data/model/ProposalButton;", "getButton", "I", "getCreditType", "getStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CreditProposal implements Parcelable {
    public static final Parcelable.Creator<CreditProposal> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final ProposalButton button;
    private final String ccbDownload;
    private final int creditType;
    private final List<List<ProposalInfo>> data;
    private final String date;
    private final int status;
    private final ProposalStatusBadge statusBadge;
    private final String subtitle;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public CreditProposal(String str, String str2, String str3, String str4, ProposalStatusBadge proposalStatusBadge, List<? extends List<ProposalInfo>> list, ProposalButton proposalButton, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.subtitle = str2;
        this.date = str3;
        this.ccbDownload = str4;
        this.statusBadge = proposalStatusBadge;
        this.data = list;
        this.button = proposalButton;
        this.creditType = i;
        this.status = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.title);
        dest.writeString(this.subtitle);
        dest.writeString(this.date);
        dest.writeString(this.ccbDownload);
        ProposalStatusBadge proposalStatusBadge = this.statusBadge;
        if (proposalStatusBadge == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            proposalStatusBadge.writeToParcel(dest, flags);
        }
        List<List<ProposalInfo>> list = this.data;
        dest.writeInt(list.size());
        int i2 = ColorUtils + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        for (List<ProposalInfo> list2 : list) {
            dest.writeInt(list2.size());
            Iterator<ProposalInfo> it = list2.iterator();
            while (it.hasNext()) {
                int i4 = ColorUtils + 91;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                it.next().writeToParcel(dest, flags);
            }
        }
        ProposalButton proposalButton = this.button;
        if (proposalButton == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            proposalButton.writeToParcel(dest, flags);
        }
        dest.writeInt(this.creditType);
        dest.writeInt(this.status);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.date;
        String str4 = this.ccbDownload;
        ProposalStatusBadge proposalStatusBadge = this.statusBadge;
        List<List<ProposalInfo>> list = this.data;
        ProposalButton proposalButton = this.button;
        int i2 = this.creditType;
        int i3 = this.status;
        StringBuilder sb = new StringBuilder("CreditProposal(title=");
        sb.append(str);
        sb.append(", subtitle=");
        sb.append(str2);
        sb.append(", date=");
        sb.append(str3);
        sb.append(", ccbDownload=");
        sb.append(str4);
        sb.append(", statusBadge=");
        sb.append(proposalStatusBadge);
        sb.append(", data=");
        sb.append(list);
        sb.append(", button=");
        sb.append(proposalButton);
        sb.append(", creditType=");
        sb.append(i2);
        sb.append(", status=");
        sb.append(i3);
        sb.append(")");
        String string = sb.toString();
        int i4 = ColorUtilsCompanion + 7;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.title.hashCode();
        int iHashCode3 = this.subtitle.hashCode();
        int iHashCode4 = this.date.hashCode();
        String str = this.ccbDownload;
        int iHashCode5 = 0;
        int iHashCode6 = str == null ? 0 : str.hashCode();
        ProposalStatusBadge proposalStatusBadge = this.statusBadge;
        if (proposalStatusBadge == null) {
            int i4 = ColorUtils + 45;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = proposalStatusBadge.hashCode();
        }
        int iHashCode7 = this.data.hashCode();
        ProposalButton proposalButton = this.button;
        if (proposalButton != null) {
            int i6 = ColorUtilsCompanion + 67;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                proposalButton.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode5 = proposalButton.hashCode();
        }
        int i7 = (((((((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode6) * 31) + iHashCode) * 31) + iHashCode7) * 31) + iHashCode5) * 31) + this.creditType) * 31) + this.status;
        int i8 = ColorUtilsCompanion + 75;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        return i7;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 109;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 88 / 0;
        }
        return str;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.subtitle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ProposalStatusBadge getStatusBadge() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        ProposalStatusBadge proposalStatusBadge = this.statusBadge;
        int i4 = i3 + 119;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return proposalStatusBadge;
        }
        obj.hashCode();
        throw null;
    }

    public final int getStatus() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 101;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.status;
        int i6 = i2 + 93;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.date;
        }
        throw null;
    }

    public final List<List<ProposalInfo>> getData() {
        List<List<ProposalInfo>> list;
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            list = this.data;
            int i4 = 36 / 0;
        } else {
            list = this.data;
        }
        int i5 = i3 + 27;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final int getCreditType() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 57;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.creditType;
        int i6 = i2 + 121;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getCcbDownload() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.ccbDownload;
        int i5 = i3 + 71;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ProposalButton getButton() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 35;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ProposalButton proposalButton = this.button;
        int i5 = i2 + 113;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return proposalButton;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(!(other instanceof CreditProposal))) {
            CreditProposal creditProposal = (CreditProposal) other;
            if (!Intrinsics.areEqual(this.title, creditProposal.title)) {
                int i4 = ColorUtils + 9;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.subtitle, creditProposal.subtitle)) {
                int i6 = ColorUtilsCompanion + 87;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.date, creditProposal.date)) {
                int i8 = ColorUtils + 51;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.ccbDownload, creditProposal.ccbDownload)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.statusBadge, creditProposal.statusBadge)) {
                int i10 = ColorUtilsCompanion + 121;
                ColorUtils = i10 % 128;
                int i11 = i10 % 2;
                return false;
            }
            if (!(!Intrinsics.areEqual(this.data, creditProposal.data))) {
                if (!Intrinsics.areEqual(this.button, creditProposal.button)) {
                    return false;
                }
                if (this.creditType != creditProposal.creditType) {
                    int i12 = ColorUtils + 121;
                    ColorUtilsCompanion = i12 % 128;
                    int i13 = i12 % 2;
                    return false;
                }
                if (this.status == creditProposal.status) {
                    return true;
                }
                int i14 = ColorUtilsCompanion + 111;
                ColorUtils = i14 % 128;
                int i15 = i14 % 2;
                return false;
            }
            int i16 = ColorUtils + 23;
            ColorUtilsCompanion = i16 % 128;
            int i17 = i16 % 2;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 87;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final CreditProposal copy(String title, String subtitle, String date, String ccbDownload, ProposalStatusBadge statusBadge, List<? extends List<ProposalInfo>> data, ProposalButton button, int creditType, int status) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(subtitle, "");
        Intrinsics.checkNotNullParameter(date, "");
        Intrinsics.checkNotNullParameter(data, "");
        CreditProposal creditProposal = new CreditProposal(title, subtitle, date, ccbDownload, statusBadge, data, button, creditType, status);
        int i2 = ColorUtilsCompanion + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return creditProposal;
    }

    public final int component9() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.status;
        int i6 = i2 + 103;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 3;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.creditType;
        int i5 = i2 + 45;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final ProposalButton component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.button;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<List<ProposalInfo>> component6() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 11;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<List<ProposalInfo>> list = this.data;
        int i4 = i2 + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final ProposalStatusBadge component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        ProposalStatusBadge proposalStatusBadge = this.statusBadge;
        int i5 = i3 + 119;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return proposalStatusBadge;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CreditProposal> {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CreditProposal[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 63;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                ColorUtils(i);
                throw null;
            }
            CreditProposal[] creditProposalArrColorUtils = ColorUtils(i);
            int i4 = ColorUtilsCompanion + 117;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return creditProposalArrColorUtils;
        }

        private static CreditProposal[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 51;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            CreditProposal[] creditProposalArr = new CreditProposal[i];
            int i6 = i3 + 7;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return creditProposalArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CreditProposal createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 85;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            CreditProposal creditProposalIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            int i4 = ColorUtilsCompanion + 51;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return creditProposalIsEnabledMessageCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static CreditProposal IsEnabledMessageCompanion(Parcel parcel) {
            ProposalStatusBadge proposalStatusBadgeCreateFromParcel;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            ProposalButton proposalButtonCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                int i2 = FlutterError + 107;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    proposalButtonCreateFromParcel.hashCode();
                    throw null;
                }
                proposalStatusBadgeCreateFromParcel = null;
            } else {
                proposalStatusBadgeCreateFromParcel = ProposalStatusBadge.CREATOR.createFromParcel(parcel);
            }
            ProposalStatusBadge proposalStatusBadge = proposalStatusBadgeCreateFromParcel;
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            int i4 = 0;
            while (i4 != i3) {
                int i5 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    arrayList2.add(ProposalInfo.CREATOR.createFromParcel(parcel));
                }
                arrayList.add(arrayList2);
                i4++;
                int i7 = ColorUtilsCompanion + 29;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
            }
            ArrayList arrayList3 = arrayList;
            if (parcel.readInt() == 0) {
                int i9 = FlutterError + 17;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 != 0) {
                    proposalButtonCreateFromParcel.hashCode();
                    throw null;
                }
            } else {
                proposalButtonCreateFromParcel = ProposalButton.CREATOR.createFromParcel(parcel);
                int i10 = FlutterError + 71;
                ColorUtilsCompanion = i10 % 128;
                int i11 = i10 % 2;
            }
            return new CreditProposal(string, string2, string3, string4, proposalStatusBadge, arrayList3, proposalButtonCreateFromParcel, parcel.readInt(), parcel.readInt());
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 101;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ccbDownload;
        int i5 = i2 + 61;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.date;
        int i4 = i3 + 99;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.subtitle;
        int i5 = i3 + 49;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 83 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 5;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 83;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreditProposal copy$default(CreditProposal creditProposal, String str, String str2, String str3, String str4, ProposalStatusBadge proposalStatusBadge, List list, ProposalButton proposalButton, int i, int i2, int i3, Object obj) {
        String str5;
        ProposalStatusBadge proposalStatusBadge2;
        List list2;
        ProposalButton proposalButton2;
        int i4;
        int i5;
        int i6 = 2 % 2;
        int i7 = ColorUtilsCompanion;
        int i8 = i7 + 61;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        if ((i3 & 1) != 0) {
            str5 = creditProposal.title;
            int i10 = i7 + 113;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
        } else {
            str5 = str;
        }
        String str6 = (i3 & 2) != 0 ? creditProposal.subtitle : str2;
        String str7 = (i3 & 4) != 0 ? creditProposal.date : str3;
        String str8 = (i3 & 8) != 0 ? creditProposal.ccbDownload : str4;
        if ((i3 & 16) != 0) {
            proposalStatusBadge2 = creditProposal.statusBadge;
            int i12 = ColorUtils + 3;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
        } else {
            proposalStatusBadge2 = proposalStatusBadge;
        }
        Object obj2 = null;
        if ((i3 & 32) != 0) {
            int i14 = ColorUtils + 37;
            ColorUtilsCompanion = i14 % 128;
            if (i14 % 2 != 0) {
                List<List<ProposalInfo>> list3 = creditProposal.data;
                obj2.hashCode();
                throw null;
            }
            list2 = creditProposal.data;
        } else {
            list2 = list;
        }
        if ((i3 & 64) != 0) {
            int i15 = ColorUtilsCompanion + 13;
            ColorUtils = i15 % 128;
            if (i15 % 2 == 0) {
                ProposalButton proposalButton3 = creditProposal.button;
                obj2.hashCode();
                throw null;
            }
            proposalButton2 = creditProposal.button;
        } else {
            proposalButton2 = proposalButton;
        }
        if ((i3 & 128) != 0) {
            int i16 = ColorUtils + 115;
            ColorUtilsCompanion = i16 % 128;
            int i17 = i16 % 2;
            i4 = creditProposal.creditType;
        } else {
            i4 = i;
        }
        if ((i3 & 256) != 0) {
            int i18 = ColorUtilsCompanion + 69;
            ColorUtils = i18 % 128;
            if (i18 % 2 == 0) {
                int i19 = creditProposal.status;
                obj2.hashCode();
                throw null;
            }
            i5 = creditProposal.status;
        } else {
            i5 = i2;
        }
        return creditProposal.copy(str5, str6, str7, str8, proposalStatusBadge2, list2, proposalButton2, i4, i5);
    }

    static {
        int i = IsEnabledMessageCompanion + 21;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
