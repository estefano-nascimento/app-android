package org.koin.core;

import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.koin.core.logger.Level;
import org.koin.core.logger.Logger;
import org.koin.core.module.Module;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.ScopeDefinition;
import org.koin.core.time.MeasureKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0007\u001a\u00020\t8\u0007¢\u0006\u0006\n\u0004\b\u0007\u0010\n"}, d2 = {"Lorg/koin/core/KoinApplication;", "", "<init>", "()V", "", "Lorg/koin/core/module/Module;", "p0", "ColorUtilsCompanion", "(Ljava/util/List;)Lorg/koin/core/KoinApplication;", "Lorg/koin/core/Koin;", "Lorg/koin/core/Koin;", "Companion"}, k = 1, mv = {2, 2, 0})
public final class KoinApplication {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public final Koin ColorUtilsCompanion;

    private KoinApplication() {
        this.ColorUtilsCompanion = new Koin();
    }

    public /* synthetic */ KoinApplication(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lorg/koin/core/KoinApplication$Companion;", "", "<init>", "()V", "Lorg/koin/core/KoinApplication;", "FlutterError", "()Lorg/koin/core/KoinApplication;"}, k = 1, mv = {2, 2, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static KoinApplication FlutterError() {
            KoinApplication koinApplication = new KoinApplication(null);
            ScopeRegistry scopeRegistry = koinApplication.ColorUtilsCompanion.IsEnabledMessage;
            ScopeDefinition.Companion companion = ScopeDefinition.INSTANCE;
            ScopeDefinition scopeDefinition = new ScopeDefinition(ScopeDefinition.Companion.FlutterError(), true, null, 4, null);
            HashMap<String, ScopeDefinition> map = scopeRegistry.IsEnabledMessage;
            ScopeDefinition.Companion companion2 = ScopeDefinition.INSTANCE;
            map.put(ScopeDefinition.Companion.FlutterError().ColorUtilsCompanion, scopeDefinition);
            scopeRegistry.ColorUtilsCompanion = scopeDefinition;
            return koinApplication;
        }
    }

    public final KoinApplication ColorUtilsCompanion(final List<Module> p0) {
        Logger logger = this.ColorUtilsCompanion.ColorUtils;
        if (logger.IsEnabledMessageCompanion.compareTo(Level.INFO) <= 0) {
            double dFlutterError = MeasureKt.FlutterError(new Function0<Unit>() { // from class: org.koin.core.KoinApplication$modules$duration$1
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    ColorUtilsCompanion();
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion() {
                    this.FlutterError.ColorUtilsCompanion.IsEnabledMessage(p0);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            });
            int iColorUtilsCompanion = this.ColorUtilsCompanion.IsEnabledMessage.ColorUtilsCompanion();
            Logger logger2 = this.ColorUtilsCompanion.ColorUtils;
            StringBuilder sb = new StringBuilder("loaded ");
            sb.append(iColorUtilsCompanion);
            sb.append(" definitions - ");
            sb.append(dFlutterError);
            sb.append(" ms");
            logger2.FlutterError(Level.INFO, sb.toString());
        } else {
            this.ColorUtilsCompanion.IsEnabledMessage(p0);
        }
        Logger logger3 = this.ColorUtilsCompanion.ColorUtils;
        if (logger3.IsEnabledMessageCompanion.compareTo(Level.INFO) <= 0) {
            double dFlutterError2 = MeasureKt.FlutterError(new Function0<Unit>() { // from class: org.koin.core.KoinApplication$modules$duration$2
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    IsEnabledMessageCompanion();
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion() {
                    this.FlutterError.ColorUtilsCompanion.IsEnabledMessage();
                }

                {
                    super(0);
                }
            });
            Logger logger4 = this.ColorUtilsCompanion.ColorUtils;
            StringBuilder sb2 = new StringBuilder("create context - ");
            sb2.append(dFlutterError2);
            sb2.append(" ms");
            logger4.FlutterError(Level.INFO, sb2.toString());
        } else {
            this.ColorUtilsCompanion.IsEnabledMessage();
        }
        return this;
    }
}
