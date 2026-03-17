package br.com.xpinc.termspolicy.ui.di;

import kotlin.Metadata;
import org.koin.core.Koin;
import org.koin.core.KoinComponent;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/di/CustomKoinComponent;", "Lorg/koin/core/KoinComponent;", "getKoin", "Lorg/koin/core/Koin;", "termsPolicyUi_xpRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface CustomKoinComponent extends KoinComponent {
    @Override // org.koin.core.KoinComponent
    Koin FlutterError();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 1;
        private static int FlutterError;

        public static Koin ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError + 79;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            TermsPolicyKoin termsPolicyKoin = TermsPolicyKoin.INSTANCE;
            Koin koin = TermsPolicyKoin.IsEnabledMessageCompanion().ColorUtilsCompanion;
            int i4 = FlutterError + 31;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return koin;
        }
    }
}
