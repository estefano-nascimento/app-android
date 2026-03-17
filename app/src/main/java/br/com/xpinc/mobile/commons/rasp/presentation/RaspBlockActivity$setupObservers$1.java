package br.com.xpinc.mobile.commons.rasp.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RaspBlockActivity$setupObservers$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    public final void IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        RaspBlockActivity.ColorUtils((RaspBlockActivity) this.receiver, str);
        int i4 = ColorUtilsCompanion + 119;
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
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(str);
        if (i3 != 0) {
            return Unit.INSTANCE;
        }
        int i4 = 23 / 0;
        return Unit.INSTANCE;
    }

    RaspBlockActivity$setupObservers$1(Object obj) {
        super(1, obj, RaspBlockActivity.class, "FlutterError", "FlutterError(Ljava/lang/String;)V", 0);
    }
}
