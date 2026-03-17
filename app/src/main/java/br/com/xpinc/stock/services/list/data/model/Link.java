package br.com.xpinc.stock.services.list.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.dynamiclinks.DynamicLink;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0012\u0010\fJ\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0007J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/services/list/data/model/Link;", "Landroid/os/Parcelable;", "", DynamicLink.Builder.KEY_LINK, "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/stock/services/list/data/model/Link;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getLink"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Link implements Parcelable {
    public static final Parcelable.Creator<Link> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String link;

    public Link(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.link = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        String str = this.link;
        if (i3 == 0) {
            dest.writeString(str);
        } else {
            dest.writeString(str);
            int i4 = 71 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.link;
        StringBuilder sb = new StringBuilder("Link(link=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 22 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.link.hashCode();
        int i4 = FlutterError + 19;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getLink() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 125;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.link;
        int i4 = i2 + 27;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Link> {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Link[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 11;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Link[] linkArrColorUtilsCompanion = ColorUtilsCompanion(i);
            if (i4 == 0) {
                int i5 = 29 / 0;
            }
            int i6 = IsEnabledMessage + 27;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 31 / 0;
            }
            return linkArrColorUtilsCompanion;
        }

        private static Link[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 23;
            IsEnabledMessage = i3 % 128;
            Link[] linkArr = new Link[i];
            if (i3 % 2 == 0) {
                return linkArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Link createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 55;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Link linkColorUtilsCompanion = ColorUtilsCompanion(parcel);
            int i4 = IsEnabledMessageCompanion + 73;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return linkColorUtilsCompanion;
        }

        private static Link ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            Link link = new Link(parcel.readString());
            int i2 = IsEnabledMessageCompanion + 27;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return link;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 89;
            FlutterError = i5 % 128;
            return i5 % 2 != 0;
        }
        if (other instanceof Link) {
            return Intrinsics.areEqual(this.link, ((Link) other).link);
        }
        int i6 = i3 + 107;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    public final Link copy(String link) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(link, "");
        Link link2 = new Link(link);
        int i2 = ColorUtilsCompanion + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return link2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 103;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.link;
        int i5 = i2 + 73;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ Link copy$default(Link link, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 125;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                String str2 = link.link;
                throw null;
            }
            String str3 = link.link;
            int i5 = i3 + 55;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 4 / 4;
            }
            str = str3;
        }
        return link.copy(str);
    }

    static {
        int i = IsEnabledMessage + 63;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
