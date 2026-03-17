package br.com.xpinc.stock.analysis.insight.data.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoMoneyImageInfo;", "", "", "imageUrl", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoMoneyImageInfo;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getImageUrl"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InsightInfoMoneyImageInfo {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String imageUrl;

    public InsightInfoMoneyImageInfo(@Json(name = "url") String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.imageUrl = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.imageUrl;
        StringBuilder sb = new StringBuilder("InsightInfoMoneyImageInfo(imageUrl=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.imageUrl.hashCode();
        int i4 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getImageUrl() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.imageUrl;
        int i5 = i3 + 85;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        Object obj = null;
        if (this != other) {
            if (other instanceof InsightInfoMoneyImageInfo) {
                return Intrinsics.areEqual(this.imageUrl, ((InsightInfoMoneyImageInfo) other).imageUrl);
            }
            int i2 = ColorUtilsCompanion + 61;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        int i3 = IsEnabledMessage + 97;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 109;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return true;
        }
        throw null;
    }

    public final InsightInfoMoneyImageInfo copy(@Json(name = "url") String imageUrl) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(imageUrl, "");
        InsightInfoMoneyImageInfo insightInfoMoneyImageInfo = new InsightInfoMoneyImageInfo(imageUrl);
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return insightInfoMoneyImageInfo;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.imageUrl;
            int i4 = 46 / 0;
        } else {
            str = this.imageUrl;
        }
        int i5 = i3 + 51;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ InsightInfoMoneyImageInfo copy$default(InsightInfoMoneyImageInfo insightInfoMoneyImageInfo, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 103;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = insightInfoMoneyImageInfo.imageUrl;
            int i6 = i3 + 63;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return insightInfoMoneyImageInfo.copy(str);
    }
}
