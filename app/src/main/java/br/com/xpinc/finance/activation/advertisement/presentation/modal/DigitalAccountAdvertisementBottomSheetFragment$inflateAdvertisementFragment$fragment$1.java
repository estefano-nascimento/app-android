package br.com.xpinc.finance.activation.advertisement.presentation.modal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountAdvertisementBottomSheetFragment$inflateAdvertisementFragment$fragment$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ((DigitalAccountAdvertisementBottomSheetFragment) this.receiver).dismiss();
        if (i3 != 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage();
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 125;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    DigitalAccountAdvertisementBottomSheetFragment$inflateAdvertisementFragment$fragment$1(Object obj) {
        super(0, obj, DigitalAccountAdvertisementBottomSheetFragment.class, "dismiss", "dismiss()V", 0);
    }
}
