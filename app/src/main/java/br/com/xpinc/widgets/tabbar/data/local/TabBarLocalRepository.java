package br.com.xpinc.widgets.tabbar.data.local;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.widgets.tabbar.data.TabBarRepository;
import br.com.xpinc.widgets.tabbar.data.model.TabBarList;
import br.com.xpinc.widgets.tabbar.decorator.TabBarDecorator;
import br.com.xpinc.widgets.tabbar.domain.TabBarMapper;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0010\u001a\u001a\u0012\b\u0012\u0006*\u00020\u000f0\u000f*\f\u0012\b\u0012\u0006*\u00020\u000f0\u000f0\u000e0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0010\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001a"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/data/local/TabBarLocalRepository;", "Lbr/com/xpinc/widgets/tabbar/decorator/TabBarDecorator;", "Lbr/com/xpinc/widgets/tabbar/data/TabBarRepository;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "Lbr/com/xpinc/widgets/tabbar/domain/TabBarMapper;", "p2", "Lio/reactivex/Scheduler;", "p3", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p4", "<init>", "(Lbr/com/xpinc/widgets/tabbar/data/TabBarRepository;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Lbr/com/xpinc/widgets/tabbar/domain/TabBarMapper;Lio/reactivex/Scheduler;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;", "FlutterError", "()Lio/reactivex/Flowable;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/widgets/tabbar/data/TabBarRepository;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Lbr/com/xpinc/widgets/tabbar/domain/TabBarMapper;", "IsEnabledMessage", "ColorUtilsCompanion", "Lio/reactivex/Scheduler;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TabBarLocalRepository extends TabBarDecorator {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    private final CustomerCache ColorUtils;
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TabBarMapper IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IReporter FlutterError;
    private final TabBarRepository IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public TabBarLocalRepository(TabBarRepository tabBarRepository, CustomerCache customerCache, TabBarMapper tabBarMapper, Scheduler scheduler, IReporter iReporter) {
        super(tabBarRepository);
        Intrinsics.checkNotNullParameter(tabBarRepository, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(tabBarMapper, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.IsEnabledMessageCompanion = tabBarRepository;
        this.ColorUtils = customerCache;
        this.IsEnabledMessage = tabBarMapper;
        this.ColorUtilsCompanion = scheduler;
        this.FlutterError = iReporter;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 119;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.widgets.tabbar.decorator.TabBarDecorator, br.com.xpinc.widgets.tabbar.data.TabBarRepository
    public final Flowable<TabBarList> FlutterError() {
        int i = 2 % 2;
        Flowable<TabBarList> flowableObserveOn = this.IsEnabledMessageCompanion.FlutterError().observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.widgets.tabbar.data.local.TabBarLocalRepository$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 71;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = TabBarLocalRepository.ColorUtils(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = FlutterError + 75;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 2 / 0;
                }
                return unitColorUtils;
            }
        };
        Flowable<TabBarList> flowableDoOnError = flowableObserveOn.doOnError(new Consumer() { // from class: br.com.xpinc.widgets.tabbar.data.local.TabBarLocalRepository$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 39;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                TabBarLocalRepository.IsEnabledMessageCompanion(function1, obj);
                int i5 = FlutterError + 31;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = ToggleMessageCompanion + 19;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return flowableDoOnError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(TabBarLocalRepository tabBarLocalRepository, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 9;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(tabBarLocalRepository, "");
        IReporter iReporter = tabBarLocalRepository.FlutterError;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 33;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(TabBarLocalRepository tabBarLocalRepository, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 99;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(tabBarLocalRepository, th);
        int i4 = ToggleMessageCompanion + 73;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 20 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 63;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 81 / 0;
        }
    }
}
