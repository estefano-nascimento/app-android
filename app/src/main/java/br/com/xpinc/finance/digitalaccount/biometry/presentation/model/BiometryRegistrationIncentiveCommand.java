package br.com.xpinc.finance.digitalaccount.biometry.presentation.model;

import br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO;
import br.com.xpinc.finance.loading.presentation.model.FinanceNavigationType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveCommand;", "", "ShowAlert", "ShowTerms", "NavigateByFinanceNavigation", "NavigateByDeeplink", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveCommand$NavigateByDeeplink;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveCommand$NavigateByFinanceNavigation;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveCommand$ShowAlert;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveCommand$ShowTerms;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface BiometryRegistrationIncentiveCommand {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveCommand$ShowAlert;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveCommand;", "Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO;", "somaAlertVO", "<init>", "(Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO;)V", "component1", "()Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO;", "copy", "(Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO;)Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveCommand$ShowAlert;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO;", "getSomaAlertVO"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowAlert implements BiometryRegistrationIncentiveCommand {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final SomaAlertVO somaAlertVO;

        public ShowAlert(SomaAlertVO somaAlertVO) {
            Intrinsics.checkNotNullParameter(somaAlertVO, "");
            this.somaAlertVO = somaAlertVO;
        }

        public final String toString() {
            int i = 2 % 2;
            SomaAlertVO somaAlertVO = this.somaAlertVO;
            StringBuilder sb = new StringBuilder("ShowAlert(somaAlertVO=");
            sb.append(somaAlertVO);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 65;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 37;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.somaAlertVO.hashCode();
            int i4 = ColorUtils + 43;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final SomaAlertVO getSomaAlertVO() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 97;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            SomaAlertVO somaAlertVO = this.somaAlertVO;
            int i5 = i2 + 81;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return somaAlertVO;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtils + 73;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            if (this != other) {
                return (other instanceof ShowAlert) && Intrinsics.areEqual(this.somaAlertVO, ((ShowAlert) other).somaAlertVO);
            }
            int i5 = i3 + 29;
            ColorUtils = i5 % 128;
            return i5 % 2 == 0;
        }

        public final ShowAlert copy(SomaAlertVO somaAlertVO) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(somaAlertVO, "");
            ShowAlert showAlert = new ShowAlert(somaAlertVO);
            int i2 = ColorUtils + 49;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return showAlert;
        }

        public final SomaAlertVO component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 35;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            SomaAlertVO somaAlertVO = this.somaAlertVO;
            int i5 = i3 + 33;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return somaAlertVO;
            }
            throw null;
        }

        public static /* synthetic */ ShowAlert copy$default(ShowAlert showAlert, SomaAlertVO somaAlertVO, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 125;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 95;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                somaAlertVO = showAlert.somaAlertVO;
            }
            ShowAlert showAlertCopy = showAlert.copy(somaAlertVO);
            int i8 = ColorUtils + 15;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return showAlertCopy;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveCommand$ShowTerms;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveCommand;", "", "content", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveCommand$ShowTerms;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getContent"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowTerms implements BiometryRegistrationIncentiveCommand {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String content;

        public ShowTerms(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            this.content = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.content;
            StringBuilder sb = new StringBuilder("ShowTerms(content=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 43;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 9;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.content.hashCode();
            int i4 = IsEnabledMessageCompanion + 81;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            throw null;
        }

        public final String getContent() {
            String str;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 97;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                str = this.content;
                int i4 = 4 / 0;
            } else {
                str = this.content;
            }
            int i5 = i2 + 21;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 107;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowTerms)) {
                int i5 = i3 + 67;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return false;
                }
                throw null;
            }
            if (Intrinsics.areEqual(this.content, ((ShowTerms) other).content)) {
                int i6 = IsEnabledMessageCompanion + 39;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
            int i8 = IsEnabledMessageCompanion;
            int i9 = i8 + 29;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            int i11 = i8 + 15;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }

        public final ShowTerms copy(String content) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(content, "");
            ShowTerms showTerms = new ShowTerms(content);
            int i2 = ColorUtilsCompanion + 47;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return showTerms;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 45;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.content;
            int i5 = i3 + 1;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ ShowTerms copy$default(ShowTerms showTerms, String str, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = ColorUtilsCompanion + 41;
                int i4 = i3 % 128;
                IsEnabledMessageCompanion = i4;
                if (i3 % 2 == 0) {
                    String str2 = showTerms.content;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                str = showTerms.content;
                int i5 = i4 + 113;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 5 % 4;
                }
            }
            return showTerms.copy(str);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveCommand$NavigateByFinanceNavigation;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveCommand;", "Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType;", "navigation", "<init>", "(Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType;)V", "component1", "()Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType;", "copy", "(Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType;)Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveCommand$NavigateByFinanceNavigation;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType;", "getNavigation"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigateByFinanceNavigation implements BiometryRegistrationIncentiveCommand {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private final FinanceNavigationType navigation;

        public NavigateByFinanceNavigation(FinanceNavigationType financeNavigationType) {
            Intrinsics.checkNotNullParameter(financeNavigationType, "");
            this.navigation = financeNavigationType;
        }

        public final String toString() {
            int i = 2 % 2;
            FinanceNavigationType financeNavigationType = this.navigation;
            StringBuilder sb = new StringBuilder("NavigateByFinanceNavigation(navigation=");
            sb.append(financeNavigationType);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 105;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 99;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.navigation.hashCode();
            int i4 = ColorUtilsCompanion + 3;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final FinanceNavigationType getNavigation() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 105;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            FinanceNavigationType financeNavigationType = this.navigation;
            int i5 = i3 + 117;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return financeNavigationType;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 7;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            if (this == other) {
                int i6 = i2 + 67;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
            if (!(other instanceof NavigateByFinanceNavigation)) {
                int i8 = i4 + 111;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.navigation, ((NavigateByFinanceNavigation) other).navigation)) {
                return true;
            }
            int i10 = FlutterError + 75;
            ColorUtilsCompanion = i10 % 128;
            return i10 % 2 != 0;
        }

        public final NavigateByFinanceNavigation copy(FinanceNavigationType navigation) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(navigation, "");
            NavigateByFinanceNavigation navigateByFinanceNavigation = new NavigateByFinanceNavigation(navigation);
            int i2 = FlutterError + 87;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return navigateByFinanceNavigation;
            }
            throw null;
        }

        public final FinanceNavigationType component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 25;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this.navigation;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ NavigateByFinanceNavigation copy$default(NavigateByFinanceNavigation navigateByFinanceNavigation, FinanceNavigationType financeNavigationType, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 57;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 27;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                financeNavigationType = navigateByFinanceNavigation.navigation;
                if (i7 != 0) {
                    int i8 = 26 / 0;
                }
            }
            return navigateByFinanceNavigation.copy(financeNavigationType);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveCommand$NavigateByDeeplink;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveCommand;", "", "deeplink", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveCommand$NavigateByDeeplink;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDeeplink"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigateByDeeplink implements BiometryRegistrationIncentiveCommand {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;
        private final String deeplink;

        public NavigateByDeeplink(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            this.deeplink = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.deeplink;
            StringBuilder sb = new StringBuilder("NavigateByDeeplink(deeplink=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 91;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 94 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 31;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.deeplink.hashCode();
            if (i3 == 0) {
                int i4 = 89 / 0;
            }
            return iHashCode;
        }

        public final String getDeeplink() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 93;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.deeplink;
            int i4 = i3 + 9;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = FlutterError + 95;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(!(other instanceof NavigateByDeeplink))) {
                return Intrinsics.areEqual(this.deeplink, ((NavigateByDeeplink) other).deeplink);
            }
            int i4 = IsEnabledMessageCompanion + 107;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final NavigateByDeeplink copy(String deeplink) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(deeplink, "");
            NavigateByDeeplink navigateByDeeplink = new NavigateByDeeplink(deeplink);
            int i2 = FlutterError + 111;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return navigateByDeeplink;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 55;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.deeplink;
            if (i3 != 0) {
                int i4 = 82 / 0;
            }
            return str;
        }

        public static /* synthetic */ NavigateByDeeplink copy$default(NavigateByDeeplink navigateByDeeplink, String str, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 25;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                int i6 = i3 + 89;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                str = navigateByDeeplink.deeplink;
            }
            NavigateByDeeplink navigateByDeeplinkCopy = navigateByDeeplink.copy(str);
            int i8 = IsEnabledMessageCompanion + 83;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return navigateByDeeplinkCopy;
        }
    }
}
