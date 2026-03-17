package br.com.xp.productoperations.success.deflector.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class SuccessDeflectorActivity$setupRecommendation$1$1$1 extends FunctionReferenceImpl implements Function3<Integer, String, String, Unit> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void IsEnabledMessageCompanion(int i, String str, String str2) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            ((SuccessDeflectorViewModel) this.receiver).FlutterError(i, str, str2);
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            ((SuccessDeflectorViewModel) this.receiver).FlutterError(i, str, str2);
            int i4 = 11 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Unit invoke(Integer num, String str, String str2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(num.intValue(), str, str2);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    SuccessDeflectorActivity$setupRecommendation$1$1$1(Object obj) {
        super(3, obj, SuccessDeflectorViewModel.class, "FlutterError", "FlutterError(ILjava/lang/String;Ljava/lang/String;)V", 0);
    }
}
