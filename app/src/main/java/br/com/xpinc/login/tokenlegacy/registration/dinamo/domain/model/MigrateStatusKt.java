package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model;

import br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model.MigrateStatusResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lretrofit2/Response;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/data/model/MigrateStatusResponse;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/MigrateStatus;", "ColorUtilsCompanion", "(Lretrofit2/Response;)Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/MigrateStatus;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class MigrateStatusKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final MigrateStatus ColorUtilsCompanion(Response<MigrateStatusResponse> response) {
        Integer numValueOf;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        MigrateStatusResponse migrateStatusResponse = response.body;
        if (migrateStatusResponse != null) {
            int i2 = FlutterError + 3;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            numValueOf = Integer.valueOf(migrateStatusResponse.getMigrateStatus());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == 0) {
            return None.INSTANCE;
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            return AutoMigration.INSTANCE;
        }
        if (numValueOf != null) {
            int i4 = FlutterError + 59;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0 ? numValueOf.intValue() == 2 : numValueOf.intValue() == 5) {
                AutoActivation autoActivation = AutoActivation.INSTANCE;
                int i5 = IsEnabledMessageCompanion + 111;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return autoActivation;
                }
                int i6 = 4 % 5;
                return autoActivation;
            }
        }
        if ((numValueOf != null && numValueOf.intValue() == 3) || numValueOf == null || numValueOf.intValue() != 4) {
            return Manual.INSTANCE;
        }
        int i7 = IsEnabledMessageCompanion + 85;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return FacialBiometric.INSTANCE;
    }
}
