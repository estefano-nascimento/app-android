package br.com.xp.push.shoppingCart.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0012\u0010\fJ\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0007J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0007"}, d2 = {"Lbr/com/xp/push/shoppingCart/data/model/XPPushSignContent;", "Landroid/os/Parcelable;", "", "title", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xp/push/shoppingCart/data/model/XPPushSignContent;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XPPushSignContent implements Parcelable {
    public static final Parcelable.Creator<XPPushSignContent> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String title;

    @JsonCreator
    public XPPushSignContent(@JsonProperty("title") String str) {
        this.title = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPPushSignContent(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 31;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                int i4 = 73 / 0;
            }
            int i5 = i3 + 93;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            str = null;
        }
        this(str);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.title);
        int i4 = IsEnabledMessage + 111;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        StringBuilder sb = new StringBuilder("XPPushSignContent(title=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        if (str == null) {
            int i5 = i3 + 11;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int i7 = IsEnabledMessage + 99;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 55;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof XPPushSignContent)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.title, ((XPPushSignContent) other).title)) {
            int i7 = FlutterError + 33;
            IsEnabledMessage = i7 % 128;
            return i7 % 2 != 0;
        }
        int i8 = FlutterError + 29;
        IsEnabledMessage = i8 % 128;
        if (i8 % 2 == 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<XPPushSignContent> {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ XPPushSignContent[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 59;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            XPPushSignContent[] xPPushSignContentArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            if (i4 != 0) {
                int i5 = 61 / 0;
            }
            int i6 = FlutterError + 109;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                return xPPushSignContentArrIsEnabledMessageCompanion;
            }
            throw null;
        }

        private static XPPushSignContent[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 93;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            XPPushSignContent[] xPPushSignContentArr = new XPPushSignContent[i];
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i5 = i4 + 61;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return xPPushSignContentArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ XPPushSignContent createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 125;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            XPPushSignContent xPPushSignContentColorUtilsCompanion = ColorUtilsCompanion(parcel);
            if (i3 != 0) {
                int i4 = 99 / 0;
            }
            int i5 = IsEnabledMessage + 65;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 35 / 0;
            }
            return xPPushSignContentColorUtilsCompanion;
        }

        private static XPPushSignContent ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            XPPushSignContent xPPushSignContent = new XPPushSignContent(parcel.readString());
            int i2 = IsEnabledMessage + 111;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 45 / 0;
            }
            return xPPushSignContent;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 91;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 123;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final XPPushSignContent copy(@JsonProperty("title") String title) {
        int i = 2 % 2;
        XPPushSignContent xPPushSignContent = new XPPushSignContent(title);
        int i2 = IsEnabledMessage + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return xPPushSignContent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.title;
            int i4 = 74 / 0;
        } else {
            str = this.title;
        }
        int i5 = i3 + 51;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ XPPushSignContent copy$default(XPPushSignContent xPPushSignContent, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 115;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str = xPPushSignContent.title;
        }
        XPPushSignContent xPPushSignContentCopy = xPPushSignContent.copy(str);
        int i5 = IsEnabledMessage + 83;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 79 / 0;
        }
        return xPPushSignContentCopy;
    }

    @JsonCreator
    public XPPushSignContent() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    static {
        int i = ColorUtils + 39;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
