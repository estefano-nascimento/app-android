package org.koin.java;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0002\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "T", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {2, 2, 0})
final class KoinJavaComponent$inject$1<T> extends Lambda implements Function0<T> {
    final /* synthetic */ Qualifier $FlutterError;
    final /* synthetic */ Class $IsEnabledMessage;
    final /* synthetic */ Function0 $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function0
    public final T invoke() {
        return (T) KoinJavaComponent.IsEnabledMessageCompanion(this.$IsEnabledMessage, this.$FlutterError, this.$IsEnabledMessageCompanion);
    }
}
