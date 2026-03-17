package br.com.xpinc.treasury.confirmation.domain;

import br.com.xpinc.acquisition.base.domain.mapper.screen.AcquisitionScreenMapper;
import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionOrderResultResponse;
import br.com.xpinc.acquisition.base.model.order.AcquisitionOrderRequest;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionOrderResultVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.treasury.confirmation.data.ITreasuryConfirmationRepository;
import com.google.android.gms.internal.measurement.zzee;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u000e2\u0006\u0010\u0003\u001a\u00020\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\u0010\u0003\u001a\u0004\u0018\u00010\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001aR\"\u0010\u0014\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001b"}, d2 = {"Lbr/com/xpinc/treasury/confirmation/domain/TreasuryConfirmationInteractor;", "Lbr/com/xpinc/treasury/confirmation/domain/ITreasuryConfirmationInteractor;", "Lbr/com/xpinc/treasury/confirmation/data/ITreasuryConfirmationRepository;", "p0", "Lbr/com/xpinc/acquisition/base/domain/mapper/screen/AcquisitionScreenMapper;", "p1", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultVO;", "p2", "<init>", "(Lbr/com/xpinc/treasury/confirmation/data/ITreasuryConfirmationRepository;Lbr/com/xpinc/acquisition/base/domain/mapper/screen/AcquisitionScreenMapper;Lbr/com/xpinc/acquisition/commons/mapper/IMapper;)V", "", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "IsEnabledMessage", "(Ljava/lang/String;DLjava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;Ljava/lang/Boolean;)Lio/reactivex/Single;", "IsEnabledMessageCompanion", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Ljava/lang/Boolean;", "ColorUtils", "Lbr/com/xpinc/treasury/confirmation/data/ITreasuryConfirmationRepository;", "Lbr/com/xpinc/acquisition/base/domain/mapper/screen/AcquisitionScreenMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasuryConfirmationInteractor implements ITreasuryConfirmationInteractor {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ITreasuryConfirmationRepository IsEnabledMessageCompanion;
    private final IMapper<AcquisitionOrderResultResponse, AcquisitionOrderResultVO> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AcquisitionScreenMapper IsEnabledMessage;

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i5;
        int i9 = ~i6;
        int i10 = (~(i7 | i9)) | i8;
        int i11 = ~(i9 | i8 | i7);
        int i12 = i5 + i3 + i + ((-112346298) * i2) + (505796074 * i4);
        int i13 = i12 * i12;
        int i14 = ((1543607772 * i5) - 1525940224) + (1734765094 * i3) + (i7 * 95578661) + ((-95578661) * i10) + (95578661 * i11) + (1639186432 * i) + (859308032 * i2) + (310902784 * i4) + (417529856 * i13);
        int i15 = (i5 * (-1233303660)) + 1670658458 + (i3 * (-1233302158)) + (i7 * 751) + (i10 * (-751)) + (i11 * 751) + (i * (-1233302909)) + (i2 * 1075253458) + (i4 * 745806526) + (i13 * 1512636416);
        if (i14 + (i15 * i15 * (-1737162752)) == 1) {
            TreasuryConfirmationInteractor treasuryConfirmationInteractor = (TreasuryConfirmationInteractor) objArr[0];
            AcquisitionOrderResultResponse acquisitionOrderResultResponse = (AcquisitionOrderResultResponse) objArr[1];
            int i16 = 2 % 2;
            int i17 = IsEnabledMessage + 97;
            FlutterError = i17 % 128;
            int i18 = i17 % 2;
            AcquisitionOrderResultVO acquisitionOrderResultVOIsEnabledMessageCompanion = IsEnabledMessageCompanion(treasuryConfirmationInteractor, acquisitionOrderResultResponse);
            int i19 = FlutterError + 29;
            IsEnabledMessage = i19 % 128;
            int i20 = i19 % 2;
            return acquisitionOrderResultVOIsEnabledMessageCompanion;
        }
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i21 = 2 % 2;
        int i22 = FlutterError + 27;
        IsEnabledMessage = i22 % 128;
        int i23 = i22 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        AcquisitionScreenVO acquisitionScreenVO = (AcquisitionScreenVO) function1.invoke(obj);
        int i24 = FlutterError + 21;
        IsEnabledMessage = i24 % 128;
        int i25 = i24 % 2;
        return acquisitionScreenVO;
    }

    @Inject
    public TreasuryConfirmationInteractor(ITreasuryConfirmationRepository iTreasuryConfirmationRepository, AcquisitionScreenMapper acquisitionScreenMapper, IMapper<AcquisitionOrderResultResponse, AcquisitionOrderResultVO> iMapper) {
        Intrinsics.checkNotNullParameter(iTreasuryConfirmationRepository, "");
        Intrinsics.checkNotNullParameter(acquisitionScreenMapper, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.IsEnabledMessageCompanion = iTreasuryConfirmationRepository;
        this.IsEnabledMessage = acquisitionScreenMapper;
        this.ColorUtilsCompanion = iMapper;
    }

    @Override // br.com.xpinc.treasury.confirmation.domain.ITreasuryConfirmationInteractor
    public final Single<AcquisitionScreenVO> IsEnabledMessage(String p0, double p1, String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Single<AcquisitionConfigResponse> singleColorUtils = this.IsEnabledMessageCompanion.ColorUtils(p0, p1, p2);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.treasury.confirmation.domain.TreasuryConfirmationInteractor$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 21;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                TreasuryConfirmationInteractor treasuryConfirmationInteractor = this.IsEnabledMessage;
                AcquisitionConfigResponse acquisitionConfigResponse = (AcquisitionConfigResponse) obj;
                if (i4 != 0) {
                    return TreasuryConfirmationInteractor.ColorUtilsCompanion(treasuryConfirmationInteractor, acquisitionConfigResponse);
                }
                TreasuryConfirmationInteractor.ColorUtilsCompanion(treasuryConfirmationInteractor, acquisitionConfigResponse);
                throw null;
            }
        };
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.treasury.confirmation.domain.TreasuryConfirmationInteractor$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 81;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                AcquisitionScreenVO acquisitionScreenVOColorUtils = TreasuryConfirmationInteractor.ColorUtils(function1, obj);
                int i5 = FlutterError + 101;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return acquisitionScreenVOColorUtils;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = FlutterError + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        throw null;
    }

    private static final AcquisitionScreenVO FlutterError(TreasuryConfirmationInteractor treasuryConfirmationInteractor, AcquisitionConfigResponse acquisitionConfigResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasuryConfirmationInteractor, "");
        Intrinsics.checkNotNullParameter(acquisitionConfigResponse, "");
        AcquisitionScreenVO acquisitionScreenVOColorUtils = treasuryConfirmationInteractor.IsEnabledMessage.ColorUtils(acquisitionConfigResponse);
        int i4 = IsEnabledMessage + 61;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionScreenVOColorUtils;
    }

    private static final AcquisitionOrderResultVO ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        AcquisitionOrderResultVO acquisitionOrderResultVO = (AcquisitionOrderResultVO) function1.invoke(obj);
        int i4 = FlutterError + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 64 / 0;
        }
        return acquisitionOrderResultVO;
    }

    @Override // br.com.xpinc.treasury.confirmation.domain.ITreasuryConfirmationInteractor
    public final Single<AcquisitionOrderResultVO> ColorUtilsCompanion(AcquisitionOrderRequest p0, Boolean p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<AcquisitionOrderResultResponse> singleIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(p0, p1);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.treasury.confirmation.domain.TreasuryConfirmationInteractor$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 53;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AcquisitionOrderResultVO acquisitionOrderResultVO = (AcquisitionOrderResultVO) TreasuryConfirmationInteractor.ColorUtilsCompanion(new Object[]{this.ColorUtilsCompanion, (AcquisitionOrderResultResponse) obj}, zzee.ColorUtils(), zzee.ColorUtils(), -1773611672, zzee.ColorUtils(), 1773611673, zzee.ColorUtils());
                int i5 = IsEnabledMessageCompanion + 51;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return acquisitionOrderResultVO;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.treasury.confirmation.domain.TreasuryConfirmationInteractor$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 99;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AcquisitionOrderResultVO acquisitionOrderResultVOFlutterError = TreasuryConfirmationInteractor.FlutterError(function1, obj);
                int i5 = ColorUtils + 125;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return acquisitionOrderResultVOFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final AcquisitionOrderResultVO IsEnabledMessageCompanion(TreasuryConfirmationInteractor treasuryConfirmationInteractor, AcquisitionOrderResultResponse acquisitionOrderResultResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(treasuryConfirmationInteractor, "");
            Intrinsics.checkNotNullParameter(acquisitionOrderResultResponse, "");
            return treasuryConfirmationInteractor.ColorUtilsCompanion.map(acquisitionOrderResultResponse);
        }
        Intrinsics.checkNotNullParameter(treasuryConfirmationInteractor, "");
        Intrinsics.checkNotNullParameter(acquisitionOrderResultResponse, "");
        AcquisitionOrderResultVO map = treasuryConfirmationInteractor.ColorUtilsCompanion.map(acquisitionOrderResultResponse);
        int i3 = 82 / 0;
        return map;
    }

    @Override // br.com.xpinc.treasury.confirmation.domain.ITreasuryConfirmationInteractor
    public final Boolean IsEnabledMessageCompanion(Boolean p0, Boolean p1) {
        boolean zBooleanValue;
        int i = 2 % 2;
        if (p0 == null) {
            int i2 = FlutterError + 7;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return null;
        }
        if (p1 != null) {
            zBooleanValue = false;
            if (!p1.booleanValue()) {
                int i4 = FlutterError + 89;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                if (p0.booleanValue()) {
                    int i6 = IsEnabledMessage + 17;
                    FlutterError = i6 % 128;
                    if (i6 % 2 != 0) {
                        zBooleanValue = true;
                    }
                }
            }
        } else {
            zBooleanValue = p0.booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    private static final AcquisitionScreenVO IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return (AcquisitionScreenVO) ColorUtilsCompanion(new Object[]{function1, obj}, zzee.ColorUtils(), zzee.ColorUtils(), 707024434, zzee.ColorUtils(), -707024434, zzee.ColorUtils());
    }

    public static /* synthetic */ AcquisitionScreenVO ColorUtilsCompanion(TreasuryConfirmationInteractor treasuryConfirmationInteractor, AcquisitionConfigResponse acquisitionConfigResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionScreenVO acquisitionScreenVOFlutterError = FlutterError(treasuryConfirmationInteractor, acquisitionConfigResponse);
        if (i3 == 0) {
            int i4 = 40 / 0;
        }
        return acquisitionScreenVOFlutterError;
    }

    public static /* synthetic */ AcquisitionScreenVO ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionScreenVO acquisitionScreenVO = (AcquisitionScreenVO) ColorUtilsCompanion(new Object[]{function1, obj}, zzee.ColorUtils(), zzee.ColorUtils(), 707024434, zzee.ColorUtils(), -707024434, zzee.ColorUtils());
        int i4 = IsEnabledMessage + 93;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionScreenVO;
    }

    public static /* synthetic */ AcquisitionOrderResultVO IsEnabledMessage(TreasuryConfirmationInteractor treasuryConfirmationInteractor, AcquisitionOrderResultResponse acquisitionOrderResultResponse) {
        return (AcquisitionOrderResultVO) ColorUtilsCompanion(new Object[]{treasuryConfirmationInteractor, acquisitionOrderResultResponse}, zzee.ColorUtils(), zzee.ColorUtils(), -1773611672, zzee.ColorUtils(), 1773611673, zzee.ColorUtils());
    }

    public static /* synthetic */ AcquisitionOrderResultVO FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionOrderResultVO acquisitionOrderResultVOColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = FlutterError + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionOrderResultVOColorUtilsCompanion;
        }
        throw null;
    }
}
