package br.com.xpinc.stock.trading.newturbotrade.presentation;

import android.content.res.Resources;
import androidx.view.MutableLiveData;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionStateResult;
import br.com.xpinc.stock.exchange.data.model.StockTypeChannel;
import br.com.xpinc.stock.exchange.domain.model.BookingTopPriceBuySell;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.trading.R;
import br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractor;
import br.com.xpinc.stock.trading.newturbotrade.domain.StockTradingTurboAnalytics;
import br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor;
import br.com.xpinc.stock.trading.newturbotrade.domain.model.OrderAnalytics;
import br.com.xpinc.stock.trading.newturbotrade.domain.model.StockTrade;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingConnectionState;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingSendOrderState;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingState;
import br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeDialogModel;
import br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeUiModel;
import br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings;
import br.com.xpinc.stock.trading.settings.domain.model.ValidityEnum;
import br.com.xpinc.stock.widget.input.options.model.BottomSheetOption;
import com.dynatrace.android.agent.Global;
import com.qualtrics.digital.u;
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
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u009d\u0001\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020 H\u0016¢\u0006\u0004\b$\u0010\"J\u000f\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020 H\u0002¢\u0006\u0004\b(\u0010\"J\u000f\u0010)\u001a\u00020 H\u0002¢\u0006\u0004\b)\u0010\"J\u000f\u0010*\u001a\u00020 H\u0002¢\u0006\u0004\b*\u0010\"J\u000f\u0010+\u001a\u00020 H\u0002¢\u0006\u0004\b+\u0010\"J\u000f\u0010,\u001a\u00020 H\u0002¢\u0006\u0004\b,\u0010\"J\u000f\u0010-\u001a\u00020 H\u0002¢\u0006\u0004\b-\u0010\"J\u0017\u0010.\u001a\u00020 2\u0006\u0010\u0003\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020 H\u0000¢\u0006\u0004\b0\u0010\"J\r\u00101\u001a\u00020 ¢\u0006\u0004\b1\u0010\"J\u0015\u00104\u001a\u0002032\u0006\u0010\u0003\u001a\u000202¢\u0006\u0004\b4\u00105J\u0015\u00106\u001a\u0002032\u0006\u0010\u0003\u001a\u000202¢\u0006\u0004\b6\u00105J\r\u00106\u001a\u000203¢\u0006\u0004\b6\u00107J\r\u00104\u001a\u000203¢\u0006\u0004\b4\u00107J\r\u00108\u001a\u000203¢\u0006\u0004\b8\u00107J\u0015\u0010.\u001a\u00020 2\u0006\u0010\u0003\u001a\u000202¢\u0006\u0004\b.\u00109J\u0015\u0010:\u001a\u00020 2\u0006\u0010\u0003\u001a\u000202¢\u0006\u0004\b:\u00109J\r\u0010;\u001a\u00020 ¢\u0006\u0004\b;\u0010\"J\r\u0010<\u001a\u00020 ¢\u0006\u0004\b<\u0010\"J\u0015\u0010:\u001a\u00020 2\u0006\u0010\u0003\u001a\u00020\u0005¢\u0006\u0004\b:\u0010=J\u0015\u0010>\u001a\u00020 2\u0006\u0010\u0003\u001a\u00020\u0005¢\u0006\u0004\b>\u0010=J\r\u0010?\u001a\u00020\u0005¢\u0006\u0004\b?\u0010@J\u0015\u0010.\u001a\u00020 2\u0006\u0010\u0003\u001a\u00020\u0005¢\u0006\u0004\b.\u0010=J\u0015\u00106\u001a\u00020 2\u0006\u0010\u0003\u001a\u00020\u0005¢\u0006\u0004\b6\u0010=J\u0015\u00104\u001a\u00020 2\u0006\u0010\u0003\u001a\u00020\u0005¢\u0006\u0004\b4\u0010=J\u0015\u0010<\u001a\u00020 2\u0006\u0010\u0003\u001a\u00020\u0005¢\u0006\u0004\b<\u0010=J/\u00104\u001a\u00020 2\u0006\u0010\u0003\u001a\u0002022\u0006\u0010\u0004\u001a\u0002022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0000¢\u0006\u0004\b4\u0010AJ\u001d\u00104\u001a\u00020 2\u0006\u0010\u0003\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b4\u0010BJ\r\u0010C\u001a\u000202¢\u0006\u0004\bC\u0010DJ\u0017\u00104\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010E¢\u0006\u0004\b4\u0010FJ\u0013\u0010I\u001a\b\u0012\u0004\u0012\u00020H0G¢\u0006\u0004\bI\u0010JJ\u001b\u0010.\u001a\b\u0012\u0004\u0012\u00020H0K2\u0006\u0010\u0003\u001a\u00020\u000b¢\u0006\u0004\b.\u0010LJ\r\u0010M\u001a\u00020 ¢\u0006\u0004\bM\u0010\"J\u001d\u0010:\u001a\u00020 2\u0006\u0010\u0003\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020N¢\u0006\u0004\b:\u0010OJ\r\u0010P\u001a\u00020N¢\u0006\u0004\bP\u0010QJ\r\u0010R\u001a\u00020N¢\u0006\u0004\bR\u0010QJ\r\u0010S\u001a\u00020N¢\u0006\u0004\bS\u0010QR\u0014\u0010.\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010<\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010UR\u0017\u00106\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\b>\u0010@R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bZ\u0010YR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b<\u0010YR\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u0010YR\u0014\u0010?\u001a\u00020\u000e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b>\u0010\\R\u0014\u0010>\u001a\u00020\u00108\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b&\u0010]R\u0014\u0010_\u001a\u00020\u00128\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b1\u0010^R\u0014\u0010T\u001a\u00020\u00148\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b;\u0010`R\u0014\u0010b\u001a\u00020\u00168\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b?\u0010aR\u0014\u0010Z\u001a\u00020\u00188\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b6\u0010cR\u0014\u0010e\u001a\u00020\u001a8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b:\u0010dR\u0014\u0010I\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bS\u0010fR\"\u0010;\u001a\b\u0012\u0004\u0012\u00020h0g8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\bb\u0010i\u001a\u0004\b[\u0010jR\"\u0010S\u001a\b\u0012\u0004\u0012\u00020k0g8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b*\u0010i\u001a\u0004\bT\u0010jR\"\u0010V\u001a\b\u0012\u0004\u0012\u00020l0g8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\bM\u0010i\u001a\u0004\be\u0010jR\"\u0010R\u001a\b\u0012\u0004\u0012\u00020\b0g8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\bR\u0010i\u001a\u0004\b_\u0010jR \u0010X\u001a\b\u0012\u0004\u0012\u00020m0g8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010i\u001a\u0004\b:\u0010jR\u001c\u0010,\u001a\u00020n8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\be\u0010o\"\u0004\b6\u0010pR\u0016\u0010*\u001a\u00020N8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b4\u0010qR \u0010M\u001a\b\u0012\u0004\u0012\u00020N0g8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010i\u001a\u0004\bZ\u0010jR\u001c\u0010P\u001a\u00020N8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\bP\u0010q\u001a\u0004\bb\u0010QR\"\u00101\u001a\u00020N8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010q\u001a\u0004\bV\u0010Q\"\u0004\bX\u0010\"R\u0018\u0010+\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b,\u0010sR\u0016\u0010)\u001a\u00020t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b_\u0010uR\u0016\u0010(\u001a\u00020t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b[\u0010u"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "", "p2", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "p3", "p4", "", "p5", "p6", "Lbr/com/xpinc/stock/trading/custody/domain/StockTradingCustodyInteractor;", "p7", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeUiModel;", "p8", "Landroid/content/res/Resources;", "p9", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p10", "Lbr/com/xpinc/stock/trading/newturbotrade/domain/StockTurboTradingInteractor;", "p11", "Lbr/com/xpinc/stock/trading/newturbotrade/domain/StockTradingTurboAnalytics;", "p12", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p13", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p14", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Ljava/lang/String;Lio/reactivex/subjects/BehaviorSubject;Lio/reactivex/subjects/BehaviorSubject;Lio/reactivex/subjects/BehaviorSubject;Lio/reactivex/subjects/BehaviorSubject;Lbr/com/xpinc/stock/trading/custody/domain/StockTradingCustodyInteractor;Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeUiModel;Landroid/content/res/Resources;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/stock/trading/newturbotrade/domain/StockTurboTradingInteractor;Lbr/com/xpinc/stock/trading/newturbotrade/domain/StockTradingTurboAnalytics;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)V", "", "onCreate", "()V", "onResume", "onStop", "Lio/reactivex/Completable;", "ICustomTabsServiceStubProxy", "()Lio/reactivex/Completable;", "IEngagementSignalsCallbackDefault", "ICustomTabsService_Parcel", "ICustomTabsCallbackStubProxy", "IEngagementSignalsCallback", "ICustomTabsServiceDefault", "IEngagementSignalsCallbackStub", "FlutterError", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;)V", "IEngagementSignalsCallback_Parcel", "ICustomTabsService", "", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeDialogModel;", "IsEnabledMessage", "(D)Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeDialogModel;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeDialogModel;", "ToggleMessage", "(D)V", "ColorUtilsCompanion", "_BOUNDARY", "ColorUtils", "(Ljava/lang/String;)V", "ToggleMessageCompanion", "WakelockPlusApi", "()Ljava/lang/String;", "(DDLjava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;)V", "IEngagementSignalsCallbackStubProxy", "()D", "Lbr/com/xpinc/stock/trading/settings/domain/model/ValidityEnum;", "(Lbr/com/xpinc/stock/trading/settings/domain/model/ValidityEnum;)Ljava/lang/String;", "", "Lbr/com/xpinc/stock/widget/input/options/model/BottomSheetOption;", "WakelockPlusApiCompanioncodec2", "()Ljava/util/List;", "", "(I)Ljava/util/List;", "ICustomTabsCallbackStub", "", "(Ljava/lang/String;Z)V", "ICustomTabsCallback_Parcel", "()Z", "ICustomTabsCallback", "CoroutineDebuggingKt", "WakelockPlusApiCodec", "Lio/reactivex/Scheduler;", "_CREATION", "Ljava/lang/String;", "ICustomTabsCallbackDefault", "Lio/reactivex/subjects/BehaviorSubject;", "ArtificialStackFrames", "WakelockPlusApiCompanion", "Lbr/com/xpinc/stock/trading/custody/domain/StockTradingCustodyInteractor;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeUiModel;", "Landroid/content/res/Resources;", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lbr/com/xpinc/stock/trading/newturbotrade/domain/StockTurboTradingInteractor;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xpinc/stock/trading/newturbotrade/domain/StockTradingTurboAnalytics;", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingSendOrderState;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingState;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingConnectionState;", "Lbr/com/xpinc/stock/exchange/domain/model/BookingTopPriceBuySell;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradeItemOptions;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradeItemOptions;", "(Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradeItemOptions;)V", "Z", "Lbr/com/xpinc/stock/trading/settings/domain/model/StockTradingSettings;", "Lbr/com/xpinc/stock/trading/settings/domain/model/StockTradingSettings;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTurboTradingViewModel extends BaseViewModel {
    private static int ICustomTabsServiceStub = 0;
    private static int ICustomTabsService_Parcel = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final BehaviorSubject<Quote> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final BehaviorSubject<Integer> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final XpIncBrandsRepository WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final RemoteConfigRepository WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<BookingTopPriceBuySell> ICustomTabsCallbackDefault;
    private MutableLiveData<Quote> ICustomTabsCallback;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final BehaviorSubject<Quote> IsEnabledMessage;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private MutableLiveData<StockTurboTradingConnectionState> _CREATION;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private MutableLiveData<StockTurboTradingState> CoroutineDebuggingKt;
    private boolean ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private final Resources Messages_gKt;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private StockTradingSettings IEngagementSignalsCallback;

    /* JADX INFO: renamed from: ICustomTabsServiceStubProxy, reason: from kotlin metadata */
    private final StockTurboTradeUiModel ToggleMessageCompanion;

    /* JADX INFO: renamed from: IEngagementSignalsCallback, reason: from kotlin metadata */
    private boolean ICustomTabsService;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackDefault, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public boolean ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final StockTradingTurboAnalytics ArtificialStackFrames;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private CompositeDisposable ICustomTabsService_Parcel;
    private final BehaviorSubject<Integer> ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final StockTradingCustodyInteractor WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final StockTurboTradingInteractor WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private CompositeDisposable IEngagementSignalsCallbackDefault;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private MutableLiveData<StockTurboTradingSendOrderState> _BOUNDARY;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private StockTurboTradeItemOptions ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final IReporter WakelockPlusApiCodec;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = ~i4;
        int i11 = i9 | (~(i10 | i));
        int i12 = (~(i | i7)) | (~(i8 | i10));
        int i13 = ~(i5 | i4);
        int i14 = i12 | i13;
        int i15 = i13 | i11;
        int i16 = i5 + i4 + i2 + ((-1585779005) * i3) + (640148872 * i6);
        int i17 = i16 * i16;
        int i18 = (i5 * 308833806) + 153878528 + (308833806 * i4) + ((-448846874) * i11) + ((-224423437) * i14) + (224423437 * i15) + (84410368 * i2) + (1159200768 * i3) + ((-734003200) * i6) + (2089549824 * i17);
        int i19 = (i5 * (-1291220770)) + 263398195 + (i4 * (-1291220770)) + (i11 * (-1802)) + (i14 * (-901)) + (i15 * 901) + (i2 * (-1291221671)) + (i3 * (-1079815989)) + (i6 * 669414472) + (i17 * 145489920);
        switch (i18 + (i19 * i19 * (-1699479552))) {
            case 1:
                return ColorUtilsCompanion(objArr);
            case 2:
                StockTurboTradingViewModel stockTurboTradingViewModel = (StockTurboTradingViewModel) objArr[0];
                Throwable th = (Throwable) objArr[1];
                int i20 = 2 % 2;
                int i21 = ICustomTabsService_Parcel + 87;
                ICustomTabsServiceStub = i21 % 128;
                int i22 = i21 % 2;
                Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
                stockTurboTradingViewModel.CoroutineDebuggingKt.setValue(StockTurboTradingState.Error.INSTANCE);
                IReporter iReporter = stockTurboTradingViewModel.WakelockPlusApiCodec;
                Intrinsics.checkNotNull(th);
                iReporter.FlutterError(th);
                Unit unit = Unit.INSTANCE;
                int i23 = ICustomTabsServiceStub + 95;
                ICustomTabsService_Parcel = i23 % 128;
                int i24 = i23 % 2;
                return unit;
            case 3:
                return IsEnabledMessage(objArr);
            case 4:
                Function1 function1 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i25 = 2 % 2;
                int i26 = ICustomTabsService_Parcel + 89;
                ICustomTabsServiceStub = i26 % 128;
                int i27 = i26 % 2;
                IPostMessageServiceDefault(function1, obj);
                int i28 = ICustomTabsServiceStub + 111;
                ICustomTabsService_Parcel = i28 % 128;
                int i29 = i28 % 2;
                return null;
            case 5:
                return IsEnabledMessageCompanion(objArr);
            case 6:
                return FlutterError(objArr);
            case 7:
                return Messages_gKt(objArr);
            case 8:
                return ToggleMessageCompanion(objArr);
            case 9:
                return WakelockPlusApi(objArr);
            case 10:
                Function1 function12 = (Function1) objArr[0];
                Object obj2 = objArr[1];
                int i30 = 2 % 2;
                int i31 = ICustomTabsService_Parcel + 13;
                ICustomTabsServiceStub = i31 % 128;
                int i32 = i31 % 2;
                Intrinsics.checkNotNullParameter(function12, "");
                function12.invoke(obj2);
                int i33 = ICustomTabsServiceStub + 87;
                ICustomTabsService_Parcel = i33 % 128;
                int i34 = i33 % 2;
                return null;
            case 11:
                Function1 function13 = (Function1) objArr[0];
                Object obj3 = objArr[1];
                int i35 = 2 % 2;
                int i36 = ICustomTabsServiceStub + 111;
                ICustomTabsService_Parcel = i36 % 128;
                int i37 = i36 % 2;
                Intrinsics.checkNotNullParameter(function13, "");
                function13.invoke(obj3);
                int i38 = ICustomTabsService_Parcel + 115;
                ICustomTabsServiceStub = i38 % 128;
                int i39 = i38 % 2;
                return null;
            case 12:
                return ToggleMessage(objArr);
            case 13:
                return WakelockPlusApiCompanion(objArr);
            case 14:
                return ArtificialStackFrames(objArr);
            case 15:
                StockTurboTradingViewModel stockTurboTradingViewModel2 = (StockTurboTradingViewModel) objArr[0];
                int i40 = 2 % 2;
                int i41 = ICustomTabsServiceStub + 33;
                ICustomTabsService_Parcel = i41 % 128;
                int i42 = i41 % 2;
                Unit unitICustomTabsCallbackDefault = ICustomTabsCallbackDefault(stockTurboTradingViewModel2);
                int i43 = ICustomTabsServiceStub + 35;
                ICustomTabsService_Parcel = i43 % 128;
                int i44 = i43 % 2;
                return unitICustomTabsCallbackDefault;
            case 16:
                return WakelockPlusApiCodec(objArr);
            case 17:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 18:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 19:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 20:
                return CoroutineDebuggingKt(objArr);
            case 21:
                return _BOUNDARY(objArr);
            case 22:
                StockTurboTradingViewModel stockTurboTradingViewModel3 = (StockTurboTradingViewModel) objArr[0];
                double dDoubleValue = ((Number) objArr[1]).doubleValue();
                String str = (String) objArr[2];
                int i45 = 2 % 2;
                Intrinsics.checkNotNullParameter(stockTurboTradingViewModel3, "");
                MutableLiveData<StockTurboTradingSendOrderState> mutableLiveData = stockTurboTradingViewModel3._BOUNDARY;
                String string = stockTurboTradingViewModel3.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplApi23);
                Intrinsics.checkNotNullExpressionValue(string, "");
                String string2 = stockTurboTradingViewModel3.Messages_gKt.getString(R.string.MediaBrowserCompatItemCallbackItemCallbackApi23);
                Intrinsics.checkNotNullExpressionValue(string2, "");
                String str2 = String.format(string2, Arrays.copyOf(new Object[]{stockTurboTradingViewModel3.IsEnabledMessageCompanion}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "");
                String string3 = stockTurboTradingViewModel3.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplApi216);
                Intrinsics.checkNotNullExpressionValue(string3, "");
                mutableLiveData.setValue(new StockTurboTradingSendOrderState.Success(string, str2, string3));
                double dIEngagementSignalsCallbackStubProxy = stockTurboTradingViewModel3.IEngagementSignalsCallbackStubProxy();
                String string4 = stockTurboTradingViewModel3.Messages_gKt.getString(R.string.FlutterError);
                Intrinsics.checkNotNullExpressionValue(string4, "");
                Intrinsics.checkNotNull(str);
                stockTurboTradingViewModel3.IsEnabledMessage(dDoubleValue, dIEngagementSignalsCallbackStubProxy, string4, str);
                Unit unit2 = Unit.INSTANCE;
                int i46 = ICustomTabsServiceStub + 55;
                ICustomTabsService_Parcel = i46 % 128;
                int i47 = i46 % 2;
                return unit2;
            case 23:
                return ICustomTabsCallback(objArr);
            case 24:
                return ICustomTabsCallbackDefault(objArr);
            case 25:
                return _CREATION(objArr);
            case 26:
                return ICustomTabsCallbackStub(objArr);
            case 27:
                return ICustomTabsCallback_Parcel(objArr);
            case 28:
                return ICustomTabsService(objArr);
            case 29:
                return ICustomTabsCallbackStubProxy(objArr);
            default:
                return ColorUtils(objArr);
        }
    }

    @Inject
    public StockTurboTradingViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, String str, BehaviorSubject<Quote> behaviorSubject, BehaviorSubject<Quote> behaviorSubject2, BehaviorSubject<Integer> behaviorSubject3, BehaviorSubject<Integer> behaviorSubject4, StockTradingCustodyInteractor stockTradingCustodyInteractor, StockTurboTradeUiModel stockTurboTradeUiModel, Resources resources, IReporter iReporter, StockTurboTradingInteractor stockTurboTradingInteractor, StockTradingTurboAnalytics stockTradingTurboAnalytics, XpIncBrandsRepository xpIncBrandsRepository, RemoteConfigRepository remoteConfigRepository) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(behaviorSubject, "");
        Intrinsics.checkNotNullParameter(behaviorSubject2, "");
        Intrinsics.checkNotNullParameter(behaviorSubject3, "");
        Intrinsics.checkNotNullParameter(behaviorSubject4, "");
        Intrinsics.checkNotNullParameter(stockTradingCustodyInteractor, "");
        Intrinsics.checkNotNullParameter(stockTurboTradeUiModel, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(stockTurboTradingInteractor, "");
        Intrinsics.checkNotNullParameter(stockTradingTurboAnalytics, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        this.FlutterError = scheduler;
        this.ColorUtils = scheduler2;
        this.IsEnabledMessageCompanion = str;
        this.IsEnabledMessage = behaviorSubject;
        this.ColorUtilsCompanion = behaviorSubject2;
        this.WakelockPlusApiCompanion = behaviorSubject3;
        this.ToggleMessage = behaviorSubject4;
        this.WakelockPlusApi = stockTradingCustodyInteractor;
        this.ToggleMessageCompanion = stockTurboTradeUiModel;
        this.Messages_gKt = resources;
        this.WakelockPlusApiCodec = iReporter;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = stockTurboTradingInteractor;
        this.ArtificialStackFrames = stockTradingTurboAnalytics;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = xpIncBrandsRepository;
        this.WakelockPlusApiCompanioncodec2 = remoteConfigRepository;
        this._BOUNDARY = new MutableLiveData<>();
        this.CoroutineDebuggingKt = new MutableLiveData<>();
        this._CREATION = new MutableLiveData<>();
        this.ICustomTabsCallback = new MutableLiveData<>();
        this.ICustomTabsCallbackDefault = new MutableLiveData<>();
        this.ICustomTabsServiceDefault = StockTurboTradeItemOptions.ColorUtils;
        this.ICustomTabsCallbackStubProxy = true;
        this.ICustomTabsCallbackStub = new MutableLiveData<>();
        this.ICustomTabsCallback_Parcel = true;
        this.ICustomTabsService = true;
        this.ICustomTabsService_Parcel = new CompositeDisposable();
        this.IEngagementSignalsCallbackDefault = new CompositeDisposable();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        super.onCreate();
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Observable<BookingTopPriceBuySell> observableObserveOn = this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils().subscribeOn(this.ColorUtils).observeOn(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda15
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 103;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTurboTradingViewModel stockTurboTradingViewModel = this.IsEnabledMessageCompanion;
                BookingTopPriceBuySell bookingTopPriceBuySell = (BookingTopPriceBuySell) obj;
                if (i4 != 0) {
                    return StockTurboTradingViewModel.FlutterError(stockTurboTradingViewModel, bookingTopPriceBuySell);
                }
                StockTurboTradingViewModel.FlutterError(stockTurboTradingViewModel, bookingTopPriceBuySell);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super BookingTopPriceBuySell> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda16
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 77;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTurboTradingViewModel.ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 31540447, -31540418, u.b.ColorUtilsCompanion());
                int i5 = ColorUtilsCompanion + 49;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda17
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 55;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StockTurboTradingViewModel.ColorUtils(new Object[]{this.IsEnabledMessageCompanion, (Throwable) obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1782242236, -1782242219, u.b.ColorUtilsCompanion());
                int i5 = ColorUtilsCompanion + 121;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 51 / 0;
                }
                return unit;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda18
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 61;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTurboTradingViewModel.ICustomTabsServiceDefault(function12, obj);
                    int i4 = 86 / 0;
                } else {
                    StockTurboTradingViewModel.ICustomTabsServiceDefault(function12, obj);
                }
                int i5 = IsEnabledMessage + 53;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        }));
        int i2 = ICustomTabsService_Parcel + 113;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IPostMessageServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 59;
        ICustomTabsServiceStub = i2 % 128;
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

    private static final Unit ColorUtils(StockTurboTradingViewModel stockTurboTradingViewModel, BookingTopPriceBuySell bookingTopPriceBuySell) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 121;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
            stockTurboTradingViewModel.ICustomTabsCallbackDefault.setValue(bookingTopPriceBuySell);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
        stockTurboTradingViewModel.ICustomTabsCallbackDefault.setValue(bookingTopPriceBuySell);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final void ITrustedWebActivityCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 69;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 1 / 0;
        }
    }

    private static final Unit _CREATION(StockTurboTradingViewModel stockTurboTradingViewModel, Throwable th) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 75;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
            IReporter iReporter = stockTurboTradingViewModel.WakelockPlusApiCodec;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            unit = Unit.INSTANCE;
            int i3 = 17 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
            IReporter iReporter2 = stockTurboTradingViewModel.WakelockPlusApiCodec;
            Intrinsics.checkNotNull(th);
            iReporter2.FlutterError(th);
            unit = Unit.INSTANCE;
        }
        int i4 = ICustomTabsServiceStub + 37;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 81;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            super.onResume();
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion();
            IEngagementSignalsCallbackDefault();
            ColorUtils(WakelockPlusApi());
            int i3 = 94 / 0;
            return;
        }
        super.onResume();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion();
        IEngagementSignalsCallbackDefault();
        ColorUtils(WakelockPlusApi());
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockTurboTradingViewModel stockTurboTradingViewModel = (StockTurboTradingViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 11;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        super.onStop();
        stockTurboTradingViewModel.ICustomTabsServiceStubProxy();
        int i4 = ICustomTabsService_Parcel + 113;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private final Completable ICustomTabsServiceStubProxy() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 39;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanionExternalSyntheticLambda0();
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanionExternalSyntheticLambda0();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IEngagementSignalsCallbackDefault() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<StockTradingSettings> singleObserveOn = this.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError().subscribeOn(this.ColorUtils).observeOn(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda46
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 75;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    StockTurboTradingViewModel.FlutterError(this.ColorUtilsCompanion);
                    throw null;
                }
                Unit unitFlutterError = StockTurboTradingViewModel.FlutterError(this.ColorUtilsCompanion);
                int i4 = IsEnabledMessageCompanion + 101;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitFlutterError;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Single<StockTradingSettings> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda47
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 87;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockTurboTradingViewModel.ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1025233743, -1025233742, u.b.ColorUtilsCompanion());
                int i5 = IsEnabledMessage + 99;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda48
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 89;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTurboTradingViewModel.IsEnabledMessage(this.IsEnabledMessageCompanion, (StockTradingSettings) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessage = StockTurboTradingViewModel.IsEnabledMessage(this.IsEnabledMessageCompanion, (StockTradingSettings) obj);
                int i4 = ColorUtilsCompanion + 75;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessage;
            }
        };
        Consumer<? super StockTradingSettings> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda49
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 77;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTurboTradingViewModel.ToggleMessageCompanion(function12, obj);
                    throw null;
                }
                StockTurboTradingViewModel.ToggleMessageCompanion(function12, obj);
                int i4 = ColorUtilsCompanion + 33;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda50
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 103;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StockTurboTradingViewModel.ColorUtils(new Object[]{this.FlutterError, (Throwable) obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -951215464, 951215492, u.b.ColorUtilsCompanion());
                int i5 = IsEnabledMessageCompanion + 85;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 12 / 0;
                }
                return unit;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 13;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockTurboTradingViewModel.WakelockPlusApiCompanion(function13, obj);
                if (i4 != 0) {
                    throw null;
                }
            }
        }));
        int i2 = ICustomTabsService_Parcel + 17;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 94 / 0;
        }
    }

    private static /* synthetic */ Object ICustomTabsCallbackDefault(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 15;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = 78 / 0;
        return null;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(StockTurboTradingViewModel stockTurboTradingViewModel) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 115;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
            stockTurboTradingViewModel.CoroutineDebuggingKt.setValue(StockTurboTradingState.Loading.INSTANCE);
            unit = Unit.INSTANCE;
            int i3 = 84 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
            stockTurboTradingViewModel.CoroutineDebuggingKt.setValue(StockTurboTradingState.Loading.INSTANCE);
            unit = Unit.INSTANCE;
        }
        int i4 = ICustomTabsService_Parcel + 51;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final void ITrustedWebActivityCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 43;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit FlutterError(StockTurboTradingViewModel stockTurboTradingViewModel, StockTradingSettings stockTradingSettings) {
        boolean zBooleanValue;
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 119;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
        Boolean unlockTurboTrade = stockTradingSettings.getUnlockTurboTrade();
        Boolean bool = Boolean.FALSE;
        stockTurboTradingViewModel.ICustomTabsService = !Intrinsics.areEqual(unlockTurboTrade, bool);
        Boolean confirmOperations = stockTradingSettings.getConfirmOperations();
        if (confirmOperations != null) {
            int i4 = ICustomTabsServiceStub + 35;
            ICustomTabsService_Parcel = i4 % 128;
            if (i4 % 2 == 0) {
                confirmOperations.booleanValue();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            zBooleanValue = confirmOperations.booleanValue();
        } else {
            zBooleanValue = stockTurboTradingViewModel.ICustomTabsCallback_Parcel;
            int i5 = ICustomTabsService_Parcel + 97;
            ICustomTabsServiceStub = i5 % 128;
            int i6 = i5 % 2;
        }
        stockTurboTradingViewModel.ICustomTabsCallback_Parcel = zBooleanValue;
        stockTurboTradingViewModel.ICustomTabsCallbackStub.setValue(Boolean.valueOf(Intrinsics.areEqual(stockTradingSettings.isTermAccepted(), bool)));
        stockTurboTradingViewModel.IEngagementSignalsCallback = stockTradingSettings;
        stockTurboTradingViewModel.ICustomTabsService_Parcel();
        stockTurboTradingViewModel.IEngagementSignalsCallback_Parcel();
        Unit unit = Unit.INSTANCE;
        int i7 = ICustomTabsServiceStub + 29;
        ICustomTabsService_Parcel = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 33 / 0;
        }
        return unit;
    }

    private static final void ITrustedWebActivityCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 59;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 96 / 0;
        }
    }

    private static final Unit ICustomTabsCallbackDefault(StockTurboTradingViewModel stockTurboTradingViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 23;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
            stockTurboTradingViewModel.CoroutineDebuggingKt.setValue(StockTurboTradingState.Error.INSTANCE);
            IReporter iReporter = stockTurboTradingViewModel.WakelockPlusApiCodec;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
        stockTurboTradingViewModel.CoroutineDebuggingKt.setValue(StockTurboTradingState.Error.INSTANCE);
        IReporter iReporter2 = stockTurboTradingViewModel.WakelockPlusApiCodec;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private final void ICustomTabsService_Parcel() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 33;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallbackStubProxy();
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessage()) {
            int i4 = ICustomTabsServiceStub + 119;
            ICustomTabsService_Parcel = i4 % 128;
            if (i4 % 2 != 0) {
                ICustomTabsServiceDefault();
                return;
            } else {
                ICustomTabsServiceDefault();
                throw null;
            }
        }
        IEngagementSignalsCallback();
    }

    private final void ICustomTabsCallbackStubProxy() {
        int i = 2 % 2;
        this.ICustomTabsService_Parcel.ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = this.ICustomTabsService_Parcel;
        Observable<StockExchangeConnectionStateResult> observableWakelockPlusApiCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion();
        final StockTurboTradingViewModel$$ExternalSyntheticLambda41 stockTurboTradingViewModel$$ExternalSyntheticLambda41 = new StockTurboTradingViewModel$$ExternalSyntheticLambda41(this);
        Consumer<? super StockExchangeConnectionStateResult> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda42
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 111;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTurboTradingViewModel.ICustomTabsService(stockTurboTradingViewModel$$ExternalSyntheticLambda41, obj);
                int i5 = ColorUtils + 85;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda43
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 97;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockTurboTradingViewModel.IsEnabledMessage(this.ColorUtils, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 121;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableWakelockPlusApiCompanion.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda45
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 99;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTurboTradingViewModel.ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1074905986, -1074905980, u.b.ColorUtilsCompanion());
                    int i4 = 61 / 0;
                } else {
                    StockTurboTradingViewModel.ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1074905986, -1074905980, u.b.ColorUtilsCompanion());
                }
                int i5 = ColorUtilsCompanion + 121;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = ICustomTabsServiceStub + 27;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 40 / 0;
        }
    }

    private static final void ICustomTabsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 111;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsServiceStub + 101;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ICustomTabsServiceStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 111;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsService_Parcel + 89;
        ICustomTabsServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(StockTurboTradingViewModel stockTurboTradingViewModel, StockExchangeConnectionStateResult stockExchangeConnectionStateResult) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 23;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
        StockExchangeConnectionState state = stockExchangeConnectionStateResult.getState();
        if (state instanceof StockExchangeConnectionState.CONNECTED) {
            stockTurboTradingViewModel._CREATION.setValue(StockTurboTradingConnectionState.Connected.INSTANCE);
            if (stockExchangeConnectionStateResult.getTypeChannel() == StockTypeChannel.QUOTE) {
                int i4 = ICustomTabsServiceStub + 45;
                ICustomTabsService_Parcel = i4 % 128;
                if (i4 % 2 == 0) {
                    stockTurboTradingViewModel.ICustomTabsService_Parcel();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                stockTurboTradingViewModel.ICustomTabsService_Parcel();
            }
        } else if (state instanceof StockExchangeConnectionState.CONNECTING) {
            stockTurboTradingViewModel._CREATION.setValue(StockTurboTradingConnectionState.Connecting.INSTANCE);
        } else {
            stockTurboTradingViewModel._CREATION.setValue(StockTurboTradingConnectionState.Disconnected.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        StockTurboTradingViewModel stockTurboTradingViewModel = (StockTurboTradingViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 89;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
        stockTurboTradingViewModel.ICustomTabsCallbackStubProxy();
        IReporter iReporter = stockTurboTradingViewModel.WakelockPlusApiCodec;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsServiceStub + 73;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private final void IEngagementSignalsCallback() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<ConnectionResult> singleObserveOn = this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion().subscribeOn(this.ColorUtils).observeOn(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda30
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 21;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) StockTurboTradingViewModel.ColorUtils(new Object[0], u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 806378148, -806378140, u.b.ColorUtilsCompanion());
                }
                throw null;
            }
        };
        Consumer<? super ConnectionResult> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda31
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 77;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    StockTurboTradingViewModel.IsEnabledMessage(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                StockTurboTradingViewModel.IsEnabledMessage(function1, obj);
                int i4 = ColorUtilsCompanion + 69;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 80 / 0;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda32
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 53;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTurboTradingViewModel.ToggleMessageCompanion(this.ColorUtils, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitToggleMessageCompanion = StockTurboTradingViewModel.ToggleMessageCompanion(this.ColorUtils, (Throwable) obj);
                int i4 = IsEnabledMessageCompanion + 95;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitToggleMessageCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda34
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 87;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTurboTradingViewModel.ToggleMessage(function12, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = ICustomTabsServiceStub + 95;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit ICustomTabsServiceStub() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 113;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsServiceStub + 83;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IEngagementSignalsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 87;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsService_Parcel + 55;
        ICustomTabsServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ICustomTabsServiceDefault() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<StockTrade> singleColorUtilsCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitWakelockPlusApiCompanion;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 55;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    unitWakelockPlusApiCompanion = StockTurboTradingViewModel.WakelockPlusApiCompanion(this.IsEnabledMessageCompanion);
                    int i4 = 36 / 0;
                } else {
                    unitWakelockPlusApiCompanion = StockTurboTradingViewModel.WakelockPlusApiCompanion(this.IsEnabledMessageCompanion);
                }
                int i5 = ColorUtils + 89;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitWakelockPlusApiCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<StockTrade> singleDoFinally = singleColorUtilsCompanion.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 51;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    StockTurboTradingViewModel.WakelockPlusApiCompanioncodec2(function1, obj);
                    int i4 = 84 / 0;
                } else {
                    StockTurboTradingViewModel.WakelockPlusApiCompanioncodec2(function1, obj);
                }
                int i5 = ColorUtils + 15;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        }).subscribeOn(this.ColorUtils).observeOn(this.FlutterError).doFinally(new Action() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda9
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 91;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockTurboTradingViewModel.ColorUtilsCompanion(this.ColorUtils);
                int i5 = IsEnabledMessage + 29;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda10
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 79;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTurboTradingViewModel stockTurboTradingViewModel = this.ColorUtils;
                StockTrade stockTrade = (StockTrade) obj;
                if (i4 != 0) {
                    return StockTurboTradingViewModel.ColorUtilsCompanion(stockTurboTradingViewModel, stockTrade);
                }
                StockTurboTradingViewModel.ColorUtilsCompanion(stockTurboTradingViewModel, stockTrade);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super StockTrade> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda12
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 13;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTurboTradingViewModel.CoroutineDebuggingKt(function12, obj);
                    throw null;
                }
                StockTurboTradingViewModel.CoroutineDebuggingKt(function12, obj);
                int i4 = IsEnabledMessage + 43;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda13
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 67;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockTurboTradingViewModel.ColorUtils(this.ColorUtils, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 97;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda14
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 119;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    StockTurboTradingViewModel.ColorUtils(new Object[]{function13, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1563942607, -1563942587, u.b.ColorUtilsCompanion());
                } else {
                    StockTurboTradingViewModel.ColorUtils(new Object[]{function13, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1563942607, -1563942587, u.b.ColorUtilsCompanion());
                    int i4 = 50 / 0;
                }
            }
        }));
        int i2 = ICustomTabsService_Parcel + 41;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 49 / 0;
        }
    }

    private static final void IEngagementSignalsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 101;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsService_Parcel + 31;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda1(StockTurboTradingViewModel stockTurboTradingViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 121;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
            stockTurboTradingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion();
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
        stockTurboTradingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion();
        Unit unit2 = Unit.INSTANCE;
        int i3 = ICustomTabsService_Parcel + 27;
        ICustomTabsServiceStub = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        throw null;
    }

    private static final void ArtificialStackFrames(StockTurboTradingViewModel stockTurboTradingViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 31;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
            stockTurboTradingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanioncodec2();
        } else {
            Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
            stockTurboTradingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanioncodec2();
            throw null;
        }
    }

    private static final void IEngagementSignalsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 5;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsService_Parcel + 87;
        ICustomTabsServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit FlutterError(StockTurboTradingViewModel stockTurboTradingViewModel, StockTrade stockTrade) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 91;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
            stockTurboTradingViewModel.FlutterError(stockTrade.getQuote());
            stockTurboTradingViewModel.ICustomTabsCallback.setValue(stockTrade.getQuote());
            stockTurboTradingViewModel.CoroutineDebuggingKt.setValue(StockTurboTradingState.Success.INSTANCE);
            stockTurboTradingViewModel.IEngagementSignalsCallback_Parcel();
            ColorUtils(new Object[]{stockTurboTradingViewModel}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1945975161, -1945975140, u.b.ColorUtilsCompanion());
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
        stockTurboTradingViewModel.FlutterError(stockTrade.getQuote());
        stockTurboTradingViewModel.ICustomTabsCallback.setValue(stockTrade.getQuote());
        stockTurboTradingViewModel.CoroutineDebuggingKt.setValue(StockTurboTradingState.Success.INSTANCE);
        stockTurboTradingViewModel.IEngagementSignalsCallback_Parcel();
        ColorUtils(new Object[]{stockTurboTradingViewModel}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1945975161, -1945975140, u.b.ColorUtilsCompanion());
        Unit unit2 = Unit.INSTANCE;
        int i3 = ICustomTabsServiceStub + 87;
        ICustomTabsService_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 45 / 0;
        }
        return unit2;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 17;
        ICustomTabsServiceStub = i2 % 128;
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

    private static final Unit WakelockPlusApiCompanioncodec2(StockTurboTradingViewModel stockTurboTradingViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 101;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
        stockTurboTradingViewModel.CoroutineDebuggingKt.setValue(StockTurboTradingState.Error.INSTANCE);
        IReporter iReporter = stockTurboTradingViewModel.WakelockPlusApiCodec;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsServiceStub + 39;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object _BOUNDARY(Object[] objArr) {
        final StockTurboTradingViewModel stockTurboTradingViewModel = (StockTurboTradingViewModel) objArr[0];
        int i = 2 % 2;
        stockTurboTradingViewModel.IEngagementSignalsCallbackDefault.ColorUtilsCompanion();
        CompositeDisposable compositeDisposable = stockTurboTradingViewModel.IEngagementSignalsCallbackDefault;
        Flowable<StockTrade> flowableObserveOn = stockTurboTradingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanionExternalSyntheticLambda1().subscribeOn(stockTurboTradingViewModel.ColorUtils).observeOn(stockTurboTradingViewModel.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda26
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 111;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTurboTradingViewModel stockTurboTradingViewModel2 = this.ColorUtils;
                StockTrade stockTrade = (StockTrade) obj;
                if (i4 != 0) {
                    return StockTurboTradingViewModel.IsEnabledMessage(stockTurboTradingViewModel2, stockTrade);
                }
                Unit unitIsEnabledMessage = StockTurboTradingViewModel.IsEnabledMessage(stockTurboTradingViewModel2, stockTrade);
                int i5 = 10 / 0;
                return unitIsEnabledMessage;
            }
        };
        Consumer<? super StockTrade> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda27
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 33;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockTurboTradingViewModel.ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -133533690, 133533706, u.b.ColorUtilsCompanion());
                int i5 = ColorUtils + 87;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 70 / 0;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda28
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 119;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    StockTurboTradingViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = StockTurboTradingViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i4 = ColorUtilsCompanion + 13;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda29
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 79;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTurboTradingViewModel.ICustomTabsCallbackDefault(function12, obj);
                if (i4 != 0) {
                    throw null;
                }
            }
        }));
        int i2 = ICustomTabsService_Parcel + 77;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 26 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 21;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockTurboTradingViewModel stockTurboTradingViewModel = (StockTurboTradingViewModel) objArr[0];
        StockTrade stockTrade = (StockTrade) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 71;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
        stockTurboTradingViewModel.FlutterError(stockTrade.getQuote());
        stockTurboTradingViewModel.ICustomTabsCallback.setValue(stockTrade.getQuote());
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsService_Parcel + 47;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit _BOUNDARY(StockTurboTradingViewModel stockTurboTradingViewModel, Throwable th) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 125;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
            IReporter iReporter = stockTurboTradingViewModel.WakelockPlusApiCodec;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            unit = Unit.INSTANCE;
            int i3 = 29 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
            IReporter iReporter2 = stockTurboTradingViewModel.WakelockPlusApiCodec;
            Intrinsics.checkNotNull(th);
            iReporter2.FlutterError(th);
            unit = Unit.INSTANCE;
        }
        int i4 = ICustomTabsServiceStub + 51;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void FlutterError(Quote p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 43;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.onNext(p0);
            this.ColorUtilsCompanion.onNext(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessage.onNext(p0);
        this.ColorUtilsCompanion.onNext(p0);
        int i3 = ICustomTabsServiceStub + 123;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
    }

    private void IEngagementSignalsCallback_Parcel() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 67;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanion.onNext(20);
        this.ToggleMessage.onNext(20);
        int i4 = ICustomTabsService_Parcel + 105;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ICustomTabsService() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 75;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallbackDefault();
        if (i3 == 0) {
            int i4 = 54 / 0;
        }
        int i5 = ICustomTabsServiceStub + 11;
        ICustomTabsService_Parcel = i5 % 128;
        int i6 = i5 % 2;
    }

    public final StockTurboTradeDialogModel IsEnabledMessage(double p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 7;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ToggleMessageCompanion.getDialogBuy(String.valueOf(p0), this.IsEnabledMessageCompanion);
        }
        int i3 = 16 / 0;
        return this.ToggleMessageCompanion.getDialogBuy(String.valueOf(p0), this.IsEnabledMessageCompanion);
    }

    public final StockTurboTradeDialogModel IsEnabledMessageCompanion(double p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 107;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        StockTurboTradeDialogModel dialogSell = this.ToggleMessageCompanion.getDialogSell(String.valueOf(p0), this.IsEnabledMessageCompanion);
        int i4 = ICustomTabsService_Parcel + 41;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            return dialogSell;
        }
        throw null;
    }

    public final StockTurboTradeDialogModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 111;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ToggleMessageCompanion.getDialogReverse(this.IsEnabledMessageCompanion);
        }
        this.ToggleMessageCompanion.getDialogReverse(this.IsEnabledMessageCompanion);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTurboTradeDialogModel IsEnabledMessage() {
        StockTurboTradeDialogModel dialogReset;
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 13;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            dialogReset = this.ToggleMessageCompanion.getDialogReset(this.IsEnabledMessageCompanion);
            int i3 = 21 / 0;
        } else {
            dialogReset = this.ToggleMessageCompanion.getDialogReset(this.IsEnabledMessageCompanion);
        }
        int i4 = ICustomTabsServiceStub + 23;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 81 / 0;
        }
        return dialogReset;
    }

    public final StockTurboTradeDialogModel ToggleMessage() {
        int i = 2 % 2;
        String string = this.Messages_gKt.getString(R.string.MediaBrowserCompatCustomActionResultReceiver);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.Messages_gKt.getString(R.string.MediaBrowserCompatCustomActionCallback);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String string3 = this.Messages_gKt.getString(R.string.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        StockTurboTradeDialogModel stockTurboTradeDialogModel = new StockTurboTradeDialogModel(string, string2, null, string3, 4, null);
        int i2 = ICustomTabsService_Parcel + 115;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTurboTradeDialogModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void FlutterError(final double p0) {
        Double sellPriceDouble;
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 121;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        StockTurboTradingInteractor stockTurboTradingInteractor = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        StockTradingSettings stockTradingSettings = this.IEngagementSignalsCallback;
        BookingTopPriceBuySell value = this.ICustomTabsCallbackDefault.getValue();
        if (value != null) {
            int i4 = ICustomTabsService_Parcel + 123;
            ICustomTabsServiceStub = i4 % 128;
            if (i4 % 2 != 0) {
                value.getSellPriceDouble();
                throw null;
            }
            sellPriceDouble = value.getSellPriceDouble();
        } else {
            sellPriceDouble = null;
        }
        Single<String> singleObserveOn = stockTurboTradingInteractor.ColorUtilsCompanion(p0, stockTradingSettings, sellPriceDouble, Side.BUY).subscribeOn(this.ColorUtils).observeOn(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda35
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 61;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    return (Unit) StockTurboTradingViewModel.ColorUtils(new Object[]{this.ColorUtils}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1003861693, -1003861666, u.b.ColorUtilsCompanion());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<String> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda36
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 19;
                FlutterError = i6 % 128;
                Object obj2 = null;
                if (i6 % 2 != 0) {
                    StockTurboTradingViewModel.ICustomTabsCallbackStub(function1, obj);
                    obj2.hashCode();
                    throw null;
                }
                StockTurboTradingViewModel.ICustomTabsCallbackStub(function1, obj);
                int i7 = IsEnabledMessage + 75;
                FlutterError = i7 % 128;
                if (i7 % 2 == 0) {
                    return;
                }
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda37
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessageCompanion;
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 75;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    unitIsEnabledMessageCompanion = StockTurboTradingViewModel.IsEnabledMessageCompanion(this.IsEnabledMessage, p0, (String) obj);
                    int i7 = 36 / 0;
                } else {
                    unitIsEnabledMessageCompanion = StockTurboTradingViewModel.IsEnabledMessageCompanion(this.IsEnabledMessage, p0, (String) obj);
                }
                int i8 = ColorUtils + 75;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        Consumer<? super String> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda38
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 71;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                StockTurboTradingViewModel._CREATION(function12, obj);
                if (i7 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda39
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 27;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                Unit unitWakelockPlusApiCompanion = StockTurboTradingViewModel.WakelockPlusApiCompanion(this.IsEnabledMessage, (Throwable) obj);
                int i8 = IsEnabledMessageCompanion + 15;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                return unitWakelockPlusApiCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda40
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 51;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                StockTurboTradingViewModel.ICustomTabsCallback(function13, obj);
                int i8 = ColorUtils + 67;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 == 0) {
                    int i9 = 53 / 0;
                }
            }
        }));
    }

    private static final void ICustomTabsService_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 115;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsService_Parcel + 77;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit Messages_gKt(StockTurboTradingViewModel stockTurboTradingViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 81;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
        stockTurboTradingViewModel._BOUNDARY.setValue(StockTurboTradingSendOrderState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsService_Parcel + 73;
        ICustomTabsServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void ICustomTabsServiceStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 5;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsService_Parcel + 25;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 20 / 0;
        }
    }

    private static final void IEngagementSignalsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 125;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsServiceStub + 87;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 11 / 0;
        }
    }

    private static final Unit ArtificialStackFrames(StockTurboTradingViewModel stockTurboTradingViewModel, Throwable th) {
        int i;
        int i2;
        int i3 = 2 % 2;
        int i4 = ICustomTabsServiceStub + 61;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
            Intrinsics.checkNotNull(th);
            KotlinExtensionsKt.ColorUtils(th);
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
        Intrinsics.checkNotNull(th);
        if (KotlinExtensionsKt.ColorUtils(th)) {
            MutableLiveData<StockTurboTradingSendOrderState> mutableLiveData = stockTurboTradingViewModel._BOUNDARY;
            String string = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplApi26);
            Intrinsics.checkNotNullExpressionValue(string, "");
            String string2 = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplApi21);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            mutableLiveData.setValue(new StockTurboTradingSendOrderState.Error(string, string2));
            i = ICustomTabsService_Parcel + 79;
            i2 = i % 128;
        } else {
            MutableLiveData<StockTurboTradingSendOrderState> mutableLiveData2 = stockTurboTradingViewModel._BOUNDARY;
            String string3 = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplBase);
            Intrinsics.checkNotNullExpressionValue(string3, "");
            String string4 = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplApi21);
            Intrinsics.checkNotNullExpressionValue(string4, "");
            mutableLiveData2.setValue(new StockTurboTradingSendOrderState.Error(string3, string4));
            i = ICustomTabsService_Parcel + 101;
            i2 = i % 128;
        }
        ICustomTabsServiceStub = i2;
        int i5 = i % 2;
        return Unit.INSTANCE;
    }

    public final void ColorUtilsCompanion(final double p0) {
        Double buyPriceDouble;
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        StockTurboTradingInteractor stockTurboTradingInteractor = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        StockTradingSettings stockTradingSettings = this.IEngagementSignalsCallback;
        BookingTopPriceBuySell value = this.ICustomTabsCallbackDefault.getValue();
        if (value != null) {
            int i2 = ICustomTabsServiceStub + 57;
            ICustomTabsService_Parcel = i2 % 128;
            int i3 = i2 % 2;
            buyPriceDouble = value.getBuyPriceDouble();
        } else {
            int i4 = ICustomTabsService_Parcel + 43;
            ICustomTabsServiceStub = i4 % 128;
            int i5 = i4 % 2;
            buyPriceDouble = null;
        }
        Single<String> singleObserveOn = stockTurboTradingInteractor.ColorUtilsCompanion(p0, stockTradingSettings, buyPriceDouble, Side.SELL).subscribeOn(this.ColorUtils).observeOn(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda19
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 97;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                Unit unitIsEnabledMessage = StockTurboTradingViewModel.IsEnabledMessage(this.IsEnabledMessageCompanion);
                if (i8 == 0) {
                    int i9 = 68 / 0;
                }
                return unitIsEnabledMessage;
            }
        };
        Single<String> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda20
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 51;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                StockTurboTradingViewModel.ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1011660141, -1011660116, u.b.ColorUtilsCompanion());
                int i9 = IsEnabledMessageCompanion + 111;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda21
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 83;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                StockTurboTradingViewModel stockTurboTradingViewModel = this.FlutterError;
                if (i8 == 0) {
                    return StockTurboTradingViewModel.IsEnabledMessage(stockTurboTradingViewModel, p0, (String) obj);
                }
                StockTurboTradingViewModel.IsEnabledMessage(stockTurboTradingViewModel, p0, (String) obj);
                throw null;
            }
        };
        Consumer<? super String> consumer = new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda23
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 89;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                StockTurboTradingViewModel.ArtificialStackFrames(function12, obj);
                int i9 = ColorUtilsCompanion + 55;
                IsEnabledMessage = i9 % 128;
                if (i9 % 2 != 0) {
                    throw null;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda24
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 73;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                Unit unitToggleMessage = StockTurboTradingViewModel.ToggleMessage(this.FlutterError, (Throwable) obj);
                int i9 = IsEnabledMessageCompanion + 85;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                return unitToggleMessage;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda25
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 95;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                StockTurboTradingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1(function13, obj);
                if (i8 != 0) {
                    int i9 = 99 / 0;
                }
            }
        }));
    }

    private static final void ITrustedWebActivityCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 103;
        ICustomTabsService_Parcel = i2 % 128;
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

    private static final Unit CoroutineDebuggingKt(StockTurboTradingViewModel stockTurboTradingViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 65;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
            stockTurboTradingViewModel._BOUNDARY.setValue(StockTurboTradingSendOrderState.Loading.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
        stockTurboTradingViewModel._BOUNDARY.setValue(StockTurboTradingSendOrderState.Loading.INSTANCE);
        int i3 = 45 / 0;
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 23;
        ICustomTabsService_Parcel = i2 % 128;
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

    private static /* synthetic */ Object ICustomTabsCallbackStub(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 99;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 7 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ICustomTabsServiceStub + 101;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        StockTurboTradingViewModel stockTurboTradingViewModel = (StockTurboTradingViewModel) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        String str = (String) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
        MutableLiveData<StockTurboTradingSendOrderState> mutableLiveData = stockTurboTradingViewModel._BOUNDARY;
        String string = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplBase4);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String str2 = String.format(string, Arrays.copyOf(new Object[]{stockTurboTradingViewModel.IsEnabledMessageCompanion}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "");
        String string2 = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplApi212);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String str3 = String.format(string2, Arrays.copyOf(new Object[]{stockTurboTradingViewModel.IsEnabledMessageCompanion}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "");
        String string3 = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplApi216);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        mutableLiveData.setValue(new StockTurboTradingSendOrderState.Success(str2, str3, string3));
        double dIEngagementSignalsCallbackStubProxy = stockTurboTradingViewModel.IEngagementSignalsCallbackStubProxy();
        String string4 = stockTurboTradingViewModel.Messages_gKt.getString(R.string.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        Intrinsics.checkNotNull(str);
        stockTurboTradingViewModel.IsEnabledMessage(dDoubleValue, dIEngagementSignalsCallbackStubProxy, string4, str);
        Unit unit = Unit.INSTANCE;
        int i2 = ICustomTabsService_Parcel + 19;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final Unit ICustomTabsCallback(StockTurboTradingViewModel stockTurboTradingViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 61;
        ICustomTabsServiceStub = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
            Intrinsics.checkNotNull(th);
            KotlinExtensionsKt.ColorUtils(th);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
        Intrinsics.checkNotNull(th);
        if (KotlinExtensionsKt.ColorUtils(th)) {
            MutableLiveData<StockTurboTradingSendOrderState> mutableLiveData = stockTurboTradingViewModel._BOUNDARY;
            String string = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplApi26);
            Intrinsics.checkNotNullExpressionValue(string, "");
            String string2 = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplApi21);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            mutableLiveData.setValue(new StockTurboTradingSendOrderState.Error(string, string2));
        } else {
            MutableLiveData<StockTurboTradingSendOrderState> mutableLiveData2 = stockTurboTradingViewModel._BOUNDARY;
            String string3 = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplBase);
            Intrinsics.checkNotNullExpressionValue(string3, "");
            String string4 = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplApi21);
            Intrinsics.checkNotNullExpressionValue(string4, "");
            mutableLiveData2.setValue(new StockTurboTradingSendOrderState.Error(string3, string4));
        }
        Unit unit = Unit.INSTANCE;
        int i3 = ICustomTabsServiceStub + 67;
        ICustomTabsService_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public final void _BOUNDARY() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Completable completableObserveOn = this.WakelockPlusApiCompanionExternalSyntheticLambda0.ArtificialStackFrames().subscribeOn(this.ColorUtils).observeOn(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 41;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    obj2.hashCode();
                    throw null;
                }
                Unit unit = (Unit) StockTurboTradingViewModel.ColorUtils(new Object[]{this.ColorUtilsCompanion}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 625219837, -625219822, u.b.ColorUtilsCompanion());
                int i4 = IsEnabledMessageCompanion + 45;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return unit;
                }
                throw null;
            }
        };
        Completable completableDoOnSubscribe = completableObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda11
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 59;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTurboTradingViewModel.IsEnabledMessageCompanion(function1, obj);
                int i5 = ColorUtils + 77;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Action action = new Action() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda22
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 123;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockTurboTradingViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
                int i5 = IsEnabledMessage + 113;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda33
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 23;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTurboTradingViewModel.WakelockPlusApi(this.IsEnabledMessageCompanion, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitWakelockPlusApi = StockTurboTradingViewModel.WakelockPlusApi(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i4 = ColorUtils + 57;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitWakelockPlusApi;
            }
        };
        compositeDisposable.ColorUtilsCompanion(completableDoOnSubscribe.subscribe(action, new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda44
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 117;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockTurboTradingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0(function12, obj);
                if (i4 != 0) {
                    int i5 = 33 / 0;
                }
            }
        }));
        int i2 = ICustomTabsServiceStub + 1;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 86 / 0;
        }
    }

    private static final void ITrustedWebActivityCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 5;
        ICustomTabsServiceStub = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ICustomTabsService_Parcel + 17;
        ICustomTabsServiceStub = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit ICustomTabsCallbackDefault(StockTurboTradingViewModel stockTurboTradingViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 61;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
        stockTurboTradingViewModel._BOUNDARY.setValue(StockTurboTradingSendOrderState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsServiceStub + 99;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void _CREATION(StockTurboTradingViewModel stockTurboTradingViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
        MutableLiveData<StockTurboTradingSendOrderState> mutableLiveData = stockTurboTradingViewModel._BOUNDARY;
        String string = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplBase2);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String str = String.format(string, Arrays.copyOf(new Object[]{stockTurboTradingViewModel.IsEnabledMessageCompanion}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        String string2 = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplApi214);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{stockTurboTradingViewModel.IsEnabledMessageCompanion}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "");
        String string3 = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplApi216);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        mutableLiveData.setValue(new StockTurboTradingSendOrderState.Success(str, str2, string3));
        int i2 = ICustomTabsService_Parcel + 39;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ITrustedWebActivityService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 31;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 14 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ICustomTabsService_Parcel + 93;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 39 / 0;
        }
    }

    private static final Unit CoroutineDebuggingKt(StockTurboTradingViewModel stockTurboTradingViewModel, Throwable th) {
        int i;
        int i2;
        int i3 = 2 % 2;
        int i4 = ICustomTabsService_Parcel + 31;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
            Intrinsics.checkNotNull(th);
            KotlinExtensionsKt.ColorUtils(th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
        Intrinsics.checkNotNull(th);
        if (KotlinExtensionsKt.ColorUtils(th)) {
            MutableLiveData<StockTurboTradingSendOrderState> mutableLiveData = stockTurboTradingViewModel._BOUNDARY;
            String string = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplApi26);
            Intrinsics.checkNotNullExpressionValue(string, "");
            String string2 = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplApi21);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            mutableLiveData.setValue(new StockTurboTradingSendOrderState.Error(string, string2));
            i = ICustomTabsService_Parcel + 89;
            i2 = i % 128;
        } else {
            MutableLiveData<StockTurboTradingSendOrderState> mutableLiveData2 = stockTurboTradingViewModel._BOUNDARY;
            String string3 = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplBase);
            Intrinsics.checkNotNullExpressionValue(string3, "");
            String string4 = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplApi21);
            Intrinsics.checkNotNullExpressionValue(string4, "");
            mutableLiveData2.setValue(new StockTurboTradingSendOrderState.Error(string3, string4));
            i = ICustomTabsService_Parcel + 69;
            i2 = i % 128;
        }
        ICustomTabsServiceStub = i2;
        int i5 = i % 2;
        return Unit.INSTANCE;
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Completable completableObserveOn = this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage().subscribeOn(this.ColorUtils).observeOn(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 83;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitToggleMessage = StockTurboTradingViewModel.ToggleMessage(this.ColorUtilsCompanion);
                int i5 = ColorUtils + 35;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitToggleMessage;
                }
                throw null;
            }
        };
        Completable completableDoOnSubscribe = completableObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 57;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    StockTurboTradingViewModel.ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -120912550, 120912554, u.b.ColorUtilsCompanion());
                    int i4 = 45 / 0;
                } else {
                    StockTurboTradingViewModel.ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -120912550, 120912554, u.b.ColorUtilsCompanion());
                }
                int i5 = IsEnabledMessage + 97;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        Action action = new Action() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 125;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockTurboTradingViewModel.ToggleMessageCompanion(this.FlutterError);
                if (i4 == 0) {
                    int i5 = 54 / 0;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 95;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitMessages_gKt = StockTurboTradingViewModel.Messages_gKt(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = ColorUtils + 85;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitMessages_gKt;
            }
        };
        compositeDisposable.ColorUtilsCompanion(completableDoOnSubscribe.subscribe(action, new Consumer() { // from class: br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 107;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTurboTradingViewModel._BOUNDARY(function12, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = ICustomTabsService_Parcel + 83;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IPostMessageServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 109;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsService_Parcel + 57;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApiCodec(StockTurboTradingViewModel stockTurboTradingViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 107;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
            stockTurboTradingViewModel._BOUNDARY.setValue(StockTurboTradingSendOrderState.Loading.INSTANCE);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
        stockTurboTradingViewModel._BOUNDARY.setValue(StockTurboTradingSendOrderState.Loading.INSTANCE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ICustomTabsServiceStub + 97;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final void WakelockPlusApiCompanioncodec2(StockTurboTradingViewModel stockTurboTradingViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
        MutableLiveData<StockTurboTradingSendOrderState> mutableLiveData = stockTurboTradingViewModel._BOUNDARY;
        String string = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplBase5);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String str = String.format(string, Arrays.copyOf(new Object[]{stockTurboTradingViewModel.IsEnabledMessageCompanion}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        String string2 = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplApi213);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{stockTurboTradingViewModel.IsEnabledMessageCompanion}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "");
        String string3 = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplApi216);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        mutableLiveData.setValue(new StockTurboTradingSendOrderState.Success(str, str2, string3));
        int i2 = ICustomTabsService_Parcel + 81;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IPostMessageService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 39;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsService_Parcel + 91;
        ICustomTabsServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(StockTurboTradingViewModel stockTurboTradingViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 37;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradingViewModel, "");
        Intrinsics.checkNotNull(th);
        if (KotlinExtensionsKt.ColorUtils(th)) {
            MutableLiveData<StockTurboTradingSendOrderState> mutableLiveData = stockTurboTradingViewModel._BOUNDARY;
            String string = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplApi26);
            Intrinsics.checkNotNullExpressionValue(string, "");
            String string2 = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplApi21);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            mutableLiveData.setValue(new StockTurboTradingSendOrderState.Error(string, string2));
            int i4 = ICustomTabsServiceStub + 23;
            ICustomTabsService_Parcel = i4 % 128;
            int i5 = i4 % 2;
        } else {
            MutableLiveData<StockTurboTradingSendOrderState> mutableLiveData2 = stockTurboTradingViewModel._BOUNDARY;
            String string3 = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplBase);
            Intrinsics.checkNotNullExpressionValue(string3, "");
            String string4 = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplApi21);
            Intrinsics.checkNotNullExpressionValue(string4, "");
            mutableLiveData2.setValue(new StockTurboTradingSendOrderState.Error(string3, string4));
        }
        return Unit.INSTANCE;
    }

    public final void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 91;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            StockTradingTurboAnalytics stockTradingTurboAnalytics = this.ArtificialStackFrames;
            String str = this.IsEnabledMessageCompanion;
            String string = this.Messages_gKt.getString(R.string.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
            Intrinsics.checkNotNullExpressionValue(string, "");
            stockTradingTurboAnalytics.IsEnabledMessage(str, string, p0);
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        StockTradingTurboAnalytics stockTradingTurboAnalytics2 = this.ArtificialStackFrames;
        String str2 = this.IsEnabledMessageCompanion;
        String string2 = this.Messages_gKt.getString(R.string.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        stockTradingTurboAnalytics2.IsEnabledMessage(str2, string2, p0);
        int i3 = 16 / 0;
    }

    private void ToggleMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 49;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ArtificialStackFrames.ColorUtils(p0);
            int i3 = 59 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ArtificialStackFrames.ColorUtils(p0);
        }
        int i4 = ICustomTabsServiceStub + 87;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String WakelockPlusApi() {
        String string;
        int i = 2 % 2;
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.ICustomTabsServiceDefault.ordinal()];
        if (i2 != 1) {
            int i3 = ICustomTabsServiceStub + 39;
            ICustomTabsService_Parcel = i3 % 128;
            int i4 = i3 % 2;
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            string = this.Messages_gKt.getString(R.string.ICustomTabsService_Parcel);
        } else {
            string = this.Messages_gKt.getString(R.string.ICustomTabsCallback_Parcel);
        }
        Intrinsics.checkNotNull(string);
        int i5 = ICustomTabsService_Parcel + 75;
        ICustomTabsServiceStub = i5 % 128;
        int i6 = i5 % 2;
        return string;
    }

    public final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 5;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        StockTradingTurboAnalytics stockTradingTurboAnalytics = this.ArtificialStackFrames;
        String str = this.IsEnabledMessageCompanion;
        String string = this.Messages_gKt.getString(R.string.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
        Intrinsics.checkNotNullExpressionValue(string, "");
        stockTradingTurboAnalytics.ColorUtils(p0, str, string);
        int i4 = ICustomTabsServiceStub + 53;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 81;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ArtificialStackFrames.IsEnabledMessage(p0);
        int i4 = ICustomTabsServiceStub + 23;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 11;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            StockTradingTurboAnalytics stockTradingTurboAnalytics = this.ArtificialStackFrames;
            String str = this.IsEnabledMessageCompanion;
            String string = this.Messages_gKt.getString(R.string.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
            Intrinsics.checkNotNullExpressionValue(string, "");
            stockTradingTurboAnalytics.IsEnabledMessageCompanion(str, string, p0);
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        StockTradingTurboAnalytics stockTradingTurboAnalytics2 = this.ArtificialStackFrames;
        String str2 = this.IsEnabledMessageCompanion;
        String string2 = this.Messages_gKt.getString(R.string.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        stockTradingTurboAnalytics2.IsEnabledMessageCompanion(str2, string2, p0);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils(String p0) {
        String string;
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 19;
        ICustomTabsService_Parcel = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (!(!this.ICustomTabsService)) {
            int i3 = ICustomTabsServiceStub + 5;
            ICustomTabsService_Parcel = i3 % 128;
            int i4 = i3 % 2;
            string = this.Messages_gKt.getString(R.string.IPostMessageService);
        } else {
            string = "";
        }
        Intrinsics.checkNotNull(string);
        StockTradingTurboAnalytics stockTradingTurboAnalytics = this.ArtificialStackFrames;
        String str = this.IsEnabledMessageCompanion;
        String string2 = this.Messages_gKt.getString(R.string.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        stockTradingTurboAnalytics.IsEnabledMessage(str, string2, p0, string);
        int i5 = ICustomTabsService_Parcel + 53;
        ICustomTabsServiceStub = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private void IsEnabledMessage(double p0, double p1, String p2, String p3) {
        Double d;
        Double multiplier;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        StockTurboTradingInteractor stockTurboTradingInteractor = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Quote value = this.ICustomTabsCallback.getValue();
        Double dColorUtilsCompanion = stockTurboTradingInteractor.ColorUtilsCompanion(Double.valueOf(p0), Double.valueOf(p1), Double.valueOf((value == null || (multiplier = value.getMultiplier()) == null) ? 1.0d : multiplier.doubleValue()));
        StockTradingTurboAnalytics stockTradingTurboAnalytics = this.ArtificialStackFrames;
        String str = this.IsEnabledMessageCompanion;
        Quote value2 = this.ICustomTabsCallback.getValue();
        ValidityEnum orderValidity = null;
        String symbolName = value2 != null ? value2.getSymbolName() : null;
        String string = this.Messages_gKt.getString(R.string.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
        Intrinsics.checkNotNullExpressionValue(string, "");
        Quote value3 = this.ICustomTabsCallback.getValue();
        String netChangeString = value3 != null ? value3.getNetChangeString() : null;
        Quote value4 = this.ICustomTabsCallback.getValue();
        if (value4 != null) {
            Double value5 = value4.getValue();
            int i2 = ICustomTabsService_Parcel + 71;
            ICustomTabsServiceStub = i2 % 128;
            int i3 = i2 % 2;
            d = value5;
        } else {
            d = null;
        }
        String strWakelockPlusApi = this.WakelockPlusApi.WakelockPlusApi();
        StockTradingSettings stockTradingSettings = this.IEngagementSignalsCallback;
        if (stockTradingSettings != null) {
            int i4 = ICustomTabsService_Parcel + 49;
            ICustomTabsServiceStub = i4 % 128;
            int i5 = i4 % 2;
            orderValidity = stockTradingSettings.getOrderValidity();
        }
        stockTradingTurboAnalytics.IsEnabledMessage(new OrderAnalytics(p3, dColorUtilsCompanion, str, symbolName, p2, string, Double.valueOf(p1), Double.valueOf(p0), Global.HYPHEN, netChangeString, d, strWakelockPlusApi, (String) ColorUtils(new Object[]{this, orderValidity}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -732719929, 732719947, u.b.ColorUtilsCompanion())));
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        StockTurboTradingViewModel stockTurboTradingViewModel = (StockTurboTradingViewModel) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 65;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        StockTradingTurboAnalytics stockTradingTurboAnalytics = stockTurboTradingViewModel.ArtificialStackFrames;
        String string = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
        Intrinsics.checkNotNullExpressionValue(string, "");
        stockTradingTurboAnalytics.FlutterError(string, str, str2);
        int i4 = ICustomTabsService_Parcel + 31;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private double IEngagementSignalsCallbackStubProxy() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 71;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        StockTurboTradingInteractor stockTurboTradingInteractor = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Quote value = this.ICustomTabsCallback.getValue();
        Integer decimalPlaces = null;
        Double value2 = value != null ? value.getValue() : null;
        Quote value3 = this.ICustomTabsCallback.getValue();
        if (value3 != null) {
            decimalPlaces = value3.getDecimalPlaces();
            int i4 = ICustomTabsService_Parcel + 11;
            ICustomTabsServiceStub = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 3 % 2;
            }
        }
        return stockTurboTradingInteractor.ColorUtilsCompanion(value2, decimalPlaces);
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        int i;
        String string;
        StockTurboTradingViewModel stockTurboTradingViewModel = (StockTurboTradingViewModel) objArr[0];
        ValidityEnum validityEnum = (ValidityEnum) objArr[1];
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceStub + 11;
        int i4 = i3 % 128;
        ICustomTabsService_Parcel = i4;
        int i5 = i3 % 2;
        if (validityEnum == null) {
            int i6 = i4 + 95;
            ICustomTabsServiceStub = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
            int i7 = i4 + 63;
            ICustomTabsServiceStub = i7 % 128;
            int i8 = i7 % 2;
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$1[validityEnum.ordinal()];
        }
        if (i == 1) {
            string = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaBrowserImplBase3);
        } else if (i != 2) {
            int i9 = ICustomTabsServiceStub + 111;
            ICustomTabsService_Parcel = i9 % 128;
            if (i9 % 2 == 0) {
                throw null;
            }
            string = "not mapped";
        } else {
            string = stockTurboTradingViewModel.Messages_gKt.getString(R.string.MediaBrowserCompatMediaItem);
            int i10 = ICustomTabsService_Parcel + 119;
            ICustomTabsServiceStub = i10 % 128;
            int i11 = i10 % 2;
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    public final List<BottomSheetOption> WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        StockTurboTradingInteractor stockTurboTradingInteractor = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Quote value = this.ICustomTabsCallback.getValue();
        boolean zIsFuture = false;
        if (value != null) {
            int i2 = ICustomTabsServiceStub + 117;
            ICustomTabsService_Parcel = i2 % 128;
            if (i2 % 2 == 0) {
                boolean zIsFuture2 = value.isFuture();
                int i3 = 40 / 0;
                zIsFuture = zIsFuture2;
            } else {
                zIsFuture = value.isFuture();
            }
        } else {
            int i4 = ICustomTabsService_Parcel + 33;
            ICustomTabsServiceStub = i4 % 128;
            int i5 = i4 % 2;
        }
        return stockTurboTradingInteractor.ColorUtils(zIsFuture);
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        boolean z = false;
        StockTurboTradingViewModel stockTurboTradingViewModel = (StockTurboTradingViewModel) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        StockTurboTradingInteractor stockTurboTradingInteractor = stockTurboTradingViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (stockTurboTradingViewModel.ICustomTabsServiceDefault == StockTurboTradeItemOptions.ColorUtils) {
            int i2 = ICustomTabsServiceStub + 93;
            ICustomTabsService_Parcel = i2 % 128;
            int i3 = i2 % 2;
            z = true;
        } else {
            int i4 = ICustomTabsService_Parcel + 13;
            ICustomTabsServiceStub = i4 % 128;
            int i5 = i4 % 2;
        }
        return stockTurboTradingInteractor.IsEnabledMessage(iIntValue, z);
    }

    public final void ICustomTabsCallbackStub() {
        int i = 2 % 2;
        this.CoroutineDebuggingKt.setValue(new StockTurboTradingState.ShowWarningInfos(this.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCodec()));
        int i2 = ICustomTabsService_Parcel + 47;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public final void ColorUtilsCompanion(String p0, boolean p1) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 87;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ToggleMessageCompanion(p0);
        this.ICustomTabsCallbackStubProxy = p1;
        int i4 = ICustomTabsServiceStub + 63;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public final boolean ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 31;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion();
        }
        int i3 = 35 / 0;
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion();
    }

    public final boolean ICustomTabsCallback() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 95;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApi();
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApi();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 75;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda0.Messages_gKt();
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.Messages_gKt();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsCallbackStubProxy(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 15;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        IPostMessageServiceStubProxy(function1, obj);
        if (i3 != 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsService(Object[] objArr) {
        StockTurboTradingViewModel stockTurboTradingViewModel = (StockTurboTradingViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 33;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            return ICustomTabsCallbackDefault(stockTurboTradingViewModel, th);
        }
        ICustomTabsCallbackDefault(stockTurboTradingViewModel, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ICustomTabsCallback_Parcel(Object[] objArr) {
        StockTurboTradingViewModel stockTurboTradingViewModel = (StockTurboTradingViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 25;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(stockTurboTradingViewModel);
        int i4 = ICustomTabsService_Parcel + 33;
        ICustomTabsServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return unitMessages_gKt;
    }

    private static /* synthetic */ Object _CREATION(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 57;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallback_Parcel(function1, obj);
        if (i3 == 0) {
            return null;
        }
        int i4 = 94 / 0;
        return null;
    }

    private static /* synthetic */ Object ICustomTabsCallback(Object[] objArr) {
        StockTurboTradingViewModel stockTurboTradingViewModel = (StockTurboTradingViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub;
        int i3 = i2 + 119;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        String str = stockTurboTradingViewModel.IsEnabledMessageCompanion;
        int i5 = i2 + 81;
        ICustomTabsService_Parcel = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 78 / 0;
        }
        return str;
    }

    private static /* synthetic */ Object CoroutineDebuggingKt(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 1;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 929490424, -929490417, u.b.ColorUtilsCompanion());
            int i3 = 14 / 0;
        } else {
            ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 929490424, -929490417, u.b.ColorUtilsCompanion());
        }
        int i4 = ICustomTabsServiceStub + 9;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        StockTurboTradingViewModel stockTurboTradingViewModel = (StockTurboTradingViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 63;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return _CREATION(stockTurboTradingViewModel, th);
        }
        _CREATION(stockTurboTradingViewModel, th);
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 39;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 2002828296, -2002828284, u.b.ColorUtilsCompanion());
            int i3 = 85 / 0;
        } else {
            ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 2002828296, -2002828284, u.b.ColorUtilsCompanion());
        }
        int i4 = ICustomTabsService_Parcel + 109;
        ICustomTabsServiceStub = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 47;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsServiceStub = ICustomTabsServiceStub();
        int i4 = ICustomTabsService_Parcel + 11;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 51 / 0;
        }
        return unitICustomTabsServiceStub;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 105;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        ICustomTabsServiceStubProxy(function1, obj);
        if (i3 == 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = ICustomTabsService_Parcel + 123;
        ICustomTabsServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 41;
        ICustomTabsServiceStub = i2 % 128;
        Object[] objArr2 = new Object[2];
        if (i2 % 2 != 0) {
            objArr2[0] = function1;
            objArr2[1] = obj;
            ColorUtils(objArr2, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1311843491, -1311843467, u.b.ColorUtilsCompanion());
            int i3 = 25 / 0;
        } else {
            objArr2[0] = function1;
            objArr2[1] = obj;
            ColorUtils(objArr2, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1311843491, -1311843467, u.b.ColorUtilsCompanion());
        }
        int i4 = ICustomTabsService_Parcel + 25;
        ICustomTabsServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final void ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub;
        int i3 = i2 + 115;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        this.ICustomTabsService = false;
        int i5 = i2 + 117;
        ICustomTabsService_Parcel = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void IsEnabledMessageCompanion(StockTurboTradeItemOptions stockTurboTradeItemOptions) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 31;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTurboTradeItemOptions, "");
        this.ICustomTabsServiceDefault = stockTurboTradeItemOptions;
        int i4 = ICustomTabsServiceStub + 21;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 7 / 0;
        }
    }

    public final void IsEnabledMessage(String p0, String p1) {
        ColorUtils(new Object[]{this, p0, p1}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1749632592, -1749632573, u.b.ColorUtilsCompanion());
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onStop() {
        ColorUtils(new Object[]{this}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1458912901, -1458912898, u.b.ColorUtilsCompanion());
    }

    public final boolean _CREATION() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel;
        int i3 = i2 + 7;
        ICustomTabsServiceStub = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.ICustomTabsService;
        int i4 = i2 + 97;
        ICustomTabsServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final MutableLiveData<Boolean> ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 91;
        int i3 = i2 % 128;
        ICustomTabsServiceStub = i3;
        int i4 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.ICustomTabsCallbackStub;
        int i5 = i3 + 49;
        ICustomTabsService_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<StockTurboTradingConnectionState> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 99;
        int i3 = i2 % 128;
        ICustomTabsServiceStub = i3;
        int i4 = i2 % 2;
        MutableLiveData<StockTurboTradingConnectionState> mutableLiveData = this._CREATION;
        int i5 = i3 + 37;
        ICustomTabsService_Parcel = i5 % 128;
        if (i5 % 2 != 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<StockTurboTradingState> WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 125;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return this.CoroutineDebuggingKt;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 51;
        int i3 = i2 % 128;
        ICustomTabsServiceStub = i3;
        int i4 = i2 % 2;
        boolean z = this.ICustomTabsCallback_Parcel;
        int i5 = i3 + 49;
        ICustomTabsService_Parcel = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 88 / 0;
        }
        return z;
    }

    public final String ToggleMessageCompanion() {
        return (String) ColorUtils(new Object[]{this}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -982472467, 982472490, u.b.ColorUtilsCompanion());
    }

    public final MutableLiveData<Quote> Messages_gKt() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 29;
        int i3 = i2 % 128;
        ICustomTabsServiceStub = i3;
        int i4 = i2 % 2;
        MutableLiveData<Quote> mutableLiveData = this.ICustomTabsCallback;
        int i5 = i3 + 3;
        ICustomTabsService_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    private String IsEnabledMessage(ValidityEnum p0) {
        return (String) ColorUtils(new Object[]{this, p0}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -732719929, 732719947, u.b.ColorUtilsCompanion());
    }

    public final MutableLiveData<StockTurboTradingSendOrderState> WakelockPlusApiCompanion() {
        MutableLiveData<StockTurboTradingSendOrderState> mutableLiveData;
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 75;
        int i3 = i2 % 128;
        ICustomTabsServiceStub = i3;
        if (i2 % 2 != 0) {
            mutableLiveData = this._BOUNDARY;
            int i4 = 81 / 0;
        } else {
            mutableLiveData = this._BOUNDARY;
        }
        int i5 = i3 + 55;
        ICustomTabsService_Parcel = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 39 / 0;
        }
        return mutableLiveData;
    }

    public final List<BottomSheetOption> FlutterError(int p0) {
        return (List) ColorUtils(new Object[]{this, Integer.valueOf(p0)}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -1695955706, 1695955720, u.b.ColorUtilsCompanion());
    }

    public final MutableLiveData<BookingTopPriceBuySell> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 51;
        int i3 = i2 % 128;
        ICustomTabsService_Parcel = i3;
        int i4 = i2 % 2;
        MutableLiveData<BookingTopPriceBuySell> mutableLiveData = this.ICustomTabsCallbackDefault;
        int i5 = i3 + 17;
        ICustomTabsServiceStub = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    private static final void ITrustedWebActivityServiceStub(Function1 function1, Object obj) {
        ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1677854927, -1677854916, u.b.ColorUtilsCompanion());
    }

    private static final void INotificationSideChannelDefault(Function1 function1, Object obj) {
        ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 2002828296, -2002828284, u.b.ColorUtilsCompanion());
    }

    private static final Unit IsEnabledMessageCompanion(StockTurboTradingViewModel stockTurboTradingViewModel, StockTrade stockTrade) {
        return (Unit) ColorUtils(new Object[]{stockTurboTradingViewModel, stockTrade}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -1512805202, 1512805207, u.b.ColorUtilsCompanion());
    }

    private final void IEngagementSignalsCallbackStub() {
        ColorUtils(new Object[]{this}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1945975161, -1945975140, u.b.ColorUtilsCompanion());
    }

    private static final void ITrustedWebActivityServiceStubProxy(Function1 function1, Object obj) {
        ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -1627314618, 1627314644, u.b.ColorUtilsCompanion());
    }

    private static final void ITrustedWebActivityServiceDefault(Function1 function1, Object obj) {
        ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1795141606, -1795141606, u.b.ColorUtilsCompanion());
    }

    private static final Unit ColorUtilsCompanion(StockTurboTradingViewModel stockTurboTradingViewModel, double d, String str) {
        return (Unit) ColorUtils(new Object[]{stockTurboTradingViewModel, Double.valueOf(d), str}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -539507228, 539507241, u.b.ColorUtilsCompanion());
    }

    private static final void IPostMessageServiceStub(Function1 function1, Object obj) {
        ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1311843491, -1311843467, u.b.ColorUtilsCompanion());
    }

    private static final void IPostMessageService_Parcel(Function1 function1, Object obj) {
        ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 972083030, -972083020, u.b.ColorUtilsCompanion());
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda1(StockTurboTradingViewModel stockTurboTradingViewModel, Throwable th) {
        return (Unit) ColorUtils(new Object[]{stockTurboTradingViewModel, th}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -804017260, 804017262, u.b.ColorUtilsCompanion());
    }

    private static final void IEngagementSignalsCallbackStubProxy(Function1 function1, Object obj) {
        ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 929490424, -929490417, u.b.ColorUtilsCompanion());
    }

    private static final Unit ColorUtils(StockTurboTradingViewModel stockTurboTradingViewModel, double d, String str) {
        return (Unit) ColorUtils(new Object[]{stockTurboTradingViewModel, Double.valueOf(d), str}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -1111963502, 1111963524, u.b.ColorUtilsCompanion());
    }

    private static final Unit WakelockPlusApiCodec(StockTurboTradingViewModel stockTurboTradingViewModel, Throwable th) {
        return (Unit) ColorUtils(new Object[]{stockTurboTradingViewModel, th}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1087783920, -1087783911, u.b.ColorUtilsCompanion());
    }

    public static /* synthetic */ void ICustomTabsServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 125;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallbackStubProxy(function1, obj);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ICustomTabsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 23;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsService_Parcel(function1, obj);
        if (i3 != 0) {
            int i4 = 38 / 0;
        }
        int i5 = ICustomTabsService_Parcel + 45;
        ICustomTabsServiceStub = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ Unit FlutterError() {
        return (Unit) ColorUtils(new Object[0], u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 806378148, -806378140, u.b.ColorUtilsCompanion());
    }

    public static /* synthetic */ void ICustomTabsService(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 85;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallback_Parcel(function1, obj);
        int i4 = ICustomTabsServiceStub + 93;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit WakelockPlusApi(StockTurboTradingViewModel stockTurboTradingViewModel) {
        return (Unit) ColorUtils(new Object[]{stockTurboTradingViewModel}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1003861693, -1003861666, u.b.ColorUtilsCompanion());
    }

    public static /* synthetic */ void ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 43;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallbackDefault(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTurboTradingViewModel stockTurboTradingViewModel, StockExchangeConnectionStateResult stockExchangeConnectionStateResult) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 27;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(stockTurboTradingViewModel, stockExchangeConnectionStateResult);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockTurboTradingViewModel, stockExchangeConnectionStateResult);
        int i3 = ICustomTabsServiceStub + 65;
        ICustomTabsService_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit WakelockPlusApi(StockTurboTradingViewModel stockTurboTradingViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 53;
        ICustomTabsService_Parcel = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            CoroutineDebuggingKt(stockTurboTradingViewModel, th);
            obj.hashCode();
            throw null;
        }
        Unit unitCoroutineDebuggingKt = CoroutineDebuggingKt(stockTurboTradingViewModel, th);
        int i3 = ICustomTabsService_Parcel + 123;
        ICustomTabsServiceStub = i3 % 128;
        if (i3 % 2 == 0) {
            return unitCoroutineDebuggingKt;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void _CREATION(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 83;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsServiceStub(function1, obj);
        if (i3 == 0) {
            int i4 = 62 / 0;
        }
        int i5 = ICustomTabsServiceStub + 65;
        ICustomTabsService_Parcel = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 81 / 0;
        }
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(StockTurboTradingViewModel stockTurboTradingViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 107;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(stockTurboTradingViewModel);
        int i4 = ICustomTabsService_Parcel + 73;
        ICustomTabsServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ void _BOUNDARY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 75;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        IPostMessageService(function1, obj);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ToggleMessage(StockTurboTradingViewModel stockTurboTradingViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 101;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallback = ICustomTabsCallback(stockTurboTradingViewModel, th);
        int i4 = ICustomTabsService_Parcel + 25;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            return unitICustomTabsCallback;
        }
        throw null;
    }

    public static /* synthetic */ Unit Messages_gKt(StockTurboTradingViewModel stockTurboTradingViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 77;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(stockTurboTradingViewModel, th);
        if (i3 != 0) {
            int i4 = 96 / 0;
        }
        return unitWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ void ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 3;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1677854927, -1677854916, u.b.ColorUtilsCompanion());
        int i4 = ICustomTabsServiceStub + 29;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 3;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallback_Parcel(function1, obj);
        int i4 = ICustomTabsServiceStub + 43;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ToggleMessage(StockTurboTradingViewModel stockTurboTradingViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 71;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCodec = WakelockPlusApiCodec(stockTurboTradingViewModel);
        int i4 = ICustomTabsService_Parcel + 69;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 49 / 0;
        }
        return unitWakelockPlusApiCodec;
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(StockTurboTradingViewModel stockTurboTradingViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 17;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) ColorUtils(new Object[]{stockTurboTradingViewModel, th}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -804017260, 804017262, u.b.ColorUtilsCompanion());
        }
        throw null;
    }

    public static /* synthetic */ void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 89;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1795141606, -1795141606, u.b.ColorUtilsCompanion());
        int i4 = ICustomTabsService_Parcel + 89;
        ICustomTabsServiceStub = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTurboTradingViewModel stockTurboTradingViewModel, StockTrade stockTrade) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 27;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(stockTurboTradingViewModel, stockTrade);
            throw null;
        }
        Unit unitFlutterError = FlutterError(stockTurboTradingViewModel, stockTrade);
        int i3 = ICustomTabsService_Parcel + 19;
        ICustomTabsServiceStub = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ void ToggleMessageCompanion(StockTurboTradingViewModel stockTurboTradingViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 85;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanioncodec2(stockTurboTradingViewModel);
        int i4 = ICustomTabsServiceStub + 115;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTurboTradingViewModel stockTurboTradingViewModel, StockTradingSettings stockTradingSettings) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 87;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockTurboTradingViewModel, stockTradingSettings);
        int i4 = ICustomTabsServiceStub + 45;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 27 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 35;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallback(function1, obj);
        int i4 = ICustomTabsService_Parcel + 27;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTurboTradingViewModel stockTurboTradingViewModel, double d, String str) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 11;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Double dValueOf = Double.valueOf(d);
        Object[] objArr = new Object[3];
        if (i3 != 0) {
            objArr[0] = stockTurboTradingViewModel;
            objArr[1] = dValueOf;
            objArr[2] = str;
            unit = (Unit) ColorUtils(objArr, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -1111963502, 1111963524, u.b.ColorUtilsCompanion());
            int i4 = 94 / 0;
        } else {
            objArr[0] = stockTurboTradingViewModel;
            objArr[1] = dValueOf;
            objArr[2] = str;
            unit = (Unit) ColorUtils(objArr, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -1111963502, 1111963524, u.b.ColorUtilsCompanion());
        }
        int i5 = ICustomTabsServiceStub + 47;
        ICustomTabsService_Parcel = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 0 / 0;
        }
        return unit;
    }

    public static /* synthetic */ Unit FlutterError(StockTurboTradingViewModel stockTurboTradingViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 65;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApiCompanionExternalSyntheticLambda0(stockTurboTradingViewModel);
        }
        WakelockPlusApiCompanionExternalSyntheticLambda0(stockTurboTradingViewModel);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 9;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityService(function1, obj);
        int i4 = ICustomTabsServiceStub + 119;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 39;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -1627314618, 1627314644, u.b.ColorUtilsCompanion());
        } else {
            ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -1627314618, 1627314644, u.b.ColorUtilsCompanion());
            throw null;
        }
    }

    public static /* synthetic */ void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 13;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallbackDefault(function1, obj);
        int i4 = ICustomTabsServiceStub + 75;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(StockTurboTradingViewModel stockTurboTradingViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 121;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unitArtificialStackFrames = ArtificialStackFrames(stockTurboTradingViewModel, th);
        int i4 = ICustomTabsService_Parcel + 85;
        ICustomTabsServiceStub = i4 % 128;
        int i5 = i4 % 2;
        return unitArtificialStackFrames;
    }

    public static /* synthetic */ void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 105;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(new Object[]{function1, obj}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 972083030, -972083020, u.b.ColorUtilsCompanion());
        int i4 = ICustomTabsService_Parcel + 63;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTurboTradingViewModel stockTurboTradingViewModel, Throwable th) {
        return (Unit) ColorUtils(new Object[]{stockTurboTradingViewModel, th}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1782242236, -1782242219, u.b.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit ColorUtils(StockTurboTradingViewModel stockTurboTradingViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 115;
        ICustomTabsServiceStub = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanioncodec2(stockTurboTradingViewModel, th);
            throw null;
        }
        Unit unitWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(stockTurboTradingViewModel, th);
        int i3 = ICustomTabsService_Parcel + 97;
        ICustomTabsServiceStub = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 86 / 0;
        }
        return unitWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(StockTurboTradingViewModel stockTurboTradingViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 17;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ArtificialStackFrames(stockTurboTradingViewModel);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(StockTurboTradingViewModel stockTurboTradingViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 25;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        _CREATION(stockTurboTradingViewModel);
        int i4 = ICustomTabsService_Parcel + 63;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTurboTradingViewModel stockTurboTradingViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 67;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) ColorUtils(new Object[]{stockTurboTradingViewModel, th}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1087783920, -1087783911, u.b.ColorUtilsCompanion());
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 7;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallback(function1, obj);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit FlutterError(StockTurboTradingViewModel stockTurboTradingViewModel, BookingTopPriceBuySell bookingTopPriceBuySell) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 93;
        ICustomTabsService_Parcel = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils(stockTurboTradingViewModel, bookingTopPriceBuySell);
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(stockTurboTradingViewModel, bookingTopPriceBuySell);
        int i3 = ICustomTabsServiceStub + 123;
        ICustomTabsService_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTurboTradingViewModel stockTurboTradingViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 53;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unitCoroutineDebuggingKt = CoroutineDebuggingKt(stockTurboTradingViewModel);
        int i4 = ICustomTabsServiceStub + 103;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 19 / 0;
        }
        return unitCoroutineDebuggingKt;
    }

    public static /* synthetic */ Unit FlutterError(StockTurboTradingViewModel stockTurboTradingViewModel, Throwable th) {
        return (Unit) ColorUtils(new Object[]{stockTurboTradingViewModel, th}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -951215464, 951215492, u.b.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTurboTradingViewModel stockTurboTradingViewModel, StockTrade stockTrade) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 49;
        ICustomTabsService_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        Unit unit = (Unit) ColorUtils(new Object[]{stockTurboTradingViewModel, stockTrade}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -1512805202, 1512805207, u.b.ColorUtilsCompanion());
        int i3 = ICustomTabsServiceStub + 15;
        ICustomTabsService_Parcel = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTurboTradingViewModel stockTurboTradingViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 117;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        Unit unit_BOUNDARY = _BOUNDARY(stockTurboTradingViewModel, th);
        int i4 = ICustomTabsServiceStub + 115;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return unit_BOUNDARY;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 39;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        ITrustedWebActivityCallbackStub(function1, obj);
        int i4 = ICustomTabsService_Parcel + 11;
        ICustomTabsServiceStub = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTurboTradingViewModel stockTurboTradingViewModel, double d, String str) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStub + 77;
        ICustomTabsService_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtils(new Object[]{stockTurboTradingViewModel, Double.valueOf(d), str}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -539507228, 539507241, u.b.ColorUtilsCompanion());
        int i4 = ICustomTabsServiceStub + 125;
        ICustomTabsService_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 74 / 0;
        }
        return unit;
    }

    public static /* synthetic */ Unit ColorUtils(StockTurboTradingViewModel stockTurboTradingViewModel) {
        return (Unit) ColorUtils(new Object[]{stockTurboTradingViewModel}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 625219837, -625219822, u.b.ColorUtilsCompanion());
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[StockTurboTradeItemOptions.values().length];
            try {
                iArr[StockTurboTradeItemOptions.ColorUtils.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StockTurboTradeItemOptions.IsEnabledMessageCompanion.ordinal()] = 2;
                int i = IsEnabledMessage + 99;
                ColorUtilsCompanion = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ValidityEnum.values().length];
            try {
                iArr2[ValidityEnum.fillOrKill.ordinal()] = 1;
                int i3 = IsEnabledMessage + 99;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 2 % 2;
                }
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ValidityEnum.immediateOrCancel.ordinal()] = 2;
                int i5 = IsEnabledMessage + 77;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                int i7 = 2 % 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 23;
        ICustomTabsServiceStub = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallbackStub(function1, obj);
        int i4 = ICustomTabsServiceStub + 79;
        ICustomTabsService_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }
}
