package br.com.xpinc.preferencecenter.information.data;

import br.com.xpinc.preferencecenter.information.domain.model.PreferenceCenterInformationVO;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b"}, d2 = {"Lbr/com/xpinc/preferencecenter/information/data/PreferenceCenterInformationRepositoryImpl;", "Lbr/com/xpinc/preferencecenter/information/data/PreferenceCenterInformationRepository;", "Lbr/com/xpinc/preferencecenter/information/data/PreferenceCenterInformationService;", "p0", "<init>", "(Lbr/com/xpinc/preferencecenter/information/data/PreferenceCenterInformationService;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/preferencecenter/information/domain/model/PreferenceCenterInformationVO;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/preferencecenter/information/data/PreferenceCenterInformationService;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterInformationRepositoryImpl implements PreferenceCenterInformationRepository {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final PreferenceCenterInformationService ColorUtilsCompanion;

    @Inject
    public PreferenceCenterInformationRepositoryImpl(PreferenceCenterInformationService preferenceCenterInformationService) {
        Intrinsics.checkNotNullParameter(preferenceCenterInformationService, "");
        this.ColorUtilsCompanion = preferenceCenterInformationService;
    }

    @Override // br.com.xpinc.preferencecenter.information.data.PreferenceCenterInformationRepository
    public final Single<PreferenceCenterInformationVO> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
        throw null;
    }
}
