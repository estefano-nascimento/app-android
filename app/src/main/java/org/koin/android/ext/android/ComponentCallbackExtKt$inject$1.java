package org.koin.android.ext.android;

import android.content.ComponentCallbacks;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import org.koin.core.parameter.DefinitionParameters;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0002\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "T", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {2, 2, 0})
public final class ComponentCallbackExtKt$inject$1<T> extends Lambda implements Function0<T> {
    final /* synthetic */ Function0 $ColorUtils;
    final /* synthetic */ ComponentCallbacks $FlutterError;
    final /* synthetic */ Qualifier $IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function0
    public final T invoke() {
        ComponentCallbacks componentCallbacks = this.$FlutterError;
        Qualifier qualifier = this.$IsEnabledMessage;
        Function0<DefinitionParameters> function0 = this.$ColorUtils;
        Scope scope = ComponentCallbackExtKt.ColorUtils(componentCallbacks).IsEnabledMessage.IsEnabledMessageCompanion;
        if (scope != null) {
            Intrinsics.reifiedOperationMarker(4, "T");
            return (T) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Object.class), qualifier, function0);
        }
        throw new IllegalStateException("No root scoped initialized".toString());
    }
}
