package com.xpinc.soma.modals;

import com.xpinc.soma.modals.databinding.SomaModalDialogBinding;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class SomaModalDialog$$ExternalSyntheticLambda31 implements Function1 {
    public final /* synthetic */ SomaModalDialog ColorUtils;
    public final /* synthetic */ int FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return SomaModalDialog.IsEnabledMessage(this.ColorUtils, this.FlutterError, (SomaModalDialogBinding) obj);
    }

    public /* synthetic */ SomaModalDialog$$ExternalSyntheticLambda31(SomaModalDialog somaModalDialog, int i) {
        this.ColorUtils = somaModalDialog;
        this.FlutterError = i;
    }
}
