package br.com.xp.productoperations.pdfTerms.presentation;

import br.com.xp.productoperations.pdfTerms.domain.PdfTermsContract;
import br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda6;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.io.InputStream;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\rR\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u000f\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001a"}, d2 = {"Lbr/com/xp/productoperations/pdfTerms/presentation/PdfTermsPresenter;", "Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IPresenter;", "Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IView;", "p0", "Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IInteractor;", "p1", "Lio/reactivex/Scheduler;", "p2", "p3", "<init>", "(Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IView;Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "attachView", "()V", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V", "detachView", "ColorUtils", "Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IView;", "IsEnabledMessage", "Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IInteractor;", "FlutterError", "Lio/reactivex/Scheduler;", "ColorUtilsCompanion", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfTermsPresenter implements PdfTermsContract.IPresenter {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PdfTermsContract.IView IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CompositeDisposable IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final PdfTermsContract.IInteractor ColorUtils;

    public static /* synthetic */ Object IsEnabledMessage(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i3;
        int i9 = ~i2;
        int i10 = (~(i7 | i8 | i9)) | (~(i6 | i3));
        int i11 = ~(i2 | i3);
        int i12 = i10 | i11;
        int i13 = ~(i7 | i3);
        int i14 = i11 | i7 | (~(i8 | i9));
        int i15 = i6 + i3 + i4 + (1349231875 * i5) + (1735201104 * i);
        int i16 = i15 * i15;
        int i17 = ((-413510627) * i6) + 1558183936 + (237349861 * i3) + (i12 * 325430244) + (325430244 * i13) + ((-325430244) * i14) + ((-88080384) * i4) + ((-1337982976) * i5) + (469762048 * i) + (1272971264 * i16);
        int i18 = ((i6 * 236314795) - 374860141) + (i3 * 236313123) + (i12 * (-836)) + (i13 * (-836)) + (i14 * 836) + (i4 * 236313959) + (i5 * (-66979019)) + (i * (-1872492752)) + (i16 * (-417333248));
        return i17 + ((i18 * i18) * 639631360) != 1 ? IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    @Inject
    public PdfTermsPresenter(PdfTermsContract.IView iView, PdfTermsContract.IInteractor iInteractor, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.IsEnabledMessage = iView;
        this.ColorUtils = iInteractor;
        this.ColorUtilsCompanion = scheduler;
        this.FlutterError = scheduler2;
        this.IsEnabledMessageCompanion = new CompositeDisposable();
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = 41 / 0;
        return null;
    }

    private static final Unit IsEnabledMessageCompanion(PdfTermsPresenter pdfTermsPresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pdfTermsPresenter, "");
        pdfTermsPresenter.IsEnabledMessage.showLoading();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 91;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void FlutterError(PdfTermsPresenter pdfTermsPresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pdfTermsPresenter, "");
            pdfTermsPresenter.IsEnabledMessage.hideLoadingNow();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(pdfTermsPresenter, "");
        pdfTermsPresenter.IsEnabledMessage.hideLoadingNow();
        int i3 = WakelockPlusApiCompanion + 19;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 95;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(PdfTermsPresenter pdfTermsPresenter, Pair pair) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pdfTermsPresenter, "");
        if (!(!((Boolean) pair.getFirst()).booleanValue())) {
            int i2 = ToggleMessageCompanion + 27;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                pdfTermsPresenter.IsEnabledMessage.ColorUtilsCompanion((InputStream) pair.getSecond());
                int i3 = 44 / 0;
            } else {
                pdfTermsPresenter.IsEnabledMessage.ColorUtilsCompanion((InputStream) pair.getSecond());
            }
        } else {
            pdfTermsPresenter.IsEnabledMessage.FlutterError();
            int i4 = WakelockPlusApiCompanion + 37;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 93;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 93;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        PdfTermsPresenter pdfTermsPresenter = (PdfTermsPresenter) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pdfTermsPresenter, "");
            pdfTermsPresenter.IsEnabledMessage.FlutterError();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(pdfTermsPresenter, "");
        pdfTermsPresenter.IsEnabledMessage.FlutterError();
        int i3 = 30 / 0;
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        if (p0 == null) {
            this.IsEnabledMessage.FlutterError();
            int i4 = WakelockPlusApiCompanion + 3;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        CompositeDisposable compositeDisposable = this.IsEnabledMessageCompanion;
        Single<Pair<Boolean, InputStream>> singleSubscribeOn = this.ColorUtils.IsEnabledMessage(p0).observeOn(this.ColorUtilsCompanion).subscribeOn(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.pdfTerms.presentation.PdfTermsPresenter$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 21;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                PdfTermsPresenter pdfTermsPresenter = this.ColorUtils;
                Disposable disposable = (Disposable) obj2;
                if (i7 != 0) {
                    return PdfTermsPresenter.m313$r8$lambda$bEv7AWs1mLThqQfUMXXMDG52Zc(pdfTermsPresenter, disposable);
                }
                Unit unitM313$r8$lambda$bEv7AWs1mLThqQfUMXXMDG52Zc = PdfTermsPresenter.m313$r8$lambda$bEv7AWs1mLThqQfUMXXMDG52Zc(pdfTermsPresenter, disposable);
                int i8 = 34 / 0;
                return unitM313$r8$lambda$bEv7AWs1mLThqQfUMXXMDG52Zc;
            }
        };
        Single<Pair<Boolean, InputStream>> singleDoFinally = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.pdfTerms.presentation.PdfTermsPresenter$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj2) {
                int i5 = 2 % 2;
                int i6 = FlutterError + 85;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    PdfTermsPresenter.m311$r8$lambda$1rDsnkJo8tjZ77A3fkjAihQlWg(function1, obj2);
                    int i7 = 90 / 0;
                } else {
                    PdfTermsPresenter.m311$r8$lambda$1rDsnkJo8tjZ77A3fkjAihQlWg(function1, obj2);
                }
                int i8 = IsEnabledMessage + 85;
                FlutterError = i8 % 128;
                if (i8 % 2 == 0) {
                    int i9 = 84 / 0;
                }
            }
        }).doFinally(new Action() { // from class: br.com.xp.productoperations.pdfTerms.presentation.PdfTermsPresenter$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 117;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    PdfTermsPresenter.m312$r8$lambda$ULGNAXBAWuaG21Kl5JkK8j8Zu8(this.FlutterError);
                    throw null;
                }
                PdfTermsPresenter.m312$r8$lambda$ULGNAXBAWuaG21Kl5JkK8j8Zu8(this.FlutterError);
                int i7 = ColorUtils + 125;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    throw null;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.pdfTerms.presentation.PdfTermsPresenter$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i5 = 2 % 2;
                int i6 = FlutterError + 67;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                PdfTermsPresenter pdfTermsPresenter = this.ColorUtilsCompanion;
                Pair pair = (Pair) obj2;
                if (i7 == 0) {
                    return PdfTermsPresenter.$r8$lambda$VJrJcRynNuQ1jIcNWEFP_mRxrOs(pdfTermsPresenter, pair);
                }
                PdfTermsPresenter.$r8$lambda$VJrJcRynNuQ1jIcNWEFP_mRxrOs(pdfTermsPresenter, pair);
                throw null;
            }
        };
        Consumer<? super Pair<Boolean, InputStream>> consumer = new Consumer() { // from class: br.com.xp.productoperations.pdfTerms.presentation.PdfTermsPresenter$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj2) {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 95;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    PdfTermsPresenter.$r8$lambda$V1L2v0W81bxWc1ssgWSJOD1FYT0(function12, obj2);
                    throw null;
                }
                PdfTermsPresenter.$r8$lambda$V1L2v0W81bxWc1ssgWSJOD1FYT0(function12, obj2);
                int i7 = ColorUtils + 17;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 87 / 0;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.pdfTerms.presentation.PdfTermsPresenter$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 121;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    PdfTermsPresenter.$r8$lambda$g29eebmD1_LkCphimbd5KBfkzOE(this.FlutterError, (Throwable) obj2);
                    Object obj3 = null;
                    obj3.hashCode();
                    throw null;
                }
                Unit unit$r8$lambda$g29eebmD1_LkCphimbd5KBfkzOE = PdfTermsPresenter.$r8$lambda$g29eebmD1_LkCphimbd5KBfkzOE(this.FlutterError, (Throwable) obj2);
                int i7 = ColorUtilsCompanion + 125;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                return unit$r8$lambda$g29eebmD1_LkCphimbd5KBfkzOE;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.pdfTerms.presentation.PdfTermsPresenter$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj2) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 29;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                PdfTermsPresenter.$r8$lambda$hQ0FFIN2_fUxhb_UexiXSLfpwp0(function13, obj2);
                if (i7 != 0) {
                    return;
                }
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        }));
        int i5 = WakelockPlusApiCompanion + 59;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void detachView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.dispose();
        } else {
            this.IsEnabledMessageCompanion.dispose();
            int i3 = 80 / 0;
        }
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void attachView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtils(PdfTermsPresenter pdfTermsPresenter) {
        return (Unit) IsEnabledMessage(NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), new Object[]{pdfTermsPresenter}, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), -1462250335, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), 1462250335);
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        IsEnabledMessage(NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), new Object[]{function1, obj}, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), 1701845724, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), -1701845723);
    }

    public static /* synthetic */ void $r8$lambda$hQ0FFIN2_fUxhb_UexiXSLfpwp0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 38 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 37;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$g29eebmD1_LkCphimbd5KBfkzOE(PdfTermsPresenter pdfTermsPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        Unit unit = (Unit) IsEnabledMessage(NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), new Object[]{pdfTermsPresenter}, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), -1462250335, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), 1462250335);
        int i3 = ToggleMessageCompanion + 69;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    /* JADX INFO: renamed from: $r8$lambda$bEv7AWs1mLThqQfU-MXXMDG52Zc, reason: not valid java name */
    public static /* synthetic */ Unit m313$r8$lambda$bEv7AWs1mLThqQfUMXXMDG52Zc(PdfTermsPresenter pdfTermsPresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(pdfTermsPresenter);
        int i4 = WakelockPlusApiCompanion + 9;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$VJrJcRynNuQ1jIcNWEFP_mRxrOs(PdfTermsPresenter pdfTermsPresenter, Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(pdfTermsPresenter, pair);
        int i4 = ToggleMessageCompanion + 81;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$V1L2v0W81bxWc1ssgWSJOD1FYT0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        int i4 = ToggleMessageCompanion + 69;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$ULGNAXB-AWuaG21Kl5JkK8j8Zu8, reason: not valid java name */
    public static /* synthetic */ void m312$r8$lambda$ULGNAXBAWuaG21Kl5JkK8j8Zu8(PdfTermsPresenter pdfTermsPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 45;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(pdfTermsPresenter);
        if (i3 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$1rDsnkJo8t-jZ77A3fkjAihQlWg, reason: not valid java name */
    public static /* synthetic */ void m311$r8$lambda$1rDsnkJo8tjZ77A3fkjAihQlWg(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 87;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), new Object[]{function1, obj}, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), 1701845724, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), -1701845723);
        int i4 = ToggleMessageCompanion + 59;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
    }
}
