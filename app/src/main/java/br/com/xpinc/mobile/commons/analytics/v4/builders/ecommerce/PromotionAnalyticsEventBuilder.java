package br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.params.ItemAnalyticsParamsBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u001e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/PromotionAnalyticsEventBuilder;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/base/AnalyticsEventBuilder;", "<init>", "()V", "", "p0", "ColorUtils", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/PromotionAnalyticsEventBuilder;", "ColorUtilsCompanion", "FlutterError", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/params/ItemAnalyticsParamsBuilder;", "(Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/params/ItemAnalyticsParamsBuilder;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/PromotionAnalyticsEventBuilder;", "Landroid/os/Bundle;", "IsEnabledMessageCompanion", "()Landroid/os/Bundle;", "", "describeContents", "()I", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "promotionId", "Ljava/lang/String;", "promotionName", "creativeSlot", "locationId", "", FirebaseAnalytics.Param.ITEMS, "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PromotionAnalyticsEventBuilder extends AnalyticsEventBuilder {
    public static final Parcelable.Creator<PromotionAnalyticsEventBuilder> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private String creativeSlot;
    private List<ItemAnalyticsParamsBuilder> items;
    private String locationId;
    private String promotionId;
    private String promotionName;

    @Override // br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder
    public final /* synthetic */ Bundle FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Bundle bundleIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 117;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return bundleIsEnabledMessageCompanion;
        }
        throw null;
    }

    public final PromotionAnalyticsEventBuilder FlutterError(ItemAnalyticsParamsBuilder p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.items = CollectionsKt.listOf(p0);
            int i3 = 18 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.items = CollectionsKt.listOf(p0);
        }
        return this;
    }

    private Bundle IsEnabledMessageCompanion() {
        ArrayList arrayList;
        Bundle bundleFlutterError;
        int i = 2 % 2;
        String str = this.promotionId;
        String str2 = this.promotionName;
        String str3 = this.creativeSlot;
        List<ItemAnalyticsParamsBuilder> list = this.items;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int i2 = ColorUtils + 73;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    ((ItemAnalyticsParamsBuilder) it.next()).FlutterError();
                    throw null;
                }
                Bundle bundleFlutterError2 = ((ItemAnalyticsParamsBuilder) it.next()).FlutterError();
                if (bundleFlutterError2 != null) {
                    arrayList2.add(bundleFlutterError2);
                }
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        if (str == null) {
            return null;
        }
        int i3 = ColorUtils + 105;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (str2 == null || str3 == null || arrayList == null || arrayList.isEmpty() || (bundleFlutterError = super.FlutterError()) == null) {
            return null;
        }
        int i4 = ColorUtils + 117;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            bundleFlutterError.putString(FirebaseAnalytics.Param.PROMOTION_ID, str);
            bundleFlutterError.putString(FirebaseAnalytics.Param.PROMOTION_NAME, str2);
            bundleFlutterError.putString(FirebaseAnalytics.Param.CREATIVE_SLOT, str3);
            throw null;
        }
        bundleFlutterError.putString(FirebaseAnalytics.Param.PROMOTION_ID, str);
        bundleFlutterError.putString(FirebaseAnalytics.Param.PROMOTION_NAME, str2);
        bundleFlutterError.putString(FirebaseAnalytics.Param.CREATIVE_SLOT, str3);
        String str4 = this.locationId;
        if (str4 != null) {
            bundleFlutterError.putString(FirebaseAnalytics.Param.LOCATION_ID, str4);
        }
        bundleFlutterError.putParcelableArrayList(FirebaseAnalytics.Param.ITEMS, new ArrayList<>(arrayList));
        int i5 = ColorUtils + 49;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bundleFlutterError;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.writeInt(1);
        int i4 = ColorUtilsCompanion + 3;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PromotionAnalyticsEventBuilder> {
        private static int ColorUtils = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PromotionAnalyticsEventBuilder[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 5;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            PromotionAnalyticsEventBuilder[] promotionAnalyticsEventBuilderArrColorUtils = ColorUtils(i);
            if (i4 != 0) {
                int i5 = 25 / 0;
            }
            return promotionAnalyticsEventBuilderArrColorUtils;
        }

        private static PromotionAnalyticsEventBuilder[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 103;
            FlutterError = i3 % 128;
            PromotionAnalyticsEventBuilder[] promotionAnalyticsEventBuilderArr = new PromotionAnalyticsEventBuilder[i];
            if (i3 % 2 != 0) {
                int i4 = 15 / 0;
            }
            return promotionAnalyticsEventBuilderArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PromotionAnalyticsEventBuilder createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 29;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            PromotionAnalyticsEventBuilder promotionAnalyticsEventBuilderIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            if (i3 == 0) {
                int i4 = 97 / 0;
            }
            return promotionAnalyticsEventBuilderIsEnabledMessageCompanion;
        }

        private static PromotionAnalyticsEventBuilder IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            parcel.readInt();
            PromotionAnalyticsEventBuilder promotionAnalyticsEventBuilder = new PromotionAnalyticsEventBuilder();
            int i2 = FlutterError + 107;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return promotionAnalyticsEventBuilder;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final PromotionAnalyticsEventBuilder ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.promotionName = p0;
        int i4 = ColorUtils + 91;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 24 / 0;
        }
        return this;
    }

    public final PromotionAnalyticsEventBuilder ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(p0, "");
        this.promotionId = p0;
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtils + 41;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return this;
        }
        obj.hashCode();
        throw null;
    }

    public final PromotionAnalyticsEventBuilder IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(p0, "");
        this.locationId = p0;
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 23;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return this;
        }
        obj.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2 != 0 ? 1 : 0;
        int i5 = i3 + 117;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 43 / 0;
        }
        return i4;
    }

    public final PromotionAnalyticsEventBuilder FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.creativeSlot = p0;
        int i4 = ColorUtils + 5;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return this;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessage + 117;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
