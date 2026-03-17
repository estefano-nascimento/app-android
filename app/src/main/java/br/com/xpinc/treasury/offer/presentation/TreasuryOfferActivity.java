package br.com.xpinc.treasury.offer.presentation;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import br.com.rico.mobile.R;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.pix.withdraw.places.di.PixWithdrawPlacesModuleBuilder;
import br.com.xpinc.treasury.databinding.ActivityTreasuryOfferFeedbackBinding;
import br.com.xpinc.treasury.offer.presentation.TreasuryOfferState;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.qualtrics.digital.AbstractC0374c;
import com.xpinc.soma.feedback.model.SomaFeedbackVO;
import com.xpinc.soma.toolbar.SomaToolbar;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003R\u001b\u0010\u000f\u001a\u00020\u000b8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0016\u0010\f\u001a\u00020\u00108\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\t\u0010\u0011"}, d2 = {"Lbr/com/xpinc/treasury/offer/presentation/TreasuryOfferActivity;", "Lbr/com/xpinc/mobile/commons/linkhandler/base/BaseMvvmActivityWithLinkHandler;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "ColorUtilsCompanion", "FlutterError", "Lbr/com/xpinc/treasury/offer/presentation/TreasuryOfferViewModel;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/treasury/offer/presentation/TreasuryOfferViewModel;", "ColorUtils", "Lbr/com/xpinc/treasury/databinding/ActivityTreasuryOfferFeedbackBinding;", "Lbr/com/xpinc/treasury/databinding/ActivityTreasuryOfferFeedbackBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasuryOfferActivity extends BaseMvvmActivityWithLinkHandler {
    private static int ArtificialStackFrames;
    static final /* synthetic */ KProperty<Object>[] ColorUtils;
    private static int FlutterError;
    private static int IsEnabledMessageCompanion;
    private static int ToggleMessage;
    private static byte[] ToggleMessageCompanion;
    private static short[] WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ActivityTreasuryOfferFeedbackBinding IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtils;
    private static final byte[] $$c = {96, 93, 69, 125};
    private static final int $$f = 55;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {110, -60, -37, -73, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 120;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApi = 0;
    private static int Messages_gKt = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$i(short r6, byte r7, byte r8) {
        /*
            int r6 = r6 * 3
            int r6 = r6 + 1
            int r7 = r7 * 2
            int r7 = 4 - r7
            int r8 = 116 - r8
            byte[] r0 = br.com.xpinc.treasury.offer.presentation.TreasuryOfferActivity.$$c
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r6
            r8 = r7
            r4 = r2
            goto L2a
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            r4 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2a:
            int r7 = r7 + r3
            int r8 = r8 + 1
            r3 = r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.offer.presentation.TreasuryOfferActivity.$$i(short, byte, byte):java.lang.String");
    }

    public static /* synthetic */ Object FlutterError(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = ~(i5 | i);
        int i11 = i9 | i10 | (~(i5 | i4));
        int i12 = i8 | i5;
        int i13 = (~((~i4) | i5)) | i10;
        int i14 = i5 + i + i3 + (111814883 * i2) + (1975835455 * i6);
        int i15 = i14 * i14;
        int i16 = (((-1960851331) * i5) - 1583611904) + (47848387 * i) + (i11 * (-2101222338)) + ((-92522620) * i12) + ((-2101222338) * i13) + ((-2053373952) * i3) + ((-648806400) * i2) + (1432616960 * i6) + (442957824 * i15);
        int i17 = ((i5 * 961080817) - 60187382) + (i * 961079119) + (i11 * 566) + (i12 * (-1132)) + (i13 * 566) + (i3 * 961079685) + (i2 * 1618335983) + (i6 * 193609403) + (i15 * 1988296704);
        int i18 = i16 + (i17 * i17 * 176226304);
        return i18 != 1 ? i18 != 2 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    private static void a(int i, short s, short s2, Object[] objArr) {
        int i2 = s2 + 4;
        byte[] bArr = $$a;
        int i3 = (s * 3) + 67;
        byte[] bArr2 = new byte[25 - i];
        int i4 = 24 - i;
        int i5 = -1;
        if (bArr == null) {
            int i6 = i2 + (-i4);
            i2 = i2;
            i3 = i6;
        }
        while (true) {
            i5++;
            int i7 = i2 + 1;
            bArr2[i5] = (byte) i3;
            if (i5 == i4) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            i2 = i7;
            i3 += -bArr[i7];
        }
    }

    public TreasuryOfferActivity() {
        final TreasuryOfferActivity treasuryOfferActivity = this;
        this.ColorUtils = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(TreasuryOfferViewModel.class), treasuryOfferActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.treasury.offer.presentation.TreasuryOfferActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            private DaggerViewModelFactory FlutterError() {
                int i = 2 % 2;
                int i2 = ColorUtils + 37;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = treasuryOfferActivity.getVmFactory();
                int i4 = FlutterError + 103;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 69;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryFlutterError = FlutterError();
                int i4 = FlutterError + 109;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryFlutterError;
                }
                throw null;
            }
        });
    }

    static {
        ArtificialStackFrames = 1;
        IsEnabledMessageCompanion();
        ColorUtils = new KProperty[]{Reflection.property1(new PropertyReference1Impl(TreasuryOfferActivity.class, "vm", "getVm()Lbr/com/xpinc/treasury/offer/presentation/TreasuryOfferViewModel;", 0))};
        int i = WakelockPlusApiCodec + 99;
        ArtificialStackFrames = i % 128;
        int i2 = i % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        TreasuryOfferActivity treasuryOfferActivity = (TreasuryOfferActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        TreasuryOfferViewModel treasuryOfferViewModel = (TreasuryOfferViewModel) treasuryOfferActivity.ColorUtils.FlutterError(treasuryOfferActivity, ColorUtils[0]);
        int i4 = WakelockPlusApi + 27;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return treasuryOfferViewModel;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 81;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        ActivityTreasuryOfferFeedbackBinding activityTreasuryOfferFeedbackBindingColorUtils = ActivityTreasuryOfferFeedbackBinding.ColorUtils(getLayoutInflater());
        this.IsEnabledMessage = activityTreasuryOfferFeedbackBindingColorUtils;
        if (activityTreasuryOfferFeedbackBindingColorUtils == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityTreasuryOfferFeedbackBindingColorUtils = null;
        }
        setContentView(activityTreasuryOfferFeedbackBindingColorUtils.ColorUtilsCompanion());
        FlutterError(new Object[]{this}, 297407074, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_searchview_description_submit).substring(6, 7).codePointAt(0) - 1172342920, 1915427569 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_quiz_after_sngl_true).substring(0, 11).codePointAt(0), AbstractC0374c.IsEnabledMessage(), -297407073, PixWithdrawPlacesModuleBuilder.Companion.FlutterError());
        FlutterError();
        int i4 = WakelockPlusApi + 35;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtils(TreasuryOfferActivity treasuryOfferActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasuryOfferActivity, "");
        treasuryOfferActivity.finish();
        int i4 = WakelockPlusApi + 73;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final TreasuryOfferActivity treasuryOfferActivity = (TreasuryOfferActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ActivityTreasuryOfferFeedbackBinding activityTreasuryOfferFeedbackBinding = treasuryOfferActivity.IsEnabledMessage;
        if (activityTreasuryOfferFeedbackBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityTreasuryOfferFeedbackBinding = null;
        }
        treasuryOfferActivity.setSupportActionBar(activityTreasuryOfferFeedbackBinding.ToggleMessageCompanion);
        ActivityTreasuryOfferFeedbackBinding activityTreasuryOfferFeedbackBinding2 = treasuryOfferActivity.IsEnabledMessage;
        if (activityTreasuryOfferFeedbackBinding2 == null) {
            int i4 = Messages_gKt + 75;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityTreasuryOfferFeedbackBinding2 = null;
        }
        SomaToolbar.setBackEnabled$default(activityTreasuryOfferFeedbackBinding2.ToggleMessageCompanion, treasuryOfferActivity, true, null, 4, null);
        ActivityTreasuryOfferFeedbackBinding activityTreasuryOfferFeedbackBinding3 = treasuryOfferActivity.IsEnabledMessage;
        if (activityTreasuryOfferFeedbackBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityTreasuryOfferFeedbackBinding3 = null;
        }
        activityTreasuryOfferFeedbackBinding3.ToggleMessageCompanion.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.treasury.offer.presentation.TreasuryOfferActivity$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = FlutterError + 1;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    TreasuryOfferActivity.FlutterError(this.ColorUtils, view);
                    throw null;
                }
                TreasuryOfferActivity.FlutterError(this.ColorUtils, view);
                int i7 = FlutterError + 51;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
            }
        });
        ActionBar supportActionBar = treasuryOfferActivity.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.IsEnabledMessage(treasuryOfferActivity.getString(br.com.xpinc.treasury.R.string.ColorUtilsCompanion));
            int i5 = Messages_gKt + 73;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
        }
        return null;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        ((TreasuryOfferViewModel) FlutterError(new Object[]{this}, 802689132, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), PixWithdrawPlacesModuleBuilder.Companion.FlutterError(), -802689130, PixWithdrawPlacesModuleBuilder.Companion.FlutterError())).FlutterError().observe(this, new SafeObserver(new Function1() { // from class: br.com.xpinc.treasury.offer.presentation.TreasuryOfferActivity$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtils;
                int i2 = 2 % 2;
                int i3 = FlutterError + 59;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    unitColorUtils = TreasuryOfferActivity.ColorUtils(this.IsEnabledMessageCompanion, (TreasuryOfferState) obj);
                    int i4 = 90 / 0;
                } else {
                    unitColorUtils = TreasuryOfferActivity.ColorUtils(this.IsEnabledMessageCompanion, (TreasuryOfferState) obj);
                }
                int i5 = FlutterError + 45;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        }));
        int i2 = Messages_gKt + 25;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(final TreasuryOfferActivity treasuryOfferActivity, TreasuryOfferState treasuryOfferState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(treasuryOfferActivity, "");
        ActivityTreasuryOfferFeedbackBinding activityTreasuryOfferFeedbackBinding = null;
        if (Intrinsics.areEqual(treasuryOfferState, TreasuryOfferState.Loading.INSTANCE)) {
            int i2 = Messages_gKt;
            int i3 = i2 + 51;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            ActivityTreasuryOfferFeedbackBinding activityTreasuryOfferFeedbackBinding2 = treasuryOfferActivity.IsEnabledMessage;
            if (activityTreasuryOfferFeedbackBinding2 == null) {
                int i5 = i2 + 19;
                WakelockPlusApi = i5 % 128;
                if (i5 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i6 = 44 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
                activityTreasuryOfferFeedbackBinding2 = null;
            }
            activityTreasuryOfferFeedbackBinding2.ColorUtils.setVisibility(0);
            ActivityTreasuryOfferFeedbackBinding activityTreasuryOfferFeedbackBinding3 = treasuryOfferActivity.IsEnabledMessage;
            if (activityTreasuryOfferFeedbackBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityTreasuryOfferFeedbackBinding3 = null;
            }
            activityTreasuryOfferFeedbackBinding3.ColorUtils.FlutterError();
            ActivityTreasuryOfferFeedbackBinding activityTreasuryOfferFeedbackBinding4 = treasuryOfferActivity.IsEnabledMessage;
            if (activityTreasuryOfferFeedbackBinding4 == null) {
                int i7 = Messages_gKt + 111;
                WakelockPlusApi = i7 % 128;
                if (i7 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityTreasuryOfferFeedbackBinding = activityTreasuryOfferFeedbackBinding4;
            }
            activityTreasuryOfferFeedbackBinding.IsEnabledMessageCompanion.setVisibility(8);
        } else if (Intrinsics.areEqual(treasuryOfferState, TreasuryOfferState.Success.INSTANCE)) {
            ActivityTreasuryOfferFeedbackBinding activityTreasuryOfferFeedbackBinding5 = treasuryOfferActivity.IsEnabledMessage;
            if (activityTreasuryOfferFeedbackBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityTreasuryOfferFeedbackBinding = activityTreasuryOfferFeedbackBinding5;
            }
            activityTreasuryOfferFeedbackBinding.ColorUtils.IsEnabledMessage = true;
            activityTreasuryOfferFeedbackBinding.ColorUtils.setVisibility(8);
            activityTreasuryOfferFeedbackBinding.IsEnabledMessageCompanion.setVisibility(0);
            activityTreasuryOfferFeedbackBinding.FlutterError.setVisibility(0);
            activityTreasuryOfferFeedbackBinding.FlutterError.setViewObject(new SomaFeedbackVO(treasuryOfferActivity.getString(br.com.xpinc.treasury.R.string.WakelockPlusApiCompanion), treasuryOfferActivity.getString(br.com.xpinc.treasury.R.string.ToggleMessage), Integer.valueOf(br.com.xpinc.treasury.R.drawable.ColorUtils), null, 8, null));
            activityTreasuryOfferFeedbackBinding.IsEnabledMessage.setText(treasuryOfferActivity.getString(br.com.xpinc.treasury.R.string.FlutterError));
            activityTreasuryOfferFeedbackBinding.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.treasury.offer.presentation.TreasuryOfferActivity$$ExternalSyntheticLambda2
                private static int ColorUtils = 1;
                private static int ColorUtilsCompanion;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i8 = 2 % 2;
                    int i9 = ColorUtils + 71;
                    ColorUtilsCompanion = i9 % 128;
                    if (i9 % 2 != 0) {
                        TreasuryOfferActivity.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, view);
                        int i10 = 66 / 0;
                    } else {
                        TreasuryOfferActivity.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, view);
                    }
                    int i11 = ColorUtils + 119;
                    ColorUtilsCompanion = i11 % 128;
                    int i12 = i11 % 2;
                }
            });
        } else {
            if (!Intrinsics.areEqual(treasuryOfferState, TreasuryOfferState.Error.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            ActivityTreasuryOfferFeedbackBinding activityTreasuryOfferFeedbackBinding6 = treasuryOfferActivity.IsEnabledMessage;
            if (activityTreasuryOfferFeedbackBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityTreasuryOfferFeedbackBinding = activityTreasuryOfferFeedbackBinding6;
            }
            activityTreasuryOfferFeedbackBinding.ColorUtils.IsEnabledMessage = true;
            activityTreasuryOfferFeedbackBinding.ColorUtils.setVisibility(8);
            activityTreasuryOfferFeedbackBinding.IsEnabledMessageCompanion.setVisibility(0);
            activityTreasuryOfferFeedbackBinding.ColorUtilsCompanion.setVisibility(0);
            activityTreasuryOfferFeedbackBinding.ColorUtilsCompanion.setViewObject(new SomaFeedbackVO(treasuryOfferActivity.getString(br.com.xpinc.treasury.R.string.ColorUtils), treasuryOfferActivity.getString(br.com.xpinc.treasury.R.string.IsEnabledMessageCompanion), Integer.valueOf(br.com.xpinc.treasury.R.drawable.IsEnabledMessage), null, 8, null));
            activityTreasuryOfferFeedbackBinding.IsEnabledMessage.setText(treasuryOfferActivity.getString(br.com.xpinc.treasury.R.string.FlutterError));
            activityTreasuryOfferFeedbackBinding.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.treasury.offer.presentation.TreasuryOfferActivity$$ExternalSyntheticLambda3
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i8 = 2 % 2;
                    int i9 = FlutterError + 61;
                    ColorUtils = i9 % 128;
                    if (i9 % 2 == 0) {
                        TreasuryOfferActivity.IsEnabledMessage(this.ColorUtilsCompanion, view);
                        throw null;
                    }
                    TreasuryOfferActivity.IsEnabledMessage(this.ColorUtilsCompanion, view);
                    int i10 = ColorUtils + 33;
                    FlutterError = i10 % 128;
                    if (i10 % 2 != 0) {
                        throw null;
                    }
                }
            });
            int i8 = WakelockPlusApi + 43;
            Messages_gKt = i8 % 128;
            int i9 = i8 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final void ColorUtilsCompanion(TreasuryOfferActivity treasuryOfferActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 87;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasuryOfferActivity, "");
        treasuryOfferActivity.finish();
        int i4 = Messages_gKt + 109;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void IsEnabledMessage(TreasuryOfferActivity treasuryOfferActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 67;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(treasuryOfferActivity, "");
            treasuryOfferActivity.finish();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(treasuryOfferActivity, "");
        treasuryOfferActivity.finish();
        int i3 = WakelockPlusApi + 101;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0298  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(short r27, int r28, byte r29, int r30, int r31, java.lang.Object[] r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 725
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.offer.presentation.TreasuryOfferActivity.b(short, int, byte, int, int, java.lang.Object[]):void");
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cAxisFromString = (char) ((-1) - MotionEvent.axisFromString(""));
            int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 872;
            int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 36;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[15], bArr[18], bArr[8], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, fadingEdgeLength, packedPositionChild, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 130), (-1914499122) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.copy).substring(0, 3).length(), (byte) Gravity.getAbsoluteGravity(0, 0), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_text_field).substring(1, 9).codePointAt(4) - 195, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(0) + 47981497, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 49), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(3) - 1914499214, (byte) View.resolveSize(0, 0), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) - 90, 47981617 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cAxisFromString2 = (char) ((-1) - MotionEvent.axisFromString(""));
            int pressedStateDuration = 872 - (ViewConfiguration.getPressedStateDuration() >> 16);
            int maxKeyCode = 35 - (KeyEvent.getMaxKeyCode() >> 16);
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[23], bArr2[15], bArr2[12], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString2, pressedStateDuration, maxKeyCode, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i2 = WakelockPlusApi + 81;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char mirror = (char) ('0' - AndroidCharacter.getMirror('0'));
                int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 872;
                int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 35;
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr3[7], bArr3[11], (byte) ($$b & 160), objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(mirror, keyRepeatDelay, jumpTapTimeout, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i6 = (~System.identityHashCode(this)) | 410930438;
            int i7 = ((256617433 + (i6 * 495)) + (((~i6) | 140643334) * 495)) - 745950658;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b((short) (45 - Color.alpha(0)), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(7) - 1914499224, (byte) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0)), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_navigate_to_year_description).substring(0, 3).codePointAt(1) - 187, 47981632 - (Process.myPid() >> 22), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((short) (TextUtils.getCapsMode("", 0, 0) + 71), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1914499146, (byte) (AndroidCharacter.getMirror('0') - '0'), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_searchview_description_search).substring(1, 2).length() - 91, 47981649 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {429962764};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), Color.alpha(0) + 1188, 33 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -745950658, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    int longPressTimeout = 872 - (ViewConfiguration.getLongPressTimeout() >> 16);
                    int minimumFlingVelocity = 35 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[7], bArr4[11], (byte) ($$b & 160), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c, longPressTimeout, minimumFlingVelocity, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.indexOf("", "", 0, 0), ExpandableListView.getPackedPositionChild(0L) + 1091, TextUtils.getOffsetBefore("", 0) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                    int offsetBefore = 872 - TextUtils.getOffsetBefore("", 0);
                    int windowTouchSlop = 35 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr5[7], bArr5[11], (byte) ($$b & 160), objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel, offsetBefore, windowTouchSlop, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 130), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1914499154, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) - 90, 9291 - AndroidCharacter.getMirror('0'), objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 49), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 1914499133, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 125, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_input_invalid_for_pattern).substring(26, 27).codePointAt(0) + 47981516, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char pressedStateDuration2 = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                        int iIndexOf = 871 - TextUtils.indexOf((CharSequence) "", '0');
                        int iGreen = Color.green(0) + 35;
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr6[23], bArr6[15], bArr6[12], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration2, iIndexOf, iGreen, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cRed = (char) Color.red(0);
                        int packedPositionType = 872 - ExpandableListView.getPackedPositionType(0L);
                        int mirror2 = AndroidCharacter.getMirror('0') - '\r';
                        byte[] bArr7 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr7[15], bArr7[18], bArr7[8], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cRed, packedPositionType, mirror2, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        int i10 = ((int[]) objArr[3])[0];
        int i11 = ((int[]) objArr[2])[0];
        if (i11 == i10) {
            int i12 = WakelockPlusApi + 11;
            Messages_gKt = i12 % 128;
            int i13 = i12 % 2;
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i14 = ((int[]) objArr[0])[0];
            int i15 = ((int[]) objArr[2])[0];
            int i16 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i17 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1372225435;
            int i18 = ~i17;
            int i19 = ~(520863160 | i18);
            int i20 = i14 + 622530852 + ((550765124 | i19) * (-712)) + (((~(i17 | 1071628284)) | (~(i18 | (-550765125)))) * (-712)) + (((-634727373) | i19) * 712);
            int i21 = (i20 << 13) ^ i20;
            int i22 = i21 ^ (i21 >>> 17);
            ((int[]) objArr18[0])[0] = i22 ^ (i22 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            for (String str : strArr3) {
                int i23 = WakelockPlusApi + 41;
                Messages_gKt = i23 % 128;
                int i24 = i23 % 2;
                arrayList.add(str);
            }
        }
        Toast.makeText((Context) null, i11 / (((i11 - 1) * i11) % 2), 0).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i25 = ((int[]) objArr[0])[0];
        int i26 = ((int[]) objArr[2])[0];
        int i27 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int i28 = i25 + ((((~((-8388693) | r1)) | 978849824) * 449) - 1149778448) + (((~((~((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().keyboard) | (-8388693))) | 978849824) * 449);
        int i29 = (i28 << 13) ^ i28;
        int i30 = i29 ^ (i29 >>> 17);
        ((int[]) objArr19[0])[0] = i30 ^ (i30 << 5);
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        TreasuryOfferActivity treasuryOfferActivity = (TreasuryOfferActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(treasuryOfferActivity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 55;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static void IsEnabledMessageCompanion() {
        IsEnabledMessageCompanion = -505449891;
        FlutterError = 486320609;
        ToggleMessage = 1860196648;
        ToggleMessageCompanion = new byte[]{5, -64, -36, -53, 33, -2, -64, -39, -55, -46, 46, 45, -109, -52, 9, -126, -45, -46, -43, -58, -34, -59, Ascii.SO, Ascii.FS, 8, Ascii.EM, Ascii.FF, Ascii.SI, 16, 7, 34, 19, 38, Ascii.ETB, 3, Ascii.EM, Ascii.VT, Ascii.SI, 99, 124, 108, 117, 65, SignedBytes.MAX_POWER_OF_TWO, 34, 116, 88, 112, -87, Ascii.CAN, 6, 80, 114, Ascii.SI, 2, Ascii.SYN, 93, 44, Ascii.SYN, 115, 106, 48, 6, 124, Ascii.SYN, 7, 122, 2, Ascii.FF};
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = Messages_gKt + 119;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 84 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = Messages_gKt + 123;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 97 / 0;
        }
    }

    private final void ColorUtilsCompanion() {
        FlutterError(new Object[]{this}, 297407074, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_searchview_description_submit).substring(6, 7).codePointAt(0) - 1172342920, 1915427569 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_quiz_after_sngl_true).substring(0, 11).codePointAt(0), AbstractC0374c.IsEnabledMessage(), -297407073, PixWithdrawPlacesModuleBuilder.Companion.FlutterError());
    }

    private static /* synthetic */ void ColorUtils(TreasuryOfferActivity treasuryOfferActivity, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(treasuryOfferActivity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 31;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(TreasuryOfferActivity treasuryOfferActivity, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(treasuryOfferActivity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 65;
            Messages_gKt = i4 % 128;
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

    private final TreasuryOfferViewModel IsEnabledMessage() {
        return (TreasuryOfferViewModel) FlutterError(new Object[]{this}, 802689132, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), PixWithdrawPlacesModuleBuilder.Companion.FlutterError(), -802689130, PixWithdrawPlacesModuleBuilder.Companion.FlutterError());
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(TreasuryOfferActivity treasuryOfferActivity, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(treasuryOfferActivity, view);
        int i4 = Messages_gKt + 55;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(TreasuryOfferActivity treasuryOfferActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 79;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(treasuryOfferActivity, view);
        int i4 = Messages_gKt + 79;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessage(TreasuryOfferActivity treasuryOfferActivity, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(new Object[]{treasuryOfferActivity, view}, -1915082106, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1915082106, AbstractC0374c.IsEnabledMessage());
        int i4 = Messages_gKt + 85;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(TreasuryOfferActivity treasuryOfferActivity, TreasuryOfferState treasuryOfferState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(treasuryOfferActivity, treasuryOfferState);
        int i4 = WakelockPlusApi + 95;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }
}
