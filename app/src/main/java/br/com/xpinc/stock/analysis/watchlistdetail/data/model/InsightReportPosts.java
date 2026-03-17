package br.com.xpinc.stock.analysis.watchlistdetail.data.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR\u001a\u0010\r\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\nR\u001a\u0010\u000f\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u0010\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightReportPosts;", "", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightReportPostResponse;", "apiResponse", "<init>", "(Lbr/com/xpinc/stock/analysis/insight/data/model/InsightReportPostResponse;)V", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "action", "getAction", "date", "getDate", "imageUrl", "getImageUrl"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InsightReportPosts {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String action;
    private final String date;
    private final String imageUrl;
    private final String title;

    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public InsightReportPosts(br.com.xpinc.stock.analysis.insight.data.model.InsightReportPostResponse r7) {
        /*
            r6 = this;
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r6.<init>()
            java.lang.String r1 = r7.getTitle()
            r2 = 2
            if (r1 != 0) goto L1e
            int r1 = br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightReportPosts.FlutterError
            int r1 = r1 + 31
            int r3 = r1 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightReportPosts.ColorUtils = r3
            int r1 = r1 % r2
            if (r1 == 0) goto L1b
            goto L1d
        L1b:
            int r1 = r2 % r2
        L1d:
            r1 = r0
        L1e:
            r6.title = r1
            br.com.xpinc.stock.analysis.insight.data.model.InsightReportImageResponse r1 = r7.getInfo_xp()
            r3 = 0
            if (r1 == 0) goto L3d
            int r4 = br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightReportPosts.FlutterError
            int r4 = r4 + 55
            int r5 = r4 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightReportPosts.ColorUtils = r5
            int r4 = r4 % r2
            if (r4 != 0) goto L39
            java.lang.String r1 = r1.getLink()
            if (r1 != 0) goto L40
            goto L3d
        L39:
            r1.getLink()
            throw r3
        L3d:
            int r1 = r2 % r2
            r1 = r0
        L40:
            r6.action = r1
            java.lang.String r1 = r7.getDate()
            r6.date = r1
            br.com.xpinc.stock.analysis.insight.data.model.InsightReportImageResponse r7 = r7.getInfo_xp()
            if (r7 == 0) goto L65
            java.lang.String r7 = r7.getImageUrl()
            if (r7 != 0) goto L64
            int r7 = br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightReportPosts.FlutterError
            int r7 = r7 + 11
            int r1 = r7 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightReportPosts.ColorUtils = r1
            int r7 = r7 % r2
            if (r7 != 0) goto L60
            goto L65
        L60:
            r3.hashCode()
            throw r3
        L64:
            r0 = r7
        L65:
            r6.imageUrl = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightReportPosts.<init>(br.com.xpinc.stock.analysis.insight.data.model.InsightReportPostResponse):void");
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getImageUrl() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 53;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.imageUrl;
        int i4 = i2 + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.date;
        int i5 = i2 + 65;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 69;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }
}
