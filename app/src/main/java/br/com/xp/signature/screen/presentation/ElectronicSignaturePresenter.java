package br.com.xp.signature.screen.presentation;

import br.com.xp.components.keyboard.model.Key;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xp.signature.screen.domain.ElectronicSignatureContract;
import br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl_Factory;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0013\u001a\u00020\u00178\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018"}, d2 = {"Lbr/com/xp/signature/screen/presentation/ElectronicSignaturePresenter;", "Lbr/com/xp/signature/screen/domain/ElectronicSignatureContract$IPresenter;", "Lbr/com/xp/signature/screen/domain/ElectronicSignatureContract$IView;", "p0", "Lbr/com/xp/signature/screen/domain/ElectronicSignatureContract$IInteractor;", "p1", "Lio/reactivex/Scheduler;", "p2", "p3", "<init>", "(Lbr/com/xp/signature/screen/domain/ElectronicSignatureContract$IView;Lbr/com/xp/signature/screen/domain/ElectronicSignatureContract$IInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "attachView", "()V", "ColorUtilsCompanion", "detachView", "IsEnabledMessageCompanion", "Lbr/com/xp/signature/screen/domain/ElectronicSignatureContract$IView;", "IsEnabledMessage", "ColorUtils", "Lbr/com/xp/signature/screen/domain/ElectronicSignatureContract$IInteractor;", "Lio/reactivex/Scheduler;", "FlutterError", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ElectronicSignaturePresenter implements ElectronicSignatureContract.IPresenter {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ElectronicSignatureContract.IInteractor ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CompositeDisposable ColorUtils;
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ElectronicSignatureContract.IView IsEnabledMessage;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i3;
        int i8 = i7 | i;
        int i9 = (~i8) | (~(i7 | i5));
        int i10 = (~((~i5) | i7 | (~i))) | (~(i3 | i));
        int i11 = i3 + i + i2 + ((-540997959) * i6) + (162607451 * i4);
        int i12 = i11 * i11;
        int i13 = ((-612843245) * i3) + 1723858944 + (1667710703 * i) + (i9 * (-1007206674)) + (1007206674 * i8) + ((-1007206674) * i10) + ((-1620049920) * i2) + ((-672137216) * i6) + (483393536 * i4) + (377683968 * i12);
        int i14 = (i3 * 228155117) + 240245784 + (i * 228155665) + (i9 * 274) + (i8 * (-274)) + (i10 * 274) + (i2 * 228155391) + (i6 * (-329950905)) + (i4 * (-2026639707)) + (i12 * 159186944);
        int i15 = i13 + (i14 * i14 * (-1451425792));
        if (i15 == 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i15 == 2) {
            return ColorUtilsCompanion(objArr);
        }
        ElectronicSignaturePresenter electronicSignaturePresenter = (ElectronicSignaturePresenter) objArr[0];
        int i16 = 2 % 2;
        int i17 = WakelockPlusApi + 5;
        WakelockPlusApiCompanion = i17 % 128;
        int i18 = i17 % 2;
        Intrinsics.checkNotNullParameter(electronicSignaturePresenter, "");
        electronicSignaturePresenter.IsEnabledMessage.IsEnabledMessageCompanion();
        Unit unit = Unit.INSTANCE;
        int i19 = WakelockPlusApiCompanion + 111;
        WakelockPlusApi = i19 % 128;
        int i20 = i19 % 2;
        return unit;
    }

    @Inject
    public ElectronicSignaturePresenter(ElectronicSignatureContract.IView iView, ElectronicSignatureContract.IInteractor iInteractor, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.IsEnabledMessage = iView;
        this.ColorUtilsCompanion = iInteractor;
        this.IsEnabledMessageCompanion = scheduler;
        this.FlutterError = scheduler2;
        this.ColorUtils = new CompositeDisposable();
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void attachView() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.ColorUtils;
        Single<Pair<Integer, List<Key>>> singleSubscribeOn = this.ColorUtilsCompanion.ColorUtilsCompanion().observeOn(this.IsEnabledMessageCompanion).subscribeOn(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 35;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM449$r8$lambda$zc0KX2kDtZQfwpH9L09CmgHX4 = ElectronicSignaturePresenter.m449$r8$lambda$zc0KX2kDtZQfwpH9L09CmgHX4(this.IsEnabledMessageCompanion, (Disposable) obj);
                int i5 = ColorUtilsCompanion + 69;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 11 / 0;
                }
                return unitM449$r8$lambda$zc0KX2kDtZQfwpH9L09CmgHX4;
            }
        };
        Single<Pair<Integer, List<Key>>> singleDoFinally = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda12
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 79;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ElectronicSignaturePresenter.m447$r8$lambda$mYwcyVnO1bjJIksPsyIMNTm_F4(function1, obj);
                int i5 = FlutterError + 81;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }).doFinally(new Action() { // from class: br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda13
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 123;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ElectronicSignaturePresenter.$r8$lambda$iVFiHDTzWq21jBVLJzKy8DiYTVc(this.IsEnabledMessageCompanion);
                if (i4 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 61;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$y0ri0jK2CPGG09CpKv33WAL1hFg = ElectronicSignaturePresenter.$r8$lambda$y0ri0jK2CPGG09CpKv33WAL1hFg(this.IsEnabledMessageCompanion, (Pair) obj);
                int i5 = ColorUtilsCompanion + 57;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit$r8$lambda$y0ri0jK2CPGG09CpKv33WAL1hFg;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super Pair<Integer, List<Key>>> consumer = new Consumer() { // from class: br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 43;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ElectronicSignaturePresenter.m444$r8$lambda$TEdNaYOI04UDv1Gc1063fPvRT4(function12, obj);
                int i5 = IsEnabledMessage + 87;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 125;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM442$r8$lambda$FQ4bMcG6d1DLJIBHJk4_PXxFwM = ElectronicSignaturePresenter.m442$r8$lambda$FQ4bMcG6d1DLJIBHJk4_PXxFwM(this.IsEnabledMessage, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 37;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitM442$r8$lambda$FQ4bMcG6d1DLJIBHJk4_PXxFwM;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 113;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                ElectronicSignaturePresenter.$r8$lambda$gomff3OS5lLhZLMSgBBjVsBnaUI(function13, obj);
                int i5 = ColorUtils + 45;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCompanion + 121;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 84 / 0;
        }
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 47;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 75;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(ElectronicSignaturePresenter electronicSignaturePresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(electronicSignaturePresenter, "");
            electronicSignaturePresenter.IsEnabledMessage.ColorUtils();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(electronicSignaturePresenter, "");
        electronicSignaturePresenter.IsEnabledMessage.ColorUtils();
        int i3 = 60 / 0;
        return Unit.INSTANCE;
    }

    private static final void FlutterError(ElectronicSignaturePresenter electronicSignaturePresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 41;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(electronicSignaturePresenter, "");
            electronicSignaturePresenter.IsEnabledMessage.hideLoadingNow();
        } else {
            Intrinsics.checkNotNullParameter(electronicSignaturePresenter, "");
            electronicSignaturePresenter.IsEnabledMessage.hideLoadingNow();
            throw null;
        }
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 49;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanion + 51;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    private static final Unit FlutterError(ElectronicSignaturePresenter electronicSignaturePresenter, Pair pair) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(electronicSignaturePresenter, "");
        if (KotlinExtensionsKt.IsEnabledMessage(((Number) pair.getFirst()).intValue())) {
            electronicSignaturePresenter.IsEnabledMessage.IsEnabledMessageCompanion((List) pair.getSecond());
        } else {
            electronicSignaturePresenter.IsEnabledMessage.IsEnabledMessageCompanion();
            int i2 = WakelockPlusApiCompanion + 35;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 4 % 4;
            }
        }
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 59;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 24 / 0;
        }
        return unit;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 82 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = WakelockPlusApi + 79;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.ColorUtils;
        Single<Integer> singleSubscribeOn = this.ColorUtilsCompanion.IsEnabledMessage().observeOn(this.IsEnabledMessageCompanion).subscribeOn(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit$r8$lambda$G7Y2WepLasm82y6l6coMXyRqvmg;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 61;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    unit$r8$lambda$G7Y2WepLasm82y6l6coMXyRqvmg = ElectronicSignaturePresenter.$r8$lambda$G7Y2WepLasm82y6l6coMXyRqvmg(this.FlutterError, (Disposable) obj);
                    int i4 = 2 / 0;
                } else {
                    unit$r8$lambda$G7Y2WepLasm82y6l6coMXyRqvmg = ElectronicSignaturePresenter.$r8$lambda$G7Y2WepLasm82y6l6coMXyRqvmg(this.FlutterError, (Disposable) obj);
                }
                int i5 = IsEnabledMessageCompanion + 45;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 90 / 0;
                }
                return unit$r8$lambda$G7Y2WepLasm82y6l6coMXyRqvmg;
            }
        };
        Single<Integer> singleDoFinally = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 105;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ElectronicSignaturePresenter.m443$r8$lambda$I8zr0ty6EtsKRMZ9_42Xgsaok(function1, obj);
                int i5 = IsEnabledMessageCompanion + 97;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).doFinally(new Action() { // from class: br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 73;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ElectronicSignaturePresenter.m445$r8$lambda$UjEhwOfOnQr6e5lJ_8qXHIxgyA(this.IsEnabledMessage);
                int i5 = FlutterError + 11;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        final ElectronicSignaturePresenter$$ExternalSyntheticLambda7 electronicSignaturePresenter$$ExternalSyntheticLambda7 = new ElectronicSignaturePresenter$$ExternalSyntheticLambda7(this);
        Consumer<? super Integer> consumer = new Consumer() { // from class: br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda8
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 1;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                ElectronicSignaturePresenter.m448$r8$lambda$sUVEKjXNL0qkR92cgliV6BSPM(electronicSignaturePresenter$$ExternalSyntheticLambda7, obj);
                if (i4 == 0) {
                    throw null;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda9
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 35;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    ElectronicSignaturePresenter.m446$r8$lambda$XXMeUgAqSGewJa9JatSQW6rosA(this.IsEnabledMessageCompanion, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitM446$r8$lambda$XXMeUgAqSGewJa9JatSQW6rosA = ElectronicSignaturePresenter.m446$r8$lambda$XXMeUgAqSGewJa9JatSQW6rosA(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i4 = IsEnabledMessage + 5;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitM446$r8$lambda$XXMeUgAqSGewJa9JatSQW6rosA;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda10
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 89;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ElectronicSignaturePresenter.$r8$lambda$ZQHsXI7B6ebsbfx5CNYTlSt8H2E(function12, obj);
                int i5 = IsEnabledMessageCompanion + 5;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCompanion + 97;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = 79 / 0;
        return null;
    }

    private static final Unit ColorUtilsCompanion(ElectronicSignaturePresenter electronicSignaturePresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 79;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(electronicSignaturePresenter, "");
        electronicSignaturePresenter.IsEnabledMessage.showLoading();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 77;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ElectronicSignaturePresenter electronicSignaturePresenter = (ElectronicSignaturePresenter) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(electronicSignaturePresenter, "");
        electronicSignaturePresenter.IsEnabledMessage.hideLoadingNow();
        int i4 = WakelockPlusApiCompanion + 49;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 19;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessage(ElectronicSignaturePresenter electronicSignaturePresenter, Integer num) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(electronicSignaturePresenter, "");
        Intrinsics.checkNotNull(num);
        if (KotlinExtensionsKt.IsEnabledMessage(num.intValue())) {
            int i2 = WakelockPlusApiCompanion + 45;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 != 0) {
                electronicSignaturePresenter.IsEnabledMessage.ColorUtilsCompanion();
                int i3 = 41 / 0;
            } else {
                electronicSignaturePresenter.IsEnabledMessage.ColorUtilsCompanion();
            }
        } else {
            electronicSignaturePresenter.IsEnabledMessage.FlutterError();
            int i4 = WakelockPlusApi + 47;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 5 / 5;
            }
        }
        return Unit.INSTANCE;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 119;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(ElectronicSignaturePresenter electronicSignaturePresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(electronicSignaturePresenter, "");
            electronicSignaturePresenter.IsEnabledMessage.FlutterError();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(electronicSignaturePresenter, "");
        electronicSignaturePresenter.IsEnabledMessage.FlutterError();
        int i3 = 60 / 0;
        return Unit.INSTANCE;
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void detachView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.dispose();
        } else {
            this.ColorUtils.dispose();
            int i3 = 4 / 0;
        }
    }

    private static final void WakelockPlusApiCompanion(ElectronicSignaturePresenter electronicSignaturePresenter) {
        int iIsEnabledMessage = DocumentFileRepositoryImpl_Factory.IsEnabledMessage();
        ColorUtilsCompanion(-965774474, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 965774475, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), iIsEnabledMessage, new Object[]{electronicSignaturePresenter}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int iIsEnabledMessage = DocumentFileRepositoryImpl_Factory.IsEnabledMessage();
        ColorUtilsCompanion(-1295737701, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1295737703, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), iIsEnabledMessage, new Object[]{function1, obj}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
    }

    private static final Unit ColorUtils(ElectronicSignaturePresenter electronicSignaturePresenter) {
        Object[] objArr = {electronicSignaturePresenter};
        return (Unit) ColorUtilsCompanion(288933076, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -288933076, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), objArr, DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
    }

    /* JADX INFO: renamed from: $r8$lambda$zc0KX2kD-tZQf-wpH9L09CmgHX4 */
    public static /* synthetic */ Unit m449$r8$lambda$zc0KX2kDtZQfwpH9L09CmgHX4(ElectronicSignaturePresenter electronicSignaturePresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(electronicSignaturePresenter);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(electronicSignaturePresenter);
        int i3 = WakelockPlusApiCompanion + 81;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit $r8$lambda$y0ri0jK2CPGG09CpKv33WAL1hFg(ElectronicSignaturePresenter electronicSignaturePresenter, Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(electronicSignaturePresenter, pair);
        }
        FlutterError(electronicSignaturePresenter, pair);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$sUVEKjXNL0qk-R92cgl-iV6BSPM */
    public static /* synthetic */ void m448$r8$lambda$sUVEKjXNL0qkR92cgliV6BSPM(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 63;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanion + 21;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$mYwcyVnO1bjJIks-PsyIMNTm_F4 */
    public static /* synthetic */ void m447$r8$lambda$mYwcyVnO1bjJIksPsyIMNTm_F4(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 99;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = WakelockPlusApiCompanion + 25;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 33 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$iVFiHDTzWq21jBVLJzKy8DiYTVc(ElectronicSignaturePresenter electronicSignaturePresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 93;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(electronicSignaturePresenter);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$gomff3OS5lLhZLMSgBBjVsBnaUI(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        if (i3 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 29;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$ZQHsXI7B6ebsbfx5CNYTlSt8H2E(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 35;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 61 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$XXMeUgAqSGewJa9J-atSQW6rosA */
    public static /* synthetic */ Unit m446$r8$lambda$XXMeUgAqSGewJa9JatSQW6rosA(ElectronicSignaturePresenter electronicSignaturePresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(electronicSignaturePresenter);
        int i4 = WakelockPlusApi + 85;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 49 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$UjEhwOfOnQr6e5-lJ_8qXHIxgyA */
    public static /* synthetic */ void m445$r8$lambda$UjEhwOfOnQr6e5lJ_8qXHIxgyA(ElectronicSignaturePresenter electronicSignaturePresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 77;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessage = DocumentFileRepositoryImpl_Factory.IsEnabledMessage();
            ColorUtilsCompanion(-965774474, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 965774475, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), iIsEnabledMessage, new Object[]{electronicSignaturePresenter}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iIsEnabledMessage2 = DocumentFileRepositoryImpl_Factory.IsEnabledMessage();
        ColorUtilsCompanion(-965774474, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 965774475, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), iIsEnabledMessage2, new Object[]{electronicSignaturePresenter}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
        int i3 = WakelockPlusApi + 69;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$TEdNaYOI04UDv1Gc1063f-PvRT4 */
    public static /* synthetic */ void m444$r8$lambda$TEdNaYOI04UDv1Gc1063fPvRT4(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanion + 59;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 39 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$I8z-r0ty6EtsKRMZ-9_42Xgsaok */
    public static /* synthetic */ void m443$r8$lambda$I8zr0ty6EtsKRMZ9_42Xgsaok(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = DocumentFileRepositoryImpl_Factory.IsEnabledMessage();
        ColorUtilsCompanion(-1295737701, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1295737703, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), iIsEnabledMessage, new Object[]{function1, obj}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
        int i4 = WakelockPlusApiCompanion + 97;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 81 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$G7Y2WepLasm82y6l6coMXyRqvmg(ElectronicSignaturePresenter electronicSignaturePresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(electronicSignaturePresenter);
        int i4 = WakelockPlusApiCompanion + 5;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$FQ4bMcG6d1DLJIBH-Jk4_PXxFwM */
    public static /* synthetic */ Unit m442$r8$lambda$FQ4bMcG6d1DLJIBHJk4_PXxFwM(ElectronicSignaturePresenter electronicSignaturePresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = DocumentFileRepositoryImpl_Factory.IsEnabledMessage();
        Unit unit = (Unit) ColorUtilsCompanion(288933076, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -288933076, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), iIsEnabledMessage, new Object[]{electronicSignaturePresenter}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
        int i4 = WakelockPlusApiCompanion + 105;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit $r8$lambda$ArsSODW2kSYBI2uks8BMfx3tuVc(ElectronicSignaturePresenter electronicSignaturePresenter, Integer num) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(electronicSignaturePresenter, num);
        if (i3 == 0) {
            int i4 = 55 / 0;
        }
        int i5 = WakelockPlusApi + 85;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 0 / 0;
        }
        return unitIsEnabledMessage;
    }
}
