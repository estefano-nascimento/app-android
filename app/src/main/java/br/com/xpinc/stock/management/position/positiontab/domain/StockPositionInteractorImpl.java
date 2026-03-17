package br.com.xpinc.stock.management.position.positiontab.domain;

import android.content.res.Resources;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.dynamic.data.model.OptionFilterVO;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.exchange.data.ExchangeOrderDataSource;
import br.com.xpinc.stock.exchange.data.ExchangePositionDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeSecurityListDataSource;
import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionStateResult;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.exchange.domain.model.StockCustodyResponse;
import br.com.xpinc.stock.exchange.domain.model.StockPosition;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableRepository;
import br.com.xpinc.stock.management.position.positiontab.data.StockPositionRepository;
import br.com.xpinc.stock.management.position.positiontab.data.StockPositionSSERepository;
import br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor;
import br.com.xpinc.stock.management.position.positiontab.domain.model.StockFooterPosition;
import br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;
import org.reactivestreams.Publisher;
import retrofit2.Response;
import rico.com.br.library.bull.socketsdk.extentions.DoubleExtentionKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 f2\u00020\u0001:\u0001fBa\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020%H\u0016¢\u0006\u0004\b(\u0010'J#\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+0*2\u0006\u0010\u0003\u001a\u00020)H\u0016¢\u0006\u0004\b\u001f\u0010-J+\u0010\u001f\u001a\u00020%2\u0006\u0010\u0003\u001a\u00020.2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020%0/H\u0002¢\u0006\u0004\b\u001f\u00101J)\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,02032\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020,02H\u0016¢\u0006\u0004\b4\u00105J)\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0+032\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020,02H\u0016¢\u0006\u0004\b\u001c\u00105J\u000f\u00106\u001a\u00020\u001eH\u0016¢\u0006\u0004\b6\u0010 J\u0017\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070*H\u0016¢\u0006\u0004\b8\u00109J\u001b\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+0\u001aH\u0016¢\u0006\u0004\b:\u0010\u001dJ\u000f\u0010;\u001a\u00020\u000eH\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u000eH\u0016¢\u0006\u0004\b=\u0010<J\u000f\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020>H\u0002¢\u0006\u0004\bA\u0010@J\u0017\u0010B\u001a\u0002002\u0006\u0010\u0003\u001a\u00020>H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010\u001c\u001a\u00020%2\u0006\u0010\u0003\u001a\u00020>H\u0016¢\u0006\u0004\b\u001c\u0010DJ\u000f\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u0004\u0018\u00010E¢\u0006\u0004\bH\u0010IJ\u001f\u00104\u001a\b\u0012\u0004\u0012\u00020K0+2\b\u0010\u0003\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\b4\u0010LJ\u0017\u00104\u001a\u00020J2\u0006\u0010\u0003\u001a\u00020>H\u0016¢\u0006\u0004\b4\u0010MJ\u0015\u00104\u001a\b\u0012\u0004\u0012\u00020N0+H\u0016¢\u0006\u0004\b4\u0010OJ\u0015\u0010P\u001a\b\u0012\u0004\u0012\u00020N0+H\u0016¢\u0006\u0004\bP\u0010OJ\u0015\u0010Q\u001a\b\u0012\u0004\u0012\u00020N0+H\u0016¢\u0006\u0004\bQ\u0010OJ\u001b\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0+0\u001aH\u0016¢\u0006\u0004\bB\u0010\u001dJ\u0015\u0010R\u001a\b\u0012\u0004\u0012\u0002000\u001aH\u0016¢\u0006\u0004\bR\u0010\u001dJ\u001d\u0010B\u001a\u0002002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020,0+H\u0016¢\u0006\u0004\bB\u0010SJ)\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0+0\u001a2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020>0+H\u0016¢\u0006\u0004\b\u001f\u0010UJ\u001b\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020V0+0\u001aH\u0016¢\u0006\u0004\bW\u0010\u001dJ7\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+0\u001a2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020V0+2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020T0+H\u0016¢\u0006\u0004\b\u001c\u0010XR\u0014\u0010\u001f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010YR\u0014\u0010B\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010ZR\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010[R\u0014\u0010W\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010\\R\u0014\u00104\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010]R\u0014\u0010?\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010^R\u0014\u0010Q\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010_R\u0014\u0010=\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010`R\u0014\u0010P\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010aR\u0014\u0010:\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010bR\u0014\u0010&\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010cR \u0010;\u001a\b\u0012\u0004\u0012\u00020,028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010d\u001a\u0004\be\u0010O"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionInteractorImpl;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionInteractor;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "p0", "Lbr/com/xpinc/stock/exchange/data/ExchangeOrderDataSource;", "p1", "Lbr/com/xpinc/stock/exchange/data/ExchangePositionDataSource;", "p2", "Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionRepository;", "p3", "Lbr/com/xpinc/stock/management/position/ordertable/data/StockPositionOrderTableRepository;", "p4", "Landroid/content/res/Resources;", "p5", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockFooterPosition;", "p6", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p7", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p8", "Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionSSERepository;", "p9", "Lbr/com/xpinc/stock/exchange/data/ExchangeSecurityListDataSource;", "p10", "<init>", "(Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;Lbr/com/xpinc/stock/exchange/data/ExchangeOrderDataSource;Lbr/com/xpinc/stock/exchange/data/ExchangePositionDataSource;Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionRepository;Lbr/com/xpinc/stock/management/position/ordertable/data/StockPositionOrderTableRepository;Landroid/content/res/Resources;Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockFooterPosition;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionSSERepository;Lbr/com/xpinc/stock/exchange/data/ExchangeSecurityListDataSource;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "FlutterError", "()Lio/reactivex/Single;", "Lio/reactivex/Completable;", "IsEnabledMessage", "()Lio/reactivex/Completable;", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionStateResult;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Lio/reactivex/Observable;", "", "WakelockPlusApiCompanioncodec2", "()V", "WakelockPlusApiCodec", "Lio/reactivex/Scheduler;", "Lio/reactivex/Flowable;", "", "Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;", "(Lio/reactivex/Scheduler;)Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "Lkotlin/Function1;", "", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;Lkotlin/jvm/functions/Function1;)V", "", "Lio/reactivex/Maybe;", "ColorUtilsCompanion", "(Ljava/util/List;)Lio/reactivex/Maybe;", "ICustomTabsCallback", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection;", "CoroutineDebuggingKt", "()Lio/reactivex/Flowable;", "ToggleMessage", "ArtificialStackFrames", "()Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockFooterPosition;", "WakelockPlusApi", "", "WakelockPlusApiCompanion", "()Ljava/lang/String;", "_CREATION", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Z", "(Ljava/lang/String;)V", "", "ICustomTabsCallback_Parcel", "()D", "ICustomTabsCallbackStub", "()Ljava/lang/Double;", "Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "(Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;)Ljava/util/List;", "(Ljava/lang/String;)Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;", "()Ljava/util/List;", "ToggleMessageCompanion", "Messages_gKt", "WakelockPlusApiCompanionExternalSyntheticLambda0", "(Ljava/util/List;)Z", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "(Ljava/util/List;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/StockCustodyResponse;", "ColorUtils", "(Ljava/util/List;Ljava/util/List;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "Lbr/com/xpinc/stock/exchange/data/ExchangeOrderDataSource;", "Lbr/com/xpinc/stock/exchange/data/ExchangePositionDataSource;", "Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionRepository;", "Lbr/com/xpinc/stock/management/position/ordertable/data/StockPositionOrderTableRepository;", "Landroid/content/res/Resources;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockFooterPosition;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionSSERepository;", "Lbr/com/xpinc/stock/exchange/data/ExchangeSecurityListDataSource;", "Ljava/util/List;", "ICustomTabsService", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionInteractorImpl implements StockPositionInteractor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2 = 0;
    private static int _BOUNDARY = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final StockFooterPosition Messages_gKt;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ExchangePositionDataSource FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ExchangeSecurityListDataSource WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CustomerCache WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ExchangeOrderDataSource IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ExchangeQuoteDataSource IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final StockPositionOrderTableRepository ColorUtilsCompanion;
    private final StockPositionSSERepository ToggleMessage;
    private final RemoteConfigRepository ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final List<StockPosition> ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final Resources WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final StockPositionRepository ColorUtils;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i4;
        int i9 = (~((~i6) | i8)) | i7;
        int i10 = i3 | i8;
        int i11 = (~(i6 | i7 | i8)) | (~(i4 | i3));
        int i12 = i4 + i3 + i + (2049387148 * i2) + ((-609071723) * i5);
        int i13 = i12 * i12;
        int i14 = ((1483459036 * i4) - 1284505600) + (2005429323 * i3) + (i9 * 1605645861) + (1083675574 * i10) + (1605645861 * i11) + ((-1205862400) * i) + ((-243269632) * i2) + ((-895483904) * i5) + ((-1334837248) * i13);
        int i15 = ((i4 * 335895516) - 1139737737) + (i3 * 335898315) + (i9 * 933) + (i10 * (-1866)) + (i11 * 933) + (i * 335896449) + (i2 * (-616405876)) + (i5 * 126640917) + (i13 * 2020605952);
        switch (i14 + (i15 * i15 * (-544210944))) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return FlutterError(objArr);
            case 5:
                StockPositionInteractorImpl stockPositionInteractorImpl = (StockPositionInteractorImpl) objArr[0];
                List<String> list = (List) objArr[1];
                int i16 = 2 % 2;
                Intrinsics.checkNotNullParameter(list, "");
                Single<Response<List<SecurityListResponse>>> singleColorUtilsCompanion = stockPositionInteractorImpl.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion(list);
                final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda17
                    private static int ColorUtilsCompanion = 0;
                    private static int IsEnabledMessage = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i17 = 2 % 2;
                        int i18 = ColorUtilsCompanion + 51;
                        IsEnabledMessage = i18 % 128;
                        Response response = (Response) obj;
                        if (i18 % 2 != 0) {
                            return StockPositionInteractorImpl.ColorUtilsCompanion(response);
                        }
                        StockPositionInteractorImpl.ColorUtilsCompanion(response);
                        throw null;
                    }
                };
                SingleSource map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda18
                    private static int ColorUtils = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object obj) {
                        int i17 = 2 % 2;
                        int i18 = ColorUtils + 69;
                        IsEnabledMessageCompanion = i18 % 128;
                        int i19 = i18 % 2;
                        List list2 = (List) StockPositionInteractorImpl.FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -191406074, new Object[]{function1, obj}, 191406078, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
                        int i20 = IsEnabledMessageCompanion + 53;
                        ColorUtils = i20 % 128;
                        if (i20 % 2 == 0) {
                            int i21 = 19 / 0;
                        }
                        return list2;
                    }
                });
                Intrinsics.checkNotNullExpressionValue(map, "");
                int i17 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 111;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i17 % 128;
                int i18 = i17 % 2;
                return map;
            case 6:
                return WakelockPlusApiCompanion(objArr);
            case 7:
                return ToggleMessageCompanion(objArr);
            case 8:
                Function1 function12 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i19 = 2 % 2;
                int i20 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i20 % 128;
                int i21 = i20 % 2;
                boolean zArtificialStackFrames = ArtificialStackFrames(function12, obj);
                int i22 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i22 % 128;
                int i23 = i22 % 2;
                return Boolean.valueOf(zArtificialStackFrames);
            case 9:
                return ToggleMessage(objArr);
            case 10:
                StockPositionInteractorImpl stockPositionInteractorImpl2 = (StockPositionInteractorImpl) objArr[0];
                int i24 = 2 % 2;
                int i25 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i25 % 128;
                int i26 = i25 % 2;
                List<StockPositionTypeColumnEnum> listIsEnabledMessage = stockPositionInteractorImpl2.ColorUtils.IsEnabledMessage();
                int i27 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i27 % 128;
                int i28 = i27 % 2;
                return listIsEnabledMessage;
            case 11:
                return WakelockPlusApi(objArr);
            case 12:
                return Messages_gKt(objArr);
            case 13:
                final StockPositionInteractorImpl stockPositionInteractorImpl3 = (StockPositionInteractorImpl) objArr[0];
                Pair pair = (Pair) objArr[1];
                List list2 = (List) objArr[2];
                int i29 = 2 % 2;
                int i30 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i30 % 128;
                int i31 = i30 % 2;
                Intrinsics.checkNotNullParameter(stockPositionInteractorImpl3, "");
                Intrinsics.checkNotNullParameter(pair, "");
                Intrinsics.checkNotNullParameter(list2, "");
                stockPositionInteractorImpl3.ICustomTabsService().clear();
                stockPositionInteractorImpl3.ICustomTabsService().addAll(list2);
                Iterator it = ((Iterable) pair.getSecond()).iterator();
                int i32 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 37;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i32 % 128;
                if (i32 % 2 != 0) {
                    int i33 = 2 % 5;
                }
                while (it.hasNext()) {
                    stockPositionInteractorImpl3.IsEnabledMessage((Quote) it.next(), new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda15
                        private static int ColorUtils = 0;
                        private static int IsEnabledMessage = 1;

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int i34 = 2 % 2;
                            int i35 = IsEnabledMessage + 31;
                            ColorUtils = i35 % 128;
                            int i36 = i35 % 2;
                            Unit unit_BOUNDARY = StockPositionInteractorImpl._BOUNDARY();
                            int i37 = ColorUtils + 103;
                            IsEnabledMessage = i37 % 128;
                            if (i37 % 2 == 0) {
                                int i38 = 29 / 0;
                            }
                            return unit_BOUNDARY;
                        }
                    });
                }
                return Single.fromCallable(new Callable() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda16
                    private static int FlutterError = 1;
                    private static int IsEnabledMessage;

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        int i34 = 2 % 2;
                        int i35 = IsEnabledMessage + 11;
                        FlutterError = i35 % 128;
                        int i36 = i35 % 2;
                        List listFlutterError = StockPositionInteractorImpl.FlutterError(this.IsEnabledMessageCompanion);
                        int i37 = IsEnabledMessage + 41;
                        FlutterError = i37 % 128;
                        int i38 = i37 % 2;
                        return listFlutterError;
                    }
                });
            case 14:
                return WakelockPlusApiCodec(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    @Inject
    public StockPositionInteractorImpl(ExchangeQuoteDataSource exchangeQuoteDataSource, ExchangeOrderDataSource exchangeOrderDataSource, ExchangePositionDataSource exchangePositionDataSource, StockPositionRepository stockPositionRepository, StockPositionOrderTableRepository stockPositionOrderTableRepository, Resources resources, StockFooterPosition stockFooterPosition, CustomerCache customerCache, RemoteConfigRepository remoteConfigRepository, StockPositionSSERepository stockPositionSSERepository, ExchangeSecurityListDataSource exchangeSecurityListDataSource) {
        Intrinsics.checkNotNullParameter(exchangeQuoteDataSource, "");
        Intrinsics.checkNotNullParameter(exchangeOrderDataSource, "");
        Intrinsics.checkNotNullParameter(exchangePositionDataSource, "");
        Intrinsics.checkNotNullParameter(stockPositionRepository, "");
        Intrinsics.checkNotNullParameter(stockPositionOrderTableRepository, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(stockFooterPosition, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(stockPositionSSERepository, "");
        Intrinsics.checkNotNullParameter(exchangeSecurityListDataSource, "");
        this.IsEnabledMessage = exchangeQuoteDataSource;
        this.IsEnabledMessageCompanion = exchangeOrderDataSource;
        this.FlutterError = exchangePositionDataSource;
        this.ColorUtils = stockPositionRepository;
        this.ColorUtilsCompanion = stockPositionOrderTableRepository;
        this.WakelockPlusApiCompanion = resources;
        this.Messages_gKt = stockFooterPosition;
        this.WakelockPlusApi = customerCache;
        this.ToggleMessageCompanion = remoteConfigRepository;
        this.ToggleMessage = stockPositionSSERepository;
        this.WakelockPlusApiCompanioncodec2 = exchangeSecurityListDataSource;
        this.ArtificialStackFrames = new ArrayList();
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ConnectionResult connectionResult = (ConnectionResult) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 4 / 0;
        }
        return connectionResult;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        ConnectionResult connectionResult = (ConnectionResult) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(connectionResult, "");
        ConnectionResult connectionResult2 = new ConnectionResult(connectionResult.getConnected(), connectionResult.getServerName(), null, 4, null);
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return connectionResult2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Single<ConnectionResult> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            this.ToggleMessageCompanion.IsEnabledMessage("stocks_connection_signalr");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!this.ToggleMessageCompanion.IsEnabledMessage("stocks_connection_signalr")) {
            Single<ConnectionResult> singleZip = Single.zip(this.IsEnabledMessage.Messages_gKt(), this.IsEnabledMessageCompanion.ColorUtils(), new BiFunction() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda4
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // io.reactivex.functions.BiFunction
                public final Object apply(Object obj2, Object obj3) {
                    int i3 = 2 % 2;
                    int i4 = FlutterError + 71;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    ConnectionResult connectionResult = (ConnectionResult) StockPositionInteractorImpl.FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -2065199200, new Object[]{(ConnectionResult) obj2, (ConnectionResult) obj3}, 2065199214, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
                    int i6 = FlutterError + 87;
                    IsEnabledMessage = i6 % 128;
                    if (i6 % 2 != 0) {
                        return connectionResult;
                    }
                    Object obj4 = null;
                    obj4.hashCode();
                    throw null;
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleZip, "");
            return singleZip;
        }
        Single<ConnectionResult> singleMessages_gKt = this.IsEnabledMessage.Messages_gKt();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 45;
                IsEnabledMessage = i4 % 128;
                ConnectionResult connectionResult = (ConnectionResult) obj2;
                if (i4 % 2 != 0) {
                    StockPositionInteractorImpl.IsEnabledMessage(connectionResult);
                    Object obj3 = null;
                    obj3.hashCode();
                    throw null;
                }
                ConnectionResult connectionResultIsEnabledMessage = StockPositionInteractorImpl.IsEnabledMessage(connectionResult);
                int i5 = IsEnabledMessage + 17;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return connectionResultIsEnabledMessage;
            }
        };
        Single map = singleMessages_gKt.map(new Function() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj2) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 75;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                ConnectionResult connectionResultColorUtils = StockPositionInteractorImpl.ColorUtils(function1, obj2);
                int i6 = ColorUtilsCompanion + 79;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return connectionResultColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final br.com.xpinc.stock.exchange.domain.model.ConnectionResult IsEnabledMessageCompanion(br.com.xpinc.stock.exchange.domain.model.ConnectionResult r9, br.com.xpinc.stock.exchange.domain.model.ConnectionResult r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
            boolean r1 = r9.getConnected()
            r2 = 0
            if (r1 == 0) goto L36
            int r1 = br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 41
            int r3 = r1 % 128
            br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 = r3
            int r1 = r1 % r0
            boolean r10 = r10.getConnected()
            if (r10 == 0) goto L36
            int r10 = br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r10 + 3
            int r3 = r1 % 128
            br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda0 = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L2d
            goto L2f
        L2d:
            r1 = 1
            r2 = r1
        L2f:
            int r10 = r10 + 89
            int r1 = r10 % 128
            br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda0 = r1
            goto L3e
        L36:
            int r10 = br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r10 = r10 + 21
            int r1 = r10 % 128
            br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 = r1
        L3e:
            int r10 = r10 % r0
            r4 = r2
            java.lang.String r5 = r9.getServerName()
            br.com.xpinc.stock.exchange.domain.model.ConnectionResult r9 = new br.com.xpinc.stock.exchange.domain.model.ConnectionResult
            r6 = 0
            r7 = 4
            r8 = 0
            r3 = r9
            r3.<init>(r4, r5, r6, r7, r8)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.IsEnabledMessageCompanion(br.com.xpinc.stock.exchange.domain.model.ConnectionResult, br.com.xpinc.stock.exchange.domain.model.ConnectionResult):br.com.xpinc.stock.exchange.domain.model.ConnectionResult");
    }

    private static final void ColorUtilsCompanion(StockPositionInteractorImpl stockPositionInteractorImpl, CompletableObserver completableObserver) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockPositionInteractorImpl, "");
            Intrinsics.checkNotNullParameter(completableObserver, "");
            stockPositionInteractorImpl.IsEnabledMessage.ToggleMessage();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockPositionInteractorImpl, "");
        Intrinsics.checkNotNullParameter(completableObserver, "");
        stockPositionInteractorImpl.IsEnabledMessage.ToggleMessage();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Completable IsEnabledMessage() {
        int i = 2 % 2;
        Completable completableAndThen = this.IsEnabledMessageCompanion.ColorUtilsCompanion().andThen(new CompletableSource() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.CompletableSource
            public final void subscribe(CompletableObserver completableObserver) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 7;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockPositionInteractorImpl.IsEnabledMessage(this.ColorUtilsCompanion, completableObserver);
                int i5 = IsEnabledMessageCompanion + 93;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableAndThen, "");
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 79 / 0;
        }
        return completableAndThen;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Observable<StockExchangeConnectionStateResult> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Observable<StockExchangeConnectionStateResult> observableColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return observableColorUtilsCompanion;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        StockPositionInteractorImpl stockPositionInteractorImpl = (StockPositionInteractorImpl) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            stockPositionInteractorImpl.IsEnabledMessage.IsEnabledMessageCompanion();
            return null;
        }
        stockPositionInteractorImpl.IsEnabledMessage.IsEnabledMessageCompanion();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final void WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessage.ColorUtilsCompanion();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(Ref.BooleanRef booleanRef, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(booleanRef, "");
            booleanRef.element = z;
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(booleanRef, "");
        booleanRef.element = z;
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockPositionInteractorImpl stockPositionInteractorImpl = (StockPositionInteractorImpl) objArr[0];
        List list = (List) objArr[1];
        Long l = (Long) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionInteractorImpl, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(l, "");
        List listDistinct = CollectionsKt.distinct(CollectionsKt.reversed(list));
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Iterator it = listDistinct.iterator();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            stockPositionInteractorImpl.IsEnabledMessage((Quote) it.next(), new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda12
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 9;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unitColorUtils = StockPositionInteractorImpl.ColorUtils(booleanRef, ((Boolean) obj).booleanValue());
                    if (i6 == 0) {
                        int i7 = 3 / 0;
                    }
                    return unitColorUtils;
                }
            });
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
        }
        return new Pair(Boolean.valueOf(booleanRef.element), stockPositionInteractorImpl.ICustomTabsService());
    }

    private static final boolean ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ((Boolean) function1.invoke(obj)).booleanValue();
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final boolean ColorUtils(Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return zBooleanValue;
        }
        throw null;
    }

    private static final List WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (List) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Flowable<List<StockPosition>> IsEnabledMessage(Scheduler p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Flowable flowableZip = Flowable.zip(this.IsEnabledMessage.ColorUtils().buffer(1L, TimeUnit.SECONDS, p0).onBackpressureBuffer(), Flowable.interval(1L, TimeUnit.SECONDS, p0).onBackpressureBuffer(), new BiFunction() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda19
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 47;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Pair) StockPositionInteractorImpl.FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -393872657, new Object[]{this.FlutterError, (List) obj, (Long) obj2}, 393872669, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
                }
                throw null;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda20
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 83;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(StockPositionInteractorImpl.FlutterError((Pair) obj));
                int i5 = IsEnabledMessage + 109;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return boolValueOf;
                }
                throw null;
            }
        };
        Flowable flowableFilter = flowableZip.filter(new Predicate() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda21
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 17;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    return ((Boolean) StockPositionInteractorImpl.FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 902035746, new Object[]{function1, obj}, -902035738, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils())).booleanValue();
                }
                ((Boolean) StockPositionInteractorImpl.FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 902035746, new Object[]{function1, obj}, -902035738, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils())).booleanValue();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda22
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 33;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                List listIsEnabledMessage = StockPositionInteractorImpl.IsEnabledMessage((Pair) obj);
                int i5 = ColorUtilsCompanion + 93;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return listIsEnabledMessage;
                }
                throw null;
            }
        };
        Flowable<List<StockPosition>> flowableOnBackpressureBuffer = flowableFilter.map(new Function() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 21;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Function1 function13 = function12;
                if (i4 != 0) {
                    return StockPositionInteractorImpl.FlutterError(function13, obj);
                }
                StockPositionInteractorImpl.FlutterError(function13, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).onBackpressureBuffer();
        Intrinsics.checkNotNullExpressionValue(flowableOnBackpressureBuffer, "");
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        return flowableOnBackpressureBuffer;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Pair pair = (Pair) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        List list = (List) pair.getSecond();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    private final void IsEnabledMessage(Quote p0, Function1<? super Boolean, Unit> p1) {
        Iterator it;
        Object next;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            it = ICustomTabsService().iterator();
            int i3 = 15 / 0;
        } else {
            it = ICustomTabsService().iterator();
        }
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((StockPosition) next).getStock(), p0.getName())) {
                    break;
                }
            }
        }
        StockPosition stockPosition = (StockPosition) next;
        if (!(!DoubleExtentionKt.FlutterError(p0.getValue()))) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 21;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            if (Intrinsics.areEqual(stockPosition != null ? stockPosition.getLastPrice() : null, p0.getValue())) {
                return;
            }
            int iIndexOf = CollectionsKt.indexOf((List<? extends StockPosition>) ICustomTabsService(), stockPosition);
            StockPosition stockPositionUpdateQuote = stockPosition != null ? stockPosition.updateQuote(p0) : null;
            if (stockPositionUpdateQuote != null) {
                ICustomTabsService().set(iIndexOf, stockPositionUpdateQuote);
                p1.invoke(Boolean.TRUE);
            }
        }
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Maybe<List<StockPosition>> ColorUtilsCompanion(List<StockPosition> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            ICustomTabsService().clear();
            ICustomTabsService().addAll(p0);
            this.FlutterError.IsEnabledMessage(p0);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        ICustomTabsService().clear();
        ICustomTabsService().addAll(p0);
        Maybe<List<StockPosition>> maybeIsEnabledMessage = this.FlutterError.IsEnabledMessage(p0);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return maybeIsEnabledMessage;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Maybe<List<Quote>> FlutterError(List<StockPosition> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = p0.iterator();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        while (!(!it.hasNext())) {
            arrayList.add(((StockPosition) it.next()).getStock());
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 23;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
        }
        return this.FlutterError.ColorUtils(arrayList);
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Completable ICustomTabsCallback() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = ICustomTabsService().iterator();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 109;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            arrayList.add(((StockPosition) it.next()).getStock());
        }
        Completable completableFlutterError = this.FlutterError.FlutterError(arrayList);
        int i6 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        if (i6 % 2 == 0) {
            return completableFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Publisher CoroutineDebuggingKt(Function1 function1, Object obj) {
        Publisher publisher;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            publisher = (Publisher) function1.invoke(obj);
            int i3 = 24 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            publisher = (Publisher) function1.invoke(obj);
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return publisher;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Flowable<StockPositionSSEStateConnection> CoroutineDebuggingKt() {
        int i = 2 % 2;
        Single<String> singleColorUtilsCompanion = this.ToggleMessage.ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda9
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 83;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherColorUtilsCompanion = StockPositionInteractorImpl.ColorUtilsCompanion(this.IsEnabledMessage, (String) obj);
                int i5 = IsEnabledMessageCompanion + 97;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return publisherColorUtilsCompanion;
            }
        };
        Flowable flowableFlatMapPublisher = singleColorUtilsCompanion.flatMapPublisher(new Function() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda10
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 77;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    StockPositionInteractorImpl.IsEnabledMessageCompanion(function1, obj);
                    obj2.hashCode();
                    throw null;
                }
                Publisher publisherIsEnabledMessageCompanion = StockPositionInteractorImpl.IsEnabledMessageCompanion(function1, obj);
                int i4 = IsEnabledMessageCompanion + 67;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return publisherIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableFlatMapPublisher, "");
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return flowableFlatMapPublisher;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Publisher ColorUtils(StockPositionInteractorImpl stockPositionInteractorImpl, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionInteractorImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Flowable<StockPositionSSEStateConnection> flowableOnBackpressureLatest = stockPositionInteractorImpl.ToggleMessage.IsEnabledMessage(str).onBackpressureLatest();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return flowableOnBackpressureLatest;
        }
        throw null;
    }

    private static final SingleSource WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Single<List<StockPosition>> ToggleMessage() {
        int i = 2 % 2;
        Completable completableWakelockPlusApi = this.IsEnabledMessage.WakelockPlusApi();
        Maybe<List<StockPosition>> maybeColorUtils = this.FlutterError.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 115;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceFlutterError = StockPositionInteractorImpl.FlutterError(this.IsEnabledMessageCompanion, (List) obj);
                int i5 = IsEnabledMessage + 65;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceFlutterError;
            }
        };
        Single<List<StockPosition>> singleAndThen = completableWakelockPlusApi.andThen(maybeColorUtils.flatMapSingle(new Function() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 1;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceToggleMessage = StockPositionInteractorImpl.ToggleMessage(function1, obj);
                int i5 = ColorUtilsCompanion + 41;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceToggleMessage;
            }
        }));
        Intrinsics.checkNotNullExpressionValue(singleAndThen, "");
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return singleAndThen;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0052 A[PHI: r4
      0x0052: PHI (r4v3 java.util.List<br.com.xpinc.stock.exchange.domain.model.StockPosition>) = 
      (r4v2 java.util.List<br.com.xpinc.stock.exchange.domain.model.StockPosition>)
      (r4v11 java.util.List<br.com.xpinc.stock.exchange.domain.model.StockPosition>)
     binds: [B:8:0x0050, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.util.List ColorUtils(br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl r3, java.util.List r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 65
            int r2 = r1 % 128
            br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L31
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            java.util.List r1 = r3.ICustomTabsService()
            r1.clear()
            java.util.List r1 = r3.ICustomTabsService()
            java.util.Collection r4 = (java.util.Collection) r4
            r1.addAll(r4)
            java.util.List r4 = r3.ICustomTabsService()
            int r1 = r4.size()
            if (r1 <= 0) goto L65
            goto L52
        L31:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            java.util.List r1 = r3.ICustomTabsService()
            r1.clear()
            java.util.List r1 = r3.ICustomTabsService()
            java.util.Collection r4 = (java.util.Collection) r4
            r1.addAll(r4)
            java.util.List r4 = r3.ICustomTabsService()
            int r1 = r4.size()
            r2 = 1
            if (r1 <= r2) goto L65
        L52:
            br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$getCustodyQuotePosition$lambda$21$lambda$18$$inlined$sortBy$1 r1 = new br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$getCustodyQuotePosition$lambda$21$lambda$18$$inlined$sortBy$1
            r1.<init>()
            java.util.Comparator r1 = (java.util.Comparator) r1
            kotlin.collections.CollectionsKt.sortWith(r4, r1)
            int r4 = br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r4 = r4 + 99
            int r1 = r4 % 128
            br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 = r1
            int r4 = r4 % r0
        L65:
            java.util.List r3 = r3.ICustomTabsService()
            int r4 = br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r4 = r4 + 125
            int r1 = r4 % 128
            br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 = r1
            int r4 = r4 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.ColorUtils(br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl, java.util.List):java.util.List");
    }

    private static final SingleSource IsEnabledMessageCompanion(final StockPositionInteractorImpl stockPositionInteractorImpl, final List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionInteractorImpl, "");
        Intrinsics.checkNotNullParameter(list, "");
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 33;
                ColorUtilsCompanion = i3 % 128;
                Object obj = null;
                if (i3 % 2 == 0) {
                    StockPositionInteractorImpl.ColorUtilsCompanion(this.IsEnabledMessageCompanion, list);
                    throw null;
                }
                List listColorUtilsCompanion = StockPositionInteractorImpl.ColorUtilsCompanion(this.IsEnabledMessageCompanion, list);
                int i4 = ColorUtils + 29;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return listColorUtilsCompanion;
                }
                obj.hashCode();
                throw null;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 91;
                FlutterError = i3 % 128;
                Object obj2 = null;
                List list2 = (List) obj;
                if (i3 % 2 != 0) {
                    StockPositionInteractorImpl.ColorUtils(list2);
                    obj2.hashCode();
                    throw null;
                }
                List listColorUtils = StockPositionInteractorImpl.ColorUtils(list2);
                int i4 = FlutterError + 15;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return listColorUtils;
                }
                throw null;
            }
        };
        Single map = singleFromCallable.map(new Function() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 45;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                List listColorUtilsCompanion = StockPositionInteractorImpl.ColorUtilsCompanion(function1, obj);
                int i5 = IsEnabledMessageCompanion + 37;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return listColorUtilsCompanion;
            }
        });
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (List) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    private static final List WakelockPlusApiCompanion(List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        List list2 = CollectionsKt.toList(list);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return list2;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final StockFooterPosition ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            StockFooterPosition stockFooterPosition = this.Messages_gKt;
            stockFooterPosition.setTotalPL(Double.valueOf(ICustomTabsCallback_Parcel()));
            Object[] objArr = {stockFooterPosition.getTotalPL()};
            stockFooterPosition.setTotalPLString((String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion()));
            stockFooterPosition.setTotalPosition(ICustomTabsCallbackStub());
            Object[] objArr2 = {stockFooterPosition.getTotalPosition()};
            stockFooterPosition.setTotalPositionString((String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, objArr2, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion()));
            return stockFooterPosition;
        }
        StockFooterPosition stockFooterPosition2 = this.Messages_gKt;
        stockFooterPosition2.setTotalPL(Double.valueOf(ICustomTabsCallback_Parcel()));
        Object[] objArr3 = {stockFooterPosition2.getTotalPL()};
        stockFooterPosition2.setTotalPLString((String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, objArr3, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion()));
        stockFooterPosition2.setTotalPosition(ICustomTabsCallbackStub());
        Object[] objArr4 = {stockFooterPosition2.getTotalPosition()};
        stockFooterPosition2.setTotalPositionString((String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, objArr4, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion()));
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final StockFooterPosition WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        StockFooterPosition stockFooterPosition = this.Messages_gKt;
        stockFooterPosition.setTotalPLString(this.WakelockPlusApiCompanion.getString(R.string.ICustomTabsServiceStubProxy));
        stockFooterPosition.setTotalPositionString(this.WakelockPlusApiCompanion.getString(R.string.ICustomTabsServiceStubProxy));
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return stockFooterPosition;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0037  */
    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String WakelockPlusApiCompanion() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r1 = r4.WakelockPlusApi
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r1 = r1.ColorUtils()
            if (r1 == 0) goto L37
            br.com.xpinc.stock.management.position.positiontab.data.StockPositionRepository r2 = r4.ColorUtils
            java.lang.String r1 = r1.getAccount()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            java.lang.String r1 = "CURRENT_OPTION_FILTER_POSITION"
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            java.lang.String r1 = r2.ColorUtils(r1)
            if (r1 != 0) goto L35
            int r1 = br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 123
            int r2 = r1 % 128
            br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            java.lang.String r1 = r4._CREATION()
        L35:
            if (r1 != 0) goto L3b
        L37:
            java.lang.String r1 = r4._CREATION()
        L3b:
            int r2 = br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r2 = r2 + 17
            int r3 = r2 % 128
            br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 = r3
            int r2 = r2 % r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanion():java.lang.String");
    }

    private final String _CREATION() {
        String str;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        if (this.ToggleMessageCompanion.ColorUtils()) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 69;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            str = "CG";
        } else {
            str = CoreConstants.Wrapper.Type.CORDOVA;
        }
        int i6 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        if (i6 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final boolean IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Customer customerColorUtils = this.WakelockPlusApi.ColorUtils();
        if (customerColorUtils == null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        StockPositionRepository stockPositionRepository = this.ColorUtils;
        String account = customerColorUtils.getAccount();
        StringBuilder sb = new StringBuilder();
        sb.append(account);
        sb.append(p0);
        return stockPositionRepository.FlutterError(sb.toString());
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Customer customerColorUtils = this.WakelockPlusApi.ColorUtils();
        if (customerColorUtils != null) {
            StockPositionRepository stockPositionRepository = this.ColorUtils;
            String account = customerColorUtils.getAccount();
            StringBuilder sb = new StringBuilder();
            sb.append(account);
            sb.append(p0);
            stockPositionRepository.IsEnabledMessage(sb.toString());
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    private Double ICustomTabsCallbackStub() {
        double dDoubleValue;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ICustomTabsService().isEmpty();
            obj.hashCode();
            throw null;
        }
        if (ICustomTabsService().isEmpty()) {
            return Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        }
        Iterator<T> it = ICustomTabsService().iterator();
        Double dValueOf = null;
        while (it.hasNext()) {
            Double totalProfitLoss = ((StockPosition) it.next()).getTotalProfitLoss();
            if (totalProfitLoss != null) {
                int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
                if (i3 % 2 == 0) {
                    totalProfitLoss.doubleValue();
                    throw null;
                }
                double dDoubleValue2 = totalProfitLoss.doubleValue();
                if (dValueOf != null) {
                    int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
                    WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
                    if (i4 % 2 == 0) {
                        dDoubleValue = dValueOf.doubleValue();
                        int i5 = 44 / 0;
                    } else {
                        dDoubleValue = dValueOf.doubleValue();
                    }
                } else {
                    dDoubleValue = 0.0d;
                }
                dValueOf = Double.valueOf(dDoubleValue2 + dDoubleValue);
            }
        }
        return dValueOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object WakelockPlusApi(java.lang.Object[] r32) {
        /*
            Method dump skipped, instruction units count: 664
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApi(java.lang.Object[]):java.lang.Object");
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final OptionFilterVO ColorUtilsCompanion(String p0) {
        Object next;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        List<SimpleVO> listIsEnabledMessage = StockPositionInteractor.DefaultImpls.IsEnabledMessage(this);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listIsEnabledMessage, 10));
        for (SimpleVO simpleVO : listIsEnabledMessage) {
            Intrinsics.checkNotNull(simpleVO, "");
            arrayList.add((OptionFilterVO) simpleVO);
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            int i3 = i2 % 2;
        }
        ArrayList arrayList2 = arrayList;
        Iterator it = arrayList2.iterator();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 2 / 5;
        }
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((OptionFilterVO) next).getValue(), p0)) {
                break;
            }
        }
        OptionFilterVO optionFilterVO = (OptionFilterVO) next;
        if (optionFilterVO != null) {
            return optionFilterVO;
        }
        int i6 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        if (i6 % 2 == 0) {
            return (OptionFilterVO) CollectionsKt.first((List) arrayList2);
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final List<StockPositionTypeColumnEnum> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        List<StockPositionTypeColumnEnum> listIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return listIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final List<StockPositionTypeColumnEnum> Messages_gKt() {
        List<StockPositionTypeColumnEnum> listFlutterError;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            listFlutterError = this.ColorUtils.FlutterError();
            int i3 = 32 / 0;
        } else {
            listFlutterError = this.ColorUtils.FlutterError();
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return listFlutterError;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Single<List<StockPositionTypeColumnEnum>> IsEnabledMessageCompanion() {
        Single<List<StockPositionTypeColumnEnum>> singleColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            singleColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion();
            int i3 = 26 / 0;
        } else {
            singleColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion();
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return singleColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Single<Boolean> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Single<Boolean> singleColorUtils = this.ColorUtilsCompanion.ColorUtils();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 96 / 0;
        }
        return singleColorUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean IsEnabledMessageCompanion(java.util.List<br.com.xpinc.stock.exchange.domain.model.StockPosition> r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            boolean r1 = r7 instanceof java.util.Collection
            r2 = 0
            if (r1 == 0) goto L2b
            int r1 = br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 111
            int r3 = r1 % 128
            br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L24
            r1 = r7
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L2b
            goto L72
        L24:
            java.util.Collection r7 = (java.util.Collection) r7
            r7.isEmpty()
            r7 = 0
            throw r7
        L2b:
            java.util.Iterator r7 = r7.iterator()
        L2f:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L72
            int r1 = br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 13
            int r3 = r1 % 128
            br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda0 = r3
            int r1 = r1 % r0
            java.lang.Object r1 = r7.next()
            br.com.xpinc.stock.exchange.domain.model.StockPosition r1 = (br.com.xpinc.stock.exchange.domain.model.StockPosition) r1
            br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum r3 = r1.getAveragePriceStatus()
            if (r3 == 0) goto L71
            int r3 = br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r3 = r3 + 105
            int r4 = r3 % 128
            br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.WakelockPlusApiCompanionExternalSyntheticLambda0 = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L61
            br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum r3 = r1.getAveragePriceStatus()
            br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum r4 = br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum.PROCESSING
            r5 = 94
            int r5 = r5 / r2
            if (r3 == r4) goto L71
            goto L69
        L61:
            br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum r3 = r1.getAveragePriceStatus()
            br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum r4 = br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum.PROCESSING
            if (r3 == r4) goto L71
        L69:
            br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum r1 = r1.getAveragePriceStatus()
            br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum r3 = br.com.xpinc.stock.exchange.data.model.AveragePriceStatusEnum.UNDEFINED
            if (r1 != r3) goto L2f
        L71:
            r2 = 1
        L72:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl.IsEnabledMessageCompanion(java.util.List):boolean");
    }

    private static final List WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            return list;
        }
        obj2.hashCode();
        throw null;
    }

    private static final List FlutterError(Response response) {
        List list;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(response, "");
            list = (List) response.body;
            int i3 = 39 / 0;
        } else {
            Intrinsics.checkNotNullParameter(response, "");
            list = (List) response.body;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockPositionInteractorImpl stockPositionInteractorImpl = (StockPositionInteractorImpl) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Single<List<StockCustodyResponse>> singleIsEnabledMessage = stockPositionInteractorImpl.FlutterError.IsEnabledMessage();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessage;
    }

    private static final SingleSource Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSource;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Single<List<StockPosition>> FlutterError(List<StockCustodyResponse> p0, List<SecurityListResponse> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        final Pair<Single<List<StockPosition>>, List<Quote>> pairIsEnabledMessage = this.FlutterError.IsEnabledMessage(p0, p1);
        Single<List<StockPosition>> first = pairIsEnabledMessage.getFirst();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda13
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 35;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtils = StockPositionInteractorImpl.ColorUtils(this.FlutterError, pairIsEnabledMessage, (List) obj);
                int i5 = IsEnabledMessage + 111;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 91 / 0;
                }
                return singleSourceColorUtils;
            }
        };
        Single singleFlatMap = first.flatMap(new Function() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl$$ExternalSyntheticLambda14
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 57;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return StockPositionInteractorImpl.ToggleMessageCompanion(function12, obj);
                }
                StockPositionInteractorImpl.ToggleMessageCompanion(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return singleFlatMap;
    }

    private static final Unit ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final List ColorUtilsCompanion(StockPositionInteractorImpl stockPositionInteractorImpl) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionInteractorImpl, "");
        List list = CollectionsKt.toList(stockPositionInteractorImpl.ICustomTabsService());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionInteractorImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final double ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        List<StockPosition> listICustomTabsService = ICustomTabsService();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listICustomTabsService, 10));
        Iterator<T> it = listICustomTabsService.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            if (!zHasNext) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    dDoubleValue += ((Number) it2.next()).doubleValue();
                }
                return dDoubleValue;
            }
            Double totalPosition = ((StockPosition) it.next()).getTotalPosition();
            if (totalPosition != null) {
                int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 93;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
                if (i2 % 2 != 0) {
                    totalPosition.doubleValue();
                    throw null;
                }
                dDoubleValue = totalPosition.doubleValue();
            }
            arrayList.add(Double.valueOf(dDoubleValue));
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 97;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        ConnectionResult connectionResult = (ConnectionResult) objArr[0];
        ConnectionResult connectionResult2 = (ConnectionResult) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ConnectionResult connectionResultIsEnabledMessageCompanion = IsEnabledMessageCompanion(connectionResult, connectionResult2);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 28 / 0;
        }
        return connectionResultIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        StockPositionInteractorImpl stockPositionInteractorImpl = (StockPositionInteractorImpl) objArr[0];
        List list = (List) objArr[1];
        Long l = (Long) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        Pair pair = (Pair) FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 813020964, new Object[]{stockPositionInteractorImpl, list, l}, -813020962, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return pair;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanioncodec2(function1, obj);
            throw null;
        }
        List listWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(function1, obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 != 0) {
            return listWakelockPlusApiCompanioncodec2;
        }
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final void WakelockPlusApiCompanioncodec2() {
        FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 1976001907, new Object[]{this}, -1976001898, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Single<List<SecurityListResponse>> IsEnabledMessage(List<String> p0) {
        return (Single) FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -1810870168, new Object[]{this, p0}, 1810870173, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    private List<StockPosition> ICustomTabsService() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        List<StockPosition> list = this.ArtificialStackFrames;
        int i5 = i2 + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final List<SimpleVO> ColorUtilsCompanion(OptionFilterVO p0) {
        return (List) FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -722521445, new Object[]{this, p0}, 722521456, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final List<StockPositionTypeColumnEnum> ToggleMessageCompanion() {
        return (List) FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -290014686, new Object[]{this}, 290014696, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Single<List<StockCustodyResponse>> ColorUtils() {
        return (Single) FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -1534572824, new Object[]{this}, 1534572827, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    private static final List IsEnabledMessageCompanion(Pair pair) {
        return (List) FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 926694596, new Object[]{pair}, -926694595, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    private static final Pair IsEnabledMessageCompanion(StockPositionInteractorImpl stockPositionInteractorImpl, List list, Long l) {
        return (Pair) FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 813020964, new Object[]{stockPositionInteractorImpl, list, l}, -813020962, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    private static final List WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        return (List) FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 1415263046, new Object[]{function1, obj}, -1415263046, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    private static final ConnectionResult WakelockPlusApiCompanion(Function1 function1, Object obj) {
        return (ConnectionResult) FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -1623397420, new Object[]{function1, obj}, 1623397426, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    private static final ConnectionResult ColorUtils(ConnectionResult connectionResult) {
        return (ConnectionResult) FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -716595938, new Object[]{connectionResult}, 716595945, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    private static final SingleSource IsEnabledMessage(StockPositionInteractorImpl stockPositionInteractorImpl, Pair pair, List list) {
        return (SingleSource) FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 1471154683, new Object[]{stockPositionInteractorImpl, pair, list}, -1471154670, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApiCompanioncodec2 + 95;
        _BOUNDARY = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ List WakelockPlusApi(Function1 function1, Object obj) {
        return (List) FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -191406074, new Object[]{function1, obj}, 191406078, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    public static /* synthetic */ boolean FlutterError(Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(pair);
        }
        ColorUtils(pair);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit _BOUNDARY() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallbackDefault = ICustomTabsCallbackDefault();
        if (i3 != 0) {
            int i4 = 34 / 0;
        }
        return unitICustomTabsCallbackDefault;
    }

    public static /* synthetic */ List ColorUtilsCompanion(StockPositionInteractorImpl stockPositionInteractorImpl, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        List listColorUtils = ColorUtils(stockPositionInteractorImpl, list);
        if (i3 == 0) {
            int i4 = 32 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            return listColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ SingleSource ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ SingleSource ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceMessages_gKt = Messages_gKt(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceMessages_gKt;
    }

    public static /* synthetic */ Unit ColorUtils(Ref.BooleanRef booleanRef, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(booleanRef, z);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(booleanRef, z);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 58 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ ConnectionResult ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return (ConnectionResult) FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -1623397420, new Object[]{function1, obj}, 1623397426, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource FlutterError(StockPositionInteractorImpl stockPositionInteractorImpl, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockPositionInteractorImpl, list);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 51 / 0;
        }
        return singleSourceIsEnabledMessageCompanion;
    }

    public static /* synthetic */ List ColorUtilsCompanion(Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        List listFlutterError = FlutterError(response);
        if (i3 != 0) {
            int i4 = 25 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return listFlutterError;
    }

    public static /* synthetic */ List FlutterError(StockPositionInteractorImpl stockPositionInteractorImpl) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(stockPositionInteractorImpl);
        }
        ColorUtilsCompanion(stockPositionInteractorImpl);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Pair FlutterError(StockPositionInteractorImpl stockPositionInteractorImpl, List list, Long l) {
        return (Pair) FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -393872657, new Object[]{stockPositionInteractorImpl, list, l}, 393872669, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    public static /* synthetic */ List IsEnabledMessage(Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        List list = (List) FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 926694596, new Object[]{pair}, -926694595, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public static /* synthetic */ void IsEnabledMessage(StockPositionInteractorImpl stockPositionInteractorImpl, CompletableObserver completableObserver) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(stockPositionInteractorImpl, completableObserver);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ List ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        List list = (List) FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 1415263046, new Object[]{function1, obj}, -1415263046, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public static /* synthetic */ Publisher ColorUtilsCompanion(StockPositionInteractorImpl stockPositionInteractorImpl, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherColorUtils = ColorUtils(stockPositionInteractorImpl, str);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return publisherColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtils(StockPositionInteractorImpl stockPositionInteractorImpl, Pair pair, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return (SingleSource) FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 1471154683, new Object[]{stockPositionInteractorImpl, pair, list}, -1471154670, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
        }
        Object[] objArr = {stockPositionInteractorImpl, pair, list};
        int i3 = 21 / 0;
        return (SingleSource) FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 1471154683, objArr, -1471154670, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    public static /* synthetic */ List ColorUtils(List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        List listWakelockPlusApiCompanion = WakelockPlusApiCompanion(list);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return listWakelockPlusApiCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Publisher IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            CoroutineDebuggingKt(function1, obj);
            obj2.hashCode();
            throw null;
        }
        Publisher publisherCoroutineDebuggingKt = CoroutineDebuggingKt(function1, obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            return publisherCoroutineDebuggingKt;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ List FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        List listWakelockPlusApiCodec = WakelockPlusApiCodec(function1, obj);
        if (i3 == 0) {
            int i4 = 48 / 0;
        }
        return listWakelockPlusApiCodec;
    }

    public static /* synthetic */ ConnectionResult ColorUtilsCompanion(ConnectionResult connectionResult, ConnectionResult connectionResult2) {
        return (ConnectionResult) FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -2065199200, new Object[]{connectionResult, connectionResult2}, 2065199214, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    public static /* synthetic */ ConnectionResult IsEnabledMessage(ConnectionResult connectionResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return (ConnectionResult) FlutterError(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -716595938, new Object[]{connectionResult}, 716595945, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
