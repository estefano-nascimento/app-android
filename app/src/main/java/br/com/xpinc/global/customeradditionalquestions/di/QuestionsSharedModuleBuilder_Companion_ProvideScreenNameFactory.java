package br.com.xpinc.global.customeradditionalquestions.di;

import br.com.xpinc.brands.repository.XpIncBrandsRepositoryImpl;
import br.com.xpinc.global.customeradditionalquestions.di.QuestionsSharedModuleBuilder;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class QuestionsSharedModuleBuilder_Companion_ProvideScreenNameFactory implements Factory<String> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<SelectedFlavor> FlutterError;
    private final QuestionsSharedModuleBuilder.Companion IsEnabledMessage;
    private final Provider<XpIncBrandsRepositoryImpl> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return strColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private String ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = ColorUtils(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i4 = ColorUtilsCompanion + 123;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtils;
    }

    private static String ColorUtils(QuestionsSharedModuleBuilder.Companion companion, XpIncBrandsRepositoryImpl xpIncBrandsRepositoryImpl, SelectedFlavor selectedFlavor) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(xpIncBrandsRepositoryImpl, selectedFlavor), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 17;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
