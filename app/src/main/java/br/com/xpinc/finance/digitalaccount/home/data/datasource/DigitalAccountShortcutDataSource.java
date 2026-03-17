package br.com.xpinc.finance.digitalaccount.home.data.datasource;

import android.content.res.Resources;
import br.com.xpinc.finance.digitalaccount.R;
import br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeAction;
import br.com.xpinc.finance.navigations.deeplinks.pix.PixHomeDeeplink;
import br.com.xpinc.finance.navigations.deeplinks.transference.BankContactsHubDeeplink;
import br.com.xpinc.finance.navigations.deeplinks.transference.model.BankContactsLobbyType;
import br.com.xpinc.finance.navigations.model.deposit.ToDepositHubNavDirection;
import br.com.xpinc.finance.navigations.model.payment.HubType;
import br.com.xpinc.finance.navigations.model.payment.ToPaymentHubNavDirection;
import br.com.xpinc.financecomponenents.recycler.home.model.Shortcut;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u001b\u0010\f\u001a\u00020\u00048CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\u0012R\u001b\u0010\n\u001a\u00020\u00048CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/data/datasource/DigitalAccountShortcutDataSource;", "Lbr/com/xpinc/finance/digitalaccount/home/data/datasource/IDigitalAccountShortcutDataSource;", "Landroid/content/res/Resources;", "p0", "", "p1", "<init>", "(Landroid/content/res/Resources;Ljava/lang/String;)V", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/Shortcut;", "IsEnabledMessage", "()Ljava/util/List;", "IsEnabledMessageCompanion", "Landroid/content/res/Resources;", "ColorUtilsCompanion", "Ljava/lang/String;", "FlutterError", "Lkotlin/Lazy;", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountShortcutDataSource implements IDigitalAccountShortcutDataSource {
    private static int ColorUtils = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Resources ColorUtilsCompanion;

    @Inject
    public DigitalAccountShortcutDataSource(Resources resources, String str) {
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtilsCompanion = resources;
        this.FlutterError = str;
        this.IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.data.datasource.DigitalAccountShortcutDataSource$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 33;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    DigitalAccountShortcutDataSource.ColorUtilsCompanion(this.IsEnabledMessage);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                String strColorUtilsCompanion = DigitalAccountShortcutDataSource.ColorUtilsCompanion(this.IsEnabledMessage);
                int i3 = FlutterError + 79;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 51 / 0;
                }
                return strColorUtilsCompanion;
            }
        });
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.data.datasource.DigitalAccountShortcutDataSource$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 87;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                String strIsEnabledMessageCompanion = DigitalAccountShortcutDataSource.IsEnabledMessageCompanion(this.ColorUtils);
                int i4 = IsEnabledMessageCompanion + 79;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return strIsEnabledMessageCompanion;
            }
        });
    }

    private static final String ColorUtils(DigitalAccountShortcutDataSource digitalAccountShortcutDataSource) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountShortcutDataSource, "");
        String strColorUtils = new PixHomeDeeplink(digitalAccountShortcutDataSource.FlutterError).ColorUtils();
        int i2 = ColorUtils + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return strColorUtils;
    }

    private final String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return (String) this.IsEnabledMessageCompanion.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final String FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) this.IsEnabledMessage.getValue();
        int i4 = ColorUtils + 79;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    private static final String FlutterError(DigitalAccountShortcutDataSource digitalAccountShortcutDataSource) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountShortcutDataSource, "");
        String strFlutterError = new BankContactsHubDeeplink(digitalAccountShortcutDataSource.FlutterError, BankContactsLobbyType.TRANSFERENCE_LOBBY).FlutterError();
        int i2 = Messages_gKt + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return strFlutterError;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.data.datasource.IDigitalAccountShortcutDataSource
    public final List<Shortcut> IsEnabledMessage() {
        int i = 2 % 2;
        String[] stringArray = this.ColorUtilsCompanion.getStringArray(R.array.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(stringArray, "");
        int i2 = R.drawable._BOUNDARY;
        String str = stringArray[3];
        Intrinsics.checkNotNullExpressionValue(str, "");
        Shortcut shortcut = new Shortcut(i2, str, new DigitalAccountHomeAction.OnShortcut.DepositClicked(ToDepositHubNavDirection.INSTANCE));
        int i3 = R.drawable.ICustomTabsCallbackStubProxy;
        String str2 = stringArray[1];
        Intrinsics.checkNotNullExpressionValue(str2, "");
        Shortcut shortcut2 = new Shortcut(i3, str2, new DigitalAccountHomeAction.OnShortcut.TransferenceClicked(FlutterError()));
        int i4 = R.drawable._CREATION;
        String str3 = stringArray[0];
        Intrinsics.checkNotNullExpressionValue(str3, "");
        Shortcut shortcut3 = new Shortcut(i4, str3, new DigitalAccountHomeAction.OnShortcut.PaymentClicked(new ToPaymentHubNavDirection(HubType.PaymentsHub)));
        int i5 = R.drawable.ICustomTabsCallbackDefault;
        String str4 = stringArray[2];
        Intrinsics.checkNotNullExpressionValue(str4, "");
        List<Shortcut> listListOf = CollectionsKt.listOf((Object[]) new Shortcut[]{shortcut, shortcut2, shortcut3, new Shortcut(i5, str4, new DigitalAccountHomeAction.OnShortcut.PixClicked(IsEnabledMessageCompanion()))});
        int i6 = ColorUtils + 43;
        Messages_gKt = i6 % 128;
        if (i6 % 2 != 0) {
            return listListOf;
        }
        throw null;
    }

    public static /* synthetic */ String IsEnabledMessageCompanion(DigitalAccountShortcutDataSource digitalAccountShortcutDataSource) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError(digitalAccountShortcutDataSource);
        int i4 = ColorUtils + 73;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return strFlutterError;
    }

    public static /* synthetic */ String ColorUtilsCompanion(DigitalAccountShortcutDataSource digitalAccountShortcutDataSource) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = ColorUtils(digitalAccountShortcutDataSource);
        int i4 = Messages_gKt + 91;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 79 / 0;
        }
        return strColorUtils;
    }
}
