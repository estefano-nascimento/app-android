package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.network.ext.RxExtKt;
import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanContractsDetailsMapper;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanContractsDetailsModel;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanContractsDetailsRepository;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanContractsDetailsRepositoryImpl;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanContractsDetailsRepository;", "Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;", "p0", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanContractsDetailsMapper;", "p1", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanContractsDetailsMapper;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsDetailsModel;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanContractsDetailsMapper;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanContractsDetailsRepositoryImpl implements RotativeLoanContractsDetailsRepository {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RotativeLoanApi IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RotativeLoanContractsDetailsMapper ColorUtils;

    @Inject
    public RotativeLoanContractsDetailsRepositoryImpl(RotativeLoanApi rotativeLoanApi, RotativeLoanContractsDetailsMapper rotativeLoanContractsDetailsMapper) {
        Intrinsics.checkNotNullParameter(rotativeLoanApi, "");
        Intrinsics.checkNotNullParameter(rotativeLoanContractsDetailsMapper, "");
        this.IsEnabledMessageCompanion = rotativeLoanApi;
        this.ColorUtils = rotativeLoanContractsDetailsMapper;
    }

    private static final RotativeLoanContractsDetailsModel ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (RotativeLoanContractsDetailsModel) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        RotativeLoanContractsDetailsModel rotativeLoanContractsDetailsModel = (RotativeLoanContractsDetailsModel) function1.invoke(obj);
        int i3 = 67 / 0;
        return rotativeLoanContractsDetailsModel;
    }

    @Override // br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanContractsDetailsRepository
    public final Single<RotativeLoanContractsDetailsModel> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single singleColorUtilsCompanion = RxExtKt.ColorUtilsCompanion(this.IsEnabledMessageCompanion.IsEnabledMessage(p0));
        final RotativeLoanContractsDetailsRepositoryImpl$getContractDetails$1 rotativeLoanContractsDetailsRepositoryImpl$getContractDetails$1 = new RotativeLoanContractsDetailsRepositoryImpl$getContractDetails$1(this.ColorUtils);
        Single<RotativeLoanContractsDetailsModel> map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanContractsDetailsRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 69;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanContractsDetailsModel rotativeLoanContractsDetailsModelIsEnabledMessage = RotativeLoanContractsDetailsRepositoryImpl.IsEnabledMessage(rotativeLoanContractsDetailsRepositoryImpl$getContractDetails$1, obj);
                int i5 = IsEnabledMessage + 97;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return rotativeLoanContractsDetailsModelIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = FlutterError + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ RotativeLoanContractsDetailsModel IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanContractsDetailsModel rotativeLoanContractsDetailsModelColorUtils = ColorUtils(function1, obj);
        if (i3 == 0) {
            int i4 = 56 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 31;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return rotativeLoanContractsDetailsModelColorUtils;
    }
}
