package org.koin.core.scope;

import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.error.DefinitionOverrideException;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.qualifier.StringQualifier;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012 \b\u0002\u0010\t\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007`\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R,\u0010\u0013\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007`\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u00048\u0007¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0018\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lorg/koin/core/scope/ScopeDefinition;", "", "Lorg/koin/core/qualifier/Qualifier;", "p0", "", "p1", "Ljava/util/HashSet;", "Lorg/koin/core/definition/BeanDefinition;", "Lkotlin/collections/ColorUtils;", "p2", "<init>", "(Lorg/koin/core/qualifier/Qualifier;ZLjava/util/HashSet;)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ColorUtils", "Ljava/util/HashSet;", "IsEnabledMessageCompanion", "Z", "ColorUtilsCompanion", "IsEnabledMessage", "Lorg/koin/core/qualifier/Qualifier;", "FlutterError", "Companion"}, k = 1, mv = {2, 2, 0})
public final class ScopeDefinition {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final StringQualifier FlutterError = QualifierKt.IsEnabledMessageCompanion("-Root-");

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final HashSet<BeanDefinition<?>> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final Qualifier FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final boolean ColorUtilsCompanion;

    public ScopeDefinition(Qualifier qualifier, boolean z, HashSet<BeanDefinition<?>> hashSet) {
        this.FlutterError = qualifier;
        this.ColorUtilsCompanion = z;
        this.IsEnabledMessageCompanion = hashSet;
    }

    public /* synthetic */ ScopeDefinition(Qualifier qualifier, boolean z, HashSet hashSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(qualifier, (i & 2) != 0 ? false : z, (i & 4) != 0 ? new HashSet() : hashSet);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), p0 != null ? p0.getClass() : null)) {
            return false;
        }
        if (p0 != null) {
            ScopeDefinition scopeDefinition = (ScopeDefinition) p0;
            return !(Intrinsics.areEqual(this.FlutterError, scopeDefinition.FlutterError) ^ true) && this.ColorUtilsCompanion == scopeDefinition.ColorUtilsCompanion;
        }
        throw new TypeCastException("null cannot be cast to non-null type org.koin.core.scope.ScopeDefinition");
    }

    public final int hashCode() {
        return (this.FlutterError.hashCode() * 31) + Boolean.valueOf(this.ColorUtilsCompanion).hashCode();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007"}, d2 = {"Lorg/koin/core/scope/ScopeDefinition$Companion;", "", "<init>", "()V", "Lorg/koin/core/qualifier/StringQualifier;", "FlutterError", "Lorg/koin/core/qualifier/StringQualifier;", "()Lorg/koin/core/qualifier/StringQualifier;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 2, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static StringQualifier FlutterError() {
            return ScopeDefinition.FlutterError;
        }
    }

    public static /* synthetic */ void ColorUtils(ScopeDefinition scopeDefinition, BeanDefinition beanDefinition) throws DefinitionOverrideException {
        Object next;
        if (scopeDefinition.IsEnabledMessageCompanion.contains(beanDefinition)) {
            if (beanDefinition.ColorUtilsCompanion.IsEnabledMessage) {
                scopeDefinition.IsEnabledMessageCompanion.remove(beanDefinition);
            } else {
                Iterator<T> it = scopeDefinition.IsEnabledMessageCompanion.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (Intrinsics.areEqual((BeanDefinition) next, beanDefinition)) {
                            break;
                        }
                    }
                }
                StringBuilder sb = new StringBuilder("Definition '");
                sb.append(beanDefinition);
                sb.append("' try to override existing definition. Please use override option or check for definition '");
                sb.append((BeanDefinition) next);
                sb.append('\'');
                throw new DefinitionOverrideException(sb.toString());
            }
        }
        scopeDefinition.IsEnabledMessageCompanion.add(beanDefinition);
    }
}
