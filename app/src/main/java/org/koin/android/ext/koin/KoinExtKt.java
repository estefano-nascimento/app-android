package org.koin.android.ext.koin;

import android.app.Application;
import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import org.koin.android.logger.AndroidLogger;
import org.koin.core.KoinApplication;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Definitions;
import org.koin.core.definition.Kind;
import org.koin.core.definition.Options;
import org.koin.core.error.DefinitionOverrideException;
import org.koin.core.logger.Level;
import org.koin.core.logger.Logger;
import org.koin.core.module.Module;
import org.koin.core.parameter.DefinitionParameters;
import org.koin.core.scope.Scope;
import org.koin.core.scope.ScopeDefinition;
import org.koin.dsl.ModuleKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lorg/koin/core/KoinApplication;", "Landroid/content/Context;", "p0", "IsEnabledMessageCompanion", "(Lorg/koin/core/KoinApplication;Landroid/content/Context;)Lorg/koin/core/KoinApplication;"}, k = 2, mv = {2, 2, 0})
public final class KoinExtKt {
    public static /* synthetic */ KoinApplication IsEnabledMessage(KoinApplication koinApplication) {
        Level level = Level.INFO;
        koinApplication.ColorUtilsCompanion.ColorUtils = new AndroidLogger(level);
        return koinApplication;
    }

    public static final KoinApplication IsEnabledMessageCompanion(KoinApplication koinApplication, final Context context) {
        Logger logger = koinApplication.ColorUtilsCompanion.ColorUtils;
        if (logger.IsEnabledMessageCompanion.compareTo(Level.INFO) <= 0) {
            koinApplication.ColorUtilsCompanion.ColorUtils.FlutterError(Level.INFO, "[init] declare Android Context");
        }
        if (context instanceof Application) {
            koinApplication.ColorUtilsCompanion.IsEnabledMessage(CollectionsKt.listOf(ModuleKt.ColorUtilsCompanion(new Function1<Module, Unit>() { // from class: org.koin.android.ext.koin.KoinExtKt$androidContext$1
                public final void ColorUtils(Module module) throws DefinitionOverrideException {
                    Function2<Scope, DefinitionParameters, Application> function2 = new Function2<Scope, DefinitionParameters, Application>() { // from class: org.koin.android.ext.koin.KoinExtKt$androidContext$1.1
                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                        public final Application invoke(Scope scope, DefinitionParameters definitionParameters) {
                            return (Application) context;
                        }

                        {
                            super(2);
                        }
                    };
                    Definitions definitions = Definitions.INSTANCE;
                    ScopeDefinition scopeDefinition = module.ColorUtilsCompanion;
                    Options optionsColorUtilsCompanion = module.ColorUtilsCompanion(false, false);
                    ScopeDefinition.ColorUtils(scopeDefinition, new BeanDefinition(scopeDefinition, Reflection.getOrCreateKotlinClass(Application.class), null, function2, Kind.Single, CollectionsKt.emptyList(), optionsColorUtilsCompanion, null, null, 384, null));
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Module module) throws DefinitionOverrideException {
                    ColorUtils(module);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            })));
        }
        koinApplication.ColorUtilsCompanion.IsEnabledMessage(CollectionsKt.listOf(ModuleKt.ColorUtilsCompanion(new Function1<Module, Unit>() { // from class: org.koin.android.ext.koin.KoinExtKt$androidContext$2
            public final void ColorUtilsCompanion(Module module) throws DefinitionOverrideException {
                Function2<Scope, DefinitionParameters, Context> function2 = new Function2<Scope, DefinitionParameters, Context>() { // from class: org.koin.android.ext.koin.KoinExtKt$androidContext$2.1
                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                    public final Context invoke(Scope scope, DefinitionParameters definitionParameters) {
                        return context;
                    }

                    {
                        super(2);
                    }
                };
                Definitions definitions = Definitions.INSTANCE;
                ScopeDefinition scopeDefinition = module.ColorUtilsCompanion;
                Options optionsColorUtilsCompanion = module.ColorUtilsCompanion(false, false);
                ScopeDefinition.ColorUtils(scopeDefinition, new BeanDefinition(scopeDefinition, Reflection.getOrCreateKotlinClass(Context.class), null, function2, Kind.Single, CollectionsKt.emptyList(), optionsColorUtilsCompanion, null, null, 384, null));
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Module module) throws DefinitionOverrideException {
                ColorUtilsCompanion(module);
                return Unit.INSTANCE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        })));
        return koinApplication;
    }
}
