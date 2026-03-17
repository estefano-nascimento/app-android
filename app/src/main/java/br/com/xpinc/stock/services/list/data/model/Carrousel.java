package br.com.xpinc.stock.services.list.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/services/list/data/model/Carrousel;", "", "", "Lbr/com/xpinc/stock/services/list/data/model/ItemLandingPageCarroussel;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/stock/services/list/data/model/Carrousel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Carrousel {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final List<ItemLandingPageCarroussel> items;

    public Carrousel(List<ItemLandingPageCarroussel> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.items = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<ItemLandingPageCarroussel> list = this.items;
        StringBuilder sb = new StringBuilder("Carrousel(items=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List<ItemLandingPageCarroussel> list = this.items;
        if (i3 == 0) {
            return list.hashCode();
        }
        list.hashCode();
        throw null;
    }

    public final List<ItemLandingPageCarroussel> getItems() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 87;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<ItemLandingPageCarroussel> list = this.items;
        int i4 = i2 + 33;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Carrousel)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.items, ((Carrousel) other).items))) {
            return true;
        }
        int i4 = IsEnabledMessage + 105;
        int i5 = i4 % 128;
        FlutterError = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 105;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final Carrousel copy(List<ItemLandingPageCarroussel> items) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(items, "");
        Carrousel carrousel = new Carrousel(items);
        int i2 = FlutterError + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return carrousel;
        }
        throw null;
    }

    public final List<ItemLandingPageCarroussel> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.items;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Carrousel copy$default(Carrousel carrousel, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 19;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                list = carrousel.items;
                int i4 = 41 / 0;
            } else {
                list = carrousel.items;
            }
        }
        Carrousel carrouselCopy = carrousel.copy(list);
        int i5 = IsEnabledMessage + 107;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return carrouselCopy;
    }
}
