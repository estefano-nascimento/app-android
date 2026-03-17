package br.com.xpinc.finance.pix;

import android.content.Context;
import android.content.Intent;
import br.com.xpinc.finance.appconfig.firebase.pix.new_experience.IPixTransferFlowInFlutterFeatureToggle;
import br.com.xpinc.financecomponenents.handler.IPixIntentHandler;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.pix.pix_charge.nokeys.presentation.PixChargeEmptyKeysErrorActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/pix/PixIntentHandler;", "Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;", "", "p0", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "p1", "Lbr/com/xpinc/finance/appconfig/firebase/pix/new_experience/IPixTransferFlowInFlutterFeatureToggle;", "p2", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;Lbr/com/xpinc/finance/appconfig/firebase/pix/new_experience/IPixTransferFlowInFlutterFeatureToggle;)V", "Landroid/content/Context;", "", "FlutterError", "(Landroid/content/Context;)V", "IsEnabledMessage", "ColorUtilsCompanion", "Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "Lbr/com/xpinc/finance/appconfig/firebase/pix/new_experience/IPixTransferFlowInFlutterFeatureToggle;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixIntentHandler implements IPixIntentHandler {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IPixTransferFlowInFlutterFeatureToggle IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FlutterCrossingManager IsEnabledMessage;

    @Inject
    public PixIntentHandler(String str, FlutterCrossingManager flutterCrossingManager, IPixTransferFlowInFlutterFeatureToggle iPixTransferFlowInFlutterFeatureToggle) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(flutterCrossingManager, "");
        Intrinsics.checkNotNullParameter(iPixTransferFlowInFlutterFeatureToggle, "");
        this.FlutterError = str;
        this.IsEnabledMessage = flutterCrossingManager;
        this.IsEnabledMessageCompanion = iPixTransferFlowInFlutterFeatureToggle;
    }

    @Override // br.com.xpinc.financecomponenents.handler.IPixIntentHandler
    public final void FlutterError(Context p0) {
        Intent intentBuildIntent$default;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            intentBuildIntent$default = FlutterCrossingManager.DefaultImpls.buildIntent$default(this.IsEnabledMessage, p0, "/finance/pix/keys_validation/key_validation_contact_list", null, true, 12, null);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            intentBuildIntent$default = FlutterCrossingManager.DefaultImpls.buildIntent$default(this.IsEnabledMessage, p0, "/finance/pix/keys_validation/key_validation_contact_list", null, false, 12, null);
        }
        DeeplinkExtensionsKt.IsEnabledMessage(intentBuildIntent$default, p0);
        int i3 = ColorUtils + 41;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xpinc.financecomponenents.handler.IPixIntentHandler
    public final void IsEnabledMessage(Context p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        PixChargeEmptyKeysErrorActivity.Companion companion = PixChargeEmptyKeysErrorActivity.INSTANCE;
        p0.startActivity(PixChargeEmptyKeysErrorActivity.Companion.IsEnabledMessage(p0));
        int i4 = IsEnabledMessage + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
