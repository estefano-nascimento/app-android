package br.com.xp.push.shoppingCart.presentation.fragment.pdf.di;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.view.ViewModel;
import br.com.xp.di.FragmentScope;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushPdf;
import br.com.xp.push.shoppingCart.presentation.fragment.pdf.data.PushPdfService;
import br.com.xp.push.shoppingCart.presentation.fragment.pdf.domain.PushPdfInteractor;
import br.com.xp.push.shoppingCart.presentation.fragment.pdf.domain.PushPdfInteractorImpl;
import br.com.xp.push.shoppingCart.presentation.fragment.pdf.domain.PushPdfRepository;
import br.com.xp.push.shoppingCart.presentation.fragment.pdf.domain.PushPdfRepositoryImpl;
import br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfFragment;
import br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation.PushPdfViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u0007\u0010\u000f"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/di/PushPdfModule;", "", "<init>", "()V", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtils", "(Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/domain/PushPdfInteractorImpl;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/domain/PushPdfInteractor;", "FlutterError", "(Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/domain/PushPdfInteractorImpl;)Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/domain/PushPdfInteractor;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/domain/PushPdfRepositoryImpl;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/domain/PushPdfRepository;", "(Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/domain/PushPdfRepositoryImpl;)Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/domain/PushPdfRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PushPdfModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtils(PushPdfViewModel p0);

    @Binds
    @FragmentScope
    public abstract PushPdfRepository ColorUtils(PushPdfRepositoryImpl p0);

    @Binds
    @FragmentScope
    public abstract PushPdfInteractor FlutterError(PushPdfInteractorImpl p0);

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/di/PushPdfModule$Companion;", "", "<init>", "()V", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfFragment;", "p0", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushPdf;", "ColorUtilsCompanion", "(Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/presentation/PushPdfFragment;)Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushPdf;", "Lretrofit2/Retrofit;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/data/PushPdfService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/data/PushPdfService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @FragmentScope
        public final PushPdfService FlutterError(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 25;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(PushPdfService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            PushPdfService pushPdfService = (PushPdfService) objIsEnabledMessage;
            int i4 = IsEnabledMessage + 41;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return pushPdfService;
        }

        @Provides
        @JvmStatic
        @FragmentScope
        public final XPDynamicPushPdf ColorUtilsCompanion(PushPdfFragment p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 27;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Bundle bundleRequireArguments = p0.requireArguments();
            Intrinsics.checkNotNullExpressionValue(bundleRequireArguments, "");
            Parcelable parcelable = bundleRequireArguments.getParcelable("BUNDLE_PDF_URL");
            Intrinsics.checkNotNull(parcelable);
            XPDynamicPushPdf xPDynamicPushPdf = (XPDynamicPushPdf) parcelable;
            int i4 = IsEnabledMessage + 13;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return xPDynamicPushPdf;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @FragmentScope
    public static final PushPdfService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.FlutterError(retrofit);
            throw null;
        }
        PushPdfService pushPdfServiceFlutterError = INSTANCE.FlutterError(retrofit);
        int i3 = ColorUtils + 15;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return pushPdfServiceFlutterError;
    }

    @Provides
    @JvmStatic
    @FragmentScope
    public static final XPDynamicPushPdf FlutterError(PushPdfFragment pushPdfFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        XPDynamicPushPdf xPDynamicPushPdfColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(pushPdfFragment);
        int i4 = ColorUtils + 123;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return xPDynamicPushPdfColorUtilsCompanion;
        }
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 47;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
