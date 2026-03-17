package br.com.xpinc.stock.services.list.presentation.viewmodel;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.commons.data.model.ErrorResponse;
import br.com.xpinc.stock.commons.exceptions.ServicesException;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.services.list.data.model.NewServicesTabAnalyticsItem;
import br.com.xpinc.stock.services.list.data.model.NewServicesTermsContentResponse;
import br.com.xpinc.stock.services.list.domain.NewServicesTabAnalytics;
import br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractor;
import br.com.xpinc.stock.services.list.presentation.viewmodel.TermsState;
import com.qualtrics.digital.ViewCounter;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B=\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0017\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u0014\u0010\u0013\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u0014\u0010\u0015\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u0014\u0010\u001b\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010#R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\"0%8\u0007¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b\u001e\u0010'"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/viewmodel/TermViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabAnalytics;", "p2", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p3", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabLandingPageInteractor;", "p4", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p5", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/stock/services/list/domain/NewServicesTabAnalytics;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lbr/com/xpinc/stock/services/list/domain/NewServicesTabLandingPageInteractor;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;)V", "", "ColorUtilsCompanion", "()V", "", "IsEnabledMessage", "(I)V", "ColorUtils", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabAnalyticsItem;", "FlutterError", "(Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabAnalyticsItem;)V", "Lio/reactivex/Scheduler;", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabAnalytics;", "ToggleMessage", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabLandingPageInteractor;", "IsEnabledMessageCompanion", "WakelockPlusApi", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/TermsState;", "Landroidx/lifecycle/MutableLiveData;", "ToggleMessageCompanion", "Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermViewModel extends BaseViewModel {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final NewServicesTabLandingPageInteractor IsEnabledMessageCompanion;
    private final Scheduler FlutterError;
    private final NewServicesTabAnalytics IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<TermsState> ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final RemoteConfigRepository ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final LiveData<TermsState> Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final CrashReporter ToggleMessage;

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i5;
        int i9 = (~(i7 | i8)) | (~(i7 | i));
        int i10 = ~(i6 | i);
        int i11 = ~i;
        int i12 = (~(i5 | i7 | i11)) | i10;
        int i13 = i7 | (~(i8 | i11));
        int i14 = i6 + i + i3 + ((-1570926368) * i4) + ((-1409401439) * i2);
        int i15 = i14 * i14;
        int i16 = (((-543990125) * i6) - 657981440) + (821186744 * i) + ((-1953193618) * i9) + ((-976596809) * i12) + (976596809 * i13) + (1797783552 * i3) + (1124073472 * i4) + ((-332922880) * i2) + ((-1182662656) * i15);
        int i17 = (i6 * 1410161459) + 847508490 + (i * 1410159032) + (i9 * (-1618)) + (i12 * (-809)) + (i13 * 809) + (i3 * 1410159841) + (i4 * 1126552800) + (i2 * (-1948647807)) + (i15 * (-1287520256));
        int i18 = i16 + (i17 * i17 * (-1577189376));
        if (i18 != 1) {
            return i18 != 2 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
        }
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i19 = 2 % 2;
        int i20 = Messages_gKt + 57;
        WakelockPlusApiCompanion = i20 % 128;
        int i21 = i20 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i22 = Messages_gKt + 111;
        WakelockPlusApiCompanion = i22 % 128;
        int i23 = i22 % 2;
        return null;
    }

    @Inject
    public TermViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, NewServicesTabAnalytics newServicesTabAnalytics, RemoteConfigRepository remoteConfigRepository, NewServicesTabLandingPageInteractor newServicesTabLandingPageInteractor, CrashReporter crashReporter) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(newServicesTabAnalytics, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageInteractor, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        this.ColorUtilsCompanion = scheduler;
        this.FlutterError = scheduler2;
        this.IsEnabledMessage = newServicesTabAnalytics;
        this.ColorUtils = remoteConfigRepository;
        this.IsEnabledMessageCompanion = newServicesTabLandingPageInteractor;
        this.ToggleMessage = crashReporter;
        MutableLiveData<TermsState> mutableLiveData = new MutableLiveData<>();
        this.ToggleMessageCompanion = mutableLiveData;
        this.Messages_gKt = mutableLiveData;
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 39;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.ToggleMessageCompanion.setValue(TermsState.Close.INSTANCE);
            throw null;
        }
        this.ToggleMessageCompanion.setValue(TermsState.Close.INSTANCE);
        int i3 = Messages_gKt + 19;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TermViewModel termViewModel = (TermViewModel) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 37;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        termViewModel.ColorUtils(iIntValue);
        if (i3 != 0) {
            return null;
        }
        int i4 = 83 / 0;
        return null;
    }

    public final void ColorUtils(int p0) {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<NewServicesTermsContentResponse> singleObserveOn = this.IsEnabledMessageCompanion.FlutterError(p0).subscribeOn(this.FlutterError).observeOn(this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.TermViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 103;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = TermViewModel.FlutterError(this.IsEnabledMessage);
                int i5 = FlutterError + 63;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        };
        Single<NewServicesTermsContentResponse> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.TermViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 67;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    TermViewModel.FlutterError(function1, obj);
                    throw null;
                }
                TermViewModel.FlutterError(function1, obj);
                int i4 = ColorUtils + 43;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.TermViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 81;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    TermViewModel.FlutterError(this.IsEnabledMessage, (NewServicesTermsContentResponse) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitFlutterError = TermViewModel.FlutterError(this.IsEnabledMessage, (NewServicesTermsContentResponse) obj);
                int i4 = ColorUtilsCompanion + 53;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitFlutterError;
            }
        };
        Consumer<? super NewServicesTermsContentResponse> consumer = new Consumer() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.TermViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 51;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                TermViewModel.IsEnabledMessageCompanion(function12, obj);
                int i5 = ColorUtilsCompanion + 49;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 49 / 0;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.TermViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 117;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = TermViewModel.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = ColorUtils + 103;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.services.list.presentation.viewmodel.TermViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 95;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    TermViewModel.FlutterError(-1686889016, new Object[]{function13, obj}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), 1686889016);
                } else {
                    TermViewModel.FlutterError(-1686889016, new Object[]{function13, obj}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), 1686889016);
                    throw null;
                }
            }
        }));
        int i2 = Messages_gKt + 43;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        WakelockPlusApiCompanion = i2 % 128;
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

    private static final Unit ColorUtilsCompanion(TermViewModel termViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(termViewModel, "");
        termViewModel.ToggleMessageCompanion.setValue(TermsState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 93;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessage(TermViewModel termViewModel, NewServicesTermsContentResponse newServicesTermsContentResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(termViewModel, "");
        termViewModel.FlutterError(new NewServicesTabAnalyticsItem(null, newServicesTermsContentResponse.getTagAnalytics(), 1, null));
        MutableLiveData<TermsState> mutableLiveData = termViewModel.ToggleMessageCompanion;
        Intrinsics.checkNotNull(newServicesTermsContentResponse);
        mutableLiveData.setValue(new TermsState.Success(newServicesTermsContentResponse));
        Unit unit = Unit.INSTANCE;
        int i2 = Messages_gKt + 87;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 82 / 0;
        }
        return unit;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 21;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanion + 41;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ColorUtils(TermViewModel termViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(termViewModel, "");
        termViewModel.FlutterError();
        if (!(!(th instanceof ServicesException))) {
            int i4 = WakelockPlusApiCompanion + 117;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                termViewModel.ToggleMessage.FlutterError(th);
                MutableLiveData<TermsState> mutableLiveData = termViewModel.ToggleMessageCompanion;
                ((ServicesException) th).IsEnabledMessage();
                error.hashCode();
                throw null;
            }
            termViewModel.ToggleMessage.FlutterError(th);
            MutableLiveData<TermsState> mutableLiveData2 = termViewModel.ToggleMessageCompanion;
            ErrorResponse errorResponseIsEnabledMessage = ((ServicesException) th).IsEnabledMessage();
            mutableLiveData2.setValue(errorResponseIsEnabledMessage != null ? new TermsState.Error(errorResponseIsEnabledMessage.getTitle(), errorResponseIsEnabledMessage.getMessage()) : null);
        } else {
            termViewModel.ToggleMessageCompanion.setValue(new TermsState.Error(termViewModel.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda0(), termViewModel.ColorUtils.ArtificialStackFrames()));
            int i5 = Messages_gKt + 63;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        return Unit.INSTANCE;
    }

    private void FlutterError(NewServicesTabAnalyticsItem p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 29;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.IsEnabledMessageCompanion(p0);
        int i4 = Messages_gKt + 67;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 21 / 0;
        }
    }

    private void FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.ColorUtils();
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessage.ColorUtils();
        int i3 = Messages_gKt + 77;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        if (i3 == 0) {
            int i4 = 43 / 0;
        }
        int i5 = Messages_gKt + 89;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    public final void IsEnabledMessage(int p0) {
        FlutterError(767936866, new Object[]{this, Integer.valueOf(p0)}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), -767936864);
    }

    public final LiveData<TermsState> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 69;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LiveData<TermsState> liveData = this.Messages_gKt;
        int i4 = i2 + 31;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 2 / 0;
        }
        return liveData;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        FlutterError(1512819433, new Object[]{function1, obj}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), -1512819432);
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 19;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(1512819433, new Object[]{function1, obj}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), -1512819432);
        int i4 = WakelockPlusApiCompanion + 65;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 37;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        int i4 = WakelockPlusApiCompanion + 51;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(TermViewModel termViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 125;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(termViewModel, th);
        }
        ColorUtils(termViewModel, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(TermViewModel termViewModel, NewServicesTermsContentResponse newServicesTermsContentResponse) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(termViewModel, newServicesTermsContentResponse);
        int i4 = WakelockPlusApiCompanion + 69;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit FlutterError(TermViewModel termViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(termViewModel);
        int i4 = WakelockPlusApiCompanion + 49;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }
}
