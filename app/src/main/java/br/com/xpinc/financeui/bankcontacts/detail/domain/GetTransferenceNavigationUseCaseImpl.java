package br.com.xpinc.financeui.bankcontacts.detail.domain;

import br.com.xpinc.finance.financecomponents.allowlist.transference.ITEDFeatureFlag;
import br.com.xpinc.finance.navigations.model.bankcontacts.model.TransactionOptions;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.TransferenceNavigationEnum;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/domain/GetTransferenceNavigationUseCaseImpl;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IGetTransferenceNavigationUseCase;", "Lbr/com/xpinc/finance/financecomponents/allowlist/transference/ITEDFeatureFlag;", "p0", "<init>", "(Lbr/com/xpinc/finance/financecomponents/allowlist/transference/ITEDFeatureFlag;)V", "", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/TransactionOptions;", "", "p1", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/TransferenceNavigationEnum;", "ColorUtils", "(Ljava/util/List;J)Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/TransferenceNavigationEnum;", "ColorUtilsCompanion", "()Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/TransferenceNavigationEnum;", "IsEnabledMessage", "Lbr/com/xpinc/finance/financecomponents/allowlist/transference/ITEDFeatureFlag;", "IsEnabledMessageCompanion", "J"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GetTransferenceNavigationUseCaseImpl implements IGetTransferenceNavigationUseCase {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final ITEDFeatureFlag IsEnabledMessage;
    private final long IsEnabledMessageCompanion;

    @Inject
    public GetTransferenceNavigationUseCaseImpl(ITEDFeatureFlag iTEDFeatureFlag) {
        Intrinsics.checkNotNullParameter(iTEDFeatureFlag, "");
        this.IsEnabledMessage = iTEDFeatureFlag;
        this.IsEnabledMessageCompanion = 33264668L;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.detail.domain.IGetTransferenceNavigationUseCase
    public final TransferenceNavigationEnum ColorUtils(List<? extends TransactionOptions> p0, long p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!p0.contains(TransactionOptions.XP)) {
            if (!p0.contains(TransactionOptions.PIX)) {
                return ColorUtilsCompanion();
            }
            int i2 = ColorUtilsCompanion + 107;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return TransferenceNavigationEnum.TO_PIX;
        }
        int i4 = ColorUtilsCompanion + 21;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p1 != this.IsEnabledMessageCompanion) {
            return ColorUtilsCompanion();
        }
        TransferenceNavigationEnum transferenceNavigationEnum = TransferenceNavigationEnum.TO_TEF;
        int i5 = FlutterError + 99;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return transferenceNavigationEnum;
    }

    private final TransferenceNavigationEnum ColorUtilsCompanion() {
        TransferenceNavigationEnum transferenceNavigationEnum;
        int i = 2 % 2;
        if (!this.IsEnabledMessage.FlutterError()) {
            transferenceNavigationEnum = TransferenceNavigationEnum.TO_PIX;
        } else {
            int i2 = ColorUtilsCompanion + 89;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                TransferenceNavigationEnum transferenceNavigationEnum2 = TransferenceNavigationEnum.TO_TED;
                throw null;
            }
            transferenceNavigationEnum = TransferenceNavigationEnum.TO_TED;
        }
        int i3 = ColorUtilsCompanion + 77;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 60 / 0;
        }
        return transferenceNavigationEnum;
    }
}
