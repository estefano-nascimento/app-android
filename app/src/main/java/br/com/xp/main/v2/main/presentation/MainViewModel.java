package br.com.xp.main.v2.main.presentation;

import android.net.Uri;
import android.os.Bundle;
import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xp.base.SingleLiveEvent;
import br.com.xp.components.XPValueSelectorView;
import br.com.xp.main.R;
import br.com.xp.main.v2.main.data.AppInitTracker;
import br.com.xp.main.v2.main.data.MainAnalytics;
import br.com.xp.main.v2.main.domain.GlobalInvestmentsHomeNavigator;
import br.com.xp.main.v2.main.domain.MainInteractor;
import br.com.xp.main.v2.main.domain.data.NavigationSection;
import br.com.xp.main.v2.main.domain.entity.GlobalInvestmentsHomeDestination;
import br.com.xp.main.v2.main.presentation.DeeplinkCommand;
import br.com.xp.main.v2.main.presentation.NavCommand;
import br.com.xp.notificationcenter.domain.model.XPNotification;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.cache.deeplink.DeeplinkCache;
import br.com.xpinc.mobile.commons.flavor.Flavor;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.monitor.log.logger.dynatrace.DynatraceLoggerImpl;
import br.com.xpinc.mobile.commons.monitor.log.logger.model.LogEvent;
import br.com.xpinc.mobile.commons.rasp.domain.RaspInteractor;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.widgets.shared.edit.presentation.model.EditItemVO;
import br.com.xpinc.widgets.tabbar.data.model.TabBarItem;
import br.com.xpinc.widgets.tabbar.data.model.TabBarList;
import br.com.xpinc.widgets.tabbar.domain.TabBarListObserver;
import br.com.xpinc.widgets.tabbar.domain.model.TabBar;
import com.dynatrace.android.agent.DTXAction;
import com.google.common.base.Ascii;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.reactivex.Completable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 l2\u00020\u0001:\u0001lB}\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010 \u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b\"\u0010!J\r\u0010#\u001a\u00020\u001f¢\u0006\u0004\b#\u0010!J\r\u0010$\u001a\u00020\u001f¢\u0006\u0004\b$\u0010!J\u000f\u0010%\u001a\u00020\u001fH\u0002¢\u0006\u0004\b%\u0010!J\u000f\u0010&\u001a\u00020\u001fH\u0002¢\u0006\u0004\b&\u0010!J\u000f\u0010'\u001a\u00020\u001fH\u0002¢\u0006\u0004\b'\u0010!J\u0017\u0010)\u001a\u00020\u001f2\b\u0010\u0003\u001a\u0004\u0018\u00010(¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u001f2\b\u0010\u0003\u001a\u0004\u0018\u00010(¢\u0006\u0004\b+\u0010*J\u0019\u0010-\u001a\u00020\u001f2\b\u0010\u0003\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b-\u0010.J!\u0010)\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020(2\b\u0010\u0004\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b)\u00100J\u0015\u00102\u001a\u00020/2\u0006\u0010\u0003\u001a\u000201¢\u0006\u0004\b2\u00103J\u0019\u0010-\u001a\u00020\u001f2\b\u0010\u0003\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b-\u0010*J\u000f\u00104\u001a\u00020\u001fH\u0002¢\u0006\u0004\b4\u0010!J\u001f\u0010)\u001a\u0002052\u0006\u0010\u0003\u001a\u0002012\u0006\u0010\u0004\u001a\u00020(H\u0002¢\u0006\u0004\b)\u00106J\u000f\u00107\u001a\u00020\u001fH\u0002¢\u0006\u0004\b7\u0010!J\u000f\u00108\u001a\u00020\u001fH\u0002¢\u0006\u0004\b8\u0010!J\u0017\u0010+\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u000209H\u0002¢\u0006\u0004\b+\u0010:J\r\u0010;\u001a\u00020\u001f¢\u0006\u0004\b;\u0010!J\u000f\u0010<\u001a\u00020\u001fH\u0002¢\u0006\u0004\b<\u0010!J\u000f\u0010=\u001a\u00020\u001fH\u0002¢\u0006\u0004\b=\u0010!J\u000f\u0010>\u001a\u00020\u001fH\u0002¢\u0006\u0004\b>\u0010!J\u000f\u0010?\u001a\u00020\u001fH\u0002¢\u0006\u0004\b?\u0010!J\r\u0010-\u001a\u00020\u001f¢\u0006\u0004\b-\u0010!J\u0015\u00102\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020,¢\u0006\u0004\b2\u0010.J\u000f\u0010@\u001a\u00020\u001fH\u0002¢\u0006\u0004\b@\u0010!J\u0017\u0010A\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020(H\u0002¢\u0006\u0004\bA\u0010*J\u0017\u00102\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020(H\u0002¢\u0006\u0004\b2\u0010*R\u0014\u0010)\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010BR\u0014\u00102\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010BR\u0014\u0010A\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010CR\u0014\u0010+\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010DR\u0014\u0010-\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010ER\u0014\u0010H\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010J\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010IR\u0014\u0010F\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010KR\u0014\u0010\"\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010L\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010>\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010PR\u0014\u0010&\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010QR\u0014\u0010S\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010RR\u0014\u0010 \u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010TR#\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020W0V0U8\u0007¢\u0006\f\n\u0004\b7\u0010X\u001a\u0004\b2\u0010YR \u00107\u001a\b\u0012\u0004\u0012\u00020[0Z8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010\\\u001a\u0004\bA\u0010]R \u0010_\u001a\b\u0012\u0004\u0012\u00020^0Z8\u0007X\u0087\u0004¢\u0006\f\n\u0004\bH\u0010\\\u001a\u0004\b+\u0010]R \u00104\u001a\b\u0012\u0004\u0012\u00020`0U8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010X\u001a\u0004\bF\u0010YR \u0010@\u001a\b\u0012\u0004\u0012\u00020a0U8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010X\u001a\u0004\bH\u0010YR \u0010<\u001a\b\u0012\u0004\u0012\u00020b0U8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b<\u0010X\u001a\u0004\bJ\u0010YR\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020c0Z8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b_\u0010\\R \u0010'\u001a\b\u0012\u0004\u0012\u00020c0Z8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010\\\u001a\u0004\bS\u0010]R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020/0U8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bA\u0010XR\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020/0d8G¢\u0006\u0006\u001a\u0004\b)\u0010eR\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020W0V8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b4\u0010fR \u0010g\u001a\b\u0012\u0004\u0012\u00020c0Z8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b?\u0010\\\u001a\u0004\bL\u0010]R\u0016\u0010#\u001a\u00020/8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bS\u0010hR\u0016\u0010j\u001a\u00020,8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b)\u0010iR\u0016\u0010$\u001a\u00020c8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b \u0010k"}, d2 = {"Lbr/com/xp/main/v2/main/presentation/MainViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xp/main/v2/main/domain/MainInteractor;", "p2", "Lbr/com/xpinc/mobile/commons/rasp/domain/RaspInteractor;", "p3", "Lbr/com/xp/main/v2/main/presentation/MainUIModel;", "p4", "Lbr/com/xpinc/mobile/commons/cache/deeplink/DeeplinkCache;", "p5", "Lbr/com/xp/main/v2/main/data/MainAnalytics;", "p6", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p7", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p8", "Lbr/com/xpinc/widgets/tabbar/domain/TabBarListObserver;", "p9", "Lbr/com/xp/main/v2/main/domain/GlobalInvestmentsHomeNavigator;", "p10", "Lbr/com/xpinc/mobile/commons/monitor/log/logger/dynatrace/DynatraceLoggerImpl;", "p11", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "p12", "Lbr/com/xp/main/v2/main/data/AppInitTracker;", "p13", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xp/main/v2/main/domain/MainInteractor;Lbr/com/xpinc/mobile/commons/rasp/domain/RaspInteractor;Lbr/com/xp/main/v2/main/presentation/MainUIModel;Lbr/com/xpinc/mobile/commons/cache/deeplink/DeeplinkCache;Lbr/com/xp/main/v2/main/data/MainAnalytics;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Lbr/com/xpinc/widgets/tabbar/domain/TabBarListObserver;Lbr/com/xp/main/v2/main/domain/GlobalInvestmentsHomeNavigator;Lbr/com/xpinc/mobile/commons/monitor/log/logger/dynatrace/DynatraceLoggerImpl;Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;Lbr/com/xp/main/v2/main/data/AppInitTracker;)V", "", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()V", "ToggleMessage", "ICustomTabsService_Parcel", "ICustomTabsServiceStubProxy", "ICustomTabsService", "ArtificialStackFrames", "ICustomTabsCallbackStubProxy", "Landroid/net/Uri;", "ColorUtilsCompanion", "(Landroid/net/Uri;)V", "FlutterError", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V", "", "(Landroid/net/Uri;Ljava/lang/Integer;)V", "Lbr/com/xp/main/v2/main/domain/data/NavigationSection;", "ColorUtils", "(Lbr/com/xp/main/v2/main/domain/data/NavigationSection;)I", "CoroutineDebuggingKt", "Landroid/os/Bundle;", "(Lbr/com/xp/main/v2/main/domain/data/NavigationSection;Landroid/net/Uri;)Landroid/os/Bundle;", "_BOUNDARY", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;", "(Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;)V", "ICustomTabsCallback_Parcel", "ICustomTabsCallbackDefault", "ICustomTabsCallbackStub", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ICustomTabsServiceDefault", "_CREATION", "IsEnabledMessage", "Lio/reactivex/Scheduler;", "Lbr/com/xp/main/v2/main/domain/MainInteractor;", "Lbr/com/xpinc/mobile/commons/rasp/domain/RaspInteractor;", "Lbr/com/xp/main/v2/main/presentation/MainUIModel;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/commons/cache/deeplink/DeeplinkCache;", "WakelockPlusApi", "Lbr/com/xp/main/v2/main/data/MainAnalytics;", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "ToggleMessageCompanion", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "ICustomTabsServiceStub", "Lbr/com/xpinc/widgets/tabbar/domain/TabBarListObserver;", "Lbr/com/xp/main/v2/main/domain/GlobalInvestmentsHomeNavigator;", "Lbr/com/xpinc/mobile/commons/monitor/log/logger/dynatrace/DynatraceLoggerImpl;", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "WakelockPlusApiCodec", "Lbr/com/xp/main/v2/main/data/AppInitTracker;", "Landroidx/lifecycle/MutableLiveData;", "", "Lbr/com/xpinc/widgets/shared/edit/presentation/model/EditItemVO;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xp/base/SingleLiveEvent;", "Lbr/com/xp/main/v2/main/presentation/NavCommand;", "Lbr/com/xp/base/SingleLiveEvent;", "()Lbr/com/xp/base/SingleLiveEvent;", "Lbr/com/xp/main/v2/main/presentation/DeeplinkCommand;", "ICustomTabsCallback", "Lbr/com/xp/main/v2/main/presentation/MainState;", "Lbr/com/xp/main/v2/main/presentation/MainTooltip;", "Lbr/com/xp/notificationcenter/domain/model/XPNotification;", "", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "Ljava/util/List;", "IEngagementSignalsCallback", "I", "Ljava/lang/String;", "IEngagementSignalsCallbackDefault", "Z", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MainViewModel extends BaseViewModel {
    private static int IPostMessageService;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final MainInteractor IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AppInitTracker WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private String IEngagementSignalsCallbackDefault;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private List<EditItemVO> ICustomTabsService;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MainAnalytics Messages_gKt;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final SingleLiveEvent<Boolean> ICustomTabsCallbackStub;
    private final MutableLiveData<XPNotification> ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private final SelectedFlavor WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private final IReporter WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private final MutableLiveData<MainState> CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private final RaspInteractor FlutterError;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private final SingleLiveEvent<Boolean> IEngagementSignalsCallback;

    /* JADX INFO: renamed from: ICustomTabsServiceStub, reason: from kotlin metadata */
    private final TabBarListObserver ToggleMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsServiceStubProxy, reason: from kotlin metadata */
    private final MutableLiveData<MainTooltip> _CREATION;

    /* JADX INFO: renamed from: ICustomTabsService_Parcel, reason: from kotlin metadata */
    private final MainUIModel IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableLiveData<Integer> ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SingleLiveEvent<NavCommand> _BOUNDARY;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final GlobalInvestmentsHomeNavigator WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final DynatraceLoggerImpl ArtificialStackFrames;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final CustomerCache ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final SingleLiveEvent<DeeplinkCommand> ICustomTabsCallback;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private int ICustomTabsService_Parcel;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final DeeplinkCache WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private boolean ICustomTabsServiceStubProxy;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final SingleLiveEvent<Boolean> ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final MutableLiveData<List<EditItemVO>> WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final Scheduler ColorUtils;
    private static final byte[] $$a = {83, -15, 105, -44, -7, -10, 0, -1, Ascii.SO, -14};
    private static final int $$b = 242;
    private static int IEngagementSignalsCallbackStubProxy = 1;
    private static int IEngagementSignalsCallbackDefault = 0;
    private static int IEngagementSignalsCallback = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~(i | i6 | i2);
        int i8 = ~i;
        int i9 = ~i6;
        int i10 = ~(i8 | i9);
        int i11 = ~i2;
        int i12 = (~(i8 | i11)) | i10 | (~(i9 | i11));
        int i13 = i11 | i10;
        int i14 = i + i6 + i3 + (105149790 * i5) + ((-719480883) * i4);
        int i15 = i14 * i14;
        int i16 = (i * (-424837635)) + 281018368 + ((-424837635) * i6) + (1798143484 * i7) + (i12 * (-1798143484)) + ((-1798143484) * i13) + (2071986176 * i3) + ((-654311424) * i5) + (1702887424 * i4) + ((-155189248) * i15);
        int i17 = (i * 910058005) + 1460508013 + (i6 * 910058005) + (i7 * (-484)) + (i12 * 484) + (i13 * 484) + (i3 * 910058489) + (i5 * (-759332242)) + (i4 * (-1121784475)) + (i15 * 1086324736);
        switch (i16 + (i17 * i17 * (-1925185536))) {
            case 1:
                return ColorUtilsCompanion(objArr);
            case 2:
                return IsEnabledMessage(objArr);
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                return FlutterError(objArr);
            case 5:
                return ToggleMessage(objArr);
            case 6:
                return WakelockPlusApi(objArr);
            case 7:
                return Messages_gKt(objArr);
            case 8:
                return ToggleMessageCompanion(objArr);
            case 9:
                return WakelockPlusApiCompanion(objArr);
            default:
                return ColorUtils(objArr);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0027 -> B:23:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, int r7, int r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 2
            int r0 = 7 - r6
            byte[] r1 = br.com.xp.main.v2.main.presentation.MainViewModel.$$a
            int r7 = r7 * 2
            int r7 = 102 - r7
            int r8 = r8 + 4
            byte[] r0 = new byte[r0]
            int r6 = 6 - r6
            r2 = 0
            if (r1 != 0) goto L17
            r7 = r6
            r3 = r8
            r4 = r2
            goto L2f
        L17:
            r3 = r2
        L18:
            int r8 = r8 + 1
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r6) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L27:
            int r3 = r3 + 1
            r4 = r1[r8]
            r5 = r3
            r3 = r8
            r8 = r4
            r4 = r5
        L2f:
            int r8 = -r8
            int r7 = r7 + r8
            int r7 = r7 + (-1)
            r8 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.main.v2.main.presentation.MainViewModel.a(byte, int, int, java.lang.Object[]):void");
    }

    @Inject
    public MainViewModel(@Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler2, MainInteractor mainInteractor, RaspInteractor raspInteractor, MainUIModel mainUIModel, DeeplinkCache deeplinkCache, MainAnalytics mainAnalytics, IReporter iReporter, CustomerCache customerCache, TabBarListObserver tabBarListObserver, GlobalInvestmentsHomeNavigator globalInvestmentsHomeNavigator, DynatraceLoggerImpl dynatraceLoggerImpl, SelectedFlavor selectedFlavor, AppInitTracker appInitTracker) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(mainInteractor, "");
        Intrinsics.checkNotNullParameter(raspInteractor, "");
        Intrinsics.checkNotNullParameter(mainUIModel, "");
        Intrinsics.checkNotNullParameter(deeplinkCache, "");
        Intrinsics.checkNotNullParameter(mainAnalytics, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(tabBarListObserver, "");
        Intrinsics.checkNotNullParameter(globalInvestmentsHomeNavigator, "");
        Intrinsics.checkNotNullParameter(dynatraceLoggerImpl, "");
        Intrinsics.checkNotNullParameter(selectedFlavor, "");
        Intrinsics.checkNotNullParameter(appInitTracker, "");
        this.ColorUtilsCompanion = scheduler;
        this.ColorUtils = scheduler2;
        this.IsEnabledMessage = mainInteractor;
        this.FlutterError = raspInteractor;
        this.IsEnabledMessageCompanion = mainUIModel;
        this.WakelockPlusApi = deeplinkCache;
        this.Messages_gKt = mainAnalytics;
        this.WakelockPlusApiCompanion = iReporter;
        this.ToggleMessage = customerCache;
        this.ToggleMessageCompanion = tabBarListObserver;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = globalInvestmentsHomeNavigator;
        this.ArtificialStackFrames = dynatraceLoggerImpl;
        this.WakelockPlusApiCodec = selectedFlavor;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = appInitTracker;
        this.WakelockPlusApiCompanioncodec2 = new MutableLiveData<>();
        this._BOUNDARY = new SingleLiveEvent<>();
        this.ICustomTabsCallback = new SingleLiveEvent<>();
        this.CoroutineDebuggingKt = new MutableLiveData<>();
        this._CREATION = new MutableLiveData<>();
        this.ICustomTabsCallbackDefault = new MutableLiveData<>();
        this.ICustomTabsCallbackStub = new SingleLiveEvent<>();
        this.ICustomTabsCallbackStubProxy = new SingleLiveEvent<>();
        this.ICustomTabsServiceDefault = new MutableLiveData<>();
        this.ICustomTabsService = CollectionsKt.emptyList();
        this.IEngagementSignalsCallback = new SingleLiveEvent<>();
        this.ICustomTabsService_Parcel = -1;
        this.IEngagementSignalsCallbackDefault = "";
    }

    public final LiveData<Integer> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback;
        int i3 = i2 + 17;
        IEngagementSignalsCallbackDefault = i3 % 128;
        if (i3 % 2 != 0) {
            MutableLiveData<Integer> mutableLiveData = this.ICustomTabsServiceDefault;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MutableLiveData<Integer> mutableLiveData2 = this.ICustomTabsServiceDefault;
        int i4 = i2 + 105;
        IEngagementSignalsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 16 / 0;
        }
        return mutableLiveData2;
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 79;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallbackStubProxy();
        _BOUNDARY();
        FlutterError(-1660166079, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), 1660166087, new Object[]{this});
        int i4 = IEngagementSignalsCallback + 123;
        IEngagementSignalsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        MainViewModel mainViewModel = (MainViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 99;
        IEngagementSignalsCallback = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            boolean z = mainViewModel.ICustomTabsServiceStubProxy;
            obj.hashCode();
            throw null;
        }
        if (mainViewModel.ICustomTabsServiceStubProxy) {
            return null;
        }
        mainViewModel.IEngagementSignalsCallbackDefault = mainViewModel.WakelockPlusApi.FlutterError();
        mainViewModel.ICustomTabsCallbackStubProxy();
        mainViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1();
        mainViewModel.ICustomTabsServiceDefault();
        mainViewModel.ICustomTabsCallback_Parcel();
        mainViewModel._BOUNDARY();
        FlutterError(-1660166079, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), 1660166087, new Object[]{mainViewModel});
        mainViewModel.ICustomTabsCallbackDefault();
        mainViewModel._CREATION();
        mainViewModel.ArtificialStackFrames();
        mainViewModel.FlutterError.ColorUtils();
        mainViewModel.ICustomTabsService_Parcel();
        mainViewModel.ICustomTabsServiceStubProxy();
        mainViewModel.ICustomTabsServiceStubProxy = true;
        int i3 = IEngagementSignalsCallbackDefault + 43;
        IEngagementSignalsCallback = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private void ICustomTabsService_Parcel() {
        int i = 2 % 2;
        this.ArtificialStackFrames.IsEnabledMessage(new LogEvent(null, "app_environment", "", "", 1, null), new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainViewModel$$ExternalSyntheticLambda8
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 37;
                FlutterError = i3 % 128;
                Object obj2 = null;
                DTXAction dTXAction = (DTXAction) obj;
                if (i3 % 2 == 0) {
                    MainViewModel.m218$r8$lambda$f8OJz9GlfsSYYQDNV6B4drJokc(dTXAction);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitM218$r8$lambda$f8OJz9GlfsSYYQDNV6B4drJokc = MainViewModel.m218$r8$lambda$f8OJz9GlfsSYYQDNV6B4drJokc(dTXAction);
                int i4 = FlutterError + 81;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitM218$r8$lambda$f8OJz9GlfsSYYQDNV6B4drJokc;
                }
                throw null;
            }
        });
        int i2 = IEngagementSignalsCallbackDefault + 87;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        DTXAction dTXAction = (DTXAction) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 73;
        IEngagementSignalsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dTXAction, "");
        dTXAction.reportValue("env", "PRD");
        Unit unit = Unit.INSTANCE;
        int i4 = IEngagementSignalsCallbackDefault + 27;
        IEngagementSignalsCallback = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private void ICustomTabsServiceStubProxy() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 75;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage();
            return;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(MainViewModel mainViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 105;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(mainViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            mainViewModel.WakelockPlusApiCompanion.FlutterError(th);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(mainViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        mainViewModel.WakelockPlusApiCompanion.FlutterError(th);
        Unit unit2 = Unit.INSTANCE;
        int i3 = IEngagementSignalsCallbackDefault + 13;
        IEngagementSignalsCallback = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        final MainViewModel mainViewModel = (MainViewModel) objArr[0];
        int i = 2 % 2;
        Completable completableObserveOn = mainViewModel.IsEnabledMessage.Messages_gKt().subscribeOn(mainViewModel.ColorUtilsCompanion).observeOn(mainViewModel.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(completableObserveOn, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy$default(completableObserveOn, new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainViewModel$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 93;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM220$r8$lambda$wjVKCUoi8W08Urs6iS9t2YFlpg = MainViewModel.m220$r8$lambda$wjVKCUoi8W08Urs6iS9t2YFlpg(this.ColorUtils, (Throwable) obj);
                if (i4 == 0) {
                    int i5 = 86 / 0;
                }
                return unitM220$r8$lambda$wjVKCUoi8W08Urs6iS9t2YFlpg;
            }
        }, (Function0) null, 2, (Object) null), mainViewModel.getCompositeDisposable());
        int i2 = IEngagementSignalsCallbackDefault + 113;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private final void ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 53;
        IEngagementSignalsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        this.IEngagementSignalsCallback.setValue(Boolean.valueOf(this.IsEnabledMessage.ToggleMessage()));
        int i4 = IEngagementSignalsCallback + 13;
        IEngagementSignalsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ICustomTabsCallbackStubProxy() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 81;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            this.ICustomTabsCallbackStubProxy.setValue(Boolean.valueOf(this.IsEnabledMessage.ToggleMessageCompanion()));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.ICustomTabsCallbackStubProxy.setValue(Boolean.valueOf(this.IsEnabledMessage.ToggleMessageCompanion()));
        int i3 = IEngagementSignalsCallbackDefault + 53;
        IEngagementSignalsCallback = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0061, code lost:
    
        if (r12 != null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0064, code lost:
    
        if (r12 != null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0066, code lost:
    
        ColorUtilsCompanion(r12, java.lang.Integer.valueOf(java.lang.Integer.parseInt(r2)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0071, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(android.net.Uri r12) {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            r1 = 0
            if (r12 == 0) goto L20
            int r2 = br.com.xp.main.v2.main.presentation.MainViewModel.IEngagementSignalsCallbackDefault
            int r2 = r2 + 73
            int r3 = r2 % 128
            br.com.xp.main.v2.main.presentation.MainViewModel.IEngagementSignalsCallback = r3
            int r2 = r2 % r0
            java.lang.String r3 = "sectionId"
            if (r2 != 0) goto L1b
            java.lang.String r2 = r12.getQueryParameter(r3)
            r3 = 40
            int r3 = r3 / r1
            goto L21
        L1b:
            java.lang.String r2 = r12.getQueryParameter(r3)
            goto L21
        L20:
            r2 = 0
        L21:
            if (r2 == 0) goto L72
            int r3 = br.com.xp.main.v2.main.presentation.MainViewModel.IEngagementSignalsCallbackDefault
            int r3 = r3 + 35
            int r4 = r3 % 128
            br.com.xp.main.v2.main.presentation.MainViewModel.IEngagementSignalsCallback = r4
            int r3 = r3 % r0
            r3 = 1
            java.lang.Object[] r10 = new java.lang.Object[r3]
            r10[r1] = r2
            int r5 = kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor.ColorUtils()
            int r8 = kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor.ColorUtils()
            int r6 = kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor.ColorUtils()
            int r7 = kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor.ColorUtils()
            r9 = 1694750474(0x6503d70a, float:3.89123E22)
            r4 = -1694750469(0xffffffff9afc28fb, float:-1.04290965E-22)
            java.lang.Object r4 = br.com.xp.shared.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r4, r5, r6, r7, r8, r9, r10)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 != r3) goto L72
            int r3 = br.com.xp.main.v2.main.presentation.MainViewModel.IEngagementSignalsCallbackDefault
            int r3 = r3 + 5
            int r4 = r3 % 128
            br.com.xp.main.v2.main.presentation.MainViewModel.IEngagementSignalsCallback = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L64
            r3 = 82
            int r3 = r3 / r1
            if (r12 == 0) goto L81
            goto L66
        L64:
            if (r12 == 0) goto L81
        L66:
            int r0 = java.lang.Integer.parseInt(r2)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r11.ColorUtilsCompanion(r12, r0)
            return
        L72:
            if (r12 == 0) goto L81
            br.com.xp.main.v2.main.domain.data.NavigationSection r1 = br.com.xp.main.v2.main.domain.data.NavigationSection.IsEnabledMessageCompanion
            int r1 = r1.ColorUtils()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r11.ColorUtilsCompanion(r12, r1)
        L81:
            int r12 = br.com.xp.main.v2.main.presentation.MainViewModel.IEngagementSignalsCallbackDefault
            int r12 = r12 + 19
            int r1 = r12 % 128
            br.com.xp.main.v2.main.presentation.MainViewModel.IEngagementSignalsCallback = r1
            int r12 = r12 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.main.v2.main.presentation.MainViewModel.ColorUtilsCompanion(android.net.Uri):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:100:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessage(java.lang.Object[] r13) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.main.v2.main.presentation.MainViewModel.IsEnabledMessage(java.lang.Object[]):java.lang.Object");
    }

    private final void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        this._BOUNDARY.setValue(new NavCommand.OpenDataViewCommand(p0));
        int i2 = IEngagementSignalsCallback + 119;
        IEngagementSignalsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 28 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x004a, code lost:
    
        if (r1 == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0063, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4, (java.lang.String) r2[0]) == false) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(android.net.Uri r9, java.lang.Integer r10) {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xp.main.v2.main.domain.data.NavigationSection$Companion r1 = br.com.xp.main.v2.main.domain.data.NavigationSection.INSTANCE
            br.com.xp.main.v2.main.domain.data.NavigationSection r10 = br.com.xp.main.v2.main.domain.data.NavigationSection.Companion.ColorUtilsCompanion(r10)
            br.com.xp.main.v2.main.domain.data.NavigationSection r1 = br.com.xp.main.v2.main.domain.data.NavigationSection.FlutterError
            r2 = 1
            r3 = 0
            if (r10 != r1) goto L11
            r1 = r2
            goto L12
        L11:
            r1 = r3
        L12:
            java.lang.String r4 = "origin"
            java.lang.String r4 = r9.getQueryParameter(r4)
            r1 = r1 ^ r2
            if (r1 == r2) goto L72
            int r1 = br.com.xp.main.v2.main.presentation.MainViewModel.IEngagementSignalsCallbackDefault
            int r5 = r1 + 73
            int r6 = r5 % 128
            br.com.xp.main.v2.main.presentation.MainViewModel.IEngagementSignalsCallback = r6
            int r5 = r5 % r0
            if (r4 == 0) goto L65
            int r1 = r1 + 71
            int r5 = r1 % 128
            br.com.xp.main.v2.main.presentation.MainViewModel.IEngagementSignalsCallback = r5
            int r1 = r1 % r0
            r5 = 7
            r6 = 6
            if (r1 != 0) goto L4d
            byte[] r1 = br.com.xp.main.v2.main.presentation.MainViewModel.$$a
            r6 = r1[r6]
            byte r6 = (byte) r6
            byte r7 = (byte) r6
            r1 = r1[r5]
            byte r1 = (byte) r1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            a(r6, r7, r1, r2)
            r1 = r2[r3]
            java.lang.String r1 = (java.lang.String) r1
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            r2 = 48
            int r2 = r2 / r3
            if (r1 != 0) goto L72
            goto L65
        L4d:
            byte[] r1 = br.com.xp.main.v2.main.presentation.MainViewModel.$$a
            r6 = r1[r6]
            byte r6 = (byte) r6
            byte r7 = (byte) r6
            r1 = r1[r5]
            byte r1 = (byte) r1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            a(r6, r7, r1, r2)
            r1 = r2[r3]
            java.lang.String r1 = (java.lang.String) r1
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            if (r1 != 0) goto L72
        L65:
            br.com.xp.base.SingleLiveEvent<br.com.xp.main.v2.main.presentation.DeeplinkCommand> r9 = r8.ICustomTabsCallback
            br.com.xp.main.v2.main.presentation.DeeplinkCommand$ResolveDeeplink r10 = new br.com.xp.main.v2.main.presentation.DeeplinkCommand$ResolveDeeplink
            java.lang.String r0 = "appxpinvestimentos://flutter/card/home?isInternalDeeplink=true"
            r10.<init>(r0)
            r9.setValue(r10)
            return
        L72:
            br.com.xp.base.SingleLiveEvent<br.com.xp.main.v2.main.presentation.NavCommand> r1 = r8._BOUNDARY
            int r2 = ColorUtils(r10)
            android.os.Bundle r9 = ColorUtilsCompanion(r10, r9)
            br.com.xp.main.v2.main.presentation.NavCommand$OpenBottomNavCommand r10 = new br.com.xp.main.v2.main.presentation.NavCommand$OpenBottomNavCommand
            r10.<init>(r2, r9)
            r1.setValue(r10)
            int r9 = br.com.xp.main.v2.main.presentation.MainViewModel.IEngagementSignalsCallbackDefault
            int r9 = r9 + 109
            int r10 = r9 % 128
            br.com.xp.main.v2.main.presentation.MainViewModel.IEngagementSignalsCallback = r10
            int r9 = r9 % r0
            if (r9 != 0) goto L92
            r9 = 24
            int r9 = r9 / r3
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.main.v2.main.presentation.MainViewModel.ColorUtilsCompanion(android.net.Uri, java.lang.Integer):void");
    }

    private static int ColorUtils(NavigationSection p0) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 87;
        IEngagementSignalsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            NavigationSection navigationSection = NavigationSection.IsEnabledMessageCompanion;
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 != NavigationSection.IsEnabledMessageCompanion) {
            return p0.FlutterError();
        }
        int i3 = R.id.IsEnabledMessageCompanion;
        int i4 = IEngagementSignalsCallbackDefault + 101;
        IEngagementSignalsCallback = i4 % 128;
        int i5 = i4 % 2;
        return i3;
    }

    private final void IsEnabledMessageCompanion(Uri p0) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 59;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            String strValueOf = String.valueOf(p0);
            this.IEngagementSignalsCallbackDefault = strValueOf;
            this.WakelockPlusApi.ColorUtils(strValueOf);
            this._BOUNDARY.setValue(NavCommand.OpenSplash.INSTANCE);
            int i3 = IEngagementSignalsCallback + 31;
            IEngagementSignalsCallbackDefault = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            return;
        }
        String strValueOf2 = String.valueOf(p0);
        this.IEngagementSignalsCallbackDefault = strValueOf2;
        this.WakelockPlusApi.ColorUtils(strValueOf2);
        this._BOUNDARY.setValue(NavCommand.OpenSplash.INSTANCE);
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        MainViewModel mainViewModel = (MainViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 39;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        mainViewModel._BOUNDARY.setValue(NavCommand.OpenSplash.INSTANCE);
        int i4 = IEngagementSignalsCallback + 117;
        IEngagementSignalsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 19 / 0;
        }
        return null;
    }

    private static Bundle ColorUtilsCompanion(NavigationSection p0, Uri p1) {
        int i = 2 % 2;
        Bundle bundle = new Bundle();
        String queryParameter = p1.getQueryParameter(FirebaseAnalytics.Param.INDEX);
        if (queryParameter != null) {
            int i2 = IEngagementSignalsCallbackDefault + 17;
            IEngagementSignalsCallback = i2 % 128;
            if (i2 % 2 == 0) {
                bundle.putInt("tab_index", Integer.parseInt(queryParameter));
                int i3 = 10 / 0;
            } else {
                bundle.putInt("tab_index", Integer.parseInt(queryParameter));
            }
        }
        String queryParameter2 = p1.getQueryParameter("index-marginloan");
        if (queryParameter2 != null) {
            int i4 = IEngagementSignalsCallback + 35;
            IEngagementSignalsCallbackDefault = i4 % 128;
            int i5 = i4 % 2;
            bundle.putInt("index-marginloan", Integer.parseInt(queryParameter2));
        }
        String queryParameter3 = p1.getQueryParameter("hasToToggleToInternationalAccount");
        if (queryParameter3 != null) {
            int i6 = IEngagementSignalsCallbackDefault + 113;
            IEngagementSignalsCallback = i6 % 128;
            if (i6 % 2 == 0) {
                bundle.putBoolean("hasToToggleToInternationalAccount", Boolean.parseBoolean(queryParameter3));
                int i7 = 46 / 0;
            } else {
                bundle.putBoolean("hasToToggleToInternationalAccount", Boolean.parseBoolean(queryParameter3));
            }
        }
        String queryParameter4 = p1.getQueryParameter("selectedTabId");
        if (queryParameter4 != null) {
            int i8 = IEngagementSignalsCallbackDefault + 125;
            IEngagementSignalsCallback = i8 % 128;
            int i9 = i8 % 2;
            bundle.putString("selectedTabId", queryParameter4);
        }
        if (p0 == NavigationSection.FlutterError) {
            bundle.putBoolean("BUNDLE_FROM_CARD_WIDGET", Boolean.parseBoolean(p1.getQueryParameter("fromCardWidget")));
        }
        return bundle;
    }

    private static final Unit FlutterError(MainViewModel mainViewModel, TabBarList tabBarList) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 125;
        IEngagementSignalsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(mainViewModel, "");
            mainViewModel.WakelockPlusApiCompanioncodec2();
            Intrinsics.checkNotNull(tabBarList);
            mainViewModel.FlutterError(tabBarList);
            mainViewModel._BOUNDARY.setValue(NavCommand.OpenHandleNavCommand.INSTANCE);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(mainViewModel, "");
        mainViewModel.WakelockPlusApiCompanioncodec2();
        Intrinsics.checkNotNull(tabBarList);
        mainViewModel.FlutterError(tabBarList);
        mainViewModel._BOUNDARY.setValue(NavCommand.OpenHandleNavCommand.INSTANCE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = IEngagementSignalsCallback + 45;
        IEngagementSignalsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final Unit ColorUtilsCompanion(MainViewModel mainViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 71;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(mainViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            mainViewModel.Messages_gKt.ColorUtilsCompanion(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(mainViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        mainViewModel.Messages_gKt.ColorUtilsCompanion(th);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private final void _BOUNDARY() {
        int i = 2 % 2;
        Observable<TabBarList> observableObserveOn = this.ToggleMessageCompanion.FlutterError().subscribeOn(this.ColorUtilsCompanion).observeOn(this.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy$default(observableObserveOn, new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainViewModel$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 99;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM217$r8$lambda$We3WbhpUZOWD30SZc3zcBmzN_0 = MainViewModel.m217$r8$lambda$We3WbhpUZOWD30SZc3zcBmzN_0(this.IsEnabledMessage, (Throwable) obj);
                int i5 = ColorUtilsCompanion + 99;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitM217$r8$lambda$We3WbhpUZOWD30SZc3zcBmzN_0;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }, (Function0) null, new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainViewModel$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 93;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$4mDsyuSVtJxz2Z3fioMYpe2cHUg = MainViewModel.$r8$lambda$4mDsyuSVtJxz2Z3fioMYpe2cHUg(this.ColorUtils, (TabBarList) obj);
                int i5 = ColorUtilsCompanion + 69;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 50 / 0;
                }
                return unit$r8$lambda$4mDsyuSVtJxz2Z3fioMYpe2cHUg;
            }
        }, 2, (Object) null), getCompositeDisposable());
        int i2 = IEngagementSignalsCallbackDefault + 109;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 27;
        IEngagementSignalsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        if (this.IEngagementSignalsCallbackDefault.length() > 0) {
            this.ICustomTabsCallback.setValue(new DeeplinkCommand.ResolveDeeplink(this.IEngagementSignalsCallbackDefault));
            int i4 = IEngagementSignalsCallback + 7;
            IEngagementSignalsCallbackDefault = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private final void FlutterError(TabBarList p0) {
        Object next;
        int i = 2 % 2;
        Iterator<T> it = p0.getItems().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((TabBarItem) next).getItem() == TabBar.STOCKS_HOME) {
                int i2 = IEngagementSignalsCallback + 71;
                IEngagementSignalsCallbackDefault = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 2 % 5;
                }
            }
        }
        TabBarItem tabBarItem = (TabBarItem) next;
        if (this.WakelockPlusApiCodec.IsEnabledMessage() != Flavor.ColorUtilsCompanion || tabBarItem == null) {
            return;
        }
        int i4 = IEngagementSignalsCallbackDefault + 43;
        IEngagementSignalsCallback = i4 % 128;
        int i5 = i4 % 2;
        this.ICustomTabsService_Parcel = R.id.ToggleMessageCompanion;
    }

    private void ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<Boolean> singleIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainViewModel$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 115;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$vZvbHfZP6SyW_W_QVIJxK7YYNrE = MainViewModel.$r8$lambda$vZvbHfZP6SyW_W_QVIJxK7YYNrE(this.ColorUtils, (Boolean) obj);
                int i5 = IsEnabledMessageCompanion + 69;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit$r8$lambda$vZvbHfZP6SyW_W_QVIJxK7YYNrE;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super Boolean> consumer = new Consumer() { // from class: br.com.xp.main.v2.main.presentation.MainViewModel$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 105;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                MainViewModel.m219$r8$lambda$ny6ra6jY_YSPUFkeXmNEQUZcSM(function1, obj);
                int i5 = IsEnabledMessageCompanion + 83;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 99;
                ColorUtils = i3 % 128;
                Throwable th = (Throwable) obj;
                if (i3 % 2 != 0) {
                    return MainViewModel.$r8$lambda$jMN7DzEEA6JiaQ2ng5YJGdgXbZY(th);
                }
                MainViewModel.$r8$lambda$jMN7DzEEA6JiaQ2ng5YJGdgXbZY(th);
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleIsEnabledMessage.subscribe(consumer, new Consumer() { // from class: br.com.xp.main.v2.main.presentation.MainViewModel$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 113;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                MainViewModel.$r8$lambda$1DtfnPkfREcpZ82gzN2HiLysrB8(function12, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        }));
        int i2 = IEngagementSignalsCallbackDefault + 15;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 21;
        IEngagementSignalsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    private static final Unit FlutterError(MainViewModel mainViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 1;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(mainViewModel, "");
            mainViewModel.ICustomTabsCallbackStub.setValue(bool);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(mainViewModel, "");
        mainViewModel.ICustomTabsCallbackStub.setValue(bool);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ICustomTabsCallback() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 115;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = IEngagementSignalsCallbackDefault + 17;
        IEngagementSignalsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 72 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 53;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = 20 / 0;
        return null;
    }

    private final void ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 25;
        IEngagementSignalsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        this.CoroutineDebuggingKt.setValue(MainState.ColorUtils);
        int i4 = IEngagementSignalsCallbackDefault + 119;
        IEngagementSignalsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ICustomTabsCallbackStub() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 95;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        this.CoroutineDebuggingKt.setValue(MainState.IsEnabledMessageCompanion);
        int i4 = IEngagementSignalsCallbackDefault + 113;
        IEngagementSignalsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Maybe<XPNotification> maybeObserveOn = this.IsEnabledMessage.ColorUtils().observeOn(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainViewModel$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 21;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                MainViewModel mainViewModel = this.FlutterError;
                XPNotification xPNotification = (XPNotification) obj;
                if (i4 == 0) {
                    return MainViewModel.m216$r8$lambda$Ti_qgjS87T6dWN3uVJqHHZ0CsM(mainViewModel, xPNotification);
                }
                Unit unitM216$r8$lambda$Ti_qgjS87T6dWN3uVJqHHZ0CsM = MainViewModel.m216$r8$lambda$Ti_qgjS87T6dWN3uVJqHHZ0CsM(mainViewModel, xPNotification);
                int i5 = 79 / 0;
                return unitM216$r8$lambda$Ti_qgjS87T6dWN3uVJqHHZ0CsM;
            }
        };
        Consumer<? super XPNotification> consumer = new Consumer() { // from class: br.com.xp.main.v2.main.presentation.MainViewModel$$ExternalSyntheticLambda10
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 119;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                MainViewModel.$r8$lambda$4UO5UfwJFEVgOIAqr9zb6wKL09c(function1, obj);
                int i5 = ColorUtilsCompanion + 83;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 71 / 0;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainViewModel$$ExternalSyntheticLambda11
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 97;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$ZVJ0kUdJ61WclSYqORLuZ6AZrXY = MainViewModel.$r8$lambda$ZVJ0kUdJ61WclSYqORLuZ6AZrXY(this.FlutterError, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 85;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$ZVJ0kUdJ61WclSYqORLuZ6AZrXY;
            }
        };
        compositeDisposable.ColorUtilsCompanion(maybeObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xp.main.v2.main.presentation.MainViewModel$$ExternalSyntheticLambda12
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 101;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                MainViewModel.$r8$lambda$PwnxMDBNx7DcuYMIIoyfRycJJ_k(function12, obj);
                int i5 = IsEnabledMessage + 97;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = IEngagementSignalsCallback + 99;
        IEngagementSignalsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 13;
        IEngagementSignalsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IEngagementSignalsCallbackDefault + 101;
        IEngagementSignalsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 3;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(MainViewModel mainViewModel, XPNotification xPNotification) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 61;
        IEngagementSignalsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(mainViewModel, "");
        mainViewModel.ICustomTabsCallbackDefault.setValue(xPNotification);
        Unit unit = Unit.INSTANCE;
        int i4 = IEngagementSignalsCallback + 73;
        IEngagementSignalsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 58 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        Unit unit;
        MainViewModel mainViewModel = (MainViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 35;
        IEngagementSignalsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(mainViewModel, "");
            MainAnalytics mainAnalytics = mainViewModel.Messages_gKt;
            Intrinsics.checkNotNull(th);
            mainAnalytics.ColorUtilsCompanion(th);
            th.printStackTrace();
            unit = Unit.INSTANCE;
            int i3 = 32 / 0;
        } else {
            Intrinsics.checkNotNullParameter(mainViewModel, "");
            MainAnalytics mainAnalytics2 = mainViewModel.Messages_gKt;
            Intrinsics.checkNotNull(th);
            mainAnalytics2.ColorUtilsCompanion(th);
            th.printStackTrace();
            unit = Unit.INSTANCE;
        }
        int i4 = IEngagementSignalsCallback + 17;
        IEngagementSignalsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ICustomTabsServiceDefault() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Completable completableObserveOn = this.IsEnabledMessage.WakelockPlusApiCompanion().observeOn(this.ColorUtils);
        Action action = new Action() { // from class: br.com.xp.main.v2.main.presentation.MainViewModel$$ExternalSyntheticLambda13
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 49;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                MainViewModel.$r8$lambda$GQ4jI1FOJI7Zc4ZBfhLYypHHrIk();
                int i5 = ColorUtils + 19;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function1 = new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainViewModel$$ExternalSyntheticLambda14
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 121;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    MainViewModel.$r8$lambda$BG3sdGbiJJiX0RPH_edMQOj3mNY(this.ColorUtilsCompanion, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit$r8$lambda$BG3sdGbiJJiX0RPH_edMQOj3mNY = MainViewModel.$r8$lambda$BG3sdGbiJJiX0RPH_edMQOj3mNY(this.ColorUtilsCompanion, (Throwable) obj);
                int i4 = IsEnabledMessage + 87;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 43 / 0;
                }
                return unit$r8$lambda$BG3sdGbiJJiX0RPH_edMQOj3mNY;
            }
        };
        compositeDisposable.ColorUtilsCompanion(completableObserveOn.subscribe(action, new Consumer() { // from class: br.com.xp.main.v2.main.presentation.MainViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 9;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                MainViewModel.$r8$lambda$3Uj4d9BnRhuZP7eNJ9gVE9tIJvQ(function1, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = IEngagementSignalsCallback + 79;
        IEngagementSignalsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 13;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IEngagementSignalsCallbackDefault + 59;
        IEngagementSignalsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        MainViewModel mainViewModel = (MainViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 97;
        IEngagementSignalsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(mainViewModel, "");
        MainAnalytics mainAnalytics = mainViewModel.Messages_gKt;
        Intrinsics.checkNotNull(th);
        mainAnalytics.ColorUtilsCompanion(th);
        th.printStackTrace();
        Unit unit = Unit.INSTANCE;
        int i4 = IEngagementSignalsCallback + 103;
        IEngagementSignalsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 123;
        IEngagementSignalsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.FlutterError();
            this.CoroutineDebuggingKt.setValue(MainState.FlutterError);
        } else {
            this.IsEnabledMessage.FlutterError();
            this.CoroutineDebuggingKt.setValue(MainState.FlutterError);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 49;
        IEngagementSignalsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.Messages_gKt.FlutterError(p0);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.Messages_gKt.FlutterError(p0);
            throw null;
        }
    }

    private final void _CREATION() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 115;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            this.Messages_gKt.FlutterError(this.IsEnabledMessage.WakelockPlusApi());
            throw null;
        }
        this.Messages_gKt.FlutterError(this.IsEnabledMessage.WakelockPlusApi());
        int i3 = IEngagementSignalsCallbackDefault + 65;
        IEngagementSignalsCallback = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 69 / 0;
        }
    }

    private final void IsEnabledMessage(Uri p0) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 61;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion();
        String queryParameter = p0.getQueryParameter("selectedTabId");
        if (queryParameter == null) {
            int i4 = IEngagementSignalsCallbackDefault + 113;
            IEngagementSignalsCallback = i4 % 128;
            int i5 = i4 % 2;
            queryParameter = "";
        }
        GlobalInvestmentsHomeDestination globalInvestmentsHomeDestinationColorUtilsCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(zColorUtilsCompanion, queryParameter);
        if (globalInvestmentsHomeDestinationColorUtilsCompanion instanceof GlobalInvestmentsHomeDestination.RedirectToDigitalUs) {
            this.ICustomTabsCallback.setValue(new DeeplinkCommand.ResolveDeeplink(((GlobalInvestmentsHomeDestination.RedirectToDigitalUs) globalInvestmentsHomeDestinationColorUtilsCompanion).FlutterError()));
            return;
        }
        if (!Intrinsics.areEqual(globalInvestmentsHomeDestinationColorUtilsCompanion, GlobalInvestmentsHomeDestination.ShowInvestmentsHome.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        int i6 = IEngagementSignalsCallbackDefault + 43;
        IEngagementSignalsCallback = i6 % 128;
        if (i6 % 2 == 0) {
            ColorUtilsCompanion(p0, Integer.valueOf(NavigationSection.IsEnabledMessage.ColorUtils()));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ColorUtilsCompanion(p0, Integer.valueOf(NavigationSection.IsEnabledMessage.ColorUtils()));
        int i7 = IEngagementSignalsCallback + 123;
        IEngagementSignalsCallbackDefault = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 89 / 0;
        }
    }

    private final void ColorUtils(Uri p0) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 69;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        Uri uriBuild = p0.buildUpon().appendQueryParameter("hasToToggleToInternationalAccount", "true").build();
        Intrinsics.checkNotNull(uriBuild);
        ColorUtilsCompanion(uriBuild, Integer.valueOf(NavigationSection.ColorUtilsCompanion.ColorUtils()));
        int i4 = IEngagementSignalsCallback + 15;
        IEngagementSignalsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 60 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/main/v2/main/presentation/MainViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        MainViewModel mainViewModel = (MainViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 47;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<List<EditItemVO>> mutableLiveData = mainViewModel.WakelockPlusApiCompanioncodec2;
        if (i3 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        MainViewModel mainViewModel = (MainViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 79;
        int i3 = i2 % 128;
        IEngagementSignalsCallback = i3;
        int i4 = i2 % 2;
        SingleLiveEvent<Boolean> singleLiveEvent = mainViewModel.IEngagementSignalsCallback;
        if (i4 == 0) {
            int i5 = 48 / 0;
        }
        int i6 = i3 + 5;
        IEngagementSignalsCallbackDefault = i6 % 128;
        if (i6 % 2 == 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SingleLiveEvent<Boolean> WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 3;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ICustomTabsCallbackStubProxy;
        }
        throw null;
    }

    public final void ToggleMessage() {
        FlutterError(2010080822, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), -2010080819, new Object[]{this});
    }

    public final void FlutterError(Uri p0) {
        FlutterError(-1137844726, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), 1137844728, new Object[]{this, p0});
    }

    public final MutableLiveData<MainTooltip> WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback;
        int i3 = i2 + 5;
        IEngagementSignalsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<MainTooltip> mutableLiveData = this._CREATION;
        int i5 = i2 + 27;
        IEngagementSignalsCallbackDefault = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<MainState> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 7;
        IEngagementSignalsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<MainState> mutableLiveData = this.CoroutineDebuggingKt;
        if (i3 != 0) {
            int i4 = 99 / 0;
        }
        return mutableLiveData;
    }

    public final SingleLiveEvent<Boolean> ToggleMessageCompanion() {
        return (SingleLiveEvent) FlutterError(169254935, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), -169254934, new Object[]{this});
    }

    public final MutableLiveData<XPNotification> Messages_gKt() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 75;
        IEngagementSignalsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ICustomTabsCallbackDefault;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<List<EditItemVO>> ColorUtils() {
        return (MutableLiveData) FlutterError(955826751, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), -955826746, new Object[]{this});
    }

    public final SingleLiveEvent<DeeplinkCommand> FlutterError() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 75;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ICustomTabsCallback;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SingleLiveEvent<NavCommand> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault;
        int i3 = i2 + 55;
        IEngagementSignalsCallback = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        SingleLiveEvent<NavCommand> singleLiveEvent = this._BOUNDARY;
        int i4 = i2 + 63;
        IEngagementSignalsCallback = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private final void ICustomTabsService() {
        FlutterError(-1660166079, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), 1660166087, new Object[]{this});
    }

    private static final Unit ColorUtils(DTXAction dTXAction) {
        return (Unit) FlutterError(331947614, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), -331947610, new Object[]{dTXAction});
    }

    private static final Unit IsEnabledMessageCompanion(MainViewModel mainViewModel, Throwable th) {
        return (Unit) FlutterError(915634498, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), -915634489, new Object[]{mainViewModel, th});
    }

    private final void CoroutineDebuggingKt() {
        FlutterError(975347143, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), -975347143, new Object[]{this});
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        FlutterError(-1805872890, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), 1805872897, new Object[]{function1, obj});
    }

    private static final Unit IsEnabledMessage(MainViewModel mainViewModel, Throwable th) {
        return (Unit) FlutterError(860799083, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), -860799077, new Object[]{mainViewModel, th});
    }

    static {
        IPostMessageService = 0;
        int i = IEngagementSignalsCallbackStubProxy + 31;
        IPostMessageService = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$w-jVKCUoi8W08Urs6iS9t2YFlpg */
    public static /* synthetic */ Unit m220$r8$lambda$wjVKCUoi8W08Urs6iS9t2YFlpg(MainViewModel mainViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 7;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(mainViewModel, th);
        int i4 = IEngagementSignalsCallback + 3;
        IEngagementSignalsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit $r8$lambda$vZvbHfZP6SyW_W_QVIJxK7YYNrE(MainViewModel mainViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 3;
        IEngagementSignalsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(mainViewModel, bool);
        int i4 = IEngagementSignalsCallback + 75;
        IEngagementSignalsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$ny6ra6jY-_YSPUFkeXmNEQUZcSM */
    public static /* synthetic */ void m219$r8$lambda$ny6ra6jY_YSPUFkeXmNEQUZcSM(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 77;
        IEngagementSignalsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        int i4 = IEngagementSignalsCallbackDefault + 37;
        IEngagementSignalsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$jMN7DzEEA6JiaQ2ng5YJGdgXbZY(Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 97;
        IEngagementSignalsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallback = ICustomTabsCallback();
        int i4 = IEngagementSignalsCallback + 117;
        IEngagementSignalsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return unitICustomTabsCallback;
    }

    /* JADX INFO: renamed from: $r8$lambda$f8OJz9-GlfsSYYQDNV6B4drJokc */
    public static /* synthetic */ Unit m218$r8$lambda$f8OJz9GlfsSYYQDNV6B4drJokc(DTXAction dTXAction) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 45;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) FlutterError(331947614, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), -331947610, new Object[]{dTXAction});
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$ZVJ0kUdJ61WclSYqORLuZ6AZrXY(MainViewModel mainViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 69;
        IEngagementSignalsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) FlutterError(860799083, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), -860799077, new Object[]{mainViewModel, th});
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$We3WbhpUZOWD30S-Zc3zcBmzN_0 */
    public static /* synthetic */ Unit m217$r8$lambda$We3WbhpUZOWD30SZc3zcBmzN_0(MainViewModel mainViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 95;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(mainViewModel, th);
        int i4 = IEngagementSignalsCallback + 35;
        IEngagementSignalsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$Ti_qgjS87T6dWN3uVJqHHZ0C-sM */
    public static /* synthetic */ Unit m216$r8$lambda$Ti_qgjS87T6dWN3uVJqHHZ0CsM(MainViewModel mainViewModel, XPNotification xPNotification) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 83;
        IEngagementSignalsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(mainViewModel, xPNotification);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(mainViewModel, xPNotification);
        int i3 = IEngagementSignalsCallback + 89;
        IEngagementSignalsCallbackDefault = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 62 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void $r8$lambda$PwnxMDBNx7DcuYMIIoyfRycJJ_k(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 37;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = IEngagementSignalsCallbackDefault + 17;
        IEngagementSignalsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 3 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$GQ4jI1FOJI7Zc4ZBfhLYypHHrIk() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 71;
        IEngagementSignalsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$BG3sdGbiJJiX0RPH_edMQOj3mNY(MainViewModel mainViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 53;
        IEngagementSignalsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(915634498, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), -915634489, new Object[]{mainViewModel, th});
        int i4 = IEngagementSignalsCallbackDefault + 73;
        IEngagementSignalsCallback = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit $r8$lambda$4mDsyuSVtJxz2Z3fioMYpe2cHUg(MainViewModel mainViewModel, TabBarList tabBarList) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 49;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(mainViewModel, tabBarList);
        int i4 = IEngagementSignalsCallbackDefault + 85;
        IEngagementSignalsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 3 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ void $r8$lambda$4UO5UfwJFEVgOIAqr9zb6wKL09c(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 107;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        int i4 = IEngagementSignalsCallbackDefault + 113;
        IEngagementSignalsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$3Uj4d9BnRhuZP7eNJ9gVE9tIJvQ(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallback + 73;
        IEngagementSignalsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        int i4 = IEngagementSignalsCallbackDefault + 85;
        IEngagementSignalsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$1DtfnPkfREcpZ82gzN2HiLysrB8(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 13;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(-1805872890, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), 1805872897, new Object[]{function1, obj});
        int i4 = IEngagementSignalsCallback + 39;
        IEngagementSignalsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
