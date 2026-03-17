package androidx.biometric.auth;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "", "IsEnabledMessageCompanion", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class Class2BiometricOrCredentialAuthExtensionsKt$authenticate$2$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ AuthPrompt $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        IsEnabledMessageCompanion(th);
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessageCompanion(Throwable th) {
        this.$IsEnabledMessageCompanion.IsEnabledMessageCompanion();
    }
}
