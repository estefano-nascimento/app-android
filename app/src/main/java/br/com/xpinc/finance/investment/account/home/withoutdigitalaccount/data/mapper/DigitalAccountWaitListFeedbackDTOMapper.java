package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.mapper;

import br.com.xpinc.finance.appconfig.firestore.activation.datasource.digitalaccountwaitlist.model.DigitalAccountWaitListFeedbackDTO;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.DigitalAccountWaitListFeedback;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/mapper/DigitalAccountWaitListFeedbackDTOMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/appconfig/firestore/activation/datasource/digitalaccountwaitlist/model/DigitalAccountWaitListFeedbackDTO;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountWaitListFeedback;", "<init>", "()V", "p0", "FlutterError", "(Lbr/com/xpinc/finance/appconfig/firestore/activation/datasource/digitalaccountwaitlist/model/DigitalAccountWaitListFeedbackDTO;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountWaitListFeedback;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountWaitListFeedbackDTOMapper implements IMapper<DigitalAccountWaitListFeedbackDTO, DigitalAccountWaitListFeedback> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    @Inject
    public DigitalAccountWaitListFeedbackDTOMapper() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ DigitalAccountWaitListFeedback IsEnabledMessageCompanion(DigitalAccountWaitListFeedbackDTO digitalAccountWaitListFeedbackDTO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountWaitListFeedback digitalAccountWaitListFeedbackFlutterError = FlutterError(digitalAccountWaitListFeedbackDTO);
        int i4 = ColorUtils + 21;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 98 / 0;
        }
        return digitalAccountWaitListFeedbackFlutterError;
    }

    private static DigitalAccountWaitListFeedback FlutterError(DigitalAccountWaitListFeedbackDTO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String title = p0.getTitle();
        Intrinsics.checkNotNull(title);
        String description = p0.getDescription();
        Intrinsics.checkNotNull(description);
        String button = p0.getButton();
        Intrinsics.checkNotNull(button);
        String illustration = p0.getIllustration();
        Intrinsics.checkNotNull(illustration);
        DigitalAccountWaitListFeedback digitalAccountWaitListFeedback = new DigitalAccountWaitListFeedback(title, illustration, description, button);
        int i2 = IsEnabledMessage + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountWaitListFeedback;
    }
}
