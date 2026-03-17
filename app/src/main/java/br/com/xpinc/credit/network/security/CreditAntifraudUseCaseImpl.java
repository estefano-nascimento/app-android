package br.com.xpinc.credit.network.security;

import androidx.appcompat.app.AppCompatActivity;
import br.com.xpinc.antifraud.AntifraudSDK;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/credit/network/security/CreditAntifraudUseCaseImpl;", "Lbr/com/xpinc/credit/network/security/CreditAntifraudUseCase;", "Landroidx/appcompat/app/AppCompatActivity;", "p0", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "p1", "Lbr/com/xpinc/antifraud/AntifraudSDK;", "p2", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;Lbr/com/xpinc/antifraud/AntifraudSDK;)V", "ColorUtils", "Landroidx/appcompat/app/AppCompatActivity;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "ColorUtilsCompanion", "Lbr/com/xpinc/antifraud/AntifraudSDK;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CreditAntifraudUseCaseImpl implements CreditAntifraudUseCase {
    private final AppCompatActivity ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AntifraudSDK IsEnabledMessage;
    private final UserSessionManager IsEnabledMessageCompanion;

    @Inject
    public CreditAntifraudUseCaseImpl(AppCompatActivity appCompatActivity, UserSessionManager userSessionManager, AntifraudSDK antifraudSDK) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "");
        Intrinsics.checkNotNullParameter(userSessionManager, "");
        Intrinsics.checkNotNullParameter(antifraudSDK, "");
        this.ColorUtils = appCompatActivity;
        this.IsEnabledMessageCompanion = userSessionManager;
        this.IsEnabledMessage = antifraudSDK;
    }
}
