package br.com.xpinc.stock.commonsui.calendar.dialog;

import dagger.MembersInjector;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes3.dex */
public final class XPCalendarDialog_MembersInjector implements MembersInjector<XPCalendarDialog> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public static void IsEnabledMessageCompanion(XPCalendarDialog xPCalendarDialog, SimpleDateFormat simpleDateFormat) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        xPCalendarDialog.dateFormat = simpleDateFormat;
        int i4 = ColorUtilsCompanion + 79;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 32 / 0;
        }
    }
}
