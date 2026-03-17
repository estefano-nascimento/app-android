package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.network.ext.RxExtKt;
import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentOptionsMapper;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanPaymentOptionsRepository;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanPaymentOptionsRepositoryImpl;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanPaymentOptionsRepository;", "Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;", "p0", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentOptionsMapper;", "p1", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentOptionsMapper;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;", "FlutterError", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentOptionsMapper;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanPaymentOptionsRepositoryImpl implements RotativeLoanPaymentOptionsRepository {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final RotativeLoanApi FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final RotativeLoanPaymentOptionsMapper IsEnabledMessage;

    @Inject
    public RotativeLoanPaymentOptionsRepositoryImpl(RotativeLoanApi rotativeLoanApi, RotativeLoanPaymentOptionsMapper rotativeLoanPaymentOptionsMapper) {
        Intrinsics.checkNotNullParameter(rotativeLoanApi, "");
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentOptionsMapper, "");
        this.FlutterError = rotativeLoanApi;
        this.IsEnabledMessage = rotativeLoanPaymentOptionsMapper;
    }

    private static final RotativeLoanPaymentOptionsModel IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (RotativeLoanPaymentOptionsModel) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanPaymentOptionsRepository
    public final Single<RotativeLoanPaymentOptionsModel> ColorUtils(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single singleColorUtilsCompanion = RxExtKt.ColorUtilsCompanion(this.FlutterError.ColorUtils(p0));
        final RotativeLoanPaymentOptionsRepositoryImpl$getPaymentOptions$1 rotativeLoanPaymentOptionsRepositoryImpl$getPaymentOptions$1 = new RotativeLoanPaymentOptionsRepositoryImpl$getPaymentOptions$1(this.IsEnabledMessage);
        Single<RotativeLoanPaymentOptionsModel> map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanPaymentOptionsRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 101;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    RotativeLoanPaymentOptionsRepositoryImpl.ColorUtilsCompanion(rotativeLoanPaymentOptionsRepositoryImpl$getPaymentOptions$1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                RotativeLoanPaymentOptionsModel rotativeLoanPaymentOptionsModelColorUtilsCompanion = RotativeLoanPaymentOptionsRepositoryImpl.ColorUtilsCompanion(rotativeLoanPaymentOptionsRepositoryImpl$getPaymentOptions$1, obj);
                int i4 = IsEnabledMessageCompanion + 25;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 5 / 0;
                }
                return rotativeLoanPaymentOptionsModelColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 60 / 0;
        }
        return map;
    }

    public static /* synthetic */ RotativeLoanPaymentOptionsModel ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentOptionsModel rotativeLoanPaymentOptionsModelIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanPaymentOptionsModelIsEnabledMessage;
    }
}
