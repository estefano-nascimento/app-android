package br.com.xpinc.financeui.bankcontacts.detail.data;

import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financeui.bankcontacts.detail.domain.model.BeneficiaryLimit;
import br.com.xpinc.financeui.bankcontacts.service.IBankContactsService;
import br.com.xpinc.financeui.bankcontacts.service.model.BeneficiaryLimitResponse;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/data/BankContactDetailRepository;", "Lbr/com/xpinc/financeui/bankcontacts/detail/data/IBankContactDetailRepository;", "Lbr/com/xpinc/financeui/bankcontacts/service/IBankContactsService;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/financeui/bankcontacts/service/model/BeneficiaryLimitResponse;", "Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/BeneficiaryLimit;", "p1", "<init>", "(Lbr/com/xpinc/financeui/bankcontacts/service/IBankContactsService;Lbr/com/xpinc/financecomponenents/patterns/IMapper;)V", "", "Lio/reactivex/Single;", "", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/financeui/bankcontacts/service/IBankContactsService;", "IsEnabledMessage", "IsEnabledMessageCompanion", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankContactDetailRepository implements IBankContactDetailRepository {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IBankContactsService IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IMapper<BeneficiaryLimitResponse, BeneficiaryLimit> ColorUtilsCompanion;

    @Inject
    public BankContactDetailRepository(IBankContactsService iBankContactsService, IMapper<BeneficiaryLimitResponse, BeneficiaryLimit> iMapper) {
        Intrinsics.checkNotNullParameter(iBankContactsService, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.IsEnabledMessage = iBankContactsService;
        this.ColorUtilsCompanion = iMapper;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.detail.data.IBankContactDetailRepository
    public final Single<Boolean> ColorUtils(String p0, String p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            this.IsEnabledMessage.ColorUtils(p0, p1);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Single<Boolean> singleColorUtils = this.IsEnabledMessage.ColorUtils(p0, p1);
        int i3 = ColorUtils + 77;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return singleColorUtils;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.detail.data.IBankContactDetailRepository
    public final Single<Boolean> ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessage.FlutterError(p0);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Boolean> singleFlutterError = this.IsEnabledMessage.FlutterError(p0);
        int i3 = FlutterError + 47;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return singleFlutterError;
    }

    private static final BeneficiaryLimit IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (BeneficiaryLimit) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.detail.data.IBankContactDetailRepository
    public final Single<BeneficiaryLimit> ColorUtils(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<BeneficiaryLimitResponse> singleColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(p0);
        final BankContactDetailRepository$getBeneficiaryLimit$1 bankContactDetailRepository$getBeneficiaryLimit$1 = new BankContactDetailRepository$getBeneficiaryLimit$1(this.ColorUtilsCompanion);
        Single map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.financeui.bankcontacts.detail.data.BankContactDetailRepository$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 95;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    BankContactDetailRepository.ColorUtilsCompanion(bankContactDetailRepository$getBeneficiaryLimit$1, obj);
                    obj2.hashCode();
                    throw null;
                }
                BeneficiaryLimit beneficiaryLimitColorUtilsCompanion = BankContactDetailRepository.ColorUtilsCompanion(bankContactDetailRepository$getBeneficiaryLimit$1, obj);
                int i4 = ColorUtils + 39;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return beneficiaryLimitColorUtilsCompanion;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    public static /* synthetic */ BeneficiaryLimit ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        BeneficiaryLimit beneficiaryLimitIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = FlutterError + 45;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 30 / 0;
        }
        return beneficiaryLimitIsEnabledMessage;
    }
}
