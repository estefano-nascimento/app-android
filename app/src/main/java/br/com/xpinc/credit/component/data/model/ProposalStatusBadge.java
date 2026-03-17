package br.com.xpinc.credit.component.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\bJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/component/data/model/ProposalStatusBadge;", "Landroid/os/Parcelable;", "", "title", TtmlNode.ATTR_TTS_COLOR, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/component/data/model/ProposalStatusBadge;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ProposalStatusBadge implements Parcelable {
    public static final Parcelable.Creator<ProposalStatusBadge> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final String color;
    private final String title;

    public ProposalStatusBadge(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.color = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.title);
        dest.writeString(this.color);
        int i4 = IsEnabledMessageCompanion + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.color;
        StringBuilder sb = new StringBuilder("ProposalStatusBadge(title=");
        sb.append(str);
        sb.append(", color=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.title.hashCode() * 31) + this.color.hashCode();
        int i4 = IsEnabledMessageCompanion + 105;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 44 / 0;
        }
        return str;
    }

    public final String getColor() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.color;
        if (i3 == 0) {
            int i4 = 42 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (other instanceof ProposalStatusBadge) {
            ProposalStatusBadge proposalStatusBadge = (ProposalStatusBadge) other;
            return Intrinsics.areEqual(this.title, proposalStatusBadge.title) && Intrinsics.areEqual(this.color, proposalStatusBadge.color);
        }
        int i5 = i3 + 93;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ProposalStatusBadge> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ProposalStatusBadge[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 89;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            ProposalStatusBadge[] proposalStatusBadgeArrColorUtils = ColorUtils(i);
            int i5 = ColorUtilsCompanion + 73;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return proposalStatusBadgeArrColorUtils;
        }

        private static ProposalStatusBadge[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 61;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            ProposalStatusBadge[] proposalStatusBadgeArr = new ProposalStatusBadge[i];
            int i6 = i4 + 25;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return proposalStatusBadgeArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ProposalStatusBadge createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 109;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                ColorUtilsCompanion(parcel);
                throw null;
            }
            ProposalStatusBadge proposalStatusBadgeColorUtilsCompanion = ColorUtilsCompanion(parcel);
            int i3 = ColorUtilsCompanion + 107;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return proposalStatusBadgeColorUtilsCompanion;
        }

        private static ProposalStatusBadge ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            ProposalStatusBadge proposalStatusBadge = new ProposalStatusBadge(parcel.readString(), parcel.readString());
            int i2 = IsEnabledMessageCompanion + 33;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return proposalStatusBadge;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    public final ProposalStatusBadge copy(String title, String color) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(color, "");
        ProposalStatusBadge proposalStatusBadge = new ProposalStatusBadge(title, color);
        int i2 = FlutterError + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return proposalStatusBadge;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.color;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 17;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ProposalStatusBadge copy$default(ProposalStatusBadge proposalStatusBadge, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 53;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 67;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str = proposalStatusBadge.title;
            int i8 = i4 + 125;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
        }
        if ((i & 2) != 0) {
            str2 = proposalStatusBadge.color;
        }
        return proposalStatusBadge.copy(str, str2);
    }

    static {
        int i = IsEnabledMessage + 55;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
