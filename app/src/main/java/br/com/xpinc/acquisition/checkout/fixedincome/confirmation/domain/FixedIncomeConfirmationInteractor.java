package br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain;

import br.com.xpinc.acquisition.base.domain.mapper.screen.AcquisitionScreenMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionOrderResultResponse;
import br.com.xpinc.acquisition.base.model.order.AcquisitionOrderRequest;
import br.com.xpinc.acquisition.checkout.fixedincome.confirmation.data.IFixedIncomeConfirmationRepository;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionOrderResultVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import io.flutter.plugins.webviewflutter.PigeonApiWebResourceError;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\r2\u0006\u0010\u0003\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u000f\u0010\u0013J%\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/domain/FixedIncomeConfirmationInteractor;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/domain/IFixedIncomeBuyConfirmationInteractor;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/data/IFixedIncomeConfirmationRepository;", "p0", "Lbr/com/xpinc/acquisition/base/domain/mapper/screen/AcquisitionScreenMapper;", "p1", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultVO;", "p2", "<init>", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/data/IFixedIncomeConfirmationRepository;Lbr/com/xpinc/acquisition/base/domain/mapper/screen/AcquisitionScreenMapper;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;", "", "(Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;Ljava/lang/Boolean;)Lio/reactivex/Single;", "IsEnabledMessageCompanion", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Ljava/lang/Boolean;", "FlutterError", "Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/data/IFixedIncomeConfirmationRepository;", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/base/domain/mapper/screen/AcquisitionScreenMapper;", "IsEnabledMessage", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeConfirmationInteractor implements IFixedIncomeBuyConfirmationInteractor {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AcquisitionScreenMapper IsEnabledMessage;
    private final IFixedIncomeConfirmationRepository FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IMapper<AcquisitionOrderResultResponse, AcquisitionOrderResultVO> ColorUtils;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i3;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = (~((~i) | i8)) | i9;
        int i11 = i3 | i4;
        int i12 = (~(i | i8)) | i9;
        int i13 = i3 + i4 + i2 + (1258674323 * i5) + ((-126594725) * i6);
        int i14 = i13 * i13;
        int i15 = ((-1449289074) * i3) + 1954676736 + ((-212912869) * i4) + (i10 * (-1236376205)) + (i11 * (-1236376205)) + ((-1236376205) * i12) + (1609302016 * i2) + (881065984 * i5) + ((-991690752) * i6) + ((-541982720) * i14);
        int i16 = ((i3 * (-1656160718)) - 817430035) + (i4 * (-1656161339)) + (i10 * 621) + (i11 * 621) + (i12 * 621) + (i2 * (-1656160097)) + (i5 * (-2121497779)) + (i6 * 1378977669) + (i14 * (-275906560));
        if (i15 + (i16 * i16 * (-372375552)) != 1) {
            return FlutterError(objArr);
        }
        final FixedIncomeConfirmationInteractor fixedIncomeConfirmationInteractor = (FixedIncomeConfirmationInteractor) objArr[0];
        AcquisitionOrderRequest acquisitionOrderRequest = (AcquisitionOrderRequest) objArr[1];
        Boolean bool = (Boolean) objArr[2];
        int i17 = 2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionOrderRequest, "");
        Single<AcquisitionOrderResultResponse> singleColorUtilsCompanion = fixedIncomeConfirmationInteractor.FlutterError.ColorUtilsCompanion(acquisitionOrderRequest, bool);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeConfirmationInteractor$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i18 = 2 % 2;
                int i19 = ColorUtilsCompanion + 37;
                IsEnabledMessage = i19 % 128;
                int i20 = i19 % 2;
                AcquisitionOrderResultVO acquisitionOrderResultVOFlutterError = FixedIncomeConfirmationInteractor.FlutterError(this.FlutterError, (AcquisitionOrderResultResponse) obj);
                int i21 = IsEnabledMessage + 5;
                ColorUtilsCompanion = i21 % 128;
                if (i21 % 2 == 0) {
                    return acquisitionOrderResultVOFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        SingleSource map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeConfirmationInteractor$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i18 = 2 % 2;
                int i19 = IsEnabledMessage + 39;
                ColorUtils = i19 % 128;
                int i20 = i19 % 2;
                AcquisitionOrderResultVO acquisitionOrderResultVOColorUtilsCompanion = FixedIncomeConfirmationInteractor.ColorUtilsCompanion(function1, obj);
                int i21 = IsEnabledMessage + 93;
                ColorUtils = i21 % 128;
                int i22 = i21 % 2;
                return acquisitionOrderResultVOColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i18 = IsEnabledMessageCompanion + 67;
        ColorUtils = i18 % 128;
        int i19 = i18 % 2;
        return map;
    }

    @Inject
    public FixedIncomeConfirmationInteractor(IFixedIncomeConfirmationRepository iFixedIncomeConfirmationRepository, AcquisitionScreenMapper acquisitionScreenMapper, IMapper<AcquisitionOrderResultResponse, AcquisitionOrderResultVO> iMapper) {
        Intrinsics.checkNotNullParameter(iFixedIncomeConfirmationRepository, "");
        Intrinsics.checkNotNullParameter(acquisitionScreenMapper, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.FlutterError = iFixedIncomeConfirmationRepository;
        this.IsEnabledMessage = acquisitionScreenMapper;
        this.ColorUtils = iMapper;
    }

    private static final AcquisitionScreenVO ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        AcquisitionScreenVO acquisitionScreenVO = (AcquisitionScreenVO) function1.invoke(obj);
        int i3 = IsEnabledMessageCompanion + 87;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionScreenVO;
    }

    @Override // br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.IFixedIncomeBuyConfirmationInteractor
    public final Single<AcquisitionScreenVO> ColorUtils(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<AcquisitionConfigResponse> singleFlutterError = this.FlutterError.FlutterError(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeConfirmationInteractor$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 65;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    FixedIncomeConfirmationInteractor.IsEnabledMessageCompanion(this.IsEnabledMessage, (AcquisitionConfigResponse) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                AcquisitionScreenVO acquisitionScreenVOIsEnabledMessageCompanion = FixedIncomeConfirmationInteractor.IsEnabledMessageCompanion(this.IsEnabledMessage, (AcquisitionConfigResponse) obj);
                int i4 = ColorUtilsCompanion + 81;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return acquisitionScreenVOIsEnabledMessageCompanion;
            }
        };
        Single map = singleFlutterError.map(new Function() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeConfirmationInteractor$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 29;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                AcquisitionScreenVO acquisitionScreenVOFlutterError = FixedIncomeConfirmationInteractor.FlutterError(function1, obj);
                int i5 = ColorUtilsCompanion + 71;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return acquisitionScreenVOFlutterError;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        throw null;
    }

    private static final AcquisitionScreenVO ColorUtilsCompanion(FixedIncomeConfirmationInteractor fixedIncomeConfirmationInteractor, AcquisitionConfigResponse acquisitionConfigResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(fixedIncomeConfirmationInteractor, "");
            Intrinsics.checkNotNullParameter(acquisitionConfigResponse, "");
            return fixedIncomeConfirmationInteractor.IsEnabledMessage.ColorUtils(acquisitionConfigResponse);
        }
        Intrinsics.checkNotNullParameter(fixedIncomeConfirmationInteractor, "");
        Intrinsics.checkNotNullParameter(acquisitionConfigResponse, "");
        AcquisitionScreenVO acquisitionScreenVOColorUtils = fixedIncomeConfirmationInteractor.IsEnabledMessage.ColorUtils(acquisitionConfigResponse);
        int i3 = 1 / 0;
        return acquisitionScreenVOColorUtils;
    }

    private static final AcquisitionOrderResultVO IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        AcquisitionOrderResultVO acquisitionOrderResultVO = (AcquisitionOrderResultVO) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 87;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionOrderResultVO;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final AcquisitionOrderResultVO IsEnabledMessageCompanion(FixedIncomeConfirmationInteractor fixedIncomeConfirmationInteractor, AcquisitionOrderResultResponse acquisitionOrderResultResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeConfirmationInteractor, "");
        Intrinsics.checkNotNullParameter(acquisitionOrderResultResponse, "");
        AcquisitionOrderResultVO map = fixedIncomeConfirmationInteractor.ColorUtils.map(acquisitionOrderResultResponse);
        int i4 = ColorUtils + 109;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object FlutterError(java.lang.Object[] r5) {
        /*
            r0 = 0
            r1 = r5[r0]
            br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeConfirmationInteractor r1 = (br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeConfirmationInteractor) r1
            r1 = 1
            r2 = r5[r1]
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            r3 = 2
            r5 = r5[r3]
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            int r4 = r3 % r3
            if (r2 == 0) goto L4b
            if (r5 == 0) goto L42
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L46
            int r5 = br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeConfirmationInteractor.IsEnabledMessageCompanion
            int r5 = r5 + 23
            int r4 = r5 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeConfirmationInteractor.ColorUtils = r4
            int r5 = r5 % r3
            if (r5 != 0) goto L31
            boolean r5 = r2.booleanValue()
            r2 = 33
            int r2 = r2 / r0
            r5 = r5 ^ r1
            if (r5 == 0) goto L37
            goto L46
        L31:
            boolean r5 = r2.booleanValue()
            if (r5 == 0) goto L46
        L37:
            int r5 = br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeConfirmationInteractor.IsEnabledMessageCompanion
            int r5 = r5 + 105
            int r0 = r5 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeConfirmationInteractor.ColorUtils = r0
            int r5 = r5 % r3
            r0 = r1
            goto L46
        L42:
            boolean r0 = r2.booleanValue()
        L46:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
            goto L4c
        L4b:
            r5 = 0
        L4c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeConfirmationInteractor.FlutterError(java.lang.Object[]):java.lang.Object");
    }

    @Override // br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.IFixedIncomeBuyConfirmationInteractor
    public final Single<AcquisitionOrderResultVO> ColorUtils(AcquisitionOrderRequest p0, Boolean p1) {
        return (Single) IsEnabledMessage(PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), 758027278, -758027277, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), new Object[]{this, p0, p1});
    }

    @Override // br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.IFixedIncomeBuyConfirmationInteractor
    public final Boolean IsEnabledMessageCompanion(Boolean p0, Boolean p1) {
        return (Boolean) IsEnabledMessage(PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), -624104854, 624104854, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), new Object[]{this, p0, p1});
    }

    public static /* synthetic */ AcquisitionScreenVO IsEnabledMessageCompanion(FixedIncomeConfirmationInteractor fixedIncomeConfirmationInteractor, AcquisitionConfigResponse acquisitionConfigResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(fixedIncomeConfirmationInteractor, acquisitionConfigResponse);
        }
        ColorUtilsCompanion(fixedIncomeConfirmationInteractor, acquisitionConfigResponse);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionOrderResultVO ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        AcquisitionOrderResultVO acquisitionOrderResultVOIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i3 = ColorUtils + 39;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionOrderResultVOIsEnabledMessageCompanion;
    }

    public static /* synthetic */ AcquisitionScreenVO FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionScreenVO acquisitionScreenVOColorUtils = ColorUtils(function1, obj);
        if (i3 != 0) {
            int i4 = 10 / 0;
        }
        return acquisitionScreenVOColorUtils;
    }

    public static /* synthetic */ AcquisitionOrderResultVO FlutterError(FixedIncomeConfirmationInteractor fixedIncomeConfirmationInteractor, AcquisitionOrderResultResponse acquisitionOrderResultResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(fixedIncomeConfirmationInteractor, acquisitionOrderResultResponse);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionOrderResultVO acquisitionOrderResultVOIsEnabledMessageCompanion = IsEnabledMessageCompanion(fixedIncomeConfirmationInteractor, acquisitionOrderResultResponse);
        int i3 = ColorUtils + 7;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionOrderResultVOIsEnabledMessageCompanion;
    }
}
