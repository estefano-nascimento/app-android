package br.com.xp.productoperations.success.deflector.data.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010JF\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\fR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u0010"}, d2 = {"Lbr/com/xp/productoperations/success/deflector/data/model/AssetRecommendationSection;", "", "", "id", "title", "detail", "", "Lbr/com/xp/productoperations/success/deflector/data/model/AssetRecommendationCard;", "assets", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xp/productoperations/success/deflector/data/model/AssetRecommendationSection;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getTitle", "getDetail", "Ljava/util/List;", "getAssets"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AssetRecommendationSection {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final List<AssetRecommendationCard> assets;
    private final String detail;
    private final String id;
    private final String title;

    public AssetRecommendationSection(String str, String str2, String str3, List<AssetRecommendationCard> list) {
        this.id = str;
        this.title = str2;
        this.detail = str3;
        this.assets = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AssetRecommendationSection(String str, String str2, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = FlutterError + 81;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            str = null;
        }
        str2 = (i & 2) != 0 ? null : str2;
        if ((i & 4) != 0) {
            int i4 = FlutterError + 61;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i5 = 2 % 2;
            str3 = null;
        }
        if ((i & 8) != 0) {
            int i6 = FlutterError + 75;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            list = null;
        }
        this(str, str2, str3, list);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.title;
        String str3 = this.detail;
        List<AssetRecommendationCard> list = this.assets;
        StringBuilder sb = new StringBuilder("AssetRecommendationSection(id=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", detail=");
        sb.append(str3);
        sb.append(", assets=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        String str = this.id;
        int iHashCode = 0;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        String str2 = this.title;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.detail;
        int iHashCode4 = str3 == null ? 0 : str3.hashCode();
        List<AssetRecommendationCard> list = this.assets;
        if (list != null) {
            int i2 = FlutterError + 57;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                list.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode = list.hashCode();
        }
        int i3 = (((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode;
        int i4 = IsEnabledMessage + 89;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return i3;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 7;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.id;
        if (i3 != 0) {
            int i4 = 46 / 0;
        }
        return str;
    }

    public final String getDetail() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.detail;
        int i5 = i2 + 11;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final List<AssetRecommendationCard> getAssets() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.assets;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssetRecommendationSection)) {
            return false;
        }
        AssetRecommendationSection assetRecommendationSection = (AssetRecommendationSection) other;
        if (!Intrinsics.areEqual(this.id, assetRecommendationSection.id)) {
            int i2 = FlutterError + 121;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, assetRecommendationSection.title)) {
            int i4 = FlutterError + 21;
            IsEnabledMessage = i4 % 128;
            return i4 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.detail, assetRecommendationSection.detail)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.assets, assetRecommendationSection.assets)) {
            int i5 = IsEnabledMessage + 43;
            FlutterError = i5 % 128;
            return i5 % 2 != 0;
        }
        int i6 = FlutterError + 45;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    public final AssetRecommendationSection copy(String id, String title, String detail, List<AssetRecommendationCard> assets) {
        int i = 2 % 2;
        AssetRecommendationSection assetRecommendationSection = new AssetRecommendationSection(id, title, detail, assets);
        int i2 = FlutterError + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return assetRecommendationSection;
    }

    public final List<AssetRecommendationCard> component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<AssetRecommendationCard> list = this.assets;
        int i5 = i3 + 115;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.detail;
        int i5 = i3 + 1;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 34 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 17;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 61 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.id;
        int i4 = i3 + 101;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AssetRecommendationSection copy$default(AssetRecommendationSection assetRecommendationSection, String str, String str2, String str3, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 55;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 81;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                String str4 = assetRecommendationSection.id;
                throw null;
            }
            str = assetRecommendationSection.id;
        }
        if ((i & 2) != 0) {
            str2 = assetRecommendationSection.title;
            int i7 = IsEnabledMessage + 1;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        }
        if ((i & 4) != 0) {
            str3 = assetRecommendationSection.detail;
        }
        if ((i & 8) != 0) {
            int i9 = IsEnabledMessage + 63;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                List<AssetRecommendationCard> list2 = assetRecommendationSection.assets;
                throw null;
            }
            list = assetRecommendationSection.assets;
        }
        return assetRecommendationSection.copy(str, str2, str3, list);
    }

    public AssetRecommendationSection() {
        this(null, null, null, null, 15, null);
    }
}
