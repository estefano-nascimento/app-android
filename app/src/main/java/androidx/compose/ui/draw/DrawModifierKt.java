package androidx.compose.ui.draw;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a&\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a*\u0010\u000b\u001a\u00020\b*\u00020\b2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0000¢\u0006\u0002\b\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a*\u0010\r\u001a\u00020\b*\u00020\b2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0004\b\r\u0010\f\u001a*\u0010\u000f\u001a\u00020\b*\u00020\b2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\u0000¢\u0006\u0002\b\u0003¢\u0006\u0004\b\u000f\u0010\f"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/ui/draw/CacheDrawScope;", "Landroidx/compose/ui/draw/DrawResult;", "Lkotlin/ExtensionFunctionType;", "p0", "Landroidx/compose/ui/draw/CacheDrawModifierNode;", "ColorUtils", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/draw/CacheDrawModifierNode;", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "IsEnabledMessage", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "FlutterError"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DrawModifierKt {
    public static final Modifier IsEnabledMessageCompanion(Modifier modifier, Function1<? super DrawScope, Unit> function1) {
        return modifier.FlutterError(new DrawBehindElement(function1));
    }

    public static final Modifier IsEnabledMessage(Modifier modifier, Function1<? super CacheDrawScope, DrawResult> function1) {
        return modifier.FlutterError(new DrawWithCacheElement(function1));
    }

    public static final CacheDrawModifierNode ColorUtils(Function1<? super CacheDrawScope, DrawResult> function1) {
        return new CacheDrawModifierNodeImpl(new CacheDrawScope(), function1);
    }

    public static final Modifier FlutterError(Modifier modifier, Function1<? super ContentDrawScope, Unit> function1) {
        return modifier.FlutterError(new DrawWithContentElement(function1));
    }
}
