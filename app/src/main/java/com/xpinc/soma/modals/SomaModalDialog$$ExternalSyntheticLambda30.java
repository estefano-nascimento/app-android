package com.xpinc.soma.modals;

import com.xpinc.soma.modals.databinding.SomaModalDialogBinding;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class SomaModalDialog$$ExternalSyntheticLambda30 implements Function1 {
    public final /* synthetic */ int ColorUtilsCompanion;
    public final /* synthetic */ SomaModalDialog IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return SomaModalDialog.WakelockPlusApiCompanion(this.IsEnabledMessage, this.ColorUtilsCompanion, (SomaModalDialogBinding) obj);
    }

    public /* synthetic */ SomaModalDialog$$ExternalSyntheticLambda30(SomaModalDialog somaModalDialog, int i) {
        this.IsEnabledMessage = somaModalDialog;
        this.ColorUtilsCompanion = i;
    }
}
