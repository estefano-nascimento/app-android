package br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.params;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.params.base.BaseItemsAnalyticsParamsBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/params/ItemAnalyticsParamsWithQuantityBuilder;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/params/base/BaseItemsAnalyticsParamsBuilder;", "<init>", "()V", "", "p0", "IsEnabledMessage", "()Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/params/ItemAnalyticsParamsWithQuantityBuilder;", "", "FlutterError", "(J)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/params/ItemAnalyticsParamsWithQuantityBuilder;", "Landroid/os/Bundle;", "ColorUtilsCompanion", "()Landroid/os/Bundle;", "", "describeContents", "()I", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", FirebaseAnalytics.Param.QUANTITY, "Ljava/lang/Long;", "quantityDouble", "Ljava/lang/Double;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ItemAnalyticsParamsWithQuantityBuilder extends BaseItemsAnalyticsParamsBuilder {
    public static final Parcelable.Creator<ItemAnalyticsParamsWithQuantityBuilder> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private Long quantity;
    private Double quantityDouble;

    @Override // br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.params.base.BaseItemsAnalyticsParamsBuilder
    public final /* synthetic */ Bundle ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Bundle bundleColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 17 / 0;
        }
        return bundleColorUtilsCompanion;
    }

    public final ItemAnalyticsParamsWithQuantityBuilder IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.quantityDouble = Double.valueOf(0.2345d);
            throw null;
        }
        this.quantityDouble = Double.valueOf(0.2345d);
        int i3 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return this;
    }

    public final ItemAnalyticsParamsWithQuantityBuilder FlutterError(long p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.quantity = Long.valueOf(p0);
        if (i3 != 0) {
            int i4 = 89 / 0;
        }
        return this;
    }

    public final Bundle ColorUtilsCompanion() {
        int i = 2 % 2;
        Long l = this.quantity;
        if (l == null) {
            return null;
        }
        int i2 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        long jLongValue = l.longValue();
        Bundle bundleColorUtils = super.ColorUtils();
        if (bundleColorUtils == null) {
            return null;
        }
        int i4 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        bundleColorUtils.putLong(FirebaseAnalytics.Param.QUANTITY, jLongValue);
        Double d = this.quantityDouble;
        if (d != null) {
            bundleColorUtils.putDouble("quantity_double", d.doubleValue());
            int i6 = IsEnabledMessage + 45;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 4 % 3;
            }
        }
        return bundleColorUtils;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ItemAnalyticsParamsWithQuantityBuilder> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ItemAnalyticsParamsWithQuantityBuilder[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 25;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            ItemAnalyticsParamsWithQuantityBuilder[] itemAnalyticsParamsWithQuantityBuilderArrColorUtils = ColorUtils(i);
            int i5 = IsEnabledMessage + 119;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return itemAnalyticsParamsWithQuantityBuilderArrColorUtils;
        }

        private static ItemAnalyticsParamsWithQuantityBuilder[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 39;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            ItemAnalyticsParamsWithQuantityBuilder[] itemAnalyticsParamsWithQuantityBuilderArr = new ItemAnalyticsParamsWithQuantityBuilder[i];
            int i6 = i3 + 37;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return itemAnalyticsParamsWithQuantityBuilderArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ItemAnalyticsParamsWithQuantityBuilder createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 59;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            ItemAnalyticsParamsWithQuantityBuilder itemAnalyticsParamsWithQuantityBuilderColorUtilsCompanion = ColorUtilsCompanion(parcel);
            if (i3 == 0) {
                int i4 = 18 / 0;
            }
            int i5 = IsEnabledMessage + 93;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 61 / 0;
            }
            return itemAnalyticsParamsWithQuantityBuilderColorUtilsCompanion;
        }

        private static ItemAnalyticsParamsWithQuantityBuilder ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            parcel.readInt();
            ItemAnalyticsParamsWithQuantityBuilder itemAnalyticsParamsWithQuantityBuilder = new ItemAnalyticsParamsWithQuantityBuilder();
            int i2 = ColorUtils + 79;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 99 / 0;
            }
            return itemAnalyticsParamsWithQuantityBuilder;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.writeInt(i3 != 0 ? 0 : 1);
        int i4 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 33;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    static {
        int i = ColorUtilsCompanion + 39;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 23 / 0;
        }
    }
}
