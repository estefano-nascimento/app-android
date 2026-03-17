package br.com.xpinc.widgets.tabbar.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.flavor.Flavor;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl;
import br.com.xpinc.widgets.tabbar.data.TabBarAnalytics;
import br.com.xpinc.widgets.tabbar.data.model.ModalPendency;
import br.com.xpinc.widgets.tabbar.data.model.TabBarItem;
import br.com.xpinc.widgets.tabbar.data.model.TabBarList;
import br.com.xpinc.widgets.tabbar.domain.TabBarInteractor;
import br.com.xpinc.widgets.tabbar.domain.TabBarListObserver;
import br.com.xpinc.widgets.tabbar.domain.model.TabBar;
import br.com.xpinc.widgets.tabbar.domain.model.TabBarNavigation;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001BO\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010 J\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010!J\r\u0010\u001c\u001a\u00020\"¢\u0006\u0004\b\u001c\u0010#R\u0014\u0010\u001c\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010$R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0018\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u001e\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010*R\u0014\u0010&\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010+\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010-R\u0014\u00100\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R \u0010(\u001a\b\u0012\u0004\u0012\u000202018\u0001X\u0080\u0004¢\u0006\f\n\u0004\b0\u00103\u001a\u0004\b%\u00104R \u0010.\u001a\b\u0012\u0004\u0012\u000206058\u0001X\u0081\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b+\u00109R \u0010;\u001a\b\u0012\u0004\u0012\u00020:018\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u001e\u00103\u001a\u0004\b\u0018\u00104R\u0014\u0010>\u001a\u00020<8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010="}, d2 = {"Lbr/com/xpinc/widgets/tabbar/presentation/TabBarViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "", "Lbr/com/xpinc/widgets/tabbar/domain/model/TabBarNavigation;", "p2", "Lbr/com/xpinc/widgets/tabbar/domain/TabBarListObserver;", "p3", "Lbr/com/xpinc/widgets/tabbar/domain/TabBarInteractor;", "p4", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p5", "Lbr/com/xpinc/widgets/tabbar/data/TabBarAnalytics;", "p6", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "p7", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Ljava/util/List;Lbr/com/xpinc/widgets/tabbar/domain/TabBarListObserver;Lbr/com/xpinc/widgets/tabbar/domain/TabBarInteractor;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/widgets/tabbar/data/TabBarAnalytics;Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;)V", "", "ColorUtilsCompanion", "()V", "", "IsEnabledMessageCompanion", "(I)I", "Lbr/com/xpinc/widgets/tabbar/data/model/TabBarItem;", "", "ColorUtils", "(Lbr/com/xpinc/widgets/tabbar/data/model/TabBarItem;)Ljava/lang/String;", "FlutterError", "(Ljava/lang/String;)V", "(I)V", "()Lbr/com/xpinc/widgets/tabbar/domain/model/TabBarNavigation;", "Lbr/com/xpinc/widgets/tabbar/data/model/ModalPendency;", "()Lbr/com/xpinc/widgets/tabbar/data/model/ModalPendency;", "Lio/reactivex/Scheduler;", "IsEnabledMessage", "WakelockPlusApiCompanion", "Ljava/util/List;", "ToggleMessage", "Lbr/com/xpinc/widgets/tabbar/domain/TabBarListObserver;", "Lbr/com/xpinc/widgets/tabbar/domain/TabBarInteractor;", "ToggleMessageCompanion", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lbr/com/xpinc/widgets/tabbar/data/TabBarAnalytics;", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "Messages_gKt", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/widgets/tabbar/presentation/TabBarState;", "ArtificialStackFrames", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lbr/com/xpinc/widgets/tabbar/domain/model/TabBar;", "()Lbr/com/xpinc/widgets/tabbar/domain/model/TabBar;", "WakelockPlusApiCodec"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TabBarViewModel extends BaseViewModel {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final SingleLiveEvent<TabBarState> WakelockPlusApi;
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TabBarInteractor FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final TabBarAnalytics ToggleMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final MutableLiveData<TabBarList> ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final TabBarListObserver IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final IReporter WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final SelectedFlavor Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final List<TabBarNavigation> IsEnabledMessage;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~((~i) | i5);
        int i8 = ~((~i5) | i6);
        int i9 = i8 | i7;
        int i10 = i8 | (~((~i6) | i5));
        int i11 = i5 + i6 + i4 + (762724209 * i3) + (1201824936 * i2);
        int i12 = i11 * i11;
        int i13 = ((-126223985) * i5) + 43253760 + (1339426419 * i6) + ((-1465650404) * i7) + (1465650404 * i9) + (1414658446 * i10) + ((-1540882432) * i4) + (1302855680 * i3) + (1514143744 * i2) + (1905524736 * i12);
        int i14 = ((i5 * 162561953) - 555857873) + (i6 * 162559997) + (i7 * 1956) + (i9 * (-1956)) + (i10 * 978) + (i4 * 162560975) + (i3 * 701011807) + (i2 * 237771736) + (i12 * (-223608832));
        int i15 = i13 + (i14 * i14 * 703332352);
        if (i15 != 1) {
            return i15 != 2 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
        }
        final TabBarViewModel tabBarViewModel = (TabBarViewModel) objArr[0];
        int i16 = 2 % 2;
        Flowable<TabBarList> flowableObserveOn = tabBarViewModel.FlutterError.IsEnabledMessage().subscribeOn(tabBarViewModel.ColorUtilsCompanion).observeOn(tabBarViewModel.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(flowableObserveOn, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy$default(flowableObserveOn, new Function1() { // from class: br.com.xpinc.widgets.tabbar.presentation.TabBarViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i17 = 2 % 2;
                int i18 = ColorUtilsCompanion + 27;
                IsEnabledMessageCompanion = i18 % 128;
                int i19 = i18 % 2;
                Unit unitFlutterError = TabBarViewModel.FlutterError(this.IsEnabledMessage, (Throwable) obj);
                int i20 = IsEnabledMessageCompanion + 41;
                ColorUtilsCompanion = i20 % 128;
                int i21 = i20 % 2;
                return unitFlutterError;
            }
        }, (Function0) null, new Function1() { // from class: br.com.xpinc.widgets.tabbar.presentation.TabBarViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i17 = 2 % 2;
                int i18 = IsEnabledMessageCompanion + 113;
                ColorUtils = i18 % 128;
                if (i18 % 2 == 0) {
                    TabBarViewModel.ColorUtilsCompanion(this.IsEnabledMessage, (TabBarList) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = TabBarViewModel.ColorUtilsCompanion(this.IsEnabledMessage, (TabBarList) obj);
                int i19 = IsEnabledMessageCompanion + 17;
                ColorUtils = i19 % 128;
                int i20 = i19 % 2;
                return unitColorUtilsCompanion;
            }
        }, 2, (Object) null), tabBarViewModel.getCompositeDisposable());
        int i17 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        WakelockPlusApiCompanioncodec2 = i17 % 128;
        int i18 = i17 % 2;
        return null;
    }

    @Inject
    public TabBarViewModel(Scheduler scheduler, Scheduler scheduler2, List<TabBarNavigation> list, TabBarListObserver tabBarListObserver, TabBarInteractor tabBarInteractor, IReporter iReporter, TabBarAnalytics tabBarAnalytics, SelectedFlavor selectedFlavor) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(tabBarListObserver, "");
        Intrinsics.checkNotNullParameter(tabBarInteractor, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(tabBarAnalytics, "");
        Intrinsics.checkNotNullParameter(selectedFlavor, "");
        this.ColorUtils = scheduler;
        this.ColorUtilsCompanion = scheduler2;
        this.IsEnabledMessage = list;
        this.IsEnabledMessageCompanion = tabBarListObserver;
        this.FlutterError = tabBarInteractor;
        this.WakelockPlusApiCompanion = iReporter;
        this.ToggleMessageCompanion = tabBarAnalytics;
        this.Messages_gKt = selectedFlavor;
        this.ToggleMessage = new MutableLiveData<>();
        this.WakelockPlusApi = new SingleLiveEvent<>();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new MutableLiveData<>();
    }

    private final TabBar WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            this.Messages_gKt.IsEnabledMessage();
            Flavor flavor = Flavor.ColorUtilsCompanion;
            throw null;
        }
        if (this.Messages_gKt.IsEnabledMessage() != Flavor.ColorUtilsCompanion) {
            TabBar tabBar = TabBar.HOME;
            int i3 = WakelockPlusApiCompanioncodec2 + 95;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            return tabBar;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        TabBar tabBar2 = TabBar.STOCKS_HOME;
        if (i6 != 0) {
            return tabBar2;
        }
        int i7 = 66 / 0;
        return tabBar2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        TabBarViewModel tabBarViewModel = (TabBarViewModel) objArr[0];
        TabBarList tabBarList = (TabBarList) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(tabBarViewModel, "");
        tabBarViewModel.ToggleMessage.setValue(tabBarList);
        tabBarViewModel.WakelockPlusApi.setValue(TabBarState.ColorUtils);
        TabBarAnalytics tabBarAnalytics = tabBarViewModel.ToggleMessageCompanion;
        Intrinsics.checkNotNull(tabBarList);
        tabBarAnalytics.ColorUtils(tabBarList);
        tabBarViewModel.IsEnabledMessageCompanion.ColorUtilsCompanion(tabBarList);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ColorUtils(TabBarViewModel tabBarViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 111;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(tabBarViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            tabBarViewModel.WakelockPlusApiCompanion.FlutterError(th);
            tabBarViewModel.WakelockPlusApi.setValue(TabBarState.ColorUtilsCompanion);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(tabBarViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        tabBarViewModel.WakelockPlusApiCompanion.FlutterError(th);
        tabBarViewModel.WakelockPlusApi.setValue(TabBarState.ColorUtilsCompanion);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    public final int IsEnabledMessageCompanion(int p0) {
        Object next;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.iterator();
            throw null;
        }
        Iterator<T> it = this.IsEnabledMessage.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((TabBarNavigation) next).getItem().getId() == p0) {
                break;
            }
        }
        TabBarNavigation tabBarNavigation = (TabBarNavigation) next;
        if (tabBarNavigation != null) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            if (i3 % 2 != 0) {
                return tabBarNavigation.getId();
            }
            tabBarNavigation.getId();
            obj.hashCode();
            throw null;
        }
        TabBarNavigation tabBarNavigation2 = (TabBarNavigation) CollectionsKt.firstOrNull((List) this.IsEnabledMessage);
        if (tabBarNavigation2 == null) {
            this.WakelockPlusApiCompanion.FlutterError(new UnsupportedOperationException("The tabBar list must have elements"));
            return TabBar.UNKNOWN.getId();
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return tabBarNavigation2.getId();
    }

    public static String ColorUtils(TabBarItem p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String image = p0.getImage();
        StringBuilder sb = new StringBuilder();
        sb.append(image);
        sb.append("_states");
        String string = sb.toString();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 1 / 0;
        }
        return string;
    }

    public final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ToggleMessageCompanion.FlutterError(p0);
        int i4 = WakelockPlusApiCompanioncodec2 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit FlutterError(TabBarViewModel tabBarViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(tabBarViewModel, "");
        tabBarViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1.setValue(bool);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 35 / 0;
        }
        return unit;
    }

    private static final Unit ColorUtilsCompanion(TabBarViewModel tabBarViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(tabBarViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            tabBarViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1.setValue(Boolean.FALSE);
            tabBarViewModel.WakelockPlusApiCompanion.FlutterError(th);
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(tabBarViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        tabBarViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1.setValue(Boolean.FALSE);
        tabBarViewModel.WakelockPlusApiCompanion.FlutterError(th);
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 87;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        throw null;
    }

    public final void ColorUtils(int p0) {
        int i = 2 % 2;
        Single<Boolean> singleObserveOn = this.FlutterError.FlutterError(p0).subscribeOn(this.ColorUtilsCompanion).observeOn(this.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleObserveOn, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.widgets.tabbar.presentation.TabBarViewModel$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 111;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = TabBarViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 71;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }, new Function1() { // from class: br.com.xpinc.widgets.tabbar.presentation.TabBarViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 25;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = TabBarViewModel.ColorUtilsCompanion(this.ColorUtilsCompanion, (Boolean) obj);
                int i5 = IsEnabledMessageCompanion + 79;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        }), getCompositeDisposable());
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 9 / 0;
        }
    }

    public final TabBarNavigation FlutterError() {
        Object next;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Iterator<T> it = this.IsEnabledMessage.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((TabBarNavigation) next).getItem() == WakelockPlusApi()) {
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
                WakelockPlusApiCompanioncodec2 = i4 % 128;
                int i5 = i4 % 2;
                break;
            }
        }
        TabBarNavigation tabBarNavigation = (TabBarNavigation) next;
        return tabBarNavigation == null ? (TabBarNavigation) CollectionsKt.first((List) this.IsEnabledMessage) : tabBarNavigation;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ModalPendency modalPendencyIsEnabledMessageCompanion;
        TabBarViewModel tabBarViewModel = (TabBarViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            modalPendencyIsEnabledMessageCompanion = tabBarViewModel.FlutterError.IsEnabledMessageCompanion();
            int i3 = 6 / 0;
        } else {
            modalPendencyIsEnabledMessageCompanion = tabBarViewModel.FlutterError.IsEnabledMessageCompanion();
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return modalPendencyIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SingleLiveEvent<TabBarState> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 79;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        SingleLiveEvent<TabBarState> singleLiveEvent = this.WakelockPlusApi;
        int i5 = i2 + 65;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return singleLiveEvent;
    }

    public final MutableLiveData<TabBarList> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 25;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        MutableLiveData<TabBarList> mutableLiveData = this.ToggleMessage;
        int i5 = i3 + 69;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final void ColorUtilsCompanion() {
        int iFlutterError = PdfViewerRepositoryImpl.FlutterError();
        int iFlutterError2 = PdfViewerRepositoryImpl.FlutterError();
        ColorUtilsCompanion(iFlutterError, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), iFlutterError2, -1977244859, new Object[]{this}, 1977244860);
    }

    public final ModalPendency ColorUtils() {
        Object[] objArr = {this};
        return (ModalPendency) ColorUtilsCompanion(PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -1609076214, objArr, 1609076216);
    }

    public final MutableLiveData<Boolean> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(TabBarViewModel tabBarViewModel, TabBarList tabBarList) {
        Object[] objArr = {tabBarViewModel, tabBarList};
        return (Unit) ColorUtilsCompanion(PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), 1455563374, objArr, -1455563374);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(TabBarViewModel tabBarViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(tabBarViewModel, bool);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitFlutterError = FlutterError(tabBarViewModel, bool);
        int i3 = WakelockPlusApiCompanioncodec2 + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 6 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(TabBarViewModel tabBarViewModel, TabBarList tabBarList) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 57;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = PdfViewerRepositoryImpl.FlutterError();
        int iFlutterError2 = PdfViewerRepositoryImpl.FlutterError();
        Unit unit = (Unit) ColorUtilsCompanion(iFlutterError, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), iFlutterError2, 1455563374, new Object[]{tabBarViewModel, tabBarList}, -1455563374);
        int i4 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit FlutterError(TabBarViewModel tabBarViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 17;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(tabBarViewModel, th);
        }
        ColorUtils(tabBarViewModel, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(TabBarViewModel tabBarViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 17;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(tabBarViewModel, th);
        if (i3 == 0) {
            int i4 = 18 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtilsCompanion;
    }
}
