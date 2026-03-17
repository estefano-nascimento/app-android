package androidx.compose.ui.graphics;

import android.graphics.Shader;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/ColorUtils;", "p0", "Landroidx/compose/ui/graphics/ShaderBrush;", "IsEnabledMessageCompanion", "(Landroid/graphics/Shader;)Landroidx/compose/ui/graphics/ShaderBrush;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BrushKt {
    public static final ShaderBrush IsEnabledMessageCompanion(final Shader shader) {
        return new ShaderBrush() { // from class: androidx.compose.ui.graphics.BrushKt$ShaderBrush$1
            @Override // androidx.compose.ui.graphics.ShaderBrush
            public final Shader IsEnabledMessageCompanion(long p0) {
                return shader;
            }
        };
    }
}
