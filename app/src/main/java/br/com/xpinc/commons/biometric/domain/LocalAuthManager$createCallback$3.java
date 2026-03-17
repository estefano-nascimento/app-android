package br.com.xpinc.commons.biometric.domain;

import android.content.SharedPreferences;
import androidx.biometric.BiometricPrompt;
import br.com.xpinc.commons.biometric.model.AuthenticateParameters;
import br.com.xpinc.commons.biometric.model.AuthenticateResult;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\r\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0005\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/commons/biometric/domain/LocalAuthManager$createCallback$3;", "Landroidx/biometric/BiometricPrompt$AuthenticationCallback;", "Landroidx/biometric/BiometricPrompt$AuthenticationResult;", "p0", "", "FlutterError", "(Landroidx/biometric/BiometricPrompt$AuthenticationResult;)V", "", "", "p1", "(ILjava/lang/CharSequence;)V", "ColorUtils", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LocalAuthManager$createCallback$3 extends BiometricPrompt.AuthenticationCallback {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    final /* synthetic */ Function1<AuthenticateResult, Unit> ColorUtils;
    final /* synthetic */ AuthenticateParameters ColorUtilsCompanion;
    final /* synthetic */ Function1<String, Unit> FlutterError;
    final /* synthetic */ LocalAuthManager IsEnabledMessage;
    final /* synthetic */ Function1<String, Unit> IsEnabledMessageCompanion;

    @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
    public final void FlutterError(BiometricPrompt.AuthenticationResult p0) throws NoSuchAlgorithmException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String strIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion();
        HashMap map = new HashMap();
        LocalAuthManager localAuthManager = this.IsEnabledMessage;
        LocalAuthManager.IsEnabledMessage(localAuthManager, LocalAuthManager.IsEnabledMessageCompanion(localAuthManager).getString("biometric_hash", ""));
        List<String> restore = this.ColorUtilsCompanion.getRestore();
        LocalAuthManager localAuthManager2 = this.IsEnabledMessage;
        for (String str : restore) {
            int i2 = Messages_gKt + 7;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            String string = LocalAuthManager.IsEnabledMessageCompanion(localAuthManager2).getString(str, null);
            if (string != null) {
                int i4 = ToggleMessage + 71;
                Messages_gKt = i4 % 128;
                int i5 = i4 % 2;
                map.put(str, string);
            }
        }
        if (!Intrinsics.areEqual(strIsEnabledMessageCompanion, LocalAuthManager.FlutterError(this.IsEnabledMessage))) {
            SharedPreferences.Editor editorEdit = LocalAuthManager.IsEnabledMessageCompanion(this.IsEnabledMessage).edit();
            Intrinsics.checkExpressionValueIsNotNull(editorEdit, "");
            editorEdit.clear();
            editorEdit.apply();
        }
        this.ColorUtils.invoke(new AuthenticateResult(true, map));
    }

    @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
    public final void FlutterError(int p0, CharSequence p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Function1<String, Unit> function1 = this.FlutterError;
        String strFlutterError = Errors.FlutterError.FlutterError();
        StringBuilder sb = new StringBuilder();
        sb.append(p0);
        sb.append(", ");
        sb.append((Object) p1);
        sb.append(", ");
        sb.append(strFlutterError);
        function1.invoke(sb.toString());
        int i2 = ToggleMessage + 57;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
    public final void ColorUtils() {
        int i = 2 % 2;
        Function1<String, Unit> function1 = this.IsEnabledMessageCompanion;
        String strFlutterError = Errors.FlutterError.FlutterError();
        StringBuilder sb = new StringBuilder("Authentication Failed, ");
        sb.append(strFlutterError);
        function1.invoke(sb.toString());
        int i2 = Messages_gKt + 57;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }
}
