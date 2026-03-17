package org.koin.core.registry;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.Koin;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.error.DefinitionOverrideException;
import org.koin.core.error.NoScopeDefFoundException;
import org.koin.core.error.ScopeAlreadyCreatedException;
import org.koin.core.logger.Level;
import org.koin.core.logger.Logger;
import org.koin.core.module.Module;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.core.scope.ScopeDefinition;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\u00020\u000b2\n\u0010\u0003\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000f\u001a\u00020\u000b2\n\u0010\u0003\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\t\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\f\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\f\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00112\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00130\u0016H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0014\u001a\u00020\u0019¢\u0006\u0004\b\u0014\u0010\u001aR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001bR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR8\u0010\u001c\u001a&\u0012\b\u0012\u00060\u0006j\u0002` \u0012\u0004\u0012\u00020\u000e0\u001fj\u0012\u0012\b\u0012\u00060\u0006j\u0002` \u0012\u0004\u0012\u00020\u000e`!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\"R8\u0010\u0017\u001a&\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\u0004\u0012\u00020\u000b0\u001fj\u0012\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\u0004\u0012\u00020\u000b`!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\""}, d2 = {"Lorg/koin/core/registry/ScopeRegistry;", "", "Lorg/koin/core/Koin;", "p0", "<init>", "(Lorg/koin/core/Koin;)V", "", "Lorg/koin/core/scope/ScopeID;", "Lorg/koin/core/qualifier/Qualifier;", "p1", "p2", "Lorg/koin/core/scope/Scope;", "ColorUtils", "(Ljava/lang/String;Lorg/koin/core/qualifier/Qualifier;Ljava/lang/Object;)Lorg/koin/core/scope/Scope;", "Lorg/koin/core/scope/ScopeDefinition;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Lorg/koin/core/scope/ScopeDefinition;Ljava/lang/Object;)Lorg/koin/core/scope/Scope;", "", "(Lorg/koin/core/scope/ScopeDefinition;)V", "Lorg/koin/core/module/Module;", "ColorUtilsCompanion", "(Lorg/koin/core/module/Module;)V", "", "FlutterError", "(Ljava/lang/Iterable;)V", "", "()I", "Lorg/koin/core/Koin;", "IsEnabledMessage", "Lorg/koin/core/scope/Scope;", "Lorg/koin/core/scope/ScopeDefinition;", "Ljava/util/HashMap;", "Lorg/koin/core/qualifier/QualifierValue;", "Lkotlin/collections/IsEnabledMessage;", "Ljava/util/HashMap;"}, k = 1, mv = {2, 2, 0})
public final class ScopeRegistry {
    private final Koin ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final HashMap<String, ScopeDefinition> IsEnabledMessage = new HashMap<>();
    public final HashMap<String, Scope> FlutterError = new HashMap<>();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public Scope IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public ScopeDefinition ColorUtilsCompanion;

    public ScopeRegistry(Koin koin) {
        this.ColorUtils = koin;
    }

