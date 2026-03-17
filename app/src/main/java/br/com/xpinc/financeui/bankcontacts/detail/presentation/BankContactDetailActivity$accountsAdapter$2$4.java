package br.com.xpinc.financeui.bankcontacts.detail.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BankContactDetailActivity$accountsAdapter$2$4 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ((BankContactDetailViewModel) this.receiver).ToggleMessageCompanion();
        int i4 = FlutterError + 81;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils();
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            return unit;
        }
        throw null;
    }

    BankContactDetailActivity$accountsAdapter$2$4(Object obj) {
        super(0, obj, BankContactDetailViewModel.class, "ToggleMessageCompanion", "ToggleMessageCompanion()V", 0);
    }
}
