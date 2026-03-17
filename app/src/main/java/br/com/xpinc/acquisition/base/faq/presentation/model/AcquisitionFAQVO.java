package br.com.xpinc.acquisition.base.faq.presentation.model;

import br.com.xpinc.acquisition.analytics.model.AcquisitionScreenAnalyticsVO;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J>\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\rR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0010R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010\u0012"}, d2 = {"Lbr/com/xpinc/acquisition/base/faq/presentation/model/AcquisitionFAQVO;", "", "", "id", "title", "", "Lbr/com/xpinc/acquisition/base/faq/presentation/model/AcquisitionFAQItemVO;", FirebaseAnalytics.Param.ITEMS, "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;)Lbr/com/xpinc/acquisition/base/faq/presentation/model/AcquisitionFAQVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getTitle", "Ljava/util/List;", "getItems", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "getAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionFAQVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final AcquisitionScreenAnalyticsVO analytics;
    private final String id;
    private final List<AcquisitionFAQItemVO> items;
    private final String title;

    public AcquisitionFAQVO(String str, String str2, List<AcquisitionFAQItemVO> list, AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(acquisitionScreenAnalyticsVO, "");
        this.id = str;
        this.title = str2;
        this.items = list;
        this.analytics = acquisitionScreenAnalyticsVO;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.title;
        List<AcquisitionFAQItemVO> list = this.items;
        AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO = this.analytics;
        StringBuilder sb = new StringBuilder("AcquisitionFAQVO(id=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", items=");
        sb.append(list);
        sb.append(", analytics=");
        sb.append(acquisitionScreenAnalyticsVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.items.hashCode()) * 31) + this.analytics.hashCode();
        int i4 = ColorUtils + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        throw null;
    }

    public final List<AcquisitionFAQItemVO> getItems() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<AcquisitionFAQItemVO> list = this.items;
        int i5 = i3 + 39;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final String getId() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 109;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.id;
            int i4 = 37 / 0;
        } else {
            str = this.id;
        }
        int i5 = i2 + 33;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final AcquisitionScreenAnalyticsVO getAnalytics() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO = this.analytics;
        int i5 = i3 + 83;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 98 / 0;
        }
        return acquisitionScreenAnalyticsVO;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionFAQVO)) {
            return false;
        }
        AcquisitionFAQVO acquisitionFAQVO = (AcquisitionFAQVO) other;
        if (!Intrinsics.areEqual(this.id, acquisitionFAQVO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.title, acquisitionFAQVO.title)) {
            int i3 = ColorUtils + 117;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.items, acquisitionFAQVO.items)) {
            int i5 = ColorUtils + 21;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.analytics, acquisitionFAQVO.analytics))) {
            return true;
        }
        int i7 = IsEnabledMessage + 69;
        ColorUtils = i7 % 128;
        return i7 % 2 == 0;
    }

    public final AcquisitionFAQVO copy(String id, String title, List<AcquisitionFAQItemVO> items, AcquisitionScreenAnalyticsVO analytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(items, "");
        Intrinsics.checkNotNullParameter(analytics, "");
        AcquisitionFAQVO acquisitionFAQVO = new AcquisitionFAQVO(id, title, items, analytics);
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 53 / 0;
        }
        return acquisitionFAQVO;
    }

    public final AcquisitionScreenAnalyticsVO component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO = this.analytics;
        int i4 = i3 + 99;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 99 / 0;
        }
        return acquisitionScreenAnalyticsVO;
    }

    public final List<AcquisitionFAQItemVO> component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 63;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<AcquisitionFAQItemVO> list = this.items;
        int i5 = i2 + 39;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 27;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 99;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.id;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionFAQVO copy$default(AcquisitionFAQVO acquisitionFAQVO, String str, String str2, List list, AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 117;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            str = acquisitionFAQVO.id;
            int i6 = i4 + 37;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 % 4;
            }
        }
        if ((i & 2) != 0) {
            str2 = acquisitionFAQVO.title;
        }
        if ((i & 4) != 0) {
            list = acquisitionFAQVO.items;
            int i8 = IsEnabledMessage + 31;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
        }
        if ((i & 8) != 0) {
            int i10 = ColorUtils + 115;
            IsEnabledMessage = i10 % 128;
            if (i10 % 2 != 0) {
                acquisitionScreenAnalyticsVO = acquisitionFAQVO.analytics;
                int i11 = 52 / 0;
            } else {
                acquisitionScreenAnalyticsVO = acquisitionFAQVO.analytics;
            }
        }
        AcquisitionFAQVO acquisitionFAQVOCopy = acquisitionFAQVO.copy(str, str2, list, acquisitionScreenAnalyticsVO);
        int i12 = ColorUtils + 95;
        IsEnabledMessage = i12 % 128;
        int i13 = i12 % 2;
        return acquisitionFAQVOCopy;
    }
}
