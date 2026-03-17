package br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper;

import br.com.xpinc.stock.analysis.insight.data.model.InsightInfoMoneyNewsResponse;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.InfoMoneyNews;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightContent;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightReportPosts;
import br.com.xpinc.stock.dynamic.data.model.InsightItemVO;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.domain.DynamicComponent;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\u0007\u001a\u00020\n*\u00020\t¢\u0006\u0004\b\u0007\u0010\u000b\u001a\u0019\u0010\u000f\u001a\u00020\u000e*\u00020\u00012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\u0011\u001a\u00020\u000e*\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u000f\u001a\u00020\u000e*\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/analysis/insight/data/model/InsightContentResponse;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightContent;", "ColorUtils", "(Lbr/com/xpinc/stock/analysis/insight/data/model/InsightContentResponse;)Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightContent;", "", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightReportPostResponse;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightReportPosts;", "IsEnabledMessage", "(Ljava/util/List;)Ljava/util/List;", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoMoneyNewsResponse;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InfoMoneyNews;", "(Lbr/com/xpinc/stock/analysis/insight/data/model/InsightInfoMoneyNewsResponse;)Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InfoMoneyNews;", "Ljava/util/Locale;", "p0", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "FlutterError", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightContent;Ljava/util/Locale;)Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightReportPosts;Ljava/util/Locale;)Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InfoMoneyNews;Ljava/util/Locale;)Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class WatchlistDetailMapperKt {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c1 A[PHI: r3
      0x00c1: PHI (r3v35 br.com.xpinc.stock.analysis.insight.data.model.InsightAnalyzeResponse) = 
      (r3v34 br.com.xpinc.stock.analysis.insight.data.model.InsightAnalyzeResponse)
      (r3v38 br.com.xpinc.stock.analysis.insight.data.model.InsightAnalyzeResponse)
     binds: [B:40:0x00bf, B:37:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0154  */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v15, types: [T, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightContent ColorUtils(br.com.xpinc.stock.analysis.insight.data.model.InsightContentResponse r17) {
        /*
            Method dump skipped, instruction units count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper.WatchlistDetailMapperKt.ColorUtils(br.com.xpinc.stock.analysis.insight.data.model.InsightContentResponse):br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightContent");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0037, code lost:
    
        if (r4.hasNext() == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        r1.add(new br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightReportPosts((br.com.xpinc.stock.analysis.insight.data.model.InsightReportPostResponse) r4.next()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
    
        r1 = r1;
        r4 = br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper.WatchlistDetailMapperKt.FlutterError + 19;
        br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper.WatchlistDetailMapperKt.IsEnabledMessageCompanion = r4 % 128;
        r4 = r4 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0054, code lost:
    
        r1 = new java.util.ArrayList();
        r4 = br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper.WatchlistDetailMapperKt.IsEnabledMessageCompanion + 21;
        br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper.WatchlistDetailMapperKt.FlutterError = r4 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0065, code lost:
    
        if ((r4 % 2) != 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0067, code lost:
    
        r4 = 3 / 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0069, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r4 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r4 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        r4 = r4;
        r1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, 10));
        r4 = r4.iterator();
        r2 = br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper.WatchlistDetailMapperKt.FlutterError + 15;
        br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper.WatchlistDetailMapperKt.IsEnabledMessageCompanion = r2 % 128;
        r2 = r2 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.List<br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightReportPosts> IsEnabledMessage(java.util.List<br.com.xpinc.stock.analysis.insight.data.model.InsightReportPostResponse> r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper.WatchlistDetailMapperKt.FlutterError
            int r1 = r1 + 71
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper.WatchlistDetailMapperKt.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L15
            r1 = 42
            int r1 = r1 / 0
            if (r4 == 0) goto L54
            goto L17
        L15:
            if (r4 == 0) goto L54
        L17:
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, r2)
            r1.<init>(r2)
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Iterator r4 = r4.iterator()
            int r2 = br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper.WatchlistDetailMapperKt.FlutterError
            int r2 = r2 + 15
            int r3 = r2 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper.WatchlistDetailMapperKt.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
        L33:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L48
            java.lang.Object r2 = r4.next()
            br.com.xpinc.stock.analysis.insight.data.model.InsightReportPostResponse r2 = (br.com.xpinc.stock.analysis.insight.data.model.InsightReportPostResponse) r2
            br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightReportPosts r3 = new br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightReportPosts
            r3.<init>(r2)
            r1.add(r3)
            goto L33
        L48:
            java.util.List r1 = (java.util.List) r1
            int r4 = br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper.WatchlistDetailMapperKt.FlutterError
            int r4 = r4 + 19
            int r2 = r4 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper.WatchlistDetailMapperKt.IsEnabledMessageCompanion = r2
            int r4 = r4 % r0
            goto L69
        L54:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r1 = r4
            java.util.List r1 = (java.util.List) r1
            int r4 = br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper.WatchlistDetailMapperKt.IsEnabledMessageCompanion
            int r4 = r4 + 21
            int r2 = r4 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper.WatchlistDetailMapperKt.FlutterError = r2
            int r4 = r4 % r0
            if (r4 != 0) goto L69
            r4 = 3
            int r4 = r4 / r4
        L69:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.domain.mapper.WatchlistDetailMapperKt.IsEnabledMessage(java.util.List):java.util.List");
    }

    private static InfoMoneyNews IsEnabledMessage(InsightInfoMoneyNewsResponse insightInfoMoneyNewsResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(insightInfoMoneyNewsResponse, "");
        InfoMoneyNews infoMoneyNews = new InfoMoneyNews(insightInfoMoneyNewsResponse);
        int i2 = FlutterError + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return infoMoneyNews;
    }

    public static final SimpleVO FlutterError(InsightContent insightContent, Locale locale) throws ParseException {
        String str;
        String str2;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(insightContent, "");
        Intrinsics.checkNotNullParameter(locale, "");
        String str3 = new SimpleDateFormat("dd MMM, yyyy", locale).format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).parse(insightContent.getDate()));
        String strColorUtilsCompanion = DynamicComponent.ColorUtils.ColorUtilsCompanion();
        String title = insightContent.getTitle();
        if (title == null) {
            int i2 = FlutterError + 65;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            str = "";
        } else {
            str = title;
        }
        String date = insightContent.getDate();
        Intrinsics.checkNotNull(str3);
        String img = insightContent.getImg();
        if (img == null) {
            int i4 = FlutterError + 121;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
            str2 = "";
        } else {
            str2 = img;
        }
        return new SimpleVO(strColorUtilsCompanion, null, new InsightItemVO(str, "", date, str3, str2, insightContent.getLink()));
    }

    public static final SimpleVO IsEnabledMessageCompanion(InsightReportPosts insightReportPosts, Locale locale) throws ParseException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(insightReportPosts, "");
        Intrinsics.checkNotNullParameter(locale, "");
        String str = new SimpleDateFormat("dd MMM, yyyy", locale).format(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).parse(insightReportPosts.getDate()));
        String strColorUtilsCompanion = DynamicComponent.ColorUtilsCompanion.ColorUtilsCompanion();
        String title = insightReportPosts.getTitle();
        String date = insightReportPosts.getDate();
        Intrinsics.checkNotNull(str);
        SimpleVO simpleVO = new SimpleVO(strColorUtilsCompanion, null, new InsightItemVO(title, "", date, str, insightReportPosts.getImageUrl(), insightReportPosts.getAction()));
        int i2 = IsEnabledMessageCompanion + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return simpleVO;
    }

    public static final SimpleVO FlutterError(InfoMoneyNews infoMoneyNews, Locale locale) throws ParseException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(infoMoneyNews, "");
        Intrinsics.checkNotNullParameter(locale, "");
        String str = new SimpleDateFormat("dd MMM, yyyy", locale).format(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", locale).parse(infoMoneyNews.getDate()));
        String strColorUtilsCompanion = DynamicComponent.ColorUtilsCompanion.ColorUtilsCompanion();
        String title = infoMoneyNews.getTitle();
        String summary = infoMoneyNews.getSummary();
        String date = infoMoneyNews.getDate();
        Intrinsics.checkNotNull(str);
        Object obj = null;
        SimpleVO simpleVO = new SimpleVO(strColorUtilsCompanion, null, new InsightItemVO(title, summary, date, str, infoMoneyNews.getImageUrl(), infoMoneyNews.getAction()));
        int i2 = IsEnabledMessageCompanion + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return simpleVO;
        }
        obj.hashCode();
        throw null;
    }
}
