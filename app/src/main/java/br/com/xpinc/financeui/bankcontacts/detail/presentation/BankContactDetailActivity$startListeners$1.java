package br.com.xpinc.financeui.bankcontacts.detail.presentation;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import com.google.android.gms.internal.gtm.zzqq;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BankContactDetailActivity$startListeners$1 extends FunctionReferenceImpl implements Function1<NavDirection, Unit> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public final void IsEnabledMessage(NavDirection navDirection) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(navDirection, "");
        BankContactDetailActivity.IsEnabledMessageCompanion(zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{(BankContactDetailActivity) this.receiver, navDirection}, zzqq.ColorUtilsCompanion(), -627123355, zzqq.ColorUtilsCompanion(), 627123360);
        int i4 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(NavDirection navDirection) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(navDirection);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    BankContactDetailActivity$startListeners$1(Object obj) {
        super(1, obj, BankContactDetailActivity.class, "onNavigate", "onNavigate(Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;)V", 0);
    }
}
