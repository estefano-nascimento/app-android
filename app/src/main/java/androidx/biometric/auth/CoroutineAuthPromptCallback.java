package androidx.biometric.auth;

import androidx.biometric.BiometricPrompt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Landroidx/biometric/auth/CoroutineAuthPromptCallback;", "Landroidx/biometric/auth/AuthPromptCallback;", "Landroidx/fragment/app/FragmentActivity;", "p0", "", "p1", "", "p2", "", "FlutterError", "(ILjava/lang/CharSequence;)V", "ColorUtilsCompanion", "()V", "Landroidx/biometric/BiometricPrompt$AuthenticationResult;", "IsEnabledMessageCompanion", "(Landroidx/biometric/BiometricPrompt$AuthenticationResult;)V", "Lkotlinx/coroutines/CancellableContinuation;", "IsEnabledMessage", "Lkotlinx/coroutines/CancellableContinuation;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CoroutineAuthPromptCallback extends AuthPromptCallback {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CancellableContinuation<BiometricPrompt.AuthenticationResult> ColorUtilsCompanion;

    @Override // androidx.biometric.auth.AuthPromptCallback
    public final void FlutterError(int i, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "");
        CancellableContinuation<BiometricPrompt.AuthenticationResult> cancellableContinuation = this.ColorUtilsCompanion;
        Result.Companion companion = Result.INSTANCE;
        cancellableContinuation.resumeWith(Result.m1872constructorimpl(ResultKt.createFailure(new AuthPromptErrorException(i, charSequence))));
    }

    @Override // androidx.biometric.auth.AuthPromptCallback
    public final void IsEnabledMessageCompanion(BiometricPrompt.AuthenticationResult authenticationResult) {
        Intrinsics.checkNotNullParameter(authenticationResult, "");
        CancellableContinuation<BiometricPrompt.AuthenticationResult> cancellableContinuation = this.ColorUtilsCompanion;
        Result.Companion companion = Result.INSTANCE;
        cancellableContinuation.resumeWith(Result.m1872constructorimpl(authenticationResult));
    }

    @Override // androidx.biometric.auth.AuthPromptCallback
    public final void ColorUtilsCompanion() {
        CancellableContinuation<BiometricPrompt.AuthenticationResult> cancellableContinuation = this.ColorUtilsCompanion;
        Result.Companion companion = Result.INSTANCE;
        cancellableContinuation.resumeWith(Result.m1872constructorimpl(ResultKt.createFailure(new AuthPromptFailureException())));
    }
}
