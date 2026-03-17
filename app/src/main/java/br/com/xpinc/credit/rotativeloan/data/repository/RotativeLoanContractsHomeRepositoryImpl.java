package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.network.ext.RxExtKt;
import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanContractsHomeMapper;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanContractsHomeModel;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanContractsHomeRepository;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanContractsHomeRepositoryImpl;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanContractsHomeRepository;", "Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;", "p0", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanContractsHomeMapper;", "p1", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanContractsHomeMapper;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel;", "ColorUtils", "()Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;", "IsEnabledMessage", "IsEnabledMessageCompanion", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanContractsHomeMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanContractsHomeRepositoryImpl implements RotativeLoanContractsHomeRepository {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RotativeLoanApi IsEnabledMessage;
    private final RotativeLoanContractsHomeMapper IsEnabledMessageCompanion;

    @Inject
    public RotativeLoanContractsHomeRepositoryImpl(RotativeLoanApi rotativeLoanApi, RotativeLoanContractsHomeMapper rotativeLoanContractsHomeMapper) {
        Intrinsics.checkNotNullParameter(rotativeLoanApi, "");
        Intrinsics.checkNotNullParameter(rotativeLoanContractsHomeMapper, "");
        this.IsEnabledMessage = rotativeLoanApi;
        this.IsEnabledMessageCompanion = rotativeLoanContractsHomeMapper;
    }

    private static final RotativeLoanContractsHomeModel ColorUtilsCompanion(Function1 function1, Object obj) {
        RotativeLoanContractsHomeModel rotativeLoanContractsHomeModel;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            rotativeLoanContractsHomeModel = (RotativeLoanContractsHomeModel) function1.invoke(obj);
            int i3 = 42 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            rotativeLoanContractsHomeModel = (RotativeLoanContractsHomeModel) function1.invoke(obj);
        }
        int i4 = FlutterError + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanContractsHomeModel;
    }

    @Override // br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanContractsHomeRepository
    public final Single<RotativeLoanContractsHomeModel> ColorUtils() {
        int i = 2 % 2;
        Single singleColorUtilsCompanion = RxExtKt.ColorUtilsCompanion(this.IsEnabledMessage.FlutterError());
        final RotativeLoanContractsHomeRepositoryImpl$getContracts$1 rotativeLoanContractsHomeRepositoryImpl$getContracts$1 = new RotativeLoanContractsHomeRepositoryImpl$getContracts$1(this.IsEnabledMessageCompanion);
        Single<RotativeLoanContractsHomeModel> map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanContractsHomeRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 97;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Function1 function1 = rotativeLoanContractsHomeRepositoryImpl$getContracts$1;
                if (i4 == 0) {
                    return RotativeLoanContractsHomeRepositoryImpl.ColorUtils(function1, obj);
                }
                RotativeLoanContractsHomeRepositoryImpl.ColorUtils(function1, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = FlutterError + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 97 / 0;
        }
        return map;
    }

    public static /* synthetic */ RotativeLoanContractsHomeModel ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanContractsHomeModel rotativeLoanContractsHomeModelColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        if (i3 == 0) {
            int i4 = 42 / 0;
        }
        return rotativeLoanContractsHomeModelColorUtilsCompanion;
    }
}
