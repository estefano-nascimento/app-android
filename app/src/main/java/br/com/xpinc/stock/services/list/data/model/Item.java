package br.com.xpinc.stock.services.list.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0010\u0010\u001c\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0018\u0010#\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0018\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b$\u0010\"J\u009c\u0001\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0002¢\u0006\u0004\b'\u0010\u0016J\u001a\u0010*\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b,\u0010\u0016J\u0010\u0010-\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b-\u0010\u0018J\u001d\u00102\u001a\u0002012\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u0002¢\u0006\u0004\b2\u00103R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b7\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00106\u001a\u0004\b8\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00106\u001a\u0004\b9\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00106\u001a\u0004\b:\u0010\u0018R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010;\u001a\u0004\b<\u0010\u001dR\u001a\u0010\u000b\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010;\u001a\u0004\b=\u0010\u001dR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010>\u001a\u0004\b?\u0010 R\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010@\u001a\u0004\bA\u0010\"R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010@\u001a\u0004\bB\u0010\"R\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010@\u001a\u0004\bC\u0010\""}, d2 = {"Lbr/com/xpinc/stock/services/list/data/model/Item;", "Landroid/os/Parcelable;", "", "id", "", "title", "description", "status", "serviceDescription", "", "visible", "clickable", "Lbr/com/xpinc/stock/services/list/data/model/Link;", "webview", "", "Lbr/com/xpinc/stock/services/list/data/model/TagAnalyticsItem;", "tagAnalytics", "tagAnalyticsClick", "tagAnalyticsError", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLbr/com/xpinc/stock/services/list/data/model/Link;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "()Z", "component7", "component8", "()Lbr/com/xpinc/stock/services/list/data/model/Link;", "component9", "()Ljava/util/List;", "component10", "component11", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLbr/com/xpinc/stock/services/list/data/model/Link;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lbr/com/xpinc/stock/services/list/data/model/Item;", "describeContents", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getId", "Ljava/lang/String;", "getTitle", "getDescription", "getStatus", "getServiceDescription", "Z", "getVisible", "getClickable", "Lbr/com/xpinc/stock/services/list/data/model/Link;", "getWebview", "Ljava/util/List;", "getTagAnalytics", "getTagAnalyticsClick", "getTagAnalyticsError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Item implements Parcelable {
    public static final Parcelable.Creator<Item> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final boolean clickable;
    private final String description;
    private final int id;
    private final String serviceDescription;
    private final String status;
    private final List<TagAnalyticsItem> tagAnalytics;
    private final List<TagAnalyticsItem> tagAnalyticsClick;
    private final List<TagAnalyticsItem> tagAnalyticsError;
    private final String title;
    private final boolean visible;
    private final Link webview;

    public Item(int i, String str, String str2, String str3, String str4, boolean z, boolean z2, Link link, List<TagAnalyticsItem> list, List<TagAnalyticsItem> list2, List<TagAnalyticsItem> list3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.id = i;
        this.title = str;
        this.description = str2;
        this.status = str3;
        this.serviceDescription = str4;
        this.visible = z;
        this.clickable = z2;
        this.webview = link;
        this.tagAnalytics = list;
        this.tagAnalyticsClick = list2;
        this.tagAnalyticsError = list3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Item(int i, String str, String str2, String str3, String str4, boolean z, boolean z2, Link link, List list, List list2, List list3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        String str6;
        Link link2;
        List list4;
        List list5;
        if ((i2 & 4) != 0) {
            int i3 = 2 % 2;
            str5 = null;
        } else {
            str5 = str2;
        }
        if ((i2 & 16) != 0) {
            int i4 = FlutterError + 85;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            str6 = null;
        } else {
            str6 = str4;
        }
        if ((i2 & 128) != 0) {
            int i6 = ColorUtils + 21;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            link2 = null;
        } else {
            link2 = link;
        }
        if ((i2 & 256) != 0) {
            int i8 = 2 % 2;
            list4 = null;
        } else {
            list4 = list;
        }
        List list6 = (i2 & 512) != 0 ? null : list2;
        if ((i2 & 1024) != 0) {
            int i9 = FlutterError + 123;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            int i11 = 2 % 2;
            list5 = null;
        } else {
            list5 = list3;
        }
        this(i, str, str5, str3, str6, z, z2, link2, list4, list6, list5);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeInt(this.id);
        dest.writeString(this.title);
        dest.writeString(this.description);
        dest.writeString(this.status);
        dest.writeString(this.serviceDescription);
        dest.writeInt(this.visible ? 1 : 0);
        dest.writeInt(this.clickable ? 1 : 0);
        Link link = this.webview;
        if (link == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            link.writeToParcel(dest, flags);
        }
        List<TagAnalyticsItem> list = this.tagAnalytics;
        Object obj = null;
        if (list == null) {
            int i4 = FlutterError + 105;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<TagAnalyticsItem> it = list.iterator();
            int i6 = FlutterError + 49;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            while (it.hasNext()) {
                int i8 = ColorUtils + 43;
                FlutterError = i8 % 128;
                if (i8 % 2 != 0) {
                    it.next().writeToParcel(dest, flags);
                    throw null;
                }
                it.next().writeToParcel(dest, flags);
            }
        }
        List<TagAnalyticsItem> list2 = this.tagAnalyticsClick;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<TagAnalyticsItem> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        List<TagAnalyticsItem> list3 = this.tagAnalyticsError;
        if (list3 != null) {
            dest.writeInt(1);
            dest.writeInt(list3.size());
            Iterator<TagAnalyticsItem> it3 = list3.iterator();
            while (it3.hasNext()) {
                it3.next().writeToParcel(dest, flags);
            }
            return;
        }
        dest.writeInt(0);
        int i9 = ColorUtils + 13;
        FlutterError = i9 % 128;
        if (i9 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.status;
        String str4 = this.serviceDescription;
        boolean z = this.visible;
        boolean z2 = this.clickable;
        Link link = this.webview;
        List<TagAnalyticsItem> list = this.tagAnalytics;
        List<TagAnalyticsItem> list2 = this.tagAnalyticsClick;
        List<TagAnalyticsItem> list3 = this.tagAnalyticsError;
        StringBuilder sb = new StringBuilder("Item(id=");
        sb.append(i2);
        sb.append(", title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", status=");
        sb.append(str3);
        sb.append(", serviceDescription=");
        sb.append(str4);
        sb.append(", visible=");
        sb.append(z);
        sb.append(", clickable=");
        sb.append(z2);
        sb.append(", webview=");
        sb.append(link);
        sb.append(", tagAnalytics=");
        sb.append(list);
        sb.append(", tagAnalyticsClick=");
        sb.append(list2);
        sb.append(", tagAnalyticsError=");
        sb.append(list3);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 31;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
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
        int i2 = this.id;
        int iHashCode3 = this.title.hashCode();
        String str = this.description;
        int iHashCode4 = 0;
        int iHashCode5 = str == null ? 0 : str.hashCode();
        int iHashCode6 = this.status.hashCode();
        String str2 = this.serviceDescription;
        int iHashCode7 = str2 == null ? 0 : str2.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.visible);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.clickable);
        Link link = this.webview;
        int iHashCode8 = link == null ? 0 : link.hashCode();
        List<TagAnalyticsItem> list = this.tagAnalytics;
        if (list == null) {
            int i3 = FlutterError + 85;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = list.hashCode();
        }
        List<TagAnalyticsItem> list2 = this.tagAnalyticsClick;
        if (list2 == null) {
            int i5 = FlutterError + 111;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = list2.hashCode();
        }
        List<TagAnalyticsItem> list3 = this.tagAnalyticsError;
        if (list3 != null) {
            int i7 = FlutterError + 3;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            iHashCode4 = list3.hashCode();
        }
        return (((((((((((((((((((i2 * 31) + iHashCode3) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iM) * 31) + iM2) * 31) + iHashCode8) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode4;
    }

    public final Link getWebview() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 17;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Link link = this.webview;
        int i5 = i2 + 53;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return link;
    }

    public final boolean getVisible() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.visible;
        int i5 = i3 + 57;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 31;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<TagAnalyticsItem> getTagAnalyticsError() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<TagAnalyticsItem> list = this.tagAnalyticsError;
        int i4 = i3 + 119;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final List<TagAnalyticsItem> getTagAnalyticsClick() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        List<TagAnalyticsItem> list = this.tagAnalyticsClick;
        int i4 = i2 + 81;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final List<TagAnalyticsItem> getTagAnalytics() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.tagAnalytics;
        }
        throw null;
    }

    public final String getStatus() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 45;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.status;
        int i5 = i2 + 99;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getServiceDescription() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.serviceDescription;
        if (i3 == 0) {
            int i4 = 42 / 0;
        }
        return str;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.id;
        if (i3 == 0) {
            int i5 = 79 / 0;
        }
        return i4;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 7;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 93;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getClickable() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.clickable;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 111;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (other instanceof Item) {
            Item item = (Item) other;
            if (this.id != item.id || !Intrinsics.areEqual(this.title, item.title) || !Intrinsics.areEqual(this.description, item.description) || !Intrinsics.areEqual(this.status, item.status) || !Intrinsics.areEqual(this.serviceDescription, item.serviceDescription) || this.visible != item.visible) {
                return false;
            }
            if (this.clickable != item.clickable) {
                int i4 = ColorUtils + 125;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.webview, item.webview)) {
                return false;
            }
            if (!(!Intrinsics.areEqual(this.tagAnalytics, item.tagAnalytics))) {
                if (Intrinsics.areEqual(this.tagAnalyticsClick, item.tagAnalyticsClick)) {
                    return Intrinsics.areEqual(this.tagAnalyticsError, item.tagAnalyticsError);
                }
                int i6 = ColorUtils + 101;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            int i8 = FlutterError + 101;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 85;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final Item copy(int id, String title, String description, String status, String serviceDescription, boolean visible, boolean clickable, Link webview, List<TagAnalyticsItem> tagAnalytics, List<TagAnalyticsItem> tagAnalyticsClick, List<TagAnalyticsItem> tagAnalyticsError) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(status, "");
        Item item = new Item(id, title, description, status, serviceDescription, visible, clickable, webview, tagAnalytics, tagAnalyticsClick, tagAnalyticsError);
        int i2 = ColorUtils + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return item;
        }
        throw null;
    }

    public final List<TagAnalyticsItem> component9() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<TagAnalyticsItem> list = this.tagAnalytics;
        int i5 = i3 + 105;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final Link component8() {
        Link link;
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            link = this.webview;
            int i4 = 82 / 0;
        } else {
            link = this.webview;
        }
        int i5 = i3 + 23;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return link;
        }
        throw null;
    }

    public final boolean component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.clickable;
        if (i3 != 0) {
            int i4 = 72 / 0;
        }
        return z;
    }

    public final boolean component6() {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 1;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            z = this.visible;
            int i4 = 66 / 0;
        } else {
            z = this.visible;
        }
        int i5 = i2 + 13;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.serviceDescription;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.status;
        if (i3 != 0) {
            int i4 = 22 / 0;
        }
        return str;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            str = this.description;
            int i4 = 68 / 0;
        } else {
            str = this.description;
        }
        int i5 = i3 + 107;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Item> {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Item[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 57;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            Item[] itemArrFlutterError = FlutterError(i);
            int i5 = IsEnabledMessage + 71;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return itemArrFlutterError;
            }
            throw null;
        }

        private static Item[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 91;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            Item[] itemArr = new Item[i];
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i5 = i4 + 111;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 74 / 0;
            }
            return itemArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Item createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 121;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Item itemColorUtils = ColorUtils(parcel);
            if (i3 != 0) {
                int i4 = 99 / 0;
            }
            int i5 = FlutterError + 43;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return itemColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x003b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static br.com.xpinc.stock.services.list.data.model.Item ColorUtils(android.os.Parcel r16) {
            /*
                Method dump skipped, instruction units count: 258
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.list.data.model.Item.Creator.ColorUtils(android.os.Parcel):br.com.xpinc.stock.services.list.data.model.Item");
        }
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<TagAnalyticsItem> component11() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 65;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<TagAnalyticsItem> list = this.tagAnalyticsError;
        int i5 = i2 + 103;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<TagAnalyticsItem> component10() {
        List<TagAnalyticsItem> list;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            list = this.tagAnalyticsClick;
            int i4 = 52 / 0;
        } else {
            list = this.tagAnalyticsClick;
        }
        int i5 = i2 + 3;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 95;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.id;
        int i6 = i2 + 79;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 55 / 0;
        }
        return i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Item copy$default(Item item, int i, String str, String str2, String str3, String str4, boolean z, boolean z2, Link link, List list, List list2, List list3, int i2, Object obj) {
        String str5;
        String str6;
        String str7;
        Link link2;
        int i3 = 2 % 2;
        int i4 = ColorUtils;
        int i5 = i4 + 15;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        int i7 = (i2 & 1) != 0 ? item.id : i;
        if ((i2 & 2) != 0) {
            int i8 = i4 + 5;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            str5 = item.title;
        } else {
            str5 = str;
        }
        if ((i2 & 4) != 0) {
            int i10 = i4 + 49;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            str6 = item.description;
        } else {
            str6 = str2;
        }
        if ((i2 & 8) != 0) {
            int i12 = i4 + 107;
            FlutterError = i12 % 128;
            if (i12 % 2 != 0) {
                str7 = item.status;
                int i13 = 23 / 0;
            } else {
                str7 = item.status;
            }
        } else {
            str7 = str3;
        }
        String str8 = (i2 & 16) != 0 ? item.serviceDescription : str4;
        boolean z3 = (i2 & 32) != 0 ? item.visible : z;
        boolean z4 = (i2 & 64) != 0 ? item.clickable : z2;
        if ((i2 & 128) != 0) {
            int i14 = FlutterError + 89;
            ColorUtils = i14 % 128;
            if (i14 % 2 == 0) {
                Link link3 = item.webview;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            link2 = item.webview;
        } else {
            link2 = link;
        }
        return item.copy(i7, str5, str6, str7, str8, z3, z4, link2, (i2 & 256) != 0 ? item.tagAnalytics : list, (i2 & 512) != 0 ? item.tagAnalyticsClick : list2, (i2 & 1024) != 0 ? item.tagAnalyticsError : list3);
    }

    static {
        int i = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
