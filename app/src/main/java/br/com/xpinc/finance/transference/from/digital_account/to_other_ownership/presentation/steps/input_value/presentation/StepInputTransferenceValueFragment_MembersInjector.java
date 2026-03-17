package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation;

import br.com.xpinc.financecomponenents.calendar.XPCalendarDialog;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class StepInputTransferenceValueFragment_MembersInjector implements MembersInjector<StepInputTransferenceValueFragment> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static void ColorUtils(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, XPCalendarDialog xPCalendarDialog) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        stepInputTransferenceValueFragment.datePicker = xPCalendarDialog;
        int i4 = IsEnabledMessageCompanion + 51;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
