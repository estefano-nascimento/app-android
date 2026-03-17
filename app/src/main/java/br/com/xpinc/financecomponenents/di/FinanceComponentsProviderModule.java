package br.com.xpinc.financecomponenents.di;

import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IUUIDGenerationStrategy;
import br.com.xpinc.finance.financecomponents.patterns.strategy.RunningAppStrategy;
import br.com.xpinc.finance.financecomponents.patterns.strategy.UUIDGenerationStrategy;
import br.com.xpinc.finance.financecomponents.resultlistener.ActivityResultListener;
import br.com.xpinc.finance.financecomponents.resultlistener.ActivityResultListenerImpl;
import br.com.xpinc.financecomponenents.patterns.DateHelper;
import br.com.xpinc.financecomponenents.patterns.DispatcherFacade;
import br.com.xpinc.financecomponenents.patterns.DispatcherFacadeImpl;
import br.com.xpinc.financecomponenents.patterns.IDateHelper;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacadeImpl;
import br.com.xpinc.financecomponenents.patterns.validation.CNPJValidationStrategy;
import br.com.xpinc.financecomponenents.patterns.validation.CPFValidationStrategy;
import br.com.xpinc.financecomponenents.success.model.IListViewHelper;
import br.com.xpinc.financecomponenents.success.model.ListViewHelper;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u0007\u0010\u000fJ\u0017\u0010\u000b\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u000b\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0013H'¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0017H'¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u0019\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u001bH'¢\u0006\u0004\b\u0019\u0010\u001d"}, d2 = {"Lbr/com/xpinc/financecomponenents/di/FinanceComponentsProviderModule;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacadeImpl;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "FlutterError", "(Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacadeImpl;)Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "Lbr/com/xpinc/financecomponenents/patterns/DateHelper;", "Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/financecomponenents/patterns/DateHelper;)Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;", "Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacadeImpl;", "Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacade;", "(Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacadeImpl;)Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacade;", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/RunningAppStrategy;", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "(Lbr/com/xpinc/finance/financecomponents/patterns/strategy/RunningAppStrategy;)Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "Lbr/com/xpinc/finance/financecomponents/resultlistener/ActivityResultListenerImpl;", "Lbr/com/xpinc/finance/financecomponents/resultlistener/ActivityResultListener;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/financecomponents/resultlistener/ActivityResultListenerImpl;)Lbr/com/xpinc/finance/financecomponents/resultlistener/ActivityResultListener;", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/UUIDGenerationStrategy;", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IUUIDGenerationStrategy;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/financecomponents/patterns/strategy/UUIDGenerationStrategy;)Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IUUIDGenerationStrategy;", "Lbr/com/xpinc/financecomponenents/success/model/ListViewHelper;", "Lbr/com/xpinc/financecomponenents/success/model/IListViewHelper;", "(Lbr/com/xpinc/financecomponenents/success/model/ListViewHelper;)Lbr/com/xpinc/financecomponenents/success/model/IListViewHelper;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class FinanceComponentsProviderModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract ActivityResultListener ColorUtilsCompanion(ActivityResultListenerImpl p0);

    @Binds
    public abstract DispatcherFacade FlutterError(DispatcherFacadeImpl p0);

    @Binds
    public abstract SchedulerFacade FlutterError(SchedulerFacadeImpl p0);

    @Binds
    public abstract IUUIDGenerationStrategy IsEnabledMessage(UUIDGenerationStrategy p0);

    @Binds
    public abstract IListViewHelper IsEnabledMessage(ListViewHelper p0);

    @Binds
    public abstract IRunningAppStrategy IsEnabledMessageCompanion(RunningAppStrategy p0);

    @Binds
    public abstract IDateHelper IsEnabledMessageCompanion(DateHelper p0);

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/financecomponenents/di/FinanceComponentsProviderModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/patterns/validation/CNPJValidationStrategy;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/financecomponenents/patterns/validation/CNPJValidationStrategy;", "Lbr/com/xpinc/financecomponenents/patterns/validation/CPFValidationStrategy;", "ColorUtils", "()Lbr/com/xpinc/financecomponenents/patterns/validation/CPFValidationStrategy;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final CNPJValidationStrategy IsEnabledMessageCompanion() {
            int i = 2 % 2;
            CNPJValidationStrategy cNPJValidationStrategy = new CNPJValidationStrategy();
            int i2 = ColorUtilsCompanion + 27;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return cNPJValidationStrategy;
        }

        @Provides
        @JvmStatic
        public final CPFValidationStrategy ColorUtils() {
            int i = 2 % 2;
            CPFValidationStrategy cPFValidationStrategy = new CPFValidationStrategy();
            int i2 = ColorUtilsCompanion + 25;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return cPFValidationStrategy;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final CPFValidationStrategy IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CPFValidationStrategy cPFValidationStrategyColorUtils = INSTANCE.ColorUtils();
        int i4 = IsEnabledMessageCompanion + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return cPFValidationStrategyColorUtils;
    }

    @Provides
    @JvmStatic
    public static final CNPJValidationStrategy ColorUtils() {
        CNPJValidationStrategy cNPJValidationStrategyIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            cNPJValidationStrategyIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion();
            int i3 = 59 / 0;
        } else {
            cNPJValidationStrategyIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion();
        }
        int i4 = ColorUtils + 97;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return cNPJValidationStrategyIsEnabledMessageCompanion;
    }

    static {
        int i = ColorUtilsCompanion + 15;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
