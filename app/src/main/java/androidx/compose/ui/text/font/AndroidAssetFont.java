package androidx.compose.ui.text.font;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0010¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\u00118\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u000e8\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Landroidx/compose/ui/text/font/AndroidAssetFont;", "Landroidx/compose/ui/text/font/AndroidPreloadedFont;", "Landroid/content/Context;", "p0", "Landroid/graphics/Typeface;", "ColorUtilsCompanion", "(Landroid/content/Context;)Landroid/graphics/Typeface;", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroid/content/res/AssetManager;", "IsEnabledMessageCompanion", "Landroid/content/res/AssetManager;", "ColorUtils", "Ljava/lang/String;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidAssetFont extends AndroidPreloadedFont {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AssetManager ColorUtils;

    @Override // androidx.compose.ui.text.font.AndroidPreloadedFont
    public final android.graphics.Typeface ColorUtilsCompanion(Context p0) {
        if (Build.VERSION.SDK_INT >= 26) {
            return TypefaceBuilderCompat.INSTANCE.IsEnabledMessageCompanion(this.ColorUtils, this.FlutterError, p0, getIsEnabledMessageCompanion());
        }
        return android.graphics.Typeface.createFromAsset(this.ColorUtils, this.FlutterError);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Font(assetManager, path=");
        sb.append(this.FlutterError);
        sb.append(", weight=");
        sb.append(getColorUtilsCompanion());
        sb.append(", style=");
        sb.append((Object) FontStyle.IsEnabledMessage(getColorUtils()));
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof AndroidAssetFont)) {
            return false;
        }
        AndroidAssetFont androidAssetFont = (AndroidAssetFont) p0;
        return Intrinsics.areEqual(this.FlutterError, androidAssetFont.FlutterError) && Intrinsics.areEqual(getIsEnabledMessageCompanion(), androidAssetFont.getIsEnabledMessageCompanion());
    }

    public final int hashCode() {
        return (this.FlutterError.hashCode() * 31) + getIsEnabledMessageCompanion().hashCode();
    }
}
