package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import br.com.xpinc.financecomponenents.calendar.XPCalendarDialog;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class StepInputTransferenceValueFragment_MembersInjector implements MembersInjector<StepInputTransferenceValueFragment> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static void ColorUtilsCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, XPCalendarDialog xPCalendarDialog) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        stepInputTransferenceValueFragment.datePicker = xPCalendarDialog;
        int i4 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static void ColorUtilsCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, Navigator navigator) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        stepInputTransferenceValueFragment.navigator = navigator;
        if (i3 == 0) {
            throw null;
        }
    }

    public static void ColorUtilsCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        stepInputTransferenceValueFragment.flutterCrossingManager = flutterCrossingManager;
        int i4 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
