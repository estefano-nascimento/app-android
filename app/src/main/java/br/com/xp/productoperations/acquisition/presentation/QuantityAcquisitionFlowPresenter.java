package br.com.xp.productoperations.acquisition.presentation;

import br.com.xp.components.keyboard.model.Key;
import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract;
import br.com.xp.productoperations.acquisition.domain.model.FooterInfo;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.domain.model.TermItem;
import br.com.xp.productoperations.flow.summary.InvestmentSummary;
import br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xpinc.mobile.commons.analytics.AnalyticsCache;
import com.google.android.gms.measurement.internal.zzga;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b#\b\u0016\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00170\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020 H\u0016¢\u0006\u0004\b\u0014\u0010!J\u0019\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00170\u0016¢\u0006\u0004\b\"\u0010\u0019J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010#J\u000f\u0010$\u001a\u00020\u0013H\u0016¢\u0006\u0004\b$\u0010\u0015J\u0015\u0010%\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u001f¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u001f¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b(\u0010\u0015J'\u0010'\u001a\u00020\u00132\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020*0)j\b\u0012\u0004\u0012\u00020*`+H\u0016¢\u0006\u0004\b'\u0010,J\u001f\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\u001b\u0010-R\u001a\u0010%\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001a\u0010'\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b%\u00102\u001a\u0004\b3\u00104R\u001a\u0010\u0014\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b$\u00105\u001a\u0004\b6\u00107R\u001a\u0010\u001b\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001b\u00102\u001a\u0004\b.\u00104R\u001c\u0010\u001d\u001a\u00020\t8\u0017@\u0016X\u0097\f¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001a\u0010$\u001a\u00020\u000b8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0014\u0010<\u001a\u0004\b=\u0010>R\u0016\u0010(\u001a\u00020\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b=\u0010?R\u0014\u0010A\u001a\u00020\u000f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010@R\"\u0010D\u001a\u00020\r8\u0005@\u0005X\u0085\u000e¢\u0006\u0012\n\u0004\b:\u0010?\u001a\u0004\bB\u0010C\"\u0004\b%\u0010\u001eR\u001c\u00108\u001a\u00020\u00068\u0005@\u0004X\u0085\f¢\u0006\f\n\u0004\bD\u00105\u001a\u0004\bE\u00107R\u001c\u0010G\u001a\u00020\u00048\u0005@\u0004X\u0085\f¢\u0006\f\n\u0004\b3\u00102\u001a\u0004\bF\u00104R\"\u0010.\u001a\u00020\u00048\u0005@\u0005X\u0085\u000e¢\u0006\u0012\n\u0004\bG\u00102\u001a\u0004\bH\u00104\"\u0004\b\u001d\u0010#R\"\u00103\u001a\u00020\u001f8\u0005@\u0005X\u0085\u000e¢\u0006\u0012\n\u0004\b'\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010\u0015R\u001c\u0010=\u001a\u00020\u001f8\u0005@\u0004X\u0085\f¢\u0006\f\n\u0004\bA\u0010I\u001a\u0004\bM\u0010KR\"\u0010:\u001a\u00020\u001f8\u0005@\u0005X\u0085\u000e¢\u0006\u0012\n\u0004\b(\u0010I\u001a\u0004\bN\u0010K\"\u0004\b\u001d\u0010&"}, d2 = {"Lbr/com/xp/productoperations/acquisition/presentation/QuantityAcquisitionFlowPresenter;", "Lbr/com/xp/productoperations/acquisition/presentation/BaseProductPresenter;", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "p0", "", "p1", "", "p2", "p3", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "p4", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "p5", "", "p6", "Lbr/com/xpinc/mobile/commons/analytics/AnalyticsCache;", "p7", "<init>", "(Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;Ljava/lang/String;ILjava/lang/String;Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;DLbr/com/xpinc/mobile/commons/analytics/AnalyticsCache;)V", "", "ColorUtils", "()V", "", "", "ICustomTabsServiceStubProxy", "()Ljava/util/List;", "", "ColorUtilsCompanion", "(Ljava/lang/Number;D)V", "FlutterError", "(D)V", "", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;", "(ZDLbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;)V", "ICustomTabsCallback", "(Ljava/lang/String;)V", "ToggleMessageCompanion", "IsEnabledMessage", "(Z)V", "IsEnabledMessageCompanion", "WakelockPlusApi", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "Lkotlin/collections/ColorUtilsCompanion;", "(Ljava/util/ArrayList;)V", "(Ljava/lang/String;Z)V", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "_CREATION", "()Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "Ljava/lang/String;", "WakelockPlusApiCompanioncodec2", "()Ljava/lang/String;", "I", "CoroutineDebuggingKt", "()I", "Messages_gKt", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "ArtificialStackFrames", "()Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "WakelockPlusApiCodec", "()Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "D", "Lbr/com/xpinc/mobile/commons/analytics/AnalyticsCache;", "WakelockPlusApiCompanion", "ICustomTabsCallbackStubProxy", "()D", "ToggleMessage", "_BOUNDARY", "ICustomTabsCallbackStub", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ICustomTabsService", "Z", "ICustomTabsCallback_Parcel", "()Z", "IEngagementSignalsCallback", "ICustomTabsService_Parcel", "ICustomTabsServiceDefault"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class QuantityAcquisitionFlowPresenter extends BaseProductPresenter {
    private static int ICustomTabsCallbackDefault = 1;
    private static int _CREATION;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private double ToggleMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AcquisitionFlowContract.IInteractor ToggleMessageCompanion;
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AnalyticsCache WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private OrderProductValidation FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private int Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private boolean ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private double WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private boolean WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private String WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final AcquisitionFlowContract.IView IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private String WakelockPlusApiCompanionExternalSyntheticLambda0;

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~((~i5) | i7);
        int i9 = ~i4;
        int i10 = i8 | (~(i9 | i5)) | (~(i3 | i5));
        int i11 = i7 | i5;
        int i12 = i9 | i11;
        int i13 = i3 + i5 + i + ((-1542968645) * i2) + (1789173782 * i6);
        int i14 = i13 * i13;
        int i15 = (1553370224 * i3) + 752877568 + ((-368479342) * i5) + (i10 * 1186558865) + (1921849566 * i11) + (1186558865 * i12) + ((-1555038208) * i) + (1802502144 * i2) + (148897792 * i6) + (289275904 * i14);
        int i16 = (i3 * (-930071408)) + 1959937684 + (i5 * (-930070194)) + (i10 * 607) + (i11 * (-1214)) + (i12 * 607) + (i * (-930070801)) + (i2 * 1059663509) + (i6 * (-1428764534)) + (i14 * 484573184);
        int i17 = i15 + (i16 * i16 * 411172864);
        if (i17 == 1) {
            return ColorUtils(objArr);
        }
        if (i17 == 2) {
            return ColorUtilsCompanion(objArr);
        }
        if (i17 != 3) {
            return FlutterError(objArr);
        }
        QuantityAcquisitionFlowPresenter quantityAcquisitionFlowPresenter = (QuantityAcquisitionFlowPresenter) objArr[0];
        int i18 = 2 % 2;
        int i19 = ICustomTabsCallbackDefault + 113;
        _CREATION = i19 % 128;
        int i20 = i19 % 2;
        quantityAcquisitionFlowPresenter.WakelockPlusApiCompanioncodec2 = false;
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuantityAcquisitionFlowPresenter(AcquisitionFlowContract.IView iView, String str, int i, String str2, OrderProductValidation orderProductValidation, AcquisitionFlowContract.IInteractor iInteractor, double d, AnalyticsCache analyticsCache) {
        super(iView, str, i, str2, orderProductValidation, d, iInteractor);
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(orderProductValidation, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(analyticsCache, "");
        this.IsEnabledMessage = iView;
        this.IsEnabledMessageCompanion = str;
        this.ColorUtils = i;
        this.ColorUtilsCompanion = str2;
        this.FlutterError = orderProductValidation;
        this.ToggleMessageCompanion = iInteractor;
        this.WakelockPlusApi = d;
        this.WakelockPlusApiCompanion = analyticsCache;
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "");
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = (String) KotlinExtensionsKt.ColorUtilsCompanion(446579001, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -446578999, new Object[]{calendar});
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = "";
        this.WakelockPlusApiCompanioncodec2 = true;
        this.ArtificialStackFrames = true;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        QuantityAcquisitionFlowPresenter quantityAcquisitionFlowPresenter = (QuantityAcquisitionFlowPresenter) objArr[0];
        int i = 2 % 2;
        quantityAcquisitionFlowPresenter._CREATION().IsEnabledMessage(new FooterInfo(quantityAcquisitionFlowPresenter.ICustomTabsServiceStubProxy()), 1, quantityAcquisitionFlowPresenter.ArtificialStackFrames().getValidations().getSchedulerDate(), "Resumo da aplicação");
        int i2 = _CREATION + 63;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 44 / 0;
        }
        return null;
    }

    private List<List<String>> ICustomTabsServiceStubProxy() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Valor da Aplicação", KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(this.ToggleMessage))}));
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Quantidade", String.valueOf(this.Messages_gKt)}));
        int i2 = ICustomTabsCallbackDefault + 15;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void ColorUtilsCompanion(Number p0, double p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ToggleMessage = p1;
        this.Messages_gKt = p0.intValue();
        _CREATION().IsEnabledMessage(new FooterInfo(ICustomTabsServiceStubProxy()), 1, ArtificialStackFrames().getValidations().getSchedulerDate(), "Resumo da aplicação");
        int i2 = ICustomTabsCallbackDefault + 111;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void FlutterError(double p0) {
        int i = 2 % 2;
        int i2 = _CREATION + 83;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            this.ToggleMessage = p0;
            ArtificialStackFrames().getValidations().getUnityPrice();
            throw null;
        }
        this.ToggleMessage = p0;
        Double unityPrice = ArtificialStackFrames().getValidations().getUnityPrice();
        double dDoubleValue = unityPrice != null ? unityPrice.doubleValue() : 0.0d;
        double d = p0 / dDoubleValue;
        this.Messages_gKt = (int) KotlinExtensionsKt.ColorUtils(d, 2);
        ArtificialStackFrames().getValidations().setFactor(1);
        if (p0 % dDoubleValue != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            Double minimumQuantity = ArtificialStackFrames().getValidations().getMinimumQuantity();
            Intrinsics.checkNotNull(minimumQuantity);
            if (d != minimumQuantity.doubleValue()) {
                _CREATION().ColorUtilsCompanion(this.WakelockPlusApi, this.Messages_gKt, ArtificialStackFrames());
                return;
            }
        }
        _CREATION().IsEnabledMessage(new FooterInfo(ICustomTabsServiceStubProxy()), 1, ArtificialStackFrames().getValidations().getSchedulerDate(), "Resumo da aplicação");
        int i3 = ICustomTabsCallbackDefault + 125;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void ColorUtils(boolean p0, double p1, ValuePickerListener p2) {
        double dDoubleValue;
        boolean z;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p2, "");
        Double minimumQuantity = ArtificialStackFrames().getValidations().getMinimumQuantity();
        if (minimumQuantity != null) {
            dDoubleValue = minimumQuantity.doubleValue();
        } else {
            int i2 = ICustomTabsCallbackDefault + 105;
            _CREATION = i2 % 128;
            int i3 = i2 % 2;
            dDoubleValue = 0.0d;
        }
        Double unityPrice = ArtificialStackFrames().getValidations().getUnityPrice();
        if (p1 < dDoubleValue * (unityPrice != null ? unityPrice.doubleValue() : 0.0d)) {
            z = true;
        } else {
            int i4 = ICustomTabsCallbackDefault + 63;
            _CREATION = i4 % 128;
            int i5 = i4 % 2;
            z = false;
        }
        if (p0 && p1 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            if (z) {
                int i6 = _CREATION + 77;
                ICustomTabsCallbackDefault = i6 % 128;
                int i7 = i6 % 2;
                ValuePickerListener.DefaultImpls.FlutterError$default(p2, "Valor menor que aplicação mínima", false, 2, null);
                return;
            }
            if (!z && !(!p0)) {
                int i8 = _CREATION + 115;
                ICustomTabsCallbackDefault = i8 % 128;
                int i9 = i8 % 2;
                p2.ColorUtils();
                return;
            }
        }
        ValuePickerListener.DefaultImpls.FlutterError$default(p2, "", false, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<java.util.List<java.lang.String>> ICustomTabsCallback() {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.QuantityAcquisitionFlowPresenter.ICustomTabsCallback():java.util.List");
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 103;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = p0;
        IsEnabledMessage(true);
        int i4 = ICustomTabsCallbackDefault + 123;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 19;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(false);
        _CREATION().ColorUtilsCompanion("SuitabilityFragment");
        int i4 = _CREATION + 79;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void IsEnabledMessage(boolean p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 41;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0 ? !(!ArtificialStackFrames().getValidations().getTerms().isEmpty()) : !(!ArtificialStackFrames().getValidations().getTerms().isEmpty())) {
            AcquisitionFlowContract.IView.DefaultImpls.inflateApplicationSummaryFragment$default(_CREATION(), new InvestmentSummary(ICustomTabsCallback()), p0, "Resumo da aplicação", null, false, 24, null);
            return;
        }
        int i3 = ICustomTabsCallbackDefault + 13;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion(p0);
        int i5 = _CREATION + 83;
        ICustomTabsCallbackDefault = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void IsEnabledMessageCompanion(boolean p0) {
        Object obj;
        Object next;
        int i = 2 % 2;
        Iterator<T> it = ArtificialStackFrames().getValidations().getTerms().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            int i2 = _CREATION + 7;
            ICustomTabsCallbackDefault = i2 % 128;
            int i3 = i2 % 2;
            next = it.next();
            if (!((TermItem) next).getChecked()) {
                break;
            }
        }
        TermItem termItem = (TermItem) next;
        if (termItem == null) {
            AcquisitionFlowContract.IView.DefaultImpls.inflateApplicationSummaryFragment$default(_CREATION(), new InvestmentSummary(ICustomTabsCallback()), false, "Resumo da aplicação", null, false, 26, null);
            return;
        }
        int i4 = _CREATION + 95;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            KotlinExtensionsKt.ColorUtilsCompanion(termItem.getUri());
            obj.hashCode();
            throw null;
        }
        if (KotlinExtensionsKt.ColorUtilsCompanion(termItem.getUri())) {
            int i5 = ICustomTabsCallbackDefault + 47;
            _CREATION = i5 % 128;
            int i6 = i5 % 2;
            AcquisitionFlowContract.IView iView_CREATION = _CREATION();
            String uri = termItem.getUri();
            if (uri == null) {
                int i7 = ICustomTabsCallbackDefault + 27;
                _CREATION = i7 % 128;
                if (i7 % 2 != 0) {
                    throw null;
                }
                uri = "";
            }
            iView_CREATION.IsEnabledMessageCompanion(uri, termItem.getKey(), termItem.getTitle());
        } else {
            _CREATION().ColorUtils(termItem.getPdf(), termItem.getKey(), termItem.getTitle());
            int i8 = ICustomTabsCallbackDefault + 13;
            _CREATION = i8 % 128;
            int i9 = i8 % 2;
        }
        _CREATION().IsEnabledMessage();
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = _CREATION + 57;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            _CREATION().WakelockPlusApi();
            int i3 = 9 / 0;
        } else {
            _CREATION().WakelockPlusApi();
        }
        int i4 = _CREATION + 101;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 66 / 0;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void IsEnabledMessageCompanion(ArrayList<Key> p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 49;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            IsEnabledMessage(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessage(p0);
        int i3 = _CREATION + 23;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        String str;
        QuantityAcquisitionFlowPresenter quantityAcquisitionFlowPresenter = (QuantityAcquisitionFlowPresenter) objArr[0];
        String str2 = (String) objArr[1];
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str2, "");
        quantityAcquisitionFlowPresenter.WakelockPlusApiCompanionExternalSyntheticLambda0 = str2;
        quantityAcquisitionFlowPresenter.WakelockPlusApiCodec = zBooleanValue;
        AcquisitionFlowContract.IView iView_CREATION = quantityAcquisitionFlowPresenter._CREATION();
        int iCoroutineDebuggingKt = quantityAcquisitionFlowPresenter.CoroutineDebuggingKt();
        String type = quantityAcquisitionFlowPresenter.ArtificialStackFrames().getValidations().getType();
        if (type == null) {
            int i2 = _CREATION + 33;
            int i3 = i2 % 128;
            ICustomTabsCallbackDefault = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i4 = i3 + 87;
            _CREATION = i4 % 128;
            int i5 = i4 % 2;
            str = "";
        } else {
            str = type;
        }
        AcquisitionFlowContract.IView.DefaultImpls.inflateSuitabilityTermsFragment$default(iView_CREATION, String.valueOf(iCoroutineDebuggingKt), str, quantityAcquisitionFlowPresenter.ToggleMessage, quantityAcquisitionFlowPresenter.WakelockPlusApiCompanioncodec2(), null, 16, null);
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        QuantityAcquisitionFlowPresenter quantityAcquisitionFlowPresenter = (QuantityAcquisitionFlowPresenter) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 61;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        String str = quantityAcquisitionFlowPresenter.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (i3 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    protected final void FlutterError(String str) {
        int i = 2 % 2;
        int i2 = _CREATION + 123;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = str;
        int i4 = ICustomTabsCallbackDefault + 19;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    protected final void IsEnabledMessage(double d) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 1;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        this.ToggleMessage = d;
        if (i3 != 0) {
            throw null;
        }
    }

    protected final void FlutterError(boolean z) {
        int i = 2 % 2;
        int i2 = _CREATION + 9;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        this.ArtificialStackFrames = z;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void IEngagementSignalsCallback() {
        IsEnabledMessage(new Object[]{this}, zzga.ColorUtils(), zzga.ColorUtils(), 838593466, zzga.ColorUtils(), -838593463, zzga.ColorUtils());
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void ColorUtilsCompanion(String p0, boolean p1) {
        IsEnabledMessage(new Object[]{this, p0, Boolean.valueOf(p1)}, zzga.ColorUtils(), zzga.ColorUtils(), 65252851, zzga.ColorUtils(), -65252850, zzga.ColorUtils());
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void ColorUtils() {
        IsEnabledMessage(new Object[]{this}, zzga.ColorUtils(), zzga.ColorUtils(), 299617278, zzga.ColorUtils(), -299617278, zzga.ColorUtils());
    }

    public final boolean ICustomTabsService_Parcel() {
        int i = 2 % 2;
        int i2 = _CREATION + 77;
        int i3 = i2 % 128;
        ICustomTabsCallbackDefault = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.WakelockPlusApiCodec;
        int i4 = i3 + 21;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }

    protected final boolean ICustomTabsServiceDefault() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault;
        int i3 = i2 + 83;
        _CREATION = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        boolean z = this.ArtificialStackFrames;
        int i4 = i2 + 105;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final boolean ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        int i2 = _CREATION;
        int i3 = i2 + 97;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.WakelockPlusApiCompanioncodec2;
        int i5 = i2 + 33;
        ICustomTabsCallbackDefault = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public AcquisitionFlowContract.IView _CREATION() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 15;
        int i3 = i2 % 128;
        _CREATION = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionFlowContract.IView iView = this.IsEnabledMessage;
        int i4 = i3 + 99;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return iView;
    }

    public final String ICustomTabsService() {
        int i = 2 % 2;
        int i2 = _CREATION;
        int i3 = i2 + 55;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        String str = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i5 = i2 + 33;
        ICustomTabsCallbackDefault = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double ICustomTabsCallbackStubProxy() {
        int i = 2 % 2;
        int i2 = _CREATION + 91;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ToggleMessage;
        }
        throw null;
    }

    public final String ICustomTabsCallbackStub() {
        return (String) IsEnabledMessage(new Object[]{this}, zzga.ColorUtils(), zzga.ColorUtils(), 1822125572, zzga.ColorUtils(), -1822125570, zzga.ColorUtils());
    }

    public final int _BOUNDARY() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 125;
        int i3 = i2 % 128;
        _CREATION = i3;
        int i4 = i2 % 2;
        int i5 = this.Messages_gKt;
        int i6 = i3 + 105;
        ICustomTabsCallbackDefault = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final int CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = _CREATION;
        int i3 = i2 + 77;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.ColorUtils;
        int i6 = i2 + 61;
        ICustomTabsCallbackDefault = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 20 / 0;
        }
        return i5;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public OrderProductValidation ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = _CREATION + 25;
        int i3 = i2 % 128;
        ICustomTabsCallbackDefault = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        OrderProductValidation orderProductValidation = this.FlutterError;
        int i4 = i3 + 65;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return orderProductValidation;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public String WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 61;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public AcquisitionFlowContract.IInteractor WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 105;
        int i3 = i2 % 128;
        _CREATION = i3;
        int i4 = i2 % 2;
        AcquisitionFlowContract.IInteractor iInteractor = this.ToggleMessageCompanion;
        int i5 = i3 + 117;
        ICustomTabsCallbackDefault = i5 % 128;
        int i6 = i5 % 2;
        return iInteractor;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public String WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = _CREATION + 39;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        String str = this.IsEnabledMessageCompanion;
        if (i3 == 0) {
            int i4 = 67 / 0;
        }
        return str;
    }
}
