package br.com.xpinc.credit.component.ui;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class LoadingDialog$show$1$1 extends FunctionReferenceImpl implements Function0<String> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String name = ((Class) this.receiver).getName();
        int i4 = ColorUtilsCompanion + 21;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return name;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ String invoke() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 79;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return strColorUtilsCompanion;
        }
        throw null;
    }
}
