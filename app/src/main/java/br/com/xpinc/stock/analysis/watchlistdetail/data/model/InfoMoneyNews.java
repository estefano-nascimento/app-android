package br.com.xpinc.stock.analysis.watchlistdetail.data.model;

import br.com.xpinc.stock.analysis.insight.data.model.InsightInfoMoneyImageInfo;
import br.com.xpinc.stock.analysis.insight.data.model.InsightInfoMoneyNewsResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.ErrorBundle;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR\u001a\u0010\r\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\nR\u001a\u0010\u000f\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u0010\u0010\nR\u001a\u0010\u0011\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u0012\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InfoMoneyNews;", "", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoMoneyNewsResponse;", "apiResponse", "<init>", "(Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoMoneyNewsResponse;)V", "", "date", "Ljava/lang/String;", "getDate", "()Ljava/lang/String;", "action", "getAction", "title", "getTitle", ErrorBundle.SUMMARY_ENTRY, "getSummary", "imageUrl", "getImageUrl"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InfoMoneyNews {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String action;
    private final String date;
    private final String imageUrl;
    private final String summary;
    private final String title;

    public InfoMoneyNews(InsightInfoMoneyNewsResponse insightInfoMoneyNewsResponse) {
        String str = "";
        Intrinsics.checkNotNullParameter(insightInfoMoneyNewsResponse, "");
        String date = insightInfoMoneyNewsResponse.getDate();
        if (date == null) {
            int i = 2 % 2;
            date = "";
        }
        this.date = date;
        String link = insightInfoMoneyNewsResponse.getLink();
        if (link == null) {
            int i2 = IsEnabledMessageCompanion + 103;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 57;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            link = "";
        }
        this.action = link;
        String title = insightInfoMoneyNewsResponse.getTitle();
        this.title = title == null ? "" : title;
        String summary = insightInfoMoneyNewsResponse.getSummary();
        this.summary = summary == null ? "" : summary;
        InsightInfoMoneyImageInfo imageInfo = insightInfoMoneyNewsResponse.getImageInfo();
        if (imageInfo != null) {
            int i8 = IsEnabledMessageCompanion + 53;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 != 0) {
                imageInfo.getImageUrl();
                throw null;
            }
            String imageUrl = imageInfo.getImageUrl();
            if (imageUrl == null) {
                int i9 = IsEnabledMessage + 93;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                int i11 = 2 % 2;
            } else {
                str = imageUrl;
            }
        }
        this.imageUrl = str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSummary() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 61;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.summary;
        int i4 = i2 + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
        return str;
    }

    public final String getImageUrl() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.imageUrl;
        int i5 = i3 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.date;
        int i5 = i3 + 3;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 81;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 11 / 0;
        }
        return str;
    }
}
