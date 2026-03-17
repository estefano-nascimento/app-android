package androidx.biometric.auth;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/biometric/auth/AuthPromptErrorException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "p0", "", "p1", "<init>", "(ILjava/lang/CharSequence;)V", "FlutterError", "I", "IsEnabledMessage", "Ljava/lang/CharSequence;", "ColorUtils"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AuthPromptErrorException extends Exception {
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CharSequence ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthPromptErrorException(int i, CharSequence charSequence) {
        super(charSequence.toString());
        Intrinsics.checkNotNullParameter(charSequence, "");
        this.FlutterError = i;
        this.ColorUtils = charSequence;
    }
}
