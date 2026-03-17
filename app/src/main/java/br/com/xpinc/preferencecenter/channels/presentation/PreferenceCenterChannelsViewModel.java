package br.com.xpinc.preferencecenter.channels.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.preferencecenter.categories.presentation.FlipperState;
import br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractor;
import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO;
import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO;
import br.com.xpinc.preferencecenter.channels.presentation.ChannelsActions;
import br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalytics;
import br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterModal;
import io.ktor.client.request.BuildersKt;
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
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u000e\u0018\u0000 82\u00020\u0001:\u00018B-\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0017H\u0002J\u0012\u0010\u001c\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u0017H\u0002J\u000e\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 J\u0010\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u0017H\u0002J\u0010\u0010&\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 H\u0002J\b\u0010'\u001a\u00020\u001aH\u0002J\b\u0010(\u001a\u00020\u001aH\u0002J\u0010\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020+H\u0002J\b\u0010,\u001a\u00020\u001aH\u0002J\u0010\u0010-\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0017H\u0002J\u0010\u0010.\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020\rH\u0002J\u0010\u00100\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020+H\u0002J\u0006\u00101\u001a\u00020\u0017J\u0006\u00102\u001a\u00020\u001aJ\u0006\u00103\u001a\u00020\u001aJ\u0006\u00104\u001a\u00020\u001aJ\u0012\u00105\u001a\u00020\u001a2\b\u00106\u001a\u0004\u0018\u00010#H\u0002J\u0006\u00107\u001a\u00020\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u00069"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "interactor", "Lbr/com/xpinc/preferencecenter/channels/domain/PreferenceCenterChannelsInteractor;", "analytics", "Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterAnalytics;", "ioScheduler", "Lio/reactivex/Scheduler;", "mainScheduler", "<init>", "(Lbr/com/xpinc/preferencecenter/channels/domain/PreferenceCenterChannelsInteractor;Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterAnalytics;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "channels", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterChannelsVO;", "getChannels", "()Landroidx/lifecycle/MutableLiveData;", "flipperState", "", "getFlipperState", "actions", "Lbr/com/xpinc/preferencecenter/channels/presentation/ChannelsActions;", "getActions", "isSaveEnabled", "", "isSaveLoading", "loadChannels", "", "isRefresh", "saveChanges", "isConfirmed", "onChannelClick", "item", "Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;", "handleDeeplink", "action", "", "selectAll", "isEnabled", "selectChannelItem", "putChannels", "handlePutChannelsSuccess", "handlePutChannelsError", "t", "", "showModal", "needToShowModalOnSave", "onLoadChannelsSuccess", "response", "onLoadChannelsError", "onBackClick", "onSaveClick", "onModalSuccessClick", "onModalDismissClick", "tagModalClick", "title", "onRetryClick", "Companion", "preferencecenter_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterChannelsViewModel extends BaseViewModel {
    private static int ArtificialStackFrames = 0;
    public static final Companion IsEnabledMessageCompanion = new Companion(null);
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private final MutableLiveData<PreferenceCenterChannelsVO> ColorUtils;
    private final MutableLiveData<ChannelsActions> ColorUtilsCompanion;
    private final PreferenceCenterAnalytics FlutterError;
    private final MutableLiveData<Integer> IsEnabledMessage;
    private final Scheduler Messages_gKt;
    private final MutableLiveData<Boolean> ToggleMessage;
    private final PreferenceCenterChannelsInteractor ToggleMessageCompanion;
    private final Scheduler WakelockPlusApi;
    private final MutableLiveData<Boolean> WakelockPlusApiCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~(i7 | i6);
        int i9 = ~i2;
        int i10 = ~i6;
        int i11 = i8 | (~(i9 | i10 | i));
        int i12 = (~(i6 | i9 | i)) | (~(i10 | i7));
        int i13 = ~(i7 | i9);
        int i14 = i2 + i + i3 + (762713021 * i5) + (1579510587 * i4);
        int i15 = i14 * i14;
        int i16 = ((i2 * (-1846875272)) - 1480523776) + ((-1846875272) * i) + (i11 * (-1613556599)) + (i12 * (-1613556599)) + ((-1613556599) * i13) + (834535424 * i3) + ((-750387200) * i5) + ((-523632640) * i4) + ((-1971257344) * i15);
        int i17 = ((i2 * (-1364308824)) - 1074288667) + (i * (-1364308824)) + (i11 * 659) + (i12 * 659) + (i13 * 659) + (i3 * (-1364308165)) + (i5 * (-893132913)) + (i4 * 986770329) + (i15 * (-1162149888));
        switch (i16 + (i17 * i17 * (-1529413632))) {
            case 1:
                return ColorUtilsCompanion(objArr);
            case 2:
                return IsEnabledMessage(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return ToggleMessageCompanion(objArr);
            case 6:
                return Messages_gKt(objArr);
            case 7:
                return ToggleMessage(objArr);
            case 8:
                PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel = (PreferenceCenterChannelsViewModel) objArr[0];
                int i18 = 2 % 2;
                int i19 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 41;
                ArtificialStackFrames = i19 % 128;
                int i20 = i19 % 2;
                Intrinsics.checkNotNullParameter(preferenceCenterChannelsViewModel, "");
                preferenceCenterChannelsViewModel.IsEnabledMessage.setValue(Integer.valueOf(FlipperState.IsEnabledMessage.FlutterError()));
                Unit unit = Unit.INSTANCE;
                int i21 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
                ArtificialStackFrames = i21 % 128;
                int i22 = i21 % 2;
                return unit;
            default:
                return FlutterError(objArr);
        }
    }

    public static final /* synthetic */ void ColorUtils(PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel, PreferenceCenterChannelsVO preferenceCenterChannelsVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        preferenceCenterChannelsViewModel.ColorUtilsCompanion(preferenceCenterChannelsVO);
        if (i3 != 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void ColorUtils(PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        preferenceCenterChannelsViewModel.ColorUtilsCompanion(th);
        int i4 = ArtificialStackFrames + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void FlutterError(PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        preferenceCenterChannelsViewModel.FlutterError(th);
        if (i3 != 0) {
            int i4 = 50 / 0;
        }
    }

    @Inject
    public PreferenceCenterChannelsViewModel(PreferenceCenterChannelsInteractor preferenceCenterChannelsInteractor, PreferenceCenterAnalytics preferenceCenterAnalytics, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(preferenceCenterChannelsInteractor, "");
        Intrinsics.checkNotNullParameter(preferenceCenterAnalytics, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.ToggleMessageCompanion = preferenceCenterChannelsInteractor;
        this.FlutterError = preferenceCenterAnalytics;
        this.WakelockPlusApi = scheduler;
        this.Messages_gKt = scheduler2;
        this.ColorUtils = new MutableLiveData<>();
        this.IsEnabledMessage = new MutableLiveData<>();
        this.ColorUtilsCompanion = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.WakelockPlusApiCompanion = mutableLiveData;
        this.ToggleMessage = new MutableLiveData<>();
        mutableLiveData.setValue(Boolean.FALSE);
        ColorUtilsCompanion(this);
    }

    private static /* synthetic */ void ColorUtilsCompanion(PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
        ArtificialStackFrames = i2 % 128;
        preferenceCenterChannelsViewModel.IsEnabledMessageCompanion(i2 % 2 != 0);
        int i3 = ArtificialStackFrames + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ColorUtilsCompanion(boolean z, PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(preferenceCenterChannelsViewModel, "");
        if (!z) {
            int i2 = ArtificialStackFrames + 109;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            preferenceCenterChannelsViewModel.IsEnabledMessage.setValue(Integer.valueOf(FlipperState.ColorUtils.FlutterError()));
            int i4 = ArtificialStackFrames + 33;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
        }
        Unit unit = Unit.INSTANCE;
        int i6 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        ArtificialStackFrames = i6 % 128;
        int i7 = i6 % 2;
        return unit;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel = (PreferenceCenterChannelsViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(preferenceCenterChannelsViewModel, "");
            preferenceCenterChannelsViewModel.IsEnabledMessage.setValue(Integer.valueOf(FlipperState.ColorUtilsCompanion.FlutterError()));
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(preferenceCenterChannelsViewModel, "");
        preferenceCenterChannelsViewModel.IsEnabledMessage.setValue(Integer.valueOf(FlipperState.ColorUtilsCompanion.FlutterError()));
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 13 / 0;
        }
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion(boolean z) {
        int i = 2 % 2;
        Single<PreferenceCenterChannelsVO> singleSubscribeOn = this.ToggleMessageCompanion.IsEnabledMessageCompanion().observeOn(this.Messages_gKt).subscribeOn(this.WakelockPlusApi);
        final boolean z2 = false;
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 85;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) PreferenceCenterChannelsViewModel.IsEnabledMessage(-797890946, 797890947, BuildersKt.IsEnabledMessage(), new Object[]{Boolean.valueOf(z2), this}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<PreferenceCenterChannelsVO> singleDoOnSubscribe = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 85;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                PreferenceCenterChannelsViewModel.ColorUtils(function1, obj);
                int i5 = ColorUtils + 41;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 103;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = PreferenceCenterChannelsViewModel.IsEnabledMessageCompanion(this.IsEnabledMessage);
                int i5 = IsEnabledMessageCompanion + 1;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        Single<PreferenceCenterChannelsVO> singleDoOnSuccess = singleDoOnSubscribe.doOnSuccess(new Consumer() { // from class: br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 115;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    PreferenceCenterChannelsViewModel.IsEnabledMessage(-699958447, 699958453, BuildersKt.IsEnabledMessage(), new Object[]{function12, obj}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
                    int i4 = 50 / 0;
                } else {
                    PreferenceCenterChannelsViewModel.IsEnabledMessage(-699958447, 699958453, BuildersKt.IsEnabledMessage(), new Object[]{function12, obj}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
                }
                int i5 = FlutterError + 113;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 21;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    unitIsEnabledMessage = PreferenceCenterChannelsViewModel.IsEnabledMessage(this.IsEnabledMessage);
                    int i4 = 19 / 0;
                } else {
                    unitIsEnabledMessage = PreferenceCenterChannelsViewModel.IsEnabledMessage(this.IsEnabledMessage);
                }
                int i5 = ColorUtils + 27;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        Single<PreferenceCenterChannelsVO> singleDoOnError = singleDoOnSuccess.doOnError(new Consumer() { // from class: br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 113;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    PreferenceCenterChannelsViewModel.IsEnabledMessage(-667898837, 667898839, BuildersKt.IsEnabledMessage(), new Object[]{function13, obj}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
                    throw null;
                }
                PreferenceCenterChannelsViewModel.IsEnabledMessage(-667898837, 667898839, BuildersKt.IsEnabledMessage(), new Object[]{function13, obj}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
                int i4 = ColorUtilsCompanion + 95;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 38 / 0;
                }
            }
        });
        final PreferenceCenterChannelsViewModel$loadChannels$4 preferenceCenterChannelsViewModel$loadChannels$4 = new PreferenceCenterChannelsViewModel$loadChannels$4(this);
        Consumer<? super PreferenceCenterChannelsVO> consumer = new Consumer() { // from class: br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel$$ExternalSyntheticLambda8
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 17;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                PreferenceCenterChannelsViewModel.IsEnabledMessageCompanion(preferenceCenterChannelsViewModel$loadChannels$4, obj);
                if (i4 != 0) {
                    throw null;
                }
            }
        };
        final PreferenceCenterChannelsViewModel$loadChannels$5 preferenceCenterChannelsViewModel$loadChannels$5 = new PreferenceCenterChannelsViewModel$loadChannels$5(this);
        Disposable disposableSubscribe = singleDoOnError.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel$$ExternalSyntheticLambda9
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 39;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    PreferenceCenterChannelsViewModel.IsEnabledMessage(preferenceCenterChannelsViewModel$loadChannels$5, obj);
                    int i4 = 63 / 0;
                } else {
                    PreferenceCenterChannelsViewModel.IsEnabledMessage(preferenceCenterChannelsViewModel$loadChannels$5, obj);
                }
                int i5 = IsEnabledMessage + 53;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, getCompositeDisposable());
        int i2 = ArtificialStackFrames + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel = (PreferenceCenterChannelsViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        preferenceCenterChannelsViewModel.IsEnabledMessage(false);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private final void IsEnabledMessage(boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        if (Intrinsics.areEqual(this.ToggleMessage.getValue(), Boolean.TRUE)) {
            return;
        }
        if (ColorUtils(z)) {
            WakelockPlusApiCodec();
            return;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        WakelockPlusApiCompanioncodec2();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        if ((r22 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelItem) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        if ((r22 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelItemSingleChannel) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if ((r22 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.PreferenceCenterLinkText) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        IsEnabledMessage(1481003450, -1481003447, io.ktor.client.request.BuildersKt.IsEnabledMessage(), new java.lang.Object[]{r21, ((br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.PreferenceCenterLinkText) r22).getAction()}, io.ktor.client.request.BuildersKt.IsEnabledMessage(), io.ktor.client.request.BuildersKt.IsEnabledMessage(), io.ktor.client.request.BuildersKt.IsEnabledMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005a, code lost:
    
        IsEnabledMessage(1269210083, -1269210076, io.ktor.client.request.BuildersKt.IsEnabledMessage(), new java.lang.Object[]{r21, r22}, io.ktor.client.request.BuildersKt.IsEnabledMessage(), io.ktor.client.request.BuildersKt.IsEnabledMessage(), io.ktor.client.request.BuildersKt.IsEnabledMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007c, code lost:
    
        r3 = br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.ArtificialStackFrames = r3 % 128;
        r3 = r3 % 2;
        ColorUtilsCompanion(!((br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelSelectAll) r22).isEnabled());
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001e, code lost:
    
        if ((r22 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelSelectAll) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0026, code lost:
    
        if ((r22 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelSelectAll) != true) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO r22) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = 2
            int r3 = r2 % r2
            int r3 = br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r3 = r3 + 123
            int r4 = r3 % 128
            br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.ArtificialStackFrames = r4
            int r3 = r3 % r2
            java.lang.String r4 = ""
            r5 = 0
            r6 = 1
            if (r3 == 0) goto L21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            boolean r3 = r1 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelSelectAll
            r4 = 74
            int r4 = r4 / r5
            if (r3 == 0) goto L28
            goto L7c
        L21:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            boolean r3 = r1 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelSelectAll
            if (r3 == r6) goto L7c
        L28:
            boolean r3 = r1 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelItem
            if (r3 != 0) goto L5a
            boolean r3 = r1 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelItemSingleChannel
            if (r3 != 0) goto L5a
            boolean r3 = r1 instanceof br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.PreferenceCenterLinkText
            if (r3 == 0) goto L7b
            br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO$PreferenceCenterLinkText r1 = (br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.PreferenceCenterLinkText) r1
            java.lang.String r1 = r1.getAction()
            java.lang.Object[] r10 = new java.lang.Object[r2]
            r10[r5] = r0
            r10[r6] = r1
            int r13 = io.ktor.client.request.BuildersKt.IsEnabledMessage()
            int r9 = io.ktor.client.request.BuildersKt.IsEnabledMessage()
            int r12 = io.ktor.client.request.BuildersKt.IsEnabledMessage()
            int r11 = io.ktor.client.request.BuildersKt.IsEnabledMessage()
            r8 = -1481003447(0xffffffffa7b9ae49, float:-5.1536775E-15)
            r7 = 1481003450(0x584651ba, float:8.7221726E14)
            IsEnabledMessage(r7, r8, r9, r10, r11, r12, r13)
            return
        L5a:
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r2[r5] = r0
            r2[r6] = r1
            int r20 = io.ktor.client.request.BuildersKt.IsEnabledMessage()
            int r16 = io.ktor.client.request.BuildersKt.IsEnabledMessage()
            int r19 = io.ktor.client.request.BuildersKt.IsEnabledMessage()
            int r18 = io.ktor.client.request.BuildersKt.IsEnabledMessage()
            r15 = -1269210076(0xffffffffb4596424, float:-2.0246131E-7)
            r14 = 1269210083(0x4ba69be3, float:2.1837766E7)
            r17 = r2
            IsEnabledMessage(r14, r15, r16, r17, r18, r19, r20)
        L7b:
            return
        L7c:
            int r3 = br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r3 = r3 + 49
            int r4 = r3 % 128
            br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.ArtificialStackFrames = r4
            int r3 = r3 % r2
            br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO$ChannelSelectAll r1 = (br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO.ChannelSelectAll) r1
            boolean r1 = r1.isEnabled()
            r1 = r1 ^ r6
            r0.ColorUtilsCompanion(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.IsEnabledMessageCompanion(br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO):void");
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        int i = 2 % 2;
        ((PreferenceCenterChannelsViewModel) objArr[0]).ColorUtilsCompanion.setValue(new ChannelsActions.NavigateTo((String) objArr[1]));
        int i2 = ArtificialStackFrames + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private final void ColorUtilsCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.getValue();
            throw null;
        }
        PreferenceCenterChannelsVO value = this.ColorUtils.getValue();
        if (value != null) {
            this.ColorUtils.setValue(this.ToggleMessageCompanion.IsEnabledMessage(z, value));
            this.WakelockPlusApiCompanion.setValue(Boolean.TRUE);
            int i3 = ArtificialStackFrames + 111;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0030 A[PHI: r3
      0x0030: PHI (r3v6 br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO) = 
      (r3v5 br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO)
      (r3v9 br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO)
     binds: [B:8:0x002e, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ToggleMessage(java.lang.Object[] r5) {
        /*
            r0 = 0
            r1 = r5[r0]
            br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel r1 = (br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel) r1
            r2 = 1
            r5 = r5[r2]
            br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO r5 = (br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO) r5
            r2 = 2
            int r3 = r2 % r2
            int r3 = br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.ArtificialStackFrames
            int r3 = r3 + 37
            int r4 = r3 % 128
            br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r4
            int r3 = r3 % r2
            if (r3 != 0) goto L25
            androidx.lifecycle.MutableLiveData<br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO> r3 = r1.ColorUtils
            java.lang.Object r3 = r3.getValue()
            br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO r3 = (br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO) r3
            r4 = 7
            int r4 = r4 / r0
            if (r3 == 0) goto L42
            goto L30
        L25:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO> r0 = r1.ColorUtils
            java.lang.Object r0 = r0.getValue()
            r3 = r0
            br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO r3 = (br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO) r3
            if (r3 == 0) goto L42
        L30:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO> r0 = r1.ColorUtils
            br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractor r4 = r1.ToggleMessageCompanion
            br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO r5 = r4.ColorUtilsCompanion(r5, r3)
            r0.setValue(r5)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r5 = r1.WakelockPlusApiCompanion
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r5.setValue(r0)
        L42:
            int r5 = br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r5 = r5 + 83
            int r0 = r5 % 128
            br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.ArtificialStackFrames = r0
            int r5 = r5 % r2
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.ToggleMessage(java.lang.Object[]):java.lang.Object");
    }

    private static final void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 1 / 0;
        }
    }

    private final void WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        PreferenceCenterChannelsVO value = this.ColorUtils.getValue();
        if (value != null) {
            int i2 = ArtificialStackFrames + 97;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            if (i2 % 2 == 0) {
                value.getItems();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            List<PreferenceCenterDataVO> items = value.getItems();
            if (items != null) {
                this.ToggleMessage.setValue(Boolean.TRUE);
                Completable completableObserveOn = this.ToggleMessageCompanion.ColorUtils(items).subscribeOn(this.WakelockPlusApi).observeOn(this.Messages_gKt);
                Action action = new Action() { // from class: br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel$$ExternalSyntheticLambda0
                    private static int FlutterError = 1;
                    private static int IsEnabledMessage;

                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        int i3 = 2 % 2;
                        int i4 = FlutterError + 91;
                        IsEnabledMessage = i4 % 128;
                        int i5 = i4 % 2;
                        PreferenceCenterChannelsViewModel.FlutterError(this.ColorUtils);
                        int i6 = IsEnabledMessage + 87;
                        FlutterError = i6 % 128;
                        int i7 = i6 % 2;
                    }
                };
                final PreferenceCenterChannelsViewModel$putChannels$1$2 preferenceCenterChannelsViewModel$putChannels$1$2 = new PreferenceCenterChannelsViewModel$putChannels$1$2(this);
                Disposable disposableSubscribe = completableObserveOn.subscribe(action, new Consumer() { // from class: br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel$$ExternalSyntheticLambda1
                    private static int ColorUtils = 0;
                    private static int ColorUtilsCompanion = 1;

                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj2) {
                        int i3 = 2 % 2;
                        int i4 = ColorUtils + 71;
                        ColorUtilsCompanion = i4 % 128;
                        int i5 = i4 % 2;
                        PreferenceCenterChannelsViewModel.FlutterError(preferenceCenterChannelsViewModel$putChannels$1$2, obj2);
                        int i6 = ColorUtilsCompanion + 39;
                        ColorUtils = i6 % 128;
                        if (i6 % 2 != 0) {
                            throw null;
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
                DisposableKt.addTo(disposableSubscribe, getCompositeDisposable());
                int i3 = ArtificialStackFrames + 87;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
                int i4 = i3 % 2;
            }
        }
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        String screenTitle;
        int i = 2 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.ToggleMessage;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.setValue(bool);
        this.WakelockPlusApiCompanion.setValue(bool);
        this.ColorUtilsCompanion.setValue(ChannelsActions.ShowSuccessTooltip.INSTANCE);
        PreferenceCenterAnalytics preferenceCenterAnalytics = this.FlutterError;
        PreferenceCenterChannelsVO value = this.ColorUtils.getValue();
        if (value != null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            screenTitle = value.getScreenTitle();
        } else {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
            ArtificialStackFrames = i4 % 128;
            int i5 = i4 % 2;
            screenTitle = null;
        }
        preferenceCenterAnalytics.FlutterError(screenTitle);
    }

    private final void ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        String screenTitle = null;
        if (i2 % 2 == 0) {
            this.ToggleMessage.setValue(Boolean.FALSE);
            this.ColorUtilsCompanion.setValue(ChannelsActions.ShowErrorTooltip.INSTANCE);
            this.FlutterError.FlutterError(th);
            this.ColorUtils.getValue();
            screenTitle.hashCode();
            throw null;
        }
        this.ToggleMessage.setValue(Boolean.FALSE);
        this.ColorUtilsCompanion.setValue(ChannelsActions.ShowErrorTooltip.INSTANCE);
        this.FlutterError.FlutterError(th);
        PreferenceCenterAnalytics preferenceCenterAnalytics = this.FlutterError;
        PreferenceCenterChannelsVO value = this.ColorUtils.getValue();
        if (value != null) {
            int i3 = ArtificialStackFrames + 87;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            screenTitle = value.getScreenTitle();
        }
        preferenceCenterAnalytics.IsEnabledMessage(screenTitle);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r1
      0x0027: PHI (r1v7 br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO) = 
      (r1v6 br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO)
      (r1v14 br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO)
     binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void WakelockPlusApiCodec() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.ArtificialStackFrames
            int r1 = r1 + 59
            int r2 = r1 % 128
            br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            androidx.lifecycle.MutableLiveData<br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO> r1 = r4.ColorUtils
            java.lang.Object r1 = r1.getValue()
            br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO r1 = (br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO) r1
            r2 = 26
            int r2 = r2 / 0
            if (r1 == 0) goto L4b
            goto L27
        L1d:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO> r1 = r4.ColorUtils
            java.lang.Object r1 = r1.getValue()
            br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO r1 = (br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO) r1
            if (r1 == 0) goto L4b
        L27:
            int r2 = br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r2 = r2 + 99
            int r3 = r2 % 128
            br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.ArtificialStackFrames = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L43
            br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterModal r1 = r1.getModal()
            if (r1 == 0) goto L4b
            androidx.lifecycle.MutableLiveData<br.com.xpinc.preferencecenter.channels.presentation.ChannelsActions> r2 = r4.ColorUtilsCompanion
            br.com.xpinc.preferencecenter.channels.presentation.ChannelsActions$ShowModal r3 = new br.com.xpinc.preferencecenter.channels.presentation.ChannelsActions$ShowModal
            r3.<init>(r1)
            r2.setValue(r3)
            goto L4b
        L43:
            r1.getModal()
            r0 = 0
            r0.hashCode()
            throw r0
        L4b:
            int r1 = br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.ArtificialStackFrames
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.WakelockPlusApiCodec():void");
    }

    private final boolean ColorUtils(boolean z) {
        Integer type;
        List<PreferenceCenterDataVO> items;
        int i = 2 % 2;
        PreferenceCenterChannelsVO value = this.ColorUtils.getValue();
        if (value != null) {
            int i2 = ArtificialStackFrames + 111;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            if (i2 % 2 == 0) {
                value.getModal();
                throw null;
            }
            PreferenceCenterModal modal = value.getModal();
            if (modal != null && (type = modal.getType()) != null && type.intValue() == 2) {
                int i3 = ArtificialStackFrames;
                int i4 = i3 + 9;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
                int i5 = i4 % 2;
                if (z) {
                    int i6 = i3 + 31;
                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
                    int i7 = i6 % 2;
                    return false;
                }
                PreferenceCenterChannelsVO value2 = this.ColorUtils.getValue();
                if (value2 != null && (items = value2.getItems()) != null) {
                    boolean zIsEnabledMessageCompanion = this.ToggleMessageCompanion.IsEnabledMessageCompanion(items);
                    int i8 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
                    ArtificialStackFrames = i8 % 128;
                    int i9 = i8 % 2;
                    return zIsEnabledMessageCompanion;
                }
            }
        }
        int i10 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        ArtificialStackFrames = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 94 / 0;
        }
        return false;
    }

    private final void ColorUtilsCompanion(PreferenceCenterChannelsVO preferenceCenterChannelsVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        ArtificialStackFrames = i2 % 128;
        String str = null;
        if (i2 % 2 != 0) {
            this.ColorUtils.setValue(preferenceCenterChannelsVO);
            this.ColorUtils.getValue();
            throw null;
        }
        this.ColorUtils.setValue(preferenceCenterChannelsVO);
        PreferenceCenterAnalytics preferenceCenterAnalytics = this.FlutterError;
        PreferenceCenterChannelsVO value = this.ColorUtils.getValue();
        if (value != null) {
            int i3 = ArtificialStackFrames + 31;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            String screenTitle = value.getScreenTitle();
            if (i4 == 0) {
                int i5 = 82 / 0;
            }
            str = screenTitle;
        } else {
            int i6 = ArtificialStackFrames + 61;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
            int i7 = i6 % 2;
        }
        preferenceCenterAnalytics.ColorUtilsCompanion(str);
    }

    private final void FlutterError(Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.IsEnabledMessage();
        this.FlutterError.FlutterError(th);
        int i4 = ArtificialStackFrames + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public final boolean WakelockPlusApi() {
        PreferenceCenterModal modal;
        int i;
        int i2;
        int i3 = 2 % 2;
        PreferenceCenterChannelsVO value = this.ColorUtils.getValue();
        boolean zBooleanValue = false;
        if (value != null && (modal = value.getModal()) != null) {
            Integer type = modal.getType();
            if (type == null) {
                i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
                i2 = i % 128;
            } else if (type.intValue() == 1) {
                Boolean value2 = this.WakelockPlusApiCompanion.getValue();
                if (value2 != null) {
                    int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
                    ArtificialStackFrames = i4 % 128;
                    if (i4 % 2 != 0) {
                        value2.booleanValue();
                        throw null;
                    }
                    zBooleanValue = value2.booleanValue();
                }
                if (zBooleanValue) {
                    int i5 = ArtificialStackFrames + 51;
                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
                    int i6 = i5 % 2;
                    WakelockPlusApiCodec();
                    i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
                    i2 = i % 128;
                }
            }
            ArtificialStackFrames = i2;
            int i7 = i % 2;
        }
        return zBooleanValue;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        String screenTitle;
        PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel = (PreferenceCenterChannelsViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            PreferenceCenterAnalytics preferenceCenterAnalytics = preferenceCenterChannelsViewModel.FlutterError;
            preferenceCenterChannelsViewModel.ColorUtils.getValue();
            obj.hashCode();
            throw null;
        }
        PreferenceCenterAnalytics preferenceCenterAnalytics2 = preferenceCenterChannelsViewModel.FlutterError;
        PreferenceCenterChannelsVO value = preferenceCenterChannelsViewModel.ColorUtils.getValue();
        if (value != null) {
            screenTitle = value.getScreenTitle();
        } else {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            screenTitle = null;
        }
        preferenceCenterAnalytics2.ColorUtils(screenTitle);
        PreferenceCenterChannelsVO value2 = preferenceCenterChannelsViewModel.ColorUtils.getValue();
        if (value2 != null) {
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
            ArtificialStackFrames = i5 % 128;
            if (i5 % 2 != 0) {
                value2.getItems();
                obj.hashCode();
                throw null;
            }
            List<PreferenceCenterDataVO> items = value2.getItems();
            if (items != null) {
                preferenceCenterChannelsViewModel.FlutterError.IsEnabledMessageCompanion(preferenceCenterChannelsViewModel.ToggleMessageCompanion.FlutterError(items));
            }
        }
        IsEnabledMessage(-1507223974, 1507223979, BuildersKt.IsEnabledMessage(), new Object[]{preferenceCenterChannelsViewModel}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0091 A[PHI: r0
      0x0091: PHI (r0v5 br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterModal) = 
      (r0v4 br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterModal)
      (r0v6 br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterModal)
     binds: [B:34:0x008f, B:31:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ToggleMessage() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.ArtificialStackFrames
            int r1 = r1 + 19
            int r2 = r1 % 128
            br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L9c
            androidx.lifecycle.MutableLiveData<br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO> r1 = r6.ColorUtils
            java.lang.Object r1 = r1.getValue()
            br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO r1 = (br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO) r1
            r3 = 1
            if (r1 == 0) goto L6c
            br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterModal r1 = r1.getModal()
            if (r1 == 0) goto L6c
            int r4 = br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r4 = r4 + 63
            int r5 = r4 % 128
            br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.ArtificialStackFrames = r5
            int r4 = r4 % r0
            if (r4 != 0) goto L65
            java.lang.Integer r1 = r1.getType()
            if (r1 == 0) goto L6c
            int r4 = br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r4 = r4 + 83
            int r5 = r4 % 128
            br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.ArtificialStackFrames = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L43
            int r1 = r1.intValue()
            if (r1 != r3) goto L6c
            goto L49
        L43:
            int r1 = r1.intValue()
            if (r1 != r3) goto L6c
        L49:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO> r1 = r6.ColorUtils
            java.lang.Object r1 = r1.getValue()
            br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO r1 = (br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO) r1
            if (r1 == 0) goto L6c
            java.util.List r1 = r1.getItems()
            if (r1 == 0) goto L6c
            br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalytics r4 = r6.FlutterError
            br.com.xpinc.preferencecenter.channels.domain.PreferenceCenterChannelsInteractor r5 = r6.ToggleMessageCompanion
            java.util.List r1 = r5.FlutterError(r1)
            r4.IsEnabledMessageCompanion(r1)
            goto L6c
        L65:
            r1.getType()
            r2.hashCode()
            throw r2
        L6c:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO> r1 = r6.ColorUtils
            java.lang.Object r1 = r1.getValue()
            br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO r1 = (br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO) r1
            if (r1 == 0) goto L95
            int r4 = br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r4 = r4 + 113
            int r5 = r4 % 128
            br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.ArtificialStackFrames = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L8b
            br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterModal r0 = r1.getModal()
            r1 = 5
            int r1 = r1 / 0
            if (r0 == 0) goto L95
            goto L91
        L8b:
            br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterModal r0 = r1.getModal()
            if (r0 == 0) goto L95
        L91:
            java.lang.String r2 = r0.getConfirmButtonTitle()
        L95:
            r6.FlutterError(r2)
            r6.IsEnabledMessage(r3)
            return
        L9c:
            androidx.lifecycle.MutableLiveData<br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO> r0 = r6.ColorUtils
            java.lang.Object r0 = r0.getValue()
            br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO r0 = (br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO) r0
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel.ToggleMessage():void");
    }

    public final void Messages_gKt() {
        Integer type;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        String dismissButtonTitle = null;
        if (i2 % 2 == 0) {
            this.ColorUtils.getValue();
            throw null;
        }
        PreferenceCenterChannelsVO value = this.ColorUtils.getValue();
        if (value != null) {
            int i3 = ArtificialStackFrames + 17;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            PreferenceCenterModal modal = value.getModal();
            if (modal != null) {
                int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
                ArtificialStackFrames = i5 % 128;
                int i6 = i5 % 2;
                dismissButtonTitle = modal.getDismissButtonTitle();
            }
        }
        FlutterError(dismissButtonTitle);
        PreferenceCenterChannelsVO value2 = this.ColorUtils.getValue();
        if (value2 != null) {
            int i7 = ArtificialStackFrames + 49;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
            int i8 = i7 % 2;
            PreferenceCenterModal modal2 = value2.getModal();
            if (modal2 == null || (type = modal2.getType()) == null || type.intValue() != 1) {
                return;
            }
            this.ColorUtilsCompanion.setValue(ChannelsActions.FinishActivity.INSTANCE);
            int i9 = ArtificialStackFrames + 65;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i9 % 128;
            int i10 = i9 % 2;
        }
    }

    private final void FlutterError(String str) {
        String screenTitle;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 41;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        if (str != null) {
            PreferenceCenterAnalytics preferenceCenterAnalytics = this.FlutterError;
            PreferenceCenterChannelsVO value = this.ColorUtils.getValue();
            if (value != null) {
                screenTitle = value.getScreenTitle();
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
                ArtificialStackFrames = i4 % 128;
                int i5 = i4 % 2;
            } else {
                screenTitle = null;
            }
            preferenceCenterAnalytics.IsEnabledMessage(screenTitle, str);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/presentation/PreferenceCenterChannelsViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(this);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        Messages_gKt(function1, obj);
        if (i3 != 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = ArtificialStackFrames + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        ArtificialStackFrames = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
        PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel = (PreferenceCenterChannelsViewModel) objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(zBooleanValue, preferenceCenterChannelsViewModel);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public final void WakelockPlusApiCompanion() {
        int iIsEnabledMessage = BuildersKt.IsEnabledMessage();
        IsEnabledMessage(1510422637, -1510422633, BuildersKt.IsEnabledMessage(), new Object[]{this}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), iIsEnabledMessage);
    }

    public final MutableLiveData<Boolean> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 47;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.ToggleMessage;
        int i5 = i2 + 61;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 15 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<Boolean> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 117;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.WakelockPlusApiCompanion;
        int i5 = i3 + 31;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<Integer> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 47;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        MutableLiveData<Integer> mutableLiveData = this.IsEnabledMessage;
        int i5 = i3 + 75;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<PreferenceCenterChannelsVO> FlutterError() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<PreferenceCenterChannelsVO> mutableLiveData = this.ColorUtils;
        int i5 = i2 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 2 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<ChannelsActions> ColorUtils() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 67;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        MutableLiveData<ChannelsActions> mutableLiveData = this.ColorUtilsCompanion;
        int i5 = i3 + 69;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    private final void FlutterError(PreferenceCenterDataVO preferenceCenterDataVO) {
        int iIsEnabledMessage = BuildersKt.IsEnabledMessage();
        IsEnabledMessage(1269210083, -1269210076, BuildersKt.IsEnabledMessage(), new Object[]{this, preferenceCenterDataVO}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), iIsEnabledMessage);
    }

    private static /* synthetic */ void WakelockPlusApi(PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel) {
        int iIsEnabledMessage = BuildersKt.IsEnabledMessage();
        IsEnabledMessage(-1507223974, 1507223979, BuildersKt.IsEnabledMessage(), new Object[]{preferenceCenterChannelsViewModel}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), iIsEnabledMessage);
    }

    private static final Unit ToggleMessageCompanion(PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel) {
        return (Unit) IsEnabledMessage(-1293084685, 1293084693, BuildersKt.IsEnabledMessage(), new Object[]{preferenceCenterChannelsViewModel}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
    }

    private static final Unit ColorUtils(PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel) {
        return (Unit) IsEnabledMessage(693244169, -693244169, BuildersKt.IsEnabledMessage(), new Object[]{preferenceCenterChannelsViewModel}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
    }

    private final void IsEnabledMessageCompanion(String str) {
        int iIsEnabledMessage = BuildersKt.IsEnabledMessage();
        IsEnabledMessage(1481003450, -1481003447, BuildersKt.IsEnabledMessage(), new Object[]{this, str}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), iIsEnabledMessage);
    }

    static {
        int i = WakelockPlusApiCompanioncodec2 + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void ToggleMessage(Function1 function1, Object obj) {
        int iIsEnabledMessage = BuildersKt.IsEnabledMessage();
        IsEnabledMessage(-667898837, 667898839, BuildersKt.IsEnabledMessage(), new Object[]{function1, obj}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), iIsEnabledMessage);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(boolean z, PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel) {
        return (Unit) IsEnabledMessage(-797890946, 797890947, BuildersKt.IsEnabledMessage(), new Object[]{Boolean.valueOf(z), preferenceCenterChannelsViewModel}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage());
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = BuildersKt.IsEnabledMessage();
        Unit unit = (Unit) IsEnabledMessage(693244169, -693244169, BuildersKt.IsEnabledMessage(), new Object[]{preferenceCenterChannelsViewModel}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), iIsEnabledMessage);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 21;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        if (i3 == 0) {
            int i4 = 55 / 0;
        }
        int i5 = ArtificialStackFrames + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ArtificialStackFrames(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        preferenceCenterChannelsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        ToggleMessageCompanion(function1, obj);
        if (i3 == 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int iIsEnabledMessage = BuildersKt.IsEnabledMessage();
        IsEnabledMessage(-699958447, 699958453, BuildersKt.IsEnabledMessage(), new Object[]{function1, obj}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), iIsEnabledMessage);
    }

    public static /* synthetic */ Unit IsEnabledMessage(PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = BuildersKt.IsEnabledMessage();
        Unit unit = (Unit) IsEnabledMessage(-1293084685, 1293084693, BuildersKt.IsEnabledMessage(), new Object[]{preferenceCenterChannelsViewModel}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), iIsEnabledMessage);
        int i4 = ArtificialStackFrames + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 36 / 0;
        }
        return unit;
    }
}
