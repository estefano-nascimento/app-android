package br.com.xp.carteira.di;

import br.com.xp.selectionfilter.SelectionView;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class BaseAppModule_ProvideBottomSheetSelectionViewFactory implements Factory<SelectionView> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final BaseAppModule ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SelectionView selectionViewColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 46 / 0;
        }
        return selectionViewColorUtilsCompanion;
    }

    private SelectionView ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SelectionView selectionViewColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtils);
        int i4 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return selectionViewColorUtilsCompanion;
        }
        throw null;
    }

    private static SelectionView ColorUtilsCompanion(BaseAppModule baseAppModule) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(baseAppModule.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SelectionView selectionView = (SelectionView) objIsEnabledMessage;
        int i4 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return selectionView;
    }
}
