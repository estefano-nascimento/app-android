package br.com.xp.productoperations.success.deflector.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xp/productoperations/success/deflector/data/model/AssetRecommendationButton;", "", "", "action", "assetId", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/productoperations/success/deflector/data/model/AssetRecommendationButton;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAction", "getAssetId", "getTitle"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AssetRecommendationButton {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String action;
    private final String assetId;
    private final String title;

    public AssetRecommendationButton(String str, String str2, String str3) {
        this.action = str;
        this.assetId = str2;
        this.title = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AssetRecommendationButton(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 111;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 53;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 54 / 0;
            }
            str2 = null;
        }
        this(str, str2, (i & 4) != 0 ? null : str3);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.action;
        String str2 = this.assetId;
        String str3 = this.title;
        StringBuilder sb = new StringBuilder("AssetRecommendationButton(action=");
        sb.append(str);
        sb.append(", assetId=");
        sb.append(str2);
        sb.append(", title=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        String str = this.action;
        int iHashCode3 = 0;
        if (str == null) {
            int i2 = IsEnabledMessageCompanion + 81;
            ColorUtils = i2 % 128;
            iHashCode = i2 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
            int i3 = ColorUtils + 55;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        String str2 = this.assetId;
        if (str2 == null) {
            int i5 = ColorUtils + 117;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        String str3 = this.title;
        if (str3 != null) {
            int i7 = IsEnabledMessageCompanion + 35;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                int iHashCode4 = str3.hashCode();
                int i8 = 5 / 0;
                iHashCode3 = iHashCode4;
            } else {
                iHashCode3 = str3.hashCode();
            }
        }
        return (((iHashCode * 31) + iHashCode2) * 31) + iHashCode3;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 23;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 5;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAssetId() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.assetId;
            int i4 = 57 / 0;
        } else {
            str = this.assetId;
        }
        int i5 = i2 + 39;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 119;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 79;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof AssetRecommendationButton)) {
            return false;
        }
        AssetRecommendationButton assetRecommendationButton = (AssetRecommendationButton) other;
        if (!Intrinsics.areEqual(this.action, assetRecommendationButton.action) || !Intrinsics.areEqual(this.assetId, assetRecommendationButton.assetId)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.title, assetRecommendationButton.title))) {
            return true;
        }
        int i7 = IsEnabledMessageCompanion + 89;
        ColorUtils = i7 % 128;
        return i7 % 2 != 0;
    }

    public final AssetRecommendationButton copy(String action, String assetId, String title) {
        int i = 2 % 2;
        AssetRecommendationButton assetRecommendationButton = new AssetRecommendationButton(action, assetId, title);
        int i2 = ColorUtils + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return assetRecommendationButton;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 65;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.assetId;
        int i5 = i3 + 71;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 74 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 91;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ AssetRecommendationButton copy$default(AssetRecommendationButton assetRecommendationButton, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 99;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 109;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = assetRecommendationButton.action;
        }
        if ((i & 2) != 0) {
            int i8 = IsEnabledMessageCompanion + 83;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                String str4 = assetRecommendationButton.assetId;
                throw null;
            }
            str2 = assetRecommendationButton.assetId;
        }
        if ((i & 4) != 0) {
            str3 = assetRecommendationButton.title;
        }
        return assetRecommendationButton.copy(str, str2, str3);
    }

    public AssetRecommendationButton() {
        this(null, null, null, 7, null);
    }
}
