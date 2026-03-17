package io.ktor.client.call;

import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0014\u0010\r\u001a\u00060\u0004j\u0002`\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J8\u0010\u0011\u001a\u00020\u00002\f\b\u0002\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\f\b\u0002\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u0010R\u001e\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001e\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\f"}, d2 = {"Lio/ktor/client/call/TypeInfo;", "", "Lkotlin/reflect/KClass;", "type", "Ljava/lang/reflect/Type;", "Lio/ktor/client/call/FlutterError;", "reifiedType", "Lkotlin/reflect/KType;", "kotlinType", "<init>", "(Lkotlin/reflect/KClass;Ljava/lang/reflect/Type;Lkotlin/reflect/KType;)V", "component1", "()Lkotlin/reflect/KClass;", "component2", "()Ljava/lang/reflect/Type;", "component3", "()Lkotlin/reflect/KType;", "copy", "(Lkotlin/reflect/KClass;Ljava/lang/reflect/Type;Lkotlin/reflect/KType;)Lio/ktor/client/call/TypeInfo;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lkotlin/reflect/KType;", "getKotlinType", "Ljava/lang/reflect/Type;", "getReifiedType", "Lkotlin/reflect/KClass;", "getType"}, k = 1, mv = {1, 4, 1})
public final /* data */ class TypeInfo {
    private final KType kotlinType;
    private final Type reifiedType;
    private final KClass<?> type;

    public TypeInfo(KClass<?> kClass, Type type, KType kType) {
        Intrinsics.checkNotNullParameter(kClass, "");
        Intrinsics.checkNotNullParameter(type, "");
        this.type = kClass;
        this.reifiedType = type;
        this.kotlinType = kType;
    }

    public /* synthetic */ TypeInfo(KClass kClass, Type type, KType kType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(kClass, type, (i & 4) != 0 ? null : kType);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TypeInfo(type=");
        sb.append(this.type);
        sb.append(", reifiedType=");
        sb.append(this.reifiedType);
        sb.append(", kotlinType=");
        sb.append(this.kotlinType);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        KClass<?> kClass = this.type;
        int iHashCode = kClass != null ? kClass.hashCode() : 0;
        Type type = this.reifiedType;
        int iHashCode2 = type != null ? type.hashCode() : 0;
        KType kType = this.kotlinType;
        return (((iHashCode * 31) + iHashCode2) * 31) + (kType != null ? kType.hashCode() : 0);
    }

    public final KClass<?> getType() {
        return this.type;
    }

    public final Type getReifiedType() {
        return this.reifiedType;
    }

    public final KType getKotlinType() {
        return this.kotlinType;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypeInfo)) {
            return false;
        }
        TypeInfo typeInfo = (TypeInfo) other;
        return Intrinsics.areEqual(this.type, typeInfo.type) && Intrinsics.areEqual(this.reifiedType, typeInfo.reifiedType) && Intrinsics.areEqual(this.kotlinType, typeInfo.kotlinType);
    }

    public final TypeInfo copy(KClass<?> type, Type reifiedType, KType kotlinType) {
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(reifiedType, "");
        return new TypeInfo(type, reifiedType, kotlinType);
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final KType getKotlinType() {
        return this.kotlinType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Type getReifiedType() {
        return this.reifiedType;
    }

    public final KClass<?> component1() {
        return this.type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TypeInfo copy$default(TypeInfo typeInfo, KClass kClass, Type type, KType kType, int i, Object obj) {
        if ((i & 1) != 0) {
            kClass = typeInfo.type;
        }
        if ((i & 2) != 0) {
            type = typeInfo.reifiedType;
        }
        if ((i & 4) != 0) {
            kType = typeInfo.kotlinType;
        }
        return typeInfo.copy(kClass, type, kType);
    }
}
