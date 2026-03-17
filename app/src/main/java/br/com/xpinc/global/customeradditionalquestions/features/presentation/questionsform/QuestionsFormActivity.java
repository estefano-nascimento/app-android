package br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentTransaction;
import br.com.xpinc.global.customeradditionalquestions.R;
import br.com.xpinc.global.customeradditionalquestions.databinding.ActivityQuestionsFormBinding;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.FormGroup;
import br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.mkv.DefaultEbmlReader;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.android.gms.internal.location.zzct;
import com.google.common.base.Ascii;
import com.pichillilorenzo.flutter_inappwebview_android.types.UserContentController;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.utils.ViewExtentionKt;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanioncodec2;
import org.bouncycastle.crypto.digests.Kangaroo;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 #2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0003J'\u0010\u0011\u001a\u00020\u00062\u0018\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u001a0\u0019¢\u0006\u0004\b\u0011\u0010\u001cR\u0016\u0010\u0011\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u001eR\u001b\u0010\u0016\u001a\u00020\u001f8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010 \u001a\u0004\b!\u0010\""}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "WakelockPlusApi", "ToggleMessage", "IsEnabledMessageCompanion", "ColorUtils", "IsEnabledMessage", "WakelockPlusApiCompanion", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/FormGroup;", "FlutterError", "(Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/FormGroup;)V", "ColorUtilsCompanion", "", "Lkotlin/Pair;", "", "(Ljava/util/List;)V", "Lbr/com/xpinc/global/customeradditionalquestions/databinding/ActivityQuestionsFormBinding;", "Lbr/com/xpinc/global/customeradditionalquestions/databinding/ActivityQuestionsFormBinding;", "Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "ToggleMessageCompanion", "()Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormViewModel;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuestionsFormActivity extends BaseMvvmActivity {
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage;
    private static char[] IsEnabledMessageCompanion;
    private static boolean Messages_gKt;
    private static boolean ToggleMessage;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ViewModelDelegate FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ActivityQuestionsFormBinding IsEnabledMessageCompanion;
    private static final byte[] $$c = {7, -41, 6, -73};
    private static final int $$d = 139;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {48, 116, 125, 49, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 180;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0022 -> B:23:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r5, int r6, int r7) {
        /*
            int r7 = r7 * 4
            int r7 = 117 - r7
            int r6 = r6 + 4
            int r5 = r5 * 2
            int r0 = r5 + 1
            byte[] r1 = br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormActivity.$$c
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L14
            r4 = r5
            r3 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r6 = r6 + 1
            if (r3 != r5) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L22:
            r4 = r1[r6]
            int r3 = r3 + 1
        L26:
            int r4 = -r4
            int r7 = r7 + r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormActivity.$$e(int, int, int):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = i3 | i9;
        int i11 = (~(i7 | i3)) | i9 | (~(i8 | i3));
        int i12 = ~((~i3) | i6 | i5);
        int i13 = i6 + i5 + i + ((-2027816600) * i2) + ((-1234684791) * i4);
        int i14 = i13 * i13;
        int i15 = (i6 * (-132237830)) + 1711013888 + ((-132237830) * i5) + (i10 * 228444679) + (228444679 * i11) + ((-228444679) * i12) + (96206848 * i) + (811597824 * i2) + (1100742656 * i4) + (1751056384 * i14);
        int i16 = ((i6 * 572746074) - 905264446) + (i5 * 572746074) + (i10 * (-489)) + (i11 * (-489)) + (i12 * 489) + (i * 572745585) + (i2 * 982511336) + (i4 * (-774025351)) + (i14 * 1257177088);
        int i17 = i15 + (i16 * i16 * 1874919424);
        if (i17 == 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i17 != 2) {
            return i17 != 3 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr);
        }
        final QuestionsFormActivity questionsFormActivity = (QuestionsFormActivity) objArr[0];
        int i18 = 2 % 2;
        QuestionsFormActivity questionsFormActivity2 = questionsFormActivity;
        questionsFormActivity.ToggleMessageCompanion().IsEnabledMessage().observe(questionsFormActivity2, new SafeObserver(new Function1() { // from class: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i19 = 2 % 2;
                int i20 = ColorUtils + 15;
                ColorUtilsCompanion = i20 % 128;
                int i21 = i20 % 2;
                Unit unitFlutterError = QuestionsFormActivity.FlutterError(this.FlutterError, (FormGroup) obj);
                int i22 = ColorUtils + 51;
                ColorUtilsCompanion = i22 % 128;
                if (i22 % 2 != 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        }));
        questionsFormActivity.ToggleMessageCompanion().ColorUtilsCompanion().observe(questionsFormActivity2, new SafeObserver(new Function1() { // from class: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i19 = 2 % 2;
                int i20 = ColorUtils + 89;
                IsEnabledMessageCompanion = i20 % 128;
                if (i20 % 2 == 0) {
                    QuestionsFormActivity.ColorUtilsCompanion(this.IsEnabledMessage, (QuestionsNavigation) obj);
                    throw null;
                }
                Unit unitColorUtilsCompanion = QuestionsFormActivity.ColorUtilsCompanion(this.IsEnabledMessage, (QuestionsNavigation) obj);
                int i21 = IsEnabledMessageCompanion + 61;
                ColorUtils = i21 % 128;
                int i22 = i21 % 2;
                return unitColorUtilsCompanion;
            }
        }));
        questionsFormActivity.ToggleMessageCompanion().ColorUtils().observe(questionsFormActivity2, new SafeObserver(new Function1() { // from class: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormActivity$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtilsCompanion;
                int i19 = 2 % 2;
                int i20 = ColorUtilsCompanion + 123;
                FlutterError = i20 % 128;
                if (i20 % 2 == 0) {
                    unitColorUtilsCompanion = QuestionsFormActivity.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (QuestionsState) obj);
                    int i21 = 54 / 0;
                } else {
                    unitColorUtilsCompanion = QuestionsFormActivity.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (QuestionsState) obj);
                }
                int i22 = ColorUtilsCompanion + 103;
                FlutterError = i22 % 128;
                if (i22 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        }));
        int i19 = WakelockPlusApiCompanion + 27;
        WakelockPlusApi = i19 % 128;
        int i20 = i19 % 2;
        return null;
    }

    private static void a(short s, short s2, byte b, Object[] objArr) {
        int i = (s * 3) + 4;
        byte[] bArr = $$a;
        int i2 = (b * 3) + 67;
        byte[] bArr2 = new byte[25 - s2];
        int i3 = 24 - s2;
        int i4 = -1;
        if (bArr == null) {
            i++;
            i2 = i + (-i3);
        }
        while (true) {
            int i5 = i2;
            int i6 = i;
            i4++;
            bArr2[i4] = (byte) i5;
            if (i4 == i3) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                i = i6 + 1;
                i2 = i5 + (-bArr[i6]);
            }
        }
    }

    public QuestionsFormActivity() {
        final QuestionsFormActivity questionsFormActivity = this;
        this.FlutterError = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(QuestionsFormViewModel.class), questionsFormActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            private DaggerViewModelFactory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = ColorUtils + 1;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    questionsFormActivity.getVmFactory();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                DaggerViewModelFactory vmFactory = questionsFormActivity.getVmFactory();
                int i3 = ColorUtils + 93;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 73;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessage = IsEnabledMessage();
                int i4 = ColorUtils + 121;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryIsEnabledMessage;
            }
        });
    }

    static {
        ToggleMessageCompanion = 0;
        FlutterError();
        IsEnabledMessage = new KProperty[]{Reflection.property1(new PropertyReference1Impl(QuestionsFormActivity.class, "vm", "getVm()Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanioncodec2 + 41;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private final QuestionsFormViewModel ToggleMessageCompanion() {
        ViewModelDelegate viewModelDelegate;
        QuestionsFormActivity questionsFormActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            viewModelDelegate = this.FlutterError;
            questionsFormActivity = this;
            kProperty = IsEnabledMessage[1];
        } else {
            viewModelDelegate = this.FlutterError;
            questionsFormActivity = this;
            kProperty = IsEnabledMessage[0];
        }
        QuestionsFormViewModel questionsFormViewModel = (QuestionsFormViewModel) viewModelDelegate.FlutterError(questionsFormActivity, kProperty);
        int i3 = WakelockPlusApi + 79;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return questionsFormViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        ActivityQuestionsFormBinding activityQuestionsFormBinding = (ActivityQuestionsFormBinding) DataBindingUtil.setContentView(this, R.layout.FlutterError);
        this.IsEnabledMessageCompanion = activityQuestionsFormBinding;
        if (activityQuestionsFormBinding == null) {
            int i4 = WakelockPlusApiCompanion + 83;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityQuestionsFormBinding = null;
        }
        activityQuestionsFormBinding.setLifecycleOwner(this);
        IsEnabledMessage(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{this}, UserContentController.AnonymousClass2.ColorUtilsCompanion(), -1758919767, 1758919767);
        IsEnabledMessage(UserContentController.AnonymousClass2.ColorUtilsCompanion(), DefaultEbmlReader.AnonymousClass1.IsEnabledMessage(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.default_error_message).substring(7, 8).codePointAt(0) - 342616956, 392725297, -392725295);
        WakelockPlusApiCompanion();
        int i6 = WakelockPlusApiCompanion + 35;
        WakelockPlusApi = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() == 16908332) {
            int i2 = WakelockPlusApiCompanion + 115;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            onBackPressed();
        } else {
            Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        }
        boolean zOnOptionsItemSelected = super.onOptionsItemSelected(item);
        int i4 = WakelockPlusApi + 103;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 87 / 0;
        }
        return zOnOptionsItemSelected;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            QuestionsFormViewModel.IsEnabledMessage(158099087, -158099085, new Object[]{ToggleMessageCompanion()}, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils());
            super.onBackPressed();
            int i3 = WakelockPlusApiCompanion + 63;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        QuestionsFormViewModel.IsEnabledMessage(158099087, -158099085, new Object[]{ToggleMessageCompanion()}, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils());
        super.onBackPressed();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtils(java.lang.Object[] r11) {
        /*
            r0 = 0
            r11 = r11[r0]
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormActivity r11 = (br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormActivity) r11
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormActivity.WakelockPlusApiCompanion
            int r2 = r2 + 71
            int r3 = r2 % 128
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormActivity.WakelockPlusApi = r3
            int r2 = r2 % r1
            r4 = 0
            if (r2 == 0) goto L1b
            br.com.xpinc.global.customeradditionalquestions.databinding.ActivityQuestionsFormBinding r2 = r11.IsEnabledMessageCompanion
            r5 = 4
            int r5 = r5 / r0
            if (r2 != 0) goto L2c
            goto L1f
        L1b:
            br.com.xpinc.global.customeradditionalquestions.databinding.ActivityQuestionsFormBinding r2 = r11.IsEnabledMessageCompanion
            if (r2 != 0) goto L2c
        L1f:
            int r3 = r3 + 111
            int r0 = r3 % 128
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormActivity.WakelockPlusApiCompanion = r0
            int r3 = r3 % r1
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r2 = r4
        L2c:
            com.xpinc.soma.toolbar.SomaToolbar r5 = r2.FlutterError
            android.content.res.Resources r0 = r5.getResources()
            int r2 = br.com.xpinc.global.customeradditionalquestions.R.string.FlutterError
            java.lang.String r0 = r0.getString(r2)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r5.setTitle(r0)
            r0 = r5
            androidx.appcompat.widget.Toolbar r0 = (androidx.appcompat.widget.Toolbar) r0
            r11.setSupportActionBar(r0)
            r6 = r11
            androidx.appcompat.app.AppCompatActivity r6 = (androidx.appcompat.app.AppCompatActivity) r6
            r7 = 1
            r8 = 0
            r9 = 4
            r10 = 0
            com.xpinc.soma.toolbar.SomaToolbar.setBackEnabled$default(r5, r6, r7, r8, r9, r10)
            int r11 = br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormActivity.WakelockPlusApiCompanion
            int r11 = r11 + 49
            int r0 = r11 % 128
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormActivity.WakelockPlusApi = r0
            int r11 = r11 % r1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormActivity.ColorUtils(java.lang.Object[]):java.lang.Object");
    }

    private static final Unit ColorUtilsCompanion(QuestionsFormActivity questionsFormActivity, FormGroup formGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(questionsFormActivity, "");
        Intrinsics.checkNotNull(formGroup);
        questionsFormActivity.FlutterError(formGroup);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 105;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessage(QuestionsFormActivity questionsFormActivity, QuestionsNavigation questionsNavigation) {
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 113;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(questionsFormActivity, "");
        if (questionsNavigation == null) {
            int i5 = WakelockPlusApiCompanion + 39;
            int i6 = i5 % 128;
            WakelockPlusApi = i6;
            int i7 = i5 % 2;
            int i8 = i6 + 33;
            WakelockPlusApiCompanion = i8 % 128;
            int i9 = i8 % 2;
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[questionsNavigation.ordinal()];
        }
        if (i != 1) {
            int i10 = WakelockPlusApiCompanion;
            int i11 = i10 + 15;
            WakelockPlusApi = i11 % 128;
            if (i11 % 2 == 0 ? i == 2 : i == 2) {
                questionsFormActivity.IsEnabledMessageCompanion();
            } else {
                int i12 = i10 + 79;
                WakelockPlusApi = i12 % 128;
                int i13 = i12 % 2;
                Reflection.getOrCreateKotlinClass(questionsFormActivity.getClass()).getSimpleName();
            }
        } else {
            questionsFormActivity.ColorUtils();
        }
        return Unit.INSTANCE;
    }

    private static final Unit FlutterError(QuestionsFormActivity questionsFormActivity, QuestionsState questionsState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        WakelockPlusApi = i2 % 128;
        ActivityQuestionsFormBinding activityQuestionsFormBinding = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(questionsFormActivity, "");
            activityQuestionsFormBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(questionsFormActivity, "");
        int i3 = questionsState == null ? -1 : WhenMappings.$EnumSwitchMapping$1[questionsState.ordinal()];
        if (i3 == 1) {
            ActivityQuestionsFormBinding activityQuestionsFormBinding2 = questionsFormActivity.IsEnabledMessageCompanion;
            if (activityQuestionsFormBinding2 == null) {
                int i4 = WakelockPlusApiCompanion + 87;
                WakelockPlusApi = i4 % 128;
                if (i4 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i5 = 22 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
                activityQuestionsFormBinding2 = null;
            }
            FragmentContainerView fragmentContainerView = activityQuestionsFormBinding2.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(fragmentContainerView, "");
            ViewExtentionKt.FlutterError(fragmentContainerView);
            ActivityQuestionsFormBinding activityQuestionsFormBinding3 = questionsFormActivity.IsEnabledMessageCompanion;
            if (activityQuestionsFormBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityQuestionsFormBinding = activityQuestionsFormBinding3;
            }
            SomaProgressView somaProgressView = activityQuestionsFormBinding.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaProgressView);
        } else if (i3 != 2) {
            int i6 = WakelockPlusApiCompanion;
            int i7 = i6 + 41;
            WakelockPlusApi = i7 % 128;
            if (i7 % 2 == 0 ? i3 == 3 : i3 == 5) {
                questionsFormActivity.IsEnabledMessage();
            } else if (i3 != 4) {
                int i8 = i6 + 65;
                WakelockPlusApi = i8 % 128;
                int i9 = i8 % 2;
                Reflection.getOrCreateKotlinClass(questionsFormActivity.getClass()).getSimpleName();
            } else {
                ActivityQuestionsFormBinding activityQuestionsFormBinding4 = questionsFormActivity.IsEnabledMessageCompanion;
                if (activityQuestionsFormBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    activityQuestionsFormBinding4 = null;
                }
                FragmentContainerView fragmentContainerView2 = activityQuestionsFormBinding4.IsEnabledMessageCompanion;
                Intrinsics.checkNotNullExpressionValue(fragmentContainerView2, "");
                ViewExtentionKt.IsEnabledMessageCompanion(fragmentContainerView2);
                ActivityQuestionsFormBinding activityQuestionsFormBinding5 = questionsFormActivity.IsEnabledMessageCompanion;
                if (activityQuestionsFormBinding5 == null) {
                    int i10 = WakelockPlusApi + 45;
                    WakelockPlusApiCompanion = i10 % 128;
                    int i11 = i10 % 2;
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    activityQuestionsFormBinding = activityQuestionsFormBinding5;
                }
                SomaProgressView somaProgressView2 = activityQuestionsFormBinding.ColorUtils;
                Intrinsics.checkNotNullExpressionValue(somaProgressView2, "");
                ViewExtentionKt.FlutterError(somaProgressView2);
            }
        } else {
            questionsFormActivity.ColorUtils();
        }
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        setResult(0);
        finish();
        int i4 = WakelockPlusApiCompanion + 49;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            setResult(-1);
            finish();
        } else {
            setResult(-1);
            finish();
            throw null;
        }
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        setResult(1);
        finish();
        int i4 = WakelockPlusApiCompanion + 75;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion().FlutterError();
        int i4 = WakelockPlusApi + 1;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 3 / 0;
        }
    }

    private final void FlutterError(FormGroup p0) {
        int i = 2 % 2;
        BackStackRecord backStackRecord = new BackStackRecord(getSupportFragmentManager());
        int i2 = R.anim.FlutterError;
        int i3 = R.anim.IsEnabledMessageCompanion;
        int i4 = R.anim.ColorUtilsCompanion;
        int i5 = R.anim.IsEnabledMessage;
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda1 = i2;
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        backStackRecord.ICustomTabsCallback = i4;
        backStackRecord._BOUNDARY = i5;
        int i6 = R.id.FlutterError;
        QuestionsFormItemFragment questionsFormItemFragment = new QuestionsFormItemFragment();
        QuestionsFormItemFragment.IsEnabledMessageCompanion(-1128993456, new Object[]{questionsFormItemFragment, p0}, Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), Kangaroo.FlutterError(), 1128993460);
        Unit unit = Unit.INSTANCE;
        FragmentTransaction fragmentTransactionIsEnabledMessageCompanion = backStackRecord.IsEnabledMessageCompanion(i6, questionsFormItemFragment);
        if (fragmentTransactionIsEnabledMessageCompanion.ToggleMessage) {
            int i7 = WakelockPlusApi + 63;
            WakelockPlusApiCompanion = i7 % 128;
            int i8 = i7 % 2;
            fragmentTransactionIsEnabledMessageCompanion.ColorUtils = true;
            fragmentTransactionIsEnabledMessageCompanion.ArtificialStackFrames = "";
            int i9 = WakelockPlusApi + 123;
            WakelockPlusApiCompanion = i9 % 128;
            int i10 = i9 % 2;
            fragmentTransactionIsEnabledMessageCompanion.FlutterError();
            return;
        }
        throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 61;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion().IsEnabledMessageCompanion();
        int i4 = WakelockPlusApi + 55;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion(List<Pair<String, String>> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ToggleMessageCompanion().ColorUtilsCompanion(p0);
        int i4 = WakelockPlusApiCompanion + 85;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormActivity$Companion_;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static void b(int[] iArr, int i, byte[] bArr, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        WakelockPlusApiCompanioncodec2 wakelockPlusApiCompanioncodec2 = new WakelockPlusApiCompanioncodec2();
        char[] cArr2 = IsEnabledMessageCompanion;
        if (cArr2 != null) {
            int i3 = $11 + 31;
            $10 = i3 % 128;
            int i4 = i3 % 2;
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            for (int i5 = 0; i5 < length; i5++) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i5])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(1327456273);
                    if (objColorUtils == null) {
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (ImageFormat.getBitsPerPixel(0) + 37383), 2474 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 42, -1263731243, false, TtmlNode.TAG_P, new Class[]{Integer.TYPE});
                    }
                    cArr3[i5] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr3;
        }
        Object[] objArr3 = {Integer.valueOf(ColorUtilsCompanion)};
        Object objColorUtils2 = ICustomTabsService.ColorUtils(-753343651);
        if (objColorUtils2 == null) {
            byte b = (byte) 0;
            byte b2 = (byte) (b - 1);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (1429 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 575, 29 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 682327705, false, $$e(b, b2, (byte) (b2 + 1)), new Class[]{Integer.TYPE});
        }
        int iIntValue = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
        int i6 = 46848;
        if (Messages_gKt) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = bArr.length;
            char[] cArr4 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr4[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[bArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] + i] - iIntValue);
                Object[] objArr4 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (KeyEvent.getDeadChar(0, 0) + i6), (ViewConfiguration.getTapTimeout() >> 16) + 74, TextUtils.getOffsetBefore("", 0) + 30, -349796487, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
                i6 = 46848;
            }
            objArr[0] = new String(cArr4);
            return;
        }
        if (!ToggleMessage) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = iArr.length;
            char[] cArr5 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr5[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[iArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion++;
            }
            objArr[0] = new String(cArr5);
            return;
        }
        wakelockPlusApiCompanioncodec2.IsEnabledMessage = cArr.length;
        char[] cArr6 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
        wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
        while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
            cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[cArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
            Object[] objArr5 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
            Object objColorUtils4 = ICustomTabsService.ColorUtils(278207165);
            if (objColorUtils4 == null) {
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.myTid() >> 22) + 46848), 75 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 31 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), -349796487, false, "y", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils4).invoke(null, objArr5);
            int i7 = $10 + 55;
            $11 = i7 % 128;
            int i8 = i7 % 2;
        }
        objArr[0] = new String(cArr6);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        int i2 = 0;
        if (objColorUtils == null) {
            char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0));
            int maximumFlingVelocity = 872 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
            int iMyTid = 35 - (Process.myTid() >> 22);
            byte b = $$a[15];
            Object[] objArr2 = new Object[1];
            a(b, b, r1[18], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, maximumFlingVelocity, iMyTid, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_action_bar_home_description).substring(0, 3).length() + 124, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 92, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
            int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 872;
            int i3 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 35;
            Object[] objArr5 = new Object[1];
            a((byte) ($$a[10] + 1), r16[23], r16[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, maxKeyCode, i3, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cMyPid = (char) (Process.myPid() >> 22);
                int iMyPid = 872 - (Process.myPid() >> 22);
                int offsetAfter = TextUtils.getOffsetAfter("", 0) + 35;
                byte[] bArr = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr[34], bArr[7], bArr[11], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cMyPid, iMyPid, offsetAfter, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(9) - 2010582143;
            int i6 = 809045292 + ((iCodePointAt | 144833084) * (-50));
            int i7 = ~((-136374793) | iCodePointAt);
            int i8 = ~iCodePointAt;
            int i9 = i6 + ((i7 | (~((-874382657) | i8))) * 50) + (((~(i8 | 144833084)) | (~((-1010757449) | i8)) | 874382656) * 50) + 2004835739;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.copy).substring(0, 3).length() + 124, new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(null, 175 - AndroidCharacter.getMirror('0'), new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-533153332};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) KeyEvent.keyCodeFromString(""), 1188 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 33 - Color.red(0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 2004835739, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char longPressTimeout = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                    int iIndexOf = 872 - TextUtils.indexOf("", "");
                    int iIndexOf2 = 34 - TextUtils.indexOf((CharSequence) "", '0', 0);
                    byte[] bArr2 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr2[34], bArr2[7], bArr2[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(longPressTimeout, iIndexOf, iIndexOf2, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) View.combineMeasuredStates(0, 0), Color.rgb(0, 0, 0) + 16778306, 52 - View.combineMeasuredStates(0, 0)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char maximumFlingVelocity2 = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                    int packedPositionType = 872 - ExpandableListView.getPackedPositionType(0L);
                    int i12 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 35;
                    byte[] bArr3 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr3[34], bArr3[7], bArr3[11], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(maximumFlingVelocity2, packedPositionType, i12, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 109, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_searchview_description_search).substring(1, 2).codePointAt(0) + 26, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        int keyRepeatTimeout = 872 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                        int iKeyCodeFromString = 35 - KeyEvent.keyCodeFromString("");
                        Object[] objArr16 = new Object[1];
                        a((byte) ($$a[10] + 1), r3[23], r3[15], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(minimumFlingVelocity, keyRepeatTimeout, iKeyCodeFromString, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char c = (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
                        int absoluteGravity = 872 - Gravity.getAbsoluteGravity(0, 0);
                        int longPressTimeout2 = 35 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        byte b2 = $$a[15];
                        Object[] objArr17 = new Object[1];
                        a(b2, b2, r1[18], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c, absoluteGravity, longPressTimeout2, 573025130, false, (String) objArr17[0], null);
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
        if (((int[]) objArr[2])[0] == ((int[]) objArr[3])[0]) {
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i13 = ((int[]) objArr[0])[0];
            int i14 = ((int[]) objArr[2])[0];
            int i15 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i16 = i13 + (((9962496 | r1) * (-196)) - 1347516604) + (((~(System.identityHashCode(this) | 580523408)) | 570560912) * 196);
            int i17 = (i16 << 13) ^ i16;
            int i18 = i17 ^ (i17 >>> 17);
            ((int[]) objArr18[0])[0] = i18 ^ (i18 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 == null) {
            throw null;
        }
        int i19 = WakelockPlusApi + 79;
        while (true) {
            WakelockPlusApiCompanion = i19 % 128;
            int i20 = i19 % 2;
            if (i2 >= strArr3.length) {
                throw null;
            }
            int i21 = WakelockPlusApiCompanion + 99;
            WakelockPlusApi = i21 % 128;
            int i22 = i21 % 2;
            arrayList.add(strArr3[i2]);
            i2++;
            i19 = WakelockPlusApi + 99;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        QuestionsFormActivity questionsFormActivity = (QuestionsFormActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onPause();
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 27;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 48 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        QuestionsFormActivity questionsFormActivity = (QuestionsFormActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = WakelockPlusApi + 1;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    static void FlutterError() {
        IsEnabledMessageCompanion = new char[]{37363, 37262, 37364, 37250, 37249, 37259, 37326, 37253, 37349, 37275, 37252, 37367, 37263, 37333, 37260, 37365, 37261, 37248, 37346, 37258, 37254, 37257, 37352, 37256};
        ColorUtilsCompanion = -1799254000;
        ToggleMessage = true;
        Messages_gKt = true;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        IsEnabledMessage(UserContentController.AnonymousClass2.ColorUtilsCompanion(), DefaultEbmlReader.AnonymousClass1.IsEnabledMessage(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{this}, DefaultEbmlReader.AnonymousClass1.IsEnabledMessage(), -1619331551, 1619331554);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        IsEnabledMessage(DefaultEbmlReader.AnonymousClass1.IsEnabledMessage(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{this}, UserContentController.AnonymousClass2.ColorUtilsCompanion(), -631885656, 631885657);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = WakelockPlusApiCompanion + 39;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void WakelockPlusApi() {
        IsEnabledMessage(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{this}, UserContentController.AnonymousClass2.ColorUtilsCompanion(), -1758919767, 1758919767);
    }

    private final void ToggleMessage() {
        int iColorUtilsCompanion = UserContentController.AnonymousClass2.ColorUtilsCompanion();
        IsEnabledMessage(UserContentController.AnonymousClass2.ColorUtilsCompanion(), DefaultEbmlReader.AnonymousClass1.IsEnabledMessage(), iColorUtilsCompanion, new Object[]{this}, (-342616956) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.default_error_message).substring(7, 8).codePointAt(0), 392725297, -392725295);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(QuestionsFormActivity questionsFormActivity, QuestionsState questionsState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(questionsFormActivity, questionsState);
        int i4 = WakelockPlusApi + 43;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[QuestionsNavigation.values().length];
            try {
                iArr[QuestionsNavigation.IsEnabledMessage.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QuestionsNavigation.FlutterError.ordinal()] = 2;
                int i = ColorUtilsCompanion + 83;
                IsEnabledMessageCompanion = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[QuestionsState.values().length];
            try {
                iArr2[QuestionsState.FlutterError.ordinal()] = 1;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[QuestionsState.ColorUtils.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[QuestionsState.IsEnabledMessage.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[QuestionsState.IsEnabledMessageCompanion.ordinal()] = 4;
                int i3 = ColorUtilsCompanion + 97;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 5 / 5;
                } else {
                    int i5 = 2 % 2;
                }
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(QuestionsFormActivity questionsFormActivity, QuestionsNavigation questionsNavigation) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(questionsFormActivity, questionsNavigation);
        if (i3 == 0) {
            int i4 = 48 / 0;
        }
        int i5 = WakelockPlusApi + 101;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit FlutterError(QuestionsFormActivity questionsFormActivity, FormGroup formGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(questionsFormActivity, formGroup);
        int i4 = WakelockPlusApi + 53;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 32 / 0;
        }
        return unitColorUtilsCompanion;
    }
}
