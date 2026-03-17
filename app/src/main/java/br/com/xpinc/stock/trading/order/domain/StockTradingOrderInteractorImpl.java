package br.com.xpinc.stock.trading.order.domain;

import br.com.xpinc.stock.commons.exceptions.UnauthorizedException;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.trading.data.StockTradingRepository;
import br.com.xpinc.stock.trading.order.data.StockTradingOrderRepository;
import br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse;
import br.com.xpinc.stock.trading.order.data.sse.StockTradingSSEOrderRepository;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrder;
import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrderStateConnection;
import br.com.xpinc.stock.trading.order.presentation.model.OrderStateConnectionUIModel;
import br.com.xpinc.stock.trading.order.presentation.model.mapper.OrderStateConnectionUIModelMapperKt;
import br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeoutException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\fH\u0016¢\u0006\u0004\b\u0016\u0010\u000fJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u0012\u0010\u0019J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u001aR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001bR\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\u0014\u0010\u0014\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/StockTradingOrderInteractorImpl;", "Lbr/com/xpinc/stock/trading/order/domain/StockTradingOrderInteractor;", "Lbr/com/xpinc/stock/trading/order/data/StockTradingOrderRepository;", "p0", "Lbr/com/xpinc/stock/trading/order/data/sse/StockTradingSSEOrderRepository;", "p1", "Lbr/com/xpinc/stock/trading/data/StockTradingRepository;", "p2", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p3", "<init>", "(Lbr/com/xpinc/stock/trading/order/data/StockTradingOrderRepository;Lbr/com/xpinc/stock/trading/order/data/sse/StockTradingSSEOrderRepository;Lbr/com/xpinc/stock/trading/data/StockTradingRepository;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrder;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "", "Lio/reactivex/Completable;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Completable;", "ColorUtils", "", "FlutterError", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel;", "()Lio/reactivex/Flowable;", "()Lio/reactivex/Completable;", "Lbr/com/xpinc/stock/trading/order/data/StockTradingOrderRepository;", "Lbr/com/xpinc/stock/trading/order/data/sse/StockTradingSSEOrderRepository;", "Lbr/com/xpinc/stock/trading/data/StockTradingRepository;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderInteractorImpl implements StockTradingOrderInteractor {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final StockTradingOrderRepository IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RemoteConfigRepository ColorUtils;
    private final StockTradingSSEOrderRepository FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final StockTradingRepository IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = i7 | i;
        int i11 = (~i10) | i9;
        int i12 = ~i;
        int i13 = (~(i6 | i10)) | (~(i8 | i12)) | (~(i12 | i2));
        int i14 = i2 + i + i5 + ((-1017789379) * i3) + (461141949 * i4);
        int i15 = i14 * i14;
        int i16 = ((-551480932) * i2) + 431816704 + ((-1613042074) * i) + ((-1061561142) * i11) + (i13 * (-1616703077)) + ((-1616703077) * i9) + (1065222144 * i5) + ((-1727660032) * i3) + (1912995840 * i4) + ((-1005256704) * i15);
        int i17 = ((i2 * (-1063000396)) - 360994079) + (i * (-1063001374)) + (i11 * (-978)) + (i13 * 489) + (i9 * 489) + (i5 * (-1063000885)) + (i3 * (-90181537)) + (i4 * (-1548859681)) + (i15 * 816250880);
        int i18 = i16 + (i17 * i17 * 1493368832);
        return i18 != 1 ? i18 != 2 ? FlutterError(objArr) : ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public StockTradingOrderInteractorImpl(StockTradingOrderRepository stockTradingOrderRepository, StockTradingSSEOrderRepository stockTradingSSEOrderRepository, StockTradingRepository stockTradingRepository, RemoteConfigRepository remoteConfigRepository) {
        Intrinsics.checkNotNullParameter(stockTradingOrderRepository, "");
        Intrinsics.checkNotNullParameter(stockTradingSSEOrderRepository, "");
        Intrinsics.checkNotNullParameter(stockTradingRepository, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        this.IsEnabledMessage = stockTradingOrderRepository;
        this.FlutterError = stockTradingSSEOrderRepository;
        this.IsEnabledMessageCompanion = stockTradingRepository;
        this.ColorUtils = remoteConfigRepository;
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderInteractor
    public final Single<StockTradingOrder> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Single<StockTradingOrder> singleColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 15;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtilsCompanion;
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderInteractor
    public final Completable IsEnabledMessage(String p0) {
        StockTradingRepository stockTradingRepository;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            stockTradingRepository = this.IsEnabledMessageCompanion;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            stockTradingRepository = this.IsEnabledMessageCompanion;
        }
        Completable completableIsEnabledMessageCompanion = stockTradingRepository.IsEnabledMessageCompanion(p0, false);
        int i3 = ToggleMessage + 39;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return completableIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockTradingOrderInteractorImpl stockTradingOrderInteractorImpl = (StockTradingOrderInteractorImpl) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Completable completableIsEnabledMessageCompanion = stockTradingOrderInteractorImpl.IsEnabledMessageCompanion.IsEnabledMessageCompanion(str, true);
        int i4 = ToggleMessage + 21;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return completableIsEnabledMessageCompanion;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderInteractor
    public final Single<Integer> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage.ColorUtils();
        }
        this.IsEnabledMessage.ColorUtils();
        throw null;
    }

    private static final Publisher FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i4 = ToggleMessage + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return publisher;
        }
        throw null;
    }

    private static final Publisher ColorUtils(StockTradingOrderInteractorImpl stockTradingOrderInteractorImpl, StockTradingOrderSseAuthResponse stockTradingOrderSseAuthResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderInteractorImpl, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderSseAuthResponse, "");
        Flowable<StockTradingOrderStateConnection> flowableOnBackpressureLatest = stockTradingOrderInteractorImpl.FlutterError.ColorUtilsCompanion(stockTradingOrderSseAuthResponse.getHost(), stockTradingOrderSseAuthResponse.getToken()).retry(3L).onBackpressureLatest();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.order.domain.StockTradingOrderInteractorImpl$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 87;
                IsEnabledMessageCompanion = i3 % 128;
                StockTradingOrderStateConnection stockTradingOrderStateConnection = (StockTradingOrderStateConnection) obj;
                if (i3 % 2 == 0) {
                    return StockTradingOrderInteractorImpl.FlutterError(stockTradingOrderStateConnection);
                }
                StockTradingOrderInteractorImpl.FlutterError(stockTradingOrderStateConnection);
                throw null;
            }
        };
        Publisher map = flowableOnBackpressureLatest.map(new Function() { // from class: br.com.xpinc.stock.trading.order.domain.StockTradingOrderInteractorImpl$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 123;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    StockTradingOrderInteractorImpl.ColorUtils(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                OrderStateConnectionUIModel orderStateConnectionUIModelColorUtils = StockTradingOrderInteractorImpl.ColorUtils(function1, obj);
                int i4 = IsEnabledMessage + 27;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return orderStateConnectionUIModelColorUtils;
            }
        });
        int i2 = IsEnabledMessageCompanion + 45;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        throw null;
    }

    private static final OrderStateConnectionUIModel ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        OrderStateConnectionUIModel orderStateConnectionUIModel = (OrderStateConnectionUIModel) function1.invoke(obj);
        int i4 = ToggleMessage + 107;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 98 / 0;
        }
        return orderStateConnectionUIModel;
    }

    private static final OrderStateConnectionUIModel IsEnabledMessageCompanion(StockTradingOrderStateConnection stockTradingOrderStateConnection) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderStateConnection, "");
            OrderStateConnectionUIModelMapperKt.ColorUtilsCompanion(stockTradingOrderStateConnection);
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingOrderStateConnection, "");
        OrderStateConnectionUIModel orderStateConnectionUIModelColorUtilsCompanion = OrderStateConnectionUIModelMapperKt.ColorUtilsCompanion(stockTradingOrderStateConnection);
        int i3 = IsEnabledMessageCompanion + 23;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return orderStateConnectionUIModelColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final StockTradingOrderInteractorImpl stockTradingOrderInteractorImpl = (StockTradingOrderInteractorImpl) objArr[0];
        int i = 2 % 2;
        Single<StockTradingOrderSseAuthResponse> singleIsEnabledMessage = stockTradingOrderInteractorImpl.IsEnabledMessage.IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.order.domain.StockTradingOrderInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 117;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherIsEnabledMessageCompanion = StockTradingOrderInteractorImpl.IsEnabledMessageCompanion(this.ColorUtils, (StockTradingOrderSseAuthResponse) obj);
                int i5 = ColorUtilsCompanion + 107;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return publisherIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        Flowable<R> flowableFlatMapPublisher = singleIsEnabledMessage.flatMapPublisher(new Function() { // from class: br.com.xpinc.stock.trading.order.domain.StockTradingOrderInteractorImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 81;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherIsEnabledMessageCompanion = StockTradingOrderInteractorImpl.IsEnabledMessageCompanion(function1, obj);
                int i5 = IsEnabledMessage + 1;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return publisherIsEnabledMessageCompanion;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.order.domain.StockTradingOrderInteractorImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Throwable {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 51;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                OrderStateConnectionUIModel orderStateConnectionUIModelColorUtils = StockTradingOrderInteractorImpl.ColorUtils((Throwable) obj);
                int i5 = ColorUtils + 55;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 92 / 0;
                }
                return orderStateConnectionUIModelColorUtils;
            }
        };
        Flowable flowableOnErrorReturn = flowableFlatMapPublisher.onErrorReturn(new Function() { // from class: br.com.xpinc.stock.trading.order.domain.StockTradingOrderInteractorImpl$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 27;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTradingOrderInteractorImpl.IsEnabledMessage(function12, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                OrderStateConnectionUIModel orderStateConnectionUIModelIsEnabledMessage = StockTradingOrderInteractorImpl.IsEnabledMessage(function12, obj);
                int i4 = IsEnabledMessage + 29;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return orderStateConnectionUIModelIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableOnErrorReturn, "");
        int i2 = ToggleMessage + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return flowableOnErrorReturn;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final OrderStateConnectionUIModel ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        OrderStateConnectionUIModel orderStateConnectionUIModel = (OrderStateConnectionUIModel) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 119;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return orderStateConnectionUIModel;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final OrderStateConnectionUIModel FlutterError(Throwable th) throws Throwable {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        if (!(!(th instanceof UnauthorizedException))) {
            int i2 = IsEnabledMessageCompanion + 39;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            return OrderStateConnectionUIModel.Unauthorized.INSTANCE;
        }
        if (!(th instanceof TimeoutException)) {
            throw th;
        }
        int i4 = ToggleMessage + 97;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return OrderStateConnectionUIModel.NoConnection.INSTANCE;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockTradingOrderInteractorImpl stockTradingOrderInteractorImpl = (StockTradingOrderInteractorImpl) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Completable completableColorUtils = stockTradingOrderInteractorImpl.FlutterError.ColorUtils();
        int i4 = ToggleMessage + 51;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return completableColorUtils;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderInteractor
    public final Completable ColorUtils() {
        return (Completable) IsEnabledMessageCompanion(-1284257835, new Object[]{this}, 1284257835, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderInteractor
    public final Flowable<OrderStateConnectionUIModel> IsEnabledMessage() {
        return (Flowable) IsEnabledMessageCompanion(1138014379, new Object[]{this}, -1138014378, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.stock.trading.order.domain.StockTradingOrderInteractor
    public final Completable ColorUtils(String p0) {
        return (Completable) IsEnabledMessageCompanion(569817550, new Object[]{this, p0}, -569817548, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ OrderStateConnectionUIModel ColorUtils(Throwable th) throws Throwable {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(th);
        }
        FlutterError(th);
        throw null;
    }

    public static /* synthetic */ Publisher IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherFlutterError = FlutterError(function1, obj);
        int i4 = IsEnabledMessageCompanion + 37;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return publisherFlutterError;
    }

    public static /* synthetic */ OrderStateConnectionUIModel FlutterError(StockTradingOrderStateConnection stockTradingOrderStateConnection) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        OrderStateConnectionUIModel orderStateConnectionUIModelIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockTradingOrderStateConnection);
        if (i3 != 0) {
            int i4 = 13 / 0;
        }
        return orderStateConnectionUIModelIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Publisher IsEnabledMessageCompanion(StockTradingOrderInteractorImpl stockTradingOrderInteractorImpl, StockTradingOrderSseAuthResponse stockTradingOrderSseAuthResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherColorUtils = ColorUtils(stockTradingOrderInteractorImpl, stockTradingOrderSseAuthResponse);
        int i4 = IsEnabledMessageCompanion + 37;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return publisherColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ OrderStateConnectionUIModel IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        OrderStateConnectionUIModel orderStateConnectionUIModelToggleMessageCompanion = ToggleMessageCompanion(function1, obj);
        int i4 = ToggleMessage + 3;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return orderStateConnectionUIModelToggleMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ OrderStateConnectionUIModel ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        OrderStateConnectionUIModel orderStateConnectionUIModelColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = IsEnabledMessageCompanion + 13;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 82 / 0;
        }
        return orderStateConnectionUIModelColorUtilsCompanion;
    }
}
