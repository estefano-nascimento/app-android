package br.com.xpinc.stock.commons.data.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b&\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0010\u0010\u001a\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\u001f\u0010 Jx\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u0014J\u0010\u0010'\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b'\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b,\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b-\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b.\u0010\u0016R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010/\u001a\u0004\b1\u0010\u001bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00102\u001a\u0004\b3\u0010\u001eR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00104\u001a\u0004\b5\u0010 "}, d2 = {"Lbr/com/xpinc/stock/commons/data/model/ItemService;", "", "", "id", "", "title", "description", "status", "serviceDescription", "", "visible", "clickable", "Lbr/com/xpinc/stock/commons/data/model/ServicesLink;", "webview", "", "Lbr/com/xpinc/stock/commons/data/model/ServicesTagAnalyticsItem;", "tagAnalytics", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLbr/com/xpinc/stock/commons/data/model/ServicesLink;Ljava/util/List;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "()Z", "component7", "component8", "()Lbr/com/xpinc/stock/commons/data/model/ServicesLink;", "component9", "()Ljava/util/List;", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLbr/com/xpinc/stock/commons/data/model/ServicesLink;Ljava/util/List;)Lbr/com/xpinc/stock/commons/data/model/ItemService;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "Ljava/lang/String;", "getTitle", "getDescription", "getStatus", "getServiceDescription", "Z", "getVisible", "getClickable", "Lbr/com/xpinc/stock/commons/data/model/ServicesLink;", "getWebview", "Ljava/util/List;", "getTagAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ItemService {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final boolean clickable;
    private final String description;
    private final int id;
    private final String serviceDescription;
    private final String status;
    private final List<ServicesTagAnalyticsItem> tagAnalytics;
    private final String title;
    private final boolean visible;
    private final ServicesLink webview;

    public ItemService(int i, String str, String str2, String str3, String str4, boolean z, boolean z2, ServicesLink servicesLink, List<ServicesTagAnalyticsItem> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.id = i;
        this.title = str;
        this.description = str2;
        this.status = str3;
        this.serviceDescription = str4;
        this.visible = z;
        this.clickable = z2;
        this.webview = servicesLink;
        this.tagAnalytics = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ItemService(int i, String str, String str2, String str3, String str4, boolean z, boolean z2, ServicesLink servicesLink, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        String str6;
        List list2;
        if ((i2 & 4) != 0) {
            int i3 = IsEnabledMessageCompanion + 101;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            str5 = null;
        } else {
            str5 = str2;
        }
        if ((i2 & 16) != 0) {
            int i5 = IsEnabledMessageCompanion + 13;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 4 / 5;
            } else {
                int i7 = 2 % 2;
            }
            str6 = null;
        } else {
            str6 = str4;
        }
        ServicesLink servicesLink2 = (i2 & 128) != 0 ? null : servicesLink;
        if ((i2 & 256) != 0) {
            int i8 = IsEnabledMessageCompanion + 119;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            list2 = null;
        } else {
            list2 = list;
        }
        this(i, str, str5, str3, str6, z, z2, servicesLink2, list2);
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
        ServicesLink servicesLink = this.webview;
        List<ServicesTagAnalyticsItem> list = this.tagAnalytics;
        StringBuilder sb = new StringBuilder("ItemService(id=");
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
        sb.append(servicesLink);
        sb.append(", tagAnalytics=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 31;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.id;
        int iHashCode3 = this.title.hashCode();
        String str = this.description;
        if (str == null) {
            int i5 = ColorUtils + 27;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int iHashCode4 = this.status.hashCode();
        String str2 = this.serviceDescription;
        int iHashCode5 = str2 == null ? 0 : str2.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.visible);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.clickable);
        ServicesLink servicesLink = this.webview;
        if (servicesLink == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = servicesLink.hashCode();
            int i7 = ColorUtils + 75;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        List<ServicesTagAnalyticsItem> list = this.tagAnalytics;
        return (((((((((((((((i4 * 31) + iHashCode3) * 31) + iHashCode) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iM) * 31) + iM2) * 31) + iHashCode2) * 31) + (list != null ? list.hashCode() : 0);
    }

    public final ServicesLink getWebview() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        ServicesLink servicesLink = this.webview;
        int i5 = i3 + 49;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return servicesLink;
    }

    public final boolean getVisible() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 23;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.visible;
        int i5 = i2 + 13;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 65;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 33;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 13 / 0;
        }
        return str;
    }

    public final List<ServicesTagAnalyticsItem> getTagAnalytics() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<ServicesTagAnalyticsItem> list = this.tagAnalytics;
        int i5 = i3 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getStatus() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.status;
        int i5 = i3 + 53;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getServiceDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.serviceDescription;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getId() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 113;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 == 0) {
            i = this.id;
            int i5 = 2 / 0;
        } else {
            i = this.id;
        }
        int i6 = i4 + 1;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 7;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getClickable() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.clickable;
        int i5 = i3 + 5;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 69;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ItemService)) {
            int i4 = ColorUtils + 107;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        ItemService itemService = (ItemService) other;
        if (this.id != itemService.id) {
            int i6 = ColorUtils + 109;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, itemService.title)) {
            int i8 = IsEnabledMessageCompanion + 17;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.description, itemService.description) || (!Intrinsics.areEqual(this.status, itemService.status))) {
            return false;
        }
        if (!Intrinsics.areEqual(this.serviceDescription, itemService.serviceDescription)) {
            int i10 = ColorUtils + 99;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (this.visible != itemService.visible) {
            int i12 = IsEnabledMessageCompanion + 91;
            ColorUtils = i12 % 128;
            if (i12 % 2 == 0) {
                int i13 = 53 / 0;
            }
            return false;
        }
        if (this.clickable == itemService.clickable) {
            return Intrinsics.areEqual(this.webview, itemService.webview) && Intrinsics.areEqual(this.tagAnalytics, itemService.tagAnalytics);
        }
        int i14 = IsEnabledMessageCompanion + 121;
        ColorUtils = i14 % 128;
        int i15 = i14 % 2;
        return false;
    }

    public final ItemService copy(int id, String title, String description, String status, String serviceDescription, boolean visible, boolean clickable, ServicesLink webview, List<ServicesTagAnalyticsItem> tagAnalytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(status, "");
        ItemService itemService = new ItemService(id, title, description, status, serviceDescription, visible, clickable, webview, tagAnalytics);
        int i2 = ColorUtils + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return itemService;
    }

    public final List<ServicesTagAnalyticsItem> component9() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<ServicesTagAnalyticsItem> list = this.tagAnalytics;
        int i5 = i3 + 21;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ServicesLink component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        ServicesLink servicesLink = this.webview;
        int i5 = i3 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return servicesLink;
    }

    public final boolean component7() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 37;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.clickable;
        int i5 = i2 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.visible;
        int i5 = i3 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.serviceDescription;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.status;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.id;
        int i5 = i3 + 113;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ItemService copy$default(ItemService itemService, int i, String str, String str2, String str3, String str4, boolean z, boolean z2, ServicesLink servicesLink, List list, int i2, Object obj) {
        int i3;
        String str5;
        String str6;
        String str7;
        boolean z3;
        int i4 = 2 % 2;
        int i5 = IsEnabledMessageCompanion + 45;
        int i6 = i5 % 128;
        ColorUtils = i6;
        if (i5 % 2 == 0 || (i2 & 1) == 0) {
            i3 = i;
        } else {
            int i7 = i6 + 49;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = itemService.id;
                throw null;
            }
            i3 = itemService.id;
        }
        String str8 = (i2 & 2) != 0 ? itemService.title : str;
        if ((i2 & 4) != 0) {
            int i9 = i6 + 41;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                str5 = itemService.description;
                int i10 = 47 / 0;
            } else {
                str5 = itemService.description;
            }
        } else {
            str5 = str2;
        }
        if ((i2 & 8) != 0) {
            str6 = itemService.status;
            int i11 = i6 + 93;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
        } else {
            str6 = str3;
        }
        if ((i2 & 16) != 0) {
            int i13 = i6 + 95;
            IsEnabledMessageCompanion = i13 % 128;
            int i14 = i13 % 2;
            str7 = itemService.serviceDescription;
        } else {
            str7 = str4;
        }
        if ((i2 & 32) != 0) {
            int i15 = i6 + 21;
            IsEnabledMessageCompanion = i15 % 128;
            int i16 = i15 % 2;
            z3 = itemService.visible;
        } else {
            z3 = z;
        }
        return itemService.copy(i3, str8, str5, str6, str7, z3, (i2 & 64) != 0 ? itemService.clickable : z2, (i2 & 128) != 0 ? itemService.webview : servicesLink, (i2 & 256) != 0 ? itemService.tagAnalytics : list);
    }
}
