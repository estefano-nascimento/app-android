package br.com.xpinc.stock.analysis.insight.data;

import br.com.xp.shared.viewmodel.SafeObserver;
import br.com.xpinc.stock.analysis.insight.data.model.InsightContentResponse;
import br.com.xpinc.stock.analysis.insight.data.model.InsightSearchResponse;
import br.com.xpinc.stock.analysis.insight.data.service.InsightsContentService;
import br.com.xpinc.stock.analysis.insight.data.service.InsightsService;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\t2\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000b\u0010\u000eR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/analysis/insight/data/InsightsRepositoryImpl;", "Lbr/com/xpinc/stock/analysis/insight/data/InsightsRepository;", "Lbr/com/xpinc/stock/analysis/insight/data/service/InsightsService;", "p0", "Lbr/com/xpinc/stock/analysis/insight/data/service/InsightsContentService;", "p1", "<init>", "(Lbr/com/xpinc/stock/analysis/insight/data/service/InsightsService;Lbr/com/xpinc/stock/analysis/insight/data/service/InsightsContentService;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/analysis/insight/data/model/InsightContentResponse;", "ColorUtilsCompanion", "(I)Lio/reactivex/Single;", "", "(Ljava/lang/String;)Lio/reactivex/Single;", "FlutterError", "Lbr/com/xpinc/stock/analysis/insight/data/service/InsightsService;", "Lbr/com/xpinc/stock/analysis/insight/data/service/InsightsContentService;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InsightsRepositoryImpl implements InsightsRepository {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final InsightsContentService IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final InsightsService ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = ~(i | i6);
        int i11 = i9 | i10;
        int i12 = ~i;
        int i13 = i9 | (~(i12 | i2)) | i10;
        int i14 = (~(i6 | i | i2)) | (~(i7 | i12 | i8));
        int i15 = i + i2 + i5 + (1322235619 * i3) + (440487356 * i4);
        int i16 = i15 * i15;
        int i17 = (((-1102165783) * i) - 2100690944) + ((-281430247) * i2) + ((-820735536) * i11) + (i13 * 410367768) + (410367768 * i14) + ((-691798016) * i5) + ((-942931968) * i3) + ((-1410334720) * i4) + (1251606528 * i16);
        int i18 = (i * 157034417) + 1376579869 + (i2 * 157036385) + (i11 * (-1968)) + (i13 * 984) + (i14 * 984) + (i5 * 157035401) + (i3 * (-982187909)) + (i4 * (-1869533796)) + (i16 * (-899022848));
        return i17 + ((i18 * i18) * (-511311872)) != 1 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public InsightsRepositoryImpl(InsightsService insightsService, InsightsContentService insightsContentService) {
        Intrinsics.checkNotNullParameter(insightsService, "");
        Intrinsics.checkNotNullParameter(insightsContentService, "");
        this.ColorUtilsCompanion = insightsService;
        this.IsEnabledMessage = insightsContentService;
    }

    private static final InsightContentResponse IsEnabledMessageCompanion(Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        InsightContentResponse insightContentResponse = new InsightContentResponse(null, null, null, null, null, null, 63, null);
        int i2 = IsEnabledMessage + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return insightContentResponse;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.insight.data.InsightsRepository
    public final Single<InsightContentResponse> ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        Single<InsightContentResponse> singleOnErrorReturn = this.IsEnabledMessage.ColorUtils(String.valueOf(p0)).onErrorReturn(new Function() { // from class: br.com.xpinc.stock.analysis.insight.data.InsightsRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 53;
                IsEnabledMessage = i3 % 128;
                Throwable th = (Throwable) obj;
                if (i3 % 2 != 0) {
                    InsightsRepositoryImpl.ColorUtils(th);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                InsightContentResponse insightContentResponseColorUtils = InsightsRepositoryImpl.ColorUtils(th);
                int i4 = ColorUtils + 69;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return insightContentResponseColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorReturn, "");
        int i2 = IsEnabledMessage + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return singleOnErrorReturn;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Throwable th = (Throwable) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        List listEmptyList = CollectionsKt.emptyList();
        int i4 = ColorUtils + 85;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return listEmptyList;
    }

    private static final Integer IsEnabledMessage(Function1 function1, Object obj) {
        Integer num;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            num = (Integer) function1.invoke(obj);
            int i3 = 43 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            num = (Integer) function1.invoke(obj);
        }
        int i4 = IsEnabledMessage + 47;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 94 / 0;
        }
        return num;
    }

    @Override // br.com.xpinc.stock.analysis.insight.data.InsightsRepository
    public final Single<Integer> ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<List<InsightSearchResponse>> singleOnErrorReturn = this.ColorUtilsCompanion.IsEnabledMessage(p0).onErrorReturn(new Function() { // from class: br.com.xpinc.stock.analysis.insight.data.InsightsRepositoryImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 23;
                IsEnabledMessage = i3 % 128;
                Throwable th = (Throwable) obj;
                if (i3 % 2 == 0) {
                    return InsightsRepositoryImpl.ColorUtilsCompanion(th);
                }
                InsightsRepositoryImpl.ColorUtilsCompanion(th);
                throw null;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.insight.data.InsightsRepositoryImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 97;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Integer num = (Integer) InsightsRepositoryImpl.ColorUtilsCompanion(518739193, -518739193, SafeObserver.ColorUtils(), new Object[]{(List) obj}, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), SafeObserver.ColorUtils());
                int i5 = IsEnabledMessageCompanion + 75;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return num;
            }
        };
        Single map = singleOnErrorReturn.map(new Function() { // from class: br.com.xpinc.stock.analysis.insight.data.InsightsRepositoryImpl$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 103;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Integer numColorUtils = InsightsRepositoryImpl.ColorUtils(function1, obj);
                int i5 = IsEnabledMessageCompanion + 109;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return numColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.lang.Integer ColorUtilsCompanion(java.util.List r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.insight.data.InsightsRepositoryImpl.ColorUtils
            int r1 = r1 + 1
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.insight.data.InsightsRepositoryImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1d
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            r1 = r3
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L36
            goto L2b
        L1d:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            r1 = r3
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ 1
            if (r1 == 0) goto L36
        L2b:
            java.lang.Object r3 = kotlin.collections.CollectionsKt.first(r3)
            br.com.xpinc.stock.analysis.insight.data.model.InsightSearchResponse r3 = (br.com.xpinc.stock.analysis.insight.data.model.InsightSearchResponse) r3
            java.lang.Integer r3 = r3.getId()
            goto L3b
        L36:
            r3 = -1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
        L3b:
            int r1 = br.com.xpinc.stock.analysis.insight.data.InsightsRepositoryImpl.IsEnabledMessage
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.insight.data.InsightsRepositoryImpl.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L47
            return r3
        L47:
            r3 = 0
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.insight.data.InsightsRepositoryImpl.ColorUtilsCompanion(java.util.List):java.lang.Integer");
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        List list = (List) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(list);
        }
        ColorUtilsCompanion(list);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final List FlutterError(Throwable th) {
        return (List) ColorUtilsCompanion(1324469481, -1324469480, SafeObserver.ColorUtils(), new Object[]{th}, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), SafeObserver.ColorUtils());
    }

    public static /* synthetic */ List ColorUtilsCompanion(Throwable th) {
        List list;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            list = (List) ColorUtilsCompanion(1324469481, -1324469480, SafeObserver.ColorUtils(), new Object[]{th}, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), SafeObserver.ColorUtils());
            int i3 = 8 / 0;
        } else {
            list = (List) ColorUtilsCompanion(1324469481, -1324469480, SafeObserver.ColorUtils(), new Object[]{th}, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), SafeObserver.ColorUtils());
        }
        int i4 = ColorUtils + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public static /* synthetic */ Integer IsEnabledMessageCompanion(List list) {
        return (Integer) ColorUtilsCompanion(518739193, -518739193, SafeObserver.ColorUtils(), new Object[]{list}, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), SafeObserver.ColorUtils());
    }

    public static /* synthetic */ Integer ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(function1, obj);
        }
        IsEnabledMessage(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ InsightContentResponse ColorUtils(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        InsightContentResponse insightContentResponseIsEnabledMessageCompanion = IsEnabledMessageCompanion(th);
        int i4 = IsEnabledMessage + 11;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return insightContentResponseIsEnabledMessageCompanion;
    }
}
