package br.com.xpinc.finance.digitalaccount.home.presentation;

import com.xpinc.soma.shortcuts.sm.SomaShortcutSMVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountHomeFragment$initStateListener$1$15 extends FunctionReferenceImpl implements Function1<SomaShortcutSMVO.Normal, Unit> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public final void IsEnabledMessageCompanion(SomaShortcutSMVO.Normal normal) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(normal, "");
        DigitalAccountHomeFragment.ColorUtilsCompanion((DigitalAccountHomeFragment) this.receiver, normal);
        int i4 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(SomaShortcutSMVO.Normal normal) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(normal);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    DigitalAccountHomeFragment$initStateListener$1$15(Object obj) {
        super(1, obj, DigitalAccountHomeFragment.class, "IsEnabledMessage", "IsEnabledMessage(Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO$Normal;)V", 0);
    }
}
