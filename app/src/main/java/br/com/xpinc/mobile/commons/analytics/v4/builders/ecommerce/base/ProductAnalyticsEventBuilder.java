package br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.base;

import android.os.Bundle;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.params.ItemAnalyticsParamsWithQuantityBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\f\u001a\u0004\u0018\u00010\u0011H\u0010¢\u0006\u0004\b\f\u0010\u0012R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/base/ProductAnalyticsEventBuilder;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/base/AnalyticsEventBuilder;", "<init>", "()V", "", "p0", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/base/ProductAnalyticsEventBuilder;", "", "IsEnabledMessageCompanion", "(D)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/base/ProductAnalyticsEventBuilder;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/params/ItemAnalyticsParamsWithQuantityBuilder;", "FlutterError", "(Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/params/ItemAnalyticsParamsWithQuantityBuilder;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/base/ProductAnalyticsEventBuilder;", "", "ColorUtils", "(Ljava/util/List;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/base/ProductAnalyticsEventBuilder;", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", FirebaseAnalytics.Param.CURRENCY, "Ljava/lang/String;", "value", "Ljava/lang/Double;", "products", "Ljava/util/List;", "Currency"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ProductAnalyticsEventBuilder extends AnalyticsEventBuilder {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private String currency;
    private List<ItemAnalyticsParamsWithQuantityBuilder> products;
    private Double value;

    public final ProductAnalyticsEventBuilder IsEnabledMessageCompanion(double p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.value = Double.valueOf(p0);
        int i4 = ColorUtils + 3;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return this;
        }
        throw null;
    }

    public final ProductAnalyticsEventBuilder FlutterError(ItemAnalyticsParamsWithQuantityBuilder p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.products = CollectionsKt.listOf(p0);
            return this;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.products = CollectionsKt.listOf(p0);
        throw null;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/base/ProductAnalyticsEventBuilder$Currency;", "", "", "p0", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "FlutterError", "Ljava/lang/String;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Currency {
        private static final /* synthetic */ EnumEntries ColorUtils;
        private static int ColorUtilsCompanion = 0;
        public static final Currency IsEnabledMessage = new Currency("BRL", "BRL");
        private static final /* synthetic */ Currency[] IsEnabledMessageCompanion;
        private static int Messages_gKt = 1;
        private static int ToggleMessageCompanion = 1;
        private static int WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        private Currency(String str, String str2) {
            this.IsEnabledMessage = str2;
        }

        static {
            Currency[] currencyArrIsEnabledMessage = IsEnabledMessage();
            IsEnabledMessageCompanion = currencyArrIsEnabledMessage;
            ColorUtils = EnumEntriesKt.enumEntries(currencyArrIsEnabledMessage);
            int i = WakelockPlusApiCompanion + 55;
            Messages_gKt = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }

        public static Currency valueOf(String str) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 103;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Currency currency = (Currency) Enum.valueOf(Currency.class, str);
            int i3 = ColorUtilsCompanion + 95;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return currency;
        }

        public static Currency[] values() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 111;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return (Currency[]) IsEnabledMessageCompanion.clone();
            }
            int i3 = 70 / 0;
            return (Currency[]) IsEnabledMessageCompanion.clone();
        }

        private static final /* synthetic */ Currency[] IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 115;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Currency[] currencyArr = {IsEnabledMessage};
            int i5 = i2 + 111;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return currencyArr;
        }
    }

    @Override // br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder
    public Bundle FlutterError() {
        ArrayList arrayList;
        int i = 2 % 2;
        String str = this.currency;
        Double d = this.value;
        List<ItemAnalyticsParamsWithQuantityBuilder> list = this.products;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int i2 = ColorUtilsCompanion + 119;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Bundle bundleColorUtilsCompanion = ((ItemAnalyticsParamsWithQuantityBuilder) it.next()).ColorUtilsCompanion();
                if (bundleColorUtilsCompanion != null) {
                    arrayList2.add(bundleColorUtilsCompanion);
                }
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        if (str == null) {
            return null;
        }
        int i4 = ColorUtilsCompanion + 25;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if (d == null || arrayList == null) {
            return null;
        }
        double dDoubleValue = d.doubleValue();
        if (arrayList.isEmpty()) {
            int i6 = ColorUtilsCompanion + 23;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                return null;
            }
            int i7 = 40 / 0;
            return null;
        }
        Bundle bundleFlutterError = super.FlutterError();
        if (bundleFlutterError == null) {
            return null;
        }
        bundleFlutterError.putString(FirebaseAnalytics.Param.CURRENCY, str);
        bundleFlutterError.putDouble("value", dDoubleValue);
        bundleFlutterError.putParcelableArrayList(FirebaseAnalytics.Param.ITEMS, new ArrayList<>(arrayList));
        return bundleFlutterError;
    }

    public final ProductAnalyticsEventBuilder ColorUtils(List<ItemAnalyticsParamsWithQuantityBuilder> p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.products = p0;
        int i4 = ColorUtilsCompanion + 71;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return this;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ProductAnalyticsEventBuilder ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.currency = p0;
        int i4 = ColorUtilsCompanion + 39;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return this;
        }
        throw null;
    }
}
