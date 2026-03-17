package br.com.xpinc.riskgenius.simulate.domain.mapper;

import br.com.xpinc.riskgenius.geniusoffline.data.model.InformativeContentVO;
import br.com.xpinc.riskgenius.remoteconfig.model.RiskGeniusRemoteConfigContentVO;
import br.com.xpinc.riskgenius.simulate.domain.model.CardRiskContent;
import br.com.xpinc.riskgenius.simulate.domain.model.CardScoreContent;
import br.com.xpinc.riskgenius.simulate.domain.model.GeniusState;
import br.com.xpinc.riskgenius.simulate.domain.model.InvestorProfile;
import br.com.xpinc.riskgenius.simulate.domain.model.InvestorProfileContent;
import br.com.xpinc.riskgenius.simulate.domain.model.RequestSimulate;
import br.com.xpinc.riskgenius.simulate.domain.model.RiskOperationContent;
import br.com.xpinc.riskgenius.simulate.domain.model.SimulateRiskContent;
import br.com.xpinc.riskgenius.simulate.domain.model.SimulateTextContent;
import br.com.xpinc.riskgenius.simulate.domain.model.TextContent;
import br.com.xpinc.riskgenius.simulate.model.InvestorProfileContentVO;
import br.com.xpinc.riskgenius.simulate.model.InvestorProfileVO;
import br.com.xpinc.riskgenius.simulate.model.RequestSimulateVO;
import br.com.xpinc.riskgenius.simulate.model.RiskOperationContentVO;
import br.com.xpinc.riskgenius.simulate.model.SimulateContentVO;
import br.com.xpinc.riskgenius.simulate.model.SimulateResultVO;
import br.com.xpinc.riskgenius.simulate.model.TermContentVO;
import br.com.xpinc.riskgenius.simulate.model.TextContentVO;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import io.flutter.plugins.webviewflutter.PigeonApiWebResourceError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001aI\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\u000e\u001a\u00020\r*\u00020\n¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u000e\u001a\u00020\u0011*\u00020\u0010¢\u0006\u0004\b\u000e\u0010\u0012\u001a\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001c\u001a\u00020\u001f*\u00020\u001eH\u0002¢\u0006\u0004\b\u001c\u0010 \u001a\u0013\u0010\u0018\u001a\u00020\"*\u00020!H\u0002¢\u0006\u0004\b\u0018\u0010#\u001a\u0015\u0010\u000b\u001a\u00020%*\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b\u000b\u0010&\u001a\u0015\u0010\u0018\u001a\u00020%*\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b\u0018\u0010(\u001a\u0019\u0010\u0018\u001a\u00020\u0011*\u00020)2\u0006\u0010\u0001\u001a\u00020*¢\u0006\u0004\b\u0018\u0010+\u001a\u0019\u0010\u001c\u001a\u00020\u0011*\u00020)2\u0006\u0010\u0001\u001a\u00020*¢\u0006\u0004\b\u001c\u0010+"}, d2 = {"", "p0", "p1", "p2", "p3", "", "p4", "", "p5", "p6", "Lbr/com/xpinc/riskgenius/simulate/domain/model/RequestSimulate;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DZZ)Lbr/com/xpinc/riskgenius/simulate/domain/model/RequestSimulate;", "Lbr/com/xpinc/riskgenius/simulate/model/RequestSimulateVO;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/riskgenius/simulate/domain/model/RequestSimulate;)Lbr/com/xpinc/riskgenius/simulate/model/RequestSimulateVO;", "Lbr/com/xpinc/riskgenius/simulate/model/SimulateResultVO;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateRiskContent;", "(Lbr/com/xpinc/riskgenius/simulate/model/SimulateResultVO;)Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateRiskContent;", "Lbr/com/xpinc/riskgenius/simulate/model/SimulateContentVO;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/CardRiskContent;", "IsEnabledMessage", "(Lbr/com/xpinc/riskgenius/simulate/model/SimulateContentVO;)Lbr/com/xpinc/riskgenius/simulate/domain/model/CardRiskContent;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/CardScoreContent;", "ColorUtilsCompanion", "(Lbr/com/xpinc/riskgenius/simulate/model/SimulateContentVO;)Lbr/com/xpinc/riskgenius/simulate/domain/model/CardScoreContent;", "Lbr/com/xpinc/riskgenius/simulate/model/RiskOperationContentVO;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/RiskOperationContent;", "ColorUtils", "(Lbr/com/xpinc/riskgenius/simulate/model/RiskOperationContentVO;)Lbr/com/xpinc/riskgenius/simulate/domain/model/RiskOperationContent;", "Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileVO;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/InvestorProfile;", "(Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileVO;)Lbr/com/xpinc/riskgenius/simulate/domain/model/InvestorProfile;", "Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileContentVO;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/InvestorProfileContent;", "(Lbr/com/xpinc/riskgenius/simulate/model/InvestorProfileContentVO;)Lbr/com/xpinc/riskgenius/simulate/domain/model/InvestorProfileContent;", "Lbr/com/xpinc/riskgenius/simulate/model/TextContentVO;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent;", "(Lbr/com/xpinc/riskgenius/simulate/model/TextContentVO;)Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent;", "Lbr/com/xpinc/riskgenius/simulate/model/TermContentVO;", "(Lbr/com/xpinc/riskgenius/simulate/model/TermContentVO;)Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent;", "Lbr/com/xpinc/riskgenius/remoteconfig/model/RiskGeniusRemoteConfigContentVO;", "Lbr/com/xpinc/riskgenius/geniusoffline/data/model/InformativeContentVO;", "(Lbr/com/xpinc/riskgenius/remoteconfig/model/RiskGeniusRemoteConfigContentVO;Lbr/com/xpinc/riskgenius/geniusoffline/data/model/InformativeContentVO;)Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateRiskContent;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class GenioSimulateMapperKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i4;
        int i8 = ~i5;
        int i9 = (~(i7 | i8)) | i;
        int i10 = i5 | i7;
        int i11 = (~(i5 | i)) | (~(i7 | (~i) | i8)) | (~(i | i4));
        int i12 = i + i4 + i2 + (764943627 * i6) + (189947931 * i3);
        int i13 = i12 * i12;
        int i14 = ((i * (-973936384)) - 801505280) + ((-973936384) * i4) + (1838296578 * i9) + (1228335359 * i10) + ((-1228335359) * i11) + (2092695552 * i2) + ((-1475084288) * i6) + ((-1479278592) * i3) + ((-626393088) * i13);
        int i15 = (i * 1860537600) + 224780607 + (i4 * 1860537600) + (i9 * 1034) + (i10 * AppToAppConstants.ERROR_AUTH_CODE_INVALID) + (i11 * 517) + (i2 * 1860538117) + (i6 * (-1861700041)) + (i3 * (-831392377)) + (i13 * 995229696);
        return i14 + ((i15 * i15) * 1053163520) != 1 ? IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    public static final RequestSimulate FlutterError(String str, String str2, String str3, String str4, double d, boolean z, boolean z2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtils = i2 % 128;
        String str5 = "";
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str4, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str4, "");
        String str6 = str2 == null ? "" : str2;
        if (str3 == null) {
            int i3 = ColorUtils;
            int i4 = i3 + 35;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 51;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        } else {
            str5 = str3;
        }
        return new RequestSimulate(str, str6, str5, str4, d, z, z2);
    }

    public static final RequestSimulateVO IsEnabledMessageCompanion(RequestSimulate requestSimulate) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(requestSimulate, "");
        RequestSimulateVO requestSimulateVO = new RequestSimulateVO(requestSimulate.getTicker(), requestSimulate.getTermClass(), requestSimulate.getClassOrAsset(), requestSimulate.getSuitabilityTypeDescription(), requestSimulate.getInvestedAmount(), requestSimulate.isScheduledOrder());
        int i2 = IsEnabledMessage + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return requestSimulateVO;
    }

    public static final SimulateRiskContent IsEnabledMessageCompanion(SimulateResultVO simulateResultVO) {
        String checkbox;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(simulateResultVO, "");
        CardRiskContent cardRiskContentIsEnabledMessage = IsEnabledMessage(simulateResultVO.getContent());
        boolean shouldForce = simulateResultVO.getContent().getBottomSheet().getShouldForce();
        SimulateTextContent simulateTextContentFlutterError = FlutterError(simulateResultVO.getContent().getAlert());
        SimulateTextContent simulateTextContentColorUtilsCompanion = ColorUtilsCompanion(simulateResultVO.getContent().getTerm());
        SimulateTextContent simulateTextContentFlutterError2 = FlutterError(simulateResultVO.getContent().getDisclaimer());
        TermContentVO term = simulateResultVO.getContent().getTerm();
        if (term != null) {
            int i4 = IsEnabledMessage + 113;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                checkbox = term.getCheckbox();
                int i5 = 82 / 0;
            } else {
                checkbox = term.getCheckbox();
            }
        } else {
            int i6 = IsEnabledMessage + 121;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            checkbox = null;
        }
        String str = checkbox;
        String state = simulateResultVO.getState();
        GeniusState.Companion companion = GeniusState.INSTANCE;
        return new SimulateRiskContent(state, cardRiskContentIsEnabledMessage, shouldForce, simulateTextContentFlutterError, simulateTextContentColorUtilsCompanion, simulateTextContentFlutterError2, str, GeniusState.Companion.ColorUtilsCompanion(simulateResultVO.getState()));
    }

    private static final CardRiskContent IsEnabledMessage(SimulateContentVO simulateContentVO) {
        int i = 2 % 2;
        CardRiskContent cardRiskContent = new CardRiskContent(simulateContentVO.getBottomSheet().getTitle(), ColorUtilsCompanion(simulateContentVO));
        int i2 = IsEnabledMessage + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return cardRiskContent;
    }

    private static final CardScoreContent ColorUtilsCompanion(SimulateContentVO simulateContentVO) {
        int i = 2 % 2;
        RiskOperationContent riskOperationContentColorUtils = ColorUtils(simulateContentVO.getPortfolioRiskBeforeOperation());
        RiskOperationContent riskOperationContentColorUtils2 = ColorUtils(simulateContentVO.getPortfolioRiskAfterOperation());
        Object[] objArr = {simulateContentVO.getInvestorProfile()};
        CardScoreContent cardScoreContent = new CardScoreContent(riskOperationContentColorUtils, riskOperationContentColorUtils2, (InvestorProfile) FlutterError(861765342, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), -861765342, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), objArr));
        int i2 = ColorUtils + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return cardScoreContent;
    }

    private static final RiskOperationContent ColorUtils(RiskOperationContentVO riskOperationContentVO) {
        int i = 2 % 2;
        RiskOperationContent riskOperationContent = new RiskOperationContent(riskOperationContentVO.getLabel(), riskOperationContentVO.getValue());
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return riskOperationContent;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        InvestorProfileVO investorProfileVO = (InvestorProfileVO) objArr[0];
        int i = 2 % 2;
        Object[] objArr2 = {investorProfileVO.getPolicy()};
        InvestorProfileContent investorProfileContent = (InvestorProfileContent) FlutterError(-1437365542, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), 1437365543, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), objArr2);
        Object[] objArr3 = {investorProfileVO.getProfile()};
        InvestorProfile investorProfile = new InvestorProfile(investorProfileContent, (InvestorProfileContent) FlutterError(-1437365542, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), 1437365543, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), objArr3));
        int i2 = ColorUtils + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return investorProfile;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        InvestorProfileContentVO investorProfileContentVO = (InvestorProfileContentVO) objArr[0];
        int i = 2 % 2;
        InvestorProfileContent investorProfileContent = new InvestorProfileContent(investorProfileContentVO.getLimit(), investorProfileContentVO.getLimitLabel(), investorProfileContentVO.getName(), investorProfileContentVO.getIcon());
        int i2 = ColorUtils + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 2 / 0;
        }
        return investorProfileContent;
    }

    private static final SimulateTextContent FlutterError(TextContentVO textContentVO) {
        SimulateTextContent.Empty full;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (textContentVO != null) {
            full = new SimulateTextContent.Full(new TextContent(textContentVO.getIcon(), textContentVO.getTitle(), textContentVO.getContent()));
        } else {
            full = SimulateTextContent.Empty.INSTANCE;
        }
        int i3 = ColorUtils + 119;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return full;
    }

    private static final SimulateTextContent ColorUtilsCompanion(TermContentVO termContentVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (termContentVO != null) {
            return new SimulateTextContent.Full(new TextContent(termContentVO.getIcon(), termContentVO.getTitle(), termContentVO.getContent()));
        }
        SimulateTextContent.Empty empty = SimulateTextContent.Empty.INSTANCE;
        int i4 = ColorUtils + 107;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return empty;
        }
        int i5 = 2 % 4;
        return empty;
    }

    public static final SimulateRiskContent ColorUtilsCompanion(RiskGeniusRemoteConfigContentVO riskGeniusRemoteConfigContentVO, InformativeContentVO informativeContentVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(riskGeniusRemoteConfigContentVO, "");
        Intrinsics.checkNotNullParameter(informativeContentVO, "");
        CardRiskContent cardRiskContent = new CardRiskContent(riskGeniusRemoteConfigContentVO.getBottomSheetTitle(), null);
        SimulateTextContent.Empty empty = SimulateTextContent.Empty.INSTANCE;
        SimulateTextContent.Full full = new SimulateTextContent.Full(new TextContent(informativeContentVO.getIcon(), informativeContentVO.getTitle(), riskGeniusRemoteConfigContentVO.getAgressiveMessage()));
        SimulateTextContent.Empty empty2 = SimulateTextContent.Empty.INSTANCE;
        String walletRiskState = informativeContentVO.getWalletRiskState();
        GeniusState.Companion companion = GeniusState.INSTANCE;
        SimulateRiskContent simulateRiskContent = new SimulateRiskContent(walletRiskState, cardRiskContent, true, empty, full, empty2, null, GeniusState.Companion.ColorUtilsCompanion(informativeContentVO.getWalletRiskState()));
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return simulateRiskContent;
    }

    public static final SimulateRiskContent ColorUtils(RiskGeniusRemoteConfigContentVO riskGeniusRemoteConfigContentVO, InformativeContentVO informativeContentVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(riskGeniusRemoteConfigContentVO, "");
        Intrinsics.checkNotNullParameter(informativeContentVO, "");
        Object obj = null;
        CardRiskContent cardRiskContent = new CardRiskContent(riskGeniusRemoteConfigContentVO.getBottomSheetTitle(), null);
        SimulateTextContent.Empty empty = SimulateTextContent.Empty.INSTANCE;
        SimulateTextContent.Full full = new SimulateTextContent.Full(new TextContent(informativeContentVO.getIcon(), informativeContentVO.getTitle(), riskGeniusRemoteConfigContentVO.getModerateMessage()));
        SimulateTextContent.Empty empty2 = SimulateTextContent.Empty.INSTANCE;
        String moderateCheckBoxMessage = riskGeniusRemoteConfigContentVO.getModerateCheckBoxMessage();
        String walletRiskState = informativeContentVO.getWalletRiskState();
        GeniusState.Companion companion = GeniusState.INSTANCE;
        SimulateRiskContent simulateRiskContent = new SimulateRiskContent(walletRiskState, cardRiskContent, true, empty, full, empty2, moderateCheckBoxMessage, GeniusState.Companion.ColorUtilsCompanion(informativeContentVO.getWalletRiskState()));
        int i2 = IsEnabledMessage + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return simulateRiskContent;
        }
        obj.hashCode();
        throw null;
    }

    private static final InvestorProfileContent ColorUtilsCompanion(InvestorProfileContentVO investorProfileContentVO) {
        Object[] objArr = {investorProfileContentVO};
        return (InvestorProfileContent) FlutterError(-1437365542, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), 1437365543, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), objArr);
    }

    private static final InvestorProfile ColorUtils(InvestorProfileVO investorProfileVO) {
        Object[] objArr = {investorProfileVO};
        return (InvestorProfile) FlutterError(861765342, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), -861765342, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), objArr);
    }
}
