package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes.dex */
public abstract class ProtoContainer {
    private final NameResolver nameResolver;
    private final SourceElement source;
    private final TypeTable typeTable;

    public abstract FqName debugFqName();

    private ProtoContainer(NameResolver nameResolver, TypeTable typeTable, SourceElement sourceElement) {
        this.nameResolver = nameResolver;
        this.typeTable = typeTable;
        this.source = sourceElement;
    }

    public static final class Class extends ProtoContainer {
        private final ClassId classId;
        private final ProtoBuf.Class classProto;
        private final boolean isData;
        private final boolean isInner;
        private final ProtoBuf.Class.Kind kind;
        private final Class outerClass;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Class(ProtoBuf.Class r3, NameResolver nameResolver, TypeTable typeTable, SourceElement sourceElement, Class r7) {
            super(nameResolver, typeTable, sourceElement, null);
            Intrinsics.checkNotNullParameter(r3, "");
            Intrinsics.checkNotNullParameter(nameResolver, "");
            Intrinsics.checkNotNullParameter(typeTable, "");
            this.classProto = r3;
            this.outerClass = r7;
            this.classId = NameResolverUtilKt.getClassId(nameResolver, r3.getFqName());
            ProtoBuf.Class.Kind kind = Flags.CLASS_KIND.get(r3.getFlags());
            this.kind = kind == null ? ProtoBuf.Class.Kind.CLASS : kind;
            Boolean bool = Flags.IS_INNER.get(r3.getFlags());
            Intrinsics.checkNotNullExpressionValue(bool, "");
            this.isInner = bool.booleanValue();
            Boolean bool2 = Flags.IS_DATA.get(r3.getFlags());
            Intrinsics.checkNotNullExpressionValue(bool2, "");
            this.isData = bool2.booleanValue();
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer
        public final FqName debugFqName() {
            return this.classId.asSingleFqName();
        }

        public final boolean isInner() {
            return this.isInner;
        }

        public final Class getOuterClass() {
            return this.outerClass;
        }

        public final ProtoBuf.Class.Kind getKind() {
            return this.kind;
        }

        public final ProtoBuf.Class getClassProto() {
            return this.classProto;
        }

        public final ClassId getClassId() {
            return this.classId;
        }
    }

    public static final class Package extends ProtoContainer {
        private final FqName fqName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Package(FqName fqName, NameResolver nameResolver, TypeTable typeTable, SourceElement sourceElement) {
            super(nameResolver, typeTable, sourceElement, null);
            Intrinsics.checkNotNullParameter(fqName, "");
            Intrinsics.checkNotNullParameter(nameResolver, "");
            Intrinsics.checkNotNullParameter(typeTable, "");
            this.fqName = fqName;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer
        public final FqName debugFqName() {
            return this.fqName;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(": ");
        sb.append(debugFqName());
        return sb.toString();
    }

    public final TypeTable getTypeTable() {
        return this.typeTable;
    }

    public final SourceElement getSource() {
        return this.source;
    }

    public final NameResolver getNameResolver() {
        return this.nameResolver;
    }

    public /* synthetic */ ProtoContainer(NameResolver nameResolver, TypeTable typeTable, SourceElement sourceElement, DefaultConstructorMarker defaultConstructorMarker) {
        this(nameResolver, typeTable, sourceElement);
    }
}
