package org.koin.core.scope;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.koin.core.parameter.DefinitionParameters;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Lorg/koin/core/scope/Scope;", "Lorg/koin/core/parameter/DefinitionParameters;", "p0", "IsEnabledMessageCompanion", "(Lorg/koin/core/scope/Scope;Lorg/koin/core/parameter/DefinitionParameters;)Ljava/lang/Object;"}, k = 3, mv = {2, 2, 0})
public final class ScopeDefinition$saveNewDefinition$beanDefinition$1<T> extends Lambda implements Function2<Scope, DefinitionParameters, T> {
    final /* synthetic */ Object $IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
    public final T invoke(Scope scope, DefinitionParameters definitionParameters) {
        return (T) this.$IsEnabledMessage;
    }
}
