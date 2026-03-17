package br.com.xpinc.finance.loading.data.datasource;

import br.com.xpinc.finance.financecomponents.allowlist.transference.ITEDFeatureFlag;
import br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda6;
import br.com.xpinc.finance.transference.service.ITransferenceRequestHandler;
import br.com.xpinc.finance.transference.service.model.TEDAllowListResponse;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u000e\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/loading/data/datasource/TransferenceFeatureFlagDataSource;", "Lbr/com/xpinc/finance/loading/data/datasource/IFeatureDataSource;", "Lbr/com/xpinc/finance/financecomponents/allowlist/transference/ITEDFeatureFlag;", "p0", "p1", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "p2", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p3", "<init>", "(Lbr/com/xpinc/finance/financecomponents/allowlist/transference/ITEDFeatureFlag;Lbr/com/xpinc/finance/financecomponents/allowlist/transference/ITEDFeatureFlag;Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/financecomponents/allowlist/transference/ITEDFeatureFlag;", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtils", "Lbr/com/xpinc/finance/transference/service/ITransferenceRequestHandler;", "FlutterError", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferenceFeatureFlagDataSource implements IFeatureDataSource {
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ITransferenceRequestHandler FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ITEDFeatureFlag IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ITEDFeatureFlag ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SchedulerFacade IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i;
        int i9 = ~((~i5) | i8);
        int i10 = i5 | i8;
        int i11 = i + i2 + i3 + ((-189913888) * i4) + ((-1809372279) * i6);
        int i12 = i11 * i11;
        int i13 = (((-554582804) * i) - 1671495680) + (10634006 * i2) + (i7 * 282608405) + (282608405 * i9) + ((-282608405) * i10) + ((-271974400) * i3) + (952107008 * i4) + (1092222976 * i6) + ((-70844416) * i12);
        int i14 = (i * 986545540) + 223666697 + (i2 * 986543778) + (i7 * (-881)) + (i9 * (-881)) + (i10 * 881) + (i3 * 986544659) + (i4 * 1843362976) + (i6 * (-1872984789)) + (i12 * (-2050686976));
        int i15 = i13 + (i14 * i14 * 1179713536);
        if (i15 == 1) {
            return FlutterError(objArr);
        }
        if (i15 == 2) {
            return ColorUtilsCompanion(objArr);
        }
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i16 = 2 % 2;
        int i17 = FlutterError + 119;
        Messages_gKt = i17 % 128;
        int i18 = i17 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i19 = FlutterError + 109;
        Messages_gKt = i19 % 128;
        int i20 = i19 % 2;
        return bool;
    }

    @Inject
    public TransferenceFeatureFlagDataSource(ITEDFeatureFlag iTEDFeatureFlag, ITEDFeatureFlag iTEDFeatureFlag2, ITransferenceRequestHandler iTransferenceRequestHandler, SchedulerFacade schedulerFacade) {
        Intrinsics.checkNotNullParameter(iTEDFeatureFlag, "");
        Intrinsics.checkNotNullParameter(iTEDFeatureFlag2, "");
        Intrinsics.checkNotNullParameter(iTransferenceRequestHandler, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        this.IsEnabledMessageCompanion = iTEDFeatureFlag;
        this.ColorUtils = iTEDFeatureFlag2;
        this.FlutterError = iTransferenceRequestHandler;
        this.IsEnabledMessage = schedulerFacade;
    }

    private static final Unit ColorUtils(Function2 function2, Object obj, Object obj2) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function2, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(obj2, "");
        Unit unit = (Unit) function2.invoke(obj, obj2);
        int i4 = Messages_gKt + 99;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj3 = null;
        obj3.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(TransferenceFeatureFlagDataSource transferenceFeatureFlagDataSource, Boolean bool, Boolean bool2) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferenceFeatureFlagDataSource, "");
        Intrinsics.checkNotNullParameter(bool, "");
        Intrinsics.checkNotNullParameter(bool2, "");
        transferenceFeatureFlagDataSource.IsEnabledMessageCompanion.FlutterError(bool2.booleanValue());
        transferenceFeatureFlagDataSource.ColorUtils.FlutterError(bool.booleanValue());
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 83;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final Boolean ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i3 = FlutterError + 105;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return bool;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        TEDAllowListResponse tEDAllowListResponse = (TEDAllowListResponse) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(tEDAllowListResponse, "");
        Boolean boolValueOf = Boolean.valueOf(tEDAllowListResponse.isAllowed());
        int i4 = FlutterError + 93;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return boolValueOf;
    }

    private static final Boolean ColorUtils(Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(th, "");
            Boolean bool = Boolean.FALSE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(th, "");
        Boolean bool2 = Boolean.FALSE;
        int i3 = FlutterError + 35;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return bool2;
    }

    private static final Boolean FlutterError(TEDAllowListResponse tEDAllowListResponse) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(tEDAllowListResponse, "");
            Boolean.valueOf(tEDAllowListResponse.isAllowed());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(tEDAllowListResponse, "");
        Boolean boolValueOf = Boolean.valueOf(tEDAllowListResponse.isAllowed());
        int i3 = Messages_gKt + 113;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return boolValueOf;
    }

    private static final Boolean IsEnabledMessage(Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        Boolean bool = Boolean.FALSE;
        int i4 = FlutterError + 13;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return (Boolean) IsEnabledMessageCompanion(new Object[]{function1, obj}, -1741107448, 1741107448, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
        }
        throw null;
    }

    private static final Boolean ColorUtils(TEDAllowListResponse tEDAllowListResponse) {
        return (Boolean) IsEnabledMessageCompanion(new Object[]{tEDAllowListResponse}, -2031032749, 2031032750, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
    }

    private static final Boolean IsEnabledMessage(Function1 function1, Object obj) {
        return (Boolean) IsEnabledMessageCompanion(new Object[]{function1, obj}, -1741107448, 1741107448, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
    }

    public static /* synthetic */ Boolean IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return (Boolean) IsEnabledMessageCompanion(new Object[]{function1, obj}, -2043754136, 2043754138, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
    }

    public static /* synthetic */ Boolean IsEnabledMessageCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(th);
        }
        IsEnabledMessage(th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(TransferenceFeatureFlagDataSource transferenceFeatureFlagDataSource, Boolean bool, Boolean bool2) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(transferenceFeatureFlagDataSource, bool, bool2);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(transferenceFeatureFlagDataSource, bool, bool2);
        int i3 = Messages_gKt + 75;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtils = ColorUtils(th);
        int i4 = Messages_gKt + 41;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 7 / 0;
        }
        return boolColorUtils;
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(TEDAllowListResponse tEDAllowListResponse) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = (Boolean) IsEnabledMessageCompanion(new Object[]{tEDAllowListResponse}, -2031032749, 2031032750, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
        int i4 = FlutterError + 3;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return bool;
        }
        throw null;
    }

    public static /* synthetic */ Boolean FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(function1, obj);
            throw null;
        }
        Boolean boolColorUtils = ColorUtils(function1, obj);
        int i3 = Messages_gKt + 47;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return boolColorUtils;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Function2 function2, Object obj, Object obj2) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(function2, obj, obj2);
        if (i3 == 0) {
            int i4 = 79 / 0;
        }
        int i5 = FlutterError + 95;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ Boolean IsEnabledMessageCompanion(TEDAllowListResponse tEDAllowListResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolFlutterError = FlutterError(tEDAllowListResponse);
        if (i3 == 0) {
            int i4 = 62 / 0;
        }
        int i5 = Messages_gKt + 57;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return boolFlutterError;
    }
}
