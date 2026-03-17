package br.com.xpinc.finance.activation.advertisement.data.repository;

import br.com.xpinc.finance.activation.advertisement.domain.boundaries.IDigitalAccountActivationAntiFraudRepository;
import br.com.xpinc.finance.activation.service.IActivationRequestHandler;
import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4;
import io.reactivex.Maybe;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u000f\u001a\u001a\u0012\b\u0012\u0006*\u00020\t0\t*\f\u0012\b\u0012\u0006*\u00020\t0\t0\f0\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/data/repository/DigitalAccountActivationAntiFraudRepository;", "Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountActivationAntiFraudRepository;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "Lbr/com/xpinc/finance/activation/service/IActivationRequestHandler;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;Lbr/com/xpinc/finance/activation/service/IActivationRequestHandler;)V", "Lio/reactivex/Single;", "", "ColorUtils", "()Lio/reactivex/Single;", "Lio/reactivex/Maybe;", "IsEnabledMessageCompanion", "()Lio/reactivex/Maybe;", "FlutterError", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "Lbr/com/xpinc/finance/activation/service/IActivationRequestHandler;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountActivationAntiFraudRepository implements IDigitalAccountActivationAntiFraudRepository {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IActivationRequestHandler ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ICache FlutterError;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i2;
        int i9 = (~i4) | i8;
        int i10 = i7 | (~i9);
        int i11 = i4 | i8;
        int i12 = ~(i9 | i6);
        int i13 = i2 + i6 + i3 + (1075552530 * i5) + ((-1519595880) * i);
        int i14 = i13 * i13;
        int i15 = (((-1050772794) * i2) - 1639710720) + ((-2116975300) * i6) + (i10 * (-533101253)) + (533101253 * i11) + ((-533101253) * i12) + ((-1583874048) * i3) + ((-189792256) * i5) + (1111490560 * i) + (1415839744 * i14);
        int i16 = (i2 * 251836610) + 257048825 + (i6 * 251838484) + (i10 * 937) + (i11 * (-937)) + (i12 * 937) + (i3 * 251837547) + (i5 * 1710852742) + (i * (-1855850104)) + (i14 * (-1244921856));
        return i15 + ((i16 * i16) * (-1300496384)) != 1 ? ColorUtils(objArr) : FlutterError(objArr);
    }

    @Inject
    public DigitalAccountActivationAntiFraudRepository(ICache iCache, IActivationRequestHandler iActivationRequestHandler) {
        Intrinsics.checkNotNullParameter(iCache, "");
        Intrinsics.checkNotNullParameter(iActivationRequestHandler, "");
        this.FlutterError = iCache;
        this.ColorUtils = iActivationRequestHandler;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/data/repository/DigitalAccountActivationAntiFraudRepository$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.activation.advertisement.domain.boundaries.IDigitalAccountActivationAntiFraudRepository
    public final Single<Boolean> ColorUtils() {
        Single<Boolean> singleFirstOrError;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessageCompanion = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
            singleFirstOrError = Maybe.concat(IsEnabledMessageCompanion(), (Maybe) IsEnabledMessage(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -550455959, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, new Object[]{this}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 550455959)).firstOrError();
            Intrinsics.checkNotNullExpressionValue(singleFirstOrError, "");
            int i3 = 12 / 0;
        } else {
            int iIsEnabledMessageCompanion2 = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
            singleFirstOrError = Maybe.concat(IsEnabledMessageCompanion(), (Maybe) IsEnabledMessage(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -550455959, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion2, new Object[]{this}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 550455959)).firstOrError();
            Intrinsics.checkNotNullExpressionValue(singleFirstOrError, "");
        }
        int i4 = IsEnabledMessageCompanion + 31;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return singleFirstOrError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final Maybe<Boolean> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Maybe<Boolean> maybeFromCallable = Maybe.fromCallable(new Callable() { // from class: br.com.xpinc.finance.activation.advertisement.data.repository.DigitalAccountActivationAntiFraudRepository$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 17;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {this.IsEnabledMessageCompanion};
                    throw null;
                }
                Object[] objArr2 = {this.IsEnabledMessageCompanion};
                Boolean bool = (Boolean) DigitalAccountActivationAntiFraudRepository.IsEnabledMessage(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 273847214, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), objArr2, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -273847213);
                int i4 = ColorUtilsCompanion + 81;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return bool;
            }
        });
        Intrinsics.checkNotNullExpressionValue(maybeFromCallable, "");
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return maybeFromCallable;
    }

    private static final Boolean ColorUtilsCompanion(DigitalAccountActivationAntiFraudRepository digitalAccountActivationAntiFraudRepository) {
        Boolean bool;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalAccountActivationAntiFraudRepository, "");
            bool = (Boolean) digitalAccountActivationAntiFraudRepository.FlutterError.ColorUtils("FinanceUseAntiFraudSDKOnDigitalAccountActivation");
            int i3 = 19 / 0;
        } else {
            Intrinsics.checkNotNullParameter(digitalAccountActivationAntiFraudRepository, "");
            bool = (Boolean) digitalAccountActivationAntiFraudRepository.FlutterError.ColorUtils("FinanceUseAntiFraudSDKOnDigitalAccountActivation");
        }
        int i4 = ColorUtils + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    private static final Unit FlutterError(DigitalAccountActivationAntiFraudRepository digitalAccountActivationAntiFraudRepository, Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountActivationAntiFraudRepository, "");
            ICache iCache = digitalAccountActivationAntiFraudRepository.FlutterError;
            Intrinsics.checkNotNull(bool);
            iCache.ColorUtils("FinanceUseAntiFraudSDKOnDigitalAccountActivation", bool);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(digitalAccountActivationAntiFraudRepository, "");
        ICache iCache2 = digitalAccountActivationAntiFraudRepository.FlutterError;
        Intrinsics.checkNotNull(bool);
        iCache2.ColorUtils("FinanceUseAntiFraudSDKOnDigitalAccountActivation", bool);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ColorUtils + 101;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ColorUtils + 57;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit FlutterError(DigitalAccountActivationAntiFraudRepository digitalAccountActivationAntiFraudRepository) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountActivationAntiFraudRepository, "");
        digitalAccountActivationAntiFraudRepository.FlutterError.IsEnabledMessageCompanion("FinanceUseAntiFraudSDKOnDigitalAccountActivation");
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 15;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final DigitalAccountActivationAntiFraudRepository digitalAccountActivationAntiFraudRepository = (DigitalAccountActivationAntiFraudRepository) objArr[0];
        int i = 2 % 2;
        Single<Boolean> singleIsEnabledMessage = digitalAccountActivationAntiFraudRepository.ColorUtils.IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.data.repository.DigitalAccountActivationAntiFraudRepository$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 59;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = DigitalAccountActivationAntiFraudRepository.ColorUtils(this.IsEnabledMessageCompanion, (Boolean) obj);
                int i5 = IsEnabledMessage + 43;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        };
        Single<Boolean> singleDoOnSuccess = singleIsEnabledMessage.doOnSuccess(new Consumer() { // from class: br.com.xpinc.finance.activation.advertisement.data.repository.DigitalAccountActivationAntiFraudRepository$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 49;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    DigitalAccountActivationAntiFraudRepository.FlutterError(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                DigitalAccountActivationAntiFraudRepository.FlutterError(function1, obj);
                int i4 = ColorUtilsCompanion + 27;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 96 / 0;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.activation.advertisement.data.repository.DigitalAccountActivationAntiFraudRepository$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 99;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = DigitalAccountActivationAntiFraudRepository.ColorUtils(this.IsEnabledMessageCompanion);
                int i5 = FlutterError + 33;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        };
        Maybe<Boolean> maybe = singleDoOnSuccess.doOnError(new Consumer() { // from class: br.com.xpinc.finance.activation.advertisement.data.repository.DigitalAccountActivationAntiFraudRepository$$ExternalSyntheticLambda4
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 67;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    DigitalAccountActivationAntiFraudRepository.ColorUtils(function12, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                DigitalAccountActivationAntiFraudRepository.ColorUtils(function12, obj);
                int i4 = IsEnabledMessageCompanion + 119;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 1 / 0;
                }
            }
        }).toMaybe();
        int i2 = ColorUtils + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 55 / 0;
        }
        return maybe;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        DigitalAccountActivationAntiFraudRepository digitalAccountActivationAntiFraudRepository = (DigitalAccountActivationAntiFraudRepository) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtilsCompanion = ColorUtilsCompanion(digitalAccountActivationAntiFraudRepository);
        int i4 = IsEnabledMessageCompanion + 31;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return boolColorUtilsCompanion;
    }

    private final Maybe<Boolean> FlutterError() {
        Object[] objArr = {this};
        return (Maybe) IsEnabledMessage(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -550455959, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), objArr, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 550455959);
    }

    static {
        int i = ToggleMessage + 125;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 53 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtils(DigitalAccountActivationAntiFraudRepository digitalAccountActivationAntiFraudRepository, Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(digitalAccountActivationAntiFraudRepository, bool);
        }
        FlutterError(digitalAccountActivationAntiFraudRepository, bool);
        throw null;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = IsEnabledMessageCompanion + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Boolean IsEnabledMessage(DigitalAccountActivationAntiFraudRepository digitalAccountActivationAntiFraudRepository) {
        Object[] objArr = {digitalAccountActivationAntiFraudRepository};
        return (Boolean) IsEnabledMessage(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 273847214, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), objArr, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -273847213);
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        int i4 = IsEnabledMessageCompanion + 43;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(DigitalAccountActivationAntiFraudRepository digitalAccountActivationAntiFraudRepository) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(digitalAccountActivationAntiFraudRepository);
            throw null;
        }
        Unit unitFlutterError = FlutterError(digitalAccountActivationAntiFraudRepository);
        int i3 = ColorUtils + 15;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }
}
