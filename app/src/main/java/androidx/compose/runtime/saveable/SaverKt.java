package androidx.compose.runtime.saveable;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aj\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012$\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0004\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u0005\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0003¢\u0006\u0002\b\u00062\u0019\u0010\t\u001a\u0015\u0012\t\u0012\u00078\u0001¢\u0006\u0002\b\u0005\u0012\u0006\u0012\u0004\u0018\u00018\u00000\b¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00010\n\"\u0004\b\u0000\u0010\r¢\u0006\u0004\b\u000e\u0010\u000f\"\"\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010"}, d2 = {"Original", "", "Saveable", "Lkotlin/Function2;", "Landroidx/compose/runtime/saveable/SaverScope;", "Lkotlin/ParameterName;", "Lkotlin/ExtensionFunctionType;", "p0", "Lkotlin/Function1;", "p1", "Landroidx/compose/runtime/saveable/Saver;", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/Saver;", "T", "ColorUtils", "()Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/runtime/saveable/Saver;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SaverKt {
    private static final Saver<Object, Object> ColorUtilsCompanion = new SaverKt$Saver$1(new Function2<SaverScope, Object, Object>() { // from class: androidx.compose.runtime.saveable.SaverKt$AutoSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, Object obj) {
            return obj;
        }
    }, new Function1<Object, Object>() { // from class: androidx.compose.runtime.saveable.SaverKt$AutoSaver$2
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return obj;
        }
    });

    public static final <Original, Saveable> Saver<Original, Saveable> ColorUtilsCompanion(Function2<? super SaverScope, ? super Original, ? extends Saveable> function2, Function1<? super Saveable, ? extends Original> function1) {
        return new SaverKt$Saver$1(function2, function1);
    }

    public static final <T> Saver<T, Object> ColorUtils() {
        Saver<T, Object> saver = (Saver<T, Object>) ColorUtilsCompanion;
        Intrinsics.checkNotNull(saver, "");
        return saver;
    }
}
