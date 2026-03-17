package br.com.xp.productoperations.success.domain.model;

import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0010J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0010J`\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010\u0015R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b-\u0010\u0010R\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b.\u0010\u0010"}, d2 = {"Lbr/com/xp/productoperations/success/domain/model/AnalyticsPurchaseItemEvent;", "", "", "id", "name", "category", "variant", "", FirebaseAnalytics.Param.PRICE, "", FirebaseAnalytics.Param.QUANTITY, "brand", FirebaseAnalytics.Param.CURRENCY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DJLjava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()D", "component6", "()J", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DJLjava/lang/String;Ljava/lang/String;)Lbr/com/xp/productoperations/success/domain/model/AnalyticsPurchaseItemEvent;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getName", "getCategory", "getVariant", "D", "getPrice", "J", "getQuantity", "getBrand", "getCurrency"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AnalyticsPurchaseItemEvent {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String brand;
    private final String category;
    private final String currency;
    private final String id;
    private final String name;
    private final double price;
    private final long quantity;
    private final String variant;

    public AnalyticsPurchaseItemEvent(String str, String str2, String str3, String str4, double d, long j, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        this.id = str;
        this.name = str2;
        this.category = str3;
        this.variant = str4;
        this.price = d;
        this.quantity = j;
        this.brand = str5;
        this.currency = str6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AnalyticsPurchaseItemEvent(String str, String str2, String str3, String str4, double d, long j, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        String str8;
        if ((i & 64) != 0) {
            int i2 = IsEnabledMessageCompanion + 39;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 53 / 0;
            }
            int i4 = 2 % 2;
            str7 = "";
        } else {
            str7 = str5;
        }
        if ((i & 128) != 0) {
            int i5 = IsEnabledMessageCompanion + 49;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str8 = "BRL";
        } else {
            str8 = str6;
        }
        this(str, str2, str3, str4, d, j, str7, str8);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.name;
        String str3 = this.category;
        String str4 = this.variant;
        double d = this.price;
        long j = this.quantity;
        String str5 = this.brand;
        String str6 = this.currency;
        StringBuilder sb = new StringBuilder("AnalyticsPurchaseItemEvent(id=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(", category=");
        sb.append(str3);
        sb.append(", variant=");
        sb.append(str4);
        sb.append(", price=");
        sb.append(d);
        sb.append(", quantity=");
        sb.append(j);
        sb.append(", brand=");
        sb.append(str5);
        sb.append(", currency=");
        sb.append(str6);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.category.hashCode()) * 31) + this.variant.hashCode()) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.price)) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.quantity)) * 31) + this.brand.hashCode()) * 31) + this.currency.hashCode();
        int i4 = FlutterError + 81;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getVariant() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.variant;
        int i5 = i3 + 119;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long getQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.quantity;
        }
        throw null;
    }

    public final double getPrice() {
        double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 69;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            d = this.price;
            int i4 = 50 / 0;
        } else {
            d = this.price;
        }
        int i5 = i2 + 63;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.name;
        int i4 = i2 + 15;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.id;
        }
        throw null;
    }

    public final String getCurrency() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.currency;
        }
        throw null;
    }

    public final String getCategory() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 33;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.category;
        int i4 = i2 + 23;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 41 / 0;
        }
        return str;
    }

    public final String getBrand() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.brand;
        int i5 = i3 + 119;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 89;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof AnalyticsPurchaseItemEvent)) {
            return false;
        }
        AnalyticsPurchaseItemEvent analyticsPurchaseItemEvent = (AnalyticsPurchaseItemEvent) other;
        if (!Intrinsics.areEqual(this.id, analyticsPurchaseItemEvent.id) || !Intrinsics.areEqual(this.name, analyticsPurchaseItemEvent.name)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.category, analyticsPurchaseItemEvent.category)) {
            int i7 = IsEnabledMessageCompanion + 97;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.variant, analyticsPurchaseItemEvent.variant) || Double.compare(this.price, analyticsPurchaseItemEvent.price) != 0 || this.quantity != analyticsPurchaseItemEvent.quantity) {
            return false;
        }
        if (Intrinsics.areEqual(this.brand, analyticsPurchaseItemEvent.brand)) {
            return !(Intrinsics.areEqual(this.currency, analyticsPurchaseItemEvent.currency) ^ true);
        }
        int i9 = IsEnabledMessageCompanion + 17;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final AnalyticsPurchaseItemEvent copy(String id, String name, String category, String variant, double price, long quantity, String brand, String currency) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(category, "");
        Intrinsics.checkNotNullParameter(variant, "");
        Intrinsics.checkNotNullParameter(brand, "");
        Intrinsics.checkNotNullParameter(currency, "");
        AnalyticsPurchaseItemEvent analyticsPurchaseItemEvent = new AnalyticsPurchaseItemEvent(id, name, category, variant, price, quantity, brand, currency);
        int i2 = FlutterError + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return analyticsPurchaseItemEvent;
        }
        throw null;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.currency;
        if (i3 == 0) {
            int i4 = 15 / 0;
        }
        return str;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.brand;
        int i5 = i2 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final long component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 13;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        long j = this.quantity;
        int i5 = i2 + 63;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 57 / 0;
        }
        return j;
    }

    public final double component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.price;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 47;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.variant;
        int i4 = i2 + 87;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 26 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.category;
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 55;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 69;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 78 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 125;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AnalyticsPurchaseItemEvent copy$default(AnalyticsPurchaseItemEvent analyticsPurchaseItemEvent, String str, String str2, String str3, String str4, double d, long j, String str5, String str6, int i, Object obj) {
        String str7;
        String str8;
        double d2;
        long j2;
        String str9;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 17;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        String str10 = (i & 1) != 0 ? analyticsPurchaseItemEvent.id : str;
        String str11 = (i & 2) != 0 ? analyticsPurchaseItemEvent.name : str2;
        if ((i & 4) != 0) {
            int i6 = i4 + 49;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str7 = analyticsPurchaseItemEvent.category;
        } else {
            str7 = str3;
        }
        if ((i & 8) != 0) {
            int i8 = i4 + 15;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                str8 = analyticsPurchaseItemEvent.variant;
                int i9 = 65 / 0;
            } else {
                str8 = analyticsPurchaseItemEvent.variant;
            }
        } else {
            str8 = str4;
        }
        if ((i & 16) != 0) {
            int i10 = IsEnabledMessageCompanion + 25;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            d2 = analyticsPurchaseItemEvent.price;
        } else {
            d2 = d;
        }
        if ((i & 32) != 0) {
            int i12 = FlutterError + 37;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            j2 = analyticsPurchaseItemEvent.quantity;
        } else {
            j2 = j;
        }
        String str12 = (i & 64) != 0 ? analyticsPurchaseItemEvent.brand : str5;
        if ((i & 128) != 0) {
            int i14 = IsEnabledMessageCompanion + 59;
            FlutterError = i14 % 128;
            int i15 = i14 % 2;
            str9 = analyticsPurchaseItemEvent.currency;
        } else {
            str9 = str6;
        }
        AnalyticsPurchaseItemEvent analyticsPurchaseItemEventCopy = analyticsPurchaseItemEvent.copy(str10, str11, str7, str8, d2, j2, str12, str9);
        int i16 = IsEnabledMessageCompanion + 79;
        FlutterError = i16 % 128;
        if (i16 % 2 == 0) {
            int i17 = 34 / 0;
        }
        return analyticsPurchaseItemEventCopy;
    }
}
