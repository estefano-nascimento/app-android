package br.com.xpinc.stock.analysis.insight.data.model;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0010\b\u0001\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0001\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JL\u0010\u0014\u001a\u00020\u00002\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\u000eR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b\"\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010\u0011R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoXPResponse;", "", "", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoMoneyNewsResponse;", "infomoneyNews", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightReportPostResponse;", "reports", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightCharacteristicResponse;", "characteristic", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightAnalyzeResponse;", "analyze", "<init>", "(Ljava/util/List;Ljava/util/List;Lbr/com/xpinc/stock/analysis/insight/data/model/InsightCharacteristicResponse;Lbr/com/xpinc/stock/analysis/insight/data/model/InsightAnalyzeResponse;)V", "component1", "()Ljava/util/List;", "component2", "component3", "()Lbr/com/xpinc/stock/analysis/insight/data/model/InsightCharacteristicResponse;", "component4", "()Lbr/com/xpinc/stock/analysis/insight/data/model/InsightAnalyzeResponse;", "copy", "(Ljava/util/List;Ljava/util/List;Lbr/com/xpinc/stock/analysis/insight/data/model/InsightCharacteristicResponse;Lbr/com/xpinc/stock/analysis/insight/data/model/InsightAnalyzeResponse;)Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoXPResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getInfomoneyNews", "getReports", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightCharacteristicResponse;", "getCharacteristic", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightAnalyzeResponse;", "getAnalyze"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InsightInfoXPResponse {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final InsightAnalyzeResponse analyze;
    private final InsightCharacteristicResponse characteristic;
    private final List<InsightInfoMoneyNewsResponse> infomoneyNews;
    private final List<InsightReportPostResponse> reports;

    public InsightInfoXPResponse(@Json(name = "noticias_infomoney") List<InsightInfoMoneyNewsResponse> list, @Json(name = "relatorios") List<InsightReportPostResponse> list2, @Json(name = "caracteristicas") InsightCharacteristicResponse insightCharacteristicResponse, @Json(name = "analise") InsightAnalyzeResponse insightAnalyzeResponse) {
        this.infomoneyNews = list;
        this.reports = list2;
        this.characteristic = insightCharacteristicResponse;
        this.analyze = insightAnalyzeResponse;
    }

    public final String toString() {
        int i = 2 % 2;
        List<InsightInfoMoneyNewsResponse> list = this.infomoneyNews;
        List<InsightReportPostResponse> list2 = this.reports;
        InsightCharacteristicResponse insightCharacteristicResponse = this.characteristic;
        InsightAnalyzeResponse insightAnalyzeResponse = this.analyze;
        StringBuilder sb = new StringBuilder("InsightInfoXPResponse(infomoneyNews=");
        sb.append(list);
        sb.append(", reports=");
        sb.append(list2);
        sb.append(", characteristic=");
        sb.append(insightCharacteristicResponse);
        sb.append(", analyze=");
        sb.append(insightAnalyzeResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        List<InsightInfoMoneyNewsResponse> list;
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        ColorUtils = i2 % 128;
        int iHashCode2 = 0;
        int iHashCode3 = (i2 % 2 != 0 ? (list = this.infomoneyNews) != null : (list = this.infomoneyNews) != null) ? list.hashCode() : 0;
        List<InsightReportPostResponse> list2 = this.reports;
        int iHashCode4 = list2 == null ? 0 : list2.hashCode();
        InsightCharacteristicResponse insightCharacteristicResponse = this.characteristic;
        if (insightCharacteristicResponse == null) {
            int i3 = ColorUtils + 13;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = insightCharacteristicResponse.hashCode();
            int i5 = ColorUtils + 101;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        InsightAnalyzeResponse insightAnalyzeResponse = this.analyze;
        if (insightAnalyzeResponse != null) {
            iHashCode2 = insightAnalyzeResponse.hashCode();
            int i7 = ColorUtilsCompanion + 77;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        }
        return (((((iHashCode3 * 31) + iHashCode4) * 31) + iHashCode) * 31) + iHashCode2;
    }

    public final List<InsightReportPostResponse> getReports() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<InsightReportPostResponse> list = this.reports;
        int i4 = i2 + 17;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final List<InsightInfoMoneyNewsResponse> getInfomoneyNews() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.infomoneyNews;
        }
        throw null;
    }

    public final InsightCharacteristicResponse getCharacteristic() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        InsightCharacteristicResponse insightCharacteristicResponse = this.characteristic;
        int i5 = i3 + 79;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return insightCharacteristicResponse;
    }

    public final InsightAnalyzeResponse getAnalyze() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 109;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        InsightAnalyzeResponse insightAnalyzeResponse = this.analyze;
        int i4 = i2 + 85;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return insightAnalyzeResponse;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 119;
            ColorUtils = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof InsightInfoXPResponse)) {
            return false;
        }
        InsightInfoXPResponse insightInfoXPResponse = (InsightInfoXPResponse) other;
        if (!Intrinsics.areEqual(this.infomoneyNews, insightInfoXPResponse.infomoneyNews)) {
            int i3 = ColorUtilsCompanion + 11;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.reports, insightInfoXPResponse.reports)) {
            return false;
        }
        if (Intrinsics.areEqual(this.characteristic, insightInfoXPResponse.characteristic)) {
            return Intrinsics.areEqual(this.analyze, insightInfoXPResponse.analyze);
        }
        int i5 = ColorUtilsCompanion + 91;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final InsightInfoXPResponse copy(@Json(name = "noticias_infomoney") List<InsightInfoMoneyNewsResponse> infomoneyNews, @Json(name = "relatorios") List<InsightReportPostResponse> reports, @Json(name = "caracteristicas") InsightCharacteristicResponse characteristic, @Json(name = "analise") InsightAnalyzeResponse analyze) {
        int i = 2 % 2;
        InsightInfoXPResponse insightInfoXPResponse = new InsightInfoXPResponse(infomoneyNews, reports, characteristic, analyze);
        int i2 = ColorUtilsCompanion + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return insightInfoXPResponse;
    }

    public final InsightAnalyzeResponse component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 41;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        InsightAnalyzeResponse insightAnalyzeResponse = this.analyze;
        int i5 = i2 + 119;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 0 / 0;
        }
        return insightAnalyzeResponse;
    }

    public final InsightCharacteristicResponse component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 77;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        InsightCharacteristicResponse insightCharacteristicResponse = this.characteristic;
        int i4 = i2 + 5;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return insightCharacteristicResponse;
        }
        obj.hashCode();
        throw null;
    }

    public final List<InsightReportPostResponse> component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<InsightReportPostResponse> list = this.reports;
        int i5 = i3 + 69;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<InsightInfoMoneyNewsResponse> component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 89;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<InsightInfoMoneyNewsResponse> list = this.infomoneyNews;
        int i4 = i2 + 123;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InsightInfoXPResponse copy$default(InsightInfoXPResponse insightInfoXPResponse, List list, List list2, InsightCharacteristicResponse insightCharacteristicResponse, InsightAnalyzeResponse insightAnalyzeResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 113;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            list = insightInfoXPResponse.infomoneyNews;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 11;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                List<InsightReportPostResponse> list3 = insightInfoXPResponse.reports;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            list2 = insightInfoXPResponse.reports;
        }
        if ((i & 4) != 0) {
            insightCharacteristicResponse = insightInfoXPResponse.characteristic;
        }
        if ((i & 8) != 0) {
            insightAnalyzeResponse = insightInfoXPResponse.analyze;
        }
        return insightInfoXPResponse.copy(list, list2, insightCharacteristicResponse, insightAnalyzeResponse);
    }
}
