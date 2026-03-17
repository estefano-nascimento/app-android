package org.koin.core.definition;

import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.koin.core.parameter.DefinitionParameters;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.core.scope.ScopeDefinition;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0090\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012'\u0010\u000e\u001a#\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\tj\b\u0012\u0004\u0012\u00028\u0000`\f¢\u0006\u0002\b\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0012\b\u0002\u0010\u0012\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\u00178\u0007¢\u0006\u0006\n\u0004\b$\u0010%R2\u0010&\u001a#\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\tj\b\u0012\u0004\u0012\u00028\u0000`\f¢\u0006\u0002\b\r8\u0007¢\u0006\u0006\n\u0004\b&\u0010'R\u0011\u0010*\u001a\u00020\u000f8\u0007¢\u0006\u0006\n\u0004\b(\u0010)R\u0011\u0010(\u001a\u00020\u00138\u0007¢\u0006\u0006\n\u0004\b*\u0010+R\u0015\u0010,\u001a\u0006\u0012\u0002\b\u00030\u00058\u0007¢\u0006\u0006\n\u0004\b,\u0010-R\u0011\u00100\u001a\u00020\u00158\u0007¢\u0006\u0006\n\u0004\b.\u0010/R\u0013\u0010.\u001a\u0004\u0018\u00010\u00078\u0007¢\u0006\u0006\n\u0004\b1\u00102R\u0011\u00101\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b3\u00104R\u001b\u00105\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00118\u0007¢\u0006\u0006\n\u0004\b5\u00106"}, d2 = {"Lorg/koin/core/definition/BeanDefinition;", "T", "", "Lorg/koin/core/scope/ScopeDefinition;", "p0", "Lkotlin/reflect/KClass;", "p1", "Lorg/koin/core/qualifier/Qualifier;", "p2", "Lkotlin/Function2;", "Lorg/koin/core/scope/Scope;", "Lorg/koin/core/parameter/DefinitionParameters;", "Lorg/koin/core/definition/Definition;", "Lkotlin/ExtensionFunctionType;", "p3", "Lorg/koin/core/definition/Kind;", "p4", "", "p5", "Lorg/koin/core/definition/Options;", "p6", "Lorg/koin/core/definition/Properties;", "p7", "Lorg/koin/core/definition/Callbacks;", "p8", "<init>", "(Lorg/koin/core/scope/ScopeDefinition;Lkotlin/reflect/KClass;Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function2;Lorg/koin/core/definition/Kind;Ljava/util/List;Lorg/koin/core/definition/Options;Lorg/koin/core/definition/Properties;Lorg/koin/core/definition/Callbacks;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Lorg/koin/core/definition/Callbacks;", "ColorUtils", "Lkotlin/jvm/functions/Function2;", "ColorUtilsCompanion", "Lorg/koin/core/definition/Kind;", "FlutterError", "Lorg/koin/core/definition/Options;", "IsEnabledMessage", "Lkotlin/reflect/KClass;", "WakelockPlusApi", "Lorg/koin/core/definition/Properties;", "ToggleMessage", "ToggleMessageCompanion", "Lorg/koin/core/qualifier/Qualifier;", "Messages_gKt", "Lorg/koin/core/scope/ScopeDefinition;", "WakelockPlusApiCompanion", "Ljava/util/List;"}, k = 1, mv = {2, 2, 0})
public final /* data */ class BeanDefinition<T> {
    public final Function2<Scope, DefinitionParameters, T> ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final Kind FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final Options ColorUtilsCompanion;
    public final KClass<?> IsEnabledMessage;
    public final Callbacks<T> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final ScopeDefinition ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public final Qualifier WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    public final Properties ToggleMessage;
    public final List<KClass<?>> WakelockPlusApiCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    private BeanDefinition(ScopeDefinition scopeDefinition, KClass<?> kClass, Qualifier qualifier, Function2<? super Scope, ? super DefinitionParameters, ? extends T> function2, Kind kind, List<? extends KClass<?>> list, Options options, Properties properties, Callbacks<T> callbacks) {
        this.ToggleMessageCompanion = scopeDefinition;
        this.IsEnabledMessage = kClass;
        this.WakelockPlusApi = qualifier;
        this.ColorUtils = function2;
        this.FlutterError = kind;
        this.WakelockPlusApiCompanion = list;
        this.ColorUtilsCompanion = options;
        this.ToggleMessage = properties;
        this.IsEnabledMessageCompanion = callbacks;
    }

    public /* synthetic */ BeanDefinition(ScopeDefinition scopeDefinition, KClass kClass, Qualifier qualifier, Function2 function2, Kind kind, List list, Options options, Properties properties, Callbacks callbacks, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(scopeDefinition, kClass, (i & 4) != 0 ? null : qualifier, function2, kind, (i & 32) != 0 ? CollectionsKt.emptyList() : list, (i & 64) != 0 ? new Options(false, false, 3, null) : options, (i & 128) != 0 ? new Properties(null, 1, null) : properties, (i & 256) != 0 ? new Callbacks(null, 1, null) : callbacks);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String toString() {
        /*
            r14 = this;
            org.koin.core.definition.Kind r0 = r14.FlutterError
            java.lang.String r0 = r0.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "'"
            r1.<init>(r2)
            kotlin.reflect.KClass<?> r2 = r14.IsEnabledMessage
            java.lang.String r2 = org.koin.ext.KClassExtKt.FlutterError(r2)
            r1.append(r2)
            r2 = 39
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            org.koin.core.qualifier.Qualifier r2 = r14.WakelockPlusApi
            java.lang.String r3 = ""
            if (r2 == 0) goto L37
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = ",qualifier:"
            r2.<init>(r4)
            org.koin.core.qualifier.Qualifier r4 = r14.WakelockPlusApi
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            if (r2 != 0) goto L38
        L37:
            r2 = r3
        L38:
            org.koin.core.scope.ScopeDefinition r4 = r14.ToggleMessageCompanion
            boolean r4 = r4.ColorUtilsCompanion
            if (r4 == 0) goto L40
            r4 = r3
            goto L52
        L40:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = ",scope:"
            r4.<init>(r5)
            org.koin.core.scope.ScopeDefinition r5 = r14.ToggleMessageCompanion
            org.koin.core.qualifier.Qualifier r5 = r5.FlutterError
            r4.append(r5)
            java.lang.String r4 = r4.toString()
        L52:
            java.util.List<kotlin.reflect.KClass<?>> r5 = r14.WakelockPlusApiCompanion
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            r5 = r5 ^ 1
            if (r5 == 0) goto L86
            java.util.List<kotlin.reflect.KClass<?>> r3 = r14.WakelockPlusApiCompanion
            r5 = r3
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.lang.String r3 = ","
            r6 = r3
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            org.koin.core.definition.BeanDefinition$toString$defOtherTypes$typesAsString$1 r3 = new kotlin.jvm.functions.Function1<kotlin.reflect.KClass<?>, java.lang.String>() { // from class: org.koin.core.definition.BeanDefinition$toString$defOtherTypes$typesAsString$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ java.lang.String invoke(kotlin.reflect.KClass<?> r1) {
                    /*
                        r0 = this;
                        kotlin.reflect.KClass r1 = (kotlin.reflect.KClass) r1
                        java.lang.String r1 = r0.invoke(r1)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: org.koin.core.definition.BeanDefinition$toString$defOtherTypes$typesAsString$1.invoke(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                public final java.lang.String invoke(kotlin.reflect.KClass<?> r1) {
                    /*
                        r0 = this;
                        java.lang.String r1 = org.koin.ext.KClassExtKt.FlutterError(r1)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: org.koin.core.definition.BeanDefinition$toString$defOtherTypes$typesAsString$1.invoke(kotlin.reflect.KClass):java.lang.String");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: org.koin.core.definition.BeanDefinition$toString$defOtherTypes$typesAsString$1.<init>():void");
                }

                static {
                    /*
                        org.koin.core.definition.BeanDefinition$toString$defOtherTypes$typesAsString$1 r0 = new org.koin.core.definition.BeanDefinition$toString$defOtherTypes$typesAsString$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:org.koin.core.definition.BeanDefinition$toString$defOtherTypes$typesAsString$1) org.koin.core.definition.BeanDefinition$toString$defOtherTypes$typesAsString$1.ColorUtils org.koin.core.definition.BeanDefinition$toString$defOtherTypes$typesAsString$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: org.koin.core.definition.BeanDefinition$toString$defOtherTypes$typesAsString$1.<clinit>():void");
                }
            }
            r11 = r3
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            r12 = 30
            r13 = 0
            java.lang.String r3 = kotlin.collections.CollectionsKt.joinToString$default(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = ",binds:"
            r5.<init>(r6)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
        L86:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "["
            r5.<init>(r6)
            r5.append(r0)
            r0 = 58
            r5.append(r0)
            r5.append(r1)
            r5.append(r2)
            r5.append(r4)
            r5.append(r3)
            r0 = 93
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.koin.core.definition.BeanDefinition.toString():java.lang.String");
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 != null) {
            BeanDefinition beanDefinition = (BeanDefinition) p0;
            return ((Intrinsics.areEqual(this.IsEnabledMessage, beanDefinition.IsEnabledMessage) ^ true) || (Intrinsics.areEqual(this.WakelockPlusApi, beanDefinition.WakelockPlusApi) ^ true) || (Intrinsics.areEqual(this.ToggleMessageCompanion, beanDefinition.ToggleMessageCompanion) ^ true)) ? false : true;
        }
        throw new TypeCastException("null cannot be cast to non-null type org.koin.core.definition.BeanDefinition<*>");
    }

    public final int hashCode() {
        Qualifier qualifier = this.WakelockPlusApi;
        return ((((qualifier != null ? qualifier.hashCode() : 0) * 31) + this.IsEnabledMessage.hashCode()) * 31) + this.ToggleMessageCompanion.hashCode();
    }
}
