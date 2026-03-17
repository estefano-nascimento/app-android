package br.com.xpinc.stock.services.list.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0015\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012JX\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0010R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b%\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b&\u0010\u0010R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010\u0016R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b)\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabResponse;", "", "", "headerText", "", "Lbr/com/xpinc/stock/services/list/data/model/Item;", FirebaseAnalytics.Param.ITEMS, "titleContractedServices", "titleUncontractedServices", "", "hasBankAccount", "Lbr/com/xpinc/stock/services/list/data/model/TagAnalyticsItem;", "tagAnalytics", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "component4", "component5", "()Z", "component6", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getHeaderText", "Ljava/util/List;", "getItems", "getTitleContractedServices", "getTitleUncontractedServices", "Z", "getHasBankAccount", "getTagAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NewServicesTabResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final boolean hasBankAccount;
    private final String headerText;
    private final List<Item> items;
    private final List<TagAnalyticsItem> tagAnalytics;
    private final String titleContractedServices;
    private final String titleUncontractedServices;

    public NewServicesTabResponse(String str, List<Item> list, String str2, String str3, boolean z, List<TagAnalyticsItem> list2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.headerText = str;
        this.items = list;
        this.titleContractedServices = str2;
        this.titleUncontractedServices = str3;
        this.hasBankAccount = z;
        this.tagAnalytics = list2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.headerText;
        List<Item> list = this.items;
        String str2 = this.titleContractedServices;
        String str3 = this.titleUncontractedServices;
        boolean z = this.hasBankAccount;
        List<TagAnalyticsItem> list2 = this.tagAnalytics;
        StringBuilder sb = new StringBuilder("NewServicesTabResponse(headerText=");
        sb.append(str);
        sb.append(", items=");
        sb.append(list);
        sb.append(", titleContractedServices=");
        sb.append(str2);
        sb.append(", titleUncontractedServices=");
        sb.append(str3);
        sb.append(", hasBankAccount=");
        sb.append(z);
        sb.append(", tagAnalytics=");
        sb.append(list2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.headerText.hashCode() * 31) + this.items.hashCode()) * 31) + this.titleContractedServices.hashCode()) * 31) + this.titleUncontractedServices.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.hasBankAccount)) * 31) + this.tagAnalytics.hashCode();
        int i4 = ColorUtils + 109;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 82 / 0;
        }
        return iHashCode;
    }

    public final String getTitleUncontractedServices() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 55;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.titleUncontractedServices;
            int i4 = 38 / 0;
        } else {
            str = this.titleUncontractedServices;
        }
        int i5 = i2 + 125;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitleContractedServices() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.titleContractedServices;
        }
        throw null;
    }

    public final List<TagAnalyticsItem> getTagAnalytics() {
        List<TagAnalyticsItem> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            list = this.tagAnalytics;
            int i4 = 26 / 0;
        } else {
            list = this.tagAnalytics;
        }
        int i5 = i3 + 19;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final List<Item> getItems() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.items;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getHeaderText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 19;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.headerText;
        int i4 = i2 + 101;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean getHasBankAccount() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.hasBankAccount;
        int i5 = i3 + 45;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewServicesTabResponse)) {
            int i5 = i3 + 45;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        NewServicesTabResponse newServicesTabResponse = (NewServicesTabResponse) other;
        if (!Intrinsics.areEqual(this.headerText, newServicesTabResponse.headerText)) {
            int i7 = ColorUtils + 65;
            IsEnabledMessage = i7 % 128;
            return i7 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.items, newServicesTabResponse.items)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.titleContractedServices, newServicesTabResponse.titleContractedServices)) {
            int i8 = ColorUtils + 99;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 43 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.titleUncontractedServices, newServicesTabResponse.titleUncontractedServices) || this.hasBankAccount != newServicesTabResponse.hasBankAccount) {
            return false;
        }
        if (Intrinsics.areEqual(this.tagAnalytics, newServicesTabResponse.tagAnalytics)) {
            return true;
        }
        int i10 = IsEnabledMessage;
        int i11 = i10 + 39;
        ColorUtils = i11 % 128;
        int i12 = i11 % 2;
        int i13 = i10 + 13;
        ColorUtils = i13 % 128;
        if (i13 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final NewServicesTabResponse copy(String headerText, List<Item> items, String titleContractedServices, String titleUncontractedServices, boolean hasBankAccount, List<TagAnalyticsItem> tagAnalytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(headerText, "");
        Intrinsics.checkNotNullParameter(items, "");
        Intrinsics.checkNotNullParameter(titleContractedServices, "");
        Intrinsics.checkNotNullParameter(titleUncontractedServices, "");
        Intrinsics.checkNotNullParameter(tagAnalytics, "");
        NewServicesTabResponse newServicesTabResponse = new NewServicesTabResponse(headerText, items, titleContractedServices, titleUncontractedServices, hasBankAccount, tagAnalytics);
        int i2 = IsEnabledMessage + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return newServicesTabResponse;
    }

    public final List<TagAnalyticsItem> component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<TagAnalyticsItem> list = this.tagAnalytics;
        int i5 = i3 + 113;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.hasBankAccount;
        int i5 = i3 + 33;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.titleUncontractedServices;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 47;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.titleContractedServices;
        int i4 = i2 + 97;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 12 / 0;
        }
        return str;
    }

    public final List<Item> component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<Item> list = this.items;
        int i4 = i2 + 115;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 14 / 0;
        }
        return list;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.headerText;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NewServicesTabResponse copy$default(NewServicesTabResponse newServicesTabResponse, String str, List list, String str2, String str3, boolean z, List list2, int i, Object obj) {
        List list3;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 87;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        String str4 = (i & 1) != 0 ? newServicesTabResponse.headerText : str;
        if ((i & 2) != 0) {
            int i6 = i4 + 69;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                List<Item> list4 = newServicesTabResponse.items;
                throw null;
            }
            list3 = newServicesTabResponse.items;
        } else {
            list3 = list;
        }
        return newServicesTabResponse.copy(str4, list3, (i & 4) != 0 ? newServicesTabResponse.titleContractedServices : str2, (i & 8) != 0 ? newServicesTabResponse.titleUncontractedServices : str3, (i & 16) != 0 ? newServicesTabResponse.hasBankAccount : z, (i & 32) != 0 ? newServicesTabResponse.tagAnalytics : list2);
    }
}
