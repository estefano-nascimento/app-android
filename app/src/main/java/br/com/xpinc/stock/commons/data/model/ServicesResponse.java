package br.com.xpinc.stock.commons.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0015\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012JX\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0010R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b%\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b&\u0010\u0010R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010\u0016R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b)\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/commons/data/model/ServicesResponse;", "", "", "headerText", "", "Lbr/com/xpinc/stock/commons/data/model/ItemService;", FirebaseAnalytics.Param.ITEMS, "titleContractedServices", "titleUncontractedServices", "", "hasBankAccount", "Lbr/com/xpinc/stock/commons/data/model/ServicesTagAnalyticsItem;", "tagAnalytics", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "component4", "component5", "()Z", "component6", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)Lbr/com/xpinc/stock/commons/data/model/ServicesResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getHeaderText", "Ljava/util/List;", "getItems", "getTitleContractedServices", "getTitleUncontractedServices", "Z", "getHasBankAccount", "getTagAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ServicesResponse {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final boolean hasBankAccount;
    private final String headerText;
    private final List<ItemService> items;
    private final List<ServicesTagAnalyticsItem> tagAnalytics;
    private final String titleContractedServices;
    private final String titleUncontractedServices;

    public ServicesResponse(String str, List<ItemService> list, String str2, String str3, boolean z, List<ServicesTagAnalyticsItem> list2) {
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
        List<ItemService> list = this.items;
        String str2 = this.titleContractedServices;
        String str3 = this.titleUncontractedServices;
        boolean z = this.hasBankAccount;
        List<ServicesTagAnalyticsItem> list2 = this.tagAnalytics;
        StringBuilder sb = new StringBuilder("ServicesResponse(headerText=");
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
        int i2 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.headerText.hashCode() * 31) + this.items.hashCode()) * 31) + this.titleContractedServices.hashCode()) * 31) + this.titleUncontractedServices.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.hasBankAccount)) * 31) + this.tagAnalytics.hashCode();
        int i4 = IsEnabledMessage + 121;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitleUncontractedServices() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.titleUncontractedServices;
        int i4 = i2 + 119;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 64 / 0;
        }
        return str;
    }

    public final String getTitleContractedServices() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 71;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.titleContractedServices;
        int i5 = i2 + 103;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<ServicesTagAnalyticsItem> getTagAnalytics() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        List<ServicesTagAnalyticsItem> list = this.tagAnalytics;
        int i4 = i3 + 123;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final List<ItemService> getItems() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 81;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<ItemService> list = this.items;
        int i5 = i2 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getHeaderText() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 115;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.headerText;
            int i4 = 72 / 0;
        } else {
            str = this.headerText;
        }
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean getHasBankAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.hasBankAccount;
        int i5 = i3 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServicesResponse)) {
            return false;
        }
        ServicesResponse servicesResponse = (ServicesResponse) other;
        if (!Intrinsics.areEqual(this.headerText, servicesResponse.headerText) || !Intrinsics.areEqual(this.items, servicesResponse.items) || (!Intrinsics.areEqual(this.titleContractedServices, servicesResponse.titleContractedServices)) || !Intrinsics.areEqual(this.titleUncontractedServices, servicesResponse.titleUncontractedServices) || this.hasBankAccount != servicesResponse.hasBankAccount) {
            return false;
        }
        Object obj = null;
        if (Intrinsics.areEqual(this.tagAnalytics, servicesResponse.tagAnalytics)) {
            int i2 = IsEnabledMessage + 69;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return true;
            }
            obj.hashCode();
            throw null;
        }
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 49;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 51;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return false;
        }
        obj.hashCode();
        throw null;
    }

    public final ServicesResponse copy(String headerText, List<ItemService> items, String titleContractedServices, String titleUncontractedServices, boolean hasBankAccount, List<ServicesTagAnalyticsItem> tagAnalytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(headerText, "");
        Intrinsics.checkNotNullParameter(items, "");
        Intrinsics.checkNotNullParameter(titleContractedServices, "");
        Intrinsics.checkNotNullParameter(titleUncontractedServices, "");
        Intrinsics.checkNotNullParameter(tagAnalytics, "");
        ServicesResponse servicesResponse = new ServicesResponse(headerText, items, titleContractedServices, titleUncontractedServices, hasBankAccount, tagAnalytics);
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 59 / 0;
        }
        return servicesResponse;
    }

    public final List<ServicesTagAnalyticsItem> component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.tagAnalytics;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.hasBankAccount;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.titleUncontractedServices;
        int i5 = i3 + 27;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 83 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.titleContractedServices;
        }
        throw null;
    }

    public final List<ItemService> component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 11;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<ItemService> list = this.items;
        int i5 = i2 + 25;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.headerText;
        int i4 = i3 + 3;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ServicesResponse copy$default(ServicesResponse servicesResponse, String str, List list, String str2, String str3, boolean z, List list2, int i, Object obj) {
        String str4;
        String str5;
        String str6;
        boolean z2;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str4 = servicesResponse.headerText;
            int i3 = IsEnabledMessage + 81;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            str4 = str;
        }
        List list3 = (i & 2) != 0 ? servicesResponse.items : list;
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessage + 29;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            str5 = servicesResponse.titleContractedServices;
        } else {
            str5 = str2;
        }
        if ((i & 8) != 0) {
            int i7 = IsEnabledMessage + 83;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            str6 = servicesResponse.titleUncontractedServices;
        } else {
            str6 = str3;
        }
        if ((i & 16) != 0) {
            int i9 = IsEnabledMessage + 61;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            z2 = servicesResponse.hasBankAccount;
        } else {
            z2 = z;
        }
        return servicesResponse.copy(str4, list3, str5, str6, z2, (i & 32) != 0 ? servicesResponse.tagAnalytics : list2);
    }
}
