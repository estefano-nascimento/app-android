package br.com.xp.signature.forget.presentation;

import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xp.signature.forget.domain.ForgotSignatureContract;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0014\u0010\u000e\u001a\u00020\u00178\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018"}, d2 = {"Lbr/com/xp/signature/forget/presentation/ForgotSignaturePresenter;", "Lbr/com/xp/signature/forget/domain/ForgotSignatureContract$IPresenter;", "Lbr/com/xp/signature/forget/domain/ForgotSignatureContract$IView;", "p0", "Lbr/com/xp/signature/forget/domain/ForgotSignatureContract$IInteractor;", "p1", "Lio/reactivex/Scheduler;", "p2", "p3", "<init>", "(Lbr/com/xp/signature/forget/domain/ForgotSignatureContract$IView;Lbr/com/xp/signature/forget/domain/ForgotSignatureContract$IInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "attachView", "()V", "ColorUtils", "detachView", "FlutterError", "Lbr/com/xp/signature/forget/domain/ForgotSignatureContract$IView;", "IsEnabledMessage", "ColorUtilsCompanion", "Lbr/com/xp/signature/forget/domain/ForgotSignatureContract$IInteractor;", "Lio/reactivex/Scheduler;", "IsEnabledMessageCompanion", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ForgotSignaturePresenter implements ForgotSignatureContract.IPresenter {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;
    private final ForgotSignatureContract.IInteractor ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ForgotSignatureContract.IView IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CompositeDisposable ColorUtils;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i3;
        int i9 = (~((~i2) | i8)) | i7;
        int i10 = i6 | i8;
        int i11 = (~(i2 | i7 | i8)) | (~(i3 | i6));
        int i12 = i3 + i6 + i5 + (2049387148 * i) + ((-609071723) * i4);
        int i13 = i12 * i12;
        int i14 = ((1483459036 * i3) - 1284505600) + (2005429323 * i6) + (i9 * 1605645861) + (1083675574 * i10) + (1605645861 * i11) + ((-1205862400) * i5) + ((-243269632) * i) + ((-895483904) * i4) + ((-1334837248) * i13);
        int i15 = ((i3 * 335895516) - 1139737737) + (i6 * 335898315) + (i9 * 933) + (i10 * (-1866)) + (i11 * 933) + (i5 * 335896449) + (i * (-616405876)) + (i4 * 126640917) + (i13 * 2020605952);
        return i14 + ((i15 * i15) * (-544210944)) != 1 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Inject
    public ForgotSignaturePresenter(ForgotSignatureContract.IView iView, ForgotSignatureContract.IInteractor iInteractor, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.IsEnabledMessage = iView;
        this.ColorUtilsCompanion = iInteractor;
        this.FlutterError = scheduler;
        this.IsEnabledMessageCompanion = scheduler2;
        this.ColorUtils = new CompositeDisposable();
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        final ForgotSignaturePresenter forgotSignaturePresenter = (ForgotSignaturePresenter) objArr[0];
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = forgotSignaturePresenter.ColorUtils;
        Single<Integer> singleSubscribeOn = forgotSignaturePresenter.ColorUtilsCompanion.FlutterError().observeOn(forgotSignaturePresenter.FlutterError).subscribeOn(forgotSignaturePresenter.IsEnabledMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xp.signature.forget.presentation.ForgotSignaturePresenter$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 101;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM431$r8$lambda$kGEbbaIvdefQr2a6u3DfOOC8 = ForgotSignaturePresenter.m431$r8$lambda$kGEbbaIvdefQr2a6u3DfOOC8(this.IsEnabledMessage, (Disposable) obj);
                int i5 = FlutterError + 123;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitM431$r8$lambda$kGEbbaIvdefQr2a6u3DfOOC8;
                }
                throw null;
            }
        };
        Single<Integer> singleDoFinally = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.signature.forget.presentation.ForgotSignaturePresenter$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 105;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                ForgotSignaturePresenter.$r8$lambda$QUGiU7HXz1AEpCxlyuVQ5LKxTa0(function1, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).doFinally(new Action() { // from class: br.com.xp.signature.forget.presentation.ForgotSignaturePresenter$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 123;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ForgotSignaturePresenter.$r8$lambda$raba7xy6ijlLck53cHzL4Q8T4J0(this.IsEnabledMessage);
                int i5 = ColorUtils + 85;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 77 / 0;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.signature.forget.presentation.ForgotSignaturePresenter$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 7;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    ForgotSignaturePresenter.$r8$lambda$N3GzcgRRF5wTv1BPVHf8cFgmzos(this.FlutterError, (Integer) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit$r8$lambda$N3GzcgRRF5wTv1BPVHf8cFgmzos = ForgotSignaturePresenter.$r8$lambda$N3GzcgRRF5wTv1BPVHf8cFgmzos(this.FlutterError, (Integer) obj);
                int i4 = IsEnabledMessage + 109;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unit$r8$lambda$N3GzcgRRF5wTv1BPVHf8cFgmzos;
            }
        };
        Consumer<? super Integer> consumer = new Consumer() { // from class: br.com.xp.signature.forget.presentation.ForgotSignaturePresenter$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 15;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    ForgotSignaturePresenter.m430$r8$lambda$POLyV4tCzKtAVfEgSC_VUxb18(function12, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                ForgotSignaturePresenter.m430$r8$lambda$POLyV4tCzKtAVfEgSC_VUxb18(function12, obj);
                int i4 = ColorUtilsCompanion + 75;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 62 / 0;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xp.signature.forget.presentation.ForgotSignaturePresenter$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 97;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ForgotSignaturePresenter forgotSignaturePresenter2 = this.IsEnabledMessage;
                Throwable th = (Throwable) obj;
                if (i4 != 0) {
                    return ForgotSignaturePresenter.$r8$lambda$lam7UQvzADl_Wd7U4YRi4EfbAXQ(forgotSignaturePresenter2, th);
                }
                ForgotSignaturePresenter.$r8$lambda$lam7UQvzADl_Wd7U4YRi4EfbAXQ(forgotSignaturePresenter2, th);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xp.signature.forget.presentation.ForgotSignaturePresenter$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 27;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ForgotSignaturePresenter.$r8$lambda$2Vlctkw7UKy8GsjZyYawJRCnVaU(function13, obj);
                int i5 = ColorUtils + 99;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = Messages_gKt + 41;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 83 / 0;
        }
        return null;
    }

    private static final Unit ColorUtilsCompanion(ForgotSignaturePresenter forgotSignaturePresenter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(forgotSignaturePresenter, "");
            forgotSignaturePresenter.IsEnabledMessage.showLoading();
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(forgotSignaturePresenter, "");
        forgotSignaturePresenter.IsEnabledMessage.showLoading();
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessage + 23;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = Messages_gKt + 95;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 33 / 0;
        }
    }

    private static final void FlutterError(ForgotSignaturePresenter forgotSignaturePresenter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(forgotSignaturePresenter, "");
            forgotSignaturePresenter.IsEnabledMessage.hideLoading();
        } else {
            Intrinsics.checkNotNullParameter(forgotSignaturePresenter, "");
            forgotSignaturePresenter.IsEnabledMessage.hideLoading();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = Messages_gKt + 89;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 0 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(ForgotSignaturePresenter forgotSignaturePresenter, Integer num) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(forgotSignaturePresenter, "");
            Intrinsics.checkNotNull(num);
            KotlinExtensionsKt.IsEnabledMessage(num.intValue());
            throw null;
        }
        Intrinsics.checkNotNullParameter(forgotSignaturePresenter, "");
        Intrinsics.checkNotNull(num);
        if (KotlinExtensionsKt.IsEnabledMessage(num.intValue())) {
            int i3 = ToggleMessage + 1;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0) {
                forgotSignaturePresenter.IsEnabledMessage.ColorUtils();
                int i4 = 74 / 0;
            } else {
                forgotSignaturePresenter.IsEnabledMessage.ColorUtils();
            }
        } else {
            forgotSignaturePresenter.IsEnabledMessage.FlutterError();
            int i5 = Messages_gKt + 25;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final Unit IsEnabledMessageCompanion(ForgotSignaturePresenter forgotSignaturePresenter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(forgotSignaturePresenter, "");
        forgotSignaturePresenter.IsEnabledMessage.FlutterError();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 57;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 57 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ForgotSignaturePresenter forgotSignaturePresenter = (ForgotSignaturePresenter) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        forgotSignaturePresenter.ColorUtils.dispose();
        int i4 = ToggleMessage + 109;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 78 / 0;
        }
        return null;
    }

    public final void ColorUtils() {
        IsEnabledMessageCompanion(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 854221141, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -854221140);
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void detachView() {
        IsEnabledMessageCompanion(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 417048085, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -417048085);
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void attachView() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    public static /* synthetic */ void $r8$lambda$raba7xy6ijlLck53cHzL4Q8T4J0(ForgotSignaturePresenter forgotSignaturePresenter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(forgotSignaturePresenter);
        int i4 = Messages_gKt + 115;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$lam7UQvzADl_Wd7U4YRi4EfbAXQ(ForgotSignaturePresenter forgotSignaturePresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(forgotSignaturePresenter);
        }
        IsEnabledMessageCompanion(forgotSignaturePresenter);
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$kGEbbaIvdefQr-2a6u-3DfOOC-8, reason: not valid java name */
    public static /* synthetic */ Unit m431$r8$lambda$kGEbbaIvdefQr2a6u3DfOOC8(ForgotSignaturePresenter forgotSignaturePresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 97;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(forgotSignaturePresenter);
        int i4 = Messages_gKt + 119;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void $r8$lambda$QUGiU7HXz1AEpCxlyuVQ5LKxTa0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$PO-LyV4tCzKtAVfEgS-C_VUxb18, reason: not valid java name */
    public static /* synthetic */ void m430$r8$lambda$POLyV4tCzKtAVfEgSC_VUxb18(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = ToggleMessage + 89;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$N3GzcgRRF5wTv1BPVHf8cFgmzos(ForgotSignaturePresenter forgotSignaturePresenter, Integer num) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 47;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(forgotSignaturePresenter, num);
        }
        ColorUtilsCompanion(forgotSignaturePresenter, num);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$2Vlctkw7UKy8GsjZyYawJRCnVaU(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = ToggleMessage + 5;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }
}
