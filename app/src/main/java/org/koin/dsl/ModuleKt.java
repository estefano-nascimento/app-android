package org.koin.dsl;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.koin.core.module.Module;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000*,\u0010\u0004\"\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u00032\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003"}, d2 = {"Lkotlin/Function1;", "Lorg/koin/core/module/Module;", "", "Lkotlin/ExtensionFunctionType;", "ModuleDeclaration"}, k = 2, mv = {2, 2, 0})
public final class ModuleKt {
    public static /* synthetic */ Module ColorUtilsCompanion(Function1 function1) {
        Module module = new Module(false, false);
        function1.invoke(module);
        return module;
    }
}
