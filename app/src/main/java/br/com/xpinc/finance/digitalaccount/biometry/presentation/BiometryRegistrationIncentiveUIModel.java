package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import android.content.res.Resources;
import br.com.xpinc.brands.model.support.BiometricsSupportEmail;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.finance.digitalaccount.R;
import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveButtonsVO;
import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveVO;
import br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO;
import br.com.xpinc.finance.navigations.deeplinks.home.InvestmentAccountWithDigitalAccountDeeplink;
import com.xpinc.soma.alerts.SomaAlert;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/BiometryRegistrationIncentiveUIModel;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/IBiometryRegistrationIncentiveUIModel;", "", "p0", "Landroid/content/res/Resources;", "p1", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p2", "<init>", "(Ljava/lang/String;Landroid/content/res/Resources;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO;", "ColorUtilsCompanion", "()Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveVO;", "FlutterError", "()Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveVO;", "ToggleMessage", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtils", "Lbr/com/xpinc/finance/navigations/deeplinks/home/InvestmentAccountWithDigitalAccountDeeplink;", "WakelockPlusApi", "()Lbr/com/xpinc/finance/navigations/deeplinks/home/InvestmentAccountWithDigitalAccountDeeplink;", "Ljava/lang/String;", "Landroid/content/res/Resources;", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BiometryRegistrationIncentiveUIModel implements IBiometryRegistrationIncentiveUIModel {
    private static int ColorUtils = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Resources FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;
    private final XpIncBrandsRepository IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    @Inject
    public BiometryRegistrationIncentiveUIModel(String str, Resources resources, XpIncBrandsRepository xpIncBrandsRepository) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.ColorUtils = str;
        this.FlutterError = resources;
        this.IsEnabledMessage = xpIncBrandsRepository;
        this.IsEnabledMessageCompanion = "Conta_Digital_Tapume_Antifraude";
    }

    @Override // br.com.xpinc.finance.digitalaccount.biometry.presentation.IBiometryRegistrationIncentiveUIModel
    public final SomaAlertVO ColorUtilsCompanion() {
        int i = 2 % 2;
        SomaAlertVO.SomaAlertResVO somaAlertResVO = new SomaAlertVO.SomaAlertResVO(R.string.IEngagementSignalsCallback_Parcel, SomaAlert.Gravity.Type.ColorUtils, 4000L, SomaAlert.Mode.Type.ColorUtilsCompanion);
        int i2 = ToggleMessage + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 50 / 0;
        }
        return somaAlertResVO;
    }

    @Override // br.com.xpinc.finance.digitalaccount.biometry.presentation.IBiometryRegistrationIncentiveUIModel
    public final BiometryRegistrationIncentiveVO FlutterError() {
        int i = 2 % 2;
        String string = this.FlutterError.getString(R.string.ICustomTabsCallbackStubProxy);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.FlutterError.getString(R.string.ICustomTabsService);
        BiometryRegistrationIncentiveButtonsVO biometryRegistrationIncentiveButtonsVO = new BiometryRegistrationIncentiveButtonsVO(this.FlutterError.getString(R.string.ICustomTabsCallbackStub), this.FlutterError.getString(R.string.ICustomTabsCallback_Parcel));
        int i2 = R.drawable.ICustomTabsServiceDefault;
        String str = this.IsEnabledMessageCompanion;
        String string3 = this.FlutterError.getString(R.string.ITrustedWebActivityCallback);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO = new BiometryRegistrationIncentiveVO(string, string2, biometryRegistrationIncentiveButtonsVO, string3, str, null, i2, true, 32, null);
        int i3 = ColorUtils + 93;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return biometryRegistrationIncentiveVO;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.biometry.presentation.IBiometryRegistrationIncentiveUIModel
    public final BiometryRegistrationIncentiveVO ToggleMessage() {
        int i = 2 % 2;
        String string = this.FlutterError.getString(R.string.IEngagementSignalsCallback);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.FlutterError.getString(R.string.ICustomTabsService_Parcel);
        Object obj = null;
        BiometryRegistrationIncentiveButtonsVO biometryRegistrationIncentiveButtonsVO = new BiometryRegistrationIncentiveButtonsVO(null, this.FlutterError.getString(R.string.ICustomTabsCallback_Parcel));
        int i2 = R.drawable.ICustomTabsServiceDefault;
        String str = this.IsEnabledMessageCompanion;
        String string3 = this.FlutterError.getString(R.string.ITrustedWebActivityCallback);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO = new BiometryRegistrationIncentiveVO(string, string2, biometryRegistrationIncentiveButtonsVO, string3, str, null, i2, false, 32, null);
        int i3 = ToggleMessage + 9;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return biometryRegistrationIncentiveVO;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.biometry.presentation.IBiometryRegistrationIncentiveUIModel
    public final BiometryRegistrationIncentiveVO IsEnabledMessageCompanion() {
        int i = 2 % 2;
        String string = this.FlutterError.getString(R.string.ICustomTabsCallback);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.FlutterError.getString(R.string.CoroutineDebuggingKt);
        BiometryRegistrationIncentiveButtonsVO biometryRegistrationIncentiveButtonsVO = new BiometryRegistrationIncentiveButtonsVO(this.FlutterError.getString(R.string.ICustomTabsServiceDefault), this.FlutterError.getString(R.string.ICustomTabsCallback_Parcel));
        int i2 = R.drawable.ICustomTabsCallback_Parcel;
        String str = this.IsEnabledMessageCompanion;
        String string3 = this.FlutterError.getString(R.string.ITrustedWebActivityCallback);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO = new BiometryRegistrationIncentiveVO(string, string2, biometryRegistrationIncentiveButtonsVO, string3, str, null, i2, false, 32, null);
        int i3 = ColorUtils + 33;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return biometryRegistrationIncentiveVO;
    }

    @Override // br.com.xpinc.finance.digitalaccount.biometry.presentation.IBiometryRegistrationIncentiveUIModel
    public final BiometryRegistrationIncentiveVO IsEnabledMessage() {
        int i = 2 % 2;
        String email = new BiometricsSupportEmail(this.IsEnabledMessage.ColorUtils()).getEmail();
        String string = this.FlutterError.getString(R.string._CREATION);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.FlutterError.getString(R.string._BOUNDARY, email);
        Object obj = null;
        BiometryRegistrationIncentiveButtonsVO biometryRegistrationIncentiveButtonsVO = new BiometryRegistrationIncentiveButtonsVO(null, this.FlutterError.getString(R.string.ICustomTabsCallback_Parcel));
        int i2 = R.drawable.ICustomTabsCallback_Parcel;
        String str = this.IsEnabledMessageCompanion;
        String string3 = this.FlutterError.getString(R.string.ITrustedWebActivityCallback);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO = new BiometryRegistrationIncentiveVO(string, string2, biometryRegistrationIncentiveButtonsVO, string3, str, null, i2, false, 32, null);
        int i3 = ColorUtils + 123;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return biometryRegistrationIncentiveVO;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.biometry.presentation.IBiometryRegistrationIncentiveUIModel
    public final BiometryRegistrationIncentiveVO ColorUtils() {
        int i = 2 % 2;
        String string = this.FlutterError.getString(R.string.ICustomTabsCallbackDefault);
        Intrinsics.checkNotNullExpressionValue(string, "");
        BiometryRegistrationIncentiveButtonsVO biometryRegistrationIncentiveButtonsVO = new BiometryRegistrationIncentiveButtonsVO(this.FlutterError.getString(R.string.ITrustedWebActivityServiceStub), null);
        int i2 = R.drawable.ICustomTabsCallback_Parcel;
        String str = this.IsEnabledMessageCompanion;
        String string2 = this.FlutterError.getString(R.string.ITrustedWebActivityCallback);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO = new BiometryRegistrationIncentiveVO(string, null, biometryRegistrationIncentiveButtonsVO, string2, str, null, i2, false, 32, null);
        int i3 = ToggleMessage + 63;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 72 / 0;
        }
        return biometryRegistrationIncentiveVO;
    }

    @Override // br.com.xpinc.finance.digitalaccount.biometry.presentation.IBiometryRegistrationIncentiveUIModel
    public final InvestmentAccountWithDigitalAccountDeeplink WakelockPlusApi() {
        int i = 2 % 2;
        InvestmentAccountWithDigitalAccountDeeplink investmentAccountWithDigitalAccountDeeplink = new InvestmentAccountWithDigitalAccountDeeplink(this.ColorUtils, true, false);
        int i2 = ToggleMessage + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountWithDigitalAccountDeeplink;
    }
}
