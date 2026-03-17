package kotlinx.serialization.modules;

import com.samsung.android.sdk.samsungpay.v2.InternalConst;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.modules.ContextualProvider;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\b\n\u0018\u00002\u00020\u0001JX\u0010\u000e\u001a\u00020\r\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042/\u0010\f\u001a+\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0010\u001a\u00020\r\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011JM\u0010\u0015\u001a\u00020\r\"\b\b\u0000\u0010\u0012*\u00020\u0002\"\b\b\u0001\u0010\u0013*\u00028\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016JV\u0010\u0015\u001a\u00020\r\"\b\b\u0000\u0010\u0012*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042-\u0010\f\u001a)\u0012\u0015\u0012\u0013\u0018\u00010\u0017¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0018\u0012\u000e\u0012\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u00190\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u000fJR\u0010\u0010\u001a\u00020\r\"\b\b\u0000\u0010\u0012*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042)\u0010\f\u001a%\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u001a\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001b0\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000f"}, d2 = {"Lkotlinx/serialization/modules/SerializersModuleKt$overwriteWith$1$1;", "Lkotlinx/serialization/modules/SerializersModuleCollector;", "", "T", "Lkotlin/reflect/KClass;", "p0", "Lkotlin/Function1;", "", "Lkotlinx/serialization/KSerializer;", "Lkotlin/ParameterName;", "name", "serializers", "p1", "", "ColorUtilsCompanion", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)V", "IsEnabledMessage", "(Lkotlin/reflect/KClass;Lkotlinx/serialization/KSerializer;)V", "Base", "Sub", "p2", "ColorUtils", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lkotlinx/serialization/KSerializer;)V", "", InternalConst.EXTRA_CLASS_NAME, "Lkotlinx/serialization/DeserializationStrategy;", "value", "Lkotlinx/serialization/SerializationStrategy;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SerializersModuleKt$overwriteWith$1$1 implements SerializersModuleCollector {
    final /* synthetic */ SerializersModuleBuilder ColorUtils;

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public final <T> void IsEnabledMessage(KClass<T> p0, KSerializer<T> p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtils.IsEnabledMessageCompanion((KClass) p0, (ContextualProvider) new ContextualProvider.Argless(p1), true);
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public final <T> void ColorUtilsCompanion(KClass<T> p0, Function1<? super List<? extends KSerializer<?>>, ? extends KSerializer<?>> p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtils.IsEnabledMessageCompanion((KClass) p0, (ContextualProvider) new ContextualProvider.WithTypeArguments(p1), true);
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public final <Base, Sub extends Base> void ColorUtils(KClass<Base> p0, KClass<Sub> p1, KSerializer<Sub> p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        this.ColorUtils.IsEnabledMessage(p0, p1, p2, true);
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public final <Base> void IsEnabledMessage(KClass<Base> p0, Function1<? super Base, ? extends SerializationStrategy<? super Base>> p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtils.FlutterError(p0, p1, true);
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public final <Base> void ColorUtils(KClass<Base> p0, Function1<? super String, ? extends DeserializationStrategy<? extends Base>> p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtils.IsEnabledMessageCompanion((KClass) p0, (Function1) p1, true);
    }
}
