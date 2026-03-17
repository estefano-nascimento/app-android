package br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.params;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.params.base.BaseItemsAnalyticsParamsBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/params/ItemAnalyticsParamsBuilder;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/params/base/BaseItemsAnalyticsParamsBuilder;", "<init>", "()V", "Landroid/os/Bundle;", "FlutterError", "()Landroid/os/Bundle;", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ItemAnalyticsParamsBuilder extends BaseItemsAnalyticsParamsBuilder {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<ItemAnalyticsParamsBuilder> CREATOR = new Creator();

    @Override // br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.params.base.BaseItemsAnalyticsParamsBuilder
    public final /* synthetic */ Bundle ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Bundle bundleFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 50 / 0;
        }
        return bundleFlutterError;
    }

    public final Bundle FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Bundle bundleColorUtils = super.ColorUtils();
        int i4 = FlutterError + 63;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return bundleColorUtils;
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/params/ItemAnalyticsParamsBuilder$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ItemAnalyticsParamsBuilder> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ItemAnalyticsParamsBuilder[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 97;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            ItemAnalyticsParamsBuilder[] itemAnalyticsParamsBuilderArrColorUtils = ColorUtils(i);
            if (i4 == 0) {
                int i5 = 69 / 0;
            }
            return itemAnalyticsParamsBuilderArrColorUtils;
        }

        private static ItemAnalyticsParamsBuilder[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 91;
            ColorUtilsCompanion = i4 % 128;
            ItemAnalyticsParamsBuilder[] itemAnalyticsParamsBuilderArr = new ItemAnalyticsParamsBuilder[i];
            if (i4 % 2 == 0) {
                throw null;
            }
            int i5 = i3 + 115;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return itemAnalyticsParamsBuilderArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ItemAnalyticsParamsBuilder createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 5;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return ColorUtils(parcel);
            }
            ColorUtils(parcel);
            throw null;
        }

        private static ItemAnalyticsParamsBuilder ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            parcel.readInt();
            ItemAnalyticsParamsBuilder itemAnalyticsParamsBuilder = new ItemAnalyticsParamsBuilder();
            int i2 = FlutterError + 95;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return itemAnalyticsParamsBuilder;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.writeInt(i3 != 0 ? 0 : 1);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    static {
        int i = IsEnabledMessage + 67;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
