package br.com.xp.productoperations.flow.dateSelector.di;

import androidx.view.ViewModel;
import br.com.xp.productoperations.flow.dateSelector.presentation.DatePickerInvestmentFlowViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.riskgenius.authorize.domain.SetScheduledOrderUseCase;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.library.di.QualifiersKt;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/flow/dateSelector/di/DatePickerViewModelModule;", "", "<init>", "()V", "Lbr/com/xp/productoperations/flow/dateSelector/presentation/DatePickerInvestmentFlowViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xp/productoperations/flow/dateSelector/presentation/DatePickerInvestmentFlowViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class DatePickerViewModelModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel FlutterError(DatePickerInvestmentFlowViewModel p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/flow/dateSelector/di/DatePickerViewModelModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/riskgenius/config/XpRiskGeniusSdk;", "p0", "Lbr/com/xpinc/riskgenius/authorize/domain/SetScheduledOrderUseCase;", "ColorUtils", "(Lbr/com/xpinc/riskgenius/config/XpRiskGeniusSdk;)Lbr/com/xpinc/riskgenius/authorize/domain/SetScheduledOrderUseCase;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final SetScheduledOrderUseCase ColorUtils(XpRiskGeniusSdk p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            StringQualifier stringQualifierWakelockPlusApi = QualifiersKt.WakelockPlusApi();
            Scope scope = p0.FlutterError().IsEnabledMessage.IsEnabledMessageCompanion;
            if (scope == null) {
                throw new IllegalStateException("No root scoped initialized".toString());
            }
            int i2 = ColorUtilsCompanion + 9;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 5 % 5;
            }
            SetScheduledOrderUseCase setScheduledOrderUseCase = (SetScheduledOrderUseCase) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), stringQualifierWakelockPlusApi, null)).ColorUtils(Reflection.getOrCreateKotlinClass(SetScheduledOrderUseCase.class), null, null);
            int i4 = ColorUtilsCompanion + 123;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return setScheduledOrderUseCase;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final SetScheduledOrderUseCase IsEnabledMessageCompanion(XpRiskGeniusSdk xpRiskGeniusSdk) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            INSTANCE.ColorUtils(xpRiskGeniusSdk);
            throw null;
        }
        SetScheduledOrderUseCase setScheduledOrderUseCaseColorUtils = INSTANCE.ColorUtils(xpRiskGeniusSdk);
        int i3 = ColorUtils + 53;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return setScheduledOrderUseCaseColorUtils;
    }

    static {
        int i = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
