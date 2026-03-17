package br.com.xpinc.finance.transfer.service.commons.strategy;

import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import br.com.xpinc.finance.transference.service.model.From;
import io.reactivex.Completable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/transfer/service/commons/strategy/HasDuplicityRequestStrategy;", "Lbr/com/xpinc/finance/transfer/service/commons/strategy/IHasDuplicityRequestStrategy;", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "p0", "Lbr/com/xpinc/finance/transference/service/model/From;", "p1", "<init>", "(Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;Lbr/com/xpinc/finance/transference/service/model/From;)V", "", "", "Lio/reactivex/Completable;", "FlutterError", "(DLjava/lang/String;)Lio/reactivex/Completable;", "ColorUtils", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/transference/service/model/From;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HasDuplicityRequestStrategy implements IHasDuplicityRequestStrategy {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ITransferenceRequestHandler ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final From IsEnabledMessageCompanion;

    @Inject
    public HasDuplicityRequestStrategy(ITransferenceRequestHandler iTransferenceRequestHandler, From from) {
        Intrinsics.checkNotNullParameter(iTransferenceRequestHandler, "");
        Intrinsics.checkNotNullParameter(from, "");
        this.ColorUtilsCompanion = iTransferenceRequestHandler;
        this.IsEnabledMessageCompanion = from;
    }

    @Override // br.com.xpinc.finance.transfer.service.commons.strategy.IHasDuplicityRequestStrategy
    public final Completable FlutterError(double p0, String p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.FlutterError(p0, p1, this.IsEnabledMessageCompanion);
            throw null;
        }
        Completable completableFlutterError = this.ColorUtilsCompanion.FlutterError(p0, p1, this.IsEnabledMessageCompanion);
        int i3 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 76 / 0;
        }
        return completableFlutterError;
    }
}
