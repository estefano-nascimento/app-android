package br.com.xp.productoperations.success.deflector.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/success/deflector/data/model/AssetRecommendationInfo;", "", "", "text", "leftIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/productoperations/success/deflector/data/model/AssetRecommendationInfo;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getText", "getLeftIcon"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AssetRecommendationInfo {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String leftIcon;
    private final String text;

    public AssetRecommendationInfo(String str, String str2) {
        this.text = str;
        this.leftIcon = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AssetRecommendationInfo(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = FlutterError + 75;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i4 = FlutterError + 17;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 59 / 0;
            }
            int i6 = 2 % 2;
            str2 = null;
        }
        this(str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.text;
        String str2 = this.leftIcon;
        StringBuilder sb = new StringBuilder("AssetRecommendationInfo(text=");
        sb.append(str);
        sb.append(", leftIcon=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 82 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.text;
        int iHashCode2 = 0;
        if (str == null) {
            int i2 = FlutterError + 67;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.leftIcon;
        if (str2 != null) {
            int i4 = ColorUtilsCompanion + 69;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = str2.hashCode();
            int i6 = ColorUtilsCompanion + 115;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        return (iHashCode * 31) + iHashCode2;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 11;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.text;
        int i5 = i2 + 107;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getLeftIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 105;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.leftIcon;
        int i5 = i2 + 91;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Object obj = null;
        if (this == other) {
            int i5 = i3 + 65;
            int i6 = i5 % 128;
            FlutterError = i6;
            int i7 = i5 % 2;
            int i8 = i6 + 13;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                return true;
            }
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof AssetRecommendationInfo)) {
            int i9 = i3 + 45;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        AssetRecommendationInfo assetRecommendationInfo = (AssetRecommendationInfo) other;
        if (!Intrinsics.areEqual(this.text, assetRecommendationInfo.text)) {
            int i11 = FlutterError + 107;
            ColorUtilsCompanion = i11 % 128;
            if (i11 % 2 != 0) {
                return false;
            }
            throw null;
        }
        if (Intrinsics.areEqual(this.leftIcon, assetRecommendationInfo.leftIcon)) {
            return true;
        }
        int i12 = ColorUtilsCompanion + 19;
        FlutterError = i12 % 128;
        int i13 = i12 % 2;
        return false;
    }

    public final AssetRecommendationInfo copy(String text, String leftIcon) {
        int i = 2 % 2;
        AssetRecommendationInfo assetRecommendationInfo = new AssetRecommendationInfo(text, leftIcon);
        int i2 = FlutterError + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return assetRecommendationInfo;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.leftIcon;
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 55;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.text;
        int i5 = i2 + 11;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AssetRecommendationInfo copy$default(AssetRecommendationInfo assetRecommendationInfo, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 47;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i6 = i4 + 81;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                String str3 = assetRecommendationInfo.text;
                throw null;
            }
            str = assetRecommendationInfo.text;
            int i7 = i4 + 115;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        }
        if ((i & 2) != 0) {
            int i9 = FlutterError + 61;
            ColorUtilsCompanion = i9 % 128;
            if (i9 % 2 == 0) {
                String str4 = assetRecommendationInfo.leftIcon;
                obj2.hashCode();
                throw null;
            }
            str2 = assetRecommendationInfo.leftIcon;
        }
        return assetRecommendationInfo.copy(str, str2);
    }

    public AssetRecommendationInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
