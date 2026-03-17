package br.com.xpinc.financecomponenents.success.base;

import br.com.xpinc.financecomponenents.success.model.IListViewHelper;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class BaseExpandedReceiptActivity_MembersInjector implements MembersInjector<BaseExpandedReceiptActivity> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public static void ColorUtilsCompanion(BaseExpandedReceiptActivity baseExpandedReceiptActivity, IListViewHelper iListViewHelper) {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        baseExpandedReceiptActivity.listViewHelper = iListViewHelper;
        if (i3 != 0) {
            throw null;
        }
    }
}
