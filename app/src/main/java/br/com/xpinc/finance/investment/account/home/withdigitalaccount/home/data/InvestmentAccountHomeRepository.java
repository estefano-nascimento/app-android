package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.data;

import br.com.xpinc.finance.investmentaccount.service.IInvestmentAccountRequestHandler;
import br.com.xpinc.finance.investmentaccount.service.model.DigitalAccountDataResponse;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/data/InvestmentAccountHomeRepository;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/data/IInvestmentAccountHomeRepository;", "Lbr/com/xpinc/finance/investmentaccount/service/IInvestmentAccountRequestHandler;", "p0", "<init>", "(Lbr/com/xpinc/finance/investmentaccount/service/IInvestmentAccountRequestHandler;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/investmentaccount/service/model/DigitalAccountDataResponse;", "ColorUtils", "()Lio/reactivex/Single;", "Lbr/com/xpinc/finance/investmentaccount/service/IInvestmentAccountRequestHandler;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomeRepository implements IInvestmentAccountHomeRepository {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IInvestmentAccountRequestHandler ColorUtilsCompanion;

    @Inject
    public InvestmentAccountHomeRepository(IInvestmentAccountRequestHandler iInvestmentAccountRequestHandler) {
        Intrinsics.checkNotNullParameter(iInvestmentAccountRequestHandler, "");
        this.ColorUtilsCompanion = iInvestmentAccountRequestHandler;
    }

    private static final DigitalAccountDataResponse ColorUtilsCompanion(XPDigitalAccountBody xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        DigitalAccountDataResponse digitalAccountDataResponse = (DigitalAccountDataResponse) xPDigitalAccountBody.getResult();
        int i3 = ColorUtilsCompanion + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return digitalAccountDataResponse;
    }

    private static final DigitalAccountDataResponse FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        DigitalAccountDataResponse digitalAccountDataResponse = (DigitalAccountDataResponse) function1.invoke(obj);
        int i4 = FlutterError + 61;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountDataResponse;
    }

    @Override // br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.data.IInvestmentAccountHomeRepository
    public final Single<DigitalAccountDataResponse> ColorUtils() {
        int i = 2 % 2;
        Single<XPDigitalAccountBody<DigitalAccountDataResponse>> singleIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.data.InvestmentAccountHomeRepository$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 85;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountDataResponse digitalAccountDataResponseFlutterError = InvestmentAccountHomeRepository.FlutterError((XPDigitalAccountBody) obj);
                int i5 = IsEnabledMessageCompanion + 37;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return digitalAccountDataResponseFlutterError;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.data.InvestmentAccountHomeRepository$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 111;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountDataResponse digitalAccountDataResponseColorUtils = InvestmentAccountHomeRepository.ColorUtils(function1, obj);
                int i5 = IsEnabledMessage + 47;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return digitalAccountDataResponseColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ DigitalAccountDataResponse ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountDataResponse digitalAccountDataResponseFlutterError = FlutterError(function1, obj);
        if (i3 != 0) {
            int i4 = 79 / 0;
        }
        int i5 = FlutterError + 39;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return digitalAccountDataResponseFlutterError;
    }

    public static /* synthetic */ DigitalAccountDataResponse FlutterError(XPDigitalAccountBody xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountDataResponse digitalAccountDataResponseColorUtilsCompanion = ColorUtilsCompanion(xPDigitalAccountBody);
        if (i3 == 0) {
            int i4 = 54 / 0;
        }
        return digitalAccountDataResponseColorUtilsCompanion;
    }
}
