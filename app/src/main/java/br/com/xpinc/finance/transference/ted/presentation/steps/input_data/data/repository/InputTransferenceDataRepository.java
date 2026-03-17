package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.data.repository;

import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.AccountType;
import io.reactivex.Single;
import java.util.List;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/data/repository/InputTransferenceDataRepository;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/data/repository/IInputTransferenceDataRepository;", "<init>", "()V", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/AccountType;", "ColorUtils", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputTransferenceDataRepository implements IInputTransferenceDataRepository {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public InputTransferenceDataRepository() {
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_data.data.repository.IInputTransferenceDataRepository
    public final Single<List<AccountType>> ColorUtils() {
        int i = 2 % 2;
        Single<List<AccountType>> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.data.repository.InputTransferenceDataRepository$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                List listColorUtilsCompanion;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 39;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    listColorUtilsCompanion = InputTransferenceDataRepository.ColorUtilsCompanion();
                    int i4 = 90 / 0;
                } else {
                    listColorUtilsCompanion = InputTransferenceDataRepository.ColorUtilsCompanion();
                }
                int i5 = ColorUtils + 29;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return listColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleFromCallable;
    }

    private static final List IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return CollectionsKt.listOf((Object[]) new AccountType[]{AccountType.CC, AccountType.CP});
        }
        AccountType[] accountTypeArr = new AccountType[4];
        accountTypeArr[1] = AccountType.CC;
        accountTypeArr[1] = AccountType.CP;
        return CollectionsKt.listOf((Object[]) accountTypeArr);
    }

    public static /* synthetic */ List ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List listIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return listIsEnabledMessageCompanion;
    }
}
