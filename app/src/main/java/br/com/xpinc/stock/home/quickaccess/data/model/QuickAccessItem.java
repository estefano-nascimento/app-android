package br.com.xpinc.stock.home.quickaccess.data.model;

import com.dynatrace.android.agent.Global;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ:\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u001c\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/home/quickaccess/data/model/QuickAccessItem;", "", "", "icon", "text", "url", "tag", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/home/quickaccess/data/model/QuickAccessItem;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getText", "getUrl", "getTag", "iconRef", "getIconRef"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QuickAccessItem {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String icon;
    private final String iconRef;
    private final String tag;
    private final String text;
    private final String url;

    public QuickAccessItem(String str, String str2, String str3, String str4) {
        String string = "";
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.icon = str;
        this.text = str2;
        this.url = str3;
        this.tag = str4;
        if (!StringsKt.isBlank(str)) {
            String strReplace$default = StringsKt.replace$default(str, Global.HYPHEN, Global.UNDERSCORE, false, 4, (Object) null);
            StringBuilder sb = new StringBuilder("ic_md_");
            sb.append(strReplace$default);
            string = sb.toString();
            int i = IsEnabledMessage + 71;
            FlutterError = i % 128;
            int i2 = i % 2;
            int i3 = 2 % 2;
        }
        this.iconRef = string;
        int i4 = FlutterError + 71;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.icon;
        String str2 = this.text;
        String str3 = this.url;
        String str4 = this.tag;
        StringBuilder sb = new StringBuilder("QuickAccessItem(icon=");
        sb.append(str);
        sb.append(", text=");
        sb.append(str2);
        sb.append(", url=");
        sb.append(str3);
        sb.append(", tag=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.icon.hashCode();
        int iHashCode3 = this.text.hashCode();
        int iHashCode4 = this.url.hashCode();
        String str = this.tag;
        if (str == null) {
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i2 = IsEnabledMessage + 123;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = (((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode;
        int i5 = FlutterError + 83;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 17 / 0;
        }
        return i4;
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.url;
        }
        throw null;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.text;
        if (i3 == 0) {
            int i4 = 90 / 0;
        }
        return str;
    }

    public final String getTag() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.tag;
        int i4 = i3 + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getIconRef() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.iconRef;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (other instanceof QuickAccessItem) {
            QuickAccessItem quickAccessItem = (QuickAccessItem) other;
            if (!Intrinsics.areEqual(this.icon, quickAccessItem.icon) || !Intrinsics.areEqual(this.text, quickAccessItem.text)) {
                return false;
            }
            if (!(!Intrinsics.areEqual(this.url, quickAccessItem.url))) {
                if (!Intrinsics.areEqual(this.tag, quickAccessItem.tag)) {
                    return false;
                }
                int i2 = IsEnabledMessage + 111;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            int i4 = FlutterError + 123;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return true;
            }
        }
        return false;
    }

    public final QuickAccessItem copy(String icon, String text, String url, String tag) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(icon, "");
        Intrinsics.checkNotNullParameter(text, "");
        Intrinsics.checkNotNullParameter(url, "");
        QuickAccessItem quickAccessItem = new QuickAccessItem(icon, text, url, tag);
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return quickAccessItem;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.tag;
        int i5 = i3 + 73;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 47;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.url;
        int i5 = i2 + 63;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.text;
        int i5 = i3 + 83;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ QuickAccessItem copy$default(QuickAccessItem quickAccessItem, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 79;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            str = quickAccessItem.icon;
        }
        if ((i & 2) != 0) {
            str2 = quickAccessItem.text;
        }
        if ((i & 4) != 0) {
            int i5 = i3 + 33;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                String str5 = quickAccessItem.url;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str3 = quickAccessItem.url;
        }
        if ((i & 8) != 0) {
            str4 = quickAccessItem.tag;
            int i6 = FlutterError + 21;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        return quickAccessItem.copy(str, str2, str3, str4);
    }

    private final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 1;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.icon;
        int i4 = i2 + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
