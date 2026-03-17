package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.network.ext.RxExtKt;
import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanAutomaticPaymentEnablementMapper;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanAutomaticPaymentMapper;
import br.com.xpinc.credit.rotativeloan.data.request.RotativeLoanAutomaticPaymentEnablementRequest;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanAutomaticPaymentEnablementModel;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanAutomaticPaymentModel;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanAutomaticPaymentRepository;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanAutomaticPaymentRepositoryImpl;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanAutomaticPaymentRepository;", "Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;", "p0", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanAutomaticPaymentMapper;", "p1", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanAutomaticPaymentEnablementMapper;", "p2", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanAutomaticPaymentMapper;Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanAutomaticPaymentEnablementMapper;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel;", "ColorUtils", "()Lio/reactivex/Single;", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentEnablementModel;", "IsEnabledMessage", "(Z)Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;", "FlutterError", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanAutomaticPaymentMapper;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanAutomaticPaymentEnablementMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanAutomaticPaymentRepositoryImpl implements RotativeLoanAutomaticPaymentRepository {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RotativeLoanAutomaticPaymentEnablementMapper IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final RotativeLoanAutomaticPaymentMapper IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RotativeLoanApi FlutterError;

    @Inject
    public RotativeLoanAutomaticPaymentRepositoryImpl(RotativeLoanApi rotativeLoanApi, RotativeLoanAutomaticPaymentMapper rotativeLoanAutomaticPaymentMapper, RotativeLoanAutomaticPaymentEnablementMapper rotativeLoanAutomaticPaymentEnablementMapper) {
        Intrinsics.checkNotNullParameter(rotativeLoanApi, "");
        Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentMapper, "");
        Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentEnablementMapper, "");
        this.FlutterError = rotativeLoanApi;
        this.IsEnabledMessageCompanion = rotativeLoanAutomaticPaymentMapper;
        this.IsEnabledMessage = rotativeLoanAutomaticPaymentEnablementMapper;
    }

    private static final RotativeLoanAutomaticPaymentModel IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        RotativeLoanAutomaticPaymentModel rotativeLoanAutomaticPaymentModel = (RotativeLoanAutomaticPaymentModel) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 79;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 55 / 0;
        }
        return rotativeLoanAutomaticPaymentModel;
    }

    @Override // br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanAutomaticPaymentRepository
    public final Single<RotativeLoanAutomaticPaymentModel> ColorUtils() {
        int i = 2 % 2;
        Single singleColorUtilsCompanion = RxExtKt.ColorUtilsCompanion(this.FlutterError.IsEnabledMessageCompanion());
        final RotativeLoanAutomaticPaymentRepositoryImpl$getAutomaticPayment$1 rotativeLoanAutomaticPaymentRepositoryImpl$getAutomaticPayment$1 = new RotativeLoanAutomaticPaymentRepositoryImpl$getAutomaticPayment$1(this.IsEnabledMessageCompanion);
        Single<RotativeLoanAutomaticPaymentModel> map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanAutomaticPaymentRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 27;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanAutomaticPaymentModel rotativeLoanAutomaticPaymentModelIsEnabledMessageCompanion = RotativeLoanAutomaticPaymentRepositoryImpl.IsEnabledMessageCompanion(rotativeLoanAutomaticPaymentRepositoryImpl$getAutomaticPayment$1, obj);
                int i5 = ColorUtilsCompanion + 121;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return rotativeLoanAutomaticPaymentModelIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final RotativeLoanAutomaticPaymentEnablementModel ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        RotativeLoanAutomaticPaymentEnablementModel rotativeLoanAutomaticPaymentEnablementModel = (RotativeLoanAutomaticPaymentEnablementModel) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 37;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return rotativeLoanAutomaticPaymentEnablementModel;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanAutomaticPaymentRepository
    public final Single<RotativeLoanAutomaticPaymentEnablementModel> IsEnabledMessage(boolean p0) {
        int i = 2 % 2;
        Single singleColorUtilsCompanion = RxExtKt.ColorUtilsCompanion(this.FlutterError.FlutterError(new RotativeLoanAutomaticPaymentEnablementRequest(p0)));
        final RotativeLoanAutomaticPaymentRepositoryImpl$postAutomaticPayment$1 rotativeLoanAutomaticPaymentRepositoryImpl$postAutomaticPayment$1 = new RotativeLoanAutomaticPaymentRepositoryImpl$postAutomaticPayment$1(this.IsEnabledMessage);
        Single<RotativeLoanAutomaticPaymentEnablementModel> map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanAutomaticPaymentRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 93;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanAutomaticPaymentEnablementModel rotativeLoanAutomaticPaymentEnablementModelFlutterError = RotativeLoanAutomaticPaymentRepositoryImpl.FlutterError(rotativeLoanAutomaticPaymentRepositoryImpl$postAutomaticPayment$1, obj);
                int i5 = ColorUtils + 79;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 26 / 0;
                }
                return rotativeLoanAutomaticPaymentEnablementModelFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        throw null;
    }

    public static /* synthetic */ RotativeLoanAutomaticPaymentEnablementModel FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanAutomaticPaymentEnablementModel rotativeLoanAutomaticPaymentEnablementModelColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 4 / 0;
        }
        int i5 = ColorUtils + 43;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return rotativeLoanAutomaticPaymentEnablementModelColorUtilsCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ RotativeLoanAutomaticPaymentModel IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanAutomaticPaymentModel rotativeLoanAutomaticPaymentModelIsEnabledMessage = IsEnabledMessage(function1, obj);
        if (i3 != 0) {
            int i4 = 26 / 0;
        }
        return rotativeLoanAutomaticPaymentModelIsEnabledMessage;
    }
}
