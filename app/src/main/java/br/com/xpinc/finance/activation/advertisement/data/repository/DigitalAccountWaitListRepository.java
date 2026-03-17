package br.com.xpinc.finance.activation.advertisement.data.repository;

import br.com.xpinc.finance.activation.advertisement.domain.boundaries.IDigitalAccountWaitListRepository;
import br.com.xpinc.finance.activation.advertisement.domain.model.DigitalAccountWaitListFeedback;
import br.com.xpinc.finance.activation.service.IActivationRequestHandler;
import br.com.xpinc.finance.activation.service.model.DigitalAccountWaitListResponse;
import br.com.xpinc.finance.appconfig.firestore.activation.datasource.digitalaccountwaitlist.IDigitalAccountWaitListFeedbackDataSource;
import br.com.xpinc.finance.appconfig.firestore.activation.datasource.digitalaccountwaitlist.model.DigitalAccountWaitListFeedbackDTO;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/data/repository/DigitalAccountWaitListRepository;", "Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountWaitListRepository;", "Lbr/com/xpinc/finance/activation/service/IActivationRequestHandler;", "p0", "Lbr/com/xpinc/finance/appconfig/firestore/activation/datasource/digitalaccountwaitlist/IDigitalAccountWaitListFeedbackDataSource;", "p1", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/appconfig/firestore/activation/datasource/digitalaccountwaitlist/model/DigitalAccountWaitListFeedbackDTO;", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountWaitListFeedback;", "p2", "<init>", "(Lbr/com/xpinc/finance/activation/service/IActivationRequestHandler;Lbr/com/xpinc/finance/appconfig/firestore/activation/datasource/digitalaccountwaitlist/IDigitalAccountWaitListFeedbackDataSource;Lbr/com/xpinc/financecomponenents/patterns/IMapper;)V", "Lio/reactivex/Single;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xpinc/finance/activation/service/IActivationRequestHandler;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/appconfig/firestore/activation/datasource/digitalaccountwaitlist/IDigitalAccountWaitListFeedbackDataSource;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountWaitListRepository implements IDigitalAccountWaitListRepository {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IActivationRequestHandler ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IDigitalAccountWaitListFeedbackDataSource ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IMapper<DigitalAccountWaitListFeedbackDTO, DigitalAccountWaitListFeedback> IsEnabledMessage;

    @Inject
    public DigitalAccountWaitListRepository(IActivationRequestHandler iActivationRequestHandler, IDigitalAccountWaitListFeedbackDataSource iDigitalAccountWaitListFeedbackDataSource, IMapper<DigitalAccountWaitListFeedbackDTO, DigitalAccountWaitListFeedback> iMapper) {
        Intrinsics.checkNotNullParameter(iActivationRequestHandler, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountWaitListFeedbackDataSource, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.ColorUtilsCompanion = iActivationRequestHandler;
        this.ColorUtils = iDigitalAccountWaitListFeedbackDataSource;
        this.IsEnabledMessage = iMapper;
    }

    private static final SingleSource FlutterError(DigitalAccountWaitListRepository digitalAccountWaitListRepository, DigitalAccountWaitListResponse digitalAccountWaitListResponse) {
        Single<DigitalAccountWaitListFeedbackDTO> singleFlutterError;
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalAccountWaitListRepository, "");
            Intrinsics.checkNotNullParameter(digitalAccountWaitListResponse, "");
            singleFlutterError = digitalAccountWaitListRepository.ColorUtils.FlutterError();
            int i3 = 81 / 0;
        } else {
            Intrinsics.checkNotNullParameter(digitalAccountWaitListRepository, "");
            Intrinsics.checkNotNullParameter(digitalAccountWaitListResponse, "");
            singleFlutterError = digitalAccountWaitListRepository.ColorUtils.FlutterError();
        }
        int i4 = IsEnabledMessage + 17;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleFlutterError;
    }

    private static final SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = IsEnabledMessage + 11;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSource;
        }
        throw null;
    }

    private static final DigitalAccountWaitListFeedback IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (DigitalAccountWaitListFeedback) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        DigitalAccountWaitListFeedback digitalAccountWaitListFeedback = (DigitalAccountWaitListFeedback) function1.invoke(obj);
        int i3 = 29 / 0;
        return digitalAccountWaitListFeedback;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.domain.boundaries.IDigitalAccountWaitListRepository
    public final Single<DigitalAccountWaitListFeedback> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Single<DigitalAccountWaitListResponse> singleColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.data.repository.DigitalAccountWaitListRepository$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 109;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtils = DigitalAccountWaitListRepository.ColorUtils(this.ColorUtilsCompanion, (DigitalAccountWaitListResponse) obj);
                int i5 = IsEnabledMessage + 121;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 76 / 0;
                }
                return singleSourceColorUtils;
            }
        };
        Single<R> singleFlatMap = singleColorUtilsCompanion.flatMap(new Function() { // from class: br.com.xpinc.finance.activation.advertisement.data.repository.DigitalAccountWaitListRepository$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 59;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    DigitalAccountWaitListRepository.ColorUtilsCompanion(function1, obj);
                    throw null;
                }
                SingleSource singleSourceColorUtilsCompanion = DigitalAccountWaitListRepository.ColorUtilsCompanion(function1, obj);
                int i4 = ColorUtils + 41;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return singleSourceColorUtilsCompanion;
            }
        });
        final DigitalAccountWaitListRepository$insertAccountInWaitList$2 digitalAccountWaitListRepository$insertAccountInWaitList$2 = new DigitalAccountWaitListRepository$insertAccountInWaitList$2(this.IsEnabledMessage);
        Single<DigitalAccountWaitListFeedback> map = singleFlatMap.map(new Function() { // from class: br.com.xpinc.finance.activation.advertisement.data.repository.DigitalAccountWaitListRepository$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 31;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = digitalAccountWaitListRepository$insertAccountInWaitList$2;
                if (i4 == 0) {
                    return DigitalAccountWaitListRepository.ColorUtils(function12, obj);
                }
                DigitalAccountWaitListRepository.ColorUtils(function12, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ DigitalAccountWaitListFeedback ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        DigitalAccountWaitListFeedback digitalAccountWaitListFeedbackIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i3 = FlutterError + 27;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return digitalAccountWaitListFeedbackIsEnabledMessage;
    }

    public static /* synthetic */ SingleSource ColorUtils(DigitalAccountWaitListRepository digitalAccountWaitListRepository, DigitalAccountWaitListResponse digitalAccountWaitListResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(digitalAccountWaitListRepository, digitalAccountWaitListResponse);
        int i4 = FlutterError + 91;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceFlutterError;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(function1, obj);
        int i4 = IsEnabledMessage + 31;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceFlutterError;
    }
}
