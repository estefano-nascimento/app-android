package br.com.xpinc.global.customeradditionalquestions.di;

import br.com.xpinc.brands.repository.XpIncBrandsRepositoryImpl;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class QuestionsSharedModuleBuilder_ProvideScreenNameFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<SelectedFlavor> ColorUtilsCompanion;
    private final Provider<XpIncBrandsRepositoryImpl> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        String strColorUtils = ColorUtils();
        int i3 = FlutterError + 15;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 51 / 0;
        }
        return strColorUtils;
    }

    private String ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        }
        ColorUtils(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        throw null;
    }

    private static String ColorUtils(XpIncBrandsRepositoryImpl xpIncBrandsRepositoryImpl, SelectedFlavor selectedFlavor) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(QuestionsSharedModuleBuilder.ColorUtils(xpIncBrandsRepositoryImpl, selectedFlavor), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 119;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
