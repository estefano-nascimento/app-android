package br.com.xp.carteira;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class CustomApplication$setupXmd$1 extends FunctionReferenceImpl implements Function0<String> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strAccess$getInstallationId = CustomApplication.access$getInstallationId((CustomApplication) this.receiver);
        if (i3 != 0) {
            int i4 = 11 / 0;
        }
        return strAccess$getInstallationId;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ String invoke() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 15;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessage;
    }

    CustomApplication$setupXmd$1(Object obj) {
        super(0, obj, CustomApplication.class, "WakelockPlusApiCompanion", "WakelockPlusApiCompanion()Ljava/lang/String;", 0);
    }
}
