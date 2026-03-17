package br.com.xpinc.stock.services.list.data.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0018\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JD\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\rR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/services/list/data/model/Button;", "", "", "title", "Lbr/com/xpinc/stock/services/list/data/model/LinkType;", "type", "url", "", "Lbr/com/xpinc/stock/services/list/data/model/TagAnalyticsItem;", "tagAnalyticsError", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/stock/services/list/data/model/LinkType;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/stock/services/list/data/model/LinkType;", "component3", "component4", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/stock/services/list/data/model/LinkType;Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/stock/services/list/data/model/Button;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Lbr/com/xpinc/stock/services/list/data/model/LinkType;", "getType", "getUrl", "Ljava/util/List;", "getTagAnalyticsError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Button {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final List<TagAnalyticsItem> tagAnalyticsError;
    private final String title;
    private final LinkType type;
    private final String url;

    public Button(String str, LinkType linkType, String str2, List<TagAnalyticsItem> list) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.type = linkType;
        this.url = str2;
        this.tagAnalyticsError = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Button(String str, LinkType linkType, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 8) != 0) {
            int i2 = FlutterError + 15;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 32 / 0;
            }
            int i4 = 2 % 2;
            list = null;
        }
        this(str, linkType, str2, list);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        LinkType linkType = this.type;
        String str2 = this.url;
        List<TagAnalyticsItem> list = this.tagAnalyticsError;
        StringBuilder sb = new StringBuilder("Button(title=");
        sb.append(str);
        sb.append(", type=");
        sb.append(linkType);
        sb.append(", url=");
        sb.append(str2);
        sb.append(", tagAnalyticsError=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 55;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iHashCode3 = this.title.hashCode();
        LinkType linkType = this.type;
        if (linkType == null) {
            int i2 = IsEnabledMessageCompanion + 35;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 / 5;
            }
            iHashCode = 0;
        } else {
            iHashCode = linkType.hashCode();
        }
        String str = this.url;
        if (str == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = str.hashCode();
            int i4 = IsEnabledMessageCompanion + 91;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        List<TagAnalyticsItem> list = this.tagAnalyticsError;
        return (((((iHashCode3 * 31) + iHashCode) * 31) + iHashCode2) * 31) + (list != null ? list.hashCode() : 0);
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.url;
        int i4 = i3 + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final LinkType getType() {
        LinkType linkType;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            linkType = this.type;
            int i4 = 43 / 0;
        } else {
            linkType = this.type;
        }
        int i5 = i3 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 12 / 0;
        }
        return linkType;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        throw null;
    }

    public final List<TagAnalyticsItem> getTagAnalyticsError() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<TagAnalyticsItem> list = this.tagAnalyticsError;
        int i5 = i3 + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 71;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof Button)) {
            int i4 = IsEnabledMessageCompanion + 23;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        Button button = (Button) other;
        if (!Intrinsics.areEqual(this.title, button.title)) {
            int i6 = IsEnabledMessageCompanion + 45;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.type == button.type) {
            return Intrinsics.areEqual(this.url, button.url) && Intrinsics.areEqual(this.tagAnalyticsError, button.tagAnalyticsError);
        }
        int i8 = IsEnabledMessageCompanion + 21;
        int i9 = i8 % 128;
        FlutterError = i9;
        int i10 = i8 % 2;
        int i11 = i9 + 43;
        IsEnabledMessageCompanion = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    public final Button copy(String title, LinkType type, String url, List<TagAnalyticsItem> tagAnalyticsError) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Button button = new Button(title, type, url, tagAnalyticsError);
        int i2 = FlutterError + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return button;
    }

    public final List<TagAnalyticsItem> component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<TagAnalyticsItem> list = this.tagAnalyticsError;
        int i5 = i3 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.url;
        }
        throw null;
    }

    public final LinkType component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 113;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        LinkType linkType = this.type;
        int i5 = i2 + 119;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return linkType;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 123;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Button copy$default(Button button, String str, LinkType linkType, String str2, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 77;
            int i4 = i3 % 128;
            FlutterError = i4;
            if (i3 % 2 == 0) {
                str = button.title;
                int i5 = 80 / 0;
            } else {
                str = button.title;
            }
            int i6 = i4 + 63;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 2) != 0) {
            int i8 = FlutterError + 21;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                LinkType linkType2 = button.type;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            linkType = button.type;
        }
        if ((i & 4) != 0) {
            str2 = button.url;
        }
        if ((i & 8) != 0) {
            list = button.tagAnalyticsError;
        }
        return button.copy(str, linkType, str2, list);
    }
}
