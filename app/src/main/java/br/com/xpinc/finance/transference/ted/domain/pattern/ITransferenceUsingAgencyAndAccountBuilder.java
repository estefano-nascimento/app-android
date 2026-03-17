package br.com.xpinc.finance.transference.ted.domain.pattern;

import br.com.xpinc.finance.service.core.model.AntifraudRequest;
import br.com.xpinc.finance.transference.service.model.TedUsingAgencyAndAccountFlutter;
import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Request;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.AccountType;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\f\u0010\u000bJ\u0019\u0010\r\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\tH&¢\u0006\u0004\b\u000e\u0010\u000bJ\u0017\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\tH&¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\tH&¢\u0006\u0004\b\u000f\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0010H&¢\u0006\u0004\b\r\u0010\u0011J\u0017\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0012H&¢\u0006\u0004\b\u0004\u0010\u0013J\u000f\u0010\u000e\u001a\u00020\tH&¢\u0006\u0004\b\u000e\u0010\u0014J\u000f\u0010\u0004\u001a\u00020\u0015H&¢\u0006\u0004\b\u0004\u0010\u0016J\u0019\u0010\u0007\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0017J\u0019\u0010\r\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0018H&¢\u0006\u0004\b\r\u0010\u0019J\u0017\u0010\r\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0012H&¢\u0006\u0004\b\r\u0010\u0013J\u0017\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\tH&¢\u0006\u0004\b\u001a\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\u001bH&¢\u0006\u0004\b\u000f\u0010\u001c"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "", "", "p0", "ColorUtils", "(D)Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/AccountType;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/AccountType;)Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "", "Messages_gKt", "(Ljava/lang/String;)Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "ToggleMessageCompanion", "IsEnabledMessage", "FlutterError", "ColorUtilsCompanion", "", "(J)Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "", "(Z)Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Request;", "()Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Request;", "()D", "Lbr/com/xpinc/finance/service/core/model/AntifraudRequest;", "(Lbr/com/xpinc/finance/service/core/model/AntifraudRequest;)Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "WakelockPlusApi", "Lbr/com/xpinc/finance/transference/service/model/TedUsingAgencyAndAccountFlutter;", "()Lbr/com/xpinc/finance/transference/service/model/TedUsingAgencyAndAccountFlutter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ITransferenceUsingAgencyAndAccountBuilder {
    TransferenceUsingAgencyAndAccountV2Request ColorUtils();

    ITransferenceUsingAgencyAndAccountBuilder ColorUtils(double p0);

    ITransferenceUsingAgencyAndAccountBuilder ColorUtils(String p0);

    ITransferenceUsingAgencyAndAccountBuilder ColorUtils(boolean p0);

    TedUsingAgencyAndAccountFlutter ColorUtilsCompanion();

    ITransferenceUsingAgencyAndAccountBuilder ColorUtilsCompanion(double p0);

    ITransferenceUsingAgencyAndAccountBuilder ColorUtilsCompanion(String p0);

    ITransferenceUsingAgencyAndAccountBuilder FlutterError(String p0);

    String FlutterError();

    ITransferenceUsingAgencyAndAccountBuilder IsEnabledMessage(long p0);

    ITransferenceUsingAgencyAndAccountBuilder IsEnabledMessage(AntifraudRequest p0);

    ITransferenceUsingAgencyAndAccountBuilder IsEnabledMessage(String p0);

    ITransferenceUsingAgencyAndAccountBuilder IsEnabledMessage(boolean p0);

    double IsEnabledMessageCompanion();

    ITransferenceUsingAgencyAndAccountBuilder IsEnabledMessageCompanion(AccountType p0);

    ITransferenceUsingAgencyAndAccountBuilder IsEnabledMessageCompanion(String p0);

    ITransferenceUsingAgencyAndAccountBuilder Messages_gKt(String p0);

    ITransferenceUsingAgencyAndAccountBuilder ToggleMessageCompanion(String p0);

    ITransferenceUsingAgencyAndAccountBuilder WakelockPlusApi(String p0);
}
