package org.koin.core;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.instance.InstanceContext;
import org.koin.core.instance.InstanceFactory;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.logger.EmptyLogger;
import org.koin.core.logger.Logger;
import org.koin.core.module.Module;
import org.koin.core.parameter.DefinitionParameters;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.registry.InstanceRegistry;
import org.koin.core.registry.PropertyRegistry;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.core.scope.ScopeDefinition;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J?\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0018\u00010\fj\u0004\u0018\u0001`\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0006\u0010\u0014J\u001b\u0010\u0010\u001a\u00020\u00152\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0010\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00178\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018R!\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u001aj\b\u0012\u0004\u0012\u00020\u0013`\u001b8\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR\u0011\u0010\u0005\u001a\u00020\u001e8\u0006¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0011\u0010\u0006\u001a\u00020 8\u0007¢\u0006\u0006\n\u0004\b\u0019\u0010!"}, d2 = {"Lorg/koin/core/Koin;", "", "<init>", "()V", "", "IsEnabledMessageCompanion", "IsEnabledMessage", "T", "Lkotlin/reflect/KClass;", "p0", "Lorg/koin/core/qualifier/Qualifier;", "p1", "Lkotlin/Function0;", "Lorg/koin/core/parameter/DefinitionParameters;", "Lorg/koin/core/parameter/ParametersDefinition;", "p2", "FlutterError", "(Lkotlin/reflect/KClass;Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "", "Lorg/koin/core/module/Module;", "(Ljava/util/List;)V", "", "(Ljava/util/List;)Z", "Lorg/koin/core/logger/Logger;", "Lorg/koin/core/logger/Logger;", "ColorUtils", "Ljava/util/HashSet;", "Lkotlin/collections/ColorUtils;", "Ljava/util/HashSet;", "ColorUtilsCompanion", "Lorg/koin/core/registry/PropertyRegistry;", "Lorg/koin/core/registry/PropertyRegistry;", "Lorg/koin/core/registry/ScopeRegistry;", "Lorg/koin/core/registry/ScopeRegistry;"}, k = 1, mv = {2, 2, 0})
public final class Koin {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final ScopeRegistry IsEnabledMessage = new ScopeRegistry(this);
    public final PropertyRegistry IsEnabledMessageCompanion = new PropertyRegistry(this);

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public Logger ColorUtils = new EmptyLogger();

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final HashSet<Module> ColorUtilsCompanion = new HashSet<>();

    public final <T> T FlutterError(KClass<?> p0, Qualifier p1, Function0<DefinitionParameters> p2) {
        Scope scope = this.IsEnabledMessage.IsEnabledMessageCompanion;
        if (scope != null) {
            return (T) scope.ColorUtils(p0, p1, p2);
        }
        throw new IllegalStateException("No root scoped initialized".toString());
    }

    public final void IsEnabledMessageCompanion() {
        if (this.IsEnabledMessage.IsEnabledMessageCompanion == null) {
            ScopeRegistry scopeRegistry = this.IsEnabledMessage;
            if (scopeRegistry.IsEnabledMessageCompanion == null) {
                ScopeDefinition.Companion companion = ScopeDefinition.INSTANCE;
                scopeRegistry.IsEnabledMessageCompanion = scopeRegistry.ColorUtils("-Root-", ScopeDefinition.Companion.FlutterError(), null);
            }
        }
        Scope scope = this.IsEnabledMessage.IsEnabledMessageCompanion;
        if (scope == null) {
            throw new IllegalStateException("No root scoped initialized".toString());
        }
        if (scope.ToggleMessageCompanion.ColorUtilsCompanion) {
            InstanceRegistry instanceRegistry = scope.FlutterError;
            Collection<InstanceFactory<?>> collectionValues = instanceRegistry.IsEnabledMessageCompanion.values();
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (obj instanceof SingleInstanceFactory) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (((SingleInstanceFactory) obj2).FlutterError.ColorUtilsCompanion.ColorUtilsCompanion) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((SingleInstanceFactory) it.next()).IsEnabledMessageCompanion(new InstanceContext(instanceRegistry.FlutterError, instanceRegistry.ColorUtils, null, 4, null));
            }
        }
    }

    public final void IsEnabledMessage(List<Module> p0) {
        synchronized (this) {
            this.ColorUtilsCompanion.addAll(p0);
            this.IsEnabledMessage.FlutterError(p0);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean FlutterError(List<Module> p0) {
        boolean zRemoveAll;
        Object next;
        synchronized (this) {
            ScopeRegistry scopeRegistry = this.IsEnabledMessage;
            for (Module module : p0) {
                for (ScopeDefinition scopeDefinition : CollectionsKt.plus((Collection<? extends ScopeDefinition>) module.IsEnabledMessageCompanion, module.ColorUtilsCompanion)) {
                    Collection<Scope> collectionValues = scopeRegistry.FlutterError.values();
                    Intrinsics.checkExpressionValueIsNotNull(collectionValues, "");
                    ArrayList<Scope> arrayList = new ArrayList();
                    for (Object obj : collectionValues) {
                        if (Intrinsics.areEqual(((Scope) obj).ToggleMessageCompanion, scopeDefinition)) {
                            arrayList.add(obj);
                        }
                    }
                    for (Scope scope : arrayList) {
                        Iterator<T> it = scopeDefinition.IsEnabledMessageCompanion.iterator();
                        while (it.hasNext()) {
                            BeanDefinition beanDefinition = (BeanDefinition) it.next();
                            InstanceRegistry instanceRegistry = scope.FlutterError;
                            HashMap<String, InstanceFactory<?>> map = instanceRegistry.IsEnabledMessageCompanion;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry<String, InstanceFactory<?>> entry : map.entrySet()) {
                                if (Intrinsics.areEqual(entry.getValue().FlutterError, beanDefinition)) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
                            Iterator it2 = linkedHashMap.entrySet().iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((String) ((Map.Entry) it2.next()).getKey());
                            }
                            Iterator it3 = arrayList2.iterator();
                            while (it3.hasNext()) {
                                instanceRegistry.IsEnabledMessageCompanion.remove((String) it3.next());
                            }
                        }
                    }
                    Collection<ScopeDefinition> collectionValues2 = scopeRegistry.IsEnabledMessage.values();
                    Intrinsics.checkExpressionValueIsNotNull(collectionValues2, "");
                    Iterator<T> it4 = collectionValues2.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it4.next();
                        if (Intrinsics.areEqual((ScopeDefinition) next, scopeDefinition)) {
                            break;
                        }
                    }
                    ScopeDefinition scopeDefinition2 = (ScopeDefinition) next;
                    if (scopeDefinition2 != null) {
                        Iterator<T> it5 = scopeDefinition.IsEnabledMessageCompanion.iterator();
                        while (it5.hasNext()) {
                            scopeDefinition2.IsEnabledMessageCompanion.remove((BeanDefinition) it5.next());
                        }
                    }
                }
                module.IsEnabledMessage = false;
            }
            zRemoveAll = this.ColorUtilsCompanion.removeAll(p0);
        }
        return zRemoveAll;
    }

    public final void IsEnabledMessage() {
        ScopeRegistry scopeRegistry = this.IsEnabledMessage;
        if (scopeRegistry.IsEnabledMessageCompanion == null) {
            ScopeDefinition.Companion companion = ScopeDefinition.INSTANCE;
            scopeRegistry.IsEnabledMessageCompanion = scopeRegistry.ColorUtils("-Root-", ScopeDefinition.Companion.FlutterError(), null);
        }
    }
}
