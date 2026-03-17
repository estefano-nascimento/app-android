package org.koin.core.scope;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.koin.core.Koin;
import org.koin.core.definition.BeanDefinitionKt;
import org.koin.core.error.ClosedScopeException;
import org.koin.core.error.NoBeanDefFoundException;
import org.koin.core.logger.Level;
import org.koin.core.logger.Logger;
import org.koin.core.parameter.DefinitionParameters;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.registry.InstanceRegistry;
import org.koin.ext.KClassExtKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JC\u0010\u0018\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00122\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00132\b\u0010\u0006\u001a\u0004\u0018\u00010\u00142\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0004\u0018\u0001`\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J?\u0010\u001a\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00122\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00132\b\u0010\u0006\u001a\u0004\u0018\u00010\u00142\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0004\u0018\u0001`\u0017¢\u0006\u0004\b\u001a\u0010\u0019J#\u0010\r\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00122\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0002¢\u0006\u0004\b\r\u0010\u001bJA\u0010\u001c\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00122\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00132\b\u0010\u0006\u001a\u0004\u0018\u00010\u00142\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0004\u0018\u0001`\u0017¢\u0006\u0004\b\u001c\u0010\u0019J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJA\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00122\b\u0010\u0004\u001a\u0004\u0018\u00010\u00142\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00132\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0004\u0018\u0001`\u0017H\u0002¢\u0006\u0004\b\r\u0010 J%\u0010\u001a\u001a\u00020!2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00142\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\"J\u000f\u0010#\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010$R$\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020&0%j\b\u0012\u0004\u0012\u00020&`'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\u001a\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0011\u0010\u0018\u001a\u00020,8\u0006¢\u0006\u0006\n\u0004\b-\u0010.R\u0011\u0010-\u001a\u00020\u00078\u0007¢\u0006\u0006\n\u0004\b\u001a\u0010/R!\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00000%j\b\u0012\u0004\u0012\u00020\u0000`'8\u0006¢\u0006\u0006\n\u0004\b\r\u0010)R\u0011\u0010(\u001a\u00020\u00058\u0007¢\u0006\u0006\n\u0004\b\u001c\u00100R\u0013\u00103\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\u0006\n\u0004\b1\u00102R\u0015\u00105\u001a\u00060\u0002j\u0002`\u00038\u0007¢\u0006\u0006\n\u0004\b\u0018\u00104"}, d2 = {"Lorg/koin/core/scope/Scope;", "", "", "Lorg/koin/core/scope/ScopeID;", "p0", "Lorg/koin/core/scope/ScopeDefinition;", "p1", "Lorg/koin/core/Koin;", "p2", "p3", "<init>", "(Ljava/lang/String;Lorg/koin/core/scope/ScopeDefinition;Lorg/koin/core/Koin;Ljava/lang/Object;)V", "", "IsEnabledMessageCompanion", "()V", "", "equals", "(Ljava/lang/Object;)Z", "T", "Lkotlin/reflect/KClass;", "Lorg/koin/core/qualifier/Qualifier;", "Lkotlin/Function0;", "Lorg/koin/core/parameter/DefinitionParameters;", "Lorg/koin/core/parameter/ParametersDefinition;", "FlutterError", "(Lkotlin/reflect/KClass;Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "ColorUtils", "(Lkotlin/reflect/KClass;)Ljava/lang/Object;", "ColorUtilsCompanion", "", "hashCode", "()I", "(Lorg/koin/core/qualifier/Qualifier;Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "", "(Lorg/koin/core/qualifier/Qualifier;Lkotlin/reflect/KClass;)Ljava/lang/Void;", "toString", "()Ljava/lang/String;", "Ljava/util/ArrayList;", "Lorg/koin/core/scope/ScopeCallback;", "Lkotlin/collections/ColorUtilsCompanion;", "ToggleMessageCompanion", "Ljava/util/ArrayList;", "WakelockPlusApiCompanion", "Z", "Lorg/koin/core/registry/InstanceRegistry;", "IsEnabledMessage", "Lorg/koin/core/registry/InstanceRegistry;", "Lorg/koin/core/Koin;", "Lorg/koin/core/scope/ScopeDefinition;", "Messages_gKt", "Ljava/lang/Object;", "WakelockPlusApi", "Ljava/lang/String;", "ToggleMessage"}, k = 1, mv = {2, 2, 0})
public final /* data */ class Scope {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final Koin IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final ScopeDefinition ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final String ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final InstanceRegistry FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Object WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private boolean ColorUtils;
    public final ArrayList<Scope> IsEnabledMessageCompanion = new ArrayList<>();

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final ArrayList<ScopeCallback> ColorUtilsCompanion = new ArrayList<>();

    public Scope(String str, ScopeDefinition scopeDefinition, Koin koin, Object obj) {
        this.ToggleMessage = str;
        this.ToggleMessageCompanion = scopeDefinition;
        this.IsEnabledMessage = koin;
        this.WakelockPlusApi = obj;
        this.FlutterError = new InstanceRegistry(koin, this);
    }

    public final <T> T ColorUtilsCompanion(KClass<?> p0, Qualifier p1, Function0<DefinitionParameters> p2) {
        try {
            return (T) ColorUtils(p0, p1, p2);
        } catch (Exception unused) {
            Logger logger = this.IsEnabledMessage.ColorUtils;
            StringBuilder sb = new StringBuilder("Can't get instance for ");
            sb.append(KClassExtKt.FlutterError(p0));
            logger.FlutterError(Level.ERROR, sb.toString());
            return null;
        }
    }

    public final <T> T IsEnabledMessageCompanion(Qualifier p0, KClass<?> p1, Function0<DefinitionParameters> p2) throws ClosedScopeException, NoBeanDefFoundException {
        if (this.ColorUtils) {
            StringBuilder sb = new StringBuilder("Scope '");
            sb.append(this.ToggleMessage);
            sb.append("' is closed");
            throw new ClosedScopeException(sb.toString());
        }
        Object objColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(BeanDefinitionKt.IsEnabledMessageCompanion(p1, p0), p2);
        if (objColorUtilsCompanion == null) {
            objColorUtilsCompanion = (T) FlutterError(p1, p0, p2);
        }
        if (objColorUtilsCompanion == null) {
            objColorUtilsCompanion = (T) IsEnabledMessageCompanion(p1);
        }
        if (objColorUtilsCompanion != null) {
            return (T) objColorUtilsCompanion;
        }
        ColorUtils(p0, p1);
        throw null;
    }

    private final <T> T IsEnabledMessageCompanion(KClass<?> p0) {
        if (!p0.isInstance(this.WakelockPlusApi)) {
            return null;
        }
        T t = (T) this.WakelockPlusApi;
        if (t instanceof Object) {
            return t;
        }
        return null;
    }

    private final <T> T FlutterError(KClass<?> p0, Qualifier p1, Function0<DefinitionParameters> p2) {
        Iterator<Scope> it = this.IsEnabledMessageCompanion.iterator();
        T t = null;
        while (it.hasNext() && (t = (T) it.next().ColorUtilsCompanion(p0, p1, p2)) == null) {
        }
        return t;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.Void ColorUtils(org.koin.core.qualifier.Qualifier r3, kotlin.reflect.KClass<?> r4) throws org.koin.core.error.NoBeanDefFoundException {
        /*
            r0 = 39
            if (r3 == 0) goto L17
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = " & qualifier:'"
            r1.<init>(r2)
            r1.append(r3)
            r1.append(r0)
            java.lang.String r3 = r1.toString()
            if (r3 != 0) goto L19
        L17:
            java.lang.String r3 = ""
        L19:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "No definition found for class:'"
            r1.<init>(r2)
            java.lang.String r4 = org.koin.ext.KClassExtKt.FlutterError(r4)
            r1.append(r4)
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = ". Check your definitions!"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            org.koin.core.error.NoBeanDefFoundException r4 = new org.koin.core.error.NoBeanDefFoundException
            r4.<init>(r3)
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.koin.core.scope.Scope.ColorUtils(org.koin.core.qualifier.Qualifier, kotlin.reflect.KClass):java.lang.Void");
    }

    public final void IsEnabledMessageCompanion() {
        synchronized (this) {
            this.ColorUtils = true;
            Logger logger = this.IsEnabledMessage.ColorUtils;
            if (logger.IsEnabledMessageCompanion.compareTo(Level.DEBUG) <= 0) {
                Logger logger2 = this.IsEnabledMessage.ColorUtils;
                StringBuilder sb = new StringBuilder("closing scope:'");
                sb.append(this.ToggleMessage);
                sb.append('\'');
                logger2.FlutterError(Level.INFO, sb.toString());
            }
            for (ScopeCallback scopeCallback : this.ColorUtilsCompanion) {
            }
            this.ColorUtilsCompanion.clear();
            this.FlutterError.ColorUtils();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("['");
        sb.append(this.ToggleMessage);
        sb.append("']");
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <T> T ColorUtils(final kotlin.reflect.KClass<?> r6, final org.koin.core.qualifier.Qualifier r7, final kotlin.jvm.functions.Function0<org.koin.core.parameter.DefinitionParameters> r8) {
        /*
            r5 = this;
            org.koin.core.Koin r0 = r5.IsEnabledMessage
            org.koin.core.logger.Logger r0 = r0.ColorUtils
            org.koin.core.logger.Level r1 = org.koin.core.logger.Level.DEBUG
            org.koin.core.logger.Level r0 = r0.IsEnabledMessageCompanion
            java.lang.Enum r1 = (java.lang.Enum) r1
            int r0 = r0.compareTo(r1)
            if (r0 > 0) goto L8c
            r0 = 39
            if (r7 == 0) goto L27
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = " with qualifier '"
            r1.<init>(r2)
            r1.append(r7)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            if (r1 != 0) goto L29
        L27:
            java.lang.String r1 = ""
        L29:
            org.koin.core.Koin r2 = r5.IsEnabledMessage
            org.koin.core.logger.Logger r2 = r2.ColorUtils
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "+- '"
            r3.<init>(r4)
            java.lang.String r4 = org.koin.ext.KClassExtKt.FlutterError(r6)
            r3.append(r4)
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = r3.toString()
            org.koin.core.logger.Level r1 = org.koin.core.logger.Level.DEBUG
            r2.FlutterError(r1, r0)
            org.koin.core.scope.Scope$get$1 r0 = new org.koin.core.scope.Scope$get$1
            r0.<init>()
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            kotlin.Pair r7 = org.koin.core.time.MeasureKt.ColorUtilsCompanion(r0)
            java.lang.Object r8 = r7.component1()
            java.lang.Object r7 = r7.component2()
            java.lang.Number r7 = (java.lang.Number) r7
            double r0 = r7.doubleValue()
            org.koin.core.Koin r7 = r5.IsEnabledMessage
            org.koin.core.logger.Logger r7 = r7.ColorUtils
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "|- '"
            r2.<init>(r3)
            java.lang.String r6 = org.koin.ext.KClassExtKt.FlutterError(r6)
            r2.append(r6)
            java.lang.String r6 = "' in "
            r2.append(r6)
            r2.append(r0)
            java.lang.String r6 = " ms"
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            org.koin.core.logger.Level r0 = org.koin.core.logger.Level.DEBUG
            r7.FlutterError(r0, r6)
            return r8
        L8c:
            java.lang.Object r6 = r5.IsEnabledMessageCompanion(r7, r6, r8)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.koin.core.scope.Scope.ColorUtils(kotlin.reflect.KClass, org.koin.core.qualifier.Qualifier, kotlin.jvm.functions.Function0):java.lang.Object");
    }

    public final int hashCode() {
        String str = this.ToggleMessage;
        int iHashCode = str != null ? str.hashCode() : 0;
        ScopeDefinition scopeDefinition = this.ToggleMessageCompanion;
        int iHashCode2 = scopeDefinition != null ? scopeDefinition.hashCode() : 0;
        Koin koin = this.IsEnabledMessage;
        int iHashCode3 = koin != null ? koin.hashCode() : 0;
        Object obj = this.WakelockPlusApi;
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (obj != null ? obj.hashCode() : 0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof Scope)) {
            return false;
        }
        Scope scope = (Scope) p0;
        return Intrinsics.areEqual(this.ToggleMessage, scope.ToggleMessage) && Intrinsics.areEqual(this.ToggleMessageCompanion, scope.ToggleMessageCompanion) && Intrinsics.areEqual(this.IsEnabledMessage, scope.IsEnabledMessage) && Intrinsics.areEqual(this.WakelockPlusApi, scope.WakelockPlusApi);
    }
}
