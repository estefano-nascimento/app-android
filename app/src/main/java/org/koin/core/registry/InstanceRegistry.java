package org.koin.core.registry;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.koin.core.Koin;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.BeanDefinitionKt;
import org.koin.core.definition.Kind;
import org.koin.core.instance.FactoryInstanceFactory;
import org.koin.core.instance.InstanceContext;
import org.koin.core.instance.InstanceFactory;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.parameter.DefinitionParameters;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\nJ9\u0010\u0011\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000b2\n\u0010\u0003\u001a\u00060\fj\u0002`\r2\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0004\u0018\u0001`\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\b2\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010\u0005\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u0015\u001a\u00020\b2\n\u0010\u0003\u001a\u00060\fj\u0002`\r2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00172\u0006\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0019R@\u0010\u0015\u001a.\u0012\b\u0012\u00060\fj\u0002`\r\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00170\u001aj\u0016\u0012\b\u0012\u00060\fj\u0002`\r\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0017`\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0011\u0010\t\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\t\u0010 "}, d2 = {"Lorg/koin/core/registry/InstanceRegistry;", "", "Lorg/koin/core/Koin;", "p0", "Lorg/koin/core/scope/Scope;", "p1", "<init>", "(Lorg/koin/core/Koin;Lorg/koin/core/scope/Scope;)V", "", "ColorUtils", "()V", "T", "", "Lorg/koin/core/definition/IndexKey;", "Lkotlin/Function0;", "Lorg/koin/core/parameter/DefinitionParameters;", "Lorg/koin/core/parameter/ParametersDefinition;", "ColorUtilsCompanion", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lorg/koin/core/definition/BeanDefinition;", "", "IsEnabledMessageCompanion", "(Lorg/koin/core/definition/BeanDefinition;)V", "Lorg/koin/core/instance/InstanceFactory;", "p2", "(Ljava/lang/String;Lorg/koin/core/instance/InstanceFactory;Z)V", "Ljava/util/HashMap;", "Lkotlin/collections/IsEnabledMessage;", "FlutterError", "Ljava/util/HashMap;", "IsEnabledMessage", "Lorg/koin/core/Koin;", "Lorg/koin/core/scope/Scope;"}, k = 1, mv = {2, 2, 0})
public final class InstanceRegistry {
    public final Scope ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final HashMap<String, InstanceFactory<?>> IsEnabledMessageCompanion = new HashMap<>();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final Koin FlutterError;

    public InstanceRegistry(Koin koin, Scope scope) {
        this.FlutterError = koin;
        this.ColorUtils = scope;
    }

    private final void IsEnabledMessageCompanion(String p0, InstanceFactory<?> p1, boolean p2) {
        if (this.IsEnabledMessageCompanion.containsKey(p0) && !p2) {
            StringBuilder sb = new StringBuilder("InstanceRegistry already contains index '");
            sb.append(p0);
            sb.append('\'');
            throw new IllegalStateException(sb.toString().toString());
        }
        this.IsEnabledMessageCompanion.put(p0, p1);
    }

    public final <T> T ColorUtilsCompanion(String p0, Function0<DefinitionParameters> p1) {
        InstanceFactory<?> instanceFactory = this.IsEnabledMessageCompanion.get(p0);
        Object objIsEnabledMessageCompanion = instanceFactory != null ? instanceFactory.IsEnabledMessageCompanion(new InstanceContext(this.FlutterError, this.ColorUtils, p1)) : null;
        if (objIsEnabledMessageCompanion instanceof Object) {
            return (T) objIsEnabledMessageCompanion;
        }
        return null;
    }

    public final void ColorUtils() {
        Collection<InstanceFactory<?>> collectionValues = this.IsEnabledMessageCompanion.values();
        Intrinsics.checkExpressionValueIsNotNull(collectionValues, "");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((InstanceFactory) it.next()).ColorUtilsCompanion();
        }
        this.IsEnabledMessageCompanion.clear();
    }

    public final void IsEnabledMessageCompanion(BeanDefinition<?> beanDefinition) {
        SingleInstanceFactory singleInstanceFactory;
        boolean z = beanDefinition.ColorUtilsCompanion.IsEnabledMessage;
        Koin koin = this.FlutterError;
        int i = WhenMappings.$EnumSwitchMapping$0[beanDefinition.FlutterError.ordinal()];
        if (i == 1) {
            singleInstanceFactory = new SingleInstanceFactory(koin, beanDefinition);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            singleInstanceFactory = new FactoryInstanceFactory(koin, beanDefinition);
        }
        IsEnabledMessageCompanion(BeanDefinitionKt.IsEnabledMessageCompanion(beanDefinition.IsEnabledMessage, beanDefinition.WakelockPlusApi), singleInstanceFactory, z);
        Iterator<T> it = beanDefinition.WakelockPlusApiCompanion.iterator();
        while (it.hasNext()) {
            KClass kClass = (KClass) it.next();
            if (z) {
                IsEnabledMessageCompanion(BeanDefinitionKt.IsEnabledMessageCompanion(kClass, beanDefinition.WakelockPlusApi), singleInstanceFactory, true);
            } else {
                String strIsEnabledMessageCompanion = BeanDefinitionKt.IsEnabledMessageCompanion(kClass, beanDefinition.WakelockPlusApi);
                if (!this.IsEnabledMessageCompanion.containsKey(strIsEnabledMessageCompanion)) {
                    this.IsEnabledMessageCompanion.put(strIsEnabledMessageCompanion, singleInstanceFactory);
                }
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {2, 2, 0})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Kind.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[Kind.Single.ordinal()] = 1;
            iArr[Kind.Factory.ordinal()] = 2;
        }
    }
}
