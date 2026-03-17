package br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.params;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.params.base.BaseItemsAnalyticsParamsBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/params/ItemAnalyticsParamsWithIndexBuilder;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/params/base/BaseItemsAnalyticsParamsBuilder;", "<init>", "()V", "", "p0", "IsEnabledMessage", "(J)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/params/ItemAnalyticsParamsWithIndexBuilder;", "Landroid/os/Bundle;", "ColorUtilsCompanion", "()Landroid/os/Bundle;", "", "describeContents", "()I", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", FirebaseAnalytics.Param.INDEX, "Ljava/lang/Long;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ItemAnalyticsParamsWithIndexBuilder extends BaseItemsAnalyticsParamsBuilder {
    public static final Parcelable.Creator<ItemAnalyticsParamsWithIndexBuilder> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private Long index;

    @Override // br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.params.base.BaseItemsAnalyticsParamsBuilder
    public final /* synthetic */ Bundle ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Bundle bundleColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bundleColorUtilsCompanion;
    }

    public final ItemAnalyticsParamsWithIndexBuilder IsEnabledMessage(long p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.index = Long.valueOf(p0);
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 93;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
        return this;
    }

    public final Bundle ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 109;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Long l = this.index;
        if (l == null) {
            return null;
        }
        int i5 = i2 + 19;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        long jLongValue = l.longValue();
        Bundle bundleColorUtils = super.ColorUtils();
        if (bundleColorUtils == null) {
            return null;
        }
        int i7 = IsEnabledMessageCompanion + 123;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        bundleColorUtils.putLong(FirebaseAnalytics.Param.INDEX, jLongValue);
        int i9 = FlutterError + 119;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
        return bundleColorUtils;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ItemAnalyticsParamsWithIndexBuilder> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ItemAnalyticsParamsWithIndexBuilder[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 101;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            ItemAnalyticsParamsWithIndexBuilder[] itemAnalyticsParamsWithIndexBuilderArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = ColorUtils + 3;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return itemAnalyticsParamsWithIndexBuilderArrIsEnabledMessage;
        }

        private static ItemAnalyticsParamsWithIndexBuilder[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 55;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            ItemAnalyticsParamsWithIndexBuilder[] itemAnalyticsParamsWithIndexBuilderArr = new ItemAnalyticsParamsWithIndexBuilder[i];
            int i6 = i4 + 15;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return itemAnalyticsParamsWithIndexBuilderArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ItemAnalyticsParamsWithIndexBuilder createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 29;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            ItemAnalyticsParamsWithIndexBuilder itemAnalyticsParamsWithIndexBuilderColorUtils = ColorUtils(parcel);
            int i4 = IsEnabledMessageCompanion + 11;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return itemAnalyticsParamsWithIndexBuilderColorUtils;
        }

        private static ItemAnalyticsParamsWithIndexBuilder ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            parcel.readInt();
            ItemAnalyticsParamsWithIndexBuilder itemAnalyticsParamsWithIndexBuilder = new ItemAnalyticsParamsWithIndexBuilder();
            int i2 = IsEnabledMessageCompanion + 77;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return itemAnalyticsParamsWithIndexBuilder;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.writeInt(1);
        int i4 = FlutterError + 53;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 0 / 0;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 41;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    static {
        int i = IsEnabledMessage + 53;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
