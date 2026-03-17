package br.com.xpinc.stock.trading.basetrade.presentation.viewmodel;

import android.content.res.Resources;
import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionStateResult;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.trading.R;
import br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalytics;
import br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeInteractor;
import br.com.xpinc.stock.trading.basetrade.domain.model.OverviewInfoViewType;
import br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt;
import br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum;
import br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockTradeSendOrderState;
import br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockTradeState;
import br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings;
import br.com.xpinc.stock.trading.settings.domain.model.StockTypeEnum;
import br.com.xpinc.stock.trading.simpletrading.domain.StockTradingSimpleTradeInteractor;
import br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel;
import br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StopTradeState;
import br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.TermTradeState;
import br.com.xpinc.stock.trading.trade.domain.StockTradingInteractor;
import br.com.xpinc.stock.trading.trade.domain.model.StockTrade;
import br.com.xpinc.stock.widget.input.options.model.BottomSheetOption;
import br.com.xpinc.stock.widget.overview.model.OverviewInfoView;
import br.com.xpinc.stock.widget.overview.model.OverviewItem;
import com.google.android.gms.internal.gtm.zzqq;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001Bñ\u0001\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0014\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u0014\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001b\u0012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001b\u0012\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001b\u0012\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001b\u0012\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0011H\u0000¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0018H\u0000¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0011H\u0000¢\u0006\u0004\b/\u0010,J\u000f\u00100\u001a\u00020\u0011H\u0000¢\u0006\u0004\b0\u0010,J\u0017\u00102\u001a\u0002012\u0006\u0010\u0003\u001a\u00020!H\u0000¢\u0006\u0004\b2\u00103J\u0017\u00102\u001a\u0002012\u0006\u0010\u0003\u001a\u000204H\u0000¢\u0006\u0004\b2\u00105J\u0011\u00107\u001a\u0004\u0018\u000106H\u0000¢\u0006\u0004\b7\u00108J\u0015\u0010;\u001a\b\u0012\u0004\u0012\u00020:09H\u0000¢\u0006\u0004\b;\u0010<J\u001f\u0010@\u001a\u0012\u0012\u0004\u0012\u00020>0=j\b\u0012\u0004\u0012\u00020>`?H\u0000¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u00020BH\u0000¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020BH\u0000¢\u0006\u0004\bE\u0010DJ\u000f\u0010F\u001a\u00020BH\u0000¢\u0006\u0004\bF\u0010DJ\u000f\u0010G\u001a\u00020BH\u0000¢\u0006\u0004\bG\u0010DJ\u000f\u0010H\u001a\u000201H\u0016¢\u0006\u0004\bH\u0010IJ\r\u0010J\u001a\u000201¢\u0006\u0004\bJ\u0010IJ\u000f\u0010K\u001a\u000201H\u0014¢\u0006\u0004\bK\u0010IJ\r\u0010L\u001a\u000201¢\u0006\u0004\bL\u0010IJ\r\u00102\u001a\u000201¢\u0006\u0004\b2\u0010IJ\u000f\u0010M\u001a\u000201H\u0002¢\u0006\u0004\bM\u0010IJ\u000f\u0010N\u001a\u000201H\u0000¢\u0006\u0004\bN\u0010IJ\r\u0010O\u001a\u000201¢\u0006\u0004\bO\u0010IJ\u000f\u0010P\u001a\u000201H\u0002¢\u0006\u0004\bP\u0010IJ\u000f\u0010Q\u001a\u000201H\u0002¢\u0006\u0004\bQ\u0010IJ\u000f\u0010R\u001a\u000201H\u0002¢\u0006\u0004\bR\u0010IJ\u000f\u0010S\u001a\u000201H\u0002¢\u0006\u0004\bS\u0010IJ\u0017\u0010T\u001a\u0002012\u0006\u0010\u0003\u001a\u00020\u0015H\u0002¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u000201H\u0000¢\u0006\u0004\bV\u0010IJ\r\u0010W\u001a\u00020\u001c¢\u0006\u0004\bW\u0010XJ\r\u0010Y\u001a\u00020B¢\u0006\u0004\bY\u0010DJ\r\u0010Z\u001a\u00020B¢\u0006\u0004\bZ\u0010DJ\r\u0010[\u001a\u00020B¢\u0006\u0004\b[\u0010DJ\r\u0010\\\u001a\u000201¢\u0006\u0004\b\\\u0010IJ\r\u0010]\u001a\u000201¢\u0006\u0004\b]\u0010IJ\r\u0010^\u001a\u000201¢\u0006\u0004\b^\u0010IJ\u0015\u0010_\u001a\u0002012\u0006\u0010\u0003\u001a\u00020\u0011¢\u0006\u0004\b_\u0010`J\u0015\u00102\u001a\u0002012\u0006\u0010\u0003\u001a\u00020\u0011¢\u0006\u0004\b2\u0010`J\r\u0010a\u001a\u000201¢\u0006\u0004\ba\u0010IJ\u0015\u0010b\u001a\u0002012\u0006\u0010\u0003\u001a\u00020\u0011¢\u0006\u0004\bb\u0010`J\r\u0010c\u001a\u000201¢\u0006\u0004\bc\u0010IJ\r\u0010d\u001a\u000201¢\u0006\u0004\bd\u0010IJ\u0015\u0010T\u001a\u0002012\u0006\u0010\u0003\u001a\u00020\u0011¢\u0006\u0004\bT\u0010`J\r\u0010e\u001a\u000201¢\u0006\u0004\be\u0010IJ\u0015\u0010;\u001a\u0002012\u0006\u0010\u0003\u001a\u00020\u0011¢\u0006\u0004\b;\u0010`J\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020g0f2\u0006\u0010\u0003\u001a\u00020\u0011H\u0000¢\u0006\u0004\b7\u0010hR\u0014\u0010b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u00102\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010jR\u0014\u0010;\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010lR\u0014\u0010T\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010mR\u0014\u0010_\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010nR\u0014\u00107\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010oR\u0014\u0010/\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010pR\u0014\u0010r\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010qR\u0017\u0010t\u001a\u00020\u00118\u0007¢\u0006\f\n\u0004\b0\u0010s\u001a\u0004\bt\u0010,R\u0014\u0010@\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bW\u0010sR\u001a\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bx\u0010vR\u001a\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00180\u00148\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bb\u0010vR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00180\u00148\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bT\u0010vR \u0010x\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010y\u001a\u0004\bz\u0010{R \u00100\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b7\u0010y\u001a\u0004\bT\u0010{R\u001a\u0010|\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bN\u0010yR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020!0\u001b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bc\u0010yR \u0010z\u001a\b\u0012\u0004\u0012\u00020#0\u001b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b]\u0010y\u001a\u0004\b|\u0010{R \u0010-\u001a\b\u0012\u0004\u0012\u00020%0\u001b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\ba\u0010y\u001a\u0004\bw\u0010{R\u0014\u0010Z\u001a\u00020'8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bz\u0010}R\"\u0010e\u001a\b\u0012\u0004\u0012\u0002040\u001b8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\br\u0010y\u001a\u0004\bb\u0010{R!\u0010d\u001a\b\u0012\u0004\u0012\u0002010~8\u0007X\u0087\u0004¢\u0006\r\n\u0004\bd\u0010\u007f\u001a\u0005\bu\u0010\u0080\u0001R\u0019\u0010\u0083\u0001\u001a\u00030\u0081\u00018\u0006@\u0006X\u0087\f¢\u0006\u0007\n\u0005\b;\u0010\u0082\u0001R#\u0010\\\u001a\t\u0012\u0005\u0012\u00030\u0084\u00010\u001b8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\be\u0010y\u001a\u0004\bk\u0010{R$\u0010c\u001a\t\u0012\u0005\u0012\u00030\u0085\u00010\u001b8\u0007@\u0006X\u0087\f¢\u0006\r\n\u0005\b\u0083\u0001\u0010y\u001a\u0004\bx\u0010{R#\u0010^\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010\u001b8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\bZ\u0010y\u001a\u0004\bi\u0010{R\"\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00150\u001b8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b|\u0010y\u001a\u0004\br\u0010{R%\u0010N\u001a\u00020B8\u0007@\u0007X\u0087\u000e¢\u0006\u0015\n\u0005\bw\u0010\u0087\u0001\u001a\u0005\b\u0083\u0001\u0010D\"\u0005\bT\u0010\u0088\u0001R\u0018\u0010]\u001a\u00030\u0089\u00018\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b/\u0010\u008a\u0001R\u0018\u0010S\u001a\u00030\u0089\u00018\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bt\u0010\u008a\u0001R%\u0010W\u001a\t\u0012\u0004\u0012\u00020\u001f0\u008b\u00018CX\u0083\u0084\u0002¢\u0006\u000f\n\u0005\b^\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockBaseTradeViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/stock/trading/trade/domain/StockTradingInteractor;", "p2", "Lbr/com/xpinc/stock/trading/basetrade/domain/StockBaseTradeInteractor;", "p3", "Lbr/com/xpinc/stock/trading/simpletrading/domain/StockTradingSimpleTradeInteractor;", "p4", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p5", "Landroid/content/res/Resources;", "p6", "Lbr/com/xpinc/stock/trading/basetrade/domain/StockBaseTradeAnalytics;", "p7", "", "p8", "p9", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "p10", "p11", "", "p12", "p13", "Landroidx/lifecycle/MutableLiveData;", "", "p14", "p15", "Lbr/com/xpinc/stock/trading/simpletrading/presentation/model/StockTradingSimpleTradeUIModel;", "p16", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "p17", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState;", "p18", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState;", "p19", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p20", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/stock/trading/trade/domain/StockTradingInteractor;Lbr/com/xpinc/stock/trading/basetrade/domain/StockBaseTradeInteractor;Lbr/com/xpinc/stock/trading/simpletrading/domain/StockTradingSimpleTradeInteractor;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Landroid/content/res/Resources;Lbr/com/xpinc/stock/trading/basetrade/domain/StockBaseTradeAnalytics;Ljava/lang/String;Ljava/lang/String;Lio/reactivex/subjects/BehaviorSubject;Lio/reactivex/subjects/BehaviorSubject;Lio/reactivex/subjects/BehaviorSubject;Lio/reactivex/subjects/BehaviorSubject;Landroidx/lifecycle/MutableLiveData;Landroidx/lifecycle/MutableLiveData;Landroidx/lifecycle/MutableLiveData;Landroidx/lifecycle/MutableLiveData;Landroidx/lifecycle/MutableLiveData;Landroidx/lifecycle/MutableLiveData;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)V", "IPostMessageServiceDefault", "()Ljava/lang/String;", "ICustomTabsCallbackDefault", "()I", "WakelockPlusApi", "CoroutineDebuggingKt", "", "ColorUtils", "(Lbr/com/xpinc/stock/exchange/domain/model/Side;)V", "Lbr/com/xpinc/stock/trading/basetrade/domain/model/StockBaseTradeTypeEnum;", "(Lbr/com/xpinc/stock/trading/basetrade/domain/model/StockBaseTradeTypeEnum;)V", "Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;", "ToggleMessage", "()Lbr/com/xpinc/stock/widget/overview/model/OverviewInfoView;", "", "Lbr/com/xpinc/stock/widget/overview/model/OverviewItem;", "ColorUtilsCompanion", "()Ljava/util/List;", "Ljava/util/ArrayList;", "Lbr/com/xpinc/stock/widget/feedback/model/FeedbackInfo;", "Lkotlin/collections/ColorUtilsCompanion;", "Messages_gKt", "()Ljava/util/ArrayList;", "", "ITrustedWebActivityServiceDefault", "()Z", "ITrustedWebActivityService", "ITrustedWebActivityCallback_Parcel", "ITrustedWebActivityCallbackStubProxy", "onCreate", "()V", "ITrustedWebActivityServiceStub", "onCleared", "IPostMessageServiceStubProxy", "ITrustedWebActivityCallbackDefault", "ICustomTabsServiceStubProxy", "IPostMessageService", "IPostMessageServiceStub", "ITrustedWebActivityCallback", "IEngagementSignalsCallbackStub", "IEngagementSignalsCallbackStubProxy", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;)V", "ITrustedWebActivityCallbackStub", "IEngagementSignalsCallback_Parcel", "()D", "INotificationSideChannelDefault", "ICustomTabsCallbackStubProxy", "ICustomTabsCallback", "ICustomTabsServiceDefault", "ICustomTabsService_Parcel", "ICustomTabsServiceStub", "FlutterError", "(Ljava/lang/String;)V", "IEngagementSignalsCallbackDefault", "IsEnabledMessage", "IEngagementSignalsCallback", "ICustomTabsCallback_Parcel", "ICustomTabsCallbackStub", "", "Lbr/com/xpinc/stock/widget/input/options/model/BottomSheetOption;", "(Ljava/lang/String;)Ljava/util/List;", "ArtificialStackFrames", "Lio/reactivex/Scheduler;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xpinc/stock/trading/trade/domain/StockTradingInteractor;", "Lbr/com/xpinc/stock/trading/basetrade/domain/StockBaseTradeInteractor;", "Lbr/com/xpinc/stock/trading/simpletrading/domain/StockTradingSimpleTradeInteractor;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Landroid/content/res/Resources;", "Lbr/com/xpinc/stock/trading/basetrade/domain/StockBaseTradeAnalytics;", "WakelockPlusApiCompanion", "Ljava/lang/String;", "ToggleMessageCompanion", "WakelockPlusApiCompanioncodec2", "Lio/reactivex/subjects/BehaviorSubject;", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/lifecycle/MutableLiveData;", "_BOUNDARY", "()Landroidx/lifecycle/MutableLiveData;", "_CREATION", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/stock/trading/basetrade/domain/model/OverviewInfoViewType;", "Lbr/com/xpinc/stock/trading/basetrade/domain/model/OverviewInfoViewType;", "ICustomTabsService", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeState;", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeSendOrderState;", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeConnectionState;", "Z", "(Z)V", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Lbr/com/xpinc/commons/shared/viewmodel/SafeObserver;", "Lkotlin/Lazy;", "IPostMessageService_Parcel", "()Lbr/com/xpinc/commons/shared/viewmodel/SafeObserver;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockBaseTradeViewModel extends BaseViewModel {
    private static int IEngagementSignalsCallbackStub = 1;
    private static int IEngagementSignalsCallbackStubProxy;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final StockBaseTradeAnalytics WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public OverviewInfoViewType ICustomTabsService;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final String ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final StockBaseTradeInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final Resources WakelockPlusApi;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final IReporter ToggleMessage;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private MutableLiveData<StockTradeState> ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private MutableLiveData<StockTradeConnectionState> ICustomTabsServiceStub;
    private final SingleLiveEvent<Unit> ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private MutableLiveData<StockTradeSendOrderState> IEngagementSignalsCallback;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private final StockTradingSimpleTradeInteractor FlutterError;

    /* JADX INFO: renamed from: ICustomTabsServiceStub, reason: from kotlin metadata */
    private final Lazy IEngagementSignalsCallback_Parcel;

    /* JADX INFO: renamed from: ICustomTabsServiceStubProxy, reason: from kotlin metadata */
    private final MutableLiveData<StockTradingSimpleTradeUIModel> _CREATION;

    /* JADX INFO: renamed from: ICustomTabsService_Parcel, reason: from kotlin metadata */
    private final MutableLiveData<TermTradeState> _BOUNDARY;

    /* JADX INFO: renamed from: IEngagementSignalsCallback, reason: from kotlin metadata */
    private final MutableLiveData<Side> ICustomTabsCallback;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackDefault, reason: from kotlin metadata */
    private final MutableLiveData<StopTradeState> ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: IEngagementSignalsCallback_Parcel, reason: from kotlin metadata */
    private final String Messages_gKt;

    /* JADX INFO: renamed from: IPostMessageServiceDefault, reason: from kotlin metadata */
    private final MutableLiveData<Double> WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final BehaviorSubject<Integer> WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final BehaviorSubject<Integer> WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final StockTradingInteractor ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final MutableLiveData<Double> CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private CompositeDisposable IEngagementSignalsCallbackStubProxy;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private CompositeDisposable ICustomTabsService_Parcel;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private boolean ICustomTabsServiceStubProxy;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private MutableLiveData<StockBaseTradeTypeEnum> ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final BehaviorSubject<Quote> ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final BehaviorSubject<Quote> WakelockPlusApiCodec;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final RemoteConfigRepository ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private MutableLiveData<Quote> IEngagementSignalsCallbackDefault;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i2;
        int i8 = i4 | i7;
        int i9 = ~i3;
        int i10 = ~((~i4) | i7);
        int i11 = i2 + i3 + i + (1977613057 * i5) + (454551927 * i6);
        int i12 = i11 * i11;
        int i13 = (1378041352 * i2) + 473956352 + (953991674 * i3) + (212024839 * i8) + (i9 * (-212024839)) + ((-212024839) * i10) + (1166016512 * i) + ((-981467136) * i5) + ((-830472192) * i6) + ((-499122176) * i12);
        int i14 = (i2 * (-1131120504)) + 246467939 + (i3 * (-1131119078)) + (i8 * (-713)) + (i9 * 713) + (i10 * 713) + (i * (-1131119791)) + (i5 * (-1039407535)) + (i6 * 1820920743) + (i12 * 1447034880);
        boolean z = false;
        switch (i13 + (i14 * i14 * 1170210816)) {
            case 1:
                int i15 = 2 % 2;
                int i16 = IEngagementSignalsCallbackStubProxy + 81;
                IEngagementSignalsCallbackStub = i16 % 128;
                int i17 = i16 % 2;
                return null;
            case 2:
                return ColorUtils(objArr);
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                StockBaseTradeViewModel stockBaseTradeViewModel = (StockBaseTradeViewModel) objArr[0];
                boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
                int i18 = 2 % 2;
                int i19 = IEngagementSignalsCallbackStubProxy + 7;
                int i20 = i19 % 128;
                IEngagementSignalsCallbackStub = i20;
                int i21 = i19 % 2;
                stockBaseTradeViewModel.ICustomTabsServiceStubProxy = zBooleanValue;
                int i22 = i20 + 29;
                IEngagementSignalsCallbackStubProxy = i22 % 128;
                int i23 = i22 % 2;
                return null;
            case 5:
                return ColorUtilsCompanion(objArr);
            case 6:
                return IsEnabledMessage(objArr);
            case 7:
                return WakelockPlusApiCompanion(objArr);
            case 8:
                final StockBaseTradeViewModel stockBaseTradeViewModel2 = (StockBaseTradeViewModel) objArr[0];
                int i24 = 2 % 2;
                stockBaseTradeViewModel2.ICustomTabsService_Parcel.ColorUtilsCompanion();
                CompositeDisposable compositeDisposable = stockBaseTradeViewModel2.ICustomTabsService_Parcel;
                Observable<StockExchangeConnectionStateResult> observableWakelockPlusApiCompanion = stockBaseTradeViewModel2.ColorUtilsCompanion.WakelockPlusApiCompanion();
                final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda26
                    private static int IsEnabledMessage = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i25 = 2 % 2;
                        int i26 = IsEnabledMessage + 119;
                        IsEnabledMessageCompanion = i26 % 128;
                        int i27 = i26 % 2;
                        Unit unitIsEnabledMessageCompanion = StockBaseTradeViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (StockExchangeConnectionStateResult) obj);
                        int i28 = IsEnabledMessageCompanion + 67;
                        IsEnabledMessage = i28 % 128;
                        if (i28 % 2 == 0) {
                            return unitIsEnabledMessageCompanion;
                        }
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                };
                Consumer<? super StockExchangeConnectionStateResult> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda27
                    private static int FlutterError = 0;
                    private static int IsEnabledMessage = 1;

                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        int i25 = 2 % 2;
                        int i26 = IsEnabledMessage + 77;
                        FlutterError = i26 % 128;
                        int i27 = i26 % 2;
                        StockBaseTradeViewModel.ICustomTabsCallback(function1, obj);
                        int i28 = IsEnabledMessage + 67;
                        FlutterError = i28 % 128;
                        if (i28 % 2 == 0) {
                            return;
                        }
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                };
                final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda28
                    private static int FlutterError = 0;
                    private static int IsEnabledMessage = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i25 = 2 % 2;
                        int i26 = IsEnabledMessage + 57;
                        FlutterError = i26 % 128;
                        int i27 = i26 % 2;
                        Unit unitFlutterError = StockBaseTradeViewModel.FlutterError(this.IsEnabledMessageCompanion, (Throwable) obj);
                        int i28 = FlutterError + 71;
                        IsEnabledMessage = i28 % 128;
                        int i29 = i28 % 2;
                        return unitFlutterError;
                    }
                };
                compositeDisposable.ColorUtilsCompanion(observableWakelockPlusApiCompanion.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda29
                    private static int FlutterError = 0;
                    private static int IsEnabledMessage = 1;

                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        int i25 = 2 % 2;
                        int i26 = FlutterError + 23;
                        IsEnabledMessage = i26 % 128;
                        if (i26 % 2 != 0) {
                            StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), -159514370, 159514386, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{function12, obj}, zzqq.ColorUtilsCompanion());
                        } else {
                            StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), -159514370, 159514386, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{function12, obj}, zzqq.ColorUtilsCompanion());
                            Object obj2 = null;
                            obj2.hashCode();
                            throw null;
                        }
                    }
                }));
                int i25 = IEngagementSignalsCallbackStubProxy + 53;
                IEngagementSignalsCallbackStub = i25 % 128;
                int i26 = i25 % 2;
                return null;
            case 9:
                StockBaseTradeViewModel stockBaseTradeViewModel3 = (StockBaseTradeViewModel) objArr[0];
                int i27 = 2 % 2;
                if (stockBaseTradeViewModel3.ICustomTabsCallbackStub.getValue() == StockBaseTradeTypeEnum.TURBO_TRADING) {
                    int i28 = IEngagementSignalsCallbackStub + 35;
                    IEngagementSignalsCallbackStubProxy = i28 % 128;
                    z = i28 % 2 == 0;
                } else {
                    int i29 = IEngagementSignalsCallbackStubProxy + 31;
                    IEngagementSignalsCallbackStub = i29 % 128;
                    if (i29 % 2 == 0) {
                        int i30 = 5 / 2;
                    }
                }
                return Boolean.valueOf(z);
            case 10:
                return ToggleMessageCompanion(objArr);
            case 11:
                return Messages_gKt(objArr);
            case 12:
                return WakelockPlusApi(objArr);
            case 13:
                return ToggleMessage(objArr);
            case 14:
                StockBaseTradeViewModel stockBaseTradeViewModel4 = (StockBaseTradeViewModel) objArr[0];
                int i31 = 2 % 2;
                int i32 = IEngagementSignalsCallbackStub + 61;
                IEngagementSignalsCallbackStubProxy = i32 % 128;
                int i33 = i32 % 2;
                stockBaseTradeViewModel4.WakelockPlusApiCompanioncodec2.onNext(5);
                stockBaseTradeViewModel4.WakelockPlusApiCompanionExternalSyntheticLambda0.onNext(5);
                int i34 = IEngagementSignalsCallbackStubProxy + 115;
                IEngagementSignalsCallbackStub = i34 % 128;
                int i35 = i34 % 2;
                return null;
            case 15:
                return WakelockPlusApiCodec(objArr);
            case 16:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 17:
                return ArtificialStackFrames(objArr);
            case 18:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 19:
                StockBaseTradeViewModel stockBaseTradeViewModel5 = (StockBaseTradeViewModel) objArr[0];
                Throwable th = (Throwable) objArr[1];
                int i36 = 2 % 2;
                int i37 = IEngagementSignalsCallbackStubProxy + 47;
                IEngagementSignalsCallbackStub = i37 % 128;
                int i38 = i37 % 2;
                Unit unitToggleMessage = ToggleMessage(stockBaseTradeViewModel5, th);
                int i39 = IEngagementSignalsCallbackStub + 49;
                IEngagementSignalsCallbackStubProxy = i39 % 128;
                int i40 = i39 % 2;
                return unitToggleMessage;
            case 20:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 21:
                return _BOUNDARY(objArr);
            case 22:
                return ICustomTabsCallback(objArr);
            case 23:
                return CoroutineDebuggingKt(objArr);
            case 24:
                return ICustomTabsCallbackDefault(objArr);
            case 25:
                return _CREATION(objArr);
            default:
                return FlutterError(objArr);
        }
    }

    @Inject
    public StockBaseTradeViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, StockTradingInteractor stockTradingInteractor, StockBaseTradeInteractor stockBaseTradeInteractor, StockTradingSimpleTradeInteractor stockTradingSimpleTradeInteractor, IReporter iReporter, Resources resources, StockBaseTradeAnalytics stockBaseTradeAnalytics, String str, String str2, BehaviorSubject<Quote> behaviorSubject, BehaviorSubject<Quote> behaviorSubject2, BehaviorSubject<Integer> behaviorSubject3, BehaviorSubject<Integer> behaviorSubject4, MutableLiveData<Double> mutableLiveData, MutableLiveData<Double> mutableLiveData2, MutableLiveData<StockTradingSimpleTradeUIModel> mutableLiveData3, MutableLiveData<Side> mutableLiveData4, MutableLiveData<TermTradeState> mutableLiveData5, MutableLiveData<StopTradeState> mutableLiveData6, RemoteConfigRepository remoteConfigRepository) {
        StockBaseTradeTypeEnum stockBaseTradeTypeEnumColorUtils;
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(stockTradingInteractor, "");
        Intrinsics.checkNotNullParameter(stockBaseTradeInteractor, "");
        Intrinsics.checkNotNullParameter(stockTradingSimpleTradeInteractor, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(stockBaseTradeAnalytics, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(behaviorSubject, "");
        Intrinsics.checkNotNullParameter(behaviorSubject2, "");
        Intrinsics.checkNotNullParameter(behaviorSubject3, "");
        Intrinsics.checkNotNullParameter(behaviorSubject4, "");
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        Intrinsics.checkNotNullParameter(mutableLiveData2, "");
        Intrinsics.checkNotNullParameter(mutableLiveData3, "");
        Intrinsics.checkNotNullParameter(mutableLiveData4, "");
        Intrinsics.checkNotNullParameter(mutableLiveData5, "");
        Intrinsics.checkNotNullParameter(mutableLiveData6, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        this.IsEnabledMessage = scheduler;
        this.ColorUtils = scheduler2;
        this.ColorUtilsCompanion = stockTradingInteractor;
        this.IsEnabledMessageCompanion = stockBaseTradeInteractor;
        this.FlutterError = stockTradingSimpleTradeInteractor;
        this.ToggleMessage = iReporter;
        this.WakelockPlusApi = resources;
        this.WakelockPlusApiCompanion = stockBaseTradeAnalytics;
        this.ToggleMessageCompanion = str;
        this.Messages_gKt = str2;
        this.WakelockPlusApiCodec = behaviorSubject;
        this.ArtificialStackFrames = behaviorSubject2;
        this.WakelockPlusApiCompanioncodec2 = behaviorSubject3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = behaviorSubject4;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = mutableLiveData;
        this.CoroutineDebuggingKt = mutableLiveData2;
        this._CREATION = mutableLiveData3;
        this.ICustomTabsCallback = mutableLiveData4;
        this._BOUNDARY = mutableLiveData5;
        this.ICustomTabsCallbackDefault = mutableLiveData6;
        this.ICustomTabsCallbackStubProxy = remoteConfigRepository;
        MutableLiveData<StockBaseTradeTypeEnum> mutableLiveData7 = new MutableLiveData<>();
        if (str2.length() == 0) {
            stockBaseTradeTypeEnumColorUtils = StockBaseTradeTypeEnum.UNDEFINED;
        } else {
            stockBaseTradeTypeEnumColorUtils = StockBaseTradeMapperKt.ColorUtils(StockTypeEnum.valueOf(str2));
            int i = IEngagementSignalsCallbackStubProxy + 81;
            IEngagementSignalsCallbackStub = i % 128;
            if (i % 2 != 0) {
                int i2 = 2 % 2;
            }
        }
        mutableLiveData7.setValue(stockBaseTradeTypeEnumColorUtils);
        this.ICustomTabsCallbackStub = mutableLiveData7;
        this.ICustomTabsCallback_Parcel = new SingleLiveEvent<>();
        this.ICustomTabsService = OverviewInfoViewType.MARGIN_LOAN;
        this.ICustomTabsServiceDefault = new MutableLiveData<>();
        this.IEngagementSignalsCallback = new MutableLiveData<>();
        this.ICustomTabsServiceStub = new MutableLiveData<>();
        this.IEngagementSignalsCallbackDefault = new MutableLiveData<>();
        this.ICustomTabsServiceStubProxy = true;
        this.ICustomTabsService_Parcel = new CompositeDisposable();
        this.IEngagementSignalsCallbackStubProxy = new CompositeDisposable();
        this.IEngagementSignalsCallback_Parcel = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 125;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                SafeObserver safeObserverIsEnabledMessage = StockBaseTradeViewModel.IsEnabledMessage(this.ColorUtils);
                int i6 = ColorUtilsCompanion + 49;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 59 / 0;
                }
                return safeObserverIsEnabledMessage;
            }
        });
        int i3 = IEngagementSignalsCallbackStub + 37;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
    }

    public final String IPostMessageServiceDefault() {
        String string;
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 45;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        if (!(!this.ICustomTabsServiceStubProxy)) {
            string = this.WakelockPlusApi.getString(R.string.ICustomTabsCallback_Parcel);
        } else {
            String string2 = this.WakelockPlusApi.getString(R.string.ICustomTabsService_Parcel);
            int i4 = IEngagementSignalsCallbackStub + 117;
            IEngagementSignalsCallbackStubProxy = i4 % 128;
            int i5 = i4 % 2;
            string = string2;
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    public final int ICustomTabsCallbackDefault() {
        int i;
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStub;
        int i4 = i3 + 61;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        if (this.ICustomTabsServiceStubProxy) {
            int i6 = i3 + 103;
            IEngagementSignalsCallbackStubProxy = i6 % 128;
            int i7 = i6 % 2;
            i = R.drawable.IsEnabledMessageCompanion;
        } else {
            i = R.drawable.ColorUtils;
        }
        int i8 = IEngagementSignalsCallbackStubProxy + 27;
        IEngagementSignalsCallbackStub = i8 % 128;
        int i9 = i8 % 2;
        return i;
    }

    public final String WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 85;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            this.ICustomTabsCallback.getValue();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Side value = this.ICustomTabsCallback.getValue();
        if (value == null || WhenMappings.$EnumSwitchMapping$0[value.ordinal()] != 1) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = this.WakelockPlusApi.getString(R.string.ITrustedWebActivityCallbackStubProxy);
            Intrinsics.checkNotNullExpressionValue(string, "");
            String str = String.format(string, Arrays.copyOf(new Object[]{this.WakelockPlusApi.getString(R.string.WakelockPlusApiCodec)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "");
            return str;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String string2 = this.WakelockPlusApi.getString(R.string.ITrustedWebActivityCallbackStubProxy);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{this.WakelockPlusApi.getString(R.string.ICustomTabsCallbackStub)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "");
        int i3 = IEngagementSignalsCallbackStubProxy + 25;
        IEngagementSignalsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        return str2;
    }

    public final String CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 27;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Side value = this.ICustomTabsCallback.getValue();
        if (value != null) {
            int i4 = IEngagementSignalsCallbackStub + 79;
            IEngagementSignalsCallbackStubProxy = i4 % 128;
            if (i4 % 2 == 0 ? WhenMappings.$EnumSwitchMapping$0[value.ordinal()] == 1 : WhenMappings.$EnumSwitchMapping$0[value.ordinal()] == 0) {
                int i5 = IEngagementSignalsCallbackStubProxy + 3;
                IEngagementSignalsCallbackStub = i5 % 128;
                int i6 = i5 % 2;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string = this.WakelockPlusApi.getString(R.string.IPostMessageServiceStub);
                Intrinsics.checkNotNullExpressionValue(string, "");
                String str = String.format(string, Arrays.copyOf(new Object[]{this.WakelockPlusApi.getString(R.string.ICustomTabsCallbackStub)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "");
                return str;
            }
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String string2 = this.WakelockPlusApi.getString(R.string.IPostMessageServiceStub);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{this.WakelockPlusApi.getString(R.string.WakelockPlusApiCodec)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "");
        return str2;
    }

    public final void ColorUtils(Side p0) {
        OverviewInfoViewType overviewInfoViewType;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ICustomTabsCallback.setValue(p0);
        this.ICustomTabsCallbackDefault.setValue(new StopTradeState.UpdateSide(p0));
        if (p0 == Side.BUY) {
            int i2 = IEngagementSignalsCallbackStubProxy + 101;
            IEngagementSignalsCallbackStub = i2 % 128;
            int i3 = i2 % 2;
            overviewInfoViewType = OverviewInfoViewType.MARGIN_LOAN;
        } else {
            overviewInfoViewType = OverviewInfoViewType.UNDEFINED;
            int i4 = IEngagementSignalsCallbackStub + 95;
            IEngagementSignalsCallbackStubProxy = i4 % 128;
            int i5 = i4 % 2;
        }
        this.ICustomTabsService = overviewInfoViewType;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockBaseTradeViewModel stockBaseTradeViewModel = (StockBaseTradeViewModel) objArr[0];
        StockBaseTradeTypeEnum stockBaseTradeTypeEnum = (StockBaseTradeTypeEnum) objArr[1];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 1;
        IEngagementSignalsCallbackStub = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockBaseTradeTypeEnum, "");
            stockBaseTradeViewModel.ICustomTabsCallbackStub.setValue(stockBaseTradeTypeEnum);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockBaseTradeTypeEnum, "");
        stockBaseTradeViewModel.ICustomTabsCallbackStub.setValue(stockBaseTradeTypeEnum);
        int i3 = IEngagementSignalsCallbackStubProxy + 53;
        IEngagementSignalsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    public final OverviewInfoView ToggleMessage() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 93;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            this.ICustomTabsCallback.getValue();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StockBaseTradeInteractor stockBaseTradeInteractor = this.IsEnabledMessageCompanion;
        Side value = this.ICustomTabsCallback.getValue();
        if (value == null) {
            value = Side.BUY;
            int i3 = IEngagementSignalsCallbackStubProxy + 65;
            IEngagementSignalsCallbackStub = i3 % 128;
            int i4 = i3 % 2;
        }
        Side side = value;
        StockTradingSimpleTradeUIModel value2 = this._CREATION.getValue();
        double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        double quantity = value2 != null ? value2.getQuantity() : 0.0d;
        Double value3 = this.CoroutineDebuggingKt.getValue();
        if (value3 != null) {
            dDoubleValue = value3.doubleValue();
        }
        return stockBaseTradeInteractor.FlutterError(side, quantity, dDoubleValue);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object _CREATION(java.lang.Object[] r14) {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel._CREATION(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.ArrayList<br.com.xpinc.stock.widget.feedback.model.FeedbackInfo> Messages_gKt() {
        /*
            r13 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeInteractor r2 = r13.IsEnabledMessageCompanion
            java.lang.String r3 = r13.ToggleMessageCompanion
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel> r1 = r13._CREATION
            java.lang.Object r1 = r1.getValue()
            br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel r1 = (br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel) r1
            java.lang.String r4 = "COMMON_STOCK"
            java.lang.String r5 = ""
            if (r1 == 0) goto L42
            int r6 = br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStubProxy
            int r6 = r6 + 25
            int r7 = r6 % 128
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStub = r7
            int r6 = r6 % r0
            if (r6 == 0) goto L38
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.exchange.domain.model.Quote> r6 = r13.IEngagementSignalsCallbackDefault
            java.lang.Object r6 = r6.getValue()
            br.com.xpinc.stock.exchange.domain.model.Quote r6 = (br.com.xpinc.stock.exchange.domain.model.Quote) r6
            if (r6 == 0) goto L30
            java.lang.String r6 = r6.getStockType()
            if (r6 != 0) goto L31
        L30:
            r6 = r4
        L31:
            java.lang.String r1 = r1.getFormattedPrice(r6)
            if (r1 != 0) goto L43
            goto L42
        L38:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.exchange.domain.model.Quote> r0 = r13.IEngagementSignalsCallbackDefault
            java.lang.Object r0 = r0.getValue()
            br.com.xpinc.stock.exchange.domain.model.Quote r0 = (br.com.xpinc.stock.exchange.domain.model.Quote) r0
            r0 = 0
            throw r0
        L42:
            r1 = r5
        L43:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel> r6 = r13._CREATION
            java.lang.Object r6 = r6.getValue()
            br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel r6 = (br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel) r6
            if (r6 == 0) goto L52
            double r6 = r6.getQuantity()
            goto L54
        L52:
            r6 = 0
        L54:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel> r8 = r13._CREATION
            java.lang.Object r8 = r8.getValue()
            br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel r8 = (br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel) r8
            if (r8 == 0) goto L64
            br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce r8 = r8.getTimeInForce()
            if (r8 != 0) goto L66
        L64:
            br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce r8 = br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce.DAY
        L66:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel> r9 = r13._CREATION
            java.lang.Object r9 = r9.getValue()
            br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel r9 = (br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel) r9
            if (r9 == 0) goto L76
            java.util.Date r9 = r9.getDateScheduled()
            if (r9 != 0) goto L7b
        L76:
            java.util.Date r9 = new java.util.Date
            r9.<init>()
        L7b:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel> r10 = r13._CREATION
            java.lang.Object r10 = r10.getValue()
            br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel r10 = (br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel) r10
            if (r10 == 0) goto L8b
            java.lang.String r10 = r10.estimatedPrice()
            if (r10 != 0) goto L8c
        L8b:
            r10 = r5
        L8c:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum> r5 = r13.ICustomTabsCallbackStub
            java.lang.Object r5 = r5.getValue()
            br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum r5 = (br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum) r5
            if (r5 != 0) goto La1
            br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum r5 = br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum.SIMPLE_TRADING
            int r11 = br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStub
            int r11 = r11 + 61
            int r12 = r11 % 128
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStubProxy = r12
            int r11 = r11 % r0
        La1:
            r0 = r5
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.exchange.domain.model.Quote> r5 = r13.IEngagementSignalsCallbackDefault
            java.lang.Object r5 = r5.getValue()
            br.com.xpinc.stock.exchange.domain.model.Quote r5 = (br.com.xpinc.stock.exchange.domain.model.Quote) r5
            if (r5 == 0) goto Lb5
            java.lang.String r5 = r5.getStockType()
            if (r5 != 0) goto Lb3
            goto Lb5
        Lb3:
            r11 = r5
            goto Lb6
        Lb5:
            r11 = r4
        Lb6:
            r4 = r1
            r5 = r6
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r0
            java.util.ArrayList r0 = r2.FlutterError(r3, r4, r5, r7, r8, r9, r10, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.Messages_gKt():java.util.ArrayList");
    }

    private boolean ITrustedWebActivityServiceDefault() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 87;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        boolean z = !(this.ICustomTabsCallbackStub.getValue() != StockBaseTradeTypeEnum.UNDEFINED);
        int i4 = IEngagementSignalsCallbackStubProxy + 59;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private boolean ITrustedWebActivityService() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 83;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 55 / 0;
            if (this.ICustomTabsCallbackStub.getValue() != StockBaseTradeTypeEnum.SIMPLE_TRADING) {
                return false;
            }
        } else if (this.ICustomTabsCallbackStub.getValue() != StockBaseTradeTypeEnum.SIMPLE_TRADING) {
            return false;
        }
        int i4 = IEngagementSignalsCallbackStub + 99;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    private boolean ITrustedWebActivityCallback_Parcel() {
        int i = 2 % 2;
        boolean z = false;
        if (this.ICustomTabsCallbackStub.getValue() == StockBaseTradeTypeEnum.MARKET_TRADING) {
            int i2 = IEngagementSignalsCallbackStub + 125;
            IEngagementSignalsCallbackStubProxy = i2 % 128;
            if (i2 % 2 == 0) {
                z = true;
            }
        }
        int i3 = IEngagementSignalsCallbackStub + 69;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        return z;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        MutableLiveData<Double> mutableLiveData;
        Double dValueOf;
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 19;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            super.onCreate();
            this.ColorUtilsCompanion.FlutterError();
            mutableLiveData = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            dValueOf = Double.valueOf(1.0d);
        } else {
            super.onCreate();
            this.ColorUtilsCompanion.FlutterError();
            mutableLiveData = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            dValueOf = Double.valueOf(1.0d);
        }
        mutableLiveData.setValue(dValueOf);
        ITrustedWebActivityServiceStub();
    }

    private void ITrustedWebActivityServiceStub() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 85;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            if (ITrustedWebActivityServiceDefault()) {
                ITrustedWebActivityCallbackDefault();
                return;
            }
            if (ITrustedWebActivityCallback_Parcel()) {
                return;
            }
            int i3 = IEngagementSignalsCallbackStubProxy + 111;
            IEngagementSignalsCallbackStub = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 20 / 0;
                if (ITrustedWebActivityService()) {
                    return;
                }
            } else if (!(!ITrustedWebActivityService())) {
                return;
            }
            this.ICustomTabsServiceDefault.setValue(StockTradeState.Loading.INSTANCE);
            if (ITrustedWebActivityService()) {
                FlutterError(zzqq.ColorUtilsCompanion(), -559866651, 559866665, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this}, zzqq.ColorUtilsCompanion());
                int i5 = IEngagementSignalsCallbackStubProxy + 49;
                IEngagementSignalsCallbackStub = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 2 / 4;
                }
            }
            ITrustedWebActivityCallback();
            return;
        }
        ITrustedWebActivityServiceDefault();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel, androidx.view.ViewModel
    public final void onCleared() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 101;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageServiceStubProxy();
        if (i3 == 0) {
            throw null;
        }
        int i4 = IEngagementSignalsCallbackStubProxy + 15;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    private void IPostMessageServiceStubProxy() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 105;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            ((Boolean) FlutterError(zzqq.ColorUtilsCompanion(), 1679141736, -1679141727, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this}, zzqq.ColorUtilsCompanion())).booleanValue();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (((Boolean) FlutterError(zzqq.ColorUtilsCompanion(), 1679141736, -1679141727, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this}, zzqq.ColorUtilsCompanion())).booleanValue()) {
            return;
        }
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Completable completableDoFinally = this.ColorUtilsCompanion.IsEnabledMessageCompanion().subscribeOn(this.ColorUtils).observeOn(this.IsEnabledMessage).doFinally(new Action() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i3 = 2 % 2;
                int i4 = FlutterError + 103;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                StockBaseTradeViewModel.ToggleMessage(this.IsEnabledMessageCompanion);
                int i6 = ColorUtils + 45;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 31 / 0;
                }
            }
        });
        Action action = new Action() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda10
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 1;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                int iColorUtilsCompanion = zzqq.ColorUtilsCompanion();
                StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), -500351985, 500351986, iColorUtilsCompanion, zzqq.ColorUtilsCompanion(), new Object[0], zzqq.ColorUtilsCompanion());
                int i6 = IsEnabledMessageCompanion + 65;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    throw null;
                }
            }
        };
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda12
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 7;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                StockBaseTradeViewModel stockBaseTradeViewModel = this.IsEnabledMessage;
                Throwable th = (Throwable) obj2;
                if (i5 == 0) {
                    return StockBaseTradeViewModel.IsEnabledMessageCompanion(stockBaseTradeViewModel, th);
                }
                StockBaseTradeViewModel.IsEnabledMessageCompanion(stockBaseTradeViewModel, th);
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(completableDoFinally.subscribe(action, new Consumer() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda13
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj2) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 89;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 1383224909, -1383224891, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{function1, obj2}, zzqq.ColorUtilsCompanion());
                } else {
                    StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 1383224909, -1383224891, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{function1, obj2}, zzqq.ColorUtilsCompanion());
                    int i5 = 96 / 0;
                }
            }
        }));
        int i3 = IEngagementSignalsCallbackStub + 59;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void WakelockPlusApiCompanion(StockBaseTradeViewModel stockBaseTradeViewModel) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 125;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
        stockBaseTradeViewModel.IEngagementSignalsCallbackStubProxy.ColorUtilsCompanion();
        stockBaseTradeViewModel.ICustomTabsService_Parcel.ColorUtilsCompanion();
        stockBaseTradeViewModel.getCompositeDisposable().ColorUtilsCompanion();
        int i4 = IEngagementSignalsCallbackStub + 95;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void IEngagementSignalsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 109;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IEngagementSignalsCallbackStub + 113;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda1(StockBaseTradeViewModel stockBaseTradeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 9;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
            IReporter iReporter = stockBaseTradeViewModel.ToggleMessage;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
        IReporter iReporter2 = stockBaseTradeViewModel.ToggleMessage;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 95;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        this._CREATION.observeForever(IPostMessageService_Parcel());
        int i4 = IEngagementSignalsCallbackStubProxy + 55;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0068, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0069, code lost:
    
        r1 = getCompositeDisposable();
        r2 = r11.ColorUtilsCompanion.ColorUtilsCompanion().subscribeOn(r11.ColorUtils).observeOn(r11.IsEnabledMessage);
        r4 = new br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda32(r11);
        r2 = r2.doOnSubscribe(new br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda33(r4));
        r4 = new br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda34(r11);
        r3 = new br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda35(r4);
        r4 = new br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda36(r11);
        r1.ColorUtilsCompanion(r2.subscribe(r3, new br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda1(r4)));
        r1 = br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStub + 119;
        br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStubProxy = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x00b1, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0037, code lost:
    
        if (((java.lang.Boolean) FlutterError(com.google.android.gms.internal.gtm.zzqq.ColorUtilsCompanion(), -12834432, 12834438, com.google.android.gms.internal.gtm.zzqq.ColorUtilsCompanion(), com.google.android.gms.internal.gtm.zzqq.ColorUtilsCompanion(), new java.lang.Object[]{r11}, com.google.android.gms.internal.gtm.zzqq.ColorUtilsCompanion())).booleanValue() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x005f, code lost:
    
        if ((!((java.lang.Boolean) FlutterError(com.google.android.gms.internal.gtm.zzqq.ColorUtilsCompanion(), -12834432, 12834438, com.google.android.gms.internal.gtm.zzqq.ColorUtilsCompanion(), com.google.android.gms.internal.gtm.zzqq.ColorUtilsCompanion(), new java.lang.Object[]{r11}, com.google.android.gms.internal.gtm.zzqq.ColorUtilsCompanion())).booleanValue()) != true) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0061, code lost:
    
        r11.ICustomTabsCallback_Parcel.setValue(kotlin.Unit.INSTANCE);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ITrustedWebActivityCallbackDefault() {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStub
            int r1 = r1 + 115
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStubProxy = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L3a
            java.lang.Object[] r9 = new java.lang.Object[r3]
            r9[r2] = r11
            int r7 = com.google.android.gms.internal.gtm.zzqq.ColorUtilsCompanion()
            int r4 = com.google.android.gms.internal.gtm.zzqq.ColorUtilsCompanion()
            int r8 = com.google.android.gms.internal.gtm.zzqq.ColorUtilsCompanion()
            int r10 = com.google.android.gms.internal.gtm.zzqq.ColorUtilsCompanion()
            r5 = -12834432(0xffffffffff3c2980, float:-2.5011034E38)
            r6 = 12834438(0xc3d686, float:1.7984878E-38)
            java.lang.Object r1 = FlutterError(r4, r5, r6, r7, r8, r9, r10)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r3 = 81
            int r3 = r3 / r2
            if (r1 == 0) goto L69
            goto L61
        L3a:
            java.lang.Object[] r9 = new java.lang.Object[r3]
            r9[r2] = r11
            int r7 = com.google.android.gms.internal.gtm.zzqq.ColorUtilsCompanion()
            int r4 = com.google.android.gms.internal.gtm.zzqq.ColorUtilsCompanion()
            int r8 = com.google.android.gms.internal.gtm.zzqq.ColorUtilsCompanion()
            int r10 = com.google.android.gms.internal.gtm.zzqq.ColorUtilsCompanion()
            r5 = -12834432(0xffffffffff3c2980, float:-2.5011034E38)
            r6 = 12834438(0xc3d686, float:1.7984878E-38)
            java.lang.Object r1 = FlutterError(r4, r5, r6, r7, r8, r9, r10)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r1 = r1 ^ r3
            if (r1 == r3) goto L69
        L61:
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent<kotlin.Unit> r0 = r11.ICustomTabsCallback_Parcel
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r0.setValue(r1)
            return
        L69:
            io.reactivex.disposables.CompositeDisposable r1 = r11.getCompositeDisposable()
            br.com.xpinc.stock.trading.trade.domain.StockTradingInteractor r2 = r11.ColorUtilsCompanion
            io.reactivex.Single r2 = r2.ColorUtilsCompanion()
            io.reactivex.Scheduler r3 = r11.ColorUtils
            io.reactivex.Single r2 = r2.subscribeOn(r3)
            io.reactivex.Scheduler r3 = r11.IsEnabledMessage
            io.reactivex.Single r2 = r2.observeOn(r3)
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda33 r3 = new br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda33
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda32 r4 = new br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda32
            r4.<init>()
            r3.<init>()
            io.reactivex.Single r2 = r2.doOnSubscribe(r3)
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda35 r3 = new br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda35
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda34 r4 = new br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda34
            r4.<init>()
            r3.<init>()
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda36 r4 = new br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda36
            r4.<init>()
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda1 r5 = new br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda1
            r5.<init>()
            io.reactivex.disposables.Disposable r2 = r2.subscribe(r3, r5)
            r1.ColorUtilsCompanion(r2)
            int r1 = br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStub
            int r1 = r1 + 119
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStubProxy = r2
            int r1 = r1 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.ITrustedWebActivityCallbackDefault():void");
    }

    private static final void ICustomTabsServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 113;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IEngagementSignalsCallbackStub + 99;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit Messages_gKt(StockBaseTradeViewModel stockBaseTradeViewModel) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 55;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
            stockBaseTradeViewModel.ICustomTabsServiceDefault.setValue(StockTradeState.Loading.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
        stockBaseTradeViewModel.ICustomTabsServiceDefault.setValue(StockTradeState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IEngagementSignalsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 5;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IEngagementSignalsCallbackStubProxy + 125;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessage(br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel r8, br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStub
            int r1 = r1 + 93
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStubProxy = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            br.com.xpinc.stock.trading.settings.domain.model.StockTypeEnum r9 = r9.getDefaultTradeType()
            if (r9 == 0) goto L26
            int r1 = br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStubProxy
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStub = r2
            int r1 = r1 % r0
            br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum r9 = br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt.ColorUtils(r9)
            if (r9 != 0) goto L31
        L26:
            br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum r9 = br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum.MARKET_TRADING
            int r1 = br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStub
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStubProxy = r2
            int r1 = r1 % r0
        L31:
            java.lang.Object[] r6 = new java.lang.Object[r0]
            r1 = 0
            r6[r1] = r8
            r1 = 1
            r6[r1] = r9
            int r4 = com.google.android.gms.internal.gtm.zzqq.ColorUtilsCompanion()
            int r1 = com.google.android.gms.internal.gtm.zzqq.ColorUtilsCompanion()
            int r5 = com.google.android.gms.internal.gtm.zzqq.ColorUtilsCompanion()
            int r7 = com.google.android.gms.internal.gtm.zzqq.ColorUtilsCompanion()
            r2 = -1266258322(0xffffffffb4866e6e, float:-2.5039793E-7)
            r3 = 1266258325(0x4b799195, float:1.6355733E7)
            FlutterError(r1, r2, r3, r4, r5, r6, r7)
            r8.ITrustedWebActivityServiceStub()
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            int r9 = br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStub
            int r9 = r9 + 35
            int r1 = r9 % 128
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStubProxy = r1
            int r9 = r9 % r0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IsEnabledMessage(br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel, br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings):kotlin.Unit");
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 91;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IEngagementSignalsCallbackStub + 111;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApiCompanioncodec2(StockBaseTradeViewModel stockBaseTradeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 115;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
        FlutterError(zzqq.ColorUtilsCompanion(), -1266258322, 1266258325, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeViewModel, StockBaseTradeTypeEnum.MARKET_TRADING}, zzqq.ColorUtilsCompanion());
        stockBaseTradeViewModel.ITrustedWebActivityServiceStub();
        IReporter iReporter = stockBaseTradeViewModel.ToggleMessage;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = IEngagementSignalsCallbackStub + 29;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ICustomTabsServiceStubProxy() {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.ICustomTabsServiceStubProxy():void");
    }

    private static final void ICustomTabsServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 61;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IEngagementSignalsCallbackStubProxy + 41;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Unit unit;
        StockBaseTradeViewModel stockBaseTradeViewModel = (StockBaseTradeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 65;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
            stockBaseTradeViewModel.IEngagementSignalsCallback.setValue(StockTradeSendOrderState.Loading.INSTANCE);
            unit = Unit.INSTANCE;
            int i3 = 72 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
            stockBaseTradeViewModel.IEngagementSignalsCallback.setValue(StockTradeSendOrderState.Loading.INSTANCE);
            unit = Unit.INSTANCE;
        }
        int i4 = IEngagementSignalsCallbackStubProxy + 43;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
        return unit;
    }

    private static final void IEngagementSignalsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 51;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit ColorUtils(StockBaseTradeViewModel stockBaseTradeViewModel, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
        MutableLiveData<StockTradeSendOrderState> mutableLiveData = stockBaseTradeViewModel.IEngagementSignalsCallback;
        Intrinsics.checkNotNull(str);
        mutableLiveData.setValue(new StockTradeSendOrderState.Success(str));
        Unit unit = Unit.INSTANCE;
        int i2 = IEngagementSignalsCallbackStub + 87;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IPostMessageServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 113;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IEngagementSignalsCallbackStub + 81;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit WakelockPlusApiCodec(StockBaseTradeViewModel stockBaseTradeViewModel, Throwable th) {
        StockTradeSendOrderState.Error error;
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 27;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
        MutableLiveData<StockTradeSendOrderState> mutableLiveData = stockBaseTradeViewModel.IEngagementSignalsCallback;
        Intrinsics.checkNotNull(th);
        if (!KotlinExtensionsKt.ColorUtils(th)) {
            error = StockTradeSendOrderState.Error.INSTANCE;
        } else {
            StockTradeSendOrderState.ErrorTimeout errorTimeout = StockTradeSendOrderState.ErrorTimeout.INSTANCE;
            int i4 = IEngagementSignalsCallbackStub + 43;
            IEngagementSignalsCallbackStubProxy = i4 % 128;
            int i5 = i4 % 2;
            error = errorTimeout;
        }
        mutableLiveData.setValue(error);
        stockBaseTradeViewModel.ToggleMessage.FlutterError(th);
        return Unit.INSTANCE;
    }

    public final void IPostMessageService() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 63;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallbackDefault();
        if (i3 != 0) {
            throw null;
        }
        int i4 = IEngagementSignalsCallbackStub + 103;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IPostMessageServiceStub() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<ConnectionResult> singleObserveOn = this.ColorUtilsCompanion.ColorUtils().subscribeOn(this.ColorUtils).observeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 39;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockBaseTradeViewModel.IsEnabledMessage(this.IsEnabledMessage, (ConnectionResult) obj);
                int i5 = ColorUtils + 81;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super ConnectionResult> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda11
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 9;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockBaseTradeViewModel.ToggleMessageCompanion(function1, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda22
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 69;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitToggleMessageCompanion = StockBaseTradeViewModel.ToggleMessageCompanion(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = FlutterError + 107;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitToggleMessageCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda30
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 53;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockBaseTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0(function12, obj);
                int i5 = ColorUtilsCompanion + 89;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = IEngagementSignalsCallbackStubProxy + 69;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final void ICustomTabsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 123;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IEngagementSignalsCallbackStubProxy + 125;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 91 / 0;
        }
    }

    private static final void ICustomTabsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 93;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 80 / 0;
        }
    }

    private static final Unit IsEnabledMessageCompanion(StockBaseTradeViewModel stockBaseTradeViewModel, ConnectionResult connectionResult) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 47;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
            stockBaseTradeViewModel.ICustomTabsCallbackStub.getValue();
            StockBaseTradeTypeEnum stockBaseTradeTypeEnum = StockBaseTradeTypeEnum.SIMPLE_TRADING;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
        if (stockBaseTradeViewModel.ICustomTabsCallbackStub.getValue() == StockBaseTradeTypeEnum.SIMPLE_TRADING) {
            int i3 = IEngagementSignalsCallbackStub + 7;
            IEngagementSignalsCallbackStubProxy = i3 % 128;
            if (i3 % 2 != 0) {
                stockBaseTradeViewModel.ColorUtils();
                int i4 = 83 / 0;
            } else {
                stockBaseTradeViewModel.ColorUtils();
            }
            int i5 = IEngagementSignalsCallbackStub + 39;
            IEngagementSignalsCallbackStubProxy = i5 % 128;
            int i6 = i5 % 2;
        }
        if (connectionResult.getConnected()) {
            int i7 = IEngagementSignalsCallbackStubProxy + 63;
            IEngagementSignalsCallbackStub = i7 % 128;
            if (i7 % 2 == 0) {
                stockBaseTradeViewModel.IEngagementSignalsCallbackStubProxy();
                int i8 = 76 / 0;
            } else {
                stockBaseTradeViewModel.IEngagementSignalsCallbackStubProxy();
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit ArtificialStackFrames(StockBaseTradeViewModel stockBaseTradeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 83;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
        stockBaseTradeViewModel.ICustomTabsServiceDefault.setValue(StockTradeState.Error.INSTANCE);
        IReporter iReporter = stockBaseTradeViewModel.ToggleMessage;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = IEngagementSignalsCallbackStubProxy + 63;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ITrustedWebActivityCallback() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 101;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(zzqq.ColorUtilsCompanion(), 764392564, -764392556, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this}, zzqq.ColorUtilsCompanion());
        if (!this.ColorUtilsCompanion.ToggleMessage()) {
            IPostMessageServiceStub();
            return;
        }
        int i4 = IEngagementSignalsCallbackStub + 7;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            IEngagementSignalsCallbackStubProxy();
            int i5 = 25 / 0;
        } else {
            IEngagementSignalsCallbackStubProxy();
        }
        int i6 = IEngagementSignalsCallbackStubProxy + 47;
        IEngagementSignalsCallbackStub = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 57 / 0;
        }
    }

    private static final void _BOUNDARY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 77;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 21 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049 A[PHI: r1
      0x0049: PHI (r1v5 br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState) = 
      (r1v4 br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState)
      (r1v8 br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState)
     binds: [B:8:0x002b, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtilsCompanion(br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel r4, br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionStateResult r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStubProxy
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStub = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState r1 = r5.getState()
            boolean r2 = r1 instanceof br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState.CONNECTED
            r3 = 60
            int r3 = r3 / 0
            r2 = r2 ^ 1
            if (r2 == 0) goto L2d
            goto L49
        L22:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState r1 = r5.getState()
            boolean r2 = r1 instanceof br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState.CONNECTED
            if (r2 == 0) goto L49
        L2d:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockTradeConnectionState> r1 = r4.ICustomTabsServiceStub
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockTradeConnectionState$Connected r2 = br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockTradeConnectionState.Connected.INSTANCE
            r1.setValue(r2)
            br.com.xpinc.stock.exchange.data.model.StockTypeChannel r5 = r5.getTypeChannel()
            br.com.xpinc.stock.exchange.data.model.StockTypeChannel r1 = br.com.xpinc.stock.exchange.data.model.StockTypeChannel.QUOTE
            if (r5 != r1) goto L5c
            r4.ITrustedWebActivityCallback()
            int r4 = br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStub
            int r4 = r4 + 85
            int r5 = r4 % 128
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStubProxy = r5
            int r4 = r4 % r0
            goto L5c
        L49:
            boolean r5 = r1 instanceof br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState.CONNECTING
            if (r5 == 0) goto L55
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockTradeConnectionState> r4 = r4.ICustomTabsServiceStub
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockTradeConnectionState$Connecting r5 = br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockTradeConnectionState.Connecting.INSTANCE
            r4.setValue(r5)
            goto L5c
        L55:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockTradeConnectionState> r4 = r4.ICustomTabsServiceStub
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockTradeConnectionState$Disconnected r5 = br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockTradeConnectionState.Disconnected.INSTANCE
            r4.setValue(r5)
        L5c:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.ColorUtilsCompanion(br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel, br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionStateResult):kotlin.Unit");
    }

    private static final void ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 125;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = IEngagementSignalsCallbackStub + 77;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 93 / 0;
        }
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        StockBaseTradeViewModel stockBaseTradeViewModel = (StockBaseTradeViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 73;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
            FlutterError(zzqq.ColorUtilsCompanion(), 764392564, -764392556, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeViewModel}, zzqq.ColorUtilsCompanion());
            IReporter iReporter = stockBaseTradeViewModel.ToggleMessage;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
        FlutterError(zzqq.ColorUtilsCompanion(), 764392564, -764392556, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeViewModel}, zzqq.ColorUtilsCompanion());
        IReporter iReporter2 = stockBaseTradeViewModel.ToggleMessage;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        Unit unit2 = Unit.INSTANCE;
        int i3 = IEngagementSignalsCallbackStub + 99;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 23;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 61 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = IEngagementSignalsCallbackStubProxy + 39;
        IEngagementSignalsCallbackStub = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 63;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = 79 / 0;
        return null;
    }

    private static final Unit ColorUtils(StockBaseTradeViewModel stockBaseTradeViewModel, StockTrade stockTrade) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 123;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
        stockBaseTradeViewModel.IsEnabledMessageCompanion(stockTrade.getQuote());
        stockBaseTradeViewModel.IEngagementSignalsCallbackDefault.setValue(stockTrade.getQuote());
        Unit unit = Unit.INSTANCE;
        int i4 = IEngagementSignalsCallbackStubProxy + 109;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
        return unit;
    }

    private static final Unit WakelockPlusApiCompanion(StockBaseTradeViewModel stockBaseTradeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 39;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
        IReporter iReporter = stockBaseTradeViewModel.ToggleMessage;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = IEngagementSignalsCallbackStub + 33;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private final void IEngagementSignalsCallbackStubProxy() {
        int i = 2 % 2;
        this.IEngagementSignalsCallbackStubProxy.ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = this.IEngagementSignalsCallbackStubProxy;
        Flowable<StockTrade> flowableObserveOn = this.ColorUtilsCompanion.Messages_gKt().subscribeOn(this.ColorUtils).observeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda14
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 35;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    obj2.hashCode();
                    throw null;
                }
                Unit unit = (Unit) StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), 1117072382, -1117072382, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this.ColorUtils, (StockTrade) obj}, zzqq.ColorUtilsCompanion());
                int i4 = IsEnabledMessage + 67;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return unit;
                }
                throw null;
            }
        };
        Consumer<? super StockTrade> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda16
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 19;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockBaseTradeViewModel.WakelockPlusApi(function1, obj);
                if (i4 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda17
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 69;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockBaseTradeViewModel stockBaseTradeViewModel = this.ColorUtilsCompanion;
                Throwable th = (Throwable) obj;
                if (i4 == 0) {
                    return StockBaseTradeViewModel.ColorUtilsCompanion(stockBaseTradeViewModel, th);
                }
                Unit unitColorUtilsCompanion = StockBaseTradeViewModel.ColorUtilsCompanion(stockBaseTradeViewModel, th);
                int i5 = 63 / 0;
                return unitColorUtilsCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda18
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 23;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockBaseTradeViewModel.ColorUtils(function12, obj);
                if (i4 != 0) {
                    int i5 = 8 / 0;
                }
            }
        }));
        CompositeDisposable compositeDisposable2 = getCompositeDisposable();
        Single<StockTrade> singleIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage();
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda19
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 81;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    StockBaseTradeViewModel.ColorUtils(this.IsEnabledMessage);
                    throw null;
                }
                Unit unitColorUtils = StockBaseTradeViewModel.ColorUtils(this.IsEnabledMessage);
                int i4 = IsEnabledMessageCompanion + 77;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 28 / 0;
                }
                return unitColorUtils;
            }
        };
        Single<StockTrade> singleDoFinally = singleIsEnabledMessage.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda20
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 33;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockBaseTradeViewModel.FlutterError(function13, obj);
                int i5 = FlutterError + 93;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }).subscribeOn(this.ColorUtils).observeOn(this.IsEnabledMessage).doFinally(new Action() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda21
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 19;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockBaseTradeViewModel.ColorUtilsCompanion(this.FlutterError);
                int i5 = IsEnabledMessage + 17;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function14 = new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda23
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 21;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), -634083307, 634083312, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this.FlutterError, (StockTrade) obj}, zzqq.ColorUtilsCompanion());
                int i5 = IsEnabledMessageCompanion + 23;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 98 / 0;
                }
                return unit;
            }
        };
        Consumer<? super StockTrade> consumer2 = new Consumer() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda24
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 123;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockBaseTradeViewModel.WakelockPlusApiCompanion(function14, obj);
                int i5 = IsEnabledMessageCompanion + 55;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        };
        final Function1 function15 = new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda25
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                int i2 = 2 % 2;
                int i3 = FlutterError + 121;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    unit = (Unit) StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), -416201907, 416201926, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this.ColorUtilsCompanion, (Throwable) obj}, zzqq.ColorUtilsCompanion());
                    int i4 = 83 / 0;
                } else {
                    unit = (Unit) StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), -416201907, 416201926, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this.ColorUtilsCompanion, (Throwable) obj}, zzqq.ColorUtilsCompanion());
                }
                int i5 = FlutterError + 53;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit;
                }
                throw null;
            }
        };
        compositeDisposable2.ColorUtilsCompanion(singleDoFinally.subscribe(consumer2, new Consumer() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda15
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 5;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), -542405225, 542405240, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{function15, obj}, zzqq.ColorUtilsCompanion());
                    throw null;
                }
                StockBaseTradeViewModel.FlutterError(zzqq.ColorUtilsCompanion(), -542405225, 542405240, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{function15, obj}, zzqq.ColorUtilsCompanion());
                int i4 = ColorUtils + 109;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = IEngagementSignalsCallbackStubProxy + 17;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ICustomTabsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 97;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 60 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = IEngagementSignalsCallbackStubProxy + 5;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit WakelockPlusApi(StockBaseTradeViewModel stockBaseTradeViewModel) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 77;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
            stockBaseTradeViewModel.ColorUtilsCompanion.FlutterError();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
        stockBaseTradeViewModel.ColorUtilsCompanion.FlutterError();
        int i3 = 41 / 0;
        return Unit.INSTANCE;
    }

    private static final void ToggleMessageCompanion(StockBaseTradeViewModel stockBaseTradeViewModel) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 125;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
            stockBaseTradeViewModel.ColorUtilsCompanion.WakelockPlusApi();
        } else {
            Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
            stockBaseTradeViewModel.ColorUtilsCompanion.WakelockPlusApi();
            throw null;
        }
    }

    private static final void ICustomTabsService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 91;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IEngagementSignalsCallbackStubProxy + 55;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit FlutterError(StockBaseTradeViewModel stockBaseTradeViewModel, StockTrade stockTrade) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 111;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
        stockBaseTradeViewModel.IsEnabledMessageCompanion(stockTrade.getQuote());
        stockBaseTradeViewModel.IEngagementSignalsCallbackDefault.setValue(stockTrade.getQuote());
        stockBaseTradeViewModel.ICustomTabsServiceDefault.setValue(StockTradeState.Success.INSTANCE);
        FlutterError(zzqq.ColorUtilsCompanion(), -559866651, 559866665, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeViewModel}, zzqq.ColorUtilsCompanion());
        Unit unit = Unit.INSTANCE;
        int i4 = IEngagementSignalsCallbackStub + 69;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final void ICustomTabsServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 59;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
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

    private static final Unit ToggleMessage(StockBaseTradeViewModel stockBaseTradeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 91;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
            stockBaseTradeViewModel.ICustomTabsServiceDefault.setValue(StockTradeState.Error.INSTANCE);
            IReporter iReporter = stockBaseTradeViewModel.ToggleMessage;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
        stockBaseTradeViewModel.ICustomTabsServiceDefault.setValue(StockTradeState.Error.INSTANCE);
        IReporter iReporter2 = stockBaseTradeViewModel.ToggleMessage;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        Unit unit2 = Unit.INSTANCE;
        int i3 = IEngagementSignalsCallbackStub + 57;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void IsEnabledMessageCompanion(Quote p0) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 7;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            this.WakelockPlusApiCodec.onNext(p0);
            this.ArtificialStackFrames.onNext(p0);
        } else {
            this.WakelockPlusApiCodec.onNext(p0);
            this.ArtificialStackFrames.onNext(p0);
            throw null;
        }
    }

    public final double IEngagementSignalsCallback_Parcel() {
        Double value;
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 85;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        StockTradingInteractor stockTradingInteractor = this.ColorUtilsCompanion;
        Quote value2 = this.IEngagementSignalsCallbackDefault.getValue();
        if (value2 != null) {
            int i4 = IEngagementSignalsCallbackStubProxy + 33;
            IEngagementSignalsCallbackStub = i4 % 128;
            int i5 = i4 % 2;
            value = value2.getValue();
        } else {
            value = null;
        }
        Quote value3 = this.IEngagementSignalsCallbackDefault.getValue();
        return stockTradingInteractor.FlutterError(value, value3 != null ? value3.getDecimalPlaces() : null);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockBaseTradeViewModel stockBaseTradeViewModel = (StockBaseTradeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 111;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            return Boolean.valueOf(stockBaseTradeViewModel.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        }
        stockBaseTradeViewModel.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean ICustomTabsCallbackStubProxy() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 71;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.FlutterError();
            throw null;
        }
        boolean zFlutterError = this.IsEnabledMessageCompanion.FlutterError();
        int i3 = IEngagementSignalsCallbackStub + 33;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        return zFlutterError;
    }

    public final boolean ICustomTabsCallback() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 9;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        }
        this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ToggleMessageCompanion(java.lang.Object[] r7) {
        /*
            r0 = 0
            r7 = r7[r0]
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel r7 = (br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel) r7
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStub
            int r1 = r1 + 57
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStubProxy = r2
            int r1 = r1 % r0
            boolean r1 = r7.ICustomTabsServiceStubProxy
            r1 = r1 ^ 1
            if (r1 == 0) goto L1c
            android.content.res.Resources r1 = r7.WakelockPlusApi
            int r2 = br.com.xpinc.stock.trading.R.string.ICustomTabsService_Parcel
            goto L20
        L1c:
            android.content.res.Resources r1 = r7.WakelockPlusApi
            int r2 = br.com.xpinc.stock.trading.R.string.ICustomTabsCallback_Parcel
        L20:
            java.lang.String r1 = r1.getString(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalytics r2 = r7.WakelockPlusApiCompanion
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.exchange.domain.model.Side> r3 = r7.ICustomTabsCallback
            java.lang.Object r3 = r3.getValue()
            br.com.xpinc.stock.exchange.domain.model.Side r3 = (br.com.xpinc.stock.exchange.domain.model.Side) r3
            android.content.res.Resources r4 = r7.WakelockPlusApi
            java.lang.String r3 = br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt.IsEnabledMessageCompanion(r3, r4)
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.exchange.domain.model.Quote> r4 = r7.IEngagementSignalsCallbackDefault
            java.lang.Object r4 = r4.getValue()
            br.com.xpinc.stock.exchange.domain.model.Quote r4 = (br.com.xpinc.stock.exchange.domain.model.Quote) r4
            if (r4 == 0) goto L50
            int r5 = br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStub
            int r5 = r5 + 49
            int r6 = r5 % 128
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStubProxy = r6
            int r5 = r5 % r0
            java.lang.String r0 = r4.getName()
            if (r0 != 0) goto L52
        L50:
            java.lang.String r0 = ""
        L52:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum> r4 = r7.ICustomTabsCallbackStub
            java.lang.Object r4 = r4.getValue()
            br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum r4 = (br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum) r4
            android.content.res.Resources r7 = r7.WakelockPlusApi
            java.lang.String r7 = br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt.ColorUtilsCompanion(r4, r7)
            r2.IsEnabledMessage(r3, r1, r7, r0)
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.ToggleMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ICustomTabsService_Parcel() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalytics r1 = r7.WakelockPlusApiCompanion
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.exchange.domain.model.Side> r2 = r7.ICustomTabsCallback
            java.lang.Object r2 = r2.getValue()
            br.com.xpinc.stock.exchange.domain.model.Side r2 = (br.com.xpinc.stock.exchange.domain.model.Side) r2
            android.content.res.Resources r3 = r7.WakelockPlusApi
            java.lang.String r2 = br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt.FlutterError(r2, r3)
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.exchange.domain.model.Quote> r3 = r7.IEngagementSignalsCallbackDefault
            java.lang.Object r3 = r3.getValue()
            br.com.xpinc.stock.exchange.domain.model.Quote r3 = (br.com.xpinc.stock.exchange.domain.model.Quote) r3
            if (r3 == 0) goto L39
            int r4 = br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStubProxy
            int r4 = r4 + 93
            int r5 = r4 % 128
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStub = r5
            int r4 = r4 % r0
            if (r4 != 0) goto L33
            java.lang.String r3 = r3.getName()
            r4 = 10
            int r4 = r4 / 0
            if (r3 != 0) goto L3b
            goto L39
        L33:
            java.lang.String r3 = r3.getName()
            if (r3 != 0) goto L3b
        L39:
            java.lang.String r3 = ""
        L3b:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum> r4 = r7.ICustomTabsCallbackStub
            java.lang.Object r4 = r4.getValue()
            br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum r4 = (br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum) r4
            android.content.res.Resources r5 = r7.WakelockPlusApi
            java.lang.String r4 = br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt.ColorUtilsCompanion(r4, r5)
            br.com.xpinc.stock.trading.basetrade.domain.model.OverviewInfoViewType r5 = r7.ICustomTabsService
            android.content.res.Resources r6 = r7.WakelockPlusApi
            java.lang.String r5 = br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt.ColorUtilsCompanion(r5, r6)
            r1.IsEnabledMessageCompanion(r2, r4, r3, r5)
            int r1 = br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStub
            int r1 = r1 + 33
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStubProxy = r2
            int r1 = r1 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.ICustomTabsService_Parcel():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ICustomTabsServiceStub() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStubProxy
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStub = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L56
            br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalytics r1 = r7.WakelockPlusApiCompanion
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.exchange.domain.model.Side> r3 = r7.ICustomTabsCallback
            java.lang.Object r3 = r3.getValue()
            br.com.xpinc.stock.exchange.domain.model.Side r3 = (br.com.xpinc.stock.exchange.domain.model.Side) r3
            android.content.res.Resources r4 = r7.WakelockPlusApi
            java.lang.String r3 = br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt.IsEnabledMessageCompanion(r3, r4)
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.exchange.domain.model.Quote> r4 = r7.IEngagementSignalsCallbackDefault
            java.lang.Object r4 = r4.getValue()
            br.com.xpinc.stock.exchange.domain.model.Quote r4 = (br.com.xpinc.stock.exchange.domain.model.Quote) r4
            if (r4 == 0) goto L42
            int r5 = br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStub
            int r5 = r5 + 101
            int r6 = r5 % 128
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStubProxy = r6
            int r5 = r5 % r0
            if (r5 != 0) goto L3b
            java.lang.String r0 = r4.getName()
            if (r0 != 0) goto L44
            goto L42
        L3b:
            r4.getName()
            r2.hashCode()
            throw r2
        L42:
            java.lang.String r0 = ""
        L44:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum> r2 = r7.ICustomTabsCallbackStub
            java.lang.Object r2 = r2.getValue()
            br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum r2 = (br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum) r2
            android.content.res.Resources r4 = r7.WakelockPlusApi
            java.lang.String r2 = br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt.ColorUtilsCompanion(r2, r4)
            r1.ColorUtils(r3, r2, r0)
            return
        L56:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.exchange.domain.model.Side> r0 = r7.ICustomTabsCallback
            java.lang.Object r0 = r0.getValue()
            br.com.xpinc.stock.exchange.domain.model.Side r0 = (br.com.xpinc.stock.exchange.domain.model.Side) r0
            android.content.res.Resources r1 = r7.WakelockPlusApi
            br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt.IsEnabledMessageCompanion(r0, r1)
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.exchange.domain.model.Quote> r0 = r7.IEngagementSignalsCallbackDefault
            java.lang.Object r0 = r0.getValue()
            br.com.xpinc.stock.exchange.domain.model.Quote r0 = (br.com.xpinc.stock.exchange.domain.model.Quote) r0
            r2.hashCode()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.ICustomTabsServiceStub():void");
    }

    public final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 33;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.WakelockPlusApiCompanion.IsEnabledMessage(StockBaseTradeMapperKt.IsEnabledMessageCompanion(this.ICustomTabsCallback.getValue(), this.WakelockPlusApi), p0);
            int i3 = 83 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.WakelockPlusApiCompanion.IsEnabledMessage(StockBaseTradeMapperKt.IsEnabledMessageCompanion(this.ICustomTabsCallback.getValue(), this.WakelockPlusApi), p0);
        }
        int i4 = IEngagementSignalsCallbackStubProxy + 121;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 67 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r2 != null) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0094 A[PHI: r3
      0x0094: PHI (r3v42 java.lang.String) = (r3v41 java.lang.String), (r3v43 java.lang.String) binds: [B:29:0x009a, B:25:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils(java.lang.String r21) {
        /*
            Method dump skipped, instruction units count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.ColorUtils(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object _BOUNDARY(java.lang.Object[] r22) {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel._BOUNDARY(java.lang.Object[]):java.lang.Object");
    }

    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 69;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.WakelockPlusApiCompanion.FlutterError(p0);
        int i4 = IEngagementSignalsCallbackStubProxy + 59;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IEngagementSignalsCallback() {
        Resources resources;
        int i;
        String name;
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStub;
        int i4 = i3 + 111;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        if (this.ICustomTabsServiceStubProxy) {
            int i6 = i3 + 105;
            IEngagementSignalsCallbackStubProxy = i6 % 128;
            if (i6 % 2 != 0) {
                resources = this.WakelockPlusApi;
                i = R.string.ICustomTabsCallback_Parcel;
                int i7 = 24 / 0;
            } else {
                resources = this.WakelockPlusApi;
                i = R.string.ICustomTabsCallback_Parcel;
            }
        } else {
            resources = this.WakelockPlusApi;
            i = R.string.ICustomTabsService_Parcel;
        }
        String string = resources.getString(i);
        Intrinsics.checkNotNull(string);
        StockBaseTradeAnalytics stockBaseTradeAnalytics = this.WakelockPlusApiCompanion;
        Quote value = this.IEngagementSignalsCallbackDefault.getValue();
        if (value == null || (name = value.getName()) == null) {
            int i8 = IEngagementSignalsCallbackStubProxy + 21;
            IEngagementSignalsCallbackStub = i8 % 128;
            int i9 = i8 % 2;
            name = "";
        }
        stockBaseTradeAnalytics.FlutterError(name, StockBaseTradeMapperKt.ColorUtilsCompanion(this.ICustomTabsCallbackStub.getValue(), this.WakelockPlusApi), string);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ICustomTabsCallback_Parcel() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalytics r1 = r6.WakelockPlusApiCompanion
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.exchange.domain.model.Side> r2 = r6.ICustomTabsCallback
            java.lang.Object r2 = r2.getValue()
            br.com.xpinc.stock.exchange.domain.model.Side r2 = (br.com.xpinc.stock.exchange.domain.model.Side) r2
            android.content.res.Resources r3 = r6.WakelockPlusApi
            java.lang.String r2 = br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt.IsEnabledMessageCompanion(r2, r3)
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.exchange.domain.model.Quote> r3 = r6.IEngagementSignalsCallbackDefault
            java.lang.Object r3 = r3.getValue()
            br.com.xpinc.stock.exchange.domain.model.Quote r3 = (br.com.xpinc.stock.exchange.domain.model.Quote) r3
            if (r3 == 0) goto L34
            int r4 = br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStubProxy
            int r4 = r4 + 47
            int r5 = r4 % 128
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStub = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L2f
            java.lang.String r3 = r3.getName()
            if (r3 != 0) goto L3f
            goto L34
        L2f:
            r3.getName()
            r0 = 0
            throw r0
        L34:
            int r3 = br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStubProxy
            int r3 = r3 + 95
            int r4 = r3 % 128
            br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.IEngagementSignalsCallbackStub = r4
            int r3 = r3 % r0
            java.lang.String r3 = ""
        L3f:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum> r0 = r6.ICustomTabsCallbackStub
            java.lang.Object r0 = r0.getValue()
            br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum r0 = (br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeTypeEnum) r0
            android.content.res.Resources r4 = r6.WakelockPlusApi
            java.lang.String r0 = br.com.xpinc.stock.trading.basetrade.domain.model.StockBaseTradeMapperKt.ColorUtilsCompanion(r0, r4)
            r1.ColorUtilsCompanion(r2, r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel.ICustomTabsCallback_Parcel():void");
    }

    public final void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 55;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.WakelockPlusApiCompanion.FlutterError(StockBaseTradeMapperKt.IsEnabledMessageCompanion(this.ICustomTabsCallback.getValue(), this.WakelockPlusApi), p0);
        int i4 = IEngagementSignalsCallbackStub + 67;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ICustomTabsCallbackStub() {
        String name;
        int i = 2 % 2;
        StockBaseTradeAnalytics stockBaseTradeAnalytics = this.WakelockPlusApiCompanion;
        String strIsEnabledMessageCompanion = StockBaseTradeMapperKt.IsEnabledMessageCompanion(this.ICustomTabsCallback.getValue(), this.WakelockPlusApi);
        Quote value = this.IEngagementSignalsCallbackDefault.getValue();
        if (value == null || (name = value.getName()) == null) {
            int i2 = IEngagementSignalsCallbackStub + 69;
            IEngagementSignalsCallbackStubProxy = i2 % 128;
            int i3 = i2 % 2;
            name = "";
        }
        stockBaseTradeAnalytics.IsEnabledMessageCompanion(strIsEnabledMessageCompanion, StockBaseTradeMapperKt.ColorUtilsCompanion(this.ICustomTabsCallbackStub.getValue(), this.WakelockPlusApi), name);
        int i4 = IEngagementSignalsCallbackStubProxy + 103;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 67;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(StockBaseTradeMapperKt.IsEnabledMessageCompanion(this.ICustomTabsCallback.getValue(), this.WakelockPlusApi), p0);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(StockBaseTradeMapperKt.IsEnabledMessageCompanion(this.ICustomTabsCallback.getValue(), this.WakelockPlusApi), p0);
        int i3 = IEngagementSignalsCallbackStubProxy + 57;
        IEngagementSignalsCallbackStub = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 6 / 0;
        }
    }

    private final SafeObserver<StockTradingSimpleTradeUIModel> IPostMessageService_Parcel() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 17;
        IEngagementSignalsCallbackStub = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        SafeObserver<StockTradingSimpleTradeUIModel> safeObserver = (SafeObserver) this.IEngagementSignalsCallback_Parcel.getValue();
        int i3 = IEngagementSignalsCallbackStubProxy + 99;
        IEngagementSignalsCallbackStub = i3 % 128;
        if (i3 % 2 != 0) {
            return safeObserver;
        }
        throw null;
    }

    private static final SafeObserver WakelockPlusApiCompanionExternalSyntheticLambda1(final StockBaseTradeViewModel stockBaseTradeViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
        SafeObserver safeObserver = new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel$$ExternalSyntheticLambda31
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 111;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    StockBaseTradeViewModel.ColorUtilsCompanion(this.ColorUtils, (StockTradingSimpleTradeUIModel) obj);
                    throw null;
                }
                Unit unitColorUtilsCompanion = StockBaseTradeViewModel.ColorUtilsCompanion(this.ColorUtils, (StockTradingSimpleTradeUIModel) obj);
                int i4 = IsEnabledMessage + 25;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IEngagementSignalsCallbackStubProxy + 71;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        return safeObserver;
    }

    private static final Unit FlutterError(StockBaseTradeViewModel stockBaseTradeViewModel, StockTradingSimpleTradeUIModel stockTradingSimpleTradeUIModel) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 33;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockBaseTradeViewModel, "");
        Intrinsics.checkNotNullParameter(stockTradingSimpleTradeUIModel, "");
        stockBaseTradeViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1.setValue(Double.valueOf(stockTradingSimpleTradeUIModel.getQuantity()));
        Unit unit = Unit.INSTANCE;
        int i4 = IEngagementSignalsCallbackStub + 67;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    public final List<BottomSheetOption> ToggleMessage(String p0) {
        String strName;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        List<BottomSheetOption> listIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(p0);
        if (!ITrustedWebActivityServiceDefault()) {
            int i2 = IEngagementSignalsCallbackStubProxy + 41;
            IEngagementSignalsCallbackStub = i2 % 128;
            if (i2 % 2 == 0) {
                listIsEnabledMessage.iterator();
                throw null;
            }
            Iterator<T> it = listIsEnabledMessage.iterator();
            while (!(!it.hasNext())) {
                BottomSheetOption bottomSheetOption = (BottomSheetOption) it.next();
                String primaryTag = bottomSheetOption.getPrimaryTag();
                StockBaseTradeTypeEnum value = this.ICustomTabsCallbackStub.getValue();
                if (value != null) {
                    strName = value.name();
                    int i3 = IEngagementSignalsCallbackStubProxy + 99;
                    IEngagementSignalsCallbackStub = i3 % 128;
                    int i4 = i3 % 2;
                } else {
                    strName = null;
                }
                bottomSheetOption.setChecked(Intrinsics.areEqual(primaryTag, strName));
            }
        }
        int i5 = IEngagementSignalsCallbackStub + 93;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return listIsEnabledMessage;
    }

    private static /* synthetic */ Object ICustomTabsCallbackDefault(Object[] objArr) {
        StockBaseTradeViewModel stockBaseTradeViewModel = (StockBaseTradeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 59;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<TermTradeState> mutableLiveData = stockBaseTradeViewModel._BOUNDARY;
        if (i3 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    private static /* synthetic */ Object CoroutineDebuggingKt(Object[] objArr) {
        StockBaseTradeViewModel stockBaseTradeViewModel = (StockBaseTradeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 13;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStubProxy = i3;
        int i4 = i2 % 2;
        MutableLiveData<StopTradeState> mutableLiveData = stockBaseTradeViewModel.ICustomTabsCallbackDefault;
        int i5 = i3 + 63;
        IEngagementSignalsCallbackStub = i5 % 128;
        if (i5 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsCallback(Object[] objArr) {
        StockBaseTradeViewModel stockBaseTradeViewModel = (StockBaseTradeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 91;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Quote> mutableLiveData = stockBaseTradeViewModel.IEngagementSignalsCallbackDefault;
        if (i3 == 0) {
            int i4 = 83 / 0;
        }
        return mutableLiveData;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        StockBaseTradeViewModel stockBaseTradeViewModel = (StockBaseTradeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy;
        int i3 = i2 + 49;
        IEngagementSignalsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        String str = stockBaseTradeViewModel.ToggleMessageCompanion;
        int i5 = i2 + 79;
        IEngagementSignalsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 3;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        IEngagementSignalsCallback(function1, obj);
        if (i3 != 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = IEngagementSignalsCallbackStub + 113;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 73;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallbackDefault(function1, obj);
        int i4 = IEngagementSignalsCallbackStub + 71;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 93;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        ICustomTabsServiceDefault(function1, obj);
        if (i3 != 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = IEngagementSignalsCallbackStub + 83;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 4 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        StockBaseTradeViewModel stockBaseTradeViewModel = (StockBaseTradeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy;
        int i3 = i2 + 31;
        IEngagementSignalsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        boolean z = stockBaseTradeViewModel.ICustomTabsServiceStubProxy;
        int i5 = i2 + 35;
        IEngagementSignalsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return Boolean.valueOf(z);
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockBaseTradeViewModel stockBaseTradeViewModel = (StockBaseTradeViewModel) objArr[0];
        StockTrade stockTrade = (StockTrade) objArr[1];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 109;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockBaseTradeViewModel, stockTrade);
        int i4 = IEngagementSignalsCallbackStub + 59;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            return unitFlutterError;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockBaseTradeViewModel stockBaseTradeViewModel = (StockBaseTradeViewModel) objArr[0];
        StockTrade stockTrade = (StockTrade) objArr[1];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 119;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(stockBaseTradeViewModel, stockTrade);
        int i4 = IEngagementSignalsCallbackStub + 117;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private boolean INotificationSideChannelDefault() {
        return ((Boolean) FlutterError(zzqq.ColorUtilsCompanion(), -12834432, 12834438, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this}, zzqq.ColorUtilsCompanion())).booleanValue();
    }

    public final void IsEnabledMessageCompanion(boolean z) {
        FlutterError(zzqq.ColorUtilsCompanion(), -1376204427, 1376204431, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this, Boolean.valueOf(z)}, zzqq.ColorUtilsCompanion());
    }

    public final void ColorUtils(StockBaseTradeTypeEnum p0) {
        FlutterError(zzqq.ColorUtilsCompanion(), -1266258322, 1266258325, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this, p0}, zzqq.ColorUtilsCompanion());
    }

    public final void IEngagementSignalsCallbackDefault() {
        FlutterError(zzqq.ColorUtilsCompanion(), 135668182, -135668161, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this}, zzqq.ColorUtilsCompanion());
    }

    public final void ICustomTabsServiceDefault() {
        FlutterError(zzqq.ColorUtilsCompanion(), 808540721, -808540711, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this}, zzqq.ColorUtilsCompanion());
    }

    private void ITrustedWebActivityCallbackStub() {
        FlutterError(zzqq.ColorUtilsCompanion(), -559866651, 559866665, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this}, zzqq.ColorUtilsCompanion());
    }

    private boolean ITrustedWebActivityCallbackStubProxy() {
        return ((Boolean) FlutterError(zzqq.ColorUtilsCompanion(), 1679141736, -1679141727, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this}, zzqq.ColorUtilsCompanion())).booleanValue();
    }

    public final boolean ICustomTabsService() {
        return ((Boolean) FlutterError(zzqq.ColorUtilsCompanion(), -465568497, 465568510, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this}, zzqq.ColorUtilsCompanion())).booleanValue();
    }

    public final MutableLiveData<Double> _BOUNDARY() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 17;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        throw null;
    }

    public final MutableLiveData<TermTradeState> _CREATION() {
        return (MutableLiveData) FlutterError(zzqq.ColorUtilsCompanion(), 1277545808, -1277545784, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this}, zzqq.ColorUtilsCompanion());
    }

    public final MutableLiveData<StopTradeState> WakelockPlusApiCodec() {
        return (MutableLiveData) FlutterError(zzqq.ColorUtilsCompanion(), 550595460, -550595437, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this}, zzqq.ColorUtilsCompanion());
    }

    public final MutableLiveData<StockTradeConnectionState> ArtificialStackFrames() {
        MutableLiveData<StockTradeConnectionState> mutableLiveData;
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 81;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStub = i3;
        if (i2 % 2 == 0) {
            mutableLiveData = this.ICustomTabsServiceStub;
            int i4 = 8 / 0;
        } else {
            mutableLiveData = this.ICustomTabsServiceStub;
        }
        int i5 = i3 + 21;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<StockTradeState> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 31;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackStub = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        MutableLiveData<StockTradeState> mutableLiveData = this.ICustomTabsServiceDefault;
        int i4 = i3 + 77;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    public final SingleLiveEvent<Unit> WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 3;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ICustomTabsCallback_Parcel;
        }
        throw null;
    }

    public final MutableLiveData<StockTradeSendOrderState> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub;
        int i3 = i2 + 93;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<StockTradeSendOrderState> mutableLiveData = this.IEngagementSignalsCallback;
        int i5 = i2 + 21;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final String ToggleMessageCompanion() {
        return (String) FlutterError(zzqq.ColorUtilsCompanion(), 251102175, -251102155, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this}, zzqq.ColorUtilsCompanion());
    }

    public final MutableLiveData<Quote> WakelockPlusApiCompanion() {
        return (MutableLiveData) FlutterError(zzqq.ColorUtilsCompanion(), -2114948753, 2114948775, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this}, zzqq.ColorUtilsCompanion());
    }

    public final MutableLiveData<StockBaseTradeTypeEnum> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub;
        int i3 = i2 + 39;
        IEngagementSignalsCallbackStubProxy = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<StockBaseTradeTypeEnum> mutableLiveData = this.ICustomTabsCallbackStub;
        int i5 = i2 + 93;
        IEngagementSignalsCallbackStubProxy = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<Double> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 95;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Double> mutableLiveData = this.CoroutineDebuggingKt;
        if (i3 == 0) {
            int i4 = 68 / 0;
        }
        return mutableLiveData;
    }

    public final List<OverviewItem> ColorUtilsCompanion() {
        return (List) FlutterError(zzqq.ColorUtilsCompanion(), 724614850, -724614825, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this}, zzqq.ColorUtilsCompanion());
    }

    private static final Unit WakelockPlusApiCodec(StockBaseTradeViewModel stockBaseTradeViewModel) {
        return (Unit) FlutterError(zzqq.ColorUtilsCompanion(), 139861976, -139861974, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeViewModel}, zzqq.ColorUtilsCompanion());
    }

    private static final void ICustomTabsService_Parcel(Function1 function1, Object obj) {
        FlutterError(zzqq.ColorUtilsCompanion(), 1597906303, -1597906296, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{function1, obj}, zzqq.ColorUtilsCompanion());
    }

    private static final void CoroutineDebuggingKt(Function1 function1, Object obj) {
        FlutterError(zzqq.ColorUtilsCompanion(), 1850926137, -1850926120, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{function1, obj}, zzqq.ColorUtilsCompanion());
    }

    private static final void _CREATION(Function1 function1, Object obj) {
        FlutterError(zzqq.ColorUtilsCompanion(), 85989192, -85989181, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{function1, obj}, zzqq.ColorUtilsCompanion());
    }

    private static final Unit WakelockPlusApi(StockBaseTradeViewModel stockBaseTradeViewModel, Throwable th) {
        return (Unit) FlutterError(zzqq.ColorUtilsCompanion(), -1011330294, 1011330306, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeViewModel, th}, zzqq.ColorUtilsCompanion());
    }

    private final void IEngagementSignalsCallbackStub() {
        FlutterError(zzqq.ColorUtilsCompanion(), 764392564, -764392556, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this}, zzqq.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(StockBaseTradeViewModel stockBaseTradeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 19;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unitArtificialStackFrames = ArtificialStackFrames(stockBaseTradeViewModel, th);
        int i4 = IEngagementSignalsCallbackStubProxy + 1;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
        return unitArtificialStackFrames;
    }

    public static /* synthetic */ void ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 123;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        _BOUNDARY(function1, obj);
        int i4 = IEngagementSignalsCallbackStub + 91;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit Messages_gKt(StockBaseTradeViewModel stockBaseTradeViewModel, Throwable th) {
        return (Unit) FlutterError(zzqq.ColorUtilsCompanion(), -416201907, 416201926, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeViewModel, th}, zzqq.ColorUtilsCompanion());
    }

    public static /* synthetic */ void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 123;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallbackDefault(function1, obj);
        int i4 = IEngagementSignalsCallbackStubProxy + 103;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 25;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsServiceStub(function1, obj);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 73;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsServiceStubProxy(function1, obj);
        int i4 = IEngagementSignalsCallbackStub + 69;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 81;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallback_Parcel(function1, obj);
        int i4 = IEngagementSignalsCallbackStubProxy + 29;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 77;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageServiceDefault(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = IEngagementSignalsCallbackStubProxy + 89;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 69;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsService(function1, obj);
        int i4 = IEngagementSignalsCallbackStubProxy + 47;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ToggleMessage(StockBaseTradeViewModel stockBaseTradeViewModel) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 45;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(stockBaseTradeViewModel);
        int i4 = IEngagementSignalsCallbackStubProxy + 25;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 81;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(zzqq.ColorUtilsCompanion(), 1597906303, -1597906296, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{function1, obj}, zzqq.ColorUtilsCompanion());
        int i4 = IEngagementSignalsCallbackStubProxy + 29;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 94 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockBaseTradeViewModel stockBaseTradeViewModel, StockExchangeConnectionStateResult stockExchangeConnectionStateResult) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 53;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockBaseTradeViewModel, stockExchangeConnectionStateResult);
        int i4 = IEngagementSignalsCallbackStub + 81;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit FlutterError(StockBaseTradeViewModel stockBaseTradeViewModel, StockTradingSettings stockTradingSettings) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 101;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stockBaseTradeViewModel, stockTradingSettings);
        int i4 = IEngagementSignalsCallbackStubProxy + 121;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 4 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit FlutterError(StockBaseTradeViewModel stockBaseTradeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 103;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(zzqq.ColorUtilsCompanion(), -1011330294, 1011330306, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeViewModel, th}, zzqq.ColorUtilsCompanion());
        int i4 = IEngagementSignalsCallbackStubProxy + 25;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockBaseTradeViewModel stockBaseTradeViewModel) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 115;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(zzqq.ColorUtilsCompanion(), 139861976, -139861974, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeViewModel}, zzqq.ColorUtilsCompanion());
        int i4 = IEngagementSignalsCallbackStub + 35;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 31;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(zzqq.ColorUtilsCompanion(), 85989192, -85989181, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{function1, obj}, zzqq.ColorUtilsCompanion());
            int i3 = 75 / 0;
        } else {
            FlutterError(zzqq.ColorUtilsCompanion(), 85989192, -85989181, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{function1, obj}, zzqq.ColorUtilsCompanion());
        }
        int i4 = IEngagementSignalsCallbackStub + 39;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockBaseTradeViewModel stockBaseTradeViewModel, StockTrade stockTrade) {
        return (Unit) FlutterError(zzqq.ColorUtilsCompanion(), 1117072382, -1117072382, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeViewModel, stockTrade}, zzqq.ColorUtilsCompanion());
    }

    public static /* synthetic */ void FlutterError() {
        int iColorUtilsCompanion = zzqq.ColorUtilsCompanion();
        FlutterError(zzqq.ColorUtilsCompanion(), -500351985, 500351986, iColorUtilsCompanion, zzqq.ColorUtilsCompanion(), new Object[0], zzqq.ColorUtilsCompanion());
    }

    public static /* synthetic */ void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 71;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallbackStub(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = IEngagementSignalsCallbackStubProxy + 9;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockBaseTradeViewModel stockBaseTradeViewModel, StockTradingSimpleTradeUIModel stockTradingSimpleTradeUIModel) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 33;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockBaseTradeViewModel, stockTradingSimpleTradeUIModel);
        int i4 = IEngagementSignalsCallbackStubProxy + 7;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockBaseTradeViewModel stockBaseTradeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 5;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(stockBaseTradeViewModel, th);
        int i4 = IEngagementSignalsCallbackStubProxy + 93;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockBaseTradeViewModel stockBaseTradeViewModel, ConnectionResult connectionResult) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 95;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockBaseTradeViewModel, connectionResult);
        int i4 = IEngagementSignalsCallbackStubProxy + 65;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(StockBaseTradeViewModel stockBaseTradeViewModel) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 63;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(stockBaseTradeViewModel);
        if (i3 != 0) {
            int i4 = 67 / 0;
        }
        return unitWakelockPlusApi;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 123;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallback_Parcel(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SafeObserver IsEnabledMessage(StockBaseTradeViewModel stockBaseTradeViewModel) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 63;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            return WakelockPlusApiCompanionExternalSyntheticLambda1(stockBaseTradeViewModel);
        }
        WakelockPlusApiCompanionExternalSyntheticLambda1(stockBaseTradeViewModel);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 43;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallbackStubProxy(function1, obj);
        int i4 = IEngagementSignalsCallbackStub + 31;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockBaseTradeViewModel stockBaseTradeViewModel, StockTrade stockTrade) {
        return (Unit) FlutterError(zzqq.ColorUtilsCompanion(), -634083307, 634083312, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{stockBaseTradeViewModel, stockTrade}, zzqq.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockBaseTradeViewModel stockBaseTradeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 123;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            return WakelockPlusApiCompanion(stockBaseTradeViewModel, th);
        }
        WakelockPlusApiCompanion(stockBaseTradeViewModel, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(StockBaseTradeViewModel stockBaseTradeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 43;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCodec = WakelockPlusApiCodec(stockBaseTradeViewModel, th);
        int i4 = IEngagementSignalsCallbackStub + 45;
        IEngagementSignalsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCodec;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 5;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(zzqq.ColorUtilsCompanion(), 1850926137, -1850926120, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{function1, obj}, zzqq.ColorUtilsCompanion());
        } else {
            FlutterError(zzqq.ColorUtilsCompanion(), 1850926137, -1850926120, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{function1, obj}, zzqq.ColorUtilsCompanion());
            int i3 = 4 / 0;
        }
    }

    public static /* synthetic */ Unit FlutterError(StockBaseTradeViewModel stockBaseTradeViewModel, String str) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 91;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils(stockBaseTradeViewModel, str);
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(stockBaseTradeViewModel, str);
        int i3 = IEngagementSignalsCallbackStubProxy + 61;
        IEngagementSignalsCallbackStub = i3 % 128;
        if (i3 % 2 != 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockBaseTradeViewModel stockBaseTradeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStub + 19;
        IEngagementSignalsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(stockBaseTradeViewModel, th);
        int i4 = IEngagementSignalsCallbackStubProxy + 15;
        IEngagementSignalsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 47 / 0;
        }
        return unitWakelockPlusApiCompanioncodec2;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int FlutterError;

        static {
            int[] iArr = new int[Side.values().length];
            try {
                iArr[Side.SELL.ordinal()] = 1;
                int i = FlutterError + 111;
                ColorUtils = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = FlutterError + 39;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public static /* synthetic */ Unit FlutterError(StockBaseTradeViewModel stockBaseTradeViewModel) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 11;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 != 0) {
            return Messages_gKt(stockBaseTradeViewModel);
        }
        Messages_gKt(stockBaseTradeViewModel);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(StockBaseTradeViewModel stockBaseTradeViewModel) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackStubProxy + 89;
        IEngagementSignalsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(stockBaseTradeViewModel);
        if (i3 == 0) {
            int i4 = 36 / 0;
        }
        int i5 = IEngagementSignalsCallbackStubProxy + 17;
        IEngagementSignalsCallbackStub = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }
}
