package br.com.xpinc.stock.commonsui.generated.callback;

import br.com.xpinc.stock.commonsui.calendar.component.data.model.DayVO;
import br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class OnDateSelected implements CalendarAdapter.OnDateSelected {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    final int FlutterError = 1;
    final Listener IsEnabledMessage;

    public interface Listener {
        void FlutterError(List<DayVO> list);
    }

    public OnDateSelected(Listener listener) {
        this.IsEnabledMessage = listener;
    }

    @Override // br.com.xpinc.stock.commonsui.calendar.component.presentation.CalendarAdapter.OnDateSelected
    public final void ColorUtilsCompanion(List<DayVO> list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.FlutterError(list);
        int i4 = ColorUtils + 125;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
