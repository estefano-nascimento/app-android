package br.com.xpinc.stock.analysis.insight.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0001\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J`\u0010\u0019\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0003\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b'\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b(\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010\u0016R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b,\u0010\u0018"}, d2 = {"Lbr/com/xpinc/stock/analysis/insight/data/model/InsightCustomDataResponse;", "", "", "img", FirebaseAnalytics.Param.PRICE, "targetPrice", "potential", "recommendation", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightReportResponse;", "reports", "", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoMoneyNewsResponse;", "infomoneyNews", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/analysis/insight/data/model/InsightReportResponse;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Lbr/com/xpinc/stock/analysis/insight/data/model/InsightReportResponse;", "component7", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/analysis/insight/data/model/InsightReportResponse;Ljava/util/List;)Lbr/com/xpinc/stock/analysis/insight/data/model/InsightCustomDataResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getImg", "getPrice", "getTargetPrice", "getPotential", "getRecommendation", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightReportResponse;", "getReports", "Ljava/util/List;", "getInfomoneyNews"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InsightCustomDataResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final String img;
    private final List<InsightInfoMoneyNewsResponse> infomoneyNews;
    private final String potential;
    private final String price;
    private final String recommendation;
    private final InsightReportResponse reports;
    private final String targetPrice;

    public InsightCustomDataResponse(@Json(name = "img") String str, @Json(name = "preco") String str2, @Json(name = "preco_alvo") String str3, @Json(name = "potencial") String str4, @Json(name = "recomendacao") String str5, @Json(name = "relatorios") InsightReportResponse insightReportResponse, @Json(name = "infomoney_news") List<InsightInfoMoneyNewsResponse> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.img = str;
        this.price = str2;
        this.targetPrice = str3;
        this.potential = str4;
        this.recommendation = str5;
        this.reports = insightReportResponse;
        this.infomoneyNews = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.img;
        String str2 = this.price;
        String str3 = this.targetPrice;
        String str4 = this.potential;
        String str5 = this.recommendation;
        InsightReportResponse insightReportResponse = this.reports;
        List<InsightInfoMoneyNewsResponse> list = this.infomoneyNews;
        StringBuilder sb = new StringBuilder("InsightCustomDataResponse(img=");
        sb.append(str);
        sb.append(", price=");
        sb.append(str2);
        sb.append(", targetPrice=");
        sb.append(str3);
        sb.append(", potential=");
        sb.append(str4);
        sb.append(", recommendation=");
        sb.append(str5);
        sb.append(", reports=");
        sb.append(insightReportResponse);
        sb.append(", infomoneyNews=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 39 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.img.hashCode();
        int iHashCode3 = this.price.hashCode();
        int iHashCode4 = this.targetPrice.hashCode();
        int iHashCode5 = this.potential.hashCode();
        int iHashCode6 = this.recommendation.hashCode();
        InsightReportResponse insightReportResponse = this.reports;
        if (insightReportResponse == null) {
            iHashCode = 0;
        } else {
            iHashCode = insightReportResponse.hashCode();
            int i4 = ColorUtils + 27;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        List<InsightInfoMoneyNewsResponse> list = this.infomoneyNews;
        int iHashCode7 = (((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode) * 31) + (list != null ? list.hashCode() : 0);
        int i6 = IsEnabledMessageCompanion + 69;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return iHashCode7;
    }

    public final String getTargetPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.targetPrice;
        int i4 = i3 + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final InsightReportResponse getReports() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.reports;
        }
        throw null;
    }

    public final String getRecommendation() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.recommendation;
        int i5 = i3 + 25;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.price;
        int i5 = i2 + 59;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getPotential() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            str = this.potential;
            int i4 = 6 / 0;
        } else {
            str = this.potential;
        }
        int i5 = i3 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<InsightInfoMoneyNewsResponse> getInfomoneyNews() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 49;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<InsightInfoMoneyNewsResponse> list = this.infomoneyNews;
        int i5 = i2 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getImg() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.img;
        int i5 = i3 + 37;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 32 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 5;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof InsightCustomDataResponse)) {
            return false;
        }
        InsightCustomDataResponse insightCustomDataResponse = (InsightCustomDataResponse) other;
        if (!Intrinsics.areEqual(this.img, insightCustomDataResponse.img) || !Intrinsics.areEqual(this.price, insightCustomDataResponse.price)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.targetPrice, insightCustomDataResponse.targetPrice)) {
            int i3 = IsEnabledMessageCompanion + 33;
            ColorUtils = i3 % 128;
            return i3 % 2 == 0;
        }
        if ((!Intrinsics.areEqual(this.potential, insightCustomDataResponse.potential)) || !Intrinsics.areEqual(this.recommendation, insightCustomDataResponse.recommendation) || !Intrinsics.areEqual(this.reports, insightCustomDataResponse.reports)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.infomoneyNews, insightCustomDataResponse.infomoneyNews)) {
            int i4 = ColorUtils + 97;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        int i6 = ColorUtils + 41;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final InsightCustomDataResponse copy(@Json(name = "img") String img, @Json(name = "preco") String price, @Json(name = "preco_alvo") String targetPrice, @Json(name = "potencial") String potential, @Json(name = "recomendacao") String recommendation, @Json(name = "relatorios") InsightReportResponse reports, @Json(name = "infomoney_news") List<InsightInfoMoneyNewsResponse> infomoneyNews) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(img, "");
        Intrinsics.checkNotNullParameter(price, "");
        Intrinsics.checkNotNullParameter(targetPrice, "");
        Intrinsics.checkNotNullParameter(potential, "");
        Intrinsics.checkNotNullParameter(recommendation, "");
        InsightCustomDataResponse insightCustomDataResponse = new InsightCustomDataResponse(img, price, targetPrice, potential, recommendation, reports, infomoneyNews);
        int i2 = ColorUtils + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return insightCustomDataResponse;
    }

    public final List<InsightInfoMoneyNewsResponse> component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<InsightInfoMoneyNewsResponse> list = this.infomoneyNews;
        if (i3 != 0) {
            int i4 = 44 / 0;
        }
        return list;
    }

    public final InsightReportResponse component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        InsightReportResponse insightReportResponse = this.reports;
        int i5 = i3 + 111;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return insightReportResponse;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.recommendation;
        int i5 = i3 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 61;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.potential;
        int i4 = i2 + 33;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 43 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 73;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.targetPrice;
        int i4 = i2 + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.price;
        int i5 = i3 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.img;
        int i4 = i3 + 77;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InsightCustomDataResponse copy$default(InsightCustomDataResponse insightCustomDataResponse, String str, String str2, String str3, String str4, String str5, InsightReportResponse insightReportResponse, List list, int i, Object obj) {
        String str6;
        String str7;
        InsightReportResponse insightReportResponse2;
        List list2;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 39;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        String str8 = (i & 1) != 0 ? insightCustomDataResponse.img : str;
        if ((i & 2) != 0) {
            int i6 = i4 + 61;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                String str9 = insightCustomDataResponse.price;
                throw null;
            }
            str6 = insightCustomDataResponse.price;
        } else {
            str6 = str2;
        }
        String str10 = (i & 4) != 0 ? insightCustomDataResponse.targetPrice : str3;
        String str11 = (i & 8) != 0 ? insightCustomDataResponse.potential : str4;
        if ((i & 16) != 0) {
            int i7 = IsEnabledMessageCompanion + 53;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                str7 = insightCustomDataResponse.recommendation;
                int i8 = 51 / 0;
            } else {
                str7 = insightCustomDataResponse.recommendation;
            }
        } else {
            str7 = str5;
        }
        if ((i & 32) != 0) {
            int i9 = IsEnabledMessageCompanion + 23;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            insightReportResponse2 = insightCustomDataResponse.reports;
        } else {
            insightReportResponse2 = insightReportResponse;
        }
        if ((i & 64) != 0) {
            int i11 = ColorUtils + 17;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
            list2 = insightCustomDataResponse.infomoneyNews;
        } else {
            list2 = list;
        }
        return insightCustomDataResponse.copy(str8, str6, str10, str11, str7, insightReportResponse2, list2);
    }
}
