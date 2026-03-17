package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.EnrollResult;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.SeedDinamo;
import br.com.xpinc.login.tokenlegacy.registration.model.ApiResult;
import br.com.xpinc.mobile.commons.environment.Environments;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ=\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u000eJ#\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\bJ+\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0011J#\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\b"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/DinamoRegistrationInteractor;", "", "", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/login/tokenlegacy/registration/model/ApiResult;", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "p1", "p2", "p3", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/EnrollResult;", "(Ljava/lang/String;Lbr/com/xpinc/mobile/commons/environment/Environments;Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/SeedDinamo;", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface DinamoRegistrationInteractor {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    Single<ApiResult<Integer>> ColorUtils(String p0);

    Single<ApiResult<SeedDinamo>> ColorUtilsCompanion(String p0);

    Single<ApiResult<Integer>> IsEnabledMessageCompanion(String p0);

    Single<ApiResult<EnrollResult>> IsEnabledMessageCompanion(String p0, Environments p1, String p2, String p3);

    Single<ApiResult<SeedDinamo>> IsEnabledMessageCompanion(String p0, String p1);
}
