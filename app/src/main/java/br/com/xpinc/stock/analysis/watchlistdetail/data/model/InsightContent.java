package br.com.xpinc.stock.analysis.watchlistdetail.data.model;

import com.google.firebase.dynamiclinks.DynamicLink;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightContent;", "", "", "title", "img", DynamicLink.Builder.KEY_LINK, "date", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightRendered;", "rendered", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightCustom;", "customData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightRendered;Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightCustom;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getImg", "getLink", "getDate", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightRendered;", "getRendered", "()Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightRendered;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightCustom;", "getCustomData", "()Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightCustom;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InsightContent {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final InsightCustom customData;
    private final String date;
    private final String img;
    private final String link;
    private final InsightRendered rendered;
    private final String title;

    public InsightContent(String str, String str2, String str3, String str4, InsightRendered insightRendered, InsightCustom insightCustom) {
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(insightRendered, "");
        this.title = str;
        this.img = str2;
        this.link = str3;
        this.date = str4;
        this.rendered = insightRendered;
        this.customData = insightCustom;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 47;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final InsightRendered getRendered() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        InsightRendered insightRendered = this.rendered;
        int i5 = i3 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return insightRendered;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getLink() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.link;
        int i4 = i2 + 43;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 80 / 0;
        }
        return str;
    }

    public final String getImg() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 35;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.img;
        int i5 = i2 + 61;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.date;
        int i5 = i3 + 121;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 73 / 0;
        }
        return str;
    }

    public final InsightCustom getCustomData() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        InsightCustom insightCustom = this.customData;
        if (i3 != 0) {
            int i4 = 43 / 0;
        }
        return insightCustom;
    }
}
