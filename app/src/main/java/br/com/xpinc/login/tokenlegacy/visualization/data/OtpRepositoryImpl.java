package br.com.xpinc.login.tokenlegacy.visualization.data;

import br.com.xpinc.login.tokenlegacy.visualization.data.datasource.XpOtpDataSource;
import br.com.xpinc.login.tokenlegacy.visualization.data.model.XpOtpRequest;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpRepository;
import br.com.xpinc.login.tokenlegacy.visualization.domain.model.CustomerOtp;
import io.reactivex.Single;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/visualization/data/OtpRepositoryImpl;", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpRepository;", "Lbr/com/xpinc/login/tokenlegacy/visualization/data/datasource/XpOtpDataSource;", "p0", "<init>", "(Lbr/com/xpinc/login/tokenlegacy/visualization/data/datasource/XpOtpDataSource;)V", "Lbr/com/xpinc/login/tokenlegacy/visualization/data/model/XpOtpRequest;", "Lio/reactivex/Single;", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/model/CustomerOtp;", "FlutterError", "(Lbr/com/xpinc/login/tokenlegacy/visualization/data/model/XpOtpRequest;)Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xpinc/login/tokenlegacy/visualization/data/datasource/XpOtpDataSource;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OtpRepositoryImpl implements OtpRepository {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final XpOtpDataSource ColorUtils;

    public OtpRepositoryImpl(XpOtpDataSource xpOtpDataSource) {
        Intrinsics.checkNotNullParameter(xpOtpDataSource, "");
        this.ColorUtils = xpOtpDataSource;
    }

    @Override // br.com.xpinc.login.tokenlegacy.visualization.domain.OtpRepository
    public final Single<CustomerOtp> FlutterError(XpOtpRequest p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return this.ColorUtils.ColorUtilsCompanion(p0);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        int i3 = 59 / 0;
        return this.ColorUtils.ColorUtilsCompanion(p0);
    }
}
