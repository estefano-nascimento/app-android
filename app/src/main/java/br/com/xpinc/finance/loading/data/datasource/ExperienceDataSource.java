package br.com.xpinc.finance.loading.data.datasource;

import br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler;
import br.com.xpinc.finance.financecomponents.allowlist.insurance.IInsuranceFeatureFlag;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/finance/loading/data/datasource/ExperienceDataSource;", "Lbr/com/xpinc/finance/loading/data/datasource/IFeatureDataSource;", "Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;", "p0", "Lbr/com/xpinc/finance/financecomponents/allowlist/insurance/IInsuranceFeatureFlag;", "p1", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p2", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;Lbr/com/xpinc/finance/financecomponents/allowlist/insurance/IInsuranceFeatureFlag;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;", "IsEnabledMessageCompanion", "ColorUtils", "Lbr/com/xpinc/finance/financecomponents/allowlist/insurance/IInsuranceFeatureFlag;", "FlutterError", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExperienceDataSource implements IFeatureDataSource {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IInsuranceFeatureFlag FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IDigitalAccountRequestHandler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SchedulerFacade ColorUtils;

    @Inject
    public ExperienceDataSource(IDigitalAccountRequestHandler iDigitalAccountRequestHandler, IInsuranceFeatureFlag iInsuranceFeatureFlag, SchedulerFacade schedulerFacade) {
        Intrinsics.checkNotNullParameter(iDigitalAccountRequestHandler, "");
        Intrinsics.checkNotNullParameter(iInsuranceFeatureFlag, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        this.IsEnabledMessageCompanion = iDigitalAccountRequestHandler;
        this.FlutterError = iInsuranceFeatureFlag;
        this.ColorUtils = schedulerFacade;
    }

    private static final Unit ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Unit unit = (Unit) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 107;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 40 / 0;
        }
        return unit;
    }

    private static final Unit ColorUtilsCompanion(ExperienceDataSource experienceDataSource, Boolean bool) {
        Unit unit;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(experienceDataSource, "");
            Intrinsics.checkNotNullParameter(bool, "");
            experienceDataSource.FlutterError.IsEnabledMessageCompanion(bool.booleanValue());
            unit = Unit.INSTANCE;
            int i3 = 74 / 0;
        } else {
            Intrinsics.checkNotNullParameter(experienceDataSource, "");
            Intrinsics.checkNotNullParameter(bool, "");
            experienceDataSource.FlutterError.IsEnabledMessageCompanion(bool.booleanValue());
            unit = Unit.INSTANCE;
        }
        int i4 = IsEnabledMessageCompanion + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 50 / 0;
        }
        return unit;
    }

    private static final Boolean IsEnabledMessage(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        Boolean bool = Boolean.FALSE;
        int i4 = FlutterError + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(function1, obj);
        }
        ColorUtilsCompanion(function1, obj);
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(ExperienceDataSource experienceDataSource, Boolean bool) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(experienceDataSource, bool);
        if (i3 != 0) {
            int i4 = 49 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Boolean IsEnabledMessageCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage(th);
            throw null;
        }
        Boolean boolIsEnabledMessage = IsEnabledMessage(th);
        int i3 = IsEnabledMessageCompanion + 61;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return boolIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }
}
