package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;

/* JADX INFO: loaded from: classes.dex */
public final class InlineClassRepresentation<Type extends SimpleTypeMarker> extends ValueClassRepresentation<Type> {
    private final Name underlyingPropertyName;
    private final Type underlyingType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InlineClassRepresentation(Name name, Type type) {
        super(null);
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(type, "");
        this.underlyingPropertyName = name;
        this.underlyingType = type;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation
    public final boolean containsPropertyWithName(Name name) {
        Intrinsics.checkNotNullParameter(name, "");
        return Intrinsics.areEqual(this.underlyingPropertyName, name);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InlineClassRepresentation(underlyingPropertyName=");
        sb.append(this.underlyingPropertyName);
        sb.append(", underlyingType=");
        sb.append(this.underlyingType);
        sb.append(')');
        return sb.toString();
    }

    public final Type getUnderlyingType() {
        return this.underlyingType;
    }

    public final Name getUnderlyingPropertyName() {
        return this.underlyingPropertyName;
    }
}
