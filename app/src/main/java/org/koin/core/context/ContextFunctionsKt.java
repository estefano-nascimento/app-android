package org.koin.core.context;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.koin.core.KoinApplication;
import org.koin.core.logger.Level;
import org.koin.core.logger.Logger;
import org.koin.core.module.Module;
import org.koin.core.time.MeasureKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004\u001a\u0018\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007\u001a-\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u001b\u0010\u000b\u001a\u0017\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\fj\u0002`\r¢\u0006\u0002\b\u000e\u001a\u0006\u0010\u000f\u001a\u00020\u0001\u001a\u0014\u0010\u0010\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u001a\u000e\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u0011"}, d2 = {"loadKoinModules", "", "modules", "", "Lorg/koin/core/module/Module;", "module", "startKoin", "Lorg/koin/core/KoinApplication;", "koinContext", "Lorg/koin/core/context/KoinContext;", "koinApplication", "appDeclaration", "Lkotlin/Function1;", "Lorg/koin/dsl/KoinAppDeclaration;", "Lkotlin/ExtensionFunctionType;", "stopKoin", "unloadKoinModules", "koin-core"}, k = 2, mv = {1, 1, 16})
public final class ContextFunctionsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static KoinApplication IsEnabledMessageCompanion(KoinContext koinContext, Function1<? super KoinApplication, Unit> function1) {
        synchronized (KoinContextHandler.INSTANCE) {
            if (KoinContextHandler.FlutterError != null) {
                throw new IllegalStateException("A KoinContext is already started".toString());
            }
            KoinContextHandler.FlutterError = koinContext;
            Unit unit = Unit.INSTANCE;
        }
        KoinApplication.Companion companion = KoinApplication.INSTANCE;
        final KoinApplication koinApplicationFlutterError = KoinApplication.Companion.FlutterError();
        KoinContextHandler koinContextHandler = KoinContextHandler.INSTANCE;
        KoinContextHandler.FlutterError().FlutterError(koinApplicationFlutterError);
        function1.invoke(koinApplicationFlutterError);
        Logger logger = koinApplicationFlutterError.ColorUtilsCompanion.ColorUtils;
        if (logger.IsEnabledMessageCompanion.compareTo(Level.DEBUG) <= 0) {
            double dFlutterError = MeasureKt.FlutterError(new Function0<Unit>() { // from class: org.koin.core.KoinApplication$createEagerInstances$duration$1
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    ColorUtilsCompanion();
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion() {
                    koinApplicationFlutterError.ColorUtilsCompanion.IsEnabledMessageCompanion();
                }

                {
                    super(0);
                }
            });
            Logger logger2 = koinApplicationFlutterError.ColorUtilsCompanion.ColorUtils;
            StringBuilder sb = new StringBuilder("instances started in ");
            sb.append(dFlutterError);
            sb.append(" ms");
            logger2.FlutterError(Level.DEBUG, sb.toString());
        } else {
            koinApplicationFlutterError.ColorUtilsCompanion.IsEnabledMessageCompanion();
        }
        return koinApplicationFlutterError;
    }

    public static final void ColorUtilsCompanion(Module module) {
        KoinContextHandler koinContextHandler = KoinContextHandler.INSTANCE;
        KoinContextHandler.FlutterError().ColorUtils().IsEnabledMessage(CollectionsKt.listOf(module));
    }

    public static final void ColorUtils(Module module) {
        KoinContextHandler koinContextHandler = KoinContextHandler.INSTANCE;
        KoinContextHandler.FlutterError().ColorUtils().FlutterError(CollectionsKt.listOf(module));
    }
}
