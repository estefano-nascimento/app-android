package br.com.xpinc.mobile.soma.textfield;

import android.os.Process;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SomaXpContactInfoView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    private static int ColorUtilsCompanion = 0;
    public static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public static int IsEnabledMessageCompanion;
    public final /* synthetic */ SomaXpContactInfoView ColorUtils;

    public static int ColorUtilsCompanion() {
        int i = IsEnabledMessageCompanion;
        int i2 = i % 7830752;
        IsEnabledMessageCompanion = i + 1;
        if (i2 != 0) {
            return FlutterError;
        }
        int iMyPid = Process.myPid();
        FlutterError = iMyPid;
        return iMyPid;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaXpContactInfoView.ColorUtils(this.ColorUtils, view);
        if (i3 != 0) {
            throw null;
        }
    }

    public /* synthetic */ SomaXpContactInfoView$$ExternalSyntheticLambda0(SomaXpContactInfoView somaXpContactInfoView) {
        this.ColorUtils = somaXpContactInfoView;
    }
}
