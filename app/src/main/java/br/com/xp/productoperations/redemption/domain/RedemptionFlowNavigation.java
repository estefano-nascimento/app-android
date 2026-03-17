package br.com.xp.productoperations.redemption.domain;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowNavigation;", "", "Landroidx/appcompat/app/AppCompatActivity;", "p0", "", "p1", "", "p2", "", "FlutterError", "(Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/String;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface RedemptionFlowNavigation {
    void FlutterError(AppCompatActivity p0, String p1, int p2);

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 1;
        private static int FlutterError;

        public static /* synthetic */ void FlutterError$default(RedemptionFlowNavigation redemptionFlowNavigation, AppCompatActivity appCompatActivity, String str, int i, int i2, Object obj) {
            int i3 = 2 % 2;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToElectronicSignature");
            }
            int i4 = ColorUtils + 91;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0 ? (i2 & 2) != 0 : (i2 & 5) != 0) {
                str = "";
            }
            redemptionFlowNavigation.FlutterError(appCompatActivity, str, i);
            int i5 = FlutterError + 55;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
    }
}
