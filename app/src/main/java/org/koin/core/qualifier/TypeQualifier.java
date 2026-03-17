package org.koin.core.qualifier;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.koin.ext.KClassExtKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0016\u001a\u00060\rj\u0002`\u00138\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u000f"}, d2 = {"Lorg/koin/core/qualifier/TypeQualifier;", "Lorg/koin/core/qualifier/Qualifier;", "Lkotlin/reflect/KClass;", "p0", "<init>", "(Lkotlin/reflect/KClass;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Lkotlin/reflect/KClass;", "IsEnabledMessageCompanion", "Lorg/koin/core/qualifier/QualifierValue;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessage"}, k = 1, mv = {2, 2, 0})
public final /* data */ class TypeQualifier implements Qualifier {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final KClass<?> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    public TypeQualifier(KClass<?> kClass) {
        this.IsEnabledMessageCompanion = kClass;
        this.IsEnabledMessage = KClassExtKt.FlutterError(kClass);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("q:'");
        sb.append(this.IsEnabledMessage);
        sb.append('\'');
        return sb.toString();
    }

    public final int hashCode() {
        KClass<?> kClass = this.IsEnabledMessageCompanion;
        if (kClass != null) {
            return kClass.hashCode();
        }
        return 0;
    }

    @Override // org.koin.core.qualifier.Qualifier
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final String getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public final boolean equals(Object p0) {
        if (this != p0) {
            return (p0 instanceof TypeQualifier) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((TypeQualifier) p0).IsEnabledMessageCompanion);
        }
        return true;
    }
}
