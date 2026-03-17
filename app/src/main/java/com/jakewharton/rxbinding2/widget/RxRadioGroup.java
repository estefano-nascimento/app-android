package com.jakewharton.rxbinding2.widget;

import android.widget.RadioGroup;
import com.jakewharton.rxbinding2.InitialValueObservable;
import com.jakewharton.rxbinding2.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class RxRadioGroup {
    public static InitialValueObservable<Integer> IsEnabledMessageCompanion(RadioGroup radioGroup) {
        Preconditions.IsEnabledMessageCompanion(radioGroup, "view == null");
        return new RadioGroupCheckedChangeObservable(radioGroup);
    }

    static /* synthetic */ void FlutterError(RadioGroup radioGroup, Integer num) throws Exception {
        if (num.intValue() == -1) {
            radioGroup.clearCheck();
        } else {
            radioGroup.check(num.intValue());
        }
    }

    private RxRadioGroup() {
        throw new AssertionError("No instances.");
    }
}
