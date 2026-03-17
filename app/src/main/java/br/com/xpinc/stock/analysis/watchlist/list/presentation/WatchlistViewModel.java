package br.com.xpinc.stock.analysis.watchlist.list.presentation;

import android.os.Bundle;
import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.commons.shared.util.exceptions.StockWatchlistConnectionException;
import br.com.xpinc.commons.shared.util.exceptions.StockWatchlistException;
import br.com.xpinc.commons.shared.util.exceptions.StockWatchlistExchangeItemEmptyException;
import br.com.xpinc.commons.shared.util.exceptions.StockWatchlistTimeoutException;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalytics;
import br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor;
import br.com.xpinc.stock.analysis.watchlist.list.domain.exception.WatchlistEmptyException;
import br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO;
import br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistModel;
import br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistModelEmpty;
import br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistModelFull;
import br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO;
import br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistAction;
import br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistConnectionState;
import br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistState;
import br.com.xpinc.stock.analysis.watchlist.ordination.presentation.model.SymbolArgs;
import br.com.xpinc.stock.commons.exceptions.UnauthorizedException;
import br.com.xpinc.stock.commons.extensions.RXExtensionsKt;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.commonsui.onboarding.presentation.model.StockOnboardingItems;
import br.com.xpinc.stock.dynamic.domain.ActionControl;
import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.exchange.domain.model.Watchlist;
import io.flutter.plugins.webviewflutter.PigeonApiWebResourceError;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u007f2\u00020\u00012\u00020\u0002:\u0001\u007fBM\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\r\u001a\u00020\u000b\u0012\u000e\b\u0001\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0015J\u000f\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u0015J%\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u001a2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u001a2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0000¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u0013H\u0000¢\u0006\u0004\b \u0010\u0015J\u0017\u0010!\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u001aH\u0000¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u001aH\u0002¢\u0006\u0004\b#\u0010\"J\u0017\u0010$\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u001aH\u0000¢\u0006\u0004\b$\u0010\"J%\u0010#\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u001a2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020%0\u001bH\u0000¢\u0006\u0004\b#\u0010\u001eJ%\u0010!\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u001a2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020%0\u001bH\u0000¢\u0006\u0004\b!\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001f\u0010\"J%\u0010$\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u001a2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0000¢\u0006\u0004\b$\u0010\u001eJ\u000f\u0010&\u001a\u00020\u0013H\u0002¢\u0006\u0004\b&\u0010\u0015J\r\u0010'\u001a\u00020\u0013¢\u0006\u0004\b'\u0010\u0015J\r\u0010(\u001a\u00020\u0013¢\u0006\u0004\b(\u0010\u0015J\r\u0010)\u001a\u00020\u0013¢\u0006\u0004\b)\u0010\u0015J\u000f\u0010*\u001a\u00020\u0013H\u0002¢\u0006\u0004\b*\u0010\u0015J\u000f\u0010+\u001a\u00020\u0013H\u0002¢\u0006\u0004\b+\u0010\u0015J\u0017\u0010!\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020,H\u0000¢\u0006\u0004\b!\u0010-J\u001b\u0010!\u001a\u00020\u00132\n\u0010\u0004\u001a\u00060.j\u0002`/H\u0002¢\u0006\u0004\b!\u00100J\u001f\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020,H\u0002¢\u0006\u0004\b\u001d\u00101J\u001f\u0010#\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020,H\u0002¢\u0006\u0004\b#\u00101J\u001f\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u0002022\u0006\u0010\u0006\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001f\u00103J\r\u00104\u001a\u00020\u0013¢\u0006\u0004\b4\u0010\u0015J\r\u00105\u001a\u00020\u0013¢\u0006\u0004\b5\u0010\u0015J\r\u00106\u001a\u00020\u0013¢\u0006\u0004\b6\u0010\u0015J\r\u00107\u001a\u00020\u0013¢\u0006\u0004\b7\u0010\u0015J\r\u00108\u001a\u00020\u0013¢\u0006\u0004\b8\u0010\u0015J\r\u00109\u001a\u00020\u0013¢\u0006\u0004\b9\u0010\u0015J\r\u0010:\u001a\u00020\u0013¢\u0006\u0004\b:\u0010\u0015J\r\u0010;\u001a\u00020\u0013¢\u0006\u0004\b;\u0010\u0015J\u0015\u0010$\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020<¢\u0006\u0004\b$\u0010=J\u0015\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020>¢\u0006\u0004\b\u001d\u0010?J\u0015\u0010#\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020>¢\u0006\u0004\b#\u0010?J\u0015\u0010!\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020>¢\u0006\u0004\b!\u0010?J\u0015\u0010$\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u000202¢\u0006\u0004\b$\u0010@J\r\u0010A\u001a\u00020\u0013¢\u0006\u0004\bA\u0010\u0015J\r\u0010B\u001a\u00020\u0013¢\u0006\u0004\bB\u0010\u0015J\u000f\u0010C\u001a\u000202H\u0002¢\u0006\u0004\bC\u0010DJ\u0019\u0010$\u001a\u00020\u00132\b\u0010\u0004\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b$\u0010-J\u0013\u0010#\u001a\u00020\u000f*\u00020,H\u0002¢\u0006\u0004\b#\u0010EJ\r\u0010G\u001a\u00020F¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0013H\u0002¢\u0006\u0004\bI\u0010\u0015J\r\u0010J\u001a\u00020\u0013¢\u0006\u0004\bJ\u0010\u0015J\r\u0010K\u001a\u00020\u0013¢\u0006\u0004\bK\u0010\u0015J\r\u0010M\u001a\u00020L¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0013H\u0000¢\u0006\u0004\bO\u0010\u0015J\u000f\u0010P\u001a\u00020\u0013H\u0002¢\u0006\u0004\bP\u0010\u0015R\u0014\u0010$\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010!\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010SR\u0014\u0010#\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\u001f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\u001d\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010[\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010YR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010Q\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010^R\u0016\u0010`\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010^R\u0016\u0010b\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010aR\u0016\u0010c\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010^R\u001b\u0010_\u001a\u00020\u000f8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bV\u0010fR'\u0010j\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020h0\u001b0g8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010e\u001a\u0004\bb\u0010iR!\u0010n\u001a\b\u0012\u0004\u0012\u00020l0k8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b!\u0010e\u001a\u0004\b`\u0010mR!\u0010M\u001a\b\u0012\u0004\u0012\u00020o0g8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b(\u0010e\u001a\u0004\bX\u0010iR!\u0010q\u001a\b\u0012\u0004\u0012\u00020p0g8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bn\u0010e\u001a\u0004\bj\u0010iR!\u0010\\\u001a\b\u0012\u0004\u0012\u00020r0k8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bb\u0010e\u001a\u0004\bc\u0010mR!\u0010V\u001a\b\u0012\u0004\u0012\u00020s0k8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\bj\u0010e\u001a\u0004\bn\u0010mR!\u0010T\u001a\b\u0012\u0004\u0012\u00020t0k8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b[\u0010e\u001a\u0004\b_\u0010mR!\u0010X\u001a\b\u0012\u0004\u0012\u00020<0g8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b:\u0010e\u001a\u0004\bu\u0010iR!\u0010d\u001a\b\u0012\u0004\u0012\u00020v0g8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b;\u0010e\u001a\u0004\b\\\u0010iR!\u0010B\u001a\b\u0012\u0004\u0012\u00020v0g8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b'\u0010e\u001a\u0004\bT\u0010iR\u001b\u0010A\u001a\u00020w8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\bA\u0010e\u001a\u0004\bx\u0010yR\u0016\u0010u\u001a\u00020w8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bq\u0010zR\u001e\u00105\u001a\f\u0012\b\u0012\u0006*\u00020\u000f0\u000f0g8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bc\u0010{R$\u00108\u001a\f\u0012\b\u0012\u0006*\u00020\u000f0\u000f0g8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b`\u0010{\u001a\u0004\bd\u0010iR&\u0010(\u001a\f\u0012\b\u0012\u0006*\u00020\u000f0\u000f0g8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\bu\u0010{\u001a\u0004\bq\u0010iR\u0014\u0010'\u001a\u00020|8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010}R\u001b\u0010;\u001a\u00020\u000f8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\bM\u0010e\u001a\u0004\b~\u0010f"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/stock/dynamic/domain/ActionControl;", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/WatchlistInteractor;", "p0", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/WatchlistAnalytics;", "p1", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p2", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p3", "Lio/reactivex/Scheduler;", "p4", "p5", "Lio/reactivex/subjects/PublishSubject;", "", "p6", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/list/domain/WatchlistInteractor;Lbr/com/xpinc/stock/analysis/watchlist/list/domain/WatchlistAnalytics;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lio/reactivex/subjects/PublishSubject;)V", "", "onCreate", "()V", "onStart", "IconCompatParcelizer", "onStop", "INotificationSideChannel", "Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;Ljava/util/List;)V", "FlutterError", "AudioAttributesImplApi21Parcelizer", "IsEnabledMessage", "(Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;)V", "IsEnabledMessageCompanion", "ColorUtils", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "ITrustedWebActivityServiceStubProxy", "ICustomTabsServiceStubProxy", "IEngagementSignalsCallback", "IPostMessageServiceDefault", "ITrustedWebActivityCallbackStub", "INotificationSideChannel_Parcel", "", "(Ljava/lang/Throwable;)V", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "(Ljava/lang/Exception;)V", "(ZLjava/lang/Throwable;)V", "", "(Ljava/lang/String;Z)V", "IEngagementSignalsCallback_Parcel", "ICustomTabsCallbackStubProxy", "IEngagementSignalsCallbackStubProxy", "IPostMessageService", "ICustomTabsService_Parcel", "IEngagementSignalsCallbackStub", "IEngagementSignalsCallbackDefault", "ICustomTabsServiceStub", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;", "(Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;)V", "Landroid/os/Bundle;", "(Landroid/os/Bundle;)V", "(Ljava/lang/String;)V", "ICustomTabsCallback_Parcel", "ICustomTabsServiceDefault", "ITrustedWebActivityCallbackStubProxy", "()Ljava/lang/String;", "(Ljava/lang/Throwable;)Z", "", "IPostMessageServiceStub", "()Ljava/lang/Object;", "read", "IPostMessageServiceStubProxy", "ITrustedWebActivityCallbackDefault", "Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingItems;", "WakelockPlusApiCompanioncodec2", "()Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingItems;", "AudioAttributesCompatParcelizer", "INotificationSideChannelStubProxy", "ToggleMessageCompanion", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/WatchlistInteractor;", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/WatchlistAnalytics;", "ICustomTabsCallbackDefault", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "_CREATION", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "CoroutineDebuggingKt", "Lio/reactivex/Scheduler;", "WakelockPlusApi", "Messages_gKt", "ICustomTabsCallback", "Lio/reactivex/subjects/PublishSubject;", "Z", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanion", "Ljava/lang/String;", "ToggleMessage", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ICustomTabsCallbackStub", "Lkotlin/Lazy;", "()Z", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/ExchangeItemVO;", "()Landroidx/lifecycle/MutableLiveData;", "ArtificialStackFrames", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistAction;", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "WakelockPlusApiCodec", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistState;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistListState;", "_BOUNDARY", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistFilterLoadingState;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistLoadingState;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistConnectionState;", "ICustomTabsService", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistShowHideState;", "", "ITrustedWebActivityService", "()I", "I", "Landroidx/lifecycle/MutableLiveData;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "INotificationSideChannelDefault", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistViewModel extends BaseViewModel implements ActionControl {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ICustomTabsService_Parcel = 0;
    private static int IEngagementSignalsCallbackStubProxy = 1;
    private static int IPostMessageService = 0;
    private static int IPostMessageServiceDefault = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Lazy _CREATION;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CompositeDisposable ICustomTabsServiceStubProxy;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ArtificialStackFrames;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final PublishSubject<Boolean> WakelockPlusApi;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final CrashReporter IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Lazy ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private MutableLiveData<Boolean> IEngagementSignalsCallback;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private String ToggleMessage;

    /* JADX INFO: renamed from: ICustomTabsServiceStub, reason: from kotlin metadata */
    private final Lazy ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: ICustomTabsServiceStubProxy, reason: from kotlin metadata */
    private final Lazy ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: IEngagementSignalsCallback, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackDefault, reason: from kotlin metadata */
    private final Lazy CoroutineDebuggingKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCodec;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final WatchlistAnalytics IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Lazy ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Lazy ICustomTabsCallback;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final WatchlistInteractor ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Scheduler Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final Lazy _BOUNDARY;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> ICustomTabsService_Parcel;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Lazy ICustomTabsServiceStub;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private int ICustomTabsService;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final RemoteConfigRepository FlutterError;

    /* JADX WARN: Removed duplicated region for block: B:131:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object ColorUtilsCompanion(int r6, java.lang.Object[] r7, int r8, int r9, int r10, int r11, int r12) {
        /*
            Method dump skipped, instruction units count: 596
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.ColorUtilsCompanion(int, java.lang.Object[], int, int, int, int, int):java.lang.Object");
    }

    @Inject
    public WatchlistViewModel(WatchlistInteractor watchlistInteractor, WatchlistAnalytics watchlistAnalytics, CrashReporter crashReporter, RemoteConfigRepository remoteConfigRepository, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, @Named(IsEnabledMessage = "publisherViewPagerWatchlist") PublishSubject<Boolean> publishSubject) {
        Intrinsics.checkNotNullParameter(watchlistInteractor, "");
        Intrinsics.checkNotNullParameter(watchlistAnalytics, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(publishSubject, "");
        this.ColorUtils = watchlistInteractor;
        this.IsEnabledMessage = watchlistAnalytics;
        this.IsEnabledMessageCompanion = crashReporter;
        this.FlutterError = remoteConfigRepository;
        this.ColorUtilsCompanion = scheduler;
        this.Messages_gKt = scheduler2;
        this.WakelockPlusApi = publishSubject;
        this.WakelockPlusApiCompanion = true;
        this.ToggleMessage = "";
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda66
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 115;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Boolean boolValueOf = Boolean.valueOf(WatchlistViewModel.WakelockPlusApiCompanion(this.FlutterError));
                int i4 = IsEnabledMessageCompanion + 59;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return boolValueOf;
            }
        });
        this.ArtificialStackFrames = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 9;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    int iColorUtils = PigeonApiWebResourceError.ColorUtils();
                    return (MutableLiveData) WatchlistViewModel.ColorUtilsCompanion(725995589, new Object[0], PigeonApiWebResourceError.ColorUtils(), -725995561, iColorUtils, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                }
                int iColorUtils2 = PigeonApiWebResourceError.ColorUtils();
                int i3 = 32 / 0;
                return (MutableLiveData) WatchlistViewModel.ColorUtilsCompanion(725995589, new Object[0], PigeonApiWebResourceError.ColorUtils(), -725995561, iColorUtils2, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
            }
        });
        this.WakelockPlusApiCodec = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 49;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return WatchlistViewModel.IsEnabledMessageCompanion();
                }
                WatchlistViewModel.IsEnabledMessageCompanion();
                throw null;
            }
        });
        this.WakelockPlusApiCompanioncodec2 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 125;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    WatchlistViewModel.ToggleMessageCompanion();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                MutableLiveData mutableLiveDataToggleMessageCompanion = WatchlistViewModel.ToggleMessageCompanion();
                int i3 = IsEnabledMessageCompanion + 59;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return mutableLiveDataToggleMessageCompanion;
            }
        });
        this._BOUNDARY = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 9;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataColorUtilsCompanion = WatchlistViewModel.ColorUtilsCompanion();
                int i4 = IsEnabledMessageCompanion + 53;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return mutableLiveDataColorUtilsCompanion;
                }
                throw null;
            }
        });
        this.ICustomTabsCallback = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 57;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventFlutterError = WatchlistViewModel.FlutterError();
                int i4 = IsEnabledMessageCompanion + 31;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventFlutterError;
            }
        });
        this._CREATION = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 121;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventMessages_gKt = WatchlistViewModel.Messages_gKt();
                int i4 = IsEnabledMessage + 55;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventMessages_gKt;
            }
        });
        this.ICustomTabsCallbackDefault = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 35;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventWakelockPlusApi = WatchlistViewModel.WakelockPlusApi();
                if (i3 != 0) {
                    int i4 = 46 / 0;
                }
                return singleLiveEventWakelockPlusApi;
            }
        });
        this.CoroutineDebuggingKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 17;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return WatchlistViewModel.IsEnabledMessage();
                }
                WatchlistViewModel.IsEnabledMessage();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.ICustomTabsCallbackStub = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 117;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataToggleMessageCompanion = WatchlistViewModel.ToggleMessageCompanion(this.IsEnabledMessage);
                int i4 = ColorUtils + 115;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return mutableLiveDataToggleMessageCompanion;
                }
                throw null;
            }
        });
        this.ICustomTabsServiceDefault = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda75
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 15;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataIsEnabledMessageCompanion = WatchlistViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
                int i4 = ColorUtilsCompanion + 15;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return mutableLiveDataIsEnabledMessageCompanion;
            }
        });
        this.ICustomTabsCallback_Parcel = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda76
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 33;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Integer numValueOf = Integer.valueOf(((Integer) WatchlistViewModel.ColorUtilsCompanion(-1477157413, new Object[]{this.ColorUtils}, PigeonApiWebResourceError.ColorUtils(), 1477157422, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils())).intValue());
                int i4 = IsEnabledMessage + 21;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return numValueOf;
                }
                throw null;
            }
        });
        Boolean bool = Boolean.FALSE;
        this.ICustomTabsCallbackStubProxy = new MutableLiveData<>(bool);
        this.ICustomTabsService_Parcel = new MutableLiveData<>(bool);
        this.IEngagementSignalsCallback = new MutableLiveData<>(Boolean.TRUE);
        this.ICustomTabsServiceStubProxy = new CompositeDisposable();
        this.ICustomTabsServiceStub = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda77
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Boolean boolValueOf;
                int i = 2 % 2;
                int i2 = ColorUtils + 23;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    boolValueOf = Boolean.valueOf(WatchlistViewModel.WakelockPlusApi(this.ColorUtilsCompanion));
                    int i3 = 25 / 0;
                } else {
                    boolValueOf = Boolean.valueOf(WatchlistViewModel.WakelockPlusApi(this.ColorUtilsCompanion));
                }
                int i4 = IsEnabledMessageCompanion + 107;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return boolValueOf;
                }
                throw null;
            }
        });
        AudioAttributesCompatParcelizer();
    }

    private static final boolean ICustomTabsCallback_Parcel(WatchlistViewModel watchlistViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 37;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        boolean zIsEnabledMessage = watchlistViewModel.FlutterError.IsEnabledMessage("stocks_disable_recycler_view_animation");
        int i4 = ICustomTabsService_Parcel + 37;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 61 / 0;
        }
        return zIsEnabledMessage;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        WatchlistViewModel watchlistViewModel = (WatchlistViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 75;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        boolean zBooleanValue = ((Boolean) watchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1.getValue()).booleanValue();
        int i4 = IPostMessageServiceDefault + 85;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return Boolean.valueOf(zBooleanValue);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final MutableLiveData ITrustedWebActivityCallback() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = ICustomTabsService_Parcel + 109;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<List<ExchangeItemVO>> ToggleMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 123;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<List<ExchangeItemVO>> mutableLiveData = (MutableLiveData) this.ArtificialStackFrames.getValue();
        int i4 = ICustomTabsService_Parcel + 85;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 48 / 0;
        }
        return mutableLiveData;
    }

    private static /* synthetic */ Object ICustomTabsService(Object[] objArr) {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = IPostMessageServiceDefault + 91;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 45 / 0;
        }
        return singleLiveEvent;
    }

    public final SingleLiveEvent<WatchlistAction> WakelockPlusApiCompanion() {
        SingleLiveEvent<WatchlistAction> singleLiveEvent;
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 15;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCodec.getValue();
            int i3 = 78 / 0;
        } else {
            singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCodec.getValue();
        }
        int i4 = IPostMessageServiceDefault + 123;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static /* synthetic */ Object ICustomTabsCallbackStub(Object[] objArr) {
        WatchlistViewModel watchlistViewModel = (WatchlistViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 71;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        MutableLiveData mutableLiveData = (MutableLiveData) watchlistViewModel.WakelockPlusApiCompanioncodec2.getValue();
        int i3 = IPostMessageServiceDefault + 51;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        return mutableLiveData;
    }

    private static final MutableLiveData RemoteActionCompatParcelizer() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = IPostMessageServiceDefault + 17;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = ICustomTabsService_Parcel + 93;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<WatchlistListState> ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 65;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<WatchlistListState> mutableLiveData = (MutableLiveData) this._BOUNDARY.getValue();
        int i4 = IPostMessageServiceDefault + 7;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    private static final SingleLiveEvent ITrustedWebActivityCallback_Parcel() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = IPostMessageServiceDefault + 83;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SingleLiveEvent<WatchlistFilterLoadingState> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 77;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<WatchlistFilterLoadingState> singleLiveEvent = (SingleLiveEvent) this.ICustomTabsCallback.getValue();
        int i4 = IPostMessageServiceDefault + 51;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static /* synthetic */ Object ICustomTabsCallbackStubProxy(Object[] objArr) {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = IPostMessageServiceDefault + 77;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IEngagementSignalsCallback_Parcel(Object[] objArr) {
        WatchlistViewModel watchlistViewModel = (WatchlistViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 115;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) watchlistViewModel._CREATION.getValue();
        int i4 = ICustomTabsService_Parcel + 51;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent ITrustedWebActivityServiceDefault() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ICustomTabsService_Parcel + 3;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    public final SingleLiveEvent<WatchlistConnectionState> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 113;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<WatchlistConnectionState> singleLiveEvent = (SingleLiveEvent) this.ICustomTabsCallbackDefault.getValue();
        int i4 = IPostMessageServiceDefault + 107;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    private static final MutableLiveData INotificationSideChannelStub() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = IPostMessageServiceDefault + 93;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<WatchlistVO> ICustomTabsService() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 33;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return (MutableLiveData) this.CoroutineDebuggingKt.getValue();
        }
        throw null;
    }

    private static /* synthetic */ Object _BOUNDARY(Object[] objArr) {
        WatchlistViewModel watchlistViewModel = (WatchlistViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 33;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveData = (MutableLiveData) watchlistViewModel.ICustomTabsCallbackStub.getValue();
        int i4 = ICustomTabsService_Parcel + 91;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return mutableLiveData;
        }
        throw null;
    }

    private static final MutableLiveData IEngagementSignalsCallback(WatchlistViewModel watchlistViewModel) {
        WatchlistShowHideState watchlistShowHideState;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (watchlistViewModel.ColorUtils.IsEnabledMessageCompanion()) {
            int i2 = IPostMessageServiceDefault + 11;
            ICustomTabsService_Parcel = i2 % 128;
            int i3 = i2 % 2;
            watchlistShowHideState = WatchlistShowHideState.ColorUtils;
        } else {
            watchlistShowHideState = WatchlistShowHideState.IsEnabledMessageCompanion;
            int i4 = IPostMessageServiceDefault + 7;
            ICustomTabsService_Parcel = i4 % 128;
            int i5 = i4 % 2;
        }
        mutableLiveData.setValue(watchlistShowHideState);
        return mutableLiveData;
    }

    public final MutableLiveData<WatchlistShowHideState> ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 39;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            return (MutableLiveData) this.ICustomTabsServiceDefault.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final MutableLiveData IEngagementSignalsCallbackDefault(WatchlistViewModel watchlistViewModel) {
        WatchlistShowHideState watchlistShowHideState;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (!watchlistViewModel.ColorUtils.WakelockPlusApi()) {
            watchlistShowHideState = WatchlistShowHideState.IsEnabledMessageCompanion;
        } else {
            int i2 = IPostMessageServiceDefault + 101;
            ICustomTabsService_Parcel = i2 % 128;
            if (i2 % 2 != 0) {
                WatchlistShowHideState watchlistShowHideState2 = WatchlistShowHideState.ColorUtils;
                throw null;
            }
            watchlistShowHideState = WatchlistShowHideState.ColorUtils;
        }
        mutableLiveData.setValue(watchlistShowHideState);
        int i3 = ICustomTabsService_Parcel + 81;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        return mutableLiveData;
    }

    private static final int ICustomTabsCallbackStubProxy(WatchlistViewModel watchlistViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 15;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            return watchlistViewModel.FlutterError.ToggleMessage();
        }
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        watchlistViewModel.FlutterError.ToggleMessage();
        throw null;
    }

    private final int ITrustedWebActivityService() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 15;
        IPostMessageServiceDefault = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ((Number) this.ICustomTabsCallback_Parcel.getValue()).intValue();
            throw null;
        }
        int iIntValue = ((Number) this.ICustomTabsCallback_Parcel.getValue()).intValue();
        int i3 = ICustomTabsService_Parcel + 77;
        IPostMessageServiceDefault = i3 % 128;
        if (i3 % 2 != 0) {
            return iIntValue;
        }
        obj.hashCode();
        throw null;
    }

    private final boolean INotificationSideChannelDefault() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 25;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return ((Boolean) this.ICustomTabsServiceStub.getValue()).booleanValue();
        }
        int i3 = 62 / 0;
        return ((Boolean) this.ICustomTabsServiceStub.getValue()).booleanValue();
    }

    private static final boolean ICustomTabsServiceDefault(WatchlistViewModel watchlistViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 79;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        boolean zIsEnabledMessage = watchlistViewModel.FlutterError.IsEnabledMessage("stock_position_snapshot_bff");
        int i4 = ICustomTabsService_Parcel + 49;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        return zIsEnabledMessage;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 19;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        this.WakelockPlusApiCompanion = true;
        int i4 = IPostMessageServiceDefault + 65;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 119;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            super.onStart();
            IconCompatParcelizer();
            int i3 = ICustomTabsService_Parcel + 45;
            IPostMessageServiceDefault = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 49 / 0;
                return;
            }
            return;
        }
        super.onStart();
        IconCompatParcelizer();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0019, code lost:
    
        if (r11.FlutterError.ICustomTabsCallback_Parcel() != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0023, code lost:
    
        if ((!r11.FlutterError.ICustomTabsCallback_Parcel()) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0025, code lost:
    
        r11.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
        ColorUtilsCompanion(174269086, new java.lang.Object[]{r11}, io.flutter.plugins.webviewflutter.PigeonApiWebResourceError.ColorUtils(), -174269072, io.flutter.plugins.webviewflutter.PigeonApiWebResourceError.ColorUtils(), io.flutter.plugins.webviewflutter.PigeonApiWebResourceError.ColorUtils(), io.flutter.plugins.webviewflutter.PigeonApiWebResourceError.ColorUtils());
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0044, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0045, code lost:
    
        r11.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
        AudioAttributesImplApi21Parcelizer();
        r1 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.IPostMessageServiceDefault + 19;
        br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.ICustomTabsService_Parcel = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
    
        if ((r1 % 2) != 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0055, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
    
        r0 = null;
        r0.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005a, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void IconCompatParcelizer() {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.IPostMessageServiceDefault
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.ICustomTabsService_Parcel = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1c
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r1 = r11.FlutterError
            boolean r1 = r1.ICustomTabsCallback_Parcel()
            r4 = 73
            int r4 = r4 / r3
            if (r1 == 0) goto L25
            goto L45
        L1c:
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r1 = r11.FlutterError
            boolean r1 = r1.ICustomTabsCallback_Parcel()
            r1 = r1 ^ r2
            if (r1 == 0) goto L45
        L25:
            r11.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            java.lang.Object[] r5 = new java.lang.Object[r2]
            r5[r3] = r11
            int r8 = io.flutter.plugins.webviewflutter.PigeonApiWebResourceError.ColorUtils()
            int r6 = io.flutter.plugins.webviewflutter.PigeonApiWebResourceError.ColorUtils()
            int r10 = io.flutter.plugins.webviewflutter.PigeonApiWebResourceError.ColorUtils()
            int r9 = io.flutter.plugins.webviewflutter.PigeonApiWebResourceError.ColorUtils()
            r7 = -174269072(0xfffffffff59cdd70, float:-3.977E32)
            r4 = 174269086(0xa63229e, float:1.0936163E-32)
            ColorUtilsCompanion(r4, r5, r6, r7, r8, r9, r10)
            return
        L45:
            r11.WakelockPlusApiCompanionExternalSyntheticLambda0 = r3
            r11.AudioAttributesImplApi21Parcelizer()
            int r1 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.IPostMessageServiceDefault
            int r1 = r1 + 19
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.ICustomTabsService_Parcel = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L56
            return
        L56:
            r0 = 0
            r0.hashCode()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.IconCompatParcelizer():void");
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onStop() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 25;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        super.onStop();
        INotificationSideChannel_Parcel();
        int i4 = ICustomTabsService_Parcel + 121;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 89 / 0;
        }
    }

    private final void INotificationSideChannel() {
        int i = 2 % 2;
        WatchlistAnalytics.DefaultImpls.IsEnabledMessage(this.IsEnabledMessage, "WatchList.ListenConnection");
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Observable<StockExchangeConnectionState> observableFlutterError = this.ColorUtils.FlutterError();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda22
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 67;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel watchlistViewModel = this.IsEnabledMessageCompanion;
                StockExchangeConnectionState stockExchangeConnectionState = (StockExchangeConnectionState) obj;
                if (i4 == 0) {
                    return WatchlistViewModel.IsEnabledMessageCompanion(watchlistViewModel, stockExchangeConnectionState);
                }
                WatchlistViewModel.IsEnabledMessageCompanion(watchlistViewModel, stockExchangeConnectionState);
                throw null;
            }
        };
        Consumer<? super StockExchangeConnectionState> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda33
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 67;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    WatchlistViewModel.ColorUtilsCompanion(-1638789218, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), 1638789244, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                } else {
                    WatchlistViewModel.ColorUtilsCompanion(-1638789218, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), 1638789244, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                    throw null;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda44
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 25;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitWakelockPlusApiCompanioncodec2 = WatchlistViewModel.WakelockPlusApiCompanioncodec2(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = ColorUtils + 1;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitWakelockPlusApiCompanioncodec2;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableFlutterError.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda55
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 29;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel.ICustomTabsServiceDefault(function12, obj);
                int i5 = ColorUtils + 33;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = IPostMessageServiceDefault + 11;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ICustomTabsServiceDefault(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 57;
        ICustomTabsService_Parcel = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        obj2.hashCode();
        throw null;
    }

    private static final void AudioAttributesCompatParcelizer(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 81;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ICustomTabsService_Parcel + 23;
        IPostMessageServiceDefault = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 43 / 0;
        }
    }

    private static final Unit ColorUtils(WatchlistViewModel watchlistViewModel, StockExchangeConnectionState stockExchangeConnectionState) {
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        Reflection.getOrCreateKotlinClass(stockExchangeConnectionState.getClass()).getSimpleName();
        if (!(!(stockExchangeConnectionState instanceof StockExchangeConnectionState.CONNECTED))) {
            watchlistViewModel.ToggleMessage = ((StockExchangeConnectionState.CONNECTED) stockExchangeConnectionState).getServerName();
            if (watchlistViewModel.FlutterError._CREATION()) {
                watchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1().postValue(new WatchlistConnectionState.Connected(watchlistViewModel.ToggleMessage));
            } else {
                watchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1().postValue(new WatchlistConnectionState.Connected(""));
                i = IPostMessageServiceDefault + 17;
                ICustomTabsService_Parcel = i % 128;
                int i3 = i % 2;
            }
        } else if (stockExchangeConnectionState instanceof StockExchangeConnectionState.CONNECTING) {
            watchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1().postValue(new WatchlistConnectionState.Connecting(watchlistViewModel.ITrustedWebActivityCallbackStubProxy()));
        } else {
            WatchlistAnalytics.DefaultImpls.IsEnabledMessage(watchlistViewModel.IsEnabledMessage, "WatchList.Connection.Disconnected");
            watchlistViewModel.IsEnabledMessage.WakelockPlusApi();
            watchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1().postValue(WatchlistConnectionState.Disconnected.INSTANCE);
            i = ICustomTabsService_Parcel + 83;
            IPostMessageServiceDefault = i % 128;
            int i32 = i % 2;
        }
        return Unit.INSTANCE;
    }

    private static final Unit ICustomTabsCallbackStub(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 19;
        IPostMessageServiceDefault = i2 % 128;
        String str = "";
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            watchlistViewModel.IsEnabledMessage.IsEnabledMessageCompanion("WatchList.Connection.Error", th);
            watchlistViewModel.IsEnabledMessage.WakelockPlusApi();
            watchlistViewModel.FlutterError._CREATION();
            throw null;
        }
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        watchlistViewModel.IsEnabledMessage.IsEnabledMessageCompanion("WatchList.Connection.Error", th);
        watchlistViewModel.IsEnabledMessage.WakelockPlusApi();
        if (watchlistViewModel.FlutterError._CREATION()) {
            SingleLiveEvent<WatchlistConnectionState> singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda1 = watchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1();
            String message = th.getMessage();
            if (message == null) {
                int i3 = IPostMessageServiceDefault + 51;
                ICustomTabsService_Parcel = i3 % 128;
                int i4 = i3 % 2;
            } else {
                str = message;
            }
            singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda1.setValue(new WatchlistConnectionState.ConnectionError(str));
        }
        watchlistViewModel.IsEnabledMessageCompanion.ColorUtils(new StockWatchlistConnectionException("Error on listenConnectionEvents", th), watchlistViewModel.ToggleMessage);
        Unit unit = Unit.INSTANCE;
        int i5 = ICustomTabsService_Parcel + 105;
        IPostMessageServiceDefault = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 10 / 0;
        }
        return unit;
    }

    private void ColorUtilsCompanion(final Watchlist p0, List<Quote> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        getCompositeDisposable().ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Flowable<List<Quote>> flowableObserveOn = this.ColorUtils.ColorUtilsCompanion(p1).subscribeOn(this.Messages_gKt).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda46
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 49;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) WatchlistViewModel.ColorUtilsCompanion(-762581784, new Object[]{this.ColorUtilsCompanion}, PigeonApiWebResourceError.ColorUtils(), 762581813, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                int i5 = IsEnabledMessage + 7;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit;
                }
                throw null;
            }
        };
        Flowable<List<Quote>> flowableDoOnSubscribe = flowableObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda47
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 51;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel.WakelockPlusApiCodec(function1, obj);
                int i5 = FlutterError + 95;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 12 / 0;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda48
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 29;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    WatchlistViewModel.ColorUtils(this.FlutterError, p0, (List) obj);
                    throw null;
                }
                Unit unitColorUtils = WatchlistViewModel.ColorUtils(this.FlutterError, p0, (List) obj);
                int i4 = ColorUtilsCompanion + 39;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtils;
            }
        };
        Consumer<? super List<Quote>> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda49
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 103;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel.IEngagementSignalsCallbackDefault(function12, obj);
                int i5 = IsEnabledMessage + 7;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 26 / 0;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda50
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 119;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel watchlistViewModel = this.ColorUtilsCompanion;
                Throwable th = (Throwable) obj;
                if (i4 != 0) {
                    return WatchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1(watchlistViewModel, th);
                }
                WatchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1(watchlistViewModel, th);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda51
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 61;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel.ColorUtilsCompanion(-374038436, new Object[]{function13, obj}, PigeonApiWebResourceError.ColorUtils(), 374038440, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                int i5 = IsEnabledMessageCompanion + 43;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = ICustomTabsService_Parcel + 71;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final void IPostMessageServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 29;
        IPostMessageServiceDefault = i2 % 128;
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

    private static final Unit _CREATION(WatchlistViewModel watchlistViewModel) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 85;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            watchlistViewModel.INotificationSideChannel();
            unit = Unit.INSTANCE;
            int i3 = 72 / 0;
        } else {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            watchlistViewModel.INotificationSideChannel();
            unit = Unit.INSTANCE;
        }
        int i4 = ICustomTabsService_Parcel + 89;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IEngagementSignalsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 77;
        ICustomTabsService_Parcel = i2 % 128;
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

    private static /* synthetic */ Object IPostMessageServiceDefault(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 103;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        throw null;
    }

    private static final Unit ToggleMessageCompanion(WatchlistViewModel watchlistViewModel, Watchlist watchlist, List list) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 29;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            Intrinsics.checkNotNullParameter(watchlist, "");
            Intrinsics.checkNotNull(list);
            watchlistViewModel.ColorUtils(watchlist, (List<Quote>) list);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        Intrinsics.checkNotNullParameter(watchlist, "");
        Intrinsics.checkNotNull(list);
        watchlistViewModel.ColorUtils(watchlist, (List<Quote>) list);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        watchlistViewModel.IsEnabledMessage.IsEnabledMessageCompanion("WatchList.ListeningQuote.Error", th);
        CrashReporter.DefaultImpls.IsEnabledMessageCompanion(watchlistViewModel.IsEnabledMessageCompanion, new StockWatchlistException("error listening quote", th));
        Intrinsics.checkNotNull(th);
        ColorUtilsCompanion(1894852646, new Object[]{watchlistViewModel, th}, PigeonApiWebResourceError.ColorUtils(), -1894852614, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        Unit unit = Unit.INSTANCE;
        int i2 = ICustomTabsService_Parcel + 111;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private void FlutterError(final Watchlist p0, List<Quote> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        getCompositeDisposable().ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Flowable<List<Quote>> flowableObserveOn = this.ColorUtils.ColorUtils(p1).subscribeOn(this.Messages_gKt).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda57
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 51;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel watchlistViewModel = this.IsEnabledMessageCompanion;
                if (i4 != 0) {
                    return WatchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1(watchlistViewModel);
                }
                WatchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1(watchlistViewModel);
                throw null;
            }
        };
        Flowable<List<Quote>> flowableDoOnSubscribe = flowableObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda58
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 95;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    WatchlistViewModel.ICustomTabsCallback_Parcel(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                WatchlistViewModel.ICustomTabsCallback_Parcel(function1, obj);
                int i4 = ColorUtils + 41;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda59
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 85;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = WatchlistViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion, p0, (List) obj);
                int i5 = FlutterError + 111;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        Consumer<? super List<Quote>> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda60
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 33;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel.ICustomTabsCallbackDefault(function12, obj);
                if (i4 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda61
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 119;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) WatchlistViewModel.ColorUtilsCompanion(-1600447760, new Object[]{this.ColorUtils, (Throwable) obj}, PigeonApiWebResourceError.ColorUtils(), 1600447768, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                int i5 = IsEnabledMessageCompanion + 11;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda62
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 77;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel.ICustomTabsServiceStubProxy(function13, obj);
                int i5 = IsEnabledMessage + 125;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = ICustomTabsService_Parcel + 37;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ITrustedWebActivityCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 57;
        IPostMessageServiceDefault = i2 % 128;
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

    private static /* synthetic */ Object ICustomTabsCallback_Parcel(Object[] objArr) {
        WatchlistViewModel watchlistViewModel = (WatchlistViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 29;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            watchlistViewModel.INotificationSideChannel();
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        watchlistViewModel.INotificationSideChannel();
        Unit unit2 = Unit.INSTANCE;
        int i3 = IPostMessageServiceDefault + 53;
        ICustomTabsService_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        throw null;
    }

    private static final void IPostMessageServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 61;
        IPostMessageServiceDefault = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ICustomTabsService_Parcel + 63;
        IPostMessageServiceDefault = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    private static final void ITrustedWebActivityServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 11;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsService_Parcel + 37;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit Messages_gKt(WatchlistViewModel watchlistViewModel, Watchlist watchlist, List list) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 17;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            Intrinsics.checkNotNullParameter(watchlist, "");
            Intrinsics.checkNotNull(list);
            watchlistViewModel.ColorUtils(watchlist, (List<Quote>) list);
            unit = Unit.INSTANCE;
            int i3 = 55 / 0;
        } else {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            Intrinsics.checkNotNullParameter(watchlist, "");
            Intrinsics.checkNotNull(list);
            watchlistViewModel.ColorUtils(watchlist, (List<Quote>) list);
            unit = Unit.INSTANCE;
        }
        int i4 = IPostMessageServiceDefault + 105;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit _CREATION(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        watchlistViewModel.IsEnabledMessage.IsEnabledMessageCompanion("WatchList.ListeningQuoteWithDetail.Error", th);
        watchlistViewModel.IsEnabledMessageCompanion.ColorUtils(new StockWatchlistException("error listening quote with detail", th), watchlistViewModel.ToggleMessage);
        Intrinsics.checkNotNull(th);
        ColorUtilsCompanion(1894852646, new Object[]{watchlistViewModel, th}, PigeonApiWebResourceError.ColorUtils(), -1894852614, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        Unit unit = Unit.INSTANCE;
        int i2 = IPostMessageServiceDefault + 29;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 6 / 0;
        }
        return unit;
    }

    private void AudioAttributesImplApi21Parcelizer() {
        int i = 2 % 2;
        getCompositeDisposable().ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Maybe<Watchlist> maybeObserveOn = this.ColorUtils.ColorUtils(ICustomTabsService().getValue()).subscribeOn(this.Messages_gKt).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda37
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 7;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel watchlistViewModel = this.ColorUtilsCompanion;
                if (i4 == 0) {
                    return WatchlistViewModel.Messages_gKt(watchlistViewModel);
                }
                WatchlistViewModel.Messages_gKt(watchlistViewModel);
                throw null;
            }
        };
        Maybe<Watchlist> maybeDoOnSubscribe = maybeObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda38
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 111;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    WatchlistViewModel.ColorUtilsCompanion(-1101306493, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), 1101306512, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                } else {
                    WatchlistViewModel.ColorUtilsCompanion(-1101306493, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), 1101306512, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                    throw null;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda39
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 43;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitMessages_gKt = WatchlistViewModel.Messages_gKt(this.ColorUtils, (Throwable) obj);
                int i5 = IsEnabledMessage + 65;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitMessages_gKt;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Maybe<Watchlist> maybeDoOnError = maybeDoOnSubscribe.doOnError(new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda40
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 7;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel.ICustomTabsCallbackStub(function12, obj);
                int i5 = FlutterError + 55;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 5 / 0;
                }
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda41
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 17;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = WatchlistViewModel.IsEnabledMessage(this.ColorUtilsCompanion, (Watchlist) obj);
                if (i4 == 0) {
                    int i5 = 10 / 0;
                }
                return unitIsEnabledMessage;
            }
        };
        Consumer<? super Watchlist> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda42
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 33;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel.Messages_gKt(function13, obj);
                int i5 = IsEnabledMessage + 33;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 18 / 0;
                }
            }
        };
        final Function1 function14 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda43
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 121;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitArtificialStackFrames = WatchlistViewModel.ArtificialStackFrames(this.FlutterError, (Throwable) obj);
                int i5 = ColorUtils + 51;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitArtificialStackFrames;
            }
        };
        compositeDisposable.ColorUtilsCompanion(maybeDoOnError.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda45
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 21;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel.WakelockPlusApiCompanioncodec2(function14, obj);
                int i5 = IsEnabledMessage + 101;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = ICustomTabsService_Parcel + 47;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IPostMessageServiceStubProxy(Object[] objArr) {
        WatchlistViewModel watchlistViewModel = (WatchlistViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 99;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            watchlistViewModel.INotificationSideChannel();
            watchlistViewModel.ToggleMessage().getValue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        watchlistViewModel.INotificationSideChannel();
        List<ExchangeItemVO> value = watchlistViewModel.ToggleMessage().getValue();
        if ((value == null || value.isEmpty()) && watchlistViewModel.WakelockPlusApiCompanion) {
            ((SingleLiveEvent) ColorUtilsCompanion(-71275397, new Object[]{watchlistViewModel}, PigeonApiWebResourceError.ColorUtils(), 71275433, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils())).setValue(WatchlistLoadingState.IsEnabledMessageCompanion);
            watchlistViewModel.WakelockPlusApiCompanion = false;
            int i3 = ICustomTabsService_Parcel + 111;
            IPostMessageServiceDefault = i3 % 128;
            int i4 = i3 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final void ITrustedWebActivityCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 79;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = IPostMessageServiceDefault + 107;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit _BOUNDARY(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        watchlistViewModel.IsEnabledMessage.IsEnabledMessageCompanion("WatchList.getWatchlistObject.Error", th);
        watchlistViewModel.IsEnabledMessageCompanion.FlutterError(new StockWatchlistException("mobile-center/v1/watchlists/{code}", th));
        if (watchlistViewModel.FlutterError._CREATION()) {
            SingleLiveEvent<WatchlistConnectionState> singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda1 = watchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1();
            String message = th.getMessage();
            singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda1.setValue(new WatchlistConnectionState.ConnectionError(message != null ? message : ""));
        }
        if (((SingleLiveEvent) ColorUtilsCompanion(-71275397, new Object[]{watchlistViewModel}, PigeonApiWebResourceError.ColorUtils(), 71275433, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils())).getValue() != WatchlistLoadingState.ColorUtils) {
            int i2 = IPostMessageServiceDefault + 73;
            int i3 = i2 % 128;
            ICustomTabsService_Parcel = i3;
            int i4 = i2 % 2;
            if (!(th instanceof TimeoutException)) {
                int i5 = i3 + 123;
                IPostMessageServiceDefault = i5 % 128;
                if (i5 % 2 == 0) {
                    ((SingleLiveEvent) ColorUtilsCompanion(-71275397, new Object[]{watchlistViewModel}, PigeonApiWebResourceError.ColorUtils(), 71275433, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils())).setValue(WatchlistLoadingState.ColorUtils);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                ((SingleLiveEvent) ColorUtilsCompanion(-71275397, new Object[]{watchlistViewModel}, PigeonApiWebResourceError.ColorUtils(), 71275433, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils())).setValue(WatchlistLoadingState.ColorUtils);
            }
        }
        watchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0().setValue(WatchlistFilterLoadingState.FlutterError);
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 53;
        IPostMessageServiceDefault = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        obj2.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(WatchlistViewModel watchlistViewModel, Watchlist watchlist) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 1;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        Intrinsics.checkNotNull(watchlist);
        watchlistViewModel.IsEnabledMessageCompanion(watchlist);
        watchlistViewModel.IsEnabledMessage(watchlist);
        Unit unit = Unit.INSTANCE;
        int i4 = IPostMessageServiceDefault + 125;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void ITrustedWebActivityServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 123;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsService_Parcel + 35;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit ICustomTabsCallbackDefault(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 123;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        watchlistViewModel.IsEnabledMessage.IsEnabledMessageCompanion("WatchList.WatchlistObject.Error", th);
        Intrinsics.checkNotNull(th);
        ColorUtilsCompanion(1894852646, new Object[]{watchlistViewModel, th}, PigeonApiWebResourceError.ColorUtils(), -1894852614, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        Unit unit = Unit.INSTANCE;
        int i4 = IPostMessageServiceDefault + 21;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private void IsEnabledMessage(Watchlist p0) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 113;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError.ICustomTabsCallback_Parcel();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (!this.FlutterError.ICustomTabsCallback_Parcel()) {
            ColorUtilsCompanion(-571338719, new Object[]{this, p0}, PigeonApiWebResourceError.ColorUtils(), 571338754, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        } else {
            if (p0.getSymbols().isEmpty()) {
                ArtificialStackFrames().setValue(WatchlistListState.FlutterError);
                return;
            }
            FlutterError(p0);
            ArtificialStackFrames().setValue(WatchlistListState.ColorUtils);
            int i3 = IPostMessageServiceDefault + 59;
            ICustomTabsService_Parcel = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0098 A[PHI: r13
      0x0098: PHI (r13v3 br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO) = 
      (r13v2 br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO)
      (r13v10 br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO)
     binds: [B:20:0x0096, B:17:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion(br.com.xpinc.stock.exchange.domain.model.Watchlist r13) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.IsEnabledMessageCompanion(br.com.xpinc.stock.exchange.domain.model.Watchlist):void");
    }

    private static /* synthetic */ Object IEngagementSignalsCallbackStub(Object[] objArr) {
        final WatchlistViewModel watchlistViewModel = (WatchlistViewModel) objArr[0];
        final Watchlist watchlist = (Watchlist) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlist, "");
        CompositeDisposable compositeDisposable = watchlistViewModel.getCompositeDisposable();
        Flowable<List<Quote>> flowableObserveOn = watchlistViewModel.ColorUtils.IsEnabledMessage(watchlist).subscribeOn(watchlistViewModel.Messages_gKt).observeOn(watchlistViewModel.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda32
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 121;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = WatchlistViewModel.IsEnabledMessage(this.ColorUtilsCompanion, watchlist, (List) obj);
                int i5 = IsEnabledMessage + 53;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 54 / 0;
                }
                return unitIsEnabledMessage;
            }
        };
        Consumer<? super List<Quote>> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda34
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 95;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    WatchlistViewModel.IsEnabledMessageCompanion(function1, obj);
                    int i4 = 83 / 0;
                } else {
                    WatchlistViewModel.IsEnabledMessageCompanion(function1, obj);
                }
                int i5 = IsEnabledMessage + 41;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda35
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 105;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = WatchlistViewModel.ColorUtilsCompanion(this.ColorUtils, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 119;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda36
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 69;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    WatchlistViewModel.ColorUtilsCompanion(-331183764, new Object[]{function12, obj}, PigeonApiWebResourceError.ColorUtils(), 331183765, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                    obj2.hashCode();
                    throw null;
                }
                WatchlistViewModel.ColorUtilsCompanion(-331183764, new Object[]{function12, obj}, PigeonApiWebResourceError.ColorUtils(), 331183765, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                int i4 = FlutterError + 31;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = ICustomTabsService_Parcel + 7;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private static /* synthetic */ Object IPostMessageService(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 73;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageServiceDefault + 55;
        ICustomTabsService_Parcel = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ITrustedWebActivityCallback(Object[] objArr) {
        WatchlistViewModel watchlistViewModel = (WatchlistViewModel) objArr[0];
        Watchlist watchlist = (Watchlist) objArr[1];
        List<Quote> list = (List) objArr[2];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 93;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            Intrinsics.checkNotNullParameter(watchlist, "");
            Intrinsics.checkNotNull(list);
            watchlistViewModel.ColorUtils(watchlist, list);
            watchlistViewModel.FlutterError(watchlist, list);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        Intrinsics.checkNotNullParameter(watchlist, "");
        Intrinsics.checkNotNull(list);
        watchlistViewModel.ColorUtils(watchlist, list);
        watchlistViewModel.FlutterError(watchlist, list);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ICustomTabsService_Parcel + 77;
        IPostMessageServiceDefault = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        throw null;
    }

    private static final void ITrustedWebActivityServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 113;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 39 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = IPostMessageServiceDefault + 109;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ICustomTabsCallback_Parcel(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        watchlistViewModel.IsEnabledMessage.IsEnabledMessageCompanion("WatchList.QuoteListWithDetail.Error", th);
        watchlistViewModel.IsEnabledMessageCompanion.ColorUtils(new StockWatchlistException("error getQuoteWithDetail", th), watchlistViewModel.ToggleMessage);
        Intrinsics.checkNotNull(th);
        ColorUtilsCompanion(1894852646, new Object[]{watchlistViewModel, th}, PigeonApiWebResourceError.ColorUtils(), -1894852614, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        Unit unit = Unit.INSTANCE;
        int i2 = ICustomTabsService_Parcel + 121;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void IsEnabledMessageCompanion(final Watchlist p0, final List<SecurityListResponse> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<List<Quote>> singleObserveOn = this.ColorUtils.IsEnabledMessageCompanion(p1).subscribeOn(this.Messages_gKt).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda63
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 31;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = WatchlistViewModel.FlutterError(this.FlutterError, p0, p1, (List) obj);
                int i5 = IsEnabledMessage + 65;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        };
        Consumer<? super List<Quote>> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda64
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 63;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel.WakelockPlusApiCompanion(function1, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda65
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 91;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = WatchlistViewModel.IsEnabledMessage(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = IsEnabledMessage + 9;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda67
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 55;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel.ICustomTabsCallback(function12, obj);
                int i5 = IsEnabledMessage + 59;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        }));
        int i2 = IPostMessageServiceDefault + 55;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ITrustedWebActivityCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 115;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 53 / 0;
        }
    }

    private static final Unit IsEnabledMessageCompanion(WatchlistViewModel watchlistViewModel, Watchlist watchlist, List list, List list2) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 107;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            Intrinsics.checkNotNullParameter(watchlist, "");
            Intrinsics.checkNotNullParameter(list, "");
            watchlistViewModel.ToggleMessageCompanion = true;
            Intrinsics.checkNotNull(list2);
            watchlistViewModel.ColorUtils(watchlist, (List<Quote>) list2);
            ColorUtilsCompanion(55110979, new Object[]{watchlistViewModel, watchlist, list}, PigeonApiWebResourceError.ColorUtils(), -55110968, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        } else {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            Intrinsics.checkNotNullParameter(watchlist, "");
            Intrinsics.checkNotNullParameter(list, "");
            watchlistViewModel.ToggleMessageCompanion = true;
            Intrinsics.checkNotNull(list2);
            watchlistViewModel.ColorUtils(watchlist, (List<Quote>) list2);
            ColorUtilsCompanion(55110979, new Object[]{watchlistViewModel, watchlist, list}, PigeonApiWebResourceError.ColorUtils(), -55110968, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        }
        return Unit.INSTANCE;
    }

    private static final Unit CoroutineDebuggingKt(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        watchlistViewModel.IsEnabledMessage.IsEnabledMessageCompanion("WatchList.QuoteSnapshot.Error", th);
        watchlistViewModel.IsEnabledMessageCompanion.FlutterError(new StockWatchlistException("/analysis/v1/api/quote/symbols", th));
        Intrinsics.checkNotNull(th);
        ColorUtilsCompanion(1894852646, new Object[]{watchlistViewModel, th}, PigeonApiWebResourceError.ColorUtils(), -1894852614, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        Unit unit = Unit.INSTANCE;
        int i2 = IPostMessageServiceDefault + 5;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 57 / 0;
        }
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object WakelockPlusApiCompanionExternalSyntheticLambda1(java.lang.Object[] r6) {
        /*
            r0 = 0
            r0 = r6[r0]
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel r0 = (br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel) r0
            r1 = 1
            r2 = r6[r1]
            br.com.xpinc.stock.exchange.domain.model.Watchlist r2 = (br.com.xpinc.stock.exchange.domain.model.Watchlist) r2
            r3 = 2
            r6 = r6[r3]
            java.util.List r6 = (java.util.List) r6
            int r4 = r3 % r3
            int r4 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.IPostMessageServiceDefault
            int r4 = r4 + 37
            int r5 = r4 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.ICustomTabsService_Parcel = r5
            int r4 = r4 % r3
            java.lang.String r5 = ""
            if (r4 == 0) goto L2e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r5)
            r1 = r6
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L78
            goto L3e
        L2e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r5)
            r4 = r6
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            r1 = r1 ^ r4
            if (r1 == 0) goto L78
        L3e:
            io.reactivex.disposables.CompositeDisposable r1 = r0.getCompositeDisposable()
            br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor r4 = r0.ColorUtils
            io.reactivex.Flowable r6 = r4.FlutterError(r6)
            io.reactivex.Scheduler r4 = r0.Messages_gKt
            io.reactivex.Flowable r6 = r6.subscribeOn(r4)
            io.reactivex.Scheduler r4 = r0.ColorUtilsCompanion
            io.reactivex.Flowable r6 = r6.observeOn(r4)
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda10 r4 = new br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda10
            r4.<init>()
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda12 r2 = new br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda12
            r2.<init>()
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda13 r4 = new br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda13
            r4.<init>()
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda14 r0 = new br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda14
            r0.<init>()
            io.reactivex.disposables.Disposable r6 = r6.subscribe(r2, r0)
            r1.ColorUtilsCompanion(r6)
            int r6 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.IPostMessageServiceDefault
            int r6 = r6 + 103
            int r0 = r6 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.ICustomTabsService_Parcel = r0
            int r6 = r6 % r3
        L78:
            int r6 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.ICustomTabsService_Parcel
            int r6 = r6 + 49
            int r0 = r6 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.IPostMessageServiceDefault = r0
            int r6 = r6 % r3
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1(java.lang.Object[]):java.lang.Object");
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 87;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = 91 / 0;
        return null;
    }

    private static final Unit ToggleMessage(WatchlistViewModel watchlistViewModel, Watchlist watchlist, List list) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 95;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            Intrinsics.checkNotNullParameter(watchlist, "");
            Intrinsics.checkNotNull(list);
            watchlistViewModel.ColorUtilsCompanion(watchlist, (List<Quote>) list);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        Intrinsics.checkNotNullParameter(watchlist, "");
        Intrinsics.checkNotNull(list);
        watchlistViewModel.ColorUtilsCompanion(watchlist, (List<Quote>) list);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void AudioAttributesImplApi21Parcelizer(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 53;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsService_Parcel + 97;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit ICustomTabsCallbackStubProxy(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 21;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        watchlistViewModel.IsEnabledMessage.IsEnabledMessageCompanion("WatchList.SubscribeQuote.Error", th);
        Intrinsics.checkNotNull(th);
        ColorUtilsCompanion(1894852646, new Object[]{watchlistViewModel, th}, PigeonApiWebResourceError.ColorUtils(), -1894852614, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        Unit unit = Unit.INSTANCE;
        int i4 = IPostMessageServiceDefault + 61;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void FlutterError(final Watchlist p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<List<SecurityListResponse>> singleObserveOn = this.ColorUtils.IsEnabledMessageCompanion(p0).subscribeOn(this.Messages_gKt).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda52
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 15;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel watchlistViewModel = this.IsEnabledMessageCompanion;
                if (i4 != 0) {
                    return WatchlistViewModel.ColorUtilsCompanion(watchlistViewModel, p0, (List) obj);
                }
                Unit unitColorUtilsCompanion = WatchlistViewModel.ColorUtilsCompanion(watchlistViewModel, p0, (List) obj);
                int i5 = 43 / 0;
                return unitColorUtilsCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda53
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 57;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel.IEngagementSignalsCallback(function1, obj);
                int i5 = FlutterError + 107;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }, new WatchlistViewModel$$ExternalSyntheticLambda56(new WatchlistViewModel$$ExternalSyntheticLambda54(this))));
        int i2 = ICustomTabsService_Parcel + 43;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ITrustedWebActivityService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 103;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 34 / 0;
        }
    }

    private static final void ITrustedWebActivityCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 73;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = IPostMessageServiceDefault + 35;
        ICustomTabsService_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 40 / 0;
        }
    }

    private static final Unit WakelockPlusApi(WatchlistViewModel watchlistViewModel, Watchlist watchlist, List list) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 15;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            Intrinsics.checkNotNullParameter(watchlist, "");
            Intrinsics.checkNotNull(list);
            watchlistViewModel.IsEnabledMessageCompanion(watchlist, (List<SecurityListResponse>) list);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        Intrinsics.checkNotNullParameter(watchlist, "");
        Intrinsics.checkNotNull(list);
        watchlistViewModel.IsEnabledMessageCompanion(watchlist, (List<SecurityListResponse>) list);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ICustomTabsCallback(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        watchlistViewModel.IsEnabledMessage.IsEnabledMessageCompanion("WatchList.GetSecurityList.Error", th);
        watchlistViewModel.IsEnabledMessageCompanion.FlutterError(new StockWatchlistException("/analysis/v1/api/securitylist/symbols", th));
        watchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
        Intrinsics.checkNotNull(th);
        ColorUtilsCompanion(1894852646, new Object[]{watchlistViewModel, th}, PigeonApiWebResourceError.ColorUtils(), -1894852614, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        Unit unit = Unit.INSTANCE;
        int i2 = ICustomTabsService_Parcel + 69;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private void ColorUtils(Watchlist p0, List<Quote> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        WatchlistModel watchlistModelIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion(p0, p1);
        ICustomTabsService().setValue(watchlistModelIsEnabledMessageCompanion.getWatchlistVO());
        WakelockPlusApiCompanionExternalSyntheticLambda0().setValue(WatchlistFilterLoadingState.FlutterError);
        if (((SingleLiveEvent) ColorUtilsCompanion(-71275397, new Object[]{this}, PigeonApiWebResourceError.ColorUtils(), 71275433, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils())).getValue() != WatchlistLoadingState.ColorUtils) {
            int i2 = ICustomTabsService_Parcel + 11;
            IPostMessageServiceDefault = i2 % 128;
            int i3 = i2 % 2;
            ((SingleLiveEvent) ColorUtilsCompanion(-71275397, new Object[]{this}, PigeonApiWebResourceError.ColorUtils(), 71275433, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils())).setValue(WatchlistLoadingState.ColorUtils);
            int i4 = IPostMessageServiceDefault + 79;
            ICustomTabsService_Parcel = i4 % 128;
            int i5 = i4 % 2;
        }
        ((MutableLiveData) ColorUtilsCompanion(288191364, new Object[]{this}, PigeonApiWebResourceError.ColorUtils(), -288191339, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils())).setValue(WatchlistState.Success.INSTANCE);
        ToggleMessage().setValue(watchlistModelIsEnabledMessageCompanion.getWatchlistVO().getExchanges());
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        final WatchlistViewModel watchlistViewModel = (WatchlistViewModel) objArr[0];
        int i = 2 % 2;
        watchlistViewModel.getCompositeDisposable().ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = watchlistViewModel.getCompositeDisposable();
        Flowable<WatchlistModel> flowableObserveOn = watchlistViewModel.ColorUtils.IsEnabledMessageCompanion(watchlistViewModel.ICustomTabsService().getValue()).subscribeOn(watchlistViewModel.Messages_gKt).observeOn(watchlistViewModel.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda17
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 29;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = WatchlistViewModel.ColorUtils(this.IsEnabledMessageCompanion);
                int i5 = ColorUtilsCompanion + 71;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        };
        Flowable<WatchlistModel> flowableDoOnSubscribe = flowableObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda19
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 115;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel.ArtificialStackFrames(function1, obj);
                int i5 = IsEnabledMessage + 59;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda20
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitWakelockPlusApi;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 113;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    unitWakelockPlusApi = WatchlistViewModel.WakelockPlusApi(this.IsEnabledMessage, (Throwable) obj);
                    int i4 = 87 / 0;
                } else {
                    unitWakelockPlusApi = WatchlistViewModel.WakelockPlusApi(this.IsEnabledMessage, (Throwable) obj);
                }
                int i5 = ColorUtilsCompanion + 97;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitWakelockPlusApi;
            }
        };
        Flowable<WatchlistModel> flowableDoOnError = flowableDoOnSubscribe.doOnError(new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda21
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 43;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel.ICustomTabsServiceStub(function12, obj);
                int i5 = FlutterError + 1;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 92 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableDoOnError, "");
        Flowable flowableIsEnabledMessage = RXExtensionsKt.IsEnabledMessage(flowableDoOnError, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda23
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 91;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    WatchlistViewModel.FlutterError(this.IsEnabledMessageCompanion, (WatchlistModel) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitFlutterError = WatchlistViewModel.FlutterError(this.IsEnabledMessageCompanion, (WatchlistModel) obj);
                int i4 = ColorUtilsCompanion + 115;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unitFlutterError;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda24
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 123;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = WatchlistViewModel.IsEnabledMessage(this.ColorUtilsCompanion, (WatchlistModel) obj);
                int i5 = ColorUtils + 107;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        Flowable flowableDoOnNext = flowableIsEnabledMessage.doOnNext(new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda25
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 103;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    WatchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0(function13, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                WatchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0(function13, obj);
                int i4 = ColorUtilsCompanion + 93;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 32 / 0;
                }
            }
        });
        final Function1 function14 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda26
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 27;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    WatchlistViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (WatchlistModel) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = WatchlistViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (WatchlistModel) obj);
                int i4 = ColorUtilsCompanion + 81;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 92 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        };
        Consumer consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda27
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 55;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel._CREATION(function14, obj);
                if (i4 == 0) {
                    int i5 = 46 / 0;
                }
            }
        };
        final Function1 function15 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda28
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 117;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel watchlistViewModel2 = this.IsEnabledMessageCompanion;
                Throwable th = (Throwable) obj;
                if (i4 == 0) {
                    return WatchlistViewModel.ColorUtils(watchlistViewModel2, th);
                }
                WatchlistViewModel.ColorUtils(watchlistViewModel2, th);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableDoOnNext.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda18
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 69;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    WatchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1(function15, obj);
                    int i4 = 13 / 0;
                } else {
                    WatchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1(function15, obj);
                }
                int i5 = FlutterError + 95;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        }));
        int i2 = ICustomTabsService_Parcel + 9;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 41 / 0;
        }
        return null;
    }

    private static final void INotificationSideChannelDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 119;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 87 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessageCompanion(java.lang.Object[] r11) {
        /*
            r0 = 0
            r11 = r11[r0]
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel r11 = (br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel) r11
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.ICustomTabsService_Parcel
            r3 = 1
            int r2 = r2 + r3
            int r4 = r2 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.IPostMessageServiceDefault = r4
            int r2 = r2 % r1
            java.lang.String r2 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r2)
            r11.INotificationSideChannel()
            androidx.lifecycle.MutableLiveData r2 = r11.ToggleMessage()
            java.lang.Object r2 = r2.getValue()
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto L34
            int r4 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.IPostMessageServiceDefault
            int r4 = r4 + 7
            int r5 = r4 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.ICustomTabsService_Parcel = r5
            int r4 = r4 % r1
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L9c
        L34:
            boolean r2 = r11.WakelockPlusApiCompanion
            if (r2 == r3) goto L39
            goto L9c
        L39:
            int r2 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.ICustomTabsService_Parcel
            int r2 = r2 + 17
            int r4 = r2 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.IPostMessageServiceDefault = r4
            int r2 = r2 % r1
            if (r2 != 0) goto L67
            java.lang.Object[] r5 = new java.lang.Object[r3]
            r5[r0] = r11
            int r8 = io.flutter.plugins.webviewflutter.PigeonApiWebResourceError.ColorUtils()
            int r6 = io.flutter.plugins.webviewflutter.PigeonApiWebResourceError.ColorUtils()
            int r10 = io.flutter.plugins.webviewflutter.PigeonApiWebResourceError.ColorUtils()
            int r9 = io.flutter.plugins.webviewflutter.PigeonApiWebResourceError.ColorUtils()
            r7 = 71275433(0x43f93a9, float:2.2519744E-36)
            r4 = -71275397(0xfffffffffbc06c7b, float:-1.9982425E36)
            java.lang.Object r2 = ColorUtilsCompanion(r4, r5, r6, r7, r8, r9, r10)
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r2 = (br.com.xpinc.mobile.commons.livedata.SingleLiveEvent) r2
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistLoadingState r3 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistLoadingState.IsEnabledMessageCompanion
            goto L89
        L67:
            java.lang.Object[] r5 = new java.lang.Object[r3]
            r5[r0] = r11
            int r8 = io.flutter.plugins.webviewflutter.PigeonApiWebResourceError.ColorUtils()
            int r6 = io.flutter.plugins.webviewflutter.PigeonApiWebResourceError.ColorUtils()
            int r10 = io.flutter.plugins.webviewflutter.PigeonApiWebResourceError.ColorUtils()
            int r9 = io.flutter.plugins.webviewflutter.PigeonApiWebResourceError.ColorUtils()
            r7 = 71275433(0x43f93a9, float:2.2519744E-36)
            r4 = -71275397(0xfffffffffbc06c7b, float:-1.9982425E36)
            java.lang.Object r2 = ColorUtilsCompanion(r4, r5, r6, r7, r8, r9, r10)
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r2 = (br.com.xpinc.mobile.commons.livedata.SingleLiveEvent) r2
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistLoadingState r3 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistLoadingState.IsEnabledMessageCompanion
        L89:
            r2.setValue(r3)
            r11.WakelockPlusApiCompanion = r0
            int r11 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.ICustomTabsService_Parcel
            int r11 = r11 + 61
            int r0 = r11 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.IPostMessageServiceDefault = r0
            int r11 = r11 % r1
            if (r11 != 0) goto L9c
            r11 = 3
            int r11 = r11 % 5
        L9c:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.IsEnabledMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    private static final void INotificationSideChannelStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 69;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 31 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ICustomTabsService_Parcel + 61;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 45 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ICustomTabsService_Parcel(java.lang.Object[] r22) {
        /*
            Method dump skipped, instruction units count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.ICustomTabsService_Parcel(java.lang.Object[]):java.lang.Object");
    }

    private static final Unit ColorUtilsCompanion(WatchlistViewModel watchlistViewModel, WatchlistModel watchlistModel) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 19;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            watchlistViewModel.ICustomTabsService().setValue(watchlistModel.getWatchlistVO());
            watchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0().setValue(WatchlistFilterLoadingState.FlutterError);
            ((SingleLiveEvent) ColorUtilsCompanion(-71275397, new Object[]{watchlistViewModel}, PigeonApiWebResourceError.ColorUtils(), 71275433, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils())).getValue();
            WatchlistLoadingState watchlistLoadingState = WatchlistLoadingState.ColorUtils;
            throw null;
        }
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        watchlistViewModel.ICustomTabsService().setValue(watchlistModel.getWatchlistVO());
        watchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0().setValue(WatchlistFilterLoadingState.FlutterError);
        if (((SingleLiveEvent) ColorUtilsCompanion(-71275397, new Object[]{watchlistViewModel}, PigeonApiWebResourceError.ColorUtils(), 71275433, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils())).getValue() != WatchlistLoadingState.ColorUtils) {
            ((SingleLiveEvent) ColorUtilsCompanion(-71275397, new Object[]{watchlistViewModel}, PigeonApiWebResourceError.ColorUtils(), 71275433, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils())).setValue(WatchlistLoadingState.ColorUtils);
        }
        ((MutableLiveData) ColorUtilsCompanion(288191364, new Object[]{watchlistViewModel}, PigeonApiWebResourceError.ColorUtils(), -288191339, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils())).setValue(WatchlistState.Success.INSTANCE);
        watchlistViewModel.IsEnabledMessage.FlutterError(watchlistModel.getWatchlistVO().getName(), watchlistModel.getWatchlistVO().getExchanges().size());
        Unit unit = Unit.INSTANCE;
        int i3 = ICustomTabsService_Parcel + 59;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    private static final void INotificationSideChannel_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 35;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit ColorUtils(WatchlistViewModel watchlistViewModel, WatchlistModel watchlistModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        watchlistViewModel.IPostMessageServiceStub();
        Object obj = null;
        if (!(!(watchlistModel instanceof WatchlistModelFull))) {
            int i2 = IPostMessageServiceDefault + 47;
            ICustomTabsService_Parcel = i2 % 128;
            if (i2 % 2 != 0) {
                watchlistViewModel.ArtificialStackFrames().setValue(WatchlistListState.ColorUtils);
                throw null;
            }
            watchlistViewModel.ArtificialStackFrames().setValue(WatchlistListState.ColorUtils);
        } else {
            if (!(watchlistModel instanceof WatchlistModelEmpty)) {
                throw new NoWhenBranchMatchedException();
            }
            int i3 = IPostMessageServiceDefault + 91;
            ICustomTabsService_Parcel = i3 % 128;
            if (i3 % 2 != 0) {
                watchlistViewModel.ArtificialStackFrames().setValue(WatchlistListState.FlutterError);
                obj.hashCode();
                throw null;
            }
            watchlistViewModel.ArtificialStackFrames().setValue(WatchlistListState.FlutterError);
        }
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsService_Parcel + 81;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    private static final void read(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 13;
        IPostMessageServiceDefault = i2 % 128;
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

    private static final void INotificationSideChannelStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 53;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageServiceDefault + 11;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 98 / 0;
        }
    }

    private static final Unit WakelockPlusApiCompanion(WatchlistViewModel watchlistViewModel, WatchlistModel watchlistModel) {
        MutableLiveData<List<ExchangeItemVO>> mutableLiveDataToggleMessage;
        List<ExchangeItemVO> exchanges;
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 41;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            watchlistViewModel.ICustomTabsService = 1;
            mutableLiveDataToggleMessage = watchlistViewModel.ToggleMessage();
            exchanges = watchlistModel.getWatchlistVO().getExchanges();
        } else {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            watchlistViewModel.ICustomTabsService = 0;
            mutableLiveDataToggleMessage = watchlistViewModel.ToggleMessage();
            exchanges = watchlistModel.getWatchlistVO().getExchanges();
        }
        mutableLiveDataToggleMessage.setValue(exchanges);
        return Unit.INSTANCE;
    }

    private static final Unit ICustomTabsService(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 117;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            watchlistViewModel.IsEnabledMessage.IsEnabledMessageCompanion("WatchList.GetWatchlist.Error", th);
            Intrinsics.checkNotNull(th);
            ColorUtilsCompanion(1894852646, new Object[]{watchlistViewModel, th}, PigeonApiWebResourceError.ColorUtils(), -1894852614, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        watchlistViewModel.IsEnabledMessage.IsEnabledMessageCompanion("WatchList.GetWatchlist.Error", th);
        Intrinsics.checkNotNull(th);
        ColorUtilsCompanion(1894852646, new Object[]{watchlistViewModel, th}, PigeonApiWebResourceError.ColorUtils(), -1894852614, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static /* synthetic */ Object IEngagementSignalsCallbackStubProxy(Object[] objArr) {
        WatchlistViewModel watchlistViewModel = (WatchlistViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 121;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            watchlistViewModel.IsEnabledMessage.IsEnabledMessage();
            return null;
        }
        watchlistViewModel.IsEnabledMessage.IsEnabledMessage();
        throw null;
    }

    public final void IEngagementSignalsCallback() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 91;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        getCompositeDisposable().ColorUtilsCompanion(this.ColorUtils.FlutterError(ICustomTabsService().getValue()).subscribeOn(this.Messages_gKt).observeOn(this.ColorUtilsCompanion).subscribe());
        int i4 = ICustomTabsService_Parcel + 17;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IPostMessageServiceDefault() {
        int i = 2 % 2;
        this.IsEnabledMessage.IsEnabledMessageCompanion();
        WakelockPlusApiCompanion().setValue(new WatchlistAction.ShowWithDeeplink("appxpinvestimentos://flutter/webview?url=https://experiencia.xpi.com.br/renda-variavel/carteira-automatizada-webview"));
        int i2 = ICustomTabsService_Parcel + 107;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ITrustedWebActivityCallbackStub() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<WatchlistVO> singleObserveOn = this.ColorUtils.ColorUtilsCompanion(ICustomTabsService().getValue()).subscribeOn(this.Messages_gKt).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda68
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 89;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel watchlistViewModel = this.FlutterError;
                if (i4 == 0) {
                    return WatchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0(watchlistViewModel);
                }
                WatchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0(watchlistViewModel);
                throw null;
            }
        };
        Single<WatchlistVO> singleDoFinally = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda69
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 41;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    WatchlistViewModel.ColorUtilsCompanion(-189717054, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), 189717096, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                    int i4 = 40 / 0;
                } else {
                    WatchlistViewModel.ColorUtilsCompanion(-189717054, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), 189717096, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                }
                int i5 = ColorUtilsCompanion + 81;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 46 / 0;
                }
            }
        }).doFinally(new Action() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda70
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 5;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    WatchlistViewModel.FlutterError(this.FlutterError);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                WatchlistViewModel.FlutterError(this.FlutterError);
                int i4 = ColorUtilsCompanion + 93;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda71
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 1;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel watchlistViewModel = this.ColorUtils;
                WatchlistVO watchlistVO = (WatchlistVO) obj;
                if (i4 == 0) {
                    return WatchlistViewModel.ColorUtilsCompanion(watchlistViewModel, watchlistVO);
                }
                Unit unitColorUtilsCompanion = WatchlistViewModel.ColorUtilsCompanion(watchlistViewModel, watchlistVO);
                int i5 = 77 / 0;
                return unitColorUtilsCompanion;
            }
        };
        Consumer<? super WatchlistVO> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda72
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 109;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    WatchlistViewModel.ColorUtilsCompanion(1430460532, new Object[]{function12, obj}, PigeonApiWebResourceError.ColorUtils(), -1430460529, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                } else {
                    WatchlistViewModel.ColorUtilsCompanion(1430460532, new Object[]{function12, obj}, PigeonApiWebResourceError.ColorUtils(), -1430460529, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                    int i4 = 60 / 0;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda73
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 87;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = WatchlistViewModel.IsEnabledMessageCompanion(this.ColorUtils, (Throwable) obj);
                int i5 = ColorUtilsCompanion + 107;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda74
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 123;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel.WakelockPlusApi(function13, obj);
                if (i4 != 0) {
                    int i5 = 34 / 0;
                }
            }
        }));
        int i2 = ICustomTabsService_Parcel + 73;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IEngagementSignalsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 107;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 7 / 0;
        }
    }

    private static final Unit WakelockPlusApiCompanioncodec2(WatchlistViewModel watchlistViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 39;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            watchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0().setValue(WatchlistFilterLoadingState.IsEnabledMessage);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        watchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0().setValue(WatchlistFilterLoadingState.IsEnabledMessage);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final void _BOUNDARY(WatchlistViewModel watchlistViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 45;
        ICustomTabsService_Parcel = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            watchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0().setValue(WatchlistFilterLoadingState.FlutterError);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        watchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0().setValue(WatchlistFilterLoadingState.FlutterError);
        int i3 = IPostMessageServiceDefault + 91;
        ICustomTabsService_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ITrustedWebActivityCallbackDefault(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 51;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageServiceDefault + 59;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final void IPostMessageService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 97;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsService_Parcel + 1;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 15 / 0;
        }
    }

    private static final Unit IsEnabledMessage(WatchlistViewModel watchlistViewModel, WatchlistVO watchlistVO) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 39;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            watchlistViewModel.ICustomTabsService().setValue(watchlistVO);
            watchlistViewModel.IconCompatParcelizer();
            watchlistViewModel.IsEnabledMessage.ColorUtils();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        watchlistViewModel.ICustomTabsService().setValue(watchlistVO);
        watchlistViewModel.IconCompatParcelizer();
        watchlistViewModel.IsEnabledMessage.ColorUtils();
        int i3 = 14 / 0;
        return Unit.INSTANCE;
    }

    private static final Unit WakelockPlusApiCodec(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 33;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            Intrinsics.checkNotNull(th);
            ColorUtilsCompanion(1894852646, new Object[]{watchlistViewModel, th}, PigeonApiWebResourceError.ColorUtils(), -1894852614, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        Intrinsics.checkNotNull(th);
        ColorUtilsCompanion(1894852646, new Object[]{watchlistViewModel, th}, PigeonApiWebResourceError.ColorUtils(), -1894852614, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        int i3 = 45 / 0;
        return Unit.INSTANCE;
    }

    private final void INotificationSideChannel_Parcel() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Completable completableObserveOn = this.ColorUtils.Messages_gKt().subscribeOn(this.Messages_gKt).observeOn(this.ColorUtilsCompanion);
        Action action = new Action() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda29
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 101;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel.IsEnabledMessage(this.ColorUtilsCompanion);
                int i5 = IsEnabledMessageCompanion + 25;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        };
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda30
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 113;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitWakelockPlusApiCompanion = WatchlistViewModel.WakelockPlusApiCompanion(this.ColorUtils, (Throwable) obj);
                int i5 = ColorUtilsCompanion + 45;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitWakelockPlusApiCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(completableObserveOn.subscribe(action, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda31
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 15;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel.ICustomTabsService_Parcel(function1, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        }));
        int i2 = ICustomTabsService_Parcel + 55;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ICustomTabsService_Parcel(WatchlistViewModel watchlistViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 115;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            watchlistViewModel.ICustomTabsService().postValue(null);
        } else {
            Intrinsics.checkNotNullParameter(watchlistViewModel, "");
            watchlistViewModel.ICustomTabsService().postValue(null);
            int i3 = 18 / 0;
        }
    }

    private static /* synthetic */ Object ICustomTabsCallbackDefault(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 87;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IPostMessageServiceDefault + 49;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 87 / 0;
        }
        return null;
    }

    private static final Unit IEngagementSignalsCallbackDefault(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 121;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        watchlistViewModel.IsEnabledMessage.IsEnabledMessageCompanion("WatchList.Unsubscribe.Error", th);
        CrashReporter crashReporter = watchlistViewModel.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(th);
        crashReporter.ColorUtils(th, watchlistViewModel.ToggleMessage);
        Unit unit = Unit.INSTANCE;
        int i4 = IPostMessageServiceDefault + 113;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 54 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object IEngagementSignalsCallbackDefault(Object[] objArr) {
        WatchlistViewModel watchlistViewModel = (WatchlistViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        watchlistViewModel.IsEnabledMessage.IsEnabledMessageCompanion("WatchList.ValidateError.Error", th);
        Object obj = null;
        if (th instanceof WatchlistEmptyException) {
            int i2 = IPostMessageServiceDefault + 11;
            ICustomTabsService_Parcel = i2 % 128;
            if (i2 % 2 == 0) {
                watchlistViewModel.INotificationSideChannel_Parcel();
                ((MutableLiveData) ColorUtilsCompanion(288191364, new Object[]{watchlistViewModel}, PigeonApiWebResourceError.ColorUtils(), -288191339, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils())).setValue(WatchlistState.Empty.INSTANCE);
                return null;
            }
            watchlistViewModel.INotificationSideChannel_Parcel();
            ((MutableLiveData) ColorUtilsCompanion(288191364, new Object[]{watchlistViewModel}, PigeonApiWebResourceError.ColorUtils(), -288191339, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils())).setValue(WatchlistState.Empty.INSTANCE);
            obj.hashCode();
            throw null;
        }
        if (th instanceof TimeoutException) {
            watchlistViewModel.ColorUtilsCompanion(watchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0, th);
            watchlistViewModel.IsEnabledMessage((Exception) new StockWatchlistTimeoutException("Error on getWatchlist TimeoutException", th));
            return null;
        }
        if (th instanceof UnauthorizedException) {
            watchlistViewModel.WakelockPlusApiCompanion().setValue(WatchlistAction.RedirectToLogin.INSTANCE);
            int i3 = IPostMessageServiceDefault + 13;
            ICustomTabsService_Parcel = i3 % 128;
            if (i3 % 2 == 0) {
                return null;
            }
            obj.hashCode();
            throw null;
        }
        List<ExchangeItemVO> value = watchlistViewModel.ToggleMessage().getValue();
        if (value == null || value.isEmpty()) {
            watchlistViewModel.ColorUtils(th);
            watchlistViewModel.IsEnabledMessage((Exception) new StockWatchlistExchangeItemEmptyException("Error on getWatchlist ExchangeItemVO.value.isNullOrEmpty()", th));
            return null;
        }
        watchlistViewModel.IsEnabledMessageCompanion(watchlistViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0, th);
        watchlistViewModel.IsEnabledMessage((Exception) new StockWatchlistException("Error on getWatchlist", th));
        return null;
    }

    private final void IsEnabledMessage(Exception p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 73;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.ColorUtils(p0, this.ToggleMessage);
            throw null;
        }
        this.IsEnabledMessageCompanion.ColorUtils(p0, this.ToggleMessage);
        int i3 = IPostMessageServiceDefault + 65;
        ICustomTabsService_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 17 / 0;
        }
    }

    private final void ColorUtilsCompanion(boolean p0, Throwable p1) {
        int i = 2 % 2;
        int i2 = this.ICustomTabsService + 1;
        this.ICustomTabsService = i2;
        WatchlistAnalytics watchlistAnalytics = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("WatchList.ConnectionRetry[");
        sb.append(i2);
        sb.append("]");
        WatchlistAnalytics.DefaultImpls.IsEnabledMessage(watchlistAnalytics, sb.toString());
        if (this.ICustomTabsService >= ITrustedWebActivityService()) {
            this.ICustomTabsService = 0;
            IsEnabledMessageCompanion(p0, p1);
            int i3 = ICustomTabsService_Parcel + 95;
            IPostMessageServiceDefault = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        int i5 = ICustomTabsService_Parcel + 79;
        IPostMessageServiceDefault = i5 % 128;
        if (i5 % 2 != 0) {
            IconCompatParcelizer();
            return;
        }
        IconCompatParcelizer();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion(boolean p0, Throwable p1) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 59;
        int i3 = i2 % 128;
        IPostMessageServiceDefault = i3;
        int i4 = i2 % 2;
        if (p0) {
            int i5 = i3 + 103;
            ICustomTabsService_Parcel = i5 % 128;
            int i6 = i5 % 2;
            ColorUtils(p1);
            if (i6 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        int i7 = ICustomTabsService_Parcel + 93;
        IPostMessageServiceDefault = i7 % 128;
        int i8 = i7 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        WatchlistViewModel watchlistViewModel = (WatchlistViewModel) objArr[0];
        String str = (String) objArr[1];
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 113;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        if (zBooleanValue) {
            watchlistViewModel.WakelockPlusApiCompanion().setValue(new WatchlistAction.ShowTrade(str));
            return null;
        }
        watchlistViewModel.WakelockPlusApiCompanion().setValue(new WatchlistAction.ShowDetail(str));
        int i4 = ICustomTabsService_Parcel + 31;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        String id;
        WatchlistViewModel watchlistViewModel = (WatchlistViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 7;
        ICustomTabsService_Parcel = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            SingleLiveEvent<WatchlistAction> singleLiveEventWakelockPlusApiCompanion = watchlistViewModel.WakelockPlusApiCompanion();
            WatchlistVO value = watchlistViewModel.ICustomTabsService().getValue();
            if (value == null || (id = value.getId()) == null) {
                id = "";
            }
            singleLiveEventWakelockPlusApiCompanion.setValue(new WatchlistAction.ShowFilter(id));
            watchlistViewModel.IsEnabledMessage.ColorUtilsCompanion();
            int i3 = ICustomTabsService_Parcel + 11;
            IPostMessageServiceDefault = i3 % 128;
            int i4 = i3 % 2;
            return null;
        }
        watchlistViewModel.WakelockPlusApiCompanion();
        watchlistViewModel.ICustomTabsService().getValue();
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0033 A[PHI: r1 r3
      0x0033: PHI (r1v5 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistAction>) = 
      (r1v4 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistAction>)
      (r1v7 br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistAction>)
     binds: [B:22:0x0031, B:19:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r3v3 br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO) = 
      (r3v2 br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO)
      (r3v7 br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO)
     binds: [B:22:0x0031, B:19:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ICustomTabsCallbackStubProxy() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.IPostMessageServiceDefault
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.ICustomTabsService_Parcel = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L23
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r1 = r5.WakelockPlusApiCompanion()
            androidx.lifecycle.MutableLiveData r3 = r5.ICustomTabsService()
            java.lang.Object r3 = r3.getValue()
            br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO r3 = (br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO) r3
            r4 = 23
            int r4 = r4 / r2
            if (r3 == 0) goto L46
            goto L33
        L23:
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r1 = r5.WakelockPlusApiCompanion()
            androidx.lifecycle.MutableLiveData r3 = r5.ICustomTabsService()
            java.lang.Object r3 = r3.getValue()
            br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO r3 = (br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO) r3
            if (r3 == 0) goto L46
        L33:
            java.util.List r3 = r3.getSymbols()
            if (r3 == 0) goto L46
            int r2 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.IPostMessageServiceDefault
            int r2 = r2 + 65
            int r4 = r2 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.ICustomTabsService_Parcel = r4
            int r2 = r2 % r0
            int r2 = r3.size()
        L46:
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistAction$ShowAdd r0 = new br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistAction$ShowAdd
            r0.<init>(r2)
            r1.setValue(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.ICustomTabsCallbackStubProxy():void");
    }

    private static /* synthetic */ Object ICustomTabsServiceStubProxy(Object[] objArr) {
        WatchlistAction.ShowMoreOption showMoreOption;
        WatchlistViewModel watchlistViewModel = (WatchlistViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 35;
        IPostMessageServiceDefault = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            SingleLiveEvent<WatchlistAction> singleLiveEventWakelockPlusApiCompanion = watchlistViewModel.WakelockPlusApiCompanion();
            if (watchlistViewModel.ColorUtils.IsEnabledMessage()) {
                showMoreOption = WatchlistAction.ShowMoreOptionWithAdd.INSTANCE;
                int i3 = ICustomTabsService_Parcel + 91;
                IPostMessageServiceDefault = i3 % 128;
                int i4 = i3 % 2;
            } else {
                showMoreOption = WatchlistAction.ShowMoreOption.INSTANCE;
            }
            singleLiveEventWakelockPlusApiCompanion.setValue(showMoreOption);
            watchlistViewModel.IsEnabledMessage.FlutterError();
            return null;
        }
        watchlistViewModel.WakelockPlusApiCompanion();
        watchlistViewModel.ColorUtils.IsEnabledMessage();
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IPostMessageService() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r1 = r6.WakelockPlusApiCompanion()
            androidx.lifecycle.MutableLiveData r2 = r6.ICustomTabsService()
            java.lang.Object r2 = r2.getValue()
            br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO r2 = (br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO) r2
            java.lang.String r3 = ""
            if (r2 == 0) goto L24
            int r4 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.IPostMessageServiceDefault
            int r4 = r4 + 59
            int r5 = r4 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.ICustomTabsService_Parcel = r5
            int r4 = r4 % r0
            java.lang.String r2 = r2.getName()
            if (r2 != 0) goto L2e
        L24:
            int r2 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.ICustomTabsService_Parcel
            int r2 = r2 + 91
            int r4 = r2 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.IPostMessageServiceDefault = r4
            int r2 = r2 % r0
            r2 = r3
        L2e:
            androidx.lifecycle.MutableLiveData r4 = r6.ICustomTabsService()
            java.lang.Object r4 = r4.getValue()
            br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO r4 = (br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO) r4
            if (r4 == 0) goto L4b
            java.lang.String r4 = r4.getValue()
            if (r4 != 0) goto L4a
            int r4 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.IPostMessageServiceDefault
            int r4 = r4 + 9
            int r5 = r4 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.ICustomTabsService_Parcel = r5
            int r4 = r4 % r0
            goto L4b
        L4a:
            r3 = r4
        L4b:
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistAction$ShowEdit r0 = new br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistAction$ShowEdit
            r0.<init>(r2, r3)
            r1.setValue(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.IPostMessageService():void");
    }

    private static /* synthetic */ Object CoroutineDebuggingKt(Object[] objArr) {
        WatchlistViewModel watchlistViewModel = (WatchlistViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 27;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        SingleLiveEvent<WatchlistAction> singleLiveEventWakelockPlusApiCompanion = watchlistViewModel.WakelockPlusApiCompanion();
        if (i3 != 0) {
            singleLiveEventWakelockPlusApiCompanion.setValue(WatchlistAction.ShowDelete.INSTANCE);
            obj.hashCode();
            throw null;
        }
        singleLiveEventWakelockPlusApiCompanion.setValue(WatchlistAction.ShowDelete.INSTANCE);
        int i4 = ICustomTabsService_Parcel + 91;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
        return null;
    }

    public final void IEngagementSignalsCallbackStub() {
        SymbolArgs symbolArgs;
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 87;
        ICustomTabsService_Parcel = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ICustomTabsService().getValue();
            obj.hashCode();
            throw null;
        }
        WatchlistVO value = ICustomTabsService().getValue();
        if (value != null) {
            List<ExchangeItemVO> exchanges = value.getExchanges();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = exchanges.iterator();
            while (it.hasNext()) {
                int i3 = IPostMessageServiceDefault + 53;
                ICustomTabsService_Parcel = i3 % 128;
                if (i3 % 2 != 0) {
                    ((ExchangeItemVO) it.next()).getText();
                    throw null;
                }
                ExchangeItemVO exchangeItemVO = (ExchangeItemVO) it.next();
                if (exchangeItemVO.getText() != null) {
                    symbolArgs = new SymbolArgs(exchangeItemVO.getText(), exchangeItemVO.getSymbolName());
                    int i4 = ICustomTabsService_Parcel + 105;
                    IPostMessageServiceDefault = i4 % 128;
                    int i5 = i4 % 2;
                } else {
                    symbolArgs = null;
                }
                if (symbolArgs != null) {
                    arrayList.add(symbolArgs);
                }
            }
            WakelockPlusApiCompanion().setValue(new WatchlistAction.ShowOrdinate(arrayList));
        }
    }

    public final void IEngagementSignalsCallbackDefault() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 79;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion().setValue(WatchlistAction.ShowCreate.INSTANCE);
        int i4 = ICustomTabsService_Parcel + 95;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ICustomTabsServiceStub() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 27;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallbackStub();
        int i4 = IPostMessageServiceDefault + 77;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils(WatchlistVO p0) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 3;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ICustomTabsService().setValue(p0);
        ToggleMessage().setValue(CollectionsKt.emptyList());
        IconCompatParcelizer();
        int i4 = IPostMessageServiceDefault + 97;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtilsCompanion(Bundle p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        WakelockPlusApiCompanionExternalSyntheticLambda0().setValue(WatchlistFilterLoadingState.IsEnabledMessage);
        WatchlistVO value = ICustomTabsService().getValue();
        if (value != null) {
            List<String> mutableList = CollectionsKt.toMutableList((Collection) value.getSymbols());
            ArrayList<String> stringArrayList = p0.getStringArrayList("symbols_list");
            if (stringArrayList != null) {
                int i2 = IPostMessageServiceDefault + 83;
                ICustomTabsService_Parcel = i2 % 128;
                Object obj = null;
                if (i2 % 2 == 0 ? stringArrayList.isEmpty() : !stringArrayList.isEmpty()) {
                    stringArrayList = null;
                }
                if (stringArrayList != null) {
                    ArrayList<String> arrayList = stringArrayList;
                    if (!arrayList.isEmpty()) {
                        int i3 = ICustomTabsService_Parcel + 111;
                        IPostMessageServiceDefault = i3 % 128;
                        if (i3 % 2 == 0) {
                            mutableList.addAll(arrayList);
                            value.setSymbols(mutableList);
                            obj.hashCode();
                            throw null;
                        }
                        mutableList.addAll(arrayList);
                        value.setSymbols(mutableList);
                    }
                }
            }
        }
        int i4 = IPostMessageServiceDefault + 101;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion(Bundle p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        WakelockPlusApiCompanionExternalSyntheticLambda0().setValue(WatchlistFilterLoadingState.IsEnabledMessage);
        WatchlistVO value = ICustomTabsService().getValue();
        if (value != null) {
            int i2 = IPostMessageServiceDefault + 71;
            ICustomTabsService_Parcel = i2 % 128;
            int i3 = i2 % 2;
            List<String> mutableList = CollectionsKt.toMutableList((Collection) value.getSymbols());
            ArrayList<String> stringArrayList = p0.getStringArrayList("symbols_list");
            if (stringArrayList != null) {
                if (!(!stringArrayList.isEmpty())) {
                    int i4 = IPostMessageServiceDefault + 31;
                    ICustomTabsService_Parcel = i4 % 128;
                    Object obj = null;
                    if (i4 % 2 != 0) {
                        obj.hashCode();
                        throw null;
                    }
                    stringArrayList = null;
                }
                if (stringArrayList != null) {
                    int i5 = IPostMessageServiceDefault + 71;
                    ICustomTabsService_Parcel = i5 % 128;
                    int i6 = i5 % 2;
                    if (!stringArrayList.isEmpty()) {
                        value.setSymbols(mutableList);
                    }
                }
            }
        }
    }

    public final void IsEnabledMessage(Bundle p0) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 113;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Watchlist watchlist = (Watchlist) p0.getParcelable("watchlist");
        if (watchlist != null) {
            int i4 = IPostMessageServiceDefault + 19;
            ICustomTabsService_Parcel = i4 % 128;
            int i5 = i4 % 2;
            ICustomTabsService().setValue(this.ColorUtils.FlutterError(watchlist));
        }
        int i6 = ICustomTabsService_Parcel + 123;
        IPostMessageServiceDefault = i6 % 128;
        int i7 = i6 % 2;
    }

    private void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 109;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.FlutterError(p0);
        this.WakelockPlusApiCompanion = true;
        IconCompatParcelizer();
        int i4 = IPostMessageServiceDefault + 39;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 31;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.ColorUtilsCompanion();
            ICustomTabsCallbackDefault().setValue(WatchlistShowHideState.IsEnabledMessageCompanion);
            int i3 = 79 / 0;
        } else {
            this.ColorUtils.ColorUtilsCompanion();
            ICustomTabsCallbackDefault().setValue(WatchlistShowHideState.IsEnabledMessageCompanion);
        }
        int i4 = ICustomTabsService_Parcel + 77;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ICustomTabsServiceDefault() {
        int i = 2 % 2;
        WakelockPlusApiCompanion().setValue(new WatchlistAction.ShowWithDeeplink("appxpinvestimentos://flutter/webview?url=https://lp.xpi.com.br/bdrs"));
        int i2 = IPostMessageServiceDefault + 9;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
    }

    private final String ITrustedWebActivityCallbackStubProxy() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 73;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        if (!(!this.FlutterError._CREATION())) {
            return this.FlutterError.Messages_gKt();
        }
        int i4 = ICustomTabsService_Parcel + 35;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return "";
        }
        int i5 = 3 / 5;
        return "";
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        WatchlistViewModel watchlistViewModel = (WatchlistViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 15;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        watchlistViewModel.ColorUtils("Erro de conexao");
        Unit unit = Unit.INSTANCE;
        int i4 = IPostMessageServiceDefault + 105;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ICustomTabsCallbackStub(WatchlistViewModel watchlistViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 37;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistViewModel, "");
        watchlistViewModel.ColorUtils("Servico indisponivel");
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsService_Parcel + 7;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtils(java.lang.Throwable r18) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.ColorUtils(java.lang.Throwable):void");
    }

    private final boolean IsEnabledMessageCompanion(Throwable th) {
        Throwable cause;
        int i = 2 % 2;
        if ((th instanceof TimeoutException) || (th instanceof UnknownHostException)) {
            return true;
        }
        if (!(!Intrinsics.areEqual(th.getCause(), th)) || (cause = th.getCause()) == null || !IsEnabledMessageCompanion(cause)) {
            int i2 = IPostMessageServiceDefault + 103;
            ICustomTabsService_Parcel = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        int i4 = ICustomTabsService_Parcel + 89;
        int i5 = i4 % 128;
        IPostMessageServiceDefault = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 65;
        ICustomTabsService_Parcel = i7 % 128;
        int i8 = i7 % 2;
        return true;
    }

    public final Object IPostMessageServiceStub() {
        Object obj;
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 39;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        WatchlistVO value = ICustomTabsService().getValue();
        if (value != null) {
            int i4 = IPostMessageServiceDefault + 109;
            ICustomTabsService_Parcel = i4 % 128;
            int i5 = i4 % 2;
            value.getAutoCreate();
            read();
            obj = Unit.INSTANCE;
        } else {
            obj = Boolean.FALSE;
        }
        int i6 = IPostMessageServiceDefault + 27;
        ICustomTabsService_Parcel = i6 % 128;
        int i7 = i6 % 2;
        return obj;
    }

    private final void read() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 55;
        ICustomTabsService_Parcel = i2 % 128;
        Boolean boolValueOf = null;
        if (i2 % 2 != 0) {
            ICustomTabsService().getValue();
            throw null;
        }
        MutableLiveData<Boolean> mutableLiveData = this.ICustomTabsService_Parcel;
        WatchlistVO value = ICustomTabsService().getValue();
        if (value != null) {
            int i3 = ICustomTabsService_Parcel + 107;
            IPostMessageServiceDefault = i3 % 128;
            int i4 = i3 % 2;
            boolValueOf = Boolean.valueOf(value.getAutoCreate());
        } else {
            int i5 = ICustomTabsService_Parcel + 15;
            IPostMessageServiceDefault = i5 % 128;
            int i6 = i5 % 2;
        }
        mutableLiveData.setValue(boolValueOf);
    }

    private static /* synthetic */ Object IPostMessageServiceStub(Object[] objArr) {
        WatchlistViewModel watchlistViewModel = (WatchlistViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 69;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        watchlistViewModel.IEngagementSignalsCallback.setValue(Boolean.valueOf(watchlistViewModel.ColorUtils.WakelockPlusApiCompanion()));
        int i4 = IPostMessageServiceDefault + 35;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public final void ITrustedWebActivityCallbackDefault() {
        int i = 2 % 2;
        WakelockPlusApiCompanion().setValue(new WatchlistAction.ShowNewWatchListTutorial(this.ColorUtils.ToggleMessage()));
        int i2 = ICustomTabsService_Parcel + 3;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
    }

    public final StockOnboardingItems WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 79;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        StockOnboardingItems stockOnboardingItemsColorUtils = this.ColorUtils.ColorUtils();
        int i4 = ICustomTabsService_Parcel + 111;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 1 / 0;
        }
        return stockOnboardingItemsColorUtils;
    }

    private void AudioAttributesCompatParcelizer() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.ICustomTabsServiceStubProxy;
        Observable<Boolean> observableObserveOn = this.WakelockPlusApi.debounce(1L, TimeUnit.SECONDS).subscribeOn(this.Messages_gKt).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda15
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 21;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = WatchlistViewModel.ColorUtilsCompanion(this.IsEnabledMessage, (Boolean) obj);
                int i5 = FlutterError + 115;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableObserveOn.subscribe(new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda16
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 45;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                WatchlistViewModel.ICustomTabsService(function1, obj);
                int i5 = IsEnabledMessageCompanion + 105;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = ICustomTabsService_Parcel + 43;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void write(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 49;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsService_Parcel + 7;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void INotificationSideChannelStubProxy() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 41;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        if (i3 != 0) {
            compositeDisposable.ColorUtilsCompanion(this.ColorUtils.ToggleMessageCompanion().subscribeOn(this.Messages_gKt).observeOn(this.ColorUtilsCompanion).subscribe());
        } else {
            compositeDisposable.ColorUtilsCompanion(this.ColorUtils.ToggleMessageCompanion().subscribeOn(this.Messages_gKt).observeOn(this.ColorUtilsCompanion).subscribe());
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IPostMessageService_Parcel(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 75;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        IEngagementSignalsCallback_Parcel(function1, obj);
        if (i3 == 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = IPostMessageServiceDefault + 89;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ICustomTabsServiceStub(Object[] objArr) {
        WatchlistViewModel watchlistViewModel = (WatchlistViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 105;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unit_CREATION = _CREATION(watchlistViewModel);
        int i4 = IPostMessageServiceDefault + 57;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 19 / 0;
        }
        return unit_CREATION;
    }

    private static /* synthetic */ Object IEngagementSignalsCallback(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 79;
        IPostMessageServiceDefault = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(-305271359, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), 305271380, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
            return null;
        }
        ColorUtilsCompanion(-305271359, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), 305271380, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object _CREATION(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 105;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(-300874642, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), 300874642, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        int i4 = IPostMessageServiceDefault + 25;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ICustomTabsCallback(Object[] objArr) {
        WatchlistViewModel watchlistViewModel = (WatchlistViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 79;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy(watchlistViewModel, th);
        int i4 = IPostMessageServiceDefault + 65;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return unitICustomTabsCallbackStubProxy;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        WatchlistViewModel watchlistViewModel = (WatchlistViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 95;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        int iICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy(watchlistViewModel);
        int i4 = IPostMessageServiceDefault + 81;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return Integer.valueOf(iICustomTabsCallbackStubProxy);
        }
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        WatchlistViewModel watchlistViewModel = (WatchlistViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 111;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            return _CREATION(watchlistViewModel, th);
        }
        _CREATION(watchlistViewModel, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 63;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(626066392, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -626066358, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
            int i3 = 37 / 0;
        } else {
            ColorUtilsCompanion(626066392, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -626066358, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        }
        int i4 = ICustomTabsService_Parcel + 45;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 76 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 79;
        IPostMessageServiceDefault = i2 % 128;
        Object[] objArr2 = new Object[2];
        if (i2 % 2 == 0) {
            objArr2[0] = function1;
            objArr2[1] = obj;
            int iColorUtils = PigeonApiWebResourceError.ColorUtils();
            ColorUtilsCompanion(-856242636, objArr2, PigeonApiWebResourceError.ColorUtils(), 856242675, iColorUtils, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
            throw null;
        }
        objArr2[0] = function1;
        objArr2[1] = obj;
        int iColorUtils2 = PigeonApiWebResourceError.ColorUtils();
        ColorUtilsCompanion(-856242636, objArr2, PigeonApiWebResourceError.ColorUtils(), 856242675, iColorUtils2, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        int i3 = ICustomTabsService_Parcel + 85;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 37;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityServiceStub(function1, obj);
        if (i3 != 0) {
            return null;
        }
        int i4 = 7 / 0;
        return null;
    }

    private void IsEnabledMessage(Throwable p0) {
        ColorUtilsCompanion(1894852646, new Object[]{this, p0}, PigeonApiWebResourceError.ColorUtils(), -1894852614, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private void IsEnabledMessage(Watchlist p0, List<SecurityListResponse> p1) {
        ColorUtilsCompanion(55110979, new Object[]{this, p0, p1}, PigeonApiWebResourceError.ColorUtils(), -55110968, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    public final void IPostMessageServiceStubProxy() {
        ColorUtilsCompanion(1371282645, new Object[]{this}, PigeonApiWebResourceError.ColorUtils(), -1371282602, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    public final void IEngagementSignalsCallbackStubProxy() {
        ColorUtilsCompanion(125846267, new Object[]{this}, PigeonApiWebResourceError.ColorUtils(), -125846236, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    public final void IEngagementSignalsCallback_Parcel() {
        ColorUtilsCompanion(711326088, new Object[]{this}, PigeonApiWebResourceError.ColorUtils(), -711326082, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    public final void ICustomTabsServiceStubProxy() {
        ColorUtilsCompanion(1675649727, new Object[]{this}, PigeonApiWebResourceError.ColorUtils(), -1675649694, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    public final void ICustomTabsService_Parcel() {
        ColorUtilsCompanion(255104256, new Object[]{this}, PigeonApiWebResourceError.ColorUtils(), -255104239, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    @Override // br.com.xpinc.stock.dynamic.domain.ActionControl
    public final void FlutterError(String p0, boolean p1) {
        ColorUtilsCompanion(1127157694, new Object[]{this, p0, Boolean.valueOf(p1)}, PigeonApiWebResourceError.ColorUtils(), -1127157681, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    public final MutableLiveData<Boolean> ICustomTabsCallbackStub() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 91;
        int i3 = i2 % 128;
        ICustomTabsService_Parcel = i3;
        int i4 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.ICustomTabsService_Parcel;
        int i5 = i3 + 125;
        IPostMessageServiceDefault = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 38 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<WatchlistShowHideState> ICustomTabsCallback() {
        return (MutableLiveData) ColorUtilsCompanion(-478804527, new Object[]{this}, PigeonApiWebResourceError.ColorUtils(), 478804545, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private void ColorUtils(Watchlist p0) {
        ColorUtilsCompanion(-571338719, new Object[]{this, p0}, PigeonApiWebResourceError.ColorUtils(), 571338754, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    public final MutableLiveData<WatchlistState> CoroutineDebuggingKt() {
        return (MutableLiveData) ColorUtilsCompanion(288191364, new Object[]{this}, PigeonApiWebResourceError.ColorUtils(), -288191339, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    public final MutableLiveData<Boolean> _BOUNDARY() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 7;
        int i3 = i2 % 128;
        ICustomTabsService_Parcel = i3;
        int i4 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.IEngagementSignalsCallback;
        int i5 = i3 + 15;
        IPostMessageServiceDefault = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final boolean _CREATION() {
        return ((Boolean) ColorUtilsCompanion(463358104, new Object[]{this}, PigeonApiWebResourceError.ColorUtils(), -463358097, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils())).booleanValue();
    }

    public final SingleLiveEvent<WatchlistLoadingState> WakelockPlusApiCodec() {
        return (SingleLiveEvent) ColorUtilsCompanion(-71275397, new Object[]{this}, PigeonApiWebResourceError.ColorUtils(), 71275433, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final void AudioAttributesImplApi26Parcelizer(Function1 function1, Object obj) {
        ColorUtilsCompanion(1799431643, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -1799431623, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final void IconCompatParcelizer(Function1 function1, Object obj) {
        ColorUtilsCompanion(-817483164, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), 817483174, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final Unit ICustomTabsService(WatchlistViewModel watchlistViewModel) {
        return (Unit) ColorUtilsCompanion(373734563, new Object[]{watchlistViewModel}, PigeonApiWebResourceError.ColorUtils(), -373734548, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final Unit IsEnabledMessageCompanion(WatchlistViewModel watchlistViewModel, Boolean bool) {
        return (Unit) ColorUtilsCompanion(2033155994, new Object[]{watchlistViewModel, bool}, PigeonApiWebResourceError.ColorUtils(), -2033155967, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final SingleLiveEvent ITrustedWebActivityService_Parcel() {
        int iColorUtils = PigeonApiWebResourceError.ColorUtils();
        return (SingleLiveEvent) ColorUtilsCompanion(-424171315, new Object[0], PigeonApiWebResourceError.ColorUtils(), 424171337, iColorUtils, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final void RemoteActionCompatParcelizer(Function1 function1, Object obj) {
        ColorUtilsCompanion(-305271359, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), 305271380, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final MutableLiveData ITrustedWebActivityServiceStub() {
        int iColorUtils = PigeonApiWebResourceError.ColorUtils();
        return (MutableLiveData) ColorUtilsCompanion(-1783809795, new Object[0], PigeonApiWebResourceError.ColorUtils(), 1783809797, iColorUtils, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final Unit ICustomTabsServiceDefault(WatchlistViewModel watchlistViewModel, Throwable th) {
        return (Unit) ColorUtilsCompanion(-1132965614, new Object[]{watchlistViewModel, th}, PigeonApiWebResourceError.ColorUtils(), 1132965644, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final Unit ICustomTabsCallback(WatchlistViewModel watchlistViewModel) {
        return (Unit) ColorUtilsCompanion(1944441021, new Object[]{watchlistViewModel}, PigeonApiWebResourceError.ColorUtils(), -1944441016, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private final void ITrustedWebActivityServiceStubProxy() {
        ColorUtilsCompanion(174269086, new Object[]{this}, PigeonApiWebResourceError.ColorUtils(), -174269072, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final void INotificationSideChannel(Function1 function1, Object obj) {
        ColorUtilsCompanion(-84048265, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), 84048303, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final Unit WakelockPlusApiCompanion(WatchlistViewModel watchlistViewModel, Watchlist watchlist, List list) {
        return (Unit) ColorUtilsCompanion(-522545657, new Object[]{watchlistViewModel, watchlist, list}, PigeonApiWebResourceError.ColorUtils(), 522545697, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final void ITrustedWebActivityService_Parcel(Function1 function1, Object obj) {
        ColorUtilsCompanion(640650138, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -640650126, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final void ITrustedWebActivityCallbackStub(Function1 function1, Object obj) {
        ColorUtilsCompanion(-300874642, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), 300874642, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final Unit ICustomTabsCallbackDefault(WatchlistViewModel watchlistViewModel) {
        return (Unit) ColorUtilsCompanion(-891134272, new Object[]{watchlistViewModel}, PigeonApiWebResourceError.ColorUtils(), 891134313, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final Unit CoroutineDebuggingKt(WatchlistViewModel watchlistViewModel) {
        return (Unit) ColorUtilsCompanion(-301506994, new Object[]{watchlistViewModel}, PigeonApiWebResourceError.ColorUtils(), 301507018, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final void IPostMessageServiceStub(Function1 function1, Object obj) {
        ColorUtilsCompanion(739802349, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -739802312, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final void IPostMessageService_Parcel(Function1 function1, Object obj) {
        ColorUtilsCompanion(626066392, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -626066358, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final void IEngagementSignalsCallbackStub(Function1 function1, Object obj) {
        ColorUtilsCompanion(-856242636, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), 856242675, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    private static final SingleLiveEvent IPostMessageService_Parcel() {
        int iColorUtils = PigeonApiWebResourceError.ColorUtils();
        return (SingleLiveEvent) ColorUtilsCompanion(-1499145039, new Object[0], PigeonApiWebResourceError.ColorUtils(), 1499145062, iColorUtils, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    static {
        int i = IEngagementSignalsCallbackStubProxy + 7;
        IPostMessageService = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanioncodec2(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 109;
        ICustomTabsService_Parcel = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ICustomTabsCallbackStub(watchlistViewModel, th);
            obj.hashCode();
            throw null;
        }
        Unit unitICustomTabsCallbackStub = ICustomTabsCallbackStub(watchlistViewModel, th);
        int i3 = ICustomTabsService_Parcel + 119;
        IPostMessageServiceDefault = i3 % 128;
        if (i3 % 2 != 0) {
            return unitICustomTabsCallbackStub;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanionExternalSyntheticLambda0(WatchlistViewModel watchlistViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 37;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanioncodec2(watchlistViewModel);
            throw null;
        }
        Unit unitWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(watchlistViewModel);
        int i3 = ICustomTabsService_Parcel + 9;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        return unitWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanionExternalSyntheticLambda1(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 93;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(watchlistViewModel, th);
        int i4 = IPostMessageServiceDefault + 103;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ SingleLiveEvent WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 23;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventITrustedWebActivityServiceDefault = ITrustedWebActivityServiceDefault();
        int i4 = ICustomTabsService_Parcel + 67;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventITrustedWebActivityServiceDefault;
    }

    public static /* synthetic */ Unit ArtificialStackFrames(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 101;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            return ICustomTabsCallbackDefault(watchlistViewModel, th);
        }
        ICustomTabsCallbackDefault(watchlistViewModel, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ MutableLiveData ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 89;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataRemoteActionCompatParcelizer = RemoteActionCompatParcelizer();
        int i4 = IPostMessageServiceDefault + 95;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataRemoteActionCompatParcelizer;
    }

    public static /* synthetic */ void IEngagementSignalsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 27;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityService(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = IPostMessageServiceDefault + 77;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ICustomTabsServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 61;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityServiceDefault(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = IPostMessageServiceDefault + 105;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 66 / 0;
        }
    }

    public static /* synthetic */ Unit ArtificialStackFrames(WatchlistViewModel watchlistViewModel) {
        return (Unit) ColorUtilsCompanion(-762581784, new Object[]{watchlistViewModel}, PigeonApiWebResourceError.ColorUtils(), 762581813, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    public static /* synthetic */ void ICustomTabsServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 11;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        INotificationSideChannelStubProxy(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ICustomTabsService_Parcel + 115;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void IEngagementSignalsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 83;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallbackStubProxy(function1, obj);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ICustomTabsService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 39;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(1799431643, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -1799431623, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        } else {
            ColorUtilsCompanion(1799431643, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -1799431623, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
            int i3 = 65 / 0;
        }
    }

    public static /* synthetic */ Unit WakelockPlusApi(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 45;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtilsCompanion(-1132965614, new Object[]{watchlistViewModel, th}, PigeonApiWebResourceError.ColorUtils(), 1132965644, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        int i4 = IPostMessageServiceDefault + 39;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ void ICustomTabsServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 77;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        AudioAttributesCompatParcelizer(function1, obj);
        if (i3 != 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = ICustomTabsService_Parcel + 11;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void ICustomTabsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 35;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallback_Parcel(function1, obj);
        int i4 = IPostMessageServiceDefault + 41;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(WatchlistViewModel watchlistViewModel, Watchlist watchlist) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 89;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(watchlistViewModel, watchlist);
        int i4 = ICustomTabsService_Parcel + 59;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ void ICustomTabsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 113;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallbackDefault(function1, obj);
        int i4 = IPostMessageServiceDefault + 125;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 22 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(WatchlistViewModel watchlistViewModel, StockExchangeConnectionState stockExchangeConnectionState) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 119;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(watchlistViewModel, stockExchangeConnectionState);
        }
        ColorUtils(watchlistViewModel, stockExchangeConnectionState);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(WatchlistViewModel watchlistViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 105;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtilsCompanion(2033155994, new Object[]{watchlistViewModel, bool}, PigeonApiWebResourceError.ColorUtils(), -2033155967, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        int i4 = ICustomTabsService_Parcel + 67;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent Messages_gKt() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 117;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Object[] objArr = new Object[0];
        int iColorUtils = PigeonApiWebResourceError.ColorUtils();
        if (i3 == 0) {
            throw null;
        }
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) ColorUtilsCompanion(-424171315, objArr, PigeonApiWebResourceError.ColorUtils(), 424171337, iColorUtils, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        int i4 = ICustomTabsService_Parcel + 117;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(WatchlistViewModel watchlistViewModel, WatchlistModel watchlistModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 59;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return WakelockPlusApiCompanion(watchlistViewModel, watchlistModel);
        }
        WakelockPlusApiCompanion(watchlistViewModel, watchlistModel);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(WatchlistViewModel watchlistViewModel, Watchlist watchlist, List list) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 45;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(watchlistViewModel, watchlist, list);
        int i4 = ICustomTabsService_Parcel + 81;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 21 / 0;
        }
        return unitToggleMessageCompanion;
    }

    public static /* synthetic */ void ICustomTabsService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 43;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        write(function1, obj);
        if (i3 == 0) {
            int i4 = 32 / 0;
        }
        int i5 = ICustomTabsService_Parcel + 79;
        IPostMessageServiceDefault = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 117;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageServiceStubProxy(function1, obj);
        int i4 = IPostMessageServiceDefault + 89;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void _CREATION(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 115;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        read(function1, obj);
        int i4 = IPostMessageServiceDefault + 9;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(WatchlistViewModel watchlistViewModel, WatchlistVO watchlistVO) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 75;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(watchlistViewModel, watchlistVO);
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(watchlistViewModel, watchlistVO);
        int i3 = ICustomTabsService_Parcel + 93;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 91;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallbackStubProxy(function1, obj);
        int i4 = IPostMessageServiceDefault + 27;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 95 / 0;
        }
    }

    public static /* synthetic */ Unit FlutterError(WatchlistViewModel watchlistViewModel, Watchlist watchlist, List list, List list2) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 7;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(watchlistViewModel, watchlist, list, list2);
        if (i3 != 0) {
            int i4 = 17 / 0;
        }
        int i5 = IPostMessageServiceDefault + 13;
        ICustomTabsService_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ToggleMessage(WatchlistViewModel watchlistViewModel, Throwable th) {
        return (Unit) ColorUtilsCompanion(282205329, new Object[]{watchlistViewModel, th}, PigeonApiWebResourceError.ColorUtils(), -282205313, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanionExternalSyntheticLambda1(WatchlistViewModel watchlistViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 87;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        Unit unit = (Unit) ColorUtilsCompanion(-301506994, new Object[]{watchlistViewModel}, PigeonApiWebResourceError.ColorUtils(), 301507018, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        int i3 = ICustomTabsService_Parcel + 121;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    public static /* synthetic */ Unit Messages_gKt(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 65;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            _BOUNDARY(watchlistViewModel, th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit_BOUNDARY = _BOUNDARY(watchlistViewModel, th);
        int i3 = ICustomTabsService_Parcel + 53;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        return unit_BOUNDARY;
    }

    public static /* synthetic */ Unit FlutterError(WatchlistViewModel watchlistViewModel, Watchlist watchlist, List list) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 37;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            return ToggleMessage(watchlistViewModel, watchlist, list);
        }
        ToggleMessage(watchlistViewModel, watchlist, list);
        throw null;
    }

    public static /* synthetic */ void ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 33;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallback(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ICustomTabsService_Parcel + 37;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit WakelockPlusApiCodec(WatchlistViewModel watchlistViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 123;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtilsCompanion(373734563, new Object[]{watchlistViewModel}, PigeonApiWebResourceError.ColorUtils(), -373734548, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        int i4 = ICustomTabsService_Parcel + 125;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 55;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallback = ICustomTabsCallback(watchlistViewModel, th);
        int i4 = ICustomTabsService_Parcel + 41;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        return unitICustomTabsCallback;
    }

    public static /* synthetic */ MutableLiveData ToggleMessageCompanion(WatchlistViewModel watchlistViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 119;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return IEngagementSignalsCallback(watchlistViewModel);
        }
        IEngagementSignalsCallback(watchlistViewModel);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 113;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = PigeonApiWebResourceError.ColorUtils();
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) ColorUtilsCompanion(-1499145039, new Object[0], PigeonApiWebResourceError.ColorUtils(), 1499145062, iColorUtils, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        int i4 = IPostMessageServiceDefault + 83;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 73;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            IEngagementSignalsCallbackDefault(watchlistViewModel, th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIEngagementSignalsCallbackDefault = IEngagementSignalsCallbackDefault(watchlistViewModel, th);
        int i3 = IPostMessageServiceDefault + 103;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        return unitIEngagementSignalsCallbackDefault;
    }

    public static /* synthetic */ void WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 25;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageServiceDefault(function1, obj);
        int i4 = ICustomTabsService_Parcel + 1;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit Messages_gKt(WatchlistViewModel watchlistViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 85;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtilsCompanion(-891134272, new Object[]{watchlistViewModel}, PigeonApiWebResourceError.ColorUtils(), 891134313, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        int i4 = ICustomTabsService_Parcel + 93;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 3;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityServiceStubProxy(function1, obj);
        if (i3 == 0) {
            int i4 = 99 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(WatchlistViewModel watchlistViewModel, Watchlist watchlist, List list) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 103;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return Messages_gKt(watchlistViewModel, watchlist, list);
        }
        Messages_gKt(watchlistViewModel, watchlist, list);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 113;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        INotificationSideChannel_Parcel(function1, obj);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 65;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        INotificationSideChannelDefault(function1, obj);
        int i4 = IPostMessageServiceDefault + 13;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 57;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        INotificationSideChannelStub(function1, obj);
        if (i3 != 0) {
            int i4 = 75 / 0;
        }
        int i5 = ICustomTabsService_Parcel + 33;
        IPostMessageServiceDefault = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 18 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 101;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            return CoroutineDebuggingKt(watchlistViewModel, th);
        }
        CoroutineDebuggingKt(watchlistViewModel, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 69;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsService = ICustomTabsService(watchlistViewModel, th);
        int i4 = IPostMessageServiceDefault + 11;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 47 / 0;
        }
        return unitICustomTabsService;
    }

    public static /* synthetic */ Unit ToggleMessage(WatchlistViewModel watchlistViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 29;
        IPostMessageServiceDefault = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ICustomTabsCallbackStub(watchlistViewModel);
            obj.hashCode();
            throw null;
        }
        Unit unitICustomTabsCallbackStub = ICustomTabsCallbackStub(watchlistViewModel);
        int i3 = IPostMessageServiceDefault + 11;
        ICustomTabsService_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            return unitICustomTabsCallbackStub;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 87;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageService(function1, obj);
        int i4 = ICustomTabsService_Parcel + 69;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 69;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(739802349, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -739802312, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        } else {
            ColorUtilsCompanion(739802349, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -739802312, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
            int i3 = 20 / 0;
        }
    }

    public static /* synthetic */ boolean WakelockPlusApi(WatchlistViewModel watchlistViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 111;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        boolean zICustomTabsServiceDefault = ICustomTabsServiceDefault(watchlistViewModel);
        int i4 = ICustomTabsService_Parcel + 49;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        return zICustomTabsServiceDefault;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 125;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCodec = WakelockPlusApiCodec(watchlistViewModel, th);
        int i4 = ICustomTabsService_Parcel + 81;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 != 0) {
            return unitWakelockPlusApiCodec;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 91;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        AudioAttributesImplApi21Parcelizer(function1, obj);
        int i4 = IPostMessageServiceDefault + 107;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ boolean WakelockPlusApiCompanion(WatchlistViewModel watchlistViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 39;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            ICustomTabsCallback_Parcel(watchlistViewModel);
            throw null;
        }
        boolean zICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel(watchlistViewModel);
        int i3 = IPostMessageServiceDefault + 121;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        return zICustomTabsCallback_Parcel;
    }

    public static /* synthetic */ void IsEnabledMessage(WatchlistViewModel watchlistViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 117;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsService_Parcel(watchlistViewModel);
        int i4 = IPostMessageServiceDefault + 75;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 31;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(640650138, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -640650126, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
            throw null;
        }
        ColorUtilsCompanion(640650138, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -640650126, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        int i3 = ICustomTabsService_Parcel + 63;
        IPostMessageServiceDefault = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(WatchlistViewModel watchlistViewModel, WatchlistModel watchlistModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 119;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(watchlistViewModel, watchlistModel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(watchlistViewModel, watchlistModel);
        int i3 = ICustomTabsService_Parcel + 73;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit FlutterError(WatchlistViewModel watchlistViewModel, Throwable th) {
        return (Unit) ColorUtilsCompanion(-1600447760, new Object[]{watchlistViewModel, th}, PigeonApiWebResourceError.ColorUtils(), 1600447768, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(WatchlistViewModel watchlistViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 75;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel(watchlistViewModel, th);
        int i4 = ICustomTabsService_Parcel + 123;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 70 / 0;
        }
        return unitICustomTabsCallback_Parcel;
    }

    public static /* synthetic */ MutableLiveData IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 81;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataINotificationSideChannelStub = INotificationSideChannelStub();
        int i4 = IPostMessageServiceDefault + 73;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 95 / 0;
        }
        return mutableLiveDataINotificationSideChannelStub;
    }

    public static /* synthetic */ Unit IsEnabledMessage(WatchlistViewModel watchlistViewModel, Watchlist watchlist, List list) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 71;
        IPostMessageServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            unit = (Unit) ColorUtilsCompanion(-522545657, new Object[]{watchlistViewModel, watchlist, list}, PigeonApiWebResourceError.ColorUtils(), 522545697, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
            int i3 = 94 / 0;
        } else {
            unit = (Unit) ColorUtilsCompanion(-522545657, new Object[]{watchlistViewModel, watchlist, list}, PigeonApiWebResourceError.ColorUtils(), 522545697, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        }
        int i4 = ICustomTabsService_Parcel + 25;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 29;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(-817483164, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), 817483174, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        } else {
            ColorUtilsCompanion(-817483164, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), 817483174, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtils(WatchlistViewModel watchlistViewModel) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 97;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtilsCompanion(1944441021, new Object[]{watchlistViewModel}, PigeonApiWebResourceError.ColorUtils(), -1944441016, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        int i4 = ICustomTabsService_Parcel + 37;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ MutableLiveData ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 113;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = PigeonApiWebResourceError.ColorUtils();
        MutableLiveData mutableLiveData = (MutableLiveData) ColorUtilsCompanion(-1783809795, new Object[0], PigeonApiWebResourceError.ColorUtils(), 1783809797, iColorUtils, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        int i4 = IPostMessageServiceDefault + 95;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    public static /* synthetic */ SingleLiveEvent FlutterError() {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 59;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            ITrustedWebActivityCallback_Parcel();
            throw null;
        }
        SingleLiveEvent singleLiveEventITrustedWebActivityCallback_Parcel = ITrustedWebActivityCallback_Parcel();
        int i3 = ICustomTabsService_Parcel + 101;
        IPostMessageServiceDefault = i3 % 128;
        if (i3 % 2 != 0) {
            return singleLiveEventITrustedWebActivityCallback_Parcel;
        }
        throw null;
    }

    public static /* synthetic */ MutableLiveData IsEnabledMessageCompanion(WatchlistViewModel watchlistViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 45;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataIEngagementSignalsCallbackDefault = IEngagementSignalsCallbackDefault(watchlistViewModel);
        int i4 = IPostMessageServiceDefault + 35;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveDataIEngagementSignalsCallbackDefault;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(WatchlistViewModel watchlistViewModel, Watchlist watchlist, List list) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 35;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(watchlistViewModel, watchlist, list);
        int i4 = IPostMessageServiceDefault + 81;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            return unitWakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(WatchlistViewModel watchlistViewModel, WatchlistModel watchlistModel) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 83;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(watchlistViewModel, watchlistModel);
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(watchlistViewModel, watchlistModel);
        int i3 = IPostMessageServiceDefault + 57;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 101;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(-84048265, new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), 84048303, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        int i4 = IPostMessageServiceDefault + 23;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void FlutterError(WatchlistViewModel watchlistViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 83;
        IPostMessageServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        _BOUNDARY(watchlistViewModel);
        if (i3 == 0) {
            int i4 = 92 / 0;
        }
        int i5 = ICustomTabsService_Parcel + 29;
        IPostMessageServiceDefault = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ MutableLiveData ColorUtils() {
        int iColorUtils = PigeonApiWebResourceError.ColorUtils();
        return (MutableLiveData) ColorUtilsCompanion(725995589, new Object[0], PigeonApiWebResourceError.ColorUtils(), -725995561, iColorUtils, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
    }
}
