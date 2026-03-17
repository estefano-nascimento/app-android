package br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.params.ItemAnalyticsParamsWithIndexBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007J\u001b\u0010\b\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\b\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0006\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u001e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/ItemAnalyticsEventBuilder;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/base/AnalyticsEventBuilder;", "<init>", "()V", "", "p0", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/ItemAnalyticsEventBuilder;", "ColorUtilsCompanion", "", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/params/ItemAnalyticsParamsWithIndexBuilder;", "(Ljava/util/List;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/ItemAnalyticsEventBuilder;", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/params/ItemAnalyticsParamsWithIndexBuilder;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/ItemAnalyticsEventBuilder;", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "", "describeContents", "()I", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "itemListId", "Ljava/lang/String;", "itemListName", FirebaseAnalytics.Param.ITEMS, "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ItemAnalyticsEventBuilder extends AnalyticsEventBuilder {
    public static final Parcelable.Creator<ItemAnalyticsEventBuilder> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private String itemListId;
    private String itemListName;
    private List<ItemAnalyticsParamsWithIndexBuilder> items;

    @Override // br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder
    public final /* synthetic */ Bundle FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Bundle bundleIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return bundleIsEnabledMessageCompanion;
        }
        throw null;
    }

    public final ItemAnalyticsEventBuilder IsEnabledMessage(ItemAnalyticsParamsWithIndexBuilder p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.items = CollectionsKt.listOf(p0);
            int i3 = 7 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.items = CollectionsKt.listOf(p0);
        }
        int i4 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    private Bundle IsEnabledMessageCompanion() {
        ArrayList arrayList;
        Bundle bundleFlutterError;
        int i = 2 % 2;
        String str = this.itemListId;
        String str2 = this.itemListName;
        List<ItemAnalyticsParamsWithIndexBuilder> list = this.items;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int i2 = IsEnabledMessage + 43;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Bundle bundleColorUtilsCompanion = ((ItemAnalyticsParamsWithIndexBuilder) it.next()).ColorUtilsCompanion();
                if (bundleColorUtilsCompanion != null) {
                    arrayList2.add(bundleColorUtilsCompanion);
                }
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        if (str == null || str2 == null) {
            return null;
        }
        int i4 = IsEnabledMessage + 83;
        int i5 = i4 % 128;
        ColorUtilsCompanion = i5;
        int i6 = i4 % 2;
        if (arrayList == null) {
            return null;
        }
        int i7 = i5 + 37;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        if (arrayList.isEmpty() || (bundleFlutterError = super.FlutterError()) == null) {
            return null;
        }
        bundleFlutterError.putString(FirebaseAnalytics.Param.ITEM_LIST_ID, str);
        bundleFlutterError.putString(FirebaseAnalytics.Param.ITEM_LIST_NAME, str2);
        bundleFlutterError.putParcelableArrayList(FirebaseAnalytics.Param.ITEMS, new ArrayList<>(arrayList));
        return bundleFlutterError;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ItemAnalyticsEventBuilder> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ItemAnalyticsEventBuilder[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 45;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            ItemAnalyticsEventBuilder[] itemAnalyticsEventBuilderArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i5 = ColorUtilsCompanion + 59;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return itemAnalyticsEventBuilderArrIsEnabledMessageCompanion;
            }
            throw null;
        }

        private static ItemAnalyticsEventBuilder[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 105;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            ItemAnalyticsEventBuilder[] itemAnalyticsEventBuilderArr = new ItemAnalyticsEventBuilder[i];
            int i6 = i3 + 111;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return itemAnalyticsEventBuilderArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ItemAnalyticsEventBuilder createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 33;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            ItemAnalyticsEventBuilder itemAnalyticsEventBuilderColorUtils = ColorUtils(parcel);
            int i4 = ColorUtilsCompanion + 125;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 62 / 0;
            }
            return itemAnalyticsEventBuilderColorUtils;
        }

        private static ItemAnalyticsEventBuilder ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            parcel.readInt();
            ItemAnalyticsEventBuilder itemAnalyticsEventBuilder = new ItemAnalyticsEventBuilder();
            int i2 = ColorUtilsCompanion + 63;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return itemAnalyticsEventBuilder;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.writeInt(i3 == 0 ? 0 : 1);
    }

    public final ItemAnalyticsEventBuilder ColorUtilsCompanion(List<ItemAnalyticsParamsWithIndexBuilder> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.items = p0;
        int i4 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    public final ItemAnalyticsEventBuilder ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.itemListName = p0;
        if (i3 == 0) {
            return this;
        }
        throw null;
    }

    public final ItemAnalyticsEventBuilder IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.itemListId = p0;
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 11;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 59;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 2 / 0;
        }
    }
}
