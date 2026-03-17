package br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.params.base;

import android.os.Bundle;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.extensions.BundleExtensionsKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\f¢\u0006\u0004\b\u0006\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u0007J\u001d\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u0010J\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0011H\u0010¢\u0006\u0004\b\u000b\u0010\u0012R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0014R \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/params/base/BaseItemsAnalyticsParamsBuilder;", "Landroid/os/Parcelable;", "<init>", "()V", "", "p0", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/params/base/BaseItemsAnalyticsParamsBuilder;", "IsEnabledMessageCompanion", "IsEnabledMessage", "Messages_gKt", "ColorUtils", "", "(D)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/params/base/BaseItemsAnalyticsParamsBuilder;", "FlutterError", "p1", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/params/base/BaseItemsAnalyticsParamsBuilder;", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "itemId", "Ljava/lang/String;", "itemName", "itemCategory", "itemVariant", "itemBrand", "itemPrice", "Ljava/lang/Double;", "itemIndex", "", "", "customParams", "Ljava/util/Map;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseItemsAnalyticsParamsBuilder implements Parcelable {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Map<String, Object> customParams = new HashMap();
    private String itemBrand;
    private String itemCategory;
    private String itemId;
    private String itemIndex;
    private String itemName;
    private Double itemPrice;
    private String itemVariant;

    public final BaseItemsAnalyticsParamsBuilder ColorUtilsCompanion(double p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.itemPrice = Double.valueOf(p0);
        int i4 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    public final BaseItemsAnalyticsParamsBuilder FlutterError(String p0, String p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            this.customParams.put(p0, p1);
            int i3 = 93 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            this.customParams.put(p0, p1);
        }
        return this;
    }

    public Bundle ColorUtils() {
        int i = 2 % 2;
        String str = this.itemId;
        String str2 = this.itemName;
        String str3 = this.itemCategory;
        String str4 = this.itemBrand;
        Double d = this.itemPrice;
        Map<String, Object> map = null;
        if (str == null || str2 == null || str3 == null) {
            return null;
        }
        int i2 = IsEnabledMessage + 103;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (str4 == null) {
            return null;
        }
        int i4 = i3 + 41;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        if (d == null) {
            return null;
        }
        double dDoubleValue = d.doubleValue();
        Bundle bundle = new Bundle();
        String str5 = this.itemIndex;
        if (str5 != null) {
            bundle.putString(FirebaseAnalytics.Param.INDEX, str5);
        }
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str);
        bundle.putString(FirebaseAnalytics.Param.ITEM_NAME, str2);
        bundle.putString(FirebaseAnalytics.Param.ITEM_CATEGORY, str3);
        String str6 = this.itemVariant;
        if (str6 != null) {
            bundle.putString(FirebaseAnalytics.Param.ITEM_VARIANT, str6);
            int i5 = ColorUtilsCompanion + 21;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        bundle.putString(FirebaseAnalytics.Param.ITEM_BRAND, str4);
        bundle.putDouble(FirebaseAnalytics.Param.PRICE, dDoubleValue);
        Map<String, Object> map2 = this.customParams;
        if (!map2.isEmpty()) {
            int i7 = IsEnabledMessage + 99;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 55 / 0;
            }
            map = map2;
        }
        if (map != null) {
            BundleExtensionsKt.IsEnabledMessage(bundle, map);
            int i9 = ColorUtilsCompanion + 109;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
        }
        return bundle;
    }

    public final BaseItemsAnalyticsParamsBuilder Messages_gKt(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.itemVariant = p0;
        int i4 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return this;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final BaseItemsAnalyticsParamsBuilder IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.itemName = p0;
        if (i3 != 0) {
            int i4 = 74 / 0;
        }
        int i5 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 63 / 0;
        }
        return this;
    }

    public final BaseItemsAnalyticsParamsBuilder FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.itemIndex = p0;
        int i5 = i3 + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return this;
    }

    public final BaseItemsAnalyticsParamsBuilder ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.itemId = p0;
        if (i3 == 0) {
            return this;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final BaseItemsAnalyticsParamsBuilder IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.itemCategory = p0;
        int i4 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    public final BaseItemsAnalyticsParamsBuilder ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.itemBrand = p0;
        if (i3 != 0) {
            int i4 = 71 / 0;
        }
        int i5 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return this;
    }
}
