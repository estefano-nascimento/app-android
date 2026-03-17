package br.com.xpinc.financecomponenents.success.base;

import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class BaseCollapsedReceiptActivity_MembersInjector implements MembersInjector<BaseCollapsedReceiptActivity> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    public static void IsEnabledMessage(BaseCollapsedReceiptActivity baseCollapsedReceiptActivity, Navigator navigator) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        baseCollapsedReceiptActivity.navigator = navigator;
        int i4 = IsEnabledMessage + 97;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 76 / 0;
        }
    }
}
