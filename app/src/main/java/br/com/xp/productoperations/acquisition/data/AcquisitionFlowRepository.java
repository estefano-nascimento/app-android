package br.com.xp.productoperations.acquisition.data;

import br.com.xp.base.SignatureKeys;
import br.com.xp.productoperations.acquisition.data.service.AcquisitionFlowService;
import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract;
import br.com.xp.productoperations.acquisition.domain.model.BaseOrderResponse;
import br.com.xp.productoperations.acquisition.domain.model.CoeOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.CreateOrderGenericResponse;
import br.com.xp.productoperations.acquisition.domain.model.FixedIncomeOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.FundsOrderRequest;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.domain.model.PrivateCreditValidation;
import br.com.xp.productoperations.acquisition.domain.model.TreasuryOrderRequest;
import br.com.xp.productoperations.acquisition.presentation.treasury.model.DateValid;
import br.com.xp.productoperations.suitability.data.service.model.SuitabilityAcceptRequest;
import br.com.xp.productoperations.terms.data.service.model.AcceptTermResponse;
import br.com.xpinc.riskgenius.geniusenable.BuildConfig;
import io.reactivex.Flowable;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ5\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u00072\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000e0\u00072\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u000e0\u00172\u0006\u0010\u0003\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0019J3\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u000e0\u00172\u0006\u0010\u0003\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u001cJ3\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u000e0\u00172\u0006\u0010\u0003\u001a\u00020\u001d2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u001eJ3\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u000e0\u00172\u0006\u0010\u0003\u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!J+\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u000e0\u00172\u0006\u0010\u0003\u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\t\u0010\"J+\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u000e0\u00072\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020'0\u00172\u0006\u0010\u0003\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\t\u0010(J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020)0\u0017H\u0016¢\u0006\u0004\b\t\u0010*R\u0014\u0010%\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010+"}, d2 = {"Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowRepository;", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IRepository;", "Lbr/com/xp/productoperations/acquisition/data/service/AcquisitionFlowService;", "p0", "<init>", "(Lbr/com/xp/productoperations/acquisition/data/service/AcquisitionFlowService;)V", "", "Lio/reactivex/Flowable;", "Lbr/com/xp/productoperations/acquisition/presentation/treasury/model/DateValid;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Flowable;", "", "p1", "p2", "Lretrofit2/Response;", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "IsEnabledMessageCompanion", "(ILjava/lang/String;Ljava/lang/String;)Lio/reactivex/Flowable;", "Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;", "Lokhttp3/ResponseBody;", "FlutterError", "(Ljava/lang/String;Lbr/com/xp/productoperations/suitability/data/service/model/SuitabilityAcceptRequest;)Lio/reactivex/Flowable;", "Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/BaseOrderResponse;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;ILjava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderGenericResponse;", "(Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;ILjava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;ILjava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;", "ColorUtils", "(Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;ILjava/lang/String;)Lio/reactivex/Single;", "(Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;I)Lio/reactivex/Single;", "Lbr/com/xp/base/SignatureKeys;", "Lbr/com/xp/productoperations/terms/data/service/model/AcceptTermResponse;", "ColorUtilsCompanion", "(Ljava/lang/String;Lbr/com/xp/base/SignatureKeys;)Lio/reactivex/Flowable;", "Lbr/com/xp/productoperations/acquisition/domain/model/PrivateCreditValidation;", "(Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;)Lio/reactivex/Single;", "", "()Lio/reactivex/Single;", "Lbr/com/xp/productoperations/acquisition/data/service/AcquisitionFlowService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionFlowRepository implements AcquisitionFlowContract.IRepository {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final AcquisitionFlowService ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i6;
        int i8 = (~(i7 | i5)) | i4;
        int i9 = ~i5;
        int i10 = ~i4;
        int i11 = (~(i9 | i10)) | i6;
        int i12 = (~(i4 | i9 | i6)) | (~(i7 | i9 | i10)) | (~(i10 | i5 | i6));
        int i13 = i5 + i6 + i2 + ((-104759182) * i3) + ((-453318476) * i);
        int i14 = i13 * i13;
        int i15 = (i5 * 1504131295) + 1805123584 + (1504131295 * i6) + (179255518 * i8) + ((-358511036) * i11) + ((-179255518) * i12) + (1324875776 * i2) + (711983104 * i3) + (1180696576 * i) + (1022754816 * i14);
        int i16 = ((i5 * (-1431886989)) - 1507491630) + (i6 * (-1431886989)) + (i8 * (-122)) + (i11 * 244) + (i12 * 122) + (i2 * (-1431886867)) + (i3 * 722567050) + (i * (-1618605404)) + (i14 * 297664512);
        if (i15 + (i16 * i16 * (-277217280)) != 1) {
            return FlutterError(objArr);
        }
        AcquisitionFlowRepository acquisitionFlowRepository = (AcquisitionFlowRepository) objArr[0];
        CoeOrderRequest coeOrderRequest = (CoeOrderRequest) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int i17 = 2 % 2;
        int i18 = IsEnabledMessage + 55;
        FlutterError = i18 % 128;
        int i19 = i18 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(coeOrderRequest, "");
        AcquisitionFlowService acquisitionFlowService = acquisitionFlowRepository.ColorUtilsCompanion;
        String strValueOf = String.valueOf(coeOrderRequest.getOrderId());
        String notificationId = coeOrderRequest.getNotificationId();
        if (notificationId == null) {
            int i20 = FlutterError + 27;
            IsEnabledMessage = i20 % 128;
            int i21 = i20 % 2;
        } else {
            str = notificationId;
        }
        return acquisitionFlowService.ColorUtilsCompanion(coeOrderRequest, iIntValue, strValueOf, str);
    }

    @Inject
    public AcquisitionFlowRepository(AcquisitionFlowService acquisitionFlowService) {
        Intrinsics.checkNotNullParameter(acquisitionFlowService, "");
        this.ColorUtilsCompanion = acquisitionFlowService;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IRepository
    public final Flowable<DateValid> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Flowable<DateValid> flowableIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage(p0);
        int i4 = IsEnabledMessage + 115;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 18 / 0;
        }
        return flowableIsEnabledMessage;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IRepository
    public final Flowable<Response<OrderProductValidation>> IsEnabledMessageCompanion(int p0, String p1, String p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p1, "");
            return this.ColorUtilsCompanion.IsEnabledMessage(p0, p1, p2);
        }
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtilsCompanion.IsEnabledMessage(p0, p1, p2);
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IRepository
    public final Flowable<Response<ResponseBody>> FlutterError(String p0, SuitabilityAcceptRequest p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0, p1);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Flowable<Response<ResponseBody>> flowableIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0, p1);
        int i3 = IsEnabledMessage + 89;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return flowableIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        AcquisitionFlowRepository acquisitionFlowRepository = (AcquisitionFlowRepository) objArr[0];
        FundsOrderRequest fundsOrderRequest = (FundsOrderRequest) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        String str = (String) objArr[3];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str2 = "";
        Intrinsics.checkNotNullParameter(fundsOrderRequest, "");
        Intrinsics.checkNotNullParameter(str, "");
        AcquisitionFlowService acquisitionFlowService = acquisitionFlowRepository.ColorUtilsCompanion;
        String notificationId = fundsOrderRequest.getNotificationId();
        if (notificationId == null) {
            int i4 = FlutterError + 85;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } else {
            str2 = notificationId;
        }
        Single<Response<BaseOrderResponse>> singleColorUtils = acquisitionFlowService.ColorUtils(fundsOrderRequest, iIntValue, str, str2);
        int i6 = FlutterError + 83;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return singleColorUtils;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IRepository
    public final Single<Response<CreateOrderGenericResponse>> IsEnabledMessageCompanion(TreasuryOrderRequest p0, int p1, String p2) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p2, "");
            p0.getNotificationId();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        AcquisitionFlowService acquisitionFlowService = this.ColorUtilsCompanion;
        String notificationId = p0.getNotificationId();
        Single<Response<CreateOrderGenericResponse>> singleIsEnabledMessage = acquisitionFlowService.IsEnabledMessage(p0, p1, p2, notificationId != null ? notificationId : "");
        int i3 = IsEnabledMessage + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return singleIsEnabledMessage;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IRepository
    public final Single<Response<BaseOrderResponse>> IsEnabledMessage(FixedIncomeOrderRequest p0, int p1, String p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        AcquisitionFlowService acquisitionFlowService = this.ColorUtilsCompanion;
        String notificationId = p0.getNotificationId();
        if (notificationId == null) {
            int i4 = FlutterError + 123;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 54 / 0;
            }
        } else {
            str = notificationId;
        }
        return acquisitionFlowService.ColorUtils(p0, p1, p2, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041 A[PHI: r1 r3
      0x0041: PHI (r1v7 br.com.xp.productoperations.acquisition.data.service.AcquisitionFlowService) = 
      (r1v4 br.com.xp.productoperations.acquisition.data.service.AcquisitionFlowService)
      (r1v8 br.com.xp.productoperations.acquisition.data.service.AcquisitionFlowService)
     binds: [B:8:0x002f, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r3v4 java.lang.String) = (r3v0 java.lang.String), (r3v5 java.lang.String) binds: [B:8:0x002f, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031 A[PHI: r1
      0x0031: PHI (r1v5 br.com.xp.productoperations.acquisition.data.service.AcquisitionFlowService) = 
      (r1v4 br.com.xp.productoperations.acquisition.data.service.AcquisitionFlowService)
      (r1v8 br.com.xp.productoperations.acquisition.data.service.AcquisitionFlowService)
     binds: [B:8:0x002f, B:5:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Single<retrofit2.Response<br.com.xp.productoperations.acquisition.domain.model.CreateOrderGenericResponse>> ColorUtils(br.com.xp.productoperations.acquisition.domain.model.CoeOrderRequest r6, int r7, java.lang.String r8) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.acquisition.data.AcquisitionFlowRepository.IsEnabledMessage
            int r1 = r1 + 61
            int r2 = r1 % 128
            br.com.xp.productoperations.acquisition.data.AcquisitionFlowRepository.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r2)
            br.com.xp.productoperations.acquisition.data.service.AcquisitionFlowService r1 = r5.ColorUtilsCompanion
            java.lang.String r3 = r6.getNotificationId()
            r4 = 78
            int r4 = r4 / 0
            if (r3 != 0) goto L41
            goto L31
        L23:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r2)
            br.com.xp.productoperations.acquisition.data.service.AcquisitionFlowService r1 = r5.ColorUtilsCompanion
            java.lang.String r3 = r6.getNotificationId()
            if (r3 != 0) goto L41
        L31:
            int r3 = br.com.xp.productoperations.acquisition.data.AcquisitionFlowRepository.FlutterError
            int r3 = r3 + 87
            int r4 = r3 % 128
            br.com.xp.productoperations.acquisition.data.AcquisitionFlowRepository.IsEnabledMessage = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L42
            r0 = 23
            int r0 = r0 / 0
            goto L42
        L41:
            r2 = r3
        L42:
            io.reactivex.Single r6 = r1.IsEnabledMessage(r6, r7, r8, r2)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.data.AcquisitionFlowRepository.ColorUtils(br.com.xp.productoperations.acquisition.domain.model.CoeOrderRequest, int, java.lang.String):io.reactivex.Single");
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IRepository
    public final Flowable<Response<AcceptTermResponse>> ColorUtilsCompanion(String p0, SignatureKeys p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            return this.ColorUtilsCompanion.IsEnabledMessage(p0, p1);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtilsCompanion.IsEnabledMessage(p0, p1);
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IRepository
    public final Single<PrivateCreditValidation> IsEnabledMessage(FixedIncomeOrderRequest p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<PrivateCreditValidation> singleIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0);
        int i4 = IsEnabledMessage + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 76 / 0;
        }
        return singleIsEnabledMessageCompanion;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IRepository
    public final Single<Boolean> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion.FlutterError();
        }
        this.ColorUtilsCompanion.FlutterError();
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IRepository
    public final Single<Response<CreateOrderGenericResponse>> IsEnabledMessage(CoeOrderRequest p0, int p1) {
        Object[] objArr = {this, p0, Integer.valueOf(p1)};
        return (Single) IsEnabledMessageCompanion(BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage(), 425316816, -425316815, objArr);
    }

    @Override // br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract.IRepository
    public final Single<Response<BaseOrderResponse>> IsEnabledMessage(FundsOrderRequest p0, int p1, String p2) {
        Object[] objArr = {this, p0, Integer.valueOf(p1), p2};
        return (Single) IsEnabledMessageCompanion(BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage(), BuildConfig.IsEnabledMessage(), 43169540, -43169540, objArr);
    }
}