    public final int ColorUtilsCompanion() {
        Collection<ScopeDefinition> collectionValues = this.IsEnabledMessage.values();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectionValues, 10));
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((ScopeDefinition) it.next()).IsEnabledMessageCompanion.size()));
        }
        return CollectionsKt.sumOfInt(arrayList);
    }

    public final Scope ColorUtils(String p0, Qualifier p1, Object p2) throws ScopeAlreadyCreatedException, NoScopeDefFoundException {
        if (this.FlutterError.containsKey(p0)) {
            StringBuilder sb = new StringBuilder("Scope with id '");
            sb.append(p0);
            sb.append("' is already created");
            throw new ScopeAlreadyCreatedException(sb.toString());
        }
        ScopeDefinition scopeDefinition = this.IsEnabledMessage.get(p1.getColorUtilsCompanion());
        if (scopeDefinition != null) {
            Scope scopeIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0, scopeDefinition, p2);
            this.FlutterError.put(p0, scopeIsEnabledMessageCompanion);
            return scopeIsEnabledMessageCompanion;
        }
        StringBuilder sb2 = new StringBuilder("No Scope Definition found for qualifer '");
        sb2.append(p1.getColorUtilsCompanion());
        sb2.append('\'');
        throw new NoScopeDefFoundException(sb2.toString());
    }

    private final Scope IsEnabledMessageCompanion(String p0, ScopeDefinition p1, Object p2) {
        List listEmptyList;
        Scope scope = new Scope(p0, p1, this.ColorUtils, p2);
        Scope scope2 = this.IsEnabledMessageCompanion;
        if (scope2 == null || (listEmptyList = CollectionsKt.listOf(scope2)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        InstanceRegistry instanceRegistry = scope.FlutterError;
        for (BeanDefinition<?> beanDefinition : scope.ToggleMessageCompanion.IsEnabledMessageCompanion) {
            if (instanceRegistry.FlutterError.ColorUtils.IsEnabledMessageCompanion.compareTo(Level.DEBUG) <= 0) {
                if (instanceRegistry.ColorUtils.ToggleMessageCompanion.ColorUtilsCompanion) {
                    Logger logger = instanceRegistry.FlutterError.ColorUtils;
                    StringBuilder sb = new StringBuilder("- ");
                    sb.append(beanDefinition);
                    logger.FlutterError(Level.DEBUG, sb.toString());
                } else {
                    Logger logger2 = instanceRegistry.FlutterError.ColorUtils;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(instanceRegistry.ColorUtils);
                    sb2.append(" -> ");
                    sb2.append(beanDefinition);
                    logger2.FlutterError(Level.DEBUG, sb2.toString());
                }
            }
            instanceRegistry.IsEnabledMessageCompanion(beanDefinition);
        }
        scope.IsEnabledMessageCompanion.addAll(listEmptyList);
        return scope;
    }

    public final void FlutterError(Iterable<Module> p0) throws DefinitionOverrideException {
        for (Module module : p0) {
            if (!module.IsEnabledMessage) {
                ColorUtilsCompanion(module);
                module.IsEnabledMessage = true;
            } else {
                Logger logger = this.ColorUtils.ColorUtils;
                StringBuilder sb = new StringBuilder("module '");
                sb.append(module);
                sb.append("' already loaded!");
                logger.FlutterError(Level.ERROR, sb.toString());
            }
        }
    }

    private final void ColorUtils(ScopeDefinition p0) throws DefinitionOverrideException {
        if (!this.IsEnabledMessage.containsKey(p0.FlutterError.getColorUtilsCompanion())) {
            HashMap<String, ScopeDefinition> map = this.IsEnabledMessage;
            String colorUtilsCompanion = p0.FlutterError.getColorUtilsCompanion();
            ScopeDefinition scopeDefinition = new ScopeDefinition(p0.FlutterError, p0.ColorUtilsCompanion, new HashSet());
            scopeDefinition.IsEnabledMessageCompanion.addAll(p0.IsEnabledMessageCompanion);
            map.put(colorUtilsCompanion, scopeDefinition);
        } else {
            ScopeDefinition scopeDefinition2 = this.IsEnabledMessage.get(p0.FlutterError.getColorUtilsCompanion());
            if (scopeDefinition2 == null) {
                StringBuilder sb = new StringBuilder("Scope definition '");
                sb.append(p0);
                sb.append("' not found in ");
                sb.append(this.IsEnabledMessage);
                throw new IllegalStateException(sb.toString().toString());
            }
            Iterator<T> it = p0.IsEnabledMessageCompanion.iterator();
            while (it.hasNext()) {
                ScopeDefinition.ColorUtils(scopeDefinition2, (BeanDefinition) it.next());
            }
        }
        Collection<Scope> collectionValues = this.FlutterError.values();
        Intrinsics.checkExpressionValueIsNotNull(collectionValues, "");
        ArrayList<Scope> arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (Intrinsics.areEqual(((Scope) obj).ToggleMessageCompanion, p0)) {
                arrayList.add(obj);
            }
        }
        for (Scope scope : arrayList) {
            Iterator<T> it2 = p0.IsEnabledMessageCompanion.iterator();
            while (it2.hasNext()) {
                scope.FlutterError.IsEnabledMessageCompanion((BeanDefinition) it2.next());
            }
        }
    }

    private final void ColorUtilsCompanion(Module p0) throws DefinitionOverrideException {
        ColorUtils(p0.ColorUtilsCompanion);
        Iterator<T> it = p0.IsEnabledMessageCompanion.iterator();
        while (it.hasNext()) {
            ColorUtils((ScopeDefinition) it.next());
        }
    }
}
