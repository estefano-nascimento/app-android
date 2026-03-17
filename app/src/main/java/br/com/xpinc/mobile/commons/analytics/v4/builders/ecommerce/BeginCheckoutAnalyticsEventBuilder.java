package br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.base.CheckoutProductAnalyticsEventBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/BeginCheckoutAnalyticsEventBuilder;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/base/CheckoutProductAnalyticsEventBuilder;", "<init>", "()V", "Landroid/os/Bundle;", "IsEnabledMessageCompanion", "()Landroid/os/Bundle;", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BeginCheckoutAnalyticsEventBuilder extends CheckoutProductAnalyticsEventBuilder {
    public static final Parcelable.Creator<BeginCheckoutAnalyticsEventBuilder> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Override // br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.base.CheckoutProductAnalyticsEventBuilder, br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.base.ProductAnalyticsEventBuilder, br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder
    public final /* synthetic */ Bundle FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            obj.hashCode();
            throw null;
        }
        Bundle bundleIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = IsEnabledMessageCompanion + 37;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return bundleIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private Bundle IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            super.FlutterError();
            throw null;
        }
        Bundle bundleFlutterError = super.FlutterError();
        int i3 = ColorUtils + 53;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return bundleFlutterError;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BeginCheckoutAnalyticsEventBuilder> {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BeginCheckoutAnalyticsEventBuilder[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 89;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return FlutterError(i);
            }
            FlutterError(i);
            throw null;
        }

        private static BeginCheckoutAnalyticsEventBuilder[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 63;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            BeginCheckoutAnalyticsEventBuilder[] beginCheckoutAnalyticsEventBuilderArr = new BeginCheckoutAnalyticsEventBuilder[i];
            int i6 = i4 + 91;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return beginCheckoutAnalyticsEventBuilderArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BeginCheckoutAnalyticsEventBuilder createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 33;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            BeginCheckoutAnalyticsEventBuilder beginCheckoutAnalyticsEventBuilderColorUtils = ColorUtils(parcel);
            int i4 = ColorUtilsCompanion + 111;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return beginCheckoutAnalyticsEventBuilderColorUtils;
            }
            throw null;
        }

        private static BeginCheckoutAnalyticsEventBuilder ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            parcel.readInt();
            BeginCheckoutAnalyticsEventBuilder beginCheckoutAnalyticsEventBuilder = new BeginCheckoutAnalyticsEventBuilder();
            int i2 = ColorUtilsCompanion + 13;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return beginCheckoutAnalyticsEventBuilder;
            }
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.writeInt(i3 != 0 ? 0 : 1);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 77;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 81;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
