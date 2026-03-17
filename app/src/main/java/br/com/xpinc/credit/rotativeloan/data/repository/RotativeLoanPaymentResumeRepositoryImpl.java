package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.network.ext.RxExtKt;
import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentFeedbackMapper;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentResumeMapper;
import br.com.xpinc.credit.rotativeloan.data.request.RotativeLoanPaymentResumeRequest;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackModel;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentResumeModel;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanPaymentResumeRepository;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0003\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b2\u0006\u0010\u0003\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanPaymentResumeRepositoryImpl;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanPaymentResumeRepository;", "Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;", "p0", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentResumeMapper;", "p1", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentFeedbackMapper;", "p2", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentResumeMapper;Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentFeedbackMapper;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel;", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackModel;", "ColorUtils", "Lbr/com/xpinc/credit/rotativeloan/data/api/RotativeLoanApi;", "FlutterError", "IsEnabledMessage", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentResumeMapper;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentFeedbackMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanPaymentResumeRepositoryImpl implements RotativeLoanPaymentResumeRepository {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final RotativeLoanApi FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final RotativeLoanPaymentFeedbackMapper ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RotativeLoanPaymentResumeMapper ColorUtils;

    @Inject
    public RotativeLoanPaymentResumeRepositoryImpl(RotativeLoanApi rotativeLoanApi, RotativeLoanPaymentResumeMapper rotativeLoanPaymentResumeMapper, RotativeLoanPaymentFeedbackMapper rotativeLoanPaymentFeedbackMapper) {
        Intrinsics.checkNotNullParameter(rotativeLoanApi, "");
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentResumeMapper, "");
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentFeedbackMapper, "");
        this.FlutterError = rotativeLoanApi;
        this.ColorUtils = rotativeLoanPaymentResumeMapper;
        this.ColorUtilsCompanion = rotativeLoanPaymentFeedbackMapper;
    }

    private static final RotativeLoanPaymentResumeModel IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        RotativeLoanPaymentResumeModel rotativeLoanPaymentResumeModel = (RotativeLoanPaymentResumeModel) function1.invoke(obj);
        int i3 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return rotativeLoanPaymentResumeModel;
    }

    @Override // br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanPaymentResumeRepository
    public final Single<RotativeLoanPaymentResumeModel> ColorUtilsCompanion(String p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single singleColorUtilsCompanion = RxExtKt.ColorUtilsCompanion(this.FlutterError.IsEnabledMessage(p0, p1));
        final RotativeLoanPaymentResumeRepositoryImpl$getPaymentResume$1 rotativeLoanPaymentResumeRepositoryImpl$getPaymentResume$1 = new RotativeLoanPaymentResumeRepositoryImpl$getPaymentResume$1(this.ColorUtils);
        Single<RotativeLoanPaymentResumeModel> map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanPaymentResumeRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                RotativeLoanPaymentResumeModel rotativeLoanPaymentResumeModelColorUtilsCompanion;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 5;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    rotativeLoanPaymentResumeModelColorUtilsCompanion = RotativeLoanPaymentResumeRepositoryImpl.ColorUtilsCompanion(rotativeLoanPaymentResumeRepositoryImpl$getPaymentResume$1, obj);
                    int i4 = 83 / 0;
                } else {
                    rotativeLoanPaymentResumeModelColorUtilsCompanion = RotativeLoanPaymentResumeRepositoryImpl.ColorUtilsCompanion(rotativeLoanPaymentResumeRepositoryImpl$getPaymentResume$1, obj);
                }
                int i5 = IsEnabledMessage + 79;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return rotativeLoanPaymentResumeModelColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final RotativeLoanFeedbackModel FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        RotativeLoanFeedbackModel rotativeLoanFeedbackModel = (RotativeLoanFeedbackModel) function1.invoke(obj);
        int i3 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return rotativeLoanFeedbackModel;
    }

    @Override // br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanPaymentResumeRepository
    public final Single<RotativeLoanFeedbackModel> ColorUtils(String p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single singleColorUtilsCompanion = RxExtKt.ColorUtilsCompanion(this.FlutterError.IsEnabledMessageCompanion(new RotativeLoanPaymentResumeRequest(p0, p1)));
        final RotativeLoanPaymentResumeRepositoryImpl$postPaymentResume$1 rotativeLoanPaymentResumeRepositoryImpl$postPaymentResume$1 = new RotativeLoanPaymentResumeRepositoryImpl$postPaymentResume$1(this.ColorUtilsCompanion);
        Single<RotativeLoanFeedbackModel> map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanPaymentResumeRepositoryImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 53;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanFeedbackModel rotativeLoanFeedbackModelColorUtils = RotativeLoanPaymentResumeRepositoryImpl.ColorUtils(rotativeLoanPaymentResumeRepositoryImpl$postPaymentResume$1, obj);
                int i5 = IsEnabledMessage + 21;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return rotativeLoanFeedbackModelColorUtils;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        throw null;
    }

    public static /* synthetic */ RotativeLoanFeedbackModel ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanFeedbackModel rotativeLoanFeedbackModelFlutterError = FlutterError(function1, obj);
        int i4 = IsEnabledMessageCompanion + 111;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanFeedbackModelFlutterError;
    }

    public static /* synthetic */ RotativeLoanPaymentResumeModel ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentResumeModel rotativeLoanPaymentResumeModelIsEnabledMessage = IsEnabledMessage(function1, obj);
        if (i3 == 0) {
            int i4 = 98 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return rotativeLoanPaymentResumeModelIsEnabledMessage;
    }
}
