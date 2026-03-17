package br.com.xpinc.finance.transference.lobby.domain.interactor;

import br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceBetweenMyAccountsDeeplink;
import br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceChooseTypeHostDeeplink;
import br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceFromInvestmentAccountDeeplink;
import br.com.xpinc.finance.remoteconfig.transfer.IBetweenMyAccountsFeatureToggle;
import br.com.xpinc.finance.transference.commons.model.IntentOptions;
import br.com.xpinc.finance.transference.commons.model.NavigateUsing;
import br.com.xpinc.finance.transference.commons.model.TransferType;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import com.adobe.marketing.mobile.services.ui.common.PresentationObserver;
import io.reactivex.Single;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u0019\u0010\u0013\u001a\f\u0012\b\u0012\u0006*\u00020\u00120\u00120\fH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ\u0019\u0010\u0014\u001a\f\u0012\b\u0012\u0006*\u00020\u00120\u00120\fH\u0016¢\u0006\u0004\b\u0014\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u0014\u0010\u0013\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018"}, d2 = {"Lbr/com/xpinc/finance/transference/lobby/domain/interactor/BankTransferLobbyInteractor;", "Lbr/com/xpinc/finance/transference/lobby/domain/interactor/IBankTransferLobbyInteractor;", "Lbr/com/xpinc/finance/remoteconfig/transfer/IBetweenMyAccountsFeatureToggle;", "p0", "", "p1", "", "p2", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p3", "<init>", "(Lbr/com/xpinc/finance/remoteconfig/transfer/IBetweenMyAccountsFeatureToggle;ILjava/lang/String;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/commons/model/NavigateUsing;", "IsEnabledMessage", "()Lio/reactivex/Single;", "ColorUtilsCompanion", "FlutterError", "", "ColorUtils", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/remoteconfig/transfer/IBetweenMyAccountsFeatureToggle;", "I", "Ljava/lang/String;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankTransferLobbyInteractor implements IBankTransferLobbyInteractor {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;
    private final IBetweenMyAccountsFeatureToggle FlutterError;
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CustomerCache ColorUtils;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i4;
        int i8 = ~(i7 | i2);
        int i9 = (~(i7 | i)) | i8;
        int i10 = ~i2;
        int i11 = ~i;
        int i12 = i9 | (~(i10 | i11 | i4));
        int i13 = ~(i7 | i10 | i11);
        int i14 = i10 | i4;
        int i15 = (~(i | i14)) | i13;
        int i16 = (~i14) | i8;
        int i17 = i4 + i2 + i6 + ((-327997910) * i5) + ((-604038433) * i3);
        int i18 = i17 * i17;
        int i19 = ((i4 * 234895570) - 128974848) + (234895570 * i2) + (i12 * 695176798) + (695176798 * i15) + ((-347588399) * i16) + (582483968 * i6) + (36700160 * i5) + ((-297271296) * i3) + (1302134784 * i18);
        int i20 = (i4 * (-238133666)) + 182491156 + (i2 * (-238133666)) + (i12 * (-1294)) + (i15 * (-1294)) + (i16 * 647) + (i6 * (-238134313)) + (i5 * (-1022231738)) + (i3 * 4118089) + (i18 * (-35979264));
        return i19 + ((i20 * i20) * 1404239872) != 1 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Inject
    public BankTransferLobbyInteractor(IBetweenMyAccountsFeatureToggle iBetweenMyAccountsFeatureToggle, int i, String str, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(iBetweenMyAccountsFeatureToggle, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.FlutterError = iBetweenMyAccountsFeatureToggle;
        this.IsEnabledMessageCompanion = i;
        this.IsEnabledMessage = str;
        this.ColorUtils = customerCache;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/lobby/domain/interactor/BankTransferLobbyInteractor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.transference.lobby.domain.interactor.IBankTransferLobbyInteractor
    public final Single<NavigateUsing> IsEnabledMessage() {
        final boolean z;
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.IsEnabledMessageCompanion;
        if (i4 != 0) {
            z = true;
            if (i4 != 1) {
                StringBuilder sb = new StringBuilder("Unknown type: ");
                sb.append(i4);
                throw new RuntimeException(sb.toString());
            }
        } else {
            z = false;
        }
        Single<NavigateUsing> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.lobby.domain.interactor.BankTransferLobbyInteractor$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 33;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                NavigateUsing navigateUsingIsEnabledMessageCompanion = BankTransferLobbyInteractor.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, z);
                int i8 = IsEnabledMessage + 91;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    return navigateUsingIsEnabledMessageCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i5 = ColorUtilsCompanion + 85;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return singleFromCallable;
        }
        throw null;
    }

    private static final NavigateUsing IsEnabledMessage(BankTransferLobbyInteractor bankTransferLobbyInteractor, boolean z) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bankTransferLobbyInteractor, "");
        boolean zIsEnabledMessage = bankTransferLobbyInteractor.FlutterError.IsEnabledMessage();
        if (!zIsEnabledMessage) {
            if (zIsEnabledMessage) {
                throw new NoWhenBranchMatchedException();
            }
            return new NavigateUsing.Intent(IntentOptions.WITH_MAINTENANCE_SCREEN_BLOCKER);
        }
        int i4 = ColorUtilsCompanion + 1;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return bankTransferLobbyInteractor.FlutterError.ColorUtils() ? new NavigateUsing.FlutterIntent("/finance/transference_between_accounts") : new NavigateUsing.DeepLink(new TransferenceBetweenMyAccountsDeeplink(bankTransferLobbyInteractor.IsEnabledMessage, z).ColorUtils());
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        String str = (String) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        NavigateUsing.DeepLink deepLink = new NavigateUsing.DeepLink(str);
        int i2 = Messages_gKt + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 92 / 0;
        }
        return deepLink;
    }

    @Override // br.com.xpinc.finance.transference.lobby.domain.interactor.IBankTransferLobbyInteractor
    public final Single<NavigateUsing> ColorUtilsCompanion() {
        final String strColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = this.IsEnabledMessageCompanion;
        if (i2 != 0) {
            int i3 = ColorUtilsCompanion + 5;
            Messages_gKt = i3 % 128;
            if (i3 % 2 != 0 ? i2 != 1 : i2 != 1) {
                StringBuilder sb = new StringBuilder("Unknow type: ");
                sb.append(i2);
                throw new RuntimeException(sb.toString());
            }
            strColorUtilsCompanion = new TransferenceChooseTypeHostDeeplink(this.IsEnabledMessage, TransferType.MY_SELF.ordinal()).ColorUtilsCompanion();
        } else {
            strColorUtilsCompanion = new TransferenceFromInvestmentAccountDeeplink(this.IsEnabledMessage).ColorUtilsCompanion();
        }
        Single<NavigateUsing> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.lobby.domain.interactor.BankTransferLobbyInteractor$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 97;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    Object[] objArr = {strColorUtilsCompanion};
                    return (NavigateUsing) BankTransferLobbyInteractor.IsEnabledMessage(PresentationObserver.Companion.IsEnabledMessageCompanion(), 1627608258, PresentationObserver.Companion.IsEnabledMessageCompanion(), -1627608258, PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), objArr);
                }
                Object[] objArr2 = {strColorUtilsCompanion};
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i4 = Messages_gKt + 37;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleFromCallable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.lobby.domain.interactor.IBankTransferLobbyInteractor
    public final Single<NavigateUsing> FlutterError() {
        int i = 2 % 2;
        Single<NavigateUsing> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.lobby.domain.interactor.BankTransferLobbyInteractor$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 1;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                BankTransferLobbyInteractor bankTransferLobbyInteractor = this.IsEnabledMessage;
                if (i4 == 0) {
                    return BankTransferLobbyInteractor.IsEnabledMessageCompanion(bankTransferLobbyInteractor);
                }
                BankTransferLobbyInteractor.IsEnabledMessageCompanion(bankTransferLobbyInteractor);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = ColorUtilsCompanion + 33;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return singleFromCallable;
    }

    private static final NavigateUsing ColorUtils(BankTransferLobbyInteractor bankTransferLobbyInteractor) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankTransferLobbyInteractor, "");
        NavigateUsing.DeepLink deepLink = new NavigateUsing.DeepLink(new TransferenceChooseTypeHostDeeplink(bankTransferLobbyInteractor.IsEnabledMessage, TransferType.THIRD_PERSON.ordinal()).ColorUtilsCompanion());
        int i2 = ColorUtilsCompanion + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return deepLink;
    }

    @Override // br.com.xpinc.finance.transference.lobby.domain.interactor.IBankTransferLobbyInteractor
    public final Single<Boolean> ColorUtils() {
        Customer customerColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        Messages_gKt = i2 % 128;
        boolean z = false;
        if (i2 % 2 != 0 ? (customerColorUtils = this.ColorUtils.ColorUtils()) != null : (customerColorUtils = this.ColorUtils.ColorUtils()) != null) {
            int i3 = ColorUtilsCompanion + 71;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            if (!customerColorUtils.isCoOwner()) {
                int i5 = ColorUtilsCompanion + 115;
                Messages_gKt = i5 % 128;
                int i6 = i5 % 2;
                z = true;
            }
        }
        Single<Boolean> singleJust = Single.just(Boolean.valueOf(z));
        Intrinsics.checkNotNullExpressionValue(singleJust, "");
        return singleJust;
    }

    @Override // br.com.xpinc.finance.transference.lobby.domain.interactor.IBankTransferLobbyInteractor
    public final Single<Boolean> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Single<Boolean> singleJust = Single.just(Boolean.valueOf(this.FlutterError.IsEnabledMessage()));
            Intrinsics.checkNotNullExpressionValue(singleJust, "");
            return singleJust;
        }
        Single<Boolean> singleJust2 = Single.just(Boolean.valueOf(this.FlutterError.IsEnabledMessage()));
        Intrinsics.checkNotNullExpressionValue(singleJust2, "");
        int i3 = 39 / 0;
        return singleJust2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        NavigateUsing navigateUsing;
        String str = (String) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int iIsEnabledMessageCompanion = PresentationObserver.Companion.IsEnabledMessageCompanion();
            int iIsEnabledMessageCompanion2 = PresentationObserver.Companion.IsEnabledMessageCompanion();
            navigateUsing = (NavigateUsing) IsEnabledMessage(iIsEnabledMessageCompanion, -474406616, PresentationObserver.Companion.IsEnabledMessageCompanion(), 474406617, PresentationObserver.Companion.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion2, new Object[]{str});
            int i3 = 45 / 0;
        } else {
            int iIsEnabledMessageCompanion3 = PresentationObserver.Companion.IsEnabledMessageCompanion();
            int iIsEnabledMessageCompanion4 = PresentationObserver.Companion.IsEnabledMessageCompanion();
            navigateUsing = (NavigateUsing) IsEnabledMessage(iIsEnabledMessageCompanion3, -474406616, PresentationObserver.Companion.IsEnabledMessageCompanion(), 474406617, PresentationObserver.Companion.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion4, new Object[]{str});
        }
        int i4 = ColorUtilsCompanion + 45;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 0 / 0;
        }
        return navigateUsing;
    }

    private static final NavigateUsing ColorUtils(String str) {
        Object[] objArr = {str};
        return (NavigateUsing) IsEnabledMessage(PresentationObserver.Companion.IsEnabledMessageCompanion(), -474406616, PresentationObserver.Companion.IsEnabledMessageCompanion(), 474406617, PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), objArr);
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ToggleMessage + 37;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ NavigateUsing IsEnabledMessageCompanion(BankTransferLobbyInteractor bankTransferLobbyInteractor) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(bankTransferLobbyInteractor);
            throw null;
        }
        NavigateUsing navigateUsingColorUtils = ColorUtils(bankTransferLobbyInteractor);
        int i3 = Messages_gKt + 27;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return navigateUsingColorUtils;
    }

    public static /* synthetic */ NavigateUsing IsEnabledMessageCompanion(BankTransferLobbyInteractor bankTransferLobbyInteractor, boolean z) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        NavigateUsing navigateUsingIsEnabledMessage = IsEnabledMessage(bankTransferLobbyInteractor, z);
        int i4 = ColorUtilsCompanion + 61;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return navigateUsingIsEnabledMessage;
    }

    public static /* synthetic */ NavigateUsing ColorUtilsCompanion(String str) {
        Object[] objArr = {str};
        return (NavigateUsing) IsEnabledMessage(PresentationObserver.Companion.IsEnabledMessageCompanion(), 1627608258, PresentationObserver.Companion.IsEnabledMessageCompanion(), -1627608258, PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), objArr);
    }
}
