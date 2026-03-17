package br.com.xpinc.finance.activation.termsandcondition.data.repository;

import br.com.xpinc.finance.activation.service.IActivationRequestHandler;
import br.com.xpinc.finance.activation.service.model.BankAccountStatusResponse;
import br.com.xpinc.finance.activation.service.model.BankActivationTermResponse;
import br.com.xpinc.finance.activation.service.model.cards.TermAndConditionContentResponse;
import br.com.xpinc.finance.activation.termsandcondition.data.model.TermsAndConditionsResponse;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.mobile.commons.firestore.IFirestore;
import com.google.firebase.firestore.DocumentSnapshot;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\b2\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\bH\u0016¢\u0006\u0004\b\u0017\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0018R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/DigitalAccountTermsAndConditionsRepository;", "Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/IDigitalAccountTermsAndConditionsRepository;", "Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "p0", "Lbr/com/xpinc/finance/activation/service/IActivationRequestHandler;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/firestore/IFirestore;Lbr/com/xpinc/finance/activation/service/IActivationRequestHandler;)V", "Lio/reactivex/Single;", "Lkotlin/Pair;", "Lbr/com/xpinc/finance/activation/termsandcondition/data/model/TermsAndConditionsResponse;", "", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Completable;", "Lbr/com/xpinc/finance/activation/service/model/cards/TermAndConditionContentResponse;", "FlutterError", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/activation/service/model/BankActivationTermResponse;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "Lbr/com/xpinc/finance/activation/service/IActivationRequestHandler;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountTermsAndConditionsRepository implements IDigitalAccountTermsAndConditionsRepository {
    private static final Companion Companion = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    private final IActivationRequestHandler ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IFirestore IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i3;
        int i9 = ~(i7 | i8);
        int i10 = (~(i7 | i6)) | i9 | (~(i8 | i6));
        int i11 = ~i6;
        int i12 = (~(i8 | i11)) | i9;
        int i13 = (~(i11 | i7)) | i3;
        int i14 = i + i3 + i2 + ((-700610695) * i5) + ((-1151578525) * i4);
        int i15 = i14 * i14;
        int i16 = (1165304685 * i) + 1030029312 + ((-1366800679) * i3) + (i10 * (-1762861932)) + (i12 * (-1762861932)) + ((-1762861932) * i13) + ((-597557248) * i2) + ((-665714688) * i5) + (367394816 * i4) + (374145024 * i15);
        int i17 = ((i * 323709325) - 650539883) + (i3 * 323709049) + (i10 * 276) + (i12 * 276) + (i13 * 276) + (i2 * 323709601) + (i5 * (-499299047)) + (i4 * 1568885315) + (i15 * (-395509760));
        return i16 + ((i17 * i17) * (-772603904)) != 1 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    @Inject
    public DigitalAccountTermsAndConditionsRepository(IFirestore iFirestore, IActivationRequestHandler iActivationRequestHandler) {
        Intrinsics.checkNotNullParameter(iFirestore, "");
        Intrinsics.checkNotNullParameter(iActivationRequestHandler, "");
        this.IsEnabledMessageCompanion = iFirestore;
        this.ColorUtils = iActivationRequestHandler;
    }

    private static final TermsAndConditionsResponse ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        TermsAndConditionsResponse termsAndConditionsResponse = (TermsAndConditionsResponse) function1.invoke(obj);
        int i4 = IsEnabledMessage + 123;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return termsAndConditionsResponse;
    }

    private static final TermsAndConditionsResponse IsEnabledMessageCompanion(DocumentSnapshot documentSnapshot) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(documentSnapshot, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(documentSnapshot, "");
        TermsAndConditionsResponse termsAndConditionsResponse = (TermsAndConditionsResponse) documentSnapshot.toObject(TermsAndConditionsResponse.class);
        int i3 = FlutterError + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return termsAndConditionsResponse;
    }

    private static final Pair FlutterError(Function2 function2, Object obj, Object obj2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function2, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Intrinsics.checkNotNullParameter(obj2, "");
            return (Pair) function2.invoke(obj, obj2);
        }
        Intrinsics.checkNotNullParameter(function2, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(obj2, "");
        Pair pair = (Pair) function2.invoke(obj, obj2);
        int i3 = 14 / 0;
        return pair;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.data.repository.IDigitalAccountTermsAndConditionsRepository
    public final Single<Pair<TermsAndConditionsResponse, Boolean>> ColorUtilsCompanion() {
        int i = 2 % 2;
        Single<DocumentSnapshot> singleColorUtils = this.IsEnabledMessageCompanion.ColorUtils("/xpFinance/onboardingTerms");
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.data.repository.DigitalAccountTermsAndConditionsRepository$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 37;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                TermsAndConditionsResponse termsAndConditionsResponseFlutterError = DigitalAccountTermsAndConditionsRepository.FlutterError((DocumentSnapshot) obj);
                int i5 = IsEnabledMessageCompanion + 87;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return termsAndConditionsResponseFlutterError;
            }
        };
        SingleSource map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.finance.activation.termsandcondition.data.repository.DigitalAccountTermsAndConditionsRepository$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 43;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                TermsAndConditionsResponse termsAndConditionsResponseColorUtils = DigitalAccountTermsAndConditionsRepository.ColorUtils(function1, obj);
                int i5 = FlutterError + 17;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 77 / 0;
                }
                return termsAndConditionsResponseColorUtils;
            }
        });
        Single<XPDigitalAccountBody<BankAccountStatusResponse>> singleFlutterError = this.ColorUtils.FlutterError();
        final Function2 function2 = new Function2() { // from class: br.com.xpinc.finance.activation.termsandcondition.data.repository.DigitalAccountTermsAndConditionsRepository$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 71;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                int iColorUtilsCompanion = CancellableContinuationKt.ColorUtilsCompanion();
                Pair pair = (Pair) DigitalAccountTermsAndConditionsRepository.ColorUtils(-979651047, CancellableContinuationKt.ColorUtilsCompanion(), 979651048, CancellableContinuationKt.ColorUtilsCompanion(), new Object[]{(TermsAndConditionsResponse) obj, (XPDigitalAccountBody) obj2}, CancellableContinuationKt.ColorUtilsCompanion(), iColorUtilsCompanion);
                int i5 = IsEnabledMessageCompanion + 17;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return pair;
                }
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        };
        Single<Pair<TermsAndConditionsResponse, Boolean>> singleZip = Single.zip(map, singleFlutterError, new BiFunction() { // from class: br.com.xpinc.finance.activation.termsandcondition.data.repository.DigitalAccountTermsAndConditionsRepository$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 117;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    DigitalAccountTermsAndConditionsRepository.ColorUtils(function2, obj, obj2);
                    throw null;
                }
                Pair pairColorUtils = DigitalAccountTermsAndConditionsRepository.ColorUtils(function2, obj, obj2);
                int i4 = IsEnabledMessageCompanion + 31;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return pairColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleZip, "");
        int i2 = FlutterError + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return singleZip;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TermsAndConditionsResponse termsAndConditionsResponse = (TermsAndConditionsResponse) objArr[0];
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(termsAndConditionsResponse, "");
            Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
            TuplesKt.to(termsAndConditionsResponse, Boolean.valueOf(((BankAccountStatusResponse) xPDigitalAccountBody.getResult()).getHasBankAccount()));
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(termsAndConditionsResponse, "");
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        Pair pair = TuplesKt.to(termsAndConditionsResponse, Boolean.valueOf(((BankAccountStatusResponse) xPDigitalAccountBody.getResult()).getHasBankAccount()));
        int i3 = IsEnabledMessage + 123;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return pair;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.data.repository.IDigitalAccountTermsAndConditionsRepository
    public final Completable IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion(p0);
        int i4 = FlutterError + 47;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 42 / 0;
        }
        return completableIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.data.repository.IDigitalAccountTermsAndConditionsRepository
    public final Single<TermAndConditionContentResponse> FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.ColorUtils(p0);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Single<TermAndConditionContentResponse> singleColorUtils = this.ColorUtils.ColorUtils(p0);
        int i3 = IsEnabledMessage + 95;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return singleColorUtils;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.data.repository.IDigitalAccountTermsAndConditionsRepository
    public final Single<XPDigitalAccountBody<BankActivationTermResponse>> ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Single<XPDigitalAccountBody<BankActivationTermResponse>> singleColorUtils = this.ColorUtils.ColorUtils();
        int i4 = FlutterError + 111;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return singleColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/data/repository/DigitalAccountTermsAndConditionsRepository$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        TermsAndConditionsResponse termsAndConditionsResponse = (TermsAndConditionsResponse) objArr[0];
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return (Pair) ColorUtils(937493709, CancellableContinuationKt.ColorUtilsCompanion(), -937493709, CancellableContinuationKt.ColorUtilsCompanion(), new Object[]{termsAndConditionsResponse, xPDigitalAccountBody}, CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion());
        }
        throw null;
    }

    private static final Pair IsEnabledMessage(TermsAndConditionsResponse termsAndConditionsResponse, XPDigitalAccountBody xPDigitalAccountBody) {
        return (Pair) ColorUtils(937493709, CancellableContinuationKt.ColorUtilsCompanion(), -937493709, CancellableContinuationKt.ColorUtilsCompanion(), new Object[]{termsAndConditionsResponse, xPDigitalAccountBody}, CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion());
    }

    static {
        int i = IsEnabledMessageCompanion + 11;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Pair FlutterError(TermsAndConditionsResponse termsAndConditionsResponse, XPDigitalAccountBody xPDigitalAccountBody) {
        return (Pair) ColorUtils(-979651047, CancellableContinuationKt.ColorUtilsCompanion(), 979651048, CancellableContinuationKt.ColorUtilsCompanion(), new Object[]{termsAndConditionsResponse, xPDigitalAccountBody}, CancellableContinuationKt.ColorUtilsCompanion(), CancellableContinuationKt.ColorUtilsCompanion());
    }

    public static /* synthetic */ Pair ColorUtils(Function2 function2, Object obj, Object obj2) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Pair pairFlutterError = FlutterError(function2, obj, obj2);
        int i4 = IsEnabledMessage + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return pairFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ TermsAndConditionsResponse ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TermsAndConditionsResponse termsAndConditionsResponseColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = IsEnabledMessage + 77;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 25 / 0;
        }
        return termsAndConditionsResponseColorUtilsCompanion;
    }

    public static /* synthetic */ TermsAndConditionsResponse FlutterError(DocumentSnapshot documentSnapshot) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TermsAndConditionsResponse termsAndConditionsResponseIsEnabledMessageCompanion = IsEnabledMessageCompanion(documentSnapshot);
        int i4 = FlutterError + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return termsAndConditionsResponseIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
