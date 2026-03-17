package br.com.xpinc.finance.investmentaccount.service;

import br.com.xpinc.finance.investmentaccount.service.api.InvestmentAccountService;
import br.com.xpinc.finance.investmentaccount.service.model.DigitalAccountDataResponse;
import br.com.xpinc.finance.service.core.mapper.XPFinanceBodyExtKt;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountResponse;
import br.com.xpinc.finance.service.core.request.RequestHandler;
import com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/investmentaccount/service/InvestmentAccountRequestHandler;", "Lbr/com/xpinc/finance/investmentaccount/service/IInvestmentAccountRequestHandler;", "Lbr/com/xpinc/finance/investmentaccount/service/api/InvestmentAccountService;", "p0", "<init>", "(Lbr/com/xpinc/finance/investmentaccount/service/api/InvestmentAccountService;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/investmentaccount/service/model/DigitalAccountDataResponse;", "IsEnabledMessage", "()Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/investmentaccount/service/api/InvestmentAccountService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountRequestHandler implements IInvestmentAccountRequestHandler {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final InvestmentAccountService ColorUtilsCompanion;

    public InvestmentAccountRequestHandler(InvestmentAccountService investmentAccountService) {
        Intrinsics.checkNotNullParameter(investmentAccountService, "");
        this.ColorUtilsCompanion = investmentAccountService;
    }

    private static final XPDigitalAccountBody IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) function1.invoke(obj);
        int i4 = ColorUtils + 121;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return xPDigitalAccountBody;
    }

    private static final XPDigitalAccountBody IsEnabledMessageCompanion(XPDigitalAccountResponse xPDigitalAccountResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDigitalAccountResponse, "");
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) XPFinanceBodyExtKt.ColorUtilsCompanion(new Object[]{xPDigitalAccountResponse}, 965167081, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -965167081);
        int i4 = IsEnabledMessageCompanion + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return xPDigitalAccountBody;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.investmentaccount.service.IInvestmentAccountRequestHandler
    public final Single<XPDigitalAccountBody<DigitalAccountDataResponse>> IsEnabledMessage() {
        int i = 2 % 2;
        RequestHandler.Companion companion = RequestHandler.INSTANCE;
        Single singleIsEnabledMessage = RequestHandler.Companion.IsEnabledMessage(this.ColorUtilsCompanion.FlutterError()).IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investmentaccount.service.InvestmentAccountRequestHandler$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 73;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                XPDigitalAccountBody xPDigitalAccountBodyFlutterError = InvestmentAccountRequestHandler.FlutterError((XPDigitalAccountResponse) obj);
                if (i4 == 0) {
                    int i5 = 29 / 0;
                }
                return xPDigitalAccountBodyFlutterError;
            }
        };
        Single<XPDigitalAccountBody<DigitalAccountDataResponse>> map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.finance.investmentaccount.service.InvestmentAccountRequestHandler$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 65;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                XPDigitalAccountBody xPDigitalAccountBodyFlutterError = InvestmentAccountRequestHandler.FlutterError(function1, obj);
                int i5 = IsEnabledMessage + 31;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return xPDigitalAccountBodyFlutterError;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ XPDigitalAccountBody FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPDigitalAccountBody xPDigitalAccountBodyIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = ColorUtils + 97;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 18 / 0;
        }
        return xPDigitalAccountBodyIsEnabledMessage;
    }

    public static /* synthetic */ XPDigitalAccountBody FlutterError(XPDigitalAccountResponse xPDigitalAccountResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPDigitalAccountBody xPDigitalAccountBodyIsEnabledMessageCompanion = IsEnabledMessageCompanion(xPDigitalAccountResponse);
        int i4 = ColorUtils + 19;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return xPDigitalAccountBodyIsEnabledMessageCompanion;
    }
}
