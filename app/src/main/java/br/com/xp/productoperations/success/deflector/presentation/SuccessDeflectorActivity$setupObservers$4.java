package br.com.xp.productoperations.success.deflector.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class SuccessDeflectorActivity$setupObservers$4 extends FunctionReferenceImpl implements Function1<String, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    public final void IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        SuccessDeflectorActivity.access$handleAction((SuccessDeflectorActivity) this.receiver, str);
        int i4 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(str);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
        return unit;
    }

    SuccessDeflectorActivity$setupObservers$4(Object obj) {
        super(1, obj, SuccessDeflectorActivity.class, "FlutterError", "FlutterError(Ljava/lang/String;)V", 0);
    }
}
