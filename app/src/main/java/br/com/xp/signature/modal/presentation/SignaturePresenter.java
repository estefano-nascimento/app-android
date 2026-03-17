package br.com.xp.signature.modal.presentation;

import br.com.xp.components.keyboard.model.Key;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xp.signature.modal.domain.SignatureContract;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.signers.Ed25519ctxSigner;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00178\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018"}, d2 = {"Lbr/com/xp/signature/modal/presentation/SignaturePresenter;", "Lbr/com/xp/signature/modal/domain/SignatureContract$IPresenter;", "Lbr/com/xp/signature/modal/domain/SignatureContract$IView;", "p0", "Lbr/com/xp/signature/modal/domain/SignatureContract$IInteractor;", "p1", "Lio/reactivex/Scheduler;", "p2", "p3", "<init>", "(Lbr/com/xp/signature/modal/domain/SignatureContract$IView;Lbr/com/xp/signature/modal/domain/SignatureContract$IInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "attachView", "()V", "detachView", "IsEnabledMessage", "Lbr/com/xp/signature/modal/domain/SignatureContract$IView;", "FlutterError", "IsEnabledMessageCompanion", "Lbr/com/xp/signature/modal/domain/SignatureContract$IInteractor;", "Lio/reactivex/Scheduler;", "ColorUtilsCompanion", "ColorUtils", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SignaturePresenter implements SignatureContract.IPresenter {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CompositeDisposable ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SignatureContract.IView FlutterError;
    private final SignatureContract.IInteractor IsEnabledMessageCompanion;

    public static /* synthetic */ Object FlutterError(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~(i7 | i5);
        int i9 = ~i5;
        int i10 = ~((~i4) | i9);
        int i11 = ~(i9 | i6);
        int i12 = i10 | i11;
        int i13 = (~(i4 | i7)) | i11 | i8;
        int i14 = i5 + i6 + i + ((-168536539) * i3) + (1787681333 * i2);
        int i15 = i14 * i14;
        int i16 = ((-1349843359) * i5) + 1460535296 + ((-923239215) * i6) + ((-1716058528) * i8) + (i12 * (-1289454384)) + ((-1289454384) * i13) + (366215168 * i) + (1604583424 * i3) + (216268800 * i2) + (1778253824 * i15);
        int i17 = (i5 * (-925914073)) + 175428941 + (i6 * (-925912777)) + (i8 * (-864)) + (i12 * 432) + (i13 * 432) + (i * (-925913209)) + (i3 * 1252505731) + (i2 * 30625011) + (i15 * (-2030960640));
        return i16 + ((i17 * i17) * 899809280) != 1 ? FlutterError(objArr) : ColorUtils(objArr);
    }

    @Inject
    public SignaturePresenter(SignatureContract.IView iView, SignatureContract.IInteractor iInteractor, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.FlutterError = iView;
        this.IsEnabledMessageCompanion = iInteractor;
        this.IsEnabledMessage = scheduler;
        this.ColorUtils = scheduler2;
        this.ColorUtilsCompanion = new CompositeDisposable();
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void attachView() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = this.ColorUtilsCompanion;
        Single<Pair<Integer, List<Key>>> singleSubscribeOn = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion().observeOn(this.IsEnabledMessage).subscribeOn(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xp.signature.modal.presentation.SignaturePresenter$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 77;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    SignaturePresenter.m436$r8$lambda$SeHyWuD0E1Mj3fKas9NXLHckXw(this.IsEnabledMessage, (Disposable) obj);
                    throw null;
                }
                Unit unitM436$r8$lambda$SeHyWuD0E1Mj3fKas9NXLHckXw = SignaturePresenter.m436$r8$lambda$SeHyWuD0E1Mj3fKas9NXLHckXw(this.IsEnabledMessage, (Disposable) obj);
                int i4 = ColorUtils + 43;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitM436$r8$lambda$SeHyWuD0E1Mj3fKas9NXLHckXw;
            }
        };
        Single<Pair<Integer, List<Key>>> singleDoOnSubscribe = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.signature.modal.presentation.SignaturePresenter$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 3;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SignaturePresenter.$r8$lambda$Mi2JaL9Hni_ucesVRks92xD3lr8(function1, obj);
                int i5 = FlutterError + 119;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.signature.modal.presentation.SignaturePresenter$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 3;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    SignaturePresenter.$r8$lambda$nck0nq9Yf3MCKN58ime_KefE1ik(this.IsEnabledMessageCompanion, (Pair) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unit$r8$lambda$nck0nq9Yf3MCKN58ime_KefE1ik = SignaturePresenter.$r8$lambda$nck0nq9Yf3MCKN58ime_KefE1ik(this.IsEnabledMessageCompanion, (Pair) obj);
                int i4 = FlutterError + 15;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return unit$r8$lambda$nck0nq9Yf3MCKN58ime_KefE1ik;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super Pair<Integer, List<Key>>> consumer = new Consumer() { // from class: br.com.xp.signature.modal.presentation.SignaturePresenter$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 61;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SignaturePresenter.$r8$lambda$1St1XwYAB6bZJcreeBd4khNP3Uc(function12, obj);
                int i5 = ColorUtilsCompanion + 27;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xp.signature.modal.presentation.SignaturePresenter$$ExternalSyntheticLambda8
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 57;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$7hgFVRYGWJbS6Yi_CmnohCicDv4 = SignaturePresenter.$r8$lambda$7hgFVRYGWJbS6Yi_CmnohCicDv4(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = IsEnabledMessage + 119;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$7hgFVRYGWJbS6Yi_CmnohCicDv4;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xp.signature.modal.presentation.SignaturePresenter$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 91;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SignaturePresenter.$r8$lambda$BCtMTeHJnd5qux7PGCLFxzxX4bM(function13, obj);
                int i5 = IsEnabledMessage + 47;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = WakelockPlusApi + 5;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtils(SignaturePresenter signaturePresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(signaturePresenter, "");
        signaturePresenter.FlutterError.ColorUtils();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 47;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 111;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 123;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 39 / 0;
        }
    }

    private static final Unit IsEnabledMessageCompanion(SignaturePresenter signaturePresenter, Pair pair) {
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 93;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(signaturePresenter, "");
        if (!KotlinExtensionsKt.IsEnabledMessage(((Number) pair.getFirst()).intValue())) {
            signaturePresenter.FlutterError.IsEnabledMessageCompanion();
            i = WakelockPlusApi + 43;
        } else {
            signaturePresenter.FlutterError.IsEnabledMessageCompanion((List) pair.getSecond());
            i = WakelockPlusApi + 35;
        }
        WakelockPlusApiCompanion = i % 128;
        int i5 = i % 2;
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SignaturePresenter signaturePresenter = (SignaturePresenter) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(signaturePresenter, "");
        signaturePresenter.FlutterError.IsEnabledMessageCompanion();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 117;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 119;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtils(SignaturePresenter signaturePresenter, Integer num) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(signaturePresenter, "");
        Intrinsics.checkNotNull(num);
        if (!KotlinExtensionsKt.IsEnabledMessage(num.intValue())) {
            signaturePresenter.FlutterError.ColorUtilsCompanion();
            int i4 = WakelockPlusApiCompanion + 45;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } else {
            signaturePresenter.FlutterError.FlutterError();
        }
        return Unit.INSTANCE;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 37;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanion + 25;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(SignaturePresenter signaturePresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(signaturePresenter, "");
            signaturePresenter.FlutterError.ColorUtilsCompanion();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(signaturePresenter, "");
        signaturePresenter.FlutterError.ColorUtilsCompanion();
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SignaturePresenter signaturePresenter = (SignaturePresenter) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        signaturePresenter.ColorUtilsCompanion.dispose();
        int i4 = WakelockPlusApi + 101;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void detachView() {
        int iIsEnabledMessage = Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage();
        FlutterError(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), new Object[]{this}, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), iIsEnabledMessage, 939263296, -939263296);
    }

    private static final Unit IsEnabledMessage(SignaturePresenter signaturePresenter) {
        return (Unit) FlutterError(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), new Object[]{signaturePresenter}, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 1762791387, -1762791386);
    }

    /* JADX INFO: renamed from: $r8$lambda$o2hmohux9rwbNmCpp-tpc63Rssw, reason: not valid java name */
    public static /* synthetic */ void m437$r8$lambda$o2hmohux9rwbNmCpptpc63Rssw(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 33;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApi + 79;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$nck0nq9Yf3MCKN58ime_KefE1ik(SignaturePresenter signaturePresenter, Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(signaturePresenter, pair);
        int i4 = WakelockPlusApiCompanion + 13;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$SeHy-WuD0E1Mj3fKas9NXLHckXw, reason: not valid java name */
    public static /* synthetic */ Unit m436$r8$lambda$SeHyWuD0E1Mj3fKas9NXLHckXw(SignaturePresenter signaturePresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 79;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(signaturePresenter);
            throw null;
        }
        Unit unitColorUtils = ColorUtils(signaturePresenter);
        int i3 = WakelockPlusApi + 31;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtils;
    }

    /* JADX INFO: renamed from: $r8$lambda$OzDFQvM-0NKZXUVM6HN77OGTcjo, reason: not valid java name */
    public static /* synthetic */ Unit m435$r8$lambda$OzDFQvM0NKZXUVM6HN77OGTcjo(SignaturePresenter signaturePresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 63;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(signaturePresenter);
        if (i3 == 0) {
            int i4 = 8 / 0;
        }
        return unitColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$NoHS6Osn2OASyrBXP8Jqvj-MDAM, reason: not valid java name */
    public static /* synthetic */ void m434$r8$lambda$NoHS6Osn2OASyrBXP8JqvjMDAM(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        if (i3 == 0) {
            int i4 = 43 / 0;
        }
        int i5 = WakelockPlusApi + 59;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$Mi2JaL9Hni_ucesVRks92xD3lr8(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        if (i3 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$EQUhgJPGMpVk7dgoS9JJPrIIs-4, reason: not valid java name */
    public static /* synthetic */ Unit m433$r8$lambda$EQUhgJPGMpVk7dgoS9JJPrIIs4(SignaturePresenter signaturePresenter, Integer num) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(signaturePresenter, num);
        if (i3 != 0) {
            int i4 = 5 / 0;
        }
        int i5 = WakelockPlusApi + 91;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$BCtMTeHJnd5qux7PGCLFxzxX4bM(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 93;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 121;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 2 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$7hgFVRYGWJbS6Yi_CmnohCicDv4(SignaturePresenter signaturePresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) FlutterError(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), new Object[]{signaturePresenter}, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 1762791387, -1762791386);
        }
        int i3 = 51 / 0;
        return (Unit) FlutterError(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), new Object[]{signaturePresenter}, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 1762791387, -1762791386);
    }

    public static /* synthetic */ void $r8$lambda$1St1XwYAB6bZJcreeBd4khNP3Uc(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 != 0) {
            throw null;
        }
    }
}
