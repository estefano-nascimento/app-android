package androidx.compose.ui.graphics;

import android.graphics.Shader;
import android.os.Build;
import androidx.compose.ui.graphics.TileMode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/graphics/TileMode;", "Landroid/graphics/Shader$TileMode;", "FlutterError", "(I)Landroid/graphics/Shader$TileMode;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidTileMode_androidKt {
    public static final Shader.TileMode FlutterError(int i) {
        TileMode.Companion companion = TileMode.INSTANCE;
        if (!TileMode.FlutterError(i, TileMode.Companion.IsEnabledMessage())) {
            TileMode.Companion companion2 = TileMode.INSTANCE;
            if (TileMode.FlutterError(i, TileMode.Companion.ColorUtilsCompanion())) {
                return Shader.TileMode.REPEAT;
            }
            TileMode.Companion companion3 = TileMode.INSTANCE;
            if (TileMode.FlutterError(i, TileMode.Companion.IsEnabledMessageCompanion())) {
                return Shader.TileMode.MIRROR;
            }
            TileMode.Companion companion4 = TileMode.INSTANCE;
            if (TileMode.FlutterError(i, TileMode.Companion.FlutterError())) {
                if (Build.VERSION.SDK_INT >= 31) {
                    TileModeVerificationHelper tileModeVerificationHelper = TileModeVerificationHelper.INSTANCE;
                    return TileModeVerificationHelper.FlutterError();
                }
                return Shader.TileMode.CLAMP;
            }
        }
        return Shader.TileMode.CLAMP;
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Shader.TileMode.values().length];
            try {
                iArr[Shader.TileMode.CLAMP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Shader.TileMode.MIRROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Shader.TileMode.REPEAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
