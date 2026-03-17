package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanActivationLandingPageMapper;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanActivationLandingPageResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationLandingPageModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanActivationLandingPageRepositoryImpl$getLandingPage$1 extends FunctionReferenceImpl implements Function1<RotativeLoanActivationLandingPageResponse, RotativeLoanActivationLandingPageModel> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public final RotativeLoanActivationLandingPageModel IsEnabledMessage(RotativeLoanActivationLandingPageResponse rotativeLoanActivationLandingPageResponse) {
        RotativeLoanActivationLandingPageModel rotativeLoanActivationLandingPageModelColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanActivationLandingPageResponse, "");
            rotativeLoanActivationLandingPageModelColorUtils = ((RotativeLoanActivationLandingPageMapper) this.receiver).ColorUtils(rotativeLoanActivationLandingPageResponse);
            int i3 = 93 / 0;
        } else {
            Intrinsics.checkNotNullParameter(rotativeLoanActivationLandingPageResponse, "");
            rotativeLoanActivationLandingPageModelColorUtils = ((RotativeLoanActivationLandingPageMapper) this.receiver).ColorUtils(rotativeLoanActivationLandingPageResponse);
        }
        int i4 = ColorUtilsCompanion + 101;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanActivationLandingPageModelColorUtils;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ RotativeLoanActivationLandingPageModel invoke(RotativeLoanActivationLandingPageResponse rotativeLoanActivationLandingPageResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanActivationLandingPageModel rotativeLoanActivationLandingPageModelIsEnabledMessage = IsEnabledMessage(rotativeLoanActivationLandingPageResponse);
        if (i3 == 0) {
            int i4 = 70 / 0;
        }
        int i5 = ColorUtilsCompanion + 119;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return rotativeLoanActivationLandingPageModelIsEnabledMessage;
        }
        throw null;
    }

    RotativeLoanActivationLandingPageRepositoryImpl$getLandingPage$1(Object obj) {
        super(1, obj, RotativeLoanActivationLandingPageMapper.class, "ColorUtils", "ColorUtils(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationLandingPageResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel;", 0);
    }
}
