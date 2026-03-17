package br.com.xpinc.finance.activation.termsandcondition.data.repository;

import br.com.xpinc.finance.activation.service.IActivationRequestHandler;
import br.com.xpinc.finance.activation.service.model.ActivationRequestWithAntiFraud;
import br.com.xpinc.finance.activation.service.model.ActivationRequestWithBiometry;
import br.com.xpinc.finance.activation.service.model.ActivationRequestWithOtp;
import br.com.xpinc.finance.activation.service.model.ActivationResponse;
import br.com.xpinc.finance.activation.service.model.BankAccountStatusResponse;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import io.reactivex.Completable;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u000e0\rH\u0016¢\u0006\u0004\b\t\u0010\u0015R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/DigitalAccountActivationRepository;", "Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/IDigitalAccountActivationRepository;", "Lbr/com/xpinc/finance/activation/service/IActivationRequestHandler;", "p0", "<init>", "(Lbr/com/xpinc/finance/activation/service/IActivationRequestHandler;)V", "", "p1", "Lio/reactivex/Completable;", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Completable;", "", "p2", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/activation/service/model/ActivationResponse;", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;Z)Lio/reactivex/Single;", "IsEnabledMessage", "(Ljava/lang/String;Z)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/activation/service/model/BankAccountStatusResponse;", "()Lio/reactivex/Single;", "Lbr/com/xpinc/finance/activation/service/IActivationRequestHandler;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountActivationRepository implements IDigitalAccountActivationRepository {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IActivationRequestHandler ColorUtilsCompanion;

    @Inject
    public DigitalAccountActivationRepository(IActivationRequestHandler iActivationRequestHandler) {
        Intrinsics.checkNotNullParameter(iActivationRequestHandler, "");
        this.ColorUtilsCompanion = iActivationRequestHandler;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.data.repository.IDigitalAccountActivationRepository
    public final Completable ColorUtilsCompanion(String p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Completable completableIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage(new ActivationRequestWithAntiFraud(p0, p1));
        int i2 = ColorUtilsCompanion + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return completableIsEnabledMessage;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.data.repository.IDigitalAccountActivationRepository
    public final Single<XPDigitalAccountBody<ActivationResponse>> ColorUtils(String p0, String p1, boolean p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Single<XPDigitalAccountBody<ActivationResponse>> singleFlutterError = this.ColorUtilsCompanion.FlutterError(new ActivationRequestWithOtp(p0, p1, p2, null, 8, null));
        int i2 = ColorUtilsCompanion + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return singleFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.data.repository.IDigitalAccountActivationRepository
    public final Single<XPDigitalAccountBody<ActivationResponse>> IsEnabledMessage(String p0, boolean p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<XPDigitalAccountBody<ActivationResponse>> singleColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(new ActivationRequestWithBiometry(p0, p1, null, 4, null));
        int i2 = ColorUtils + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleColorUtilsCompanion;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.data.repository.IDigitalAccountActivationRepository
    public final Single<XPDigitalAccountBody<BankAccountStatusResponse>> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Single<XPDigitalAccountBody<BankAccountStatusResponse>> singleFlutterError = this.ColorUtilsCompanion.FlutterError();
        int i4 = ColorUtils + 45;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleFlutterError;
    }
}
