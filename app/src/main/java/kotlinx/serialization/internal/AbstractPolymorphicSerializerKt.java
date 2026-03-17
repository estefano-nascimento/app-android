package kotlinx.serialization.internal;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.SerializationException;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\u0007\u001a\u00020\u00042\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u00022\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "p0", "Lkotlin/reflect/KClass;", "p1", "", "ColorUtilsCompanion", "(Ljava/lang/String;Lkotlin/reflect/KClass;)Ljava/lang/Void;", "ColorUtils", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;)Ljava/lang/Void;"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class AbstractPolymorphicSerializerKt {
    public static final Void ColorUtilsCompanion(String str, KClass<?> kClass) {
        String string;
        Intrinsics.checkNotNullParameter(kClass, "");
        StringBuilder sb = new StringBuilder("in the scope of '");
        sb.append(kClass.getSimpleName());
        sb.append('\'');
        String string2 = sb.toString();
        if (str == null) {
            StringBuilder sb2 = new StringBuilder("Class discriminator was missing and no default polymorphic serializers were registered ");
            sb2.append(string2);
            string = sb2.toString();
        } else {
            StringBuilder sb3 = new StringBuilder("Class '");
            sb3.append(str);
            sb3.append("' is not registered for polymorphic serialization ");
            sb3.append(string2);
            sb3.append(".\nMark the base class as 'sealed' or register the serializer explicitly.");
            string = sb3.toString();
        }
        throw new SerializationException(string);
    }

    public static final Void ColorUtils(KClass<?> kClass, KClass<?> kClass2) {
        Intrinsics.checkNotNullParameter(kClass, "");
        Intrinsics.checkNotNullParameter(kClass2, "");
        String simpleName = kClass.getSimpleName();
        if (simpleName == null) {
            simpleName = String.valueOf(kClass);
        }
        ColorUtilsCompanion(simpleName, kClass2);
        throw new KotlinNothingValueException();
    }
}
