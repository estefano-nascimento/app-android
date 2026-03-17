package br.com.xpinc.stock.management.position.positiontab.data;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.commons.shared.sse.SseLinkResponse;
import br.com.xpinc.commons.shared.sse.SseTokenService;
import br.com.xpinc.commons.shared.sse.model.ConnectionInfoMapperKt;
import br.com.xpinc.commons.shared.sse.model.ConnectionInfoResponse;
import br.com.xpinc.mobile.commons.environment.EnvironmentType;
import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4;
import br.com.xpinc.stock.exchange.domain.model.StockCustodyResponse;
import br.com.xpinc.stock.management.position.positiontab.data.model.StockPositionSSE;
import br.com.xpinc.stock.management.position.positiontab.domain.StockPositionSSEStateConnection;
import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.StreamResetException;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r2\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u0014H\u0016¢\u0006\u0004\b\u0010\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR\u0014\u0010\u0018\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001dR$\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001eR\u001b\u0010!\u001a\u00020\f8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0019\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionSSERepositoryImpl;", "Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionSSERepository;", "Lbr/com/xpinc/commons/shared/sse/SseTokenService;", "p0", "Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionSSEService;", "p1", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "p2", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p3", "<init>", "(Lbr/com/xpinc/commons/shared/sse/SseTokenService;Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionSSEService;Lbr/com/xpinc/mobile/commons/environment/Environments;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/management/position/positiontab/data/model/StockPositionSSE;", "", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection;", "IsEnabledMessage", "Lio/reactivex/Single;", "()Lio/reactivex/Single;", "FlutterError", "()Ljava/lang/String;", "ColorUtils", "IsEnabledMessageCompanion", "Lbr/com/xpinc/commons/shared/sse/SseTokenService;", "Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionSSEService;", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "Lio/reactivex/Flowable;", "ToggleMessage", "Lkotlin/Lazy;", "WakelockPlusApi"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionSSERepositoryImpl implements StockPositionSSERepository {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Flowable<StockPositionSSE<Object>> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Environments IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final XpIncBrandsRepository ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final StockPositionSSEService ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SseTokenService FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Lazy WakelockPlusApi;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i3;
        int i8 = ~i6;
        int i9 = ~i4;
        int i10 = (~(i7 | i8 | i9)) | (~(i3 | i6));
        int i11 = ~(i4 | i6);
        int i12 = i10 | i11;
        int i13 = ~(i7 | i6);
        int i14 = i11 | i7 | (~(i8 | i9));
        int i15 = i3 + i6 + i2 + (1349231875 * i5) + (1735201104 * i);
        int i16 = i15 * i15;
        int i17 = ((-413510627) * i3) + 1558183936 + (237349861 * i6) + (i12 * 325430244) + (325430244 * i13) + ((-325430244) * i14) + ((-88080384) * i2) + ((-1337982976) * i5) + (469762048 * i) + (1272971264 * i16);
        int i18 = ((i3 * 236314795) - 374860141) + (i6 * 236313123) + (i12 * (-836)) + (i13 * (-836)) + (i14 * 836) + (i2 * 236313959) + (i5 * (-66979019)) + (i * (-1872492752)) + (i16 * (-417333248));
        int i19 = i17 + (i18 * i18 * 639631360);
        if (i19 == 1) {
            return IsEnabledMessage(objArr);
        }
        if (i19 != 2) {
            return i19 != 3 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
        }
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i20 = 2 % 2;
        int i21 = WakelockPlusApi + 57;
        Messages_gKt = i21 % 128;
        int i22 = i21 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        StockPositionSSEStateConnection stockPositionSSEStateConnection = (StockPositionSSEStateConnection) function1.invoke(obj);
        int i23 = WakelockPlusApi + 81;
        Messages_gKt = i23 % 128;
        int i24 = i23 % 2;
        return stockPositionSSEStateConnection;
    }

    @Inject
    public StockPositionSSERepositoryImpl(SseTokenService sseTokenService, StockPositionSSEService stockPositionSSEService, Environments environments, XpIncBrandsRepository xpIncBrandsRepository) {
        Intrinsics.checkNotNullParameter(sseTokenService, "");
        Intrinsics.checkNotNullParameter(stockPositionSSEService, "");
        Intrinsics.checkNotNullParameter(environments, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.FlutterError = sseTokenService;
        this.ColorUtilsCompanion = stockPositionSSEService;
        this.IsEnabledMessage = environments;
        this.ColorUtils = xpIncBrandsRepository;
        this.WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.management.position.positiontab.data.StockPositionSSERepositoryImpl$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 57;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                String strColorUtilsCompanion = StockPositionSSERepositoryImpl.ColorUtilsCompanion(this.FlutterError);
                int i4 = IsEnabledMessageCompanion + 109;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return strColorUtilsCompanion;
            }
        });
    }

    private final String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) this.WakelockPlusApi.getValue();
        int i4 = WakelockPlusApi + 103;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    private static final String FlutterError(StockPositionSSERepositoryImpl stockPositionSSERepositoryImpl) {
        String strIsEnabledMessage;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionSSERepositoryImpl, "");
        if (stockPositionSSERepositoryImpl.ColorUtils.IsEnabledMessageCompanion()) {
            int i2 = WakelockPlusApi + 77;
            Messages_gKt = i2 % 128;
            if (i2 % 2 != 0) {
                return stockPositionSSERepositoryImpl.FlutterError();
            }
            int i3 = 70 / 0;
            return stockPositionSSERepositoryImpl.FlutterError();
        }
        if (!stockPositionSSERepositoryImpl.ColorUtils.ColorUtilsCompanion()) {
            return stockPositionSSERepositoryImpl.ColorUtils();
        }
        int i4 = WakelockPlusApi + 37;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            strIsEnabledMessage = stockPositionSSERepositoryImpl.IsEnabledMessage();
            int i5 = 90 / 0;
        } else {
            strIsEnabledMessage = stockPositionSSERepositoryImpl.IsEnabledMessage();
        }
        int i6 = WakelockPlusApi + 121;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
        return strIsEnabledMessage;
    }

    private final Flowable<StockPositionSSE<Object>> ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        if (this.IsEnabledMessageCompanion == null) {
            StockPositionSSEService stockPositionSSEService = this.ColorUtilsCompanion;
            String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            StringBuilder sb = new StringBuilder();
            sb.append(strIsEnabledMessageCompanion);
            sb.append(p0);
            this.IsEnabledMessageCompanion = stockPositionSSEService.IsEnabledMessageCompanion(sb.toString());
            int i4 = Messages_gKt + 107;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        }
        Flowable<StockPositionSSE<Object>> flowable = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(flowable);
        return flowable;
    }

    private static final StockPositionSSEStateConnection FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        StockPositionSSEStateConnection stockPositionSSEStateConnection = (StockPositionSSEStateConnection) function1.invoke(obj);
        int i4 = Messages_gKt + 21;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return stockPositionSSEStateConnection;
        }
        throw null;
    }

    private static final StockPositionSSEStateConnection IsEnabledMessage(StockPositionSSE stockPositionSSE) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockPositionSSE, "");
            Intrinsics.areEqual(stockPositionSSE.getType(), ConnectionInfoResponse.RESPONSE_SSE_KEY);
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockPositionSSE, "");
        String type = stockPositionSSE.getType();
        if (Intrinsics.areEqual(type, ConnectionInfoResponse.RESPONSE_SSE_KEY)) {
            Object data = stockPositionSSE.getData();
            Intrinsics.checkNotNull(data, "");
            return new StockPositionSSEStateConnection.Connected(ConnectionInfoMapperKt.ColorUtilsCompanion((ConnectionInfoResponse) data));
        }
        if (Intrinsics.areEqual(type, StockCustodyResponse.RESPONSE_SSE_KEY)) {
            Object data2 = stockPositionSSE.getData();
            Intrinsics.checkNotNull(data2, "");
            return new StockPositionSSEStateConnection.UpdateCustody((StockCustodyResponse) data2);
        }
        StockPositionSSEStateConnection.Error error = new StockPositionSSEStateConnection.Error(new Exception("Erro ao parsear"));
        int i3 = WakelockPlusApi + 97;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return error;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.data.StockPositionSSERepository
    public final Flowable<StockPositionSSEStateConnection> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Flowable<StockPositionSSE<Object>> flowableColorUtilsCompanion = ColorUtilsCompanion(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.data.StockPositionSSERepositoryImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 25;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockPositionSSEStateConnection stockPositionSSEStateConnectionIsEnabledMessageCompanion = StockPositionSSERepositoryImpl.IsEnabledMessageCompanion((StockPositionSSE) obj);
                int i5 = IsEnabledMessage + 13;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return stockPositionSSEStateConnectionIsEnabledMessageCompanion;
            }
        };
        Flowable<R> map = flowableColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.stock.management.position.positiontab.data.StockPositionSSERepositoryImpl$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 51;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {function1, obj};
                StockPositionSSEStateConnection stockPositionSSEStateConnection = (StockPositionSSEStateConnection) StockPositionSSERepositoryImpl.IsEnabledMessage(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1161092965, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1161092965, objArr);
                int i5 = ColorUtils + 67;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return stockPositionSSEStateConnection;
                }
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.data.StockPositionSSERepositoryImpl$$ExternalSyntheticLambda4
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 67;
                IsEnabledMessage = i3 % 128;
                Throwable th = (Throwable) obj;
                if (i3 % 2 != 0) {
                    StockPositionSSERepositoryImpl.IsEnabledMessageCompanion(th);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                StockPositionSSEStateConnection stockPositionSSEStateConnectionIsEnabledMessageCompanion = StockPositionSSERepositoryImpl.IsEnabledMessageCompanion(th);
                int i4 = IsEnabledMessage + 11;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return stockPositionSSEStateConnectionIsEnabledMessageCompanion;
            }
        };
        Flowable<StockPositionSSEStateConnection> flowableOnErrorReturn = map.onErrorReturn(new Function() { // from class: br.com.xpinc.stock.management.position.positiontab.data.StockPositionSSERepositoryImpl$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 17;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockPositionSSEStateConnection stockPositionSSEStateConnectionIsEnabledMessage = StockPositionSSERepositoryImpl.IsEnabledMessage(function12, obj);
                int i5 = ColorUtils + 119;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 40 / 0;
                }
                return stockPositionSSEStateConnectionIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableOnErrorReturn, "");
        int i2 = WakelockPlusApi + 15;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return flowableOnErrorReturn;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockPositionSSEStateConnection.Error error;
        int i;
        Throwable th = (Throwable) objArr[0];
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 81;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        if (th instanceof StreamResetException) {
            error = StockPositionSSEStateConnection.Reset.INSTANCE;
            i = WakelockPlusApi + 103;
        } else {
            if (th instanceof UnsupportedOperationException) {
                int i5 = Messages_gKt + 47;
                WakelockPlusApi = i5 % 128;
                int i6 = i5 % 2;
                return StockPositionSSEStateConnection.Retry.INSTANCE;
            }
            error = new StockPositionSSEStateConnection.Error(th);
            i = WakelockPlusApi + 109;
        }
        Messages_gKt = i % 128;
        int i7 = i % 2;
        return error;
    }

    private static final String Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (String) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.data.StockPositionSSERepository
    public final Single<String> ColorUtilsCompanion() {
        int i = 2 % 2;
        Single singleColorUtils$default = SseTokenService.DefaultImpls.ColorUtils$default(this.FlutterError, null, 1, null);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.data.StockPositionSSERepositoryImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 107;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                int iIsEnabledMessageCompanion = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
                String str = (String) StockPositionSSERepositoryImpl.IsEnabledMessage(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1908127811, iIsEnabledMessageCompanion, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1908127812, new Object[]{(SseLinkResponse) obj});
                int i5 = IsEnabledMessageCompanion + 37;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return str;
            }
        };
        Single<String> map = singleColorUtils$default.map(new Function() { // from class: br.com.xpinc.stock.management.position.positiontab.data.StockPositionSSERepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 55;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                String strColorUtils = StockPositionSSERepositoryImpl.ColorUtils(function1, obj);
                int i5 = ColorUtils + 43;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return strColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = Messages_gKt + 65;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final String IsEnabledMessage(SseLinkResponse sseLinkResponse) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(sseLinkResponse, "");
        String token = sseLinkResponse.getToken();
        int i4 = Messages_gKt + 77;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return token;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final String FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        if (this.IsEnabledMessage.ToggleMessage() == EnvironmentType.ColorUtilsCompanion) {
            return "https://management-rv-hml.rico.com.br/notifications?authorization=Bearer%20";
        }
        int i4 = WakelockPlusApi + 59;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return "https://management.rico.com.br/notifications?authorization=Bearer%20";
    }

    private final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 49;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.ToggleMessage();
            EnvironmentType environmentType = EnvironmentType.ColorUtilsCompanion;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this.IsEnabledMessage.ToggleMessage() == EnvironmentType.ColorUtilsCompanion) {
            return "https://management-rv-hml.clear.com.br/notifications?authorization=Bearer%20";
        }
        int i3 = Messages_gKt + 95;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return "https://management-rv.clear.com.br/notifications?authorization=Bearer%20";
    }

    private final String ColorUtils() {
        String str;
        int i = 2 % 2;
        if (this.IsEnabledMessage.ToggleMessage() == EnvironmentType.ColorUtilsCompanion) {
            int i2 = Messages_gKt + 19;
            WakelockPlusApi = i2 % 128;
            str = "https://management-rv-hml.xpi.com.br/notifications?authorization=Bearer%20";
            if (i2 % 2 != 0) {
                int i3 = 27 / 0;
            }
        } else {
            str = "https://management-rv.xpi.com.br/notifications?authorization=Bearer%20";
        }
        int i4 = WakelockPlusApi + 107;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SseLinkResponse sseLinkResponse = (SseLinkResponse) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(sseLinkResponse);
        }
        IsEnabledMessage(sseLinkResponse);
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StockPositionSSEStateConnection stockPositionSSEStateConnectionFlutterError = FlutterError(function1, obj);
        int i4 = WakelockPlusApi + 73;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 50 / 0;
        }
        return stockPositionSSEStateConnectionFlutterError;
    }

    private static final StockPositionSSEStateConnection IsEnabledMessageCompanion(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (StockPositionSSEStateConnection) IsEnabledMessage(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 261419261, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -261419259, objArr);
    }

    private static final StockPositionSSEStateConnection ColorUtils(Throwable th) {
        Object[] objArr = {th};
        return (StockPositionSSEStateConnection) IsEnabledMessage(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1941540085, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1941540088, objArr);
    }

    public static /* synthetic */ StockPositionSSEStateConnection IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
        StockPositionSSEStateConnection stockPositionSSEStateConnection = (StockPositionSSEStateConnection) IsEnabledMessage(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 261419261, iIsEnabledMessageCompanion, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -261419259, new Object[]{function1, obj});
        int i4 = Messages_gKt + 43;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return stockPositionSSEStateConnection;
    }

    public static /* synthetic */ StockPositionSSEStateConnection IsEnabledMessageCompanion(StockPositionSSE stockPositionSSE) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 79;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StockPositionSSEStateConnection stockPositionSSEStateConnectionIsEnabledMessage = IsEnabledMessage(stockPositionSSE);
        int i4 = Messages_gKt + 11;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return stockPositionSSEStateConnectionIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ String ColorUtilsCompanion(StockPositionSSERepositoryImpl stockPositionSSERepositoryImpl) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError(stockPositionSSERepositoryImpl);
            obj.hashCode();
            throw null;
        }
        String strFlutterError = FlutterError(stockPositionSSERepositoryImpl);
        int i3 = Messages_gKt + 53;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return strFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ String ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        String strMessages_gKt = Messages_gKt(function1, obj);
        if (i3 != 0) {
            int i4 = 53 / 0;
        }
        return strMessages_gKt;
    }

    public static /* synthetic */ String ColorUtils(SseLinkResponse sseLinkResponse) {
        Object[] objArr = {sseLinkResponse};
        return (String) IsEnabledMessage(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1908127811, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1908127812, objArr);
    }

    public static /* synthetic */ StockPositionSSEStateConnection IsEnabledMessageCompanion(Throwable th) {
        StockPositionSSEStateConnection stockPositionSSEStateConnection;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessageCompanion = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
            stockPositionSSEStateConnection = (StockPositionSSEStateConnection) IsEnabledMessage(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1941540085, iIsEnabledMessageCompanion, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1941540088, new Object[]{th});
            int i3 = 62 / 0;
        } else {
            int iIsEnabledMessageCompanion2 = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
            stockPositionSSEStateConnection = (StockPositionSSEStateConnection) IsEnabledMessage(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1941540085, iIsEnabledMessageCompanion2, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1941540088, new Object[]{th});
        }
        int i4 = Messages_gKt + 23;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return stockPositionSSEStateConnection;
    }

    public static /* synthetic */ StockPositionSSEStateConnection ColorUtilsCompanion(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (StockPositionSSEStateConnection) IsEnabledMessage(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1161092965, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1161092965, objArr);
    }
}
