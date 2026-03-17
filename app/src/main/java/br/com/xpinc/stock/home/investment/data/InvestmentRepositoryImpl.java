package br.com.xpinc.stock.home.investment.data;

import br.com.xpinc.stock.home.investment.data.model.InvestmentListsResponse;
import br.com.xpinc.stock.home.investment.domain.model.InvestmentLists;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/home/investment/data/InvestmentRepositoryImpl;", "Lbr/com/xpinc/stock/home/investment/data/InvestmentRepository;", "Lbr/com/xpinc/stock/home/investment/data/InvestmentService;", "p0", "<init>", "(Lbr/com/xpinc/stock/home/investment/data/InvestmentService;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/home/investment/domain/model/InvestmentLists;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/home/investment/data/InvestmentService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentRepositoryImpl implements InvestmentRepository {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final InvestmentService ColorUtilsCompanion;

    @Inject
    public InvestmentRepositoryImpl(InvestmentService investmentService) {
        Intrinsics.checkNotNullParameter(investmentService, "");
        this.ColorUtilsCompanion = investmentService;
    }

    private static final InvestmentLists ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        InvestmentLists investmentLists = (InvestmentLists) function1.invoke(obj);
        int i4 = ColorUtils + 61;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 94 / 0;
        }
        return investmentLists;
    }

    private static final InvestmentLists FlutterError(InvestmentListsResponse investmentListsResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(investmentListsResponse, "");
        InvestmentLists domain = investmentListsResponse.toDomain();
        int i4 = IsEnabledMessage + 41;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return domain;
    }

    @Override // br.com.xpinc.stock.home.investment.data.InvestmentRepository
    public final Single<InvestmentLists> ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        Single<InvestmentListsResponse> singleIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.home.investment.data.InvestmentRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 67;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                InvestmentLists investmentListsColorUtils = InvestmentRepositoryImpl.ColorUtils((InvestmentListsResponse) obj);
                if (i4 == 0) {
                    int i5 = 21 / 0;
                }
                return investmentListsColorUtils;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.stock.home.investment.data.InvestmentRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 87;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return InvestmentRepositoryImpl.FlutterError(function12, obj);
                }
                InvestmentRepositoryImpl.FlutterError(function12, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 5 / 0;
        }
        return map;
    }

    public static /* synthetic */ InvestmentLists FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        InvestmentLists investmentListsColorUtils = ColorUtils(function1, obj);
        int i4 = IsEnabledMessage + 101;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return investmentListsColorUtils;
    }

    public static /* synthetic */ InvestmentLists ColorUtils(InvestmentListsResponse investmentListsResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        InvestmentLists investmentListsFlutterError = FlutterError(investmentListsResponse);
        int i4 = ColorUtils + 13;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return investmentListsFlutterError;
    }
}
