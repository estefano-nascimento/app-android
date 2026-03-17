package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanHomeMapper;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanHomeRepositoryImpl$getHome$1 extends FunctionReferenceImpl implements Function1<RotativeLoanHomeResponse, RotativeLoanHomeModel> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    public final RotativeLoanHomeModel ColorUtils(RotativeLoanHomeResponse rotativeLoanHomeResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanHomeResponse, "");
            return ((RotativeLoanHomeMapper) this.receiver).ColorUtilsCompanion(rotativeLoanHomeResponse);
        }
        Intrinsics.checkNotNullParameter(rotativeLoanHomeResponse, "");
        ((RotativeLoanHomeMapper) this.receiver).ColorUtilsCompanion(rotativeLoanHomeResponse);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ RotativeLoanHomeModel invoke(RotativeLoanHomeResponse rotativeLoanHomeResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanHomeModel rotativeLoanHomeModelColorUtils = ColorUtils(rotativeLoanHomeResponse);
        int i4 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanHomeModelColorUtils;
    }

    RotativeLoanHomeRepositoryImpl$getHome$1(Object obj) {
        super(1, obj, RotativeLoanHomeMapper.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel;", 0);
    }
}
