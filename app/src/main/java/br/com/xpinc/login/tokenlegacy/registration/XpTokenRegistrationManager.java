package br.com.xpinc.login.tokenlegacy.registration;

import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration;
import br.com.xpinc.login.tokenlegacy.storage.domain.XpTokenStorageInteractor;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/XpTokenRegistrationManager;", "Lbr/com/xpinc/login/tokenlegacy/registration/XpTokenRegistration;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/XpTokenDinamoRegistration;", "p0", "Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpTokenStorageInteractor;", "p1", "<init>", "(Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/XpTokenDinamoRegistration;Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpTokenStorageInteractor;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/XpTokenDinamoRegistration;", "IsEnabledMessage", "ColorUtils", "Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpTokenStorageInteractor;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XpTokenRegistrationManager implements XpTokenRegistration {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final XpTokenStorageInteractor ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final XpTokenDinamoRegistration IsEnabledMessage;

    @Inject
    public XpTokenRegistrationManager(XpTokenDinamoRegistration xpTokenDinamoRegistration, XpTokenStorageInteractor xpTokenStorageInteractor) {
        Intrinsics.checkNotNullParameter(xpTokenDinamoRegistration, "");
        Intrinsics.checkNotNullParameter(xpTokenStorageInteractor, "");
        this.IsEnabledMessage = xpTokenDinamoRegistration;
        this.ColorUtilsCompanion = xpTokenStorageInteractor;
    }
}
