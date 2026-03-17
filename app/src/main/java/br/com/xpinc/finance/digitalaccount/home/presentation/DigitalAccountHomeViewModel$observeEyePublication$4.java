package br.com.xpinc.finance.digitalaccount.home.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountHomeViewModel$observeEyePublication$4 extends FunctionReferenceImpl implements Function1<DigitalAccountHomeState.ToggleEye, Unit> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void FlutterError(DigitalAccountHomeState.ToggleEye toggleEye) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ((MutableLiveData) this.receiver).setValue(toggleEye);
            int i3 = 48 / 0;
        } else {
            ((MutableLiveData) this.receiver).setValue(toggleEye);
        }
        int i4 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(DigitalAccountHomeState.ToggleEye toggleEye) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(toggleEye);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    DigitalAccountHomeViewModel$observeEyePublication$4(Object obj) {
        super(1, obj, MutableLiveData.class, "setValue", "setValue(Ljava/lang/Object;)V", 0);
    }
}
