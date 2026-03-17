package br.com.xp.productoperations.acquisition.presentation.coe;

import br.com.xp.components.keyboard.model.Key;
import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract;
import br.com.xp.productoperations.acquisition.domain.exception.CoeCreateOrderException;
import br.com.xp.productoperations.acquisition.domain.model.CoeOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.CreateOrderGenericResponse;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidationKt;
import br.com.xp.productoperations.acquisition.domain.model.OrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.TermItem;
import br.com.xp.productoperations.acquisition.presentation.QuantityAcquisitionFlowPresenter;
import br.com.xp.productoperations.success.domain.model.EventStatus;
import br.com.xp.productoperations.success.domain.model.SuccessViewInfo;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xpinc.mobile.commons.analytics.AnalyticsCache;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.rxkotlin.DisposableKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001b\u001a\u00020\u00182\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001fH\u0016¢\u0006\u0004\b\u001b\u0010 J)\u0010$\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020!2\b\u0010\u0005\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0007\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J'\u0010&\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020!2\u0006\u0010\u0007\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010$\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010(J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010*J#\u0010$\u001a\u00020\u00182\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020,0+H\u0002¢\u0006\u0004\b$\u0010-J#\u0010.\u001a\u00020\u00182\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020,0+H\u0002¢\u0006\u0004\b.\u0010-R\u001a\u0010$\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001c\u0010&\u001a\u00020\u00048\u0017@\u0016X\u0097\f¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001a\u0010\u0019\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b$\u00107\u001a\u0004\b8\u00109R\u001a\u0010.\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b.\u00107\u001a\u0004\b:\u00109R\u001a\u0010\u001b\u001a\u00020\t8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0019\u0010;\u001a\u0004\b<\u0010=R\u0014\u0010@\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010>\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010?R\u0016\u0010/\u001a\u00020\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u00103\u001a\u00020\u00128\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b@\u0010CR\u0014\u0010A\u001a\u00020D8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b&\u0010E"}, d2 = {"Lbr/com/xp/productoperations/acquisition/presentation/coe/CoeAcquisitionFlowPresenter;", "Lbr/com/xp/productoperations/acquisition/presentation/QuantityAcquisitionFlowPresenter;", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "p0", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "p1", "", "p2", "p3", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "p4", "Lio/reactivex/Scheduler;", "p5", "p6", "", "p7", "", "p8", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p9", "Lbr/com/xpinc/mobile/commons/analytics/AnalyticsCache;", "p10", "<init>", "(Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;Ljava/lang/String;Ljava/lang/String;Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;IDLbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/mobile/commons/analytics/AnalyticsCache;)V", "", "ColorUtilsCompanion", "()V", "IsEnabledMessage", "(Ljava/lang/String;)V", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "Lkotlin/collections/ColorUtilsCompanion;", "(Ljava/util/ArrayList;)V", "Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;", "", "IsEnabledMessageCompanion", "(Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;Z)V", "FlutterError", "(Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;Z)V", "(Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;Z)V", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/OrderRequest;ZLjava/lang/String;)V", "Lkotlin/Pair;", "Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderGenericResponse;", "(Lkotlin/Pair;)V", "ColorUtils", "WakelockPlusApi", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "_CREATION", "()Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "WakelockPlusApiCompanion", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "ArtificialStackFrames", "()Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "Ljava/lang/String;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Ljava/lang/String;", "WakelockPlusApiCompanioncodec2", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "WakelockPlusApiCodec", "()Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "Messages_gKt", "Lio/reactivex/Scheduler;", "ToggleMessageCompanion", "ToggleMessage", "D", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CoeAcquisitionFlowPresenter extends QuantityAcquisitionFlowPresenter {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private final String ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AcquisitionFlowContract.IInteractor IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CompositeDisposable ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Scheduler ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private double WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final IReporter WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final AcquisitionFlowContract.IView IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private OrderProductValidation FlutterError;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i;
        int i9 = ~(i7 | i8 | i3);
        int i10 = ~i3;
        int i11 = (~(i7 | i10)) | (~(i8 | i6 | i3));
        int i12 = (~(i3 | i7)) | (~(i8 | i10));
        int i13 = i6 + i + i2 + ((-1255669517) * i4) + (533247121 * i5);
        int i14 = i13 * i13;
        int i15 = ((i6 * (-1895547823)) - 858849280) + ((-1895547823) * i) + (i9 * (-204618832)) + (i11 * (-204618832)) + ((-204618832) * i12) + ((-2100166656) * i2) + (760610816 * i4) + ((-1057882112) * i5) + (1344208896 * i14);
        int i16 = ((i6 * (-122328301)) - 2132886715) + (i * (-122328301)) + (i9 * 272) + (i11 * 272) + (i12 * 272) + (i2 * (-122328029)) + (i4 * (-1196579527)) + (i5 * 656595923) + (i14 * 138215424);
        switch (i15 + (i16 * i16 * (-833028096))) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return ColorUtilsCompanion(objArr);
            case 5:
                return ToggleMessage(objArr);
            case 6:
                return WakelockPlusApiCompanion(objArr);
            default:
                return IsEnabledMessage(objArr);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoeAcquisitionFlowPresenter(AcquisitionFlowContract.IView iView, OrderProductValidation orderProductValidation, String str, String str2, AcquisitionFlowContract.IInteractor iInteractor, Scheduler scheduler, Scheduler scheduler2, int i, double d, IReporter iReporter, AnalyticsCache analyticsCache) {
        super(iView, str2, i, str, orderProductValidation, iInteractor, d, analyticsCache);
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(orderProductValidation, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(analyticsCache, "");
        this.IsEnabledMessageCompanion = iView;
        this.FlutterError = orderProductValidation;
        this.ColorUtilsCompanion = str;
        this.ColorUtils = str2;
        this.IsEnabledMessage = iInteractor;
        this.ToggleMessageCompanion = scheduler;
        this.Messages_gKt = scheduler2;
        this.WakelockPlusApi = d;
        this.WakelockPlusApiCompanion = iReporter;
        this.ToggleMessage = new CompositeDisposable();
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter = (CoeAcquisitionFlowPresenter) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        coeAcquisitionFlowPresenter.IEngagementSignalsCallback();
        coeAcquisitionFlowPresenter._CREATION().IsEnabledMessage(coeAcquisitionFlowPresenter.ArtificialStackFrames(), coeAcquisitionFlowPresenter.WakelockPlusApi, "Valor da aplicação", (float[]) null);
        int i4 = WakelockPlusApiCompanioncodec2 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final void IsEnabledMessage(ArrayList<Key> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        CoeOrderRequest coeOrder = ArtificialStackFrames().getCoeOrder();
        if (coeOrder != null) {
            coeOrder.setQuantity(Integer.valueOf(_BOUNDARY()));
        }
        CoeOrderRequest coeOrder2 = ArtificialStackFrames().getCoeOrder();
        if (coeOrder2 != null) {
            coeOrder2.setNewQuantity(Integer.valueOf(_BOUNDARY()));
        }
        CoeOrderRequest coeOrder3 = ArtificialStackFrames().getCoeOrder();
        if (coeOrder3 != null) {
            ArrayList<Key> arrayList = p0;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Key) it.next()).getId());
            }
            coeOrder3.setSignatureKeys(arrayList2);
        }
        CoeOrderRequest coeOrder4 = ArtificialStackFrames().getCoeOrder();
        SuitabilityAcceptRequest suitabilityAcceptRequest = null;
        if (coeOrder4 != null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            if (i2 % 2 == 0) {
                coeOrder4.setOrderTrackId(ArtificialStackFrames().getOrderTrackId());
                throw null;
            }
            coeOrder4.setOrderTrackId(ArtificialStackFrames().getOrderTrackId());
        }
        if (ICustomTabsService().length() > 0) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            if (i3 % 2 == 0) {
                ArtificialStackFrames().getValidations().getType();
                suitabilityAcceptRequest.hashCode();
                throw null;
            }
            String type = ArtificialStackFrames().getValidations().getType();
            String str = type == null ? "" : type;
            String strICustomTabsService = ICustomTabsService();
            ArrayList<Key> arrayList3 = p0;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator<T> it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
                WakelockPlusApiCompanioncodec2 = i4 % 128;
                int i5 = i4 % 2;
                arrayList4.add(((Key) it2.next()).getId());
            }
            suitabilityAcceptRequest = new SuitabilityAcceptRequest(str, strICustomTabsService, null, arrayList4, 4, null);
        }
        AcquisitionFlowContract.IView iView_CREATION = _CREATION();
        CoeOrderRequest coeOrder5 = ArtificialStackFrames().getCoeOrder();
        Intrinsics.checkNotNull(coeOrder5);
        iView_CREATION.ColorUtils(coeOrder5, suitabilityAcceptRequest, ICustomTabsService_Parcel());
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessageCompanion(SuitabilityAcceptRequest suitabilityAcceptRequest, CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter, CoeOrderRequest coeOrderRequest, boolean z, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(coeAcquisitionFlowPresenter, "");
            Intrinsics.checkNotNullParameter(coeOrderRequest, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(coeAcquisitionFlowPresenter, "");
        Intrinsics.checkNotNullParameter(coeOrderRequest, "");
        if (suitabilityAcceptRequest == null || bool.booleanValue()) {
            coeAcquisitionFlowPresenter.IsEnabledMessageCompanion(coeOrderRequest, z);
        } else {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
            coeAcquisitionFlowPresenter.FlutterError(suitabilityAcceptRequest, coeOrderRequest, z);
        }
        return Unit.INSTANCE;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter = (CoeAcquisitionFlowPresenter) objArr[0];
        final CoeOrderRequest coeOrderRequest = (CoeOrderRequest) objArr[1];
        final SuitabilityAcceptRequest suitabilityAcceptRequest = (SuitabilityAcceptRequest) objArr[2];
        final boolean zBooleanValue = ((Boolean) objArr[3]).booleanValue();
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(coeOrderRequest, "");
        Single<Boolean> singleSubscribeOn = coeAcquisitionFlowPresenter.WakelockPlusApiCodec().ColorUtils().observeOn(coeAcquisitionFlowPresenter.ToggleMessageCompanion).subscribeOn(coeAcquisitionFlowPresenter.Messages_gKt);
        CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda12 coeAcquisitionFlowPresenter$$ExternalSyntheticLambda12 = new CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda12(new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda10
            private static int FlutterError = 0;
            private static int Messages_gKt = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 15;
                Messages_gKt = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    CoeAcquisitionFlowPresenter.$r8$lambda$LXfLEujW8q1bgVD0R6JQHLF_1Bg(suitabilityAcceptRequest, coeAcquisitionFlowPresenter, coeOrderRequest, zBooleanValue, (Boolean) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unit$r8$lambda$LXfLEujW8q1bgVD0R6JQHLF_1Bg = CoeAcquisitionFlowPresenter.$r8$lambda$LXfLEujW8q1bgVD0R6JQHLF_1Bg(suitabilityAcceptRequest, coeAcquisitionFlowPresenter, coeOrderRequest, zBooleanValue, (Boolean) obj);
                int i4 = FlutterError + 85;
                Messages_gKt = i4 % 128;
                if (i4 % 2 != 0) {
                    return unit$r8$lambda$LXfLEujW8q1bgVD0R6JQHLF_1Bg;
                }
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda13
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 91;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$ISGi1GbR50tGhpu3ETA4WcLqYPs = CoeAcquisitionFlowPresenter.$r8$lambda$ISGi1GbR50tGhpu3ETA4WcLqYPs(this.FlutterError, (Throwable) obj);
                int i5 = ColorUtils + 99;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit$r8$lambda$ISGi1GbR50tGhpu3ETA4WcLqYPs;
                }
                throw null;
            }
        };
        Disposable disposableSubscribe = singleSubscribeOn.subscribe(coeAcquisitionFlowPresenter$$ExternalSyntheticLambda12, new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda14
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 109;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                CoeAcquisitionFlowPresenter.$r8$lambda$6JOvS5cksei5JD72l6U57QTDt_Y(function1, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, coeAcquisitionFlowPresenter.ToggleMessage);
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 87 / 0;
        }
        return null;
    }

    private static final Unit FlutterError(CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(coeAcquisitionFlowPresenter, "");
            IReporter iReporter = coeAcquisitionFlowPresenter.WakelockPlusApiCompanion;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(coeAcquisitionFlowPresenter, "");
        IReporter iReporter2 = coeAcquisitionFlowPresenter.WakelockPlusApiCompanion;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanioncodec2 + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void FlutterError(SuitabilityAcceptRequest p0, final CoeOrderRequest p1, final boolean p2) {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.ToggleMessage;
        Flowable<Integer> flowableSubscribeOn = WakelockPlusApiCodec().ColorUtils(p0).observeOn(this.ToggleMessageCompanion).subscribeOn(this.Messages_gKt);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 111;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$91yK3m76jDDbIMCyWfd6Nu17JME = CoeAcquisitionFlowPresenter.$r8$lambda$91yK3m76jDDbIMCyWfd6Nu17JME(this.ColorUtilsCompanion, (Subscription) obj);
                int i5 = IsEnabledMessageCompanion + 41;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 88 / 0;
                }
                return unit$r8$lambda$91yK3m76jDDbIMCyWfd6Nu17JME;
            }
        };
        Flowable<Integer> flowableDoOnSubscribe = flowableSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda11
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 121;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                CoeAcquisitionFlowPresenter.$r8$lambda$RWR_lLCG2ajxPTEakHRzwEksang(function1, obj);
                int i5 = FlutterError + 53;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 50 / 0;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda15
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 93;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter = this.ColorUtils;
                Integer num = (Integer) obj;
                if (i4 != 0) {
                    return CoeAcquisitionFlowPresenter.m255$r8$lambda$pvKnOx4LA7F4RNqVMtfOg6EGQ(coeAcquisitionFlowPresenter, num);
                }
                CoeAcquisitionFlowPresenter.m255$r8$lambda$pvKnOx4LA7F4RNqVMtfOg6EGQ(coeAcquisitionFlowPresenter, num);
                throw null;
            }
        };
        Flowable<Integer> flowableDoOnError = flowableDoOnSubscribe.doOnNext(new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda16
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 25;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    CoeAcquisitionFlowPresenter.$r8$lambda$CTG9VL0zncVyGUSP9EfRod1Kde4(function12, obj);
                    throw null;
                }
                CoeAcquisitionFlowPresenter.$r8$lambda$CTG9VL0zncVyGUSP9EfRod1Kde4(function12, obj);
                int i4 = IsEnabledMessage + 113;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
            }
        }).doOnError(ICustomTabsCallbackDefault());
        final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda17
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 13;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter = this.ColorUtils;
                if (i4 == 0) {
                    return CoeAcquisitionFlowPresenter.$r8$lambda$ckfNXIYz7cTu2z0UVwxUgGFyG4M(coeAcquisitionFlowPresenter, p1, p2, (Integer) obj);
                }
                CoeAcquisitionFlowPresenter.$r8$lambda$ckfNXIYz7cTu2z0UVwxUgGFyG4M(coeAcquisitionFlowPresenter, p1, p2, (Integer) obj);
                throw null;
            }
        };
        Consumer<? super Integer> consumer = new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda18
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 105;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                CoeAcquisitionFlowPresenter.m256$r8$lambda$t4vVOaumBhTYF9AQgw0WbOH8fQ(function13, obj);
                int i5 = IsEnabledMessageCompanion + 53;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 7 / 0;
                }
            }
        };
        final Function1 function14 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda19
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 91;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$Qt47uo49cBJcFz37_LkhzrmVmaw = CoeAcquisitionFlowPresenter.$r8$lambda$Qt47uo49cBJcFz37_LkhzrmVmaw(this.IsEnabledMessage, (Throwable) obj);
                int i5 = FlutterError + 77;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 50 / 0;
                }
                return unit$r8$lambda$Qt47uo49cBJcFz37_LkhzrmVmaw;
            }
        };
        compositeDisposable.ColorUtilsCompanion(flowableDoOnError.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda20
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 89;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                CoeAcquisitionFlowPresenter.$r8$lambda$vHnx9xycWVVOxy0vXtSMNvo9Ngo(function14, obj);
                int i5 = FlutterError + 89;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 32 / 0;
                }
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 0 / 0;
        }
    }

    private static final Unit IsEnabledMessageCompanion(CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(coeAcquisitionFlowPresenter, "");
        coeAcquisitionFlowPresenter._CREATION().showLoading();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 80 / 0;
        }
        return unit;
    }

    private static final void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(coeAcquisitionFlowPresenter, "");
            coeAcquisitionFlowPresenter._CREATION().showLoading();
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(coeAcquisitionFlowPresenter, "");
        coeAcquisitionFlowPresenter._CREATION().showLoading();
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(coeAcquisitionFlowPresenter, "");
        IReporter iReporter = coeAcquisitionFlowPresenter.WakelockPlusApiCompanion;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessageCompanion(br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter r4, br.com.xp.productoperations.acquisition.domain.model.CoeOrderRequest r5, boolean r6, java.lang.Integer r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter.WakelockPlusApiCompanioncodec2 = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L29
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            int r1 = r7.intValue()
            boolean r1 = br.com.xp.shared.extensions.KotlinExtensionsKt.IsEnabledMessage(r1)
            r3 = 88
            int r3 = r3 / 0
            if (r1 == 0) goto L49
            goto L3c
        L29:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            int r1 = r7.intValue()
            boolean r1 = br.com.xp.shared.extensions.KotlinExtensionsKt.IsEnabledMessage(r1)
            if (r1 == 0) goto L49
        L3c:
            int r7 = br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter.WakelockPlusApiCompanioncodec2
            int r7 = r7 + 97
            int r1 = r7 % 128
            br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter.WakelockPlusApiCompanionExternalSyntheticLambda0 = r1
            int r7 = r7 % r0
            r4.IsEnabledMessageCompanion(r5, r2, r6)
            goto L70
        L49:
            int r5 = r7.intValue()
            boolean r5 = br.com.xp.shared.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(r5)
            if (r5 == 0) goto L62
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView r5 = r4._CREATION()
            r5.ToggleMessageCompanion()
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView r4 = r4._CREATION()
            r4.hideLoadingNow()
            goto L70
        L62:
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView r5 = r4._CREATION()
            r5.ArtificialStackFrames()
            br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract$IView r4 = r4._CREATION()
            r4.hideLoadingNow()
        L70:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            int r5 = br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter.WakelockPlusApiCompanioncodec2
            int r5 = r5 + 43
            int r6 = r5 % 128
            br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter.WakelockPlusApiCompanionExternalSyntheticLambda0 = r6
            int r5 = r5 % r0
            if (r5 != 0) goto L7e
            return r4
        L7e:
            r2.hashCode()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter.IsEnabledMessageCompanion(br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter, br.com.xp.productoperations.acquisition.domain.model.CoeOrderRequest, boolean, java.lang.Integer):kotlin.Unit");
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion(final CoeOrderRequest p0, final boolean p1) {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.ToggleMessage;
        Single<Pair<Boolean, Customer>> singleIsEnabledMessageCompanion = WakelockPlusApiCodec().IsEnabledMessageCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda21
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 67;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(CoeAcquisitionFlowPresenter.$r8$lambda$wp60vbCF0VkcSKOpuXPj9_m87G8((Pair) obj));
                if (i4 != 0) {
                    int i5 = 65 / 0;
                }
                return boolValueOf;
            }
        };
        Single<Pair<Boolean, Customer>> single = singleIsEnabledMessageCompanion.filter(new Predicate() { // from class: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 7;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    CoeAcquisitionFlowPresenter.$r8$lambda$4NkzcCGhb6hERkKNwuXRddgafjI(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                boolean z$r8$lambda$4NkzcCGhb6hERkKNwuXRddgafjI = CoeAcquisitionFlowPresenter.$r8$lambda$4NkzcCGhb6hERkKNwuXRddgafjI(function1, obj);
                int i4 = ColorUtilsCompanion + 117;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return z$r8$lambda$4NkzcCGhb6hERkKNwuXRddgafjI;
            }
        }).toSingle();
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 81;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter = this.IsEnabledMessage;
                if (i4 != 0) {
                    return CoeAcquisitionFlowPresenter.$r8$lambda$rG4i352uNyhho9FxOHQwbdYnJvk(coeAcquisitionFlowPresenter, p0, (Pair) obj);
                }
                CoeAcquisitionFlowPresenter.$r8$lambda$rG4i352uNyhho9FxOHQwbdYnJvk(coeAcquisitionFlowPresenter, p0, (Pair) obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single singleSubscribeOn = single.flatMap(new Function() { // from class: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                SingleSource singleSource$r8$lambda$45R8d0MtLffwdnjoituMHhJOzJw;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 53;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    singleSource$r8$lambda$45R8d0MtLffwdnjoituMHhJOzJw = CoeAcquisitionFlowPresenter.$r8$lambda$45R8d0MtLffwdnjoituMHhJOzJw(function12, obj);
                    int i4 = 99 / 0;
                } else {
                    singleSource$r8$lambda$45R8d0MtLffwdnjoituMHhJOzJw = CoeAcquisitionFlowPresenter.$r8$lambda$45R8d0MtLffwdnjoituMHhJOzJw(function12, obj);
                }
                int i5 = FlutterError + 123;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return singleSource$r8$lambda$45R8d0MtLffwdnjoituMHhJOzJw;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).observeOn(this.ToggleMessageCompanion).subscribeOn(this.Messages_gKt);
        final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 67;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$IAMBvg5XOBMfNyIZNvk5VxClHcM = CoeAcquisitionFlowPresenter.$r8$lambda$IAMBvg5XOBMfNyIZNvk5VxClHcM(this.ColorUtilsCompanion, (Disposable) obj);
                int i5 = IsEnabledMessageCompanion + 87;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$IAMBvg5XOBMfNyIZNvk5VxClHcM;
            }
        };
        Single singleDoOnError = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 79;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                CoeAcquisitionFlowPresenter.$r8$lambda$DLfmdGU0I3631TSIxUfa4CWezMg(function13, obj);
                int i5 = ColorUtils + 67;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }).doFinally(new Action() { // from class: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 57;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                CoeAcquisitionFlowPresenter.$r8$lambda$MhtKeZIl87y0TxUzAbUZZi3UYMc(this.IsEnabledMessageCompanion);
                int i5 = IsEnabledMessage + 17;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }).doOnError(ICustomTabsCallbackDefault());
        final Function1 function14 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 43;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter = this.IsEnabledMessageCompanion;
                if (i4 != 0) {
                    return CoeAcquisitionFlowPresenter.$r8$lambda$MawMn4yvskkkJikNkSTg9H8lnj4(coeAcquisitionFlowPresenter, p0, p1, (Pair) obj);
                }
                CoeAcquisitionFlowPresenter.$r8$lambda$MawMn4yvskkkJikNkSTg9H8lnj4(coeAcquisitionFlowPresenter, p0, p1, (Pair) obj);
                throw null;
            }
        };
        Consumer consumer = new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 125;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                CoeAcquisitionFlowPresenter.m254$r8$lambda$1vtRVSlmxCgirmq4Y467tBfD5o(function14, obj);
                if (i4 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function15 = new Function1() { // from class: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 91;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$yEtwiGHqNls93ilG2ZG1mme8ptY = CoeAcquisitionFlowPresenter.$r8$lambda$yEtwiGHqNls93ilG2ZG1mme8ptY(this.ColorUtils, (Throwable) obj);
                int i5 = ColorUtilsCompanion + 7;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$yEtwiGHqNls93ilG2ZG1mme8ptY;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnError.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.acquisition.presentation.coe.CoeAcquisitionFlowPresenter$$ExternalSyntheticLambda22
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 79;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                CoeAcquisitionFlowPresenter.$r8$lambda$uaQuljru1D4LVkK1O2bS7WlVwbU(function15, obj);
                if (i4 != 0) {
                    throw null;
                }
            }
        }));
        int i2 = WakelockPlusApiCompanioncodec2 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 4 / 0;
        }
    }

    private static final boolean ColorUtils(Function1 function1, Object obj) {
        boolean zBooleanValue;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
            int i3 = 54 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return zBooleanValue;
        }
        throw null;
    }

    private static final boolean IsEnabledMessage(Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pair, "");
            return ((Boolean) pair.getFirst()).booleanValue();
        }
        Intrinsics.checkNotNullParameter(pair, "");
        int i3 = 37 / 0;
        return ((Boolean) pair.getFirst()).booleanValue();
    }

    private static final SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 5;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 101;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    private static final SingleSource FlutterError(CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter, CoeOrderRequest coeOrderRequest, Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(coeAcquisitionFlowPresenter, "");
        Intrinsics.checkNotNullParameter(coeOrderRequest, "");
        Intrinsics.checkNotNullParameter(pair, "");
        Single<Pair<Integer, CreateOrderGenericResponse>> singleColorUtils = coeAcquisitionFlowPresenter.WakelockPlusApiCodec().ColorUtils(coeOrderRequest, (Customer) pair.getSecond(), coeAcquisitionFlowPresenter.CoroutineDebuggingKt(), coeAcquisitionFlowPresenter.WakelockPlusApiCompanioncodec2(), coeAcquisitionFlowPresenter.ICustomTabsCallback_Parcel());
        int i4 = WakelockPlusApiCompanioncodec2 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return singleColorUtils;
        }
        throw null;
    }

    private static final Unit ColorUtils(CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(coeAcquisitionFlowPresenter, "");
        coeAcquisitionFlowPresenter._CREATION().showLoading();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final void FlutterError(CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(coeAcquisitionFlowPresenter, "");
        coeAcquisitionFlowPresenter._CREATION().hideLoadingNow();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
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

    private static final Unit IsEnabledMessageCompanion(CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter, CoeOrderRequest coeOrderRequest, boolean z, Pair pair) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(coeAcquisitionFlowPresenter, "");
        Intrinsics.checkNotNullParameter(coeOrderRequest, "");
        if (KotlinExtensionsKt.IsEnabledMessage(((Number) pair.getFirst()).intValue())) {
            coeAcquisitionFlowPresenter.IsEnabledMessage(coeOrderRequest, z, ((CreateOrderGenericResponse) pair.getSecond()).getId());
        } else if (!KotlinExtensionsKt.IsEnabledMessageCompanion(((Number) pair.getFirst()).intValue())) {
            Intrinsics.checkNotNull(pair);
            IsEnabledMessageCompanion(-399750312, new Object[]{coeAcquisitionFlowPresenter, pair}, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 399750316);
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
        } else {
            int i4 = WakelockPlusApiCompanioncodec2 + 37;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.checkNotNull(pair);
            coeAcquisitionFlowPresenter.IsEnabledMessageCompanion((Pair<Integer, CreateOrderGenericResponse>) pair);
        }
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtils(CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(coeAcquisitionFlowPresenter, "");
        IReporter iReporter = coeAcquisitionFlowPresenter.WakelockPlusApiCompanion;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Object obj = null;
        AcquisitionFlowContract.IView.DefaultImpls.showCreateOrderError$default(coeAcquisitionFlowPresenter._CREATION(), null, 1, null);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter = (CoeAcquisitionFlowPresenter) objArr[0];
        OrderRequest orderRequest = (OrderRequest) objArr[1];
        ((Boolean) objArr[2]).booleanValue();
        String str = (String) objArr[3];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orderRequest, "");
        Intrinsics.checkNotNullParameter(str, "");
        String strWakelockPlusApiCompanionExternalSyntheticLambda1 = coeAcquisitionFlowPresenter.WakelockPlusApiCompanionExternalSyntheticLambda1();
        ArrayList arrayList = new ArrayList();
        List listListOf = CollectionsKt.listOf((Object[]) new EventStatus[]{new EventStatus("Solicitação", "Aplicação solicitada.", true), new EventStatus("Fim do período de reserva", "Fechamento do período de reservas. Para concluir a solicitação é necessário que o valor esteja disponível em conta na XP.", true), new EventStatus("Liquidação", "A liquidação financeira acontecerá de acordo com as regras do COE.", false)});
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Valor da aplicação", KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(coeAcquisitionFlowPresenter.ICustomTabsCallbackStubProxy()))}));
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Data da aplicação", coeAcquisitionFlowPresenter.ICustomTabsCallbackStub()}));
        String schedulerDate = coeAcquisitionFlowPresenter.ArtificialStackFrames().getValidations().getSchedulerDate();
        Intrinsics.checkNotNull(schedulerDate);
        arrayList.add(CollectionsKt.listOf((Object[]) new String[]{"Fim das reservas", schedulerDate}));
        SuccessViewInfo successViewInfo = new SuccessViewInfo("Solicitação de aplicação realizada com sucesso.", strWakelockPlusApiCompanionExternalSyntheticLambda1, arrayList, listListOf, "Para a aplicação ser processada, o valor solicitado deve estar disponível em conta corrente da XP no último dia do período de reserva, caso contrário será automaticamente cancelada. A liquidação será feita no primeiro dia útil após o fim do período de reserva");
        coeAcquisitionFlowPresenter.IsEnabledMessageCompanion(str, coeAcquisitionFlowPresenter.ArtificialStackFrames());
        AcquisitionFlowContract.IView.DefaultImpls.showCreateOrderSuccess$default(coeAcquisitionFlowPresenter._CREATION(), successViewInfo, OrderProductValidationKt.ColorUtilsCompanion(orderRequest.getSignatureKeys()), null, 4, null);
        int i2 = WakelockPlusApiCompanioncodec2 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private final void IsEnabledMessageCompanion(Pair<Integer, CreateOrderGenericResponse> p0) {
        int i = 2 % 2;
        this.WakelockPlusApiCompanion.FlutterError(new CoeCreateOrderException("Not Authorized - Digital Signature Error", p0.getFirst().intValue()));
        _CREATION().ToggleMessageCompanion();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter = (CoeAcquisitionFlowPresenter) objArr[0];
        Pair pair = (Pair) objArr[1];
        int i = 2 % 2;
        IReporter iReporter = coeAcquisitionFlowPresenter.WakelockPlusApiCompanion;
        String message = ((CreateOrderGenericResponse) pair.getSecond()).getMessage();
        if (message == null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 43;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            message = "Desculpe, estamos com uma instabilidade no momento e não foi possível completar a operação. Tente novamente mais tarde";
        }
        iReporter.FlutterError(new CoeCreateOrderException(message, ((Number) pair.getFirst()).intValue()));
        AcquisitionFlowContract.IView iView_CREATION = coeAcquisitionFlowPresenter._CREATION();
        String message2 = ((CreateOrderGenericResponse) pair.getSecond()).getMessage();
        iView_CREATION.WakelockPlusApiCompanion(message2 != null ? message2 : "Desculpe, estamos com uma instabilidade no momento e não foi possível completar a operação. Tente novamente mais tarde");
        int i4 = WakelockPlusApiCompanioncodec2 + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 35 / 0;
        }
        return null;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        boolean zAreEqual = Intrinsics.areEqual(p0, "assetAgreementSigned");
        Boolean bool = Boolean.TRUE;
        if (zAreEqual) {
            int i4 = WakelockPlusApiCompanioncodec2 + 67;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            CoeOrderRequest coeOrder = ArtificialStackFrames().getCoeOrder();
            Intrinsics.checkNotNull(coeOrder);
            coeOrder.setAssetAgreementSigned(bool);
            int i6 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
            WakelockPlusApiCompanioncodec2 = i6 % 128;
            int i7 = i6 % 2;
        } else if (!(!Intrinsics.areEqual(p0, "generalAgreementSigned"))) {
            CoeOrderRequest coeOrder2 = ArtificialStackFrames().getCoeOrder();
            Intrinsics.checkNotNull(coeOrder2);
            coeOrder2.setGeneralAgreementSigned(bool);
        }
        for (TermItem termItem : ArtificialStackFrames().getValidations().getTerms()) {
            if (Intrinsics.areEqual(termItem.getKey(), p0)) {
                termItem.setChecked(true);
                IsEnabledMessageCompanion(false);
                int i8 = WakelockPlusApiCompanioncodec2 + 45;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i8 % 128;
                int i9 = i8 % 2;
                return;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter = (CoeAcquisitionFlowPresenter) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 5;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        Object obj = null;
        String str = coeAcquisitionFlowPresenter.ColorUtilsCompanion;
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 79;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter = (CoeAcquisitionFlowPresenter) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionFlowContract.IView iView = coeAcquisitionFlowPresenter.IsEnabledMessageCompanion;
        if (i4 != 0) {
            int i5 = 72 / 0;
        }
        int i6 = i2 + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        int i7 = i6 % 2;
        return iView;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter = (CoeAcquisitionFlowPresenter) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        String str = coeAcquisitionFlowPresenter.ColorUtils;
        if (i3 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void ColorUtilsCompanion() {
        IsEnabledMessageCompanion(-1004892875, new Object[]{this}, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 1004892881);
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final void IsEnabledMessage(OrderRequest p0, boolean p1, String p2) {
        IsEnabledMessageCompanion(-127659621, new Object[]{this, p0, Boolean.valueOf(p1), p2}, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 127659626);
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.QuantityAcquisitionFlowPresenter, br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final AcquisitionFlowContract.IView _CREATION() {
        return (AcquisitionFlowContract.IView) IsEnabledMessageCompanion(-928106448, new Object[]{this}, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 928106449);
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.QuantityAcquisitionFlowPresenter, br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final OrderProductValidation ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 19;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        OrderProductValidation orderProductValidation = this.FlutterError;
        int i5 = i2 + 83;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            return orderProductValidation;
        }
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.QuantityAcquisitionFlowPresenter, br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final String WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return (String) IsEnabledMessageCompanion(473062938, new Object[]{this}, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -473062935);
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.QuantityAcquisitionFlowPresenter, br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final AcquisitionFlowContract.IInteractor WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 7;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionFlowContract.IInteractor iInteractor = this.IsEnabledMessage;
        int i5 = i2 + 125;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return iInteractor;
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.QuantityAcquisitionFlowPresenter, br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter
    public final String WakelockPlusApiCompanioncodec2() {
        return (String) IsEnabledMessageCompanion(307972287, new Object[]{this}, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -307972287);
    }

    @Override // br.com.xp.productoperations.acquisition.presentation.BaseProductPresenter, br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IProductPresenter
    public final void IsEnabledMessageCompanion(CoeOrderRequest p0, SuitabilityAcceptRequest p1, boolean p2) {
        IsEnabledMessageCompanion(-1887737903, new Object[]{this, p0, p1, Boolean.valueOf(p2)}, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 1887737905);
    }

    private final void ColorUtils(Pair<Integer, CreateOrderGenericResponse> p0) {
        IsEnabledMessageCompanion(-399750312, new Object[]{this, p0}, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 399750316);
    }

    public static /* synthetic */ Unit $r8$lambda$yEtwiGHqNls93ilG2ZG1mme8ptY(CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(coeAcquisitionFlowPresenter, th);
        }
        ColorUtils(coeAcquisitionFlowPresenter, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ boolean $r8$lambda$wp60vbCF0VkcSKOpuXPj9_m87G8(Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessage = IsEnabledMessage(pair);
        int i4 = WakelockPlusApiCompanioncodec2 + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return zIsEnabledMessage;
    }

    public static /* synthetic */ void $r8$lambda$vHnx9xycWVVOxy0vXtSMNvo9Ngo(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$uaQuljru1D4LVkK1O2bS7WlVwbU(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$t4vVOau-mBhTYF9AQgw0WbOH8fQ */
    public static /* synthetic */ void m256$r8$lambda$t4vVOaumBhTYF9AQgw0WbOH8fQ(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ SingleSource $r8$lambda$rG4i352uNyhho9FxOHQwbdYnJvk(CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter, CoeOrderRequest coeOrderRequest, Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(coeAcquisitionFlowPresenter, coeOrderRequest, pair);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceFlutterError;
    }

    /* JADX INFO: renamed from: $r8$lambda$pvKnOx4LA7F4RNqVMt--fOg6EGQ */
    public static /* synthetic */ Unit m255$r8$lambda$pvKnOx4LA7F4RNqVMtfOg6EGQ(CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter, Integer num) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(coeAcquisitionFlowPresenter);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 57;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 34 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void $r8$lambda$duNuphmUrjjoggC78V7_bCZwjKo(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        if (i3 == 0) {
            int i4 = 33 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 31 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$ckfNXIYz7cTu2z0UVwxUgGFyG4M(CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter, CoeOrderRequest coeOrderRequest, boolean z, Integer num) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(coeAcquisitionFlowPresenter, coeOrderRequest, z, num);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$RWR_lLCG2ajxPTEakHRzwEksang(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanioncodec2(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 60 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$Qt47uo49cBJcFz37_LkhzrmVmaw(CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(coeAcquisitionFlowPresenter, th);
        if (i3 == 0) {
            int i4 = 38 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$MhtKeZIl87y0TxUzAbUZZi3UYMc(CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(coeAcquisitionFlowPresenter);
        if (i3 == 0) {
            int i4 = 3 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$MawMn4yvskkkJikNkSTg9H8lnj4(CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter, CoeOrderRequest coeOrderRequest, boolean z, Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(coeAcquisitionFlowPresenter, coeOrderRequest, z, pair);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(coeAcquisitionFlowPresenter, coeOrderRequest, z, pair);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 17;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$LXfLEujW8q1bgVD0R6JQHLF_1Bg(SuitabilityAcceptRequest suitabilityAcceptRequest, CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter, CoeOrderRequest coeOrderRequest, boolean z, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(suitabilityAcceptRequest, coeAcquisitionFlowPresenter, coeOrderRequest, z, bool);
        int i4 = WakelockPlusApiCompanioncodec2 + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit $r8$lambda$ISGi1GbR50tGhpu3ETA4WcLqYPs(CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(coeAcquisitionFlowPresenter, th);
        }
        FlutterError(coeAcquisitionFlowPresenter, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$IAMBvg5XOBMfNyIZNvk5VxClHcM(CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(coeAcquisitionFlowPresenter);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$DLfmdGU0I3631TSIxUfa4CWezMg(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        FlutterError(function1, obj);
        if (i3 != 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$CTG9VL0zncVyGUSP9EfRod1Kde4(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$91yK3m76jDDbIMCyWfd6Nu17JME(CoeAcquisitionFlowPresenter coeAcquisitionFlowPresenter, Subscription subscription) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(coeAcquisitionFlowPresenter);
        }
        IsEnabledMessageCompanion(coeAcquisitionFlowPresenter);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$6JOvS5cksei5JD72l6U57QTDt_Y(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ boolean $r8$lambda$4NkzcCGhb6hERkKNwuXRddgafjI(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(function1, obj);
        }
        ColorUtils(function1, obj);
        throw null;
    }

    public static /* synthetic */ SingleSource $r8$lambda$45R8d0MtLffwdnjoituMHhJOzJw(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        if (i3 == 0) {
            int i4 = 77 / 0;
        }
        return singleSourceIsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$1vtRVSlmxCg-irmq4Y467tBfD5o */
    public static /* synthetic */ void m254$r8$lambda$1vtRVSlmxCgirmq4Y467tBfD5o(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }
}
