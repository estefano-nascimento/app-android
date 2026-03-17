package br.com.xpinc.financeui.bankcontacts.detail.domain;

import br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact;
import br.com.xpinc.financeui.bankcontacts.detail.data.IBankContactDetailRepository;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.ContactWasNotDeletedException;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.DeleteActionResult;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.koin.androidx.viewmodel.R;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/domain/DeleteContactUseCaseImpl;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IDeleteContactUseCase;", "Lbr/com/xpinc/financeui/bankcontacts/detail/data/IBankContactDetailRepository;", "p0", "<init>", "(Lbr/com/xpinc/financeui/bankcontacts/detail/data/IBankContactDetailRepository;)V", "", "Lio/reactivex/Completable;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Completable;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "p1", "Lio/reactivex/Single;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/DeleteActionResult;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;Ljava/lang/String;)Lio/reactivex/Single;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/financeui/bankcontacts/detail/data/IBankContactDetailRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DeleteContactUseCaseImpl implements IDeleteContactUseCase {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IBankContactDetailRepository ColorUtilsCompanion;

    public static /* synthetic */ Object FlutterError(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~((~i) | i7 | i3);
        int i9 = (~i3) | i7;
        int i10 = i8 | (~(i9 | i)) | (~(i4 | i | i3));
        int i11 = ~i9;
        int i12 = (~(i3 | i4)) | i | i11;
        int i13 = (~(i7 | i)) | i11;
        int i14 = i4 + i + i5 + (933655473 * i6) + ((-1037598838) * i2);
        int i15 = i14 * i14;
        int i16 = (((-1556109539) * i4) - 925892608) + (470833381 * i) + (i10 * (-1134012188)) + (1134012188 * i12) + ((-1134012188) * i13) + (1604845568 * i5) + ((-1691877376) * i6) + ((-393216000) * i2) + ((-1633878016) * i15);
        int i17 = ((i4 * (-727610197)) - 1081761860) + (i * (-727608285)) + (i10 * 956) + (i12 * (-956)) + (i13 * 956) + (i5 * (-727609241)) + (i6 * 1532828727) + (i2 * (-747900794)) + (i15 * 556466176);
        return i16 + ((i17 * i17) * (-1911357440)) != 1 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public DeleteContactUseCaseImpl(IBankContactDetailRepository iBankContactDetailRepository) {
        Intrinsics.checkNotNullParameter(iBankContactDetailRepository, "");
        this.ColorUtilsCompanion = iBankContactDetailRepository;
    }

    private static final CompletableSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CompletableSource completableSource = (CompletableSource) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 113;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 41 / 0;
        }
        return completableSource;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.detail.domain.IDeleteContactUseCase
    public final Completable ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Boolean> singleColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.detail.domain.DeleteContactUseCaseImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 7;
                IsEnabledMessageCompanion = i3 % 128;
                Boolean bool = (Boolean) obj;
                if (i3 % 2 != 0) {
                    return DeleteContactUseCaseImpl.IsEnabledMessageCompanion(bool);
                }
                DeleteContactUseCaseImpl.IsEnabledMessageCompanion(bool);
                throw null;
            }
        };
        Completable completableFlatMapCompletable = singleColorUtilsCompanion.flatMapCompletable(new Function() { // from class: br.com.xpinc.financeui.bankcontacts.detail.domain.DeleteContactUseCaseImpl$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                CompletableSource completableSourceFlutterError;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 107;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    completableSourceFlutterError = DeleteContactUseCaseImpl.FlutterError(function1, obj);
                    int i4 = 31 / 0;
                } else {
                    completableSourceFlutterError = DeleteContactUseCaseImpl.FlutterError(function1, obj);
                }
                int i5 = IsEnabledMessage + 85;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return completableSourceFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "");
        int i2 = ColorUtils + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return completableFlatMapCompletable;
    }

    private static final CompletableSource IsEnabledMessage(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bool, "");
            bool.booleanValue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(bool, "");
        if (!bool.booleanValue()) {
            return Completable.error(new ContactWasNotDeletedException());
        }
        int i3 = ColorUtilsCompanion + 33;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return Completable.complete();
        }
        Completable.complete();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        DeleteActionResult deleteActionResult = (DeleteActionResult) function1.invoke(obj);
        int i3 = ColorUtils + 65;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return deleteActionResult;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        DeleteContactUseCaseImpl deleteContactUseCaseImpl = (DeleteContactUseCaseImpl) objArr[0];
        final BankContact bankContact = (BankContact) objArr[1];
        final String str = (String) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankContact, "");
        Intrinsics.checkNotNullParameter(str, "");
        Single<Boolean> singleColorUtils = deleteContactUseCaseImpl.ColorUtilsCompanion.ColorUtils(bankContact.getContactId(), str);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.detail.domain.DeleteContactUseCaseImpl$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws ContactWasNotDeletedException {
                DeleteActionResult deleteActionResultIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = FlutterError + 41;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    deleteActionResultIsEnabledMessageCompanion = DeleteContactUseCaseImpl.IsEnabledMessageCompanion(bankContact, str, (Boolean) obj);
                    int i4 = 80 / 0;
                } else {
                    deleteActionResultIsEnabledMessageCompanion = DeleteContactUseCaseImpl.IsEnabledMessageCompanion(bankContact, str, (Boolean) obj);
                }
                int i5 = IsEnabledMessageCompanion + 125;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return deleteActionResultIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        SingleSource map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.financeui.bankcontacts.detail.domain.DeleteContactUseCaseImpl$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 15;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                DeleteActionResult deleteActionResultColorUtilsCompanion = DeleteContactUseCaseImpl.ColorUtilsCompanion(function1, obj);
                int i5 = IsEnabledMessage + 111;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return deleteActionResultColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 24 / 0;
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0140 A[EDGE_INSN: B:67:0x0140->B:49:0x0140 BREAK  A[LOOP:0: B:39:0x010c->B:46:0x012f], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final br.com.xpinc.financeui.bankcontacts.detail.domain.model.DeleteActionResult ColorUtilsCompanion(br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact r14, java.lang.String r15, java.lang.Boolean r16) throws br.com.xpinc.financeui.bankcontacts.detail.domain.model.ContactWasNotDeletedException {
        /*
            Method dump skipped, instruction units count: 451
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.detail.domain.DeleteContactUseCaseImpl.ColorUtilsCompanion(br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact, java.lang.String, java.lang.Boolean):br.com.xpinc.financeui.bankcontacts.detail.domain.model.DeleteActionResult");
    }

    @Override // br.com.xpinc.financeui.bankcontacts.detail.domain.IDeleteContactUseCase
    public final Single<DeleteActionResult> IsEnabledMessage(BankContact p0, String p1) {
        return (Single) FlutterError(new Object[]{this, p0, p1}, -84313525, R.FlutterError(), R.FlutterError(), 84313526, R.FlutterError(), R.FlutterError());
    }

    private static final DeleteActionResult IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return (DeleteActionResult) FlutterError(new Object[]{function1, obj}, -1259343639, R.FlutterError(), R.FlutterError(), 1259343639, R.FlutterError(), R.FlutterError());
    }

    public static /* synthetic */ DeleteActionResult ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DeleteActionResult deleteActionResult = (DeleteActionResult) FlutterError(new Object[]{function1, obj}, -1259343639, R.FlutterError(), R.FlutterError(), 1259343639, R.FlutterError(), R.FlutterError());
        int i4 = ColorUtilsCompanion + 115;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return deleteActionResult;
    }

    public static /* synthetic */ CompletableSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(function1, obj);
        }
        ColorUtils(function1, obj);
        throw null;
    }

    public static /* synthetic */ CompletableSource IsEnabledMessageCompanion(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(bool);
            throw null;
        }
        CompletableSource completableSourceIsEnabledMessage = IsEnabledMessage(bool);
        int i3 = ColorUtils + 93;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return completableSourceIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ DeleteActionResult IsEnabledMessageCompanion(BankContact bankContact, String str, Boolean bool) throws ContactWasNotDeletedException {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DeleteActionResult deleteActionResultColorUtilsCompanion = ColorUtilsCompanion(bankContact, str, bool);
        int i4 = ColorUtilsCompanion + 7;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return deleteActionResultColorUtilsCompanion;
    }
}
