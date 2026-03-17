package br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.base.ProductAnalyticsEventBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/ProductCartAnalyticsEventBuilder;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/base/ProductAnalyticsEventBuilder;", "<init>", "()V", "Landroid/os/Bundle;", "IsEnabledMessage", "()Landroid/os/Bundle;", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "promotionId", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProductCartAnalyticsEventBuilder extends ProductAnalyticsEventBuilder {
    public static final Parcelable.Creator<ProductCartAnalyticsEventBuilder> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private String promotionId;

    @Override // br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.base.ProductAnalyticsEventBuilder, br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder
    public final /* synthetic */ Bundle FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Bundle bundleIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return bundleIsEnabledMessage;
        }
        throw null;
    }

    private Bundle IsEnabledMessage() {
        Bundle bundleFlutterError;
        int i = 2 % 2;
        String str = this.promotionId;
        if (str == null || (bundleFlutterError = super.FlutterError()) == null) {
            return null;
        }
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        bundleFlutterError.putString(FirebaseAnalytics.Param.PROMOTION_ID, str);
        int i4 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bundleFlutterError;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ProductCartAnalyticsEventBuilder> {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ProductCartAnalyticsEventBuilder[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 119;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                IsEnabledMessage(i);
                throw null;
            }
            ProductCartAnalyticsEventBuilder[] productCartAnalyticsEventBuilderArrIsEnabledMessage = IsEnabledMessage(i);
            int i4 = FlutterError + 39;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return productCartAnalyticsEventBuilderArrIsEnabledMessage;
        }

        private static ProductCartAnalyticsEventBuilder[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 63;
            int i4 = i3 % 128;
            FlutterError = i4;
            ProductCartAnalyticsEventBuilder[] productCartAnalyticsEventBuilderArr = new ProductCartAnalyticsEventBuilder[i];
            if (i3 % 2 != 0) {
                int i5 = 32 / 0;
            }
            int i6 = i4 + 47;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return productCartAnalyticsEventBuilderArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ProductCartAnalyticsEventBuilder createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 25;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            ProductCartAnalyticsEventBuilder productCartAnalyticsEventBuilderIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            int i4 = IsEnabledMessageCompanion + 113;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return productCartAnalyticsEventBuilderIsEnabledMessageCompanion;
            }
            throw null;
        }

        private static ProductCartAnalyticsEventBuilder IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            parcel.readInt();
            ProductCartAnalyticsEventBuilder productCartAnalyticsEventBuilder = new ProductCartAnalyticsEventBuilder();
            int i2 = IsEnabledMessageCompanion + 9;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return productCartAnalyticsEventBuilder;
            }
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.writeInt(1);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessageCompanion = i2 % 128;
        return i2 % 2 != 0 ? 1 : 0;
    }

    static {
        int i = ColorUtils + 77;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
