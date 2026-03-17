package br.com.xp.productoperations.acquisition.presentation;

import br.com.xp.components.keyboard.model.Key;
import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract;
import br.com.xp.productoperations.acquisition.domain.model.CoeOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.FundsOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.domain.model.OrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.TreasuryOrderRequest;
import br.com.xp.productoperations.flow.dateSelector.presentation.DateValidatorCallback;
import br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener;
import br.com.xp.productoperations.success.domain.model.AnalyticsPurchaseItemEvent;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest;
import br.com.xp.shared.investment.model.ProductTypes;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u0016J)\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u001a2\b\u0010\u0005\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u001cJ3\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u001d2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u001eJ)\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u001f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010 J)\u0010\"\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020!2\b\u0010\u0005\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\"\u0010#J'\u0010%\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010'J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010'J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020(H\u0016¢\u0006\u0004\b\u0013\u0010)J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010*J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010+J\u0017\u0010%\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010,J\u000f\u0010-\u001a\u00020\u0012H\u0016¢\u0006\u0004\b-\u0010\u0016J\u000f\u0010.\u001a\u00020\u0012H\u0016¢\u0006\u0004\b.\u0010\u0016J\u000f\u0010/\u001a\u00020\u0012H\u0016¢\u0006\u0004\b/\u0010\u0016J\u000f\u00100\u001a\u00020\u0012H\u0016¢\u0006\u0004\b0\u0010\u0016J'\u0010\u0017\u001a\u00020\u00122\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020201j\b\u0012\u0004\u0012\u000202`3H\u0016¢\u0006\u0004\b\u0017\u00104J\u000f\u0010%\u001a\u00020\u0012H\u0016¢\u0006\u0004\b%\u0010\u0016J\u0017\u0010\"\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010,J'\u0010\"\u001a\u00020\u00122\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020201j\b\u0012\u0004\u0012\u000202`3H\u0016¢\u0006\u0004\b\"\u00104J'\u0010\"\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u0002052\u0006\u0010\u0005\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u00106J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u0002072\u0006\u0010\u0005\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u00108J!\u0010\u0017\u001a\u00020\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u00109J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0016J\u000f\u0010\"\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\"\u0010\u0016R\u001a\u0010%\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010\u0015\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0013\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010\u0017\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0015\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010\"\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b%\u0010=\u001a\u0004\bC\u0010?R\u001a\u0010\u0013\u001a\u00020\t8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0017\u0010D\u001a\u0004\bE\u0010FR\u0014\u0010\u0018\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010GR\u001a\u0010.\u001a\u00020\r8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\"\u0010H\u001a\u0004\bI\u0010JR \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020L0K8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010M\u001a\u0004\bN\u0010O"}, d2 = {"Lbr/com/xp/productoperations/acquisition/presentation/BaseProductPresenter;", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IProductPresenter;", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "p0", "", "p1", "", "p2", "p3", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "p4", "", "p5", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "p6", "<init>", "(Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;Ljava/lang/String;ILjava/lang/String;Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;DLbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;)V", "", "", "ColorUtilsCompanion", "(Z)V", "FlutterError", "()V", "IsEnabledMessageCompanion", "Messages_gKt", "WakelockPlusApiCompanion", "Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;Z)V", "Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;Ljava/lang/String;Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;Z)V", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;Z)V", "Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "IsEnabledMessage", "(Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;Z)V", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;", "ColorUtils", "(ZDLbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;)V", "(D)V", "Lbr/com/xp/productoperations/flow/dateSelector/presentation/DateValidatorCallback;", "(Ljava/lang/String;Lbr/com/xp/productoperations/flow/dateSelector/presentation/DateValidatorCallback;)V", "(Ljava/lang/String;Z)V", "(I)V", "(Ljava/lang/String;)V", "ToggleMessageCompanion", "ToggleMessage", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApi", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "Lkotlin/collections/ColorUtilsCompanion;", "(Ljava/util/ArrayList;)V", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/OrderRequest;ZLjava/lang/String;)V", "", "(Ljava/lang/Number;D)V", "(Ljava/lang/String;Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;)V", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "_CREATION", "()Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "Ljava/lang/String;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Ljava/lang/String;", "I", "CoroutineDebuggingKt", "()I", "WakelockPlusApiCompanioncodec2", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "ArtificialStackFrames", "()Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "D", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "WakelockPlusApiCodec", "()Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "Lio/reactivex/functions/Consumer;", "", "Lio/reactivex/functions/Consumer;", "ICustomTabsCallbackDefault", "()Lio/reactivex/functions/Consumer;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BaseProductPresenter implements AcquisitionFlowContract.IProductPresenter {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AcquisitionFlowContract.IInteractor ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final OrderProductValidation ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Consumer<Throwable> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final AcquisitionFlowContract.IView ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final double Messages_gKt;

    public BaseProductPresenter(AcquisitionFlowContract.IView iView, String str, int i, String str2, OrderProductValidation orderProductValidation, double d, AcquisitionFlowContract.IInteractor iInteractor) {
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(orderProductValidation, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        this.ColorUtils = iView;
        this.FlutterError = str;
        this.IsEnabledMessageCompanion = i;
        this.IsEnabledMessage = str2;
        this.ColorUtilsCompanion = orderProductValidation;
        this.Messages_gKt = d;
        this.ToggleMessage = iInteractor;
        this.WakelockPlusApiCompanion = new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 125;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                BaseProductPresenter.$r8$lambda$5lBuAogRowu7lII30x5NzGYi9cM(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 67;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        };
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 35;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            _CREATION().IsEnabledMessage(ArtificialStackFrames(), this.Messages_gKt, "Valor da aplicação", (float[]) null);
        } else {
            _CREATION().IsEnabledMessage(ArtificialStackFrames(), this.Messages_gKt, "Valor da aplicação", (float[]) null);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void ColorUtilsCompanion(br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter r4, java.lang.Throwable r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter.ToggleMessage
            int r1 = r1 + 3
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L5c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            boolean r1 = r5 instanceof java.net.SocketTimeoutException
            r2 = 1
            r1 = r1 ^ r2
            if (r1 == 0) goto L44
            int r1 = br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter.ToggleMessageCompanion
            int r1 = r1 + 45
            int r3 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter.ToggleMessage = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L2b
            boolean r5 = r5 instanceof java.util.concurrent.TimeoutException
            int r1 = r0 / 0
            if (r5 == r2) goto L44
            goto L2f
        L2b:
            boolean r5 = r5 instanceof java.util.concurrent.TimeoutException
            if (r5 != 0) goto L44
        L2f:
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView r5 = r4._CREATION()
            r5.WakelockPlusApiCompanion()
            int r5 = br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter.ToggleMessageCompanion
            int r5 = r5 + 9
            int r1 = r5 % 128
            br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter.ToggleMessage = r1
            int r5 = r5 % r0
            if (r5 == 0) goto L54
            r5 = 4
            int r5 = r5 / r5
            goto L54
        L44:
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView r5 = r4._CREATION()
            r5.ToggleMessage()
            int r5 = br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter.ToggleMessageCompanion
            int r5 = r5 + 103
            int r1 = r5 % 128
            br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter.ToggleMessage = r1
            int r5 = r5 % r0
        L54:
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView r4 = r4._CREATION()
            r4.hideLoadingNow()
            return
        L5c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            boolean r4 = r5 instanceof java.net.SocketTimeoutException
            r4 = 0
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter.ColorUtilsCompanion(br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, java.lang.Throwable):void");
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 103;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        _CREATION().ColorUtilsCompanion(ArtificialStackFrames().getPlusData(), WakelockPlusApiCompanionExternalSyntheticLambda1());
        String bacenJud = ArtificialStackFrames().getValidations().getBacenJud();
        if (bacenJud != null) {
            int i4 = ToggleMessageCompanion + 9;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            if (bacenJud.length() != 0) {
                int i6 = ToggleMessage + 7;
                ToggleMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                AcquisitionFlowContract.IView iView_CREATION = _CREATION();
                String bacenJud2 = ArtificialStackFrames().getValidations().getBacenJud();
                Intrinsics.checkNotNull(bacenJud2);
                iView_CREATION.IsEnabledMessage(bacenJud2);
                return;
            }
        }
        if (Intrinsics.areEqual(ArtificialStackFrames().getValidations().getQualifiedInvestor(), Boolean.TRUE)) {
            _CREATION().ColorUtils();
            int i8 = ToggleMessageCompanion + 3;
            ToggleMessage = i8 % 128;
            if (i8 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String duplicateOrder = ArtificialStackFrames().getValidations().getDuplicateOrder();
        if (duplicateOrder == null || duplicateOrder.length() == 0) {
            _CREATION().ColorUtilsCompanion();
            return;
        }
        AcquisitionFlowContract.IView iView_CREATION2 = _CREATION();
        String duplicateOrder2 = ArtificialStackFrames().getValidations().getDuplicateOrder();
        Intrinsics.checkNotNull(duplicateOrder2);
        iView_CREATION2.FlutterError(duplicateOrder2);
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        _CREATION().WakelockPlusApiCompanioncodec2();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 69;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            _CREATION().WakelockPlusApiCodec();
            throw null;
        }
        _CREATION().WakelockPlusApiCodec();
        int i3 = ToggleMessageCompanion + 39;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void ColorUtilsCompanion(double p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 19;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCodec().ColorUtilsCompanion(ArtificialStackFrames(), p0);
            int i3 = 98 / 0;
        } else {
            WakelockPlusApiCodec().ColorUtilsCompanion(ArtificialStackFrames(), p0);
        }
        int i4 = ToggleMessage + 115;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            _CREATION().ColorUtilsCompanion("Investimento em desacordo com o seu perfil de investidor", "Prezado cliente, para realizar a operação será necessário definir o seu perfil de investimento através do Suitability.", "SuitabilityFragment");
        } else {
            _CREATION().ColorUtilsCompanion("Investimento em desacordo com o seu perfil de investidor", "Prezado cliente, para realizar a operação será necessário definir o seu perfil de investimento através do Suitability.", "SuitabilityFragment");
            throw null;
        }
    }

    public final void IsEnabledMessageCompanion(String p0, OrderProductValidation p1) {
        double dDoubleValue;
        long jIntValue;
        double d;
        long j;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        if (p0 != null) {
            int i2 = ToggleMessage + 97;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Double unityPrice = p1.getValidations().getUnityPrice();
            double dDoubleValue2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            Object obj = null;
            if (unityPrice != null) {
                int i4 = ToggleMessageCompanion + 21;
                ToggleMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    unityPrice.doubleValue();
                    obj.hashCode();
                    throw null;
                }
                dDoubleValue = unityPrice.doubleValue();
            } else {
                dDoubleValue = 0.0d;
            }
            FundsOrderRequest fundsOrder = p1.getFundsOrder();
            long jDoubleValue = 0;
            long jIntValue2 = 1;
            if (fundsOrder != null) {
                Double value = fundsOrder.getValue();
                if (value != null) {
                    int i5 = ToggleMessage + 71;
                    ToggleMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    dDoubleValue2 = value.doubleValue();
                }
                int i7 = ToggleMessageCompanion + 41;
                ToggleMessage = i7 % 128;
                int i8 = i7 % 2;
                dDoubleValue = dDoubleValue2;
                jIntValue = 1;
            } else {
                int i9 = ToggleMessageCompanion + 41;
                ToggleMessage = i9 % 128;
                int i10 = i9 % 2;
                jIntValue = 0;
            }
            FixedIncomeOrderRequest fixedIncomeOrder = p1.getFixedIncomeOrder();
            if (fixedIncomeOrder != null) {
                jIntValue = fixedIncomeOrder.getAssetQuantity() != null ? r4.intValue() : 1L;
            }
            CoeOrderRequest coeOrder = p1.getCoeOrder();
            if (coeOrder != null) {
                Integer quantity = coeOrder.getQuantity();
                if (quantity != null) {
                    int i11 = ToggleMessageCompanion + 5;
                    ToggleMessage = i11 % 128;
                    if (i11 % 2 != 0) {
                        quantity.intValue();
                        throw null;
                    }
                } else {
                    quantity = coeOrder.getNewQuantity();
                    if (quantity != null) {
                    }
                }
                jIntValue2 = quantity.intValue();
            } else {
                jIntValue2 = jIntValue;
            }
            TreasuryOrderRequest treasuryOrder = p1.getTreasuryOrder();
            if (treasuryOrder != null) {
                double d2 = dDoubleValue / 100.0d;
                Double quantity2 = treasuryOrder.getQuantity();
                if (quantity2 != null) {
                    int i12 = ToggleMessage + 97;
                    ToggleMessageCompanion = i12 % 128;
                    jDoubleValue = (long) ((i12 % 2 == 0 ? quantity2.doubleValue() : quantity2.doubleValue()) * 100.0d);
                }
                d = d2;
                j = jDoubleValue;
            } else {
                d = dDoubleValue;
                j = jIntValue2;
            }
            String strWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
            String strWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
            ProductTypes.Companion companion = ProductTypes.INSTANCE;
            String strColorUtils = ProductTypes.Companion.ColorUtils(Integer.valueOf(CoroutineDebuggingKt()));
            String type = p1.getValidations().getType();
            _CREATION().ColorUtilsCompanion(new AnalyticsPurchaseItemEvent(strWakelockPlusApiCompanioncodec2, strWakelockPlusApiCompanionExternalSyntheticLambda1, strColorUtils, type == null ? "" : type, d, j, null, null, 192, null), p0);
        }
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void ColorUtils(boolean p0, double p1, ValuePickerListener p2) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p2, "");
        int i4 = ToggleMessage + 15;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void FlutterError(double p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 50 / 0;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = ToggleMessageCompanion + 125;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void IsEnabledMessageCompanion(ArrayList<Key> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (i3 == 0) {
            throw null;
        }
        int i4 = ToggleMessage + 71;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void ColorUtilsCompanion(Number p0, double p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (i3 != 0) {
            int i4 = 11 / 0;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void FlutterError(int p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void ColorUtilsCompanion(String p0, boolean p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = ToggleMessage + 43;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void ColorUtilsCompanion(String p0, DateValidatorCallback p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public void IsEnabledMessage(OrderRequest p0, boolean p1, String p2) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        int i4 = ToggleMessageCompanion + 85;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void ColorUtilsCompanion(boolean p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 93;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 43 / 0;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 35;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (i3 == 0) {
            int i4 = 72 / 0;
        }
        int i5 = ToggleMessageCompanion + 19;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public AcquisitionFlowContract.IView _CREATION() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 41;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionFlowContract.IView iView = this.ColorUtils;
        int i5 = i2 + 109;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return iView;
    }

    public final Consumer<Throwable> ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 95;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        Consumer<Throwable> consumer = this.WakelockPlusApiCompanion;
        int i5 = i2 + 3;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 42 / 0;
        }
        return consumer;
    }

    public int CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 41;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.IsEnabledMessageCompanion;
        int i6 = i3 + 63;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public OrderProductValidation ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        OrderProductValidation orderProductValidation = this.ColorUtilsCompanion;
        int i5 = i3 + 109;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return orderProductValidation;
        }
        throw null;
    }

    public String WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.FlutterError;
        int i5 = i3 + 35;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 70 / 0;
        }
        return str;
    }

    public AcquisitionFlowContract.IInteractor WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ToggleMessage;
        }
        throw null;
    }

    public String WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 73;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.IsEnabledMessage;
        int i5 = i2 + 27;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void IsEnabledMessage(TreasuryOrderRequest p0, SuitabilityAcceptRequest p1, boolean p2) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = ToggleMessageCompanion + 75;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void ColorUtilsCompanion(FundsOrderRequest p0, String p1, SuitabilityAcceptRequest p2, boolean p3) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = ToggleMessage + 13;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void FlutterError(FixedIncomeOrderRequest p0, SuitabilityAcceptRequest p1, boolean p2) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (i3 != 0) {
            int i4 = 50 / 0;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void IsEnabledMessageCompanion(CoeOrderRequest p0, SuitabilityAcceptRequest p1, boolean p2) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 55;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (i3 != 0) {
            int i4 = 50 / 0;
        }
        int i5 = ToggleMessageCompanion + 37;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public void IsEnabledMessage(ArrayList<Key> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = ToggleMessage + 27;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$5lBuAogRowu7lII30x5NzGYi9cM(BaseProductPresenter baseProductPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(baseProductPresenter, th);
        int i4 = ToggleMessage + 67;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
