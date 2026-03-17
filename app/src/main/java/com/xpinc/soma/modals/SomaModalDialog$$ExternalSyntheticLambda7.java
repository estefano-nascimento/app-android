package com.xpinc.soma.modals;

import com.xpinc.soma.modals.databinding.SomaModalDialogBinding;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class SomaModalDialog$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ SomaModalDialog ColorUtils;
    public final /* synthetic */ int FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return SomaModalDialog.IsEnabledMessageCompanion(this.ColorUtils, this.FlutterError, (SomaModalDialogBinding) obj);
    }

    public /* synthetic */ SomaModalDialog$$ExternalSyntheticLambda7(SomaModalDialog somaModalDialog, int i) {
        this.ColorUtils = somaModalDialog;
        this.FlutterError = i;
    }
}
