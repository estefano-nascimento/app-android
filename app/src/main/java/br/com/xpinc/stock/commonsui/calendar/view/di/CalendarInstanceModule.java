package br.com.xpinc.stock.commonsui.calendar.view.di;

import br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/commonsui/calendar/view/di/CalendarInstanceModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/commonsui/calendar/dialog/XPCalendarDialog;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/commonsui/calendar/dialog/XPCalendarDialog;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class CalendarInstanceModule {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @Provides
    public final XPCalendarDialog IsEnabledMessageCompanion() {
        int i = 2 % 2;
        XPCalendarDialog xPCalendarDialog = new XPCalendarDialog();
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 46 / 0;
        }
        return xPCalendarDialog;
    }
}
