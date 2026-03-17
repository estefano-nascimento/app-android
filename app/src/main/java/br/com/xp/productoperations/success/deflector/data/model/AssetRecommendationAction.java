package br.com.xp.productoperations.success.deflector.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/success/deflector/data/model/AssetRecommendationAction;", "", "Lbr/com/xp/productoperations/success/deflector/data/model/AssetRecommendationButton;", "primary", "secondary", "<init>", "(Lbr/com/xp/productoperations/success/deflector/data/model/AssetRecommendationButton;Lbr/com/xp/productoperations/success/deflector/data/model/AssetRecommendationButton;)V", "component1", "()Lbr/com/xp/productoperations/success/deflector/data/model/AssetRecommendationButton;", "component2", "copy", "(Lbr/com/xp/productoperations/success/deflector/data/model/AssetRecommendationButton;Lbr/com/xp/productoperations/success/deflector/data/model/AssetRecommendationButton;)Lbr/com/xp/productoperations/success/deflector/data/model/AssetRecommendationAction;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xp/productoperations/success/deflector/data/model/AssetRecommendationButton;", "getPrimary", "getSecondary"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AssetRecommendationAction {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final AssetRecommendationButton primary;
    private final AssetRecommendationButton secondary;

    public AssetRecommendationAction(AssetRecommendationButton assetRecommendationButton, AssetRecommendationButton assetRecommendationButton2) {
        this.primary = assetRecommendationButton;
        this.secondary = assetRecommendationButton2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AssetRecommendationAction(AssetRecommendationButton assetRecommendationButton, AssetRecommendationButton assetRecommendationButton2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError + 95;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 % 2;
            }
            assetRecommendationButton = null;
        }
        if ((i & 2) != 0) {
            int i4 = FlutterError + 63;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            assetRecommendationButton2 = null;
        }
        this(assetRecommendationButton, assetRecommendationButton2);
    }

    public final String toString() {
        int i = 2 % 2;
        AssetRecommendationButton assetRecommendationButton = this.primary;
        AssetRecommendationButton assetRecommendationButton2 = this.secondary;
        StringBuilder sb = new StringBuilder("AssetRecommendationAction(primary=");
        sb.append(assetRecommendationButton);
        sb.append(", secondary=");
        sb.append(assetRecommendationButton2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        AssetRecommendationButton assetRecommendationButton = this.primary;
        int iHashCode2 = 0;
        if (assetRecommendationButton == null) {
            int i2 = IsEnabledMessage + 123;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = assetRecommendationButton.hashCode();
        }
        AssetRecommendationButton assetRecommendationButton2 = this.secondary;
        if (assetRecommendationButton2 != null) {
            int i4 = FlutterError + 3;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 24 / 0;
                iHashCode2 = assetRecommendationButton2.hashCode();
            } else {
                iHashCode2 = assetRecommendationButton2.hashCode();
            }
        }
        int i6 = (iHashCode * 31) + iHashCode2;
        int i7 = FlutterError + 9;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 != 0) {
            return i6;
        }
        throw null;
    }

    public final AssetRecommendationButton getSecondary() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.secondary;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AssetRecommendationButton getPrimary() {
        AssetRecommendationButton assetRecommendationButton;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            assetRecommendationButton = this.primary;
            int i4 = 0 / 0;
        } else {
            assetRecommendationButton = this.primary;
        }
        int i5 = i2 + 57;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return assetRecommendationButton;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssetRecommendationAction)) {
            return false;
        }
        AssetRecommendationAction assetRecommendationAction = (AssetRecommendationAction) other;
        if ((!Intrinsics.areEqual(this.primary, assetRecommendationAction.primary)) || !Intrinsics.areEqual(this.secondary, assetRecommendationAction.secondary)) {
            return false;
        }
        int i3 = FlutterError + 121;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    public final AssetRecommendationAction copy(AssetRecommendationButton primary, AssetRecommendationButton secondary) {
        int i = 2 % 2;
        AssetRecommendationAction assetRecommendationAction = new AssetRecommendationAction(primary, secondary);
        int i2 = IsEnabledMessage + 55;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 60 / 0;
        }
        return assetRecommendationAction;
    }

    public final AssetRecommendationButton component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.secondary;
        }
        throw null;
    }

    public final AssetRecommendationButton component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AssetRecommendationButton assetRecommendationButton = this.primary;
        int i5 = i3 + 63;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return assetRecommendationButton;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AssetRecommendationAction copy$default(AssetRecommendationAction assetRecommendationAction, AssetRecommendationButton assetRecommendationButton, AssetRecommendationButton assetRecommendationButton2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 79;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            assetRecommendationButton = assetRecommendationAction.primary;
        }
        if ((i & 2) != 0) {
            assetRecommendationButton2 = assetRecommendationAction.secondary;
            int i6 = i3 + 59;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        return assetRecommendationAction.copy(assetRecommendationButton, assetRecommendationButton2);
    }

    public AssetRecommendationAction() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
