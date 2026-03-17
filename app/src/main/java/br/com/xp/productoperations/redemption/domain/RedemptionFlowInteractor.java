package br.com.xp.productoperations.redemption.domain;

import br.com.xp.productoperations.acquisition.data.service.model.mapper.InvestmentMapperKt;
import br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse;
import br.com.xp.productoperations.acquisition.domain.model.CreateOrderGenericResponse;
import br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.FundsOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.domain.model.ToIntValueKt;
import br.com.xp.productoperations.acquisition.domain.model.TreasuryOrderRequest;
import br.com.xp.productoperations.acquisition.presentation.treasury.model.DateValid;
import br.com.xp.productoperations.flow.bankSelector.data.IBankSelectorCache;
import br.com.xp.productoperations.redemption.domain.RedemptionFlowContract;
import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemDialogInfoUIModel;
import com.squareup.moshi.Moshi;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 02\u00020\u0001:\u00010B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000e0\u00152\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0018J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u001bJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u001cJ!\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001d0\u00150\u0019H\u0016¢\u0006\u0004\b\u0016\u0010\u001eJA\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020 0\u00150\u00192\u0006\u0010\u0003\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u0014H\u0016¢\u0006\u0004\b!\u0010\"J9\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020$0\u00150\u00192\u0006\u0010\u0003\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010%JA\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020 0\u00150\u00192\u0006\u0010\u0003\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u0014H\u0016¢\u0006\u0004\b!\u0010'J;\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020(0\u00150\u00192\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00142\b\u0010\u0007\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b!\u0010)R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010*R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010+R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010,R\u0014\u0010!\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010-\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010/"}, d2 = {"Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowInteractor;", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IInteractor;", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IRepository;", "p0", "Lbr/com/xp/productoperations/flow/bankSelector/data/IBankSelectorCache;", "p1", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p2", "Lcom/squareup/moshi/Moshi;", "p3", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p4", "<init>", "(Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IRepository;Lbr/com/xp/productoperations/flow/bankSelector/data/IBankSelectorCache;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;Lcom/squareup/moshi/Moshi;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "", "", "ColorUtilsCompanion", "(Ljava/lang/String;)Z", "ColorUtils", "()Ljava/lang/String;", "", "Lkotlin/Pair;", "IsEnabledMessageCompanion", "(ILjava/lang/String;)Lkotlin/Pair;", "(ILjava/lang/String;)Ljava/lang/String;", "Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/presentation/treasury/model/DateValid;", "(Ljava/lang/String;)Lio/reactivex/Single;", "()Z", "Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;", "()Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/BaseOrderResponse;", "IsEnabledMessage", "(Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;Ljava/lang/String;I)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderGenericResponse;", "(Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;Ljava/lang/String;I)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;Lbr/com/xpinc/mobile/commons/session/customer/data/model/Customer;Ljava/lang/String;I)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "(Ljava/lang/String;ILjava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IRepository;", "Lbr/com/xp/productoperations/flow/bankSelector/data/IBankSelectorCache;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "FlutterError", "Lcom/squareup/moshi/Moshi;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RedemptionFlowInteractor implements RedemptionFlowContract.IInteractor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private final RedemptionFlowContract.IRepository ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RemoteConfig IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Moshi IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CustomerCache FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IBankSelectorCache ColorUtilsCompanion;

    public static /* synthetic */ Object FlutterError(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~(i5 | i4);
        int i8 = ~(i4 | i3);
        int i9 = i7 | i8;
        int i10 = ~i5;
        int i11 = ~i4;
        int i12 = (~(i10 | i3)) | (~(i10 | i11)) | (~(i11 | i3));
        int i13 = ~i3;
        int i14 = i12 | (~(i13 | i5 | i4));
        int i15 = (~(i13 | i11)) | i5 | i8;
        int i16 = i5 + i4 + i6 + (1962400304 * i) + (1167700406 * i2);
        int i17 = i16 * i16;
        int i18 = ((i5 * (-1019457937)) - 559939584) + ((-1019457937) * i4) + (2001489518 * i9) + (i14 * (-2001489518)) + ((-2001489518) * i15) + (1274019840 * i6) + ((-1660944384) * i) + ((-325058560) * i2) + (867827712 * i17);
        int i19 = ((i5 * (-1629562239)) - 1134582380) + (i4 * (-1629562239)) + (i9 * (-910)) + (i14 * 910) + (i15 * 910) + (i6 * (-1629561329)) + (i * (-1621399344)) + (i2 * (-873382486)) + (i17 * 1407582208);
        int i20 = i18 + (i19 * i19 * (-1895432192));
        return i20 != 1 ? i20 != 2 ? FlutterError(objArr) : ColorUtilsCompanion(objArr) : ColorUtils(objArr);
    }

    @Inject
    public RedemptionFlowInteractor(RedemptionFlowContract.IRepository iRepository, IBankSelectorCache iBankSelectorCache, RemoteConfig remoteConfig, Moshi moshi, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(iRepository, "");
        Intrinsics.checkNotNullParameter(iBankSelectorCache, "");
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        Intrinsics.checkNotNullParameter(moshi, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.ColorUtils = iRepository;
        this.ColorUtilsCompanion = iBankSelectorCache;
        this.IsEnabledMessageCompanion = remoteConfig;
        this.IsEnabledMessage = moshi;
        this.FlutterError = customerCache;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x013c, code lost:
    
        if ((r2 instanceof java.lang.String) == false) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean ColorUtilsCompanion(java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.redemption.domain.RedemptionFlowInteractor.ColorUtilsCompanion(java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0287 A[Catch: Exception -> 0x02b3, TryCatch #3 {Exception -> 0x02b3, blocks: (B:3:0x000c, B:6:0x0023, B:28:0x00b9, B:32:0x00c8, B:34:0x00dc, B:42:0x0115, B:44:0x011b, B:45:0x0121, B:52:0x0141, B:55:0x014e, B:57:0x0158, B:62:0x016b, B:64:0x017f, B:80:0x01f2, B:83:0x0200, B:85:0x0212, B:99:0x0283, B:101:0x0287, B:103:0x0293, B:108:0x029e, B:86:0x021f, B:88:0x022d, B:90:0x0239, B:91:0x0241, B:93:0x024d, B:98:0x027c, B:66:0x0188, B:68:0x0196, B:70:0x01a2, B:71:0x01aa, B:74:0x01bf, B:79:0x01ea, B:102:0x028c, B:50:0x0134, B:110:0x02a8, B:35:0x00df, B:36:0x00fc, B:37:0x00fd, B:8:0x002d, B:11:0x0042, B:12:0x004a, B:15:0x005f, B:16:0x0067, B:20:0x007e, B:24:0x008f), top: B:123:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x028c A[Catch: Exception -> 0x02b3, TryCatch #3 {Exception -> 0x02b3, blocks: (B:3:0x000c, B:6:0x0023, B:28:0x00b9, B:32:0x00c8, B:34:0x00dc, B:42:0x0115, B:44:0x011b, B:45:0x0121, B:52:0x0141, B:55:0x014e, B:57:0x0158, B:62:0x016b, B:64:0x017f, B:80:0x01f2, B:83:0x0200, B:85:0x0212, B:99:0x0283, B:101:0x0287, B:103:0x0293, B:108:0x029e, B:86:0x021f, B:88:0x022d, B:90:0x0239, B:91:0x0241, B:93:0x024d, B:98:0x027c, B:66:0x0188, B:68:0x0196, B:70:0x01a2, B:71:0x01aa, B:74:0x01bf, B:79:0x01ea, B:102:0x028c, B:50:0x0134, B:110:0x02a8, B:35:0x00df, B:36:0x00fc, B:37:0x00fd, B:8:0x002d, B:11:0x0042, B:12:0x004a, B:15:0x005f, B:16:0x0067, B:20:0x007e, B:24:0x008f), top: B:123:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0212 A[Catch: Exception -> 0x02b3, TryCatch #3 {Exception -> 0x02b3, blocks: (B:3:0x000c, B:6:0x0023, B:28:0x00b9, B:32:0x00c8, B:34:0x00dc, B:42:0x0115, B:44:0x011b, B:45:0x0121, B:52:0x0141, B:55:0x014e, B:57:0x0158, B:62:0x016b, B:64:0x017f, B:80:0x01f2, B:83:0x0200, B:85:0x0212, B:99:0x0283, B:101:0x0287, B:103:0x0293, B:108:0x029e, B:86:0x021f, B:88:0x022d, B:90:0x0239, B:91:0x0241, B:93:0x024d, B:98:0x027c, B:66:0x0188, B:68:0x0196, B:70:0x01a2, B:71:0x01aa, B:74:0x01bf, B:79:0x01ea, B:102:0x028c, B:50:0x0134, B:110:0x02a8, B:35:0x00df, B:36:0x00fc, B:37:0x00fd, B:8:0x002d, B:11:0x0042, B:12:0x004a, B:15:0x005f, B:16:0x0067, B:20:0x007e, B:24:0x008f), top: B:123:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x021f A[Catch: Exception -> 0x02b3, TryCatch #3 {Exception -> 0x02b3, blocks: (B:3:0x000c, B:6:0x0023, B:28:0x00b9, B:32:0x00c8, B:34:0x00dc, B:42:0x0115, B:44:0x011b, B:45:0x0121, B:52:0x0141, B:55:0x014e, B:57:0x0158, B:62:0x016b, B:64:0x017f, B:80:0x01f2, B:83:0x0200, B:85:0x0212, B:99:0x0283, B:101:0x0287, B:103:0x0293, B:108:0x029e, B:86:0x021f, B:88:0x022d, B:90:0x0239, B:91:0x0241, B:93:0x024d, B:98:0x027c, B:66:0x0188, B:68:0x0196, B:70:0x01a2, B:71:0x01aa, B:74:0x01bf, B:79:0x01ea, B:102:0x028c, B:50:0x0134, B:110:0x02a8, B:35:0x00df, B:36:0x00fc, B:37:0x00fd, B:8:0x002d, B:11:0x0042, B:12:0x004a, B:15:0x005f, B:16:0x0067, B:20:0x007e, B:24:0x008f), top: B:123:0x000c }] */
    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlin.Pair<java.lang.Boolean, java.lang.String> IsEnabledMessageCompanion(int r8, java.lang.String r9) {
        /*
            Method dump skipped, instruction units count: 699
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.redemption.domain.RedemptionFlowInteractor.IsEnabledMessageCompanion(int, java.lang.String):kotlin.Pair");
    }

    private static String ColorUtilsCompanion(int p0, String p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 35;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0 ? p0 == 1 : p0 == 1) {
            StringBuilder sb = new StringBuilder("appxpinvestimentos://flutter/solutions/investments_checkout?checkoutType=sell&checkoutProductType=investmentsFunds&isInternalDeeplink=true&endpoint=corporate-ams-mobile/v1/orders/redemption/new?fundId=");
            sb.append(p1);
            return sb.toString();
        }
        int i4 = i2 + 23;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IInteractor
    public final Single<DateValid> ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<DateValid> singleColorUtils = this.ColorUtils.ColorUtils(p0);
        int i4 = ToggleMessageCompanion + 109;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtils;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Object objFromJson;
        int i;
        RedemptionFlowInteractor redemptionFlowInteractor = (RedemptionFlowInteractor) objArr[0];
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 7;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        RemoteConfig remoteConfig = redemptionFlowInteractor.IsEnabledMessageCompanion;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        boolean zBooleanValue = true;
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("redemption_funds_show_banks_account"));
        } else {
            if (!(!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE)))) {
                remoteConfig.IsEnabledMessageCompanion().getLong("redemption_funds_show_banks_account");
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getDouble("redemption_funds_show_banks_account");
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                remoteConfig.IsEnabledMessageCompanion().getString("redemption_funds_show_banks_account");
            } else {
                try {
                    String string = remoteConfig.IsEnabledMessageCompanion().getString("redemption_funds_show_banks_account");
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
                } catch (Exception unused) {
                    objFromJson = null;
                }
            }
            objFromJson = null;
        }
        Boolean bool = (Boolean) objFromJson;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
            i = ToggleMessage + 41;
        } else {
            i = ToggleMessage + 31;
        }
        ToggleMessageCompanion = i % 128;
        int i5 = i % 2;
        return Boolean.valueOf(zBooleanValue);
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IInteractor
    public final Single<Pair<Boolean, Customer>> IsEnabledMessageCompanion() {
        Single<Pair<Boolean, Customer>> singleJust;
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Customer customerColorUtils = this.FlutterError.ColorUtils();
        if (customerColorUtils != null) {
            singleJust = Single.just(new Pair(Boolean.TRUE, customerColorUtils));
            Intrinsics.checkNotNull(singleJust);
        } else {
            singleJust = Single.just(new Pair(Boolean.FALSE, new Customer("", "", "", 0, 0, null, null, null, null, 0, false, false, null, null, 0, null, null, null, false, false, null, null, null, null, null, null, null, 134217696, null)));
            Intrinsics.checkNotNull(singleJust);
        }
        int i4 = ToggleMessage + 101;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleJust;
        }
        throw null;
    }

    private static final Pair IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i4 = ToggleMessage + 47;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pair;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IInteractor
    public final Single<Pair<Integer, BaseOrderResponse>> IsEnabledMessage(FundsOrderRequest p0, Customer p1, String p2, int p3) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        p0.setRequesterLogin(p1.getAccount());
        Single<Response<BaseOrderResponse>> singleIsEnabledMessage = this.ColorUtils.IsEnabledMessage(p0, p2, p3);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.redemption.domain.RedemptionFlowInteractor$$ExternalSyntheticLambda6
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 75;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                RedemptionFlowInteractor redemptionFlowInteractor = this.ColorUtils;
                Response response = (Response) obj;
                if (i4 == 0) {
                    return RedemptionFlowInteractor.$r8$lambda$xR1oAuGxaJcZtGR_lc_NQLlGOuw(redemptionFlowInteractor, response);
                }
                Pair pair$r8$lambda$xR1oAuGxaJcZtGR_lc_NQLlGOuw = RedemptionFlowInteractor.$r8$lambda$xR1oAuGxaJcZtGR_lc_NQLlGOuw(redemptionFlowInteractor, response);
                int i5 = 73 / 0;
                return pair$r8$lambda$xR1oAuGxaJcZtGR_lc_NQLlGOuw;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xp.productoperations.redemption.domain.RedemptionFlowInteractor$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 75;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Pair pair$r8$lambda$YAeOS1r2XIY0uE5OJ1nK5BTStqI = RedemptionFlowInteractor.$r8$lambda$YAeOS1r2XIY0uE5OJ1nK5BTStqI(function1, obj);
                int i5 = ColorUtilsCompanion + 3;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return pair$r8$lambda$YAeOS1r2XIY0uE5OJ1nK5BTStqI;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ToggleMessage + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Pair FlutterError(RedemptionFlowInteractor redemptionFlowInteractor, Response response) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(redemptionFlowInteractor, "");
        Intrinsics.checkNotNullParameter(response, "");
        Pair<Integer, BaseOrderResponse> pairIsEnabledMessageCompanion = InvestmentMapperKt.IsEnabledMessageCompanion(response, redemptionFlowInteractor.IsEnabledMessage);
        int i4 = ToggleMessage + 119;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return pairIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Pair FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Pair) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IInteractor
    public final Single<Pair<Integer, CreateOrderGenericResponse>> IsEnabledMessageCompanion(TreasuryOrderRequest p0, String p1, int p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Single<Response<CreateOrderGenericResponse>> singleFlutterError = this.ColorUtils.FlutterError(p0, p1, p2);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.redemption.domain.RedemptionFlowInteractor$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 85;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Pair pair$r8$lambda$iMzNK9vm6JLf8OSmpfSECDK4JuM = RedemptionFlowInteractor.$r8$lambda$iMzNK9vm6JLf8OSmpfSECDK4JuM((Response) obj);
                int i5 = ColorUtils + 11;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return pair$r8$lambda$iMzNK9vm6JLf8OSmpfSECDK4JuM;
                }
                throw null;
            }
        };
        Single map = singleFlutterError.map(new Function() { // from class: br.com.xp.productoperations.redemption.domain.RedemptionFlowInteractor$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 37;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return RedemptionFlowInteractor.$r8$lambda$xfv36Xm3h1NsP_2mzKANtK7afUc(function12, obj);
                }
                RedemptionFlowInteractor.$r8$lambda$xfv36Xm3h1NsP_2mzKANtK7afUc(function12, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ToggleMessage + 73;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        throw null;
    }

    private static final Pair FlutterError(Response response) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(response, "");
            InvestmentMapperKt.IsEnabledMessage(response);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(response, "");
        Pair<Integer, CreateOrderGenericResponse> pairIsEnabledMessage = InvestmentMapperKt.IsEnabledMessage(response);
        int i3 = ToggleMessageCompanion + 115;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return pairIsEnabledMessage;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final RedemptionFlowInteractor redemptionFlowInteractor = (RedemptionFlowInteractor) objArr[0];
        FixedIncomeOrderRequest fixedIncomeOrderRequest = (FixedIncomeOrderRequest) objArr[1];
        Customer customer = (Customer) objArr[2];
        String str = (String) objArr[3];
        int iIntValue = ((Number) objArr[4]).intValue();
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeOrderRequest, "");
        Intrinsics.checkNotNullParameter(customer, "");
        Intrinsics.checkNotNullParameter(str, "");
        Single<Response<BaseOrderResponse>> singleColorUtils = redemptionFlowInteractor.ColorUtils.ColorUtils(fixedIncomeOrderRequest, customer, str, iIntValue);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.redemption.domain.RedemptionFlowInteractor$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 43;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Pair pair$r8$lambda$2rpVySmogpJbP2SmazB_dUPCcCY = RedemptionFlowInteractor.$r8$lambda$2rpVySmogpJbP2SmazB_dUPCcCY(this.ColorUtils, (Response) obj);
                int i5 = ColorUtilsCompanion + 21;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return pair$r8$lambda$2rpVySmogpJbP2SmazB_dUPCcCY;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        SingleSource map = singleColorUtils.map(new Function() { // from class: br.com.xp.productoperations.redemption.domain.RedemptionFlowInteractor$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 69;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Pair pairM314$r8$lambda$d88V3O_Wm4UuYYY8zZxEfF39qE = RedemptionFlowInteractor.m314$r8$lambda$d88V3O_Wm4UuYYY8zZxEfF39qE(function1, obj);
                if (i4 != 0) {
                    int i5 = 69 / 0;
                }
                return pairM314$r8$lambda$d88V3O_Wm4UuYYY8zZxEfF39qE;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ToggleMessageCompanion + 19;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        throw null;
    }

    private static final Pair IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 35;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Pair) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i3 = 74 / 0;
        return pair;
    }

    private static final Pair IsEnabledMessage(RedemptionFlowInteractor redemptionFlowInteractor, Response response) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(redemptionFlowInteractor, "");
        Intrinsics.checkNotNullParameter(response, "");
        Pair<Integer, BaseOrderResponse> pairIsEnabledMessageCompanion = InvestmentMapperKt.IsEnabledMessageCompanion(response, redemptionFlowInteractor.IsEnabledMessage);
        int i4 = ToggleMessageCompanion + 39;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return pairIsEnabledMessageCompanion;
    }

    private static final Pair ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 87;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i4 = ToggleMessage + 75;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pair;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IInteractor
    public final Single<Pair<Integer, OrderProductValidation>> IsEnabledMessage(String p0, int p1, String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<OrderProductValidation>> singleFlutterError = this.ColorUtils.FlutterError(p0, p1, p2);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.redemption.domain.RedemptionFlowInteractor$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 85;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Pair pair$r8$lambda$DWNKtNbidp_wKo4aYf2j7pU2VVM = RedemptionFlowInteractor.$r8$lambda$DWNKtNbidp_wKo4aYf2j7pU2VVM(this.IsEnabledMessage, (Response) obj);
                int i5 = ColorUtils + 61;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return pair$r8$lambda$DWNKtNbidp_wKo4aYf2j7pU2VVM;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single map = singleFlutterError.map(new Function() { // from class: br.com.xp.productoperations.redemption.domain.RedemptionFlowInteractor$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 97;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Pair pair$r8$lambda$gfmpWnJLOYZzq5EjpClFEzTwBX0 = RedemptionFlowInteractor.$r8$lambda$gfmpWnJLOYZzq5EjpClFEzTwBX0(function1, obj);
                int i5 = FlutterError + 105;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return pair$r8$lambda$gfmpWnJLOYZzq5EjpClFEzTwBX0;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ToggleMessage + 53;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 73 / 0;
        }
        return map;
    }

    private static final Pair IsEnabledMessageCompanion(RedemptionFlowInteractor redemptionFlowInteractor, Response response) {
        boolean zBooleanValue;
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        ToggleMessageCompanion = i2 % 128;
        Object objFromJson = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(redemptionFlowInteractor, "");
            Intrinsics.checkNotNullParameter(response, "");
            RemoteConfig remoteConfig = redemptionFlowInteractor.IsEnabledMessageCompanion;
            Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(Boolean.class), Reflection.getOrCreateKotlinClass(Boolean.TYPE));
            objFromJson.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(redemptionFlowInteractor, "");
        Intrinsics.checkNotNullParameter(response, "");
        RemoteConfig remoteConfig2 = redemptionFlowInteractor.IsEnabledMessageCompanion;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            objFromJson = Boolean.valueOf(remoteConfig2.IsEnabledMessageCompanion().getBoolean("is_force_truncate_redemption_validation_enabled"));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            int i3 = ToggleMessageCompanion + 39;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            remoteConfig2.IsEnabledMessageCompanion().getLong("is_force_truncate_redemption_validation_enabled");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            remoteConfig2.IsEnabledMessageCompanion().getDouble("is_force_truncate_redemption_validation_enabled");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
            int i5 = ToggleMessageCompanion + 27;
            ToggleMessage = i5 % 128;
            if (i5 % 2 != 0) {
                remoteConfig2.IsEnabledMessageCompanion().getString("is_force_truncate_redemption_validation_enabled");
                objFromJson.hashCode();
                throw null;
            }
            remoteConfig2.IsEnabledMessageCompanion().getString("is_force_truncate_redemption_validation_enabled");
        } else {
            try {
                String string = remoteConfig2.IsEnabledMessageCompanion().getString("is_force_truncate_redemption_validation_enabled");
                Intrinsics.checkNotNullExpressionValue(string, "");
                objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
            } catch (Exception unused) {
            }
        }
        Boolean bool = (Boolean) objFromJson;
        if (bool != null) {
            int i6 = ToggleMessageCompanion + 79;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Pair<Integer, OrderProductValidation> pairColorUtilsCompanion = ToIntValueKt.ColorUtilsCompanion(response, zBooleanValue);
        redemptionFlowInteractor.ColorUtilsCompanion.ColorUtils(pairColorUtilsCompanion.getSecond().getValidations().getBankAccounts());
        return pairColorUtilsCompanion;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowInteractor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        RedemptionFlowInteractor redemptionFlowInteractor = (RedemptionFlowInteractor) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        RemoteConfig remoteConfig = redemptionFlowInteractor.IsEnabledMessageCompanion;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
        Object objFromJson = null;
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            remoteConfig.IsEnabledMessageCompanion().getBoolean("funds_deflector_variant");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            remoteConfig.IsEnabledMessageCompanion().getLong("funds_deflector_variant");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            remoteConfig.IsEnabledMessageCompanion().getDouble("funds_deflector_variant");
        } else if (!(!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class)))) {
            int i4 = ToggleMessage + 119;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            String string = remoteConfig.IsEnabledMessageCompanion().getString("funds_deflector_variant");
            if (string instanceof String) {
                objFromJson = string;
            }
        } else {
            try {
                String string2 = remoteConfig.IsEnabledMessageCompanion().getString("funds_deflector_variant");
                Intrinsics.checkNotNullExpressionValue(string2, "");
                objFromJson = MoshiUtilsKt.FlutterError().adapter(String.class).lenient().fromJson(string2);
                int i6 = ToggleMessage + 97;
                ToggleMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
            } catch (Exception unused) {
            }
        }
        return (String) objFromJson;
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IInteractor
    public final boolean ColorUtilsCompanion() {
        return ((Boolean) FlutterError(new Object[]{this}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 439044858, -439044856, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion())).booleanValue();
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IInteractor
    public final String ColorUtils() {
        return (String) FlutterError(new Object[]{this}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 1325993196, -1325993196, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IInteractor
    public final Single<Pair<Integer, BaseOrderResponse>> IsEnabledMessage(FixedIncomeOrderRequest p0, Customer p1, String p2, int p3) {
        return (Single) FlutterError(new Object[]{this, p0, p1, p2, Integer.valueOf(p3)}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), -1775008536, 1775008537, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }

    static {
        int i = Messages_gKt + 103;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Pair $r8$lambda$xfv36Xm3h1NsP_2mzKANtK7afUc(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair pairFlutterError = FlutterError(function1, obj);
        int i4 = ToggleMessageCompanion + 19;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 6 / 0;
        }
        return pairFlutterError;
    }

    public static /* synthetic */ Pair $r8$lambda$xR1oAuGxaJcZtGR_lc_NQLlGOuw(RedemptionFlowInteractor redemptionFlowInteractor, Response response) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair pairFlutterError = FlutterError(redemptionFlowInteractor, response);
        int i4 = ToggleMessageCompanion + 25;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return pairFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Pair $r8$lambda$iMzNK9vm6JLf8OSmpfSECDK4JuM(Response response) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair pairFlutterError = FlutterError(response);
        int i4 = ToggleMessageCompanion + 45;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return pairFlutterError;
    }

    public static /* synthetic */ Pair $r8$lambda$gfmpWnJLOYZzq5EjpClFEzTwBX0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Pair pairColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = ToggleMessage + 61;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pairColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$d88V3O_Wm4UuYY-Y8zZxEfF39qE, reason: not valid java name */
    public static /* synthetic */ Pair m314$r8$lambda$d88V3O_Wm4UuYYY8zZxEfF39qE(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 89;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(function1, obj);
        }
        IsEnabledMessageCompanion(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Pair $r8$lambda$YAeOS1r2XIY0uE5OJ1nK5BTStqI(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Pair pairIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = ToggleMessage + 87;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return pairIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Pair $r8$lambda$DWNKtNbidp_wKo4aYf2j7pU2VVM(RedemptionFlowInteractor redemptionFlowInteractor, Response response) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair pairIsEnabledMessageCompanion = IsEnabledMessageCompanion(redemptionFlowInteractor, response);
        int i4 = ToggleMessageCompanion + 71;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 24 / 0;
        }
        return pairIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Pair $r8$lambda$2rpVySmogpJbP2SmazB_dUPCcCY(RedemptionFlowInteractor redemptionFlowInteractor, Response response) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 69;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(redemptionFlowInteractor, response);
        }
        IsEnabledMessage(redemptionFlowInteractor, response);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
