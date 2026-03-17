package br.com.xpinc.preferencecenter.categories.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.preferencecenter.categories.domain.PreferenceCenterCategoriesInteractor;
import br.com.xpinc.preferencecenter.categories.domain.model.CheckBoxDataVO;
import br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategoriesVO;
import br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategory;
import br.com.xpinc.preferencecenter.categories.presentation.CategoriesActions;
import br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalytics;
import br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterModal;
import br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterSelectAll;
import com.google.android.gms.measurement.internal.zzga;
import io.reactivex.Completable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.rxkotlin.DisposableKt;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u0018\u0000 22\u00020\u0001:\u00012B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0012¢\u0006\u0004\b\u0010\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0014J\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\rJ\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\rJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0013\u0010\u0017J\r\u0010\u001d\u001a\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u000b¢\u0006\u0004\b\"\u0010\rJ\r\u0010#\u001a\u00020\u000b¢\u0006\u0004\b#\u0010\rJ\u0019\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b\u0016\u0010%J\u0019\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b\u0013\u0010%J\r\u0010&\u001a\u00020\u000b¢\u0006\u0004\b&\u0010\rJ\r\u0010'\u001a\u00020\u000b¢\u0006\u0004\b'\u0010\rR\u0014\u0010 \u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010(R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010)R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010+R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0,8\u0007¢\u0006\f\n\u0004\b\u0013\u0010-\u001a\u0004\b\u0016\u0010.R \u0010\"\u001a\b\u0012\u0004\u0012\u00020/0,8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010-\u001a\u0004\b\u0018\u0010.R \u0010*\u001a\b\u0012\u0004\u0012\u0002000,8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b\u0013\u0010.R \u0010'\u001a\b\u0012\u0004\u0012\u0002010,8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010-\u001a\u0004\b\u0010\u0010.R \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120,8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010-\u001a\u0004\b \u0010.R \u0010#\u001a\b\u0012\u0004\u0012\u00020\u00120,8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010-\u001a\u0004\b*\u0010."}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/presentation/PreferenceCenterCategoriesViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/preferencecenter/categories/domain/PreferenceCenterCategoriesInteractor;", "p0", "Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterAnalytics;", "p1", "Lio/reactivex/Scheduler;", "p2", "p3", "<init>", "(Lbr/com/xpinc/preferencecenter/categories/domain/PreferenceCenterCategoriesInteractor;Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterAnalytics;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "onResume", "()V", "ArtificialStackFrames", "Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategoriesVO;", "ColorUtilsCompanion", "(Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategoriesVO;)V", "", "IsEnabledMessage", "(Z)V", "", "FlutterError", "(Ljava/lang/Throwable;)V", "IsEnabledMessageCompanion", "WakelockPlusApiCodec", "(Z)Z", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Messages_gKt", "()Z", "Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategory;", "ColorUtils", "(Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategory;)V", "WakelockPlusApi", "WakelockPlusApiCompanion", "", "(Ljava/lang/String;)V", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ToggleMessage", "Lbr/com/xpinc/preferencecenter/categories/domain/PreferenceCenterCategoriesInteractor;", "Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterAnalytics;", "ToggleMessageCompanion", "Lio/reactivex/Scheduler;", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/preferencecenter/categories/domain/model/CheckBoxDataVO;", "Lbr/com/xpinc/preferencecenter/categories/presentation/CategoriesActions;", "", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterCategoriesViewModel extends BaseViewModel {
    private static int ArtificialStackFrames = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private final PreferenceCenterCategoriesInteractor ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<Integer> ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<CheckBoxDataVO> WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableLiveData<PreferenceCenterCategoriesVO> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final PreferenceCenterAnalytics ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final MutableLiveData<CategoriesActions> ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> Messages_gKt;
    private final MutableLiveData<Boolean> WakelockPlusApiCompanion;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i3;
        int i9 = ~(i7 | i8);
        int i10 = ~i;
        int i11 = i9 | (~(i8 | i10));
        int i12 = ~(i | i5 | i3);
        int i13 = i11 | i12;
        int i14 = i10 | i5;
        int i15 = i5 + i3 + i6 + (112060874 * i4) + ((-1891258303) * i2);
        int i16 = i15 * i15;
        int i17 = (i5 * 1286644997) + 1783103488 + (1286644997 * i3) + (i13 * (-1821943044)) + ((-651081208) * i12) + ((-1821943044) * i14) + ((-535298048) * i6) + ((-1427111936) * i4) + (1712848896 * i2) + (159514624 * i16);
        int i18 = ((i5 * (-1669307009)) - 1771304782) + (i3 * (-1669307009)) + (i13 * 564) + (i12 * (-1128)) + (i14 * 564) + (i6 * (-1669306445)) + (i4 * (-1582645698)) + (i2 * (-198941581)) + (i16 * (-203030528));
        switch (i17 + (i18 * i18 * (-2008154112))) {
            case 1:
                PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModel = (PreferenceCenterCategoriesViewModel) objArr[0];
                int i19 = 2 % 2;
                int i20 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
                ArtificialStackFrames = i20 % 128;
                int i21 = i20 % 2;
                Unit unitMessages_gKt = Messages_gKt(preferenceCenterCategoriesViewModel);
                int i22 = ArtificialStackFrames + 123;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i22 % 128;
                int i23 = i22 % 2;
                return unitMessages_gKt;
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return IsEnabledMessage(objArr);
            case 6:
                return ToggleMessage(objArr);
            case 7:
                return WakelockPlusApi(objArr);
            case 8:
                return ToggleMessageCompanion(objArr);
            default:
                return FlutterError(objArr);
        }
    }

    public static final /* synthetic */ void ColorUtilsCompanion(PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        preferenceCenterCategoriesViewModel.IsEnabledMessage(th);
        int i4 = ArtificialStackFrames + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 43 / 0;
        }
    }

    public static final /* synthetic */ void IsEnabledMessage(PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        preferenceCenterCategoriesViewModel.FlutterError(th);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 3 / 0;
        }
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModel = (PreferenceCenterCategoriesViewModel) objArr[0];
        PreferenceCenterCategoriesVO preferenceCenterCategoriesVO = (PreferenceCenterCategoriesVO) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        preferenceCenterCategoriesViewModel.ColorUtilsCompanion(preferenceCenterCategoriesVO);
        if (i3 == 0) {
            return null;
        }
        int i4 = 66 / 0;
        return null;
    }

    @Inject
    public PreferenceCenterCategoriesViewModel(PreferenceCenterCategoriesInteractor preferenceCenterCategoriesInteractor, PreferenceCenterAnalytics preferenceCenterAnalytics, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(preferenceCenterCategoriesInteractor, "");
        Intrinsics.checkNotNullParameter(preferenceCenterAnalytics, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.ColorUtils = preferenceCenterCategoriesInteractor;
        this.ColorUtilsCompanion = preferenceCenterAnalytics;
        this.FlutterError = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.IsEnabledMessageCompanion = new MutableLiveData<>();
        this.WakelockPlusApi = new MutableLiveData<>();
        this.ToggleMessageCompanion = new MutableLiveData<>();
        this.ToggleMessage = new MutableLiveData<>();
        this.Messages_gKt = new MutableLiveData<>();
        this.WakelockPlusApiCompanion = new MutableLiveData<>();
        ArtificialStackFrames();
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModel = (PreferenceCenterCategoriesViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        preferenceCenterCategoriesViewModel.ArtificialStackFrames();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final Unit ColorUtils(PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(preferenceCenterCategoriesViewModel, "");
            preferenceCenterCategoriesViewModel.ToggleMessage.setValue(Integer.valueOf(FlipperState.ColorUtils.FlutterError()));
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(preferenceCenterCategoriesViewModel, "");
        preferenceCenterCategoriesViewModel.ToggleMessage.setValue(Integer.valueOf(FlipperState.ColorUtils.FlutterError()));
        int i3 = 67 / 0;
        return Unit.INSTANCE;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 57;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit Messages_gKt(PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(preferenceCenterCategoriesViewModel, "");
            preferenceCenterCategoriesViewModel.ToggleMessage.setValue(Integer.valueOf(FlipperState.ColorUtilsCompanion.FlutterError()));
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(preferenceCenterCategoriesViewModel, "");
        preferenceCenterCategoriesViewModel.ToggleMessage.setValue(Integer.valueOf(FlipperState.ColorUtilsCompanion.FlutterError()));
        Unit unit2 = Unit.INSTANCE;
        int i3 = ArtificialStackFrames + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ToggleMessageCompanion(PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 23;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(preferenceCenterCategoriesViewModel, "");
        preferenceCenterCategoriesViewModel.ToggleMessage.setValue(Integer.valueOf(FlipperState.IsEnabledMessage.FlutterError()));
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 113;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 32 / 0;
        }
        return unit;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 33;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 45;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 77 / 0;
        }
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private void ArtificialStackFrames() {
        int i = 2 % 2;
        Single<PreferenceCenterCategoriesVO> singleSubscribeOn = this.ColorUtils.ColorUtils().observeOn(this.IsEnabledMessage).subscribeOn(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 23;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModel = this.FlutterError;
                if (i4 != 0) {
                    return PreferenceCenterCategoriesViewModel.IsEnabledMessage(preferenceCenterCategoriesViewModel);
                }
                PreferenceCenterCategoriesViewModel.IsEnabledMessage(preferenceCenterCategoriesViewModel);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<PreferenceCenterCategoriesVO> singleDoOnSubscribe = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 75;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                PreferenceCenterCategoriesViewModel.IsEnabledMessage(function1, obj);
                int i5 = IsEnabledMessageCompanion + 109;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 19;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {this.FlutterError};
                    return (Unit) PreferenceCenterCategoriesViewModel.FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), 2126599109, objArr, zzga.ColorUtils(), -2126599108, zzga.ColorUtils());
                }
                Object[] objArr2 = {this.FlutterError};
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<PreferenceCenterCategoriesVO> singleDoOnSuccess = singleDoOnSubscribe.doOnSuccess(new Consumer() { // from class: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 31;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {function12, obj};
                PreferenceCenterCategoriesViewModel.FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), 1448888940, objArr, zzga.ColorUtils(), -1448888937, zzga.ColorUtils());
                int i5 = IsEnabledMessageCompanion + 75;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 89;
                ColorUtilsCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    PreferenceCenterCategoriesViewModel.IsEnabledMessageCompanion(this.FlutterError);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = PreferenceCenterCategoriesViewModel.IsEnabledMessageCompanion(this.FlutterError);
                int i4 = IsEnabledMessage + 89;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        Single<PreferenceCenterCategoriesVO> singleDoOnError = singleDoOnSuccess.doOnError(new Consumer() { // from class: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 35;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                PreferenceCenterCategoriesViewModel.IsEnabledMessageCompanion(function13, obj);
                int i5 = ColorUtils + 47;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final PreferenceCenterCategoriesViewModel$loadCategories$4 preferenceCenterCategoriesViewModel$loadCategories$4 = new PreferenceCenterCategoriesViewModel$loadCategories$4(this);
        Consumer<? super PreferenceCenterCategoriesVO> consumer = new Consumer() { // from class: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 85;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                PreferenceCenterCategoriesViewModel.ColorUtils(preferenceCenterCategoriesViewModel$loadCategories$4, obj);
                int i5 = ColorUtils + 125;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        };
        final PreferenceCenterCategoriesViewModel$loadCategories$5 preferenceCenterCategoriesViewModel$loadCategories$5 = new PreferenceCenterCategoriesViewModel$loadCategories$5(this);
        Disposable disposableSubscribe = singleDoOnError.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 41;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                PreferenceCenterCategoriesViewModel.FlutterError(preferenceCenterCategoriesViewModel$loadCategories$5, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, getCompositeDisposable());
        int i2 = ArtificialStackFrames + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ColorUtilsCompanion(PreferenceCenterCategoriesVO p0) {
        Boolean boolIsEnabled;
        int i = 2 % 2;
        this.IsEnabledMessageCompanion.setValue(p0);
        this.Messages_gKt.setValue(Boolean.FALSE);
        PreferenceCenterSelectAll selectAll = p0.getSelectAll();
        boolean zBooleanValue = false;
        if (selectAll != null && (boolIsEnabled = selectAll.isEnabled()) != null) {
            zBooleanValue = boolIsEnabled.booleanValue();
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
        }
        IsEnabledMessage(zBooleanValue);
        PreferenceCenterAnalytics preferenceCenterAnalytics = this.ColorUtilsCompanion;
        PreferenceCenterCategoriesVO value = this.IsEnabledMessageCompanion.getValue();
        Object obj = null;
        preferenceCenterAnalytics.ColorUtilsCompanion(value != null ? value.getScreenTitle() : null);
        int i4 = ArtificialStackFrames + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(boolean p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            this.WakelockPlusApi.setValue(this.ColorUtils.IsEnabledMessage(p0));
        } else {
            this.WakelockPlusApi.setValue(this.ColorUtils.IsEnabledMessage(p0));
            int i3 = 52 / 0;
        }
    }

    private final void FlutterError(Throwable p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            this.WakelockPlusApiCompanion.setValue(Boolean.FALSE);
            this.ColorUtilsCompanion.FlutterError(p0);
            this.ColorUtilsCompanion.IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.WakelockPlusApiCompanion.setValue(Boolean.FALSE);
        this.ColorUtilsCompanion.FlutterError(p0);
        this.ColorUtilsCompanion.IsEnabledMessage();
        int i3 = ArtificialStackFrames + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModel = (PreferenceCenterCategoriesViewModel) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            preferenceCenterCategoriesViewModel.Messages_gKt.setValue(Boolean.TRUE);
            preferenceCenterCategoriesViewModel.IsEnabledMessage(zBooleanValue);
            return null;
        }
        preferenceCenterCategoriesViewModel.Messages_gKt.setValue(Boolean.TRUE);
        preferenceCenterCategoriesViewModel.IsEnabledMessage(zBooleanValue);
        throw null;
    }

    private final void IsEnabledMessageCompanion(boolean p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.areEqual(this.WakelockPlusApiCompanion.getValue(), Boolean.TRUE);
            throw null;
        }
        if (Intrinsics.areEqual(this.WakelockPlusApiCompanion.getValue(), Boolean.TRUE)) {
            return;
        }
        if (FlutterError(p0)) {
            WakelockPlusApiCodec();
            return;
        }
        int i3 = ArtificialStackFrames + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 != 0) {
            WakelockPlusApiCompanioncodec2();
        } else {
            WakelockPlusApiCompanioncodec2();
            int i4 = 81 / 0;
        }
    }

    private final void WakelockPlusApiCodec() {
        PreferenceCenterModal modal;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.getValue();
            throw null;
        }
        PreferenceCenterCategoriesVO value = this.IsEnabledMessageCompanion.getValue();
        if (value != null) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
            ArtificialStackFrames = i3 % 128;
            if (i3 % 2 != 0) {
                modal = value.getModal();
                int i4 = 28 / 0;
                if (modal == null) {
                    return;
                }
            } else {
                modal = value.getModal();
                if (modal == null) {
                    return;
                }
            }
            this.ToggleMessageCompanion.setValue(new CategoriesActions.ShowModalConfirmSaving(modal));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        if (r6 != true) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0047, code lost:
    
        if (r6 != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
    
        r6 = r5.WakelockPlusApi.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
    
        if (r6 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0058, code lost:
    
        if (r6.isChecked() != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
    
        r6 = br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel.ArtificialStackFrames + 35;
        br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:?, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean FlutterError(boolean r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            androidx.lifecycle.MutableLiveData<br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategoriesVO> r1 = r5.IsEnabledMessageCompanion
            java.lang.Object r1 = r1.getValue()
            br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategoriesVO r1 = (br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategoriesVO) r1
            r2 = 0
            if (r1 == 0) goto L6d
            int r3 = br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel.ArtificialStackFrames
            int r3 = r3 + 53
            int r4 = r3 % 128
            br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = r4
            int r3 = r3 % r0
            br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterModal r1 = r1.getModal()
            if (r1 == 0) goto L6d
            int r3 = br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r3 = r3 + 79
            int r4 = r3 % 128
            br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel.ArtificialStackFrames = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L65
            java.lang.Integer r1 = r1.getType()
            if (r1 != 0) goto L2f
            goto L6d
        L2f:
            int r1 = r1.intValue()
            if (r1 != r0) goto L6d
            int r1 = br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 21
            int r3 = r1 % 128
            br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel.ArtificialStackFrames = r3
            int r1 = r1 % r0
            r3 = 1
            if (r1 == 0) goto L47
            r1 = 82
            int r1 = r1 / r2
            if (r6 == r3) goto L49
            goto L4a
        L47:
            if (r6 == 0) goto L4a
        L49:
            return r2
        L4a:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.preferencecenter.categories.domain.model.CheckBoxDataVO> r6 = r5.WakelockPlusApi
            java.lang.Object r6 = r6.getValue()
            br.com.xpinc.preferencecenter.categories.domain.model.CheckBoxDataVO r6 = (br.com.xpinc.preferencecenter.categories.domain.model.CheckBoxDataVO) r6
            if (r6 == 0) goto L6d
            boolean r6 = r6.isChecked()
            if (r6 != 0) goto L6d
            int r6 = br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel.ArtificialStackFrames
            int r6 = r6 + 35
            int r1 = r6 % 128
            br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = r1
            int r6 = r6 % r0
            r2 = r3
            goto L6d
        L65:
            r1.getType()
            r6 = 0
            r6.hashCode()
            throw r6
        L6d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel.FlutterError(boolean):boolean");
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private final void WakelockPlusApiCompanioncodec2() {
        boolean zIsChecked;
        int i = 2 % 2;
        PreferenceCenterCategoriesVO value = this.IsEnabledMessageCompanion.getValue();
        if (value != null) {
            int i2 = ArtificialStackFrames + 67;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            int i3 = i2 % 2;
            List<PreferenceCenterCategory> categories = value.getCategories();
            if (categories != null) {
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 87;
                ArtificialStackFrames = i4 % 128;
                int i5 = i4 % 2;
                this.WakelockPlusApiCompanion.setValue(Boolean.TRUE);
                CheckBoxDataVO value2 = this.WakelockPlusApi.getValue();
                if (value2 != null) {
                    int i6 = ArtificialStackFrames + 83;
                    WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
                    int i7 = i6 % 2;
                    zIsChecked = value2.isChecked();
                } else {
                    zIsChecked = false;
                }
                Completable completableObserveOn = this.ColorUtils.FlutterError(zIsChecked, categories).subscribeOn(this.FlutterError).observeOn(this.IsEnabledMessage);
                Action action = new Action() { // from class: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel$$ExternalSyntheticLambda0
                    private static int IsEnabledMessage = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        int i8 = 2 % 2;
                        int i9 = IsEnabledMessageCompanion + 51;
                        IsEnabledMessage = i9 % 128;
                        int i10 = i9 % 2;
                        PreferenceCenterCategoriesViewModel.ColorUtilsCompanion(this.FlutterError);
                        int i11 = IsEnabledMessage + 49;
                        IsEnabledMessageCompanion = i11 % 128;
                        if (i11 % 2 == 0) {
                            return;
                        }
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                };
                final PreferenceCenterCategoriesViewModel$putCategories$1$2 preferenceCenterCategoriesViewModel$putCategories$1$2 = new PreferenceCenterCategoriesViewModel$putCategories$1$2(this);
                Disposable disposableSubscribe = completableObserveOn.subscribe(action, new Consumer() { // from class: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel$$ExternalSyntheticLambda1
                    private static int ColorUtils = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        int i8 = 2 % 2;
                        int i9 = IsEnabledMessageCompanion + 5;
                        ColorUtils = i9 % 128;
                        int i10 = i9 % 2;
                        PreferenceCenterCategoriesViewModel.ColorUtilsCompanion(preferenceCenterCategoriesViewModel$putCategories$1$2, obj);
                        int i11 = IsEnabledMessageCompanion + 85;
                        ColorUtils = i11 % 128;
                        if (i11 % 2 == 0) {
                            return;
                        }
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                });
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
                DisposableKt.addTo(disposableSubscribe, getCompositeDisposable());
            }
        }
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        String screenTitle;
        int i = 2 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.WakelockPlusApiCompanion;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.setValue(bool);
        this.Messages_gKt.setValue(bool);
        this.ToggleMessageCompanion.setValue(CategoriesActions.SavingChangesSuccess.INSTANCE);
        PreferenceCenterAnalytics preferenceCenterAnalytics = this.ColorUtilsCompanion;
        PreferenceCenterCategoriesVO value = this.IsEnabledMessageCompanion.getValue();
        if (value != null) {
            int i2 = ArtificialStackFrames + 89;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            int i3 = i2 % 2;
            screenTitle = value.getScreenTitle();
            int i4 = ArtificialStackFrames + 49;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
        } else {
            screenTitle = null;
        }
        preferenceCenterAnalytics.FlutterError(screenTitle);
    }

    private final void IsEnabledMessage(Throwable p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.WakelockPlusApiCompanion.setValue(Boolean.FALSE);
            this.ToggleMessageCompanion.setValue(CategoriesActions.SavingChangesError.INSTANCE);
            this.ColorUtilsCompanion.FlutterError(p0);
            this.IsEnabledMessageCompanion.getValue();
            obj.hashCode();
            throw null;
        }
        this.WakelockPlusApiCompanion.setValue(Boolean.FALSE);
        this.ToggleMessageCompanion.setValue(CategoriesActions.SavingChangesError.INSTANCE);
        this.ColorUtilsCompanion.FlutterError(p0);
        PreferenceCenterAnalytics preferenceCenterAnalytics = this.ColorUtilsCompanion;
        PreferenceCenterCategoriesVO value = this.IsEnabledMessageCompanion.getValue();
        preferenceCenterAnalytics.IsEnabledMessage(value != null ? value.getScreenTitle() : null);
        int i3 = ArtificialStackFrames + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean Messages_gKt() {
        PreferenceCenterModal modal;
        Integer type;
        int i = 2 % 2;
        PreferenceCenterCategoriesVO value = this.IsEnabledMessageCompanion.getValue();
        if (value != null && (modal = value.getModal()) != null && (type = modal.getType()) != null && type.intValue() == 1) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 77;
            ArtificialStackFrames = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                this.Messages_gKt.getValue();
                obj.hashCode();
                throw null;
            }
            Boolean value2 = this.Messages_gKt.getValue();
            zBooleanValue = value2 != null ? value2.booleanValue() : false;
            if (zBooleanValue) {
                int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 29;
                ArtificialStackFrames = i3 % 128;
                if (i3 % 2 != 0) {
                    WakelockPlusApiCodec();
                    throw null;
                }
                WakelockPlusApiCodec();
                int i4 = ArtificialStackFrames + 47;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
                int i5 = i4 % 2;
            }
        }
        return zBooleanValue;
    }

    public final void ColorUtils(PreferenceCenterCategory p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 109;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            FlutterError(p0.getTitle());
            p0.getAction();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        FlutterError(p0.getTitle());
        String action = p0.getAction();
        if (action != null) {
            this.ToggleMessageCompanion.setValue(new CategoriesActions.NavigateTo(action));
            int i3 = ArtificialStackFrames + 39;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    public final void WakelockPlusApi() {
        PreferenceCenterModal modal;
        PreferenceCenterModal modal2;
        String analyticsKey;
        PreferenceCenterSelectAll selectAll;
        int i = 2 % 2;
        PreferenceCenterCategoriesVO value = this.IsEnabledMessageCompanion.getValue();
        String confirmButtonTitle = null;
        if (value != null && (modal2 = value.getModal()) != null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 63;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            Integer type = modal2.getType();
            if (type != null && type.intValue() == 1) {
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 105;
                ArtificialStackFrames = i4 % 128;
                if (i4 % 2 != 0) {
                    this.IsEnabledMessageCompanion.getValue();
                    throw null;
                }
                PreferenceCenterAnalytics preferenceCenterAnalytics = this.ColorUtilsCompanion;
                PreferenceCenterCategoriesVO value2 = this.IsEnabledMessageCompanion.getValue();
                if (value2 == null || (selectAll = value2.getSelectAll()) == null) {
                    analyticsKey = null;
                } else {
                    int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 109;
                    ArtificialStackFrames = i5 % 128;
                    int i6 = i5 % 2;
                    analyticsKey = selectAll.getAnalyticsKey();
                }
                CheckBoxDataVO value3 = this.WakelockPlusApi.getValue();
                preferenceCenterAnalytics.FlutterError(analyticsKey, value3 != null ? value3.isChecked() : false);
                int i7 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 41;
                ArtificialStackFrames = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 4 % 2;
                }
            }
        }
        PreferenceCenterCategoriesVO value4 = this.IsEnabledMessageCompanion.getValue();
        if (value4 != null && (modal = value4.getModal()) != null) {
            confirmButtonTitle = modal.getConfirmButtonTitle();
        }
        IsEnabledMessage(confirmButtonTitle);
        IsEnabledMessageCompanion(true);
    }

    public final void WakelockPlusApiCompanion() {
        PreferenceCenterModal modal;
        int i = 2 % 2;
        PreferenceCenterCategoriesVO value = this.IsEnabledMessageCompanion.getValue();
        IsEnabledMessage((value == null || (modal = value.getModal()) == null) ? null : modal.getDismissButtonTitle());
        PreferenceCenterCategoriesVO value2 = this.IsEnabledMessageCompanion.getValue();
        if (value2 != null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
            ArtificialStackFrames = i2 % 128;
            if (i2 % 2 != 0) {
                value2.getModal();
                throw null;
            }
            PreferenceCenterModal modal2 = value2.getModal();
            if (modal2 != null) {
                int i3 = ArtificialStackFrames + 31;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
                int i4 = i3 % 2;
                Integer type = modal2.getType();
                if (type != null) {
                    int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
                    ArtificialStackFrames = i5 % 128;
                    if (i5 % 2 == 0 ? type.intValue() == 1 : type.intValue() == 1) {
                        int i6 = ArtificialStackFrames + 119;
                        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
                        int i7 = i6 % 2;
                        this.ToggleMessageCompanion.setValue(CategoriesActions.FinishActivity.INSTANCE);
                        int i8 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
                        ArtificialStackFrames = i8 % 128;
                        int i9 = i8 % 2;
                    }
                }
            }
        }
        int i10 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 29;
        ArtificialStackFrames = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 89 / 0;
        }
    }

    private final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterAnalytics preferenceCenterAnalytics = this.ColorUtilsCompanion;
        PreferenceCenterCategoriesVO value = this.IsEnabledMessageCompanion.getValue();
        String screenTitle = null;
        if (value != null) {
            int i4 = ArtificialStackFrames + 93;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            if (i4 % 2 == 0) {
                value.getScreenTitle();
                throw null;
            }
            screenTitle = value.getScreenTitle();
        } else {
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 3;
            ArtificialStackFrames = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 4 % 5;
            }
        }
        preferenceCenterAnalytics.ColorUtils(screenTitle, p0);
    }

    private final void IsEnabledMessage(String p0) {
        String screenTitle;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 67;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        if (i2 % 2 == 0) {
            int i4 = 54 / 0;
            if (p0 == null) {
                return;
            }
        } else if (p0 == null) {
            return;
        }
        int i5 = i3 + 33;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        PreferenceCenterAnalytics preferenceCenterAnalytics = this.ColorUtilsCompanion;
        PreferenceCenterCategoriesVO value = this.IsEnabledMessageCompanion.getValue();
        if (value != null) {
            screenTitle = value.getScreenTitle();
            int i7 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 71;
            ArtificialStackFrames = i7 % 128;
            int i8 = i7 % 2;
        } else {
            screenTitle = null;
        }
        preferenceCenterAnalytics.IsEnabledMessage(screenTitle, p0);
        int i9 = ArtificialStackFrames + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i9 % 128;
        int i10 = i9 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050 A[PHI: r4
      0x0050: PHI (r4v11 br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterSelectAll) = 
      (r4v10 br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterSelectAll)
      (r4v13 br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterSelectAll)
     binds: [B:16:0x004e, B:13:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ToggleMessage(java.lang.Object[] r8) {
        /*
            r0 = 0
            r8 = r8[r0]
            br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel r8 = (br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel) r8
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel.ArtificialStackFrames
            int r2 = r2 + 15
            int r3 = r2 % 128
            br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = r3
            int r2 = r2 % r1
            r3 = 0
            if (r2 == 0) goto L8c
            br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalytics r2 = r8.ColorUtilsCompanion
            androidx.lifecycle.MutableLiveData<br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategoriesVO> r4 = r8.IsEnabledMessageCompanion
            java.lang.Object r4 = r4.getValue()
            br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategoriesVO r4 = (br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategoriesVO) r4
            if (r4 == 0) goto L25
            java.lang.String r4 = r4.getScreenTitle()
            goto L26
        L25:
            r4 = r3
        L26:
            r2.ColorUtils(r4)
            br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalytics r2 = r8.ColorUtilsCompanion
            androidx.lifecycle.MutableLiveData<br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategoriesVO> r4 = r8.IsEnabledMessageCompanion
            java.lang.Object r4 = r4.getValue()
            br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategoriesVO r4 = (br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategoriesVO) r4
            if (r4 == 0) goto L5e
            int r5 = br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel.ArtificialStackFrames
            int r5 = r5 + 73
            int r6 = r5 % 128
            br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = r6
            int r5 = r5 % r1
            if (r5 != 0) goto L4a
            br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterSelectAll r4 = r4.getSelectAll()
            r5 = 54
            int r5 = r5 / r0
            if (r4 == 0) goto L5e
            goto L50
        L4a:
            br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterSelectAll r4 = r4.getSelectAll()
            if (r4 == 0) goto L5e
        L50:
            int r5 = br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r5 = r5 + 73
            int r6 = r5 % 128
            br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel.ArtificialStackFrames = r6
            int r5 = r5 % r1
            java.lang.String r4 = r4.getAnalyticsKey()
            goto L5f
        L5e:
            r4 = r3
        L5f:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.preferencecenter.categories.domain.model.CheckBoxDataVO> r5 = r8.WakelockPlusApi
            java.lang.Object r5 = r5.getValue()
            br.com.xpinc.preferencecenter.categories.domain.model.CheckBoxDataVO r5 = (br.com.xpinc.preferencecenter.categories.domain.model.CheckBoxDataVO) r5
            if (r5 == 0) goto L84
            int r6 = br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel.ArtificialStackFrames
            int r6 = r6 + 119
            int r7 = r6 % 128
            br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = r7
            int r6 = r6 % r1
            boolean r5 = r5.isChecked()
            int r6 = br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel.ArtificialStackFrames
            int r6 = r6 + 57
            int r7 = r6 % 128
            br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = r7
            int r6 = r6 % r1
            if (r6 != 0) goto L85
            r6 = 5
            int r6 = r6 % r1
            goto L85
        L84:
            r5 = r0
        L85:
            r2.FlutterError(r4, r5)
            r8.IsEnabledMessageCompanion(r0)
            return r3
        L8c:
            br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalytics r0 = r8.ColorUtilsCompanion
            androidx.lifecycle.MutableLiveData<br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategoriesVO> r8 = r8.IsEnabledMessageCompanion
            java.lang.Object r8 = r8.getValue()
            br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategoriesVO r8 = (br.com.xpinc.preferencecenter.categories.domain.model.PreferenceCenterCategoriesVO) r8
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel.ToggleMessage(java.lang.Object[]):java.lang.Object");
    }

    public final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 93;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ArtificialStackFrames();
        this.ColorUtilsCompanion.FlutterError();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 41;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/presentation/PreferenceCenterCategoriesViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModel = (PreferenceCenterCategoriesViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<PreferenceCenterCategoriesVO> mutableLiveData = preferenceCenterCategoriesViewModel.IsEnabledMessageCompanion;
        if (i3 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 101;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 51;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModel = (PreferenceCenterCategoriesViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 3;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<CheckBoxDataVO> mutableLiveData = preferenceCenterCategoriesViewModel.WakelockPlusApi;
        int i5 = i2 + 107;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), 350634825, new Object[]{this}, zzga.ColorUtils(), -350634819, zzga.ColorUtils());
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onResume() {
        FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), -1875667547, new Object[]{this}, zzga.ColorUtils(), 1875667549, zzga.ColorUtils());
    }

    public final void ColorUtilsCompanion(boolean p0) {
        Object[] objArr = {this, Boolean.valueOf(p0)};
        FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), -492190877, objArr, zzga.ColorUtils(), 492190881, zzga.ColorUtils());
    }

    public final MutableLiveData<Boolean> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MutableLiveData<Boolean> mutableLiveData = this.WakelockPlusApiCompanion;
        int i4 = i2 + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<Boolean> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 89;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        MutableLiveData<Boolean> mutableLiveData = this.Messages_gKt;
        int i4 = i2 + 35;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 19 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<CategoriesActions> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        int i4 = i2 % 2;
        MutableLiveData<CategoriesActions> mutableLiveData = this.ToggleMessageCompanion;
        int i5 = i3 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 29 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<Integer> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 63;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Integer> mutableLiveData = this.ToggleMessage;
        int i5 = i2 + 63;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<CheckBoxDataVO> IsEnabledMessageCompanion() {
        Object[] objArr = {this};
        return (MutableLiveData) FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), -1812689779, objArr, zzga.ColorUtils(), 1812689779, zzga.ColorUtils());
    }

    public final MutableLiveData<PreferenceCenterCategoriesVO> FlutterError() {
        Object[] objArr = {this};
        return (MutableLiveData) FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), -1022258741, objArr, zzga.ColorUtils(), 1022258746, zzga.ColorUtils());
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), -548189566, new Object[]{function1, obj}, zzga.ColorUtils(), 548189573, zzga.ColorUtils());
    }

    static {
        int i = WakelockPlusApiCodec + 1;
        WakelockPlusApiCompanioncodec2 = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 95;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        preferenceCenterCategoriesViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0();
        int i4 = ArtificialStackFrames + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 21 / 0;
        }
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), -548189566, new Object[]{function1, obj}, zzga.ColorUtils(), 548189573, zzga.ColorUtils());
        int i4 = ArtificialStackFrames + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        ToggleMessageCompanion(function1, obj);
        if (i3 == 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 105;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 40 / 0;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        if (i3 == 0) {
            int i4 = 79 / 0;
        }
    }

    public static /* synthetic */ Unit FlutterError(PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModel) {
        Object[] objArr = {preferenceCenterCategoriesViewModel};
        return (Unit) FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), 2126599109, objArr, zzga.ColorUtils(), -2126599108, zzga.ColorUtils());
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ArtificialStackFrames(function1, obj);
        int i4 = ArtificialStackFrames + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 45;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(preferenceCenterCategoriesViewModel);
        }
        ColorUtils(preferenceCenterCategoriesViewModel);
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 105;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(preferenceCenterCategoriesViewModel);
        int i4 = ArtificialStackFrames + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessageCompanion;
    }
}
