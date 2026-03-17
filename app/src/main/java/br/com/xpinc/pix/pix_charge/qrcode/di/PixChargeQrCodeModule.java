package br.com.xpinc.pix.pix_charge.qrcode.di;

import android.content.Intent;
import android.os.Bundle;
import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.pix.pix_charge.flow.domain.model.QrCodeData;
import br.com.xpinc.pix.pix_charge.qrcode.presentation.IPixChargeQrCodeUIModel;
import br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeActivity;
import br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeUIModel;
import br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/qrcode/di/PixChargeQrCodeModule;", "", "<init>", "()V", "Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeUIModel;", "p0", "Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/IPixChargeQrCodeUIModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeUIModel;)Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/IPixChargeQrCodeUIModel;", "Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeViewModel;", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessage", "(Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PixChargeQrCodeModule {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessage(PixChargeQrCodeViewModel p0);

    @Binds
    public abstract IPixChargeQrCodeUIModel IsEnabledMessageCompanion(PixChargeQrCodeUIModel p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/qrcode/di/PixChargeQrCodeModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeActivity;", "p0", "Lbr/com/xpinc/pix/pix_charge/flow/domain/model/QrCodeData;", "IsEnabledMessage", "(Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeActivity;)Lbr/com/xpinc/pix/pix_charge/flow/domain/model/QrCodeData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final QrCodeData IsEnabledMessage(PixChargeQrCodeActivity p0) {
            QrCodeData qrCodeData;
            Bundle extras;
            int i = 2 % 2;
            int i2 = FlutterError + 11;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = p0.getIntent();
            if (intent == null || (extras = intent.getExtras()) == null) {
                int i4 = ColorUtils + 41;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                qrCodeData = null;
            } else {
                int i6 = FlutterError + 7;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                qrCodeData = (QrCodeData) extras.getParcelable("qr_code_data");
                int i8 = FlutterError + 29;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
            }
            Intrinsics.checkNotNull(qrCodeData);
            return qrCodeData;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final QrCodeData IsEnabledMessage(PixChargeQrCodeActivity pixChargeQrCodeActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            INSTANCE.IsEnabledMessage(pixChargeQrCodeActivity);
            obj.hashCode();
            throw null;
        }
        QrCodeData qrCodeDataIsEnabledMessage = INSTANCE.IsEnabledMessage(pixChargeQrCodeActivity);
        int i3 = ColorUtils + 31;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return qrCodeDataIsEnabledMessage;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 31 / 0;
        }
    }
}
