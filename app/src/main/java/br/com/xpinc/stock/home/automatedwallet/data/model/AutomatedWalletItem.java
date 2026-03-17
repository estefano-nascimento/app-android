package br.com.xpinc.stock.home.automatedwallet.data.model;

import com.dynatrace.android.agent.Global;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJD\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u001f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/home/automatedwallet/data/model/AutomatedWalletItem;", "", "", "icon", "title", "text", "url", "tag", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/home/automatedwallet/data/model/AutomatedWalletItem;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getText", "getUrl", "getTag", "iconRef", "getIconRef"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AutomatedWalletItem {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String icon;
    private final String iconRef;
    private final String tag;
    private final String text;
    private final String title;
    private final String url;

    public AutomatedWalletItem(String str, String str2, String str3, String str4, String str5) {
        int i;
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
        if (!StringsKt.isBlank(str)) {
            String strReplace$default = StringsKt.replace$default(str, Global.HYPHEN, Global.UNDERSCORE, false, 4, (Object) null);
            StringBuilder sb = new StringBuilder("ic_md_");
            sb.append(strReplace$default);
            string = sb.toString();
            i = FlutterError + 15;
            IsEnabledMessageCompanion = i % 128;
        } else {
            i = FlutterError + 105;
            IsEnabledMessageCompanion = i % 128;
        }
        int i2 = i % 2;
        int i3 = 2 % 2;
        this.iconRef = string;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.icon;
        String str2 = this.title;
        String str3 = this.text;
        String str4 = this.url;
        String str5 = this.tag;
        StringBuilder sb = new StringBuilder("AutomatedWalletItem(icon=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", text=");
        sb.append(str3);
        sb.append(", url=");
        sb.append(str4);
        sb.append(", tag=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.icon.hashCode();
            this.title.hashCode();
            this.text.hashCode();
            this.url.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iHashCode2 = this.icon.hashCode();
        int iHashCode3 = this.title.hashCode();
        int iHashCode4 = this.text.hashCode();
        int iHashCode5 = this.url.hashCode();
        String str = this.tag;
        if (str == null) {
            int i3 = FlutterError;
            int i4 = i3 + 125;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 91;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode;
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.url;
        if (i3 != 0) {
            int i4 = 56 / 0;
        }
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 81;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 77;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.text;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTag() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.tag;
        }
        throw null;
    }

    public final String getIconRef() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.iconRef;
        int i5 = i3 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 101;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AutomatedWalletItem)) {
            return false;
        }
        AutomatedWalletItem automatedWalletItem = (AutomatedWalletItem) other;
        if (!Intrinsics.areEqual(this.icon, automatedWalletItem.icon)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.title, automatedWalletItem.title)) {
            int i4 = IsEnabledMessageCompanion + 59;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.text, automatedWalletItem.text)) {
            int i6 = IsEnabledMessageCompanion + 25;
            FlutterError = i6 % 128;
            return i6 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.url, automatedWalletItem.url)) {
            return Intrinsics.areEqual(this.tag, automatedWalletItem.tag);
        }
        int i7 = IsEnabledMessageCompanion + 35;
        FlutterError = i7 % 128;
        return i7 % 2 == 0;
    }

    public final AutomatedWalletItem copy(String icon, String title, String text, String url, String tag) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(icon, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(text, "");
        Intrinsics.checkNotNullParameter(url, "");
        AutomatedWalletItem automatedWalletItem = new AutomatedWalletItem(icon, title, text, url, tag);
        int i2 = FlutterError + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return automatedWalletItem;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 119;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.tag;
        int i4 = i2 + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.url;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.text;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 45;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 55;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AutomatedWalletItem copy$default(AutomatedWalletItem automatedWalletItem, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 7;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                String str6 = automatedWalletItem.icon;
                obj2.hashCode();
                throw null;
            }
            str = automatedWalletItem.icon;
        }
        String str7 = str;
        if ((i & 2) != 0) {
            str2 = automatedWalletItem.title;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            int i4 = FlutterError + 79;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                String str9 = automatedWalletItem.text;
                throw null;
            }
            str3 = automatedWalletItem.text;
        }
        String str10 = str3;
        if ((i & 8) != 0) {
            str4 = automatedWalletItem.url;
        }
        String str11 = str4;
        if ((i & 16) != 0) {
            str5 = automatedWalletItem.tag;
        }
        return automatedWalletItem.copy(str7, str8, str10, str11, str5);
    }

    private final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.icon;
        int i5 = i3 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
