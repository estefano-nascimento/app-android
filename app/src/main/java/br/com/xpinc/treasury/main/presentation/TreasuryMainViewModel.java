package br.com.xpinc.treasury.main.presentation;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import androidx.view.Transformations;
import br.com.xpinc.acquisition.base.model.order.AcquisitionOrderEvent;
import br.com.xpinc.acquisition.components.header.model.AcquisitionHeaderVO;
import br.com.xpinc.acquisition.components.model.types.AcquisitionComponentActionType;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionRequestBodyVO;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.treasury.main.data.TreasuryRemoteConfig;
import br.com.xpinc.treasury.main.presentation.model.ITreasuryEvent;
import br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation;
import br.com.xpinc.treasury.main.presentation.model.TreasuryScreens;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.ktor.client.request.BuildersKt;
import io.reactivex.Scheduler;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R$\u0010\u001d\u001a\u0004\u0018\u00010\u00198\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b\u0018\u0010\u001b\"\u0004\b\u0011\u0010\u001cR$\u0010\u0014\u001a\u0004\u0018\u00010\u00198\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u000f\u0010\u001b\"\u0004\b\u0018\u0010\u001cR \u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010 \u001a\u0004\b\u0011\u0010!R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020#0\u001e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b\u001d\u0010!R$\u0010\u0012\u001a\f\u0012\b\u0012\u0006*\u00020\u00190\u00190\u001e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b\u0012\u0010!R \u0010\f\u001a\b\u0012\u0004\u0012\u00020%0\u001e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b\u0015\u0010!R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020&0\u001e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010 R\u001c\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0'8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010)"}, d2 = {"Lbr/com/xpinc/treasury/main/presentation/TreasuryMainViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p0", "Lio/reactivex/Scheduler;", "p1", "p2", "Lbr/com/xpinc/treasury/main/data/TreasuryRemoteConfig;", "p3", "<init>", "(Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/treasury/main/data/TreasuryRemoteConfig;)V", "", "ToggleMessage", "()V", "Messages_gKt", "IsEnabledMessageCompanion", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "IsEnabledMessage", "WakelockPlusApi", "Lio/reactivex/Scheduler;", "WakelockPlusApiCompanion", "ColorUtilsCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xpinc/treasury/main/data/TreasuryRemoteConfig;", "ColorUtils", "", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "(Ljava/lang/Boolean;)V", "FlutterError", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "ToggleMessageCompanion", "Lbr/com/xpinc/acquisition/components/header/model/AcquisitionHeaderVO;", "WakelockPlusApiCodec", "Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderEvent;", "Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryEvent;", "Landroidx/lifecycle/LiveData;", "Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryNavigation;", "Landroidx/lifecycle/LiveData;", "ArtificialStackFrames"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasuryMainViewModel extends BaseViewModel {
    private static int ArtificialStackFrames = 1;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableLiveData<ITreasuryEvent> WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<AcquisitionActionVO> ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final XpIncBrandsRepository IsEnabledMessage;
    private final MutableLiveData<AcquisitionHeaderVO> Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final LiveData<ITreasuryNavigation> ArtificialStackFrames;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<AcquisitionOrderEvent> ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final TreasuryRemoteConfig ColorUtils;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i;
        int i8 = (~i2) | i7;
        int i9 = ~i8;
        int i10 = (~(i7 | i3)) | i9;
        int i11 = (~(i7 | (~i3) | i2)) | (~(i8 | i3)) | (~(i | i3 | i2));
        int i12 = (~(i2 | i)) | i3 | i9;
        int i13 = i + i3 + i6 + (5090439 * i5) + ((-1076018391) * i4);
        int i14 = i13 * i13;
        int i15 = ((1425068070 * i) - 1475346432) + (1088368604 * i3) + (i10 * (-168349733)) + ((-168349733) * i11) + (168349733 * i12) + (1256718336 * i6) + (1616379904 * i5) + ((-1222115328) * i4) + (1028194304 * i14);
        int i16 = (i * (-1092730454)) + 799718796 + (i3 * (-1092731068)) + (i10 * (-307)) + (i11 * (-307)) + (i12 * StatusLine.HTTP_TEMP_REDIRECT) + (i6 * (-1092730761)) + (i5 * 1582232257) + (i4 * 741505039) + (i14 * (-1125187584));
        int i17 = i15 + (i16 * i16 * (-410583040));
        return i17 != 1 ? i17 != 2 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr);
    }

    @Inject
    public TreasuryMainViewModel(XpIncBrandsRepository xpIncBrandsRepository, Scheduler scheduler, Scheduler scheduler2, TreasuryRemoteConfig treasuryRemoteConfig) {
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(treasuryRemoteConfig, "");
        this.IsEnabledMessage = xpIncBrandsRepository;
        this.IsEnabledMessageCompanion = scheduler;
        this.ColorUtilsCompanion = scheduler2;
        this.ColorUtils = treasuryRemoteConfig;
        MutableLiveData<AcquisitionActionVO> mutableLiveData = new MutableLiveData<>();
        this.ToggleMessageCompanion = mutableLiveData;
        this.Messages_gKt = new MutableLiveData<>();
        this.WakelockPlusApi = new MutableLiveData<>(Boolean.FALSE);
        this.ToggleMessage = new MutableLiveData<>();
        this.WakelockPlusApiCodec = new MutableLiveData<>();
        this.ArtificialStackFrames = Transformations.map(mutableLiveData, new Function1() { // from class: br.com.xpinc.treasury.main.presentation.TreasuryMainViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 119;
                ColorUtils = i2 % 128;
                AcquisitionActionVO acquisitionActionVO = (AcquisitionActionVO) obj;
                Object[] objArr = new Object[1];
                if (i2 % 2 != 0) {
                    objArr[0] = acquisitionActionVO;
                    int iIsEnabledMessage = BuildersKt.IsEnabledMessage();
                    int iIsEnabledMessage2 = BuildersKt.IsEnabledMessage();
                    return (ITreasuryNavigation) TreasuryMainViewModel.ColorUtilsCompanion(-1723880564, iIsEnabledMessage, 1723880564, BuildersKt.IsEnabledMessage(), objArr, BuildersKt.IsEnabledMessage(), iIsEnabledMessage2);
                }
                objArr[0] = acquisitionActionVO;
                int iIsEnabledMessage3 = BuildersKt.IsEnabledMessage();
                int iIsEnabledMessage4 = BuildersKt.IsEnabledMessage();
                int i3 = 65 / 0;
                return (ITreasuryNavigation) TreasuryMainViewModel.ColorUtilsCompanion(-1723880564, iIsEnabledMessage3, 1723880564, BuildersKt.IsEnabledMessage(), objArr, BuildersKt.IsEnabledMessage(), iIsEnabledMessage4);
            }
        });
    }

    private static final ITreasuryNavigation ColorUtilsCompanion(AcquisitionActionVO acquisitionActionVO) {
        double d;
        String quantityOrdered;
        int i = 2 % 2;
        int i2 = WhenMappings.$EnumSwitchMapping$0[acquisitionActionVO.getType().ordinal()];
        if (i2 == 1) {
            return new ITreasuryNavigation.WebView(acquisitionActionVO.getPath());
        }
        String orderDate = null;
        if (i2 != 2) {
            if (i2 == 3) {
                return new ITreasuryNavigation.Deeplink(acquisitionActionVO.getPath(), acquisitionActionVO.getClearStack());
            }
            if (i2 != 4) {
                return null;
            }
            return new ITreasuryNavigation.Signature(acquisitionActionVO.getPath(), acquisitionActionVO.getRequestBody());
        }
        TreasuryScreens.Companion companion = TreasuryScreens.INSTANCE;
        TreasuryScreens treasuryScreensColorUtils = TreasuryScreens.Companion.ColorUtils(acquisitionActionVO.getNextScreenType());
        String path = acquisitionActionVO.getPath();
        AcquisitionRequestBodyVO requestBody = acquisitionActionVO.getRequestBody();
        if (requestBody == null || (quantityOrdered = requestBody.getQuantityOrdered()) == null) {
            d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        } else {
            d = Double.parseDouble(quantityOrdered);
            int i3 = WakelockPlusApiCompanioncodec2 + 101;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
        }
        AcquisitionRequestBodyVO requestBody2 = acquisitionActionVO.getRequestBody();
        if (requestBody2 != null) {
            int i5 = WakelockPlusApiCompanioncodec2 + 15;
            ArtificialStackFrames = i5 % 128;
            int i6 = i5 % 2;
            orderDate = requestBody2.getOrderDate();
        }
        return new ITreasuryNavigation.Navigation(treasuryScreensColorUtils, path, d, orderDate);
    }

    private static final Unit IsEnabledMessage(TreasuryMainViewModel treasuryMainViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 7;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasuryMainViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        treasuryMainViewModel.WakelockPlusApiCodec.setValue(ITreasuryEvent.DefaultPop.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ArtificialStackFrames + 21;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit ColorUtils(boolean z, TreasuryMainViewModel treasuryMainViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 21;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(treasuryMainViewModel, "");
            bool.booleanValue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(treasuryMainViewModel, "");
        if (bool.booleanValue() && z) {
            treasuryMainViewModel.WakelockPlusApiCodec.setValue(new ITreasuryEvent.PopToShowCase(treasuryMainViewModel.IsEnabledMessage.IsEnabledMessageCompanion()));
        } else {
            treasuryMainViewModel.WakelockPlusApiCodec.setValue(ITreasuryEvent.DefaultPop.INSTANCE);
        }
        Unit unit = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanioncodec2 + 47;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        TreasuryMainViewModel treasuryMainViewModel = (TreasuryMainViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 95;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            treasuryMainViewModel.WakelockPlusApiCodec.setValue(ITreasuryEvent.HideToolbar.INSTANCE);
            int i3 = 57 / 0;
        } else {
            treasuryMainViewModel.WakelockPlusApiCodec.setValue(ITreasuryEvent.HideToolbar.INSTANCE);
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 125;
        ArtificialStackFrames = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 37;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            this.WakelockPlusApiCodec.setValue(ITreasuryEvent.HideProgressbar.INSTANCE);
        } else {
            this.WakelockPlusApiCodec.setValue(ITreasuryEvent.HideProgressbar.INSTANCE);
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        TreasuryMainViewModel treasuryMainViewModel = (TreasuryMainViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 125;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        int i4 = i2 % 2;
        MutableLiveData<AcquisitionOrderEvent> mutableLiveData = treasuryMainViewModel.ToggleMessage;
        int i5 = i3 + 35;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 30 / 0;
        }
        return mutableLiveData;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        AcquisitionActionVO acquisitionActionVO = (AcquisitionActionVO) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 9;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ITreasuryNavigation iTreasuryNavigationColorUtilsCompanion = ColorUtilsCompanion(acquisitionActionVO);
        int i4 = WakelockPlusApiCompanioncodec2 + 73;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return iTreasuryNavigationColorUtilsCompanion;
        }
        throw null;
    }

    public final void ColorUtils(Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 11;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        this.WakelockPlusApiCompanion = bool;
        int i5 = i2 + 1;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessage(Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 99;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        this.FlutterError = bool;
        int i5 = i2 + 29;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void ToggleMessage() {
        ColorUtilsCompanion(895415457, BuildersKt.IsEnabledMessage(), -895415456, BuildersKt.IsEnabledMessage(), new Object[]{this}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
    }

    public final MutableLiveData<Boolean> WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 107;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return this.WakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<AcquisitionOrderEvent> ColorUtilsCompanion() {
        Object[] objArr = {this};
        return (MutableLiveData) ColorUtilsCompanion(1492006778, BuildersKt.IsEnabledMessage(), -1492006776, BuildersKt.IsEnabledMessage(), objArr, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
    }

    public final MutableLiveData<AcquisitionHeaderVO> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 83;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<AcquisitionHeaderVO> mutableLiveData = this.Messages_gKt;
        if (i3 == 0) {
            int i4 = 89 / 0;
        }
        return mutableLiveData;
    }

    public final Boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 109;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.WakelockPlusApiCompanion;
        int i4 = i3 + 83;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return bool;
        }
        throw null;
    }

    public final Boolean ColorUtils() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 35;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.FlutterError;
        int i4 = i3 + 37;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    public final MutableLiveData<AcquisitionActionVO> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 95;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ToggleMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ITreasuryNavigation ColorUtils(AcquisitionActionVO acquisitionActionVO) {
        Object[] objArr = {acquisitionActionVO};
        return (ITreasuryNavigation) ColorUtilsCompanion(-1723880564, BuildersKt.IsEnabledMessage(), 1723880564, BuildersKt.IsEnabledMessage(), objArr, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[AcquisitionComponentActionType.values().length];
            try {
                iArr[AcquisitionComponentActionType.WEB_VIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AcquisitionComponentActionType.NAVIGATION.ordinal()] = 2;
                int i = IsEnabledMessageCompanion + 65;
                ColorUtils = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AcquisitionComponentActionType.DEEPLINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AcquisitionComponentActionType.SIGNATURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = IsEnabledMessageCompanion + 103;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public static /* synthetic */ Unit ColorUtils(TreasuryMainViewModel treasuryMainViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 23;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(treasuryMainViewModel, th);
        int i4 = WakelockPlusApiCompanioncodec2 + 39;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(boolean z, TreasuryMainViewModel treasuryMainViewModel, Boolean bool) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 13;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(z, treasuryMainViewModel, bool);
        int i4 = ArtificialStackFrames + 121;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtils;
        }
        throw null;
    }
}
