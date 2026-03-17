package br.com.xpinc.commons.xpuzzle.extracontent.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class XPuzzleActivity$setupRecycler$1$1 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public final void ColorUtils(String str, String str2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            ((XPuzzleViewModel) this.receiver).ColorUtils(str, str2);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        ((XPuzzleViewModel) this.receiver).ColorUtils(str, str2);
        int i3 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Unit invoke(String str, String str2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(str, str2);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            int i4 = 90 / 0;
        }
        int i5 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return unit;
    }

    XPuzzleActivity$setupRecycler$1$1(Object obj) {
        super(2, obj, XPuzzleViewModel.class, "getExtraContent", "getExtraContent(Ljava/lang/String;Ljava/lang/String;)V", 0);
    }
}
