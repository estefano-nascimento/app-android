package br.com.xpinc.stock.services.feedback.domain.model;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\nJ\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/services/feedback/domain/model/Link;", "Landroid/os/Parcelable;", "", "text", "url", "Landroid/os/Bundle;", "linkClickAnalyticsBundle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Landroid/os/Bundle;", "copy", "(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Lbr/com/xpinc/stock/services/feedback/domain/model/Link;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getText", "getUrl", "Landroid/os/Bundle;", "getLinkClickAnalyticsBundle"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Link implements Parcelable {
    public static final Parcelable.Creator<Link> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Bundle linkClickAnalyticsBundle;
    private final String text;
    private final String url;

    public Link(String str, String str2, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.text = str;
        this.url = str2;
        this.linkClickAnalyticsBundle = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.text);
        dest.writeString(this.url);
        dest.writeBundle(this.linkClickAnalyticsBundle);
        int i4 = FlutterError + 83;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.text;
        String str2 = this.url;
        Bundle bundle = this.linkClickAnalyticsBundle;
        StringBuilder sb = new StringBuilder("Link(text=");
        sb.append(str);
        sb.append(", url=");
        sb.append(str2);
        sb.append(", linkClickAnalyticsBundle=");
        sb.append(bundle);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.text.hashCode();
        int iHashCode3 = this.url.hashCode();
        Bundle bundle = this.linkClickAnalyticsBundle;
        if (bundle == null) {
            int i2 = FlutterError + 115;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 113;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = bundle.hashCode();
        }
        return (((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode;
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.url;
        int i4 = i3 + 13;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.text;
        int i5 = i3 + 115;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Bundle getLinkClickAnalyticsBundle() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Bundle bundle = this.linkClickAnalyticsBundle;
        int i5 = i3 + 97;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return bundle;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Link)) {
            int i2 = IsEnabledMessageCompanion + 91;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        Link link = (Link) other;
        if (!Intrinsics.areEqual(this.text, link.text)) {
            int i4 = FlutterError + 111;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.url, link.url)) {
            return Intrinsics.areEqual(this.linkClickAnalyticsBundle, link.linkClickAnalyticsBundle);
        }
        int i6 = IsEnabledMessageCompanion + 83;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 13;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Link> {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Link[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 59;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            Link[] linkArrFlutterError = FlutterError(i);
            int i5 = IsEnabledMessage + 93;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 91 / 0;
            }
            return linkArrFlutterError;
        }

        private static Link[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 105;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            Link[] linkArr = new Link[i];
            int i6 = i3 + 89;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return linkArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Link createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 69;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Link linkColorUtilsCompanion = ColorUtilsCompanion(parcel);
            int i4 = ColorUtilsCompanion + 63;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return linkColorUtilsCompanion;
        }

        private static Link ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            Link link = new Link(parcel.readString(), parcel.readString(), parcel.readBundle(Link.class.getClassLoader()));
            int i2 = IsEnabledMessage + 57;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return link;
        }
    }

    public final Link copy(String text, String url, Bundle linkClickAnalyticsBundle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(text, "");
        Intrinsics.checkNotNullParameter(url, "");
        Link link = new Link(text, url, linkClickAnalyticsBundle);
        int i2 = IsEnabledMessageCompanion + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return link;
        }
        throw null;
    }

    public final Bundle component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 85;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Bundle bundle = this.linkClickAnalyticsBundle;
        int i5 = i2 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bundle;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 103;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.url;
        int i5 = i2 + 43;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 45;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.text;
            int i4 = 8 / 0;
        } else {
            str = this.text;
        }
        int i5 = i2 + 47;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Link copy$default(Link link, String str, String str2, Bundle bundle, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 95;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                str = link.text;
                int i4 = 30 / 0;
            } else {
                str = link.text;
            }
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 71;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                String str3 = link.url;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = link.url;
        }
        if ((i & 4) != 0) {
            bundle = link.linkClickAnalyticsBundle;
        }
        return link.copy(str, str2, bundle);
    }

    static {
        int i = ColorUtils + 49;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
