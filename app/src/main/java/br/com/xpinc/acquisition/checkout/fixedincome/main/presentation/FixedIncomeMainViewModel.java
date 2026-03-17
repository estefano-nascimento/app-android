package br.com.xpinc.acquisition.checkout.fixedincome.main.presentation;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import androidx.view.Transformations;
import br.com.xpinc.acquisition.base.model.order.AcquisitionOrderEvent;
import br.com.xpinc.acquisition.checkout.fixedincome.main.domain.FixedIncomeInteractor;
import br.com.xpinc.acquisition.checkout.fixedincome.main.presentation.model.FixedIncomeEvent;
import br.com.xpinc.acquisition.checkout.fixedincome.main.presentation.model.FixedIncomeNavigation;
import br.com.xpinc.acquisition.checkout.fixedincome.main.presentation.model.FixedIncomeScreens;
import br.com.xpinc.acquisition.components.header.model.AcquisitionHeaderVO;
import br.com.xpinc.acquisition.components.model.types.AcquisitionComponentActionType;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.toolbar.model.AcquisitionToolbarVO;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import com.qualtrics.digital.AbstractC0374c;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\f\u0010\u0011R$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0011R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\f\u0010\u0018R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00190\u00158\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018R\"\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00158\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\n\u0010\u0018R$\u0010\u0007\u001a\f\u0012\b\u0012\u0006*\u00020\r0\r0\u00158\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001b\u0010\u0018R \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00158\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00158\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u001f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/FixedIncomeMainViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/domain/FixedIncomeInteractor;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/main/domain/FixedIncomeInteractor;)V", "", "WakelockPlusApiCompanion", "()V", "WakelockPlusApi", "ToggleMessage", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/domain/FixedIncomeInteractor;", "ColorUtils", "", "ColorUtilsCompanion", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "(Ljava/lang/Boolean;)V", "IsEnabledMessage", "IsEnabledMessageCompanion", "FlutterError", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/acquisition/components/header/model/AcquisitionHeaderVO;", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarVO;", "ToggleMessageCompanion", "Messages_gKt", "Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderEvent;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeEvent;", "Landroidx/lifecycle/LiveData;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeNavigation;", "Landroidx/lifecycle/LiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeMainViewModel extends BaseViewModel {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableLiveData<FixedIncomeEvent> ToggleMessage;
    private Boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<AcquisitionHeaderVO> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<AcquisitionActionVO> IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final FixedIncomeInteractor ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<AcquisitionToolbarVO> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableLiveData<AcquisitionOrderEvent> Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final LiveData<FixedIncomeNavigation> ToggleMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i3);
        int i9 = (~(i7 | i6)) | i8;
        int i10 = ~i3;
        int i11 = ~i6;
        int i12 = i9 | (~(i10 | i11 | i2));
        int i13 = ~(i7 | i10 | i11);
        int i14 = i10 | i2;
        int i15 = (~(i6 | i14)) | i13;
        int i16 = (~i14) | i8;
        int i17 = i2 + i3 + i5 + ((-327997910) * i) + ((-604038433) * i4);
        int i18 = i17 * i17;
        int i19 = ((i2 * 234895570) - 128974848) + (234895570 * i3) + (i12 * 695176798) + (695176798 * i15) + ((-347588399) * i16) + (582483968 * i5) + (36700160 * i) + ((-297271296) * i4) + (1302134784 * i18);
        int i20 = (i2 * (-238133666)) + 182491156 + (i3 * (-238133666)) + (i12 * (-1294)) + (i15 * (-1294)) + (i16 * 647) + (i5 * (-238134313)) + (i * (-1022231738)) + (i4 * 4118089) + (i18 * (-35979264));
        return i19 + ((i20 * i20) * 1404239872) != 1 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    @Inject
    public FixedIncomeMainViewModel(FixedIncomeInteractor fixedIncomeInteractor) {
        Intrinsics.checkNotNullParameter(fixedIncomeInteractor, "");
        this.ColorUtils = fixedIncomeInteractor;
        MutableLiveData<AcquisitionActionVO> mutableLiveData = new MutableLiveData<>();
        this.IsEnabledMessage = mutableLiveData;
        this.IsEnabledMessageCompanion = new MutableLiveData<>();
        this.WakelockPlusApi = new MutableLiveData<>();
        this.WakelockPlusApiCompanion = new MutableLiveData<>(Boolean.FALSE);
        this.Messages_gKt = new MutableLiveData<>();
        this.ToggleMessage = new MutableLiveData<>();
        this.ToggleMessageCompanion = Transformations.map(mutableLiveData, new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.main.presentation.FixedIncomeMainViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 101;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                FixedIncomeNavigation fixedIncomeNavigationFlutterError = FixedIncomeMainViewModel.FlutterError((AcquisitionActionVO) obj);
                if (i3 != 0) {
                    int i4 = 24 / 0;
                }
                int i5 = IsEnabledMessageCompanion + 67;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 68 / 0;
                }
                return fixedIncomeNavigationFlutterError;
            }
        });
    }

    private static final FixedIncomeNavigation IsEnabledMessageCompanion(AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 17;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        int i4 = WhenMappings.$EnumSwitchMapping$0[acquisitionActionVO.getType().ordinal()];
        if (i4 == 1) {
            return new FixedIncomeNavigation.WebView(acquisitionActionVO.getPath());
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        if (i4 == 2) {
            FixedIncomeScreens.Companion companion = FixedIncomeScreens.INSTANCE;
            return new FixedIncomeNavigation.Navigation(FixedIncomeScreens.Companion.ColorUtils(acquisitionActionVO.getNextScreenType()), acquisitionActionVO.getPath(), false, 4, null);
        }
        if (i4 == 3) {
            FixedIncomeScreens.Companion companion2 = FixedIncomeScreens.INSTANCE;
            return new FixedIncomeNavigation.Navigation(FixedIncomeScreens.Companion.ColorUtils(acquisitionActionVO.getNextScreenType()), acquisitionActionVO.getPath(), true);
        }
        if (i4 == 4) {
            return new FixedIncomeNavigation.Deeplink(acquisitionActionVO.getPath(), acquisitionActionVO.getClearStack());
        }
        if (i4 != 5) {
            return null;
        }
        FixedIncomeNavigation.Signature signature = new FixedIncomeNavigation.Signature(acquisitionActionVO.getPath(), acquisitionActionVO.getRequestBody());
        int i7 = WakelockPlusApiCompanioncodec2 + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        int i8 = i7 % 2;
        return signature;
    }

    public final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 43;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            this.ToggleMessage.setValue(FixedIncomeEvent.HideToolbar.INSTANCE);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.ToggleMessage.setValue(FixedIncomeEvent.HideToolbar.INSTANCE);
        int i3 = WakelockPlusApiCompanioncodec2 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        FixedIncomeMainViewModel fixedIncomeMainViewModel = (FixedIncomeMainViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        fixedIncomeMainViewModel.ToggleMessage.setValue(FixedIncomeEvent.HideProgressbar.INSTANCE);
        int i4 = WakelockPlusApiCompanioncodec2 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FixedIncomeMainViewModel fixedIncomeMainViewModel = (FixedIncomeMainViewModel) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 53;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        fixedIncomeMainViewModel.ColorUtilsCompanion = bool;
        int i5 = i2 + 83;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 21 / 0;
        }
        return null;
    }

    public final void ColorUtils(Boolean bool) {
        IsEnabledMessage(AbstractC0374c.IsEnabledMessage(), 1344949255, -1344949254, new Object[]{this, bool}, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage());
    }

    public final void FlutterError(Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        this.FlutterError = bool;
        int i5 = i2 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void WakelockPlusApi() {
        IsEnabledMessage(AbstractC0374c.IsEnabledMessage(), -620294393, 620294393, new Object[]{this}, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage());
    }

    public final MutableLiveData<AcquisitionToolbarVO> ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 65;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        MutableLiveData<AcquisitionToolbarVO> mutableLiveData = this.WakelockPlusApi;
        int i4 = i3 + 53;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<Boolean> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 93;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.WakelockPlusApiCompanion;
        int i5 = i3 + 29;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<AcquisitionOrderEvent> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<AcquisitionOrderEvent> mutableLiveData = this.Messages_gKt;
        if (i3 == 0) {
            int i4 = 18 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<AcquisitionHeaderVO> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        MutableLiveData<AcquisitionHeaderVO> mutableLiveData = this.IsEnabledMessageCompanion;
        int i4 = i2 + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final Boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Boolean bool = this.ColorUtilsCompanion;
        int i4 = i3 + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    public final Boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 15;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        Boolean bool = this.FlutterError;
        int i5 = i3 + 95;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[AcquisitionComponentActionType.values().length];
            try {
                iArr[AcquisitionComponentActionType.WEB_VIEW.ordinal()] = 1;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AcquisitionComponentActionType.NAVIGATION.ordinal()] = 2;
                int i = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AcquisitionComponentActionType.REDIRECT.ordinal()] = 3;
                int i2 = IsEnabledMessageCompanion + 15;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                int i4 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AcquisitionComponentActionType.DEEPLINK.ordinal()] = 4;
                int i5 = IsEnabledMessageCompanion + 63;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                int i7 = 2 % 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AcquisitionComponentActionType.SIGNATURE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final MutableLiveData<AcquisitionActionVO> ColorUtils() {
        MutableLiveData<AcquisitionActionVO> mutableLiveData;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        if (i2 % 2 == 0) {
            mutableLiveData = this.IsEnabledMessage;
            int i4 = 90 / 0;
        } else {
            mutableLiveData = this.IsEnabledMessage;
        }
        int i5 = i3 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public static /* synthetic */ FixedIncomeNavigation FlutterError(AcquisitionActionVO acquisitionActionVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(acquisitionActionVO);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FixedIncomeNavigation fixedIncomeNavigationIsEnabledMessageCompanion = IsEnabledMessageCompanion(acquisitionActionVO);
        int i3 = WakelockPlusApiCompanioncodec2 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return fixedIncomeNavigationIsEnabledMessageCompanion;
    }
}
