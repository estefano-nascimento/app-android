package br.com.xpinc.finance.digitalaccount.biometry.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult;", "", "LoadingNavigation", "Loading", "Error", "ShowVO", "Idle", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult$Error;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult$Idle;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult$Loading;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult$LoadingNavigation;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult$ShowVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface BiometryRegistrationIncentiveResult {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult$LoadingNavigation;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class LoadingNavigation implements BiometryRegistrationIncentiveResult {
        public static final LoadingNavigation INSTANCE = new LoadingNavigation();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private LoadingNavigation() {
        }

        static {
            int i = IsEnabledMessage + 25;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult$Loading;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading implements BiometryRegistrationIncentiveResult {
        private static int FlutterError = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessageCompanion;

        private Loading() {
        }

        static {
            int i = FlutterError + 5;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult$Error;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error implements BiometryRegistrationIncentiveResult {
        private static int ColorUtils = 0;
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessage = 1;

        private Error() {
        }

        static {
            int i = IsEnabledMessage + 9;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult$ShowVO;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveVO;", "vo", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveVO;)V", "component1", "()Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveVO;", "copy", "(Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveVO;)Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult$ShowVO;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveVO;", "getVo"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowVO implements BiometryRegistrationIncentiveResult {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        private final BiometryRegistrationIncentiveVO vo;

        public ShowVO(BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO) {
            Intrinsics.checkNotNullParameter(biometryRegistrationIncentiveVO, "");
            this.vo = biometryRegistrationIncentiveVO;
        }

        public final String toString() {
            int i = 2 % 2;
            BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO = this.vo;
            StringBuilder sb = new StringBuilder("ShowVO(vo=");
            sb.append(biometryRegistrationIncentiveVO);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 65;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 56 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 15;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO = this.vo;
            if (i3 == 0) {
                return biometryRegistrationIncentiveVO.hashCode();
            }
            biometryRegistrationIncentiveVO.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final BiometryRegistrationIncentiveVO getVo() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 83;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO = this.vo;
            int i4 = i3 + 97;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return biometryRegistrationIncentiveVO;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowVO)) {
                return false;
            }
            if (Intrinsics.areEqual(this.vo, ((ShowVO) other).vo)) {
                return true;
            }
            int i2 = IsEnabledMessage;
            int i3 = i2 + 89;
            ColorUtilsCompanion = i3 % 128;
            boolean z = i3 % 2 != 0;
            int i4 = i2 + 9;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 76 / 0;
            }
            return z;
        }

        public final ShowVO copy(BiometryRegistrationIncentiveVO vo) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(vo, "");
            ShowVO showVO = new ShowVO(vo);
            int i2 = ColorUtilsCompanion + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return showVO;
        }

        public final BiometryRegistrationIncentiveVO component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 1;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO = this.vo;
            int i5 = i3 + 95;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return biometryRegistrationIncentiveVO;
        }

        public static /* synthetic */ ShowVO copy$default(ShowVO showVO, BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 97;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0 && (i & 1) != 0) {
                biometryRegistrationIncentiveVO = showVO.vo;
                int i5 = i3 + 117;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
            ShowVO showVOCopy = showVO.copy(biometryRegistrationIncentiveVO);
            int i7 = ColorUtilsCompanion + 85;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return showVOCopy;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult$Idle;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Idle implements BiometryRegistrationIncentiveResult {
        private static int ColorUtils = 1;
        private static int FlutterError;
        public static final Idle INSTANCE = new Idle();

        private Idle() {
        }

        static {
            int i = ColorUtils + 33;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                int i2 = 80 / 0;
            }
        }
    }
}
