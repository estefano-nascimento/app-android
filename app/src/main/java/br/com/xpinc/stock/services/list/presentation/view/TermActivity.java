package br.com.xpinc.stock.services.list.presentation.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.services.R;
import br.com.xpinc.stock.services.databinding.TermsActivityBinding;
import br.com.xpinc.stock.services.list.presentation.viewmodel.TermViewModel;
import br.com.xpinc.stock.services.list.presentation.viewmodel.TermsState;
import com.appsamurai.storyly.j;
import com.dynatrace.android.callback.Callback;
import com.qualtrics.digital.ViewCounter;
import com.xpinc.soma.progress.SomaProgressView;
import io.reactivex.internal.operators.flowable.FlowableCreate;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\n\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u000b\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\n\u0010\u0015R\u001b\u0010\u000b\u001a\u00020\u00178GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0016\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/view/TermActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "FlutterError", "IsEnabledMessage", "", "(Ljava/lang/String;)V", "p1", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView$State;", "p2", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView$State;)V", "Lbr/com/xpinc/stock/services/databinding/TermsActivityBinding;", "Lbr/com/xpinc/stock/services/databinding/TermsActivityBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/TermViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/stock/services/list/presentation/viewmodel/TermViewModel;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermActivity extends BaseMvvmActivity {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private TermsActivityBinding ColorUtilsCompanion;
    private final ViewModelDelegate IsEnabledMessage;
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(TermActivity.class, "vm", "getVm()Lbr/com/xpinc/stock/services/list/presentation/viewmodel/TermViewModel;", 0))};

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i4;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = ~i5;
        int i11 = i9 | (~(i10 | i));
        int i12 = (~(i | i7)) | (~(i8 | i10));
        int i13 = ~(i4 | i5);
        int i14 = i12 | i13;
        int i15 = i13 | i11;
        int i16 = i4 + i5 + i2 + ((-1585779005) * i3) + (640148872 * i6);
        int i17 = i16 * i16;
        int i18 = (i4 * 308833806) + 153878528 + (308833806 * i5) + ((-448846874) * i11) + ((-224423437) * i14) + (224423437 * i15) + (84410368 * i2) + (1159200768 * i3) + ((-734003200) * i6) + (2089549824 * i17);
        int i19 = (i4 * (-1291220770)) + 263398195 + (i5 * (-1291220770)) + (i11 * (-1802)) + (i14 * (-901)) + (i15 * 901) + (i2 * (-1291221671)) + (i3 * (-1079815989)) + (i6 * 669414472) + (i17 * 145489920);
        int i20 = i18 + (i19 * i19 * (-1699479552));
        return i20 != 1 ? i20 != 2 ? IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr);
    }

    public TermActivity() {
        final TermActivity termActivity = this;
        this.IsEnabledMessage = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(TermViewModel.class), termActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.services.list.presentation.view.TermActivity$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 99;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return termActivity.getVmFactory();
                }
                termActivity.getVmFactory();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 33;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return IsEnabledMessage();
                }
                IsEnabledMessage();
                throw null;
            }
        });
    }

    static {
        int i = WakelockPlusApi + 109;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    private TermViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TermViewModel termViewModel = (TermViewModel) this.IsEnabledMessage.FlutterError(this, ColorUtils[0]);
        int i4 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return termViewModel;
    }

    /* JADX INFO: renamed from: br.com.xpinc.stock.services.list.presentation.view.TermActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/view/TermActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "Landroid/content/Intent;", "ColorUtilsCompanion", "(Landroid/content/Context;I)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static Intent ColorUtilsCompanion(Context p0, int p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intentPutExtra = new Intent(p0, (Class<?>) TermActivity.class).putExtra("service_id_tag", p1);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = IsEnabledMessageCompanion + 7;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return intentPutExtra;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        TermsActivityBinding termsActivityBindingColorUtilsCompanion = TermsActivityBinding.ColorUtilsCompanion(getLayoutInflater());
        this.ColorUtilsCompanion = termsActivityBindingColorUtilsCompanion;
        if (termsActivityBindingColorUtilsCompanion == null) {
            int i4 = IsEnabledMessageCompanion + 23;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            termsActivityBindingColorUtilsCompanion = null;
        }
        setContentView(termsActivityBindingColorUtilsCompanion.FlutterError());
        getLifecycle().addObserver(ColorUtilsCompanion());
        int i6 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        super.onResume();
        IsEnabledMessage();
        FlutterError(FlowableCreate.BufferAsyncEmitter.ColorUtilsCompanion(), FlowableCreate.BufferAsyncEmitter.ColorUtilsCompanion(), FlowableCreate.BufferAsyncEmitter.ColorUtilsCompanion(), 1585089907, -1585089905, new Object[]{this}, FlowableCreate.BufferAsyncEmitter.ColorUtilsCompanion());
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            int i2 = IsEnabledMessageCompanion + 93;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            ColorUtilsCompanion().ColorUtils(extras.getInt("service_id_tag"));
            int i4 = ColorUtilsCompanion + 57;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final TermActivity termActivity = (TermActivity) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            TermsActivityBinding termsActivityBinding = termActivity.ColorUtilsCompanion;
            throw null;
        }
        TermsActivityBinding termsActivityBinding2 = termActivity.ColorUtilsCompanion;
        if (termsActivityBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            termsActivityBinding2 = null;
        }
        termsActivityBinding2.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.services.list.presentation.view.TermActivity$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 33;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                TermActivity.IsEnabledMessageCompanion(this.ColorUtils, view);
                int i6 = IsEnabledMessageCompanion + 67;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 14 / 0;
                }
            }
        });
        int i3 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final void ColorUtilsCompanion(TermActivity termActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(termActivity, "");
        termActivity.ColorUtilsCompanion().ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        ColorUtilsCompanion().IsEnabledMessageCompanion().observe(this, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.services.list.presentation.view.TermActivity$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 57;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = TermActivity.IsEnabledMessageCompanion(this.FlutterError, (TermsState) obj);
                int i5 = IsEnabledMessageCompanion + 81;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 10 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        }));
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TermActivity termActivity = (TermActivity) objArr[0];
        TermsState termsState = (TermsState) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i2 % 128;
        TermsActivityBinding termsActivityBinding = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(termActivity, "");
            boolean z = termsState instanceof TermsState.Error;
            termsActivityBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(termActivity, "");
        if (termsState instanceof TermsState.Error) {
            TermsActivityBinding termsActivityBinding2 = termActivity.ColorUtilsCompanion;
            if (termsActivityBinding2 == null) {
                int i3 = ColorUtilsCompanion + 37;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                termsActivityBinding2 = null;
            }
            termsActivityBinding2.WakelockPlusApi.IsEnabledMessage = true;
            TermsActivityBinding termsActivityBinding3 = termActivity.ColorUtilsCompanion;
            if (termsActivityBinding3 == null) {
                int i5 = IsEnabledMessageCompanion + 71;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i6 = 67 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
            } else {
                termsActivityBinding = termsActivityBinding3;
            }
            SomaProgressView somaProgressView = termsActivityBinding.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
            ExtentionsKt.IsEnabledMessageCompanion(somaProgressView);
            TermsState.Error error = (TermsState.Error) termsState;
            termActivity.ColorUtils(error.ColorUtils(), error.IsEnabledMessage());
        } else if (termsState instanceof TermsState.Success) {
            TermsActivityBinding termsActivityBinding4 = termActivity.ColorUtilsCompanion;
            if (termsActivityBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                termsActivityBinding4 = null;
            }
            termsActivityBinding4.ColorUtilsCompanion.IsEnabledMessage.setVisibility(8);
            termActivity.FlutterError(((TermsState.Success) termsState).ColorUtilsCompanion().getContent());
            TermsActivityBinding termsActivityBinding5 = termActivity.ColorUtilsCompanion;
            if (termsActivityBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                termsActivityBinding5 = null;
            }
            termsActivityBinding5.WakelockPlusApi.IsEnabledMessage = true;
            TermsActivityBinding termsActivityBinding6 = termActivity.ColorUtilsCompanion;
            if (termsActivityBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                termsActivityBinding = termsActivityBinding6;
            }
            SomaProgressView somaProgressView2 = termsActivityBinding.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(somaProgressView2, "");
            ExtentionsKt.IsEnabledMessageCompanion(somaProgressView2);
        } else if (termsState instanceof TermsState.Loading) {
            int i7 = ColorUtilsCompanion + 81;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            TermsActivityBinding termsActivityBinding7 = termActivity.ColorUtilsCompanion;
            if (termsActivityBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                termsActivityBinding7 = null;
            }
            SomaProgressView somaProgressView3 = termsActivityBinding7.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(somaProgressView3, "");
            ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaProgressView3}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
            TermsActivityBinding termsActivityBinding8 = termActivity.ColorUtilsCompanion;
            if (termsActivityBinding8 == null) {
                int i9 = IsEnabledMessageCompanion + 103;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                termsActivityBinding = termsActivityBinding8;
            }
            termsActivityBinding.WakelockPlusApi.FlutterError();
        } else {
            if (!(termsState instanceof TermsState.Close)) {
                throw new NoWhenBranchMatchedException();
            }
            int i11 = ColorUtilsCompanion + 9;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
            termActivity.onBackPressed();
        }
        return Unit.INSTANCE;
    }

    private final void FlutterError(String p0) {
        int i = 2 % 2;
        TermsActivityBinding termsActivityBinding = this.ColorUtilsCompanion;
        if (termsActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = ColorUtilsCompanion + 55;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            termsActivityBinding = null;
        }
        termsActivityBinding.FlutterError.loadDataWithBaseURL(null, p0, null, "UTF-8", null);
        int i4 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit FlutterError(TermActivity termActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(termActivity, "");
        Bundle extras = termActivity.getIntent().getExtras();
        if (extras != null) {
            int i2 = ColorUtilsCompanion + 113;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                TermViewModel.FlutterError(767936866, new Object[]{termActivity.ColorUtilsCompanion(), Integer.valueOf(extras.getInt("service_id_tag"))}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), -767936864);
                int i3 = 9 / 0;
            } else {
                TermViewModel.FlutterError(767936866, new Object[]{termActivity.ColorUtilsCompanion(), Integer.valueOf(extras.getInt("service_id_tag"))}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), -767936864);
            }
        }
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtils(String p0, String p1) {
        int i = 2 % 2;
        TermsActivityBinding termsActivityBinding = this.ColorUtilsCompanion;
        TermsActivityBinding termsActivityBinding2 = null;
        if (termsActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            termsActivityBinding = null;
        }
        termsActivityBinding.ColorUtilsCompanion.IsEnabledMessage.setVisibility(0);
        IsEnabledMessage(p0, p1, SomaXpFeedbackMessageView.State.WakelockPlusApiCompanion);
        TermsActivityBinding termsActivityBinding3 = this.ColorUtilsCompanion;
        if (termsActivityBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            termsActivityBinding3 = null;
        }
        termsActivityBinding3.ColorUtilsCompanion.ColorUtils.setFeedbackMessageIconAction(new Function0() { // from class: br.com.xpinc.stock.services.list.presentation.view.TermActivity$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unitIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 43;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    unitIsEnabledMessage = TermActivity.IsEnabledMessage(this.ColorUtils);
                    int i4 = 2 / 0;
                } else {
                    unitIsEnabledMessage = TermActivity.IsEnabledMessage(this.ColorUtils);
                }
                int i5 = ColorUtilsCompanion + 111;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        });
        TermsActivityBinding termsActivityBinding4 = this.ColorUtilsCompanion;
        if (termsActivityBinding4 == null) {
            int i2 = IsEnabledMessageCompanion + 41;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            termsActivityBinding4 = null;
        }
        termsActivityBinding4.ColorUtilsCompanion.ColorUtilsCompanion.setVisibility(0);
        TermsActivityBinding termsActivityBinding5 = this.ColorUtilsCompanion;
        if (termsActivityBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            termsActivityBinding5 = null;
        }
        termsActivityBinding5.ColorUtilsCompanion.ColorUtilsCompanion.setText(getString(R.string.FlutterError));
        TermsActivityBinding termsActivityBinding6 = this.ColorUtilsCompanion;
        if (termsActivityBinding6 == null) {
            int i3 = ColorUtilsCompanion + 99;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                termsActivityBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            termsActivityBinding2 = termsActivityBinding6;
        }
        termsActivityBinding2.ColorUtilsCompanion.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.services.list.presentation.view.TermActivity$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 81;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    TermActivity.ColorUtils(this.FlutterError, view);
                    throw null;
                }
                TermActivity.ColorUtils(this.FlutterError, view);
                int i6 = ColorUtils + 7;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
            }
        });
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        TermActivity termActivity = (TermActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(termActivity, "");
        Bundle extras = termActivity.getIntent().getExtras();
        if (extras == null) {
            return null;
        }
        int i4 = IsEnabledMessageCompanion + 31;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        TermViewModel.FlutterError(767936866, new Object[]{termActivity.ColorUtilsCompanion(), Integer.valueOf(extras.getInt("service_id_tag"))}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), -767936864);
        return null;
    }

    private final void IsEnabledMessage(String p0, String p1, SomaXpFeedbackMessageView.State p2) {
        int i = 2 % 2;
        TermsActivityBinding termsActivityBinding = this.ColorUtilsCompanion;
        TermsActivityBinding termsActivityBinding2 = null;
        if (termsActivityBinding == null) {
            int i2 = ColorUtilsCompanion + 117;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = IsEnabledMessageCompanion + 123;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            termsActivityBinding = null;
        }
        termsActivityBinding.ColorUtilsCompanion.ColorUtils.setFeedbackMessageState(p2);
        TermsActivityBinding termsActivityBinding3 = this.ColorUtilsCompanion;
        if (termsActivityBinding3 == null) {
            int i6 = IsEnabledMessageCompanion + 71;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            termsActivityBinding3 = null;
        }
        termsActivityBinding3.ColorUtilsCompanion.ColorUtils.setFeedbackMessageTitle(p1);
        TermsActivityBinding termsActivityBinding4 = this.ColorUtilsCompanion;
        if (termsActivityBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            termsActivityBinding2 = termsActivityBinding4;
        }
        termsActivityBinding2.ColorUtilsCompanion.ColorUtils.setFeedbackMessageSubtitle(p0);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
    }

    private final void FlutterError() {
        FlutterError(FlowableCreate.BufferAsyncEmitter.ColorUtilsCompanion(), FlowableCreate.BufferAsyncEmitter.ColorUtilsCompanion(), FlowableCreate.BufferAsyncEmitter.ColorUtilsCompanion(), 1585089907, -1585089905, new Object[]{this}, FlowableCreate.BufferAsyncEmitter.ColorUtilsCompanion());
    }

    private static final Unit ColorUtilsCompanion(TermActivity termActivity, TermsState termsState) {
        return (Unit) FlutterError(j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), -1827567111, 1827567111, new Object[]{termActivity, termsState}, j.ColorUtils());
    }

    private static /* synthetic */ void ColorUtilsCompanion(TermActivity termActivity, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), 1751213367, -1751213366, new Object[]{termActivity}, j.ColorUtils());
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 43;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void FlutterError(TermActivity termActivity, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(termActivity);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 119;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static final void IsEnabledMessageCompanion(TermActivity termActivity) {
        FlutterError(j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), 1751213367, -1751213366, new Object[]{termActivity}, j.ColorUtils());
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(TermActivity termActivity, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(termActivity, view);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtils(TermActivity termActivity, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(termActivity, view);
        int i4 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(TermActivity termActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(termActivity);
        if (i3 != 0) {
            int i4 = 89 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return unitFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(TermActivity termActivity, TermsState termsState) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            unit = (Unit) FlutterError(j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), -1827567111, 1827567111, new Object[]{termActivity, termsState}, j.ColorUtils());
            int i3 = 24 / 0;
        } else {
            unit = (Unit) FlutterError(j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), -1827567111, 1827567111, new Object[]{termActivity, termsState}, j.ColorUtils());
        }
        int i4 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }
}
