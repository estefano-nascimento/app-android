package br.com.xpinc.riskgenius.geniusoffline.data;

import android.content.res.Resources;
import br.com.xpinc.riskgenius.geniusoffline.data.model.InformativeContentVO;
import br.com.xpinc.riskgenius.riskgenius.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n"}, d2 = {"Lbr/com/xpinc/riskgenius/geniusoffline/data/GeniusOfflineContentRepositoryImpl;", "Lbr/com/xpinc/riskgenius/geniusoffline/data/GeniusOfflineContentRepository;", "Landroid/content/res/Resources;", "p0", "<init>", "(Landroid/content/res/Resources;)V", "Lbr/com/xpinc/riskgenius/geniusoffline/data/model/InformativeContentVO;", "FlutterError", "()Lbr/com/xpinc/riskgenius/geniusoffline/data/model/InformativeContentVO;", "IsEnabledMessageCompanion", "Landroid/content/res/Resources;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeniusOfflineContentRepositoryImpl implements GeniusOfflineContentRepository {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Resources FlutterError;

    public GeniusOfflineContentRepositoryImpl(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        this.FlutterError = resources;
    }

    @Override // br.com.xpinc.riskgenius.geniusoffline.data.GeniusOfflineContentRepository
    public final InformativeContentVO FlutterError() {
        int i = 2 % 2;
        String string = this.FlutterError.getString(R.string.Messages_gKt);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.FlutterError.getString(R.string.ToggleMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String resourceEntryName = this.FlutterError.getResourceEntryName(R.drawable.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(resourceEntryName, "");
        InformativeContentVO informativeContentVO = new InformativeContentVO(string, string2, resourceEntryName);
        int i2 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return informativeContentVO;
    }

    @Override // br.com.xpinc.riskgenius.geniusoffline.data.GeniusOfflineContentRepository
    public final InformativeContentVO IsEnabledMessageCompanion() {
        int i = 2 % 2;
        String string = this.FlutterError.getString(R.string.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.FlutterError.getString(R.string.ToggleMessage);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String resourceEntryName = this.FlutterError.getResourceEntryName(R.drawable.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(resourceEntryName, "");
        InformativeContentVO informativeContentVO = new InformativeContentVO(string, string2, resourceEntryName);
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return informativeContentVO;
    }
}
