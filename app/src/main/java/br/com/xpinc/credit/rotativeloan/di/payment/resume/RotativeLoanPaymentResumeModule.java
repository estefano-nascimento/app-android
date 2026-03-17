package br.com.xpinc.credit.rotativeloan.di.payment.resume;

import android.content.Intent;
import android.net.Uri;
import androidx.view.ViewModel;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentFeedbackMapper;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentFeedbackMapperImpl;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentResumeMapper;
import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentResumeMapperImpl;
import br.com.xpinc.credit.rotativeloan.data.repository.RotativeLoanPaymentResumeRepositoryImpl;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanPaymentResumeRepository;
import br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity;
import br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeViewModel;
import br.com.xpinc.credit.rotativeloan.presentation.payment.resume.analytics.RotativeLoanPaymentResumeAnalytics;
import br.com.xpinc.credit.rotativeloan.presentation.payment.resume.analytics.RotativeLoanPaymentResumeAnalyticsImpl;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b!\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u0007\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0007\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0014H'¢\u0006\u0004\b\u0007\u0010\u0016"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/di/payment/resume/RotativeLoanPaymentResumeModule;", "", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanPaymentResumeRepositoryImpl;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanPaymentResumeRepository;", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/data/repository/RotativeLoanPaymentResumeRepositoryImpl;)Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanPaymentResumeRepository;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentResumeMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentResumeMapper;", "(Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentResumeMapperImpl;)Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentResumeMapper;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentFeedbackMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentFeedbackMapper;", "IsEnabledMessage", "(Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentFeedbackMapperImpl;)Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentFeedbackMapper;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/analytics/RotativeLoanPaymentResumeAnalyticsImpl;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/analytics/RotativeLoanPaymentResumeAnalytics;", "(Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/analytics/RotativeLoanPaymentResumeAnalyticsImpl;)Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/analytics/RotativeLoanPaymentResumeAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class RotativeLoanPaymentResumeModule {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Binds
    @ActivityScope
    public abstract RotativeLoanPaymentResumeRepository ColorUtils(RotativeLoanPaymentResumeRepositoryImpl p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanPaymentFeedbackMapper IsEnabledMessage(RotativeLoanPaymentFeedbackMapperImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessageCompanion(RotativeLoanPaymentResumeViewModel p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanPaymentResumeMapper IsEnabledMessageCompanion(RotativeLoanPaymentResumeMapperImpl p0);

    @Binds
    @ActivityScope
    public abstract RotativeLoanPaymentResumeAnalytics IsEnabledMessageCompanion(RotativeLoanPaymentResumeAnalyticsImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/di/payment/resume/RotativeLoanPaymentResumeModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeActivity;", "p0", "", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/RotativeLoanPaymentResumeActivity;)Ljava/lang/String;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r5
          0x0027: PHI (r5v2 android.content.Intent) = (r5v1 android.content.Intent), (r5v8 android.content.Intent) binds: [B:8:0x0025, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
        @dagger.Provides
        @kotlin.jvm.JvmStatic
        @br.com.xpinc.credit.rotativeloan.di.payment.resume.RotativeLoanPaymentResumeProposalCodeQualifier
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.String ColorUtils(br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity r5) {
            /*
                r4 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.credit.rotativeloan.di.payment.resume.RotativeLoanPaymentResumeModule.Companion.ColorUtilsCompanion
                int r1 = r1 + 1
                int r2 = r1 % 128
                br.com.xpinc.credit.rotativeloan.di.payment.resume.RotativeLoanPaymentResumeModule.Companion.ColorUtils = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                if (r1 != 0) goto L1e
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
                android.content.Intent r5 = r5.getIntent()
                r1 = 23
                int r1 = r1 / 0
                if (r5 == 0) goto L4a
                goto L27
            L1e:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
                android.content.Intent r5 = r5.getIntent()
                if (r5 == 0) goto L4a
            L27:
                int r1 = br.com.xpinc.credit.rotativeloan.di.payment.resume.RotativeLoanPaymentResumeModule.Companion.ColorUtilsCompanion
                int r1 = r1 + 53
                int r3 = r1 % 128
                br.com.xpinc.credit.rotativeloan.di.payment.resume.RotativeLoanPaymentResumeModule.Companion.ColorUtils = r3
                int r1 = r1 % r0
                android.net.Uri r5 = r5.getData()
                if (r1 != 0) goto L3d
                r1 = 69
                int r1 = r1 / 0
                if (r5 == 0) goto L4a
                goto L3f
            L3d:
                if (r5 == 0) goto L4a
            L3f:
                java.lang.String r1 = "id"
                java.lang.String r5 = r5.getQueryParameter(r1)
                if (r5 != 0) goto L48
                goto L4a
            L48:
                r2 = r5
                goto L53
            L4a:
                int r5 = br.com.xpinc.credit.rotativeloan.di.payment.resume.RotativeLoanPaymentResumeModule.Companion.ColorUtilsCompanion
                int r5 = r5 + 97
                int r1 = r5 % 128
                br.com.xpinc.credit.rotativeloan.di.payment.resume.RotativeLoanPaymentResumeModule.Companion.ColorUtils = r1
                int r5 = r5 % r0
            L53:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.di.payment.resume.RotativeLoanPaymentResumeModule.Companion.ColorUtils(br.com.xpinc.credit.rotativeloan.presentation.payment.resume.RotativeLoanPaymentResumeActivity):java.lang.String");
        }

        @Provides
        @JvmStatic
        @RotativeLoanPaymentResumePaymentValueQualifier
        public final String IsEnabledMessageCompanion(RotativeLoanPaymentResumeActivity p0) {
            String queryParameter;
            Uri data;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = p0.getIntent();
            if (intent == null || (data = intent.getData()) == null) {
                queryParameter = null;
            } else {
                int i2 = ColorUtils + 11;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                queryParameter = data.getQueryParameter("partialValue");
                if (i3 != 0) {
                    int i4 = 25 / 0;
                }
                int i5 = ColorUtilsCompanion + 51;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
            int i7 = ColorUtilsCompanion + 37;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return queryParameter;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @RotativeLoanPaymentResumeProposalCodeQualifier
    public static final String ColorUtils(RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.ColorUtils(rotativeLoanPaymentResumeActivity);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String strColorUtils = INSTANCE.ColorUtils(rotativeLoanPaymentResumeActivity);
        int i3 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return strColorUtils;
    }

    @Provides
    @JvmStatic
    @RotativeLoanPaymentResumePaymentValueQualifier
    public static final String FlutterError(RotativeLoanPaymentResumeActivity rotativeLoanPaymentResumeActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(rotativeLoanPaymentResumeActivity);
        int i4 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return strIsEnabledMessageCompanion;
        }
        throw null;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = FlutterError + 103;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
