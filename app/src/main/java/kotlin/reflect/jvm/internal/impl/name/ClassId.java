package kotlin.reflect.jvm.internal.impl.name;

import com.fasterxml.jackson.core.JsonPointer;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class ClassId {
    public static final Companion Companion = new Companion(null);
    private final boolean isLocal;
    private final FqName packageFqName;
    private final FqName relativeClassName;

    public ClassId(FqName fqName, FqName fqName2, boolean z) {
        Intrinsics.checkNotNullParameter(fqName, "");
        Intrinsics.checkNotNullParameter(fqName2, "");
        this.packageFqName = fqName;
        this.relativeClassName = fqName2;
        this.isLocal = z;
        fqName2.isRoot();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ClassId(FqName fqName, Name name) {
        Intrinsics.checkNotNullParameter(fqName, "");
        Intrinsics.checkNotNullParameter(name, "");
        FqName fqName2 = FqName.topLevel(name);
        Intrinsics.checkNotNullExpressionValue(fqName2, "");
        this(fqName, fqName2, false);
    }

    public final Name getShortClassName() {
        Name nameShortName = this.relativeClassName.shortName();
        Intrinsics.checkNotNullExpressionValue(nameShortName, "");
        return nameShortName;
    }

    public final ClassId getOuterClassId() {
        FqName fqNameParent = this.relativeClassName.parent();
        Intrinsics.checkNotNullExpressionValue(fqNameParent, "");
        if (!fqNameParent.isRoot()) {
            return new ClassId(this.packageFqName, fqNameParent, this.isLocal);
        }
        return null;
    }

    public final boolean isNestedClass() {
        return !this.relativeClassName.parent().isRoot();
    }

    public final ClassId createNestedClassId(Name name) {
        Intrinsics.checkNotNullParameter(name, "");
        FqName fqName = this.packageFqName;
        FqName fqNameChild = this.relativeClassName.child(name);
        Intrinsics.checkNotNullExpressionValue(fqNameChild, "");
        return new ClassId(fqName, fqNameChild, this.isLocal);
    }

    public final FqName asSingleFqName() {
        if (this.packageFqName.isRoot()) {
            return this.relativeClassName;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.packageFqName.asString());
        sb.append('.');
        sb.append(this.relativeClassName.asString());
        return new FqName(sb.toString());
    }

    private static final String asString$escapeSlashes(FqName fqName) {
        String strAsString = fqName.asString();
        Intrinsics.checkNotNullExpressionValue(strAsString, "");
        if (!StringsKt.contains$default((CharSequence) strAsString, JsonPointer.SEPARATOR, false, 2, (Object) null)) {
            return strAsString;
        }
        StringBuilder sb = new StringBuilder("`");
        sb.append(strAsString);
        sb.append('`');
        return sb.toString();
    }

    public final String asString() {
        if (this.packageFqName.isRoot()) {
            return asString$escapeSlashes(this.relativeClassName);
        }
        StringBuilder sb = new StringBuilder();
        String strAsString = this.packageFqName.asString();
        Intrinsics.checkNotNullExpressionValue(strAsString, "");
        sb.append(StringsKt.replace$default(strAsString, '.', JsonPointer.SEPARATOR, false, 4, (Object) null));
        sb.append("/");
        sb.append(asString$escapeSlashes(this.relativeClassName));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public final String toString() {
        if (!this.packageFqName.isRoot()) {
            return asString();
        }
        StringBuilder sb = new StringBuilder("/");
        sb.append(asString());
        return sb.toString();
    }

    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public final ClassId topLevel(FqName fqName) {
            Intrinsics.checkNotNullParameter(fqName, "");
            FqName fqNameParent = fqName.parent();
            Intrinsics.checkNotNullExpressionValue(fqNameParent, "");
            Name nameShortName = fqName.shortName();
            Intrinsics.checkNotNullExpressionValue(nameShortName, "");
            return new ClassId(fqNameParent, nameShortName);
        }

        public static /* synthetic */ ClassId fromString$default(Companion companion, String str, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return companion.fromString(str, z);
        }

        @JvmStatic
        public final ClassId fromString(String str, boolean z) {
            String strReplace$default;
            String str2 = "";
            Intrinsics.checkNotNullParameter(str, "");
            String str3 = str;
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str3, '`', 0, false, 6, (Object) null);
            if (iIndexOf$default == -1) {
                iIndexOf$default = str.length();
            }
            int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str3, "/", iIndexOf$default, false, 4, (Object) null);
            if (iLastIndexOf$default == -1) {
                strReplace$default = StringsKt.replace$default(str, "`", "", false, 4, (Object) null);
            } else {
                String strSubstring = str.substring(0, iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "");
                String strReplace$default2 = StringsKt.replace$default(strSubstring, JsonPointer.SEPARATOR, '.', false, 4, (Object) null);
                String strSubstring2 = str.substring(iLastIndexOf$default + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "");
                strReplace$default = StringsKt.replace$default(strSubstring2, "`", "", false, 4, (Object) null);
                str2 = strReplace$default2;
            }
            return new ClassId(new FqName(str2), new FqName(strReplace$default), z);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean isLocal() {
        return this.isLocal;
    }

    public final int hashCode() {
        return (((this.packageFqName.hashCode() * 31) + this.relativeClassName.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isLocal);
    }

    public final FqName getRelativeClassName() {
        return this.relativeClassName;
    }

    public final FqName getPackageFqName() {
        return this.packageFqName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClassId)) {
            return false;
        }
        ClassId classId = (ClassId) obj;
        return Intrinsics.areEqual(this.packageFqName, classId.packageFqName) && Intrinsics.areEqual(this.relativeClassName, classId.relativeClassName) && this.isLocal == classId.isLocal;
    }

    @JvmStatic
    public static final ClassId topLevel(FqName fqName) {
        return Companion.topLevel(fqName);
    }
}
