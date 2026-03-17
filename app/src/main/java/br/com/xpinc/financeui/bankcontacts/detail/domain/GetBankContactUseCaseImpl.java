package br.com.xpinc.financeui.bankcontacts.detail.domain;

import br.com.xpinc.finance.navigations.model.bankcontacts.ToBankContactsDetailNavDirection;
import br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact;
import br.com.xpinc.financeui.bankcontacts.detail.data.IBankContactDetailRepository;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.BeneficiaryLimit;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.ContactWasNotRetrievedException;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.IBankContact;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.UseCaseResult;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda10;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\nH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0013R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u0018\u0010\b\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\f\u0010\u0017"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/domain/GetBankContactUseCaseImpl;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/IGetBankContactUseCase;", "Lbr/com/xpinc/financeui/bankcontacts/detail/data/IBankContactDetailRepository;", "p0", "<init>", "(Lbr/com/xpinc/financeui/bankcontacts/detail/data/IBankContactDetailRepository;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/IBankContact;", "IsEnabledMessage", "()Lio/reactivex/Single;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/UseCaseResult;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "FlutterError", "()Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/UseCaseResult;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/BeneficiaryLimit;", "ColorUtilsCompanion", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;)V", "()V", "Lbr/com/xpinc/financeui/bankcontacts/detail/data/IBankContactDetailRepository;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "ColorUtils", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/BeneficiaryLimit;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GetBankContactUseCaseImpl implements IGetBankContactUseCase {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IBankContactDetailRepository FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public BeneficiaryLimit IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public BankContact ColorUtils;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i4;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = ~(i7 | i5);
        int i11 = i9 | i10 | (~(i8 | i5));
        int i12 = i10 | i;
        int i13 = ~i5;
        int i14 = (~(i | i13 | i4)) | (~(i7 | i13 | i8)) | (~(i8 | i4 | i5));
        int i15 = i4 + i5 + i2 + ((-1329026341) * i6) + ((-1277752516) * i3);
        int i16 = i15 * i15;
        int i17 = ((1212708917 * i4) - 1912602624) + ((-659060787) * i5) + ((-1871769704) * i11) + (i12 * 935884852) + (935884852 * i14) + (276824064 * i2) + (494927872 * i6) + (1577058304 * i3) + ((-1783103488) * i16);
        int i18 = (i4 * 595972471) + 129777640 + (i5 * 595971967) + (i11 * (-504)) + (i12 * 252) + (i14 * 252) + (i2 * 595972219) + (i6 * (-1341978823)) + (i3 * 731850196) + (i16 * 1869086720);
        int i19 = i17 + (i18 * i18 * (-846725120));
        return i19 != 1 ? i19 != 2 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    @Inject
    public GetBankContactUseCaseImpl(IBankContactDetailRepository iBankContactDetailRepository) {
        Intrinsics.checkNotNullParameter(iBankContactDetailRepository, "");
        this.FlutterError = iBankContactDetailRepository;
        this.ColorUtils = ToBankContactsDetailNavDirection.INSTANCE.getData();
    }

    private static final BankContact ColorUtils(GetBankContactUseCaseImpl getBankContactUseCaseImpl) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(getBankContactUseCaseImpl, "");
        BankContact bankContact = getBankContactUseCaseImpl.ColorUtils;
        int i4 = ColorUtils + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return bankContact;
    }

    private static final SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = IsEnabledMessage + 105;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.detail.domain.IGetBankContactUseCase
    public final Single<IBankContact> IsEnabledMessage() {
        int i = 2 % 2;
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.financeui.bankcontacts.detail.domain.GetBankContactUseCaseImpl$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 9;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                BankContact bankContactColorUtilsCompanion = GetBankContactUseCaseImpl.ColorUtilsCompanion(this.ColorUtilsCompanion);
                int i5 = ColorUtils + 85;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return bankContactColorUtilsCompanion;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.detail.domain.GetBankContactUseCaseImpl$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 35;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                SingleSource singleSource = (SingleSource) GetBankContactUseCaseImpl.ColorUtils(CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), 1026564752, -1026564750, CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{this.IsEnabledMessageCompanion, (BankContact) obj});
                int i4 = ColorUtilsCompanion + 119;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return singleSource;
            }
        };
        Single<IBankContact> singleFlatMap = singleFromCallable.flatMap(new Function() { // from class: br.com.xpinc.financeui.bankcontacts.detail.domain.GetBankContactUseCaseImpl$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                SingleSource singleSourceColorUtils;
                int i2 = 2 % 2;
                int i3 = FlutterError + 103;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    singleSourceColorUtils = GetBankContactUseCaseImpl.ColorUtils(function1, obj);
                    int i4 = 56 / 0;
                } else {
                    singleSourceColorUtils = GetBankContactUseCaseImpl.ColorUtils(function1, obj);
                }
                int i5 = IsEnabledMessageCompanion + 59;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return singleSourceColorUtils;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = IsEnabledMessage + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return singleFlatMap;
    }

    private static final IBankContact ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        IBankContact iBankContact = (IBankContact) function1.invoke(obj);
        int i4 = IsEnabledMessage + 15;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return iBankContact;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final IBankContact IsEnabledMessageCompanion(GetBankContactUseCaseImpl getBankContactUseCaseImpl, BankContact bankContact, BeneficiaryLimit beneficiaryLimit) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(getBankContactUseCaseImpl, "");
        Intrinsics.checkNotNullParameter(bankContact, "");
        Intrinsics.checkNotNullParameter(beneficiaryLimit, "");
        getBankContactUseCaseImpl.IsEnabledMessage = BeneficiaryLimit.copy$default(beneficiaryLimit, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, bankContact.getDocument(), 15, null);
        IBankContact.WithLimit withLimit = new IBankContact.WithLimit(bankContact, beneficiaryLimit.getLimitActual().getActualValue());
        int i2 = ColorUtils + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return withLimit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleSource FlutterError(final GetBankContactUseCaseImpl getBankContactUseCaseImpl, final BankContact bankContact) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(getBankContactUseCaseImpl, "");
        Intrinsics.checkNotNullParameter(bankContact, "");
        Single<BeneficiaryLimit> singleColorUtils = getBankContactUseCaseImpl.FlutterError.ColorUtils(bankContact.getDocument());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.detail.domain.GetBankContactUseCaseImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 99;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                IBankContact iBankContactColorUtilsCompanion = GetBankContactUseCaseImpl.ColorUtilsCompanion(this.IsEnabledMessage, bankContact, (BeneficiaryLimit) obj);
                int i5 = ColorUtils + 117;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return iBankContactColorUtilsCompanion;
                }
                throw null;
            }
        };
        Single singleOnErrorReturn = singleColorUtils.map(new Function() { // from class: br.com.xpinc.financeui.bankcontacts.detail.domain.GetBankContactUseCaseImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 85;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return GetBankContactUseCaseImpl.IsEnabledMessage(function12, obj);
                }
                GetBankContactUseCaseImpl.IsEnabledMessage(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).onErrorReturn(new Function() { // from class: br.com.xpinc.financeui.bankcontacts.detail.domain.GetBankContactUseCaseImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 47;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                IBankContact iBankContactColorUtilsCompanion = GetBankContactUseCaseImpl.ColorUtilsCompanion(bankContact, (Throwable) obj);
                int i5 = IsEnabledMessage + 27;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return iBankContactColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return singleOnErrorReturn;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        BankContact bankContact = (BankContact) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankContact, "");
        Intrinsics.checkNotNullParameter(th, "");
        IBankContact.WithoutLimit withoutLimit = new IBankContact.WithoutLimit(bankContact);
        int i2 = ColorUtils + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return withoutLimit;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b A[PHI: r1
      0x001b: PHI (r1v5 br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact) = 
      (r1v4 br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact)
      (r1v10 br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact)
     binds: [B:8:0x0019, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.financeui.bankcontacts.detail.domain.IGetBankContactUseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.financeui.bankcontacts.detail.domain.model.UseCaseResult<br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact> FlutterError() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financeui.bankcontacts.detail.domain.GetBankContactUseCaseImpl.IsEnabledMessage
            int r1 = r1 + 77
            int r2 = r1 % 128
            br.com.xpinc.financeui.bankcontacts.detail.domain.GetBankContactUseCaseImpl.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact r1 = r4.ColorUtils
            r2 = 49
            int r2 = r2 / 0
            if (r1 == 0) goto L26
            goto L1b
        L17:
            br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact r1 = r4.ColorUtils
            if (r1 == 0) goto L26
        L1b:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            br.com.xpinc.financeui.bankcontacts.detail.domain.model.UseCaseResult$Success r2 = new br.com.xpinc.financeui.bankcontacts.detail.domain.model.UseCaseResult$Success
            r2.<init>(r1)
            br.com.xpinc.financeui.bankcontacts.detail.domain.model.UseCaseResult r2 = (br.com.xpinc.financeui.bankcontacts.detail.domain.model.UseCaseResult) r2
            goto L35
        L26:
            br.com.xpinc.financeui.bankcontacts.detail.domain.model.UseCaseResult$Failure r1 = new br.com.xpinc.financeui.bankcontacts.detail.domain.model.UseCaseResult$Failure
            br.com.xpinc.financeui.bankcontacts.detail.domain.model.ContactWasNotRetrievedException r2 = new br.com.xpinc.financeui.bankcontacts.detail.domain.model.ContactWasNotRetrievedException
            r2.<init>()
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            r1.<init>(r2)
            r2 = r1
            br.com.xpinc.financeui.bankcontacts.detail.domain.model.UseCaseResult r2 = (br.com.xpinc.financeui.bankcontacts.detail.domain.model.UseCaseResult) r2
        L35:
            int r1 = br.com.xpinc.financeui.bankcontacts.detail.domain.GetBankContactUseCaseImpl.IsEnabledMessage
            int r1 = r1 + 121
            int r3 = r1 % 128
            br.com.xpinc.financeui.bankcontacts.detail.domain.GetBankContactUseCaseImpl.ColorUtils = r3
            int r1 = r1 % r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.detail.domain.GetBankContactUseCaseImpl.FlutterError():br.com.xpinc.financeui.bankcontacts.detail.domain.model.UseCaseResult");
    }

    @Override // br.com.xpinc.financeui.bankcontacts.detail.domain.IGetBankContactUseCase
    public final UseCaseResult<BeneficiaryLimit> ColorUtilsCompanion() {
        UseCaseResult.Failure failure;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        BeneficiaryLimit beneficiaryLimit = this.IsEnabledMessage;
        if (beneficiaryLimit != null) {
            Intrinsics.checkNotNull(beneficiaryLimit);
            failure = new UseCaseResult.Success(beneficiaryLimit);
            int i4 = IsEnabledMessage + 17;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } else {
            failure = new UseCaseResult.Failure(new ContactWasNotRetrievedException());
        }
        int i6 = IsEnabledMessage + 5;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            return failure;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ToBankContactsDetailNavDirection.INSTANCE.clear();
        if (i3 != 0) {
            return null;
        }
        int i4 = 57 / 0;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        GetBankContactUseCaseImpl getBankContactUseCaseImpl = (GetBankContactUseCaseImpl) objArr[0];
        BankContact bankContact = (BankContact) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(getBankContactUseCaseImpl, bankContact);
        int i4 = IsEnabledMessage + 23;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceFlutterError;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.detail.domain.IGetBankContactUseCase
    public final void IsEnabledMessageCompanion(BankContact p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils = p0;
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.detail.domain.IGetBankContactUseCase
    public final void IsEnabledMessageCompanion() {
        ColorUtils(CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), 331917999, -331917998, CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{this});
    }

    private static final IBankContact IsEnabledMessageCompanion(BankContact bankContact, Throwable th) {
        return (IBankContact) ColorUtils(CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), -611009362, 611009362, CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{bankContact, th});
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(GetBankContactUseCaseImpl getBankContactUseCaseImpl, BankContact bankContact) {
        return (SingleSource) ColorUtils(CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), 1026564752, -1026564750, CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{getBankContactUseCaseImpl, bankContact});
    }

    public static /* synthetic */ SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(function1, obj);
        }
        IsEnabledMessageCompanion(function1, obj);
        throw null;
    }

    public static /* synthetic */ BankContact ColorUtilsCompanion(GetBankContactUseCaseImpl getBankContactUseCaseImpl) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        BankContact bankContactColorUtils = ColorUtils(getBankContactUseCaseImpl);
        if (i3 == 0) {
            int i4 = 81 / 0;
        }
        return bankContactColorUtils;
    }

    public static /* synthetic */ IBankContact ColorUtilsCompanion(GetBankContactUseCaseImpl getBankContactUseCaseImpl, BankContact bankContact, BeneficiaryLimit beneficiaryLimit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IBankContact iBankContactIsEnabledMessageCompanion = IsEnabledMessageCompanion(getBankContactUseCaseImpl, bankContact, beneficiaryLimit);
        int i4 = IsEnabledMessage + 63;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iBankContactIsEnabledMessageCompanion;
    }

    public static /* synthetic */ IBankContact IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(function1, obj);
        }
        ColorUtilsCompanion(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ IBankContact ColorUtilsCompanion(BankContact bankContact, Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IBankContact iBankContact = (IBankContact) ColorUtils(CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), -611009362, 611009362, CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{bankContact, th});
        int i4 = ColorUtils + 69;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iBankContact;
        }
        throw null;
    }
}
