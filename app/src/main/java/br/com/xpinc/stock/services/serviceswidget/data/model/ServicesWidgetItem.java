package br.com.xpinc.stock.services.serviceswidget.data.model;

import com.dynatrace.android.agent.Global;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJP\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001f\u0010\fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b \u0010\fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b!\u0010\fR\u001a\u0010\"\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/services/serviceswidget/data/model/ServicesWidgetItem;", "", "", "icon", "title", "text", "url", "tag", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/services/serviceswidget/data/model/ServicesWidgetItem;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getText", "getUrl", "getTag", "getError", "iconRef", "getIconRef"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ServicesWidgetItem {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String error;
    private final String icon;
    private final String iconRef;
    private final String tag;
    private final String text;
    private final String title;
    private final String url;

    public ServicesWidgetItem(String str, String str2, String str3, String str4, String str5, String str6) {
        String string = "";
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.icon = str;
        this.title = str2;
        this.text = str3;
        this.url = str4;
        this.tag = str5;
        this.error = str6;
        if (!StringsKt.isBlank(str)) {
            String strReplace$default = StringsKt.replace$default(str, Global.HYPHEN, Global.UNDERSCORE, false, 4, (Object) null);
            StringBuilder sb = new StringBuilder("ic_md_");
            sb.append(strReplace$default);
            string = sb.toString();
        } else {
            int i = IsEnabledMessage + 67;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
            int i3 = 2 % 2;
        }
        this.iconRef = string;
        int i4 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.icon;
        String str2 = this.title;
        String str3 = this.text;
        String str4 = this.url;
        String str5 = this.tag;
        String str6 = this.error;
        StringBuilder sb = new StringBuilder("ServicesWidgetItem(icon=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", text=");
        sb.append(str3);
        sb.append(", url=");
        sb.append(str4);
        sb.append(", tag=");
        sb.append(str5);
        sb.append(", error=");
        sb.append(str6);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.icon.hashCode();
        int iHashCode2 = this.title.hashCode();
        int iHashCode3 = this.text.hashCode();
        int iHashCode4 = this.url.hashCode();
        String str = this.tag;
        int iHashCode5 = 0;
        int iHashCode6 = str == null ? 0 : str.hashCode();
        String str2 = this.error;
        if (str2 != null) {
            iHashCode5 = str2.hashCode();
            int i4 = IsEnabledMessage + 67;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        return (((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode6) * 31) + iHashCode5;
    }

    public final String getUrl() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.url;
            int i4 = 92 / 0;
        } else {
            str = this.url;
        }
        int i5 = i3 + 73;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 95 / 0;
        }
        return str;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 125;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.text;
        int i5 = i2 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTag() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.tag;
        int i5 = i3 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIconRef() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.iconRef;
        if (i3 == 0) {
            int i4 = 72 / 0;
        }
        return str;
    }

    public final String getError() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 39;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.error;
            int i4 = 94 / 0;
        } else {
            str = this.error;
        }
        int i5 = i2 + 69;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 13 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 59;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServicesWidgetItem)) {
            int i5 = i2 + 57;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        ServicesWidgetItem servicesWidgetItem = (ServicesWidgetItem) other;
        if (!Intrinsics.areEqual(this.icon, servicesWidgetItem.icon)) {
            int i7 = IsEnabledMessageCompanion + 3;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, servicesWidgetItem.title)) {
            int i9 = IsEnabledMessage + 57;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if ((!Intrinsics.areEqual(this.text, servicesWidgetItem.text)) || !Intrinsics.areEqual(this.url, servicesWidgetItem.url) || !Intrinsics.areEqual(this.tag, servicesWidgetItem.tag)) {
            return false;
        }
        if (Intrinsics.areEqual(this.error, servicesWidgetItem.error)) {
            return true;
        }
        int i11 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    public final ServicesWidgetItem copy(String icon, String title, String text, String url, String tag, String error) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(icon, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(text, "");
        Intrinsics.checkNotNullParameter(url, "");
        ServicesWidgetItem servicesWidgetItem = new ServicesWidgetItem(icon, title, text, url, tag, error);
        int i2 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return servicesWidgetItem;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.error;
        int i4 = i3 + 89;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.tag;
        if (i3 != 0) {
            int i4 = 46 / 0;
        }
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.url;
        int i5 = i3 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.text;
        int i5 = i3 + 39;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 69;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 69;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ ServicesWidgetItem copy$default(ServicesWidgetItem servicesWidgetItem, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        String str7;
        String str8;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage;
            int i4 = i3 + 79;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                String str9 = servicesWidgetItem.icon;
                throw null;
            }
            str7 = servicesWidgetItem.icon;
            int i5 = i3 + 121;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        } else {
            str7 = str;
        }
        if ((i & 2) != 0) {
            int i7 = IsEnabledMessageCompanion + 7;
            int i8 = i7 % 128;
            IsEnabledMessage = i8;
            int i9 = i7 % 2;
            String str10 = servicesWidgetItem.title;
            int i10 = i8 + 101;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            str8 = str10;
        } else {
            str8 = str2;
        }
        if ((i & 4) != 0) {
            str3 = servicesWidgetItem.text;
            int i12 = IsEnabledMessage + 101;
            IsEnabledMessageCompanion = i12 % 128;
            if (i12 % 2 == 0) {
                int i13 = 5 % 4;
            }
        }
        String str11 = str3;
        if ((i & 8) != 0) {
            str4 = servicesWidgetItem.url;
        }
        String str12 = str4;
        if ((i & 16) != 0) {
            str5 = servicesWidgetItem.tag;
        }
        String str13 = str5;
        if ((i & 32) != 0) {
            str6 = servicesWidgetItem.error;
        }
        return servicesWidgetItem.copy(str7, str8, str11, str12, str13, str6);
    }

    private final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.icon;
        }
        throw null;
    }
}
