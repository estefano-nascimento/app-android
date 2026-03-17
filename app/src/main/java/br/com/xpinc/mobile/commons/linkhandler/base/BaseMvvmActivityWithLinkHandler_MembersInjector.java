package br.com.xpinc.mobile.commons.linkhandler.base;

import br.com.xpinc.mobile.commons.linkhandler.domain.LinkHandler;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class BaseMvvmActivityWithLinkHandler_MembersInjector implements MembersInjector<BaseMvvmActivityWithLinkHandler> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public static void ColorUtils(BaseMvvmActivityWithLinkHandler baseMvvmActivityWithLinkHandler, LinkHandler linkHandler) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        baseMvvmActivityWithLinkHandler.linkHandler = linkHandler;
        if (i3 == 0) {
            int i4 = 45 / 0;
        }
    }
}
