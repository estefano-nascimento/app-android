package br.com.xp.dynamic.data.model;

import br.com.xp.base.Actions;
import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b\u0012\u0014\b\u0001\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\b0\b\u0012\u0010\b\u0001\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u001c\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\b0\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0018\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJz\u0010\u001d\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00022\u000e\b\u0003\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0014\b\u0003\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\b0\b2\u0010\b\u0003\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b2\b\b\u0003\u0010\u000e\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\"\u0010\u0014J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b)\u0010\u0012R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010\u0018R&\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\b0\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b,\u0010\u0018R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010*\u001a\u0004\b-\u0010\u0018R\"\u0010\u000e\u001a\u00020\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010.\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u00101"}, d2 = {"Lbr/com/xp/dynamic/data/model/ProductDetailItemVO;", "", "", "id", "", "productType", "title", "nickname", "", "mainValue", PaymentManager.EXTRA_KEY_ADDITIONAL_DATA, "Lbr/com/xp/base/Actions;", "actions", "", "openned", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "()Ljava/util/List;", "component6", "component7", "component8", "()Z", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)Lbr/com/xp/dynamic/data/model/ProductDetailItemVO;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getId", "I", "getProductType", "getTitle", "getNickname", "Ljava/util/List;", "getMainValue", "getAdditionalData", "getActions", "Z", "getOpenned", "setOpenned", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ProductDetailItemVO {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final List<Actions> actions;
    private final List<List<String>> additionalData;
    private final String id;
    private final List<String> mainValue;
    private final String nickname;
    private boolean openned;
    private final int productType;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public ProductDetailItemVO(@JsonProperty("id") String str, @JsonProperty("productType") int i, @JsonProperty("title") String str2, @JsonProperty("nickname") String str3, @JsonProperty("mainValue") List<String> list, @JsonProperty(PaymentManager.EXTRA_KEY_ADDITIONAL_DATA) List<? extends List<String>> list2, @JsonProperty("actions") List<Actions> list3, @JsonProperty("openned") boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.id = str;
        this.productType = i;
        this.title = str2;
        this.nickname = str3;
        this.mainValue = list;
        this.additionalData = list2;
        this.actions = list3;
        this.openned = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        int i2 = this.productType;
        String str2 = this.title;
        String str3 = this.nickname;
        List<String> list = this.mainValue;
        List<List<String>> list2 = this.additionalData;
        List<Actions> list3 = this.actions;
        boolean z = this.openned;
        StringBuilder sb = new StringBuilder("ProductDetailItemVO(id=");
        sb.append(str);
        sb.append(", productType=");
        sb.append(i2);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", nickname=");
        sb.append(str3);
        sb.append(", mainValue=");
        sb.append(list);
        sb.append(", additionalData=");
        sb.append(list2);
        sb.append(", actions=");
        sb.append(list3);
        sb.append(", openned=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final void setOpenned(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 97;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.openned = z;
        int i5 = i2 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.id.hashCode();
        int i4 = this.productType;
        int iHashCode3 = this.title.hashCode();
        int iHashCode4 = this.nickname.hashCode();
        int iHashCode5 = this.mainValue.hashCode();
        int iHashCode6 = this.additionalData.hashCode();
        List<Actions> list = this.actions;
        if (list == null) {
            int i5 = IsEnabledMessage + 89;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = list.hashCode();
        }
        int iM = (((((((((((((iHashCode2 * 31) + i4) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.openned);
        int i7 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return iM;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getProductType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.productType;
        int i5 = i3 + 7;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final boolean getOpenned() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 29;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.openned;
            int i4 = 58 / 0;
        } else {
            z = this.openned;
        }
        int i5 = i2 + 31;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final String getNickname() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.nickname;
        if (i3 != 0) {
            int i4 = 34 / 0;
        }
        return str;
    }

    public final List<String> getMainValue() {
        List<String> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            list = this.mainValue;
            int i4 = 15 / 0;
        } else {
            list = this.mainValue;
        }
        int i5 = i2 + 73;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.id;
        int i4 = i3 + 79;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final List<List<String>> getAdditionalData() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.additionalData;
        }
        throw null;
    }

    public final List<Actions> getActions() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<Actions> list = this.actions;
        int i5 = i3 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 16 / 0;
        }
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 123;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof ProductDetailItemVO)) {
            return false;
        }
        ProductDetailItemVO productDetailItemVO = (ProductDetailItemVO) other;
        if (!Intrinsics.areEqual(this.id, productDetailItemVO.id) || this.productType != productDetailItemVO.productType || !Intrinsics.areEqual(this.title, productDetailItemVO.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.nickname, productDetailItemVO.nickname)) {
            int i7 = IsEnabledMessageCompanion;
            int i8 = i7 + 9;
            IsEnabledMessage = i8 % 128;
            boolean z = i8 % 2 != 0;
            int i9 = i7 + 113;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            return z;
        }
        if (!Intrinsics.areEqual(this.mainValue, productDetailItemVO.mainValue) || !Intrinsics.areEqual(this.additionalData, productDetailItemVO.additionalData)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.actions, productDetailItemVO.actions)) {
            int i11 = IsEnabledMessage + 1;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (this.openned == productDetailItemVO.openned) {
            return true;
        }
        int i13 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i13 % 128;
        int i14 = i13 % 2;
        return false;
    }

    public final ProductDetailItemVO copy(@JsonProperty("id") String id, @JsonProperty("productType") int productType, @JsonProperty("title") String title, @JsonProperty("nickname") String nickname, @JsonProperty("mainValue") List<String> mainValue, @JsonProperty(PaymentManager.EXTRA_KEY_ADDITIONAL_DATA) List<? extends List<String>> additionalData, @JsonProperty("actions") List<Actions> actions, @JsonProperty("openned") boolean openned) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(nickname, "");
        Intrinsics.checkNotNullParameter(mainValue, "");
        Intrinsics.checkNotNullParameter(additionalData, "");
        ProductDetailItemVO productDetailItemVO = new ProductDetailItemVO(id, productType, title, nickname, mainValue, additionalData, actions, openned);
        int i2 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return productDetailItemVO;
    }

    public final boolean component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        boolean z = this.openned;
        int i4 = i2 + 21;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 55 / 0;
        }
        return z;
    }

    public final List<Actions> component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<Actions> list = this.actions;
        int i4 = i3 + 49;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 87 / 0;
        }
        return list;
    }

    public final List<List<String>> component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 113;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<List<String>> list = this.additionalData;
        int i5 = i2 + 89;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<String> component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 33;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.mainValue;
        int i5 = i2 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 38 / 0;
        }
        return list;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.nickname;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.productType;
        int i6 = i3 + 29;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.id;
        int i4 = i2 + 113;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductDetailItemVO copy$default(ProductDetailItemVO productDetailItemVO, String str, int i, String str2, String str3, List list, List list2, List list3, boolean z, int i2, Object obj) {
        String str4;
        List list4;
        List list5;
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i4 = IsEnabledMessageCompanion + 21;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                String str5 = productDetailItemVO.id;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str4 = productDetailItemVO.id;
        } else {
            str4 = str;
        }
        int i5 = (i2 & 2) != 0 ? productDetailItemVO.productType : i;
        String str6 = (i2 & 4) != 0 ? productDetailItemVO.title : str2;
        String str7 = (i2 & 8) != 0 ? productDetailItemVO.nickname : str3;
        if ((i2 & 16) != 0) {
            int i6 = IsEnabledMessage + 29;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            list4 = productDetailItemVO.mainValue;
        } else {
            list4 = list;
        }
        if ((i2 & 32) != 0) {
            int i8 = IsEnabledMessageCompanion + 83;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            list5 = productDetailItemVO.additionalData;
        } else {
            list5 = list2;
        }
        return productDetailItemVO.copy(str4, i5, str6, str7, list4, list5, (i2 & 64) != 0 ? productDetailItemVO.actions : list3, (i2 & 128) != 0 ? productDetailItemVO.openned : z);
    }
}
