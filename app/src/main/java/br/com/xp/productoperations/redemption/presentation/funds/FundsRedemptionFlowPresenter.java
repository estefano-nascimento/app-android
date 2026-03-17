package br.com.xp.productoperations.redemption.presentation.funds;

import br.com.xp.components.keyboard.model.Key;
import br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse;
import br.com.xp.productoperations.acquisition.domain.model.FooterInfo;
import br.com.xp.productoperations.acquisition.domain.model.FundsOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidationKt;
import br.com.xp.productoperations.acquisition.domain.model.RedemptionInformative;
import br.com.xp.productoperations.flow.summary.InvestmentSummary;
import br.com.xp.productoperations.redemption.data.model.BankAccount;
import br.com.xp.productoperations.redemption.domain.RedemptionFlowContract;
import br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter;
import br.com.xp.productoperations.success.domain.model.EventStatus;
import br.com.xp.productoperations.success.domain.model.SuccessViewInfo;
import br.com.xp.productoperations.success.presentation.ProductOperationEnum;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xpinc.mobile.commons.analytics.AnalyticsCache;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.android.gms.analytics.ecommerce.Promotion;
import io.reactivex.Maybe;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 O2\u00020\u0001:\u0001OBq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0007\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010*\u001a\u00020+H\u0016J\u0018\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020'2\u0006\u0010.\u001a\u00020/H\u0016J\u0010\u00100\u001a\u00020+2\u0006\u0010&\u001a\u00020'H\u0016J\u0014\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070202H\u0002J\u0018\u00108\u001a\u00020+2\u0006\u00103\u001a\u00020\u00072\u0006\u00109\u001a\u000207H\u0016J\u0010\u0010:\u001a\u00020+2\u0006\u0010;\u001a\u000205H\u0016J\u0014\u0010<\u001a\u00020+2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010>H\u0002J\u0014\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0007020@H\u0002J\b\u0010A\u001a\u00020+H\u0016J%\u0010B\u001a\u00020+2\u0016\u0010C\u001a\u0012\u0012\u0004\u0012\u00020E0Fj\b\u0012\u0004\u0012\u00020E`DH\u0016¢\u0006\u0002\u0010GJ%\u0010H\u001a\u00020+2\u0016\u0010C\u001a\u0012\u0012\u0004\u0012\u00020E0Fj\b\u0012\u0004\u0012\u00020E`DH\u0016¢\u0006\u0002\u0010GJ\b\u0010I\u001a\u00020\u0007H\u0016J(\u0010J\u001a\u00020+2\u0006\u0010K\u001a\u00020L2\u0006\u00109\u001a\u0002072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\"\u0010M\u001a\u00020+2\u0006\u0010K\u001a\u00020L2\u0006\u00109\u001a\u0002072\b\u0010N\u001a\u0004\u0018\u00010\u0007H\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001d\"\u0004\b$\u0010%R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006P"}, d2 = {"Lbr/com/xp/productoperations/redemption/presentation/funds/FundsRedemptionFlowPresenter;", "Lbr/com/xp/productoperations/redemption/presentation/BaseRedemptionPresenter;", Promotion.ACTION_VIEW, "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IView;", "productValidation", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "investmentName", "", "interactor", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IInteractor;", "mainScheduler", "Lio/reactivex/Scheduler;", "ioScheduler", "scheduledDate", "defaultFormat", "Ljava/text/SimpleDateFormat;", "brazilianFormat", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "analyticsCache", "Lbr/com/xpinc/mobile/commons/analytics/AnalyticsCache;", "assetId", "productType", "", "<init>", "(Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IView;Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;Ljava/lang/String;Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Ljava/lang/String;Ljava/text/SimpleDateFormat;Ljava/text/SimpleDateFormat;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/mobile/commons/analytics/AnalyticsCache;Ljava/lang/String;I)V", "getView", "()Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IView;", "getInvestmentName", "()Ljava/lang/String;", "getInteractor", "()Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IInteractor;", "getMainScheduler", "()Lio/reactivex/Scheduler;", "getIoScheduler", "getScheduledDate", "setScheduledDate", "(Ljava/lang/String;)V", "selectedValue", "", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "init", "", "validateNewValue", "newVal", "observer", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;", "onValueSelected", "createFooterInfo", "", "selectedDate", "selectedBank", "Lbr/com/xp/productoperations/redemption/data/model/BankAccount;", "isScheduled", "", "onDateSelected", "scheduled", "onBankSelected", "bank", "showApplicationSummary", "bankAccountInformation", "Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionInformative;", "createSummaryOrder", "", "onSummaryContinue", "onSignatureKeyInserted", "signatureKeys", "Lkotlin/collections/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "Ljava/util/ArrayList;", "(Ljava/util/ArrayList;)V", "createRequestObject", "validateOperationType", "doRequest", "order", "Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "onCreateOrderSuccess", "orderResponse", "Companion", "productoperations_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FundsRedemptionFlowPresenter extends BaseRedemptionPresenter {
    public static final Companion ColorUtils;
    private static int ICustomTabsCallback = 0;
    private static int ICustomTabsCallbackStub = 1;
    private static int ICustomTabsCallback_Parcel = 1;
    private static int ICustomTabsServiceDefault;
    private final OrderProductValidation ArtificialStackFrames;
    private final String ColorUtilsCompanion;
    private final RedemptionFlowContract.IView CoroutineDebuggingKt;
    private final AnalyticsCache FlutterError;
    private String ICustomTabsCallbackDefault;
    public String IsEnabledMessage;
    private final SimpleDateFormat IsEnabledMessageCompanion;
    private final CompositeDisposable Messages_gKt;
    private final Scheduler ToggleMessage;
    private final RedemptionFlowContract.IInteractor ToggleMessageCompanion;
    private final SimpleDateFormat WakelockPlusApi;
    private boolean WakelockPlusApiCodec;
    private final String WakelockPlusApiCompanion;
    private final int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final IReporter WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Scheduler WakelockPlusApiCompanioncodec2;
    private double _BOUNDARY;
    private BankAccount _CREATION;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~((~i3) | i);
        int i8 = ~i5;
        int i9 = i7 | (~(i8 | i));
        int i10 = ~i;
        int i11 = ~(i10 | i8);
        int i12 = ~(i10 | i3);
        int i13 = (~(i8 | i3)) | i11 | i12;
        int i14 = (~(i5 | i10)) | i12;
        int i15 = i3 + i + i6 + (1039959776 * i4) + ((-2046201414) * i2);
        int i16 = i15 * i15;
        int i17 = ((357140864 * i3) - 8388608) + ((-1785926397) * i) + ((-2146011519) * i9) + (i13 * 2146011519) + (2146011519 * i14) + ((-1788870656) * i6) + ((-201326592) * i4) + ((-406847488) * i2) + (529399808 * i16);
        int i18 = ((i3 * 868240256) - 1765242424) + (i * 868238279) + (i9 * (-659)) + (i13 * 659) + (i14 * 659) + (i6 * 868239597) + (i4 * 817356128) + (i2 * 406493490) + (i16 * 645267456);
        int i19 = i17 + (i18 * i18 * 681705472);
        if (i19 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i19 == 2) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i19 != 3) {
            return i19 != 4 ? IsEnabledMessage(objArr) : ColorUtils(objArr);
        }
        FundsRedemptionFlowPresenter fundsRedemptionFlowPresenter = (FundsRedemptionFlowPresenter) objArr[0];
        int i20 = 2 % 2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Valor do resgate*", KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(fundsRedemptionFlowPresenter._BOUNDARY))}));
        int i21 = ICustomTabsCallback + 101;
        ICustomTabsCallback_Parcel = i21 % 128;
        int i22 = i21 % 2;
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FundsRedemptionFlowPresenter(RedemptionFlowContract.IView iView, OrderProductValidation orderProductValidation, String str, RedemptionFlowContract.IInteractor iInteractor, Scheduler scheduler, Scheduler scheduler2, String str2, SimpleDateFormat simpleDateFormat, SimpleDateFormat simpleDateFormat2, IReporter iReporter, AnalyticsCache analyticsCache, String str3, int i) {
        super(iView, str, orderProductValidation);
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(orderProductValidation, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(simpleDateFormat, "");
        Intrinsics.checkNotNullParameter(simpleDateFormat2, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(analyticsCache, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.CoroutineDebuggingKt = iView;
        this.ArtificialStackFrames = orderProductValidation;
        this.WakelockPlusApiCompanion = str;
        this.ToggleMessageCompanion = iInteractor;
        this.WakelockPlusApiCompanioncodec2 = scheduler;
        this.ToggleMessage = scheduler2;
        this.IsEnabledMessage = str2;
        this.WakelockPlusApi = simpleDateFormat;
        this.IsEnabledMessageCompanion = simpleDateFormat2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = iReporter;
        this.FlutterError = analyticsCache;
        this.ColorUtilsCompanion = str3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i;
        this.Messages_gKt = new CompositeDisposable();
        this.ICustomTabsCallbackDefault = "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0070, code lost:
    
        if (r0.after(java.util.Calendar.getInstance().getTime()) != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0072, code lost:
    
        r10.IsEnabledMessage = r10.IsEnabledMessageCompanion.format(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x007a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x007b, code lost:
    
        r10.IsEnabledMessage = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x007e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x005b, code lost:
    
        if (r0.after(java.util.Calendar.getInstance().getTime()) != false) goto L11;
     */
    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion() throws java.text.ParseException {
        /*
            r10 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.redemption.presentation.funds.FundsRedemptionFlowPresenter.ICustomTabsCallback_Parcel
            int r1 = r1 + 65
            int r2 = r1 % 128
            br.com.xp.productoperations.redemption.presentation.funds.FundsRedemptionFlowPresenter.ICustomTabsCallback = r2
            int r1 = r1 % r0
            br.com.xp.productoperations.redemption.domain.RedemptionFlowContract$IView r2 = r10.ToggleMessage()
            br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation r3 = r10.ArtificialStackFrames
            br.com.xp.productoperations.acquisition.domain.model.Validations r1 = r3.getValidations()
            java.lang.Double r1 = r1.getTotalRedemption()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            double r4 = r1.doubleValue()
            br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation r1 = r10.ArtificialStackFrames
            br.com.xp.productoperations.acquisition.domain.model.Validations r1 = r1.getValidations()
            java.lang.Double r1 = r1.getTotalRedemption()
            double r8 = r1.doubleValue()
            java.lang.String r6 = "*Os valores demonstrados são uma projeção com base na última cota processada. Informamos que os valores podem sofrer alterações em função da variação do valor da cota na data de cotização."
            java.lang.String r7 = "Valor do resgate"
            r2.ColorUtils(r3, r4, r6, r7, r8)
            java.lang.String r1 = r10.IsEnabledMessage
            if (r1 == 0) goto L7e
            int r2 = br.com.xp.productoperations.redemption.presentation.funds.FundsRedemptionFlowPresenter.ICustomTabsCallback
            int r2 = r2 + 75
            int r3 = r2 % 128
            br.com.xp.productoperations.redemption.presentation.funds.FundsRedemptionFlowPresenter.ICustomTabsCallback_Parcel = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L5e
            java.text.SimpleDateFormat r0 = r10.WakelockPlusApi
            java.util.Date r0 = r0.parse(r1)
            java.util.Calendar r1 = java.util.Calendar.getInstance()
            java.util.Date r1 = r1.getTime()
            boolean r1 = r0.after(r1)
            r2 = 91
            int r2 = r2 / 0
            if (r1 == 0) goto L7b
            goto L72
        L5e:
            java.text.SimpleDateFormat r0 = r10.WakelockPlusApi
            java.util.Date r0 = r0.parse(r1)
            java.util.Calendar r1 = java.util.Calendar.getInstance()
            java.util.Date r1 = r1.getTime()
            boolean r1 = r0.after(r1)
            if (r1 == 0) goto L7b
        L72:
            java.text.SimpleDateFormat r1 = r10.IsEnabledMessageCompanion
            java.lang.String r0 = r1.format(r0)
            r10.IsEnabledMessage = r0
            return
        L7b:
            r0 = 0
            r10.IsEnabledMessage = r0
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.redemption.presentation.funds.FundsRedemptionFlowPresenter.IsEnabledMessageCompanion():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010f  */
    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(double r19, br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener r21) {
        /*
            Method dump skipped, instruction units count: 486
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.redemption.presentation.funds.FundsRedemptionFlowPresenter.FlutterError(double, br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener):void");
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void IsEnabledMessage(double d) {
        int i = 2 % 2;
        this._BOUNDARY = d;
        int iIsEnabledMessageCompanion = TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion();
        ToggleMessage().ColorUtils(new FooterInfo((List) ColorUtils(-1095616771, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 1095616774, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, new Object[]{this}, iIsEnabledMessageCompanion2)), 3, this.IsEnabledMessage, "Resumo do resgate");
        int i2 = ICustomTabsCallback + 121;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        FundsRedemptionFlowPresenter fundsRedemptionFlowPresenter = (FundsRedemptionFlowPresenter) objArr[0];
        String str = (String) objArr[1];
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 103;
        ICustomTabsCallback = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            fundsRedemptionFlowPresenter.ICustomTabsCallbackDefault = str;
            fundsRedemptionFlowPresenter.WakelockPlusApiCodec = zBooleanValue;
            fundsRedemptionFlowPresenter.ToggleMessageCompanion.ColorUtilsCompanion();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        fundsRedemptionFlowPresenter.ICustomTabsCallbackDefault = str;
        fundsRedemptionFlowPresenter.WakelockPlusApiCodec = zBooleanValue;
        if (!fundsRedemptionFlowPresenter.ToggleMessageCompanion.ColorUtilsCompanion()) {
            IsEnabledMessageCompanion(fundsRedemptionFlowPresenter);
            return null;
        }
        int i3 = ICustomTabsCallback_Parcel + 15;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        fundsRedemptionFlowPresenter.ToggleMessage().ColorUtilsCompanion();
        int i5 = ICustomTabsCallback + 9;
        ICustomTabsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void ColorUtilsCompanion(BankAccount bankAccount) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 53;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bankAccount, "");
        this._CREATION = bankAccount;
        IsEnabledMessage(bankAccount.getBankAccountInformation());
        int i4 = ICustomTabsCallback + 39;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(FundsRedemptionFlowPresenter fundsRedemptionFlowPresenter) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 65;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        fundsRedemptionFlowPresenter.IsEnabledMessage((RedemptionInformative) null);
        if (i3 == 0) {
            throw null;
        }
    }

    private final void IsEnabledMessage(RedemptionInformative redemptionInformative) {
        int i = 2 % 2;
        RedemptionFlowContract.IView.DefaultImpls.IsEnabledMessageCompanion$default(ToggleMessage(), new InvestmentSummary(WakelockPlusApiCompanion()), "Resumo do Resgate", null, redemptionInformative, 4, null);
        int i2 = ICustomTabsCallback_Parcel + 45;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
    }

    private final List<List<String>> WakelockPlusApiCompanion() {
        List listListOf;
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        String strIsEnabledMessage = IsEnabledMessage();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("Ativo");
        arrayList2.add(strIsEnabledMessage);
        arrayList.add(arrayList2);
        arrayList.addAll(this.ArtificialStackFrames.getPlusData());
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Valor do resgate*", KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(this._BOUNDARY))}));
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Data do resgate", this.ICustomTabsCallbackDefault}));
        BankAccount bankAccount = this._CREATION;
        if (bankAccount != null) {
            int i2 = ICustomTabsCallback + 87;
            ICustomTabsCallback_Parcel = i2 % 128;
            int i3 = i2 % 2;
            String accountFullName = bankAccount.getAccountFullName();
            if (i3 == 0) {
                String[] strArr = new String[5];
                strArr[0] = "Banco selecionado";
                strArr[0] = accountFullName;
                listListOf = CollectionsKt.listOf((Object[]) strArr);
            } else {
                listListOf = CollectionsKt.listOf((Object[]) new String[]{"Banco selecionado", accountFullName});
            }
            arrayList.add(listListOf);
        }
        return arrayList;
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 97;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage().ColorUtils();
        int i4 = ICustomTabsCallback_Parcel + 111;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 85 / 0;
        }
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void FlutterError(ArrayList<Key> arrayList) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 29;
        ICustomTabsCallback = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(arrayList, "");
            ColorUtilsCompanion(arrayList);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(arrayList, "");
        ColorUtilsCompanion(arrayList);
        int i3 = ICustomTabsCallback_Parcel + 73;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        FundsRedemptionFlowPresenter fundsRedemptionFlowPresenter = (FundsRedemptionFlowPresenter) objArr[0];
        ArrayList arrayList = (ArrayList) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(arrayList, "");
        String str = fundsRedemptionFlowPresenter.WakelockPlusApiCodec ? fundsRedemptionFlowPresenter.ICustomTabsCallbackDefault : null;
        FundsOrderRequest fundsOrder = fundsRedemptionFlowPresenter.ArtificialStackFrames.getFundsOrder();
        if (fundsOrder != null) {
            fundsOrder.setValue(Double.valueOf(fundsRedemptionFlowPresenter._BOUNDARY));
        }
        FundsOrderRequest fundsOrder2 = fundsRedemptionFlowPresenter.ArtificialStackFrames.getFundsOrder();
        if (fundsOrder2 != null) {
            int i2 = ICustomTabsCallback + 109;
            ICustomTabsCallback_Parcel = i2 % 128;
            int i3 = i2 % 2;
            fundsOrder2.setScheduleDate(str != null ? KotlinExtensionsKt.ToggleMessage(str) : null);
        }
        FundsOrderRequest fundsOrder3 = fundsRedemptionFlowPresenter.ArtificialStackFrames.getFundsOrder();
        if (fundsOrder3 != null) {
            int i4 = ICustomTabsCallback + 19;
            ICustomTabsCallback_Parcel = i4 % 128;
            int i5 = i4 % 2;
            fundsOrder3.setOperationType(fundsRedemptionFlowPresenter.Messages_gKt());
        }
        FundsOrderRequest fundsOrder4 = fundsRedemptionFlowPresenter.ArtificialStackFrames.getFundsOrder();
        if (fundsOrder4 != null) {
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                int i6 = ICustomTabsCallback + 89;
                ICustomTabsCallback_Parcel = i6 % 128;
                int i7 = i6 % 2;
                arrayList3.add(((Key) it.next()).getId());
            }
            fundsOrder4.setSignatureKeys(arrayList3);
        }
        FundsOrderRequest fundsOrder5 = fundsRedemptionFlowPresenter.ArtificialStackFrames.getFundsOrder();
        if (fundsOrder5 != null) {
            int i8 = ICustomTabsCallback + 119;
            ICustomTabsCallback_Parcel = i8 % 128;
            if (i8 % 2 == 0) {
                fundsOrder5.setOrderTrackId(fundsRedemptionFlowPresenter.WakelockPlusApi().getOrderTrackId());
                int i9 = 48 / 0;
            } else {
                fundsOrder5.setOrderTrackId(fundsRedemptionFlowPresenter.WakelockPlusApi().getOrderTrackId());
            }
        }
        FundsOrderRequest fundsOrder6 = fundsRedemptionFlowPresenter.ArtificialStackFrames.getFundsOrder();
        if (fundsOrder6 != null) {
            BankAccount bankAccount = fundsRedemptionFlowPresenter._CREATION;
            fundsOrder6.setRedemptionAccount(bankAccount != null ? bankAccount.toRedemptionAccount() : null);
        }
        RedemptionFlowContract.IView iViewToggleMessage = fundsRedemptionFlowPresenter.ToggleMessage();
        FundsOrderRequest fundsOrder7 = fundsRedemptionFlowPresenter.ArtificialStackFrames.getFundsOrder();
        Intrinsics.checkNotNull(fundsOrder7);
        iViewToggleMessage.ColorUtilsCompanion(fundsOrder7, fundsRedemptionFlowPresenter.WakelockPlusApiCodec);
        return null;
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter
    public final String Messages_gKt() {
        String str;
        int i = 2 % 2;
        if (Intrinsics.areEqual(this._BOUNDARY, this.ArtificialStackFrames.getValidations().getTotalRedemption())) {
            int i2 = ICustomTabsCallback_Parcel + 5;
            ICustomTabsCallback = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            str = "T";
        } else {
            str = CoreConstants.Wrapper.Type.REACT_NATIVE;
        }
        int i3 = ICustomTabsCallback_Parcel + 5;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void IsEnabledMessageCompanion(final FundsOrderRequest fundsOrderRequest, final boolean z, final String str, final int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(fundsOrderRequest, "");
        Intrinsics.checkNotNullParameter(str, "");
        CompositeDisposable compositeDisposable = this.Messages_gKt;
        Single<Pair<Boolean, Customer>> singleIsEnabledMessageCompanion = this.ToggleMessageCompanion.IsEnabledMessageCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.redemption.presentation.funds.FundsRedemptionFlowPresenter$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 63;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                boolean z$r8$lambda$O0ZFpMR_gOBJvfHFZV5PPCIhQP4 = FundsRedemptionFlowPresenter.$r8$lambda$O0ZFpMR_gOBJvfHFZV5PPCIhQP4((Pair) obj);
                if (i5 != 0) {
                    Boolean.valueOf(z$r8$lambda$O0ZFpMR_gOBJvfHFZV5PPCIhQP4);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Boolean boolValueOf = Boolean.valueOf(z$r8$lambda$O0ZFpMR_gOBJvfHFZV5PPCIhQP4);
                int i6 = ColorUtilsCompanion + 3;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return boolValueOf;
            }
        };
        Maybe<Pair<Boolean, Customer>> maybeFilter = singleIsEnabledMessageCompanion.filter(new Predicate() { // from class: br.com.xp.productoperations.redemption.presentation.funds.FundsRedemptionFlowPresenter$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 59;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                boolean z$r8$lambda$Dj7f3EuVktFcsRnyuJP6EZwBojY = FundsRedemptionFlowPresenter.$r8$lambda$Dj7f3EuVktFcsRnyuJP6EZwBojY(function1, obj);
                int i6 = IsEnabledMessage + 105;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return z$r8$lambda$Dj7f3EuVktFcsRnyuJP6EZwBojY;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.redemption.presentation.funds.FundsRedemptionFlowPresenter$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int Messages_gKt = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 29;
                Messages_gKt = i4 % 128;
                if (i4 % 2 == 0) {
                    FundsRedemptionFlowPresenter.$r8$lambda$7Oz47uam32Y7yLRSslgC4GCPpJI(this.IsEnabledMessageCompanion, fundsOrderRequest, str, i, (Pair) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                SingleSource singleSource$r8$lambda$7Oz47uam32Y7yLRSslgC4GCPpJI = FundsRedemptionFlowPresenter.$r8$lambda$7Oz47uam32Y7yLRSslgC4GCPpJI(this.IsEnabledMessageCompanion, fundsOrderRequest, str, i, (Pair) obj);
                int i5 = FlutterError + 21;
                Messages_gKt = i5 % 128;
                int i6 = i5 % 2;
                return singleSource$r8$lambda$7Oz47uam32Y7yLRSslgC4GCPpJI;
            }
        };
        Single singleSubscribeOn = maybeFilter.flatMapSingle(new Function() { // from class: br.com.xp.productoperations.redemption.presentation.funds.FundsRedemptionFlowPresenter$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 7;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                SingleSource singleSourceM324$r8$lambda$qzkIGRRLjsMW0P7NV4mLQ1FfFA = FundsRedemptionFlowPresenter.m324$r8$lambda$qzkIGRRLjsMW0P7NV4mLQ1FfFA(function12, obj);
                int i6 = ColorUtils + 83;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    return singleSourceM324$r8$lambda$qzkIGRRLjsMW0P7NV4mLQ1FfFA;
                }
                throw null;
            }
        }).observeOn(this.WakelockPlusApiCompanioncodec2).subscribeOn(this.ToggleMessage);
        final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.redemption.presentation.funds.FundsRedemptionFlowPresenter$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 89;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                Unit unit$r8$lambda$yE_9DRJnan1__eyF6cqsDUoBa28 = FundsRedemptionFlowPresenter.$r8$lambda$yE_9DRJnan1__eyF6cqsDUoBa28(this.IsEnabledMessageCompanion, (Disposable) obj);
                int i6 = FlutterError + 99;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 40 / 0;
                }
                return unit$r8$lambda$yE_9DRJnan1__eyF6cqsDUoBa28;
            }
        };
        Single singleDoFinally = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.redemption.presentation.funds.FundsRedemptionFlowPresenter$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 91;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    FundsRedemptionFlowPresenter.$r8$lambda$7IOwI3vr2PQLylQPus5RmTK19u8(function13, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                FundsRedemptionFlowPresenter.$r8$lambda$7IOwI3vr2PQLylQPus5RmTK19u8(function13, obj);
                int i5 = ColorUtils + 91;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 88 / 0;
                }
            }
        }).doFinally(new Action() { // from class: br.com.xp.productoperations.redemption.presentation.funds.FundsRedemptionFlowPresenter$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 53;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                FundsRedemptionFlowPresenter.$r8$lambda$y_2yb4RcM02Krz89Wt0UyL_d5jE(this.IsEnabledMessageCompanion);
                int i6 = ColorUtilsCompanion + 81;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            }
        });
        final Function1 function14 = new Function1() { // from class: br.com.xp.productoperations.redemption.presentation.funds.FundsRedemptionFlowPresenter$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 119;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                Unit unit$r8$lambda$I1mY5mtBjJRSMj9jfcnVGfHWb1o = FundsRedemptionFlowPresenter.$r8$lambda$I1mY5mtBjJRSMj9jfcnVGfHWb1o(this.IsEnabledMessage, fundsOrderRequest, z, (Pair) obj);
                int i6 = ColorUtilsCompanion + 69;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return unit$r8$lambda$I1mY5mtBjJRSMj9jfcnVGfHWb1o;
            }
        };
        Consumer consumer = new Consumer() { // from class: br.com.xp.productoperations.redemption.presentation.funds.FundsRedemptionFlowPresenter$$ExternalSyntheticLambda10
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 93;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                FundsRedemptionFlowPresenter.$r8$lambda$mB2kQxq9T4spNQ7dZIwAMoKdeiY(function14, obj);
                if (i5 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function15 = new Function1() { // from class: br.com.xp.productoperations.redemption.presentation.funds.FundsRedemptionFlowPresenter$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 107;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                Unit unit$r8$lambda$KDP8qjSqoM195QdWYcEww3RkOxk = FundsRedemptionFlowPresenter.$r8$lambda$KDP8qjSqoM195QdWYcEww3RkOxk(this.ColorUtilsCompanion, (Throwable) obj);
                int i6 = IsEnabledMessageCompanion + 25;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return unit$r8$lambda$KDP8qjSqoM195QdWYcEww3RkOxk;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.redemption.presentation.funds.FundsRedemptionFlowPresenter$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 81;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    FundsRedemptionFlowPresenter.$r8$lambda$wmqPMD_1EFZdXwsz1NTnUMev6Bc(function15, obj);
                    int i5 = 57 / 0;
                } else {
                    FundsRedemptionFlowPresenter.$r8$lambda$wmqPMD_1EFZdXwsz1NTnUMev6Bc(function15, obj);
                }
                int i6 = ColorUtils + 111;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
            }
        }));
        int i3 = ICustomTabsCallback + 47;
        ICustomTabsCallback_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final boolean IsEnabledMessageCompanion(Pair pair) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 69;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        int i4 = ICustomTabsCallback_Parcel + 9;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final boolean IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 109;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = ICustomTabsCallback + 3;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 6 / 0;
        }
        return zBooleanValue;
    }

    private static final SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 67;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ICustomTabsCallback_Parcel + 31;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    private static final SingleSource IsEnabledMessageCompanion(FundsRedemptionFlowPresenter fundsRedemptionFlowPresenter, FundsOrderRequest fundsOrderRequest, String str, int i, Pair pair) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback + 17;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(fundsRedemptionFlowPresenter, "");
        Intrinsics.checkNotNullParameter(fundsOrderRequest, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(pair, "");
        Single<Pair<Integer, BaseOrderResponse>> singleIsEnabledMessage = fundsRedemptionFlowPresenter.ToggleMessageCompanion.IsEnabledMessage(fundsOrderRequest, (Customer) pair.getSecond(), str, i);
        int i5 = ICustomTabsCallback_Parcel + 25;
        ICustomTabsCallback = i5 % 128;
        if (i5 % 2 == 0) {
            return singleIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 113;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ICustomTabsCallback + 109;
        ICustomTabsCallback_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessage(FundsRedemptionFlowPresenter fundsRedemptionFlowPresenter) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 121;
        ICustomTabsCallback_Parcel = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(fundsRedemptionFlowPresenter, "");
            fundsRedemptionFlowPresenter.ToggleMessage().showLoading();
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(fundsRedemptionFlowPresenter, "");
        fundsRedemptionFlowPresenter.ToggleMessage().showLoading();
        Unit unit2 = Unit.INSTANCE;
        int i3 = ICustomTabsCallback_Parcel + 125;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        throw null;
    }

    private static final void ColorUtilsCompanion(FundsRedemptionFlowPresenter fundsRedemptionFlowPresenter) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 7;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fundsRedemptionFlowPresenter, "");
        fundsRedemptionFlowPresenter.ToggleMessage().hideLoadingNow();
        int i4 = ICustomTabsCallback + 91;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 43;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallback_Parcel + 1;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xp.productoperations.redemption.presentation.funds.FundsRedemptionFlowPresenter r11, br.com.xp.productoperations.acquisition.domain.model.FundsOrderRequest r12, boolean r13, kotlin.Pair r14) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.redemption.presentation.funds.FundsRedemptionFlowPresenter.ColorUtils(br.com.xp.productoperations.redemption.presentation.funds.FundsRedemptionFlowPresenter, br.com.xp.productoperations.acquisition.domain.model.FundsOrderRequest, boolean, kotlin.Pair):kotlin.Unit");
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 61;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallback + 21;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static final Unit IsEnabledMessage(FundsRedemptionFlowPresenter fundsRedemptionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 41;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fundsRedemptionFlowPresenter, "");
        IReporter iReporter = fundsRedemptionFlowPresenter.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        RedemptionFlowContract.IView.DefaultImpls.ColorUtils$default(fundsRedemptionFlowPresenter.ToggleMessage(), null, 1, null);
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsCallback + 91;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 90 / 0;
        }
        return unit;
    }

    private final void IsEnabledMessage(FundsOrderRequest fundsOrderRequest, boolean z) {
        String str;
        int i;
        int i2 = 2 % 2;
        String strIsEnabledMessage = IsEnabledMessage();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Valor do resgate", KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(this._BOUNDARY))}));
        if (z) {
            arrayList2.add(new EventStatus("Solicitação", "Resgate solicitado.", true));
            arrayList2.add(new EventStatus("Resgate", "O resgate será processado até o horário de resgate do Fundo (em dias úteis).", true));
            arrayList2.add(new EventStatus("Cotização", "A cotização de resgate acontecerá de acordo com o regulamento do fundo.", true));
            arrayList2.add(new EventStatus("Liquidação", "A liquidação financeira acontecerá de acordo com o regulamento do fundo.", true));
            arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Data de agendamento", this.ICustomTabsCallbackDefault}));
            str = "Agendamento de resgate realizado com sucesso.";
        } else {
            arrayList2.add(new EventStatus("Solicitação", "O resgate será processado até o horário de resgate do Fundo (em dias úteis).", true));
            arrayList2.add(new EventStatus("Cotização", "A cotização de resgate acontecerá de acordo com o regulamento do fundo.", true));
            arrayList2.add(new EventStatus("Liquidação", "A liquidação financeira acontecerá de acordo com o regulamento do fundo.", false));
            arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Data do resgate", this.ICustomTabsCallbackDefault}));
            str = "Solicitação de resgate realizada com sucesso.";
        }
        SuccessViewInfo successViewInfo = new SuccessViewInfo(str, strIsEnabledMessage, arrayList, arrayList2, "Os resgates solicitados até o horário de resgate do Fundo (em dias úteis) serão processados no mesmo dia e, caso sejam solicitados após esse horário ou em dias não úteis, serão processados até o horário de resgate do Fundo do dia útil subsequente.\n\nPara consultar o horário de aplicação e resgate de cada fundo consulte a página de detalhes do mesmo.");
        List<Key> listColorUtilsCompanion = OrderProductValidationKt.ColorUtilsCompanion(fundsOrderRequest.getSignatureKeys());
        if (this.ToggleMessageCompanion.ColorUtilsCompanion(this.ColorUtilsCompanion)) {
            ToggleMessage().FlutterError(successViewInfo, listColorUtilsCompanion);
            i = ICustomTabsCallback_Parcel + 103;
        } else {
            ToggleMessage().ColorUtils(successViewInfo, listColorUtilsCompanion, ProductOperationEnum.IsEnabledMessageCompanion);
            i = ICustomTabsCallback_Parcel + 109;
        }
        ICustomTabsCallback = i % 128;
        int i3 = i % 2;
        String strColorUtils = this.ToggleMessageCompanion.ColorUtils();
        if (strColorUtils != null) {
            ToggleMessage().ColorUtilsCompanion(strColorUtils);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/productoperations/redemption/presentation/funds/FundsRedemptionFlowPresenter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        FundsRedemptionFlowPresenter fundsRedemptionFlowPresenter = (FundsRedemptionFlowPresenter) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 83;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        RedemptionFlowContract.IView iView = fundsRedemptionFlowPresenter.CoroutineDebuggingKt;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 9;
        ICustomTabsCallback_Parcel = i5 % 128;
        if (i5 % 2 != 0) {
            return iView;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter, br.com.xp.productoperations.redemption.domain.RedemptionFlowContract.IProductPresenter
    public final void IsEnabledMessage(String str, boolean z) {
        Object[] objArr = {this, str, Boolean.valueOf(z)};
        ColorUtils(-638987347, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 638987348, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), objArr, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter
    public final RedemptionFlowContract.IView ToggleMessage() {
        Object[] objArr = {this};
        return (RedemptionFlowContract.IView) ColorUtils(1902404284, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -1902404282, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), objArr, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter
    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 57;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApiCompanion;
        }
        throw null;
    }

    @Override // br.com.xp.productoperations.redemption.presentation.BaseRedemptionPresenter
    public final void ColorUtilsCompanion(ArrayList<Key> arrayList) {
        int iIsEnabledMessageCompanion = TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion();
        ColorUtils(-560976127, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 560976131, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, new Object[]{this, arrayList}, iIsEnabledMessageCompanion2);
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int iIsEnabledMessageCompanion = TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion();
        ColorUtils(2049541366, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -2049541366, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, new Object[]{function1, obj}, iIsEnabledMessageCompanion2);
    }

    private final List<List<String>> ToggleMessageCompanion() {
        Object[] objArr = {this};
        return (List) ColorUtils(-1095616771, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 1095616774, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), objArr, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion());
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        ColorUtils = new Companion(defaultConstructorMarker);
        int i = ICustomTabsCallbackStub + 113;
        ICustomTabsServiceDefault = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$y_2yb4RcM02Krz89Wt0UyL_d5jE(FundsRedemptionFlowPresenter fundsRedemptionFlowPresenter) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 85;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(fundsRedemptionFlowPresenter);
        int i4 = ICustomTabsCallback_Parcel + 69;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$yE_9DRJnan1__eyF6cqsDUoBa28(FundsRedemptionFlowPresenter fundsRedemptionFlowPresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 51;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(fundsRedemptionFlowPresenter);
        int i4 = ICustomTabsCallback_Parcel + 123;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void $r8$lambda$wmqPMD_1EFZdXwsz1NTnUMev6Bc(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 119;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessageCompanion = TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion();
            int iIsEnabledMessageCompanion2 = TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion();
            ColorUtils(2049541366, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -2049541366, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, new Object[]{function1, obj}, iIsEnabledMessageCompanion2);
            return;
        }
        int iIsEnabledMessageCompanion3 = TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion4 = TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion();
        ColorUtils(2049541366, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), -2049541366, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion3, new Object[]{function1, obj}, iIsEnabledMessageCompanion4);
        int i3 = 89 / 0;
    }

    /* JADX INFO: renamed from: $r8$lambda$qzkIGRRLjsMW-0P7NV4mLQ1FfFA, reason: not valid java name */
    public static /* synthetic */ SingleSource m324$r8$lambda$qzkIGRRLjsMW0P7NV4mLQ1FfFA(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 9;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = ICustomTabsCallback_Parcel + 103;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSourceIsEnabledMessage;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$mB2kQxq9T4spNQ7dZIwAMoKdeiY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 83;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        int i4 = ICustomTabsCallback_Parcel + 77;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ boolean $r8$lambda$O0ZFpMR_gOBJvfHFZV5PPCIhQP4(Pair pair) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 27;
        ICustomTabsCallback = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(pair);
            obj.hashCode();
            throw null;
        }
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(pair);
        int i3 = ICustomTabsCallback_Parcel + 45;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 == 0) {
            return zIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$KDP8qjSqoM195QdWYcEww3RkOxk(FundsRedemptionFlowPresenter fundsRedemptionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 5;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(fundsRedemptionFlowPresenter, th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(fundsRedemptionFlowPresenter, th);
        int i3 = ICustomTabsCallback_Parcel + 83;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit $r8$lambda$I1mY5mtBjJRSMj9jfcnVGfHWb1o(FundsRedemptionFlowPresenter fundsRedemptionFlowPresenter, FundsOrderRequest fundsOrderRequest, boolean z, Pair pair) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 23;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(fundsRedemptionFlowPresenter, fundsOrderRequest, z, pair);
        int i4 = ICustomTabsCallback_Parcel + 77;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ boolean $r8$lambda$Dj7f3EuVktFcsRnyuJP6EZwBojY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 55;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = ICustomTabsCallback + 107;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return zIsEnabledMessageCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource $r8$lambda$7Oz47uam32Y7yLRSslgC4GCPpJI(FundsRedemptionFlowPresenter fundsRedemptionFlowPresenter, FundsOrderRequest fundsOrderRequest, String str, int i, Pair pair) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback_Parcel + 13;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(fundsRedemptionFlowPresenter, fundsOrderRequest, str, i, pair);
        int i5 = ICustomTabsCallback_Parcel + 75;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        return singleSourceIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void $r8$lambda$7IOwI3vr2PQLylQPus5RmTK19u8(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 41;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = ICustomTabsCallback_Parcel + 109;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 34 / 0;
        }
    }
}
