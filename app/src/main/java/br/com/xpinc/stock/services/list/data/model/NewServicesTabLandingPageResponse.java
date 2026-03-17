package br.com.xpinc.stock.services.list.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0014J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0014J\u0018\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0018\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0014J\u008c\u0001\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b(\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010\u0018R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b1\u0010\u0014R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b2\u0010\u0014R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010/\u001a\u0004\b3\u0010\u001aR\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010/\u001a\u0004\b4\u0010\u001aR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010)\u001a\u0004\b5\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabLandingPageResponse;", "", "", "faqLink", "Lbr/com/xpinc/stock/services/list/data/model/Footer;", "footer", "", "hasOtp", "", "Lbr/com/xpinc/stock/services/list/data/model/ItemLandingPage;", FirebaseAnalytics.Param.ITEMS, "serviceScreen", "title", "Lbr/com/xpinc/stock/services/list/data/model/TagAnalyticsItem;", "tagAnalytics", "tagAnalyticsFaqClick", "analyticsServiceName", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/stock/services/list/data/model/Footer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/stock/services/list/data/model/Footer;", "component3", "()Ljava/lang/Boolean;", "component4", "()Ljava/util/List;", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Lbr/com/xpinc/stock/services/list/data/model/Footer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabLandingPageResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getFaqLink", "Lbr/com/xpinc/stock/services/list/data/model/Footer;", "getFooter", "Ljava/lang/Boolean;", "getHasOtp", "Ljava/util/List;", "getItems", "getServiceScreen", "getTitle", "getTagAnalytics", "getTagAnalyticsFaqClick", "getAnalyticsServiceName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NewServicesTabLandingPageResponse {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String analyticsServiceName;
    private final String faqLink;
    private final Footer footer;
    private final Boolean hasOtp;
    private final List<ItemLandingPage> items;
    private final String serviceScreen;
    private final List<TagAnalyticsItem> tagAnalytics;
    private final List<TagAnalyticsItem> tagAnalyticsFaqClick;
    private final String title;

    public NewServicesTabLandingPageResponse(String str, Footer footer, Boolean bool, List<ItemLandingPage> list, String str2, String str3, List<TagAnalyticsItem> list2, List<TagAnalyticsItem> list3, String str4) {
        Intrinsics.checkNotNullParameter(list, "");
        this.faqLink = str;
        this.footer = footer;
        this.hasOtp = bool;
        this.items = list;
        this.serviceScreen = str2;
        this.title = str3;
        this.tagAnalytics = list2;
        this.tagAnalyticsFaqClick = list3;
        this.analyticsServiceName = str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ NewServicesTabLandingPageResponse(String str, Footer footer, Boolean bool, List list, String str2, String str3, List list2, List list3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        Boolean bool2;
        String str6;
        String str7;
        List list4;
        List list5;
        if ((i & 1) != 0) {
            int i2 = FlutterError + 91;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str5 = null;
        } else {
            str5 = str;
        }
        Footer footer2 = (i & 2) != 0 ? null : footer;
        if ((i & 4) != 0) {
            int i5 = FlutterError + 115;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
            bool2 = null;
        } else {
            bool2 = bool;
        }
        if ((i & 16) != 0) {
            int i6 = 2 % 2;
            str6 = null;
        } else {
            str6 = str2;
        }
        if ((i & 32) != 0) {
            int i7 = ColorUtils + 109;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                throw null;
            }
            str7 = null;
        } else {
            str7 = str3;
        }
        if ((i & 64) != 0) {
            int i8 = 2 % 2;
            list4 = null;
        } else {
            list4 = list2;
        }
        if ((i & 128) != 0) {
            int i9 = FlutterError + 49;
            ColorUtils = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 2 % 2;
            }
            list5 = null;
        } else {
            list5 = list3;
        }
        this(str5, footer2, bool2, list, str6, str7, list4, list5, (i & 256) != 0 ? null : str4);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.faqLink;
        Footer footer = this.footer;
        Boolean bool = this.hasOtp;
        List<ItemLandingPage> list = this.items;
        String str2 = this.serviceScreen;
        String str3 = this.title;
        List<TagAnalyticsItem> list2 = this.tagAnalytics;
        List<TagAnalyticsItem> list3 = this.tagAnalyticsFaqClick;
        String str4 = this.analyticsServiceName;
        StringBuilder sb = new StringBuilder("NewServicesTabLandingPageResponse(faqLink=");
        sb.append(str);
        sb.append(", footer=");
        sb.append(footer);
        sb.append(", hasOtp=");
        sb.append(bool);
        sb.append(", items=");
        sb.append(list);
        sb.append(", serviceScreen=");
        sb.append(str2);
        sb.append(", title=");
        sb.append(str3);
        sb.append(", tagAnalytics=");
        sb.append(list2);
        sb.append(", tagAnalyticsFaqClick=");
        sb.append(list3);
        sb.append(", analyticsServiceName=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i = 2 % 2;
        String str = this.faqLink;
        int iHashCode6 = str == null ? 0 : str.hashCode();
        Footer footer = this.footer;
        if (footer == null) {
            iHashCode = 0;
        } else {
            iHashCode = footer.hashCode();
            int i2 = ColorUtils + 77;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
        }
        Boolean bool = this.hasOtp;
        int iHashCode7 = bool == null ? 0 : bool.hashCode();
        int iHashCode8 = this.items.hashCode();
        String str2 = this.serviceScreen;
        int iHashCode9 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.title;
        if (str3 == null) {
            int i4 = FlutterError + 101;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str3.hashCode();
        }
        List<TagAnalyticsItem> list = this.tagAnalytics;
        if (list == null) {
            int i6 = ColorUtils + 15;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = list.hashCode();
        }
        List<TagAnalyticsItem> list2 = this.tagAnalyticsFaqClick;
        if (list2 == null) {
            int i8 = ColorUtils + 87;
            FlutterError = i8 % 128;
            iHashCode4 = i8 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode4 = list2.hashCode();
        }
        String str4 = this.analyticsServiceName;
        if (str4 != null) {
            int i9 = FlutterError + 39;
            ColorUtils = i9 % 128;
            if (i9 % 2 == 0) {
                str4.hashCode();
                throw null;
            }
            iHashCode5 = str4.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i10 = (((((((((((((((iHashCode6 * 31) + iHashCode) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5;
        int i11 = ColorUtils + 69;
        FlutterError = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 97 / 0;
        }
        return i10;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 53;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 63;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<TagAnalyticsItem> getTagAnalyticsFaqClick() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.tagAnalyticsFaqClick;
        }
        throw null;
    }

    public final List<TagAnalyticsItem> getTagAnalytics() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.tagAnalytics;
        }
        throw null;
    }

    public final String getServiceScreen() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 93;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.serviceScreen;
        int i5 = i2 + 29;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<ItemLandingPage> getItems() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.items;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean getHasOtp() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Boolean bool = this.hasOtp;
        int i5 = i3 + 21;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return bool;
        }
        throw null;
    }

    public final Footer getFooter() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Footer footer = this.footer;
        int i5 = i3 + 81;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return footer;
        }
        throw null;
    }

    public final String getFaqLink() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 27;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.faqLink;
        int i5 = i2 + 115;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getAnalyticsServiceName() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.analyticsServiceName;
        if (i3 != 0) {
            int i4 = 46 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewServicesTabLandingPageResponse)) {
            return false;
        }
        NewServicesTabLandingPageResponse newServicesTabLandingPageResponse = (NewServicesTabLandingPageResponse) other;
        if (!Intrinsics.areEqual(this.faqLink, newServicesTabLandingPageResponse.faqLink) || !Intrinsics.areEqual(this.footer, newServicesTabLandingPageResponse.footer)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.hasOtp, newServicesTabLandingPageResponse.hasOtp)) {
            int i2 = FlutterError + 43;
            ColorUtils = i2 % 128;
            return i2 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.items, newServicesTabLandingPageResponse.items)) {
            return Intrinsics.areEqual(this.serviceScreen, newServicesTabLandingPageResponse.serviceScreen) && Intrinsics.areEqual(this.title, newServicesTabLandingPageResponse.title) && Intrinsics.areEqual(this.tagAnalytics, newServicesTabLandingPageResponse.tagAnalytics) && !(Intrinsics.areEqual(this.tagAnalyticsFaqClick, newServicesTabLandingPageResponse.tagAnalyticsFaqClick) ^ true) && Intrinsics.areEqual(this.analyticsServiceName, newServicesTabLandingPageResponse.analyticsServiceName);
        }
        int i3 = FlutterError + 55;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    public final NewServicesTabLandingPageResponse copy(String faqLink, Footer footer, Boolean hasOtp, List<ItemLandingPage> items, String serviceScreen, String title, List<TagAnalyticsItem> tagAnalytics, List<TagAnalyticsItem> tagAnalyticsFaqClick, String analyticsServiceName) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(items, "");
        NewServicesTabLandingPageResponse newServicesTabLandingPageResponse = new NewServicesTabLandingPageResponse(faqLink, footer, hasOtp, items, serviceScreen, title, tagAnalytics, tagAnalyticsFaqClick, analyticsServiceName);
        int i2 = FlutterError + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return newServicesTabLandingPageResponse;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.analyticsServiceName;
        if (i3 == 0) {
            int i4 = 16 / 0;
        }
        return str;
    }

    public final List<TagAnalyticsItem> component8() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        List<TagAnalyticsItem> list = this.tagAnalyticsFaqClick;
        int i4 = i3 + 15;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final List<TagAnalyticsItem> component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.tagAnalytics;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 101;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 51 / 0;
        }
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.serviceScreen;
        int i4 = i3 + 45;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final List<ItemLandingPage> component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 27;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<ItemLandingPage> list = this.items;
        int i5 = i2 + 43;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final Boolean component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.hasOtp;
        int i4 = i3 + 115;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return bool;
        }
        throw null;
    }

    public final Footer component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.footer;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.faqLink;
        int i5 = i2 + 119;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NewServicesTabLandingPageResponse copy$default(NewServicesTabLandingPageResponse newServicesTabLandingPageResponse, String str, Footer footer, Boolean bool, List list, String str2, String str3, List list2, List list3, String str4, int i, Object obj) {
        String str5;
        Footer footer2;
        List list4;
        String str6;
        String str7;
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 89;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            int i5 = i3 + 55;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str5 = newServicesTabLandingPageResponse.faqLink;
        } else {
            str5 = str;
        }
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i7 = FlutterError + 95;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                Footer footer3 = newServicesTabLandingPageResponse.footer;
                throw null;
            }
            footer2 = newServicesTabLandingPageResponse.footer;
        } else {
            footer2 = footer;
        }
        Boolean bool2 = (i & 4) != 0 ? newServicesTabLandingPageResponse.hasOtp : bool;
        if ((i & 8) != 0) {
            int i8 = ColorUtils + 49;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                List<ItemLandingPage> list5 = newServicesTabLandingPageResponse.items;
                obj2.hashCode();
                throw null;
            }
            list4 = newServicesTabLandingPageResponse.items;
        } else {
            list4 = list;
        }
        if ((i & 16) != 0) {
            int i9 = ColorUtils + 7;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                String str8 = newServicesTabLandingPageResponse.serviceScreen;
                throw null;
            }
            str6 = newServicesTabLandingPageResponse.serviceScreen;
        } else {
            str6 = str2;
        }
        String str9 = (i & 32) != 0 ? newServicesTabLandingPageResponse.title : str3;
        List list6 = (i & 64) != 0 ? newServicesTabLandingPageResponse.tagAnalytics : list2;
        List list7 = (i & 128) != 0 ? newServicesTabLandingPageResponse.tagAnalyticsFaqClick : list3;
        if ((i & 256) != 0) {
            int i10 = FlutterError + 119;
            int i11 = i10 % 128;
            ColorUtils = i11;
            int i12 = i10 % 2;
            str7 = newServicesTabLandingPageResponse.analyticsServiceName;
            int i13 = i11 + 97;
            FlutterError = i13 % 128;
            int i14 = i13 % 2;
        } else {
            str7 = str4;
        }
        NewServicesTabLandingPageResponse newServicesTabLandingPageResponseCopy = newServicesTabLandingPageResponse.copy(str5, footer2, bool2, list4, str6, str9, list6, list7, str7);
        int i15 = ColorUtils + 99;
        FlutterError = i15 % 128;
        int i16 = i15 % 2;
        return newServicesTabLandingPageResponseCopy;
    }
}
