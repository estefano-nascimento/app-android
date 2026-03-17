package br.com.xp.productoperations.terms.presentation;

import br.com.xp.productoperations.terms.domain.TermsWebViewContract;
import br.com.xp.productoperations.terms.domain.model.InvestmentTerm;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.xpinc.soma.progress.R;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\rR\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0014\u0010\u0013\u001a\u00020\u00198\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001a"}, d2 = {"Lbr/com/xp/productoperations/terms/presentation/TermsWebViewPresenter;", "Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IPresenter;", "Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IView;", "p0", "Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IInteractor;", "p1", "Lio/reactivex/Scheduler;", "p2", "p3", "<init>", "(Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IView;Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "attachView", "()V", "", "FlutterError", "(Ljava/lang/String;)V", "ColorUtilsCompanion", "detachView", "IsEnabledMessageCompanion", "Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IView;", "ColorUtils", "Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IInteractor;", "Lio/reactivex/Scheduler;", "IsEnabledMessage", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermsWebViewPresenter implements TermsWebViewContract.IPresenter {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final TermsWebViewContract.IInteractor ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CompositeDisposable IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final TermsWebViewContract.IView ColorUtils;

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = (~(i7 | i6)) | i4;
        int i9 = (~(i7 | (~i6))) | (~((~i4) | i7)) | (~(i4 | i | i6));
        int i10 = ~(i6 | i4);
        int i11 = i4 + i + i2 + ((-813770285) * i3) + (135932771 * i5);
        int i12 = i11 * i11;
        int i13 = (526900465 * i4) + 74317824 + ((-1745228167) * i) + ((-249289968) * i8) + (2022838664 * i9) + ((-2022838664) * i10) + (277610496 * i2) + (1331953664 * i3) + ((-366739456) * i5) + ((-1308753920) * i12);
        int i14 = (i4 * 1149714451) + 247108311 + (i * 1149714091) + (i8 * (-720)) + (i9 * SpaySdk.ERROR_SPAY_APP_INTEGRITY_CHECK_FAIL) + (i10 * SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS) + (i2 * 1149713731) + (i3 * 1918847289) + (i5 * (-2006650391)) + (i12 * 460980224);
        int i15 = i13 + (i14 * i14 * (-1418592256));
        if (i15 != 1) {
            return i15 != 2 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr);
        }
        TermsWebViewPresenter termsWebViewPresenter = (TermsWebViewPresenter) objArr[0];
        int i16 = 2 % 2;
        int i17 = WakelockPlusApi + 91;
        ToggleMessageCompanion = i17 % 128;
        int i18 = i17 % 2;
        Intrinsics.checkNotNullParameter(termsWebViewPresenter, "");
        termsWebViewPresenter.ColorUtils.hideLoadingNow();
        int i19 = WakelockPlusApi + 125;
        ToggleMessageCompanion = i19 % 128;
        int i20 = i19 % 2;
        return null;
    }

    @Inject
    public TermsWebViewPresenter(TermsWebViewContract.IView iView, TermsWebViewContract.IInteractor iInteractor, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.ColorUtils = iView;
        this.ColorUtilsCompanion = iInteractor;
        this.FlutterError = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.IsEnabledMessageCompanion = new CompositeDisposable();
    }

    @Override // br.com.xp.productoperations.terms.domain.TermsWebViewContract.IPresenter
    public final void FlutterError(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        CompositeDisposable compositeDisposable = this.IsEnabledMessageCompanion;
        Single<Pair<Integer, InvestmentTerm>> singleSubscribeOn = this.ColorUtilsCompanion.IsEnabledMessage(p0).observeOn(this.FlutterError).subscribeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.terms.presentation.TermsWebViewPresenter$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 65;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$OxTqe2uuBFaEHciGxe4tokvM4NA = TermsWebViewPresenter.$r8$lambda$OxTqe2uuBFaEHciGxe4tokvM4NA(this.IsEnabledMessage, (Disposable) obj);
                int i5 = ColorUtils + 7;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$OxTqe2uuBFaEHciGxe4tokvM4NA;
            }
        };
        Single<Pair<Integer, InvestmentTerm>> singleDoFinally = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.terms.presentation.TermsWebViewPresenter$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 33;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                TermsWebViewPresenter.m346$r8$lambda$isnUx1M827E4AWw28vRs2Sv2sk(function1, obj);
                int i5 = IsEnabledMessageCompanion + 57;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }).doFinally(new Action() { // from class: br.com.xp.productoperations.terms.presentation.TermsWebViewPresenter$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 71;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    TermsWebViewPresenter.m345$r8$lambda$aMzbT2m_TEv6Q7OFf38RIclcNA(this.ColorUtilsCompanion);
                    int i4 = 36 / 0;
                } else {
                    TermsWebViewPresenter.m345$r8$lambda$aMzbT2m_TEv6Q7OFf38RIclcNA(this.ColorUtilsCompanion);
                }
                int i5 = IsEnabledMessageCompanion + 29;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.terms.presentation.TermsWebViewPresenter$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 49;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$bBeKt3IvSHZt83kTIFGnOekY2y0 = TermsWebViewPresenter.$r8$lambda$bBeKt3IvSHZt83kTIFGnOekY2y0(this.IsEnabledMessageCompanion, (Pair) obj);
                int i5 = FlutterError + 7;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 38 / 0;
                }
                return unit$r8$lambda$bBeKt3IvSHZt83kTIFGnOekY2y0;
            }
        };
        Consumer<? super Pair<Integer, InvestmentTerm>> consumer = new Consumer() { // from class: br.com.xp.productoperations.terms.presentation.TermsWebViewPresenter$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 43;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    TermsWebViewPresenter.$r8$lambda$LlBuRwzieJa8r4mPJQt8FjmvqDg(function12, obj);
                    throw null;
                }
                TermsWebViewPresenter.$r8$lambda$LlBuRwzieJa8r4mPJQt8FjmvqDg(function12, obj);
                int i4 = IsEnabledMessageCompanion + 13;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.terms.presentation.TermsWebViewPresenter$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitM344$r8$lambda$GT4jGOMsGDZPQoEduBgdhmD650;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 43;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    unitM344$r8$lambda$GT4jGOMsGDZPQoEduBgdhmD650 = TermsWebViewPresenter.m344$r8$lambda$GT4jGOMsGDZPQoEduBgdhmD650(this.ColorUtilsCompanion, (Throwable) obj);
                    int i4 = 27 / 0;
                } else {
                    unitM344$r8$lambda$GT4jGOMsGDZPQoEduBgdhmD650 = TermsWebViewPresenter.m344$r8$lambda$GT4jGOMsGDZPQoEduBgdhmD650(this.ColorUtilsCompanion, (Throwable) obj);
                }
                int i5 = IsEnabledMessageCompanion + 97;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitM344$r8$lambda$GT4jGOMsGDZPQoEduBgdhmD650;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.terms.presentation.TermsWebViewPresenter$$ExternalSyntheticLambda10
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 61;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                TermsWebViewPresenter.$r8$lambda$8TFq0hnTFeLnLhzPOgFDc1QPivs(function13, obj);
                int i5 = ColorUtilsCompanion + 61;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApi + 89;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 27;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(TermsWebViewPresenter termsWebViewPresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(termsWebViewPresenter, "");
            termsWebViewPresenter.ColorUtils.showLoading();
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(termsWebViewPresenter, "");
        termsWebViewPresenter.ColorUtils.showLoading();
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessageCompanion + 33;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        TermsWebViewPresenter termsWebViewPresenter = (TermsWebViewPresenter) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(termsWebViewPresenter, "");
        termsWebViewPresenter.ColorUtils.hideLoadingNow();
        int i4 = WakelockPlusApi + 17;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 71;
        WakelockPlusApi = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ToggleMessageCompanion + 115;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ToggleMessageCompanion + 111;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit FlutterError(br.com.xp.productoperations.terms.presentation.TermsWebViewPresenter r3, kotlin.Pair r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.terms.presentation.TermsWebViewPresenter.ToggleMessageCompanion
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xp.productoperations.terms.presentation.TermsWebViewPresenter.WakelockPlusApi = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L28
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            java.lang.Object r1 = r4.getFirst()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            boolean r1 = br.com.xp.shared.extensions.KotlinExtensionsKt.IsEnabledMessage(r1)
            r2 = 40
            int r2 = r2 / 0
            if (r1 == 0) goto L4b
            goto L3b
        L28:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            java.lang.Object r1 = r4.getFirst()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            boolean r1 = br.com.xp.shared.extensions.KotlinExtensionsKt.IsEnabledMessage(r1)
            if (r1 == 0) goto L4b
        L3b:
            br.com.xp.productoperations.terms.domain.TermsWebViewContract$IView r3 = r3.ColorUtils
            java.lang.Object r4 = r4.getSecond()
            br.com.xp.productoperations.terms.domain.model.InvestmentTerm r4 = (br.com.xp.productoperations.terms.domain.model.InvestmentTerm) r4
            java.lang.String r4 = r4.getHtml()
            r3.FlutterError(r4)
            goto L59
        L4b:
            br.com.xp.productoperations.terms.domain.TermsWebViewContract$IView r3 = r3.ColorUtils
            r3.ColorUtilsCompanion()
            int r3 = br.com.xp.productoperations.terms.presentation.TermsWebViewPresenter.WakelockPlusApi
            int r3 = r3 + 21
            int r4 = r3 % 128
            br.com.xp.productoperations.terms.presentation.TermsWebViewPresenter.ToggleMessageCompanion = r4
            int r3 = r3 % r0
        L59:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.terms.presentation.TermsWebViewPresenter.FlutterError(br.com.xp.productoperations.terms.presentation.TermsWebViewPresenter, kotlin.Pair):kotlin.Unit");
    }

    private static final Unit FlutterError(TermsWebViewPresenter termsWebViewPresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 19;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(termsWebViewPresenter, "");
        termsWebViewPresenter.ColorUtils.ColorUtilsCompanion();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 61;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 53 / 0;
        }
        return unit;
    }

    @Override // br.com.xp.productoperations.terms.domain.TermsWebViewContract.IPresenter
    public final void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        CompositeDisposable compositeDisposable = this.IsEnabledMessageCompanion;
        Single<String> singleSubscribeOn = this.ColorUtilsCompanion.FlutterError(p0).observeOn(this.FlutterError).subscribeOn(this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.terms.presentation.TermsWebViewPresenter$$ExternalSyntheticLambda11
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 71;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                TermsWebViewPresenter termsWebViewPresenter = this.FlutterError;
                Disposable disposable = (Disposable) obj;
                if (i4 != 0) {
                    return TermsWebViewPresenter.$r8$lambda$qkyYqh_LI5B4c2EaDOh_hYuUgLE(termsWebViewPresenter, disposable);
                }
                TermsWebViewPresenter.$r8$lambda$qkyYqh_LI5B4c2EaDOh_hYuUgLE(termsWebViewPresenter, disposable);
                throw null;
            }
        };
        Single<String> singleDoFinally = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.terms.presentation.TermsWebViewPresenter$$ExternalSyntheticLambda12
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 21;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    TermsWebViewPresenter.$r8$lambda$Yw_hgmhfPsc83WK6PPNRJEJcSK8(function1, obj);
                    int i4 = 92 / 0;
                } else {
                    TermsWebViewPresenter.$r8$lambda$Yw_hgmhfPsc83WK6PPNRJEJcSK8(function1, obj);
                }
                int i5 = ColorUtils + 17;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        }).doFinally(new Action() { // from class: br.com.xp.productoperations.terms.presentation.TermsWebViewPresenter$$ExternalSyntheticLambda13
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 15;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                TermsWebViewPresenter.$r8$lambda$EsgXQ5rZcfyFRYLICSKqSChewC0(this.IsEnabledMessage);
                int i5 = ColorUtilsCompanion + 81;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.terms.presentation.TermsWebViewPresenter$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 9;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                TermsWebViewPresenter termsWebViewPresenter = this.IsEnabledMessage;
                String str = (String) obj;
                if (i4 == 0) {
                    return TermsWebViewPresenter.$r8$lambda$mQbHn1KjlS78kpb4j6oBGkdGkrw(termsWebViewPresenter, str);
                }
                TermsWebViewPresenter.$r8$lambda$mQbHn1KjlS78kpb4j6oBGkdGkrw(termsWebViewPresenter, str);
                throw null;
            }
        };
        Consumer<? super String> consumer = new Consumer() { // from class: br.com.xp.productoperations.terms.presentation.TermsWebViewPresenter$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 79;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                TermsWebViewPresenter.$r8$lambda$5CtLEvOJOfJC8tQiazMgQGUlLbs(function12, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.terms.presentation.TermsWebViewPresenter$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 27;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    TermsWebViewPresenter.$r8$lambda$sEfm0qyOlkJn633yyomEHliQGKg(this.ColorUtils, (Throwable) obj);
                    throw null;
                }
                Unit unit$r8$lambda$sEfm0qyOlkJn633yyomEHliQGKg = TermsWebViewPresenter.$r8$lambda$sEfm0qyOlkJn633yyomEHliQGKg(this.ColorUtils, (Throwable) obj);
                int i4 = IsEnabledMessage + 11;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unit$r8$lambda$sEfm0qyOlkJn633yyomEHliQGKg;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.terms.presentation.TermsWebViewPresenter$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 123;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                TermsWebViewPresenter.$r8$lambda$usMzlDjmBgu9QNK4wp4d0ThFjv8(function13, obj);
                int i5 = IsEnabledMessage + 9;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        }));
        int i2 = ToggleMessageCompanion + 109;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(TermsWebViewPresenter termsWebViewPresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(termsWebViewPresenter, "");
        termsWebViewPresenter.ColorUtils.showLoading();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 77;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 22 / 0;
        }
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 81 / 0;
        }
    }

    private static final Unit ColorUtils(TermsWebViewPresenter termsWebViewPresenter, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(termsWebViewPresenter, "");
        TermsWebViewContract.IView iView = termsWebViewPresenter.ColorUtils;
        Intrinsics.checkNotNull(str);
        iView.FlutterError(str);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 121;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApi + 125;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(TermsWebViewPresenter termsWebViewPresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(termsWebViewPresenter, "");
        termsWebViewPresenter.ColorUtils.ColorUtilsCompanion();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 123;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void detachView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.dispose();
        int i4 = WakelockPlusApi + 17;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void attachView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 76 / 0;
        }
    }

    private static final void Messages_gKt(TermsWebViewPresenter termsWebViewPresenter) {
        ColorUtils(new Object[]{termsWebViewPresenter}, -1896264870, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), 1896264871, R.ColorUtilsCompanion(), R.ColorUtilsCompanion());
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        ColorUtils(new Object[]{function1, obj}, -1257771528, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), 1257771530, R.ColorUtilsCompanion(), R.ColorUtilsCompanion());
    }

    private static final void IsEnabledMessage(TermsWebViewPresenter termsWebViewPresenter) {
        ColorUtils(new Object[]{termsWebViewPresenter}, 76336783, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), -76336783, R.ColorUtilsCompanion(), R.ColorUtilsCompanion());
    }

    public static /* synthetic */ void $r8$lambda$usMzlDjmBgu9QNK4wp4d0ThFjv8(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = WakelockPlusApi + 77;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$sEfm0qyOlkJn633yyomEHliQGKg(TermsWebViewPresenter termsWebViewPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(termsWebViewPresenter);
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(termsWebViewPresenter);
        int i3 = WakelockPlusApi + 51;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit $r8$lambda$qkyYqh_LI5B4c2EaDOh_hYuUgLE(TermsWebViewPresenter termsWebViewPresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 87;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(termsWebViewPresenter);
        int i4 = WakelockPlusApi + 67;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit $r8$lambda$mQbHn1KjlS78kpb4j6oBGkdGkrw(TermsWebViewPresenter termsWebViewPresenter, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 77;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(termsWebViewPresenter, str);
        int i4 = ToggleMessageCompanion + 69;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 97 / 0;
        }
        return unitColorUtils;
    }

    /* JADX INFO: renamed from: $r8$lambda$isnUx1M827-E4AWw28vRs2Sv2sk, reason: not valid java name */
    public static /* synthetic */ void m346$r8$lambda$isnUx1M827E4AWw28vRs2Sv2sk(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        int i4 = ToggleMessageCompanion + 7;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$bBeKt3IvSHZt83kTIFGnOekY2y0(TermsWebViewPresenter termsWebViewPresenter, Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(termsWebViewPresenter, pair);
        int i4 = WakelockPlusApi + 31;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitFlutterError;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$aMzbT2m_TEv6Q7OFf38R-IclcNA, reason: not valid java name */
    public static /* synthetic */ void m345$r8$lambda$aMzbT2m_TEv6Q7OFf38RIclcNA(TermsWebViewPresenter termsWebViewPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(new Object[]{termsWebViewPresenter}, 76336783, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), -76336783, R.ColorUtilsCompanion(), R.ColorUtilsCompanion());
            return;
        }
        ColorUtils(new Object[]{termsWebViewPresenter}, 76336783, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), -76336783, R.ColorUtilsCompanion(), R.ColorUtilsCompanion());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$Yw_hgmhfPsc83WK6PPNRJEJcSK8(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 55;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        if (i3 == 0) {
            int i4 = 27 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$OxTqe2uuBFaEHciGxe4tokvM4NA(TermsWebViewPresenter termsWebViewPresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(termsWebViewPresenter);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(termsWebViewPresenter);
        int i3 = ToggleMessageCompanion + 41;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 1 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void $r8$lambda$LlBuRwzieJa8r4mPJQt8FjmvqDg(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(new Object[]{function1, obj}, -1257771528, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), 1257771530, R.ColorUtilsCompanion(), R.ColorUtilsCompanion());
        } else {
            ColorUtils(new Object[]{function1, obj}, -1257771528, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), 1257771530, R.ColorUtilsCompanion(), R.ColorUtilsCompanion());
            int i3 = 33 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$GT4jGOMsGDZPQo-EduBgdhmD650, reason: not valid java name */
    public static /* synthetic */ Unit m344$r8$lambda$GT4jGOMsGDZPQoEduBgdhmD650(TermsWebViewPresenter termsWebViewPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(termsWebViewPresenter);
        }
        FlutterError(termsWebViewPresenter);
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$EsgXQ5rZcfyFRYLICSKqSChewC0(TermsWebViewPresenter termsWebViewPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(new Object[]{termsWebViewPresenter}, -1896264870, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), 1896264871, R.ColorUtilsCompanion(), R.ColorUtilsCompanion());
        } else {
            ColorUtils(new Object[]{termsWebViewPresenter}, -1896264870, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), 1896264871, R.ColorUtilsCompanion(), R.ColorUtilsCompanion());
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$8TFq0hnTFeLnLhzPOgFDc1QPivs(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 79;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ToggleMessageCompanion + 9;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$5CtLEvOJOfJC8tQiazMgQGUlLbs(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        if (i3 != 0) {
            throw null;
        }
    }
}
