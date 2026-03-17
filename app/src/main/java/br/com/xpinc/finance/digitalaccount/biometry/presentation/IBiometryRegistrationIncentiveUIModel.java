package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveVO;
import br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO;
import br.com.xpinc.finance.navigations.deeplinks.home.InvestmentAccountWithDigitalAccountDeeplink;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/IBiometryRegistrationIncentiveUIModel;", "", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveVO;", "FlutterError", "()Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveVO;", "ToggleMessage", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtils", "Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO;", "ColorUtilsCompanion", "()Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO;", "Lbr/com/xpinc/finance/navigations/deeplinks/home/InvestmentAccountWithDigitalAccountDeeplink;", "WakelockPlusApi", "()Lbr/com/xpinc/finance/navigations/deeplinks/home/InvestmentAccountWithDigitalAccountDeeplink;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IBiometryRegistrationIncentiveUIModel {
    BiometryRegistrationIncentiveVO ColorUtils();

    SomaAlertVO ColorUtilsCompanion();

    BiometryRegistrationIncentiveVO FlutterError();

    BiometryRegistrationIncentiveVO IsEnabledMessage();

    BiometryRegistrationIncentiveVO IsEnabledMessageCompanion();

    BiometryRegistrationIncentiveVO ToggleMessage();

    InvestmentAccountWithDigitalAccountDeeplink WakelockPlusApi();
}
