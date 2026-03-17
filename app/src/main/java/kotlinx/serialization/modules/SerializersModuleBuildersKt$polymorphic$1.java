package kotlinx.serialization.modules;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [Base] */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Base", "Lkotlinx/serialization/modules/PolymorphicModuleBuilder;", "", "FlutterError", "(Lkotlinx/serialization/modules/PolymorphicModuleBuilder;)V"}, k = 3, mv = {1, 7, 1}, xi = 176)
public final class SerializersModuleBuildersKt$polymorphic$1<Base> extends Lambda implements Function1<PolymorphicModuleBuilder<? super Base>, Unit> {
    public static final SerializersModuleBuildersKt$polymorphic$1 IsEnabledMessage = new SerializersModuleBuildersKt$polymorphic$1();

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Object obj) {
        FlutterError((PolymorphicModuleBuilder) obj);
        return Unit.INSTANCE;
    }

    public final void FlutterError(PolymorphicModuleBuilder<? super Base> polymorphicModuleBuilder) {
        Intrinsics.checkNotNullParameter(polymorphicModuleBuilder, "");
    }

    public SerializersModuleBuildersKt$polymorphic$1() {
        super(1);
    }
}
