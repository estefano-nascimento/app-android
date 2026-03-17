package br.com.xpinc.widgets.tabbar.data.memory;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.widgets.tabbar.data.TabBarRepository;
import br.com.xpinc.widgets.tabbar.data.model.TabBarList;
import br.com.xpinc.widgets.tabbar.decorator.TabBarDecorator;
import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\f\u0012\b\u0012\u0006*\u00020\u00020\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/data/memory/TabBarMemoryRepository;", "Lbr/com/xpinc/widgets/tabbar/decorator/TabBarDecorator;", "Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;", "p0", "Lbr/com/xpinc/widgets/tabbar/data/TabBarRepository;", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "<init>", "(Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;Lbr/com/xpinc/widgets/tabbar/data/TabBarRepository;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Lio/reactivex/Flowable;", "FlutterError", "()Lio/reactivex/Flowable;", "Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;", "ColorUtilsCompanion", "ColorUtils", "Lbr/com/xpinc/widgets/tabbar/data/TabBarRepository;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TabBarMemoryRepository extends TabBarDecorator {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final TabBarRepository ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TabBarList ColorUtilsCompanion;
    private final IReporter IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public TabBarMemoryRepository(TabBarList tabBarList, TabBarRepository tabBarRepository, IReporter iReporter) {
        super(tabBarRepository);
        Intrinsics.checkNotNullParameter(tabBarList, "");
        Intrinsics.checkNotNullParameter(tabBarRepository, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.ColorUtilsCompanion = tabBarList;
        this.ColorUtils = tabBarRepository;
        this.IsEnabledMessageCompanion = iReporter;
    }

    private static final Publisher IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Publisher) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.widgets.tabbar.decorator.TabBarDecorator, br.com.xpinc.widgets.tabbar.data.TabBarRepository
    public final Flowable<TabBarList> FlutterError() {
        int i = 2 % 2;
        Flowable<TabBarList> flowableFlutterError = this.ColorUtils.FlutterError();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.widgets.tabbar.data.memory.TabBarMemoryRepository$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 89;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherIsEnabledMessage = TabBarMemoryRepository.IsEnabledMessage(this.IsEnabledMessage, (Throwable) obj);
                int i5 = FlutterError + 85;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return publisherIsEnabledMessage;
            }
        };
        Flowable<TabBarList> flowableOnErrorResumeNext = flowableFlutterError.onErrorResumeNext(new Function() { // from class: br.com.xpinc.widgets.tabbar.data.memory.TabBarMemoryRepository$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 1;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherColorUtils = TabBarMemoryRepository.ColorUtils(function1, obj);
                int i5 = IsEnabledMessageCompanion + 5;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return publisherColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableOnErrorResumeNext, "");
        int i2 = IsEnabledMessage + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return flowableOnErrorResumeNext;
    }

    private static final Publisher ColorUtilsCompanion(TabBarMemoryRepository tabBarMemoryRepository, Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(tabBarMemoryRepository, "");
        Intrinsics.checkNotNullParameter(th, "");
        tabBarMemoryRepository.IsEnabledMessageCompanion.FlutterError(th);
        Flowable flowableJust = Flowable.just(tabBarMemoryRepository.ColorUtilsCompanion);
        int i4 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return flowableJust;
    }

    public static /* synthetic */ Publisher ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(function1, obj);
        }
        IsEnabledMessageCompanion(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Publisher IsEnabledMessage(TabBarMemoryRepository tabBarMemoryRepository, Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(tabBarMemoryRepository, th);
            throw null;
        }
        Publisher publisherColorUtilsCompanion = ColorUtilsCompanion(tabBarMemoryRepository, th);
        int i3 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return publisherColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }
}
