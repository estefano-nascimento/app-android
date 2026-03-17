package br.com.xpinc.finance.digitalaccount.service;

import br.com.xpinc.finance.digitalaccount.service.model.BannerResponse;
import br.com.xpinc.finance.digitalaccount.service.model.CanReactivateResponse;
import br.com.xpinc.finance.digitalaccount.service.model.DigitalAccountDataResponse;
import br.com.xpinc.finance.digitalaccount.service.model.FinanceNavigationResponse;
import br.com.xpinc.finance.digitalaccount.service.model.IsFlutterHomeAvailableResponse;
import br.com.xpinc.finance.digitalaccount.service.model.LastTransactionsResponse;
import br.com.xpinc.finance.digitalaccount.service.model.OverdraftResponse;
import br.com.xpinc.finance.digitalaccount.service.model.PortabilityWidgetDataResponse;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002H&¢\u0006\u0004\b\u0007\u0010\u0005J\u001b\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0002H&¢\u0006\u0004\b\n\u0010\u0005J\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002H&¢\u0006\u0004\b\f\u0010\u0005J\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002H&¢\u0006\u0004\b\u000e\u0010\u0005J\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002H&¢\u0006\u0004\b\u0010\u0010\u0005J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002H&¢\u0006\u0004\b\u0012\u0010\u0005J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0002H&¢\u0006\u0004\b\u0014\u0010\u0005"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsResponse;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "Lbr/com/xpinc/finance/digitalaccount/service/model/BannerResponse;", "ColorUtils", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountDataResponse;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/digitalaccount/service/model/FinanceNavigationResponse;", "IsEnabledMessage", "Lbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetDataResponse;", "ToggleMessageCompanion", "Lbr/com/xpinc/finance/digitalaccount/service/model/CanReactivateResponse;", "FlutterError", "Lbr/com/xpinc/finance/digitalaccount/service/model/OverdraftResponse;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/finance/digitalaccount/service/model/IsFlutterHomeAvailableResponse;", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IDigitalAccountRequestHandler {
    Single<BannerResponse> ColorUtils();

    Single<XPDigitalAccountBody<DigitalAccountDataResponse>> ColorUtilsCompanion();

    Single<CanReactivateResponse> FlutterError();

    Single<FinanceNavigationResponse> IsEnabledMessage();

    Single<LastTransactionsResponse> IsEnabledMessageCompanion();

    Single<IsFlutterHomeAvailableResponse> Messages_gKt();

    Single<PortabilityWidgetDataResponse> ToggleMessageCompanion();

    Single<OverdraftResponse> WakelockPlusApiCompanion();
}
