package androidx.compose.ui.graphics;

import android.graphics.Shader;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aJ\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001aJ\u0010\u000e\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a:\u0010\u0010\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/geometry/Offset;", "p0", "p1", "", "Landroidx/compose/ui/graphics/Color;", "p2", "", "p3", "Landroidx/compose/ui/graphics/TileMode;", "p4", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/ColorUtils;", "ColorUtilsCompanion", "(JJLjava/util/List;Ljava/util/List;I)Landroid/graphics/Shader;", "ColorUtils", "(JFLjava/util/List;Ljava/util/List;I)Landroid/graphics/Shader;", "IsEnabledMessageCompanion", "(JLjava/util/List;Ljava/util/List;)Landroid/graphics/Shader;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ShaderKt {
    public static final Shader ColorUtilsCompanion(long j, long j2, List<Color> list, List<Float> list2, int i) {
        return AndroidShader_androidKt.IsEnabledMessage(j, j2, list, list2, i);
    }

    public static final Shader ColorUtils(long j, float f, List<Color> list, List<Float> list2, int i) {
        return AndroidShader_androidKt.IsEnabledMessage(j, f, list, list2, i);
    }

    public static final Shader IsEnabledMessageCompanion(long j, List<Color> list, List<Float> list2) {
        return AndroidShader_androidKt.IsEnabledMessageCompanion(j, list, list2);
    }
}
