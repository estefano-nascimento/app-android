package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.network.ext.RxExtKt;
import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentPartialMapper;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentPartialModel;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanPaymentPartialRepository;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanPaymentPartialRepositoryImpl;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanPaymentPartialRepository;", "Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;", "p0", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentPartialMapper;", "p1", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentPartialMapper;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;", "IsEnabledMessage", "FlutterError", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentPartialMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanPaymentPartialRepositoryImpl implements RotativeLoanPaymentPartialRepository {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final RotativeLoanApi IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final RotativeLoanPaymentPartialMapper ColorUtils;

    @Inject
    public RotativeLoanPaymentPartialRepositoryImpl(RotativeLoanApi rotativeLoanApi, RotativeLoanPaymentPartialMapper rotativeLoanPaymentPartialMapper) {
        Intrinsics.checkNotNullParameter(rotativeLoanApi, "");
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentPartialMapper, "");
        this.IsEnabledMessage = rotativeLoanApi;
        this.ColorUtils = rotativeLoanPaymentPartialMapper;
    }

    private static final RotativeLoanPaymentPartialModel ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        RotativeLoanPaymentPartialModel rotativeLoanPaymentPartialModel = (RotativeLoanPaymentPartialModel) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanPaymentPartialModel;
    }

    @Override // br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanPaymentPartialRepository
    public final Single<RotativeLoanPaymentPartialModel> IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single singleColorUtilsCompanion = RxExtKt.ColorUtilsCompanion(this.IsEnabledMessage.IsEnabledMessageCompanion(p0));
        final RotativeLoanPaymentPartialRepositoryImpl$getPaymentPartial$1 rotativeLoanPaymentPartialRepositoryImpl$getPaymentPartial$1 = new RotativeLoanPaymentPartialRepositoryImpl$getPaymentPartial$1(this.ColorUtils);
        Single<RotativeLoanPaymentPartialModel> map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanPaymentPartialRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 65;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanPaymentPartialModel rotativeLoanPaymentPartialModelIsEnabledMessageCompanion = RotativeLoanPaymentPartialRepositoryImpl.IsEnabledMessageCompanion(rotativeLoanPaymentPartialRepositoryImpl$getPaymentPartial$1, obj);
                if (i4 != 0) {
                    int i5 = 88 / 0;
                }
                return rotativeLoanPaymentPartialModelIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 49 / 0;
        }
        return map;
    }

    public static /* synthetic */ RotativeLoanPaymentPartialModel IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentPartialModel rotativeLoanPaymentPartialModelColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        if (i3 == 0) {
            int i4 = 47 / 0;
        }
        return rotativeLoanPaymentPartialModelColorUtilsCompanion;
    }
}
