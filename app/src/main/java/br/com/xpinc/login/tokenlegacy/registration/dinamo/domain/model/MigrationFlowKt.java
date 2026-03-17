package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model;

import br.com.xpinc.login.tokenlegacy.registration.model.ApiResult;
import br.com.xpinc.login.tokenlegacy.registration.model.SeedResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a0\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¨\u0006\u000b"}, d2 = {"mapMigrationFlowResult", "Lbr/com/xpinc/login/tokenlegacy/registration/model/ApiResult;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/MigrationFlow;", "authorization", "", "statusCode", "", "status", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/MigrateStatus;", "seedResult", "Lbr/com/xpinc/login/tokenlegacy/registration/model/SeedResult;", "token-legacy_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class MigrationFlowKt {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public static /* synthetic */ ApiResult IsEnabledMessage(String str, int i, MigrateStatus migrateStatus) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 119;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ApiResult<MigrationFlow> apiResultColorUtilsCompanion = ColorUtilsCompanion(str, i, migrateStatus, null);
        int i5 = ColorUtils + 111;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return apiResultColorUtilsCompanion;
    }

    public static final ApiResult<MigrationFlow> ColorUtilsCompanion(String str, int i, MigrateStatus migrateStatus, SeedResult seedResult) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(migrateStatus, "");
        ApiResult<MigrationFlow> apiResult = new ApiResult<>(i, str, new MigrationFlow(migrateStatus, seedResult));
        int i3 = ColorUtilsCompanion + 39;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return apiResult;
    }
}
