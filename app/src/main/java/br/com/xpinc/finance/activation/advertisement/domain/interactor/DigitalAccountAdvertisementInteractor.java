package br.com.xpinc.finance.activation.advertisement.domain.interactor;

import br.com.xpinc.finance.activation.advertisement.domain.boundaries.IDigitalAccountActivationAntiFraudRepository;
import br.com.xpinc.finance.activation.advertisement.domain.boundaries.IDigitalAccountBannerRepository;
import br.com.xpinc.finance.activation.advertisement.domain.boundaries.IDigitalAccountWaitListRepository;
import br.com.xpinc.finance.activation.advertisement.domain.model.DigitalAccountBanner;
import br.com.xpinc.finance.activation.advertisement.domain.model.DigitalAccountWaitListFeedback;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\nH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u0019\u0010\u0011\u001a\f\u0012\b\u0012\u0006*\u00020\u00100\u00100\nH\u0016¢\u0006\u0004\b\u0011\u0010\rJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\nH\u0016¢\u0006\u0004\b\u0012\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/domain/interactor/DigitalAccountAdvertisementInteractor;", "Lbr/com/xpinc/finance/activation/advertisement/domain/interactor/IDigitalAccountAdvertisementInteractor;", "Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountWaitListRepository;", "p0", "Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountBannerRepository;", "p1", "Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountActivationAntiFraudRepository;", "p2", "<init>", "(Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountWaitListRepository;Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountBannerRepository;Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountActivationAntiFraudRepository;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountWaitListFeedback;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner;", "FlutterError", "", "IsEnabledMessage", "ColorUtils", "Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountWaitListRepository;", "Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountBannerRepository;", "Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountActivationAntiFraudRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountAdvertisementInteractor implements IDigitalAccountAdvertisementInteractor {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IDigitalAccountBannerRepository FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IDigitalAccountActivationAntiFraudRepository IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IDigitalAccountWaitListRepository ColorUtils;

    @Inject
    public DigitalAccountAdvertisementInteractor(IDigitalAccountWaitListRepository iDigitalAccountWaitListRepository, IDigitalAccountBannerRepository iDigitalAccountBannerRepository, IDigitalAccountActivationAntiFraudRepository iDigitalAccountActivationAntiFraudRepository) {
        Intrinsics.checkNotNullParameter(iDigitalAccountWaitListRepository, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountBannerRepository, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountActivationAntiFraudRepository, "");
        this.ColorUtils = iDigitalAccountWaitListRepository;
        this.FlutterError = iDigitalAccountBannerRepository;
        this.IsEnabledMessage = iDigitalAccountActivationAntiFraudRepository;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.domain.interactor.IDigitalAccountAdvertisementInteractor
    public final Single<DigitalAccountWaitListFeedback> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Single<DigitalAccountWaitListFeedback> singleIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return singleIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.domain.interactor.IDigitalAccountAdvertisementInteractor
    public final Single<DigitalAccountBanner> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Single<DigitalAccountBanner> singleIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return singleIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static final Boolean IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Boolean) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static final Boolean IsEnabledMessageCompanion(DigitalAccountBanner digitalAccountBanner) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountBanner, "");
        Boolean boolValueOf = Boolean.valueOf(!(digitalAccountBanner instanceof DigitalAccountBanner.Offer.Activation));
        int i4 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return boolValueOf;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.domain.interactor.IDigitalAccountAdvertisementInteractor
    public final Single<Boolean> IsEnabledMessage() {
        int i = 2 % 2;
        Single<DigitalAccountBanner> singleIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.domain.interactor.DigitalAccountAdvertisementInteractor$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 97;
                IsEnabledMessageCompanion = i3 % 128;
                DigitalAccountBanner digitalAccountBanner = (DigitalAccountBanner) obj;
                if (i3 % 2 != 0) {
                    DigitalAccountAdvertisementInteractor.ColorUtilsCompanion(digitalAccountBanner);
                    throw null;
                }
                Boolean boolColorUtilsCompanion = DigitalAccountAdvertisementInteractor.ColorUtilsCompanion(digitalAccountBanner);
                int i4 = FlutterError + 77;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 40 / 0;
                }
                return boolColorUtilsCompanion;
            }
        };
        Single map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.finance.activation.advertisement.domain.interactor.DigitalAccountAdvertisementInteractor$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 59;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolIsEnabledMessageCompanion = DigitalAccountAdvertisementInteractor.IsEnabledMessageCompanion(function1, obj);
                if (i4 == 0) {
                    int i5 = 73 / 0;
                }
                return boolIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.domain.interactor.IDigitalAccountAdvertisementInteractor
    public final Single<Boolean> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Single<Boolean> singleColorUtils = this.IsEnabledMessage.ColorUtils();
        int i3 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return singleColorUtils;
    }

    public static /* synthetic */ Boolean IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(function1, obj);
        }
        IsEnabledMessage(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(DigitalAccountBanner digitalAccountBanner) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessageCompanion = IsEnabledMessageCompanion(digitalAccountBanner);
        int i4 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return boolIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
