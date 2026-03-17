package br.com.xpinc.pix.pix_receipts.expanded.di;

import android.content.Intent;
import android.os.Bundle;
import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.pix.pix_receipts.base.domain.model.ReceiptInformation;
import br.com.xpinc.pix.pix_receipts.expanded.domain.IPixReceiptExpandedAnalytics;
import br.com.xpinc.pix.pix_receipts.expanded.domain.PixReceiptExpandedAnalytics;
import br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedActivity;
import br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/expanded/di/PixReceiptExpandedModule;", "", "<init>", "()V", "Lbr/com/xpinc/pix/pix_receipts/expanded/presentation/PixReceiptExpandedViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/pix/pix_receipts/expanded/presentation/PixReceiptExpandedViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/pix/pix_receipts/expanded/domain/PixReceiptExpandedAnalytics;", "Lbr/com/xpinc/pix/pix_receipts/expanded/domain/IPixReceiptExpandedAnalytics;", "FlutterError", "(Lbr/com/xpinc/pix/pix_receipts/expanded/domain/PixReceiptExpandedAnalytics;)Lbr/com/xpinc/pix/pix_receipts/expanded/domain/IPixReceiptExpandedAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PixReceiptExpandedModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract IPixReceiptExpandedAnalytics FlutterError(PixReceiptExpandedAnalytics p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessageCompanion(PixReceiptExpandedViewModel p0);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/expanded/di/PixReceiptExpandedModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/pix/pix_receipts/expanded/presentation/PixReceiptExpandedActivity;", "p0", "Lbr/com/xpinc/pix/pix_receipts/base/domain/model/ReceiptInformation;", "ColorUtilsCompanion", "(Lbr/com/xpinc/pix/pix_receipts/expanded/presentation/PixReceiptExpandedActivity;)Lbr/com/xpinc/pix/pix_receipts/base/domain/model/ReceiptInformation;", "", "FlutterError", "(Lbr/com/xpinc/pix/pix_receipts/expanded/presentation/PixReceiptExpandedActivity;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final ReceiptInformation ColorUtilsCompanion(PixReceiptExpandedActivity p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = p0.getIntent();
            if (intent != null) {
                int i2 = ColorUtils + 103;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    int i4 = ColorUtils + 119;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    return (ReceiptInformation) extras.getParcelable("receipt_information");
                }
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
        @dagger.Provides
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.String FlutterError(br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedActivity r5) {
            /*
                r4 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.pix.pix_receipts.expanded.di.PixReceiptExpandedModule.Companion.ColorUtils
                int r1 = r1 + 41
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_receipts.expanded.di.PixReceiptExpandedModule.Companion.FlutterError = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                r3 = 0
                if (r1 == 0) goto L4c
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
                android.content.Intent r5 = r5.getIntent()
                if (r5 == 0) goto L42
                int r1 = br.com.xpinc.pix.pix_receipts.expanded.di.PixReceiptExpandedModule.Companion.ColorUtils
                int r1 = r1 + 75
                int r2 = r1 % 128
                br.com.xpinc.pix.pix_receipts.expanded.di.PixReceiptExpandedModule.Companion.FlutterError = r2
                int r1 = r1 % r0
                if (r1 == 0) goto L3b
                android.os.Bundle r5 = r5.getExtras()
                if (r5 == 0) goto L42
                java.lang.String r1 = "id_information"
                java.lang.String r3 = r5.getString(r1)
                int r5 = br.com.xpinc.pix.pix_receipts.expanded.di.PixReceiptExpandedModule.Companion.ColorUtils
                int r5 = r5 + 117
                int r1 = r5 % 128
                br.com.xpinc.pix.pix_receipts.expanded.di.PixReceiptExpandedModule.Companion.FlutterError = r1
            L39:
                int r5 = r5 % r0
                goto L4b
            L3b:
                r5.getExtras()
                r3.hashCode()
                throw r3
            L42:
                int r5 = br.com.xpinc.pix.pix_receipts.expanded.di.PixReceiptExpandedModule.Companion.FlutterError
                int r5 = r5 + 39
                int r1 = r5 % 128
                br.com.xpinc.pix.pix_receipts.expanded.di.PixReceiptExpandedModule.Companion.ColorUtils = r1
                goto L39
            L4b:
                return r3
            L4c:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
                r5.getIntent()
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_receipts.expanded.di.PixReceiptExpandedModule.Companion.FlutterError(br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedActivity):java.lang.String");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final ReceiptInformation IsEnabledMessage(PixReceiptExpandedActivity pixReceiptExpandedActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ReceiptInformation receiptInformationColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(pixReceiptExpandedActivity);
        int i4 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return receiptInformationColorUtilsCompanion;
        }
        throw null;
    }

    @Provides
    @JvmStatic
    public static final String ColorUtilsCompanion(PixReceiptExpandedActivity pixReceiptExpandedActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = INSTANCE.FlutterError(pixReceiptExpandedActivity);
        if (i3 == 0) {
            int i4 = 42 / 0;
        }
        return strFlutterError;
    }

    static {
        int i = ColorUtils + 23;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
