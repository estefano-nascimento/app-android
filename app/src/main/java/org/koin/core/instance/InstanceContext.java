package org.koin.core.instance;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.koin.core.Koin;
import org.koin.core.parameter.DefinitionParameters;
import org.koin.core.parameter.DefinitionParametersKt;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0004\u0018\u0001`\b¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0004\u0018\u0001`\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00078\u0007¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00048\u0007¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lorg/koin/core/instance/InstanceContext;", "", "Lorg/koin/core/Koin;", "p0", "Lorg/koin/core/scope/Scope;", "p1", "Lkotlin/Function0;", "Lorg/koin/core/parameter/DefinitionParameters;", "Lorg/koin/core/parameter/ParametersDefinition;", "p2", "<init>", "(Lorg/koin/core/Koin;Lorg/koin/core/scope/Scope;Lkotlin/jvm/functions/Function0;)V", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function0;", "ColorUtilsCompanion", "Lorg/koin/core/Koin;", "ColorUtils", "Lorg/koin/core/parameter/DefinitionParameters;", "FlutterError", "Lorg/koin/core/scope/Scope;", "IsEnabledMessage"}, k = 1, mv = {2, 2, 0})
public final class InstanceContext {
    final DefinitionParameters ColorUtils;
    private final Koin ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final Scope IsEnabledMessage;
    private final Function0<DefinitionParameters> IsEnabledMessageCompanion;

    public InstanceContext(Koin koin, Scope scope, Function0<DefinitionParameters> function0) {
        DefinitionParameters definitionParametersInvoke;
        this.ColorUtilsCompanion = koin;
        this.IsEnabledMessage = scope;
        this.IsEnabledMessageCompanion = function0;
        this.ColorUtils = (function0 == null || (definitionParametersInvoke = function0.invoke()) == null) ? DefinitionParametersKt.IsEnabledMessage() : definitionParametersInvoke;
    }

    public /* synthetic */ InstanceContext(Koin koin, Scope scope, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(koin, scope, (i & 4) != 0 ? null : function0);
    }
}
