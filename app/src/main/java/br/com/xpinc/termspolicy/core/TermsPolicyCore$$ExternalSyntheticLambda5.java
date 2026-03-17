package br.com.xpinc.termspolicy.core;

import android.content.Context;
import br.com.xpinc.termspolicy.core.data.service.TermsPolicyXpRemoteService;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class TermsPolicyCore$$ExternalSyntheticLambda5 implements Function0 {
    private static int ColorUtils = 1;
    public static int ColorUtilsCompanion;
    public static int FlutterError;
    private static int IsEnabledMessage;
    public final /* synthetic */ TermsPolicyCore IsEnabledMessageCompanion;

    public static int ColorUtils() {
        int i = FlutterError;
        int i2 = i % 5435802;
        FlutterError = i + 1;
        if (i2 != 0) {
            return ColorUtilsCompanion;
        }
        int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().navigationHidden;
        ColorUtilsCompanion = i3;
        return i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            TermsPolicyCore.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        TermsPolicyXpRemoteService termsPolicyXpRemoteServiceColorUtilsCompanion = TermsPolicyCore.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
        int i3 = IsEnabledMessage + 31;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return termsPolicyXpRemoteServiceColorUtilsCompanion;
    }
}
