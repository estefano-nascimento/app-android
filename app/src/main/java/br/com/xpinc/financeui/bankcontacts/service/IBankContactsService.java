package br.com.xpinc.financeui.bankcontacts.service;

import br.com.xpinc.financeui.bankcontacts.service.model.BankContactResponse;
import br.com.xpinc.financeui.bankcontacts.service.model.BeneficiaryLimitResponse;
import br.com.xpinc.financeui.bankcontacts.service.model.ProductFilterEnum;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010\u0003\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00100\u00042\u0006\u0010\u0003\u001a\u00020\tH&¢\u0006\u0004\b\u0007\u0010\f"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/service/IBankContactsService;", "", "Lbr/com/xpinc/financeui/bankcontacts/service/model/ProductFilterEnum;", "p0", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/financeui/bankcontacts/service/model/BankContactResponse;", "ColorUtilsCompanion", "(Lbr/com/xpinc/financeui/bankcontacts/service/model/ProductFilterEnum;)Lio/reactivex/Single;", "", "", "FlutterError", "(Ljava/lang/String;)Lio/reactivex/Single;", "p1", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/financeui/bankcontacts/service/model/BeneficiaryLimitResponse;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IBankContactsService {
    Single<Boolean> ColorUtils(String p0, String p1);

    Single<List<BankContactResponse>> ColorUtilsCompanion(ProductFilterEnum p0);

    Single<BeneficiaryLimitResponse> ColorUtilsCompanion(String p0);

    Single<Boolean> FlutterError(String p0);
}
