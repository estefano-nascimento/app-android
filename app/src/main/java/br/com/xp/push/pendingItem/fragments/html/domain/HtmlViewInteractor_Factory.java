package br.com.xp.push.pendingItem.fragments.html.domain;

import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class HtmlViewInteractor_Factory implements Factory<HtmlViewInteractor> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<BearerProviderSession> ColorUtilsCompanion;
    private final Provider<String> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        HtmlViewInteractor htmlViewInteractorIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 31;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return htmlViewInteractorIsEnabledMessageCompanion;
    }

    private HtmlViewInteractor IsEnabledMessageCompanion() {
        int i = 2 % 2;
        HtmlViewInteractor htmlViewInteractor = new HtmlViewInteractor(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessage + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return htmlViewInteractor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
