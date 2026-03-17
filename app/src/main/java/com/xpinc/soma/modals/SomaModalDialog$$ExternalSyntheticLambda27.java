package com.xpinc.soma.modals;

import android.text.SpannableStringBuilder;
import com.xpinc.soma.modals.databinding.SomaModalDialogBinding;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class SomaModalDialog$$ExternalSyntheticLambda27 implements Function1 {
    public final /* synthetic */ SomaModalDialog ColorUtils;
    public final /* synthetic */ SpannableStringBuilder IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return SomaModalDialog.IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessageCompanion, (SomaModalDialogBinding) obj);
    }

    public /* synthetic */ SomaModalDialog$$ExternalSyntheticLambda27(SomaModalDialog somaModalDialog, SpannableStringBuilder spannableStringBuilder) {
        this.ColorUtils = somaModalDialog;
        this.IsEnabledMessageCompanion = spannableStringBuilder;
    }
}
