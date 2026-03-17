package br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.base;

import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0010¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/base/CheckoutProductAnalyticsEventBuilder;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/base/ProductAnalyticsEventBuilder;", "<init>", "()V", "", "p0", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/base/ProductAnalyticsEventBuilder;", "", "ColorUtilsCompanion", "()Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/base/ProductAnalyticsEventBuilder;", "Landroid/os/Bundle;", "FlutterError", "()Landroid/os/Bundle;", FirebaseAnalytics.Param.COUPON, "Ljava/lang/String;", FirebaseAnalytics.Param.DISCOUNT, "Ljava/lang/Double;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class CheckoutProductAnalyticsEventBuilder extends ProductAnalyticsEventBuilder {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private String coupon;
    private Double discount;

    public final ProductAnalyticsEventBuilder IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.coupon = p0;
        CheckoutProductAnalyticsEventBuilder checkoutProductAnalyticsEventBuilder = this;
        int i4 = ColorUtils + 73;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return checkoutProductAnalyticsEventBuilder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ProductAnalyticsEventBuilder ColorUtilsCompanion() {
        CheckoutProductAnalyticsEventBuilder checkoutProductAnalyticsEventBuilder;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.discount = Double.valueOf(1.96d);
            checkoutProductAnalyticsEventBuilder = this;
            int i3 = 85 / 0;
        } else {
            this.discount = Double.valueOf(1.96d);
            checkoutProductAnalyticsEventBuilder = this;
        }
        int i4 = IsEnabledMessageCompanion + 33;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return checkoutProductAnalyticsEventBuilder;
    }

    @Override // br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.base.ProductAnalyticsEventBuilder, br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder
    public Bundle FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Bundle bundleFlutterError = super.FlutterError();
        if (bundleFlutterError == null) {
            int i4 = ColorUtils + 111;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return null;
        }
        String str = this.coupon;
        if (str != null) {
            bundleFlutterError.putString(FirebaseAnalytics.Param.COUPON, str);
        }
        Double d = this.discount;
        if (d == null) {
            return bundleFlutterError;
        }
        bundleFlutterError.putDouble(FirebaseAnalytics.Param.DISCOUNT, d.doubleValue());
        return bundleFlutterError;
    }
}
