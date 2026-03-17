package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.network.ext.RxExtKt;
import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanActivationFeedbackMapper;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanActivationTermsMapper;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationTermsModel;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackModel;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanActivationTermsRepository;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\nH\u0016¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanActivationTermsRepositoryImpl;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanActivationTermsRepository;", "Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;", "p0", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationTermsMapper;", "p1", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationFeedbackMapper;", "p2", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationTermsMapper;Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationFeedbackMapper;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel;", "ColorUtils", "()Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackModel;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;", "IsEnabledMessage", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationTermsMapper;", "FlutterError", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanActivationFeedbackMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanActivationTermsRepositoryImpl implements RotativeLoanActivationTermsRepository {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final RotativeLoanActivationFeedbackMapper ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RotativeLoanActivationTermsMapper FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RotativeLoanApi IsEnabledMessage;

    @Inject
    public RotativeLoanActivationTermsRepositoryImpl(RotativeLoanApi rotativeLoanApi, RotativeLoanActivationTermsMapper rotativeLoanActivationTermsMapper, RotativeLoanActivationFeedbackMapper rotativeLoanActivationFeedbackMapper) {
        Intrinsics.checkNotNullParameter(rotativeLoanApi, "");
        Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsMapper, "");
        Intrinsics.checkNotNullParameter(rotativeLoanActivationFeedbackMapper, "");
        this.IsEnabledMessage = rotativeLoanApi;
        this.FlutterError = rotativeLoanActivationTermsMapper;
        this.ColorUtils = rotativeLoanActivationFeedbackMapper;
    }

    private static final RotativeLoanActivationTermsModel ColorUtils(Function1 function1, Object obj) {
        RotativeLoanActivationTermsModel rotativeLoanActivationTermsModel;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            rotativeLoanActivationTermsModel = (RotativeLoanActivationTermsModel) function1.invoke(obj);
            int i3 = 47 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            rotativeLoanActivationTermsModel = (RotativeLoanActivationTermsModel) function1.invoke(obj);
        }
        int i4 = ColorUtilsCompanion + 111;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 79 / 0;
        }
        return rotativeLoanActivationTermsModel;
    }

    @Override // br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanActivationTermsRepository
    public final Single<RotativeLoanActivationTermsModel> ColorUtils() {
        int i = 2 % 2;
        Single singleColorUtilsCompanion = RxExtKt.ColorUtilsCompanion(this.IsEnabledMessage.Messages_gKt());
        final RotativeLoanActivationTermsRepositoryImpl$getTerms$1 rotativeLoanActivationTermsRepositoryImpl$getTerms$1 = new RotativeLoanActivationTermsRepositoryImpl$getTerms$1(this.FlutterError);
        Single<RotativeLoanActivationTermsModel> map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanActivationTermsRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 25;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function1 = rotativeLoanActivationTermsRepositoryImpl$getTerms$1;
                if (i4 != 0) {
                    return RotativeLoanActivationTermsRepositoryImpl.ColorUtilsCompanion(function1, obj);
                }
                RotativeLoanActivationTermsRepositoryImpl.ColorUtilsCompanion(function1, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 63;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 34 / 0;
        }
        return map;
    }

    private static final RotativeLoanFeedbackModel FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (RotativeLoanFeedbackModel) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanActivationTermsRepository
    public final Single<RotativeLoanFeedbackModel> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Single singleColorUtilsCompanion = RxExtKt.ColorUtilsCompanion(this.IsEnabledMessage.ToggleMessageCompanion());
        final RotativeLoanActivationTermsRepositoryImpl$postTerms$1 rotativeLoanActivationTermsRepositoryImpl$postTerms$1 = new RotativeLoanActivationTermsRepositoryImpl$postTerms$1(this.ColorUtils);
        Single<RotativeLoanFeedbackModel> map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanActivationTermsRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 107;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanFeedbackModel rotativeLoanFeedbackModelIsEnabledMessageCompanion = RotativeLoanActivationTermsRepositoryImpl.IsEnabledMessageCompanion(rotativeLoanActivationTermsRepositoryImpl$postTerms$1, obj);
                int i5 = ColorUtils + 23;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return rotativeLoanFeedbackModelIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = FlutterError + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ RotativeLoanFeedbackModel IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanFeedbackModel rotativeLoanFeedbackModelFlutterError = FlutterError(function1, obj);
        int i4 = ColorUtilsCompanion + 85;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanFeedbackModelFlutterError;
    }

    public static /* synthetic */ RotativeLoanActivationTermsModel ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanActivationTermsModel rotativeLoanActivationTermsModelColorUtils = ColorUtils(function1, obj);
        if (i3 == 0) {
            int i4 = 15 / 0;
        }
        int i5 = ColorUtilsCompanion + 121;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return rotativeLoanActivationTermsModelColorUtils;
    }
}
