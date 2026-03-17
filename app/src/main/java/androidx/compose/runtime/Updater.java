package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J&\u0010\n\u001a\u00020\b2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t¢\u0006\u0004\b\n\u0010\u000bJ?\u0010\n\u001a\u00020\b\"\u0004\b\u0001\u0010\f2\u0006\u0010\u0004\u001a\u00028\u00012\"\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\t\u0012\u00078\u0001¢\u0006\u0002\b\u000e\u0012\u0004\u0012\u00020\b0\r¢\u0006\u0002\b\t¢\u0006\u0004\b\n\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u0088\u0001\u0013\u0092\u0001\u00020\u0003"}, d2 = {"Landroidx/compose/runtime/Updater;", "T", "", "Landroidx/compose/runtime/Composer;", "p0", "ColorUtils", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/Composer;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "ColorUtilsCompanion", "(Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V", "V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "p1", "(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "FlutterError", "Landroidx/compose/runtime/Composer;", "composer"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class Updater<T> {
    private final Composer FlutterError;

    public static <T> Composer ColorUtils(Composer composer) {
        return composer;
    }

    public static final <V> void ColorUtilsCompanion(Composer composer, V v, Function2<? super T, ? super V, Unit> function2) {
        if (composer.ICustomTabsCallbackDefault() || !Intrinsics.areEqual(composer.ICustomTabsCallback_Parcel(), v)) {
            composer.FlutterError(v);
            composer.ColorUtilsCompanion(v, function2);
        }
    }

    public static final void ColorUtilsCompanion(Composer composer, final Function1<? super T, Unit> function1) {
        if (composer.ICustomTabsCallbackDefault()) {
            composer.ColorUtilsCompanion(Unit.INSTANCE, new Function2<T, Unit, Unit>() { // from class: androidx.compose.runtime.Updater$init$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Object obj, Unit unit) {
                    ColorUtilsCompanion(obj, unit);
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion(T t, Unit unit) {
                    function1.invoke(t);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            });
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Updater) && Intrinsics.areEqual(this.FlutterError, ((Updater) obj).FlutterError);
    }

    public final int hashCode() {
        return this.FlutterError.hashCode();
    }

    public final String toString() {
        Composer composer = this.FlutterError;
        StringBuilder sb = new StringBuilder("Updater(composer=");
        sb.append(composer);
        sb.append(')');
        return sb.toString();
    }
}
