package br.com.xpinc.riskgenius.simulate.presentation;

import android.content.Context;
import android.media.AudioManager;
import br.com.xpinc.riskgenius.simulate.domain.model.SimulateTextContent;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1 implements Function1 {
    public static int ColorUtils = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    public static int IsEnabledMessageCompanion;
    public final /* synthetic */ PortfolioRiskBottomSheetView ColorUtilsCompanion;

    public static int IsEnabledMessageCompanion() {
        int i = ColorUtils;
        int i2 = i % 6526019;
        ColorUtils = i + 1;
        if (i2 != 0) {
            return IsEnabledMessageCompanion;
        }
        int ringerMode = ((AudioManager) ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getSystemService(MimeTypes.BASE_TYPE_AUDIO)).getRingerMode();
        IsEnabledMessageCompanion = ringerMode;
        return ringerMode;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = PortfolioRiskBottomSheetView.ColorUtilsCompanion(this.ColorUtilsCompanion, (SimulateTextContent) obj);
        int i4 = FlutterError + 109;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public /* synthetic */ PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1(PortfolioRiskBottomSheetView portfolioRiskBottomSheetView) {
        this.ColorUtilsCompanion = portfolioRiskBottomSheetView;
    }
}
