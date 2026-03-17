package br.com.xp.carteira.navigator.investment;

import androidx.appcompat.app.AppCompatActivity;
import br.com.xp.productoperations.redemption.domain.RedemptionFlowNavigation;
import br.com.xp.signature.screen.presentation.ElectronicSignatureActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xp/carteira/navigator/investment/RedemptionFlowNavigator;", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowNavigation;", "<init>", "()V", "Landroidx/appcompat/app/AppCompatActivity;", "p0", "", "p1", "", "p2", "", "FlutterError", "(Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/String;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RedemptionFlowNavigator implements RedemptionFlowNavigation {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    @Override // br.com.xp.productoperations.redemption.domain.RedemptionFlowNavigation
    public final void FlutterError(AppCompatActivity p0, String p1, int p2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            ElectronicSignatureActivity.Companion companion = ElectronicSignatureActivity.INSTANCE;
            p0.startActivityForResult(ElectronicSignatureActivity.Companion.IsEnabledMessage(p0, p1), p2);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        ElectronicSignatureActivity.Companion companion2 = ElectronicSignatureActivity.INSTANCE;
        p0.startActivityForResult(ElectronicSignatureActivity.Companion.IsEnabledMessage(p0, p1), p2);
        int i3 = FlutterError + 33;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }
}
