package br.com.xpinc.finance.digitalaccount.home.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountHomeFragment$initStateListener$1$13 extends FunctionReferenceImpl implements Function1<String, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public final void ColorUtils(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            DigitalAccountHomeFragment.FlutterError((DigitalAccountHomeFragment) this.receiver, str);
            int i3 = 61 / 0;
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            DigitalAccountHomeFragment.FlutterError((DigitalAccountHomeFragment) this.receiver, str);
        }
        int i4 = FlutterError + 69;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(str);
        if (i3 != 0) {
            return Unit.INSTANCE;
        }
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    DigitalAccountHomeFragment$initStateListener$1$13(Object obj) {
        super(1, obj, DigitalAccountHomeFragment.class, "redirectToFlutterStatement", "redirectToFlutterStatement(Ljava/lang/String;)V", 0);
    }
}
