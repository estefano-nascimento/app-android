package org.koin.experimental.builder;

import com.adobe.marketing.mobile.internal.CoreConstants;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.koin.core.logger.Level;
import org.koin.core.logger.Logger;
import org.koin.core.parameter.DefinitionParameters;
import org.koin.core.scope.Scope;
import org.koin.core.time.MeasureKt;
import org.koin.ext.KClassExtKt;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000\"\n\b\u0001\u0010\u0002\u0018\u0001*\u00028\u0000*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", CoreConstants.Wrapper.Type.REACT_NATIVE, "T", "Lorg/koin/core/scope/Scope;", "Lorg/koin/core/parameter/DefinitionParameters;", "p0", "IsEnabledMessageCompanion", "(Lorg/koin/core/scope/Scope;Lorg/koin/core/parameter/DefinitionParameters;)Ljava/lang/Object;"}, k = 3, mv = {2, 2, 0})
public final class ScopeSetExtKt$factoryBy$1<R> extends Lambda implements Function2<Scope, DefinitionParameters, R> {
    public static final ScopeSetExtKt$factoryBy$1 ColorUtilsCompanion = new ScopeSetExtKt$factoryBy$1();

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
    public final R invoke(Scope scope, DefinitionParameters definitionParameters) {
        Object[] objArrIsEnabledMessageCompanion;
        R r;
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (scope.IsEnabledMessage.ColorUtils.IsEnabledMessageCompanion == Level.DEBUG) {
            Logger logger = scope.IsEnabledMessage.ColorUtils;
            StringBuilder sb = new StringBuilder("!- creating class:");
            sb.append(KClassExtKt.FlutterError(orCreateKotlinClass));
            logger.FlutterError(Level.DEBUG, sb.toString());
        }
        Constructor<?>[] constructors = JvmClassMappingKt.getJavaClass(orCreateKotlinClass).getConstructors();
        Intrinsics.checkExpressionValueIsNotNull(constructors, "");
        Constructor constructor = (Constructor) ArraysKt.firstOrNull(constructors);
        if (constructor == null) {
            StringBuilder sb2 = new StringBuilder("No constructor found for class '");
            sb2.append(KClassExtKt.FlutterError(orCreateKotlinClass));
            sb2.append('\'');
            throw new IllegalStateException(sb2.toString().toString());
        }
        if (scope.IsEnabledMessage.ColorUtils.IsEnabledMessageCompanion == Level.DEBUG) {
            Pair pairColorUtilsCompanion = MeasureKt.ColorUtilsCompanion(new InstanceBuilderKt$create$args$1(scope, constructor));
            objArrIsEnabledMessageCompanion = (Object[]) pairColorUtilsCompanion.component1();
            double dDoubleValue = ((Number) pairColorUtilsCompanion.component2()).doubleValue();
            Logger logger2 = scope.IsEnabledMessage.ColorUtils;
            StringBuilder sb3 = new StringBuilder("!- got arguments in ");
            sb3.append(dDoubleValue);
            sb3.append(" ms");
            logger2.FlutterError(Level.DEBUG, sb3.toString());
        } else {
            objArrIsEnabledMessageCompanion = InstanceBuilderKt.IsEnabledMessageCompanion(constructor, scope);
        }
        if (scope.IsEnabledMessage.ColorUtils.IsEnabledMessageCompanion == Level.DEBUG) {
            Pair pairColorUtilsCompanion2 = MeasureKt.ColorUtilsCompanion(new InstanceBuilderKt$create$1(objArrIsEnabledMessageCompanion, constructor));
            r = (R) pairColorUtilsCompanion2.component1();
            double dDoubleValue2 = ((Number) pairColorUtilsCompanion2.component2()).doubleValue();
            Logger logger3 = scope.IsEnabledMessage.ColorUtils;
            StringBuilder sb4 = new StringBuilder("!- created instance in ");
            sb4.append(dDoubleValue2);
            sb4.append(" ms");
            logger3.FlutterError(Level.DEBUG, sb4.toString());
        } else {
            r = (R) InstanceBuilderKt.IsEnabledMessage(objArrIsEnabledMessageCompanion, constructor);
        }
        Intrinsics.reifiedOperationMarker(1, "T");
        Intrinsics.reifiedOperationMarker(1, CoreConstants.Wrapper.Type.REACT_NATIVE);
        return r;
    }

    public ScopeSetExtKt$factoryBy$1() {
        super(2);
    }
}
