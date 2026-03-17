package org.koin.core.scope;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import org.koin.core.parameter.DefinitionParameters;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0001\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"T", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {2, 2, 0})
public final class Scope$injectOrNull$1<T> extends Lambda implements Function0<T> {
    final /* synthetic */ Qualifier $ColorUtils;
    final /* synthetic */ Function0 $ColorUtilsCompanion;
    final /* synthetic */ Scope IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function0
    public final T invoke() {
        Scope scope = this.IsEnabledMessage;
        Qualifier qualifier = this.$ColorUtils;
        Function0<DefinitionParameters> function0 = this.$ColorUtilsCompanion;
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) scope.ColorUtilsCompanion(Reflection.getOrCreateKotlinClass(Object.class), qualifier, function0);
    }
}
