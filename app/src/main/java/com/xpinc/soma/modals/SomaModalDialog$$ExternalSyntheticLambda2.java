package com.xpinc.soma.modals;

import com.xpinc.soma.modals.databinding.SomaModalDialogBinding;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class SomaModalDialog$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int ColorUtils;
    public final /* synthetic */ SomaModalDialog IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return SomaModalDialog.WakelockPlusApi(this.IsEnabledMessage, this.ColorUtils, (SomaModalDialogBinding) obj);
    }

    public /* synthetic */ SomaModalDialog$$ExternalSyntheticLambda2(SomaModalDialog somaModalDialog, int i) {
        this.IsEnabledMessage = somaModalDialog;
        this.ColorUtils = i;
    }
}
