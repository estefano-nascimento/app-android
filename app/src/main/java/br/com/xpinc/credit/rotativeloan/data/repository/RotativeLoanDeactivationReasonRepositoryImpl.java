package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.network.ext.RxExtKt;
import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanDeactivationFeedbackMapper;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanDeactivationReasonMapper;
import br.com.xpinc.credit.rotativeloan.data.request.RotativeLoanDeactivationReasonRequest;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanDeactivationReasonResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonModel;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackModel;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanDeactivationReasonRepository;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanDeactivationReasonRepositoryImpl;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanDeactivationReasonRepository;", "Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;", "p0", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanDeactivationReasonMapper;", "p1", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanDeactivationFeedbackMapper;", "p2", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanDeactivationReasonMapper;Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanDeactivationFeedbackMapper;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel;", "ColorUtils", "()Lio/reactivex/Single;", "", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackModel;", "IsEnabledMessage", "(ILjava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanDeactivationReasonMapper;", "ColorUtilsCompanion", "FlutterError", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanDeactivationFeedbackMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanDeactivationReasonRepositoryImpl implements RotativeLoanDeactivationReasonRepository {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final RotativeLoanDeactivationFeedbackMapper IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RotativeLoanDeactivationReasonMapper ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RotativeLoanApi ColorUtils;

    @Inject
    public RotativeLoanDeactivationReasonRepositoryImpl(RotativeLoanApi rotativeLoanApi, RotativeLoanDeactivationReasonMapper rotativeLoanDeactivationReasonMapper, RotativeLoanDeactivationFeedbackMapper rotativeLoanDeactivationFeedbackMapper) {
        Intrinsics.checkNotNullParameter(rotativeLoanApi, "");
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonMapper, "");
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationFeedbackMapper, "");
        this.ColorUtils = rotativeLoanApi;
        this.ColorUtilsCompanion = rotativeLoanDeactivationReasonMapper;
        this.IsEnabledMessage = rotativeLoanDeactivationFeedbackMapper;
    }

    private static final RotativeLoanDeactivationReasonModel IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        RotativeLoanDeactivationReasonModel rotativeLoanDeactivationReasonModel = (RotativeLoanDeactivationReasonModel) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 59;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return rotativeLoanDeactivationReasonModel;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanDeactivationReasonRepository
    public final Single<RotativeLoanDeactivationReasonModel> ColorUtils() {
        int i = 2 % 2;
        Single<RotativeLoanDeactivationReasonResponse> singleColorUtils = this.ColorUtils.ColorUtils();
        final RotativeLoanDeactivationReasonRepositoryImpl$getDeactivationReason$1 rotativeLoanDeactivationReasonRepositoryImpl$getDeactivationReason$1 = new RotativeLoanDeactivationReasonRepositoryImpl$getDeactivationReason$1(this.ColorUtilsCompanion);
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanDeactivationReasonRepositoryImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 65;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanDeactivationReasonModel rotativeLoanDeactivationReasonModelColorUtilsCompanion = RotativeLoanDeactivationReasonRepositoryImpl.ColorUtilsCompanion(rotativeLoanDeactivationReasonRepositoryImpl$getDeactivationReason$1, obj);
                int i5 = IsEnabledMessage + 37;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return rotativeLoanDeactivationReasonModelColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 14 / 0;
        }
        return map;
    }

    private static final RotativeLoanFeedbackModel FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (RotativeLoanFeedbackModel) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanDeactivationReasonRepository
    public final Single<RotativeLoanFeedbackModel> IsEnabledMessage(int p0, String p1, String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Single singleColorUtilsCompanion = RxExtKt.ColorUtilsCompanion(this.ColorUtils.IsEnabledMessage(new RotativeLoanDeactivationReasonRequest(p0, p1, p2)));
        final RotativeLoanDeactivationReasonRepositoryImpl$postDeactivationReason$1 rotativeLoanDeactivationReasonRepositoryImpl$postDeactivationReason$1 = new RotativeLoanDeactivationReasonRepositoryImpl$postDeactivationReason$1(this.IsEnabledMessage);
        Single<RotativeLoanFeedbackModel> map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanDeactivationReasonRepositoryImpl$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 1;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function1 = rotativeLoanDeactivationReasonRepositoryImpl$postDeactivationReason$1;
                if (i4 == 0) {
                    return RotativeLoanDeactivationReasonRepositoryImpl.ColorUtils(function1, obj);
                }
                RotativeLoanDeactivationReasonRepositoryImpl.ColorUtils(function1, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        throw null;
    }

    public static /* synthetic */ RotativeLoanDeactivationReasonModel ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanDeactivationReasonModel rotativeLoanDeactivationReasonModelIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = ColorUtilsCompanion + 77;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanDeactivationReasonModelIsEnabledMessage;
    }

    public static /* synthetic */ RotativeLoanFeedbackModel ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        RotativeLoanFeedbackModel rotativeLoanFeedbackModelFlutterError = FlutterError(function1, obj);
        int i3 = ColorUtilsCompanion + 57;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 77 / 0;
        }
        return rotativeLoanFeedbackModelFlutterError;
    }
}
