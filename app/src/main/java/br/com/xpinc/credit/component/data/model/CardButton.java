package br.com.xpinc.credit.component.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\bJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/component/data/model/CardButton;", "Landroid/os/Parcelable;", "", "title", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/component/data/model/CardButton;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CardButton implements Parcelable {
    public static final Parcelable.Creator<CardButton> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final String action;
    private final String title;

    public CardButton(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.action = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.title);
        dest.writeString(this.action);
        int i4 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.action;
        StringBuilder sb = new StringBuilder("CardButton(title=");
        sb.append(str);
        sb.append(", action=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (this.title.hashCode() + 4) % this.action.hashCode() : (this.title.hashCode() * 31) + this.action.hashCode();
        int i3 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 55;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 19;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardButton)) {
            int i4 = i2 + 3;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        CardButton cardButton = (CardButton) other;
        if (!Intrinsics.areEqual(this.title, cardButton.title)) {
            return false;
        }
        if (Intrinsics.areEqual(this.action, cardButton.action)) {
            return true;
        }
        int i6 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i6 % 128;
        return i6 % 2 != 0;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CardButton> {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CardButton[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 67;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            CardButton[] cardButtonArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = IsEnabledMessage + 31;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return cardButtonArrIsEnabledMessage;
        }

        private static CardButton[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 63;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            CardButton[] cardButtonArr = new CardButton[i];
            int i6 = i4 + 113;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return cardButtonArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CardButton createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 65;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            CardButton cardButtonColorUtilsCompanion = ColorUtilsCompanion(parcel);
            int i4 = ColorUtilsCompanion + 33;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 79 / 0;
            }
            return cardButtonColorUtilsCompanion;
        }

        private static CardButton ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            CardButton cardButton = new CardButton(parcel.readString(), parcel.readString());
            int i2 = IsEnabledMessage + 13;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 71 / 0;
            }
            return cardButton;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 105;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final CardButton copy(String title, String action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(action, "");
        CardButton cardButton = new CardButton(title, action);
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 30 / 0;
        }
        return cardButton;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 87;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 49;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 21;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ CardButton copy$default(CardButton cardButton, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            int i5 = i3 + 33;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            str = cardButton.title;
        }
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i7 = i3 + 71;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                String str3 = cardButton.action;
                throw null;
            }
            str2 = cardButton.action;
        }
        CardButton cardButtonCopy = cardButton.copy(str, str2);
        int i8 = IsEnabledMessageCompanion + 5;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            return cardButtonCopy;
        }
        obj2.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 37;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
