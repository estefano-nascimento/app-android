package br.com.xpinc.commons.xpuzzle.extracontent.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class XPuzzleFragment$setupRecycler$1$1 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void IsEnabledMessageCompanion(String str, String str2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        ((XPuzzleViewModel) this.receiver).ColorUtils(str, str2);
        int i4 = IsEnabledMessageCompanion + 75;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Unit invoke(String str, String str2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(str, str2);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    XPuzzleFragment$setupRecycler$1$1(Object obj) {
        super(2, obj, XPuzzleViewModel.class, "ColorUtils", "ColorUtils(Ljava/lang/String;Ljava/lang/String;)V", 0);
    }
}
