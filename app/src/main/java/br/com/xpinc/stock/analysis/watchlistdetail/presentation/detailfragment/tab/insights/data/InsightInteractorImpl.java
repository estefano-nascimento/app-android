package br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.data;

import br.com.xpinc.stock.analysis.insight.data.InsightsRepository;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightContent;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001d"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/data/InsightInteractorImpl;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/data/InsightInteractor;", "Lbr/com/xpinc/stock/analysis/insight/data/InsightsRepository;", "p0", "Ljava/util/Locale;", "p1", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightContent;", "p2", "", "p3", "<init>", "(Lbr/com/xpinc/stock/analysis/insight/data/InsightsRepository;Ljava/util/Locale;Lio/reactivex/subjects/BehaviorSubject;Z)V", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "", "FlutterError", "(Ljava/lang/String;)Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/stock/analysis/insight/data/InsightsRepository;", "Ljava/util/Locale;", "ColorUtils", "Lio/reactivex/subjects/BehaviorSubject;", "IsEnabledMessageCompanion", "Z", "Ljava/util/ArrayList;", "Ljava/util/ArrayList;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InsightInteractorImpl implements InsightInteractor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final BehaviorSubject<InsightContent> IsEnabledMessageCompanion;
    private final boolean ColorUtilsCompanion;
    private final Locale FlutterError;
    private final InsightsRepository IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ArrayList<SimpleVO> ColorUtils;

    @Inject
    public InsightInteractorImpl(InsightsRepository insightsRepository, Locale locale, @Named(IsEnabledMessage = "PublisherSubjectInsight") BehaviorSubject<InsightContent> behaviorSubject, @Named(IsEnabledMessage = "IsNews") boolean z) {
        Intrinsics.checkNotNullParameter(insightsRepository, "");
        Intrinsics.checkNotNullParameter(locale, "");
        Intrinsics.checkNotNullParameter(behaviorSubject, "");
        this.IsEnabledMessage = insightsRepository;
        this.FlutterError = locale;
        this.IsEnabledMessageCompanion = behaviorSubject;
        this.ColorUtilsCompanion = z;
        this.ColorUtils = new ArrayList<>();
    }

    private static final List ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (List) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i3 = 16 / 0;
        return list;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.data.InsightInteractor
    public final Single<List<SimpleVO>> ColorUtilsCompanion() {
        int i = 2 % 2;
        BehaviorSubject<InsightContent> behaviorSubject = this.IsEnabledMessageCompanion;
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.data.InsightInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 11;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    InsightInteractorImpl.ColorUtils(this.IsEnabledMessage, (InsightContent) obj);
                    throw null;
                }
                List listColorUtils = InsightInteractorImpl.ColorUtils(this.IsEnabledMessage, (InsightContent) obj);
                int i4 = IsEnabledMessageCompanion + 59;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 11 / 0;
                }
                return listColorUtils;
            }
        };
        Single<List<SimpleVO>> singleFirstOrError = behaviorSubject.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.data.InsightInteractorImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 35;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return InsightInteractorImpl.IsEnabledMessage(function12, obj);
                }
                InsightInteractorImpl.IsEnabledMessage(function12, obj);
                throw null;
            }
        }).firstOrError();
        Intrinsics.checkNotNullExpressionValue(singleFirstOrError, "");
        int i2 = WakelockPlusApi + 5;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return singleFirstOrError;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.util.List IsEnabledMessageCompanion(br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.data.InsightInteractorImpl r6, br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightContent r7) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.data.InsightInteractorImpl.IsEnabledMessageCompanion(br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.data.InsightInteractorImpl, br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightContent):java.util.List");
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.data.InsightInteractor
    public final String FlutterError(String p0) {
        String str;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.ColorUtilsCompanion) {
            int i4 = ToggleMessage + 97;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            str = "link-lista-noticias";
        } else {
            str = "link-lista-analises";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(p0);
        sb.append("?&utm_source=app-android&utm_campaign=fluxo-renda-variavel&utm_medium=");
        sb.append(str);
        return sb.toString();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/data/InsightInteractorImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ToggleMessageCompanion + 11;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ List ColorUtils(InsightInteractorImpl insightInteractorImpl, InsightContent insightContent) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        List listIsEnabledMessageCompanion = IsEnabledMessageCompanion(insightInteractorImpl, insightContent);
        int i4 = ToggleMessage + 89;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 41 / 0;
        }
        return listIsEnabledMessageCompanion;
    }

    public static /* synthetic */ List IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        List listColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 71 / 0;
        }
        int i5 = ToggleMessage + 103;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 21 / 0;
        }
        return listColorUtilsCompanion;
    }
}
