package br.com.xpinc.credit.component.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\bJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/component/data/model/ProposalButton;", "Landroid/os/Parcelable;", "", "title", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/component/data/model/ProposalButton;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ProposalButton implements Parcelable {
    public static final Parcelable.Creator<ProposalButton> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String action;
    private final String title;

    public ProposalButton(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.action = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            dest.writeString(this.title);
            dest.writeString(this.action);
            int i4 = 45 / 0;
        } else {
            dest.writeString(this.title);
            dest.writeString(this.action);
        }
        int i5 = ColorUtils + 101;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.action;
        StringBuilder sb = new StringBuilder("ProposalButton(title=");
        sb.append(str);
        sb.append(", action=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.title.hashCode() * 31) + this.action.hashCode();
        int i4 = FlutterError + 93;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 115;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 119;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ProposalButton)) {
            return false;
        }
        ProposalButton proposalButton = (ProposalButton) other;
        if (!Intrinsics.areEqual(this.title, proposalButton.title)) {
            int i4 = ColorUtils + 91;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.action, proposalButton.action)) {
            return true;
        }
        int i6 = FlutterError + 87;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ProposalButton> {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ProposalButton[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 31;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            ProposalButton[] proposalButtonArrColorUtilsCompanion = ColorUtilsCompanion(i);
            if (i4 == 0) {
                int i5 = 0 / 0;
            }
            return proposalButtonArrColorUtilsCompanion;
        }

        private static ProposalButton[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 115;
            ColorUtilsCompanion = i4 % 128;
            ProposalButton[] proposalButtonArr = new ProposalButton[i];
            if (i4 % 2 == 0) {
                throw null;
            }
            int i5 = i3 + 9;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return proposalButtonArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ProposalButton createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 95;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            ProposalButton proposalButtonColorUtils = ColorUtils(parcel);
            int i4 = ColorUtilsCompanion + 77;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 / 0;
            }
            return proposalButtonColorUtils;
        }

        private static ProposalButton ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            ProposalButton proposalButton = new ProposalButton(parcel.readString(), parcel.readString());
            int i2 = ColorUtilsCompanion + 79;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return proposalButton;
            }
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtils = i2 % 128;
        return i2 % 2 == 0 ? 1 : 0;
    }

    public final ProposalButton copy(String title, String action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(action, "");
        ProposalButton proposalButton = new ProposalButton(title, action);
        int i2 = FlutterError + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return proposalButton;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 81;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ProposalButton copy$default(ProposalButton proposalButton, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = proposalButton.title;
        }
        if ((i & 2) != 0) {
            int i3 = FlutterError + 89;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            str2 = proposalButton.action;
            int i6 = i4 + 27;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 4 / 2;
            }
        }
        return proposalButton.copy(str, str2);
    }

    static {
        int i = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 83 / 0;
        }
    }
}
