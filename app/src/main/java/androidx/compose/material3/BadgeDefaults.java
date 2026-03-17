package androidx.compose.material3;

import androidx.compose.material3.tokens.BadgeTokens;
import androidx.compose.runtime.Composer;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/BadgeDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "ColorUtilsCompanion", "(Landroidx/compose/runtime/Composer;)J", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BadgeDefaults {
    public static final BadgeDefaults INSTANCE = new BadgeDefaults();

    private BadgeDefaults() {
    }

    public static long ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(-867931977);
        BadgeTokens badgeTokens = BadgeTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(BadgeTokens.ColorUtilsCompanion(), composer);
        composer.Messages_gKt();
        return jColorUtilsCompanion;
    }
}
