package br.com.xpinc.finance.digitalaccount.home.presentation.pattern;

import android.content.res.Resources;
import br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IDigitalAccountFeatureToggle;
import br.com.xpinc.finance.digitalaccount.R;
import br.com.xpinc.finance.digitalaccount.home.domain.pattern.IDigitalAccountHomeUIModel;
import br.com.xpinc.finance.extensions.FinanceCurrencyExtKt;
import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.finance.transference.ui.components.vo.InfoSheetVO;
import br.com.xpinc.financecomponenents.patterns.OnBankCardAction;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.shortcuts.sm.SomaShortcutSMVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\n\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u000e\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001d"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/DigitalAccountHomeUIModel;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/IDigitalAccountHomeUIModel;", "Landroid/content/res/Resources;", "p0", "Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IDigitalAccountFeatureToggle;", "p1", "<init>", "(Landroid/content/res/Resources;Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IDigitalAccountFeatureToggle;)V", "Lbr/com/xpinc/financecomponenents/patterns/OnBankCardAction;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/financecomponenents/patterns/OnBankCardAction;)Ljava/lang/String;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/ClipboardData;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/model/ShowClipboardBannerVO;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/ClipboardData;)Lbr/com/xpinc/finance/digitalaccount/home/presentation/model/ShowClipboardBannerVO;", "", "(Ljava/lang/String;)Z", "FlutterError", "(Ljava/lang/String;)Ljava/lang/String;", "(ZLjava/lang/String;)Z", "Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO$Normal;", "IsEnabledMessage", "()Lcom/xpinc/soma/shortcuts/sm/SomaShortcutSMVO$Normal;", "", "Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;", "ColorUtils", "(D)Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;", "Landroid/content/res/Resources;", "Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IDigitalAccountFeatureToggle;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountHomeUIModel implements IDigitalAccountHomeUIModel {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IDigitalAccountFeatureToggle IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Resources FlutterError;

    @Inject
    public DigitalAccountHomeUIModel(Resources resources, IDigitalAccountFeatureToggle iDigitalAccountFeatureToggle) {
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountFeatureToggle, "");
        this.FlutterError = resources;
        this.IsEnabledMessageCompanion = iDigitalAccountFeatureToggle;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/DigitalAccountHomeUIModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.pattern.IDigitalAccountHomeUIModel
    public final String ColorUtilsCompanion(OnBankCardAction p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            boolean z = p0 instanceof OnBankCardAction.CopyAccountClicked;
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof OnBankCardAction.CopyAccountClicked) {
            String string = this.FlutterError.getString(R.string.ColorUtils);
            Intrinsics.checkNotNullExpressionValue(string, "");
            return string;
        }
        if (!(p0 instanceof OnBankCardAction.CopyBranchClicked)) {
            throw new NoWhenBranchMatchedException();
        }
        int i3 = FlutterError + 33;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            String string2 = this.FlutterError.getString(R.string.ICustomTabsServiceStub);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            return string2;
        }
        String string3 = this.FlutterError.getString(R.string.ICustomTabsServiceStub);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        int i4 = 51 / 0;
        return string3;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // br.com.xpinc.finance.digitalaccount.home.domain.pattern.IDigitalAccountHomeUIModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.finance.digitalaccount.home.presentation.model.ShowClipboardBannerVO IsEnabledMessageCompanion(br.com.xpinc.finance.digitalaccount.home.presentation.pattern.clipboard.ClipboardData r9) {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.digitalaccount.home.presentation.pattern.DigitalAccountHomeUIModel.ToggleMessageCompanion
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.pattern.DigitalAccountHomeUIModel.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r2)
            boolean r1 = r9 instanceof br.com.xpinc.finance.digitalaccount.home.presentation.pattern.clipboard.ClipboardData.Billet
            r2 = 91
            int r2 = r2 / 0
            if (r1 == 0) goto L33
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r2)
            boolean r1 = r9 instanceof br.com.xpinc.finance.digitalaccount.home.presentation.pattern.clipboard.ClipboardData.Billet
            if (r1 == 0) goto L33
        L23:
            int r4 = br.com.xpinc.finance.digitalaccount.R.drawable.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r5 = br.com.xpinc.finance.digitalaccount.R.string.WakelockPlusApiCompanioncodec2
            int r6 = br.com.xpinc.finance.digitalaccount.R.string.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r7 = br.com.xpinc.finance.digitalaccount.R.string.WakelockPlusApiCompanionExternalSyntheticLambda0
            br.com.xpinc.finance.digitalaccount.home.presentation.model.ShowClipboardBannerVO r1 = new br.com.xpinc.finance.digitalaccount.home.presentation.model.ShowClipboardBannerVO
            r2 = r1
            r3 = r9
            r2.<init>(r3, r4, r5, r6, r7)
            goto L46
        L33:
            boolean r1 = r9 instanceof br.com.xpinc.finance.digitalaccount.home.presentation.pattern.clipboard.ClipboardData.PixCopyAndPaste
            if (r1 == 0) goto L50
            int r4 = br.com.xpinc.finance.digitalaccount.R.drawable.CoroutineDebuggingKt
            int r5 = br.com.xpinc.finance.digitalaccount.R.string.AudioAttributesImplApi21Parcelizer
            int r6 = br.com.xpinc.finance.digitalaccount.R.string.AudioAttributesCompatParcelizer
            int r7 = br.com.xpinc.finance.digitalaccount.R.string.INotificationSideChannelStubProxy
            br.com.xpinc.finance.digitalaccount.home.presentation.model.ShowClipboardBannerVO r1 = new br.com.xpinc.finance.digitalaccount.home.presentation.model.ShowClipboardBannerVO
            r2 = r1
            r3 = r9
            r2.<init>(r3, r4, r5, r6, r7)
        L46:
            int r9 = br.com.xpinc.finance.digitalaccount.home.presentation.pattern.DigitalAccountHomeUIModel.ToggleMessageCompanion
            int r9 = r9 + 67
            int r2 = r9 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.pattern.DigitalAccountHomeUIModel.FlutterError = r2
            int r9 = r9 % r0
            return r1
        L50:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.home.presentation.pattern.DigitalAccountHomeUIModel.IsEnabledMessageCompanion(br.com.xpinc.finance.digitalaccount.home.presentation.pattern.clipboard.ClipboardData):br.com.xpinc.finance.digitalaccount.home.presentation.model.ShowClipboardBannerVO");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    @Override // br.com.xpinc.finance.digitalaccount.home.domain.pattern.IDigitalAccountHomeUIModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean ColorUtilsCompanion(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.digitalaccount.home.presentation.pattern.DigitalAccountHomeUIModel.FlutterError
            int r1 = r1 + 81
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.pattern.DigitalAccountHomeUIModel.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 1
            java.lang.String r4 = ""
            if (r1 != 0) goto L21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r4)
            br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IDigitalAccountFeatureToggle r1 = r6.IsEnabledMessageCompanion
            boolean r1 = r1.IsEnabledMessage()
            r4 = 98
            int r4 = r4 / r2
            if (r1 == 0) goto L4c
            goto L2d
        L21:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r4)
            br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IDigitalAccountFeatureToggle r1 = r6.IsEnabledMessageCompanion
            boolean r1 = r1.IsEnabledMessage()
            if (r1 == r3) goto L2d
            goto L4c
        L2d:
            double r4 = br.com.xpinc.finance.extensions.FinanceStringExtKt.IsEnabledMessage(r7)
            java.lang.Double r7 = java.lang.Double.valueOf(r4)
            r4 = 0
            java.lang.Double r1 = java.lang.Double.valueOf(r4)
            boolean r7 = r7.equals(r1)
            if (r7 == 0) goto L4c
            int r7 = br.com.xpinc.finance.digitalaccount.home.presentation.pattern.DigitalAccountHomeUIModel.ToggleMessageCompanion
            int r7 = r7 + 57
            int r1 = r7 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.pattern.DigitalAccountHomeUIModel.FlutterError = r1
            int r7 = r7 % r0
            r2 = r3
            goto L55
        L4c:
            int r7 = br.com.xpinc.finance.digitalaccount.home.presentation.pattern.DigitalAccountHomeUIModel.FlutterError
            int r7 = r7 + 11
            int r1 = r7 % 128
            br.com.xpinc.finance.digitalaccount.home.presentation.pattern.DigitalAccountHomeUIModel.ToggleMessageCompanion = r1
            int r7 = r7 % r0
        L55:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.home.presentation.pattern.DigitalAccountHomeUIModel.ColorUtilsCompanion(java.lang.String):boolean");
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.pattern.IDigitalAccountHomeUIModel
    public final String FlutterError(String p0) {
        String string;
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Resources resources = this.FlutterError;
            int i3 = R.string.read;
            Object[] objArr = new Object[1];
            objArr[1] = p0;
            string = resources.getString(i3, objArr);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            string = this.FlutterError.getString(R.string.read, p0);
        }
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.pattern.IDigitalAccountHomeUIModel
    public final boolean IsEnabledMessageCompanion(boolean p0, String p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p1, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p1, "");
        boolean z = !(p0 ^ true) && FinanceStringExtKt.IsEnabledMessage(p1) < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        int i3 = ToggleMessageCompanion + 75;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return z;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.pattern.IDigitalAccountHomeUIModel
    public final SomaShortcutSMVO.Normal IsEnabledMessage() {
        int i = 2 % 2;
        String string = this.FlutterError.getString(R.string.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaShortcutSMVO.Normal normal = new SomaShortcutSMVO.Normal(string, R.drawable.ICustomTabsCallback);
        int i2 = ToggleMessageCompanion + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 82 / 0;
        }
        return normal;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.pattern.IDigitalAccountHomeUIModel
    public final InfoSheetVO ColorUtils(double p0) {
        int i = 2 % 2;
        String string = this.FlutterError.getString(R.string.IPostMessageServiceStub);
        Intrinsics.checkNotNullExpressionValue(string, "");
        InfoSheetVO infoSheetVO = new InfoSheetVO(string, FinanceCurrencyExtKt.IsEnabledMessage(p0, null, null, 3));
        int i2 = ToggleMessageCompanion + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return infoSheetVO;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
