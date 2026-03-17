package br.com.xpinc.pix.pix_receipts.pending.presentation;

import br.com.xpinc.financecomponenents.handler.IPixIntentHandler;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class PixPendingReceiptActivity_MembersInjector implements MembersInjector<PixPendingReceiptActivity> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public static void ColorUtilsCompanion(PixPendingReceiptActivity pixPendingReceiptActivity, IPixIntentHandler iPixIntentHandler) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        pixPendingReceiptActivity.intentHandler = iPixIntentHandler;
        int i4 = ColorUtilsCompanion + 19;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 59 / 0;
        }
    }
}
