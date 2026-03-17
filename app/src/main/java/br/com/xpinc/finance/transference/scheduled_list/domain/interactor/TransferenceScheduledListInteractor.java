package br.com.xpinc.finance.transference.scheduled_list.domain.interactor;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.transference.scheduled_list.data.repository.ITransferenceScheduledListRepository;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.finance.transference.service.model.CancelWithdrawalResponse;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\u0006\u0010\u0003\u001a\u00020\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/domain/interactor/TransferenceScheduledListInteractor;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/interactor/ITransferenceScheduledListInteractor;", "Lbr/com/xpinc/finance/transference/scheduled_list/data/repository/ITransferenceScheduledListRepository;", "p0", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "p1", "<init>", "(Lbr/com/xpinc/finance/transference/scheduled_list/data/repository/ITransferenceScheduledListRepository;Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;)V", "Lio/reactivex/Single;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "", "", "", "", "ColorUtilsCompanion", "(JLjava/util/List;)Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xpinc/finance/transference/scheduled_list/data/repository/ITransferenceScheduledListRepository;", "FlutterError", "IsEnabledMessage", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferenceScheduledListInteractor implements ITransferenceScheduledListInteractor {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ITransferenceScheduledListRepository FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FutureWithdrawalVO ColorUtils;

    @Inject
    public TransferenceScheduledListInteractor(ITransferenceScheduledListRepository iTransferenceScheduledListRepository, FutureWithdrawalVO futureWithdrawalVO) {
        Intrinsics.checkNotNullParameter(iTransferenceScheduledListRepository, "");
        this.FlutterError = iTransferenceScheduledListRepository;
        this.ColorUtils = futureWithdrawalVO;
    }

    @Override // br.com.xpinc.finance.transference.scheduled_list.domain.interactor.ITransferenceScheduledListInteractor
    public final Single<FutureWithdrawalVO> IsEnabledMessageCompanion() throws ClassNotFoundException {
        Single<FutureWithdrawalVO> singleFlutterError;
        int i = 2 % 2;
        FutureWithdrawalVO futureWithdrawalVO = this.ColorUtils;
        if (futureWithdrawalVO == null || (singleFlutterError = TransferenceScheduledListInteractorKt.FlutterError(futureWithdrawalVO)) == null) {
            throw new ClassNotFoundException("instance of futureWithdrawal not found");
        }
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 101;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 21;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 77 / 0;
        }
        return singleFlutterError;
    }

    private static final Boolean ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Boolean) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.scheduled_list.domain.interactor.ITransferenceScheduledListInteractor
    public final Single<Boolean> ColorUtilsCompanion(long p0, List<String> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Single<XPDigitalAccountBody<CancelWithdrawalResponse>> singleFlutterError = this.FlutterError.FlutterError(p0, p1);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.scheduled_list.domain.interactor.TransferenceScheduledListInteractor$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 73;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolColorUtils = TransferenceScheduledListInteractor.ColorUtils((XPDigitalAccountBody) obj);
                int i5 = IsEnabledMessageCompanion + 51;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return boolColorUtils;
            }
        };
        Single map = singleFlutterError.map(new Function() { // from class: br.com.xpinc.finance.transference.scheduled_list.domain.interactor.TransferenceScheduledListInteractor$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 125;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolFlutterError = TransferenceScheduledListInteractor.FlutterError(function1, obj);
                int i5 = FlutterError + 29;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return boolFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Boolean IsEnabledMessage(XPDigitalAccountBody xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
            Boolean.valueOf(((CancelWithdrawalResponse) xPDigitalAccountBody.getResult()).getCancelled());
            throw null;
        }
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        Boolean boolValueOf = Boolean.valueOf(((CancelWithdrawalResponse) xPDigitalAccountBody.getResult()).getCancelled());
        int i3 = FlutterError + 81;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return boolValueOf;
    }

    public static /* synthetic */ Boolean FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtils = ColorUtils(function1, obj);
        int i4 = ColorUtilsCompanion + 99;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return boolColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ Boolean ColorUtils(XPDigitalAccountBody xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessage = IsEnabledMessage(xPDigitalAccountBody);
        if (i3 == 0) {
            int i4 = 72 / 0;
        }
        return boolIsEnabledMessage;
    }
}
