package br.com.xpinc.riskgenius.remoteconfig.datasource;

import android.content.res.Resources;
import br.com.xpinc.riskgenius.remoteconfig.R;
import br.com.xpinc.riskgenius.remoteconfig.model.RiskGeniusRemoteConfigContentVO;
import io.reactivex.Maybe;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "isGeniusEnabled it's a separate feature toggle")
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/riskgenius/remoteconfig/datasource/RiskGeniusRemoteConfigDataSourceLocal;", "Lbr/com/xpinc/riskgenius/remoteconfig/datasource/RiskGeniusRemoteConfigDataSource;", "Landroid/content/res/Resources;", "p0", "<init>", "(Landroid/content/res/Resources;)V", "Lio/reactivex/Maybe;", "Lbr/com/xpinc/riskgenius/remoteconfig/model/RiskGeniusRemoteConfigContentVO;", "ColorUtils", "()Lio/reactivex/Maybe;", "IsEnabledMessageCompanion", "Landroid/content/res/Resources;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RiskGeniusRemoteConfigDataSourceLocal implements RiskGeniusRemoteConfigDataSource {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Resources ColorUtilsCompanion;

    public RiskGeniusRemoteConfigDataSourceLocal(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        this.ColorUtilsCompanion = resources;
    }

    @Override // br.com.xpinc.riskgenius.remoteconfig.datasource.RiskGeniusRemoteConfigDataSource
    public final Maybe<RiskGeniusRemoteConfigContentVO> ColorUtils() {
        int i = 2 % 2;
        String string = this.ColorUtilsCompanion.getString(R.string.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.ColorUtilsCompanion.getString(R.string.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String string3 = this.ColorUtilsCompanion.getString(R.string.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        String string4 = this.ColorUtilsCompanion.getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        Maybe<RiskGeniusRemoteConfigContentVO> maybeJust = Maybe.just(new RiskGeniusRemoteConfigContentVO(string, string2, string3, string4, true));
        Intrinsics.checkNotNullExpressionValue(maybeJust, "");
        int i2 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return maybeJust;
    }
}
