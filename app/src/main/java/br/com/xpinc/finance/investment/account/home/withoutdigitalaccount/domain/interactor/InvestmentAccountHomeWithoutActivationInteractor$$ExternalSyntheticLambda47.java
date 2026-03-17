package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.interactor;

import android.content.Context;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeResult;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda47 implements Function {
    private static int ColorUtils = 1;
    public static int ColorUtilsCompanion;
    public static int FlutterError;
    private static int IsEnabledMessage;
    public final /* synthetic */ Function1 IsEnabledMessageCompanion;

    public static int FlutterError() {
        int i = FlutterError;
        int i2 = i % 6251472;
        FlutterError = i + 1;
        if (i2 != 0) {
            return ColorUtilsCompanion;
        }
        int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().densityDpi;
        ColorUtilsCompanion = i3;
        return i3;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            InvestmentAccountHomeWithoutActivationInteractor.ICustomTabsService_Parcel(this.IsEnabledMessageCompanion, obj);
            throw null;
        }
        InvestmentHomeResult investmentHomeResultICustomTabsService_Parcel = InvestmentAccountHomeWithoutActivationInteractor.ICustomTabsService_Parcel(this.IsEnabledMessageCompanion, obj);
        int i3 = ColorUtils + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return investmentHomeResultICustomTabsService_Parcel;
    }

    public /* synthetic */ InvestmentAccountHomeWithoutActivationInteractor$$ExternalSyntheticLambda47(Function1 function1) {
        this.IsEnabledMessageCompanion = function1;
    }
}
