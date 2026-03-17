package br.com.xpinc.stock.management.position.positiontab.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.commons.shared.util.exceptions.StockPositionConnectionException;
import br.com.xpinc.commons.shared.util.exceptions.StockPositionCustodyQuoteException;
import br.com.xpinc.commons.shared.util.exceptions.StockPositionListenConnectionException;
import br.com.xpinc.commons.shared.util.exceptions.StockPositionPublicationException;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.stock.commons.exceptions.UnauthorizedException;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.commonsui.selectionfilter.LoadingSelectionViewModelState;
import br.com.xpinc.stock.dynamic.data.model.OptionFilterVO;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionStateResult;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.exchange.domain.model.StockCustodyResponse;
import br.com.xpinc.stock.exchange.domain.model.StockPosition;
import br.com.xpinc.stock.management.position.positiontab.domain.StockPositionAnalytics;
import br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor;
import br.com.xpinc.stock.management.position.positiontab.domain.StockPositionSSEStateConnection;
import br.com.xpinc.stock.management.position.positiontab.domain.model.StockFooterPosition;
import br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum;
import br.com.xpinc.stock.management.position.positiontab.presentation.StockContainerPositionState;
import br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState;
import br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionState;
import br.com.xpinc.widgets.tabbar.R;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.firebase.messaging.Constants;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import rico.com.br.library.bull.socketsdk.connection.socket.error.SocketDisconnectedException;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\u0018\u00002\u00020\u0001BÁ\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u0012\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0001\u0010\u000b\u001a\u00020\f\u0012\b\b\u0001\u0010\r\u001a\u00020\f\u0012\u000e\b\u0001\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u000e\b\u0001\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u000e\b\u0001\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0014\b\u0001\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00060\u0014\u0012\u000e\b\u0001\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0014\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\r\u0010P\u001a\u00020QH\u0000¢\u0006\u0002\bRJ\b\u0010S\u001a\u00020QH\u0016J\u0006\u0010T\u001a\u00020QJ\b\u0010U\u001a\u00020QH\u0016J\u0006\u0010V\u001a\u00020QJ\r\u0010W\u001a\u00020QH\u0000¢\u0006\u0002\bXJ\r\u0010Y\u001a\u00020QH\u0000¢\u0006\u0002\bZJ\b\u0010[\u001a\u00020\u0010H\u0002J\b\u0010\\\u001a\u00020QH\u0002J\r\u0010]\u001a\u00020QH\u0000¢\u0006\u0002\b^J\u000e\u0010_\u001a\u00020Q2\u0006\u0010`\u001a\u00020\u0017J\b\u0010a\u001a\u00020QH\u0002J\b\u0010b\u001a\u00020QH\u0002J\u0016\u0010c\u001a\u00020Q2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00170\u0006H\u0002J\u0016\u0010e\u001a\u00020Q2\f\u0010f\u001a\b\u0012\u0004\u0012\u00020g0\u0006H\u0002J\u0016\u0010h\u001a\u00020Q2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00150\u0006H\u0002J\b\u0010j\u001a\u00020QH\u0002J\u0018\u0010k\u001a\u00020Q2\u0006\u0010l\u001a\u00020m2\u0006\u0010n\u001a\u00020\u0017H\u0002J\b\u0010o\u001a\u00020QH\u0002J\b\u0010p\u001a\u00020QH\u0002J\u0010\u0010q\u001a\u00020Q2\u0006\u0010r\u001a\u00020sH\u0002J\u0012\u0010t\u001a\u0004\u0018\u00010\u00152\u0006\u0010r\u001a\u00020uH\u0002J\u001a\u0010v\u001a\u00020Q2\u0006\u0010w\u001a\u00020u2\b\u0010x\u001a\u0004\u0018\u00010\u0015H\u0002J\b\u0010y\u001a\u00020QH\u0002J\b\u0010z\u001a\u00020QH\u0002J\u0016\u0010{\u001a\u00020Q2\f\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00150\u0006H\u0002J\b\u0010}\u001a\u00020QH\u0002J\r\u0010~\u001a\u00020QH\u0000¢\u0006\u0002\b\u007fJ\u000f\u0010\u0080\u0001\u001a\u00020QH\u0000¢\u0006\u0003\b\u0081\u0001J\u0007\u0010\u0082\u0001\u001a\u00020QJ\u0007\u0010\u0083\u0001\u001a\u00020QJ\u0007\u0010\u0084\u0001\u001a\u00020QJ\u0010\u0010\u0085\u0001\u001a\u00020Q2\u0007\u0010\u0086\u0001\u001a\u00020+J#\u0010\u0087\u0001\u001a\u00020Q2\u0007\u0010\u0086\u0001\u001a\u00020\u00172\t\b\u0002\u0010\u0088\u0001\u001a\u00020\u0010H\u0000¢\u0006\u0003\b\u0089\u0001J\t\u0010\u008a\u0001\u001a\u00020QH\u0002J\u0007\u0010\u008b\u0001\u001a\u00020QJ!\u0010\u008c\u0001\u001a\u00020Q2\u0007\u0010\u0086\u0001\u001a\u00020\u00172\u0007\u0010\u0088\u0001\u001a\u00020\u0010H\u0000¢\u0006\u0003\b\u008d\u0001J\u0012\u0010\u008e\u0001\u001a\u00020Q2\u0007\u0010\u0086\u0001\u001a\u00020\u0017H\u0002J\u0012\u0010\u008f\u0001\u001a\u00020Q2\u0007\u0010\u0086\u0001\u001a\u00020\u0017H\u0002J\t\u0010\u0090\u0001\u001a\u00020QH\u0002J\u0007\u0010\u0091\u0001\u001a\u00020QJ\u000f\u0010\u0092\u0001\u001a\u00020\u0017H\u0000¢\u0006\u0003\b\u0093\u0001J\u001a\u0010\u0094\u0001\u001a\u00020Q2\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010mH\u0000¢\u0006\u0003\b\u0096\u0001J\r\u0010\u0097\u0001\u001a\u00020\u0010*\u00020mH\u0002J!\u0010\u0098\u0001\u001a\u00020Q2\u000b\b\u0002\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00172\u000b\b\u0002\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u0017J\u001f\u0010\u009a\u0001\u001a\u00020Q2\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00172\t\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u0017H\u0007J\u001f\u0010\u009b\u0001\u001a\u00020Q2\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00172\t\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u0017H\u0007J\u001f\u0010\u009c\u0001\u001a\u00020Q2\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00172\t\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u0017H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00060\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010#R\u0017\u00101\u001a\b\u0012\u0004\u0012\u0002020\t¢\u0006\b\n\u0000\u001a\u0004\b3\u0010%R\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020\u00170\t¢\u0006\b\n\u0000\u001a\u0004\b5\u0010%R\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\u00170\t¢\u0006\b\n\u0000\u001a\u0004\b7\u0010%R\u0017\u00108\u001a\b\u0012\u0004\u0012\u0002090\t¢\u0006\b\n\u0000\u001a\u0004\b:\u0010%R\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\t¢\u0006\b\n\u0000\u001a\u0004\b=\u0010%R\u000e\u0010>\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00100\t¢\u0006\b\n\u0000\u001a\u0004\b@\u0010%R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00100\t¢\u0006\b\n\u0000\u001a\u0004\bB\u0010%R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00100\t¢\u0006\b\n\u0000\u001a\u0004\bD\u0010%R\u0017\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00100\t¢\u0006\b\n\u0000\u001a\u0004\bF\u0010%R\u000e\u0010G\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00150IX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010J\u001a\b\u0012\u0004\u0012\u00020K0\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010L\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bL\u0010M¨\u0006\u009d\u0001"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragmentViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "interactor", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionInteractor;", "vosOptions", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "loadingSelectionState", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState;", "mainScheduler", "Lio/reactivex/Scheduler;", "ioScheduler", "publisherStateSDK", "Lio/reactivex/subjects/PublishSubject;", "", "publishViewPager", "publishScrolledTable", "publishPosition", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;", "publishCurrentFilterOption", "", "remoteConfigRepository", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "analytics", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionAnalytics;", "reporter", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "uiModel", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionUiModel;", "<init>", "(Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionInteractor;Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;Landroidx/lifecycle/MutableLiveData;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lio/reactivex/subjects/PublishSubject;Lio/reactivex/subjects/PublishSubject;Lio/reactivex/subjects/PublishSubject;Lio/reactivex/subjects/BehaviorSubject;Lio/reactivex/subjects/BehaviorSubject;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionAnalytics;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionUiModel;)V", "getVosOptions", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "getLoadingSelectionState", "()Landroidx/lifecycle/MutableLiveData;", "compositeDisposableListeners", "Lio/reactivex/disposables/CompositeDisposable;", "compositeDisposablePublication", "compositeDisposableViewPager", "currentSelectedFilter", "Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;", "serverName", "isPositonListEmpty", "state", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState;", "getState", "containerState", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockContainerPositionState;", "getContainerState", "filterTextLiveData", "getFilterTextLiveData", "filterTextDialogDescriptionLiveData", "getFilterTextDialogDescriptionLiveData", "stockFooterPosition", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockFooterPosition;", "getStockFooterPosition", "positionViewFlipper", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragmentViewFlipperState;", "getPositionViewFlipper", "isIgnoreFirstLoad", "hiddenCustomButton", "getHiddenCustomButton", "hiddenFaqButton", "getHiddenFaqButton", "hiddenDialogDescriptionCurrentFilter", "getHiddenDialogDescriptionCurrentFilter", "showUndefinedAveragePriceInfo", "getShowUndefinedAveragePriceInfo", "showLoading", "listStockPosition", "", "listCustody", "Lbr/com/xpinc/stock/exchange/domain/model/StockCustodyResponse;", "isFlowSignalR", "()Z", "isFlowSignalR$delegate", "Lkotlin/Lazy;", "publishScrollTable", "", "publishScrollTable$management_release", "onStart", "sendPositionsScreenView", "onStop", "disposableOnStop", "publishDisconnect", "publishDisconnect$management_release", "publishStateViewPagerTabSelected", "publishStateViewPagerTabSelected$management_release", "checkIgnoreFirstLoad", "startConnection", "connect", "connect$management_release", "retry", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "registerPublication", "getPositionCustodyBff", "getSecurityList", "list", "populatePositionWithSnapshot", "securityListResponse", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "finalizeGetStockPositionsFlow", "listStock", "subscribeQuoteSignalR", "sendSocketException", io.flutter.plugins.firebase.crashlytics.Constants.EXCEPTION, "", "text", "unSubscribeQuoteSignalR", "updatedPositionSSE", "setStatusConnectionSSE", "stateSSE", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection$Connected;", "filterStockOn", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection$UpdateCustody;", "buildStockPositionWithValidInfo", "custody", "stockFiltered", "getAveragePrice", "getCustodyPositionBull", "updateValues", "positions", "disconnect", "attachConnectionListener", "attachConnectionListener$management_release", "getDefaultFilterOpenScreen", "getDefaultFilterOpenScreen$management_release", "onShowFaqPosition", "onOpenCustom", "onFilterClicked", "onFilterSelected", "option", "buildSelected", "sendEvent", "buildSelected$management_release", "setHiddenDialogDescription", "closeForeverDialogDescription", "actionFilterSelected", "actionFilterSelected$management_release", "setHiddenFaqIcon", "setHiddenCustomIcon", "verifyIfUserHasOrderTable", "loadColumnCustom", "getServerType", "getServerType$management_release", "showError", "t", "showError$management_release", "showConnectionError", "sendScreenViewAnalytics", "type", "sendLoadingPositionListAnalytics", "sendEmptyPositionListAnalytics", "sendFilledPositionListAnalytics", "management_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionFragmentViewModel extends BaseViewModel {
    private static int IPostMessageServiceStub = 0;
    private static int IPostMessageService_Parcel = 1;
    private final Scheduler ArtificialStackFrames;
    private final MutableLiveData<StockContainerPositionState> ColorUtils;
    private CompositeDisposable ColorUtilsCompanion;
    private boolean CoroutineDebuggingKt;
    private CompositeDisposable FlutterError;
    private List<StockCustodyResponse> ICustomTabsCallback;
    private final Scheduler ICustomTabsCallbackDefault;
    private final PublishSubject<Boolean> ICustomTabsCallbackStub;
    private final MutableLiveData<StockPositionFragmentViewFlipperState> ICustomTabsCallbackStubProxy;
    private final BehaviorSubject<String> ICustomTabsCallback_Parcel;
    private final BehaviorSubject<List<StockPosition>> ICustomTabsService;
    private final PublishSubject<Boolean> ICustomTabsServiceDefault;
    private final CrashReporter ICustomTabsServiceStub;
    private final PublishSubject<Boolean> ICustomTabsServiceStubProxy;
    private final RemoteConfigRepository ICustomTabsService_Parcel;
    private String IEngagementSignalsCallback;
    private boolean IEngagementSignalsCallbackDefault;
    private final SingleLiveEvent<StockPositionState> IEngagementSignalsCallbackStub;
    private final MutableLiveData<Boolean> IEngagementSignalsCallbackStubProxy;
    private final SingleLiveEvent<List<SimpleVO>> IEngagementSignalsCallback_Parcel;
    private final StockPositionUiModel IPostMessageService;
    private final MutableLiveData<StockFooterPosition> IPostMessageServiceDefault;
    private CompositeDisposable IsEnabledMessage;
    private final StockPositionAnalytics IsEnabledMessageCompanion;
    private final MutableLiveData<String> Messages_gKt;
    private final MutableLiveData<String> ToggleMessage;
    private final MutableLiveData<Boolean> ToggleMessageCompanion;
    private OptionFilterVO WakelockPlusApi;
    private final StockPositionInteractor WakelockPlusApiCodec;
    private final MutableLiveData<Boolean> WakelockPlusApiCompanion;
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda0;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final MutableLiveData<Boolean> WakelockPlusApiCompanioncodec2;
    private final MutableLiveData<LoadingSelectionViewModelState> _BOUNDARY;
    private List<StockPosition> _CREATION;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i3;
        int i8 = i | i7;
        int i9 = ~i6;
        int i10 = ~((~i) | i7);
        int i11 = i3 + i6 + i5 + (1977613057 * i4) + (454551927 * i2);
        int i12 = i11 * i11;
        int i13 = (1378041352 * i3) + 473956352 + (953991674 * i6) + (212024839 * i8) + (i9 * (-212024839)) + ((-212024839) * i10) + (1166016512 * i5) + ((-981467136) * i4) + ((-830472192) * i2) + ((-499122176) * i12);
        int i14 = (i3 * (-1131120504)) + 246467939 + (i6 * (-1131119078)) + (i8 * (-713)) + (i9 * 713) + (i10 * 713) + (i5 * (-1131119791)) + (i4 * (-1039407535)) + (i2 * 1820920743) + (i12 * 1447034880);
        switch (i13 + (i14 * i14 * 1170210816)) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                return FlutterError(objArr);
            case 5:
                return Messages_gKt(objArr);
            case 6:
                return WakelockPlusApiCompanion(objArr);
            case 7:
                return ToggleMessage(objArr);
            case 8:
                return ToggleMessageCompanion(objArr);
            case 9:
                return WakelockPlusApi(objArr);
            case 10:
                return ArtificialStackFrames(objArr);
            case 11:
                return WakelockPlusApiCodec(objArr);
            case 12:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 13:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 14:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 15:
                StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
                Throwable th = (Throwable) objArr[1];
                int i15 = 2 % 2;
                int i16 = IPostMessageService_Parcel + 73;
                IPostMessageServiceStub = i16 % 128;
                int i17 = i16 % 2;
                Unit unitICustomTabsCallbackDefault = ICustomTabsCallbackDefault(stockPositionFragmentViewModel, th);
                int i18 = IPostMessageServiceStub + 105;
                IPostMessageService_Parcel = i18 % 128;
                int i19 = i18 % 2;
                return unitICustomTabsCallbackDefault;
            case 16:
                Function1 function1 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i20 = 2 % 2;
                int i21 = IPostMessageService_Parcel + 93;
                IPostMessageServiceStub = i21 % 128;
                int i22 = i21 % 2;
                IPostMessageService_Parcel(function1, obj);
                int i23 = IPostMessageServiceStub + 63;
                IPostMessageService_Parcel = i23 % 128;
                int i24 = i23 % 2;
                return null;
            case 17:
                StockPositionFragmentViewModel stockPositionFragmentViewModel2 = (StockPositionFragmentViewModel) objArr[0];
                Boolean bool = (Boolean) objArr[1];
                int i25 = 2 % 2;
                int i26 = IPostMessageService_Parcel + 57;
                IPostMessageServiceStub = i26 % 128;
                int i27 = i26 % 2;
                int iIsEnabledMessage = R.string.IsEnabledMessage();
                int iIsEnabledMessage2 = R.string.IsEnabledMessage();
                Unit unit = (Unit) ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), 1781784212, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel2, bool}, iIsEnabledMessage2, -1781784187);
                int i28 = IPostMessageServiceStub + 115;
                IPostMessageService_Parcel = i28 % 128;
                int i29 = i28 % 2;
                return unit;
            case 18:
                return ICustomTabsCallback(objArr);
            case 19:
                return _CREATION(objArr);
            case 20:
                return ICustomTabsCallbackDefault(objArr);
            case 21:
                StockPositionFragmentViewModel stockPositionFragmentViewModel3 = (StockPositionFragmentViewModel) objArr[0];
                List list = (List) objArr[1];
                int i30 = 2 % 2;
                int i31 = IPostMessageServiceStub + 83;
                IPostMessageService_Parcel = i31 % 128;
                int i32 = i31 % 2;
                Unit unitWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(stockPositionFragmentViewModel3, list);
                int i33 = IPostMessageServiceStub + 19;
                IPostMessageService_Parcel = i33 % 128;
                int i34 = i33 % 2;
                return unitWakelockPlusApiCompanionExternalSyntheticLambda0;
            case 22:
                return _BOUNDARY(objArr);
            case 23:
                return CoroutineDebuggingKt(objArr);
            case 24:
                return ICustomTabsServiceDefault(objArr);
            case 25:
                return ICustomTabsService(objArr);
            case 26:
                return ICustomTabsCallbackStub(objArr);
            case 27:
                Function1 function12 = (Function1) objArr[0];
                Object obj2 = objArr[1];
                int i35 = 2 % 2;
                int i36 = IPostMessageServiceStub + 101;
                IPostMessageService_Parcel = i36 % 128;
                int i37 = i36 % 2;
                Intrinsics.checkNotNullParameter(function12, "");
                function12.invoke(obj2);
                int i38 = IPostMessageService_Parcel + 5;
                IPostMessageServiceStub = i38 % 128;
                int i39 = i38 % 2;
                return null;
            case 28:
                return ICustomTabsCallback_Parcel(objArr);
            case 29:
                return ICustomTabsCallbackStubProxy(objArr);
            case 30:
                return ICustomTabsService_Parcel(objArr);
            case 31:
                return ICustomTabsServiceStubProxy(objArr);
            case 32:
                return IEngagementSignalsCallbackDefault(objArr);
            case 33:
                return ICustomTabsServiceStub(objArr);
            case 34:
                return IEngagementSignalsCallback(objArr);
            case 35:
                return IPostMessageService(objArr);
            case 36:
                return IEngagementSignalsCallback_Parcel(objArr);
            case 37:
                return IEngagementSignalsCallbackStub(objArr);
            case 38:
                return IEngagementSignalsCallbackStubProxy(objArr);
            case 39:
                return IPostMessageServiceDefault(objArr);
            case 40:
                return ITrustedWebActivityCallback(objArr);
            case 41:
                return IPostMessageService_Parcel(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    @Inject
    public StockPositionFragmentViewModel(StockPositionInteractor stockPositionInteractor, SingleLiveEvent<List<SimpleVO>> singleLiveEvent, MutableLiveData<LoadingSelectionViewModelState> mutableLiveData, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, @Named(IsEnabledMessage = "publisherStateSDK") PublishSubject<Boolean> publishSubject, @Named(IsEnabledMessage = "publisherViewPagerPosition") PublishSubject<Boolean> publishSubject2, PublishSubject<Boolean> publishSubject3, BehaviorSubject<List<StockPosition>> behaviorSubject, BehaviorSubject<String> behaviorSubject2, RemoteConfigRepository remoteConfigRepository, StockPositionAnalytics stockPositionAnalytics, CrashReporter crashReporter, StockPositionUiModel stockPositionUiModel) {
        Intrinsics.checkNotNullParameter(stockPositionInteractor, "");
        Intrinsics.checkNotNullParameter(singleLiveEvent, "");
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(publishSubject, "");
        Intrinsics.checkNotNullParameter(publishSubject2, "");
        Intrinsics.checkNotNullParameter(publishSubject3, "");
        Intrinsics.checkNotNullParameter(behaviorSubject, "");
        Intrinsics.checkNotNullParameter(behaviorSubject2, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(stockPositionAnalytics, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(stockPositionUiModel, "");
        this.WakelockPlusApiCodec = stockPositionInteractor;
        this.IEngagementSignalsCallback_Parcel = singleLiveEvent;
        this._BOUNDARY = mutableLiveData;
        this.ICustomTabsCallbackDefault = scheduler;
        this.ArtificialStackFrames = scheduler2;
        this.ICustomTabsServiceStubProxy = publishSubject;
        this.ICustomTabsServiceDefault = publishSubject2;
        this.ICustomTabsCallbackStub = publishSubject3;
        this.ICustomTabsService = behaviorSubject;
        this.ICustomTabsCallback_Parcel = behaviorSubject2;
        this.ICustomTabsService_Parcel = remoteConfigRepository;
        this.IsEnabledMessageCompanion = stockPositionAnalytics;
        this.ICustomTabsServiceStub = crashReporter;
        this.IPostMessageService = stockPositionUiModel;
        this.IsEnabledMessage = new CompositeDisposable();
        this.FlutterError = new CompositeDisposable();
        this.ColorUtilsCompanion = new CompositeDisposable();
        this.IEngagementSignalsCallback = "";
        this.IEngagementSignalsCallbackStub = new SingleLiveEvent<>();
        MutableLiveData<StockContainerPositionState> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(StockContainerPositionState.Loading.INSTANCE);
        this.ColorUtils = mutableLiveData2;
        this.ToggleMessage = new MutableLiveData<>();
        this.Messages_gKt = new MutableLiveData<>();
        this.IPostMessageServiceDefault = new MutableLiveData<>();
        this.ICustomTabsCallbackStubProxy = new MutableLiveData<>(StockPositionFragmentViewFlipperState.Loading.INSTANCE);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
        this.WakelockPlusApiCompanion = new MutableLiveData<>();
        this.WakelockPlusApiCompanioncodec2 = new MutableLiveData<>();
        this.ToggleMessageCompanion = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        mutableLiveData3.setValue(Boolean.FALSE);
        this.IEngagementSignalsCallbackStubProxy = mutableLiveData3;
        this.IEngagementSignalsCallbackDefault = true;
        this._CREATION = new ArrayList();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda74
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 117;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    Boolean.valueOf(StockPositionFragmentViewModel.FlutterError(this.ColorUtilsCompanion));
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Boolean boolValueOf = Boolean.valueOf(StockPositionFragmentViewModel.FlutterError(this.ColorUtilsCompanion));
                int i3 = ColorUtils + 89;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return boolValueOf;
            }
        });
        IPostMessageService();
        IPostMessageServiceStubProxy();
        ITrustedWebActivityCallback();
        IPostMessageService_Parcel();
    }

    private final boolean ICustomTabsService() {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 55;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        boolean zBooleanValue = ((Boolean) this.WakelockPlusApiCompanionExternalSyntheticLambda0.getValue()).booleanValue();
        int i4 = IPostMessageService_Parcel + 35;
        IPostMessageServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final boolean WakelockPlusApiCompanionExternalSyntheticLambda1(StockPositionFragmentViewModel stockPositionFragmentViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 103;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        boolean zIsEnabledMessage = stockPositionFragmentViewModel.ICustomTabsService_Parcel.IsEnabledMessage("stock_position_snapshot_bff");
        int i4 = IPostMessageService_Parcel + 51;
        IPostMessageServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return zIsEnabledMessage;
    }

    private void IPostMessageService_Parcel() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        PublishSubject<Boolean> publishSubject = this.ICustomTabsCallbackStub;
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 89;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockPositionFragmentViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Boolean) obj);
                int i5 = FlutterError + 59;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        Consumer<? super Boolean> consumer = new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 89;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {function1, obj};
                    StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 1264163212, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -1264163176);
                    throw null;
                }
                Object[] objArr2 = {function1, obj};
                StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 1264163212, R.string.IsEnabledMessage(), objArr2, R.string.IsEnabledMessage(), -1264163176);
                int i4 = ColorUtils + 53;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 40 / 0;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 5;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitWakelockPlusApiCompanioncodec2 = StockPositionFragmentViewModel.WakelockPlusApiCompanioncodec2(this.ColorUtils, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 113;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitWakelockPlusApiCompanioncodec2;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(publishSubject.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 105;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {function12, obj};
                StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 131028684, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -131028684);
                int i5 = IsEnabledMessageCompanion + 25;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = IPostMessageService_Parcel + 65;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final void MediaBrowserCompat(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 117;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageService_Parcel + 73;
        IPostMessageServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void MediaBrowserCompatCallbackHandler(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 3;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageServiceStub + 91;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit ToggleMessage(StockPositionFragmentViewModel stockPositionFragmentViewModel, Boolean bool) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        if (!(!bool.booleanValue())) {
            int i2 = IPostMessageServiceStub + 77;
            IPostMessageService_Parcel = i2 % 128;
            if (i2 % 2 == 0) {
                stockPositionFragmentViewModel.WakelockPlusApiCodec.WakelockPlusApiCompanioncodec2();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            stockPositionFragmentViewModel.WakelockPlusApiCodec.WakelockPlusApiCompanioncodec2();
        } else {
            stockPositionFragmentViewModel.WakelockPlusApiCodec.WakelockPlusApiCodec();
        }
        Unit unit = Unit.INSTANCE;
        int i3 = IPostMessageServiceStub + 49;
        IPostMessageService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    private static final Unit ICustomTabsServiceStub(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 3;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        CrashReporter crashReporter = stockPositionFragmentViewModel.ICustomTabsServiceStub;
        Intrinsics.checkNotNull(th);
        crashReporter.ColorUtils(th, stockPositionFragmentViewModel.IEngagementSignalsCallback);
        Unit unit = Unit.INSTANCE;
        int i4 = IPostMessageService_Parcel + 113;
        IPostMessageServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object IEngagementSignalsCallback(Object[] objArr) {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 65;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -1883152907, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel}, iIsEnabledMessage2, 1883152931);
        int i4 = IPostMessageServiceStub + 23;
        IPostMessageService_Parcel = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IEngagementSignalsCallbackStub(Object[] objArr) {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 57;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        stockPositionFragmentViewModel.IEngagementSignalsCallback_Parcel();
        super.onStop();
        int i4 = IPostMessageService_Parcel + 11;
        IPostMessageServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private void IEngagementSignalsCallback_Parcel() {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 83;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.ColorUtilsCompanion();
            this.FlutterError.ColorUtilsCompanion();
        } else {
            this.IsEnabledMessage.ColorUtilsCompanion();
            this.FlutterError.ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private void IPostMessageServiceStubProxy() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        PublishSubject<Boolean> publishSubject = this.ICustomTabsServiceStubProxy;
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda68
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 41;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtils = StockPositionFragmentViewModel.ColorUtils(this.FlutterError, (Boolean) obj);
                int i5 = ColorUtils + 121;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 5 / 0;
                }
                return singleSourceColorUtils;
            }
        };
        Observable observableDistinctUntilChanged = publishSubject.switchMapSingle(new Function() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda69
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 105;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIEngagementSignalsCallbackStubProxy = StockPositionFragmentViewModel.IEngagementSignalsCallbackStubProxy(function1, obj);
                int i5 = ColorUtilsCompanion + 79;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceIEngagementSignalsCallbackStubProxy;
            }
        }).subscribeOn(this.ArtificialStackFrames).observeOn(this.ICustomTabsCallbackDefault).distinctUntilChanged();
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda70
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 31;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFragmentViewModel stockPositionFragmentViewModel = this.FlutterError;
                Boolean bool = (Boolean) obj;
                if (i4 == 0) {
                    return StockPositionFragmentViewModel.IsEnabledMessage(stockPositionFragmentViewModel, bool);
                }
                StockPositionFragmentViewModel.IsEnabledMessage(stockPositionFragmentViewModel, bool);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer consumer = new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda71
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 75;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    StockPositionFragmentViewModel.ICustomTabsServiceStubProxy(function12, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                StockPositionFragmentViewModel.ICustomTabsServiceStubProxy(function12, obj);
                int i4 = ColorUtils + 69;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda72
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 107;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.IsEnabledMessage, (Throwable) obj};
                Unit unit = (Unit) StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 1208854524, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -1208854520);
                int i5 = ColorUtilsCompanion + 75;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit;
                }
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableDistinctUntilChanged.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda73
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 53;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFragmentViewModel.ICustomTabsCallbackDefault(function13, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = IPostMessageServiceStub + 91;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final SingleSource AudioAttributesCompatParcelizer(Function1 function1, Object obj) {
        SingleSource singleSource;
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 79;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            singleSource = (SingleSource) function1.invoke(obj);
            int i3 = 99 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            singleSource = (SingleSource) function1.invoke(obj);
        }
        int i4 = IPostMessageService_Parcel + 35;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSource;
        }
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsCallbackDefault(Object[] objArr) {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 15;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
            Intrinsics.checkNotNullParameter(bool, "");
            return Single.just(bool).delay(3L, TimeUnit.SECONDS, stockPositionFragmentViewModel.ArtificialStackFrames);
        }
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        Intrinsics.checkNotNullParameter(bool, "");
        Single.just(bool).delay(3L, TimeUnit.SECONDS, stockPositionFragmentViewModel.ArtificialStackFrames);
        throw null;
    }

    private static final void write(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 61;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageServiceStub + 123;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 54 / 0;
        }
    }

    private static final void AudioAttributesImplApi21Parcelizer(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 61;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = IPostMessageService_Parcel + 13;
        IPostMessageServiceStub = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 91 / 0;
        }
    }

    private static final Unit WakelockPlusApiCompanion(StockPositionFragmentViewModel stockPositionFragmentViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 55;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        if (bool.booleanValue()) {
            int i4 = IPostMessageServiceStub + 103;
            IPostMessageService_Parcel = i4 % 128;
            if (i4 % 2 == 0) {
                stockPositionFragmentViewModel._BOUNDARY();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            stockPositionFragmentViewModel._BOUNDARY();
        } else {
            int iIsEnabledMessage = R.string.IsEnabledMessage();
            int iIsEnabledMessage2 = R.string.IsEnabledMessage();
            ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -1883152907, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel}, iIsEnabledMessage2, 1883152931);
            int i5 = IPostMessageService_Parcel + 117;
            IPostMessageServiceStub = i5 % 128;
            int i6 = i5 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final Unit ICustomTabsService_Parcel(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 125;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        CrashReporter crashReporter = stockPositionFragmentViewModel.ICustomTabsServiceStub;
        Intrinsics.checkNotNull(th);
        crashReporter.ColorUtils(th, stockPositionFragmentViewModel.IEngagementSignalsCallback);
        Unit unit = Unit.INSTANCE;
        int i4 = IPostMessageService_Parcel + 55;
        IPostMessageServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private void ITrustedWebActivityCallback() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.ColorUtilsCompanion;
        Observable<Boolean> observableObserveOn = this.ICustomTabsServiceDefault.debounce(1L, TimeUnit.SECONDS).subscribeOn(this.ArtificialStackFrames).observeOn(this.ICustomTabsCallbackDefault);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda51
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 15;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {this.IsEnabledMessageCompanion, (Boolean) obj};
                    throw null;
                }
                Object[] objArr2 = {this.IsEnabledMessageCompanion, (Boolean) obj};
                Unit unit = (Unit) StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 718989766, R.string.IsEnabledMessage(), objArr2, R.string.IsEnabledMessage(), -718989749);
                int i4 = ColorUtilsCompanion + 113;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableObserveOn.subscribe(new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda52
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 39;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFragmentViewModel.IPostMessageService(function1, obj);
                int i5 = IsEnabledMessage + 103;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 56 / 0;
                }
            }
        }));
        int i2 = IPostMessageServiceStub + 101;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void MediaBrowserCompatConnectionCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 11;
        IPostMessageServiceStub = i2 % 128;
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

    private static /* synthetic */ Object ICustomTabsService(Object[] objArr) {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        if (bool.booleanValue()) {
            int i2 = IPostMessageService_Parcel + 57;
            IPostMessageServiceStub = i2 % 128;
            int i3 = i2 % 2;
            stockPositionFragmentViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
            int iIsEnabledMessage = R.string.IsEnabledMessage();
            int iIsEnabledMessage2 = R.string.IsEnabledMessage();
            ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -1883152907, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel}, iIsEnabledMessage2, 1883152931);
        } else {
            if (stockPositionFragmentViewModel.ICustomTabsService()) {
                int i4 = IPostMessageServiceStub + 55;
                IPostMessageService_Parcel = i4 % 128;
                int i5 = i4 % 2;
                stockPositionFragmentViewModel.ICustomTabsServiceStubProxy();
                int i6 = IPostMessageServiceStub + 17;
                IPostMessageService_Parcel = i6 % 128;
                int i7 = i6 % 2;
            }
            stockPositionFragmentViewModel.IEngagementSignalsCallback_Parcel();
        }
        return Unit.INSTANCE;
    }

    private final boolean CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 107;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        if (!(!this.ICustomTabsService_Parcel.IsEnabledMessage("stocks_remove_tabs"))) {
            return false;
        }
        boolean z = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i4 = IPostMessageServiceStub + 57;
        IPostMessageService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ICustomTabsServiceDefault(java.lang.Object[] r5) {
        /*
            r0 = 0
            r5 = r5[r0]
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel r5 = (br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel) r5
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageServiceStub
            int r2 = r2 + 123
            int r3 = r2 % 128
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageService_Parcel = r3
            int r2 = r2 % r1
            r3 = 0
            if (r2 != 0) goto L1e
            boolean r2 = r5.CoroutineDebuggingKt()
            r4 = 73
            int r4 = r4 / r0
            if (r2 != 0) goto L43
            goto L27
        L1e:
            boolean r2 = r5.CoroutineDebuggingKt()
            r4 = 1
            r2 = r2 ^ r4
            if (r2 == r4) goto L27
            goto L43
        L27:
            boolean r2 = r5.ICustomTabsService()
            if (r2 == 0) goto L43
            int r0 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageServiceStub
            int r0 = r0 + 91
            int r2 = r0 % 128
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageService_Parcel = r2
            int r0 = r0 % r1
            if (r0 == 0) goto L3c
            r5.ICustomTabsCallbackStub()
            return r3
        L3c:
            r5.ICustomTabsCallbackStub()
            r3.hashCode()
            throw r3
        L43:
            boolean r2 = r5.CoroutineDebuggingKt()
            if (r2 != 0) goto L64
            int r2 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageService_Parcel
            int r2 = r2 + 111
            int r4 = r2 % 128
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageServiceStub = r4
            int r2 = r2 % r1
            if (r2 == 0) goto L5e
            r5.IEngagementSignalsCallbackStub()
            r5.IEngagementSignalsCallbackStubProxy()
            r5 = 68
            int r5 = r5 / r0
            goto L64
        L5e:
            r5.IEngagementSignalsCallbackStub()
            r5.IEngagementSignalsCallbackStubProxy()
        L64:
            int r5 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageServiceStub
            int r5 = r5 + 71
            int r0 = r5 % 128
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageService_Parcel = r0
            int r5 = r5 % r1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.ICustomTabsServiceDefault(java.lang.Object[]):java.lang.Object");
    }

    private void IEngagementSignalsCallbackStubProxy() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<ConnectionResult> singleFlutterError = this.WakelockPlusApiCodec.FlutterError();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda26
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 105;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitToggleMessage = StockPositionFragmentViewModel.ToggleMessage(this.FlutterError);
                int i5 = ColorUtils + 3;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitToggleMessage;
                }
                throw null;
            }
        };
        Single<ConnectionResult> singleObserveOn = singleFlutterError.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda27
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 99;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFragmentViewModel.ToggleMessageCompanion(function1, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        }).doFinally(new Action() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda28
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 53;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFragmentViewModel.IsEnabledMessage();
                int i5 = ColorUtilsCompanion + 93;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        }).subscribeOn(this.ArtificialStackFrames).observeOn(this.ICustomTabsCallbackDefault);
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda29
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                int i2 = 2 % 2;
                int i3 = FlutterError + 1;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {this.IsEnabledMessageCompanion, (ConnectionResult) obj};
                    unit = (Unit) StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 1734087914, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -1734087883);
                    int i4 = 84 / 0;
                } else {
                    Object[] objArr2 = {this.IsEnabledMessageCompanion, (ConnectionResult) obj};
                    unit = (Unit) StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 1734087914, R.string.IsEnabledMessage(), objArr2, R.string.IsEnabledMessage(), -1734087883);
                }
                int i5 = FlutterError + 111;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        };
        Consumer<? super ConnectionResult> consumer = new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda30
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 33;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    StockPositionFragmentViewModel.Messages_gKt(function12, obj);
                } else {
                    StockPositionFragmentViewModel.Messages_gKt(function12, obj);
                    int i4 = 2 / 0;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda31
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 67;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockPositionFragmentViewModel.ColorUtils(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = ColorUtils + 41;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda32
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 67;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFragmentViewModel.WakelockPlusApiCompanion(function13, obj);
                int i5 = ColorUtils + 109;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 45 / 0;
                }
            }
        }));
        int i2 = IPostMessageServiceStub + 109;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ITrustedWebActivityCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 51;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 69 / 0;
        }
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(StockPositionFragmentViewModel stockPositionFragmentViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 3;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        if (stockPositionFragmentViewModel.IEngagementSignalsCallbackDefault) {
            int i4 = IPostMessageService_Parcel + 101;
            IPostMessageServiceStub = i4 % 128;
            if (i4 % 2 != 0) {
                stockPositionFragmentViewModel.ICustomTabsCallbackStubProxy.postValue(StockPositionFragmentViewFlipperState.Loading.INSTANCE);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            stockPositionFragmentViewModel.ICustomTabsCallbackStubProxy.postValue(StockPositionFragmentViewFlipperState.Loading.INSTANCE);
        }
        stockPositionFragmentViewModel.IEngagementSignalsCallbackStub.postValue(new StockPositionState.Connecting(stockPositionFragmentViewModel.IPostMessageServiceDefault()));
        return Unit.INSTANCE;
    }

    private static final void IPostMessageServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 25;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit FlutterError(StockPositionFragmentViewModel stockPositionFragmentViewModel, ConnectionResult connectionResult) {
        StockPositionState.Connected connected;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        SingleLiveEvent<StockPositionState> singleLiveEvent = stockPositionFragmentViewModel.IEngagementSignalsCallbackStub;
        if (stockPositionFragmentViewModel.ICustomTabsService_Parcel._CREATION()) {
            connected = new StockPositionState.Connected(connectionResult.getServerName());
            int i2 = IPostMessageService_Parcel + 57;
            IPostMessageServiceStub = i2 % 128;
            int i3 = i2 % 2;
        } else {
            StockPositionState.Connected connected2 = new StockPositionState.Connected("");
            int i4 = IPostMessageService_Parcel + 53;
            IPostMessageServiceStub = i4 % 128;
            int i5 = i4 % 2;
            connected = connected2;
        }
        singleLiveEvent.setValue(connected);
        if (!stockPositionFragmentViewModel.ICustomTabsService()) {
            int i6 = IPostMessageServiceStub + 55;
            IPostMessageService_Parcel = i6 % 128;
            if (i6 % 2 == 0) {
                stockPositionFragmentViewModel.ICustomTabsCallback_Parcel();
                throw null;
            }
            stockPositionFragmentViewModel.ICustomTabsCallback_Parcel();
        } else {
            stockPositionFragmentViewModel.ICustomTabsService_Parcel();
        }
        return Unit.INSTANCE;
    }

    private static final void ITrustedWebActivityCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 103;
        IPostMessageService_Parcel = i2 % 128;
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

    private static final Unit ICustomTabsCallback(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 39;
        IPostMessageServiceStub = i2 % 128;
        Object obj = null;
        String str = "";
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
            stockPositionFragmentViewModel.ICustomTabsService_Parcel._CREATION();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        if (stockPositionFragmentViewModel.ICustomTabsService_Parcel._CREATION()) {
            SingleLiveEvent<StockPositionState> singleLiveEvent = stockPositionFragmentViewModel.IEngagementSignalsCallbackStub;
            String message = th.getMessage();
            if (message == null) {
                int i3 = IPostMessageServiceStub + 57;
                IPostMessageService_Parcel = i3 % 128;
                if (i3 % 2 == 0) {
                    obj.hashCode();
                    throw null;
                }
            } else {
                str = message;
            }
            singleLiveEvent.setValue(new StockPositionState.ConnectionError(str));
        }
        stockPositionFragmentViewModel.ICustomTabsServiceStub.ColorUtils(new StockPositionConnectionException("Error on connect", th), stockPositionFragmentViewModel.IEngagementSignalsCallback);
        Unit unit = Unit.INSTANCE;
        int i4 = IPostMessageServiceStub + 53;
        IPostMessageService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private void IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 43;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion.ColorUtils(str);
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -1883152907, R.string.IsEnabledMessage(), new Object[]{this}, iIsEnabledMessage2, 1883152931);
        int i4 = IPostMessageServiceStub + 7;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final void MediaBrowserCompatApi21Impl(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 89;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageServiceStub + 51;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 85 / 0;
        }
    }

    private static final void AudioAttributesImplBaseParcelizer(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 57;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageService_Parcel + 23;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit WakelockPlusApiCodec(StockPositionFragmentViewModel stockPositionFragmentViewModel, List list) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 31;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        Intrinsics.checkNotNull(list);
        stockPositionFragmentViewModel.FlutterError((List<StockPosition>) list);
        Unit unit = Unit.INSTANCE;
        int i4 = IPostMessageService_Parcel + 77;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IEngagementSignalsCallbackDefault(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 97;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        stockPositionFragmentViewModel.FlutterError(th);
        if (stockPositionFragmentViewModel.ICustomTabsService_Parcel._CREATION()) {
            int i4 = IPostMessageServiceStub + 5;
            IPostMessageService_Parcel = i4 % 128;
            if (i4 % 2 == 0) {
                SingleLiveEvent<StockPositionState> singleLiveEvent = stockPositionFragmentViewModel.IEngagementSignalsCallbackStub;
                th.getMessage();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            SingleLiveEvent<StockPositionState> singleLiveEvent2 = stockPositionFragmentViewModel.IEngagementSignalsCallbackStub;
            String message = th.getMessage();
            singleLiveEvent2.setValue(new StockPositionState.ConnectionError(message != null ? message : ""));
        }
        stockPositionFragmentViewModel.ICustomTabsServiceStub.ColorUtils(new StockPositionPublicationException("Error on registerPublication", th), stockPositionFragmentViewModel.IEngagementSignalsCallback);
        return Unit.INSTANCE;
    }

    private final void ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        this.FlutterError.ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = this.FlutterError;
        Flowable<List<StockPosition>> flowableObserveOn = this.WakelockPlusApiCodec.IsEnabledMessage(this.ArtificialStackFrames).subscribeOn(this.ArtificialStackFrames).observeOn(this.ICustomTabsCallbackDefault);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda42
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 87;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitWakelockPlusApi = StockPositionFragmentViewModel.WakelockPlusApi(this.IsEnabledMessage, (List) obj);
                if (i4 == 0) {
                    int i5 = 3 / 0;
                }
                return unitWakelockPlusApi;
            }
        };
        Consumer<? super List<StockPosition>> consumer = new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda43
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 79;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    StockPositionFragmentViewModel.ICustomTabsService_Parcel(function1, obj);
                    obj2.hashCode();
                    throw null;
                }
                StockPositionFragmentViewModel.ICustomTabsService_Parcel(function1, obj);
                int i4 = IsEnabledMessage + 117;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return;
                }
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda45
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 57;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFragmentViewModel stockPositionFragmentViewModel = this.FlutterError;
                Throwable th = (Throwable) obj;
                if (i4 == 0) {
                    return StockPositionFragmentViewModel.IsEnabledMessage(stockPositionFragmentViewModel, th);
                }
                Unit unitIsEnabledMessage = StockPositionFragmentViewModel.IsEnabledMessage(stockPositionFragmentViewModel, th);
                int i5 = 35 / 0;
                return unitIsEnabledMessage;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda46
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 111;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFragmentViewModel.ITrustedWebActivityCallback(function12, obj);
                int i5 = IsEnabledMessageCompanion + 19;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 68 / 0;
                }
            }
        }));
        if (!(!ICustomTabsService())) {
            return;
        }
        int i2 = IPostMessageServiceStub + 65;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallbackStubProxy();
        int i4 = IPostMessageService_Parcel + 69;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 4 % 5;
        }
    }

    private final void ICustomTabsCallbackStub() {
        int i = 2 % 2;
        getCompositeDisposable().ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<List<StockCustodyResponse>> singleSubscribeOn = this.WakelockPlusApiCodec.ColorUtils().observeOn(this.ICustomTabsCallbackDefault).subscribeOn(this.ArtificialStackFrames);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda34
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 115;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFragmentViewModel stockPositionFragmentViewModel = this.IsEnabledMessageCompanion;
                List list = (List) obj;
                if (i4 == 0) {
                    return StockPositionFragmentViewModel.FlutterError(stockPositionFragmentViewModel, list);
                }
                StockPositionFragmentViewModel.FlutterError(stockPositionFragmentViewModel, list);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super List<StockCustodyResponse>> consumer = new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda35
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 51;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    StockPositionFragmentViewModel.ICustomTabsCallback(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                StockPositionFragmentViewModel.ICustomTabsCallback(function1, obj);
                int i4 = FlutterError + 117;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda36
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 71;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitToggleMessageCompanion = StockPositionFragmentViewModel.ToggleMessageCompanion(this.ColorUtils, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 51;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitToggleMessageCompanion;
                }
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleSubscribeOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda37
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 45;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {function12, obj};
                StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 1999765426, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -1999765423);
                int i5 = FlutterError + 37;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = IPostMessageServiceStub + 43;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void INotificationSideChannel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 69;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageServiceStub + 3;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 91 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0051, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0052, code lost:
    
        r1 = new java.util.ArrayList();
        kotlin.jvm.internal.Intrinsics.checkNotNull(r11);
        r11 = r11.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0066, code lost:
    
        if (r11.hasNext() == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0068, code lost:
    
        r2 = ((br.com.xpinc.stock.exchange.domain.model.StockCustodyResponse) r11.next()).getSymbol();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0072, code lost:
    
        if (r2 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        r3 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageServiceStub + 15;
        br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageService_Parcel = r3 % 128;
        r3 = r3 % 2;
        r1.add(r2);
        r2 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageService_Parcel + 87;
        br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageServiceStub = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x008a, code lost:
    
        r10.ColorUtils(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008f, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001d, code lost:
    
        if (r11.isEmpty() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r11.isEmpty() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002b, code lost:
    
        r7 = new java.lang.Object[]{r10, kotlin.collections.CollectionsKt.emptyList()};
        ColorUtilsCompanion(br.com.xpinc.widgets.tabbar.R.string.IsEnabledMessage(), br.com.xpinc.widgets.tabbar.R.string.IsEnabledMessage(), -1259996036, br.com.xpinc.widgets.tabbar.R.string.IsEnabledMessage(), r7, br.com.xpinc.widgets.tabbar.R.string.IsEnabledMessage(), 1259996049);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit Messages_gKt(br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel r10, java.util.List r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageServiceStub
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageService_Parcel = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            r10.ICustomTabsCallback = r11
            boolean r1 = r11.isEmpty()
            r3 = 74
            int r3 = r3 / r2
            if (r1 == 0) goto L52
            goto L2b
        L20:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            r10.ICustomTabsCallback = r11
            boolean r1 = r11.isEmpty()
            if (r1 == 0) goto L52
        L2b:
            java.util.List r11 = kotlin.collections.CollectionsKt.emptyList()
            java.lang.Object[] r7 = new java.lang.Object[r0]
            r7[r2] = r10
            r10 = 1
            r7[r10] = r11
            int r3 = br.com.xpinc.widgets.tabbar.R.string.IsEnabledMessage()
            int r8 = br.com.xpinc.widgets.tabbar.R.string.IsEnabledMessage()
            int r6 = br.com.xpinc.widgets.tabbar.R.string.IsEnabledMessage()
            int r4 = br.com.xpinc.widgets.tabbar.R.string.IsEnabledMessage()
            r5 = -1259996036(0xffffffffb4e5fc7c, float:-4.283828E-7)
            r9 = 1259996049(0x4b1a0391, float:1.0093457E7)
            ColorUtilsCompanion(r3, r4, r5, r6, r7, r8, r9)
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L52:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
        L62:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto L8a
            java.lang.Object r2 = r11.next()
            br.com.xpinc.stock.exchange.domain.model.StockCustodyResponse r2 = (br.com.xpinc.stock.exchange.domain.model.StockCustodyResponse) r2
            java.lang.String r2 = r2.getSymbol()
            if (r2 == 0) goto L62
            int r3 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageServiceStub
            int r3 = r3 + 15
            int r4 = r3 % 128
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageService_Parcel = r4
            int r3 = r3 % r0
            r1.add(r2)
            int r2 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageService_Parcel
            int r2 = r2 + 87
            int r3 = r2 % 128
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageServiceStub = r3
            int r2 = r2 % r0
            goto L62
        L8a:
            r10.ColorUtils(r1)
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.Messages_gKt(br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel, java.util.List):kotlin.Unit");
    }

    private static /* synthetic */ Object ICustomTabsCallbackStub(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 47;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageService_Parcel + 25;
        IPostMessageServiceStub = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static final Unit ICustomTabsCallbackStub(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        stockPositionFragmentViewModel.FlutterError(th);
        stockPositionFragmentViewModel.IPostMessageServiceDefault.setValue(stockPositionFragmentViewModel.WakelockPlusApiCodec.WakelockPlusApi());
        stockPositionFragmentViewModel.ICustomTabsServiceStub.ColorUtils(new StockPositionCustodyQuoteException("Error on getPositionCustodyBff", th), stockPositionFragmentViewModel.IEngagementSignalsCallback);
        if (!(!stockPositionFragmentViewModel.ICustomTabsService_Parcel._CREATION())) {
            int i2 = IPostMessageServiceStub + 3;
            IPostMessageService_Parcel = i2 % 128;
            if (i2 % 2 == 0) {
                SingleLiveEvent<StockPositionState> singleLiveEvent = stockPositionFragmentViewModel.IEngagementSignalsCallbackStub;
                th.getMessage();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            SingleLiveEvent<StockPositionState> singleLiveEvent2 = stockPositionFragmentViewModel.IEngagementSignalsCallbackStub;
            String message = th.getMessage();
            if (message == null) {
                int i3 = IPostMessageService_Parcel + 49;
                IPostMessageServiceStub = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 4 / 5;
                }
            } else {
                str = message;
            }
            singleLiveEvent2.setValue(new StockPositionState.ConnectionError(str));
        }
        stockPositionFragmentViewModel.IEngagementSignalsCallbackStubProxy.setValue(Boolean.FALSE);
        if (th instanceof UnauthorizedException) {
            stockPositionFragmentViewModel.IEngagementSignalsCallbackStub.setValue(StockPositionState.RedirectToLogin.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    private final void ColorUtils(List<String> list) {
        int i = 2 % 2;
        getCompositeDisposable().ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<List<SecurityListResponse>> singleObserveOn = this.WakelockPlusApiCodec.IsEnabledMessage(list).subscribeOn(this.ArtificialStackFrames).observeOn(this.ICustomTabsCallbackDefault);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 95;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    StockPositionFragmentViewModel.IsEnabledMessage(this.ColorUtilsCompanion, (List) obj);
                    throw null;
                }
                Unit unitIsEnabledMessage = StockPositionFragmentViewModel.IsEnabledMessage(this.ColorUtilsCompanion, (List) obj);
                int i4 = ColorUtils + 31;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessage;
            }
        };
        Consumer<? super List<SecurityListResponse>> consumer = new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda8
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 15;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    StockPositionFragmentViewModel.WakelockPlusApiCodec(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                StockPositionFragmentViewModel.WakelockPlusApiCodec(function1, obj);
                int i4 = IsEnabledMessageCompanion + 119;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 18 / 0;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda9
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 65;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StockPositionFragmentViewModel.ColorUtilsCompanion(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 57;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda10
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 7;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    StockPositionFragmentViewModel.CoroutineDebuggingKt(function12, obj);
                    int i4 = 89 / 0;
                } else {
                    StockPositionFragmentViewModel.CoroutineDebuggingKt(function12, obj);
                }
                int i5 = ColorUtils + 27;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 41 / 0;
                }
            }
        }));
        int i2 = IPostMessageServiceStub + 17;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void INotificationSideChannel_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 119;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 15 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = IPostMessageServiceStub + 103;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 84 / 0;
        }
    }

    private static final Unit ArtificialStackFrames(StockPositionFragmentViewModel stockPositionFragmentViewModel, List list) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 21;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
            Intrinsics.checkNotNull(list);
            stockPositionFragmentViewModel.ColorUtilsCompanion((List<SecurityListResponse>) list);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        Intrinsics.checkNotNull(list);
        stockPositionFragmentViewModel.ColorUtilsCompanion((List<SecurityListResponse>) list);
        int i3 = 25 / 0;
        return Unit.INSTANCE;
    }

    private static final void RemoteActionCompatParcelizer(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 79;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageService_Parcel + 101;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit ICustomTabsCallbackStubProxy(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        stockPositionFragmentViewModel.FlutterError(th);
        stockPositionFragmentViewModel.IPostMessageServiceDefault.setValue(stockPositionFragmentViewModel.WakelockPlusApiCodec.WakelockPlusApi());
        stockPositionFragmentViewModel.ICustomTabsServiceStub.ColorUtils(new StockPositionCustodyQuoteException("Error on getSecurityList", th), stockPositionFragmentViewModel.IEngagementSignalsCallback);
        if (stockPositionFragmentViewModel.ICustomTabsService_Parcel._CREATION()) {
            int i2 = IPostMessageServiceStub + 57;
            IPostMessageService_Parcel = i2 % 128;
            int i3 = i2 % 2;
            SingleLiveEvent<StockPositionState> singleLiveEvent = stockPositionFragmentViewModel.IEngagementSignalsCallbackStub;
            String message = th.getMessage();
            singleLiveEvent.setValue(new StockPositionState.ConnectionError(message != null ? message : ""));
        }
        stockPositionFragmentViewModel.IEngagementSignalsCallbackStubProxy.setValue(Boolean.FALSE);
        Unit unit = Unit.INSTANCE;
        int i4 = IPostMessageServiceStub + 73;
        IPostMessageService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ColorUtilsCompanion(List<SecurityListResponse> list) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 101;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        getCompositeDisposable().ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        StockPositionInteractor stockPositionInteractor = this.WakelockPlusApiCodec;
        List<StockCustodyResponse> list2 = this.ICustomTabsCallback;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = IPostMessageServiceStub + 27;
            IPostMessageService_Parcel = i4 % 128;
            int i5 = i4 % 2;
            list2 = null;
        }
        Single<List<StockPosition>> singleObserveOn = stockPositionInteractor.FlutterError(CollectionsKt.toList(list2), list).subscribeOn(this.ArtificialStackFrames).observeOn(this.ICustomTabsCallbackDefault);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda19
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 21;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                StockPositionFragmentViewModel stockPositionFragmentViewModel = this.IsEnabledMessageCompanion;
                if (i8 == 0) {
                    return StockPositionFragmentViewModel.IsEnabledMessageCompanion(stockPositionFragmentViewModel);
                }
                StockPositionFragmentViewModel.IsEnabledMessageCompanion(stockPositionFragmentViewModel);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<List<StockPosition>> singleDoOnSuccess = singleObserveOn.doOnSuccess(new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda20
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 35;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                StockPositionFragmentViewModel.IEngagementSignalsCallback_Parcel(function1, obj);
                int i9 = IsEnabledMessage + 19;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda21
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 105;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                Object[] objArr = {this.FlutterError, (List) obj};
                Unit unit = (Unit) StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -1247672533, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), 1247672554);
                int i9 = ColorUtils + 23;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                return unit;
            }
        };
        Consumer<? super List<StockPosition>> consumer = new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda23
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 3;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                StockPositionFragmentViewModel.IEngagementSignalsCallbackDefault(function12, obj);
                int i9 = IsEnabledMessageCompanion + 103;
                IsEnabledMessage = i9 % 128;
                if (i9 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda24
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 51;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    StockPositionFragmentViewModel.ArtificialStackFrames(this.ColorUtils, (Throwable) obj);
                    throw null;
                }
                Unit unitArtificialStackFrames = StockPositionFragmentViewModel.ArtificialStackFrames(this.ColorUtils, (Throwable) obj);
                int i8 = ColorUtilsCompanion + 57;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                return unitArtificialStackFrames;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSuccess.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda25
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 123;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    StockPositionFragmentViewModel.ICustomTabsService(function13, obj);
                    int i8 = 99 / 0;
                } else {
                    StockPositionFragmentViewModel.ICustomTabsService(function13, obj);
                }
                int i9 = IsEnabledMessage + 31;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    throw null;
                }
            }
        }));
    }

    private static final void INotificationSideChannelStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 51;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = IPostMessageServiceStub + 65;
        IPostMessageService_Parcel = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ICustomTabsCallback(StockPositionFragmentViewModel stockPositionFragmentViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 35;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -1404067712, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel}, iIsEnabledMessage2, 1404067747);
        stockPositionFragmentViewModel.IEngagementSignalsCallbackStub();
        stockPositionFragmentViewModel.IEngagementSignalsCallbackStubProxy();
        Unit unit = Unit.INSTANCE;
        int i4 = IPostMessageService_Parcel + 73;
        IPostMessageServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ICustomTabsCallbackStubProxy(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 39;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageServiceStub + 5;
        IPostMessageService_Parcel = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(StockPositionFragmentViewModel stockPositionFragmentViewModel, List list) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 13;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
            Intrinsics.checkNotNull(list);
            int iIsEnabledMessage = R.string.IsEnabledMessage();
            int iIsEnabledMessage2 = R.string.IsEnabledMessage();
            ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -1259996036, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel, list}, iIsEnabledMessage2, 1259996049);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        Intrinsics.checkNotNull(list);
        int iIsEnabledMessage3 = R.string.IsEnabledMessage();
        int iIsEnabledMessage4 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage3, R.string.IsEnabledMessage(), -1259996036, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel, list}, iIsEnabledMessage4, 1259996049);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final void IconCompatParcelizer(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 47;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit ICustomTabsServiceDefault(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        stockPositionFragmentViewModel.FlutterError(th);
        stockPositionFragmentViewModel.IPostMessageServiceDefault.setValue(stockPositionFragmentViewModel.WakelockPlusApiCodec.WakelockPlusApi());
        stockPositionFragmentViewModel.ICustomTabsServiceStub.ColorUtils(new StockPositionCustodyQuoteException("Error on populatePositionWithSnapshot", th), stockPositionFragmentViewModel.IEngagementSignalsCallback);
        if (stockPositionFragmentViewModel.ICustomTabsService_Parcel._CREATION()) {
            SingleLiveEvent<StockPositionState> singleLiveEvent = stockPositionFragmentViewModel.IEngagementSignalsCallbackStub;
            String message = th.getMessage();
            singleLiveEvent.setValue(new StockPositionState.ConnectionError(message != null ? message : ""));
            int i2 = IPostMessageServiceStub + 45;
            IPostMessageService_Parcel = i2 % 128;
            int i3 = i2 % 2;
        }
        stockPositionFragmentViewModel.IEngagementSignalsCallbackStubProxy.setValue(Boolean.FALSE);
        Unit unit = Unit.INSTANCE;
        int i4 = IPostMessageService_Parcel + 59;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        List<StockPosition> list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 55;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        stockPositionFragmentViewModel.IEngagementSignalsCallbackDefault = false;
        stockPositionFragmentViewModel.ICustomTabsCallbackStubProxy.postValue(StockPositionFragmentViewFlipperState.Success.INSTANCE);
        stockPositionFragmentViewModel._CREATION.clear();
        stockPositionFragmentViewModel._CREATION.addAll(list);
        stockPositionFragmentViewModel.FlutterError(list);
        int i4 = IPostMessageService_Parcel + 61;
        IPostMessageServiceStub = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private final void ICustomTabsService_Parcel() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Maybe<List<Quote>> maybeRetry = this.WakelockPlusApiCodec.FlutterError(this._CREATION).subscribeOn(this.ArtificialStackFrames).observeOn(this.ICustomTabsCallbackDefault).retry(3L);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 43;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitMessages_gKt = StockPositionFragmentViewModel.Messages_gKt(this.IsEnabledMessageCompanion);
                int i5 = ColorUtils + 45;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitMessages_gKt;
            }
        };
        Maybe<List<Quote>> maybeDoOnSuccess = maybeRetry.doOnSuccess(new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 95;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFragmentViewModel.ColorUtilsCompanion(function1, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda22
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitWakelockPlusApiCompanion;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 121;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    unitWakelockPlusApiCompanion = StockPositionFragmentViewModel.WakelockPlusApiCompanion(this.FlutterError, (Throwable) obj);
                    int i4 = 26 / 0;
                } else {
                    unitWakelockPlusApiCompanion = StockPositionFragmentViewModel.WakelockPlusApiCompanion(this.FlutterError, (Throwable) obj);
                }
                int i5 = IsEnabledMessage + 35;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitWakelockPlusApiCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(maybeDoOnSuccess.doOnError(new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda33
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 49;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    StockPositionFragmentViewModel._CREATION(function12, obj);
                    throw null;
                }
                StockPositionFragmentViewModel._CREATION(function12, obj);
                int i4 = IsEnabledMessage + 3;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }).subscribe());
        int i2 = IPostMessageService_Parcel + 95;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 123;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageService_Parcel + 43;
        IPostMessageServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final Unit ICustomTabsCallbackDefault(StockPositionFragmentViewModel stockPositionFragmentViewModel) {
        Unit unit;
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 9;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
            stockPositionFragmentViewModel.ICustomTabsCallback_Parcel();
            unit = Unit.INSTANCE;
            int i3 = 3 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
            stockPositionFragmentViewModel.ICustomTabsCallback_Parcel();
            unit = Unit.INSTANCE;
        }
        int i4 = IPostMessageServiceStub + 83;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 22 / 0;
        }
        return unit;
    }

    private static final void MediaBrowserCompatCustomActionCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 37;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageServiceStub + 21;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 30 / 0;
        }
    }

    private static final Unit ICustomTabsServiceStubProxy(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 97;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
            Intrinsics.checkNotNull(th);
            int iIsEnabledMessage = R.string.IsEnabledMessage();
            int iIsEnabledMessage2 = R.string.IsEnabledMessage();
            ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -2005673158, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel, th, "subscribeQuoteSignalR"}, iIsEnabledMessage2, 2005673160);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        Intrinsics.checkNotNull(th);
        int iIsEnabledMessage3 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage3, R.string.IsEnabledMessage(), -2005673158, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel, th, "subscribeQuoteSignalR"}, R.string.IsEnabledMessage(), 2005673160);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        String str = (String) objArr[2];
        int i = 2 % 2;
        CrashReporter crashReporter = stockPositionFragmentViewModel.ICustomTabsServiceStub;
        StringBuilder sb = new StringBuilder("Error on ");
        sb.append(str);
        crashReporter.ColorUtils(new StockPositionCustodyQuoteException(sb.toString(), th), stockPositionFragmentViewModel.IEngagementSignalsCallback);
        if (stockPositionFragmentViewModel.ICustomTabsService_Parcel._CREATION()) {
            int i2 = IPostMessageServiceStub + 5;
            IPostMessageService_Parcel = i2 % 128;
            int i3 = i2 % 2;
            SingleLiveEvent<StockPositionState> singleLiveEvent = stockPositionFragmentViewModel.IEngagementSignalsCallbackStub;
            String message = th.getMessage();
            if (message == null) {
                int i4 = IPostMessageServiceStub + 51;
                IPostMessageService_Parcel = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
                message = "";
            }
            singleLiveEvent.setValue(new StockPositionState.ConnectionError(message));
            int i5 = IPostMessageService_Parcel + 83;
            IPostMessageServiceStub = i5 % 128;
            int i6 = i5 % 2;
        }
        return null;
    }

    private final void ICustomTabsServiceStubProxy() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Completable completableObserveOn = this.WakelockPlusApiCodec.ICustomTabsCallback().subscribeOn(this.ArtificialStackFrames).observeOn(this.ICustomTabsCallbackDefault);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda44
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 51;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    StockPositionFragmentViewModel.WakelockPlusApiCodec(this.ColorUtilsCompanion, (Throwable) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitWakelockPlusApiCodec = StockPositionFragmentViewModel.WakelockPlusApiCodec(this.ColorUtilsCompanion, (Throwable) obj);
                int i4 = FlutterError + 51;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitWakelockPlusApiCodec;
                }
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(completableObserveOn.doOnError(new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda55
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 57;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFragmentViewModel.ICustomTabsServiceStub(function1, obj);
                if (i4 != 0) {
                    throw null;
                }
            }
        }).subscribe());
        int i2 = IPostMessageService_Parcel + 17;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void MediaBrowserCompatConnectionCallbackConnectionCallbackInternal(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 111;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 40 / 0;
        }
    }

    private static final Unit IEngagementSignalsCallback(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 25;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
            Intrinsics.checkNotNull(th);
            int iIsEnabledMessage = R.string.IsEnabledMessage();
            ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -2005673158, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel, th, "unSubscribeQuoteSignalR"}, R.string.IsEnabledMessage(), 2005673160);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        Intrinsics.checkNotNull(th);
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        int iIsEnabledMessage3 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage2, R.string.IsEnabledMessage(), -2005673158, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel, th, "unSubscribeQuoteSignalR"}, iIsEnabledMessage3, 2005673160);
        Unit unit2 = Unit.INSTANCE;
        int i3 = IPostMessageServiceStub + 59;
        IPostMessageService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static /* synthetic */ Object IPostMessageService(Object[] objArr) {
        final StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        int i = 2 % 2;
        stockPositionFragmentViewModel.getCompositeDisposable().ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = stockPositionFragmentViewModel.getCompositeDisposable();
        Flowable<StockPositionSSEStateConnection> flowableRetry = stockPositionFragmentViewModel.WakelockPlusApiCodec.CoroutineDebuggingKt().subscribeOn(stockPositionFragmentViewModel.ArtificialStackFrames).observeOn(stockPositionFragmentViewModel.ICustomTabsCallbackDefault).retry(3L);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda38
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 61;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr2 = {this.IsEnabledMessage, (StockPositionSSEStateConnection) obj};
                    return (Unit) StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 524013708, R.string.IsEnabledMessage(), objArr2, R.string.IsEnabledMessage(), -524013697);
                }
                Object[] objArr3 = {this.IsEnabledMessage, (StockPositionSSEStateConnection) obj};
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super StockPositionSSEStateConnection> consumer = new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda39
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 63;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    StockPositionFragmentViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                StockPositionFragmentViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
                int i4 = ColorUtils + 29;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 25 / 0;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda40
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 23;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFragmentViewModel stockPositionFragmentViewModel2 = this.ColorUtilsCompanion;
                Throwable th = (Throwable) obj;
                if (i4 != 0) {
                    return StockPositionFragmentViewModel.ToggleMessage(stockPositionFragmentViewModel2, th);
                }
                StockPositionFragmentViewModel.ToggleMessage(stockPositionFragmentViewModel2, th);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableRetry.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda41
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 61;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr2 = {function12, obj};
                StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 2094304637, R.string.IsEnabledMessage(), objArr2, R.string.IsEnabledMessage(), -2094304599);
                int i5 = IsEnabledMessageCompanion + 47;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = IPostMessageService_Parcel + 67;
        IPostMessageServiceStub = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static final void MediaBrowserCompatConnectionCallbackConnectionCallbackApi21(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 85;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageService_Parcel + 125;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(StockPositionFragmentViewModel stockPositionFragmentViewModel, StockPositionSSEStateConnection stockPositionSSEStateConnection) throws Throwable {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        if (stockPositionSSEStateConnection instanceof StockPositionSSEStateConnection.UpdateCustody) {
            int i2 = IPostMessageServiceStub + 19;
            IPostMessageService_Parcel = i2 % 128;
            if (i2 % 2 == 0) {
                StockPositionSSEStateConnection.UpdateCustody updateCustody = (StockPositionSSEStateConnection.UpdateCustody) stockPositionSSEStateConnection;
                stockPositionFragmentViewModel.IsEnabledMessage(updateCustody, stockPositionFragmentViewModel.ColorUtilsCompanion(updateCustody));
                stockPositionFragmentViewModel.ICustomTabsCallback();
                int i3 = 21 / 0;
            } else {
                StockPositionSSEStateConnection.UpdateCustody updateCustody2 = (StockPositionSSEStateConnection.UpdateCustody) stockPositionSSEStateConnection;
                stockPositionFragmentViewModel.IsEnabledMessage(updateCustody2, stockPositionFragmentViewModel.ColorUtilsCompanion(updateCustody2));
                stockPositionFragmentViewModel.ICustomTabsCallback();
            }
        } else if (!(!(stockPositionSSEStateConnection instanceof StockPositionSSEStateConnection.Connected))) {
            int i4 = IPostMessageServiceStub + 121;
            IPostMessageService_Parcel = i4 % 128;
            int i5 = i4 % 2;
            ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 208982382, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel, (StockPositionSSEStateConnection.Connected) stockPositionSSEStateConnection}, R.string.IsEnabledMessage(), -208982374);
        } else if (stockPositionSSEStateConnection instanceof StockPositionSSEStateConnection.Error) {
            throw ((StockPositionSSEStateConnection.Error) stockPositionSSEStateConnection).FlutterError();
        }
        return Unit.INSTANCE;
    }

    private static final void MediaBrowserCompatCustomActionResultReceiver(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 103;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 25 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = IPostMessageService_Parcel + 55;
        IPostMessageServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IEngagementSignalsCallback_Parcel(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        stockPositionFragmentViewModel.ICustomTabsServiceStub.ColorUtils(new StockPositionCustodyQuoteException("Error on updatedPositionSSE", th), stockPositionFragmentViewModel.IEngagementSignalsCallback);
        if (stockPositionFragmentViewModel.ICustomTabsService_Parcel._CREATION()) {
            SingleLiveEvent<StockPositionState> singleLiveEvent = stockPositionFragmentViewModel.IEngagementSignalsCallbackStub;
            String message = th.getMessage();
            singleLiveEvent.setValue(new StockPositionState.ConnectionError(message != null ? message : ""));
            int i2 = IPostMessageService_Parcel + 11;
            IPostMessageServiceStub = i2 % 128;
            int i3 = i2 % 2;
        }
        Unit unit = Unit.INSTANCE;
        int i4 = IPostMessageServiceStub + 91;
        IPostMessageService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0042 A[PHI: r3
      0x0042: PHI (r3v7 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionState>) = 
      (r3v4 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionState>)
      (r3v5 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionState>)
      (r3v8 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionState>)
     binds: [B:8:0x002e, B:10:0x0038, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030 A[PHI: r3
      0x0030: PHI (r3v5 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionState>) = 
      (r3v4 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionState>)
      (r3v8 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionState>)
     binds: [B:8:0x002e, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ToggleMessageCompanion(java.lang.Object[] r5) {
        /*
            r0 = 0
            r1 = r5[r0]
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel r1 = (br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel) r1
            r2 = 1
            r5 = r5[r2]
            br.com.xpinc.stock.management.position.positiontab.domain.StockPositionSSEStateConnection$Connected r5 = (br.com.xpinc.stock.management.position.positiontab.domain.StockPositionSSEStateConnection.Connected) r5
            r2 = 2
            int r3 = r2 % r2
            int r3 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageServiceStub
            int r3 = r3 + 65
            int r4 = r3 % 128
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageService_Parcel = r4
            int r3 = r3 % r2
            if (r3 != 0) goto L26
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionState> r3 = r1.IEngagementSignalsCallbackStub
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r1 = r1.ICustomTabsService_Parcel
            boolean r1 = r1._CREATION()
            r4 = 64
            int r4 = r4 / r0
            if (r1 == 0) goto L42
            goto L30
        L26:
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionState> r3 = r1.IEngagementSignalsCallbackStub
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r0 = r1.ICustomTabsService_Parcel
            boolean r0 = r0._CREATION()
            if (r0 == 0) goto L42
        L30:
            br.com.xpinc.commons.shared.sse.model.ConnectionInfo r5 = r5.IsEnabledMessage()
            boolean r5 = r5.getConnected()
            if (r5 == 0) goto L42
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionState$Connected r5 = new br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionState$Connected
            java.lang.String r0 = "SSE"
            r5.<init>(r0)
            goto L49
        L42:
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionState$Connected r5 = new br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionState$Connected
            java.lang.String r0 = ""
            r5.<init>(r0)
        L49:
            r3.setValue(r5)
            int r5 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageServiceStub
            int r5 = r5 + 7
            int r0 = r5 % 128
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageService_Parcel = r0
            int r5 = r5 % r2
            r0 = 0
            if (r5 == 0) goto L59
            return r0
        L59:
            r0.hashCode()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.ToggleMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    private final StockPosition ColorUtilsCompanion(StockPositionSSEStateConnection.UpdateCustody updateCustody) {
        int i = 2 % 2;
        List<StockPosition> list = this._CREATION;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!(!Intrinsics.areEqual(updateCustody.FlutterError().getSymbol(), ((StockPosition) obj).getStock()))) {
                int i2 = IPostMessageServiceStub + 117;
                IPostMessageService_Parcel = i2 % 128;
                int i3 = i2 % 2;
                arrayList.add(obj);
                int i4 = IPostMessageServiceStub + 81;
                IPostMessageService_Parcel = i4 % 128;
                int i5 = i4 % 2;
            }
        }
        StockPosition stockPosition = (StockPosition) CollectionsKt.firstOrNull((List) arrayList);
        int i6 = IPostMessageServiceStub + 97;
        IPostMessageService_Parcel = i6 % 128;
        int i7 = i6 % 2;
        return stockPosition;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage(br.com.xpinc.stock.management.position.positiontab.domain.StockPositionSSEStateConnection.UpdateCustody r13, br.com.xpinc.stock.exchange.domain.model.StockPosition r14) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IsEnabledMessage(br.com.xpinc.stock.management.position.positiontab.domain.StockPositionSSEStateConnection$UpdateCustody, br.com.xpinc.stock.exchange.domain.model.StockPosition):void");
    }

    private final void ICustomTabsCallback() {
        int i = 2 % 2;
        this.IsEnabledMessage.ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = this.IsEnabledMessage;
        Maybe<List<StockPosition>> maybeObserveOn = this.WakelockPlusApiCodec.ColorUtilsCompanion(this._CREATION).subscribeOn(this.ArtificialStackFrames).observeOn(this.ICustomTabsCallbackDefault);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda61
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 109;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StockPositionFragmentViewModel.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                int i5 = FlutterError + 49;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        };
        Maybe<List<StockPosition>> maybeDoOnSuccess = maybeObserveOn.doOnSuccess(new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda62
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 23;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFragmentViewModel.ICustomTabsCallbackStubProxy(function1, obj);
                int i5 = IsEnabledMessage + 23;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda63
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 29;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    StockPositionFragmentViewModel.IsEnabledMessageCompanion(this.ColorUtils, (List) obj);
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = StockPositionFragmentViewModel.IsEnabledMessageCompanion(this.ColorUtils, (List) obj);
                int i4 = IsEnabledMessageCompanion + 75;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        Consumer<? super List<StockPosition>> consumer = new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda64
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 83;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFragmentViewModel.WakelockPlusApiCompanioncodec2(function12, obj);
                int i5 = IsEnabledMessage + 123;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda65
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 55;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.IsEnabledMessage, (Throwable) obj};
                Unit unit = (Unit) StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -616688844, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), 616688850);
                int i5 = FlutterError + 95;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(maybeDoOnSuccess.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda67
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 85;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    StockPositionFragmentViewModel.IsEnabledMessage(function13, obj);
                    int i4 = 91 / 0;
                } else {
                    StockPositionFragmentViewModel.IsEnabledMessage(function13, obj);
                }
                int i5 = IsEnabledMessageCompanion + 115;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = IPostMessageService_Parcel + 47;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ITrustedWebActivityCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 91;
        IPostMessageServiceStub = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = IPostMessageServiceStub + 97;
        IPostMessageService_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    private static final Unit ArtificialStackFrames(StockPositionFragmentViewModel stockPositionFragmentViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 43;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
            stockPositionFragmentViewModel.FlutterError(CollectionsKt.toList(stockPositionFragmentViewModel._CREATION));
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        stockPositionFragmentViewModel.FlutterError(CollectionsKt.toList(stockPositionFragmentViewModel._CREATION));
        int i3 = 18 / 0;
        return Unit.INSTANCE;
    }

    private static final void ITrustedWebActivityServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 77;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageServiceStub + 111;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 23 / 0;
        }
    }

    private static final void ITrustedWebActivityService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 49;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageServiceStub + 83;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 16 / 0;
        }
    }

    private static final Unit ToggleMessage(StockPositionFragmentViewModel stockPositionFragmentViewModel, List list) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 25;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
            Intrinsics.checkNotNull(list);
            List list2 = CollectionsKt.toList(list);
            stockPositionFragmentViewModel._CREATION.clear();
            stockPositionFragmentViewModel._CREATION.addAll(list2);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        Intrinsics.checkNotNull(list);
        List list3 = CollectionsKt.toList(list);
        stockPositionFragmentViewModel._CREATION.clear();
        stockPositionFragmentViewModel._CREATION.addAll(list3);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final Unit _BOUNDARY(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        stockPositionFragmentViewModel.ICustomTabsServiceStub.ColorUtils(new StockPositionCustodyQuoteException("Error on getAveragePrice", th), stockPositionFragmentViewModel.IEngagementSignalsCallback);
        Unit unit = Unit.INSTANCE;
        int i2 = IPostMessageServiceStub + 125;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ICustomTabsCallbackStubProxy() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<List<StockPosition>> singleToggleMessage = this.WakelockPlusApiCodec.ToggleMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda53
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 25;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockPositionFragmentViewModel.IsEnabledMessage(this.IsEnabledMessageCompanion);
                int i5 = ColorUtils + 59;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<List<StockPosition>> singleDoFinally = singleToggleMessage.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda54
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 7;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFragmentViewModel.ArtificialStackFrames(function1, obj);
                if (i4 != 0) {
                    int i5 = 25 / 0;
                }
            }
        }).subscribeOn(this.ArtificialStackFrames).observeOn(this.ICustomTabsCallbackDefault).doFinally(new Action() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda56
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 5;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {this.IsEnabledMessage};
                    StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 764660439, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -764660420);
                    return;
                }
                Object[] objArr2 = {this.IsEnabledMessage};
                StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 764660439, R.string.IsEnabledMessage(), objArr2, R.string.IsEnabledMessage(), -764660420);
                int i4 = 77 / 0;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda57
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 13;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StockPositionFragmentViewModel.ColorUtilsCompanion(this.IsEnabledMessage, (List) obj);
                int i5 = FlutterError + 75;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        };
        Consumer<? super List<StockPosition>> consumer = new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda58
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 85;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFragmentViewModel.IEngagementSignalsCallbackStub(function12, obj);
                int i5 = IsEnabledMessage + 21;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda59
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 31;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    Object[] objArr = {this.IsEnabledMessage, (Throwable) obj};
                    obj2.hashCode();
                    throw null;
                }
                Object[] objArr2 = {this.IsEnabledMessage, (Throwable) obj};
                Unit unit = (Unit) StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 469841991, R.string.IsEnabledMessage(), objArr2, R.string.IsEnabledMessage(), -469841969);
                int i4 = FlutterError + 25;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return unit;
                }
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda60
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 23;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFragmentViewModel.IPostMessageServiceDefault(function13, obj);
                int i5 = ColorUtils + 3;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = IPostMessageServiceStub + 93;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void INotificationSideChannelDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 121;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = IPostMessageServiceStub + 5;
        IPostMessageService_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 67 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit WakelockPlusApiCompanioncodec2(br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageServiceStub
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageService_Parcel = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L2b
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor r1 = r3.WakelockPlusApiCodec
            r1.WakelockPlusApiCompanioncodec2()
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState> r1 = r3.ICustomTabsCallbackStubProxy
            java.lang.Object r1 = r1.getValue()
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState$Success r2 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState.Success.INSTANCE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r2 = 74
            int r2 = r2 / 0
            if (r1 == 0) goto L41
            goto L55
        L2b:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor r1 = r3.WakelockPlusApiCodec
            r1.WakelockPlusApiCompanioncodec2()
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState> r1 = r3.ICustomTabsCallbackStubProxy
            java.lang.Object r1 = r1.getValue()
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState$Success r2 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState.Success.INSTANCE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L55
        L41:
            int r1 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageService_Parcel
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageServiceStub = r2
            int r1 = r1 % r0
            boolean r1 = r3.IEngagementSignalsCallbackDefault
            if (r1 == 0) goto L55
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState> r3 = r3.ICustomTabsCallbackStubProxy
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState$Loading r1 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState.Loading.INSTANCE
            r3.postValue(r1)
        L55:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            int r1 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageService_Parcel
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageServiceStub = r2
            int r1 = r1 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.WakelockPlusApiCompanioncodec2(br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel):kotlin.Unit");
    }

    private static final void WakelockPlusApiCodec(StockPositionFragmentViewModel stockPositionFragmentViewModel) {
        boolean z;
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 97;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
            stockPositionFragmentViewModel.WakelockPlusApiCodec.WakelockPlusApiCodec();
            z = true;
        } else {
            Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
            stockPositionFragmentViewModel.WakelockPlusApiCodec.WakelockPlusApiCodec();
            z = false;
        }
        stockPositionFragmentViewModel.IEngagementSignalsCallbackDefault = z;
        int i3 = IPostMessageService_Parcel + 89;
        IPostMessageServiceStub = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void ITrustedWebActivityServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 71;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 25 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = IPostMessageServiceStub + 119;
        IPostMessageService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ITrustedWebActivityServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 61;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 28 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = IPostMessageServiceStub + 107;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit WakelockPlusApiCompanion(br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel r3, java.util.List r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageServiceStub
            int r1 = r1 + 43
            int r2 = r1 % 128
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageService_Parcel = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L27
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState> r1 = r3.ICustomTabsCallbackStubProxy
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState$Success r2 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState.Success.INSTANCE
            r1.setValue(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r1 = r4
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L4c
            goto L40
        L27:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState> r1 = r3.ICustomTabsCallbackStubProxy
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState$Success r2 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState.Success.INSTANCE
            r1.setValue(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r1 = r4
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r2 = 1
            r1 = r1 ^ r2
            if (r1 == r2) goto L40
            goto L4c
        L40:
            r3.FlutterError(r4)
            int r3 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageServiceStub
            int r3 = r3 + 37
            int r4 = r3 % 128
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageService_Parcel = r4
            int r3 = r3 % r0
        L4c:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.WakelockPlusApiCompanion(br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel, java.util.List):kotlin.Unit");
    }

    private static final Unit ICustomTabsService(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        stockPositionFragmentViewModel.FlutterError(th);
        stockPositionFragmentViewModel.IPostMessageServiceDefault.setValue(stockPositionFragmentViewModel.WakelockPlusApiCodec.WakelockPlusApi());
        stockPositionFragmentViewModel.ICustomTabsServiceStub.ColorUtils(new StockPositionCustodyQuoteException("Error on getCustodyQuotePosition", th), stockPositionFragmentViewModel.IEngagementSignalsCallback);
        if (stockPositionFragmentViewModel.ICustomTabsService_Parcel._CREATION()) {
            int i2 = IPostMessageServiceStub + 109;
            IPostMessageService_Parcel = i2 % 128;
            int i3 = i2 % 2;
            SingleLiveEvent<StockPositionState> singleLiveEvent = stockPositionFragmentViewModel.IEngagementSignalsCallbackStub;
            String message = th.getMessage();
            singleLiveEvent.setValue(new StockPositionState.ConnectionError(message != null ? message : ""));
            int i4 = IPostMessageService_Parcel + 43;
            IPostMessageServiceStub = i4 % 128;
            int i5 = i4 % 2;
        }
        stockPositionFragmentViewModel.IEngagementSignalsCallbackStubProxy.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    private final void FlutterError(List<StockPosition> list) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 77;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsService.onNext(list);
        this.IPostMessageServiceDefault.setValue(this.WakelockPlusApiCodec.ArtificialStackFrames());
        this.IEngagementSignalsCallbackStubProxy.setValue(Boolean.valueOf(this.WakelockPlusApiCodec.IsEnabledMessageCompanion(list)));
        int i4 = IPostMessageServiceStub + 45;
        IPostMessageService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void _BOUNDARY() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Completable completableIsEnabledMessage = this.WakelockPlusApiCodec.IsEnabledMessage();
        Action action = new Action() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda12
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 89;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFragmentViewModel.FlutterError();
                int i5 = ColorUtilsCompanion + 77;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        };
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda13
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 125;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.ColorUtilsCompanion, (Throwable) obj};
                Unit unit = (Unit) StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -1572202895, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), 1572202910);
                int i5 = IsEnabledMessage + 103;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        };
        compositeDisposable.ColorUtilsCompanion(completableIsEnabledMessage.subscribe(action, new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda14
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 11;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFragmentViewModel.FlutterError(function1, obj);
                int i5 = FlutterError + 69;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = IPostMessageService_Parcel + 1;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ITrustedWebActivityCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 81;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageService_Parcel + 77;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 13 / 0;
        }
    }

    private static final Unit ICustomTabsCallbackDefault(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 117;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
            CrashReporter crashReporter = stockPositionFragmentViewModel.ICustomTabsServiceStub;
            Intrinsics.checkNotNull(th);
            crashReporter.ColorUtils(th, stockPositionFragmentViewModel.IEngagementSignalsCallback);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        CrashReporter crashReporter2 = stockPositionFragmentViewModel.ICustomTabsServiceStub;
        Intrinsics.checkNotNull(th);
        crashReporter2.ColorUtils(th, stockPositionFragmentViewModel.IEngagementSignalsCallback);
        Unit unit2 = Unit.INSTANCE;
        int i3 = IPostMessageServiceStub + 21;
        IPostMessageService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private void IEngagementSignalsCallbackStub() {
        int i = 2 % 2;
        this.IsEnabledMessage.ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = this.IsEnabledMessage;
        Observable<StockExchangeConnectionStateResult> observableWakelockPlusApiCompanionExternalSyntheticLambda1 = this.WakelockPlusApiCodec.WakelockPlusApiCompanionExternalSyntheticLambda1();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda47
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 13;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    StockPositionFragmentViewModel.ColorUtilsCompanion(this.ColorUtils, (StockExchangeConnectionStateResult) obj);
                    throw null;
                }
                Unit unitColorUtilsCompanion = StockPositionFragmentViewModel.ColorUtilsCompanion(this.ColorUtils, (StockExchangeConnectionStateResult) obj);
                int i4 = IsEnabledMessageCompanion + 1;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtilsCompanion;
            }
        };
        Consumer<? super StockExchangeConnectionStateResult> consumer = new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda48
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 41;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {function1, obj};
                StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 877820686, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -877820647);
                int i5 = ColorUtils + 29;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda49
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 9;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StockPositionFragmentViewModel.IsEnabledMessageCompanion(this.ColorUtils, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 73;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 35 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableWakelockPlusApiCompanionExternalSyntheticLambda1.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda50
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 41;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {function12, obj};
                    StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 136593308, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -136593292);
                    int i4 = 15 / 0;
                } else {
                    Object[] objArr2 = {function12, obj};
                    StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 136593308, R.string.IsEnabledMessage(), objArr2, R.string.IsEnabledMessage(), -136593292);
                }
                int i5 = ColorUtils + 65;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 27 / 0;
                }
            }
        }));
        int i2 = IPostMessageServiceStub + 7;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IPostMessageServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 29;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageService_Parcel + 121;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final void IPostMessageService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 119;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageService_Parcel + 109;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessageCompanion(StockPositionFragmentViewModel stockPositionFragmentViewModel, StockExchangeConnectionStateResult stockExchangeConnectionStateResult) {
        int i;
        int i2;
        int i3 = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        Reflection.getOrCreateKotlinClass(stockExchangeConnectionStateResult.getClass()).getSimpleName();
        StockExchangeConnectionState state = stockExchangeConnectionStateResult.getState();
        if (!(!(state instanceof StockExchangeConnectionState.CONNECTED))) {
            StockExchangeConnectionState state2 = stockExchangeConnectionStateResult.getState();
            Intrinsics.checkNotNull(state2, "");
            stockPositionFragmentViewModel.IEngagementSignalsCallback = ((StockExchangeConnectionState.CONNECTED) state2).getServerName();
            stockPositionFragmentViewModel.IEngagementSignalsCallbackStub.setValue(stockPositionFragmentViewModel.ICustomTabsService_Parcel._CREATION() ? new StockPositionState.Connected(stockPositionFragmentViewModel.IEngagementSignalsCallback) : new StockPositionState.Connected(""));
            ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -1883152907, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel}, R.string.IsEnabledMessage(), 1883152931);
            i = IPostMessageServiceStub + 59;
            i2 = i % 128;
        } else {
            if (!(state instanceof StockExchangeConnectionState.CONNECTING)) {
                stockPositionFragmentViewModel.IEngagementSignalsCallbackStub.setValue(StockPositionState.Disconnect.INSTANCE);
                stockPositionFragmentViewModel.FlutterError(SocketDisconnectedException.INSTANCE);
                return Unit.INSTANCE;
            }
            stockPositionFragmentViewModel.IEngagementSignalsCallbackStub.setValue(new StockPositionState.Connecting(stockPositionFragmentViewModel.IPostMessageServiceDefault()));
            i = IPostMessageServiceStub + 115;
            i2 = i % 128;
        }
        IPostMessageService_Parcel = i2;
        int i4 = i % 2;
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        String str = "";
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        if (stockPositionFragmentViewModel.ICustomTabsService_Parcel._CREATION()) {
            SingleLiveEvent<StockPositionState> singleLiveEvent = stockPositionFragmentViewModel.IEngagementSignalsCallbackStub;
            String message = th.getMessage();
            if (message == null) {
                int i2 = IPostMessageServiceStub + 81;
                IPostMessageService_Parcel = i2 % 128;
                if (i2 % 2 == 0) {
                    throw null;
                }
            } else {
                str = message;
            }
            singleLiveEvent.setValue(new StockPositionState.ConnectionError(str));
            int i3 = IPostMessageServiceStub + 121;
            IPostMessageService_Parcel = i3 % 128;
            int i4 = i3 % 2;
        }
        stockPositionFragmentViewModel.ICustomTabsServiceStub.ColorUtils(new StockPositionListenConnectionException("Error on listenConnectionEvents", th), stockPositionFragmentViewModel.IEngagementSignalsCallback);
        return Unit.INSTANCE;
    }

    private void IPostMessageService() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 71;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            String strWakelockPlusApiCompanion = this.WakelockPlusApiCodec.WakelockPlusApiCompanion();
            this.WakelockPlusApi = this.WakelockPlusApiCodec.ColorUtilsCompanion(strWakelockPlusApiCompanion);
            int iIsEnabledMessage = R.string.IsEnabledMessage();
            int iIsEnabledMessage2 = R.string.IsEnabledMessage();
            ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -1653000980, R.string.IsEnabledMessage(), new Object[]{this, strWakelockPlusApiCompanion, false}, iIsEnabledMessage2, 1653000981);
            return;
        }
        String strWakelockPlusApiCompanion2 = this.WakelockPlusApiCodec.WakelockPlusApiCompanion();
        this.WakelockPlusApi = this.WakelockPlusApiCodec.ColorUtilsCompanion(strWakelockPlusApiCompanion2);
        int iIsEnabledMessage3 = R.string.IsEnabledMessage();
        int iIsEnabledMessage4 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage3, R.string.IsEnabledMessage(), -1653000980, R.string.IsEnabledMessage(), new Object[]{this, strWakelockPlusApiCompanion2, false}, iIsEnabledMessage4, 1653000981);
    }

    public final void _CREATION() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 97;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        this.IEngagementSignalsCallbackStub.setValue(StockPositionState.ShowHelp.INSTANCE);
        int i4 = IPostMessageServiceStub + 11;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 99;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            this.IEngagementSignalsCallbackStub.setValue(StockPositionState.ShowOrderTable.INSTANCE);
        } else {
            this.IEngagementSignalsCallbackStub.setValue(StockPositionState.ShowOrderTable.INSTANCE);
            throw null;
        }
    }

    public final void ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 91;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        this.IEngagementSignalsCallback_Parcel.setValue(this.WakelockPlusApiCodec.ColorUtilsCompanion(this.WakelockPlusApi));
        this.IEngagementSignalsCallbackStub.setValue(StockPositionState.FilterOptionView.INSTANCE);
        this._BOUNDARY.setValue(LoadingSelectionViewModelState.Success.INSTANCE);
        this.IsEnabledMessageCompanion.FlutterError();
        int i4 = IPostMessageServiceStub + 19;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 33 / 0;
        }
    }

    public final void ColorUtilsCompanion(OptionFilterVO optionFilterVO) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 111;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(optionFilterVO, "");
        String strValueOf = String.valueOf(optionFilterVO.getValue());
        this.WakelockPlusApi = optionFilterVO;
        FlutterError(this, strValueOf);
        int i4 = IPostMessageServiceStub + 11;
        IPostMessageService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ void FlutterError(StockPositionFragmentViewModel stockPositionFragmentViewModel, String str) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 15;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            int iIsEnabledMessage = R.string.IsEnabledMessage();
            int iIsEnabledMessage2 = R.string.IsEnabledMessage();
            ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -1653000980, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel, str, false}, iIsEnabledMessage2, 1653000981);
            return;
        }
        int iIsEnabledMessage3 = R.string.IsEnabledMessage();
        int iIsEnabledMessage4 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage3, R.string.IsEnabledMessage(), -1653000980, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel, str, true}, iIsEnabledMessage4, 1653000981);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        String str = (String) objArr[1];
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 121;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            stockPositionFragmentViewModel.IsEnabledMessage(str, zBooleanValue);
            stockPositionFragmentViewModel.IsEnabledMessage(str);
            stockPositionFragmentViewModel.ColorUtils(str);
            int iIsEnabledMessage = R.string.IsEnabledMessage();
            int iIsEnabledMessage2 = R.string.IsEnabledMessage();
            ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), 1629338288, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel}, iIsEnabledMessage2, -1629338274);
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        stockPositionFragmentViewModel.IsEnabledMessage(str, zBooleanValue);
        stockPositionFragmentViewModel.IsEnabledMessage(str);
        stockPositionFragmentViewModel.ColorUtils(str);
        int iIsEnabledMessage3 = R.string.IsEnabledMessage();
        int iIsEnabledMessage4 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage3, R.string.IsEnabledMessage(), 1629338288, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel}, iIsEnabledMessage4, -1629338274);
        int i3 = IPostMessageServiceStub + 63;
        IPostMessageService_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        int i = 2 % 2;
        OptionFilterVO optionFilterVO = stockPositionFragmentViewModel.WakelockPlusApi;
        if (optionFilterVO == null) {
            return null;
        }
        int i2 = IPostMessageServiceStub + 9;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        stockPositionFragmentViewModel.ToggleMessageCompanion.setValue(Boolean.valueOf(stockPositionFragmentViewModel.WakelockPlusApiCodec.IsEnabledMessageCompanion(String.valueOf(optionFilterVO.getValue()))));
        int i4 = IPostMessageService_Parcel + 29;
        IPostMessageServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 107;
        int i3 = i2 % 128;
        IPostMessageService_Parcel = i3;
        if (i2 % 2 == 0) {
            OptionFilterVO optionFilterVO = stockPositionFragmentViewModel.WakelockPlusApi;
            throw null;
        }
        OptionFilterVO optionFilterVO2 = stockPositionFragmentViewModel.WakelockPlusApi;
        if (optionFilterVO2 != null) {
            int i4 = i3 + 41;
            IPostMessageServiceStub = i4 % 128;
            if (i4 % 2 != 0) {
                stockPositionFragmentViewModel.WakelockPlusApiCodec.FlutterError(String.valueOf(optionFilterVO2.getValue()));
                int i5 = 85 / 0;
            } else {
                stockPositionFragmentViewModel.WakelockPlusApiCodec.FlutterError(String.valueOf(optionFilterVO2.getValue()));
            }
        }
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), 1629338288, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel}, iIsEnabledMessage2, -1629338274);
        return null;
    }

    private void IsEnabledMessage(String str, boolean z) {
        String description;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        int iHashCode = str.hashCode();
        if (iHashCode != 67) {
            if (iHashCode != 68) {
                if (iHashCode != 80) {
                    if (iHashCode != 2148) {
                        if (iHashCode != 2179) {
                            if (iHashCode != 2551) {
                                if (iHashCode == 1999208305 && str.equals("CUSTOM")) {
                                    this.ToggleMessage.setValue(this.IPostMessageService.IsEnabledMessageCompanion());
                                    this.Messages_gKt.setValue(this.IPostMessageService.ToggleMessage());
                                    IEngagementSignalsCallbackDefault();
                                }
                            } else if (str.equals("PG")) {
                                int i2 = IPostMessageServiceStub + 55;
                                IPostMessageService_Parcel = i2 % 128;
                                int i3 = i2 % 2;
                                this.ColorUtils.setValue(StockContainerPositionState.ShowGraph.INSTANCE);
                                this.ToggleMessage.setValue(this.IPostMessageService.WakelockPlusApiCompanioncodec2());
                                this.Messages_gKt.setValue(this.IPostMessageService.ArtificialStackFrames());
                                this.ICustomTabsCallback_Parcel.onNext("PG");
                            }
                        } else if (str.equals("DG")) {
                            int i4 = IPostMessageService_Parcel + 95;
                            IPostMessageServiceStub = i4 % 128;
                            int i5 = i4 % 2;
                            this.ColorUtils.setValue(StockContainerPositionState.ShowGraph.INSTANCE);
                            this.ICustomTabsCallback_Parcel.onNext("DG");
                            this.ToggleMessage.setValue(this.IPostMessageService.ToggleMessageCompanion());
                            this.Messages_gKt.setValue(this.IPostMessageService.Messages_gKt());
                        }
                    } else if (str.equals("CG")) {
                        int i6 = IPostMessageService_Parcel + 83;
                        IPostMessageServiceStub = i6 % 128;
                        int i7 = i6 % 2;
                        this.ColorUtils.setValue(StockContainerPositionState.ShowGraph.INSTANCE);
                        this.ToggleMessage.setValue(this.IPostMessageService.FlutterError());
                        this.Messages_gKt.setValue(this.IPostMessageService.ColorUtils());
                        this.ICustomTabsCallback_Parcel.onNext("CG");
                    }
                } else if (str.equals("P")) {
                    this.ColorUtils.setValue(new StockContainerPositionState.ShowTable(this.WakelockPlusApiCodec.Messages_gKt()));
                    this.ToggleMessage.setValue(this.IPostMessageService.WakelockPlusApiCompanionExternalSyntheticLambda0());
                    this.Messages_gKt.setValue(this.IPostMessageService.WakelockPlusApiCompanionExternalSyntheticLambda1());
                }
            } else if (str.equals("D")) {
                this.ColorUtils.setValue(new StockContainerPositionState.ShowTable(this.WakelockPlusApiCodec.ToggleMessageCompanion()));
                this.ToggleMessage.setValue(this.IPostMessageService.WakelockPlusApi());
                this.Messages_gKt.setValue(this.IPostMessageService.WakelockPlusApiCompanion());
                int i8 = IPostMessageServiceStub + 125;
                IPostMessageService_Parcel = i8 % 128;
                int i9 = i8 % 2;
            }
        } else if (str.equals(CoreConstants.Wrapper.Type.CORDOVA)) {
            this.ColorUtils.setValue(new StockContainerPositionState.ShowTable(this.WakelockPlusApiCodec.ColorUtilsCompanion()));
            this.ToggleMessage.setValue(this.IPostMessageService.IsEnabledMessage());
            this.Messages_gKt.setValue(this.IPostMessageService.ColorUtilsCompanion());
        }
        if (z) {
            WakelockPlusApi(this);
            StockPositionAnalytics stockPositionAnalytics = this.IsEnabledMessageCompanion;
            String value = this.ToggleMessage.getValue();
            OptionFilterVO optionFilterVO = this.WakelockPlusApi;
            if (optionFilterVO != null) {
                description = optionFilterVO.getDescription();
                int i10 = IPostMessageServiceStub + 27;
                IPostMessageService_Parcel = i10 % 128;
                int i11 = i10 % 2;
            } else {
                description = null;
            }
            stockPositionAnalytics.FlutterError(value, description);
            int i12 = IPostMessageServiceStub + 81;
            IPostMessageService_Parcel = i12 % 128;
            int i13 = i12 % 2;
        }
    }

    private final void ColorUtils(String str) {
        int i = 2 % 2;
        int iHashCode = str.hashCode();
        if (iHashCode != 67) {
            if (iHashCode != 68) {
                if (iHashCode != 80) {
                    if (iHashCode != 2179) {
                        if (iHashCode != 2551) {
                            int i2 = IPostMessageService_Parcel + 5;
                            int i3 = i2 % 128;
                            IPostMessageServiceStub = i3;
                            if (i2 % 2 != 0) {
                                int i4 = 14 / 0;
                                if (iHashCode != 1999208305) {
                                    return;
                                }
                            } else if (iHashCode != 1999208305) {
                                return;
                            }
                            int i5 = i3 + 105;
                            IPostMessageService_Parcel = i5 % 128;
                            int i6 = i5 % 2;
                            if (!str.equals("CUSTOM")) {
                                return;
                            }
                        } else if (!str.equals("PG")) {
                            return;
                        }
                    } else if (!str.equals("DG")) {
                        return;
                    }
                    this.WakelockPlusApiCompanioncodec2.setValue(Boolean.TRUE);
                    int i7 = IPostMessageService_Parcel + 23;
                    IPostMessageServiceStub = i7 % 128;
                    if (i7 % 2 == 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                if (!str.equals("P")) {
                    return;
                }
            } else if (!str.equals("D")) {
                return;
            }
        } else if (!str.equals(CoreConstants.Wrapper.Type.CORDOVA)) {
            return;
        }
        this.WakelockPlusApiCompanioncodec2.setValue(Boolean.FALSE);
    }

    private final void IsEnabledMessage(String str) {
        int i = 2 % 2;
        int iHashCode = str.hashCode();
        if (iHashCode != 67) {
            if (iHashCode != 68) {
                int i2 = IPostMessageServiceStub + 55;
                int i3 = i2 % 128;
                IPostMessageService_Parcel = i3;
                int i4 = i2 % 2;
                if (iHashCode != 80) {
                    int i5 = i3 + 93;
                    int i6 = i5 % 128;
                    IPostMessageServiceStub = i6;
                    if (i5 % 2 == 0 ? iHashCode == 2148 : iHashCode == 26838) {
                        if (!str.equals("CG")) {
                            return;
                        }
                    } else if (iHashCode != 2179) {
                        if (iHashCode != 2551) {
                            int i7 = i6 + 31;
                            int i8 = i7 % 128;
                            IPostMessageService_Parcel = i8;
                            int i9 = i7 % 2;
                            if (iHashCode == 1999208305) {
                                int i10 = i8 + 19;
                                IPostMessageServiceStub = i10 % 128;
                                int i11 = i10 % 2;
                                if (!(!str.equals("CUSTOM"))) {
                                    int i12 = IPostMessageServiceStub + 65;
                                    IPostMessageService_Parcel = i12 % 128;
                                    int i13 = i12 % 2;
                                    this.WakelockPlusApiCompanion.setValue(Boolean.FALSE);
                                    return;
                                }
                            }
                        } else if (!str.equals("PG")) {
                            return;
                        }
                    } else if (!str.equals("DG")) {
                        int i14 = IPostMessageService_Parcel + 67;
                        IPostMessageServiceStub = i14 % 128;
                        int i15 = i14 % 2;
                        return;
                    }
                } else if (!str.equals("P")) {
                    return;
                }
            } else if (!str.equals("D")) {
                return;
            }
            this.WakelockPlusApiCompanion.setValue(Boolean.TRUE);
        } else if (str.equals(CoreConstants.Wrapper.Type.CORDOVA)) {
            this.WakelockPlusApiCompanion.setValue(Boolean.TRUE);
        }
        int i16 = IPostMessageService_Parcel + 39;
        IPostMessageServiceStub = i16 % 128;
        int i17 = i16 % 2;
    }

    private final void IEngagementSignalsCallbackDefault() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<Boolean> singleObserveOn = this.WakelockPlusApiCodec.WakelockPlusApiCompanionExternalSyntheticLambda0().subscribeOn(this.ArtificialStackFrames).observeOn(this.ICustomTabsCallbackDefault);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda15
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 1;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {this.IsEnabledMessageCompanion, (Boolean) obj};
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Object[] objArr2 = {this.IsEnabledMessageCompanion, (Boolean) obj};
                Unit unit = (Unit) StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 86598634, R.string.IsEnabledMessage(), objArr2, R.string.IsEnabledMessage(), -86598602);
                int i4 = IsEnabledMessage + 53;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        };
        Consumer<? super Boolean> consumer = new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda16
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 73;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFragmentViewModel.ToggleMessage(function1, obj);
                int i5 = IsEnabledMessageCompanion + 41;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 20 / 0;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda17
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 43;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {this.IsEnabledMessageCompanion, (Throwable) obj};
                    return (Unit) StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 242497125, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -242497092);
                }
                Object[] objArr2 = {this.IsEnabledMessageCompanion, (Throwable) obj};
                int i4 = 22 / 0;
                return (Unit) StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 242497125, R.string.IsEnabledMessage(), objArr2, R.string.IsEnabledMessage(), -242497092);
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda18
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 63;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {function12, obj};
                    StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -1287601686, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), 1287601716);
                    throw null;
                }
                Object[] objArr2 = {function12, obj};
                StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -1287601686, R.string.IsEnabledMessage(), objArr2, R.string.IsEnabledMessage(), 1287601716);
                int i4 = IsEnabledMessageCompanion + 41;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        }));
        int i2 = IPostMessageServiceStub + 27;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void MediaBrowserCompatMediaBrowserImpl(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 83;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit Messages_gKt(StockPositionFragmentViewModel stockPositionFragmentViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 55;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        if (bool.booleanValue()) {
            stockPositionFragmentViewModel.WakelockPlusApiCodec();
            int i4 = IPostMessageService_Parcel + 113;
            IPostMessageServiceStub = i4 % 128;
            int i5 = i4 % 2;
        } else {
            stockPositionFragmentViewModel.IEngagementSignalsCallbackStub.setValue(StockPositionState.ShowOrderTable.INSTANCE);
        }
        Unit unit = Unit.INSTANCE;
        int i6 = IPostMessageServiceStub + 65;
        IPostMessageService_Parcel = i6 % 128;
        int i7 = i6 % 2;
        return unit;
    }

    private static final Unit IEngagementSignalsCallbackStubProxy(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 33;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
            stockPositionFragmentViewModel.WakelockPlusApiCodec();
            CrashReporter crashReporter = stockPositionFragmentViewModel.ICustomTabsServiceStub;
            Intrinsics.checkNotNull(th);
            crashReporter.ColorUtils(th, stockPositionFragmentViewModel.IEngagementSignalsCallback);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        stockPositionFragmentViewModel.WakelockPlusApiCodec();
        CrashReporter crashReporter2 = stockPositionFragmentViewModel.ICustomTabsServiceStub;
        Intrinsics.checkNotNull(th);
        crashReporter2.ColorUtils(th, stockPositionFragmentViewModel.IEngagementSignalsCallback);
        Unit unit2 = Unit.INSTANCE;
        int i3 = IPostMessageServiceStub + 35;
        IPostMessageService_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 53 / 0;
        }
        return unit2;
    }

    public final void WakelockPlusApiCodec() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<List<StockPositionTypeColumnEnum>> singleObserveOn = this.WakelockPlusApiCodec.IsEnabledMessageCompanion().subscribeOn(this.ArtificialStackFrames).observeOn(this.ICustomTabsCallbackDefault);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda66
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 71;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    StockPositionFragmentViewModel.ToggleMessageCompanion(this.FlutterError, (List) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitToggleMessageCompanion = StockPositionFragmentViewModel.ToggleMessageCompanion(this.FlutterError, (List) obj);
                int i4 = ColorUtilsCompanion + 93;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unitToggleMessageCompanion;
            }
        };
        Consumer<? super List<StockPositionTypeColumnEnum>> consumer = new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda75
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 41;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {function1, obj};
                StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 1868643189, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -1868643171);
                int i5 = FlutterError + 81;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda76
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 73;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitCoroutineDebuggingKt = StockPositionFragmentViewModel.CoroutineDebuggingKt(this.IsEnabledMessage, (Throwable) obj);
                int i5 = ColorUtilsCompanion + 109;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitCoroutineDebuggingKt;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda77
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 3;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockPositionFragmentViewModel.IEngagementSignalsCallback(function12, obj);
                int i5 = IsEnabledMessage + 115;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = IPostMessageServiceStub + 17;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void INotificationSideChannelStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 85;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageService_Parcel + 17;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApiCompanioncodec2(StockPositionFragmentViewModel stockPositionFragmentViewModel, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        MutableLiveData<StockContainerPositionState> mutableLiveData = stockPositionFragmentViewModel.ColorUtils;
        Intrinsics.checkNotNull(list);
        mutableLiveData.setValue(new StockContainerPositionState.ShowTable(list));
        Unit unit = Unit.INSTANCE;
        int i2 = IPostMessageService_Parcel + 21;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final void read(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 35;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = IPostMessageService_Parcel + 51;
        IPostMessageServiceStub = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ICustomTabsCallback_Parcel(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 3;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
            CrashReporter crashReporter = stockPositionFragmentViewModel.ICustomTabsServiceStub;
            Intrinsics.checkNotNull(th);
            crashReporter.ColorUtils(th, stockPositionFragmentViewModel.IEngagementSignalsCallback);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        CrashReporter crashReporter2 = stockPositionFragmentViewModel.ICustomTabsServiceStub;
        Intrinsics.checkNotNull(th);
        crashReporter2.ColorUtils(th, stockPositionFragmentViewModel.IEngagementSignalsCallback);
        Unit unit2 = Unit.INSTANCE;
        int i3 = IPostMessageServiceStub + 37;
        IPostMessageService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private String IPostMessageServiceDefault() {
        String strMessages_gKt;
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 9;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        if (this.ICustomTabsService_Parcel._CREATION() && this.ICustomTabsService_Parcel.IsEnabledMessage("stocks_connection_signalr")) {
            int i4 = IPostMessageServiceStub + 61;
            IPostMessageService_Parcel = i4 % 128;
            strMessages_gKt = "signalR";
            if (i4 % 2 == 0) {
                int i5 = 62 / 0;
            }
        } else {
            strMessages_gKt = this.ICustomTabsService_Parcel._CREATION() ? this.ICustomTabsService_Parcel.Messages_gKt() : "";
        }
        int i6 = IPostMessageServiceStub + 119;
        IPostMessageService_Parcel = i6 % 128;
        int i7 = i6 % 2;
        return strMessages_gKt;
    }

    private static final Unit _BOUNDARY(StockPositionFragmentViewModel stockPositionFragmentViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 27;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        stockPositionFragmentViewModel.IsEnabledMessageCompanion("Erro de conexao");
        Unit unit = Unit.INSTANCE;
        int i4 = IPostMessageService_Parcel + 21;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void FlutterError(java.lang.Throwable r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageService_Parcel
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageServiceStub = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L15
            r1 = 78
            int r1 = r1 / 0
            if (r7 == 0) goto L51
            goto L17
        L15:
            if (r7 == 0) goto L51
        L17:
            boolean r7 = r6.IsEnabledMessageCompanion(r7)
            if (r7 == 0) goto L51
            br.com.xpinc.stock.management.position.positiontab.domain.StockPositionAnalytics r7 = r6.IsEnabledMessageCompanion
            java.lang.String r1 = "Erro de conexao"
            r7.ColorUtilsCompanion(r1)
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState> r7 = r6.ICustomTabsCallbackStubProxy
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r1 = r6.ICustomTabsService_Parcel
            java.lang.String r1 = r1.ToggleMessageCompanion()
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r2 = r6.ICustomTabsService_Parcel
            java.lang.String r2 = r2.WakelockPlusApi()
            br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView$State r3 = br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView.State.WakelockPlusApiCompanion
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda1 r4 = new br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda1
            r4.<init>()
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState$Error r5 = new br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState$Error
            r5.<init>(r1, r2, r3, r4)
            r7.postValue(r5)
            int r7 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageService_Parcel
            int r7 = r7 + 99
            int r1 = r7 % 128
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageServiceStub = r1
            int r7 = r7 % r0
            if (r7 == 0) goto L50
            r7 = 48
            int r7 = r7 / 0
        L50:
            return
        L51:
            br.com.xpinc.stock.management.position.positiontab.domain.StockPositionAnalytics r7 = r6.IsEnabledMessageCompanion
            java.lang.String r0 = "Servico indisponivel"
            r7.ColorUtilsCompanion(r0)
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState> r7 = r6.ICustomTabsCallbackStubProxy
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r0 = r6.ICustomTabsService_Parcel
            java.lang.String r0 = r0.WakelockPlusApiCompanionExternalSyntheticLambda0()
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r1 = r6.ICustomTabsService_Parcel
            java.lang.String r1 = r1.ArtificialStackFrames()
            br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView$State r2 = br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView.State.WakelockPlusApiCompanion
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda2 r3 = new br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel$$ExternalSyntheticLambda2
            r3.<init>()
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState$Error r4 = new br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState$Error
            r4.<init>(r0, r1, r2, r3)
            r7.postValue(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.FlutterError(java.lang.Throwable):void");
    }

    private static final Unit CoroutineDebuggingKt(StockPositionFragmentViewModel stockPositionFragmentViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 109;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragmentViewModel, "");
        stockPositionFragmentViewModel.IsEnabledMessageCompanion("Servico indisponivel");
        Unit unit = Unit.INSTANCE;
        int i4 = IPostMessageServiceStub + 59;
        IPostMessageService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean IsEnabledMessageCompanion(java.lang.Throwable r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            boolean r1 = r6 instanceof java.util.concurrent.TimeoutException
            r2 = 1
            if (r1 != 0) goto L4b
            boolean r1 = r6 instanceof java.net.UnknownHostException
            if (r1 != 0) goto L4b
            int r1 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageServiceStub
            int r1 = r1 + 43
            int r3 = r1 % 128
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageService_Parcel = r3
            int r1 = r1 % r0
            r3 = 0
            if (r1 != 0) goto L1f
            boolean r1 = r6 instanceof rico.com.br.library.bull.socketsdk.connection.socket.error.SocketDisconnectedException
            if (r1 != 0) goto L1d
            goto L23
        L1d:
            r2 = r3
            goto L4b
        L1f:
            boolean r1 = r6 instanceof rico.com.br.library.bull.socketsdk.connection.socket.error.SocketDisconnectedException
            if (r1 != 0) goto L4b
        L23:
            java.lang.Throwable r1 = r6.getCause()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r1 != 0) goto L1d
            int r1 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageService_Parcel
            int r1 = r1 + 57
            int r4 = r1 % 128
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageServiceStub = r4
            int r1 = r1 % r0
            java.lang.Throwable r6 = r6.getCause()
            if (r6 == 0) goto L1d
            boolean r6 = r5.IsEnabledMessageCompanion(r6)
            if (r6 != r2) goto L1d
            int r6 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageServiceStub
            int r6 = r6 + 89
            int r1 = r6 % 128
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageService_Parcel = r1
            int r6 = r6 % r0
        L4b:
            int r6 = br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageService_Parcel
            int r6 = r6 + 19
            int r1 = r6 % 128
            br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IPostMessageServiceStub = r1
            int r6 = r6 % r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel.IsEnabledMessageCompanion(java.lang.Throwable):boolean");
    }

    public static /* synthetic */ void WakelockPlusApi(StockPositionFragmentViewModel stockPositionFragmentViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 21;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        String value = stockPositionFragmentViewModel.ToggleMessage.getValue();
        OptionFilterVO optionFilterVO = stockPositionFragmentViewModel.WakelockPlusApi;
        String description = null;
        if (optionFilterVO != null) {
            int i4 = IPostMessageServiceStub + 85;
            IPostMessageService_Parcel = i4 % 128;
            if (i4 % 2 == 0) {
                optionFilterVO.getDescription();
                description.hashCode();
                throw null;
            }
            description = optionFilterVO.getDescription();
        } else {
            int i5 = IPostMessageService_Parcel + 125;
            IPostMessageServiceStub = i5 % 128;
            int i6 = i5 % 2;
        }
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -1849258417, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel, value, description}, iIsEnabledMessage2, 1849258429);
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 113;
        IPostMessageServiceStub = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            boolean z = stockPositionFragmentViewModel.IEngagementSignalsCallbackStub.getValue() instanceof StockPositionState.Connecting;
            obj.hashCode();
            throw null;
        }
        StockPositionState value = stockPositionFragmentViewModel.IEngagementSignalsCallbackStub.getValue();
        if (value instanceof StockPositionState.Connecting) {
            int iIsEnabledMessage = R.string.IsEnabledMessage();
            int iIsEnabledMessage2 = R.string.IsEnabledMessage();
            ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), 760107026, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel, str, str2}, iIsEnabledMessage2, -760106985);
            return null;
        }
        if (value instanceof StockPositionState.Connected) {
            StockContainerPositionState value2 = stockPositionFragmentViewModel.ColorUtils.getValue();
            if (value2 instanceof StockContainerPositionState.ShowTable) {
                if (!((StockContainerPositionState.ShowTable) value2).IsEnabledMessageCompanion().isEmpty()) {
                    stockPositionFragmentViewModel.CoroutineDebuggingKt = false;
                    stockPositionFragmentViewModel.IsEnabledMessageCompanion(str, str2);
                    return null;
                }
                int i3 = IPostMessageServiceStub + 89;
                IPostMessageService_Parcel = i3 % 128;
                if (i3 % 2 == 0) {
                    stockPositionFragmentViewModel.CoroutineDebuggingKt = false;
                    stockPositionFragmentViewModel.ColorUtilsCompanion(str, str2);
                    return null;
                }
                stockPositionFragmentViewModel.CoroutineDebuggingKt = true;
                stockPositionFragmentViewModel.ColorUtilsCompanion(str, str2);
                return null;
            }
            if (Intrinsics.areEqual(value2, StockContainerPositionState.Loading.INSTANCE)) {
                int i4 = IPostMessageService_Parcel + 53;
                IPostMessageServiceStub = i4 % 128;
                if (i4 % 2 == 0) {
                    int iIsEnabledMessage3 = R.string.IsEnabledMessage();
                    int iIsEnabledMessage4 = R.string.IsEnabledMessage();
                    ColorUtilsCompanion(iIsEnabledMessage3, R.string.IsEnabledMessage(), 760107026, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel, str, str2}, iIsEnabledMessage4, -760106985);
                    return null;
                }
                int iIsEnabledMessage5 = R.string.IsEnabledMessage();
                int iIsEnabledMessage6 = R.string.IsEnabledMessage();
                ColorUtilsCompanion(iIsEnabledMessage5, R.string.IsEnabledMessage(), 760107026, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel, str, str2}, iIsEnabledMessage6, -760106985);
                int i5 = 8 / 0;
                return null;
            }
            if (!stockPositionFragmentViewModel.CoroutineDebuggingKt) {
                stockPositionFragmentViewModel.IsEnabledMessageCompanion(str, str2);
            }
        }
        int i6 = IPostMessageServiceStub + 25;
        IPostMessageService_Parcel = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 72 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object IPostMessageService_Parcel(Object[] objArr) {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 125;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        stockPositionFragmentViewModel.IsEnabledMessageCompanion.ColorUtilsCompanion(str, str2, "Usuario carregando posicoes");
        int i4 = IPostMessageService_Parcel + 11;
        IPostMessageServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private void ColorUtilsCompanion(String str, String str2) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 105;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(str, str2, "Usuario sem posicoes");
        int i4 = IPostMessageService_Parcel + 87;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private void IsEnabledMessageCompanion(String str, String str2) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 53;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(str, str2, "Usuario com posicoes");
        int i4 = IPostMessageServiceStub + 99;
        IPostMessageService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ITrustedWebActivityCallback(Object[] objArr) {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel;
        int i3 = i2 + 93;
        IPostMessageServiceStub = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Boolean> mutableLiveData = stockPositionFragmentViewModel.ToggleMessageCompanion;
        int i5 = i2 + 25;
        IPostMessageServiceStub = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 81 / 0;
        }
        return mutableLiveData;
    }

    private static /* synthetic */ Object IPostMessageServiceDefault(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 113;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        IPostMessageServiceStubProxy(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = IPostMessageService_Parcel + 83;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IEngagementSignalsCallbackStubProxy(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 51;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        MediaBrowserCompatCustomActionResultReceiver(function1, obj);
        if (i3 == 0) {
            int i4 = 67 / 0;
        }
        int i5 = IPostMessageServiceStub + 77;
        IPostMessageService_Parcel = i5 % 128;
        if (i5 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object IEngagementSignalsCallback_Parcel(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 31;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        MediaBrowserCompat(function1, obj);
        if (i3 != 0) {
            int i4 = 44 / 0;
        }
        int i5 = IPostMessageServiceStub + 5;
        IPostMessageService_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    private static /* synthetic */ Object ICustomTabsServiceStub(Object[] objArr) {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 117;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIEngagementSignalsCallbackStubProxy = IEngagementSignalsCallbackStubProxy(stockPositionFragmentViewModel, th);
        int i4 = IPostMessageServiceStub + 23;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIEngagementSignalsCallbackStubProxy;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IEngagementSignalsCallbackDefault(Object[] objArr) {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 55;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(stockPositionFragmentViewModel, bool);
        int i4 = IPostMessageServiceStub + 55;
        IPostMessageService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unitMessages_gKt;
    }

    private static /* synthetic */ Object ICustomTabsServiceStubProxy(Object[] objArr) {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        ConnectionResult connectionResult = (ConnectionResult) objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 119;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(stockPositionFragmentViewModel, connectionResult);
            throw null;
        }
        Unit unitFlutterError = FlutterError(stockPositionFragmentViewModel, connectionResult);
        int i3 = IPostMessageService_Parcel + 107;
        IPostMessageServiceStub = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }

    private static /* synthetic */ Object ICustomTabsService_Parcel(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 81;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        MediaBrowserCompatMediaBrowserImpl(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = IPostMessageServiceStub + 93;
        IPostMessageService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ICustomTabsCallback_Parcel(Object[] objArr) {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 47;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unitCoroutineDebuggingKt = CoroutineDebuggingKt(stockPositionFragmentViewModel);
        if (i3 != 0) {
            int i4 = 97 / 0;
        }
        int i5 = IPostMessageService_Parcel + 71;
        IPostMessageServiceStub = i5 % 128;
        int i6 = i5 % 2;
        return unitCoroutineDebuggingKt;
    }

    private static /* synthetic */ Object CoroutineDebuggingKt(Object[] objArr) {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 65;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<StockPositionState> singleLiveEvent = stockPositionFragmentViewModel.IEngagementSignalsCallbackStub;
        if (i3 == 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object _BOUNDARY(Object[] objArr) {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 77;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return ICustomTabsService(stockPositionFragmentViewModel, th);
        }
        ICustomTabsService(stockPositionFragmentViewModel, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object _CREATION(Object[] objArr) {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 11;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCodec(stockPositionFragmentViewModel);
        int i4 = IPostMessageService_Parcel + 57;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsCallback(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 79;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        INotificationSideChannelStub(function1, obj);
        int i4 = IPostMessageService_Parcel + 97;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 32 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) throws Throwable {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        StockPositionSSEStateConnection stockPositionSSEStateConnection = (StockPositionSSEStateConnection) objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 83;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockPositionFragmentViewModel, stockPositionSSEStateConnection);
        if (i3 == 0) {
            int i4 = 70 / 0;
        }
        int i5 = IPostMessageServiceStub + 93;
        IPostMessageService_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 69;
        int i3 = i2 % 128;
        IPostMessageServiceStub = i3;
        int i4 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = stockPositionFragmentViewModel.WakelockPlusApiCompanioncodec2;
        int i5 = i3 + 25;
        IPostMessageService_Parcel = i5 % 128;
        if (i5 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 63;
        IPostMessageService_Parcel = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            _BOUNDARY(stockPositionFragmentViewModel, th);
            throw null;
        }
        Unit unit_BOUNDARY = _BOUNDARY(stockPositionFragmentViewModel, th);
        int i3 = IPostMessageServiceStub + 29;
        IPostMessageService_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            return unit_BOUNDARY;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 51;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            return ICustomTabsService_Parcel(stockPositionFragmentViewModel, th);
        }
        ICustomTabsService_Parcel(stockPositionFragmentViewModel, th);
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 17;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), 1306090778, R.string.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage2, -1306090752);
        int i4 = IPostMessageService_Parcel + 111;
        IPostMessageServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 9;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        MediaBrowserCompatCallbackHandler(function1, obj);
        if (i3 == 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = IPostMessageServiceStub + 99;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private void ColorUtils(String str, String str2) {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -1849258417, R.string.IsEnabledMessage(), new Object[]{this, str, str2}, iIsEnabledMessage2, 1849258429);
    }

    private void IsEnabledMessage(String str, String str2) {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), 760107026, R.string.IsEnabledMessage(), new Object[]{this, str, str2}, iIsEnabledMessage2, -760106985);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onStop() {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -1837641101, R.string.IsEnabledMessage(), new Object[]{this}, iIsEnabledMessage2, 1837641138);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onStart() {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), 251459618, R.string.IsEnabledMessage(), new Object[]{this}, iIsEnabledMessage2, -251459584);
    }

    public final MutableLiveData<StockFooterPosition> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 41;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IPostMessageServiceDefault;
        }
        throw null;
    }

    public final SingleLiveEvent<StockPositionState> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        Object[] objArr = {this};
        return (SingleLiveEvent) ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -504029168, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), 504029191);
    }

    public final MutableLiveData<Boolean> WakelockPlusApiCompanioncodec2() {
        MutableLiveData<Boolean> mutableLiveData;
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub;
        int i3 = i2 + 119;
        IPostMessageService_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            mutableLiveData = this.IEngagementSignalsCallbackStubProxy;
            int i4 = 96 / 0;
        } else {
            mutableLiveData = this.IEngagementSignalsCallbackStubProxy;
        }
        int i5 = i2 + 39;
        IPostMessageService_Parcel = i5 % 128;
        if (i5 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<StockPositionFragmentViewFlipperState> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 9;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ICustomTabsCallbackStubProxy;
        }
        throw null;
    }

    public final MutableLiveData<Boolean> WakelockPlusApiCompanion() {
        Object[] objArr = {this};
        return (MutableLiveData) ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -2063024667, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), 2063024677);
    }

    public final MutableLiveData<Boolean> Messages_gKt() {
        Object[] objArr = {this};
        return (MutableLiveData) ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 434621624, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -434621584);
    }

    public final MutableLiveData<Boolean> WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 119;
        int i3 = i2 % 128;
        IPostMessageService_Parcel = i3;
        int i4 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.WakelockPlusApiCompanion;
        int i5 = i3 + 35;
        IPostMessageServiceStub = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 93 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<String> ToggleMessage() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 39;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ToggleMessage;
        }
        throw null;
    }

    public final MutableLiveData<String> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 59;
        int i3 = i2 % 128;
        IPostMessageServiceStub = i3;
        int i4 = i2 % 2;
        MutableLiveData<String> mutableLiveData = this.Messages_gKt;
        int i5 = i3 + 51;
        IPostMessageService_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<StockContainerPositionState> ColorUtils() {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 15;
        int i3 = i2 % 128;
        IPostMessageServiceStub = i3;
        int i4 = i2 % 2;
        MutableLiveData<StockContainerPositionState> mutableLiveData = this.ColorUtils;
        int i5 = i3 + 9;
        IPostMessageService_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final void ColorUtilsCompanion() {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -314527103, R.string.IsEnabledMessage(), new Object[]{this}, iIsEnabledMessage2, 314527112);
    }

    private void ColorUtils(String str, boolean z) {
        Object[] objArr = {this, str, Boolean.valueOf(z)};
        ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -1653000980, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), 1653000981);
    }

    private static final void MediaBrowserCompatMediaBrowserImplApi211(Function1 function1, Object obj) {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -1810948635, R.string.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage2, 1810948662);
    }

    private final void IEngagementSignalsCallback() {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -1404067712, R.string.IsEnabledMessage(), new Object[]{this}, iIsEnabledMessage2, 1404067747);
    }

    private static final void MediaBrowserCompatItemCallback(Function1 function1, Object obj) {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -1914802077, R.string.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage2, 1914802082);
    }

    private final void ICustomTabsServiceStub() {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -1883152907, R.string.IsEnabledMessage(), new Object[]{this}, iIsEnabledMessage2, 1883152931);
    }

    private final void IsEnabledMessage(StockPositionSSEStateConnection.Connected connected) {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), 208982382, R.string.IsEnabledMessage(), new Object[]{this, connected}, iIsEnabledMessage2, -208982374);
    }

    private final void ICustomTabsServiceDefault() {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), 1629338288, R.string.IsEnabledMessage(), new Object[]{this}, iIsEnabledMessage2, -1629338274);
    }

    private final void ColorUtilsCompanion(Throwable th, String str) {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -2005673158, R.string.IsEnabledMessage(), new Object[]{this, th, str}, iIsEnabledMessage2, 2005673160);
    }

    private static final Unit WakelockPlusApi(StockPositionFragmentViewModel stockPositionFragmentViewModel, Boolean bool) {
        Object[] objArr = {stockPositionFragmentViewModel, bool};
        return (Unit) ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 1781784212, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -1781784187);
    }

    private static final SingleSource ToggleMessageCompanion(StockPositionFragmentViewModel stockPositionFragmentViewModel, Boolean bool) {
        Object[] objArr = {stockPositionFragmentViewModel, bool};
        return (SingleSource) ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 31465875, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -31465855);
    }

    private static final void AudioAttributesImplApi26Parcelizer(Function1 function1, Object obj) {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), 1362806781, R.string.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage2, -1362806752);
    }

    private static final void ITrustedWebActivityService_Parcel(Function1 function1, Object obj) {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), 1306090778, R.string.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage2, -1306090752);
    }

    private final void IsEnabledMessageCompanion(List<StockPosition> list) {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -1259996036, R.string.IsEnabledMessage(), new Object[]{this, list}, iIsEnabledMessage2, 1259996049);
    }

    private static final Unit _CREATION(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        Object[] objArr = {stockPositionFragmentViewModel, th};
        return (Unit) ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -1955116476, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), 1955116483);
    }

    public static /* synthetic */ Unit CoroutineDebuggingKt(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 123;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            ICustomTabsCallback_Parcel(stockPositionFragmentViewModel, th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel(stockPositionFragmentViewModel, th);
        int i3 = IPostMessageService_Parcel + 25;
        IPostMessageServiceStub = i3 % 128;
        int i4 = i3 % 2;
        return unitICustomTabsCallback_Parcel;
    }

    public static /* synthetic */ void ITrustedWebActivityCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 17;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        AudioAttributesImplBaseParcelizer(function1, obj);
        int i4 = IPostMessageService_Parcel + 41;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 3 / 0;
        }
    }

    public static /* synthetic */ void FlutterError() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 9;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
    }

    public static /* synthetic */ Unit WakelockPlusApi(StockPositionFragmentViewModel stockPositionFragmentViewModel, List list) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 7;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCodec = WakelockPlusApiCodec(stockPositionFragmentViewModel, list);
        int i4 = IPostMessageServiceStub + 25;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return unitWakelockPlusApiCodec;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(StockPositionFragmentViewModel stockPositionFragmentViewModel, List list) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 95;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(stockPositionFragmentViewModel, list);
        int i4 = IPostMessageServiceStub + 37;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return unitWakelockPlusApiCompanioncodec2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IPostMessageServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 65;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityServiceStubProxy(function1, obj);
        if (i3 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource IEngagementSignalsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 73;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceAudioAttributesCompatParcelizer = AudioAttributesCompatParcelizer(function1, obj);
        if (i3 != 0) {
            int i4 = 57 / 0;
        }
        int i5 = IPostMessageService_Parcel + 27;
        IPostMessageServiceStub = i5 % 128;
        if (i5 % 2 == 0) {
            return singleSourceAudioAttributesCompatParcelizer;
        }
        throw null;
    }

    public static /* synthetic */ void IEngagementSignalsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 25;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityServiceStub(function1, obj);
        int i4 = IPostMessageService_Parcel + 35;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtils(StockPositionFragmentViewModel stockPositionFragmentViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 97;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        SingleSource singleSource = (SingleSource) ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), 31465875, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel, bool}, iIsEnabledMessage2, -31465855);
        int i4 = IPostMessageService_Parcel + 53;
        IPostMessageServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanioncodec2(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 3;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsServiceStub = ICustomTabsServiceStub(stockPositionFragmentViewModel, th);
        if (i3 != 0) {
            int i4 = 35 / 0;
        }
        int i5 = IPostMessageServiceStub + 101;
        IPostMessageService_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return unitICustomTabsServiceStub;
    }

    public static /* synthetic */ void IPostMessageService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 55;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        MediaBrowserCompatConnectionCallback(function1, obj);
        if (i3 == 0) {
            int i4 = 94 / 0;
        }
    }

    public static /* synthetic */ void IEngagementSignalsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 97;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        INotificationSideChannelStubProxy(function1, obj);
        if (i3 != 0) {
            int i4 = 73 / 0;
        }
        int i5 = IPostMessageServiceStub + 105;
        IPostMessageService_Parcel = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 53 / 0;
        }
    }

    public static /* synthetic */ void IEngagementSignalsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 83;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        read(function1, obj);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ICustomTabsService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 39;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        MediaBrowserCompatApi21Impl(function1, obj);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(StockPositionFragmentViewModel stockPositionFragmentViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 95;
        IPostMessageService_Parcel = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            _BOUNDARY(stockPositionFragmentViewModel);
            obj.hashCode();
            throw null;
        }
        Unit unit_BOUNDARY = _BOUNDARY(stockPositionFragmentViewModel);
        int i3 = IPostMessageService_Parcel + 123;
        IPostMessageServiceStub = i3 % 128;
        if (i3 % 2 == 0) {
            return unit_BOUNDARY;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanionExternalSyntheticLambda0(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        Object[] objArr = {stockPositionFragmentViewModel, th};
        return (Unit) ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 1208854524, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -1208854520);
    }

    public static /* synthetic */ void ICustomTabsServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 43;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        write(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = IPostMessageServiceStub + 55;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit Messages_gKt(StockPositionFragmentViewModel stockPositionFragmentViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 41;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            ICustomTabsCallbackDefault(stockPositionFragmentViewModel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitICustomTabsCallbackDefault = ICustomTabsCallbackDefault(stockPositionFragmentViewModel);
        int i3 = IPostMessageServiceStub + 93;
        IPostMessageService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        return unitICustomTabsCallbackDefault;
    }

    public static /* synthetic */ Unit WakelockPlusApiCodec(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 1;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIEngagementSignalsCallback = IEngagementSignalsCallback(stockPositionFragmentViewModel, th);
        int i4 = IPostMessageService_Parcel + 19;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 83 / 0;
        }
        return unitIEngagementSignalsCallback;
    }

    public static /* synthetic */ void ICustomTabsServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 95;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        MediaBrowserCompatConnectionCallbackConnectionCallbackInternal(function1, obj);
        if (i3 != 0) {
            int i4 = 8 / 0;
        }
        int i5 = IPostMessageServiceStub + 103;
        IPostMessageService_Parcel = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ void IEngagementSignalsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 91;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), 1362806781, R.string.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage2, -1362806752);
        int i4 = IPostMessageServiceStub + 25;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 28 / 0;
        }
    }

    public static /* synthetic */ Unit ArtificialStackFrames(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 63;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsServiceDefault = ICustomTabsServiceDefault(stockPositionFragmentViewModel, th);
        int i4 = IPostMessageService_Parcel + 95;
        IPostMessageServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return unitICustomTabsServiceDefault;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanionExternalSyntheticLambda1(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        Object[] objArr = {stockPositionFragmentViewModel, th};
        return (Unit) ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 242497125, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -242497092);
    }

    public static /* synthetic */ void ICustomTabsCallbackStub(Function1 function1, Object obj) {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -1287601686, R.string.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage2, 1287601716);
    }

    public static /* synthetic */ void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 51;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ICustomTabsCallback_Parcel(Function1 function1, Object obj) {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), 1868643189, R.string.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage2, -1868643171);
    }

    public static /* synthetic */ void ICustomTabsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 99;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallbackStub(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = IPostMessageServiceStub + 19;
        IPostMessageService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ICustomTabsService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 83;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        IconCompatParcelizer(function1, obj);
        if (i3 != 0) {
            int i4 = 5 / 0;
        }
        int i5 = IPostMessageServiceStub + 117;
        IPostMessageService_Parcel = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 70 / 0;
        }
    }

    public static /* synthetic */ Unit FlutterError(StockPositionFragmentViewModel stockPositionFragmentViewModel, Boolean bool) {
        Object[] objArr = {stockPositionFragmentViewModel, bool};
        return (Unit) ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 86598634, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -86598602);
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 13;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            ICustomTabsCallbackStub(stockPositionFragmentViewModel, th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitICustomTabsCallbackStub = ICustomTabsCallbackStub(stockPositionFragmentViewModel, th);
        int i3 = IPostMessageService_Parcel + 99;
        IPostMessageServiceStub = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 66 / 0;
        }
        return unitICustomTabsCallbackStub;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(StockPositionFragmentViewModel stockPositionFragmentViewModel) {
        Object[] objArr = {stockPositionFragmentViewModel};
        return (Unit) ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 1719553860, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -1719553832);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockPositionFragmentViewModel stockPositionFragmentViewModel, StockExchangeConnectionStateResult stockExchangeConnectionStateResult) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 63;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockPositionFragmentViewModel, stockExchangeConnectionStateResult);
        int i4 = IPostMessageServiceStub + 5;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(StockPositionFragmentViewModel stockPositionFragmentViewModel, List list) {
        Object[] objArr = {stockPositionFragmentViewModel, list};
        return (Unit) ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -1247672533, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), 1247672554);
    }

    public static /* synthetic */ void ICustomTabsServiceDefault(Function1 function1, Object obj) {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), 877820686, R.string.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage2, -877820647);
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 63;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsServiceStubProxy = ICustomTabsServiceStubProxy(stockPositionFragmentViewModel, th);
        int i4 = IPostMessageService_Parcel + 103;
        IPostMessageServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return unitICustomTabsServiceStubProxy;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockPositionFragmentViewModel stockPositionFragmentViewModel, List list) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 63;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unitArtificialStackFrames = ArtificialStackFrames(stockPositionFragmentViewModel, list);
        int i4 = IPostMessageService_Parcel + 29;
        IPostMessageServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return unitArtificialStackFrames;
    }

    public static /* synthetic */ Unit ToggleMessage(StockPositionFragmentViewModel stockPositionFragmentViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 7;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(stockPositionFragmentViewModel);
        if (i3 != 0) {
            int i4 = 29 / 0;
        }
        return unitWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ void _CREATION(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 11;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        MediaBrowserCompatCustomActionCallback(function1, obj);
        if (i3 == 0) {
            int i4 = 25 / 0;
        }
        int i5 = IPostMessageService_Parcel + 101;
        IPostMessageServiceStub = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ void ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 21;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        AudioAttributesImplApi21Parcelizer(function1, obj);
        int i4 = IPostMessageServiceStub + 27;
        IPostMessageService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit WakelockPlusApi(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        Object[] objArr = {stockPositionFragmentViewModel, th};
        return (Unit) ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 469841991, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -469841969);
    }

    public static /* synthetic */ void CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 45;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        RemoteActionCompatParcelizer(function1, obj);
        if (i3 != 0) {
            int i4 = 1 / 0;
        }
    }

    public static /* synthetic */ Unit Messages_gKt(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        Object[] objArr = {stockPositionFragmentViewModel, th};
        return (Unit) ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -1572202895, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), 1572202910);
    }

    public static /* synthetic */ Unit ToggleMessage(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 21;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIEngagementSignalsCallback_Parcel = IEngagementSignalsCallback_Parcel(stockPositionFragmentViewModel, th);
        if (i3 != 0) {
            int i4 = 5 / 0;
        }
        int i5 = IPostMessageService_Parcel + 49;
        IPostMessageServiceStub = i5 % 128;
        int i6 = i5 % 2;
        return unitIEngagementSignalsCallback_Parcel;
    }

    public static /* synthetic */ boolean FlutterError(StockPositionFragmentViewModel stockPositionFragmentViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 65;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        boolean zWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(stockPositionFragmentViewModel);
        int i4 = IPostMessageServiceStub + 73;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 82 / 0;
        }
        return zWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockPositionFragmentViewModel stockPositionFragmentViewModel, ConnectionResult connectionResult) {
        Object[] objArr = {stockPositionFragmentViewModel, connectionResult};
        return (Unit) ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 1734087914, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -1734087883);
    }

    public static /* synthetic */ void _BOUNDARY(Function1 function1, Object obj) {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), 1999765426, R.string.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage2, -1999765423);
    }

    public static /* synthetic */ void ColorUtils(StockPositionFragmentViewModel stockPositionFragmentViewModel) {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), 764660439, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel}, iIsEnabledMessage2, -764660420);
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockPositionFragmentViewModel stockPositionFragmentViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 125;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(stockPositionFragmentViewModel);
        int i4 = IPostMessageService_Parcel + 15;
        IPostMessageServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ void ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 9;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        INotificationSideChannel(function1, obj);
        int i4 = IPostMessageServiceStub + 53;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtils(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 53;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallback = ICustomTabsCallback(stockPositionFragmentViewModel, th);
        if (i3 != 0) {
            int i4 = 3 / 0;
        }
        return unitICustomTabsCallback;
    }

    public static /* synthetic */ void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 9;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityServiceDefault(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = IPostMessageServiceStub + 111;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 7 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockPositionFragmentViewModel stockPositionFragmentViewModel, StockPositionSSEStateConnection stockPositionSSEStateConnection) {
        Object[] objArr = {stockPositionFragmentViewModel, stockPositionSSEStateConnection};
        return (Unit) ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 524013708, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -524013697);
    }

    public static /* synthetic */ Unit FlutterError(StockPositionFragmentViewModel stockPositionFragmentViewModel, List list) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 27;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(stockPositionFragmentViewModel, list);
        int i4 = IPostMessageService_Parcel + 93;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 92 / 0;
        }
        return unitMessages_gKt;
    }

    public static /* synthetic */ void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 59;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        INotificationSideChannelDefault(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockPositionFragmentViewModel stockPositionFragmentViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 99;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(stockPositionFragmentViewModel, bool);
        int i4 = IPostMessageServiceStub + 57;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
        return unitToggleMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 29;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            IEngagementSignalsCallbackDefault(stockPositionFragmentViewModel, th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIEngagementSignalsCallbackDefault = IEngagementSignalsCallbackDefault(stockPositionFragmentViewModel, th);
        int i3 = IPostMessageService_Parcel + 85;
        IPostMessageServiceStub = i3 % 128;
        int i4 = i3 % 2;
        return unitIEngagementSignalsCallbackDefault;
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), 1264163212, R.string.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage2, -1264163176);
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 43;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        MediaBrowserCompatConnectionCallbackConnectionCallbackApi21(function1, obj);
        int i4 = IPostMessageServiceStub + 39;
        IPostMessageService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 83;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        INotificationSideChannel_Parcel(function1, obj);
        if (i3 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = IPostMessageService_Parcel + 29;
        IPostMessageServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 3;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallback_Parcel(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = IPostMessageService_Parcel + 113;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 77;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageServiceStub(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 15;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy(stockPositionFragmentViewModel, th);
        if (i3 != 0) {
            int i4 = 79 / 0;
        }
        return unitICustomTabsCallbackStubProxy;
    }

    public static /* synthetic */ void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 51;
        IPostMessageServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            int iIsEnabledMessage = R.string.IsEnabledMessage();
            int iIsEnabledMessage2 = R.string.IsEnabledMessage();
            ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -1810948635, R.string.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage2, 1810948662);
            int i3 = 66 / 0;
        } else {
            int iIsEnabledMessage3 = R.string.IsEnabledMessage();
            int iIsEnabledMessage4 = R.string.IsEnabledMessage();
            ColorUtilsCompanion(iIsEnabledMessage3, R.string.IsEnabledMessage(), -1810948635, R.string.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage4, 1810948662);
        }
        int i4 = IPostMessageServiceStub + 115;
        IPostMessageService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void WakelockPlusApi(Function1 function1, Object obj) {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), 2094304637, R.string.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage2, -2094304599);
    }

    public static /* synthetic */ void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 121;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallbackDefault(function1, obj);
        int i4 = IPostMessageService_Parcel + 91;
        IPostMessageServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 25;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            int iIsEnabledMessage = R.string.IsEnabledMessage();
            int iIsEnabledMessage2 = R.string.IsEnabledMessage();
            ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -1914802077, R.string.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage2, 1914802082);
            return;
        }
        int iIsEnabledMessage3 = R.string.IsEnabledMessage();
        int iIsEnabledMessage4 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage3, R.string.IsEnabledMessage(), -1914802077, R.string.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage4, 1914802082);
        int i3 = 3 / 0;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockPositionFragmentViewModel stockPositionFragmentViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 107;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallback = ICustomTabsCallback(stockPositionFragmentViewModel);
        int i4 = IPostMessageServiceStub + 49;
        IPostMessageService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unitICustomTabsCallback;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 105;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityService(function1, obj);
        int i4 = IPostMessageServiceStub + 19;
        IPostMessageService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 46 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), 136593308, R.string.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage2, -136593292);
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockPositionFragmentViewModel stockPositionFragmentViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 123;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(stockPositionFragmentViewModel, bool);
        int i4 = IPostMessageService_Parcel + 115;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 70 / 0;
        }
        return unitWakelockPlusApiCompanion;
    }

    public static /* synthetic */ Unit FlutterError(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        Object[] objArr = {stockPositionFragmentViewModel, th};
        return (Unit) ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -616688844, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), 616688850);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockPositionFragmentViewModel stockPositionFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 41;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        Unit unit = (Unit) ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), -1955116476, R.string.IsEnabledMessage(), new Object[]{stockPositionFragmentViewModel, th}, iIsEnabledMessage2, 1955116483);
        int i4 = IPostMessageService_Parcel + 103;
        IPostMessageServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockPositionFragmentViewModel stockPositionFragmentViewModel, Boolean bool) {
        Object[] objArr = {stockPositionFragmentViewModel, bool};
        return (Unit) ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), 718989766, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), -718989749);
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        int iIsEnabledMessage2 = R.string.IsEnabledMessage();
        ColorUtilsCompanion(iIsEnabledMessage, R.string.IsEnabledMessage(), 131028684, R.string.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage2, -131028684);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockPositionFragmentViewModel stockPositionFragmentViewModel, List list) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 73;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(stockPositionFragmentViewModel, list);
        if (i3 == 0) {
            int i4 = 85 / 0;
        }
        return unitWakelockPlusApiCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockPositionFragmentViewModel stockPositionFragmentViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 65;
        IPostMessageService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            ArtificialStackFrames(stockPositionFragmentViewModel);
            throw null;
        }
        Unit unitArtificialStackFrames = ArtificialStackFrames(stockPositionFragmentViewModel);
        int i3 = IPostMessageService_Parcel + 123;
        IPostMessageServiceStub = i3 % 128;
        int i4 = i3 % 2;
        return unitArtificialStackFrames;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageService_Parcel + 43;
        IPostMessageServiceStub = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallbackStubProxy(function1, obj);
        if (i3 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockPositionFragmentViewModel stockPositionFragmentViewModel, List list) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceStub + 55;
        IPostMessageService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(stockPositionFragmentViewModel, list);
        int i4 = IPostMessageService_Parcel + 1;
        IPostMessageServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 3 / 0;
        }
        return unitToggleMessage;
    }
}
