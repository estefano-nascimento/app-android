package br.com.xpinc.di;

import android.content.Context;
import br.com.xpinc.di.FinanceUIModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FinanceUIModule_Companion_ProvidesDeeplinkSchemeFactory implements Factory<String> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final FinanceUIModule.Companion ColorUtils;
    private final Provider<Context> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = ColorUtils();
        int i4 = FlutterError + 39;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtils;
    }

    private String ColorUtils() {
        String strColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            strColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessage.get());
            int i3 = 86 / 0;
        } else {
            strColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessage.get());
        }
        int i4 = FlutterError + 69;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return strColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String ColorUtilsCompanion(FinanceUIModule.Companion companion, Context context) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(context), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 33;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
