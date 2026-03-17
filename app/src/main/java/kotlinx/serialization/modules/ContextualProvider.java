package kotlinx.serialization.modules;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u00002\u00020\u0001:\u0002\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00052\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H¦\u0002¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0002\u000b\f"}, d2 = {"Lkotlinx/serialization/modules/ContextualProvider;", "", "<init>", "()V", "", "Lkotlinx/serialization/KSerializer;", "p0", "ColorUtilsCompanion", "(Ljava/util/List;)Lkotlinx/serialization/KSerializer;", "Argless", "WithTypeArguments", "Lkotlinx/serialization/modules/ContextualProvider$Argless;", "Lkotlinx/serialization/modules/ContextualProvider$WithTypeArguments;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class ContextualProvider {
    public abstract KSerializer<?> ColorUtilsCompanion(List<? extends KSerializer<?>> p0);

    private ContextualProvider() {
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u00022\u0010\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\rH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00028\u0007¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lkotlinx/serialization/modules/ContextualProvider$Argless;", "Lkotlinx/serialization/modules/ContextualProvider;", "Lkotlinx/serialization/KSerializer;", "p0", "<init>", "(Lkotlinx/serialization/KSerializer;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "ColorUtilsCompanion", "(Ljava/util/List;)Lkotlinx/serialization/KSerializer;", "IsEnabledMessageCompanion", "Lkotlinx/serialization/KSerializer;", "ColorUtils"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Argless extends ContextualProvider {

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        final KSerializer<?> ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Argless(KSerializer<?> kSerializer) {
            super(null);
            Intrinsics.checkNotNullParameter(kSerializer, "");
            this.ColorUtils = kSerializer;
        }

        public final boolean equals(Object p0) {
            return (p0 instanceof Argless) && Intrinsics.areEqual(((Argless) p0).ColorUtils, this.ColorUtils);
        }

        public final int hashCode() {
            return this.ColorUtils.hashCode();
        }

        @Override // kotlinx.serialization.modules.ContextualProvider
        public final KSerializer<?> ColorUtilsCompanion(List<? extends KSerializer<?>> p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return this.ColorUtils;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B8\u0012/\u0010\b\u001a+\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0002¢\u0006\u0004\b\t\u0010\nJ&\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00042\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR0\u0010\u000f\u001a!\u0012\u0013\u0012\u0011\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\u0002\b\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00028\u0007¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lkotlinx/serialization/modules/ContextualProvider$WithTypeArguments;", "Lkotlinx/serialization/modules/ContextualProvider;", "Lkotlin/Function1;", "", "Lkotlinx/serialization/KSerializer;", "Lkotlin/ParameterName;", "name", "typeArgumentsSerializers", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "ColorUtilsCompanion", "(Ljava/util/List;)Lkotlinx/serialization/KSerializer;", "FlutterError", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class WithTypeArguments extends ContextualProvider {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        final Function1<List<? extends KSerializer<?>>, KSerializer<?>> IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public WithTypeArguments(Function1<? super List<? extends KSerializer<?>>, ? extends KSerializer<?>> function1) {
            super(null);
            Intrinsics.checkNotNullParameter(function1, "");
            this.IsEnabledMessageCompanion = function1;
        }

        @Override // kotlinx.serialization.modules.ContextualProvider
        public final KSerializer<?> ColorUtilsCompanion(List<? extends KSerializer<?>> p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return this.IsEnabledMessageCompanion.invoke(p0);
        }
    }

    public /* synthetic */ ContextualProvider(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
